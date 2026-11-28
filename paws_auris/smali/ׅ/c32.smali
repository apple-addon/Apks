.class public final Lׅ/c32;
.super Lׅ/g32;
.source "_"

# interfaces
.implements Lׅ/c31;
.implements Lׅ/y21;
.implements Lׅ/b31;
.implements Lׅ/f31;
.implements Lׅ/x21;


# instance fields
.field public n:Z


# virtual methods
.method public final P0(Lׅ/hl0;Lׅ/em0;IIZ)V
    .locals 6

    .line 1
    move-object v2, p2

    .line 2
    check-cast v2, Lׅ/qd;

    .line 3
    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move v3, p3

    .line 7
    move v4, p4

    .line 8
    move v5, p5

    .line 9
    invoke-super/range {v0 .. v5}, Lׅ/pd;->P0(Lׅ/hl0;Lׅ/em0;IIZ)V

    .line 10
    .line 11
    .line 12
    iget-object p1, v0, Lׅ/sd;->H:Lׅ/tj1;

    .line 13
    .line 14
    iget-object p1, p1, Lׅ/tj1;->В:Lׅ/ci1;

    .line 15
    .line 16
    invoke-interface {p1}, Lׅ/lf1;->j0()Lׅ/ci1;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    instance-of p1, p1, Lׅ/tg1;

    .line 21
    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    const p1, 0x7f0d027d

    .line 25
    .line 26
    .line 27
    iput p1, v0, Lׅ/pd;->h:I

    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final U0()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final W0()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/sd;->О:Lׅ/em0;

    .line 2
    .line 3
    instance-of v1, v0, Lׅ/d32;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lׅ/d32;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v2, v0, Lׅ/d32;->с:Ljava/lang/String;

    .line 15
    .line 16
    iget-boolean v0, v0, Lׅ/d32;->c:Z

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 23
    .line 24
    const v3, 0x7f0d015c

    .line 25
    .line 26
    .line 27
    invoke-static {v0, v3}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-instance v3, Lׅ/j41;

    .line 32
    .line 33
    invoke-direct {v3, v2, v2}, Lׅ/j41;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const v2, 0x7f0d0042

    .line 37
    .line 38
    .line 39
    invoke-interface {v0, v2, v1, v1, v3}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    const/4 v0, 0x1

    .line 43
    return v0

    .line 44
    :cond_1
    return v1
.end method

