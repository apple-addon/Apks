.class public final Lq8/hb;
.super Lq8/gb;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final i0:LU8/b;

.field public j0:J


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
    const/4 v2, 0x1

    .line 8
    aget-object v3, v0, v2

    .line 9
    .line 10
    move-object v7, v3

    .line 11
    check-cast v7, Landroid/view/View;

    .line 12
    .line 13
    const/4 v3, 0x3

    .line 14
    aget-object v3, v0, v3

    .line 15
    .line 16
    move-object v8, v3

    .line 17
    check-cast v8, Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 18
    .line 19
    const/4 v3, 0x4

    .line 20
    aget-object v3, v0, v3

    .line 21
    .line 22
    move-object v9, v3

    .line 23
    check-cast v9, Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 24
    .line 25
    const/4 v3, 0x5

    .line 26
    aget-object v3, v0, v3

    .line 27
    .line 28
    move-object v10, v3

    .line 29
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    aget-object v3, v0, v3

    .line 33
    .line 34
    move-object v11, v3

    .line 35
    check-cast v11, Lcom/apple/android/music/common/views/CustomTextView;

    .line 36
    .line 37
    move-object v4, p0

    .line 38
    move-object v5, p1

    .line 39
    move-object v6, p2

    .line 40
    invoke-direct/range {v4 .. v11}, Lq8/gb;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/views/ExpandCollapseTextView;Lcom/apple/android/music/common/views/ExpandCollapseTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 41
    .line 42
    .line 43
    const-wide/16 p0, -0x1

    .line 44
    .line 45
    iput-wide p0, v4, Lq8/hb;->j0:J

    .line 46
    .line 47
    const-class p0, Lq8/w0;

    .line 48
    .line 49
    invoke-virtual {v4, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 50
    .line 51
    .line 52
    iget-object p0, v4, Lq8/gb;->X:Landroid/view/View;

    .line 53
    .line 54
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    const/4 p0, 0x0

    .line 58
    aget-object p0, v0, p0

    .line 59
    .line 60
    check-cast p0, Landroid/widget/LinearLayout;

    .line 61
    .line 62
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    iget-object p0, v4, Lq8/gb;->Y:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 66
    .line 67
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iget-object p0, v4, Lq8/gb;->Z:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 71
    .line 72
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iget-object p0, v4, Lq8/gb;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 76
    .line 77
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    iget-object p0, v4, Lq8/gb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 81
    .line 82
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    const p0, 0x7f0a02dc

    .line 86
    .line 87
    .line 88
    invoke-virtual {v6, p0, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    new-instance p0, LU8/b;

    .line 92
    .line 93
    invoke-direct {p0, v4, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 94
    .line 95
    .line 96
    iput-object p0, v4, Lq8/hb;->i0:LU8/b;

    .line 97
    .line 98
    invoke-virtual {v4}, Lq8/hb;->x()V

    .line 99
    .line 100
    .line 101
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
    iget-wide p2, p0, Lq8/hb;->j0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/hb;->j0:J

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
    const/16 p3, 0x6c

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/hb;->j0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x40

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/hb;->j0:J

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
    const/16 p3, 0x172

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/hb;->j0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x80

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/hb;->j0:J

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

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p2, p0, Lq8/gb;->d0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/gb;->e0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/gb;->c0:Lcom/apple/android/music/model/CollectionItemView;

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
    iput p1, p0, Lq8/gb;->e0:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/hb;->j0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/hb;->j0:J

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
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 39
    .line 40
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 41
    .line 42
    .line 43
    iput-object p2, p0, Lq8/gb;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/hb;->j0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x1

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/hb;->j0:J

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
    const/16 v2, 0x110

    .line 65
    .line 66
    if-ne v2, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Ljava/lang/Float;

    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    iput p1, p0, Lq8/gb;->h0:F

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/hb;->j0:J

    .line 78
    .line 79
    const-wide/16 v3, 0x4

    .line 80
    .line 81
    or-long/2addr p1, v3

    .line 82
    iput-wide p1, p0, Lq8/hb;->j0:J

    .line 83
    .line 84
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 85
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 89
    .line 90
    .line 91
    return v0

    .line 92
    :catchall_2
    move-exception p1

    .line 93
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 94
    throw p1

    .line 95
    :cond_2
    const/16 v2, 0xaa

    .line 96
    .line 97
    if-ne v2, p1, :cond_3

    .line 98
    .line 99
    check-cast p2, Ljava/lang/Boolean;

    .line 100
    .line 101
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    iput-boolean p1, p0, Lq8/gb;->f0:Z

    .line 106
    .line 107
    monitor-enter p0

    .line 108
    :try_start_6
    iget-wide p1, p0, Lq8/hb;->j0:J

    .line 109
    .line 110
    const-wide/16 v3, 0x8

    .line 111
    .line 112
    or-long/2addr p1, v3

    .line 113
    iput-wide p1, p0, Lq8/hb;->j0:J

    .line 114
    .line 115
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 116
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 120
    .line 121
    .line 122
    return v0

    .line 123
    :catchall_3
    move-exception p1

    .line 124
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 125
    throw p1

    .line 126
    :cond_3
    const/16 v2, 0x5f

    .line 127
    .line 128
    if-ne v2, p1, :cond_4

    .line 129
    .line 130
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 131
    .line 132
    iput-object p2, p0, Lq8/gb;->d0:Lcom/apple/android/music/common/R0;

    .line 133
    .line 134
    monitor-enter p0

    .line 135
    :try_start_8
    iget-wide p1, p0, Lq8/hb;->j0:J

    .line 136
    .line 137
    const-wide/16 v3, 0x10

    .line 138
    .line 139
    or-long/2addr p1, v3

    .line 140
    iput-wide p1, p0, Lq8/hb;->j0:J

    .line 141
    .line 142
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 143
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 147
    .line 148
    .line 149
    return v0

    .line 150
    :catchall_4
    move-exception p1

    .line 151
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 152
    throw p1

    .line 153
    :cond_4
    const/16 v2, 0xae

    .line 154
    .line 155
    if-ne v2, p1, :cond_5

    .line 156
    .line 157
    check-cast p2, Ljava/lang/Boolean;

    .line 158
    .line 159
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 160
    .line 161
    .line 162
    move-result p1

    .line 163
    iput-boolean p1, p0, Lq8/gb;->g0:Z

    .line 164
    .line 165
    monitor-enter p0

    .line 166
    :try_start_a
    iget-wide p1, p0, Lq8/hb;->j0:J

    .line 167
    .line 168
    const-wide/16 v3, 0x20

    .line 169
    .line 170
    or-long/2addr p1, v3

    .line 171
    iput-wide p1, p0, Lq8/hb;->j0:J

    .line 172
    .line 173
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 174
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 178
    .line 179
    .line 180
    return v0

    .line 181
    :catchall_5
    move-exception p1

    .line 182
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 183
    throw p1

    .line 184
    :cond_5
    return v1
.end method

.method public final l()V
    .locals 37

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/hb;->j0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/hb;->j0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/gb;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    iget v6, v1, Lq8/gb;->h0:F

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/gb;->f0:Z

    .line 16
    .line 17
    iget-boolean v8, v1, Lq8/gb;->g0:Z

    .line 18
    .line 19
    const-wide/16 v9, 0x1c1

    .line 20
    .line 21
    and-long/2addr v9, v2

    .line 22
    cmp-long v9, v9, v4

    .line 23
    .line 24
    const-wide/16 v10, 0x141

    .line 25
    .line 26
    const-wide/16 v12, 0x181

    .line 27
    .line 28
    const-wide/16 v14, 0x101

    .line 29
    .line 30
    const/16 v16, 0x0

    .line 31
    .line 32
    const/16 v17, 0x1

    .line 33
    .line 34
    const/16 v18, 0x8

    .line 35
    .line 36
    const/16 v19, 0x0

    .line 37
    .line 38
    if-eqz v9, :cond_d

    .line 39
    .line 40
    and-long v20, v2, v14

    .line 41
    .line 42
    cmp-long v9, v20, v4

    .line 43
    .line 44
    if-eqz v9, :cond_5

    .line 45
    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->isCompact()Z

    .line 49
    .line 50
    .line 51
    move-result v20

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    move/from16 v20, v19

    .line 54
    .line 55
    :goto_0
    if-eqz v9, :cond_2

    .line 56
    .line 57
    if-eqz v20, :cond_1

    .line 58
    .line 59
    const-wide/32 v21, 0x40400

    .line 60
    .line 61
    .line 62
    :goto_1
    or-long v2, v2, v21

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_1
    const-wide/32 v21, 0x20200

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    :goto_2
    if-eqz v20, :cond_3

    .line 70
    .line 71
    move/from16 v9, v18

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_3
    move/from16 v9, v19

    .line 75
    .line 76
    :goto_3
    if-eqz v20, :cond_4

    .line 77
    .line 78
    move/from16 v20, v19

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_4
    move/from16 v20, v18

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_5
    move/from16 v9, v19

    .line 85
    .line 86
    move/from16 v20, v9

    .line 87
    .line 88
    :goto_4
    and-long v21, v2, v12

    .line 89
    .line 90
    cmp-long v21, v21, v4

    .line 91
    .line 92
    if-eqz v21, :cond_b

    .line 93
    .line 94
    if-eqz v0, :cond_6

    .line 95
    .line 96
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v22

    .line 100
    goto :goto_5

    .line 101
    :cond_6
    move-object/from16 v22, v16

    .line 102
    .line 103
    :goto_5
    if-eqz v22, :cond_7

    .line 104
    .line 105
    move/from16 v23, v17

    .line 106
    .line 107
    goto :goto_6

    .line 108
    :cond_7
    move/from16 v23, v19

    .line 109
    .line 110
    :goto_6
    if-eqz v21, :cond_9

    .line 111
    .line 112
    if-eqz v23, :cond_8

    .line 113
    .line 114
    const-wide/16 v24, 0x1000

    .line 115
    .line 116
    :goto_7
    or-long v2, v2, v24

    .line 117
    .line 118
    goto :goto_8

    .line 119
    :cond_8
    const-wide/16 v24, 0x800

    .line 120
    .line 121
    goto :goto_7

    .line 122
    :cond_9
    :goto_8
    if-eqz v23, :cond_a

    .line 123
    .line 124
    goto :goto_9

    .line 125
    :cond_a
    move/from16 v21, v18

    .line 126
    .line 127
    goto :goto_a

    .line 128
    :cond_b
    move-object/from16 v22, v16

    .line 129
    .line 130
    :goto_9
    move/from16 v21, v19

    .line 131
    .line 132
    :goto_a
    and-long v23, v2, v10

    .line 133
    .line 134
    cmp-long v23, v23, v4

    .line 135
    .line 136
    if-eqz v23, :cond_c

    .line 137
    .line 138
    if-eqz v0, :cond_c

    .line 139
    .line 140
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getDescription()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v16

    .line 144
    :cond_c
    move-wide/from16 v35, v4

    .line 145
    .line 146
    move-object/from16 v4, v16

    .line 147
    .line 148
    move-object/from16 v5, v22

    .line 149
    .line 150
    move-wide/from16 v22, v10

    .line 151
    .line 152
    move/from16 v10, v20

    .line 153
    .line 154
    move/from16 v11, v21

    .line 155
    .line 156
    move-wide/from16 v20, v35

    .line 157
    .line 158
    goto :goto_b

    .line 159
    :cond_d
    move-wide/from16 v20, v4

    .line 160
    .line 161
    move-wide/from16 v22, v10

    .line 162
    .line 163
    move-object/from16 v4, v16

    .line 164
    .line 165
    move-object v5, v4

    .line 166
    move/from16 v9, v19

    .line 167
    .line 168
    move v10, v9

    .line 169
    move v11, v10

    .line 170
    :goto_b
    const-wide/16 v24, 0x104

    .line 171
    .line 172
    and-long v26, v2, v24

    .line 173
    .line 174
    cmp-long v16, v26, v20

    .line 175
    .line 176
    const/16 v26, 0x0

    .line 177
    .line 178
    if-eqz v16, :cond_10

    .line 179
    .line 180
    cmpl-float v27, v6, v26

    .line 181
    .line 182
    if-nez v27, :cond_e

    .line 183
    .line 184
    move/from16 v27, v17

    .line 185
    .line 186
    goto :goto_c

    .line 187
    :cond_e
    move/from16 v27, v19

    .line 188
    .line 189
    :goto_c
    if-eqz v16, :cond_11

    .line 190
    .line 191
    if-eqz v27, :cond_f

    .line 192
    .line 193
    const-wide/32 v28, 0x10000

    .line 194
    .line 195
    .line 196
    :goto_d
    or-long v2, v2, v28

    .line 197
    .line 198
    goto :goto_e

    .line 199
    :cond_f
    const-wide/32 v28, 0x8000

    .line 200
    .line 201
    .line 202
    goto :goto_d

    .line 203
    :cond_10
    move/from16 v27, v19

    .line 204
    .line 205
    :cond_11
    :goto_e
    const-wide/16 v28, 0x108

    .line 206
    .line 207
    and-long v30, v2, v28

    .line 208
    .line 209
    cmp-long v16, v30, v20

    .line 210
    .line 211
    if-eqz v16, :cond_12

    .line 212
    .line 213
    xor-int/lit8 v7, v7, 0x1

    .line 214
    .line 215
    goto :goto_f

    .line 216
    :cond_12
    move/from16 v7, v19

    .line 217
    .line 218
    :goto_f
    const-wide/16 v16, 0x121

    .line 219
    .line 220
    and-long v30, v2, v16

    .line 221
    .line 222
    cmp-long v30, v30, v20

    .line 223
    .line 224
    const-wide/16 v31, 0x2000

    .line 225
    .line 226
    if-eqz v30, :cond_14

    .line 227
    .line 228
    if-eqz v30, :cond_14

    .line 229
    .line 230
    if-eqz v8, :cond_13

    .line 231
    .line 232
    const-wide/16 v33, 0x4000

    .line 233
    .line 234
    or-long v2, v2, v33

    .line 235
    .line 236
    goto :goto_10

    .line 237
    :cond_13
    or-long v2, v2, v31

    .line 238
    .line 239
    :cond_14
    :goto_10
    and-long v30, v2, v31

    .line 240
    .line 241
    cmp-long v30, v30, v20

    .line 242
    .line 243
    if-eqz v30, :cond_15

    .line 244
    .line 245
    invoke-static {v0}, Lq8/G0;->b(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 246
    .line 247
    .line 248
    move-result v30

    .line 249
    goto :goto_11

    .line 250
    :cond_15
    move/from16 v30, v19

    .line 251
    .line 252
    :goto_11
    and-long v24, v2, v24

    .line 253
    .line 254
    cmp-long v24, v24, v20

    .line 255
    .line 256
    if-eqz v24, :cond_17

    .line 257
    .line 258
    if-eqz v27, :cond_16

    .line 259
    .line 260
    iget-object v6, v1, Lq8/gb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 261
    .line 262
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 263
    .line 264
    .line 265
    move-result-object v6

    .line 266
    move-wide/from16 v31, v12

    .line 267
    .line 268
    const v12, 0x7f0705a4

    .line 269
    .line 270
    .line 271
    invoke-virtual {v6, v12}, Landroid/content/res/Resources;->getDimension(I)F

    .line 272
    .line 273
    .line 274
    move-result v6

    .line 275
    goto :goto_12

    .line 276
    :cond_16
    move-wide/from16 v31, v12

    .line 277
    .line 278
    goto :goto_12

    .line 279
    :cond_17
    move-wide/from16 v31, v12

    .line 280
    .line 281
    move/from16 v6, v26

    .line 282
    .line 283
    :goto_12
    and-long v12, v2, v16

    .line 284
    .line 285
    cmp-long v12, v12, v20

    .line 286
    .line 287
    if-eqz v12, :cond_19

    .line 288
    .line 289
    if-eqz v8, :cond_18

    .line 290
    .line 291
    goto :goto_13

    .line 292
    :cond_18
    move/from16 v18, v30

    .line 293
    .line 294
    :goto_13
    move/from16 v8, v18

    .line 295
    .line 296
    goto :goto_14

    .line 297
    :cond_19
    move/from16 v8, v19

    .line 298
    .line 299
    :goto_14
    if-eqz v12, :cond_1a

    .line 300
    .line 301
    iget-object v12, v1, Lq8/gb;->X:Landroid/view/View;

    .line 302
    .line 303
    invoke-virtual {v12, v8}, Landroid/view/View;->setVisibility(I)V

    .line 304
    .line 305
    .line 306
    :cond_1a
    and-long v12, v2, v22

    .line 307
    .line 308
    cmp-long v8, v12, v20

    .line 309
    .line 310
    if-eqz v8, :cond_1b

    .line 311
    .line 312
    iget-object v8, v1, Lq8/gb;->Y:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 313
    .line 314
    invoke-static {v8, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 315
    .line 316
    .line 317
    iget-object v8, v1, Lq8/gb;->Z:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 318
    .line 319
    invoke-static {v8, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 320
    .line 321
    .line 322
    :cond_1b
    and-long v12, v2, v14

    .line 323
    .line 324
    cmp-long v4, v12, v20

    .line 325
    .line 326
    if-eqz v4, :cond_1c

    .line 327
    .line 328
    iget-object v4, v1, Lq8/gb;->Y:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 329
    .line 330
    invoke-virtual {v4, v9}, Landroid/view/View;->setVisibility(I)V

    .line 331
    .line 332
    .line 333
    iget-object v4, v1, Lq8/gb;->Z:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 334
    .line 335
    invoke-virtual {v4, v10}, Landroid/view/View;->setVisibility(I)V

    .line 336
    .line 337
    .line 338
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 339
    .line 340
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 341
    .line 342
    .line 343
    move-result-object v4

    .line 344
    iget-object v8, v1, Lq8/gb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 345
    .line 346
    invoke-interface {v4, v8, v0}, Lq8/w0;->c(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 347
    .line 348
    .line 349
    :cond_1c
    and-long v8, v2, v28

    .line 350
    .line 351
    cmp-long v0, v8, v20

    .line 352
    .line 353
    if-eqz v0, :cond_1d

    .line 354
    .line 355
    iget-object v0, v1, Lq8/gb;->Y:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 356
    .line 357
    invoke-virtual {v0, v7}, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->setEllipsizeEnabled(Z)V

    .line 358
    .line 359
    .line 360
    iget-object v0, v1, Lq8/gb;->Z:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 361
    .line 362
    invoke-virtual {v0, v7}, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->setEllipsizeEnabled(Z)V

    .line 363
    .line 364
    .line 365
    :cond_1d
    const-wide/16 v7, 0x100

    .line 366
    .line 367
    and-long/2addr v7, v2

    .line 368
    cmp-long v0, v7, v20

    .line 369
    .line 370
    if-eqz v0, :cond_1e

    .line 371
    .line 372
    iget-object v0, v1, Lq8/gb;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 373
    .line 374
    iget-object v4, v1, Lq8/hb;->i0:LU8/b;

    .line 375
    .line 376
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 377
    .line 378
    .line 379
    :cond_1e
    and-long v2, v2, v31

    .line 380
    .line 381
    cmp-long v0, v2, v20

    .line 382
    .line 383
    if-eqz v0, :cond_1f

    .line 384
    .line 385
    iget-object v0, v1, Lq8/gb;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 386
    .line 387
    invoke-static {v0, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 388
    .line 389
    .line 390
    iget-object v0, v1, Lq8/gb;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 391
    .line 392
    invoke-virtual {v0, v11}, Landroid/view/View;->setVisibility(I)V

    .line 393
    .line 394
    .line 395
    :cond_1f
    if-eqz v24, :cond_20

    .line 396
    .line 397
    iget-object v0, v1, Lq8/gb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 398
    .line 399
    invoke-virtual {v0}, Landroid/widget/TextView;->getLineSpacingMultiplier()F

    .line 400
    .line 401
    .line 402
    move-result v1

    .line 403
    invoke-virtual {v0, v6, v1}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 404
    .line 405
    .line 406
    :cond_20
    return-void

    .line 407
    :catchall_0
    move-exception v0

    .line 408
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 409
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/hb;->j0:J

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
    const-wide/16 v0, 0x100

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/hb;->j0:J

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
