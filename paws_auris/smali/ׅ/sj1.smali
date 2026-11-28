.class public final Lׅ/sj1;
.super Lׅ/wi1;
.source "_"


# instance fields
.field public final H:Lׅ/fv0;


# direct methods
.method public constructor <init>(Lׅ/mg1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lׅ/uf1;-><init>(Lׅ/mg1;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lׅ/fv0;

    .line 5
    .line 6
    invoke-direct {p1, p0}, Lׅ/ej1;-><init>(Lׅ/aj1;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lׅ/sj1;->H:Lׅ/fv0;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->O0:Lׅ/ti0;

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
    const v0, 0x7f080976

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final I(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final Q0(Landroid/net/Uri;Lׅ/ft0;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;
    .locals 7

    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v4, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v5, p3

    .line 7
    move-object v6, p4

    .line 8
    invoke-virtual/range {v0 .. v6}, Lׅ/sj1;->X0(Landroid/net/Uri;Lׅ/ft0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    sget-object p1, Lׅ/uf1;->Х:[Ljava/lang/String;

    .line 12
    .line 13
    return-object p1
.end method

.method public final X0(Landroid/net/Uri;Lׅ/ft0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p1, p6, Lׅ/ng1;->А:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 13
    .line 14
    iget-object p2, p6, Lׅ/ng1;->А:Ljava/lang/String;

    .line 15
    .line 16
    invoke-direct {p1, p2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    throw p1

    .line 20
    :cond_1
    :goto_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    const-string v0, "(SELECT * FROM folder_files WHERE "

    .line 23
    .line 24
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sget-object v0, Lׅ/m30;->Р:Lׅ/xu1;

    .line 28
    .line 29
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 30
    .line 31
    if-nez v0, :cond_2

    .line 32
    .line 33
    const-string v0, "folder_files.cue_folder_id IS NULL AND "

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    :cond_2
    const-string v0, "rating>1 ORDER BY rating DESC "

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Lׅ/sj1;->с()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    const v1, 0x7fffffff

    .line 48
    .line 49
    .line 50
    if-eq v0, v1, :cond_3

    .line 51
    .line 52
    const-string v1, " LIMIT "

    .line 53
    .line 54
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    :cond_3
    const-string v0, ") AS folder_files LEFT  JOIN folders ON folders._id=folder_id LEFT JOIN artists ON artists._id=folder_files.artist_id LEFT JOIN albums ON albums._id=folder_files.album_id"

    .line 61
    .line 62
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    sget-object v0, Lׅ/m30;->O:Lׅ/xu1;

    .line 66
    .line 67
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 68
    .line 69
    if-eqz v0, :cond_4

    .line 70
    .line 71
    const-string v0, " LEFT JOIN album_artists ON album_artists._id=folder_files.album_artist_id"

    .line 72
    .line 73
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    :cond_4
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iput-object p1, p2, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 81
    .line 82
    sget-object p1, Lׅ/m30;->f1:Lׅ/xu1;

    .line 83
    .line 84
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 85
    .line 86
    if-eqz p1, :cond_6

    .line 87
    .line 88
    sget-object p1, Lׅ/m30;->с:Lׅ/xu1;

    .line 89
    .line 90
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 91
    .line 92
    if-eqz p1, :cond_5

    .line 93
    .line 94
    sget-object p1, Lׅ/uf1;->y:[Ljava/lang/String;

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_5
    sget-object p1, Lׅ/uf1;->у:[Ljava/lang/String;

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_6
    sget-object p1, Lׅ/m30;->с:Lׅ/xu1;

    .line 101
    .line 102
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 103
    .line 104
    if-eqz p1, :cond_7

    .line 105
    .line 106
    sget-object p1, Lׅ/uf1;->x:[Ljava/lang/String;

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_7
    sget-object p1, Lׅ/uf1;->X:[Ljava/lang/String;

    .line 110
    .line 111
    :goto_1
    invoke-static {p3, p1, p4, p5}, Lׅ/l2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 112
    .line 113
    .line 114
    const/4 p1, 0x5

    .line 115
    invoke-virtual {p0, p1}, Lׅ/uf1;->О(I)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    iput-object p1, p6, Lׅ/ng1;->B:Ljava/lang/String;

    .line 120
    .line 121
    sget-object p1, Lׅ/uf1;->Х:[Ljava/lang/String;

    .line 122
    .line 123
    return-object p1
.end method

.method public final Z()I
    .locals 1

    .line 1
    const v0, 0x7f0100ea

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final a0(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->g0:Lׅ/ti0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/qg0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b()I
    .locals 1

    .line 1
    const/4 v0, 0x5

    .line 2
    return v0
.end method

.method public final c0()Lׅ/ej1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sj1;->H:Lׅ/fv0;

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

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "top_rated"

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 1

    .line 1
    const v0, 0x10000030

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final l0(ZLandroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final q0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->O0:Lׅ/ti0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/qg0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public final r()I
    .locals 1

    .line 1
    const v0, 0x7f0100da

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final z()I
    .locals 1

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    return v0
.end method

.method public final с()I
    .locals 2

    .line 1
    sget-object v0, Lׅ/m30;->g0:Lׅ/ti0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/qg0;->А:I

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public final х(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const-wide/32 v0, 0x10000030

    .line 2
    .line 3
    .line 4
    return-wide v0
.end method
