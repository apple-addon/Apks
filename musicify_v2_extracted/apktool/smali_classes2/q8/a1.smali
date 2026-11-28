.class public final Lq8/a1;
.super Lq8/Z0;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final g0:Landroid/widget/LinearLayout;

.field public final h0:LU8/b;

.field public i0:J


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
    aget-object v3, v0, v2

    .line 9
    .line 10
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 11
    .line 12
    const/4 v4, 0x2

    .line 13
    aget-object v4, v0, v4

    .line 14
    .line 15
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextView;

    .line 16
    .line 17
    invoke-direct {p0, p1, p2, v3, v4}, Lq8/Z0;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextButton;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 18
    .line 19
    .line 20
    const-wide/16 v3, -0x1

    .line 21
    .line 22
    iput-wide v3, p0, Lq8/a1;->i0:J

    .line 23
    .line 24
    iget-object p1, p0, Lq8/Z0;->X:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lq8/Z0;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    aget-object p1, v0, p1

    .line 36
    .line 37
    check-cast p1, Landroid/widget/LinearLayout;

    .line 38
    .line 39
    iput-object p1, p0, Lq8/a1;->g0:Landroid/widget/LinearLayout;

    .line 40
    .line 41
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    const p1, 0x7f0a02dc

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    new-instance p1, LU8/b;

    .line 51
    .line 52
    invoke-direct {p1, p0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 53
    .line 54
    .line 55
    iput-object p1, p0, Lq8/a1;->h0:LU8/b;

    .line 56
    .line 57
    invoke-virtual {p0}, Lq8/a1;->x()V

    .line 58
    .line 59
    .line 60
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
    iget-wide p1, p0, Lq8/a1;->i0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/a1;->i0:J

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
    iget-object p2, p0, Lq8/Z0;->a0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/Z0;->b0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/Z0;->Z:Lcom/apple/android/music/model/CollectionItemView;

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
    const/16 v1, 0x34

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
    iput p1, p0, Lq8/Z0;->e0:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/a1;->i0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/a1;->i0:J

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
    const/16 v1, 0x150

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Integer;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iput p1, p0, Lq8/Z0;->b0:I

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/a1;->i0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/a1;->i0:J

    .line 52
    .line 53
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 54
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    const/16 v1, 0x5f

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 69
    .line 70
    iput-object p2, p0, Lq8/Z0;->a0:Lcom/apple/android/music/common/R0;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/a1;->i0:J

    .line 74
    .line 75
    const-wide/16 v2, 0x8

    .line 76
    .line 77
    or-long/2addr p1, v2

    .line 78
    iput-wide p1, p0, Lq8/a1;->i0:J

    .line 79
    .line 80
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 81
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    const/16 v1, 0x1a6

    .line 92
    .line 93
    if-ne v1, p1, :cond_3

    .line 94
    .line 95
    check-cast p2, Ljava/lang/String;

    .line 96
    .line 97
    iput-object p2, p0, Lq8/Z0;->f0:Ljava/lang/String;

    .line 98
    .line 99
    monitor-enter p0

    .line 100
    :try_start_6
    iget-wide p1, p0, Lq8/a1;->i0:J

    .line 101
    .line 102
    const-wide/16 v2, 0x10

    .line 103
    .line 104
    or-long/2addr p1, v2

    .line 105
    iput-wide p1, p0, Lq8/a1;->i0:J

    .line 106
    .line 107
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 108
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 112
    .line 113
    .line 114
    return v0

    .line 115
    :catchall_3
    move-exception p1

    .line 116
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 117
    throw p1

    .line 118
    :cond_3
    const/16 v1, 0x190

    .line 119
    .line 120
    if-ne v1, p1, :cond_4

    .line 121
    .line 122
    check-cast p2, Ljava/lang/Integer;

    .line 123
    .line 124
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    iput p1, p0, Lq8/Z0;->d0:I

    .line 129
    .line 130
    monitor-enter p0

    .line 131
    :try_start_8
    iget-wide p1, p0, Lq8/a1;->i0:J

    .line 132
    .line 133
    const-wide/16 v2, 0x20

    .line 134
    .line 135
    or-long/2addr p1, v2

    .line 136
    iput-wide p1, p0, Lq8/a1;->i0:J

    .line 137
    .line 138
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 139
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 143
    .line 144
    .line 145
    return v0

    .line 146
    :catchall_4
    move-exception p1

    .line 147
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 148
    throw p1

    .line 149
    :cond_4
    const/16 v1, 0x1b9

    .line 150
    .line 151
    if-ne v1, p1, :cond_5

    .line 152
    .line 153
    check-cast p2, Ljava/lang/String;

    .line 154
    .line 155
    iput-object p2, p0, Lq8/Z0;->c0:Ljava/lang/String;

    .line 156
    .line 157
    monitor-enter p0

    .line 158
    :try_start_a
    iget-wide p1, p0, Lq8/a1;->i0:J

    .line 159
    .line 160
    const-wide/16 v2, 0x40

    .line 161
    .line 162
    or-long/2addr p1, v2

    .line 163
    iput-wide p1, p0, Lq8/a1;->i0:J

    .line 164
    .line 165
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 166
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 170
    .line 171
    .line 172
    return v0

    .line 173
    :catchall_5
    move-exception p1

    .line 174
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 175
    throw p1

    .line 176
    :cond_5
    const/4 v1, 0x0

    .line 177
    const/16 v2, 0x5c

    .line 178
    .line 179
    if-ne v2, p1, :cond_6

    .line 180
    .line 181
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 182
    .line 183
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 184
    .line 185
    .line 186
    iput-object p2, p0, Lq8/Z0;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 187
    .line 188
    monitor-enter p0

    .line 189
    :try_start_c
    iget-wide p1, p0, Lq8/a1;->i0:J

    .line 190
    .line 191
    const-wide/16 v3, 0x1

    .line 192
    .line 193
    or-long/2addr p1, v3

    .line 194
    iput-wide p1, p0, Lq8/a1;->i0:J

    .line 195
    .line 196
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 197
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 201
    .line 202
    .line 203
    return v0

    .line 204
    :catchall_6
    move-exception p1

    .line 205
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 206
    throw p1

    .line 207
    :cond_6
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
    iget-wide v2, v1, Lq8/a1;->i0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/a1;->i0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/Z0;->e0:I

    .line 12
    .line 13
    iget-object v6, v1, Lq8/Z0;->f0:Ljava/lang/String;

    .line 14
    .line 15
    iget v7, v1, Lq8/Z0;->d0:I

    .line 16
    .line 17
    iget-object v8, v1, Lq8/Z0;->c0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/Z0;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 20
    .line 21
    const-wide/16 v10, 0x90

    .line 22
    .line 23
    and-long v12, v2, v10

    .line 24
    .line 25
    cmp-long v12, v12, v4

    .line 26
    .line 27
    const/4 v13, 0x1

    .line 28
    const/4 v14, 0x0

    .line 29
    if-eqz v12, :cond_4

    .line 30
    .line 31
    if-eqz v6, :cond_0

    .line 32
    .line 33
    move v15, v13

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move v15, v14

    .line 36
    :goto_0
    if-eqz v12, :cond_2

    .line 37
    .line 38
    if-eqz v15, :cond_1

    .line 39
    .line 40
    const-wide/16 v16, 0x800

    .line 41
    .line 42
    :goto_1
    or-long v2, v2, v16

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_1
    const-wide/16 v16, 0x400

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    :goto_2
    if-eqz v15, :cond_3

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_3
    const/16 v12, 0x8

    .line 52
    .line 53
    goto :goto_4

    .line 54
    :cond_4
    :goto_3
    move v12, v14

    .line 55
    :goto_4
    const-wide/16 v15, 0xc1

    .line 56
    .line 57
    and-long v17, v2, v15

    .line 58
    .line 59
    cmp-long v17, v17, v4

    .line 60
    .line 61
    const-wide/16 v18, 0x100

    .line 62
    .line 63
    if-eqz v17, :cond_8

    .line 64
    .line 65
    if-eqz v8, :cond_5

    .line 66
    .line 67
    goto :goto_5

    .line 68
    :cond_5
    move v13, v14

    .line 69
    :goto_5
    if-eqz v17, :cond_6

    .line 70
    .line 71
    if-eqz v13, :cond_7

    .line 72
    .line 73
    const-wide/16 v20, 0x200

    .line 74
    .line 75
    or-long v2, v2, v20

    .line 76
    .line 77
    :cond_6
    :goto_6
    move v14, v13

    .line 78
    goto :goto_7

    .line 79
    :cond_7
    or-long v2, v2, v18

    .line 80
    .line 81
    goto :goto_6

    .line 82
    :cond_8
    :goto_7
    and-long v17, v2, v18

    .line 83
    .line 84
    cmp-long v13, v17, v4

    .line 85
    .line 86
    const/16 v17, 0x0

    .line 87
    .line 88
    if-eqz v13, :cond_9

    .line 89
    .line 90
    if-eqz v9, :cond_9

    .line 91
    .line 92
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getLabel()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v9

    .line 96
    goto :goto_8

    .line 97
    :cond_9
    move-object/from16 v9, v17

    .line 98
    .line 99
    :goto_8
    and-long/2addr v15, v2

    .line 100
    cmp-long v13, v15, v4

    .line 101
    .line 102
    if-eqz v13, :cond_b

    .line 103
    .line 104
    if-eqz v14, :cond_a

    .line 105
    .line 106
    goto :goto_9

    .line 107
    :cond_a
    move-object v8, v9

    .line 108
    goto :goto_9

    .line 109
    :cond_b
    move-object/from16 v8, v17

    .line 110
    .line 111
    :goto_9
    const-wide/16 v14, 0x80

    .line 112
    .line 113
    and-long/2addr v14, v2

    .line 114
    cmp-long v9, v14, v4

    .line 115
    .line 116
    if-eqz v9, :cond_c

    .line 117
    .line 118
    iget-object v9, v1, Lq8/Z0;->X:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 119
    .line 120
    invoke-static {v9}, Lq8/G0;->x(Landroid/view/View;)V

    .line 121
    .line 122
    .line 123
    iget-object v9, v1, Lq8/Z0;->X:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 124
    .line 125
    iget-object v14, v1, Lq8/a1;->h0:LU8/b;

    .line 126
    .line 127
    invoke-virtual {v9, v14}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 128
    .line 129
    .line 130
    iget-object v9, v1, Lq8/Z0;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 131
    .line 132
    invoke-static {v9}, Lq8/G0;->x(Landroid/view/View;)V

    .line 133
    .line 134
    .line 135
    :cond_c
    if-eqz v13, :cond_d

    .line 136
    .line 137
    iget-object v9, v1, Lq8/Z0;->X:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 138
    .line 139
    invoke-static {v9, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 140
    .line 141
    .line 142
    :cond_d
    and-long v8, v2, v10

    .line 143
    .line 144
    cmp-long v8, v8, v4

    .line 145
    .line 146
    if-eqz v8, :cond_e

    .line 147
    .line 148
    iget-object v8, v1, Lq8/Z0;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 149
    .line 150
    invoke-static {v8, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 151
    .line 152
    .line 153
    iget-object v6, v1, Lq8/Z0;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 154
    .line 155
    invoke-virtual {v6, v12}, Landroid/view/View;->setVisibility(I)V

    .line 156
    .line 157
    .line 158
    :cond_e
    const-wide/16 v8, 0xa0

    .line 159
    .line 160
    and-long/2addr v8, v2

    .line 161
    cmp-long v6, v8, v4

    .line 162
    .line 163
    if-eqz v6, :cond_f

    .line 164
    .line 165
    iget-object v6, v1, Lq8/a1;->g0:Landroid/widget/LinearLayout;

    .line 166
    .line 167
    int-to-float v7, v7

    .line 168
    invoke-static {v6, v7}, LI2/f;->e(Landroid/view/View;F)V

    .line 169
    .line 170
    .line 171
    iget-object v6, v1, Lq8/a1;->g0:Landroid/widget/LinearLayout;

    .line 172
    .line 173
    invoke-static {v6, v7}, LI2/f;->d(Landroid/view/View;F)V

    .line 174
    .line 175
    .line 176
    :cond_f
    const-wide/16 v6, 0x82

    .line 177
    .line 178
    and-long/2addr v2, v6

    .line 179
    cmp-long v2, v2, v4

    .line 180
    .line 181
    if-eqz v2, :cond_10

    .line 182
    .line 183
    iget-object v1, v1, Lq8/a1;->g0:Landroid/widget/LinearLayout;

    .line 184
    .line 185
    int-to-float v0, v0

    .line 186
    invoke-static {v1, v0}, LI2/f;->c(Landroid/view/View;F)V

    .line 187
    .line 188
    .line 189
    :cond_10
    return-void

    .line 190
    :catchall_0
    move-exception v0

    .line 191
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 192
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/a1;->i0:J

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
    iput-wide v0, p0, Lq8/a1;->i0:J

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
