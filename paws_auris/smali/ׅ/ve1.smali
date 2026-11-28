.class public final Lׅ/ve1;
.super Lׅ/wf1;
.source "_"


# instance fields
.field public final H:Lׅ/ue1;

.field public final P:Lׅ/oe1;

.field public final Р:Lׅ/fv0;


# direct methods
.method public constructor <init>(Lׅ/ue1;)V
    .locals 2

    .line 1
    iget-object v0, p1, Lׅ/ge;->В:Lׅ/mg1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, v0, v1}, Lׅ/wf1;-><init>(Lׅ/mg1;I)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lׅ/ve1;->H:Lׅ/ue1;

    .line 8
    .line 9
    new-instance p1, Lׅ/fv0;

    .line 10
    .line 11
    invoke-direct {p1, p0}, Lׅ/ej1;-><init>(Lׅ/aj1;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lׅ/ve1;->Р:Lׅ/fv0;

    .line 15
    .line 16
    new-instance p1, Lׅ/oe1;

    .line 17
    .line 18
    invoke-direct {p1, p0}, Lׅ/dj1;-><init>(Lׅ/aj1;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lׅ/ve1;->P:Lׅ/oe1;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->t0:Lׅ/ti0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/qg0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final F0()I
    .locals 1

    .line 1
    const v0, 0x7f080079

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final I(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->I:Lׅ/ti0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/qg0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Q0(Landroid/net/Uri;Lׅ/ft0;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p1, Lׅ/m30;->O:Lׅ/xu1;

    .line 2
    .line 3
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 4
    .line 5
    if-nez p1, :cond_1

    .line 6
    .line 7
    sget-object p1, Lׅ/m30;->о:Lׅ/xu1;

    .line 8
    .line 9
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string p1, ""

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    :goto_0
    const-string p1, " LEFT JOIN album_artists ON album_artists._id=folder_files.album_artist_id"

    .line 18
    .line 19
    :goto_1
    const-string p3, "folder_files INNER JOIN artist_albums ON artist_albums.artist_id=folder_files.artist_id AND artist_albums.album_id=folder_files.album_id INNER JOIN folders ON folders._id=folder_id INNER JOIN albums ON albums._id=folder_files.album_id INNER JOIN artists ON artists._id=folder_files.artist_id"

    .line 20
    .line 21
    invoke-virtual {p3, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p2, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 26
    .line 27
    const-string p1, "null cannot be cast to non-null type com.auris.audioplayer.rest.library.RestLibraryEntity.RestLibrarySortable"

    .line 28
    .line 29
    iget-object p2, p0, Lׅ/ve1;->H:Lׅ/ue1;

    .line 30
    .line 31
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    sget-object p1, Lׅ/m30;->G:Lׅ/ti0;

    .line 35
    .line 36
    iget p1, p1, Lׅ/qg0;->А:I

    .line 37
    .line 38
    invoke-virtual {p2, p1}, Lׅ/te1;->О(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    sget-object p2, Lׅ/m30;->I:Lׅ/ti0;

    .line 43
    .line 44
    iget p2, p2, Lׅ/qg0;->А:I

    .line 45
    .line 46
    invoke-virtual {p0, p2}, Lׅ/uf1;->О(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    const-string p3, ", "

    .line 51
    .line 52
    invoke-static {p1, p3, p2}, Lׅ/fw1;->у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iput-object p1, p4, Lׅ/ng1;->B:Ljava/lang/String;

    .line 57
    .line 58
    sget-object p1, Lׅ/uf1;->Х:[Ljava/lang/String;

    .line 59
    .line 60
    return-object p1
.end method

.method public final X0(Landroid/net/Uri;Lׅ/ft0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lׅ/m30;->O:Lׅ/xu1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/ih;->А:Z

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
    const-string v1, "folder_files INNER JOIN artist_albums ON artist_albums.artist_id=folder_files.artist_id AND artist_albums.album_id=folder_files.album_id INNER JOIN folders ON folders._id=folder_id INNER JOIN albums ON albums._id=folder_files.album_id INNER JOIN artists ON artists._id=folder_files.artist_id"

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p2, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 19
    .line 20
    sget-object v0, Lׅ/m30;->Р:Lׅ/xu1;

    .line 21
    .line 22
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 23
    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    const-string v0, "folder_files.cue_folder_id IS NULL AND "

    .line 27
    .line 28
    invoke-virtual {p2, v0}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    const-string v0, "artist_albums._id=?"

    .line 32
    .line 33
    invoke-virtual {p2, v0}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p1}, Lׅ/n12;->у(Landroid/net/Uri;)Ljava/lang/String;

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
    sget-object p1, Lׅ/m30;->f1:Lׅ/xu1;

    .line 47
    .line 48
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 49
    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    sget-object p1, Lׅ/m30;->с:Lׅ/xu1;

    .line 53
    .line 54
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 55
    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    sget-object p1, Lׅ/uf1;->y:[Ljava/lang/String;

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    sget-object p1, Lׅ/uf1;->у:[Ljava/lang/String;

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_3
    sget-object p1, Lׅ/m30;->с:Lׅ/xu1;

    .line 65
    .line 66
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 67
    .line 68
    if-eqz p1, :cond_4

    .line 69
    .line 70
    sget-object p1, Lׅ/uf1;->x:[Ljava/lang/String;

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_4
    sget-object p1, Lׅ/uf1;->X:[Ljava/lang/String;

    .line 74
    .line 75
    :goto_1
    invoke-static {p3, p1, p4, p5}, Lׅ/l2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 76
    .line 77
    .line 78
    sget-object p1, Lׅ/m30;->I:Lׅ/ti0;

    .line 79
    .line 80
    iget p1, p1, Lׅ/qg0;->А:I

    .line 81
    .line 82
    invoke-virtual {p0, p1}, Lׅ/uf1;->О(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    iput-object p1, p6, Lׅ/ng1;->B:Ljava/lang/String;

    .line 87
    .line 88
    sget-object p1, Lׅ/uf1;->Х:[Ljava/lang/String;

    .line 89
    .line 90
    return-object p1
.end method

.method public final Z()I
    .locals 1

    .line 1
    const v0, 0x7f0100e4

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final b()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->I:Lׅ/ti0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/qg0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public final c0()Lׅ/ej1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ve1;->Р:Lׅ/fv0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e0(Lׅ/yf0;Lׅ/tj1;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p1, p0, p2}, Lׅ/yf0;->o(Lׅ/tf1;Ljava/lang/Object;)Lׅ/tj1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final j0()Lׅ/ci1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ve1;->H:Lׅ/ue1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 1

    .line 1
    const v0, 0x100000fc

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final q0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->t0:Lׅ/ti0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/qg0;->А:I

    .line 4
    .line 5
    return v0
.end method
