.class public final Lׅ/ed1;
.super Lׅ/ke1;
.source "_"

# interfaces
.implements Lׅ/vf1;


# instance fields
.field public final C:Lׅ/dd1;

.field public final o:Lׅ/au0;

.field public final о:Lׅ/cd1;


# direct methods
.method public constructor <init>(Lׅ/bf1;Lׅ/cd1;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lׅ/le1;-><init>(Lׅ/bf1;I)V

    .line 3
    .line 4
    .line 5
    iput-object p2, p0, Lׅ/ed1;->о:Lׅ/cd1;

    .line 6
    .line 7
    new-instance p1, Lׅ/au0;

    .line 8
    .line 9
    invoke-direct {p1, p0}, Lׅ/th1;-><init>(Lׅ/ph1;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lׅ/ed1;->o:Lׅ/au0;

    .line 13
    .line 14
    new-instance p1, Lׅ/dd1;

    .line 15
    .line 16
    invoke-direct {p1, p0}, Lׅ/sh1;-><init>(Lׅ/ph1;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lׅ/ed1;->C:Lׅ/dd1;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final E0()I
    .locals 1

    .line 1
    const v0, 0x7f0800da

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->y0:Lׅ/ci0;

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
    sget-object v0, Lׅ/a20;->G:Lׅ/ci0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/zf0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final O(I)Ljava/lang/String;
    .locals 4

    .line 1
    const/high16 v0, 0x40000000    # 2.0f

    .line 2
    .line 3
    and-int/2addr v0, p1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    const v1, -0x40000001    # -1.9999999f

    .line 10
    .line 11
    .line 12
    and-int/2addr v1, p1

    .line 13
    const/16 v2, 0x8

    .line 14
    .line 15
    if-ne v1, v2, :cond_8

    .line 16
    .line 17
    const-string p1, "album_artist"

    .line 18
    .line 19
    const-string v1, "album_artist_sort"

    .line 20
    .line 21
    const-string v2, "artist"

    .line 22
    .line 23
    const-string v3, "artist_sort"

    .line 24
    .line 25
    if-nez v0, :cond_4

    .line 26
    .line 27
    sget-object v0, Lׅ/a20;->C:Lׅ/mt1;

    .line 28
    .line 29
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 30
    .line 31
    if-nez v0, :cond_2

    .line 32
    .line 33
    sget-object p1, Lׅ/a20;->O:Lׅ/mt1;

    .line 34
    .line 35
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 36
    .line 37
    if-nez p1, :cond_1

    .line 38
    .line 39
    move-object p1, v3

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move-object p1, v2

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    sget-object v0, Lׅ/a20;->O:Lׅ/mt1;

    .line 44
    .line 45
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 46
    .line 47
    if-nez v0, :cond_3

    .line 48
    .line 49
    move-object p1, v1

    .line 50
    :cond_3
    :goto_1
    const-string v0, " COLLATE NOCASE, title_tag COLLATE NOCASE"

    .line 51
    .line 52
    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    return-object p1

    .line 57
    :cond_4
    sget-object v0, Lׅ/a20;->C:Lׅ/mt1;

    .line 58
    .line 59
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 60
    .line 61
    if-nez v0, :cond_6

    .line 62
    .line 63
    sget-object p1, Lׅ/a20;->O:Lׅ/mt1;

    .line 64
    .line 65
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 66
    .line 67
    if-nez p1, :cond_5

    .line 68
    .line 69
    move-object p1, v3

    .line 70
    goto :goto_2

    .line 71
    :cond_5
    move-object p1, v2

    .line 72
    goto :goto_2

    .line 73
    :cond_6
    sget-object v0, Lׅ/a20;->O:Lׅ/mt1;

    .line 74
    .line 75
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 76
    .line 77
    if-nez v0, :cond_7

    .line 78
    .line 79
    move-object p1, v1

    .line 80
    :cond_7
    :goto_2
    const-string v0, " COLLATE NOCASE DESC, title_tag COLLATE NOCASE DESC"

    .line 81
    .line 82
    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    return-object p1

    .line 87
    :cond_8
    invoke-super {p0, p1}, Lׅ/je1;->O(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    return-object p1
.end method

.method public final Q0(Landroid/net/Uri;Lׅ/ls0;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folder_files INNER JOIN folders ON folders._id=folder_id INNER JOIN albums ON albums._id=folder_files.album_id INNER JOIN multi_album_artists ON multi_album_artists.file_id=folder_files._id INNER JOIN album_artists ON album_artists._id=folder_files.album_artist_id LEFT JOIN artists ON artists._id=folder_files.artist_id"

    .line 2
    .line 3
    iput-object v0, p2, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    const-string v0, "multi_album_artists.album_artist_id=?"

    .line 6
    .line 7
    invoke-virtual {p2, v0}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, Lׅ/yy1;->у(Landroid/net/Uri;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p3, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    const-string p1, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity.RestLibrarySortable"

    .line 21
    .line 22
    iget-object p2, p0, Lׅ/ed1;->о:Lׅ/cd1;

    .line 23
    .line 24
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sget-object p1, Lׅ/a20;->F:Lׅ/ci0;

    .line 28
    .line 29
    iget p1, p1, Lׅ/zf0;->А:I

    .line 30
    .line 31
    invoke-virtual {p2, p1}, Lׅ/cd1;->O(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    sget-object p2, Lׅ/a20;->G:Lׅ/ci0;

    .line 36
    .line 37
    iget p2, p2, Lׅ/zf0;->А:I

    .line 38
    .line 39
    invoke-virtual {p0, p2}, Lׅ/ed1;->O(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    const-string p3, ", "

    .line 44
    .line 45
    invoke-static {p1, p3, p2}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p4, Lׅ/cf1;->B:Ljava/lang/String;

    .line 50
    .line 51
    sget-object p1, Lׅ/je1;->K:[Ljava/lang/String;

    .line 52
    .line 53
    return-object p1
.end method

.method public final X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folder_files INNER JOIN folders ON folders._id=folder_id INNER JOIN albums ON albums._id=folder_files.album_id INNER JOIN multi_album_artists ON multi_album_artists.file_id=folder_files._id INNER JOIN album_artists ON album_artists._id=folder_files.album_artist_id LEFT JOIN artists ON artists._id=folder_files.artist_id"

    .line 2
    .line 3
    iput-object v0, p2, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    const-string v0, "multi_album_artists.album_artist_id=? AND albums._id=?"

    .line 6
    .line 7
    invoke-virtual {p2, v0}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-static {v0, p1}, Lׅ/yy1;->y(ILjava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x3

    .line 26
    invoke-static {v0, p1}, Lׅ/yy1;->y(ILjava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p5, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    sget-object p1, Lׅ/a20;->P:Lׅ/mt1;

    .line 37
    .line 38
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 39
    .line 40
    if-nez p1, :cond_0

    .line 41
    .line 42
    const-string p1, " AND "

    .line 43
    .line 44
    invoke-virtual {p2, p1}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const-string p1, "folder_files.cue_folder_id IS NULL"

    .line 48
    .line 49
    invoke-virtual {p2, p1}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    sget-object p1, Lׅ/a20;->g1:Lׅ/mt1;

    .line 53
    .line 54
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 55
    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    sget-object p1, Lׅ/a20;->a:Lׅ/mt1;

    .line 59
    .line 60
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 61
    .line 62
    if-eqz p1, :cond_1

    .line 63
    .line 64
    sget-object p1, Lׅ/je1;->P:[Ljava/lang/String;

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    sget-object p1, Lׅ/je1;->р:[Ljava/lang/String;

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_2
    sget-object p1, Lׅ/a20;->a:Lׅ/mt1;

    .line 71
    .line 72
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 73
    .line 74
    if-eqz p1, :cond_3

    .line 75
    .line 76
    sget-object p1, Lׅ/je1;->О:[Ljava/lang/String;

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_3
    sget-object p1, Lׅ/je1;->p:[Ljava/lang/String;

    .line 80
    .line 81
    :goto_0
    invoke-static {p3, p1, p4, p5}, Lׅ/i2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 82
    .line 83
    .line 84
    sget-object p1, Lׅ/a20;->G:Lׅ/ci0;

    .line 85
    .line 86
    iget p1, p1, Lׅ/zf0;->А:I

    .line 87
    .line 88
    invoke-virtual {p0, p1}, Lׅ/ed1;->O(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    iput-object p1, p6, Lׅ/cf1;->B:Ljava/lang/String;

    .line 93
    .line 94
    sget-object p1, Lׅ/je1;->K:[Ljava/lang/String;

    .line 95
    .line 96
    return-object p1
.end method

.method public final b()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->G:Lׅ/ci0;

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
    iget-object v0, p0, Lׅ/ed1;->o:Lׅ/au0;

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
    iget-object v0, p0, Lׅ/ed1;->о:Lׅ/cd1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 1

    .line 1
    const v0, 0x10000102

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final p0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->y0:Lׅ/ci0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    return v0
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
