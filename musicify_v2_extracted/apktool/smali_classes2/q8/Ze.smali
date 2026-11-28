.class public final Lq8/Ze;
.super Lq8/o;
.source "MusicApp"


# instance fields
.field public final b0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final c0:Lcom/apple/android/music/common/SwipingGridViewExpanded;

.field public d0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    const/4 v0, 0x3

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
    invoke-direct {p0, p1, p2, v2}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 9
    .line 10
    .line 11
    const-wide/16 v3, -0x1

    .line 12
    .line 13
    iput-wide v3, p0, Lq8/Ze;->d0:J

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    aget-object p1, v0, p1

    .line 17
    .line 18
    check-cast p1, Landroid/widget/LinearLayout;

    .line 19
    .line 20
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    aget-object p1, v0, v2

    .line 24
    .line 25
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 26
    .line 27
    iput-object p1, p0, Lq8/Ze;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 28
    .line 29
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    const/4 p1, 0x2

    .line 33
    aget-object p1, v0, p1

    .line 34
    .line 35
    check-cast p1, Lcom/apple/android/music/common/SwipingGridViewExpanded;

    .line 36
    .line 37
    iput-object p1, p0, Lq8/Ze;->c0:Lcom/apple/android/music/common/SwipingGridViewExpanded;

    .line 38
    .line 39
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    const p1, 0x7f0a02dc

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lq8/Ze;->x()V

    .line 49
    .line 50
    .line 51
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
    iget-wide p2, p0, Lq8/Ze;->d0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/Ze;->d0:J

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
    iget-wide p2, p0, Lq8/Ze;->d0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x10

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/Ze;->d0:J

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
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x55

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/util/List;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/o;->X:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/Ze;->d0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x2

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/Ze;->d0:J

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
    const/16 v1, 0x5f

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/o;->Z:Ljava/lang/Object;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/Ze;->d0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x4

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/Ze;->d0:J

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
    const/16 v1, 0x2d

    .line 57
    .line 58
    if-ne v1, p1, :cond_2

    .line 59
    .line 60
    check-cast p2, Lq8/w0;

    .line 61
    .line 62
    iput-object p2, p0, Lq8/o;->Y:Ljava/lang/Object;

    .line 63
    .line 64
    monitor-enter p0

    .line 65
    :try_start_4
    iget-wide p1, p0, Lq8/Ze;->d0:J

    .line 66
    .line 67
    const-wide/16 v2, 0x8

    .line 68
    .line 69
    or-long/2addr p1, v2

    .line 70
    iput-wide p1, p0, Lq8/Ze;->d0:J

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
    const/4 v1, 0x0

    .line 84
    const/16 v2, 0x5c

    .line 85
    .line 86
    if-ne v2, p1, :cond_3

    .line 87
    .line 88
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 89
    .line 90
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 91
    .line 92
    .line 93
    iput-object p2, p0, Lq8/o;->a0:Ljava/io/Serializable;

    .line 94
    .line 95
    monitor-enter p0

    .line 96
    :try_start_6
    iget-wide p1, p0, Lq8/Ze;->d0:J

    .line 97
    .line 98
    const-wide/16 v3, 0x1

    .line 99
    .line 100
    or-long/2addr p1, v3

    .line 101
    iput-wide p1, p0, Lq8/Ze;->d0:J

    .line 102
    .line 103
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 104
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 108
    .line 109
    .line 110
    return v0

    .line 111
    :catchall_3
    move-exception p1

    .line 112
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 113
    throw p1

    .line 114
    :cond_3
    return v1
.end method

