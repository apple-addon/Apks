.class public final Lׅ/fd1;
.super Lׅ/me1;
.source "_"

# interfaces
.implements Lׅ/vf1;
.implements Lׅ/lf1;
.implements Lׅ/fg1;


# instance fields
.field public final O:Lׅ/ad1;

.field public final o:Lׅ/dd1;

.field public final о:Lׅ/au0;


# direct methods
.method public constructor <init>(Lׅ/bf1;Lׅ/ad1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lׅ/je1;-><init>(Lׅ/bf1;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lׅ/fd1;->O:Lׅ/ad1;

    .line 5
    .line 6
    new-instance p1, Lׅ/au0;

    .line 7
    .line 8
    invoke-direct {p1, p0}, Lׅ/th1;-><init>(Lׅ/ph1;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/fd1;->о:Lׅ/au0;

    .line 12
    .line 13
    new-instance p1, Lׅ/dd1;

    .line 14
    .line 15
    invoke-direct {p1, p0}, Lׅ/sh1;-><init>(Lׅ/ph1;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lׅ/fd1;->o:Lׅ/dd1;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final E0()I
    .locals 1

    .line 1
    const v0, 0x7f080053

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->w0:Lׅ/ci0;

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
    sget-object v0, Lׅ/a20;->E:Lׅ/ci0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/zf0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Q0(Landroid/net/Uri;Lׅ/ls0;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "folder_files INNER JOIN folders ON folders._id=folder_id INNER JOIN albums ON albums._id=folder_files.album_id INNER JOIN artists ON artists._id=folder_files.artist_id INNER JOIN album_artists ON album_artists._id=multi_album_artists.album_artist_id INNER JOIN multi_album_artists ON multi_album_artists.file_id=folder_files._id"

    .line 2
    .line 3
    iput-object p1, p2, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object p1, p0, Lׅ/fd1;->O:Lׅ/ad1;

    .line 6
    .line 7
    const-string p2, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity.RestLibrarySortable"

    .line 8
    .line 9
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sget-object p1, Lׅ/a20;->D:Lׅ/ci0;

    .line 13
    .line 14
    iget p1, p1, Lׅ/zf0;->А:I

    .line 15
    .line 16
    invoke-static {p1}, Lׅ/mr;->h(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget-object p2, Lׅ/a20;->E:Lׅ/ci0;

    .line 21
    .line 22
    iget p2, p2, Lׅ/zf0;->А:I

    .line 23
    .line 24
    invoke-virtual {p0, p2}, Lׅ/je1;->O(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    const-string p3, ", "

    .line 29
    .line 30
    invoke-static {p1, p3, p2}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p4, Lׅ/cf1;->B:Ljava/lang/String;

    .line 35
    .line 36
    sget-object p1, Lׅ/je1;->K:[Ljava/lang/String;

    .line 37
    .line 38
    return-object p1
.end method

.method public final X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {p1}, Lׅ/yy1;->у(Landroid/net/Uri;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "folder_files INNER JOIN folders ON folders._id=folder_id INNER JOIN albums ON albums._id=folder_files.album_id INNER JOIN multi_artists ON multi_artists.file_id=folder_files._id INNER JOIN artists ON artists._id=folder_files.artist_id INNER JOIN multi_album_artists ON multi_album_artists.file_id=folder_files._id INNER JOIN album_artists ON album_artists._id=folder_files.album_artist_id"

    .line 6
    .line 7
    iput-object v0, p2, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 8
    .line 9
    sget-object v0, Lׅ/a20;->P:Lׅ/mt1;

    .line 10
    .line 11
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const-string v0, "folder_files.cue_folder_id IS NULL AND "

    .line 16
    .line 17
    invoke-virtual {p2, v0}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    const-string v0, "multi_album_artists.album_artist_id=?"

    .line 21
    .line 22
    invoke-virtual {p2, v0}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p5, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    sget-object p1, Lׅ/a20;->g1:Lׅ/mt1;

    .line 32
    .line 33
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 34
    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    sget-object p1, Lׅ/a20;->a:Lׅ/mt1;

    .line 38
    .line 39
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 40
    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    sget-object p1, Lׅ/je1;->P:[Ljava/lang/String;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    sget-object p1, Lׅ/je1;->р:[Ljava/lang/String;

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    sget-object p1, Lׅ/a20;->a:Lׅ/mt1;

    .line 50
    .line 51
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 52
    .line 53
    if-eqz p1, :cond_3

    .line 54
    .line 55
    sget-object p1, Lׅ/je1;->О:[Ljava/lang/String;

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_3
    sget-object p1, Lׅ/je1;->p:[Ljava/lang/String;

    .line 59
    .line 60
    :goto_0
    invoke-static {p3, p1, p4, p5}, Lׅ/i2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 61
    .line 62
    .line 63
    const-string p1, "folder_files._id"

    .line 64
    .line 65
    iput-object p1, p6, Lׅ/cf1;->В:Ljava/lang/String;

    .line 66
    .line 67
    sget-object p1, Lׅ/a20;->E:Lׅ/ci0;

    .line 68
    .line 69
    iget p1, p1, Lׅ/zf0;->А:I

    .line 70
    .line 71
    invoke-virtual {p0, p1}, Lׅ/je1;->O(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iput-object p1, p6, Lׅ/cf1;->B:Ljava/lang/String;

    .line 76
    .line 77
    sget-object p1, Lׅ/je1;->K:[Ljava/lang/String;

    .line 78
    .line 79
    return-object p1
.end method

.method public final Z()I
    .locals 1

    .line 1
    const v0, 0x7f0100e3

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final b()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->E:Lׅ/ci0;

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
    iget-object v0, p0, Lׅ/fd1;->о:Lׅ/au0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f1()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->C:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    sget-object v0, Lׅ/a20;->b:Lׅ/mt1;

    .line 8
    .line 9
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const-string v0, "CASE folder_files.album_id WHEN 1000 THEN artist ELSE artist||\' - \'||album END"

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    const-string v0, "artist||\' - \'||album"

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_1
    sget-object v0, Lׅ/a20;->b:Lׅ/mt1;

    .line 20
    .line 21
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    const-string v0, "CASE folder_files.album_id WHEN 1000 THEN album_artist ELSE album_artist||\' - \'||album END"

    .line 26
    .line 27
    return-object v0

    .line 28
    :cond_2
    const-string v0, "album_artist||\' - \'||album"

    .line 29
    .line 30
    return-object v0
.end method

.method public final i0()Lׅ/rg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/fd1;->O:Lׅ/ad1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 1

    .line 1
    const v0, 0x1000020a

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final l1()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "track_tag"

    .line 2
    .line 3
    return-object v0
.end method

.method public final p0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->w0:Lׅ/ci0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public final u1()Lׅ/ff1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/bf1;->getAlbumArtists()Lׅ/ad1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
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

.method public final о(Landroid/net/Uri;)Landroid/net/Uri;
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0, p1}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 3
    .line 4
    .line 5
    move-result-wide v0

    .line 6
    iget-object p1, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 7
    .line 8
    invoke-virtual {p1}, Lׅ/bf1;->getAlbumArtists()Lׅ/ad1;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-virtual {p1, v2, v0, v1}, Lׅ/ad1;->a(IJ)Landroid/net/Uri$Builder;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method
