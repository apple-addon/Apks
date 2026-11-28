.class public final Lq8/Yd;
.super Lq8/Xd;
.source "MusicApp"


# static fields
.field public static final i0:Landroidx/databinding/ViewDataBinding$f;

.field public static final j0:Landroid/util/SparseIntArray;


# instance fields
.field public h0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0xb

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/Yd;->i0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "button_b"

    .line 11
    .line 12
    filled-new-array {v1}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/4 v2, 0x4

    .line 17
    filled-new-array {v2}, [I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const v3, 0x7f0d0158

    .line 22
    .line 23
    .line 24
    filled-new-array {v3}, [I

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    const/4 v4, 0x0

    .line 29
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 30
    .line 31
    .line 32
    new-instance v0, Landroid/util/SparseIntArray;

    .line 33
    .line 34
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 35
    .line 36
    .line 37
    sput-object v0, Lq8/Yd;->j0:Landroid/util/SparseIntArray;

    .line 38
    .line 39
    const v1, 0x7f0a02c2

    .line 40
    .line 41
    .line 42
    const/4 v2, 0x5

    .line 43
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 44
    .line 45
    .line 46
    const v1, 0x7f0a02c0

    .line 47
    .line 48
    .line 49
    const/4 v2, 0x6

    .line 50
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 51
    .line 52
    .line 53
    const v1, 0x7f0a02c1

    .line 54
    .line 55
    .line 56
    const/4 v2, 0x7

    .line 57
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 58
    .line 59
    .line 60
    const v1, 0x7f0a0687

    .line 61
    .line 62
    .line 63
    const/16 v2, 0x8

    .line 64
    .line 65
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 66
    .line 67
    .line 68
    const v1, 0x7f0a0abc

    .line 69
    .line 70
    .line 71
    const/16 v2, 0x9

    .line 72
    .line 73
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 74
    .line 75
    .line 76
    const v1, 0x7f0a0ac0

    .line 77
    .line 78
    .line 79
    const/16 v2, 0xa

    .line 80
    .line 81
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 82
    .line 83
    .line 84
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
    check-cast p3, Lq8/f1;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/Yd;->h0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/Yd;->h0:J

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
    iput-object p2, p0, Lq8/Xd;->c0:Ljava/lang/String;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/Yd;->h0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x2

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/Yd;->h0:J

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
    iput-object p2, p0, Lq8/Xd;->g0:Ljava/lang/String;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/Yd;->h0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x4

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/Yd;->h0:J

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
    const/16 v1, 0x143

    .line 57
    .line 58
    if-ne v1, p1, :cond_2

    .line 59
    .line 60
    check-cast p2, Ljava/lang/Integer;

    .line 61
    .line 62
    iput-object p2, p0, Lq8/Xd;->e0:Ljava/lang/Integer;

    .line 63
    .line 64
    monitor-enter p0

    .line 65
    :try_start_4
    iget-wide p1, p0, Lq8/Yd;->h0:J

    .line 66
    .line 67
    const-wide/16 v2, 0x8

    .line 68
    .line 69
    or-long/2addr p1, v2

    .line 70
    iput-wide p1, p0, Lq8/Yd;->h0:J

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
    const/16 v1, 0x1a

    .line 84
    .line 85
    if-ne v1, p1, :cond_3

    .line 86
    .line 87
    check-cast p2, Ljava/lang/String;

    .line 88
    .line 89
    iput-object p2, p0, Lq8/Xd;->d0:Ljava/lang/String;

    .line 90
    .line 91
    monitor-enter p0

    .line 92
    :try_start_6
    iget-wide p1, p0, Lq8/Yd;->h0:J

    .line 93
    .line 94
    const-wide/16 v2, 0x10

    .line 95
    .line 96
    or-long/2addr p1, v2

    .line 97
    iput-wide p1, p0, Lq8/Yd;->h0:J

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
    iput-object p2, p0, Lq8/Xd;->f0:Ljava/lang/String;

    .line 117
    .line 118
    monitor-enter p0

    .line 119
    :try_start_8
    iget-wide p1, p0, Lq8/Yd;->h0:J

    .line 120
    .line 121
    const-wide/16 v2, 0x20

    .line 122
    .line 123
    or-long/2addr p1, v2

    .line 124
    iput-wide p1, p0, Lq8/Yd;->h0:J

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
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Yd;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Yd;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v8, v1, Lq8/Xd;->c0:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v0, v1, Lq8/Xd;->g0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v13, v1, Lq8/Xd;->e0:Ljava/lang/Integer;

    .line 16
    .line 17
    iget-object v6, v1, Lq8/Xd;->d0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v7, v1, Lq8/Xd;->f0:Ljava/lang/String;

    .line 20
    .line 21
    const-wide/16 v17, 0x44

    .line 22
    .line 23
    and-long v9, v2, v17

    .line 24
    .line 25
    cmp-long v9, v9, v4

    .line 26
    .line 27
    const/4 v10, 0x0

    .line 28
    if-eqz v9, :cond_3

    .line 29
    .line 30
    const/4 v11, 0x1

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    move v12, v11

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move v12, v10

    .line 36
    :goto_0
    if-eqz v9, :cond_2

    .line 37
    .line 38
    if-eqz v12, :cond_1

    .line 39
    .line 40
    const-wide/16 v14, 0x100

    .line 41
    .line 42
    :goto_1
    or-long/2addr v2, v14

    .line 43
    goto :goto_2

    .line 44
    :cond_1
    const-wide/16 v14, 0x80

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    :goto_2
    if-eqz v12, :cond_4

    .line 48
    .line 49
    const/4 v11, 0x2

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    move v11, v10

    .line 52
    :cond_4
    :goto_3
    const-wide/16 v14, 0x50

    .line 53
    .line 54
    and-long/2addr v14, v2

    .line 55
    cmp-long v9, v14, v4

    .line 56
    .line 57
    const-wide/16 v14, 0x60

    .line 58
    .line 59
    and-long/2addr v14, v2

    .line 60
    cmp-long v19, v14, v4

    .line 61
    .line 62
    if-eqz v9, :cond_5

    .line 63
    .line 64
    iget-object v9, v1, Lq8/Xd;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 65
    .line 66
    invoke-virtual {v9, v6}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :cond_5
    const-wide/16 v14, 0x40

    .line 70
    .line 71
    and-long/2addr v14, v2

    .line 72
    cmp-long v6, v14, v4

    .line 73
    .line 74
    if-eqz v6, :cond_6

    .line 75
    .line 76
    iget-object v6, v1, Lq8/Xd;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 77
    .line 78
    invoke-virtual {v6, v10}, Lcom/apple/android/music/common/CustomImageView;->setDefaultBackgroundVisible(Z)V

    .line 79
    .line 80
    .line 81
    iget-object v6, v1, Lq8/Xd;->b0:Lq8/f1;

    .line 82
    .line 83
    iget-object v9, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 84
    .line 85
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 86
    .line 87
    .line 88
    move-result-object v9

    .line 89
    const v10, 0x7f0803b2

    .line 90
    .line 91
    .line 92
    invoke-static {v9, v10}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 93
    .line 94
    .line 95
    move-result-object v9

    .line 96
    invoke-virtual {v6, v9}, Lq8/f1;->p0(Landroid/graphics/drawable/Drawable;)V

    .line 97
    .line 98
    .line 99
    iget-object v6, v1, Lq8/Xd;->b0:Lq8/f1;

    .line 100
    .line 101
    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 102
    .line 103
    invoke-virtual {v6, v9}, Lq8/f1;->t0(Ljava/lang/Boolean;)V

    .line 104
    .line 105
    .line 106
    iget-object v6, v1, Lq8/Xd;->b0:Lq8/f1;

    .line 107
    .line 108
    iget-object v9, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 109
    .line 110
    invoke-virtual {v9}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 111
    .line 112
    .line 113
    move-result-object v9

    .line 114
    const v10, 0x7f1407d1

    .line 115
    .line 116
    .line 117
    invoke-virtual {v9, v10}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v9

    .line 121
    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v9

    .line 125
    invoke-virtual {v6, v9}, Lq8/f1;->q0(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    iget-object v6, v1, Lq8/Xd;->b0:Lq8/f1;

    .line 129
    .line 130
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 131
    .line 132
    .line 133
    :cond_6
    const-wide/16 v9, 0x4a

    .line 134
    .line 135
    and-long/2addr v9, v2

    .line 136
    cmp-long v6, v9, v4

    .line 137
    .line 138
    if-eqz v6, :cond_7

    .line 139
    .line 140
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 141
    .line 142
    check-cast v6, Lq8/w0;

    .line 143
    .line 144
    move-object v9, v7

    .line 145
    iget-object v7, v1, Lq8/Xd;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 146
    .line 147
    sget-object v10, Lj7/a;->BOUNDED_BOX:Lj7/a;

    .line 148
    .line 149
    move v12, v11

    .line 150
    sget-object v11, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 151
    .line 152
    move v14, v12

    .line 153
    const/4 v12, 0x0

    .line 154
    move v15, v14

    .line 155
    const/4 v14, 0x0

    .line 156
    move-object/from16 v16, v9

    .line 157
    .line 158
    const/4 v9, 0x0

    .line 159
    move/from16 v20, v15

    .line 160
    .line 161
    const/4 v15, 0x0

    .line 162
    move-object/from16 v21, v16

    .line 163
    .line 164
    const/16 v16, 0x0

    .line 165
    .line 166
    move-wide/from16 v22, v4

    .line 167
    .line 168
    move/from16 v5, v20

    .line 169
    .line 170
    move-object/from16 v4, v21

    .line 171
    .line 172
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 173
    .line 174
    .line 175
    goto :goto_4

    .line 176
    :cond_7
    move-wide/from16 v22, v4

    .line 177
    .line 178
    move-object v4, v7

    .line 179
    move v5, v11

    .line 180
    :goto_4
    if-eqz v19, :cond_8

    .line 181
    .line 182
    iget-object v6, v1, Lq8/Xd;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 183
    .line 184
    invoke-static {v6, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 185
    .line 186
    .line 187
    :cond_8
    and-long v2, v2, v17

    .line 188
    .line 189
    cmp-long v2, v2, v22

    .line 190
    .line 191
    if-eqz v2, :cond_9

    .line 192
    .line 193
    iget-object v2, v1, Lq8/Xd;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 194
    .line 195
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 196
    .line 197
    .line 198
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 199
    .line 200
    const/16 v2, 0x10

    .line 201
    .line 202
    if-lt v0, v2, :cond_9

    .line 203
    .line 204
    iget-object v0, v1, Lq8/Xd;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 205
    .line 206
    invoke-virtual {v0, v5}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 207
    .line 208
    .line 209
    :cond_9
    iget-object v0, v1, Lq8/Xd;->b0:Lq8/f1;

    .line 210
    .line 211
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 212
    .line 213
    .line 214
    return-void

    .line 215
    :catchall_0
    move-exception v0

    .line 216
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 217
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Yd;->h0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    cmp-long v0, v0, v2

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return v1

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    iget-object p0, p0, Lq8/Xd;->b0:Lq8/f1;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    return v1

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return p0

    .line 27
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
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
    iput-wide v0, p0, Lq8/Yd;->h0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/Xd;->b0:Lq8/f1;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    throw v0
.end method
