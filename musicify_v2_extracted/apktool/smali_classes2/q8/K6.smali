.class public final Lq8/K6;
.super Lq8/J6;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final h0:LU8/b;

.field public final i0:LU8/b;

.field public j0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 13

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
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 18
    .line 19
    const/4 v3, 0x4

    .line 20
    aget-object v3, v0, v3

    .line 21
    .line 22
    move-object v9, v3

    .line 23
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    aget-object v3, v0, v3

    .line 27
    .line 28
    move-object v10, v3

    .line 29
    check-cast v10, Landroid/widget/RelativeLayout;

    .line 30
    .line 31
    const/4 v3, 0x5

    .line 32
    aget-object v3, v0, v3

    .line 33
    .line 34
    move-object v11, v3

    .line 35
    check-cast v11, Lcom/apple/android/music/common/views/CustomTextView;

    .line 36
    .line 37
    const/4 v3, 0x2

    .line 38
    aget-object v0, v0, v3

    .line 39
    .line 40
    move-object v12, v0

    .line 41
    check-cast v12, Landroid/widget/LinearLayout;

    .line 42
    .line 43
    move-object v4, p0

    .line 44
    move-object v5, p1

    .line 45
    move-object v6, p2

    .line 46
    invoke-direct/range {v4 .. v12}, Lq8/J6;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/RelativeLayout;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/LinearLayout;)V

    .line 47
    .line 48
    .line 49
    const-wide/16 p0, -0x1

    .line 50
    .line 51
    iput-wide p0, v4, Lq8/K6;->j0:J

    .line 52
    .line 53
    const-class p0, Lq8/w0;

    .line 54
    .line 55
    invoke-virtual {v4, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 56
    .line 57
    .line 58
    iget-object p0, v4, Lq8/J6;->X:Landroid/view/View;

    .line 59
    .line 60
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iget-object p0, v4, Lq8/J6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 64
    .line 65
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iget-object p0, v4, Lq8/J6;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 69
    .line 70
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-object p0, v4, Lq8/J6;->a0:Landroid/widget/RelativeLayout;

    .line 74
    .line 75
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    iget-object p0, v4, Lq8/J6;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 79
    .line 80
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    iget-object p0, v4, Lq8/J6;->c0:Landroid/widget/LinearLayout;

    .line 84
    .line 85
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    const p0, 0x7f0a02dc

    .line 89
    .line 90
    .line 91
    invoke-virtual {v6, p0, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    new-instance p0, LU8/b;

    .line 95
    .line 96
    invoke-direct {p0, v4, v3}, LU8/b;-><init>(LU8/b$a;I)V

    .line 97
    .line 98
    .line 99
    iput-object p0, v4, Lq8/K6;->h0:LU8/b;

    .line 100
    .line 101
    new-instance p0, LU8/b;

    .line 102
    .line 103
    invoke-direct {p0, v4, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 104
    .line 105
    .line 106
    iput-object p0, v4, Lq8/K6;->i0:LU8/b;

    .line 107
    .line 108
    invoke-virtual {v4}, Lq8/K6;->x()V

    .line 109
    .line 110
    .line 111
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
    iget-wide p2, p0, Lq8/K6;->j0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/K6;->j0:J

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
    iget-wide p2, p0, Lq8/K6;->j0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x10

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/K6;->j0:J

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
    iget-wide p2, p0, Lq8/K6;->j0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x20

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/K6;->j0:J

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
    iget-object p2, p0, Lq8/J6;->g0:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    iget-object p0, p0, Lq8/J6;->d0:Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    if-eqz p2, :cond_2

    .line 13
    .line 14
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->x(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    iget-object p2, p0, Lq8/J6;->g0:Lcom/apple/android/music/common/R0;

    .line 19
    .line 20
    iget-object p0, p0, Lq8/J6;->d0:Lcom/apple/android/music/model/CollectionItemView;

    .line 21
    .line 22
    if-eqz p2, :cond_2

    .line 23
    .line 24
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->x(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 25
    .line 26
    .line 27
    :cond_2
    :goto_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/16 v0, 0x150

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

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
    invoke-virtual {p0, p1}, Lq8/K6;->setPosition(I)V

    .line 13
    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    const/16 v0, 0x5c

    .line 17
    .line 18
    if-ne v0, p1, :cond_1

    .line 19
    .line 20
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 21
    .line 22
    invoke-virtual {p0, p2}, Lq8/K6;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 23
    .line 24
    .line 25
    return v1

    .line 26
    :cond_1
    const/16 v0, 0xfa

    .line 27
    .line 28
    if-ne v0, p1, :cond_2

    .line 29
    .line 30
    check-cast p2, Ljava/lang/Boolean;

    .line 31
    .line 32
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    iput-boolean p1, p0, Lq8/J6;->e0:Z

    .line 37
    .line 38
    monitor-enter p0

    .line 39
    :try_start_0
    iget-wide p1, p0, Lq8/K6;->j0:J

    .line 40
    .line 41
    const-wide/16 v2, 0x4

    .line 42
    .line 43
    or-long/2addr p1, v2

    .line 44
    iput-wide p1, p0, Lq8/K6;->j0:J

    .line 45
    .line 46
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 51
    .line 52
    .line 53
    return v1

    .line 54
    :catchall_0
    move-exception p1

    .line 55
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 56
    throw p1

    .line 57
    :cond_2
    const/16 v0, 0x5f

    .line 58
    .line 59
    if-ne v0, p1, :cond_3

    .line 60
    .line 61
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 62
    .line 63
    invoke-virtual {p0, p2}, Lq8/K6;->p0(Lcom/apple/android/music/common/R0;)V

    .line 64
    .line 65
    .line 66
    return v1

    .line 67
    :cond_3
    const/4 p0, 0x0

    .line 68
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
    iget-wide v2, v1, Lq8/K6;->j0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/K6;->j0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/J6;->f0:I

    .line 12
    .line 13
    iget-object v10, v1, Lq8/J6;->d0:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    iget-boolean v6, v1, Lq8/J6;->e0:Z

    .line 16
    .line 17
    const-wide/16 v7, 0x53

    .line 18
    .line 19
    and-long/2addr v7, v2

    .line 20
    cmp-long v7, v7, v4

    .line 21
    .line 22
    const-wide/16 v11, 0x51

    .line 23
    .line 24
    const/16 v13, 0x8

    .line 25
    .line 26
    const/4 v14, 0x1

    .line 27
    const/4 v15, 0x0

    .line 28
    const/16 v16, 0x0

    .line 29
    .line 30
    if-eqz v7, :cond_7

    .line 31
    .line 32
    and-long v17, v2, v11

    .line 33
    .line 34
    cmp-long v7, v17, v4

    .line 35
    .line 36
    if-eqz v7, :cond_4

    .line 37
    .line 38
    if-eqz v10, :cond_0

    .line 39
    .line 40
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v17

    .line 44
    :goto_0
    move-wide/from16 v18, v4

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_0
    move-object/from16 v17, v15

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :goto_1
    iget-object v4, v1, Lq8/J6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 51
    .line 52
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    const v5, 0x7f14024d

    .line 57
    .line 58
    .line 59
    const-wide/16 v20, 0x41

    .line 60
    .line 61
    filled-new-array/range {v17 .. v17}, [Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v8

    .line 65
    invoke-virtual {v4, v5, v8}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    if-nez v17, :cond_1

    .line 70
    .line 71
    move v5, v14

    .line 72
    goto :goto_2

    .line 73
    :cond_1
    move/from16 v5, v16

    .line 74
    .line 75
    :goto_2
    if-eqz v7, :cond_3

    .line 76
    .line 77
    if-eqz v5, :cond_2

    .line 78
    .line 79
    const-wide/16 v7, 0x400

    .line 80
    .line 81
    :goto_3
    or-long/2addr v2, v7

    .line 82
    goto :goto_4

    .line 83
    :cond_2
    const-wide/16 v7, 0x200

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_3
    :goto_4
    if-eqz v5, :cond_5

    .line 87
    .line 88
    move v5, v13

    .line 89
    goto :goto_5

    .line 90
    :cond_4
    move-wide/from16 v18, v4

    .line 91
    .line 92
    const-wide/16 v20, 0x41

    .line 93
    .line 94
    move-object v4, v15

    .line 95
    :cond_5
    move/from16 v5, v16

    .line 96
    .line 97
    :goto_5
    and-long v7, v2, v20

    .line 98
    .line 99
    cmp-long v7, v7, v18

    .line 100
    .line 101
    if-eqz v7, :cond_6

    .line 102
    .line 103
    invoke-static {v10}, Lq8/G0;->j(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 104
    .line 105
    .line 106
    move-result v7

    .line 107
    goto :goto_6

    .line 108
    :cond_6
    move/from16 v7, v16

    .line 109
    .line 110
    goto :goto_6

    .line 111
    :cond_7
    move-wide/from16 v18, v4

    .line 112
    .line 113
    const-wide/16 v20, 0x41

    .line 114
    .line 115
    move-object v4, v15

    .line 116
    move/from16 v5, v16

    .line 117
    .line 118
    move v7, v5

    .line 119
    :goto_6
    const-wide/16 v22, 0x65

    .line 120
    .line 121
    and-long v8, v2, v22

    .line 122
    .line 123
    cmp-long v8, v8, v18

    .line 124
    .line 125
    const-wide/16 v24, 0x800

    .line 126
    .line 127
    if-eqz v8, :cond_9

    .line 128
    .line 129
    if-eqz v8, :cond_9

    .line 130
    .line 131
    if-eqz v6, :cond_8

    .line 132
    .line 133
    const-wide/16 v8, 0x1000

    .line 134
    .line 135
    or-long/2addr v2, v8

    .line 136
    goto :goto_7

    .line 137
    :cond_8
    or-long v2, v2, v24

    .line 138
    .line 139
    :cond_9
    :goto_7
    and-long v8, v2, v24

    .line 140
    .line 141
    cmp-long v8, v8, v18

    .line 142
    .line 143
    if-eqz v8, :cond_b

    .line 144
    .line 145
    if-eqz v10, :cond_a

    .line 146
    .line 147
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v15

    .line 151
    :cond_a
    if-nez v15, :cond_b

    .line 152
    .line 153
    move v8, v14

    .line 154
    goto :goto_8

    .line 155
    :cond_b
    move/from16 v8, v16

    .line 156
    .line 157
    :goto_8
    and-long v24, v2, v22

    .line 158
    .line 159
    cmp-long v9, v24, v18

    .line 160
    .line 161
    if-eqz v9, :cond_f

    .line 162
    .line 163
    if-eqz v6, :cond_c

    .line 164
    .line 165
    goto :goto_9

    .line 166
    :cond_c
    move v14, v8

    .line 167
    :goto_9
    if-eqz v9, :cond_e

    .line 168
    .line 169
    if-eqz v14, :cond_d

    .line 170
    .line 171
    const-wide/16 v8, 0x100

    .line 172
    .line 173
    :goto_a
    or-long/2addr v2, v8

    .line 174
    goto :goto_b

    .line 175
    :cond_d
    const-wide/16 v8, 0x80

    .line 176
    .line 177
    goto :goto_a

    .line 178
    :cond_e
    :goto_b
    if-eqz v14, :cond_f

    .line 179
    .line 180
    move/from16 v16, v13

    .line 181
    .line 182
    :cond_f
    move/from16 v14, v16

    .line 183
    .line 184
    const-wide/16 v8, 0x43

    .line 185
    .line 186
    and-long/2addr v8, v2

    .line 187
    cmp-long v6, v8, v18

    .line 188
    .line 189
    if-eqz v6, :cond_10

    .line 190
    .line 191
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 192
    .line 193
    invoke-interface {v6}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 194
    .line 195
    .line 196
    move-result-object v6

    .line 197
    iget-object v8, v1, Lq8/J6;->X:Landroid/view/View;

    .line 198
    .line 199
    invoke-interface {v6, v0, v8, v10}, Lq8/w0;->a(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 200
    .line 201
    .line 202
    :cond_10
    and-long v8, v2, v11

    .line 203
    .line 204
    cmp-long v0, v8, v18

    .line 205
    .line 206
    if-eqz v0, :cond_12

    .line 207
    .line 208
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 209
    .line 210
    const/4 v6, 0x4

    .line 211
    if-lt v0, v6, :cond_11

    .line 212
    .line 213
    iget-object v0, v1, Lq8/J6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 214
    .line 215
    invoke-virtual {v0, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 216
    .line 217
    .line 218
    :cond_11
    iget-object v0, v1, Lq8/J6;->a0:Landroid/widget/RelativeLayout;

    .line 219
    .line 220
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 221
    .line 222
    .line 223
    iget-object v0, v1, Lq8/J6;->c0:Landroid/widget/LinearLayout;

    .line 224
    .line 225
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 226
    .line 227
    .line 228
    :cond_12
    and-long v4, v2, v20

    .line 229
    .line 230
    cmp-long v0, v4, v18

    .line 231
    .line 232
    const v4, 0x7f07013a

    .line 233
    .line 234
    .line 235
    if-eqz v0, :cond_13

    .line 236
    .line 237
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 238
    .line 239
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    iget-object v5, v1, Lq8/J6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 244
    .line 245
    invoke-virtual {v0, v5, v10, v7}, Lq8/W2;->G(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 246
    .line 247
    .line 248
    iget-object v0, v1, Lq8/J6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 249
    .line 250
    iget-object v5, v1, Lq8/K6;->i0:LU8/b;

    .line 251
    .line 252
    invoke-static {v0, v5, v7}, LI2/f;->b(Landroid/view/View;LU8/b;Z)V

    .line 253
    .line 254
    .line 255
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 256
    .line 257
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    iget-object v5, v1, Lq8/J6;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 262
    .line 263
    invoke-virtual {v0, v5, v10}, Lq8/W2;->L(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 264
    .line 265
    .line 266
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 267
    .line 268
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 269
    .line 270
    .line 271
    move-result-object v6

    .line 272
    iget-object v7, v1, Lq8/J6;->a0:Landroid/widget/RelativeLayout;

    .line 273
    .line 274
    invoke-virtual {v7}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 279
    .line 280
    .line 281
    move-result v8

    .line 282
    const/4 v9, 0x0

    .line 283
    const/4 v11, 0x0

    .line 284
    invoke-interface/range {v6 .. v11}, Lq8/w0;->u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V

    .line 285
    .line 286
    .line 287
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 288
    .line 289
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    iget-object v5, v1, Lq8/J6;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 294
    .line 295
    invoke-interface {v0, v5, v10}, Lq8/w0;->l(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 296
    .line 297
    .line 298
    :cond_13
    and-long v5, v2, v22

    .line 299
    .line 300
    cmp-long v0, v5, v18

    .line 301
    .line 302
    if-eqz v0, :cond_14

    .line 303
    .line 304
    iget-object v0, v1, Lq8/J6;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 305
    .line 306
    invoke-virtual {v0, v14}, Landroid/view/View;->setVisibility(I)V

    .line 307
    .line 308
    .line 309
    :cond_14
    const-wide/16 v5, 0x40

    .line 310
    .line 311
    and-long/2addr v2, v5

    .line 312
    cmp-long v0, v2, v18

    .line 313
    .line 314
    if-eqz v0, :cond_15

    .line 315
    .line 316
    iget-object v0, v1, Lq8/J6;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 317
    .line 318
    iget-object v2, v1, Lq8/K6;->h0:LU8/b;

    .line 319
    .line 320
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 321
    .line 322
    .line 323
    iget-object v0, v1, Lq8/J6;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 324
    .line 325
    invoke-virtual {v0, v13}, Landroid/view/View;->setVisibility(I)V

    .line 326
    .line 327
    .line 328
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 329
    .line 330
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 331
    .line 332
    .line 333
    move-result-object v5

    .line 334
    iget-object v6, v1, Lq8/J6;->c0:Landroid/widget/LinearLayout;

    .line 335
    .line 336
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 341
    .line 342
    .line 343
    move-result v8

    .line 344
    const/4 v10, 0x0

    .line 345
    const/4 v7, 0x0

    .line 346
    const/4 v9, 0x0

    .line 347
    invoke-interface/range {v5 .. v10}, Lq8/w0;->u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V

    .line 348
    .line 349
    .line 350
    :cond_15
    return-void

    .line 351
    :catchall_0
    move-exception v0

    .line 352
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 353
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/J6;->d0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/K6;->j0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/K6;->j0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x5c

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

.method public final p0(Lcom/apple/android/music/common/R0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/J6;->g0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/K6;->j0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/K6;->j0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x5f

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

.method public final setPosition(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/J6;->f0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/K6;->j0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/K6;->j0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x150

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
    iget-wide v0, p0, Lq8/K6;->j0:J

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
    iput-wide v0, p0, Lq8/K6;->j0:J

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
