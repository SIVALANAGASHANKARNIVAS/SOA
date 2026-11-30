from fastapi import FastAPI, Depends, Form, Request
from fastapi.responses import RedirectResponse
from fastapi.templating import Jinja2Templates
from sqlalchemy.orm import Session
 
from database import engine, Base, get_db
from models import Student
 
 
# Initialize FastAPI
klu = FastAPI(
    title="My FastAPI Application",
    description="FastAPI application with MySQL database and Admin Dashboard",
    version="2.0.0"
)
 
 
# Create database tables
Base.metadata.create_all(bind=engine)
 
# Configure HTML templates
templates = Jinja2Templates(directory="templates")
 
 
# --------------------------------
# BASIC API ROUTES
# --------------------------------
 
@klu.get("/")
def home():
    return {"message": "Welcome to My FastAPI Application!"}
 
 
@klu.get("/emp")
def emp():
    return {
        "id": 1,
        "name": "John Doe",
        "position": "Software Engineer"
    }
 
 
# --------------------------------
# STUDENT REST API ROUTES
# --------------------------------
 
# Get all students from MySQL
@klu.get("/students")
def get_students(db: Session = Depends(get_db)):
    return db.query(Student).all()
 
 
# Get student by ID
@klu.get("/students/{student_id}")
def get_student(student_id: int, db: Session = Depends(get_db)):
 
    student = db.query(Student).filter(
        Student.id == student_id
    ).first()
 
    if not student:
        return {"message": "Student not found"}
 
    return student
 
 
# Add student using POST
@klu.post("/students")
def add_student(
    name: str,
    email: str,
    course: str,
    db: Session = Depends(get_db)
):
 
    student = Student(
        name=name,
        email=email,
        course=course
    )
 
    db.add(student)
    db.commit()
    db.refresh(student)
 
    return {
        "message": "Student added successfully",
        "student": student
    }
 
 
# Update student using PUT
@klu.put("/students/{student_id}")
def update_student(
    student_id: int,
    name: str,
    email: str,
    course: str,
    db: Session = Depends(get_db)
):
 
    student = db.query(Student).filter(
        Student.id == student_id
    ).first()
 
    if not student:
        return {"message": "Student not found"}
 
    student.name = name
    student.email = email
    student.course = course
 
    db.commit()
    db.refresh(student)
 
    return {"message": "Student updated successfully"}
 
 
# Delete student using DELETE
@klu.delete("/students/{student_id}")
def delete_student(
    student_id: int,
    db: Session = Depends(get_db)
):
 
    student = db.query(Student).filter(
        Student.id == student_id
    ).first()
 
    if not student:
        return {"message": "Student not found"}
 
    db.delete(student)
    db.commit()
 
    return {"message": "Student deleted successfully"}
 
 
# --------------------------------
# ADMIN DASHBOARD
# --------------------------------
 
@klu.get("/admin")
 
def admin(
 
    request: Request,
 
    db: Session = Depends(get_db)
 
):
 
    students = db.query(Student).all()
 
    return templates.TemplateResponse(
 
        request=request,
 
        name="admin.html",
 
        context={
 
            "students": students
 
        }
 
    )
 
 
# Add student from Admin Dashboard
@klu.post("/students/add")
def admin_add_student(
    name: str = Form(...),
    email: str = Form(...),
    course: str = Form(...),
    db: Session = Depends(get_db)
):
 
    student = Student(
        name=name,
        email=email,
        course=course
    )
 
    db.add(student)
    db.commit()
 
    return RedirectResponse(
        url="/admin",
        status_code=303
    )
 
 
# Edit student page
@klu.get("/students/{student_id}/edit")
def edit_student(
    student_id: int,
    request: Request,
    db: Session = Depends(get_db)
):
    student = db.query(Student).filter(
        Student.id == student_id
    ).first()
 
    if not student:
        return {"message": "Student not found"}
 
    return templates.TemplateResponse(
        request=request,
        name="admin.html",
        context={
            "students": db.query(Student).all(),
            "edit_student": student
        }
    )
 
 
# Update student from Admin Dashboard
@klu.post("/students/{student_id}/update")
def admin_update_student(
    student_id: int,
    name: str = Form(...),
    email: str = Form(...),
    course: str = Form(...),
    db: Session = Depends(get_db)
):
 
    student = db.query(Student).filter(
        Student.id == student_id
    ).first()
 
    if student:
        student.name = name
        student.email = email
        student.course = course
 
        db.commit()
 
    return RedirectResponse(
        url="/admin",
        status_code=303
    )
 
 
# Delete student from Admin Dashboard
@klu.post("/students/{student_id}/delete")
def admin_delete_student(
    student_id: int,
    db: Session = Depends(get_db)
):
 
    student = db.query(Student).filter(
        Student.id == student_id
    ).first()
 
    if student:
        db.delete(student)
        db.commit()
 
    return RedirectResponse(
        url="/admin",
        status_code=303
    )
 
 
# --------------------------------
# UTILITY ROUTES
# --------------------------------
 
@klu.get("/add")
def add_numbers(a: int, b: int):
    return {
        "number1": a,
        "number2": b,
        "result": a + b
    }
 
 
@klu.get("/health")
def health():
    return {"status": "UP"}