.class public final Lׅ/c91;
.super Lׅ/o22;
.source "_"

# interfaces
.implements Lׅ/x11;
.implements Lׅ/a21;


# instance fields
.field public n:[I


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
    invoke-virtual {p0, p1, p2}, Lׅ/c91;->L0(Lׅ/nk0;Lׅ/tc;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final L0(Lׅ/nk0;Lׅ/tc;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/t22;->L0(Lׅ/nk0;Lׅ/tc;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f04006d

    .line 5
    .line 6
    .line 7
    iput p1, p2, Lׅ/ld;->А:I

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    iput-boolean p1, p2, Lׅ/tc;->Н:Z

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
    invoke-virtual {p0}, Lׅ/c91;->W0()Lׅ/a91;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final R0(Lׅ/m22;ZLׅ/xc;I)Z
    .locals 0

    .line 1
    const/4 p4, 0x0

    .line 2
    invoke-super {p0, p1, p2, p3, p4}, Lׅ/bf;->R0(Lׅ/m22;ZLׅ/xc;I)Z

    .line 3
    .line 4
    .line 5
    move-result p2

    .line 6
    if-eqz p2, :cond_1

    .line 7
    .line 8
    iget-object p2, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 9
    .line 10
    invoke-interface {p2}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    check-cast p2, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 15
    .line 16
    const/4 p3, 0x1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    iget-object p1, p1, Lׅ/m22;->Z:Lׅ/ie1;

    .line 20
    .line 21
    instance-of p1, p1, Lׅ/jh1;

    .line 22
    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    iget-object p1, p2, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 26
    .line 27
    iget p2, p1, Lׅ/ej0;->x:I

    .line 28
    .line 29
    if-nez p2, :cond_0

    .line 30
    .line 31
    invoke-virtual {p1, p3}, Lׅ/ej0;->H(Z)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return p3

    .line 35
    :cond_1
    return p4
.end method

.method public final bridge synthetic S0(Lׅ/nk0;)Lׅ/n22;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/c91;->W0()Lׅ/a91;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final V0()I
    .locals 2

    .line 1
    sget-object v0, Lׅ/p20;->a0:Lׅ/pt1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    const/4 v1, 0x3

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    :cond_0
    return v0
.end method

.method public final W0()Lׅ/a91;
    .locals 15

    .line 1
    const v0, 0x7f0100e8

    .line 2
    .line 3
    .line 4
    iget-object v1, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {v1, v0}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 7
    .line 8
    .line 9
    move-result v8

    .line 10
    new-instance v2, Lׅ/a91;

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 13
    .line 14
    invoke-interface {v0}, Lׅ/g21;->getViewCache()Lׅ/u62;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    iget-object v5, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-interface {v0, v3}, Lׅ/g21;->G0(Z)[I

    .line 22
    .line 23
    .line 24
    move-result-object v7

    .line 25
    iget-object v0, p0, Lׅ/c91;->n:[I

    .line 26
    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    sget-object v0, Lׅ/q20;->с:Lׅ/pt1;

    .line 30
    .line 31
    iget v0, v0, Lׅ/zf0;->А:I

    .line 32
    .line 33
    const/4 v6, 0x1

    .line 34
    const/4 v9, 0x4

    .line 35
    const/4 v10, 0x3

    .line 36
    const/4 v11, 0x5

    .line 37
    const/4 v12, 0x2

    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    const/4 v13, 0x0

    .line 41
    if-eq v0, v6, :cond_2

    .line 42
    .line 43
    if-eq v0, v12, :cond_1

    .line 44
    .line 45
    new-array v0, v11, [I

    .line 46
    .line 47
    aput v8, v0, v3

    .line 48
    .line 49
    aput v8, v0, v6

    .line 50
    .line 51
    aput v8, v0, v12

    .line 52
    .line 53
    aput v8, v0, v10

    .line 54
    .line 55
    aput v8, v0, v9

    .line 56
    .line 57
    iput-object v0, p0, Lׅ/c91;->n:[I

    .line 58
    .line 59
    :cond_0
    :goto_0
    move-object v9, v0

    .line 60
    goto :goto_2

    .line 61
    :cond_1
    sget-object v0, Lׅ/m91;->o0:[I

    .line 62
    .line 63
    const v14, 0x7f0e0462

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, v13, v0, v3, v14}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    new-array v1, v11, [I

    .line 71
    .line 72
    invoke-virtual {v0, v3, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 73
    .line 74
    .line 75
    move-result v11

    .line 76
    aput v11, v1, v3

    .line 77
    .line 78
    invoke-virtual {v0, v6, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 79
    .line 80
    .line 81
    move-result v11

    .line 82
    aput v11, v1, v6

    .line 83
    .line 84
    invoke-virtual {v0, v12, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    aput v6, v1, v12

    .line 89
    .line 90
    invoke-virtual {v0, v10, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    aput v6, v1, v10

    .line 95
    .line 96
    invoke-virtual {v0, v9, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    aput v3, v1, v9

    .line 101
    .line 102
    iput-object v1, p0, Lׅ/c91;->n:[I

    .line 103
    .line 104
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 105
    .line 106
    .line 107
    :goto_1
    move-object v9, v1

    .line 108
    goto :goto_2

    .line 109
    :cond_2
    sget-object v0, Lׅ/m91;->p0:[I

    .line 110
    .line 111
    const v14, 0x7f0e0463

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1, v13, v0, v3, v14}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    new-array v1, v11, [I

    .line 119
    .line 120
    invoke-virtual {v0, v6, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 121
    .line 122
    .line 123
    move-result v11

    .line 124
    aput v11, v1, v3

    .line 125
    .line 126
    aput v8, v1, v6

    .line 127
    .line 128
    aput v8, v1, v12

    .line 129
    .line 130
    aput v8, v1, v10

    .line 131
    .line 132
    invoke-virtual {v0, v3, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    aput v3, v1, v9

    .line 137
    .line 138
    iput-object v1, p0, Lׅ/c91;->n:[I

    .line 139
    .line 140
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 141
    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_3
    new-array v0, v11, [I

    .line 145
    .line 146
    aput v8, v0, v3

    .line 147
    .line 148
    aput v8, v0, v6

    .line 149
    .line 150
    aput v8, v0, v12

    .line 151
    .line 152
    aput v8, v0, v10

    .line 153
    .line 154
    aput v8, v0, v9

    .line 155
    .line 156
    iput-object v0, p0, Lׅ/c91;->n:[I

    .line 157
    .line 158
    goto :goto_0

    .line 159
    :goto_2
    iget-object v3, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 160
    .line 161
    iget-object v6, p0, Lׅ/sd;->X:Lׅ/j;

    .line 162
    .line 163
    invoke-direct/range {v2 .. v9}, Lׅ/a91;-><init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;[II[I)V

    .line 164
    .line 165
    .line 166
    return-object v2
.end method

.method public final b0(Lׅ/s51;Landroid/view/ViewGroup;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/t22;->b0(Lׅ/s51;Landroid/view/ViewGroup;)V

    .line 2
    .line 3
    .line 4
    check-cast p2, Lcom/maxmpz/widget/base/FastLayout;

    .line 5
    .line 6
    const p1, 0x7f0d04e1

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/16 v0, 0x8

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    const p1, 0x7f0d02d5

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const/4 p2, 0x0

    .line 26
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final p(IZ)Lׅ/sd;
    .locals 1

    .line 1
    new-instance v0, Lׅ/c91;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lׅ/t22;-><init>(Lׅ/t22;IZ)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/c91;->n:[I

    .line 7
    .line 8
    iput-object p1, v0, Lׅ/c91;->n:[I

    .line 9
    .line 10
    return-object v0
.end method

.method public final r()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final s()I
    .locals 1

    .line 1
    const v0, 0x7f040096

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final w(I)Landroid/net/Uri;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "shf"

    .line 10
    .line 11
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, v1, p1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const-string v0, "reshf"

    .line 20
    .line 21
    const-string v1, "1"

    .line 22
    .line 23
    invoke-virtual {p1, v0, v1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method public final Н(I)Lׅ/kl0;
    .locals 9

    .line 1
    invoke-virtual {p0}, Lׅ/t22;->T0()[Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    iget-object v0, p0, Lׅ/sd;->K:Lׅ/bf1;

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/bf1;->getQueue()Lׅ/jh1;

    .line 8
    .line 9
    .line 10
    move-result-object v8

    .line 11
    new-instance v0, Lׅ/b91;

    .line 12
    .line 13
    iget-object v2, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 14
    .line 15
    iget-object v2, v2, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 16
    .line 17
    const/4 v6, -0x1

    .line 18
    const/4 v7, -0x1

    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v5, 0x0

    .line 21
    move v4, p1

    .line 22
    invoke-direct/range {v0 .. v7}, Lׅ/qd;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;II)V

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x6

    .line 26
    iput p1, v0, Lׅ/qd;->о:I

    .line 27
    .line 28
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    const-string v2, "queue.folder_file_id"

    .line 32
    .line 33
    aput-object v2, v1, p1

    .line 34
    .line 35
    const/4 p1, 0x5

    .line 36
    const-string v2, "folder_files.played_at < queue.created_at"

    .line 37
    .line 38
    aput-object v2, v1, p1

    .line 39
    .line 40
    return-object v0
.end method
