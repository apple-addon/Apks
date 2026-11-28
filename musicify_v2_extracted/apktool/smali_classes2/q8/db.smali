.class public final Lq8/db;
.super Lq8/cb;
.source "MusicApp"


# instance fields
.field public final e0:Lcom/apple/android/music/common/views/CustomEditText;

.field public final f0:Lq8/db$a;

.field public g0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 9

    .line 1
    const/4 v0, 0x5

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
    aget-object v2, v0, v2

    .line 9
    .line 10
    move-object v6, v2

    .line 11
    check-cast v6, Landroid/view/View;

    .line 12
    .line 13
    const/4 v2, 0x2

    .line 14
    aget-object v2, v0, v2

    .line 15
    .line 16
    move-object v7, v2

    .line 17
    check-cast v7, Landroid/widget/FrameLayout;

    .line 18
    .line 19
    const/4 v2, 0x4

    .line 20
    aget-object v2, v0, v2

    .line 21
    .line 22
    move-object v8, v2

    .line 23
    check-cast v8, Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 24
    .line 25
    move-object v3, p0

    .line 26
    move-object v4, p1

    .line 27
    move-object v5, p2

    .line 28
    invoke-direct/range {v3 .. v8}, Lq8/cb;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/views/ExpandCollapseTextView;)V

    .line 29
    .line 30
    .line 31
    new-instance p0, Lq8/db$a;

    .line 32
    .line 33
    invoke-direct {p0, v3}, Lq8/db$a;-><init>(Lq8/db;)V

    .line 34
    .line 35
    .line 36
    iput-object p0, v3, Lq8/db;->f0:Lq8/db$a;

    .line 37
    .line 38
    const-wide/16 p0, -0x1

    .line 39
    .line 40
    iput-wide p0, v3, Lq8/db;->g0:J

    .line 41
    .line 42
    const-class p0, Lq8/w0;

    .line 43
    .line 44
    invoke-virtual {v3, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 45
    .line 46
    .line 47
    iget-object p0, v3, Lq8/cb;->X:Landroid/view/View;

    .line 48
    .line 49
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    const/4 p0, 0x0

    .line 53
    aget-object p0, v0, p0

    .line 54
    .line 55
    check-cast p0, Landroid/widget/FrameLayout;

    .line 56
    .line 57
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    const/4 p0, 0x3

    .line 61
    aget-object p0, v0, p0

    .line 62
    .line 63
    check-cast p0, Lcom/apple/android/music/common/views/CustomEditText;

    .line 64
    .line 65
    iput-object p0, v3, Lq8/db;->e0:Lcom/apple/android/music/common/views/CustomEditText;

    .line 66
    .line 67
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iget-object p0, v3, Lq8/cb;->b0:Landroid/view/View;

    .line 71
    .line 72
    check-cast p0, Landroid/widget/FrameLayout;

    .line 73
    .line 74
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    iget-object p0, v3, Lq8/cb;->Y:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 78
    .line 79
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    const p0, 0x7f0a02dc

    .line 83
    .line 84
    .line 85
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v3}, Lq8/db;->x()V

    .line 89
    .line 90
    .line 91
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
    iget-wide p2, p0, Lq8/db;->g0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/db;->g0:J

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
    iget-wide p2, p0, Lq8/db;->g0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x10

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/db;->g0:J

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
    const/16 v1, 0xdb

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
    iput-boolean p1, p0, Lq8/cb;->Z:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/db;->g0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/db;->g0:J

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
    const/16 v1, 0x7c

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Boolean;

    .line 38
    .line 39
    iput-object p2, p0, Lq8/cb;->c0:Ljava/lang/Object;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/db;->g0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x4

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/db;->g0:J

    .line 48
    .line 49
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 50
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 54
    .line 55
    .line 56
    return v0

    .line 57
    :catchall_1
    move-exception p1

    .line 58
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 59
    throw p1

    .line 60
    :cond_1
    const/4 v1, 0x0

    .line 61
    const/16 v2, 0x5c

    .line 62
    .line 63
    if-ne v2, p1, :cond_2

    .line 64
    .line 65
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 66
    .line 67
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 68
    .line 69
    .line 70
    iput-object p2, p0, Lq8/cb;->d0:Ljava/io/Serializable;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/db;->g0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x1

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/db;->g0:J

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
    const/16 v2, 0x78

    .line 92
    .line 93
    if-ne v2, p1, :cond_3

    .line 94
    .line 95
    check-cast p2, Ljava/lang/Boolean;

    .line 96
    .line 97
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    iput-boolean p1, p0, Lq8/cb;->a0:Z

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/db;->g0:J

    .line 105
    .line 106
    const-wide/16 v3, 0x8

    .line 107
    .line 108
    or-long/2addr p1, v3

    .line 109
    iput-wide p1, p0, Lq8/db;->g0:J

    .line 110
    .line 111
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 112
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    return v1
.end method