.method public final l()V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Ze;->d0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Ze;->d0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/o;->X:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Ljava/util/List;

    .line 14
    .line 15
    iget-object v6, v1, Lq8/o;->Z:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v6, Lcom/apple/android/music/common/R0;

    .line 18
    .line 19
    iget-object v7, v1, Lq8/o;->Y:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v7, Lq8/w0;

    .line 22
    .line 23
    iget-object v8, v1, Lq8/o;->a0:Ljava/io/Serializable;

    .line 24
    .line 25
    check-cast v8, Lcom/apple/android/music/model/CollectionItemView;

    .line 26
    .line 27
    const-wide/16 v9, 0x31

    .line 28
    .line 29
    and-long v11, v2, v9

    .line 30
    .line 31
    cmp-long v11, v11, v4

    .line 32
    .line 33
    const-wide/16 v12, 0x200

    .line 34
    .line 35
    const-wide/16 v14, 0x21

    .line 36
    .line 37
    const/16 v16, 0x0

    .line 38
    .line 39
    const/16 v17, 0x0

    .line 40
    .line 41
    if-eqz v11, :cond_8

    .line 42
    .line 43
    and-long v18, v2, v14

    .line 44
    .line 45
    cmp-long v11, v18, v4

    .line 46
    .line 47
    const/16 v18, 0x1

    .line 48
    .line 49
    if-eqz v11, :cond_4

    .line 50
    .line 51
    if-eqz v8, :cond_0

    .line 52
    .line 53
    move/from16 v19, v18

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    move/from16 v19, v17

    .line 57
    .line 58
    :goto_0
    if-eqz v11, :cond_2

    .line 59
    .line 60
    if-eqz v19, :cond_1

    .line 61
    .line 62
    const-wide/16 v20, 0x80

    .line 63
    .line 64
    :goto_1
    or-long v2, v2, v20

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_1
    const-wide/16 v20, 0x40

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_2
    :goto_2
    if-eqz v19, :cond_3

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_3
    const/16 v11, 0x8

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_4
    :goto_3
    move/from16 v11, v17

    .line 77
    .line 78
    :goto_4
    if-eqz v8, :cond_5

    .line 79
    .line 80
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v19

    .line 84
    goto :goto_5

    .line 85
    :cond_5
    move-object/from16 v19, v16

    .line 86
    .line 87
    :goto_5
    if-nez v19, :cond_6

    .line 88
    .line 89
    move/from16 v17, v18

    .line 90
    .line 91
    :cond_6
    and-long v18, v2, v9

    .line 92
    .line 93
    cmp-long v18, v18, v4

    .line 94
    .line 95
    if-eqz v18, :cond_9

    .line 96
    .line 97
    if-eqz v17, :cond_7

    .line 98
    .line 99
    or-long/2addr v2, v12

    .line 100
    goto :goto_6

    .line 101
    :cond_7
    const-wide/16 v18, 0x100

    .line 102
    .line 103
    or-long v2, v2, v18

    .line 104
    .line 105
    goto :goto_6

    .line 106
    :cond_8
    move/from16 v11, v17

    .line 107
    .line 108
    :cond_9
    :goto_6
    and-long/2addr v12, v2

    .line 109
    cmp-long v12, v12, v4

    .line 110
    .line 111
    if-eqz v12, :cond_a

    .line 112
    .line 113
    if-eqz v8, :cond_a

    .line 114
    .line 115
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getReason()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v12

    .line 119
    goto :goto_7

    .line 120
    :cond_a
    move-object/from16 v12, v16

    .line 121
    .line 122
    :goto_7
    and-long/2addr v9, v2

    .line 123
    cmp-long v9, v9, v4

    .line 124
    .line 125
    if-eqz v9, :cond_b

    .line 126
    .line 127
    if-eqz v17, :cond_b

    .line 128
    .line 129
    move-object/from16 v16, v12

    .line 130
    .line 131
    :cond_b
    move-object/from16 v10, v16

    .line 132
    .line 133
    if-eqz v9, :cond_c

    .line 134
    .line 135
    iget-object v9, v1, Lq8/Ze;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 136
    .line 137
    invoke-static {v9, v10}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 138
    .line 139
    .line 140
    :cond_c
    and-long v9, v2, v14

    .line 141
    .line 142
    cmp-long v9, v9, v4

    .line 143
    .line 144
    if-eqz v9, :cond_d

    .line 145
    .line 146
    iget-object v9, v1, Lq8/Ze;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 147
    .line 148
    invoke-virtual {v9, v11}, Landroid/view/View;->setVisibility(I)V

    .line 149
    .line 150
    .line 151
    iget-object v9, v1, Lq8/Ze;->c0:Lcom/apple/android/music/common/SwipingGridViewExpanded;

    .line 152
    .line 153
    invoke-virtual {v9, v8}, Lcom/apple/android/music/common/SwipingGridViewExpanded;->setGroupItem(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 154
    .line 155
    .line 156
    :cond_d
    const-wide/16 v8, 0x28

    .line 157
    .line 158
    and-long/2addr v8, v2

    .line 159
    cmp-long v8, v8, v4

    .line 160
    .line 161
    if-eqz v8, :cond_e

    .line 162
    .line 163
    iget-object v8, v1, Lq8/Ze;->c0:Lcom/apple/android/music/common/SwipingGridViewExpanded;

    .line 164
    .line 165
    invoke-virtual {v8, v7}, Lcom/apple/android/music/common/SwipingGridViewExpanded;->setBindingComponent(Lq8/w0;)V

    .line 166
    .line 167
    .line 168
    :cond_e
    const-wide/16 v7, 0x24

    .line 169
    .line 170
    and-long/2addr v7, v2

    .line 171
    cmp-long v7, v7, v4

    .line 172
    .line 173
    if-eqz v7, :cond_f

    .line 174
    .line 175
    iget-object v7, v1, Lq8/Ze;->c0:Lcom/apple/android/music/common/SwipingGridViewExpanded;

    .line 176
    .line 177
    invoke-virtual {v7, v6}, Lcom/apple/android/music/common/SwipingGridViewExpanded;->setController(Lcom/apple/android/music/common/R0;)V

    .line 178
    .line 179
    .line 180
    :cond_f
    const-wide/16 v6, 0x22

    .line 181
    .line 182
    and-long/2addr v2, v6

    .line 183
    cmp-long v2, v2, v4

    .line 184
    .line 185
    if-eqz v2, :cond_10

    .line 186
    .line 187
    iget-object v1, v1, Lq8/Ze;->c0:Lcom/apple/android/music/common/SwipingGridViewExpanded;

    .line 188
    .line 189
    invoke-virtual {v1, v0}, Lcom/apple/android/music/common/SwipingGridViewExpanded;->setGroupItemList(Ljava/util/List;)V

    .line 190
    .line 191
    .line 192
    :cond_10
    return-void

    .line 193
    :catchall_0
    move-exception v0

    .line 194
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 195
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Ze;->d0:J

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
    iput-wide v0, p0, Lq8/Ze;->d0:J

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
