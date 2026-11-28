.class public final Lq8/lf;
.super Lq8/E1;
.source "MusicApp"


# instance fields
.field public final c0:Lcom/apple/android/music/download/views/DownloadProgressButton;

.field public d0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 10

    .line 1
    const/4 v0, 0x6

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v2, 0x2

    .line 8
    aget-object v2, v0, v2

    .line 9
    .line 10
    move-object v6, v2

    .line 11
    check-cast v6, Landroid/widget/LinearLayout;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    aget-object v2, v0, v2

    .line 15
    .line 16
    move-object v7, v2

    .line 17
    check-cast v7, Landroid/widget/LinearLayout;

    .line 18
    .line 19
    const/4 v2, 0x3

    .line 20
    aget-object v2, v0, v2

    .line 21
    .line 22
    move-object v8, v2

    .line 23
    check-cast v8, Lcom/apple/android/music/common/views/TintableImageView;

    .line 24
    .line 25
    const/4 v2, 0x4

    .line 26
    aget-object v2, v0, v2

    .line 27
    .line 28
    move-object v9, v2

    .line 29
    check-cast v9, Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 30
    .line 31
    move-object v3, p0

    .line 32
    move-object v4, p1

    .line 33
    move-object v5, p2

    .line 34
    invoke-direct/range {v3 .. v9}, Lq8/E1;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Lcom/apple/android/music/common/views/TintableImageView;Lcom/apple/android/music/download/views/DownloadProgressButton;)V

    .line 35
    .line 36
    .line 37
    const-wide/16 p0, -0x1

    .line 38
    .line 39
    iput-wide p0, v3, Lq8/lf;->d0:J

    .line 40
    .line 41
    iget-object p0, v3, Lq8/E1;->a0:Landroid/view/View;

    .line 42
    .line 43
    check-cast p0, Landroid/widget/LinearLayout;

    .line 44
    .line 45
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object p0, v3, Lq8/E1;->X:Landroid/view/View;

    .line 49
    .line 50
    check-cast p0, Landroid/widget/LinearLayout;

    .line 51
    .line 52
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    const/4 p0, 0x0

    .line 56
    aget-object p0, v0, p0

    .line 57
    .line 58
    check-cast p0, Landroid/widget/FrameLayout;

    .line 59
    .line 60
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    const/4 p0, 0x5

    .line 64
    aget-object p0, v0, p0

    .line 65
    .line 66
    check-cast p0, Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 67
    .line 68
    iput-object p0, v3, Lq8/lf;->c0:Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 69
    .line 70
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-object p0, v3, Lq8/E1;->b0:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast p0, Lcom/apple/android/music/common/views/TintableImageView;

    .line 76
    .line 77
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    iget-object p0, v3, Lq8/E1;->Y:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast p0, Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 83
    .line 84
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    const p0, 0x7f0a02dc

    .line 88
    .line 89
    .line 90
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v3}, Lq8/lf;->x()V

    .line 94
    .line 95
    .line 96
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
    .locals 3

    .line 1
    const/16 v0, 0x38

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    check-cast p2, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iput p1, p0, Lq8/E1;->Z:I

    .line 12
    .line 13
    monitor-enter p0

    .line 14
    :try_start_0
    iget-wide p1, p0, Lq8/lf;->d0:J

    .line 15
    .line 16
    const-wide/16 v1, 0x1

    .line 17
    .line 18
    or-long/2addr p1, v1

    .line 19
    iput-wide p1, p0, Lq8/lf;->d0:J

    .line 20
    .line 21
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x1

    .line 29
    return p0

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
    const/4 p0, 0x0

    .line 34
    return p0
.end method

