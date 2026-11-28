ALTER TABLE AudioItem ADD AlbumArtist datatype TEXT
ALTER TABLE PathbaseAudioInfo ADD AlbumArtist datatype TEXT

create table if not exists AlbumArtist (_id INTEGER PRIMARY KEY AUTOINCREMENT,Name TEXT UNIQUE,Ascii_Name_String TEXT,Count INTEGER,FirstAudioPath TEXT);

ALTER TABLE Album ADD AlbumArtist datatype TEXT