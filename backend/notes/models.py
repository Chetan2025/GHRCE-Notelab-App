

from sqlalchemy import Column, Integer, String, Text, DateTime
from sqlalchemy.orm import declarative_base
from datetime import datetime

Base = declarative_base()

class Notes(Base):
    __tablename__ = "notes"

    id = Column(Integer, primary_key=True, autoincrement=True)
    subject = Column(String(100), nullable=False)
    title = Column(String(255), nullable=False)
    fileId = Column(String(100))
    lastModified = Column(DateTime)
    name = Column(String(255))
    downloadUrl = Column(Text)
    viewUrl = Column(Text)

class Practical(Base):
    __tablename__ = "Practical"

    id = Column(Integer, primary_key=True, autoincrement=True)
    subject = Column(String(100), nullable=False)
    title = Column(String(255), nullable=False)
    fileId = Column(String(100))
    lastModified = Column(DateTime)
    name = Column(String(255))
    downloadUrl = Column(Text)
    viewUrl = Column(Text)


class Pyq(Base):
    __tablename__ = "pyq"

    id = Column(Integer, primary_key=True, autoincrement=True)
    study_year = Column(Integer, nullable=False)       # 1, 2, 3, 4
    display_name = Column(String(100), nullable=False) # e.g. "2024 - Winter"
    paper_name = Column(String(255), nullable=False)   # subject/paper name
    url = Column(Text, nullable=False)       


class UpdateSubject(Base):
    __tablename__ = "app_meta_data"

    id = Column(Integer, primary_key=True, autoincrement=True)
    version = Column(Integer, nullable=False)
    update_timestamp = Column(DateTime, default=datetime.utcnow)