.method public final l()V
    .locals 33

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/db;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/db;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/cb;->Z:Z

    .line 12
    .line 13
    iget-object v6, v1, Lq8/cb;->c0:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v6, Ljava/lang/Boolean;

    .line 16
    .line 17
    iget-object v7, v1, Lq8/cb;->d0:Ljava/io/Serializable;

    .line 18
    .line 19
    check-cast v7, Lcom/apple/android/music/model/CollectionItemView;

    .line 20
    .line 21
    iget-boolean v8, v1, Lq8/cb;->a0:Z

    .line 22
    .line 23
    const-wide/16 v9, 0x2a

    .line 24
    .line 25
    and-long v11, v2, v9

    .line 26
    .line 27
    cmp-long v11, v11, v4

    .line 28
    .line 29
    if-eqz v11, :cond_1

    .line 30
    .line 31
    if-eqz v11, :cond_1

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    const-wide/16 v11, 0x2000

    .line 36
    .line 37
    :goto_0
    or-long/2addr v2, v11

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    const-wide/16 v11, 0x1000

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    :goto_1
    const-wide/16 v11, 0x24

    .line 43
    .line 44
    and-long v13, v2, v11

    .line 45
    .line 46
    cmp-long v13, v13, v4

    .line 47
    .line 48
    const/4 v14, 0x1

    .line 49
    const/4 v15, 0x0

    .line 50
    if-eqz v13, :cond_4

    .line 51
    .line 52
    if-eqz v6, :cond_2

    .line 53
    .line 54
    move/from16 v16, v14

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    move/from16 v16, v15

    .line 58
    .line 59
    :goto_2
    if-eqz v13, :cond_5

    .line 60
    .line 61
    if-eqz v16, :cond_3

    .line 62
    .line 63
    const-wide/16 v17, 0x200

    .line 64
    .line 65
    :goto_3
    or-long v2, v2, v17

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_3
    const-wide/16 v17, 0x100

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_4
    move/from16 v16, v15

    .line 72
    .line 73
    :cond_5
    :goto_4
    const-wide/16 v17, 0x31

    .line 74
    .line 75
    and-long v19, v2, v17

    .line 76
    .line 77
    cmp-long v13, v19, v4

    .line 78
    .line 79
    const-wide/16 v19, 0x21

    .line 80
    .line 81
    const/16 v21, 0x0

    .line 82
    .line 83
    if-eqz v13, :cond_c

    .line 84
    .line 85
    if-eqz v7, :cond_6

    .line 86
    .line 87
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getDescription()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v13

    .line 91
    goto :goto_5

    .line 92
    :cond_6
    move-object/from16 v13, v21

    .line 93
    .line 94
    :goto_5
    and-long v22, v2, v19

    .line 95
    .line 96
    cmp-long v22, v22, v4

    .line 97
    .line 98
    move-wide/from16 v23, v4

    .line 99
    .line 100
    if-eqz v22, :cond_b

    .line 101
    .line 102
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 103
    .line 104
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    sget-object v5, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 109
    .line 110
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getDescription()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    if-eqz v5, :cond_7

    .line 115
    .line 116
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getDescription()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    invoke-static {v5}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 121
    .line 122
    .line 123
    move-result-object v5

    .line 124
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    move-wide/from16 v25, v9

    .line 129
    .line 130
    instance-of v9, v7, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 131
    .line 132
    if-eqz v9, :cond_8

    .line 133
    .line 134
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->isPreOrder()Z

    .line 135
    .line 136
    .line 137
    move-result v9

    .line 138
    if-eqz v9, :cond_8

    .line 139
    .line 140
    const-string v9, " "

    .line 141
    .line 142
    invoke-static {v5, v9}, LA/e;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    sget-object v9, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 151
    .line 152
    check-cast v7, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 153
    .line 154
    invoke-virtual {v7}, Lcom/apple/android/music/model/AlbumCollectionItem;->getReleaseDate()Ljava/util/Date;

    .line 155
    .line 156
    .line 157
    move-result-object v7

    .line 158
    invoke-virtual {v9, v7}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v7

    .line 162
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v7

    .line 166
    const v9, 0x7f140819

    .line 167
    .line 168
    .line 169
    invoke-virtual {v4, v9, v7}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v5

    .line 180
    goto :goto_6

    .line 181
    :cond_7
    move-wide/from16 v25, v9

    .line 182
    .line 183
    const-string v5, ""

    .line 184
    .line 185
    :cond_8
    :goto_6
    if-nez v5, :cond_9

    .line 186
    .line 187
    move v4, v14

    .line 188
    goto :goto_7

    .line 189
    :cond_9
    move v4, v15

    .line 190
    :goto_7
    if-eqz v22, :cond_d

    .line 191
    .line 192
    if-eqz v4, :cond_a

    .line 193
    .line 194
    const-wide/16 v9, 0x800

    .line 195
    .line 196
    :goto_8
    or-long/2addr v2, v9

    .line 197
    goto :goto_9

    .line 198
    :cond_a
    const-wide/16 v9, 0x400

    .line 199
    .line 200
    goto :goto_8

    .line 201
    :cond_b
    move-wide/from16 v25, v9

    .line 202
    .line 203
    move v4, v15

    .line 204
    move-object/from16 v5, v21

    .line 205
    .line 206
    goto :goto_9

    .line 207
    :cond_c
    move-wide/from16 v23, v4

    .line 208
    .line 209
    move-wide/from16 v25, v9

    .line 210
    .line 211
    move v4, v15

    .line 212
    move-object/from16 v5, v21

    .line 213
    .line 214
    move-object v13, v5

    .line 215
    :cond_d
    :goto_9
    and-long v9, v2, v11

    .line 216
    .line 217
    cmp-long v7, v9, v23

    .line 218
    .line 219
    if-eqz v7, :cond_f

    .line 220
    .line 221
    if-eqz v16, :cond_e

    .line 222
    .line 223
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 224
    .line 225
    .line 226
    move-result v6

    .line 227
    goto :goto_a

    .line 228
    :cond_e
    move v6, v14

    .line 229
    goto :goto_a

    .line 230
    :cond_f
    move v6, v15

    .line 231
    :goto_a
    and-long v9, v2, v19

    .line 232
    .line 233
    cmp-long v7, v9, v23

    .line 234
    .line 235
    if-eqz v7, :cond_10

    .line 236
    .line 237
    if-eqz v4, :cond_11

    .line 238
    .line 239
    const-string v5, ""

    .line 240
    .line 241
    goto :goto_b

    .line 242
    :cond_10
    move-object/from16 v5, v21

    .line 243
    .line 244
    :cond_11
    :goto_b
    and-long v9, v2, v25

    .line 245
    .line 246
    cmp-long v4, v9, v23

    .line 247
    .line 248
    if-eqz v4, :cond_17

    .line 249
    .line 250
    if-eqz v0, :cond_12

    .line 251
    .line 252
    move v8, v14

    .line 253
    :cond_12
    if-eqz v4, :cond_14

    .line 254
    .line 255
    if-eqz v8, :cond_13

    .line 256
    .line 257
    const-wide/32 v9, 0x8080

    .line 258
    .line 259
    .line 260
    :goto_c
    or-long/2addr v2, v9

    .line 261
    goto :goto_d

    .line 262
    :cond_13
    const-wide/16 v9, 0x4040

    .line 263
    .line 264
    goto :goto_c

    .line 265
    :cond_14
    :goto_d
    const/16 v0, 0x8

    .line 266
    .line 267
    if-eqz v8, :cond_15

    .line 268
    .line 269
    move v4, v15

    .line 270
    goto :goto_e

    .line 271
    :cond_15
    move v4, v0

    .line 272
    :goto_e
    if-eqz v8, :cond_16

    .line 273
    .line 274
    move v15, v0

    .line 275
    :cond_16
    move v0, v15

    .line 276
    move v15, v4

    .line 277
    goto :goto_f

    .line 278
    :cond_17
    move v0, v15

    .line 279
    :goto_f
    const-wide/16 v7, 0x20

    .line 280
    .line 281
    and-long/2addr v7, v2

    .line 282
    cmp-long v4, v7, v23

    .line 283
    .line 284
    if-eqz v4, :cond_1b

    .line 285
    .line 286
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 287
    .line 288
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 289
    .line 290
    .line 291
    move-result-object v4

    .line 292
    iget-object v7, v1, Lq8/cb;->X:Landroid/view/View;

    .line 293
    .line 294
    invoke-interface {v4, v7}, Lq8/w0;->x(Landroid/view/View;)V

    .line 295
    .line 296
    .line 297
    iget-object v4, v1, Lq8/db;->e0:Lcom/apple/android/music/common/views/CustomEditText;

    .line 298
    .line 299
    sget-object v7, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 300
    .line 301
    new-instance v7, Lq8/D0;

    .line 302
    .line 303
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 304
    .line 305
    .line 306
    invoke-virtual {v4, v7}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 307
    .line 308
    .line 309
    iget-object v4, v1, Lq8/db;->e0:Lcom/apple/android/music/common/views/CustomEditText;

    .line 310
    .line 311
    iget-object v7, v1, Lq8/db;->f0:Lq8/db$a;

    .line 312
    .line 313
    if-nez v7, :cond_18

    .line 314
    .line 315
    move-object/from16 v8, v21

    .line 316
    .line 317
    goto :goto_10

    .line 318
    :cond_18
    new-instance v8, LI2/d;

    .line 319
    .line 320
    invoke-direct {v8, v7}, LI2/d;-><init>(Lq8/db$a;)V

    .line 321
    .line 322
    .line 323
    :goto_10
    sget v7, LI2/b;->a:I

    .line 324
    .line 325
    const v7, 0x7f0a0ab9

    .line 326
    .line 327
    .line 328
    invoke-virtual {v4, v7}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v9

    .line 332
    invoke-virtual {v4, v7, v8}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 333
    .line 334
    .line 335
    check-cast v9, Landroid/text/TextWatcher;

    .line 336
    .line 337
    if-eqz v9, :cond_19

    .line 338
    .line 339
    invoke-virtual {v4, v9}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 340
    .line 341
    .line 342
    :cond_19
    if-eqz v8, :cond_1a

    .line 343
    .line 344
    invoke-virtual {v4, v8}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 345
    .line 346
    .line 347
    :cond_1a
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 348
    .line 349
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 350
    .line 351
    .line 352
    move-result-object v27

    .line 353
    iget-object v4, v1, Lq8/cb;->b0:Landroid/view/View;

    .line 354
    .line 355
    move-object/from16 v28, v4

    .line 356
    .line 357
    check-cast v28, Landroid/widget/FrameLayout;

    .line 358
    .line 359
    invoke-virtual/range {v28 .. v28}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 360
    .line 361
    .line 362
    move-result-object v4

    .line 363
    const v7, 0x7f07013a

    .line 364
    .line 365
    .line 366
    invoke-virtual {v4, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 367
    .line 368
    .line 369
    move-result v29

    .line 370
    iget-object v4, v1, Lq8/cb;->b0:Landroid/view/View;

    .line 371
    .line 372
    check-cast v4, Landroid/widget/FrameLayout;

    .line 373
    .line 374
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 375
    .line 376
    .line 377
    move-result-object v4

    .line 378
    invoke-virtual {v4, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 379
    .line 380
    .line 381
    move-result v30

    .line 382
    const/16 v31, 0x0

    .line 383
    .line 384
    const/16 v32, 0x0

    .line 385
    .line 386
    invoke-interface/range {v27 .. v32}, Lq8/w0;->u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V

    .line 387
    .line 388
    .line 389
    :cond_1b
    and-long v7, v2, v17

    .line 390
    .line 391
    cmp-long v4, v7, v23

    .line 392
    .line 393
    if-eqz v4, :cond_1c

    .line 394
    .line 395
    iget-object v4, v1, Lq8/db;->e0:Lcom/apple/android/music/common/views/CustomEditText;

    .line 396
    .line 397
    invoke-static {v4, v13}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 398
    .line 399
    .line 400
    :cond_1c
    and-long v7, v2, v25

    .line 401
    .line 402
    cmp-long v4, v7, v23

    .line 403
    .line 404
    if-eqz v4, :cond_1d

    .line 405
    .line 406
    iget-object v4, v1, Lq8/db;->e0:Lcom/apple/android/music/common/views/CustomEditText;

    .line 407
    .line 408
    invoke-virtual {v4, v15}, Landroid/view/View;->setVisibility(I)V

    .line 409
    .line 410
    .line 411
    iget-object v4, v1, Lq8/cb;->Y:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 412
    .line 413
    invoke-virtual {v4, v0}, Landroid/view/View;->setVisibility(I)V

    .line 414
    .line 415
    .line 416
    :cond_1d
    and-long v7, v2, v19

    .line 417
    .line 418
    cmp-long v0, v7, v23

    .line 419
    .line 420
    if-eqz v0, :cond_1e

    .line 421
    .line 422
    iget-object v0, v1, Lq8/cb;->Y:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 423
    .line 424
    invoke-static {v0, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 425
    .line 426
    .line 427
    :cond_1e
    and-long/2addr v2, v11

    .line 428
    cmp-long v0, v2, v23

    .line 429
    .line 430
    if-eqz v0, :cond_1f

    .line 431
    .line 432
    iget-object v0, v1, Lq8/cb;->Y:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 433
    .line 434
    invoke-virtual {v0, v6}, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->setEllipsizeEnabled(Z)V

    .line 435
    .line 436
    .line 437
    :cond_1f
    return-void

    .line 438
    :catchall_0
    move-exception v0

    .line 439
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 440
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/db;->g0:J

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
    iput-wide v0, p0, Lq8/db;->g0:J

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
