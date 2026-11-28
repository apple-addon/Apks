.class public abstract Lׅ/id1;
.super Lׅ/he;
.source "_"

# interfaces
.implements Lׅ/gf1;
.implements Lׅ/tf1;
.implements Lׅ/gg1;
.implements Lׅ/kg1;
.implements Lׅ/jg1;


# static fields
.field public static final H:[Ljava/lang/String;

.field public static final K:[Ljava/lang/String;

.field public static final y:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "artist"

    .line 2
    .line 3
    const-string v1, "album"

    .line 4
    .line 5
    filled-new-array {v1, v0}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lׅ/id1;->y:[Ljava/lang/String;

    .line 10
    .line 11
    filled-new-array {v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lׅ/id1;->K:[Ljava/lang/String;

    .line 16
    .line 17
    const-string v0, "albums._id"

    .line 18
    .line 19
    filled-new-array {v0}, [Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Lׅ/id1;->H:[Ljava/lang/String;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public B0()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->o:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "IFNULL(album_artist, artist)"

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    const-string v0, "artist"

    .line 11
    .line 12
    return-object v0
.end method

.method public final C()I
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    return v0
.end method

.method public final C0()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final E([ILcom/maxmpz/audioplayer/rest/library/UriAndIds;Z)V
    .locals 0

    .line 1
    const/4 p2, 0x0

    .line 2
    const p3, 0x7f130008

    .line 3
    .line 4
    .line 5
    aput p3, p1, p2

    .line 6
    .line 7
    const/4 p2, 0x1

    .line 8
    const p3, 0x7f13001d

    .line 9
    .line 10
    .line 11
    aput p3, p1, p2

    .line 12
    .line 13
    return-void
.end method

.method public I0()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->o:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "(CASE WHEN album_artists._id IS NULL OR album_artists._id=1000 THEN (CASE artists._id WHEN 1000 THEN NULL ELSE artist END) ELSE album_artist END)"

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    const-string v0, "(CASE artists._id WHEN 1000 THEN NULL ELSE artist END)"

    .line 11
    .line 12
    return-object v0
.end method

.method public final K()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "albums.aa_status"

    .line 2
    .line 3
    return-object v0
.end method

.method public K0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "albums"

    .line 2
    .line 3
    return-object v0
.end method

.method public final L(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
    .locals 0

    .line 1
    invoke-static/range {p1 .. p6}, Lׅ/th;->A(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public O(I)Ljava/lang/String;
    .locals 4

    .line 1
    const-string v0, " COLLATE NOCASE"

    .line 2
    .line 3
    if-eqz p1, :cond_8

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq p1, v1, :cond_7

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq p1, v1, :cond_6

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    const-string v2, "IFNULL(album_artist, artist)"

    .line 13
    .line 14
    const-string v3, "IFNULL(album_artist_sort, artist)"

    .line 15
    .line 16
    if-eq p1, v1, :cond_3

    .line 17
    .line 18
    const/4 v1, 0x4

    .line 19
    if-eq p1, v1, :cond_2

    .line 20
    .line 21
    const-string v1, " COLLATE NOCASE DESC"

    .line 22
    .line 23
    packed-switch p1, :pswitch_data_0

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lׅ/vp0;->g()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1

    .line 35
    :pswitch_0
    invoke-static {}, Lׅ/vp0;->g()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const-string v0, "albums.num_files DESC, "

    .line 40
    .line 41
    invoke-static {v0, p1, v1}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    return-object p1

    .line 46
    :pswitch_1
    sget-object p1, Lׅ/a20;->o:Lׅ/mt1;

    .line 47
    .line 48
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 49
    .line 50
    if-eqz p1, :cond_0

    .line 51
    .line 52
    sget-object p1, Lׅ/a20;->O:Lׅ/mt1;

    .line 53
    .line 54
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 55
    .line 56
    if-nez p1, :cond_1

    .line 57
    .line 58
    move-object v2, v3

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    invoke-static {}, Lׅ/tt0;->Р()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    :cond_1
    :goto_0
    invoke-static {}, Lׅ/vp0;->g()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    const-string v0, " COLLATE NOCASE DESC, "

    .line 69
    .line 70
    invoke-static {v2, v0, p1, v1}, Lׅ/cz0;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    return-object p1

    .line 75
    :pswitch_2
    const-string p1, "albums.created_at DESC"

    .line 76
    .line 77
    return-object p1

    .line 78
    :pswitch_3
    invoke-static {}, Lׅ/vp0;->g()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    const-string v0, "album_year DESC, "

    .line 83
    .line 84
    invoke-static {v0, p1, v1}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    return-object p1

    .line 89
    :pswitch_4
    invoke-static {}, Lׅ/vp0;->g()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {p1, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    return-object p1

    .line 98
    :cond_2
    invoke-static {}, Lׅ/vp0;->g()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    const-string v0, "albums.num_files, "

    .line 103
    .line 104
    const-string v1, " COLLATE NOCASE "

    .line 105
    .line 106
    invoke-static {v0, p1, v1}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    return-object p1

    .line 111
    :cond_3
    sget-object p1, Lׅ/a20;->o:Lׅ/mt1;

    .line 112
    .line 113
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 114
    .line 115
    if-eqz p1, :cond_4

    .line 116
    .line 117
    sget-object p1, Lׅ/a20;->O:Lׅ/mt1;

    .line 118
    .line 119
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 120
    .line 121
    if-nez p1, :cond_5

    .line 122
    .line 123
    move-object v2, v3

    .line 124
    goto :goto_1

    .line 125
    :cond_4
    invoke-static {}, Lׅ/tt0;->Р()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    :cond_5
    :goto_1
    invoke-static {}, Lׅ/vp0;->g()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    const-string v1, " COLLATE NOCASE, "

    .line 134
    .line 135
    invoke-static {v2, v1, p1, v0}, Lׅ/cz0;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    return-object p1

    .line 140
    :cond_6
    const-string p1, "albums.created_at"

    .line 141
    .line 142
    return-object p1

    .line 143
    :cond_7
    invoke-static {}, Lׅ/vp0;->g()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    const-string v1, "album_year, "

    .line 148
    .line 149
    invoke-static {v1, p1, v0}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    return-object p1

    .line 154
    :cond_8
    invoke-static {}, Lׅ/vp0;->g()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    return-object p1

    .line 163
    :pswitch_data_0
    .packed-switch 0x40000000
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final Q()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "albums.created_at"

    .line 2
    .line 3
    return-object v0
.end method

.method public final R(I)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lׅ/vp0;->g()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, " COLLATE NOCASE"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public U()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "albums._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public Y0(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lׅ/id1;->l()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v2, "UPDATE "

    .line 8
    .line 9
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v0, " SET played_at=IFNULL((SELECT MAX(played_at) FROM folder_files WHERE folder_files.album_id=albums._id), 0)"

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public Z()I
    .locals 1

    .line 1
    const v0, 0x7f0100e1

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final Z0(Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;[Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p1, p5, p2, p3}, Lׅ/i2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 2
    .line 3
    .line 4
    invoke-interface {p0}, Lׅ/gg1;->b()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    invoke-virtual {p0, p1}, Lׅ/id1;->O(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p4, Lׅ/cf1;->B:Ljava/lang/String;

    .line 13
    .line 14
    const-string p1, "albums._id"

    .line 15
    .line 16
    iput-object p1, p4, Lׅ/cf1;->В:Ljava/lang/String;

    .line 17
    .line 18
    return-void
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "album"

    .line 2
    .line 3
    return-object v0
.end method

.method public e0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;[Ljava/lang/String;I)Landroid/database/Cursor;
    .locals 6

    .line 1
    new-instance p4, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v0, "SELECT "

    .line 4
    .line 5
    invoke-direct {p4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    array-length v0, p2

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v1, v0, :cond_2

    .line 11
    .line 12
    aget-object v2, p2, v1

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    if-lez v1, :cond_0

    .line 17
    .line 18
    const-string v3, ", "

    .line 19
    .line 20
    invoke-virtual {p4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    const-string p2, "  FROM folder_files INNER JOIN folders ON folders._id=folder_id INNER JOIN albums ON albums._id=folder_files.album_id INNER JOIN artists ON artists._id=folder_files.artist_id  LEFT JOIN album_artists ON album_artists._id =albums.album_artist_id AND albums.album_artist_id!=1000 WHERE albums._id=? AND (folder_files.aa_status IS NULL OR folder_files.aa_status!=2) ORDER BY folder_files.aa_status DESC LIMIT 1"

    .line 30
    .line 31
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const-string v4, ""

    .line 39
    .line 40
    const/4 v5, 0x0

    .line 41
    const/4 v1, 0x0

    .line 42
    move-object v0, p1

    .line 43
    move-object v3, p3

    .line 44
    invoke-virtual/range {v0 .. v5}, Landroid/database/sqlite/SQLiteDatabase;->rawQueryWithFactory(Landroid/database/sqlite/SQLiteDatabase$CursorFactory;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    return-object p1
.end method

.method public f()[I
    .locals 1

    .line 1
    const/16 v0, 0xf

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    return-object v0

    .line 9
    :array_0
    .array-data 4
        0x7f080153
        0x0
        0x0
        0x7f08014a
        0x3
        0x0
        0x7f080160
        0x1
        0x0
        0x7f08014f
        0x2
        0x0
        0x7f080154
        0x4
        0x0
    .end array-data
.end method

.method public g()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "albums"

    .line 2
    .line 3
    return-object v0
.end method

.method public final j(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 0

    .line 1
    const-string p1, "albums"

    .line 2
    .line 3
    invoke-virtual {p2, p1, p4, p5, p6}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public l()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "albums"

    .line 2
    .line 3
    return-object v0
.end method

.method public l0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "albums.num_files||\' | \'||albums.dur_meta||(CASE album_year WHEN 10000 THEN \'\' ELSE \' | \'||album_year END)"

    .line 2
    .line 3
    return-object v0
.end method

.method public final n()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "albums"

    .line 2
    .line 3
    return-object v0
.end method

.method public final n0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "Unknown album"

    .line 2
    .line 3
    return-object v0
.end method

.method public final o(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/util/regex/Matcher;Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;
    .locals 9

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 11
    .line 12
    invoke-virtual {v0}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    move-object v2, p1

    .line 17
    move-object v3, p2

    .line 18
    move-object v4, p3

    .line 19
    move-object v5, p4

    .line 20
    move v6, p5

    .line 21
    move-object v7, p6

    .line 22
    move-object/from16 v8, p7

    .line 23
    .line 24
    invoke-virtual/range {v1 .. v8}, Lׅ/je1;->o(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/util/regex/Matcher;Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :cond_1
    :goto_0
    const-string p1, "Unknown album"

    .line 30
    .line 31
    const-string p2, "cover"

    .line 32
    .line 33
    move-object/from16 v8, p7

    .line 34
    .line 35
    invoke-static {p1, p2, p6, v8}, Lׅ/th;->Х(Ljava/lang/CharSequence;Ljava/lang/String;Ljava/util/regex/Matcher;Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    return-object p1
.end method

.method public r()I
    .locals 1

    .line 1
    const v0, 0x7f0100d1

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final r0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "selected_aa"

    .line 2
    .line 3
    return-object v0
.end method

.method public final x0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "albums._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public Р()I
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    return v0
.end method

.method public final у()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "album_art"

    .line 2
    .line 3
    return-object v0
.end method
