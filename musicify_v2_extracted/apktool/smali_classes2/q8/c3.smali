.class public final Lq8/c3;
.super Lq8/b3;
.source "MusicApp"


# instance fields
.field public final c0:Lcom/apple/android/music/download/views/DownloadProgressButton;

.field public d0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 8
    .line 9
    .line 10
    const-wide/16 v3, -0x1

    .line 11
    .line 12
    iput-wide v3, p0, Lq8/c3;->d0:J

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    aget-object p1, v2, p1

    .line 16
    .line 17
    check-cast p1, Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 18
    .line 19
    iput-object p1, p0, Lq8/c3;->c0:Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    const p1, 0x7f0a02dc

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lq8/c3;->x()V

    .line 31
    .line 32
    .line 33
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
    check-cast p3, Lcom/apple/android/music/model/BaseContentItem;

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
    iget-wide p2, p0, Lq8/c3;->d0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/c3;->d0:J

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
    const/16 p3, 0x115

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/c3;->d0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x20

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/c3;->d0:J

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
    :goto_0
    const/4 p0, 0x0

    .line 40
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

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
    invoke-virtual {p0, p1}, Lq8/c3;->q0(Z)V

    .line 13
    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    const/16 v0, 0xd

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
    invoke-virtual {p0, p1}, Lq8/c3;->o0(Z)V

    .line 27
    .line 28
    .line 29
    return v1

    .line 30
    :cond_1
    const/16 v0, 0x157

    .line 31
    .line 32
    if-ne v0, p1, :cond_2

    .line 33
    .line 34
    check-cast p2, Ljava/lang/Float;

    .line 35
    .line 36
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    invoke-virtual {p0, p1}, Lq8/c3;->setProgress(F)V

    .line 41
    .line 42
    .line 43
    return v1

    .line 44
    :cond_2
    const/16 v0, 0x5f

    .line 45
    .line 46
    if-ne v0, p1, :cond_3

    .line 47
    .line 48
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 49
    .line 50
    iput-object p2, p0, Lq8/b3;->Y:Lcom/apple/android/music/common/R0;

    .line 51
    .line 52
    return v1

    .line 53
    :cond_3
    const/16 v0, 0x158

    .line 54
    .line 55
    if-ne v0, p1, :cond_4

    .line 56
    .line 57
    check-cast p2, Lcom/apple/android/music/model/BaseContentItem;

    .line 58
    .line 59
    invoke-virtual {p0, p2}, Lq8/c3;->r0(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 60
    .line 61
    .line 62
    return v1

    .line 63
    :cond_4
    const/4 p0, 0x0

    .line 64
    return p0
.end method

.method public final l()V
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/c3;->d0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/c3;->d0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/b3;->Z:Z

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/b3;->a0:Z

    .line 14
    .line 15
    iget v7, v1, Lq8/b3;->b0:F

    .line 16
    .line 17
    iget-object v8, v1, Lq8/b3;->X:Lcom/apple/android/music/model/BaseContentItem;

    .line 18
    .line 19
    const-wide/16 v9, 0x4f

    .line 20
    .line 21
    and-long v11, v2, v9

    .line 22
    .line 23
    cmp-long v11, v11, v4

    .line 24
    .line 25
    const-wide/16 v12, 0x48

    .line 26
    .line 27
    if-eqz v11, :cond_0

    .line 28
    .line 29
    and-long v14, v2, v12

    .line 30
    .line 31
    cmp-long v14, v14, v4

    .line 32
    .line 33
    if-eqz v14, :cond_0

    .line 34
    .line 35
    iget-object v14, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 36
    .line 37
    invoke-virtual {v14}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object v14

    .line 41
    invoke-static {v7, v14}, Lcom/apple/android/music/common/TrackActionButton;->i(FLandroid/content/Context;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v14

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    const/4 v14, 0x0

    .line 47
    :goto_0
    const-wide/16 v15, 0x6f

    .line 48
    .line 49
    and-long/2addr v15, v2

    .line 50
    cmp-long v15, v15, v4

    .line 51
    .line 52
    const-wide/16 v16, 0x61

    .line 53
    .line 54
    const/high16 v18, -0x40800000    # -1.0f

    .line 55
    .line 56
    const-wide/16 v19, 0x49

    .line 57
    .line 58
    const/16 v21, 0x0

    .line 59
    .line 60
    const/16 v22, 0x0

    .line 61
    .line 62
    if-eqz v15, :cond_b

    .line 63
    .line 64
    if-eqz v11, :cond_4

    .line 65
    .line 66
    invoke-static {v8, v0, v6, v7}, Lcom/apple/android/music/common/TrackActionButton;->j(Lcom/apple/android/music/model/BaseContentItem;ZZF)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-eqz v11, :cond_2

    .line 71
    .line 72
    if-eqz v0, :cond_1

    .line 73
    .line 74
    const-wide/16 v23, 0x100

    .line 75
    .line 76
    :goto_1
    or-long v2, v2, v23

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_1
    const-wide/16 v23, 0x80

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_2
    :goto_2
    if-eqz v0, :cond_3

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_3
    const/16 v0, 0x8

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_4
    :goto_3
    move/from16 v0, v22

    .line 89
    .line 90
    :goto_4
    and-long v23, v2, v19

    .line 91
    .line 92
    cmp-long v6, v23, v4

    .line 93
    .line 94
    if-eqz v6, :cond_8

    .line 95
    .line 96
    if-eqz v8, :cond_5

    .line 97
    .line 98
    invoke-virtual {v8}, Lcom/apple/android/music/model/BaseContentItem;->getProgress()F

    .line 99
    .line 100
    .line 101
    move-result v11

    .line 102
    goto :goto_5

    .line 103
    :cond_5
    move/from16 v11, v21

    .line 104
    .line 105
    :goto_5
    cmpl-float v11, v11, v18

    .line 106
    .line 107
    if-nez v11, :cond_6

    .line 108
    .line 109
    const/4 v11, 0x1

    .line 110
    goto :goto_6

    .line 111
    :cond_6
    move/from16 v11, v22

    .line 112
    .line 113
    :goto_6
    if-eqz v6, :cond_9

    .line 114
    .line 115
    if-eqz v11, :cond_7

    .line 116
    .line 117
    const-wide/16 v23, 0x400

    .line 118
    .line 119
    :goto_7
    or-long v2, v2, v23

    .line 120
    .line 121
    goto :goto_8

    .line 122
    :cond_7
    const-wide/16 v23, 0x200

    .line 123
    .line 124
    goto :goto_7

    .line 125
    :cond_8
    move/from16 v11, v22

    .line 126
    .line 127
    :cond_9
    :goto_8
    and-long v23, v2, v16

    .line 128
    .line 129
    cmp-long v6, v23, v4

    .line 130
    .line 131
    if-eqz v6, :cond_a

    .line 132
    .line 133
    if-eqz v8, :cond_a

    .line 134
    .line 135
    invoke-virtual {v8}, Lcom/apple/android/music/model/BaseContentItem;->isLoading()Z

    .line 136
    .line 137
    .line 138
    move-result v22

    .line 139
    :cond_a
    move/from16 v6, v22

    .line 140
    .line 141
    move/from16 v22, v11

    .line 142
    .line 143
    goto :goto_9

    .line 144
    :cond_b
    move/from16 v0, v22

    .line 145
    .line 146
    move v6, v0

    .line 147
    :goto_9
    and-long v19, v2, v19

    .line 148
    .line 149
    cmp-long v8, v19, v4

    .line 150
    .line 151
    if-eqz v8, :cond_c

    .line 152
    .line 153
    if-eqz v22, :cond_d

    .line 154
    .line 155
    move/from16 v7, v18

    .line 156
    .line 157
    goto :goto_a

    .line 158
    :cond_c
    move/from16 v7, v21

    .line 159
    .line 160
    :cond_d
    :goto_a
    and-long v11, v2, v12

    .line 161
    .line 162
    cmp-long v11, v11, v4

    .line 163
    .line 164
    if-eqz v11, :cond_e

    .line 165
    .line 166
    sget v11, Landroidx/databinding/ViewDataBinding;->L:I

    .line 167
    .line 168
    const/4 v12, 0x4

    .line 169
    if-lt v11, v12, :cond_e

    .line 170
    .line 171
    iget-object v11, v1, Lq8/c3;->c0:Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 172
    .line 173
    invoke-virtual {v11, v14}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 174
    .line 175
    .line 176
    :cond_e
    and-long/2addr v9, v2

    .line 177
    cmp-long v9, v9, v4

    .line 178
    .line 179
    if-eqz v9, :cond_f

    .line 180
    .line 181
    iget-object v9, v1, Lq8/c3;->c0:Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 182
    .line 183
    invoke-virtual {v9, v0}, Landroid/view/View;->setVisibility(I)V

    .line 184
    .line 185
    .line 186
    :cond_f
    if-eqz v8, :cond_10

    .line 187
    .line 188
    iget-object v0, v1, Lq8/c3;->c0:Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 189
    .line 190
    invoke-virtual {v0, v7}, Lcom/apple/android/music/download/views/DownloadProgressButton;->setDownloadProgress(F)V

    .line 191
    .line 192
    .line 193
    :cond_10
    and-long v2, v2, v16

    .line 194
    .line 195
    cmp-long v0, v2, v4

    .line 196
    .line 197
    if-eqz v0, :cond_11

    .line 198
    .line 199
    iget-object v0, v1, Lq8/c3;->c0:Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 200
    .line 201
    invoke-virtual {v0, v6}, Lcom/apple/android/music/download/views/DownloadProgressButton;->setLoading(Z)V

    .line 202
    .line 203
    .line 204
    :cond_11
    return-void

    .line 205
    :catchall_0
    move-exception v0

    .line 206
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 207
    throw v0
.end method

.method public final o0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/b3;->a0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/c3;->d0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/c3;->d0:J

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

.method public final p0(Lcom/apple/android/music/common/R0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq8/b3;->Y:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    return-void
.end method

.method public final q0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/b3;->Z:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/c3;->d0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/c3;->d0:J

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

.method public final r0(Lcom/apple/android/music/model/BaseContentItem;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/b3;->X:Lcom/apple/android/music/model/BaseContentItem;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/c3;->d0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/c3;->d0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x158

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

.method public final setProgress(F)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/b3;->b0:F

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/c3;->d0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/c3;->d0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x157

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
    iget-wide v0, p0, Lq8/c3;->d0:J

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
    const-wide/16 v0, 0x40

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/c3;->d0:J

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
