.class public final Lq8/p6;
.super Lq8/o6;
.source "MusicApp"


# static fields
.field public static final h0:Landroid/util/SparseIntArray;


# instance fields
.field public final f0:Landroid/widget/RelativeLayout;

.field public g0:J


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
    sput-object v0, Lq8/p6;->h0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a08b2

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x4

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 10

    .line 1
    sget-object v0, Lq8/p6;->h0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p1, p2, v1, v2, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    aget-object v1, v0, v1

    .line 11
    .line 12
    move-object v6, v1

    .line 13
    check-cast v6, Landroid/widget/FrameLayout;

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    aget-object v1, v0, v1

    .line 17
    .line 18
    move-object v7, v1

    .line 19
    check-cast v7, Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 20
    .line 21
    const/4 v1, 0x4

    .line 22
    aget-object v1, v0, v1

    .line 23
    .line 24
    move-object v8, v1

    .line 25
    check-cast v8, Landroid/view/View;

    .line 26
    .line 27
    const/4 v1, 0x3

    .line 28
    aget-object v1, v0, v1

    .line 29
    .line 30
    move-object v9, v1

    .line 31
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 32
    .line 33
    move-object v3, p0

    .line 34
    move-object v4, p1

    .line 35
    move-object v5, p2

    .line 36
    invoke-direct/range {v3 .. v9}, Lq8/o6;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/views/AutosizeTextView;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 37
    .line 38
    .line 39
    const-wide/16 p0, -0x1

    .line 40
    .line 41
    iput-wide p0, v3, Lq8/p6;->g0:J

    .line 42
    .line 43
    const-class p0, Lq8/w0;

    .line 44
    .line 45
    invoke-virtual {v3, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 46
    .line 47
    .line 48
    iget-object p0, v3, Lq8/o6;->X:Landroid/widget/FrameLayout;

    .line 49
    .line 50
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object p0, v3, Lq8/o6;->Y:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 54
    .line 55
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    const/4 p0, 0x1

    .line 59
    aget-object p0, v0, p0

    .line 60
    .line 61
    check-cast p0, Landroid/widget/RelativeLayout;

    .line 62
    .line 63
    iput-object p0, v3, Lq8/p6;->f0:Landroid/widget/RelativeLayout;

    .line 64
    .line 65
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iget-object p0, v3, Lq8/o6;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 69
    .line 70
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    const p0, 0x7f0a02dc

    .line 74
    .line 75
    .line 76
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v3}, Lq8/p6;->x()V

    .line 80
    .line 81
    .line 82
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
    iget-wide p2, p0, Lq8/p6;->g0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/p6;->g0:J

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
    iget-wide p2, p0, Lq8/p6;->g0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x10

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/p6;->g0:J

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
    const/16 v1, 0x11

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/String;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/o6;->c0:Ljava/lang/String;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/p6;->g0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x2

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/p6;->g0:J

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
    const/4 v1, 0x0

    .line 30
    const/16 v2, 0x5c

    .line 31
    .line 32
    if-ne v2, p1, :cond_1

    .line 33
    .line 34
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 35
    .line 36
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 37
    .line 38
    .line 39
    iput-object p2, p0, Lq8/o6;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/p6;->g0:J

    .line 43
    .line 44
    const-wide/16 v3, 0x1

    .line 45
    .line 46
    or-long/2addr p1, v3

    .line 47
    iput-wide p1, p0, Lq8/p6;->g0:J

    .line 48
    .line 49
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 50
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    const/16 v2, 0x186

    .line 61
    .line 62
    if-ne v2, p1, :cond_2

    .line 63
    .line 64
    check-cast p2, Ljava/lang/Boolean;

    .line 65
    .line 66
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    iput-boolean p1, p0, Lq8/o6;->e0:Z

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/p6;->g0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/p6;->g0:J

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
    const/16 v2, 0x10

    .line 92
    .line 93
    if-ne v2, p1, :cond_3

    .line 94
    .line 95
    check-cast p2, Ljava/lang/String;

    .line 96
    .line 97
    iput-object p2, p0, Lq8/o6;->d0:Ljava/lang/String;

    .line 98
    .line 99
    monitor-enter p0

    .line 100
    :try_start_6
    iget-wide p1, p0, Lq8/p6;->g0:J

    .line 101
    .line 102
    const-wide/16 v3, 0x8

    .line 103
    .line 104
    or-long/2addr p1, v3

    .line 105
    iput-wide p1, p0, Lq8/p6;->g0:J

    .line 106
    .line 107
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 108
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    return v1
.end method

