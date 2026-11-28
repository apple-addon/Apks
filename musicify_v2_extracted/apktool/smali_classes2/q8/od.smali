.class public final Lq8/od;
.super Lq8/nd;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final l0:LU8/b;

.field public m0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 11

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v2, 0x1

    .line 8
    aget-object v3, v0, v2

    .line 9
    .line 10
    move-object v7, v3

    .line 11
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextView;

    .line 12
    .line 13
    const/4 v3, 0x3

    .line 14
    aget-object v3, v0, v3

    .line 15
    .line 16
    move-object v8, v3

    .line 17
    check-cast v8, Lcom/apple/android/music/common/views/TintableImageView;

    .line 18
    .line 19
    const/4 v3, 0x2

    .line 20
    aget-object v3, v0, v3

    .line 21
    .line 22
    move-object v10, v3

    .line 23
    check-cast v10, Lcom/apple/android/music/common/TrackActionButton;

    .line 24
    .line 25
    const/4 v9, 0x0

    .line 26
    move-object v4, p0

    .line 27
    move-object v5, p1

    .line 28
    move-object v6, p2

    .line 29
    invoke-direct/range {v4 .. v10}, Lq8/nd;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/TintableImageView;Lcom/apple/android/music/common/views/TintableImageView;Lcom/apple/android/music/common/TrackActionButton;)V

    .line 30
    .line 31
    .line 32
    const-wide/16 p0, -0x1

    .line 33
    .line 34
    iput-wide p0, v4, Lq8/od;->m0:J

    .line 35
    .line 36
    const-class p0, Lq8/w0;

    .line 37
    .line 38
    invoke-virtual {v4, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 39
    .line 40
    .line 41
    iget-object p0, v4, Lq8/nd;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 42
    .line 43
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object p0, v4, Lq8/nd;->Y:Lcom/apple/android/music/common/views/TintableImageView;

    .line 47
    .line 48
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p0, v4, Lq8/nd;->a0:Lcom/apple/android/music/common/TrackActionButton;

    .line 52
    .line 53
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    const/4 p0, 0x0

    .line 57
    aget-object p0, v0, p0

    .line 58
    .line 59
    check-cast p0, Landroid/widget/LinearLayout;

    .line 60
    .line 61
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    const p0, 0x7f0a02dc

    .line 65
    .line 66
    .line 67
    invoke-virtual {v6, p0, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    new-instance p0, LU8/b;

    .line 71
    .line 72
    invoke-direct {p0, v4, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 73
    .line 74
    .line 75
    iput-object p0, v4, Lq8/od;->l0:LU8/b;

    .line 76
    .line 77
    invoke-virtual {v4}, Lq8/od;->x()V

    .line 78
    .line 79
    .line 80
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
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/od;->m0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/od;->m0:J

    .line 15
    .line 16
    monitor-exit p0

    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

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
    :goto_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p2, p0, Lq8/nd;->c0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/nd;->d0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/nd;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/16 v0, 0xdb

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {p0, p1}, Lq8/od;->t0(Z)V

    .line 13
    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    const/16 v0, 0xfe

    .line 17
    .line 18
    if-ne v0, p1, :cond_1

    .line 19
    .line 20
    check-cast p2, Ljava/lang/Boolean;

    .line 21
    .line 22
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-virtual {p0, p1}, Lq8/od;->v0(Z)V

    .line 27
    .line 28
    .line 29
    return v1

    .line 30
    :cond_1
    const/16 v0, 0xd

    .line 31
    .line 32
    if-ne v0, p1, :cond_2

    .line 33
    .line 34
    check-cast p2, Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    invoke-virtual {p0, p1}, Lq8/od;->o0(Z)V

    .line 41
    .line 42
    .line 43
    return v1

    .line 44
    :cond_2
    const/16 v0, 0x150

    .line 45
    .line 46
    if-ne v0, p1, :cond_3

    .line 47
    .line 48
    check-cast p2, Ljava/lang/Integer;

    .line 49
    .line 50
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    invoke-virtual {p0, p1}, Lq8/od;->setPosition(I)V

    .line 55
    .line 56
    .line 57
    return v1

    .line 58
    :cond_3
    const/16 v0, 0x2d

    .line 59
    .line 60
    if-ne v0, p1, :cond_4

    .line 61
    .line 62
    check-cast p2, Lq8/w0;

    .line 63
    .line 64
    invoke-virtual {p0, p2}, Lq8/od;->p0(Lq8/w0;)V

    .line 65
    .line 66
    .line 67
    return v1

    .line 68
    :cond_4
    const/16 v0, 0xe9

    .line 69
    .line 70
    if-ne v0, p1, :cond_5

    .line 71
    .line 72
    check-cast p2, Ljava/lang/Boolean;

    .line 73
    .line 74
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    invoke-virtual {p0, p1}, Lq8/od;->u0(Z)V

    .line 79
    .line 80
    .line 81
    return v1

    .line 82
    :cond_5
    const/16 v0, 0x5c

    .line 83
    .line 84
    if-ne v0, p1, :cond_6

    .line 85
    .line 86
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 87
    .line 88
    invoke-virtual {p0, p2}, Lq8/od;->q0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 89
    .line 90
    .line 91
    return v1

    .line 92
    :cond_6
    const/16 v0, 0xce

    .line 93
    .line 94
    if-ne v0, p1, :cond_7

    .line 95
    .line 96
    check-cast p2, Ljava/lang/Boolean;

    .line 97
    .line 98
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    invoke-virtual {p0, p1}, Lq8/od;->s0(Z)V

    .line 103
    .line 104
    .line 105
    return v1

    .line 106
    :cond_7
    const/16 v0, 0x103

    .line 107
    .line 108
    if-ne v0, p1, :cond_8

    .line 109
    .line 110
    check-cast p2, Ljava/lang/Boolean;

    .line 111
    .line 112
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    .line 114
    .line 115
    return v1

    .line 116
    :cond_8
    const/16 v0, 0xc4

    .line 117
    .line 118
    if-ne v0, p1, :cond_9

    .line 119
    .line 120
    check-cast p2, Ljava/lang/Float;

    .line 121
    .line 122
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    iput p1, p0, Lq8/nd;->i0:F

    .line 127
    .line 128
    monitor-enter p0

    .line 129
    :try_start_0
    iget-wide p1, p0, Lq8/od;->m0:J

    .line 130
    .line 131
    const-wide/16 v2, 0x200

    .line 132
    .line 133
    or-long/2addr p1, v2

    .line 134
    iput-wide p1, p0, Lq8/od;->m0:J

    .line 135
    .line 136
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 137
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 141
    .line 142
    .line 143
    return v1

    .line 144
    :catchall_0
    move-exception p1

    .line 145
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 146
    throw p1

    .line 147
    :cond_9
    const/16 v0, 0x5f

    .line 148
    .line 149
    if-ne v0, p1, :cond_a

    .line 150
    .line 151
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 152
    .line 153
    invoke-virtual {p0, p2}, Lq8/od;->r0(Lcom/apple/android/music/common/R0;)V

    .line 154
    .line 155
    .line 156
    return v1

    .line 157
    :cond_a
    const/4 p0, 0x0

    .line 158
    return p0
.end method

.method public final l()V
    .locals 31

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/od;->m0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/od;->m0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v10, v1, Lq8/nd;->f0:Z

    .line 12
    .line 13
    iget-boolean v14, v1, Lq8/nd;->j0:Z

    .line 14
    .line 15
    iget-boolean v11, v1, Lq8/nd;->g0:Z

    .line 16
    .line 17
    iget v13, v1, Lq8/nd;->d0:I

    .line 18
    .line 19
    iget-object v8, v1, Lq8/nd;->h0:Lq8/w0;

    .line 20
    .line 21
    iget-boolean v12, v1, Lq8/nd;->e0:Z

    .line 22
    .line 23
    iget-object v7, v1, Lq8/nd;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 24
    .line 25
    iget-boolean v0, v1, Lq8/nd;->k0:Z

    .line 26
    .line 27
    iget v6, v1, Lq8/nd;->i0:F

    .line 28
    .line 29
    iget-object v9, v1, Lq8/nd;->c0:Lcom/apple/android/music/common/R0;

    .line 30
    .line 31
    const-wide/16 v15, 0xcff

    .line 32
    .line 33
    and-long v17, v2, v15

    .line 34
    .line 35
    cmp-long v17, v17, v4

    .line 36
    .line 37
    const-wide/16 v18, 0x801

    .line 38
    .line 39
    const-wide/16 v20, 0x808

    .line 40
    .line 41
    move-wide/from16 v22, v4

    .line 42
    .line 43
    const/4 v4, 0x1

    .line 44
    if-eqz v17, :cond_9

    .line 45
    .line 46
    and-long v24, v2, v20

    .line 47
    .line 48
    cmp-long v17, v24, v22

    .line 49
    .line 50
    if-eqz v17, :cond_1

    .line 51
    .line 52
    if-eqz v11, :cond_0

    .line 53
    .line 54
    const-wide/16 v24, 0x2000

    .line 55
    .line 56
    :goto_0
    or-long v2, v2, v24

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_0
    const-wide/16 v24, 0x1000

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    :goto_1
    and-long v24, v2, v20

    .line 63
    .line 64
    cmp-long v17, v24, v22

    .line 65
    .line 66
    const/16 v24, 0x8

    .line 67
    .line 68
    if-eqz v17, :cond_2

    .line 69
    .line 70
    if-eqz v11, :cond_2

    .line 71
    .line 72
    move/from16 v17, v24

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_2
    const/16 v17, 0x0

    .line 76
    .line 77
    :goto_2
    and-long v25, v2, v18

    .line 78
    .line 79
    cmp-long v25, v25, v22

    .line 80
    .line 81
    if-eqz v25, :cond_8

    .line 82
    .line 83
    if-eqz v7, :cond_3

    .line 84
    .line 85
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 86
    .line 87
    .line 88
    move-result v26

    .line 89
    move/from16 v5, v26

    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_3
    const/4 v5, 0x0

    .line 93
    :goto_3
    if-ne v5, v4, :cond_4

    .line 94
    .line 95
    move v5, v4

    .line 96
    goto :goto_4

    .line 97
    :cond_4
    const/4 v5, 0x0

    .line 98
    :goto_4
    if-eqz v25, :cond_6

    .line 99
    .line 100
    if-eqz v5, :cond_5

    .line 101
    .line 102
    const-wide/32 v27, 0x20000

    .line 103
    .line 104
    .line 105
    :goto_5
    or-long v2, v2, v27

    .line 106
    .line 107
    goto :goto_6

    .line 108
    :cond_5
    const-wide/32 v27, 0x10000

    .line 109
    .line 110
    .line 111
    goto :goto_5

    .line 112
    :cond_6
    :goto_6
    if-eqz v5, :cond_7

    .line 113
    .line 114
    const/16 v24, 0x0

    .line 115
    .line 116
    :cond_7
    move-wide/from16 v29, v15

    .line 117
    .line 118
    move/from16 v15, v24

    .line 119
    .line 120
    move-wide/from16 v24, v29

    .line 121
    .line 122
    move/from16 v5, v17

    .line 123
    .line 124
    goto :goto_8

    .line 125
    :cond_8
    move-wide/from16 v24, v15

    .line 126
    .line 127
    move/from16 v5, v17

    .line 128
    .line 129
    :goto_7
    const/4 v15, 0x0

    .line 130
    goto :goto_8

    .line 131
    :cond_9
    move-wide/from16 v24, v15

    .line 132
    .line 133
    const/4 v5, 0x0

    .line 134
    goto :goto_7

    .line 135
    :goto_8
    const-wide/16 v16, 0xa00

    .line 136
    .line 137
    and-long v27, v2, v16

    .line 138
    .line 139
    cmp-long v27, v27, v22

    .line 140
    .line 141
    if-eqz v27, :cond_d

    .line 142
    .line 143
    const/16 v28, 0x0

    .line 144
    .line 145
    cmpl-float v6, v6, v28

    .line 146
    .line 147
    if-nez v6, :cond_a

    .line 148
    .line 149
    move/from16 v26, v4

    .line 150
    .line 151
    goto :goto_9

    .line 152
    :cond_a
    const/16 v26, 0x0

    .line 153
    .line 154
    :goto_9
    if-eqz v27, :cond_c

    .line 155
    .line 156
    if-eqz v26, :cond_b

    .line 157
    .line 158
    const-wide/32 v27, 0x8000

    .line 159
    .line 160
    .line 161
    :goto_a
    or-long v2, v2, v27

    .line 162
    .line 163
    goto :goto_b

    .line 164
    :cond_b
    const-wide/16 v27, 0x4000

    .line 165
    .line 166
    goto :goto_a

    .line 167
    :cond_c
    :goto_b
    xor-int/lit8 v6, v26, 0x1

    .line 168
    .line 169
    goto :goto_c

    .line 170
    :cond_d
    const/4 v6, 0x0

    .line 171
    :goto_c
    and-long v18, v2, v18

    .line 172
    .line 173
    cmp-long v18, v18, v22

    .line 174
    .line 175
    if-eqz v18, :cond_e

    .line 176
    .line 177
    iget-object v4, v1, Lq8/nd;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 178
    .line 179
    invoke-virtual {v4, v15}, Landroid/view/View;->setVisibility(I)V

    .line 180
    .line 181
    .line 182
    iget-object v4, v1, Lq8/nd;->h0:Lq8/w0;

    .line 183
    .line 184
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    iget-object v15, v1, Lq8/nd;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 189
    .line 190
    move/from16 v19, v0

    .line 191
    .line 192
    const/4 v0, 0x1

    .line 193
    invoke-interface {v4, v15, v7, v0}, Lq8/w0;->i(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 194
    .line 195
    .line 196
    goto :goto_d

    .line 197
    :cond_e
    move/from16 v19, v0

    .line 198
    .line 199
    :goto_d
    const-wide/16 v26, 0x800

    .line 200
    .line 201
    and-long v26, v2, v26

    .line 202
    .line 203
    cmp-long v0, v26, v22

    .line 204
    .line 205
    if-eqz v0, :cond_f

    .line 206
    .line 207
    iget-object v0, v1, Lq8/nd;->Y:Lcom/apple/android/music/common/views/TintableImageView;

    .line 208
    .line 209
    iget-object v4, v1, Lq8/od;->l0:LU8/b;

    .line 210
    .line 211
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 212
    .line 213
    .line 214
    :cond_f
    and-long v20, v2, v20

    .line 215
    .line 216
    cmp-long v0, v20, v22

    .line 217
    .line 218
    if-eqz v0, :cond_10

    .line 219
    .line 220
    iget-object v0, v1, Lq8/nd;->Y:Lcom/apple/android/music/common/views/TintableImageView;

    .line 221
    .line 222
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 223
    .line 224
    .line 225
    :cond_10
    and-long v4, v2, v16

    .line 226
    .line 227
    cmp-long v0, v4, v22

    .line 228
    .line 229
    if-eqz v0, :cond_11

    .line 230
    .line 231
    iget-object v0, v1, Lq8/nd;->a0:Lcom/apple/android/music/common/TrackActionButton;

    .line 232
    .line 233
    int-to-float v4, v6

    .line 234
    invoke-static {v0, v4}, Lq8/G0;->y(Landroid/view/View;F)V

    .line 235
    .line 236
    .line 237
    :cond_11
    and-long v2, v2, v24

    .line 238
    .line 239
    cmp-long v0, v2, v22

    .line 240
    .line 241
    if-eqz v0, :cond_12

    .line 242
    .line 243
    iget-object v6, v1, Lq8/nd;->a0:Lcom/apple/android/music/common/TrackActionButton;

    .line 244
    .line 245
    const/4 v15, 0x1

    .line 246
    move/from16 v16, v19

    .line 247
    .line 248
    invoke-static/range {v6 .. v16}, Lcom/apple/android/music/common/a;->a(Lcom/apple/android/music/common/a;Lcom/apple/android/music/model/CollectionItemView;Lq8/w0;Lcom/apple/android/music/common/R0;ZZZIZZZ)V

    .line 249
    .line 250
    .line 251
    :cond_12
    return-void

    .line 252
    :catchall_0
    move-exception v0

    .line 253
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 254
    throw v0
.end method

.method public final o0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/nd;->g0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/od;->m0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/od;->m0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xd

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

.method public final p0(Lq8/w0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/nd;->h0:Lq8/w0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/od;->m0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/od;->m0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x2d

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

.method public final q0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/nd;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/od;->m0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/od;->m0:J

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

.method public final r0(Lcom/apple/android/music/common/R0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/nd;->c0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/od;->m0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x400

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/od;->m0:J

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

.method public final s0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/nd;->k0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/od;->m0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x80

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/od;->m0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xce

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
    iput p1, p0, Lq8/nd;->d0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/od;->m0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/od;->m0:J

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

.method public final t0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/nd;->f0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/od;->m0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/od;->m0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xdb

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

.method public final u0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/nd;->e0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/od;->m0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/od;->m0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xe9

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
    iget-wide v0, p0, Lq8/od;->m0:J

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

.method public final v0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/nd;->j0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/od;->m0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/od;->m0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xfe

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

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x800

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/od;->m0:J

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
