.class public final Lq8/Y0;
.super Lq8/X0;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final f0:Landroid/widget/FrameLayout;

.field public final g0:LU8/b;

.field public h0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    const/4 v0, 0x2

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
    invoke-direct {p0, p1, p2, v3}, Lq8/X0;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextButton;)V

    .line 13
    .line 14
    .line 15
    const-wide/16 v3, -0x1

    .line 16
    .line 17
    iput-wide v3, p0, Lq8/Y0;->h0:J

    .line 18
    .line 19
    iget-object p1, p0, Lq8/X0;->X:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    aget-object p1, v0, p1

    .line 26
    .line 27
    check-cast p1, Landroid/widget/FrameLayout;

    .line 28
    .line 29
    iput-object p1, p0, Lq8/Y0;->f0:Landroid/widget/FrameLayout;

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    const p1, 0x7f0a02dc

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    new-instance p1, LU8/b;

    .line 41
    .line 42
    invoke-direct {p1, p0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, Lq8/Y0;->g0:LU8/b;

    .line 46
    .line 47
    invoke-virtual {p0}, Lq8/Y0;->x()V

    .line 48
    .line 49
    .line 50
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
    iget-wide p1, p0, Lq8/Y0;->h0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/Y0;->h0:J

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
    iget-object p2, p0, Lq8/X0;->Z:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/X0;->a0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/X0;->Y:Lcom/apple/android/music/model/CollectionItemView;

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
    iput p1, p0, Lq8/X0;->d0:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Y0;->h0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/Y0;->h0:J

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
    const/16 v1, 0x1be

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
    iput p1, p0, Lq8/X0;->e0:I

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/Y0;->h0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/Y0;->h0:J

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
    const/16 v1, 0x150

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Ljava/lang/Integer;

    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    iput p1, p0, Lq8/X0;->a0:I

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/Y0;->h0:J

    .line 78
    .line 79
    const-wide/16 v2, 0x8

    .line 80
    .line 81
    or-long/2addr p1, v2

    .line 82
    iput-wide p1, p0, Lq8/Y0;->h0:J

    .line 83
    .line 84
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 85
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    const/16 v1, 0x5f

    .line 96
    .line 97
    if-ne v1, p1, :cond_3

    .line 98
    .line 99
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 100
    .line 101
    iput-object p2, p0, Lq8/X0;->Z:Lcom/apple/android/music/common/R0;

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/Y0;->h0:J

    .line 105
    .line 106
    const-wide/16 v2, 0x10

    .line 107
    .line 108
    or-long/2addr p1, v2

    .line 109
    iput-wide p1, p0, Lq8/Y0;->h0:J

    .line 110
    .line 111
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 112
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 116
    .line 117
    .line 118
    return v0

    .line 119
    :catchall_3
    move-exception p1

    .line 120
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 121
    throw p1

    .line 122
    :cond_3
    const/16 v1, 0x190

    .line 123
    .line 124
    if-ne v1, p1, :cond_4

    .line 125
    .line 126
    check-cast p2, Ljava/lang/Integer;

    .line 127
    .line 128
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    iput p1, p0, Lq8/X0;->c0:I

    .line 133
    .line 134
    monitor-enter p0

    .line 135
    :try_start_8
    iget-wide p1, p0, Lq8/Y0;->h0:J

    .line 136
    .line 137
    const-wide/16 v2, 0x20

    .line 138
    .line 139
    or-long/2addr p1, v2

    .line 140
    iput-wide p1, p0, Lq8/Y0;->h0:J

    .line 141
    .line 142
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 143
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    const/16 v1, 0x1b9

    .line 154
    .line 155
    if-ne v1, p1, :cond_5

    .line 156
    .line 157
    check-cast p2, Ljava/lang/String;

    .line 158
    .line 159
    iput-object p2, p0, Lq8/X0;->b0:Ljava/lang/String;

    .line 160
    .line 161
    monitor-enter p0

    .line 162
    :try_start_a
    iget-wide p1, p0, Lq8/Y0;->h0:J

    .line 163
    .line 164
    const-wide/16 v2, 0x40

    .line 165
    .line 166
    or-long/2addr p1, v2

    .line 167
    iput-wide p1, p0, Lq8/Y0;->h0:J

    .line 168
    .line 169
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 170
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 174
    .line 175
    .line 176
    return v0

    .line 177
    :catchall_5
    move-exception p1

    .line 178
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 179
    throw p1

    .line 180
    :cond_5
    const/4 v1, 0x0

    .line 181
    const/16 v2, 0x5c

    .line 182
    .line 183
    if-ne v2, p1, :cond_6

    .line 184
    .line 185
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 186
    .line 187
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 188
    .line 189
    .line 190
    iput-object p2, p0, Lq8/X0;->Y:Lcom/apple/android/music/model/CollectionItemView;

    .line 191
    .line 192
    monitor-enter p0

    .line 193
    :try_start_c
    iget-wide p1, p0, Lq8/Y0;->h0:J

    .line 194
    .line 195
    const-wide/16 v3, 0x1

    .line 196
    .line 197
    or-long/2addr p1, v3

    .line 198
    iput-wide p1, p0, Lq8/Y0;->h0:J

    .line 199
    .line 200
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 201
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 205
    .line 206
    .line 207
    return v0

    .line 208
    :catchall_6
    move-exception p1

    .line 209
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 210
    throw p1

    .line 211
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
    iget-wide v2, v1, Lq8/Y0;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Y0;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/X0;->d0:I

    .line 12
    .line 13
    iget v6, v1, Lq8/X0;->e0:I

    .line 14
    .line 15
    iget v7, v1, Lq8/X0;->c0:I

    .line 16
    .line 17
    iget-object v8, v1, Lq8/X0;->b0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/X0;->Y:Lcom/apple/android/music/model/CollectionItemView;

    .line 20
    .line 21
    const-wide/16 v10, 0x84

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
    if-eqz v12, :cond_2

    .line 30
    .line 31
    if-nez v6, :cond_0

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
    if-eqz v12, :cond_3

    .line 37
    .line 38
    if-eqz v15, :cond_1

    .line 39
    .line 40
    const-wide/16 v16, 0x200

    .line 41
    .line 42
    :goto_1
    or-long v2, v2, v16

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_1
    const-wide/16 v16, 0x100

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    move v15, v14

    .line 49
    :cond_3
    :goto_2
    const-wide/16 v16, 0xc1

    .line 50
    .line 51
    and-long v18, v2, v16

    .line 52
    .line 53
    cmp-long v12, v18, v4

    .line 54
    .line 55
    const-wide/16 v18, 0x400

    .line 56
    .line 57
    if-eqz v12, :cond_7

    .line 58
    .line 59
    if-eqz v8, :cond_4

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_4
    move v13, v14

    .line 63
    :goto_3
    if-eqz v12, :cond_5

    .line 64
    .line 65
    if-eqz v13, :cond_6

    .line 66
    .line 67
    const-wide/16 v20, 0x800

    .line 68
    .line 69
    or-long v2, v2, v20

    .line 70
    .line 71
    :cond_5
    :goto_4
    move v14, v13

    .line 72
    goto :goto_5

    .line 73
    :cond_6
    or-long v2, v2, v18

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_7
    :goto_5
    and-long/2addr v10, v2

    .line 77
    cmp-long v10, v10, v4

    .line 78
    .line 79
    if-eqz v10, :cond_9

    .line 80
    .line 81
    if-eqz v15, :cond_8

    .line 82
    .line 83
    iget-object v6, v1, Lq8/Y0;->f0:Landroid/widget/FrameLayout;

    .line 84
    .line 85
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    const v11, 0x7f0705ab

    .line 90
    .line 91
    .line 92
    invoke-virtual {v6, v11}, Landroid/content/res/Resources;->getDimension(I)F

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    goto :goto_6

    .line 97
    :cond_8
    int-to-float v6, v6

    .line 98
    goto :goto_6

    .line 99
    :cond_9
    const/4 v6, 0x0

    .line 100
    :goto_6
    and-long v11, v2, v18

    .line 101
    .line 102
    cmp-long v11, v11, v4

    .line 103
    .line 104
    const/4 v12, 0x0

    .line 105
    if-eqz v11, :cond_a

    .line 106
    .line 107
    if-eqz v9, :cond_a

    .line 108
    .line 109
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getLabel()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v9

    .line 113
    goto :goto_7

    .line 114
    :cond_a
    move-object v9, v12

    .line 115
    :goto_7
    and-long v15, v2, v16

    .line 116
    .line 117
    cmp-long v11, v15, v4

    .line 118
    .line 119
    if-eqz v11, :cond_c

    .line 120
    .line 121
    if-eqz v14, :cond_b

    .line 122
    .line 123
    goto :goto_8

    .line 124
    :cond_b
    move-object v8, v9

    .line 125
    :goto_8
    move-object v12, v8

    .line 126
    :cond_c
    const-wide/16 v8, 0x80

    .line 127
    .line 128
    and-long/2addr v8, v2

    .line 129
    cmp-long v8, v8, v4

    .line 130
    .line 131
    if-eqz v8, :cond_d

    .line 132
    .line 133
    iget-object v8, v1, Lq8/X0;->X:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 134
    .line 135
    iget-object v9, v1, Lq8/Y0;->g0:LU8/b;

    .line 136
    .line 137
    invoke-virtual {v8, v9}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 138
    .line 139
    .line 140
    iget-object v8, v1, Lq8/X0;->X:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 141
    .line 142
    invoke-static {v8}, Lq8/G0;->x(Landroid/view/View;)V

    .line 143
    .line 144
    .line 145
    :cond_d
    if-eqz v11, :cond_e

    .line 146
    .line 147
    iget-object v8, v1, Lq8/X0;->X:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 148
    .line 149
    invoke-static {v8, v12}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 150
    .line 151
    .line 152
    :cond_e
    const-wide/16 v8, 0xa0

    .line 153
    .line 154
    and-long/2addr v8, v2

    .line 155
    cmp-long v8, v8, v4

    .line 156
    .line 157
    if-eqz v8, :cond_f

    .line 158
    .line 159
    iget-object v8, v1, Lq8/Y0;->f0:Landroid/widget/FrameLayout;

    .line 160
    .line 161
    int-to-float v7, v7

    .line 162
    invoke-static {v8, v7}, LI2/f;->e(Landroid/view/View;F)V

    .line 163
    .line 164
    .line 165
    iget-object v8, v1, Lq8/Y0;->f0:Landroid/widget/FrameLayout;

    .line 166
    .line 167
    invoke-static {v8, v7}, LI2/f;->d(Landroid/view/View;F)V

    .line 168
    .line 169
    .line 170
    :cond_f
    if-eqz v10, :cond_10

    .line 171
    .line 172
    iget-object v7, v1, Lq8/Y0;->f0:Landroid/widget/FrameLayout;

    .line 173
    .line 174
    invoke-static {v7, v6}, LI2/f;->f(Landroid/view/View;F)V

    .line 175
    .line 176
    .line 177
    :cond_10
    const-wide/16 v6, 0x82

    .line 178
    .line 179
    and-long/2addr v2, v6

    .line 180
    cmp-long v2, v2, v4

    .line 181
    .line 182
    if-eqz v2, :cond_11

    .line 183
    .line 184
    iget-object v1, v1, Lq8/Y0;->f0:Landroid/widget/FrameLayout;

    .line 185
    .line 186
    int-to-float v0, v0

    .line 187
    invoke-static {v1, v0}, LI2/f;->c(Landroid/view/View;F)V

    .line 188
    .line 189
    .line 190
    :cond_11
    return-void

    .line 191
    :catchall_0
    move-exception v0

    .line 192
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 193
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Y0;->h0:J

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
    iput-wide v0, p0, Lq8/Y0;->h0:J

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
