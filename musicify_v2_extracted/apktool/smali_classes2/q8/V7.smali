.class public final Lq8/V7;
.super Lq8/U7;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# instance fields
.field public final d0:Landroid/widget/RelativeLayout;

.field public final e0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final f0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final g0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final h0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final i0:LU8/b;

.field public final j0:LU8/c;

.field public k0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 6

    .line 1
    const/4 v0, 0x7

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v2, 0x6

    .line 8
    aget-object v2, v0, v2

    .line 9
    .line 10
    check-cast v2, Landroid/view/View;

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    aget-object v4, v0, v3

    .line 14
    .line 15
    check-cast v4, Lcom/apple/android/music/common/CustomImageView;

    .line 16
    .line 17
    invoke-direct {p0, p2, v2, p1, v4}, Lq8/U7;-><init>(Landroid/view/View;Landroid/view/View;Landroidx/databinding/f;Lcom/apple/android/music/common/CustomImageView;)V

    .line 18
    .line 19
    .line 20
    const-wide/16 v4, -0x1

    .line 21
    .line 22
    iput-wide v4, p0, Lq8/V7;->k0:J

    .line 23
    .line 24
    const-class p1, Lq8/w0;

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lq8/U7;->X:Landroid/view/View;

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lq8/U7;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 35
    .line 36
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    const/4 p1, 0x0

    .line 40
    aget-object p1, v0, p1

    .line 41
    .line 42
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 43
    .line 44
    iput-object p1, p0, Lq8/V7;->d0:Landroid/widget/RelativeLayout;

    .line 45
    .line 46
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    const/4 p1, 0x2

    .line 50
    aget-object v2, v0, p1

    .line 51
    .line 52
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 53
    .line 54
    iput-object v2, p0, Lq8/V7;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 55
    .line 56
    invoke-virtual {v2, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    const/4 v2, 0x3

    .line 60
    aget-object v2, v0, v2

    .line 61
    .line 62
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 63
    .line 64
    iput-object v2, p0, Lq8/V7;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 65
    .line 66
    invoke-virtual {v2, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    const/4 v2, 0x4

    .line 70
    aget-object v2, v0, v2

    .line 71
    .line 72
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 73
    .line 74
    iput-object v2, p0, Lq8/V7;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 75
    .line 76
    invoke-virtual {v2, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    const/4 v2, 0x5

    .line 80
    aget-object v0, v0, v2

    .line 81
    .line 82
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 83
    .line 84
    iput-object v0, p0, Lq8/V7;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    const v0, 0x7f0a02dc

    .line 90
    .line 91
    .line 92
    invoke-virtual {p2, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    new-instance p2, LU8/b;

    .line 96
    .line 97
    invoke-direct {p2, p0, v3}, LU8/b;-><init>(LU8/b$a;I)V

    .line 98
    .line 99
    .line 100
    iput-object p2, p0, Lq8/V7;->i0:LU8/b;

    .line 101
    .line 102
    new-instance p2, LU8/c;

    .line 103
    .line 104
    invoke-direct {p2, p0, p1}, LU8/c;-><init>(LU8/c$a;I)V

    .line 105
    .line 106
    .line 107
    iput-object p2, p0, Lq8/V7;->j0:LU8/c;

    .line 108
    .line 109
    invoke-virtual {p0}, Lq8/V7;->x()V

    .line 110
    .line 111
    .line 112
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    if-nez p2, :cond_1

    .line 8
    .line 9
    monitor-enter p0

    .line 10
    :try_start_0
    iget-wide p2, p0, Lq8/V7;->k0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/V7;->k0:J

    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return p1

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw p1

    .line 22
    :cond_1
    const/16 p3, 0xbe

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/V7;->k0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x10

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/V7;->k0:J

    .line 33
    .line 34
    monitor-exit p0

    .line 35
    return p1

    .line 36
    :catchall_1
    move-exception p1

    .line 37
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 38
    throw p1

    .line 39
    :cond_2
    const/16 p3, 0x1b9

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/V7;->k0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x20

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/V7;->k0:J

    .line 50
    .line 51
    monitor-exit p0

    .line 52
    return p1

    .line 53
    :catchall_2
    move-exception p1

    .line 54
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 55
    throw p1

    .line 56
    :cond_3
    const/16 p3, 0x1a7

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/V7;->k0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x40

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/V7;->k0:J

    .line 67
    .line 68
    monitor-exit p0

    .line 69
    return p1

    .line 70
    :catchall_3
    move-exception p1

    .line 71
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 72
    throw p1

    .line 73
    :cond_4
    :goto_0
    const/4 p0, 0x0

    .line 74
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p2, p0, Lq8/U7;->a0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/U7;->b0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/U7;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final c(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lq8/U7;->a0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/U7;->b0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/U7;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0, v1, p1, p0}, Lcom/apple/android/music/common/R0;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/16 v0, 0x150

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {p0, p1}, Lq8/V7;->setPosition(I)V

    .line 13
    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    const/16 v0, 0x5c

    .line 17
    .line 18
    if-ne v0, p1, :cond_1

    .line 19
    .line 20
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 21
    .line 22
    invoke-virtual {p0, p2}, Lq8/V7;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 23
    .line 24
    .line 25
    return v1

    .line 26
    :cond_1
    const/16 v0, 0x192

    .line 27
    .line 28
    if-ne v0, p1, :cond_2

    .line 29
    .line 30
    check-cast p2, Ljava/lang/Boolean;

    .line 31
    .line 32
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    invoke-virtual {p0, p1}, Lq8/V7;->q0(Z)V

    .line 37
    .line 38
    .line 39
    return v1

    .line 40
    :cond_2
    const/16 v0, 0x5f

    .line 41
    .line 42
    if-ne v0, p1, :cond_3

    .line 43
    .line 44
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 45
    .line 46
    invoke-virtual {p0, p2}, Lq8/V7;->p0(Lcom/apple/android/music/common/R0;)V

    .line 47
    .line 48
    .line 49
    return v1

    .line 50
    :cond_3
    const/4 p0, 0x0

    .line 51
    return p0
.end method

.method public final l()V
    .locals 42

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/V7;->k0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/V7;->k0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/U7;->b0:I

    .line 12
    .line 13
    iget-object v9, v1, Lq8/U7;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    iget-boolean v6, v1, Lq8/U7;->c0:Z

    .line 16
    .line 17
    const-wide/16 v7, 0xf5

    .line 18
    .line 19
    and-long/2addr v7, v2

    .line 20
    cmp-long v7, v7, v4

    .line 21
    .line 22
    const-wide/16 v10, 0x81

    .line 23
    .line 24
    const-wide/32 v12, 0x100000

    .line 25
    .line 26
    .line 27
    const-wide/16 v14, 0x91

    .line 28
    .line 29
    const-wide/16 v17, 0xa1

    .line 30
    .line 31
    const-wide/16 v19, 0x1000

    .line 32
    .line 33
    const-wide/16 v21, 0x2000

    .line 34
    .line 35
    const-wide/16 v23, 0xc1

    .line 36
    .line 37
    move-wide/from16 v25, v4

    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    const-wide/16 v27, 0xc5

    .line 41
    .line 42
    const/16 v16, 0x0

    .line 43
    .line 44
    if-eqz v7, :cond_d

    .line 45
    .line 46
    and-long v29, v2, v23

    .line 47
    .line 48
    cmp-long v7, v29, v25

    .line 49
    .line 50
    if-eqz v7, :cond_3

    .line 51
    .line 52
    if-eqz v9, :cond_0

    .line 53
    .line 54
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v29

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    move-object/from16 v29, v4

    .line 60
    .line 61
    :goto_0
    if-nez v29, :cond_1

    .line 62
    .line 63
    const/16 v30, 0x1

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_1
    const/16 v30, 0x0

    .line 67
    .line 68
    :goto_1
    if-eqz v7, :cond_4

    .line 69
    .line 70
    if-eqz v30, :cond_2

    .line 71
    .line 72
    or-long v2, v2, v21

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_2
    or-long v2, v2, v19

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_3
    move-object/from16 v29, v4

    .line 79
    .line 80
    const/16 v30, 0x0

    .line 81
    .line 82
    :cond_4
    :goto_2
    and-long v31, v2, v17

    .line 83
    .line 84
    cmp-long v7, v31, v25

    .line 85
    .line 86
    if-eqz v7, :cond_5

    .line 87
    .line 88
    if-eqz v9, :cond_5

    .line 89
    .line 90
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v7

    .line 94
    goto :goto_3

    .line 95
    :cond_5
    move-object v7, v4

    .line 96
    :goto_3
    and-long v31, v2, v14

    .line 97
    .line 98
    cmp-long v31, v31, v25

    .line 99
    .line 100
    if-eqz v31, :cond_6

    .line 101
    .line 102
    if-eqz v9, :cond_6

    .line 103
    .line 104
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v31

    .line 108
    goto :goto_4

    .line 109
    :cond_6
    move-object/from16 v31, v4

    .line 110
    .line 111
    :goto_4
    and-long v32, v2, v27

    .line 112
    .line 113
    cmp-long v32, v32, v25

    .line 114
    .line 115
    if-eqz v32, :cond_a

    .line 116
    .line 117
    if-eqz v9, :cond_7

    .line 118
    .line 119
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 120
    .line 121
    .line 122
    move-result v33

    .line 123
    move/from16 v5, v33

    .line 124
    .line 125
    goto :goto_5

    .line 126
    :cond_7
    const/4 v5, 0x0

    .line 127
    :goto_5
    const/16 v8, 0x21

    .line 128
    .line 129
    if-ne v5, v8, :cond_8

    .line 130
    .line 131
    const/4 v8, 0x1

    .line 132
    goto :goto_6

    .line 133
    :cond_8
    const/4 v8, 0x0

    .line 134
    :goto_6
    if-eqz v32, :cond_b

    .line 135
    .line 136
    if-eqz v8, :cond_9

    .line 137
    .line 138
    const-wide/32 v34, 0x200000

    .line 139
    .line 140
    .line 141
    or-long v2, v2, v34

    .line 142
    .line 143
    goto :goto_7

    .line 144
    :cond_9
    or-long/2addr v2, v12

    .line 145
    goto :goto_7

    .line 146
    :cond_a
    const/4 v5, 0x0

    .line 147
    const/4 v8, 0x0

    .line 148
    :cond_b
    :goto_7
    and-long v34, v2, v10

    .line 149
    .line 150
    cmp-long v32, v34, v25

    .line 151
    .line 152
    if-eqz v32, :cond_c

    .line 153
    .line 154
    if-eqz v9, :cond_c

    .line 155
    .line 156
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 157
    .line 158
    .line 159
    move-result v16

    .line 160
    :cond_c
    move-wide/from16 v40, v10

    .line 161
    .line 162
    move/from16 v10, v16

    .line 163
    .line 164
    move-object/from16 v11, v29

    .line 165
    .line 166
    move/from16 v16, v30

    .line 167
    .line 168
    move-wide/from16 v29, v40

    .line 169
    .line 170
    goto :goto_8

    .line 171
    :cond_d
    move-object v7, v4

    .line 172
    move-object/from16 v31, v7

    .line 173
    .line 174
    move-wide/from16 v29, v10

    .line 175
    .line 176
    move/from16 v10, v16

    .line 177
    .line 178
    const/4 v5, 0x0

    .line 179
    const/4 v8, 0x0

    .line 180
    const/16 v16, 0x0

    .line 181
    .line 182
    move-object/from16 v11, v31

    .line 183
    .line 184
    :goto_8
    and-long/2addr v12, v2

    .line 185
    cmp-long v12, v12, v25

    .line 186
    .line 187
    if-eqz v12, :cond_f

    .line 188
    .line 189
    if-eqz v9, :cond_e

    .line 190
    .line 191
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 192
    .line 193
    .line 194
    move-result v5

    .line 195
    :cond_e
    const/4 v12, 0x6

    .line 196
    if-ne v5, v12, :cond_f

    .line 197
    .line 198
    const/4 v12, 0x1

    .line 199
    goto :goto_9

    .line 200
    :cond_f
    const/4 v12, 0x0

    .line 201
    :goto_9
    and-long v34, v2, v27

    .line 202
    .line 203
    cmp-long v13, v34, v25

    .line 204
    .line 205
    const-wide/32 v34, 0x10000

    .line 206
    .line 207
    .line 208
    if-eqz v13, :cond_12

    .line 209
    .line 210
    if-eqz v8, :cond_10

    .line 211
    .line 212
    const/4 v12, 0x1

    .line 213
    :cond_10
    if-eqz v13, :cond_13

    .line 214
    .line 215
    if-eqz v12, :cond_11

    .line 216
    .line 217
    const-wide/32 v36, 0x20000

    .line 218
    .line 219
    .line 220
    or-long v2, v2, v36

    .line 221
    .line 222
    goto :goto_a

    .line 223
    :cond_11
    or-long v2, v2, v34

    .line 224
    .line 225
    goto :goto_a

    .line 226
    :cond_12
    const/4 v12, 0x0

    .line 227
    :cond_13
    :goto_a
    and-long v34, v2, v34

    .line 228
    .line 229
    cmp-long v8, v34, v25

    .line 230
    .line 231
    if-eqz v8, :cond_15

    .line 232
    .line 233
    if-eqz v9, :cond_14

    .line 234
    .line 235
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 236
    .line 237
    .line 238
    move-result v5

    .line 239
    :cond_14
    const/16 v8, 0x1e

    .line 240
    .line 241
    if-ne v5, v8, :cond_15

    .line 242
    .line 243
    const/4 v8, 0x1

    .line 244
    goto :goto_b

    .line 245
    :cond_15
    const/4 v8, 0x0

    .line 246
    :goto_b
    and-long v34, v2, v27

    .line 247
    .line 248
    cmp-long v13, v34, v25

    .line 249
    .line 250
    const-wide/16 v34, 0x400

    .line 251
    .line 252
    if-eqz v13, :cond_18

    .line 253
    .line 254
    if-eqz v12, :cond_16

    .line 255
    .line 256
    const/4 v8, 0x1

    .line 257
    :cond_16
    if-eqz v13, :cond_19

    .line 258
    .line 259
    if-eqz v8, :cond_17

    .line 260
    .line 261
    const-wide/16 v12, 0x800

    .line 262
    .line 263
    or-long/2addr v2, v12

    .line 264
    goto :goto_c

    .line 265
    :cond_17
    or-long v2, v2, v34

    .line 266
    .line 267
    goto :goto_c

    .line 268
    :cond_18
    const/4 v8, 0x0

    .line 269
    :cond_19
    :goto_c
    and-long v12, v2, v34

    .line 270
    .line 271
    cmp-long v12, v12, v25

    .line 272
    .line 273
    const-wide/16 v36, 0x200

    .line 274
    .line 275
    if-eqz v12, :cond_1b

    .line 276
    .line 277
    xor-int/lit8 v13, v6, 0x1

    .line 278
    .line 279
    if-eqz v12, :cond_1c

    .line 280
    .line 281
    if-nez v6, :cond_1a

    .line 282
    .line 283
    or-long v2, v2, v36

    .line 284
    .line 285
    goto :goto_d

    .line 286
    :cond_1a
    const-wide/16 v38, 0x100

    .line 287
    .line 288
    or-long v2, v2, v38

    .line 289
    .line 290
    goto :goto_d

    .line 291
    :cond_1b
    const/4 v13, 0x0

    .line 292
    :cond_1c
    :goto_d
    and-long v36, v2, v36

    .line 293
    .line 294
    cmp-long v6, v36, v25

    .line 295
    .line 296
    if-eqz v6, :cond_1e

    .line 297
    .line 298
    if-eqz v9, :cond_1d

    .line 299
    .line 300
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 301
    .line 302
    .line 303
    move-result v5

    .line 304
    :cond_1d
    const/16 v6, 0x9

    .line 305
    .line 306
    if-ne v5, v6, :cond_1e

    .line 307
    .line 308
    const/4 v5, 0x1

    .line 309
    goto :goto_e

    .line 310
    :cond_1e
    const/4 v5, 0x0

    .line 311
    :goto_e
    and-long v34, v2, v34

    .line 312
    .line 313
    cmp-long v6, v34, v25

    .line 314
    .line 315
    if-eqz v6, :cond_1f

    .line 316
    .line 317
    if-eqz v13, :cond_1f

    .line 318
    .line 319
    goto :goto_f

    .line 320
    :cond_1f
    const/4 v5, 0x0

    .line 321
    :goto_f
    and-long v12, v2, v27

    .line 322
    .line 323
    cmp-long v6, v12, v25

    .line 324
    .line 325
    const-wide/32 v12, 0x40000

    .line 326
    .line 327
    .line 328
    if-eqz v6, :cond_22

    .line 329
    .line 330
    if-eqz v8, :cond_20

    .line 331
    .line 332
    const/4 v5, 0x1

    .line 333
    :cond_20
    if-eqz v6, :cond_23

    .line 334
    .line 335
    if-eqz v5, :cond_21

    .line 336
    .line 337
    const-wide/32 v34, 0x80000

    .line 338
    .line 339
    .line 340
    or-long v2, v2, v34

    .line 341
    .line 342
    goto :goto_10

    .line 343
    :cond_21
    or-long/2addr v2, v12

    .line 344
    goto :goto_10

    .line 345
    :cond_22
    const/4 v5, 0x0

    .line 346
    :cond_23
    :goto_10
    and-long/2addr v12, v2

    .line 347
    cmp-long v6, v12, v25

    .line 348
    .line 349
    if-eqz v6, :cond_27

    .line 350
    .line 351
    if-eqz v9, :cond_24

    .line 352
    .line 353
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v11

    .line 357
    :cond_24
    if-nez v11, :cond_25

    .line 358
    .line 359
    const/16 v16, 0x1

    .line 360
    .line 361
    goto :goto_11

    .line 362
    :cond_25
    const/16 v16, 0x0

    .line 363
    .line 364
    :goto_11
    and-long v12, v2, v23

    .line 365
    .line 366
    cmp-long v6, v12, v25

    .line 367
    .line 368
    if-eqz v6, :cond_27

    .line 369
    .line 370
    if-eqz v16, :cond_26

    .line 371
    .line 372
    or-long v2, v2, v21

    .line 373
    .line 374
    goto :goto_12

    .line 375
    :cond_26
    or-long v2, v2, v19

    .line 376
    .line 377
    :cond_27
    :goto_12
    and-long v12, v2, v27

    .line 378
    .line 379
    cmp-long v6, v12, v25

    .line 380
    .line 381
    if-eqz v6, :cond_2b

    .line 382
    .line 383
    if-eqz v5, :cond_28

    .line 384
    .line 385
    const/4 v8, 0x1

    .line 386
    goto :goto_13

    .line 387
    :cond_28
    move/from16 v8, v16

    .line 388
    .line 389
    :goto_13
    if-eqz v6, :cond_2a

    .line 390
    .line 391
    if-eqz v8, :cond_29

    .line 392
    .line 393
    const-wide/32 v5, 0x8000

    .line 394
    .line 395
    .line 396
    :goto_14
    or-long/2addr v2, v5

    .line 397
    goto :goto_15

    .line 398
    :cond_29
    const-wide/16 v5, 0x4000

    .line 399
    .line 400
    goto :goto_14

    .line 401
    :cond_2a
    :goto_15
    if-eqz v8, :cond_2b

    .line 402
    .line 403
    const/16 v5, 0x8

    .line 404
    .line 405
    goto :goto_16

    .line 406
    :cond_2b
    const/4 v5, 0x0

    .line 407
    :goto_16
    and-long v12, v2, v23

    .line 408
    .line 409
    cmp-long v19, v12, v25

    .line 410
    .line 411
    if-eqz v19, :cond_2d

    .line 412
    .line 413
    if-eqz v16, :cond_2c

    .line 414
    .line 415
    const-string v11, ""

    .line 416
    .line 417
    :cond_2c
    invoke-static {v11}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 418
    .line 419
    .line 420
    move-result-object v6

    .line 421
    goto :goto_17

    .line 422
    :cond_2d
    move-object v6, v4

    .line 423
    :goto_17
    const-wide/16 v11, 0x82

    .line 424
    .line 425
    and-long/2addr v11, v2

    .line 426
    cmp-long v8, v11, v25

    .line 427
    .line 428
    if-eqz v8, :cond_2e

    .line 429
    .line 430
    iget-object v8, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 431
    .line 432
    invoke-interface {v8}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 433
    .line 434
    .line 435
    move-result-object v8

    .line 436
    iget-object v11, v1, Lq8/U7;->X:Landroid/view/View;

    .line 437
    .line 438
    invoke-interface {v8, v0, v11, v4}, Lq8/w0;->a(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 439
    .line 440
    .line 441
    :cond_2e
    and-long v11, v2, v29

    .line 442
    .line 443
    cmp-long v0, v11, v25

    .line 444
    .line 445
    if-eqz v0, :cond_30

    .line 446
    .line 447
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 448
    .line 449
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 450
    .line 451
    .line 452
    move-result-object v0

    .line 453
    iget-object v4, v1, Lq8/U7;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 454
    .line 455
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 456
    .line 457
    .line 458
    move-result-object v8

    .line 459
    invoke-static {v8}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 460
    .line 461
    .line 462
    move-result v8

    .line 463
    if-eqz v8, :cond_2f

    .line 464
    .line 465
    invoke-virtual {v0}, Lq8/W2;->z()I

    .line 466
    .line 467
    .line 468
    move-result v0

    .line 469
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 470
    .line 471
    .line 472
    move-result-object v8

    .line 473
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 474
    .line 475
    .line 476
    move-result-object v8

    .line 477
    const v11, 0x7f0b001f

    .line 478
    .line 479
    .line 480
    invoke-virtual {v8, v11}, Landroid/content/res/Resources;->getInteger(I)I

    .line 481
    .line 482
    .line 483
    move-result v8

    .line 484
    invoke-static {v8, v0}, Lcom/apple/android/music/utils/f1;->o(II)I

    .line 485
    .line 486
    .line 487
    move-result v0

    .line 488
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 489
    .line 490
    .line 491
    move-result-object v8

    .line 492
    iput v0, v8, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 493
    .line 494
    int-to-float v0, v0

    .line 495
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 496
    .line 497
    .line 498
    move-result v11

    .line 499
    div-float/2addr v0, v11

    .line 500
    float-to-int v0, v0

    .line 501
    iput v0, v8, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 502
    .line 503
    invoke-virtual {v4, v8}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 504
    .line 505
    .line 506
    :cond_2f
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 507
    .line 508
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 509
    .line 510
    .line 511
    move-result-object v0

    .line 512
    iget-object v4, v1, Lq8/U7;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 513
    .line 514
    invoke-interface {v0, v4, v10, v9}, Lq8/w0;->v(Lcom/apple/android/music/common/CustomImageView;FLcom/apple/android/music/model/CollectionItemView;)V

    .line 515
    .line 516
    .line 517
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 518
    .line 519
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 520
    .line 521
    .line 522
    move-result-object v0

    .line 523
    iget-object v4, v1, Lq8/V7;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 524
    .line 525
    invoke-virtual {v0, v4, v9}, Lq8/W2;->E(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 526
    .line 527
    .line 528
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 529
    .line 530
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 531
    .line 532
    .line 533
    move-result-object v0

    .line 534
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 535
    .line 536
    check-cast v4, Lq8/w0;

    .line 537
    .line 538
    iget-object v4, v1, Lq8/V7;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 539
    .line 540
    invoke-virtual {v0, v4, v9}, Lq8/W2;->J(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 541
    .line 542
    .line 543
    :cond_30
    and-long v10, v2, v14

    .line 544
    .line 545
    cmp-long v0, v10, v25

    .line 546
    .line 547
    if-eqz v0, :cond_31

    .line 548
    .line 549
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 550
    .line 551
    check-cast v0, Lq8/w0;

    .line 552
    .line 553
    move-object v4, v7

    .line 554
    iget-object v7, v1, Lq8/U7;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 555
    .line 556
    const/4 v13, 0x0

    .line 557
    const/4 v14, 0x0

    .line 558
    const/4 v10, 0x0

    .line 559
    const/4 v11, 0x0

    .line 560
    const/4 v12, 0x0

    .line 561
    const/4 v15, 0x0

    .line 562
    const/16 v16, 0x0

    .line 563
    .line 564
    move-object v8, v6

    .line 565
    move-object v6, v0

    .line 566
    move-object v0, v8

    .line 567
    move-object/from16 v8, v31

    .line 568
    .line 569
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 570
    .line 571
    .line 572
    goto :goto_18

    .line 573
    :cond_31
    move-object v0, v6

    .line 574
    move-object v4, v7

    .line 575
    :goto_18
    const-wide/16 v6, 0x80

    .line 576
    .line 577
    and-long/2addr v6, v2

    .line 578
    cmp-long v6, v6, v25

    .line 579
    .line 580
    if-eqz v6, :cond_32

    .line 581
    .line 582
    iget-object v6, v1, Lq8/V7;->d0:Landroid/widget/RelativeLayout;

    .line 583
    .line 584
    iget-object v7, v1, Lq8/V7;->i0:LU8/b;

    .line 585
    .line 586
    invoke-virtual {v6, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 587
    .line 588
    .line 589
    iget-object v6, v1, Lq8/V7;->d0:Landroid/widget/RelativeLayout;

    .line 590
    .line 591
    iget-object v7, v1, Lq8/V7;->j0:LU8/c;

    .line 592
    .line 593
    invoke-virtual {v6, v7}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 594
    .line 595
    .line 596
    :cond_32
    and-long v6, v2, v17

    .line 597
    .line 598
    cmp-long v6, v6, v25

    .line 599
    .line 600
    if-eqz v6, :cond_33

    .line 601
    .line 602
    iget-object v6, v1, Lq8/V7;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 603
    .line 604
    invoke-static {v6, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 605
    .line 606
    .line 607
    :cond_33
    if-eqz v19, :cond_34

    .line 608
    .line 609
    iget-object v4, v1, Lq8/V7;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 610
    .line 611
    invoke-static {v4, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 612
    .line 613
    .line 614
    :cond_34
    and-long v2, v2, v27

    .line 615
    .line 616
    cmp-long v0, v2, v25

    .line 617
    .line 618
    if-eqz v0, :cond_35

    .line 619
    .line 620
    iget-object v0, v1, Lq8/V7;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 621
    .line 622
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 623
    .line 624
    .line 625
    :cond_35
    return-void

    .line 626
    :catchall_0
    move-exception v0

    .line 627
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 628
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/U7;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/V7;->k0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/V7;->k0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x5c

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public final p0(Lcom/apple/android/music/common/R0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/U7;->a0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/V7;->k0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/V7;->k0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x5f

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final q0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/U7;->c0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/V7;->k0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/V7;->k0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x192

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final setPosition(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/U7;->b0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/V7;->k0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/V7;->k0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x150

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/V7;->k0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    cmp-long v0, v0, v2

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    monitor-exit p0

    .line 12
    return v0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    monitor-exit p0

    .line 16
    const/4 p0, 0x0

    .line 17
    return p0

    .line 18
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw v0
.end method

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x80

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/V7;->k0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    throw v0
.end method
