.class public final Lׅ/ih1;
.super Lׅ/me1;
.source "_"

# interfaces
.implements Lׅ/qh1;


# virtual methods
.method public final E0()I
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final F(I)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public final I(I)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public final O(I)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "folder_files._id"

    .line 2
    .line 3
    return-object p1
.end method

.method public final Q0(Landroid/net/Uri;Lׅ/ls0;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lׅ/gh1;->Z0()Lׅ/hh1;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p1, p2, p3, p4}, Lׅ/hh1;->Q0(Landroid/net/Uri;Lׅ/ls0;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    sget-object p1, Lׅ/gh1;->P:[Ljava/lang/String;

    .line 15
    .line 16
    return-object p1
.end method

.method public final U()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folder_files._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public final X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lׅ/gh1;->Z0()Lׅ/hh1;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    move-object v2, p1

    .line 12
    move-object v3, p2

    .line 13
    move-object v4, p3

    .line 14
    move-object v5, p4

    .line 15
    move-object v6, p5

    .line 16
    move-object v7, p6

    .line 17
    invoke-virtual/range {v1 .. v7}, Lׅ/hh1;->X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    sget-object p1, Lׅ/gh1;->P:[Ljava/lang/String;

    .line 21
    .line 22
    return-object p1
.end method

.method public final Y(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 6

    .line 1
    if-eqz p4, :cond_1

    .line 2
    .line 3
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    if-nez p3, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p3, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 11
    .line 12
    invoke-virtual {p3}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p3}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    invoke-virtual {p3}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    move-object v1, p1

    .line 25
    move-object v2, p2

    .line 26
    move-object v4, p4

    .line 27
    move-object v5, p5

    .line 28
    invoke-virtual/range {v0 .. v5}, Lׅ/ie;->Y(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    return p1

    .line 33
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 34
    return p1
.end method

.method public final Z()I
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final b()I
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    return v0
.end method

.method public final d0(Landroid/net/Uri;[JIIILjava/lang/StringBuilder;Ljava/lang/StringBuilder;Z)Z
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lׅ/gh1;->Z0()Lׅ/hh1;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    move-object v2, p1

    .line 12
    move-object v3, p2

    .line 13
    move v4, p3

    .line 14
    move v5, p4

    .line 15
    move v6, p5

    .line 16
    move-object/from16 v7, p6

    .line 17
    .line 18
    move-object/from16 v8, p7

    .line 19
    .line 20
    move/from16 v9, p8

    .line 21
    .line 22
    invoke-virtual/range {v1 .. v9}, Lׅ/je1;->d0(Landroid/net/Uri;[JIIILjava/lang/StringBuilder;Ljava/lang/StringBuilder;Z)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    return p1
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "files_forced"

    .line 2
    .line 3
    return-object v0
.end method

.method public final i0()Lׅ/rg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final k()I
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final p0()I
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final Х(Lׅ/ul0;Lׅ/ii1;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method
