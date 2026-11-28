.class public final Lq8/Be;
.super Lq8/Ae;
.source "MusicApp"


# instance fields
.field public final b0:Lcom/apple/android/music/download/views/SwipingDownloadProgressButton;

.field public c0:J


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
    move-result-object v0

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {p0, p1, p2, v2}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 9
    .line 10
    .line 11
    const-wide/16 v3, -0x1

    .line 12
    .line 13
    iput-wide v3, p0, Lq8/Be;->c0:J

    .line 14
    .line 15
    aget-object p1, v0, v2

    .line 16
    .line 17
    check-cast p1, Lcom/apple/android/music/download/views/SwipingDownloadProgressButton;

    .line 18
    .line 19
    iput-object p1, p0, Lq8/Be;->b0:Lcom/apple/android/music/download/views/SwipingDownloadProgressButton;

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
    invoke-virtual {p0}, Lq8/Be;->x()V

    .line 31
    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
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
    invoke-virtual {p0, p1}, Lq8/Be;->q0(Z)V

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
    invoke-virtual {p0, p1}, Lq8/Be;->o0(Z)V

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
    invoke-virtual {p0, p1}, Lq8/Be;->setProgress(F)V

    .line 41
    .line 42
    .line 43
    return v1

    .line 44
    :cond_2
    const/16 v0, 0x38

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
    invoke-virtual {p0, p1}, Lq8/Be;->p0(I)V

    .line 55
    .line 56
    .line 57
    return v1

    .line 58
    :cond_3
    const/4 p0, 0x0

    .line 59
    return p0
.end method

