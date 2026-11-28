ALTER TABLE Artist ADD currentAudiopaths datatype VARCHAR
ALTER TABLE Style ADD currentAudiopaths datatype VARCHAR

ALTER TABLE Album ADD userScore datatype INTEGER

ALTER TABLE AudioItem ADD audio_type datatype INTEGER
ALTER TABLE AudioItem ADD cue_name datatype VARCHAR

ALTER TABLE NewPlaylist ADD createtime datatype LONG

create table if not exists OftastAudio (_id INTEGER PRIMARY KEY AUTOINCREMENT,name TEXT,path TEXT,LastPlayTime LONG,PlayCount INTEGER,album TEXT,artist TEXT,style TEXT,Length INTEGER,StartLocation INTEGER);


ALTER TABLE AudioItem ADD Ascii_Name datatype LONG
ALTER TABLE AudioItem ADD Ascii_FileName datatype LONG
ALTER TABLE AudioItem ADD Last_Modified datatype LONG
ALTER TABLE Style ADD Ascii_Name datatype LONG
ALTER TABLE Artist ADD Ascii_Name datatype LONG
ALTER TABLE Album ADD Ascii_Name datatype LONG