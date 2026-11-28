.class public final Lq8/Uf;
.super Lq8/Tf;
.source "MusicApp"


# static fields
.field public static final i0:Landroid/util/SparseIntArray;


# instance fields
.field public h0:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Landroid/util/SparseIntArray;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lq8/Uf;->i0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0b44

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x5

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a00c1

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x6

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    const v1, 0x7f0a030b

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x7

    .line 26
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 27
    .line 28
    .line 29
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
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0xbe

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/String;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/Tf;->c0:Ljava/lang/String;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/Uf;->h0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x1

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/Uf;->h0:J

    .line 17
    .line 18
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 23
    .line 24
    .line 25
    return v0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    throw p1

    .line 29
    :cond_0
    const/16 v1, 0x1a8

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/Tf;->e0:Ljava/lang/String;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/Uf;->h0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x2

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/Uf;->h0:J

    .line 44
    .line 45
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 46
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 50
    .line 51
    .line 52
    return v0

    .line 53
    :catchall_1
    move-exception p1

    .line 54
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 55
    throw p1

    .line 56
    :cond_1
    const/16 v1, 0x9

    .line 57
    .line 58
    if-ne v1, p1, :cond_2

    .line 59
    .line 60
    check-cast p2, Ljava/lang/String;

    .line 61
    .line 62
    iput-object p2, p0, Lq8/Tf;->f0:Ljava/lang/String;

    .line 63
    .line 64
    monitor-enter p0

    .line 65
    :try_start_4
    iget-wide p1, p0, Lq8/Uf;->h0:J

    .line 66
    .line 67
    const-wide/16 v2, 0x4

    .line 68
    .line 69
    or-long/2addr p1, v2

    .line 70
    iput-wide p1, p0, Lq8/Uf;->h0:J

    .line 71
    .line 72
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 73
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 77
    .line 78
    .line 79
    return v0

    .line 80
    :catchall_2
    move-exception p1

    .line 81
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 82
    throw p1

    .line 83
    :cond_2
    const/16 v1, 0x83

    .line 84
    .line 85
    if-ne v1, p1, :cond_3

    .line 86
    .line 87
    check-cast p2, Ljava/lang/Integer;

    .line 88
    .line 89
    iput-object p2, p0, Lq8/Tf;->g0:Ljava/lang/Integer;

    .line 90
    .line 91
    monitor-enter p0

    .line 92
    :try_start_6
    iget-wide p1, p0, Lq8/Uf;->h0:J

    .line 93
    .line 94
    const-wide/16 v2, 0x8

    .line 95
    .line 96
    or-long/2addr p1, v2

    .line 97
    iput-wide p1, p0, Lq8/Uf;->h0:J

    .line 98
    .line 99
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 100
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 104
    .line 105
    .line 106
    return v0

    .line 107
    :catchall_3
    move-exception p1

    .line 108
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 109
    throw p1

    .line 110
    :cond_3
    const/16 v1, 0x1b9

    .line 111
    .line 112
    if-ne v1, p1, :cond_4

    .line 113
    .line 114
    check-cast p2, Ljava/lang/String;

    .line 115
    .line 116
    iput-object p2, p0, Lq8/Tf;->d0:Ljava/lang/String;

    .line 117
    .line 118
    monitor-enter p0

    .line 119
    :try_start_8
    iget-wide p1, p0, Lq8/Uf;->h0:J

    .line 120
    .line 121
    const-wide/16 v2, 0x10

    .line 122
    .line 123
    or-long/2addr p1, v2

    .line 124
    iput-wide p1, p0, Lq8/Uf;->h0:J

    .line 125
    .line 126
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 127
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 131
    .line 132
    .line 133
    return v0

    .line 134
    :catchall_4
    move-exception p1

    .line 135
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 136
    throw p1

    .line 137
    :cond_4
    const/4 p0, 0x0

    .line 138
    return p0
.end method