.method public final l()V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/lf;->d0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/lf;->d0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/E1;->Z:I

    .line 12
    .line 13
    const-wide/16 v6, 0x3

    .line 14
    .line 15
    and-long v8, v2, v6

    .line 16
    .line 17
    cmp-long v8, v8, v4

    .line 18
    .line 19
    const/4 v9, 0x0

    .line 20
    if-eqz v8, :cond_14

    .line 21
    .line 22
    const/4 v10, 0x3

    .line 23
    const/4 v11, 0x1

    .line 24
    if-ne v0, v10, :cond_0

    .line 25
    .line 26
    move v10, v11

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v10, v9

    .line 29
    :goto_0
    if-ne v0, v11, :cond_1

    .line 30
    .line 31
    move v12, v11

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v12, v9

    .line 34
    :goto_1
    if-nez v0, :cond_2

    .line 35
    .line 36
    move v13, v11

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    move v13, v9

    .line 39
    :goto_2
    const/4 v14, 0x4

    .line 40
    if-ne v0, v14, :cond_3

    .line 41
    .line 42
    move v14, v11

    .line 43
    goto :goto_3

    .line 44
    :cond_3
    move v14, v9

    .line 45
    :goto_3
    const/4 v15, 0x2

    .line 46
    if-ne v0, v15, :cond_4

    .line 47
    .line 48
    goto :goto_4

    .line 49
    :cond_4
    move v11, v9

    .line 50
    :goto_4
    if-eqz v8, :cond_6

    .line 51
    .line 52
    if-eqz v10, :cond_5

    .line 53
    .line 54
    const-wide/16 v15, 0x80

    .line 55
    .line 56
    :goto_5
    or-long/2addr v2, v15

    .line 57
    goto :goto_6

    .line 58
    :cond_5
    const-wide/16 v15, 0x40

    .line 59
    .line 60
    goto :goto_5

    .line 61
    :cond_6
    :goto_6
    and-long v15, v2, v6

    .line 62
    .line 63
    cmp-long v0, v15, v4

    .line 64
    .line 65
    if-eqz v0, :cond_8

    .line 66
    .line 67
    if-eqz v12, :cond_7

    .line 68
    .line 69
    const-wide/16 v15, 0x20

    .line 70
    .line 71
    :goto_7
    or-long/2addr v2, v15

    .line 72
    goto :goto_8

    .line 73
    :cond_7
    const-wide/16 v15, 0x10

    .line 74
    .line 75
    goto :goto_7

    .line 76
    :cond_8
    :goto_8
    and-long v15, v2, v6

    .line 77
    .line 78
    cmp-long v0, v15, v4

    .line 79
    .line 80
    if-eqz v0, :cond_a

    .line 81
    .line 82
    if-eqz v13, :cond_9

    .line 83
    .line 84
    const-wide/16 v15, 0x800

    .line 85
    .line 86
    :goto_9
    or-long/2addr v2, v15

    .line 87
    goto :goto_a

    .line 88
    :cond_9
    const-wide/16 v15, 0x400

    .line 89
    .line 90
    goto :goto_9

    .line 91
    :cond_a
    :goto_a
    and-long v15, v2, v6

    .line 92
    .line 93
    cmp-long v0, v15, v4

    .line 94
    .line 95
    if-eqz v0, :cond_c

    .line 96
    .line 97
    if-eqz v14, :cond_b

    .line 98
    .line 99
    const-wide/16 v15, 0x200

    .line 100
    .line 101
    :goto_b
    or-long/2addr v2, v15

    .line 102
    goto :goto_c

    .line 103
    :cond_b
    const-wide/16 v15, 0x100

    .line 104
    .line 105
    goto :goto_b

    .line 106
    :cond_c
    :goto_c
    and-long v15, v2, v6

    .line 107
    .line 108
    cmp-long v0, v15, v4

    .line 109
    .line 110
    if-eqz v0, :cond_e

    .line 111
    .line 112
    if-eqz v11, :cond_d

    .line 113
    .line 114
    const-wide/16 v15, 0x8

    .line 115
    .line 116
    :goto_d
    or-long/2addr v2, v15

    .line 117
    goto :goto_e

    .line 118
    :cond_d
    const-wide/16 v15, 0x4

    .line 119
    .line 120
    goto :goto_d

    .line 121
    :cond_e
    :goto_e
    const/16 v0, 0x8

    .line 122
    .line 123
    if-eqz v10, :cond_f

    .line 124
    .line 125
    move v8, v9

    .line 126
    goto :goto_f

    .line 127
    :cond_f
    move v8, v0

    .line 128
    :goto_f
    if-eqz v12, :cond_10

    .line 129
    .line 130
    move v10, v9

    .line 131
    goto :goto_10

    .line 132
    :cond_10
    move v10, v0

    .line 133
    :goto_10
    if-eqz v13, :cond_11

    .line 134
    .line 135
    move v12, v9

    .line 136
    goto :goto_11

    .line 137
    :cond_11
    move v12, v0

    .line 138
    :goto_11
    if-eqz v14, :cond_12

    .line 139
    .line 140
    move v13, v9

    .line 141
    goto :goto_12

    .line 142
    :cond_12
    move v13, v0

    .line 143
    :goto_12
    if-eqz v11, :cond_13

    .line 144
    .line 145
    goto :goto_13

    .line 146
    :cond_13
    move v9, v0

    .line 147
    :goto_13
    move v0, v9

    .line 148
    move v9, v8

    .line 149
    goto :goto_14

    .line 150
    :cond_14
    move v0, v9

    .line 151
    move v10, v0

    .line 152
    move v11, v10

    .line 153
    move v12, v11

    .line 154
    move v13, v12

    .line 155
    move v14, v13

    .line 156
    :goto_14
    and-long/2addr v2, v6

    .line 157
    cmp-long v2, v2, v4

    .line 158
    .line 159
    if-eqz v2, :cond_15

    .line 160
    .line 161
    iget-object v2, v1, Lq8/E1;->a0:Landroid/view/View;

    .line 162
    .line 163
    check-cast v2, Landroid/widget/LinearLayout;

    .line 164
    .line 165
    invoke-virtual {v2, v9}, Landroid/view/View;->setVisibility(I)V

    .line 166
    .line 167
    .line 168
    iget-object v2, v1, Lq8/E1;->X:Landroid/view/View;

    .line 169
    .line 170
    check-cast v2, Landroid/widget/LinearLayout;

    .line 171
    .line 172
    invoke-virtual {v2, v12}, Landroid/view/View;->setVisibility(I)V

    .line 173
    .line 174
    .line 175
    iget-object v2, v1, Lq8/lf;->c0:Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 176
    .line 177
    invoke-virtual {v2, v13}, Landroid/view/View;->setVisibility(I)V

    .line 178
    .line 179
    .line 180
    iget-object v2, v1, Lq8/lf;->c0:Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 181
    .line 182
    invoke-virtual {v2, v14}, Lcom/apple/android/music/download/views/DownloadProgressButton;->setLoading(Z)V

    .line 183
    .line 184
    .line 185
    iget-object v2, v1, Lq8/E1;->b0:Ljava/lang/Object;

    .line 186
    .line 187
    check-cast v2, Lcom/apple/android/music/common/views/TintableImageView;

    .line 188
    .line 189
    invoke-virtual {v2, v10}, Landroid/view/View;->setVisibility(I)V

    .line 190
    .line 191
    .line 192
    iget-object v2, v1, Lq8/E1;->Y:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast v2, Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 195
    .line 196
    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 197
    .line 198
    .line 199
    iget-object v0, v1, Lq8/E1;->Y:Ljava/lang/Object;

    .line 200
    .line 201
    check-cast v0, Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 202
    .line 203
    invoke-virtual {v0, v11}, Lcom/apple/android/music/download/views/DownloadProgressButton;->setLoading(Z)V

    .line 204
    .line 205
    .line 206
    :cond_15
    return-void

    .line 207
    :catchall_0
    move-exception v0

    .line 208
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 209
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/lf;->d0:J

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
    const-wide/16 v0, 0x2

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/lf;->d0:J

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
