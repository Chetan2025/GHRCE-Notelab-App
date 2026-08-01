from fastapi import APIRouter,Depends
from sqlalchemy.orm import Session
from utils.db import get_db
from notes import controller

notes_router = APIRouter()


@notes_router.get("/check")
def check_update(db : Session = Depends(get_db)):
    return controller.check_version(db)

@notes_router.get("/notes")
def get_notes(db : Session = Depends(get_db)):
    return controller.sync_subject_notes(db)


@notes_router.get("/practical")
def get_practical(db : Session = Depends(get_db)):
    return controller.sync_subject_practical(db)

@notes_router.get("/pyq")
def get_practical(db : Session = Depends(get_db)):
    return controller.sync_subject_pyq(db)
