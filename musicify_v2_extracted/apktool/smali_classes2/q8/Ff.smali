.class public final Lq8/Ff;
.super Lq8/Ef;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final c0:Landroid/widget/FrameLayout;

.field public final d0:Lcom/apple/android/music/common/views/Monogram;

.field public final e0:Lcom/apple/android/music/common/CustomImageView;

.field public final f0:LU8/b;

.field public g0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 4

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
    const/4 v2, 0x3

    .line 8
    aget-object v2, v0, v2

    .line 9
    .line 10
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 11
    .line 12
    invoke-direct {p0, p1, p2, v2}, Lq8/Ef;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 13
    .line 14
    .line 15
    const-wide/16 v2, -0x1

    .line 16
    .line 17
    iput-wide v2, p0, Lq8/Ff;->g0:J

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    aget-object p1, v0, p1

    .line 21
    .line 22
    check-cast p1, Landroid/widget/FrameLayout;

    .line 23
    .line 24
    iput-object p1, p0, Lq8/Ff;->c0:Landroid/widget/FrameLayout;

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x1

    .line 30
    aget-object v2, v0, p1

    .line 31
    .line 32
    check-cast v2, Lcom/apple/android/music/common/views/Monogram;

    .line 33
    .line 34
    iput-object v2, p0, Lq8/Ff;->d0:Lcom/apple/android/music/common/views/Monogram;

    .line 35
    .line 36
    invoke-virtual {v2, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    const/4 v2, 0x2

    .line 40
    aget-object v0, v0, v2

    .line 41
    .line 42
    check-cast v0, Lcom/apple/android/music/common/CustomImageView;

    .line 43
    .line 44
    iput-object v0, p0, Lq8/Ff;->e0:Lcom/apple/android/music/common/CustomImageView;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lq8/Ef;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    const v0, 0x7f0a02dc

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    new-instance p2, LU8/b;

    .line 61
    .line 62
    invoke-direct {p2, p0, p1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 63
    .line 64
    .line 65
    iput-object p2, p0, Lq8/Ff;->f0:LU8/b;

    .line 66
    .line 67
    invoke-virtual {p0}, Lq8/Ff;->x()V

    .line 68
    .line 69
    .line 70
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
    iget-wide p2, p0, Lq8/Ff;->g0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/Ff;->g0:J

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
    const/16 p3, 0x1b9

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/Ff;->g0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x10

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/Ff;->g0:J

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
    const/16 p3, 0xbe

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/Ff;->g0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x20

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/Ff;->g0:J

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
    const/16 p3, 0x44

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/Ff;->g0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x40

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/Ff;->g0:J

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
    .locals 0

    .line 1
    iget-object p2, p0, Lq8/Ef;->Y:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget-object p0, p0, Lq8/Ef;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->x(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0xf1

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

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
    iput-boolean p1, p0, Lq8/Ef;->a0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Ff;->g0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/Ff;->g0:J

    .line 21
    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 27
    .line 28
    .line 29
    return v0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    throw p1

    .line 33
    :cond_0
    const/16 v1, 0x5c

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 38
    .line 39
    invoke-virtual {p0, p2}, Lq8/Ff;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 40
    .line 41
    .line 42
    return v0

    .line 43
    :cond_1
    const/16 v1, 0x156

    .line 44
    .line 45
    if-ne v1, p1, :cond_2

    .line 46
    .line 47
    check-cast p2, Ljava/lang/String;

    .line 48
    .line 49
    return v0

    .line 50
    :cond_2
    const/16 v1, 0x5f

    .line 51
    .line 52
    if-ne v1, p1, :cond_3

    .line 53
    .line 54
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 55
    .line 56
    iput-object p2, p0, Lq8/Ef;->Y:Lcom/apple/android/music/common/R0;

    .line 57
    .line 58
    monitor-enter p0

    .line 59
    :try_start_2
    iget-wide p1, p0, Lq8/Ff;->g0:J

    .line 60
    .line 61
    const-wide/16 v2, 0x8

    .line 62
    .line 63
    or-long/2addr p1, v2

    .line 64
    iput-wide p1, p0, Lq8/Ff;->g0:J

    .line 65
    .line 66
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 67
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 71
    .line 72
    .line 73
    return v0

    .line 74
    :catchall_1
    move-exception p1

    .line 75
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 76
    throw p1

    .line 77
    :cond_3
    const/4 p0, 0x0

    .line 78
    return p0
.end method

.method public final l()V
    .locals 55

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Ff;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Ff;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/Ef;->a0:Z

    .line 12
    .line 13
    iget-object v6, v1, Lq8/Ef;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    const-wide/16 v7, 0xc3

    .line 16
    .line 17
    and-long v9, v2, v7

    .line 18
    .line 19
    cmp-long v9, v9, v4

    .line 20
    .line 21
    const-wide/16 v10, 0x2000

    .line 22
    .line 23
    const-wide/16 v12, 0x82

    .line 24
    .line 25
    if-eqz v9, :cond_a

    .line 26
    .line 27
    and-long v15, v2, v12

    .line 28
    .line 29
    cmp-long v9, v15, v4

    .line 30
    .line 31
    if-eqz v9, :cond_1

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    const-wide/32 v15, 0xa2a0200

    .line 36
    .line 37
    .line 38
    :goto_0
    or-long/2addr v2, v15

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    const-wide/32 v15, 0x5150100

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    :goto_1
    and-long v15, v2, v7

    .line 45
    .line 46
    cmp-long v9, v15, v4

    .line 47
    .line 48
    if-eqz v9, :cond_3

    .line 49
    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    or-long/2addr v2, v10

    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const-wide/16 v15, 0x1000

    .line 55
    .line 56
    or-long/2addr v2, v15

    .line 57
    :cond_3
    :goto_2
    and-long v15, v2, v12

    .line 58
    .line 59
    cmp-long v9, v15, v4

    .line 60
    .line 61
    if-eqz v9, :cond_a

    .line 62
    .line 63
    iget-object v9, v1, Lq8/Ef;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 64
    .line 65
    invoke-virtual {v9}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 66
    .line 67
    .line 68
    move-result-object v9

    .line 69
    if-eqz v0, :cond_4

    .line 70
    .line 71
    const v15, 0x7f07054d

    .line 72
    .line 73
    .line 74
    :goto_3
    invoke-virtual {v9, v15}, Landroid/content/res/Resources;->getDimension(I)F

    .line 75
    .line 76
    .line 77
    move-result v9

    .line 78
    goto :goto_4

    .line 79
    :cond_4
    const v15, 0x7f07054e

    .line 80
    .line 81
    .line 82
    goto :goto_3

    .line 83
    :goto_4
    const v15, 0x7f07054a

    .line 84
    .line 85
    .line 86
    move-wide/from16 v16, v4

    .line 87
    .line 88
    const v4, 0x7f070550

    .line 89
    .line 90
    .line 91
    iget-object v5, v1, Lq8/Ff;->e0:Lcom/apple/android/music/common/CustomImageView;

    .line 92
    .line 93
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    if-eqz v0, :cond_5

    .line 98
    .line 99
    invoke-virtual {v5, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    goto :goto_5

    .line 104
    :cond_5
    invoke-virtual {v5, v15}, Landroid/content/res/Resources;->getDimension(I)F

    .line 105
    .line 106
    .line 107
    move-result v5

    .line 108
    :goto_5
    if-eqz v0, :cond_6

    .line 109
    .line 110
    iget-object v15, v1, Lq8/Ff;->d0:Lcom/apple/android/music/common/views/Monogram;

    .line 111
    .line 112
    invoke-virtual {v15}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 113
    .line 114
    .line 115
    move-result-object v15

    .line 116
    invoke-virtual {v15, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 117
    .line 118
    .line 119
    move-result v15

    .line 120
    move-wide/from16 v18, v7

    .line 121
    .line 122
    goto :goto_6

    .line 123
    :cond_6
    move-wide/from16 v18, v7

    .line 124
    .line 125
    iget-object v7, v1, Lq8/Ff;->d0:Lcom/apple/android/music/common/views/Monogram;

    .line 126
    .line 127
    invoke-virtual {v7}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 128
    .line 129
    .line 130
    move-result-object v7

    .line 131
    invoke-virtual {v7, v15}, Landroid/content/res/Resources;->getDimension(I)F

    .line 132
    .line 133
    .line 134
    move-result v15

    .line 135
    :goto_6
    if-eqz v0, :cond_7

    .line 136
    .line 137
    iget-object v7, v1, Lq8/Ff;->c0:Landroid/widget/FrameLayout;

    .line 138
    .line 139
    invoke-virtual {v7}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 140
    .line 141
    .line 142
    move-result-object v7

    .line 143
    invoke-virtual {v7, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 144
    .line 145
    .line 146
    move-result v4

    .line 147
    goto :goto_7

    .line 148
    :cond_7
    iget-object v4, v1, Lq8/Ff;->c0:Landroid/widget/FrameLayout;

    .line 149
    .line 150
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 151
    .line 152
    .line 153
    move-result-object v4

    .line 154
    const v7, 0x7f070549

    .line 155
    .line 156
    .line 157
    invoke-virtual {v4, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 158
    .line 159
    .line 160
    move-result v4

    .line 161
    :goto_7
    iget-object v7, v1, Lq8/Ef;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 162
    .line 163
    invoke-virtual {v7}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 164
    .line 165
    .line 166
    move-result-object v7

    .line 167
    if-eqz v0, :cond_8

    .line 168
    .line 169
    const v8, 0x7f07054f

    .line 170
    .line 171
    .line 172
    :goto_8
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    .line 173
    .line 174
    .line 175
    move-result v7

    .line 176
    goto :goto_9

    .line 177
    :cond_8
    const v8, 0x7f07054c

    .line 178
    .line 179
    .line 180
    goto :goto_8

    .line 181
    :goto_9
    if-eqz v0, :cond_9

    .line 182
    .line 183
    iget-object v8, v1, Lq8/Ff;->d0:Lcom/apple/android/music/common/views/Monogram;

    .line 184
    .line 185
    invoke-virtual {v8}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 186
    .line 187
    .line 188
    move-result-object v8

    .line 189
    move-wide/from16 v20, v10

    .line 190
    .line 191
    const v10, 0x7f070551

    .line 192
    .line 193
    .line 194
    :goto_a
    invoke-virtual {v8, v10}, Landroid/content/res/Resources;->getDimension(I)F

    .line 195
    .line 196
    .line 197
    move-result v8

    .line 198
    goto :goto_b

    .line 199
    :cond_9
    move-wide/from16 v20, v10

    .line 200
    .line 201
    iget-object v8, v1, Lq8/Ff;->d0:Lcom/apple/android/music/common/views/Monogram;

    .line 202
    .line 203
    invoke-virtual {v8}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 204
    .line 205
    .line 206
    move-result-object v8

    .line 207
    const v10, 0x7f07054b

    .line 208
    .line 209
    .line 210
    goto :goto_a

    .line 211
    :cond_a
    move-wide/from16 v16, v4

    .line 212
    .line 213
    move-wide/from16 v18, v7

    .line 214
    .line 215
    move-wide/from16 v20, v10

    .line 216
    .line 217
    const/4 v4, 0x0

    .line 218
    const/4 v5, 0x0

    .line 219
    const/4 v7, 0x0

    .line 220
    const/4 v8, 0x0

    .line 221
    const/4 v9, 0x0

    .line 222
    const/4 v15, 0x0

    .line 223
    :goto_b
    const-wide/16 v10, 0xf1

    .line 224
    .line 225
    and-long/2addr v10, v2

    .line 226
    cmp-long v10, v10, v16

    .line 227
    .line 228
    const-wide/16 v22, 0x81

    .line 229
    .line 230
    const-wide/16 v24, 0xc1

    .line 231
    .line 232
    const-wide/16 v26, 0x91

    .line 233
    .line 234
    const-wide/16 v28, 0xa1

    .line 235
    .line 236
    const/16 v30, 0x0

    .line 237
    .line 238
    if-eqz v10, :cond_21

    .line 239
    .line 240
    and-long v31, v2, v26

    .line 241
    .line 242
    cmp-long v10, v31, v16

    .line 243
    .line 244
    if-eqz v10, :cond_c

    .line 245
    .line 246
    if-eqz v6, :cond_b

    .line 247
    .line 248
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v10

    .line 252
    goto :goto_c

    .line 253
    :cond_b
    const/4 v10, 0x0

    .line 254
    :goto_c
    iget-object v11, v1, Lq8/Ff;->c0:Landroid/widget/FrameLayout;

    .line 255
    .line 256
    invoke-virtual {v11}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 257
    .line 258
    .line 259
    move-result-object v11

    .line 260
    move-wide/from16 v32, v12

    .line 261
    .line 262
    const v12, 0x7f140260

    .line 263
    .line 264
    .line 265
    filled-new-array {v10}, [Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v13

    .line 269
    invoke-virtual {v11, v12, v13}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v11

    .line 273
    goto :goto_d

    .line 274
    :cond_c
    move-wide/from16 v32, v12

    .line 275
    .line 276
    const/4 v10, 0x0

    .line 277
    const/4 v11, 0x0

    .line 278
    :goto_d
    and-long v12, v2, v28

    .line 279
    .line 280
    cmp-long v12, v12, v16

    .line 281
    .line 282
    const/4 v13, 0x1

    .line 283
    const/16 v34, 0x8

    .line 284
    .line 285
    if-eqz v12, :cond_16

    .line 286
    .line 287
    if-eqz v6, :cond_d

    .line 288
    .line 289
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v35

    .line 293
    goto :goto_e

    .line 294
    :cond_d
    const/16 v35, 0x0

    .line 295
    .line 296
    :goto_e
    if-nez v35, :cond_e

    .line 297
    .line 298
    move/from16 v36, v13

    .line 299
    .line 300
    goto :goto_f

    .line 301
    :cond_e
    move/from16 v36, v30

    .line 302
    .line 303
    :goto_f
    if-eqz v35, :cond_f

    .line 304
    .line 305
    move/from16 v37, v13

    .line 306
    .line 307
    goto :goto_10

    .line 308
    :cond_f
    move/from16 v37, v30

    .line 309
    .line 310
    :goto_10
    if-eqz v12, :cond_11

    .line 311
    .line 312
    if-eqz v36, :cond_10

    .line 313
    .line 314
    const-wide/32 v38, 0x20000000

    .line 315
    .line 316
    .line 317
    :goto_11
    or-long v2, v2, v38

    .line 318
    .line 319
    goto :goto_12

    .line 320
    :cond_10
    const-wide/32 v38, 0x10000000

    .line 321
    .line 322
    .line 323
    goto :goto_11

    .line 324
    :cond_11
    :goto_12
    and-long v38, v2, v28

    .line 325
    .line 326
    cmp-long v12, v38, v16

    .line 327
    .line 328
    if-eqz v12, :cond_13

    .line 329
    .line 330
    if-eqz v37, :cond_12

    .line 331
    .line 332
    const-wide/32 v38, 0x800000

    .line 333
    .line 334
    .line 335
    :goto_13
    or-long v2, v2, v38

    .line 336
    .line 337
    goto :goto_14

    .line 338
    :cond_12
    const-wide/32 v38, 0x400000

    .line 339
    .line 340
    .line 341
    goto :goto_13

    .line 342
    :cond_13
    :goto_14
    if-eqz v36, :cond_14

    .line 343
    .line 344
    move/from16 v12, v30

    .line 345
    .line 346
    goto :goto_15

    .line 347
    :cond_14
    move/from16 v12, v34

    .line 348
    .line 349
    :goto_15
    if-eqz v37, :cond_15

    .line 350
    .line 351
    move/from16 v36, v30

    .line 352
    .line 353
    goto :goto_16

    .line 354
    :cond_15
    move/from16 v36, v34

    .line 355
    .line 356
    goto :goto_16

    .line 357
    :cond_16
    move/from16 v12, v30

    .line 358
    .line 359
    move/from16 v36, v12

    .line 360
    .line 361
    const/16 v35, 0x0

    .line 362
    .line 363
    :goto_16
    and-long v37, v2, v24

    .line 364
    .line 365
    cmp-long v37, v37, v16

    .line 366
    .line 367
    if-eqz v37, :cond_1c

    .line 368
    .line 369
    if-eqz v6, :cond_17

    .line 370
    .line 371
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getCaption()Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v38

    .line 375
    goto :goto_17

    .line 376
    :cond_17
    const/16 v38, 0x0

    .line 377
    .line 378
    :goto_17
    if-eqz v38, :cond_18

    .line 379
    .line 380
    goto :goto_18

    .line 381
    :cond_18
    move/from16 v13, v30

    .line 382
    .line 383
    :goto_18
    if-eqz v37, :cond_1a

    .line 384
    .line 385
    if-eqz v13, :cond_19

    .line 386
    .line 387
    const-wide/32 v39, 0x8000

    .line 388
    .line 389
    .line 390
    :goto_19
    or-long v2, v2, v39

    .line 391
    .line 392
    goto :goto_1a

    .line 393
    :cond_19
    const-wide/16 v39, 0x4000

    .line 394
    .line 395
    goto :goto_19

    .line 396
    :cond_1a
    :goto_1a
    if-eqz v13, :cond_1b

    .line 397
    .line 398
    move/from16 v13, v30

    .line 399
    .line 400
    goto :goto_1b

    .line 401
    :cond_1b
    move/from16 v13, v34

    .line 402
    .line 403
    goto :goto_1b

    .line 404
    :cond_1c
    move/from16 v13, v30

    .line 405
    .line 406
    const/16 v38, 0x0

    .line 407
    .line 408
    :goto_1b
    and-long v39, v2, v22

    .line 409
    .line 410
    cmp-long v37, v39, v16

    .line 411
    .line 412
    if-eqz v37, :cond_20

    .line 413
    .line 414
    if-eqz v6, :cond_1d

    .line 415
    .line 416
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->isAvailable()Z

    .line 417
    .line 418
    .line 419
    move-result v39

    .line 420
    goto :goto_1c

    .line 421
    :cond_1d
    move/from16 v39, v30

    .line 422
    .line 423
    :goto_1c
    if-eqz v37, :cond_1f

    .line 424
    .line 425
    if-nez v39, :cond_1e

    .line 426
    .line 427
    const-wide/16 v40, 0x800

    .line 428
    .line 429
    :goto_1d
    or-long v2, v2, v40

    .line 430
    .line 431
    goto :goto_1e

    .line 432
    :cond_1e
    const-wide/16 v40, 0x400

    .line 433
    .line 434
    goto :goto_1d

    .line 435
    :cond_1f
    :goto_1e
    if-nez v39, :cond_20

    .line 436
    .line 437
    move/from16 v30, v34

    .line 438
    .line 439
    :cond_20
    move/from16 v42, v12

    .line 440
    .line 441
    move/from16 v43, v13

    .line 442
    .line 443
    move/from16 v12, v30

    .line 444
    .line 445
    move-object/from16 v46, v35

    .line 446
    .line 447
    move/from16 v13, v36

    .line 448
    .line 449
    goto :goto_1f

    .line 450
    :cond_21
    move-wide/from16 v32, v12

    .line 451
    .line 452
    move/from16 v12, v30

    .line 453
    .line 454
    move v13, v12

    .line 455
    move/from16 v42, v13

    .line 456
    .line 457
    move/from16 v43, v42

    .line 458
    .line 459
    const/4 v10, 0x0

    .line 460
    const/4 v11, 0x0

    .line 461
    const/16 v38, 0x0

    .line 462
    .line 463
    const/16 v46, 0x0

    .line 464
    .line 465
    :goto_1f
    and-long v20, v2, v20

    .line 466
    .line 467
    cmp-long v20, v20, v16

    .line 468
    .line 469
    if-eqz v20, :cond_22

    .line 470
    .line 471
    if-eqz v6, :cond_22

    .line 472
    .line 473
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getCaption()Ljava/lang/String;

    .line 474
    .line 475
    .line 476
    move-result-object v38

    .line 477
    :cond_22
    and-long v18, v2, v18

    .line 478
    .line 479
    cmp-long v6, v18, v16

    .line 480
    .line 481
    if-eqz v6, :cond_24

    .line 482
    .line 483
    if-eqz v0, :cond_23

    .line 484
    .line 485
    move-object/from16 v31, v38

    .line 486
    .line 487
    goto :goto_20

    .line 488
    :cond_23
    const/16 v31, 0x0

    .line 489
    .line 490
    :goto_20
    move-object/from16 v0, v31

    .line 491
    .line 492
    goto :goto_21

    .line 493
    :cond_24
    const/4 v0, 0x0

    .line 494
    :goto_21
    and-long v18, v2, v32

    .line 495
    .line 496
    cmp-long v18, v18, v16

    .line 497
    .line 498
    if-eqz v18, :cond_25

    .line 499
    .line 500
    iget-object v14, v1, Lq8/Ff;->c0:Landroid/widget/FrameLayout;

    .line 501
    .line 502
    sget-object v19, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 503
    .line 504
    move-wide/from16 v19, v2

    .line 505
    .line 506
    invoke-virtual {v14}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 507
    .line 508
    .line 509
    move-result-object v2

    .line 510
    float-to-int v3, v4

    .line 511
    iput v3, v2, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 512
    .line 513
    invoke-virtual {v14, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 514
    .line 515
    .line 516
    iget-object v2, v1, Lq8/Ff;->c0:Landroid/widget/FrameLayout;

    .line 517
    .line 518
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 519
    .line 520
    .line 521
    move-result-object v4

    .line 522
    iput v3, v4, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 523
    .line 524
    invoke-virtual {v2, v4}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 525
    .line 526
    .line 527
    iget-object v2, v1, Lq8/Ff;->d0:Lcom/apple/android/music/common/views/Monogram;

    .line 528
    .line 529
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 530
    .line 531
    .line 532
    move-result-object v3

    .line 533
    float-to-int v4, v15

    .line 534
    iput v4, v3, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 535
    .line 536
    invoke-virtual {v2, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 537
    .line 538
    .line 539
    iget-object v2, v1, Lq8/Ff;->d0:Lcom/apple/android/music/common/views/Monogram;

    .line 540
    .line 541
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 542
    .line 543
    .line 544
    move-result-object v3

    .line 545
    iput v4, v3, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 546
    .line 547
    invoke-virtual {v2, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 548
    .line 549
    .line 550
    iget-object v2, v1, Lq8/Ff;->d0:Lcom/apple/android/music/common/views/Monogram;

    .line 551
    .line 552
    invoke-virtual {v2, v8}, Lcom/apple/android/music/common/views/Monogram;->setInitialsSize(F)V

    .line 553
    .line 554
    .line 555
    iget-object v2, v1, Lq8/Ff;->e0:Lcom/apple/android/music/common/CustomImageView;

    .line 556
    .line 557
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 558
    .line 559
    .line 560
    move-result-object v3

    .line 561
    float-to-int v4, v5

    .line 562
    iput v4, v3, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 563
    .line 564
    invoke-virtual {v2, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 565
    .line 566
    .line 567
    iget-object v2, v1, Lq8/Ff;->e0:Lcom/apple/android/music/common/CustomImageView;

    .line 568
    .line 569
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 570
    .line 571
    .line 572
    move-result-object v3

    .line 573
    iput v4, v3, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 574
    .line 575
    invoke-virtual {v2, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 576
    .line 577
    .line 578
    iget-object v2, v1, Lq8/Ef;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 579
    .line 580
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 581
    .line 582
    .line 583
    move-result-object v3

    .line 584
    float-to-int v4, v9

    .line 585
    iput v4, v3, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 586
    .line 587
    invoke-virtual {v2, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 588
    .line 589
    .line 590
    iget-object v2, v1, Lq8/Ef;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 591
    .line 592
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 593
    .line 594
    .line 595
    move-result-object v3

    .line 596
    iput v4, v3, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 597
    .line 598
    invoke-virtual {v2, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 599
    .line 600
    .line 601
    iget-object v2, v1, Lq8/Ef;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 602
    .line 603
    invoke-static {v2, v7}, Lq8/G0;->y(Landroid/view/View;F)V

    .line 604
    .line 605
    .line 606
    iget-object v2, v1, Lq8/Ef;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 607
    .line 608
    const/4 v3, 0x0

    .line 609
    invoke-static {v2, v7, v3}, Lq8/G0;->A(Landroid/view/View;FF)V

    .line 610
    .line 611
    .line 612
    goto :goto_22

    .line 613
    :cond_25
    move-wide/from16 v19, v2

    .line 614
    .line 615
    :goto_22
    and-long v2, v19, v22

    .line 616
    .line 617
    cmp-long v2, v2, v16

    .line 618
    .line 619
    if-eqz v2, :cond_26

    .line 620
    .line 621
    iget-object v2, v1, Lq8/Ff;->c0:Landroid/widget/FrameLayout;

    .line 622
    .line 623
    invoke-virtual {v2, v12}, Landroid/view/View;->setVisibility(I)V

    .line 624
    .line 625
    .line 626
    :cond_26
    const-wide/16 v2, 0x80

    .line 627
    .line 628
    and-long v2, v19, v2

    .line 629
    .line 630
    cmp-long v2, v2, v16

    .line 631
    .line 632
    if-eqz v2, :cond_27

    .line 633
    .line 634
    iget-object v2, v1, Lq8/Ff;->c0:Landroid/widget/FrameLayout;

    .line 635
    .line 636
    iget-object v3, v1, Lq8/Ff;->f0:LU8/b;

    .line 637
    .line 638
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 639
    .line 640
    .line 641
    :cond_27
    and-long v2, v19, v26

    .line 642
    .line 643
    cmp-long v2, v2, v16

    .line 644
    .line 645
    if-eqz v2, :cond_29

    .line 646
    .line 647
    sget v2, Landroidx/databinding/ViewDataBinding;->L:I

    .line 648
    .line 649
    const/4 v3, 0x4

    .line 650
    if-lt v2, v3, :cond_28

    .line 651
    .line 652
    iget-object v2, v1, Lq8/Ff;->c0:Landroid/widget/FrameLayout;

    .line 653
    .line 654
    invoke-virtual {v2, v11}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 655
    .line 656
    .line 657
    :cond_28
    iget-object v2, v1, Lq8/Ff;->d0:Lcom/apple/android/music/common/views/Monogram;

    .line 658
    .line 659
    invoke-virtual {v2, v10}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 660
    .line 661
    .line 662
    :cond_29
    and-long v2, v19, v28

    .line 663
    .line 664
    cmp-long v2, v2, v16

    .line 665
    .line 666
    if-eqz v2, :cond_2a

    .line 667
    .line 668
    iget-object v2, v1, Lq8/Ff;->d0:Lcom/apple/android/music/common/views/Monogram;

    .line 669
    .line 670
    move/from16 v12, v42

    .line 671
    .line 672
    invoke-virtual {v2, v12}, Landroid/view/View;->setVisibility(I)V

    .line 673
    .line 674
    .line 675
    iget-object v2, v1, Lq8/Ff;->e0:Lcom/apple/android/music/common/CustomImageView;

    .line 676
    .line 677
    invoke-virtual {v2, v13}, Landroid/view/View;->setVisibility(I)V

    .line 678
    .line 679
    .line 680
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 681
    .line 682
    move-object/from16 v44, v2

    .line 683
    .line 684
    check-cast v44, Lq8/w0;

    .line 685
    .line 686
    iget-object v2, v1, Lq8/Ff;->e0:Lcom/apple/android/music/common/CustomImageView;

    .line 687
    .line 688
    const/16 v51, 0x0

    .line 689
    .line 690
    const/16 v52, 0x0

    .line 691
    .line 692
    const/16 v47, 0x0

    .line 693
    .line 694
    const/16 v48, 0x0

    .line 695
    .line 696
    const/16 v49, 0x0

    .line 697
    .line 698
    const/16 v50, 0x0

    .line 699
    .line 700
    const/16 v53, 0x0

    .line 701
    .line 702
    const/16 v54, 0x0

    .line 703
    .line 704
    move-object/from16 v45, v2

    .line 705
    .line 706
    invoke-static/range {v44 .. v54}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 707
    .line 708
    .line 709
    :cond_2a
    if-eqz v6, :cond_2b

    .line 710
    .line 711
    iget-object v2, v1, Lq8/Ef;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 712
    .line 713
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 714
    .line 715
    .line 716
    :cond_2b
    and-long v2, v19, v24

    .line 717
    .line 718
    cmp-long v0, v2, v16

    .line 719
    .line 720
    if-eqz v0, :cond_2c

    .line 721
    .line 722
    iget-object v0, v1, Lq8/Ef;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 723
    .line 724
    move/from16 v13, v43

    .line 725
    .line 726
    invoke-virtual {v0, v13}, Landroid/view/View;->setVisibility(I)V

    .line 727
    .line 728
    .line 729
    :cond_2c
    return-void

    .line 730
    :catchall_0
    move-exception v0

    .line 731
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 732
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
    iput-object p1, p0, Lq8/Ef;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/Ff;->g0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/Ff;->g0:J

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

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Ff;->g0:J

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
    iput-wide v0, p0, Lq8/Ff;->g0:J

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
