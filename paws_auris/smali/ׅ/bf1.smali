.class public final Lׅ/bf1;
.super Lׅ/vf1;
.source "_"


# instance fields
.field public final H:Lׅ/af1;

.field public final P:Lׅ/oe1;

.field public final Р:Lׅ/fv0;


# direct methods
.method public constructor <init>(Lׅ/af1;)V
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
    iput-object p1, p0, Lׅ/bf1;->H:Lׅ/af1;

    .line 8
    .line 9
    new-instance p1, Lׅ/fv0;

    .line 10
    .line 11
    invoke-direct {p1, p0}, Lׅ/ej1;-><init>(Lׅ/aj1;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lׅ/bf1;->Р:Lׅ/fv0;

    .line 15
    .line 16
    new-instance p1, Lׅ/oe1;

    .line 17
    .line 18
    invoke-direct {p1, p0}, Lׅ/dj1;-><init>(Lׅ/aj1;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lׅ/bf1;->P:Lׅ/oe1;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->B0:Lׅ/ti0;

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
    sget-object v0, Lׅ/m30;->w:Lׅ/ti0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/qg0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Q0(Landroid/net/Uri;Lׅ/ft0;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lׅ/m30;->O:Lׅ/xu1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    sget-object v0, Lׅ/m30;->о:Lׅ/xu1;

    .line 8
    .line 9
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string v0, ""

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    :goto_0
    const-string v0, " LEFT JOIN album_artists ON album_artists._id=folder_files.album_artist_id"

    .line 18
    .line 19
    :goto_1
    const-string v1, "folder_files INNER JOIN folders ON folders._id=folder_id INNER JOIN albums ON albums._id=folder_files.album_id INNER JOIN multi_artists ON multi_artists.file_id=folder_files._id INNER JOIN artists ON artists._id=folder_files.artist_id"

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p2, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 26
    .line 27
    const-string v0, "multi_artists.artist_id"

    .line 28
    .line 29
    invoke-virtual {p2, v0}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v0, "=?"

    .line 33
    .line 34
    invoke-virtual {p2, v0}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-static {p1}, Lׅ/n12;->у(Landroid/net/Uri;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p3, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    const-string p1, "null cannot be cast to non-null type com.auris.audioplayer.rest.library.RestLibraryEntity.RestLibrarySortable"

    .line 48
    .line 49
    iget-object p2, p0, Lׅ/bf1;->H:Lׅ/af1;

    .line 50
    .line 51
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    sget-object p1, Lׅ/m30;->v:Lׅ/ti0;

    .line 55
    .line 56
    iget p1, p1, Lׅ/qg0;->А:I

    .line 57
    .line 58
    invoke-virtual {p2, p1}, Lׅ/te1;->О(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    sget-object p2, Lׅ/m30;->w:Lׅ/ti0;

    .line 63
    .line 64
    iget p2, p2, Lׅ/qg0;->А:I

    .line 65
    .line 66
    invoke-virtual {p0, p2}, Lׅ/uf1;->О(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    const-string p3, ", "

    .line 71
    .line 72
    invoke-static {p1, p3, p2}, Lׅ/fw1;->у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iput-object p1, p4, Lׅ/ng1;->B:Ljava/lang/String;

    .line 77
    .line 78
    sget-object p1, Lׅ/uf1;->Х:[Ljava/lang/String;

    .line 79
    .line 80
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
    const-string v1, "folder_files INNER JOIN folders ON folders._id=folder_id INNER JOIN albums ON albums._id=folder_files.album_id INNER JOIN multi_artists ON multi_artists.file_id=folder_files._id INNER JOIN artists ON artists._id=folder_files.artist_id"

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
    const-string v0, "multi_artists.artist_id"

    .line 21
    .line 22
    invoke-virtual {p2, v0}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v0, "=? AND "

    .line 26
    .line 27
    invoke-virtual {p2, v0}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-string v0, "albums._id"

    .line 31
    .line 32
    invoke-virtual {p2, v0}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-string v0, "=?"

    .line 36
    .line 37
    invoke-virtual {p2, v0}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const/4 v0, 0x1

    .line 45
    invoke-static {v0, p1}, Lׅ/n12;->y(ILjava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    const/4 v0, 0x3

    .line 56
    invoke-static {v0, p1}, Lׅ/n12;->y(ILjava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p5, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    sget-object p1, Lׅ/m30;->Р:Lׅ/xu1;

    .line 67
    .line 68
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 69
    .line 70
    if-nez p1, :cond_1

    .line 71
    .line 72
    const-string p1, " AND "

    .line 73
    .line 74
    invoke-virtual {p2, p1}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    const-string p1, "folder_files.cue_folder_id IS NULL"

    .line 78
    .line 79
    invoke-virtual {p2, p1}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    :cond_1
    sget-object p1, Lׅ/m30;->f1:Lׅ/xu1;

    .line 83
    .line 84
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 85
    .line 86
    if-eqz p1, :cond_3

    .line 87
    .line 88
    sget-object p1, Lׅ/m30;->с:Lׅ/xu1;

    .line 89
    .line 90
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 91
    .line 92
    if-eqz p1, :cond_2

    .line 93
    .line 94
    sget-object p1, Lׅ/uf1;->y:[Ljava/lang/String;

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_2
    sget-object p1, Lׅ/uf1;->у:[Ljava/lang/String;

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_3
    sget-object p1, Lׅ/m30;->с:Lׅ/xu1;

    .line 101
    .line 102
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 103
    .line 104
    if-eqz p1, :cond_4

    .line 105
    .line 106
    sget-object p1, Lׅ/uf1;->x:[Ljava/lang/String;

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_4
    sget-object p1, Lׅ/uf1;->X:[Ljava/lang/String;

    .line 110
    .line 111
    :goto_1
    invoke-static {p3, p1, p4, p5}, Lׅ/l2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 112
    .line 113
    .line 114
    sget-object p1, Lׅ/m30;->w:Lׅ/ti0;

    .line 115
    .line 116
    iget p1, p1, Lׅ/qg0;->А:I

    .line 117
    .line 118
    invoke-virtual {p0, p1}, Lׅ/uf1;->О(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    iput-object p1, p6, Lׅ/ng1;->B:Ljava/lang/String;

    .line 123
    .line 124
    sget-object p1, Lׅ/uf1;->Х:[Ljava/lang/String;

    .line 125
    .line 126
    return-object p1
.end method

.method public final Z()I
    .locals 1

    .line 1
    const v0, 0x7f0100e1

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final b()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->w:Lׅ/ti0;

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
    iget-object v0, p0, Lׅ/bf1;->Р:Lׅ/fv0;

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
    iget-object v0, p0, Lׅ/bf1;->H:Lׅ/af1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 1

    .line 1
    const v0, 0x100000de

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final q0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->B0:Lׅ/ti0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/qg0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public final t1()Lׅ/qg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ge;->В:Lׅ/mg1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/mg1;->getArtists()Lׅ/ze1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