.method public final l()V
    .locals 32

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/p6;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/p6;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/o6;->c0:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/o6;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/o6;->e0:Z

    .line 16
    .line 17
    iget-object v8, v1, Lq8/o6;->d0:Ljava/lang/String;

    .line 18
    .line 19
    const-wide/16 v9, 0x3b

    .line 20
    .line 21
    and-long/2addr v9, v2

    .line 22
    cmp-long v9, v9, v4

    .line 23
    .line 24
    const-wide/16 v10, 0x100

    .line 25
    .line 26
    const-wide/16 v12, 0x400

    .line 27
    .line 28
    const/4 v14, 0x0

    .line 29
    const-wide/16 v15, 0x29

    .line 30
    .line 31
    const-wide/16 v17, 0x33

    .line 32
    .line 33
    const/16 v19, 0x1

    .line 34
    .line 35
    const/16 v20, 0x0

    .line 36
    .line 37
    if-eqz v9, :cond_b

    .line 38
    .line 39
    and-long v21, v2, v15

    .line 40
    .line 41
    cmp-long v9, v21, v4

    .line 42
    .line 43
    if-eqz v9, :cond_2

    .line 44
    .line 45
    if-eqz v6, :cond_0

    .line 46
    .line 47
    move/from16 v21, v19

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    move/from16 v21, v20

    .line 51
    .line 52
    :goto_0
    if-eqz v9, :cond_3

    .line 53
    .line 54
    if-eqz v21, :cond_1

    .line 55
    .line 56
    const-wide/16 v22, 0x800

    .line 57
    .line 58
    or-long v2, v2, v22

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    or-long/2addr v2, v12

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    move/from16 v21, v20

    .line 64
    .line 65
    :cond_3
    :goto_1
    and-long v22, v2, v17

    .line 66
    .line 67
    cmp-long v9, v22, v4

    .line 68
    .line 69
    if-eqz v9, :cond_a

    .line 70
    .line 71
    if-eqz v6, :cond_4

    .line 72
    .line 73
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v22

    .line 77
    goto :goto_2

    .line 78
    :cond_4
    move-object/from16 v22, v14

    .line 79
    .line 80
    :goto_2
    if-nez v22, :cond_5

    .line 81
    .line 82
    move/from16 v23, v19

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_5
    move/from16 v23, v20

    .line 86
    .line 87
    :goto_3
    if-eqz v22, :cond_6

    .line 88
    .line 89
    move/from16 v24, v19

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_6
    move/from16 v24, v20

    .line 93
    .line 94
    :goto_4
    if-eqz v9, :cond_8

    .line 95
    .line 96
    if-eqz v23, :cond_7

    .line 97
    .line 98
    const-wide/16 v25, 0x80

    .line 99
    .line 100
    :goto_5
    or-long v2, v2, v25

    .line 101
    .line 102
    goto :goto_6

    .line 103
    :cond_7
    const-wide/16 v25, 0x40

    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_8
    :goto_6
    and-long v25, v2, v17

    .line 107
    .line 108
    cmp-long v9, v25, v4

    .line 109
    .line 110
    if-eqz v9, :cond_c

    .line 111
    .line 112
    if-eqz v24, :cond_9

    .line 113
    .line 114
    const-wide/16 v25, 0x200

    .line 115
    .line 116
    or-long v2, v2, v25

    .line 117
    .line 118
    goto :goto_8

    .line 119
    :cond_9
    or-long/2addr v2, v10

    .line 120
    goto :goto_8

    .line 121
    :cond_a
    move-object/from16 v22, v14

    .line 122
    .line 123
    move/from16 v23, v20

    .line 124
    .line 125
    :goto_7
    move/from16 v24, v23

    .line 126
    .line 127
    goto :goto_8

    .line 128
    :cond_b
    move-object/from16 v22, v14

    .line 129
    .line 130
    move/from16 v21, v20

    .line 131
    .line 132
    move/from16 v23, v21

    .line 133
    .line 134
    goto :goto_7

    .line 135
    :cond_c
    :goto_8
    const-wide/16 v25, 0x24

    .line 136
    .line 137
    and-long v27, v2, v25

    .line 138
    .line 139
    cmp-long v9, v27, v4

    .line 140
    .line 141
    const/16 v27, 0x8

    .line 142
    .line 143
    if-eqz v9, :cond_10

    .line 144
    .line 145
    if-eqz v9, :cond_e

    .line 146
    .line 147
    if-eqz v7, :cond_d

    .line 148
    .line 149
    const-wide/32 v28, 0x82000

    .line 150
    .line 151
    .line 152
    :goto_9
    or-long v2, v2, v28

    .line 153
    .line 154
    goto :goto_a

    .line 155
    :cond_d
    const-wide/32 v28, 0x41000

    .line 156
    .line 157
    .line 158
    goto :goto_9

    .line 159
    :cond_e
    :goto_a
    if-eqz v7, :cond_f

    .line 160
    .line 161
    move/from16 v9, v20

    .line 162
    .line 163
    :goto_b
    move-wide/from16 v28, v4

    .line 164
    .line 165
    goto :goto_c

    .line 166
    :cond_f
    move/from16 v9, v27

    .line 167
    .line 168
    goto :goto_b

    .line 169
    :goto_c
    const v4, 0x7f07013a

    .line 170
    .line 171
    .line 172
    iget-object v5, v1, Lq8/p6;->f0:Landroid/widget/RelativeLayout;

    .line 173
    .line 174
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    invoke-virtual {v5, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 179
    .line 180
    .line 181
    move-result v4

    .line 182
    if-eqz v7, :cond_11

    .line 183
    .line 184
    iget-object v5, v1, Lq8/p6;->f0:Landroid/widget/RelativeLayout;

    .line 185
    .line 186
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 187
    .line 188
    .line 189
    move-result-object v5

    .line 190
    const v7, 0x7f070198

    .line 191
    .line 192
    .line 193
    invoke-virtual {v5, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 194
    .line 195
    .line 196
    move-result v5

    .line 197
    sub-float/2addr v4, v5

    .line 198
    goto :goto_d

    .line 199
    :cond_10
    move-wide/from16 v28, v4

    .line 200
    .line 201
    const/4 v4, 0x0

    .line 202
    move/from16 v9, v20

    .line 203
    .line 204
    :cond_11
    :goto_d
    const-wide/16 v30, 0x180

    .line 205
    .line 206
    and-long v30, v2, v30

    .line 207
    .line 208
    cmp-long v5, v30, v28

    .line 209
    .line 210
    if-eqz v5, :cond_12

    .line 211
    .line 212
    and-long/2addr v10, v2

    .line 213
    cmp-long v5, v10, v28

    .line 214
    .line 215
    if-eqz v5, :cond_12

    .line 216
    .line 217
    if-eqz v0, :cond_12

    .line 218
    .line 219
    move/from16 v5, v19

    .line 220
    .line 221
    goto :goto_e

    .line 222
    :cond_12
    move/from16 v5, v20

    .line 223
    .line 224
    :goto_e
    and-long v10, v2, v12

    .line 225
    .line 226
    cmp-long v7, v10, v28

    .line 227
    .line 228
    if-eqz v7, :cond_13

    .line 229
    .line 230
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 231
    .line 232
    .line 233
    move-result v7

    .line 234
    xor-int/lit8 v7, v7, 0x1

    .line 235
    .line 236
    goto :goto_f

    .line 237
    :cond_13
    move/from16 v7, v20

    .line 238
    .line 239
    :goto_f
    and-long v10, v2, v17

    .line 240
    .line 241
    cmp-long v10, v10, v28

    .line 242
    .line 243
    if-eqz v10, :cond_19

    .line 244
    .line 245
    if-eqz v23, :cond_14

    .line 246
    .line 247
    goto :goto_10

    .line 248
    :cond_14
    move-object/from16 v0, v22

    .line 249
    .line 250
    :goto_10
    if-eqz v24, :cond_15

    .line 251
    .line 252
    move/from16 v5, v19

    .line 253
    .line 254
    :cond_15
    if-eqz v10, :cond_17

    .line 255
    .line 256
    if-eqz v5, :cond_16

    .line 257
    .line 258
    const-wide/32 v10, 0x8000

    .line 259
    .line 260
    .line 261
    :goto_11
    or-long/2addr v2, v10

    .line 262
    goto :goto_12

    .line 263
    :cond_16
    const-wide/16 v10, 0x4000

    .line 264
    .line 265
    goto :goto_11

    .line 266
    :cond_17
    :goto_12
    if-eqz v5, :cond_18

    .line 267
    .line 268
    move/from16 v5, v20

    .line 269
    .line 270
    goto :goto_13

    .line 271
    :cond_18
    move/from16 v5, v27

    .line 272
    .line 273
    :goto_13
    move-object v14, v0

    .line 274
    goto :goto_14

    .line 275
    :cond_19
    move/from16 v5, v20

    .line 276
    .line 277
    :goto_14
    and-long v10, v2, v15

    .line 278
    .line 279
    cmp-long v0, v10, v28

    .line 280
    .line 281
    if-eqz v0, :cond_1e

    .line 282
    .line 283
    if-eqz v21, :cond_1a

    .line 284
    .line 285
    goto :goto_15

    .line 286
    :cond_1a
    move/from16 v19, v7

    .line 287
    .line 288
    :goto_15
    if-eqz v0, :cond_1c

    .line 289
    .line 290
    if-eqz v19, :cond_1b

    .line 291
    .line 292
    const-wide/32 v10, 0x20000

    .line 293
    .line 294
    .line 295
    :goto_16
    or-long/2addr v2, v10

    .line 296
    goto :goto_17

    .line 297
    :cond_1b
    const-wide/32 v10, 0x10000

    .line 298
    .line 299
    .line 300
    goto :goto_16

    .line 301
    :cond_1c
    :goto_17
    if-eqz v19, :cond_1d

    .line 302
    .line 303
    goto :goto_18

    .line 304
    :cond_1d
    move/from16 v20, v27

    .line 305
    .line 306
    :cond_1e
    :goto_18
    move/from16 v0, v20

    .line 307
    .line 308
    and-long v10, v2, v17

    .line 309
    .line 310
    cmp-long v7, v10, v28

    .line 311
    .line 312
    if-eqz v7, :cond_1f

    .line 313
    .line 314
    iget-object v7, v1, Lq8/o6;->Y:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 315
    .line 316
    invoke-static {v7, v14}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 317
    .line 318
    .line 319
    iget-object v7, v1, Lq8/p6;->f0:Landroid/widget/RelativeLayout;

    .line 320
    .line 321
    invoke-virtual {v7, v5}, Landroid/view/View;->setVisibility(I)V

    .line 322
    .line 323
    .line 324
    :cond_1f
    and-long v10, v2, v25

    .line 325
    .line 326
    cmp-long v5, v10, v28

    .line 327
    .line 328
    if-eqz v5, :cond_20

    .line 329
    .line 330
    iget-object v5, v1, Lq8/p6;->f0:Landroid/widget/RelativeLayout;

    .line 331
    .line 332
    invoke-static {v5, v4}, Lq8/G0;->y(Landroid/view/View;F)V

    .line 333
    .line 334
    .line 335
    iget-object v4, v1, Lq8/o6;->Z:Landroid/view/View;

    .line 336
    .line 337
    invoke-virtual {v4, v9}, Landroid/view/View;->setVisibility(I)V

    .line 338
    .line 339
    .line 340
    :cond_20
    and-long v4, v2, v15

    .line 341
    .line 342
    cmp-long v4, v4, v28

    .line 343
    .line 344
    if-eqz v4, :cond_21

    .line 345
    .line 346
    iget-object v4, v1, Lq8/o6;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 347
    .line 348
    invoke-virtual {v4, v0}, Landroid/view/View;->setVisibility(I)V

    .line 349
    .line 350
    .line 351
    :cond_21
    const-wide/16 v4, 0x21

    .line 352
    .line 353
    and-long/2addr v4, v2

    .line 354
    cmp-long v0, v4, v28

    .line 355
    .line 356
    if-eqz v0, :cond_22

    .line 357
    .line 358
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 359
    .line 360
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    iget-object v4, v1, Lq8/o6;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 365
    .line 366
    invoke-interface {v0, v4, v6}, Lq8/w0;->l(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 367
    .line 368
    .line 369
    :cond_22
    const-wide/16 v4, 0x28

    .line 370
    .line 371
    and-long/2addr v2, v4

    .line 372
    cmp-long v0, v2, v28

    .line 373
    .line 374
    if-eqz v0, :cond_23

    .line 375
    .line 376
    iget-object v0, v1, Lq8/o6;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 377
    .line 378
    invoke-static {v0, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 379
    .line 380
    .line 381
    :cond_23
    return-void

    .line 382
    :catchall_0
    move-exception v0

    .line 383
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 384
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/p6;->g0:J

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
    iput-wide v0, p0, Lq8/p6;->g0:J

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
