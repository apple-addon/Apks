.class public final Lq8/Za;
.super Lq8/Ya;
.source "MusicApp"


# instance fields
.field public final Z:Lcom/apple/android/music/common/views/CustomTextView;

.field public final a0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final b0:Landroid/widget/Space;

.field public final c0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final d0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final e0:Landroid/widget/Space;

.field public final f0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final g0:Lcom/apple/android/music/common/views/CustomTextView;

.field public h0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    const/16 v0, 0x9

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
    const/4 v2, 0x1

    .line 9
    invoke-direct {p0, p1, p2, v2}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    const-wide/16 v3, -0x1

    .line 13
    .line 14
    iput-wide v3, p0, Lq8/Za;->h0:J

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    aget-object p1, v0, p1

    .line 18
    .line 19
    check-cast p1, Landroid/widget/LinearLayout;

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    aget-object p1, v0, v2

    .line 25
    .line 26
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 27
    .line 28
    iput-object p1, p0, Lq8/Za;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 29
    .line 30
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    const/4 p1, 0x2

    .line 34
    aget-object p1, v0, p1

    .line 35
    .line 36
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 37
    .line 38
    iput-object p1, p0, Lq8/Za;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 39
    .line 40
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    const/4 p1, 0x3

    .line 44
    aget-object p1, v0, p1

    .line 45
    .line 46
    check-cast p1, Landroid/widget/Space;

    .line 47
    .line 48
    iput-object p1, p0, Lq8/Za;->b0:Landroid/widget/Space;

    .line 49
    .line 50
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    const/4 p1, 0x4

    .line 54
    aget-object p1, v0, p1

    .line 55
    .line 56
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 57
    .line 58
    iput-object p1, p0, Lq8/Za;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 59
    .line 60
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    const/4 p1, 0x5

    .line 64
    aget-object p1, v0, p1

    .line 65
    .line 66
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 67
    .line 68
    iput-object p1, p0, Lq8/Za;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 69
    .line 70
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    const/4 p1, 0x6

    .line 74
    aget-object p1, v0, p1

    .line 75
    .line 76
    check-cast p1, Landroid/widget/Space;

    .line 77
    .line 78
    iput-object p1, p0, Lq8/Za;->e0:Landroid/widget/Space;

    .line 79
    .line 80
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    const/4 p1, 0x7

    .line 84
    aget-object p1, v0, p1

    .line 85
    .line 86
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 87
    .line 88
    iput-object p1, p0, Lq8/Za;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 89
    .line 90
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    const/16 p1, 0x8

    .line 94
    .line 95
    aget-object p1, v0, p1

    .line 96
    .line 97
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 98
    .line 99
    iput-object p1, p0, Lq8/Za;->g0:Lcom/apple/android/music/common/views/CustomTextView;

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
    invoke-virtual {p0}, Lq8/Za;->x()V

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
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/Za;->h0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/Za;->h0:J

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
    .locals 2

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
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x5c

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/Za;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0xaa

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    const/16 v0, 0x5f

    .line 33
    .line 34
    if-ne v0, p1, :cond_3

    .line 35
    .line 36
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 37
    .line 38
    iput-object p2, p0, Lq8/Ya;->Y:Lcom/apple/android/music/common/R0;

    .line 39
    .line 40
    return v1

    .line 41
    :cond_3
    const/16 p0, 0xae

    .line 42
    .line 43
    if-ne p0, p1, :cond_4

    .line 44
    .line 45
    check-cast p2, Ljava/lang/Boolean;

    .line 46
    .line 47
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    return v1

    .line 51
    :cond_4
    const/4 p0, 0x0

    .line 52
    return p0
.end method