.method public final l()V
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Be;->c0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Be;->c0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/Ae;->X:Z

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/Ae;->Y:Z

    .line 14
    .line 15
    iget v7, v1, Lq8/Ae;->Z:F

    .line 16
    .line 17
    iget v8, v1, Lq8/Ae;->a0:I

    .line 18
    .line 19
    const-wide/16 v9, 0x1f

    .line 20
    .line 21
    and-long v11, v2, v9

    .line 22
    .line 23
    cmp-long v11, v11, v4

    .line 24
    .line 25
    const/4 v12, 0x0

    .line 26
    const/4 v13, 0x4

    .line 27
    const-wide/16 v14, 0x18

    .line 28
    .line 29
    const-wide/16 v16, 0x14

    .line 30
    .line 31
    const/16 v18, 0x0

    .line 32
    .line 33
    if-eqz v11, :cond_a

    .line 34
    .line 35
    and-long v19, v2, v16

    .line 36
    .line 37
    cmp-long v19, v19, v4

    .line 38
    .line 39
    if-eqz v19, :cond_1

    .line 40
    .line 41
    move-wide/from16 v19, v4

    .line 42
    .line 43
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 44
    .line 45
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    sget v5, Lcom/apple/android/music/common/SwipingTrackActionButton;->Q:I

    .line 50
    .line 51
    const-string v5, "context"

    .line 52
    .line 53
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const/high16 v5, -0x40800000    # -1.0f

    .line 57
    .line 58
    cmpg-float v5, v7, v5

    .line 59
    .line 60
    if-nez v5, :cond_0

    .line 61
    .line 62
    const v5, 0x7f140acc

    .line 63
    .line 64
    .line 65
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    move-wide/from16 v21, v9

    .line 73
    .line 74
    :goto_0
    move-object/from16 v18, v4

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_0
    const/16 v5, 0x64

    .line 78
    .line 79
    int-to-float v5, v5

    .line 80
    mul-float/2addr v5, v7

    .line 81
    float-to-int v5, v5

    .line 82
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    move-wide/from16 v21, v9

    .line 91
    .line 92
    const v9, 0x7f1407ba

    .line 93
    .line 94
    .line 95
    invoke-virtual {v4, v9, v5}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_1
    move-wide/from16 v19, v4

    .line 104
    .line 105
    move-wide/from16 v21, v9

    .line 106
    .line 107
    :goto_1
    sget v4, Lcom/apple/android/music/common/SwipingTrackActionButton;->Q:I

    .line 108
    .line 109
    const/4 v4, 0x1

    .line 110
    if-nez v0, :cond_5

    .line 111
    .line 112
    if-eqz v6, :cond_2

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_2
    if-ne v8, v13, :cond_3

    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_3
    const/4 v0, 0x3

    .line 119
    if-ne v8, v0, :cond_4

    .line 120
    .line 121
    goto :goto_3

    .line 122
    :cond_4
    const/4 v0, 0x0

    .line 123
    cmpl-float v0, v7, v0

    .line 124
    .line 125
    if-lez v0, :cond_5

    .line 126
    .line 127
    :goto_2
    move v0, v4

    .line 128
    goto :goto_4

    .line 129
    :cond_5
    :goto_3
    move v0, v12

    .line 130
    :goto_4
    if-eqz v11, :cond_7

    .line 131
    .line 132
    if-eqz v0, :cond_6

    .line 133
    .line 134
    const-wide/16 v5, 0x40

    .line 135
    .line 136
    :goto_5
    or-long/2addr v2, v5

    .line 137
    goto :goto_6

    .line 138
    :cond_6
    const-wide/16 v5, 0x20

    .line 139
    .line 140
    goto :goto_5

    .line 141
    :cond_7
    :goto_6
    if-eqz v0, :cond_8

    .line 142
    .line 143
    move v0, v12

    .line 144
    goto :goto_7

    .line 145
    :cond_8
    const/16 v0, 0x8

    .line 146
    .line 147
    :goto_7
    and-long v5, v2, v14

    .line 148
    .line 149
    cmp-long v5, v5, v19

    .line 150
    .line 151
    if-eqz v5, :cond_9

    .line 152
    .line 153
    if-ne v8, v13, :cond_9

    .line 154
    .line 155
    move v12, v4

    .line 156
    :cond_9
    move v4, v12

    .line 157
    move v12, v0

    .line 158
    move v0, v4

    .line 159
    :goto_8
    move-object/from16 v4, v18

    .line 160
    .line 161
    goto :goto_9

    .line 162
    :cond_a
    move-wide/from16 v19, v4

    .line 163
    .line 164
    move-wide/from16 v21, v9

    .line 165
    .line 166
    move v0, v12

    .line 167
    goto :goto_8

    .line 168
    :goto_9
    and-long v5, v2, v16

    .line 169
    .line 170
    cmp-long v5, v5, v19

    .line 171
    .line 172
    if-eqz v5, :cond_c

    .line 173
    .line 174
    sget v5, Landroidx/databinding/ViewDataBinding;->L:I

    .line 175
    .line 176
    if-lt v5, v13, :cond_b

    .line 177
    .line 178
    iget-object v5, v1, Lq8/Be;->b0:Lcom/apple/android/music/download/views/SwipingDownloadProgressButton;

    .line 179
    .line 180
    invoke-virtual {v5, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 181
    .line 182
    .line 183
    :cond_b
    iget-object v4, v1, Lq8/Be;->b0:Lcom/apple/android/music/download/views/SwipingDownloadProgressButton;

    .line 184
    .line 185
    invoke-virtual {v4, v7}, Lcom/apple/android/music/download/views/SwipingDownloadProgressButton;->setDownloadProgress(F)V

    .line 186
    .line 187
    .line 188
    :cond_c
    and-long v4, v2, v21

    .line 189
    .line 190
    cmp-long v4, v4, v19

    .line 191
    .line 192
    if-eqz v4, :cond_d

    .line 193
    .line 194
    iget-object v4, v1, Lq8/Be;->b0:Lcom/apple/android/music/download/views/SwipingDownloadProgressButton;

    .line 195
    .line 196
    invoke-virtual {v4, v12}, Landroid/view/View;->setVisibility(I)V

    .line 197
    .line 198
    .line 199
    :cond_d
    and-long/2addr v2, v14

    .line 200
    cmp-long v2, v2, v19

    .line 201
    .line 202
    if-eqz v2, :cond_e

    .line 203
    .line 204
    iget-object v1, v1, Lq8/Be;->b0:Lcom/apple/android/music/download/views/SwipingDownloadProgressButton;

    .line 205
    .line 206
    invoke-virtual {v1, v0}, Lcom/apple/android/music/download/views/SwipingDownloadProgressButton;->setLoading(Z)V

    .line 207
    .line 208
    .line 209
    :cond_e
    return-void

    .line 210
    :catchall_0
    move-exception v0

    .line 211
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 212
    throw v0
.end method

.method public final o0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/Ae;->Y:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Be;->c0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Be;->c0:J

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

.method public final p0(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/Ae;->a0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Be;->c0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Be;->c0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x38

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
    iput-boolean p1, p0, Lq8/Ae;->X:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Be;->c0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Be;->c0:J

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

.method public final setProgress(F)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/Ae;->Z:F

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Be;->c0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Be;->c0:J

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
    iget-wide v0, p0, Lq8/Be;->c0:J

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
    const-wide/16 v0, 0x10

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Be;->c0:J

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