.method public final X0()V
    .locals 8

    .line 1
    iget-boolean v0, p0, Lׅ/c32;->n:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/tj1;->В:Lׅ/ci1;

    .line 8
    .line 9
    instance-of v0, v0, Lׅ/si1;

    .line 10
    .line 11
    if-eqz v0, :cond_3

    .line 12
    .line 13
    iget-object v0, p0, Lׅ/sd;->О:Lׅ/em0;

    .line 14
    .line 15
    check-cast v0, Lׅ/qd;

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    :cond_0
    move-object v3, p0

    .line 20
    goto :goto_2

    .line 21
    :cond_1
    instance-of v1, v0, Lׅ/d32;

    .line 22
    .line 23
    if-eqz v1, :cond_3

    .line 24
    .line 25
    check-cast v0, Lׅ/d32;

    .line 26
    .line 27
    iget-object v0, v0, Lׅ/d32;->с:Ljava/lang/String;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    iget-object v0, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 39
    .line 40
    const v1, 0x7f0d0037

    .line 41
    .line 42
    .line 43
    invoke-static {v0, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 48
    .line 49
    iget-object v7, v0, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 50
    .line 51
    const v4, 0x7f0d0067

    .line 52
    .line 53
    .line 54
    const/4 v5, 0x0

    .line 55
    const/4 v6, 0x0

    .line 56
    move-object v3, p0

    .line 57
    invoke-interface/range {v2 .. v7}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    :goto_0
    move-object v3, p0

    .line 62
    :goto_1
    const/4 v0, 0x0

    .line 63
    iput-boolean v0, v3, Lׅ/c32;->n:Z

    .line 64
    .line 65
    :goto_2
    return-void
.end method

.method public final a0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/c32;->X0()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Lׅ/sd;->a0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final c()I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/pd;->j:Landroid/net/Uri;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const v0, 0x7f040073

    .line 6
    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 10
    .line 11
    iget-object v0, v0, Lׅ/tj1;->В:Lׅ/ci1;

    .line 12
    .line 13
    invoke-interface {v0}, Lׅ/lf1;->j0()Lׅ/ci1;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Lׅ/lf1;->j0()Lׅ/ci1;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v1, p0, Lׅ/sd;->K:Lׅ/mg1;

    .line 22
    .line 23
    invoke-interface {v0, v1}, Lׅ/ci1;->q(Lׅ/ci1;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    const v0, 0x7f04007b

    .line 30
    .line 31
    .line 32
    return v0

    .line 33
    :cond_1
    const v0, 0x7f040068

    .line 34
    .line 35
    .line 36
    return v0
.end method

.method public final d()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/tj1;->В:Lׅ/ci1;

    .line 4
    .line 5
    invoke-interface {v0}, Lׅ/lf1;->j0()Lׅ/ci1;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lׅ/ci1;->H()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final e()I
    .locals 1

    .line 1
    const v0, 0x7f0d0140

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final e0(Lׅ/em0;)Z
    .locals 2

    .line 1
    check-cast p1, Lׅ/qd;

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/pd;->j:Landroid/net/Uri;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/g32;->k:Lׅ/bh1;

    .line 9
    .line 10
    instance-of v0, v0, Lׅ/vg1;

    .line 11
    .line 12
    iget-object p1, p1, Lׅ/em0;->Н:Landroid/database/Cursor;

    .line 13
    .line 14
    if-eqz p1, :cond_4

    .line 15
    .line 16
    iget-object v1, p0, Lׅ/sd;->P:Lׅ/md;

    .line 17
    .line 18
    if-eqz v0, :cond_3

    .line 19
    .line 20
    const/4 v0, 0x4

    .line 21
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_2

    .line 32
    .line 33
    :cond_1
    invoke-virtual {p0}, Lׅ/pd;->H0()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    :cond_2
    check-cast v1, Lׅ/a32;

    .line 38
    .line 39
    iget-object v0, v1, Lׅ/md;->O:Lׅ/ld;

    .line 40
    .line 41
    check-cast v0, Lׅ/tc;

    .line 42
    .line 43
    iput-object p1, v0, Lׅ/ld;->x:Ljava/lang/String;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_3
    check-cast v1, Lׅ/a32;

    .line 47
    .line 48
    invoke-virtual {p0}, Lׅ/pd;->H0()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iget-object v0, v1, Lׅ/md;->O:Lׅ/ld;

    .line 53
    .line 54
    check-cast v0, Lׅ/tc;

    .line 55
    .line 56
    iput-object p1, v0, Lׅ/ld;->x:Ljava/lang/String;

    .line 57
    .line 58
    :cond_4
    :goto_0
    const/4 p1, 0x1

    .line 59
    return p1
.end method

.method public final j0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/c32;->X0()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Lׅ/sd;->j0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final p(IZ)Lׅ/sd;
    .locals 1

    .line 1
    new-instance v0, Lׅ/c32;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lׅ/g32;-><init>(Lׅ/g32;IZ)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final t()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/c32;->W0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const v0, 0x7f040093

    .line 10
    .line 11
    .line 12
    return v0
.end method

.method public final Н(I)Lׅ/em0;
    .locals 13

    .line 1
    invoke-virtual {p0}, Lׅ/g32;->T0()[Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    invoke-virtual {p0, v1}, Lׅ/g32;->D0([Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result v6

    .line 9
    iget-object v8, p0, Lׅ/g32;->k:Lׅ/bh1;

    .line 10
    .line 11
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    instance-of v9, v8, Lׅ/jh1;

    .line 15
    .line 16
    instance-of v0, v8, Lׅ/ri1;

    .line 17
    .line 18
    const/4 v10, 0x4

    .line 19
    const/4 v11, 0x2

    .line 20
    iget-object v2, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 21
    .line 22
    const/4 v12, 0x1

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    new-instance v0, Lׅ/d32;

    .line 26
    .line 27
    iget-object v3, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 28
    .line 29
    iget-object v3, v3, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 30
    .line 31
    invoke-interface {v2}, Lׅ/h31;->B0()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    const/4 v7, -0x1

    .line 36
    move-object v2, v3

    .line 37
    const/4 v3, 0x1

    .line 38
    move v4, p1

    .line 39
    invoke-direct/range {v0 .. v7}, Lׅ/qd;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;II)V

    .line 40
    .line 41
    .line 42
    iput-boolean v12, v0, Lׅ/em0;->P:Z

    .line 43
    .line 44
    if-eqz v9, :cond_0

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/4 v11, 0x1

    .line 48
    :goto_0
    invoke-static {v8, v11}, Lׅ/pd;->z0(Lׅ/ci1;I)[Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iput-object p1, v0, Lׅ/em0;->K:[Ljava/lang/String;

    .line 53
    .line 54
    const-string v2, "playlists.playlist_path"

    .line 55
    .line 56
    aput-object v2, p1, v10

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_1
    move v4, p1

    .line 60
    new-instance v0, Lׅ/qd;

    .line 61
    .line 62
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 63
    .line 64
    iget-object p1, p1, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 65
    .line 66
    invoke-interface {v2}, Lׅ/h31;->B0()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    const/4 v7, -0x1

    .line 71
    const/4 v3, 0x1

    .line 72
    move-object v2, p1

    .line 73
    invoke-direct/range {v0 .. v7}, Lׅ/qd;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;II)V

    .line 74
    .line 75
    .line 76
    if-eqz v9, :cond_2

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_2
    const/4 v11, 0x1

    .line 80
    :goto_1
    invoke-static {v8, v11}, Lׅ/pd;->z0(Lׅ/ci1;I)[Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    iput-object p1, v0, Lׅ/em0;->K:[Ljava/lang/String;

    .line 85
    .line 86
    instance-of v2, v8, Lׅ/vg1;

    .line 87
    .line 88
    if-eqz v2, :cond_3

    .line 89
    .line 90
    iget-object v2, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 91
    .line 92
    iget-object v2, v2, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 93
    .line 94
    invoke-static {v12, v2}, Lׅ/n12;->К(ILandroid/net/Uri;)J

    .line 95
    .line 96
    .line 97
    move-result-wide v2

    .line 98
    move-object v4, v8

    .line 99
    check-cast v4, Lׅ/vg1;

    .line 100
    .line 101
    check-cast v4, Lׅ/he;

    .line 102
    .line 103
    invoke-interface {v4}, Lׅ/lf1;->j0()Lׅ/ci1;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    const-string v5, "null cannot be cast to non-null type com.auris.audioplayer.rest.library.BaseRestLibraryCategoryEntity"

    .line 108
    .line 109
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    check-cast v4, Lׅ/he;

    .line 113
    .line 114
    invoke-interface {v4}, Lׅ/ci1;->e()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    invoke-virtual {v4}, Lׅ/ie;->l()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    const-string v6, " FROM "

    .line 123
    .line 124
    const-string v7, " WHERE _id="

    .line 125
    .line 126
    const-string v11, "(SELECT "

    .line 127
    .line 128
    invoke-static {v11, v5, v6, v4, v7}, Lׅ/su0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    const-string v2, ") AS parent_name_subquery"

    .line 136
    .line 137
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    aput-object v2, p1, v10

    .line 145
    .line 146
    :cond_3
    :goto_2
    if-eqz v9, :cond_4

    .line 147
    .line 148
    check-cast v8, Lׅ/jh1;

    .line 149
    .line 150
    invoke-interface {v8}, Lׅ/jh1;->D()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    const/4 v3, 0x5

    .line 155
    aput-object v2, p1, v3

    .line 156
    .line 157
    iput v3, v0, Lׅ/qd;->O:I

    .line 158
    .line 159
    :cond_4
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 160
    .line 161
    iget-object v2, p1, Lׅ/tj1;->В:Lׅ/ci1;

    .line 162
    .line 163
    iget-object p1, p1, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 164
    .line 165
    invoke-interface {v2, p1}, Lׅ/lf1;->x0(Landroid/net/Uri;)Landroid/net/Uri;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    iput-object p1, v0, Lׅ/em0;->К:Landroid/net/Uri;

    .line 170
    .line 171
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 172
    .line 173
    iget-object p1, p1, Lׅ/tj1;->В:Lׅ/ci1;

    .line 174
    .line 175
    instance-of v2, p1, Lׅ/bi1;

    .line 176
    .line 177
    if-eqz v2, :cond_5

    .line 178
    .line 179
    const/4 v2, 0x6

    .line 180
    iput v2, v0, Lׅ/qd;->о:I

    .line 181
    .line 182
    invoke-interface {p1}, Lׅ/ci1;->y0()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    aput-object p1, v1, v2

    .line 187
    .line 188
    :cond_5
    return-object v0
.end method

.method public final с(Z[J)Lcom/auris/audioplayer/rest/library/UriAndIds;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/sd;->с(Z[J)Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p2, 0x1

    .line 8
    iput-boolean p2, p0, Lׅ/c32;->n:Z

    .line 9
    .line 10
    :cond_0
    return-object p1
.end method

.method public final х([I)Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lׅ/c32;->n:Z

    .line 3
    .line 4
    invoke-super {p0, p1}, Lׅ/g32;->х([I)Z

    .line 5
    .line 6
    .line 7
    return v0
.end method
