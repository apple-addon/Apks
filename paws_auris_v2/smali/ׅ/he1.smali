.class public Lׅ/he1;
.super Lׅ/ie1;
.source "_"

# interfaces
.implements Lׅ/ig1;
.implements Lׅ/og1;
.implements Lׅ/cg1;
.implements Lׅ/hf1;
.implements Lׅ/fg1;
.implements Lׅ/ai1;
.implements Lׅ/fh1;
.implements Lׅ/wh1;
.implements Lׅ/jg1;


# instance fields
.field public final O:Lׅ/au0;


# direct methods
.method public constructor <init>(Lׅ/bf1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lׅ/je1;-><init>(Lׅ/bf1;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lׅ/au0;

    .line 5
    .line 6
    invoke-direct {p1, p0}, Lׅ/th1;-><init>(Lׅ/ph1;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lׅ/he1;->O:Lׅ/au0;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final B(Landroid/content/Context;I)Ljava/lang/String;
    .locals 0

    .line 1
    const p2, 0x7f080059

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public final E0()I
    .locals 1

    .line 1
    const v0, 0x7f080059

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->n0:Lׅ/ci0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/zf0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final H()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folder_files"

    .line 2
    .line 3
    return-object v0
.end method

.method public final I(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->m:Lׅ/ci0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/zf0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final P(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0, p1}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 3
    .line 4
    .line 5
    move-result-wide v0

    .line 6
    return-wide v0
.end method

.method public Q0(Landroid/net/Uri;Lׅ/ls0;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 9

    .line 1
    sget-object p1, Lׅ/a20;->m:Lׅ/ci0;

    .line 2
    .line 3
    iget p1, p1, Lׅ/zf0;->А:I

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lׅ/je1;->O(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-static {}, Lׅ/yn1;->О()[Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    const/4 v7, 0x0

    .line 14
    const/4 v8, 0x0

    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    move-object v0, p2

    .line 18
    move-object v5, p3

    .line 19
    move-object v3, p4

    .line 20
    invoke-static/range {v0 .. v8}, Lׅ/yn1;->h(Lׅ/ls0;Ljava/lang/StringBuilder;Ljava/lang/String;Lׅ/cf1;Ljava/lang/String;Ljava/util/ArrayList;[Ljava/lang/String;ZZ)V

    .line 21
    .line 22
    .line 23
    sget-object p1, Lׅ/je1;->K:[Ljava/lang/String;

    .line 24
    .line 25
    return-object p1
.end method

.method public final R0(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "SELECT played_at FROM folder_files ORDER BY played_at LIMIT 1 OFFSET ?"

    .line 2
    .line 3
    return-object p1
.end method

.method public final S0(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "SELECT MIN(played_at)||\'|\'||MAX(played_at) FROM folder_files"

    .line 2
    .line 3
    return-object p1
.end method

.method public final T0(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "UPDATE folder_files SET shuffle_order=-ABS(MAX(-9223372036854775807, RANDOM())) WHERE played_at<=?"

    .line 2
    .line 3
    return-object p1
.end method

.method public final U0(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "UPDATE folder_files SET shuffle_order=ABS(MAX(-9223372036854775807, RANDOM())) WHERE played_at>?"

    .line 2
    .line 3
    return-object p1
.end method

.method public final V(Lׅ/ye1;Landroid/database/Cursor;J)Landroid/net/Uri$Builder;
    .locals 11

    .line 1
    invoke-virtual {p1}, Lׅ/ye1;->В()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x7

    .line 6
    and-int/2addr p1, v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-interface {p2, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 9
    .line 10
    .line 11
    move-result-wide v3

    .line 12
    const/4 v2, 0x2

    .line 13
    invoke-interface {p2, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 14
    .line 15
    .line 16
    move-result-wide v5

    .line 17
    iget-object p2, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 18
    .line 19
    if-eq p1, v1, :cond_3

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    if-eq p1, v1, :cond_2

    .line 23
    .line 24
    const/4 v1, 0x5

    .line 25
    if-eq p1, v1, :cond_1

    .line 26
    .line 27
    if-eq p1, v0, :cond_0

    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    return-object p1

    .line 31
    :cond_0
    invoke-virtual {p2}, Lׅ/bf1;->getArtists()Lׅ/od1;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Lׅ/od1;->a1()Lׅ/pd1;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const/4 v7, -0x1

    .line 40
    invoke-virtual/range {v2 .. v7}, Lׅ/pd1;->N(JJI)Landroid/net/Uri$Builder;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {p3, p4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p1, p2}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    return-object p1

    .line 53
    :cond_1
    invoke-virtual {p2}, Lׅ/bf1;->getArtists()Lׅ/od1;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const-wide/16 v8, 0x0

    .line 58
    .line 59
    const/4 v10, -0x1

    .line 60
    move-wide v6, v5

    .line 61
    move-object v5, p1

    .line 62
    invoke-virtual/range {v5 .. v10}, Lׅ/he;->N(JJI)Landroid/net/Uri$Builder;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-static {p3, p4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-virtual {p1, p2}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    return-object p1

    .line 75
    :cond_2
    invoke-virtual {p2}, Lׅ/bf1;->getAlbums()Lׅ/hd1;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    const-wide/16 v5, 0x0

    .line 80
    .line 81
    const/4 v7, -0x1

    .line 82
    invoke-virtual/range {v2 .. v7}, Lׅ/he;->N(JJI)Landroid/net/Uri$Builder;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-static {p3, p4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    invoke-virtual {p1, p2}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    return-object p1

    .line 95
    :cond_3
    invoke-virtual {p2}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    const/4 p2, -0x1

    .line 100
    invoke-virtual {p1, p2, p3, p4}, Lׅ/ge;->m0(IJ)Landroid/net/Uri$Builder;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    return-object p1
.end method

.method public X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 9

    .line 1
    sget-object p1, Lׅ/a20;->m:Lׅ/ci0;

    .line 2
    .line 3
    iget p1, p1, Lׅ/zf0;->А:I

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lׅ/je1;->O(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-static {}, Lׅ/yn1;->О()[Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    const/4 v7, 0x0

    .line 14
    const/4 v8, 0x0

    .line 15
    move-object v0, p2

    .line 16
    move-object v4, p3

    .line 17
    move-object v1, p4

    .line 18
    move-object v5, p5

    .line 19
    move-object v3, p6

    .line 20
    invoke-static/range {v0 .. v8}, Lׅ/yn1;->h(Lׅ/ls0;Ljava/lang/StringBuilder;Ljava/lang/String;Lׅ/cf1;Ljava/lang/String;Ljava/util/ArrayList;[Ljava/lang/String;ZZ)V

    .line 21
    .line 22
    .line 23
    sget-object p1, Lׅ/je1;->K:[Ljava/lang/String;

    .line 24
    .line 25
    return-object p1
.end method

.method public final Z()I
    .locals 1

    .line 1
    const v0, 0x7f0100de

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final b()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->m:Lׅ/ci0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public bridge synthetic c0()Lׅ/th1;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/he1;->v1()Lׅ/th1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final c1()Lׅ/rg1;
    .locals 0

    .line 1
    return-object p0
.end method

.method public g()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "files"

    .line 2
    .line 3
    return-object v0
.end method

.method public final h0()[Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, "folder_files.album_id"

    .line 2
    .line 3
    const-string v1, "folder_files.artist_id"

    .line 4
    .line 5
    const-string v2, "folder_files._id"

    .line 6
    .line 7
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final i0()Lׅ/rg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()I
    .locals 1

    .line 1
    const v0, 0x1000001e

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final p0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->n0:Lׅ/ci0;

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
    const v0, 0x7f0100ce

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final s(Lׅ/ls0;Lׅ/ye1;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)Z
    .locals 11

    .line 1
    move-object/from16 v8, p5

    .line 2
    .line 3
    invoke-virtual {p2}, Lׅ/ye1;->В()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    and-int/lit8 v3, v2, 0x7

    .line 8
    .line 9
    const/4 v9, 0x1

    .line 10
    and-int/2addr v2, v9

    .line 11
    const/4 v5, 0x0

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    return v5

    .line 15
    :cond_0
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->length()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const-string v10, " AND "

    .line 20
    .line 21
    if-lez v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {p3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    :cond_1
    iget-boolean v2, p2, Lׅ/ye1;->B:Z

    .line 27
    .line 28
    if-nez v2, :cond_3

    .line 29
    .line 30
    if-ne v3, v9, :cond_2

    .line 31
    .line 32
    const/4 v6, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    const/4 v6, 0x0

    .line 35
    :goto_0
    iget-object v2, p2, Lׅ/ye1;->А:Ljava/lang/String;

    .line 36
    .line 37
    const-string v3, "title_tag"

    .line 38
    .line 39
    filled-new-array {v3}, [Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    const/4 v7, 0x0

    .line 44
    move-object v4, p3

    .line 45
    move-object v5, p4

    .line 46
    invoke-static/range {v2 .. v7}, Lׅ/i2;->B(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;ZZ)Z

    .line 47
    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_3
    iget-object v2, p2, Lׅ/ye1;->А:Ljava/lang/String;

    .line 51
    .line 52
    sget-object v3, Lׅ/a20;->g1:Lׅ/mt1;

    .line 53
    .line 54
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 55
    .line 56
    if-eqz v3, :cond_5

    .line 57
    .line 58
    sget-object v3, Lׅ/a20;->a:Lׅ/mt1;

    .line 59
    .line 60
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 61
    .line 62
    if-eqz v3, :cond_4

    .line 63
    .line 64
    sget-object v3, Lׅ/je1;->P:[Ljava/lang/String;

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_4
    sget-object v3, Lׅ/je1;->р:[Ljava/lang/String;

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_5
    sget-object v3, Lׅ/a20;->a:Lׅ/mt1;

    .line 71
    .line 72
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 73
    .line 74
    if-eqz v3, :cond_6

    .line 75
    .line 76
    sget-object v3, Lׅ/je1;->Р:[Ljava/lang/String;

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_6
    sget-object v3, Lׅ/je1;->H:[Ljava/lang/String;

    .line 80
    .line 81
    :goto_1
    const/4 v6, 0x1

    .line 82
    const/4 v7, 0x1

    .line 83
    move-object v4, p3

    .line 84
    move-object v5, p4

    .line 85
    invoke-static/range {v2 .. v7}, Lׅ/i2;->B(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;ZZ)Z

    .line 86
    .line 87
    .line 88
    :goto_2
    iget-object v2, p2, Lׅ/ye1;->х:Ljava/lang/String;

    .line 89
    .line 90
    if-eqz v2, :cond_9

    .line 91
    .line 92
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-nez v2, :cond_7

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_7
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->length()I

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-lez v2, :cond_8

    .line 104
    .line 105
    invoke-virtual {p3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    :cond_8
    iget-object v2, p2, Lׅ/ye1;->х:Ljava/lang/String;

    .line 109
    .line 110
    const-string v3, "artist"

    .line 111
    .line 112
    filled-new-array {v3}, [Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    const/4 v6, 0x0

    .line 117
    const/4 v7, 0x0

    .line 118
    move-object v4, p3

    .line 119
    move-object v5, p4

    .line 120
    invoke-static/range {v2 .. v7}, Lׅ/i2;->B(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;ZZ)Z

    .line 121
    .line 122
    .line 123
    :cond_9
    :goto_3
    iget-object v2, p2, Lׅ/ye1;->A:Ljava/lang/String;

    .line 124
    .line 125
    if-eqz v2, :cond_c

    .line 126
    .line 127
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 128
    .line 129
    .line 130
    move-result v2

    .line 131
    if-nez v2, :cond_a

    .line 132
    .line 133
    goto :goto_4

    .line 134
    :cond_a
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->length()I

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    if-lez v2, :cond_b

    .line 139
    .line 140
    invoke-virtual {p3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    :cond_b
    iget-object v1, p2, Lׅ/ye1;->A:Ljava/lang/String;

    .line 144
    .line 145
    const-string v2, "album"

    .line 146
    .line 147
    filled-new-array {v2}, [Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    const/4 v5, 0x1

    .line 152
    const/4 v6, 0x1

    .line 153
    move-object v3, p3

    .line 154
    move-object v4, p4

    .line 155
    invoke-static/range {v1 .. v6}, Lׅ/i2;->B(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;ZZ)Z

    .line 156
    .line 157
    .line 158
    :cond_c
    :goto_4
    const-string v1, "folder_files INNER  JOIN folders ON folders._id=folder_id LEFT JOIN artists ON artists._id=folder_files.artist_id LEFT JOIN albums ON albums._id=folder_files.album_id"

    .line 159
    .line 160
    iput-object v1, p1, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 161
    .line 162
    sget-object v1, Lׅ/a20;->P:Lׅ/mt1;

    .line 163
    .line 164
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 165
    .line 166
    if-nez v1, :cond_d

    .line 167
    .line 168
    const-string v1, "folder_files.cue_folder_id IS NULL"

    .line 169
    .line 170
    invoke-virtual {p1, v1}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    :cond_d
    const/4 v0, 0x0

    .line 174
    iput-object v0, v8, Lׅ/cf1;->В:Ljava/lang/String;

    .line 175
    .line 176
    const-string v0, "title_tag COLLATE NOCASE"

    .line 177
    .line 178
    iput-object v0, v8, Lׅ/cf1;->B:Ljava/lang/String;

    .line 179
    .line 180
    return v9
.end method

.method public final v()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public v1()Lׅ/th1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/he1;->O:Lׅ/au0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final w0(Landroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    iget-object p1, p1, Lׅ/bf1;->A:Landroid/net/Uri;

    .line 4
    .line 5
    return-object p1
.end method

.method public final y0(Lׅ/ye1;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p2, p1, Lׅ/ye1;->А:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final z()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public Х(Lׅ/ul0;Lׅ/ii1;)Ljava/lang/Object;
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

.method public final о(Landroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    iget-object p1, p1, Lׅ/bf1;->A:Landroid/net/Uri;

    .line 4
    .line 5
    return-object p1
.end method

.method public final х(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const-wide/32 v0, 0x1000001e

    .line 2
    .line 3
    .line 4
    return-wide v0
.end method
