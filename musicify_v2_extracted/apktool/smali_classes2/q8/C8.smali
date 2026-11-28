.class public final Lq8/C8;
.super Lq8/y8;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final f0:LU8/b;

.field public final g0:LU8/b;

.field public h0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 12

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
    const/4 v2, 0x3

    .line 8
    aget-object v2, v0, v2

    .line 9
    .line 10
    move-object v6, v2

    .line 11
    check-cast v6, Landroid/widget/FrameLayout;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    aget-object v3, v0, v2

    .line 15
    .line 16
    move-object v7, v3

    .line 17
    check-cast v7, Landroid/widget/ImageView;

    .line 18
    .line 19
    const/4 v3, 0x4

    .line 20
    aget-object v3, v0, v3

    .line 21
    .line 22
    move-object v8, v3

    .line 23
    check-cast v8, Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 24
    .line 25
    const/4 v3, 0x5

    .line 26
    aget-object v3, v0, v3

    .line 27
    .line 28
    move-object v9, v3

    .line 29
    check-cast v9, Landroid/widget/ProgressBar;

    .line 30
    .line 31
    const/4 v11, 0x2

    .line 32
    aget-object v3, v0, v11

    .line 33
    .line 34
    move-object v10, v3

    .line 35
    check-cast v10, Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 36
    .line 37
    move-object v3, p0

    .line 38
    move-object v4, p1

    .line 39
    move-object v5, p2

    .line 40
    invoke-direct/range {v3 .. v10}, Lq8/y8;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V

    .line 41
    .line 42
    .line 43
    const-wide/16 p0, -0x1

    .line 44
    .line 45
    iput-wide p0, v3, Lq8/C8;->h0:J

    .line 46
    .line 47
    iget-object p0, v3, Lq8/y8;->Z:Landroid/view/View;

    .line 48
    .line 49
    check-cast p0, Landroid/widget/FrameLayout;

    .line 50
    .line 51
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object p0, v3, Lq8/y8;->a0:Landroid/view/View;

    .line 55
    .line 56
    check-cast p0, Landroid/widget/ImageView;

    .line 57
    .line 58
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iget-object p0, v3, Lq8/y8;->b0:Landroid/view/View;

    .line 62
    .line 63
    check-cast p0, Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 64
    .line 65
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iget-object p0, v3, Lq8/y8;->c0:Landroid/view/View;

    .line 69
    .line 70
    check-cast p0, Landroid/widget/ProgressBar;

    .line 71
    .line 72
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    const/4 p0, 0x0

    .line 76
    aget-object p0, v0, p0

    .line 77
    .line 78
    check-cast p0, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 79
    .line 80
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    iget-object p0, v3, Lq8/y8;->d0:Landroid/view/View;

    .line 84
    .line 85
    check-cast p0, Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 86
    .line 87
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    const p0, 0x7f0a02dc

    .line 91
    .line 92
    .line 93
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    new-instance p0, LU8/b;

    .line 97
    .line 98
    invoke-direct {p0, v3, v11}, LU8/b;-><init>(LU8/b$a;I)V

    .line 99
    .line 100
    .line 101
    iput-object p0, v3, Lq8/C8;->f0:LU8/b;

    .line 102
    .line 103
    new-instance p0, LU8/b;

    .line 104
    .line 105
    invoke-direct {p0, v3, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 106
    .line 107
    .line 108
    iput-object p0, v3, Lq8/C8;->g0:LU8/b;

    .line 109
    .line 110
    invoke-virtual {v3}, Lq8/C8;->x()V

    .line 111
    .line 112
    .line 113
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
    check-cast p3, Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/C8;->h0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/C8;->h0:J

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
    const/4 v0, 0x1

    .line 2
    if-eq p2, v0, :cond_1

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p2, v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p2, p0, Lq8/y8;->X:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    iget-object p0, p0, Lq8/y8;->e0:Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    check-cast p0, Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 13
    .line 14
    if-eqz p2, :cond_2

    .line 15
    .line 16
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->t(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    iget-object p2, p0, Lq8/y8;->X:Lcom/apple/android/music/common/R0;

    .line 21
    .line 22
    iget v0, p0, Lq8/y8;->Y:I

    .line 23
    .line 24
    iget-object p0, p0, Lq8/y8;->e0:Lcom/apple/android/music/model/CollectionItemView;

    .line 25
    .line 26
    check-cast p0, Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 27
    .line 28
    if-eqz p2, :cond_2

    .line 29
    .line 30
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->n(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 31
    .line 32
    .line 33
    :cond_2
    :goto_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x150

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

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
    iput p1, p0, Lq8/y8;->Y:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/C8;->h0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/C8;->h0:J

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
    const/4 v1, 0x0

    .line 34
    const/16 v2, 0x5c

    .line 35
    .line 36
    if-ne v2, p1, :cond_1

    .line 37
    .line 38
    check-cast p2, Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 39
    .line 40
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 41
    .line 42
    .line 43
    iput-object p2, p0, Lq8/y8;->e0:Lcom/apple/android/music/model/CollectionItemView;

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/C8;->h0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x1

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/C8;->h0:J

    .line 52
    .line 53
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 54
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 58
    .line 59
    .line 60
    return v0

    .line 61
    :catchall_1
    move-exception p1

    .line 62
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 63
    throw p1

    .line 64
    :cond_1
    const/16 v2, 0x5f

    .line 65
    .line 66
    if-ne v2, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 69
    .line 70
    iput-object p2, p0, Lq8/y8;->X:Lcom/apple/android/music/common/R0;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/C8;->h0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/C8;->h0:J

    .line 79
    .line 80
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 81
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 85
    .line 86
    .line 87
    return v0

    .line 88
    :catchall_2
    move-exception p1

    .line 89
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 90
    throw p1

    .line 91
    :cond_2
    return v1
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
    iget-wide v2, v1, Lq8/C8;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/C8;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/y8;->e0:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    check-cast v0, Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 14
    .line 15
    const-wide/16 v6, 0x9

    .line 16
    .line 17
    and-long v8, v2, v6

    .line 18
    .line 19
    cmp-long v8, v8, v4

    .line 20
    .line 21
    const/4 v9, 0x1

    .line 22
    const/4 v10, 0x0

    .line 23
    const/16 v11, 0x8

    .line 24
    .line 25
    const/4 v12, 0x0

    .line 26
    if-eqz v8, :cond_8

    .line 27
    .line 28
    const/4 v13, 0x0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseCollectionItemView;->isDownloaded()Z

    .line 32
    .line 33
    .line 34
    move-result v10

    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseCollectionItemView;->getTitle()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v14

    .line 39
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseCollectionItemView;->getDescription()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v15

    .line 43
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseCollectionItemView;->isAvailable()Z

    .line 44
    .line 45
    .line 46
    move-result v16

    .line 47
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseCollectionItemView;->getProgress()F

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    move-object v14, v10

    .line 53
    move-object v15, v14

    .line 54
    move v10, v12

    .line 55
    move/from16 v16, v10

    .line 56
    .line 57
    move v0, v13

    .line 58
    :goto_0
    if-eqz v8, :cond_2

    .line 59
    .line 60
    if-eqz v10, :cond_1

    .line 61
    .line 62
    const-wide/16 v17, 0x820

    .line 63
    .line 64
    :goto_1
    or-long v2, v2, v17

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_1
    const-wide/16 v17, 0x410

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_2
    :goto_2
    and-long v17, v2, v6

    .line 71
    .line 72
    cmp-long v8, v17, v4

    .line 73
    .line 74
    if-eqz v8, :cond_4

    .line 75
    .line 76
    if-eqz v16, :cond_3

    .line 77
    .line 78
    const-wide/16 v17, 0x80

    .line 79
    .line 80
    :goto_3
    or-long v2, v2, v17

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_3
    const-wide/16 v17, 0x40

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_4
    :goto_4
    if-eqz v10, :cond_5

    .line 87
    .line 88
    move v8, v12

    .line 89
    goto :goto_5

    .line 90
    :cond_5
    move v8, v11

    .line 91
    :goto_5
    if-eqz v16, :cond_6

    .line 92
    .line 93
    move/from16 v17, v12

    .line 94
    .line 95
    goto :goto_6

    .line 96
    :cond_6
    move/from16 v17, v11

    .line 97
    .line 98
    :goto_6
    cmpg-float v13, v0, v13

    .line 99
    .line 100
    if-gtz v13, :cond_7

    .line 101
    .line 102
    move v13, v9

    .line 103
    goto :goto_7

    .line 104
    :cond_7
    move v13, v12

    .line 105
    :goto_7
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    move-wide/from16 v21, v4

    .line 110
    .line 111
    move/from16 v4, v17

    .line 112
    .line 113
    move-wide/from16 v17, v21

    .line 114
    .line 115
    goto :goto_8

    .line 116
    :cond_8
    move-wide/from16 v17, v4

    .line 117
    .line 118
    move-object v14, v10

    .line 119
    move-object v15, v14

    .line 120
    move v0, v12

    .line 121
    move v4, v0

    .line 122
    move v8, v4

    .line 123
    move v10, v8

    .line 124
    move v13, v10

    .line 125
    move/from16 v16, v13

    .line 126
    .line 127
    :goto_8
    and-long v19, v2, v6

    .line 128
    .line 129
    cmp-long v5, v19, v17

    .line 130
    .line 131
    if-eqz v5, :cond_d

    .line 132
    .line 133
    if-eqz v10, :cond_9

    .line 134
    .line 135
    goto :goto_9

    .line 136
    :cond_9
    move/from16 v9, v16

    .line 137
    .line 138
    :goto_9
    if-eqz v5, :cond_b

    .line 139
    .line 140
    if-eqz v9, :cond_a

    .line 141
    .line 142
    const-wide/16 v19, 0x200

    .line 143
    .line 144
    :goto_a
    or-long v2, v2, v19

    .line 145
    .line 146
    goto :goto_b

    .line 147
    :cond_a
    const-wide/16 v19, 0x100

    .line 148
    .line 149
    goto :goto_a

    .line 150
    :cond_b
    :goto_b
    if-eqz v9, :cond_c

    .line 151
    .line 152
    move v11, v12

    .line 153
    :cond_c
    move v12, v11

    .line 154
    :cond_d
    and-long v5, v2, v6

    .line 155
    .line 156
    cmp-long v5, v5, v17

    .line 157
    .line 158
    if-eqz v5, :cond_e

    .line 159
    .line 160
    iget-object v5, v1, Lq8/y8;->Z:Landroid/view/View;

    .line 161
    .line 162
    check-cast v5, Landroid/widget/FrameLayout;

    .line 163
    .line 164
    invoke-virtual {v5, v12}, Landroid/view/View;->setVisibility(I)V

    .line 165
    .line 166
    .line 167
    iget-object v5, v1, Lq8/y8;->b0:Landroid/view/View;

    .line 168
    .line 169
    check-cast v5, Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 170
    .line 171
    invoke-static {v5, v15}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 172
    .line 173
    .line 174
    iget-object v5, v1, Lq8/y8;->b0:Landroid/view/View;

    .line 175
    .line 176
    check-cast v5, Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 177
    .line 178
    invoke-virtual {v5, v4}, Landroid/view/View;->setVisibility(I)V

    .line 179
    .line 180
    .line 181
    iget-object v4, v1, Lq8/y8;->c0:Landroid/view/View;

    .line 182
    .line 183
    check-cast v4, Landroid/widget/ProgressBar;

    .line 184
    .line 185
    invoke-virtual {v4, v13}, Landroid/widget/ProgressBar;->setIndeterminate(Z)V

    .line 186
    .line 187
    .line 188
    iget-object v4, v1, Lq8/y8;->c0:Landroid/view/View;

    .line 189
    .line 190
    check-cast v4, Landroid/widget/ProgressBar;

    .line 191
    .line 192
    invoke-virtual {v4, v0}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 193
    .line 194
    .line 195
    iget-object v0, v1, Lq8/y8;->c0:Landroid/view/View;

    .line 196
    .line 197
    check-cast v0, Landroid/widget/ProgressBar;

    .line 198
    .line 199
    invoke-virtual {v0, v8}, Landroid/view/View;->setVisibility(I)V

    .line 200
    .line 201
    .line 202
    iget-object v0, v1, Lq8/y8;->d0:Landroid/view/View;

    .line 203
    .line 204
    check-cast v0, Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 205
    .line 206
    invoke-static {v0, v14}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 207
    .line 208
    .line 209
    :cond_e
    const-wide/16 v4, 0x8

    .line 210
    .line 211
    and-long/2addr v2, v4

    .line 212
    cmp-long v0, v2, v17

    .line 213
    .line 214
    if-eqz v0, :cond_f

    .line 215
    .line 216
    iget-object v0, v1, Lq8/y8;->a0:Landroid/view/View;

    .line 217
    .line 218
    check-cast v0, Landroid/widget/ImageView;

    .line 219
    .line 220
    iget-object v2, v1, Lq8/C8;->g0:LU8/b;

    .line 221
    .line 222
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 223
    .line 224
    .line 225
    iget-object v0, v1, Lq8/y8;->b0:Landroid/view/View;

    .line 226
    .line 227
    check-cast v0, Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 228
    .line 229
    iget-object v1, v1, Lq8/C8;->f0:LU8/b;

    .line 230
    .line 231
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 232
    .line 233
    .line 234
    :cond_f
    return-void

    .line 235
    :catchall_0
    move-exception v0

    .line 236
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 237
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/C8;->h0:J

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
    const-wide/16 v0, 0x8

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/C8;->h0:J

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
