.class public final Lq8/Id;
.super Lq8/i0;
.source "MusicApp"


# instance fields
.field public final a0:Landroid/view/View;

.field public final b0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final c0:Landroid/widget/LinearLayout;

.field public final d0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final e0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final f0:Lcom/apple/android/music/common/views/CustomTextView;

.field public g0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 4

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v2, 0x0

    .line 9
    aget-object v2, v0, v2

    .line 10
    .line 11
    check-cast v2, Landroid/widget/LinearLayout;

    .line 12
    .line 13
    const/4 v3, 0x2

    .line 14
    aget-object v3, v0, v3

    .line 15
    .line 16
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 17
    .line 18
    invoke-direct {p0, p1, p2, v2, v3}, Lq8/i0;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    const-wide/16 v2, -0x1

    .line 22
    .line 23
    iput-wide v2, p0, Lq8/Id;->g0:J

    .line 24
    .line 25
    const-class p1, Lq8/w0;

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 28
    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    aget-object p1, v0, p1

    .line 32
    .line 33
    check-cast p1, Landroid/view/View;

    .line 34
    .line 35
    iput-object p1, p0, Lq8/Id;->a0:Landroid/view/View;

    .line 36
    .line 37
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    const/4 p1, 0x3

    .line 41
    aget-object p1, v0, p1

    .line 42
    .line 43
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 44
    .line 45
    iput-object p1, p0, Lq8/Id;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 46
    .line 47
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    const/4 p1, 0x4

    .line 51
    aget-object p1, v0, p1

    .line 52
    .line 53
    check-cast p1, Landroid/widget/LinearLayout;

    .line 54
    .line 55
    iput-object p1, p0, Lq8/Id;->c0:Landroid/widget/LinearLayout;

    .line 56
    .line 57
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    const/4 p1, 0x5

    .line 61
    aget-object p1, v0, p1

    .line 62
    .line 63
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 64
    .line 65
    iput-object p1, p0, Lq8/Id;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 66
    .line 67
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    const/4 p1, 0x6

    .line 71
    aget-object p1, v0, p1

    .line 72
    .line 73
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 74
    .line 75
    iput-object p1, p0, Lq8/Id;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 76
    .line 77
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    const/4 p1, 0x7

    .line 81
    aget-object p1, v0, p1

    .line 82
    .line 83
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 84
    .line 85
    iput-object p1, p0, Lq8/Id;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 86
    .line 87
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    iget-object p1, p0, Lq8/i0;->X:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast p1, Landroid/widget/LinearLayout;

    .line 93
    .line 94
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    iget-object p1, p0, Lq8/i0;->Y:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 100
    .line 101
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    const p1, 0x7f0a02dc

    .line 105
    .line 106
    .line 107
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0}, Lq8/Id;->x()V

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
    iget-wide p2, p0, Lq8/Id;->g0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/Id;->g0:J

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
    iget-wide p2, p0, Lq8/Id;->g0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x2

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/Id;->g0:J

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
    iget-wide p2, p0, Lq8/Id;->g0:J

    .line 45
    .line 46
    const-wide/16 v0, 0xc

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/Id;->g0:J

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
    const/16 p3, 0x1a7

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/Id;->g0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x10

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/Id;->g0:J

    .line 67
    .line 68
    monitor-exit p0

    .line 69
    return p1

    .line 70
    :catchall_3
    move-exception p1

    .line 71
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 72
    throw p1

    .line 73
    :cond_4
    const/16 p3, 0x6c

    .line 74
    .line 75
    if-ne p2, p3, :cond_5

    .line 76
    .line 77
    monitor-enter p0

    .line 78
    :try_start_4
    iget-wide p2, p0, Lq8/Id;->g0:J

    .line 79
    .line 80
    const-wide/16 v0, 0x20

    .line 81
    .line 82
    or-long/2addr p2, v0

    .line 83
    iput-wide p2, p0, Lq8/Id;->g0:J

    .line 84
    .line 85
    monitor-exit p0

    .line 86
    return p1

    .line 87
    :catchall_4
    move-exception p1

    .line 88
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 89
    throw p1

    .line 90
    :cond_5
    :goto_0
    const/4 p0, 0x0

    .line 91
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/16 v1, 0x5c

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lq8/i0;->Z:Ljava/lang/Object;

    .line 12
    .line 13
    monitor-enter p0

    .line 14
    :try_start_0
    iget-wide p1, p0, Lq8/Id;->g0:J

    .line 15
    .line 16
    const-wide/16 v2, 0x1

    .line 17
    .line 18
    or-long/2addr p1, v2

    .line 19
    iput-wide p1, p0, Lq8/Id;->g0:J

    .line 20
    .line 21
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x1

    .line 29
    return p0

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
    return v0
