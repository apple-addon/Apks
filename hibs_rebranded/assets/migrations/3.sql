ALTER TABLE Album ADD Count datatype INTEGER
ALTER TABLE Artist ADD Count datatype INTEGER
create table if not exists Style (_id INTEGER PRIMARY KEY AUTOINCREMENT,Name TEXT,Count INTEGER)