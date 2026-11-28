.class public final Lq8/V3;
.super Lq8/U3;
.source "MusicApp"


# instance fields
.field public final f0:Landroid/widget/FrameLayout;

.field public g0:J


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
    const/4 v2, 0x5

    .line 8
    aget-object v2, v0, v2

    .line 9
    .line 10
    move-object v7, v2

    .line 11
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 12
    .line 13
    const/4 v2, 0x3

    .line 14
    aget-object v2, v0, v2

    .line 15
    .line 16
    move-object v8, v2

    .line 17
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    aget-object v2, v0, v2

    .line 21
    .line 22
    move-object v5, v2

    .line 23
    check-cast v5, Landroid/widget/ImageView;

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    aget-object v2, v0, v2

    .line 27
    .line 28
    move-object v9, v2

    .line 29
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 30
    .line 31
    move-object v3, p0

    .line 32
    move-object v6, p1

    .line 33
    move-object v4, p2

    .line 34
    invoke-direct/range {v3 .. v9}, Lq8/U3;-><init>(Landroid/view/View;Landroid/widget/ImageView;Landroidx/databinding/f;Lcom/apple/android/music/common/views/CustomTextButton;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 35
    .line 36
    .line 37
    const-wide/16 p0, -0x1

    .line 38
    .line 39
    iput-wide p0, v3, Lq8/V3;->g0:J

    .line 40
    .line 41
    iget-object p0, v3, Lq8/U3;->X:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 42
    .line 43
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object p0, v3, Lq8/U3;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 47
    .line 48
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p0, v3, Lq8/U3;->Z:Landroid/widget/ImageView;

    .line 52
    .line 53
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object p0, v3, Lq8/U3;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 57
    .line 58
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    const/4 p0, 0x0

    .line 62
    aget-object p0, v0, p0

    .line 63
    .line 64
    check-cast p0, Landroid/widget/LinearLayout;

    .line 65
    .line 66
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    const/4 p0, 0x4

    .line 70
    aget-object p0, v0, p0

    .line 71
    .line 72
    check-cast p0, Landroid/widget/FrameLayout;

    .line 73
    .line 74
    iput-object p0, v3, Lq8/V3;->f0:Landroid/widget/FrameLayout;

    .line 75
    .line 76
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    const p0, 0x7f0a02dc

    .line 80
    .line 81
    .line 82
    invoke-virtual {v4, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3}, Lq8/V3;->x()V

    .line 86
    .line 87
    .line 88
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
    iget-wide p2, p0, Lq8/V3;->g0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/V3;->g0:J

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
    iget-wide p2, p0, Lq8/V3;->g0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x10

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/V3;->g0:J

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
    const/16 p3, 0x6c

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/V3;->g0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x20

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/V3;->g0:J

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
    :goto_0
    const/4 p0, 0x0

    .line 57
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x184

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
    iput-boolean p1, p0, Lq8/U3;->d0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/V3;->g0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/V3;->g0:J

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
    const/16 v1, 0x5f

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 38
    .line 39
    iput-object p2, p0, Lq8/U3;->e0:Lcom/apple/android/music/common/R0;

    .line 40
    .line 41
    return v0

    .line 42
    :cond_1
    const/4 v1, 0x0

    .line 43
    const/16 v2, 0x5c

    .line 44
    .line 45
    if-ne v2, p1, :cond_2

    .line 46
    .line 47
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 48
    .line 49
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 50
    .line 51
    .line 52
    iput-object p2, p0, Lq8/U3;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 53
    .line 54
    monitor-enter p0

    .line 55
    :try_start_2
    iget-wide p1, p0, Lq8/V3;->g0:J

    .line 56
    .line 57
    const-wide/16 v3, 0x1

    .line 58
    .line 59
    or-long/2addr p1, v3

    .line 60
    iput-wide p1, p0, Lq8/V3;->g0:J

    .line 61
    .line 62
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 63
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 67
    .line 68
    .line 69
    return v0

    .line 70
    :catchall_1
    move-exception p1

    .line 71
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 72
    throw p1

    .line 73
    :cond_2
    const/16 v2, 0x17d

    .line 74
    .line 75
    if-ne v2, p1, :cond_3

    .line 76
    .line 77
    check-cast p2, Ljava/lang/Boolean;

    .line 78
    .line 79
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    iput-boolean p1, p0, Lq8/U3;->c0:Z

    .line 84
    .line 85
    monitor-enter p0

    .line 86
    :try_start_4
    iget-wide p1, p0, Lq8/V3;->g0:J

    .line 87
    .line 88
    const-wide/16 v3, 0x8

    .line 89
    .line 90
    or-long/2addr p1, v3

    .line 91
    iput-wide p1, p0, Lq8/V3;->g0:J

    .line 92
    .line 93
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 94
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 98
    .line 99
    .line 100
    return v0

    .line 101
    :catchall_2
    move-exception p1

    .line 102
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 103
    throw p1

    .line 104
    :cond_3
    return v1
.end method

.method public final l()V
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/V3;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/V3;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/U3;->d0:Z

    .line 12
    .line 13
    iget-object v6, v1, Lq8/U3;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/U3;->c0:Z

    .line 16
    .line 17
    const-wide/16 v8, 0x42

    .line 18
    .line 19
    and-long v10, v2, v8

    .line 20
    .line 21
    cmp-long v10, v10, v4

    .line 22
    .line 23
    const/16 v11, 0x8

    .line 24
    .line 25
    const/4 v12, 0x0

    .line 26
    if-eqz v10, :cond_3

    .line 27
    .line 28
    if-eqz v10, :cond_1

    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    const-wide/16 v13, 0x100

    .line 33
    .line 34
    :goto_0
    or-long/2addr v2, v13

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    const-wide/16 v13, 0x80

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_2
    move v0, v11

    .line 43
    goto :goto_3

    .line 44
    :cond_3
    :goto_2
    move v0, v12

    .line 45
    :goto_3
    const-wide/16 v13, 0x71

    .line 46
    .line 47
    and-long/2addr v13, v2

    .line 48
    cmp-long v10, v13, v4

    .line 49
    .line 50
    const-wide/16 v13, 0x51

    .line 51
    .line 52
    const-wide/16 v15, 0x61

    .line 53
    .line 54
    const-wide/16 v17, 0x41

    .line 55
    .line 56
    const/16 v19, 0x0

    .line 57
    .line 58
    if-eqz v10, :cond_7

    .line 59
    .line 60
    and-long v20, v2, v17

    .line 61
    .line 62
    cmp-long v10, v20, v4

    .line 63
    .line 64
    if-eqz v10, :cond_4

    .line 65
    .line 66
    if-eqz v6, :cond_4

    .line 67
    .line 68
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getLabel()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v10

    .line 72
    goto :goto_4

    .line 73
    :cond_4
    move-object/from16 v10, v19

    .line 74
    .line 75
    :goto_4
    and-long v20, v2, v15

    .line 76
    .line 77
    cmp-long v20, v20, v4

    .line 78
    .line 79
    if-eqz v20, :cond_5

    .line 80
    .line 81
    if-eqz v6, :cond_5

    .line 82
    .line 83
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getDescription()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v20

    .line 87
    goto :goto_5

    .line 88
    :cond_5
    move-object/from16 v20, v19

    .line 89
    .line 90
    :goto_5
    and-long v21, v2, v13

    .line 91
    .line 92
    cmp-long v21, v21, v4

    .line 93
    .line 94
    if-eqz v21, :cond_6

    .line 95
    .line 96
    if-eqz v6, :cond_6

    .line 97
    .line 98
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v19

    .line 102
    :cond_6
    move-object/from16 v6, v20

    .line 103
    .line 104
    move-wide/from16 v25, v4

    .line 105
    .line 106
    move-object/from16 v4, v19

    .line 107
    .line 108
    move-wide/from16 v19, v25

    .line 109
    .line 110
    goto :goto_6

    .line 111
    :cond_7
    move-object/from16 v6, v19

    .line 112
    .line 113
    move-object v10, v6

    .line 114
    move-wide/from16 v19, v4

    .line 115
    .line 116
    move-object v4, v10

    .line 117
    :goto_6
    const-wide/16 v21, 0x48

    .line 118
    .line 119
    and-long v23, v2, v21

    .line 120
    .line 121
    cmp-long v5, v23, v19

    .line 122
    .line 123
    if-eqz v5, :cond_b

    .line 124
    .line 125
    if-eqz v5, :cond_9

    .line 126
    .line 127
    if-eqz v7, :cond_8

    .line 128
    .line 129
    const-wide/16 v23, 0x400

    .line 130
    .line 131
    :goto_7
    or-long v2, v2, v23

    .line 132
    .line 133
    goto :goto_8

    .line 134
    :cond_8
    const-wide/16 v23, 0x200

    .line 135
    .line 136
    goto :goto_7

    .line 137
    :cond_9
    :goto_8
    if-eqz v7, :cond_a

    .line 138
    .line 139
    move v11, v12

    .line 140
    :cond_a
    move v12, v11

    .line 141
    :cond_b
    and-long v17, v2, v17

    .line 142
    .line 143
    cmp-long v5, v17, v19

    .line 144
    .line 145
    if-eqz v5, :cond_c

    .line 146
    .line 147
    iget-object v5, v1, Lq8/U3;->X:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 148
    .line 149
    invoke-static {v5, v10}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 150
    .line 151
    .line 152
    :cond_c
    and-long v10, v2, v15

    .line 153
    .line 154
    cmp-long v5, v10, v19

    .line 155
    .line 156
    if-eqz v5, :cond_d

    .line 157
    .line 158
    iget-object v5, v1, Lq8/U3;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 159
    .line 160
    invoke-static {v5, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 161
    .line 162
    .line 163
    :cond_d
    and-long v5, v2, v8

    .line 164
    .line 165
    cmp-long v5, v5, v19

    .line 166
    .line 167
    if-eqz v5, :cond_e

    .line 168
    .line 169
    iget-object v5, v1, Lq8/U3;->Z:Landroid/widget/ImageView;

    .line 170
    .line 171
    invoke-virtual {v5, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 172
    .line 173
    .line 174
    :cond_e
    and-long v5, v2, v13

    .line 175
    .line 176
    cmp-long v0, v5, v19

    .line 177
    .line 178
    if-eqz v0, :cond_f

    .line 179
    .line 180
    iget-object v0, v1, Lq8/U3;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 181
    .line 182
    invoke-static {v0, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 183
    .line 184
    .line 185
    :cond_f
    and-long v2, v2, v21

    .line 186
    .line 187
    cmp-long v0, v2, v19

    .line 188
    .line 189
    if-eqz v0, :cond_10

    .line 190
    .line 191
    iget-object v0, v1, Lq8/V3;->f0:Landroid/widget/FrameLayout;

    .line 192
    .line 193
    invoke-virtual {v0, v12}, Landroid/view/View;->setVisibility(I)V

    .line 194
    .line 195
    .line 196
    :cond_10
    return-void

    .line 197
    :catchall_0
    move-exception v0

    .line 198
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 199
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/V3;->g0:J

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
    iput-wide v0, p0, Lq8/V3;->g0:J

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