.method public final l()V
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Za;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Za;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/Ya;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    const-wide/16 v6, 0x21

    .line 14
    .line 15
    and-long v8, v2, v6

    .line 16
    .line 17
    cmp-long v8, v8, v4

    .line 18
    .line 19
    const/4 v9, 0x0

    .line 20
    const/4 v10, 0x0

    .line 21
    if-eqz v8, :cond_19

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentBody1()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v9

    .line 29
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentTitle1()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v11

    .line 33
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentTitle3()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v12

    .line 37
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentTitle2()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v13

    .line 41
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentBody2()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v14

    .line 45
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentBody3()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    move-object v0, v9

    .line 51
    move-object v11, v0

    .line 52
    move-object v12, v11

    .line 53
    move-object v13, v12

    .line 54
    move-object v14, v13

    .line 55
    :goto_0
    const/4 v15, 0x1

    .line 56
    if-eqz v9, :cond_1

    .line 57
    .line 58
    move/from16 v16, v15

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    move/from16 v16, v10

    .line 62
    .line 63
    :goto_1
    if-eqz v11, :cond_2

    .line 64
    .line 65
    move/from16 v17, v15

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_2
    move/from16 v17, v10

    .line 69
    .line 70
    :goto_2
    if-eqz v12, :cond_3

    .line 71
    .line 72
    move/from16 v18, v15

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_3
    move/from16 v18, v10

    .line 76
    .line 77
    :goto_3
    if-eqz v13, :cond_4

    .line 78
    .line 79
    move/from16 v19, v15

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_4
    move/from16 v19, v10

    .line 83
    .line 84
    :goto_4
    if-eqz v14, :cond_5

    .line 85
    .line 86
    move/from16 v20, v15

    .line 87
    .line 88
    goto :goto_5

    .line 89
    :cond_5
    move/from16 v20, v10

    .line 90
    .line 91
    :goto_5
    if-eqz v0, :cond_6

    .line 92
    .line 93
    goto :goto_6

    .line 94
    :cond_6
    move v15, v10

    .line 95
    :goto_6
    if-eqz v8, :cond_8

    .line 96
    .line 97
    if-eqz v16, :cond_7

    .line 98
    .line 99
    const-wide/16 v21, 0x80

    .line 100
    .line 101
    :goto_7
    or-long v2, v2, v21

    .line 102
    .line 103
    goto :goto_8

    .line 104
    :cond_7
    const-wide/16 v21, 0x40

    .line 105
    .line 106
    goto :goto_7

    .line 107
    :cond_8
    :goto_8
    and-long v21, v2, v6

    .line 108
    .line 109
    cmp-long v8, v21, v4

    .line 110
    .line 111
    if-eqz v8, :cond_a

    .line 112
    .line 113
    if-eqz v17, :cond_9

    .line 114
    .line 115
    const-wide/16 v21, 0x200

    .line 116
    .line 117
    :goto_9
    or-long v2, v2, v21

    .line 118
    .line 119
    goto :goto_a

    .line 120
    :cond_9
    const-wide/16 v21, 0x100

    .line 121
    .line 122
    goto :goto_9

    .line 123
    :cond_a
    :goto_a
    and-long v21, v2, v6

    .line 124
    .line 125
    cmp-long v8, v21, v4

    .line 126
    .line 127
    if-eqz v8, :cond_c

    .line 128
    .line 129
    if-eqz v18, :cond_b

    .line 130
    .line 131
    const-wide/32 v21, 0x20000

    .line 132
    .line 133
    .line 134
    :goto_b
    or-long v2, v2, v21

    .line 135
    .line 136
    goto :goto_c

    .line 137
    :cond_b
    const-wide/32 v21, 0x10000

    .line 138
    .line 139
    .line 140
    goto :goto_b

    .line 141
    :cond_c
    :goto_c
    and-long v21, v2, v6

    .line 142
    .line 143
    cmp-long v8, v21, v4

    .line 144
    .line 145
    if-eqz v8, :cond_e

    .line 146
    .line 147
    if-eqz v19, :cond_d

    .line 148
    .line 149
    const-wide/16 v21, 0x2000

    .line 150
    .line 151
    :goto_d
    or-long v2, v2, v21

    .line 152
    .line 153
    goto :goto_e

    .line 154
    :cond_d
    const-wide/16 v21, 0x1000

    .line 155
    .line 156
    goto :goto_d

    .line 157
    :cond_e
    :goto_e
    and-long v21, v2, v6

    .line 158
    .line 159
    cmp-long v8, v21, v4

    .line 160
    .line 161
    if-eqz v8, :cond_10

    .line 162
    .line 163
    if-eqz v20, :cond_f

    .line 164
    .line 165
    const-wide/16 v21, 0x800

    .line 166
    .line 167
    :goto_f
    or-long v2, v2, v21

    .line 168
    .line 169
    goto :goto_10

    .line 170
    :cond_f
    const-wide/16 v21, 0x400

    .line 171
    .line 172
    goto :goto_f

    .line 173
    :cond_10
    :goto_10
    and-long v21, v2, v6

    .line 174
    .line 175
    cmp-long v8, v21, v4

    .line 176
    .line 177
    if-eqz v8, :cond_12

    .line 178
    .line 179
    if-eqz v15, :cond_11

    .line 180
    .line 181
    const-wide/32 v21, 0x8000

    .line 182
    .line 183
    .line 184
    :goto_11
    or-long v2, v2, v21

    .line 185
    .line 186
    goto :goto_12

    .line 187
    :cond_11
    const-wide/16 v21, 0x4000

    .line 188
    .line 189
    goto :goto_11

    .line 190
    :cond_12
    :goto_12
    const/16 v8, 0x8

    .line 191
    .line 192
    if-eqz v16, :cond_13

    .line 193
    .line 194
    move/from16 v16, v10

    .line 195
    .line 196
    goto :goto_13

    .line 197
    :cond_13
    move/from16 v16, v8

    .line 198
    .line 199
    :goto_13
    if-eqz v17, :cond_14

    .line 200
    .line 201
    move/from16 v17, v10

    .line 202
    .line 203
    goto :goto_14

    .line 204
    :cond_14
    move/from16 v17, v8

    .line 205
    .line 206
    :goto_14
    if-eqz v18, :cond_15

    .line 207
    .line 208
    move/from16 v18, v10

    .line 209
    .line 210
    goto :goto_15

    .line 211
    :cond_15
    move/from16 v18, v8

    .line 212
    .line 213
    :goto_15
    if-eqz v19, :cond_16

    .line 214
    .line 215
    move/from16 v19, v10

    .line 216
    .line 217
    goto :goto_16

    .line 218
    :cond_16
    move/from16 v19, v8

    .line 219
    .line 220
    :goto_16
    if-eqz v20, :cond_17

    .line 221
    .line 222
    move/from16 v20, v10

    .line 223
    .line 224
    goto :goto_17

    .line 225
    :cond_17
    move/from16 v20, v8

    .line 226
    .line 227
    :goto_17
    if-eqz v15, :cond_18

    .line 228
    .line 229
    goto :goto_18

    .line 230
    :cond_18
    move v10, v8

    .line 231
    :goto_18
    move-object v8, v0

    .line 232
    move-object v0, v9

    .line 233
    move-object v9, v11

    .line 234
    move/from16 v11, v16

    .line 235
    .line 236
    move/from16 v15, v19

    .line 237
    .line 238
    move-wide/from16 v23, v6

    .line 239
    .line 240
    move v6, v10

    .line 241
    move/from16 v10, v17

    .line 242
    .line 243
    move-wide/from16 v16, v4

    .line 244
    .line 245
    move/from16 v5, v18

    .line 246
    .line 247
    move/from16 v4, v20

    .line 248
    .line 249
    move-wide/from16 v18, v23

    .line 250
    .line 251
    goto :goto_19

    .line 252
    :cond_19
    move-wide/from16 v16, v4

    .line 253
    .line 254
    move-wide/from16 v18, v6

    .line 255
    .line 256
    move-object v0, v9

    .line 257
    move-object v8, v0

    .line 258
    move-object v12, v8

    .line 259
    move-object v13, v12

    .line 260
    move-object v14, v13

    .line 261
    move v4, v10

    .line 262
    move v5, v4

    .line 263
    move v6, v5

    .line 264
    move v11, v6

    .line 265
    move v15, v11

    .line 266
    :goto_19
    and-long v2, v2, v18

    .line 267
    .line 268
    cmp-long v2, v2, v16

    .line 269
    .line 270
    if-eqz v2, :cond_1a

    .line 271
    .line 272
    iget-object v2, v1, Lq8/Za;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 273
    .line 274
    invoke-static {v2, v9}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 275
    .line 276
    .line 277
    iget-object v2, v1, Lq8/Za;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 278
    .line 279
    invoke-virtual {v2, v10}, Landroid/view/View;->setVisibility(I)V

    .line 280
    .line 281
    .line 282
    iget-object v2, v1, Lq8/Za;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 283
    .line 284
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 285
    .line 286
    .line 287
    iget-object v0, v1, Lq8/Za;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 288
    .line 289
    invoke-virtual {v0, v11}, Landroid/view/View;->setVisibility(I)V

    .line 290
    .line 291
    .line 292
    iget-object v0, v1, Lq8/Za;->b0:Landroid/widget/Space;

    .line 293
    .line 294
    invoke-virtual {v0, v15}, Landroid/view/View;->setVisibility(I)V

    .line 295
    .line 296
    .line 297
    iget-object v0, v1, Lq8/Za;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 298
    .line 299
    invoke-static {v0, v13}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 300
    .line 301
    .line 302
    iget-object v0, v1, Lq8/Za;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 303
    .line 304
    invoke-virtual {v0, v15}, Landroid/view/View;->setVisibility(I)V

    .line 305
    .line 306
    .line 307
    iget-object v0, v1, Lq8/Za;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 308
    .line 309
    invoke-static {v0, v14}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 310
    .line 311
    .line 312
    iget-object v0, v1, Lq8/Za;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 313
    .line 314
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 315
    .line 316
    .line 317
    iget-object v0, v1, Lq8/Za;->e0:Landroid/widget/Space;

    .line 318
    .line 319
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 320
    .line 321
    .line 322
    iget-object v0, v1, Lq8/Za;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 323
    .line 324
    invoke-static {v0, v12}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 325
    .line 326
    .line 327
    iget-object v0, v1, Lq8/Za;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 328
    .line 329
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 330
    .line 331
    .line 332
    iget-object v0, v1, Lq8/Za;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 333
    .line 334
    invoke-static {v0, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 335
    .line 336
    .line 337
    iget-object v0, v1, Lq8/Za;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 338
    .line 339
    invoke-virtual {v0, v6}, Landroid/view/View;->setVisibility(I)V

    .line 340
    .line 341
    .line 342
    :cond_1a
    return-void

    .line 343
    :catchall_0
    move-exception v0

    .line 344
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 345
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
    iput-object p1, p0, Lq8/Ya;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/Za;->h0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/Za;->h0:J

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
    .locals 0

    .line 1
    iput-object p1, p0, Lq8/Ya;->Y:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    return-void
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Za;->h0:J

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
    iput-wide v0, p0, Lq8/Za;->h0:J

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
