.class public final Lׅ/te1;
.super Lׅ/le1;
.source "_"


# instance fields
.field public final C:Lׅ/dd1;

.field public final o:Lׅ/au0;

.field public final С:Ljava/lang/String;

.field public final о:Lׅ/se1;


# direct methods
.method public constructor <init>(Lׅ/se1;)V
    .locals 2

    .line 1
    iget-object v0, p1, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {p0, v0, v1}, Lׅ/le1;-><init>(Lׅ/bf1;I)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lׅ/te1;->о:Lׅ/se1;

    .line 8
    .line 9
    new-instance p1, Lׅ/au0;

    .line 10
    .line 11
    invoke-direct {p1, p0}, Lׅ/th1;-><init>(Lׅ/ph1;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lׅ/te1;->o:Lׅ/au0;

    .line 15
    .line 16
    new-instance p1, Lׅ/dd1;

    .line 17
    .line 18
    invoke-direct {p1, p0}, Lׅ/sh1;-><init>(Lׅ/ph1;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lׅ/te1;->C:Lׅ/dd1;

    .line 22
    .line 23
    const-string p1, "folders_hier"

    .line 24
    .line 25
    iput-object p1, p0, Lׅ/te1;->С:Ljava/lang/String;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final C()I
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
    return v0
.end method

.method public final E([ILcom/maxmpz/audioplayer/rest/library/UriAndIds;Z)V
    .locals 5

    .line 1
    iget-object p2, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 2
    .line 3
    array-length p3, p2

    .line 4
    const/4 v0, 0x0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne p3, v1, :cond_0

    .line 7
    .line 8
    aget-wide v2, p2, v0

    .line 9
    .line 10
    const-wide/16 p2, 0x0

    .line 11
    .line 12
    cmp-long v4, v2, p2

    .line 13
    .line 14
    if-lez v4, :cond_0

    .line 15
    .line 16
    const p2, 0x7f130009

    .line 17
    .line 18
    .line 19
    aput p2, p1, v0

    .line 20
    .line 21
    const p2, 0x7f130020

    .line 22
    .line 23
    .line 24
    aput p2, p1, v1

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    const p2, 0x7f130008

    .line 28
    .line 29
    .line 30
    aput p2, p1, v0

    .line 31
    .line 32
    const p2, 0x7f13001e

    .line 33
    .line 34
    .line 35
    aput p2, p1, v1

    .line 36
    .line 37
    return-void
.end method

.method public final E0()I
    .locals 1

    .line 1
    const v0, 0x7f08028a

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->q0:Lׅ/ci0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/zf0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final I(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->r:Lׅ/ci0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/zf0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final J0(Lׅ/ls0;Landroid/net/Uri;Ljava/util/ArrayList;[Ljava/lang/String;Lׅ/cf1;)Lׅ/ls0;
    .locals 11

    .line 1
    invoke-virtual {p2}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-static {p2}, Lׅ/yy1;->X(Ljava/lang/String;)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    const-wide/16 v2, 0x0

    .line 10
    .line 11
    cmp-long p2, v0, v2

    .line 12
    .line 13
    if-eqz p2, :cond_2

    .line 14
    .line 15
    sget-object p2, Lׅ/a20;->r:Lׅ/ci0;

    .line 16
    .line 17
    iget p2, p2, Lׅ/zf0;->А:I

    .line 18
    .line 19
    invoke-virtual {p0, p2}, Lׅ/le1;->O(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    const/4 v9, 0x0

    .line 24
    const/4 v10, 0x0

    .line 25
    const/4 v3, 0x0

    .line 26
    const/4 v6, 0x0

    .line 27
    const/4 v7, 0x0

    .line 28
    const/4 v8, 0x0

    .line 29
    move-object v2, p1

    .line 30
    move-object/from16 v5, p5

    .line 31
    .line 32
    invoke-static/range {v2 .. v10}, Lׅ/yn1;->h(Lׅ/ls0;Ljava/lang/StringBuilder;Ljava/lang/String;Lׅ/cf1;Ljava/lang/String;Ljava/util/ArrayList;[Ljava/lang/String;ZZ)V

    .line 33
    .line 34
    .line 35
    iget-object p2, p1, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p2, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->length()I

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-nez p2, :cond_0

    .line 44
    .line 45
    const/4 p2, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/4 p2, 0x0

    .line 48
    :goto_0
    if-nez p2, :cond_1

    .line 49
    .line 50
    const-string p2, " AND "

    .line 51
    .line 52
    invoke-virtual {p1, p2}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    const-string p2, "folder_files._id"

    .line 56
    .line 57
    invoke-virtual {p1, p2}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const-string p2, "=?"

    .line 61
    .line 62
    invoke-virtual {p1, p2}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    invoke-virtual {p3, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    return-object p1

    .line 73
    :cond_2
    const/4 p1, 0x0

    .line 74
    return-object p1
.end method

.method public final X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 9

    .line 1
    const-string v0, "shs"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "h"

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    sget-object v1, Lׅ/je1;->K:[Ljava/lang/String;

    .line 14
    .line 15
    if-eqz v0, :cond_5

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    invoke-static {v0, p1}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 19
    .line 20
    .line 21
    move-result-wide v2

    .line 22
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    sget-object v0, Lׅ/a20;->о:Lׅ/mt1;

    .line 27
    .line 28
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    const-string v0, " LEFT JOIN album_artists ON album_artists._id=folder_files.album_artist_id"

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const-string v0, ""

    .line 36
    .line 37
    :goto_0
    const-string v2, "folder_files INNER JOIN folders ON folders._id=folder_id INNER JOIN albums ON albums._id=folder_files.album_id INNER JOIN artists ON artists._id=folder_files.artist_id"

    .line 38
    .line 39
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iput-object v0, p2, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 44
    .line 45
    sget-object v0, Lׅ/a20;->P:Lׅ/mt1;

    .line 46
    .line 47
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 48
    .line 49
    if-nez v0, :cond_1

    .line 50
    .line 51
    const-string v0, "folder_files.cue_folder_id IS NULL AND "

    .line 52
    .line 53
    invoke-virtual {p2, v0}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    const-string v0, "path BETWEEN (SELECT path FROM folders WHERE _id=?) COLLATE NOCASE AND RTRIM((SELECT path FROM folders WHERE _id=?), \'/\')||\'0\' COLLATE NOCASE "

    .line 57
    .line 58
    invoke-virtual {p2, v0}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p5, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    invoke-virtual {p5, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    sget-object p1, Lׅ/a20;->g1:Lׅ/mt1;

    .line 68
    .line 69
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 70
    .line 71
    if-eqz p1, :cond_3

    .line 72
    .line 73
    sget-object p1, Lׅ/a20;->a:Lׅ/mt1;

    .line 74
    .line 75
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 76
    .line 77
    if-eqz p1, :cond_2

    .line 78
    .line 79
    sget-object p1, Lׅ/je1;->P:[Ljava/lang/String;

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_2
    sget-object p1, Lׅ/je1;->р:[Ljava/lang/String;

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    sget-object p1, Lׅ/a20;->a:Lׅ/mt1;

    .line 86
    .line 87
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 88
    .line 89
    if-eqz p1, :cond_4

    .line 90
    .line 91
    sget-object p1, Lׅ/je1;->Р:[Ljava/lang/String;

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_4
    sget-object p1, Lׅ/je1;->H:[Ljava/lang/String;

    .line 95
    .line 96
    :goto_1
    invoke-static {p3, p1, p4, p5}, Lׅ/i2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 97
    .line 98
    .line 99
    sget-object p1, Lׅ/a20;->r:Lׅ/ci0;

    .line 100
    .line 101
    iget p1, p1, Lׅ/zf0;->А:I

    .line 102
    .line 103
    invoke-virtual {p0, p1}, Lׅ/le1;->O(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    iput-object p1, p6, Lׅ/cf1;->B:Ljava/lang/String;

    .line 108
    .line 109
    return-object v1

    .line 110
    :cond_5
    move-object v2, p0

    .line 111
    move-object v3, p1

    .line 112
    move-object v4, p2

    .line 113
    move-object v5, p3

    .line 114
    move-object v6, p4

    .line 115
    move-object v7, p5

    .line 116
    move-object v8, p6

    .line 117
    invoke-super/range {v2 .. v8}, Lׅ/le1;->X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    return-object v1
.end method

.method public final Z()I
    .locals 1

    .line 1
    const v0, 0x7f0100e0

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final b()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->r:Lׅ/ci0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public final c0()Lׅ/th1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/te1;->o:Lׅ/au0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d0(Landroid/net/Uri;[JIIILjava/lang/StringBuilder;Ljava/lang/StringBuilder;Z)Z
    .locals 7

    .line 1
    invoke-virtual {p6}, Ljava/lang/StringBuilder;->length()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 p8, 0x0

    .line 6
    const/4 v0, 0x1

    .line 7
    if-lez p5, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    if-ge p3, p4, :cond_4

    .line 13
    .line 14
    array-length v2, p2

    .line 15
    if-ge p3, v2, :cond_4

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    if-ge p3, p5, :cond_4

    .line 20
    .line 21
    :cond_1
    aget-wide v2, p2, p3

    .line 22
    .line 23
    const-wide/16 v4, 0x0

    .line 24
    .line 25
    cmp-long v6, v2, v4

    .line 26
    .line 27
    if-gez v6, :cond_2

    .line 28
    .line 29
    neg-long v2, v2

    .line 30
    goto :goto_1

    .line 31
    :cond_2
    if-nez v1, :cond_3

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_3
    :goto_1
    const-string v4, "folders.path LIKE (SELECT CASE WHEN is_cue>0 THEN NULL ELSE path END FROM folders WHERE _id="

    .line 35
    .line 36
    invoke-virtual {p6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p6, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v4, ")||\'%\'"

    .line 43
    .line 44
    invoke-virtual {p6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v4, " OR folder_files.folder_id="

    .line 48
    .line 49
    invoke-virtual {p6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p6, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v4, " OR folder_files.cue_folder_id="

    .line 56
    .line 57
    invoke-virtual {p6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p6, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v2, " OR "

    .line 64
    .line 65
    invoke-virtual {p6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    add-int/lit8 p3, p3, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_4
    :goto_2
    if-ge p3, p4, :cond_5

    .line 72
    .line 73
    array-length p5, p2

    .line 74
    if-ge p3, p5, :cond_5

    .line 75
    .line 76
    const-string p5, "folder_files._id"

    .line 77
    .line 78
    invoke-static {p6, p5, p2, p3, p4}, Lׅ/i2;->А(Ljava/lang/StringBuilder;Ljava/lang/String;[JII)Z

    .line 79
    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_5
    invoke-virtual {p6}, Ljava/lang/StringBuilder;->length()I

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    const/4 p3, 0x4

    .line 87
    if-le p2, p3, :cond_6

    .line 88
    .line 89
    invoke-virtual {p6}, Ljava/lang/StringBuilder;->length()I

    .line 90
    .line 91
    .line 92
    move-result p2

    .line 93
    sub-int/2addr p2, p3

    .line 94
    invoke-virtual {p6, p2}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 95
    .line 96
    .line 97
    :cond_6
    :goto_3
    iget-object p2, p0, Lׅ/te1;->о:Lׅ/se1;

    .line 98
    .line 99
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    const-string p2, "sort_order, rtrim(sort_path, \'/\') COLLATE NOCASE"

    .line 103
    .line 104
    invoke-virtual {p7, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    const-string p2, ","

    .line 108
    .line 109
    invoke-virtual {p7, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    sget-object p2, Lׅ/a20;->r:Lׅ/ci0;

    .line 113
    .line 114
    iget p2, p2, Lׅ/zf0;->А:I

    .line 115
    .line 116
    invoke-virtual {p0, p2}, Lׅ/le1;->O(I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    invoke-virtual {p7, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {p6}, Ljava/lang/StringBuilder;->length()I

    .line 124
    .line 125
    .line 126
    move-result p2

    .line 127
    if-le p2, p1, :cond_7

    .line 128
    .line 129
    return v0

    .line 130
    :cond_7
    return p8
.end method

.method public final i0()Lׅ/rg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/te1;->о:Lׅ/se1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 1

    .line 1
    const v0, 0x10000019

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final n()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/te1;->С:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final p0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->q0:Lׅ/ci0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public final r()I
    .locals 1

    .line 1
    const v0, 0x7f0100d0

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final r1(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;II)I
    .locals 7

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lׅ/je1;->r1(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;II)I

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    const/4 p4, -0x1

    .line 6
    if-ne p3, p4, :cond_0

    .line 7
    .line 8
    return p4

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    invoke-static {v0, p2}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    iget-object p2, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 15
    .line 16
    invoke-virtual {p2}, Lׅ/bf1;->getFoldersHier()Lׅ/se1;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p2, p4, v0, v1}, Lׅ/ge;->m0(IJ)Landroid/net/Uri$Builder;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    const-string p4, "subfolders"

    .line 25
    .line 26
    invoke-virtual {p2, p4}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-virtual {p2}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const-string p2, "COUNT(*)"

    .line 35
    .line 36
    filled-new-array {p2}, [Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    const/4 v5, 0x0

    .line 41
    const/4 v6, 0x0

    .line 42
    const/4 v3, 0x0

    .line 43
    const/4 v4, 0x0

    .line 44
    move-object v0, p1

    .line 45
    invoke-virtual/range {v0 .. v6}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const/4 p2, 0x0

    .line 50
    if-eqz p1, :cond_2

    .line 51
    .line 52
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 53
    .line 54
    .line 55
    move-result p4

    .line 56
    if-eqz p4, :cond_1

    .line 57
    .line 58
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getInt(I)I

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    :cond_1
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 63
    .line 64
    .line 65
    :cond_2
    add-int/2addr p2, p3

    .line 66
    return p2
.end method

.method public final s0()[Lׅ/ai1;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/bf1;->getFoldersHier()Lׅ/se1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x2

    .line 8
    new-array v1, v1, [Lׅ/ai1;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    aput-object v0, v1, v2

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    aput-object p0, v1, v0

    .line 15
    .line 16
    return-object v1
.end method

.method public final Х(Lׅ/ul0;Lׅ/ii1;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p1, p0, p2}, Lׅ/ul0;->a(Lׅ/ie1;Ljava/lang/Object;)Lׅ/ii1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
