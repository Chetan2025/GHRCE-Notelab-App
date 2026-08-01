from sqlalchemy import distinct
from notes.models import Notes, UpdateSubject , Practical,Pyq



def check_version(db):
    versions = {
        "notes_version": 1,
        "practical_version": 1,
        "pyq_version": 2
    }

    return versions


def sync_subject_notes(db):
    version = db.query(UpdateSubject.version).order_by(UpdateSubject.version.desc()).first()
    version = version[0] if version else None
    subjects = db.query(Notes).all()  
    return {
        "note_version": version,
        "subjects": subjects
    }
def sync_subject_practical(db):
    version = db.query(UpdateSubject.version).order_by(UpdateSubject.version.desc()).first()
    version = version[0] if version else None
    subjects = db.query(Practical).all()  
    return {
        "practical_version": version,
        "subjects": subjects
    }

def sync_subject_pyq(db):
    version = db.query(UpdateSubject.version).order_by(UpdateSubject.version.desc()).first()
    version = version[0] if version else None
    pyq = db.query(Pyq).all()  
    return {
        "pyq_version": version,
        "pyq": pyq
    }
