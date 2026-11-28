.class public final Lׅ/a51;
.super Lׅ/ic;
.source "_"

# interfaces
.implements Lׅ/c21;


# virtual methods
.method public final bridge synthetic I(Ljava/lang/Object;Lׅ/ld;)V
    .locals 0

    .line 1
    check-cast p1, Lׅ/nk0;

    .line 2
    .line 3
    check-cast p2, Lׅ/tc;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lׅ/a51;->L0(Lׅ/nk0;Lׅ/tc;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final L0(Lׅ/nk0;Lׅ/tc;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/ic;->L0(Lׅ/nk0;Lׅ/tc;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f04006b

    .line 5
    .line 6
    .line 7
    iput p1, p2, Lׅ/ld;->А:I

    .line 8
    .line 9
    const/4 p1, 0x5

    .line 10
    iput p1, p2, Lׅ/tc;->H:I

    .line 11
    .line 12
    return-void
.end method

.method public final bridge synthetic P(Ljava/lang/Object;)Lׅ/md;
    .locals 0

    .line 1
    check-cast p1, Lׅ/nk0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/a51;->R0()Lׅ/gc;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final R0()Lׅ/gc;
    .locals 5

    .line 1
    new-instance v0, Lׅ/gc;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 4
    .line 5
    invoke-interface {v1}, Lׅ/g21;->getViewCache()Lׅ/u62;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 10
    .line 11
    iget-object v3, p0, Lׅ/sd;->X:Lׅ/j;

    .line 12
    .line 13
    iget-object v4, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 14
    .line 15
    invoke-direct {v0, v4, v1, v2, v3}, Lׅ/md;-><init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public final V(Lׅ/ae1;ILandroid/net/Uri;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lׅ/sd;->V(Lׅ/ae1;ILandroid/net/Uri;)Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    if-nez p2, :cond_1

    .line 6
    .line 7
    invoke-interface {p1}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0}, Lׅ/sd;->с()Lׅ/rg1;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return p1

    .line 24
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 25
    return p1
.end method

.method public final c(Z[J)Lcom/maxmpz/audioplayer/rest/library/UriAndIds;
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/sd;->c(Z[J)Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    sget-object v0, Lׅ/p20;->Z:Lׅ/mt1;

    .line 6
    .line 7
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    if-eqz p2, :cond_1

    .line 12
    .line 13
    iget-object v0, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 14
    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 18
    .line 19
    const v1, 0x7f0801fe

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const-string v1, "dialog_neutral_button"

    .line 27
    .line 28
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-object p2

    .line 32
    :cond_0
    const-string p1, "force_files_deletion"

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    invoke-virtual {v0, p1, v1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-object p2
.end method

.method public final e(I)Landroid/net/Uri;
    .locals 8

    .line 1
    if-ltz p1, :cond_3

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/sd;->P:Lׅ/md;

    .line 4
    .line 5
    check-cast v0, Lׅ/gc;

    .line 6
    .line 7
    iget v1, v0, Lׅ/a61;->x:I

    .line 8
    .line 9
    if-lt p1, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, v0, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    const/4 v1, 0x0

    .line 25
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 26
    .line 27
    .line 28
    move-result-wide v3

    .line 29
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 30
    .line 31
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 32
    .line 33
    const-string v1, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity.RestLibraryCategoryWithFilesEntity"

    .line 34
    .line 35
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    move-object v2, v0

    .line 39
    check-cast v2, Lׅ/qf1;

    .line 40
    .line 41
    const-wide/16 v5, 0x0

    .line 42
    .line 43
    move v7, p1

    .line 44
    invoke-interface/range {v2 .. v7}, Lׅ/qf1;->N(JJI)Landroid/net/Uri$Builder;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    return-object p1

    .line 53
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 54
    return-object p1
.end method

.method public final m([I)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const v1, 0x7f0400be

    .line 3
    .line 4
    .line 5
    aput v1, p1, v0

    .line 6
    .line 7
    const v0, 0x7f0d013c

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    aput v0, p1, v1

    .line 12
    .line 13
    return v1
.end method

.method public final p(IZ)Lׅ/sd;
    .locals 1

    .line 1
    new-instance v0, Lׅ/a51;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lׅ/pd;-><init>(Lׅ/pd;IZ)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final s()I
    .locals 1

    .line 1
    const v0, 0x7f040094

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final t([I)Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final Н(I)Lׅ/kl0;
    .locals 8

    .line 1
    const/4 v0, 0x7

    .line 2
    new-array v2, v0, [Ljava/lang/String;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    :goto_0
    const-string v4, "NULL"

    .line 7
    .line 8
    if-ge v3, v0, :cond_0

    .line 9
    .line 10
    aput-object v4, v2, v3

    .line 11
    .line 12
    add-int/lit8 v3, v3, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 16
    .line 17
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 18
    .line 19
    const-string v3, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestPlaylists"

    .line 20
    .line 21
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    check-cast v0, Lׅ/gh1;

    .line 25
    .line 26
    const-string v0, "playlists._id"

    .line 27
    .line 28
    aput-object v0, v2, v1

    .line 29
    .line 30
    const-string v0, "playlists.playlist"

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    aput-object v0, v2, v1

    .line 34
    .line 35
    const/4 v0, 0x2

    .line 36
    aput-object v4, v2, v0

    .line 37
    .line 38
    const/4 v0, 0x3

    .line 39
    const-string v1, "playlists.num_files||\'  |  \'||playlists.dur_meta"

    .line 40
    .line 41
    aput-object v1, v2, v0

    .line 42
    .line 43
    const/4 v0, 0x4

    .line 44
    const-string v1, "playlists.playlist_path IS NOT NULL AS _is_file"

    .line 45
    .line 46
    aput-object v1, v2, v0

    .line 47
    .line 48
    const/4 v0, 0x5

    .line 49
    const-string v1, "playlists.keep_list_pos"

    .line 50
    .line 51
    aput-object v1, v2, v0

    .line 52
    .line 53
    const/4 v0, 0x6

    .line 54
    const-string v1, "playlists.keep_track_pos"

    .line 55
    .line 56
    aput-object v1, v2, v0

    .line 57
    .line 58
    new-instance v1, Lׅ/hc;

    .line 59
    .line 60
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 61
    .line 62
    iget-object v3, v0, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 63
    .line 64
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 65
    .line 66
    invoke-interface {v0}, Lׅ/g21;->C0()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    invoke-virtual {p0, v2}, Lׅ/pd;->C0([Ljava/lang/String;)I

    .line 71
    .line 72
    .line 73
    move-result v7

    .line 74
    const/4 v4, 0x0

    .line 75
    move v5, p1

    .line 76
    invoke-direct/range {v1 .. v7}, Lׅ/kl0;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    return-object v1
.end method