.method public final l()V
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Uf;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Uf;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v8, v1, Lq8/Tf;->c0:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v0, v1, Lq8/Tf;->e0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v6, v1, Lq8/Tf;->f0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v7, v1, Lq8/Tf;->g0:Ljava/lang/Integer;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/Tf;->d0:Ljava/lang/String;

    .line 20
    .line 21
    const-wide/16 v10, 0x29

    .line 22
    .line 23
    and-long v12, v2, v10

    .line 24
    .line 25
    cmp-long v12, v12, v4

    .line 26
    .line 27
    const/16 v17, 0x0

    .line 28
    .line 29
    if-eqz v12, :cond_0

    .line 30
    .line 31
    invoke-static {v7}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 32
    .line 33
    .line 34
    move-result v7

    .line 35
    move v15, v7

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move/from16 v15, v17

    .line 38
    .line 39
    :goto_0
    const-wide/16 v18, 0x20

    .line 40
    .line 41
    and-long v12, v2, v18

    .line 42
    .line 43
    cmp-long v7, v12, v4

    .line 44
    .line 45
    const v12, 0x7f050018

    .line 46
    .line 47
    .line 48
    if-eqz v7, :cond_2

    .line 49
    .line 50
    iget-object v13, v1, Lq8/Tf;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 51
    .line 52
    invoke-virtual {v13}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 53
    .line 54
    .line 55
    move-result-object v13

    .line 56
    invoke-virtual {v13, v12}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 57
    .line 58
    .line 59
    move-result v13

    .line 60
    if-eqz v7, :cond_2

    .line 61
    .line 62
    if-eqz v13, :cond_1

    .line 63
    .line 64
    const-wide/16 v13, 0x80

    .line 65
    .line 66
    :goto_1
    or-long/2addr v2, v13

    .line 67
    goto :goto_2

    .line 68
    :cond_1
    const-wide/16 v13, 0x40

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_2
    :goto_2
    const-wide/16 v13, 0x22

    .line 72
    .line 73
    and-long/2addr v13, v2

    .line 74
    cmp-long v20, v13, v4

    .line 75
    .line 76
    const-wide/16 v13, 0x24

    .line 77
    .line 78
    and-long/2addr v13, v2

    .line 79
    cmp-long v7, v13, v4

    .line 80
    .line 81
    const-wide/16 v13, 0x30

    .line 82
    .line 83
    and-long/2addr v13, v2

    .line 84
    cmp-long v21, v13, v4

    .line 85
    .line 86
    if-eqz v7, :cond_3

    .line 87
    .line 88
    iget-object v7, v1, Lq8/Tf;->X:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 89
    .line 90
    invoke-static {v7, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 91
    .line 92
    .line 93
    :cond_3
    and-long v6, v2, v10

    .line 94
    .line 95
    cmp-long v6, v6, v4

    .line 96
    .line 97
    if-eqz v6, :cond_4

    .line 98
    .line 99
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 100
    .line 101
    check-cast v6, Lq8/w0;

    .line 102
    .line 103
    iget-object v7, v1, Lq8/Tf;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 104
    .line 105
    move v10, v12

    .line 106
    sget-object v12, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 107
    .line 108
    sget-object v13, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 109
    .line 110
    const/4 v11, 0x0

    .line 111
    const/4 v14, 0x0

    .line 112
    move-object/from16 v16, v9

    .line 113
    .line 114
    const/4 v9, 0x0

    .line 115
    move/from16 v22, v10

    .line 116
    .line 117
    const/4 v10, 0x0

    .line 118
    move-object/from16 v23, v16

    .line 119
    .line 120
    const/16 v16, 0x0

    .line 121
    .line 122
    move-wide/from16 v24, v4

    .line 123
    .line 124
    move/from16 v5, v22

    .line 125
    .line 126
    move-object/from16 v4, v23

    .line 127
    .line 128
    invoke-static/range {v6 .. v16}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 129
    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_4
    move-wide/from16 v24, v4

    .line 133
    .line 134
    move-object v4, v9

    .line 135
    move v5, v12

    .line 136
    :goto_3
    if-eqz v20, :cond_5

    .line 137
    .line 138
    iget-object v6, v1, Lq8/Tf;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 139
    .line 140
    invoke-static {v6, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 141
    .line 142
    .line 143
    :cond_5
    and-long v2, v2, v18

    .line 144
    .line 145
    cmp-long v0, v2, v24

    .line 146
    .line 147
    if-eqz v0, :cond_7

    .line 148
    .line 149
    iget-object v0, v1, Lq8/Tf;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 150
    .line 151
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v2, v5}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 156
    .line 157
    .line 158
    move-result v2

    .line 159
    if-eqz v2, :cond_6

    .line 160
    .line 161
    :goto_4
    move/from16 v2, v17

    .line 162
    .line 163
    goto :goto_5

    .line 164
    :cond_6
    const/16 v17, 0x8

    .line 165
    .line 166
    goto :goto_4

    .line 167
    :goto_5
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 168
    .line 169
    .line 170
    :cond_7
    if-eqz v21, :cond_8

    .line 171
    .line 172
    iget-object v0, v1, Lq8/Tf;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 173
    .line 174
    invoke-static {v0, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 175
    .line 176
    .line 177
    :cond_8
    return-void

    .line 178
    :catchall_0
    move-exception v0

    .line 179
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 180
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Uf;->h0:J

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
    const-wide/16 v0, 0x20

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Uf;->h0:J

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