.end method

.method public final l()V
    .locals 38

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Id;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Id;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/i0;->Z:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    const-wide/16 v6, 0x7f

    .line 16
    .line 17
    and-long/2addr v6, v2

    .line 18
    cmp-long v6, v6, v4

    .line 19
    .line 20
    const-wide/16 v7, 0x49

    .line 21
    .line 22
    const-wide/16 v9, 0x41

    .line 23
    .line 24
    const-wide/16 v11, 0x51

    .line 25
    .line 26
    const-wide/16 v13, 0x43

    .line 27
    .line 28
    const-wide/16 v15, 0x45

    .line 29
    .line 30
    const-wide/16 v17, 0x61

    .line 31
    .line 32
    const/16 v19, 0x0

    .line 33
    .line 34
    const/16 v20, 0x0

    .line 35
    .line 36
    if-eqz v6, :cond_20

    .line 37
    .line 38
    and-long v21, v2, v15

    .line 39
    .line 40
    cmp-long v6, v21, v4

    .line 41
    .line 42
    const/16 v21, 0x8

    .line 43
    .line 44
    const/16 v22, 0x1

    .line 45
    .line 46
    if-eqz v6, :cond_5

    .line 47
    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v23

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    move-object/from16 v23, v19

    .line 56
    .line 57
    :goto_0
    if-eqz v23, :cond_1

    .line 58
    .line 59
    move/from16 v23, v22

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    move/from16 v23, v20

    .line 63
    .line 64
    :goto_1
    if-eqz v6, :cond_3

    .line 65
    .line 66
    if-eqz v23, :cond_2

    .line 67
    .line 68
    const-wide/16 v24, 0x1000

    .line 69
    .line 70
    :goto_2
    or-long v2, v2, v24

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_2
    const-wide/16 v24, 0x800

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_3
    :goto_3
    if-eqz v23, :cond_4

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_4
    move/from16 v6, v21

    .line 80
    .line 81
    goto :goto_5

    .line 82
    :cond_5
    :goto_4
    move/from16 v6, v20

    .line 83
    .line 84
    :goto_5
    and-long v23, v2, v13

    .line 85
    .line 86
    cmp-long v23, v23, v4

    .line 87
    .line 88
    if-eqz v23, :cond_b

    .line 89
    .line 90
    if-eqz v0, :cond_6

    .line 91
    .line 92
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v24

    .line 96
    goto :goto_6

    .line 97
    :cond_6
    move-object/from16 v24, v19

    .line 98
    .line 99
    :goto_6
    if-eqz v24, :cond_7

    .line 100
    .line 101
    move/from16 v25, v22

    .line 102
    .line 103
    goto :goto_7

    .line 104
    :cond_7
    move/from16 v25, v20

    .line 105
    .line 106
    :goto_7
    if-eqz v23, :cond_9

    .line 107
    .line 108
    if-eqz v25, :cond_8

    .line 109
    .line 110
    const-wide/32 v26, 0x40000

    .line 111
    .line 112
    .line 113
    :goto_8
    or-long v2, v2, v26

    .line 114
    .line 115
    goto :goto_9

    .line 116
    :cond_8
    const-wide/32 v26, 0x20000

    .line 117
    .line 118
    .line 119
    goto :goto_8

    .line 120
    :cond_9
    :goto_9
    if-eqz v25, :cond_a

    .line 121
    .line 122
    goto :goto_a

    .line 123
    :cond_a
    move/from16 v23, v21

    .line 124
    .line 125
    goto :goto_b

    .line 126
    :cond_b
    move-object/from16 v24, v19

    .line 127
    .line 128
    :goto_a
    move/from16 v23, v20

    .line 129
    .line 130
    :goto_b
    and-long v25, v2, v11

    .line 131
    .line 132
    cmp-long v25, v25, v4

    .line 133
    .line 134
    if-eqz v25, :cond_f

    .line 135
    .line 136
    if-eqz v0, :cond_c

    .line 137
    .line 138
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v26

    .line 142
    goto :goto_c

    .line 143
    :cond_c
    move-object/from16 v26, v19

    .line 144
    .line 145
    :goto_c
    if-nez v26, :cond_d

    .line 146
    .line 147
    move/from16 v27, v22

    .line 148
    .line 149
    goto :goto_d

    .line 150
    :cond_d
    move/from16 v27, v20

    .line 151
    .line 152
    :goto_d
    if-eqz v25, :cond_10

    .line 153
    .line 154
    if-eqz v27, :cond_e

    .line 155
    .line 156
    const-wide/16 v28, 0x100

    .line 157
    .line 158
    :goto_e
    or-long v2, v2, v28

    .line 159
    .line 160
    goto :goto_f

    .line 161
    :cond_e
    const-wide/16 v28, 0x80

    .line 162
    .line 163
    goto :goto_e

    .line 164
    :cond_f
    move-object/from16 v26, v19

    .line 165
    .line 166
    move/from16 v27, v20

    .line 167
    .line 168
    :cond_10
    :goto_f
    and-long v28, v2, v9

    .line 169
    .line 170
    cmp-long v25, v28, v4

    .line 171
    .line 172
    if-eqz v25, :cond_11

    .line 173
    .line 174
    if-eqz v0, :cond_11

    .line 175
    .line 176
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getPosition()I

    .line 177
    .line 178
    .line 179
    move-result v25

    .line 180
    goto :goto_10

    .line 181
    :cond_11
    move/from16 v25, v20

    .line 182
    .line 183
    :goto_10
    and-long v28, v2, v17

    .line 184
    .line 185
    cmp-long v28, v28, v4

    .line 186
    .line 187
    if-eqz v28, :cond_19

    .line 188
    .line 189
    if-eqz v0, :cond_12

    .line 190
    .line 191
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getDescription()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v29

    .line 195
    goto :goto_11

    .line 196
    :cond_12
    move-object/from16 v29, v19

    .line 197
    .line 198
    :goto_11
    if-eqz v29, :cond_13

    .line 199
    .line 200
    move/from16 v30, v22

    .line 201
    .line 202
    goto :goto_12

    .line 203
    :cond_13
    move/from16 v30, v20

    .line 204
    .line 205
    :goto_12
    if-nez v29, :cond_14

    .line 206
    .line 207
    move/from16 v31, v22

    .line 208
    .line 209
    goto :goto_13

    .line 210
    :cond_14
    move/from16 v31, v20

    .line 211
    .line 212
    :goto_13
    if-eqz v28, :cond_16

    .line 213
    .line 214
    if-eqz v30, :cond_15

    .line 215
    .line 216
    const-wide/16 v32, 0x4000

    .line 217
    .line 218
    :goto_14
    or-long v2, v2, v32

    .line 219
    .line 220
    goto :goto_15

    .line 221
    :cond_15
    const-wide/16 v32, 0x2000

    .line 222
    .line 223
    goto :goto_14

    .line 224
    :cond_16
    :goto_15
    and-long v32, v2, v17

    .line 225
    .line 226
    cmp-long v28, v32, v4

    .line 227
    .line 228
    if-eqz v28, :cond_18

    .line 229
    .line 230
    if-eqz v31, :cond_17

    .line 231
    .line 232
    const-wide/16 v32, 0x400

    .line 233
    .line 234
    :goto_16
    or-long v2, v2, v32

    .line 235
    .line 236
    goto :goto_17

    .line 237
    :cond_17
    const-wide/16 v32, 0x200

    .line 238
    .line 239
    goto :goto_16

    .line 240
    :cond_18
    :goto_17
    if-eqz v30, :cond_1a

    .line 241
    .line 242
    move/from16 v21, v20

    .line 243
    .line 244
    goto :goto_18

    .line 245
    :cond_19
    move-object/from16 v29, v19

    .line 246
    .line 247
    move/from16 v21, v20

    .line 248
    .line 249
    move/from16 v31, v21

    .line 250
    .line 251
    :cond_1a
    :goto_18
    and-long v32, v2, v7

    .line 252
    .line 253
    cmp-long v28, v32, v4

    .line 254
    .line 255
    if-eqz v28, :cond_1f

    .line 256
    .line 257
    if-eqz v0, :cond_1b

    .line 258
    .line 259
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v30

    .line 263
    goto :goto_19

    .line 264
    :cond_1b
    move-object/from16 v30, v19

    .line 265
    .line 266
    :goto_19
    if-nez v30, :cond_1c

    .line 267
    .line 268
    move/from16 v20, v22

    .line 269
    .line 270
    :cond_1c
    if-eqz v28, :cond_1d

    .line 271
    .line 272
    if-eqz v20, :cond_1e

    .line 273
    .line 274
    const-wide/32 v32, 0x10000

    .line 275
    .line 276
    .line 277
    :goto_1a
    or-long v2, v2, v32

    .line 278
    .line 279
    :cond_1d
    :goto_1b
    move-wide/from16 v34, v4

    .line 280
    .line 281
    move v5, v6

    .line 282
    move/from16 v6, v20

    .line 283
    .line 284
    move/from16 v4, v23

    .line 285
    .line 286
    move/from16 v20, v27

    .line 287
    .line 288
    move-wide/from16 v36, v7

    .line 289
    .line 290
    move/from16 v8, v21

    .line 291
    .line 292
    move-wide/from16 v21, v34

    .line 293
    .line 294
    move/from16 v7, v25

    .line 295
    .line 296
    move-wide/from16 v34, v9

    .line 297
    .line 298
    move-object/from16 v9, v24

    .line 299
    .line 300
    move-wide/from16 v23, v36

    .line 301
    .line 302
    move-object/from16 v10, v26

    .line 303
    .line 304
    move-wide/from16 v25, v34

    .line 305
    .line 306
    goto :goto_1c

    .line 307
    :cond_1e
    const-wide/32 v32, 0x8000

    .line 308
    .line 309
    .line 310
    goto :goto_1a

    .line 311
    :cond_1f
    move-object/from16 v30, v19

    .line 312
    .line 313
    goto :goto_1b

    .line 314
    :cond_20
    move-wide/from16 v21, v4

    .line 315
    .line 316
    move-wide/from16 v23, v7

    .line 317
    .line 318
    move-wide/from16 v25, v9

    .line 319
    .line 320
    move-object/from16 v9, v19

    .line 321
    .line 322
    move-object v10, v9

    .line 323
    move-object/from16 v29, v10

    .line 324
    .line 325
    move-object/from16 v30, v29

    .line 326
    .line 327
    move/from16 v4, v20

    .line 328
    .line 329
    move v5, v4

    .line 330
    move v6, v5

    .line 331
    move v7, v6

    .line 332
    move v8, v7

    .line 333
    move/from16 v31, v8

    .line 334
    .line 335
    :goto_1c
    and-long/2addr v11, v2

    .line 336
    cmp-long v11, v11, v21

    .line 337
    .line 338
    if-eqz v11, :cond_22

    .line 339
    .line 340
    if-eqz v20, :cond_21

    .line 341
    .line 342
    const-string v10, ""

    .line 343
    .line 344
    :cond_21
    invoke-static {v10}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 345
    .line 346
    .line 347
    move-result-object v10

    .line 348
    goto :goto_1d

    .line 349
    :cond_22
    move-object/from16 v10, v19

    .line 350
    .line 351
    :goto_1d
    and-long v17, v2, v17

    .line 352
    .line 353
    cmp-long v12, v17, v21

    .line 354
    .line 355
    if-eqz v12, :cond_24

    .line 356
    .line 357
    if-eqz v31, :cond_23

    .line 358
    .line 359
    const-string v29, ""

    .line 360
    .line 361
    :cond_23
    invoke-static/range {v29 .. v29}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 362
    .line 363
    .line 364
    move-result-object v17

    .line 365
    move-wide/from16 v34, v13

    .line 366
    .line 367
    move-object/from16 v13, v17

    .line 368
    .line 369
    move-wide/from16 v17, v34

    .line 370
    .line 371
    goto :goto_1e

    .line 372
    :cond_24
    move-wide/from16 v17, v13

    .line 373
    .line 374
    move-object/from16 v13, v19

    .line 375
    .line 376
    :goto_1e
    and-long v23, v2, v23

    .line 377
    .line 378
    cmp-long v14, v23, v21

    .line 379
    .line 380
    if-eqz v14, :cond_26

    .line 381
    .line 382
    if-eqz v6, :cond_25

    .line 383
    .line 384
    const-string v30, ""

    .line 385
    .line 386
    :cond_25
    invoke-static/range {v30 .. v30}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 387
    .line 388
    .line 389
    move-result-object v19

    .line 390
    :cond_26
    move-object/from16 v6, v19

    .line 391
    .line 392
    const-wide/16 v19, 0x40

    .line 393
    .line 394
    and-long v19, v2, v19

    .line 395
    .line 396
    cmp-long v19, v19, v21

    .line 397
    .line 398
    if-eqz v19, :cond_27

    .line 399
    .line 400
    move-wide/from16 v19, v15

    .line 401
    .line 402
    iget-object v15, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 403
    .line 404
    invoke-interface {v15}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 405
    .line 406
    .line 407
    move-result-object v15

    .line 408
    move-wide/from16 v23, v2

    .line 409
    .line 410
    iget-object v2, v1, Lq8/Id;->a0:Landroid/view/View;

    .line 411
    .line 412
    invoke-interface {v15, v2}, Lq8/w0;->x(Landroid/view/View;)V

    .line 413
    .line 414
    .line 415
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 416
    .line 417
    invoke-interface {v2}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 418
    .line 419
    .line 420
    move-result-object v27

    .line 421
    iget-object v2, v1, Lq8/i0;->X:Ljava/lang/Object;

    .line 422
    .line 423
    move-object/from16 v28, v2

    .line 424
    .line 425
    check-cast v28, Landroid/widget/LinearLayout;

    .line 426
    .line 427
    invoke-virtual/range {v28 .. v28}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 428
    .line 429
    .line 430
    move-result-object v2

    .line 431
    const v3, 0x7f07013a

    .line 432
    .line 433
    .line 434
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 435
    .line 436
    .line 437
    move-result v29

    .line 438
    const/16 v32, 0x0

    .line 439
    .line 440
    const/16 v30, 0x0

    .line 441
    .line 442
    const/16 v31, 0x0

    .line 443
    .line 444
    invoke-interface/range {v27 .. v32}, Lq8/w0;->u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V

    .line 445
    .line 446
    .line 447
    goto :goto_1f

    .line 448
    :cond_27
    move-wide/from16 v23, v2

    .line 449
    .line 450
    move-wide/from16 v19, v15

    .line 451
    .line 452
    :goto_1f
    and-long v2, v23, v17

    .line 453
    .line 454
    cmp-long v2, v2, v21

    .line 455
    .line 456
    if-eqz v2, :cond_28

    .line 457
    .line 458
    iget-object v2, v1, Lq8/Id;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 459
    .line 460
    invoke-static {v2, v9}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 461
    .line 462
    .line 463
    iget-object v2, v1, Lq8/Id;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 464
    .line 465
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 466
    .line 467
    .line 468
    :cond_28
    and-long v2, v23, v19

    .line 469
    .line 470
    cmp-long v2, v2, v21

    .line 471
    .line 472
    if-eqz v2, :cond_29

    .line 473
    .line 474
    iget-object v2, v1, Lq8/Id;->c0:Landroid/widget/LinearLayout;

    .line 475
    .line 476
    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 477
    .line 478
    .line 479
    :cond_29
    if-eqz v14, :cond_2a

    .line 480
    .line 481
    iget-object v2, v1, Lq8/Id;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 482
    .line 483
    invoke-static {v2, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 484
    .line 485
    .line 486
    :cond_2a
    and-long v2, v23, v25

    .line 487
    .line 488
    cmp-long v2, v2, v21

    .line 489
    .line 490
    if-eqz v2, :cond_2b

    .line 491
    .line 492
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 493
    .line 494
    invoke-interface {v2}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 495
    .line 496
    .line 497
    move-result-object v2

    .line 498
    iget-object v3, v1, Lq8/Id;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 499
    .line 500
    invoke-virtual {v2, v3, v0}, Lq8/W2;->H(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 501
    .line 502
    .line 503
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 504
    .line 505
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 506
    .line 507
    .line 508
    move-result-object v0

    .line 509
    iget-object v2, v1, Lq8/i0;->Y:Ljava/lang/Object;

    .line 510
    .line 511
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 512
    .line 513
    invoke-interface {v0, v2, v7}, Lq8/w0;->j(Lcom/apple/android/music/common/views/CustomTextView;I)V

    .line 514
    .line 515
    .line 516
    :cond_2b
    if-eqz v11, :cond_2c

    .line 517
    .line 518
    iget-object v0, v1, Lq8/Id;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 519
    .line 520
    invoke-static {v0, v10}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 521
    .line 522
    .line 523
    :cond_2c
    if-eqz v12, :cond_2d

    .line 524
    .line 525
    iget-object v0, v1, Lq8/Id;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 526
    .line 527
    invoke-static {v0, v13}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 528
    .line 529
    .line 530
    iget-object v0, v1, Lq8/Id;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 531
    .line 532
    invoke-virtual {v0, v8}, Landroid/view/View;->setVisibility(I)V

    .line 533
    .line 534
    .line 535
    :cond_2d
    return-void

    .line 536
    :catchall_0
    move-exception v0

    .line 537
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 538
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Id;->g0:J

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
    iput-wide v0, p0, Lq8/Id;->g0:J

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
