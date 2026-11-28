.class public final Lׅ/xe1;
.super Lׅ/me1;
.source "_"

# interfaces
.implements Lׅ/lf1;
.implements Lׅ/fg1;


# static fields
.field public static final C:[Ljava/lang/String;


# instance fields
.field public final O:Lׅ/ue1;

.field public final o:Lׅ/dd1;

.field public final о:Lׅ/au0;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    const-string v5, "folder_files._id"

    .line 2
    .line 3
    const-string v6, "file_type"

    .line 4
    .line 5
    const-string v0, "folder_files._id"

    .line 6
    .line 7
    const-string v1, "COALESCE(folder_files.file_path,path||folder_files.name,folder_files.name)"

    .line 8
    .line 9
    const-string v2, "folders.is_cue"

    .line 10
    .line 11
    const-string v3, "cue_folder_id"

    .line 12
    .line 13
    const-string v4, "folders._id"

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, [Ljava/lang/String;

    .line 24
    .line 25
    sput-object v0, Lׅ/xe1;->C:[Ljava/lang/String;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    aget-object v2, v0, v1

    .line 29
    .line 30
    const-string v3, "DISTINCT "

    .line 31
    .line 32
    invoke-static {v3, v2}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    aput-object v2, v0, v1

    .line 37
    .line 38
    return-void
.end method

.method public constructor <init>(Lׅ/bf1;Lׅ/ue1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lׅ/je1;-><init>(Lׅ/bf1;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lׅ/xe1;->O:Lׅ/ue1;

    .line 5
    .line 6
    new-instance p1, Lׅ/au0;

    .line 7
    .line 8
    invoke-direct {p1, p0}, Lׅ/th1;-><init>(Lׅ/ph1;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/xe1;->о:Lׅ/au0;

    .line 12
    .line 13
    new-instance p1, Lׅ/dd1;

    .line 14
    .line 15
    invoke-direct {p1, p0}, Lׅ/sh1;-><init>(Lׅ/ph1;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lׅ/xe1;->o:Lׅ/dd1;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final E0()I
    .locals 1

    .line 1
    const v0, 0x7f080058

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->E0:Lׅ/ci0;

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
    sget-object v0, Lׅ/a20;->M:Lׅ/ci0;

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
    sget-object p1, Lׅ/a20;->о:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const-string p1, " LEFT JOIN album_artists ON album_artists._id=folder_files.album_artist_id"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string p1, ""

    .line 11
    .line 12
    :goto_0
    const-string p3, "genre_entries INNER JOIN genres ON genres._id=genre_entries.genre_id  INNER JOIN folder_files ON folder_files._id=genre_entries.folder_file_id  INNER JOIN folders ON folders._id=folder_files.folder_id  LEFT JOIN albums ON albums._id=folder_files.album_id LEFT JOIN artists ON artists._id=folder_files.artist_id"

    .line 13
    .line 14
    invoke-virtual {p3, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p2, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 19
    .line 20
    iget-object p1, p0, Lׅ/xe1;->O:Lׅ/ue1;

    .line 21
    .line 22
    const-string p2, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity.RestLibrarySortable"

    .line 23
    .line 24
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sget-object p1, Lׅ/a20;->L:Lׅ/ci0;

    .line 28
    .line 29
    iget p1, p1, Lׅ/zf0;->А:I

    .line 30
    .line 31
    invoke-static {p1}, Lׅ/sa0;->В(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    sget-object p2, Lׅ/a20;->M:Lׅ/ci0;

    .line 36
    .line 37
    iget p2, p2, Lׅ/zf0;->А:I

    .line 38
    .line 39
    invoke-virtual {p0, p2}, Lׅ/je1;->O(I)Ljava/lang/String;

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
    .locals 2

    .line 1
    sget-object v0, Lׅ/a20;->о:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, " LEFT JOIN album_artists ON album_artists._id=folder_files.album_artist_id"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v0, ""

    .line 11
    .line 12
    :goto_0
    const-string v1, "genre_entries INNER JOIN folder_files ON folder_files._id=folder_file_id INNER JOIN folders ON folders._id=folder_files.folder_id  LEFT JOIN albums ON albums._id=folder_files.album_id LEFT JOIN artists ON artists._id=folder_files.artist_id"

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p2, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 19
    .line 20
    sget-object v0, Lׅ/a20;->P:Lׅ/mt1;

    .line 21
    .line 22
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 23
    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    const-string v0, "folder_files.cue_folder_id IS NULL AND "

    .line 27
    .line 28
    invoke-virtual {p2, v0}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    const-string v0, "genre_id=?"

    .line 32
    .line 33
    invoke-virtual {p2, v0}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p1}, Lׅ/yy1;->у(Landroid/net/Uri;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p5, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    sget-object p1, Lׅ/a20;->g1:Lׅ/mt1;

    .line 47
    .line 48
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 49
    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    sget-object p1, Lׅ/a20;->a:Lׅ/mt1;

    .line 53
    .line 54
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 55
    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    sget-object p1, Lׅ/je1;->P:[Ljava/lang/String;

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    sget-object p1, Lׅ/je1;->р:[Ljava/lang/String;

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_3
    sget-object p1, Lׅ/a20;->a:Lׅ/mt1;

    .line 65
    .line 66
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 67
    .line 68
    if-eqz p1, :cond_4

    .line 69
    .line 70
    sget-object p1, Lׅ/je1;->Р:[Ljava/lang/String;

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_4
    sget-object p1, Lׅ/je1;->H:[Ljava/lang/String;

    .line 74
    .line 75
    :goto_1
    invoke-static {p3, p1, p4, p5}, Lׅ/i2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 76
    .line 77
    .line 78
    sget-object p1, Lׅ/a20;->M:Lׅ/ci0;

    .line 79
    .line 80
    iget p1, p1, Lׅ/zf0;->А:I

    .line 81
    .line 82
    invoke-virtual {p0, p1}, Lׅ/je1;->O(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    iput-object p1, p6, Lׅ/cf1;->B:Ljava/lang/String;

    .line 87
    .line 88
    sget-object p1, Lׅ/je1;->K:[Ljava/lang/String;

    .line 89
    .line 90
    return-object p1
.end method

.method public final Z()I
    .locals 1

    .line 1
    const v0, 0x7f0100e7

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final b()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->M:Lׅ/ci0;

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
    iget-object v0, p0, Lׅ/xe1;->о:Lׅ/au0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h()[Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lׅ/xe1;->C:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i0()Lׅ/rg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/xe1;->O:Lׅ/ue1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 1

    .line 1
    const v0, 0x10000142

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final p0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->E0:Lׅ/ci0;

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
    invoke-virtual {p1}, Lׅ/bf1;->getGenres()Lׅ/ue1;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-virtual {p1, v2, v0, v1}, Lׅ/he;->a(IJ)Landroid/net/Uri$Builder;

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
