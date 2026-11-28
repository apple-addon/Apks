.class public final Lׅ/rs;
.super Lׅ/fw1;
.source "_"


# instance fields
.field public final A:Lׅ/gw1;

.field public final H:Lׅ/h9;

.field public final K:Ljava/util/ArrayList;

.field public P:Z

.field public final X:Ljava/lang/Object;

.field public final x:Ljava/util/ArrayList;

.field public final y:Ljava/util/ArrayList;

.field public final А:Ljava/util/ArrayList;

.field public final К:Ljava/util/ArrayList;

.field public final Н:Lׅ/h9;

.field public final Р:Lׅ/x41;

.field public final Х:Lׅ/k70;

.field public final у:Lׅ/h9;

.field public final х:Lׅ/gw1;


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;Lׅ/gw1;Lׅ/gw1;Lׅ/k70;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;Lׅ/h9;Ljava/util/ArrayList;Ljava/util/ArrayList;Lׅ/h9;Lׅ/h9;Z)V
    .locals 0

    .line 1
    const-string p13, "enteringNames"

    .line 2
    .line 3
    invoke-static {p9, p13}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lׅ/rs;->А:Ljava/util/ArrayList;

    .line 10
    .line 11
    iput-object p2, p0, Lׅ/rs;->A:Lׅ/gw1;

    .line 12
    .line 13
    iput-object p3, p0, Lׅ/rs;->х:Lׅ/gw1;

    .line 14
    .line 15
    iput-object p4, p0, Lׅ/rs;->Х:Lׅ/k70;

    .line 16
    .line 17
    iput-object p5, p0, Lׅ/rs;->X:Ljava/lang/Object;

    .line 18
    .line 19
    iput-object p6, p0, Lׅ/rs;->x:Ljava/util/ArrayList;

    .line 20
    .line 21
    iput-object p7, p0, Lׅ/rs;->y:Ljava/util/ArrayList;

    .line 22
    .line 23
    iput-object p8, p0, Lׅ/rs;->у:Lׅ/h9;

    .line 24
    .line 25
    iput-object p9, p0, Lׅ/rs;->К:Ljava/util/ArrayList;

    .line 26
    .line 27
    iput-object p10, p0, Lׅ/rs;->K:Ljava/util/ArrayList;

    .line 28
    .line 29
    iput-object p11, p0, Lׅ/rs;->Н:Lׅ/h9;

    .line 30
    .line 31
    iput-object p12, p0, Lׅ/rs;->H:Lׅ/h9;

    .line 32
    .line 33
    new-instance p1, Lׅ/x41;

    .line 34
    .line 35
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Lׅ/rs;->Р:Lׅ/x41;

    .line 39
    .line 40
    return-void
.end method

.method public static Х(Landroid/view/View;Ljava/util/ArrayList;)V
    .locals 4

    .line 1
    instance-of v0, p0, Landroid/view/ViewGroup;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Landroid/view/ViewGroup;

    .line 7
    .line 8
    sget v1, Lׅ/n72;->В:I

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/ViewGroup;->isTransitionGroup()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_3

    .line 21
    .line 22
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    const/4 v1, 0x0

    .line 31
    :goto_0
    if-ge v1, p0, :cond_3

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-nez v3, :cond_1

    .line 42
    .line 43
    invoke-static {v2, p1}, Lׅ/rs;->Х(Landroid/view/View;Ljava/util/ArrayList;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-nez v0, :cond_3

    .line 54
    .line 55
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    :cond_3
    return-void
.end method


# virtual methods
.method public final A(Lׅ/ac;Landroid/view/ViewGroup;)V
    .locals 1

    .line 1
    const-string v0, "backEvent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "container"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final B(Landroid/view/ViewGroup;)V
    .locals 1

    .line 1
    const-string v0, "container"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/rs;->Р:Lׅ/x41;

    .line 7
    .line 8
    monitor-enter p1

    .line 9
    :try_start_0
    iget-boolean v0, p1, Lׅ/x41;->В:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    monitor-exit p1

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x1

    .line 18
    iput-boolean v0, p1, Lׅ/x41;->В:Z

    .line 19
    .line 20
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    monitor-enter p1

    .line 22
    :try_start_1
    invoke-virtual {p1}, Ljava/lang/Object;->notifyAll()V

    .line 23
    .line 24
    .line 25
    monitor-exit p1

    .line 26
    return-void

    .line 27
    :catchall_1
    move-exception v0

    .line 28
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 29
    throw v0

    .line 30
    :goto_0
    :try_start_2
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 31
    throw v0
.end method

.method public final А(Landroid/view/ViewGroup;)V
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "container"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1}, Landroid/view/View;->isLaidOut()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    iget-object v4, v0, Lׅ/rs;->А:Ljava/util/ArrayList;

    .line 15
    .line 16
    const-string v6, "FragmentManager"

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    iget-boolean v2, v0, Lׅ/rs;->P:Z

    .line 21
    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    :cond_0
    move-object v11, v0

    .line 25
    move-object v10, v4

    .line 26
    goto/16 :goto_10

    .line 27
    .line 28
    :cond_1
    new-instance v2, Landroid/view/View;

    .line 29
    .line 30
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v7

    .line 34
    invoke-direct {v2, v7}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 35
    .line 36
    .line 37
    new-instance v7, Landroid/graphics/Rect;

    .line 38
    .line 39
    invoke-direct {v7}, Landroid/graphics/Rect;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 43
    .line 44
    .line 45
    move-result v8

    .line 46
    const/4 v10, 0x0

    .line 47
    const/4 v11, 0x0

    .line 48
    const/4 v12, 0x0

    .line 49
    :goto_0
    iget-object v13, v0, Lׅ/rs;->у:Lׅ/h9;

    .line 50
    .line 51
    iget-object v14, v0, Lׅ/rs;->X:Ljava/lang/Object;

    .line 52
    .line 53
    iget-object v15, v0, Lׅ/rs;->х:Lׅ/gw1;

    .line 54
    .line 55
    iget-object v9, v0, Lׅ/rs;->A:Lׅ/gw1;

    .line 56
    .line 57
    iget-object v5, v0, Lׅ/rs;->y:Ljava/util/ArrayList;

    .line 58
    .line 59
    iget-object v3, v0, Lׅ/rs;->x:Ljava/util/ArrayList;

    .line 60
    .line 61
    move/from16 v24, v11

    .line 62
    .line 63
    iget-object v11, v0, Lׅ/rs;->Х:Lׅ/k70;

    .line 64
    .line 65
    if-ge v12, v8, :cond_5

    .line 66
    .line 67
    invoke-virtual {v4, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v17

    .line 71
    add-int/lit8 v12, v12, 0x1

    .line 72
    .line 73
    move/from16 v25, v8

    .line 74
    .line 75
    move-object/from16 v8, v17

    .line 76
    .line 77
    check-cast v8, Lׅ/ss;

    .line 78
    .line 79
    iget-object v8, v8, Lׅ/ss;->A:Ljava/lang/Object;

    .line 80
    .line 81
    if-eqz v8, :cond_4

    .line 82
    .line 83
    if-eqz v9, :cond_4

    .line 84
    .line 85
    if-eqz v15, :cond_4

    .line 86
    .line 87
    invoke-virtual {v13}, Lׅ/wu1;->isEmpty()Z

    .line 88
    .line 89
    .line 90
    move-result v8

    .line 91
    if-nez v8, :cond_4

    .line 92
    .line 93
    if-eqz v14, :cond_4

    .line 94
    .line 95
    iget-object v8, v15, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 96
    .line 97
    iget-object v13, v9, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 98
    .line 99
    sget-object v17, Lׅ/d70;->В:Lׅ/i70;

    .line 100
    .line 101
    move/from16 v26, v12

    .line 102
    .line 103
    const-string v12, "inFragment"

    .line 104
    .line 105
    invoke-static {v8, v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    const-string v8, "outFragment"

    .line 109
    .line 110
    invoke-static {v13, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    new-instance v8, Lׅ/ka;

    .line 114
    .line 115
    invoke-direct {v8, v15, v9, v0}, Lׅ/ka;-><init>(Lׅ/gw1;Lׅ/gw1;Lׅ/rs;)V

    .line 116
    .line 117
    .line 118
    invoke-static {v1, v8}, Lׅ/az0;->В(Landroid/view/View;Ljava/lang/Runnable;)V

    .line 119
    .line 120
    .line 121
    iget-object v8, v0, Lׅ/rs;->Н:Lׅ/h9;

    .line 122
    .line 123
    invoke-virtual {v8}, Lׅ/h9;->values()Ljava/util/Collection;

    .line 124
    .line 125
    .line 126
    move-result-object v9

    .line 127
    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 128
    .line 129
    .line 130
    iget-object v9, v0, Lׅ/rs;->K:Ljava/util/ArrayList;

    .line 131
    .line 132
    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    .line 133
    .line 134
    .line 135
    move-result v12

    .line 136
    if-nez v12, :cond_2

    .line 137
    .line 138
    const/4 v12, 0x0

    .line 139
    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v9

    .line 143
    check-cast v9, Ljava/lang/String;

    .line 144
    .line 145
    invoke-virtual {v8, v9}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v8

    .line 149
    check-cast v8, Landroid/view/View;

    .line 150
    .line 151
    invoke-virtual {v11, v8, v14}, Lׅ/k70;->H(Landroid/view/View;Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    move-object v10, v8

    .line 155
    :cond_2
    iget-object v8, v0, Lׅ/rs;->H:Lׅ/h9;

    .line 156
    .line 157
    invoke-virtual {v8}, Lׅ/h9;->values()Ljava/util/Collection;

    .line 158
    .line 159
    .line 160
    move-result-object v9

    .line 161
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 162
    .line 163
    .line 164
    iget-object v9, v0, Lׅ/rs;->К:Ljava/util/ArrayList;

    .line 165
    .line 166
    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    .line 167
    .line 168
    .line 169
    move-result v12

    .line 170
    if-nez v12, :cond_3

    .line 171
    .line 172
    const/4 v12, 0x0

    .line 173
    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v9

    .line 177
    check-cast v9, Ljava/lang/String;

    .line 178
    .line 179
    invoke-virtual {v8, v9}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v8

    .line 183
    check-cast v8, Landroid/view/View;

    .line 184
    .line 185
    if-eqz v8, :cond_3

    .line 186
    .line 187
    new-instance v9, Lׅ/ka;

    .line 188
    .line 189
    invoke-direct {v9, v11, v8, v7}, Lׅ/ka;-><init>(Lׅ/k70;Landroid/view/View;Landroid/graphics/Rect;)V

    .line 190
    .line 191
    .line 192
    invoke-static {v1, v9}, Lׅ/az0;->В(Landroid/view/View;Ljava/lang/Runnable;)V

    .line 193
    .line 194
    .line 195
    const/4 v8, 0x1

    .line 196
    goto :goto_1

    .line 197
    :cond_3
    move/from16 v8, v24

    .line 198
    .line 199
    :goto_1
    invoke-virtual {v11, v14, v2, v3}, Lׅ/k70;->р(Ljava/lang/Object;Landroid/view/View;Ljava/util/ArrayList;)V

    .line 200
    .line 201
    .line 202
    const/16 v19, 0x0

    .line 203
    .line 204
    const/16 v20, 0x0

    .line 205
    .line 206
    iget-object v3, v0, Lׅ/rs;->X:Ljava/lang/Object;

    .line 207
    .line 208
    move-object/from16 v21, v3

    .line 209
    .line 210
    move-object/from16 v18, v3

    .line 211
    .line 212
    move-object/from16 v22, v5

    .line 213
    .line 214
    move-object/from16 v17, v11

    .line 215
    .line 216
    invoke-virtual/range {v17 .. v22}, Lׅ/k70;->Н(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;)V

    .line 217
    .line 218
    .line 219
    move v11, v8

    .line 220
    :goto_2
    move/from16 v8, v25

    .line 221
    .line 222
    move/from16 v12, v26

    .line 223
    .line 224
    goto/16 :goto_0

    .line 225
    .line 226
    :cond_4
    move/from16 v26, v12

    .line 227
    .line 228
    move/from16 v11, v24

    .line 229
    .line 230
    goto :goto_2

    .line 231
    :cond_5
    move-object v8, v11

    .line 232
    new-instance v11, Ljava/util/ArrayList;

    .line 233
    .line 234
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 238
    .line 239
    .line 240
    move-result v12

    .line 241
    move-object/from16 v25, v3

    .line 242
    .line 243
    move-object/from16 v26, v5

    .line 244
    .line 245
    move-object/from16 v27, v13

    .line 246
    .line 247
    const/4 v3, 0x0

    .line 248
    const/4 v5, 0x0

    .line 249
    const/4 v13, 0x0

    .line 250
    :goto_3
    const-string v0, "View: "

    .line 251
    .line 252
    if-ge v13, v12, :cond_10

    .line 253
    .line 254
    invoke-virtual {v4, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v17

    .line 258
    add-int/lit8 v13, v13, 0x1

    .line 259
    .line 260
    move/from16 v28, v12

    .line 261
    .line 262
    move-object/from16 v12, v17

    .line 263
    .line 264
    check-cast v12, Lׅ/ss;

    .line 265
    .line 266
    move/from16 v29, v13

    .line 267
    .line 268
    iget-object v13, v12, Lׅ/ps;->В:Ljava/lang/Object;

    .line 269
    .line 270
    check-cast v13, Lׅ/gw1;

    .line 271
    .line 272
    move-object/from16 v30, v4

    .line 273
    .line 274
    iget-object v4, v12, Lׅ/ss;->B:Ljava/lang/Object;

    .line 275
    .line 276
    invoke-virtual {v8, v4}, Lׅ/k70;->Х(Ljava/lang/Object;)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v4

    .line 280
    if-eqz v4, :cond_f

    .line 281
    .line 282
    move-object/from16 v31, v14

    .line 283
    .line 284
    new-instance v14, Ljava/util/ArrayList;

    .line 285
    .line 286
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 287
    .line 288
    .line 289
    move-object/from16 v32, v5

    .line 290
    .line 291
    iget-object v5, v13, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 292
    .line 293
    move-object/from16 v33, v3

    .line 294
    .line 295
    iget-object v3, v5, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 296
    .line 297
    invoke-static {v3, v14}, Lׅ/rs;->Х(Landroid/view/View;Ljava/util/ArrayList;)V

    .line 298
    .line 299
    .line 300
    if-eqz v31, :cond_8

    .line 301
    .line 302
    if-eq v13, v9, :cond_6

    .line 303
    .line 304
    if-ne v13, v15, :cond_8

    .line 305
    .line 306
    :cond_6
    if-ne v13, v9, :cond_7

    .line 307
    .line 308
    invoke-static/range {v25 .. v25}, Lkotlin/collections/CollectionsKt;->h(Ljava/util/ArrayList;)Ljava/util/Set;

    .line 309
    .line 310
    .line 311
    move-result-object v3

    .line 312
    invoke-virtual {v14, v3}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 313
    .line 314
    .line 315
    goto :goto_4

    .line 316
    :cond_7
    invoke-static/range {v26 .. v26}, Lkotlin/collections/CollectionsKt;->h(Ljava/util/ArrayList;)Ljava/util/Set;

    .line 317
    .line 318
    .line 319
    move-result-object v3

    .line 320
    invoke-virtual {v14, v3}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 321
    .line 322
    .line 323
    :cond_8
    :goto_4
    invoke-virtual {v14}, Ljava/util/ArrayList;->isEmpty()Z

    .line 324
    .line 325
    .line 326
    move-result v3

    .line 327
    if-eqz v3, :cond_9

    .line 328
    .line 329
    invoke-virtual {v8, v2, v4}, Lׅ/k70;->В(Landroid/view/View;Ljava/lang/Object;)V

    .line 330
    .line 331
    .line 332
    move-object/from16 v17, v2

    .line 333
    .line 334
    move-object v3, v4

    .line 335
    move-object v4, v14

    .line 336
    goto :goto_5

    .line 337
    :cond_9
    invoke-virtual {v8, v4, v14}, Lׅ/k70;->B(Ljava/lang/Object;Ljava/util/ArrayList;)V

    .line 338
    .line 339
    .line 340
    const/16 v21, 0x0

    .line 341
    .line 342
    const/16 v22, 0x0

    .line 343
    .line 344
    move-object/from16 v19, v4

    .line 345
    .line 346
    move-object/from16 v18, v4

    .line 347
    .line 348
    move-object/from16 v17, v8

    .line 349
    .line 350
    move-object/from16 v20, v14

    .line 351
    .line 352
    invoke-virtual/range {v17 .. v22}, Lׅ/k70;->Н(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;)V

    .line 353
    .line 354
    .line 355
    move-object/from16 v3, v18

    .line 356
    .line 357
    move-object/from16 v4, v20

    .line 358
    .line 359
    iget v14, v13, Lׅ/gw1;->В:I

    .line 360
    .line 361
    move-object/from16 v17, v2

    .line 362
    .line 363
    const/4 v2, 0x3

    .line 364
    if-ne v14, v2, :cond_a

    .line 365
    .line 366
    const/4 v2, 0x0

    .line 367
    iput-boolean v2, v13, Lׅ/gw1;->y:Z

    .line 368
    .line 369
    new-instance v2, Ljava/util/ArrayList;

    .line 370
    .line 371
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 372
    .line 373
    .line 374
    iget-object v14, v5, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 375
    .line 376
    invoke-virtual {v2, v14}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 377
    .line 378
    .line 379
    iget-object v5, v5, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 380
    .line 381
    invoke-virtual {v8, v3, v5, v2}, Lׅ/k70;->K(Ljava/lang/Object;Landroid/view/View;Ljava/util/ArrayList;)V

    .line 382
    .line 383
    .line 384
    new-instance v2, Lׅ/Н;

    .line 385
    .line 386
    const/16 v5, 0x16

    .line 387
    .line 388
    invoke-direct {v2, v5, v4}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 389
    .line 390
    .line 391
    invoke-static {v1, v2}, Lׅ/az0;->В(Landroid/view/View;Ljava/lang/Runnable;)V

    .line 392
    .line 393
    .line 394
    :cond_a
    :goto_5
    iget v2, v13, Lׅ/gw1;->В:I

    .line 395
    .line 396
    const/4 v5, 0x2

    .line 397
    if-ne v2, v5, :cond_c

    .line 398
    .line 399
    invoke-virtual {v11, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 400
    .line 401
    .line 402
    if-eqz v24, :cond_b

    .line 403
    .line 404
    invoke-virtual {v8, v3, v7}, Lׅ/k70;->Р(Ljava/lang/Object;Landroid/graphics/Rect;)V

    .line 405
    .line 406
    .line 407
    :cond_b
    invoke-static {v5}, Landroidx/fragment/app/A;->l(I)Z

    .line 408
    .line 409
    .line 410
    move-result v2

    .line 411
    if-eqz v2, :cond_d

    .line 412
    .line 413
    new-instance v2, Ljava/lang/StringBuilder;

    .line 414
    .line 415
    const-string v5, "Entering Transition: "

    .line 416
    .line 417
    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 421
    .line 422
    .line 423
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v2

    .line 427
    invoke-static {v6, v2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 428
    .line 429
    .line 430
    const-string v2, ">>>>> EnteringViews <<<<<"

    .line 431
    .line 432
    invoke-static {v6, v2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 433
    .line 434
    .line 435
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 436
    .line 437
    .line 438
    move-result v2

    .line 439
    const/4 v5, 0x0

    .line 440
    :goto_6
    if-ge v5, v2, :cond_d

    .line 441
    .line 442
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 443
    .line 444
    .line 445
    move-result-object v13

    .line 446
    add-int/lit8 v5, v5, 0x1

    .line 447
    .line 448
    check-cast v13, Landroid/view/View;

    .line 449
    .line 450
    new-instance v14, Ljava/lang/StringBuilder;

    .line 451
    .line 452
    invoke-direct {v14, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 453
    .line 454
    .line 455
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 456
    .line 457
    .line 458
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v13

    .line 462
    invoke-static {v6, v13}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 463
    .line 464
    .line 465
    goto :goto_6

    .line 466
    :cond_c
    invoke-virtual {v8, v10, v3}, Lׅ/k70;->H(Landroid/view/View;Ljava/lang/Object;)V

    .line 467
    .line 468
    .line 469
    const/16 v23, 0x2

    .line 470
    .line 471
    invoke-static/range {v23 .. v23}, Landroidx/fragment/app/A;->l(I)Z

    .line 472
    .line 473
    .line 474
    move-result v2

    .line 475
    if-eqz v2, :cond_d

    .line 476
    .line 477
    new-instance v2, Ljava/lang/StringBuilder;

    .line 478
    .line 479
    const-string v5, "Exiting Transition: "

    .line 480
    .line 481
    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 482
    .line 483
    .line 484
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 485
    .line 486
    .line 487
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 488
    .line 489
    .line 490
    move-result-object v2

    .line 491
    invoke-static {v6, v2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 492
    .line 493
    .line 494
    const-string v2, ">>>>> ExitingViews <<<<<"

    .line 495
    .line 496
    invoke-static {v6, v2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 497
    .line 498
    .line 499
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 500
    .line 501
    .line 502
    move-result v2

    .line 503
    const/4 v5, 0x0

    .line 504
    :goto_7
    if-ge v5, v2, :cond_d

    .line 505
    .line 506
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 507
    .line 508
    .line 509
    move-result-object v13

    .line 510
    add-int/lit8 v5, v5, 0x1

    .line 511
    .line 512
    check-cast v13, Landroid/view/View;

    .line 513
    .line 514
    new-instance v14, Ljava/lang/StringBuilder;

    .line 515
    .line 516
    invoke-direct {v14, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 517
    .line 518
    .line 519
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 520
    .line 521
    .line 522
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 523
    .line 524
    .line 525
    move-result-object v13

    .line 526
    invoke-static {v6, v13}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 527
    .line 528
    .line 529
    goto :goto_7

    .line 530
    :cond_d
    iget-boolean v0, v12, Lׅ/ss;->А:Z

    .line 531
    .line 532
    if-eqz v0, :cond_e

    .line 533
    .line 534
    move-object/from16 v2, v33

    .line 535
    .line 536
    invoke-virtual {v8, v2, v3}, Lׅ/k70;->К(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 537
    .line 538
    .line 539
    move-result-object v3

    .line 540
    move-object/from16 v2, v17

    .line 541
    .line 542
    move/from16 v12, v28

    .line 543
    .line 544
    move/from16 v13, v29

    .line 545
    .line 546
    move-object/from16 v4, v30

    .line 547
    .line 548
    move-object/from16 v14, v31

    .line 549
    .line 550
    move-object/from16 v5, v32

    .line 551
    .line 552
    goto/16 :goto_3

    .line 553
    .line 554
    :cond_e
    move-object/from16 v4, v32

    .line 555
    .line 556
    move-object/from16 v2, v33

    .line 557
    .line 558
    invoke-virtual {v8, v4, v3}, Lׅ/k70;->К(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 559
    .line 560
    .line 561
    move-result-object v5

    .line 562
    move-object v3, v2

    .line 563
    move-object/from16 v2, v17

    .line 564
    .line 565
    move/from16 v12, v28

    .line 566
    .line 567
    move/from16 v13, v29

    .line 568
    .line 569
    move-object/from16 v4, v30

    .line 570
    .line 571
    move-object/from16 v14, v31

    .line 572
    .line 573
    goto/16 :goto_3

    .line 574
    .line 575
    :cond_f
    move-object/from16 v17, v2

    .line 576
    .line 577
    move-object v2, v3

    .line 578
    move-object v4, v5

    .line 579
    move-object/from16 v2, v17

    .line 580
    .line 581
    move/from16 v12, v28

    .line 582
    .line 583
    move/from16 v13, v29

    .line 584
    .line 585
    move-object/from16 v4, v30

    .line 586
    .line 587
    goto/16 :goto_3

    .line 588
    .line 589
    :cond_10
    move-object v2, v3

    .line 590
    move-object/from16 v30, v4

    .line 591
    .line 592
    move-object v4, v5

    .line 593
    move-object v3, v14

    .line 594
    invoke-virtual {v8, v2, v4, v3}, Lׅ/k70;->у(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 595
    .line 596
    .line 597
    move-result-object v2

    .line 598
    const/16 v23, 0x2

    .line 599
    .line 600
    invoke-static/range {v23 .. v23}, Landroidx/fragment/app/A;->l(I)Z

    .line 601
    .line 602
    .line 603
    move-result v4

    .line 604
    if-eqz v4, :cond_11

    .line 605
    .line 606
    new-instance v4, Ljava/lang/StringBuilder;

    .line 607
    .line 608
    const-string v5, "Final merged transition: "

    .line 609
    .line 610
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 611
    .line 612
    .line 613
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 614
    .line 615
    .line 616
    const-string v5, " for container "

    .line 617
    .line 618
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 619
    .line 620
    .line 621
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 622
    .line 623
    .line 624
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 625
    .line 626
    .line 627
    move-result-object v4

    .line 628
    invoke-static {v6, v4}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 629
    .line 630
    .line 631
    :cond_11
    new-instance v4, Lkotlin/Pair;

    .line 632
    .line 633
    invoke-direct {v4, v11, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 634
    .line 635
    .line 636
    invoke-virtual {v4}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 637
    .line 638
    .line 639
    move-result-object v2

    .line 640
    check-cast v2, Ljava/util/ArrayList;

    .line 641
    .line 642
    invoke-virtual {v4}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 643
    .line 644
    .line 645
    move-result-object v4

    .line 646
    new-instance v5, Ljava/util/ArrayList;

    .line 647
    .line 648
    invoke-static/range {v30 .. v30}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 649
    .line 650
    .line 651
    move-result v7

    .line 652
    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 653
    .line 654
    .line 655
    invoke-virtual/range {v30 .. v30}, Ljava/util/ArrayList;->size()I

    .line 656
    .line 657
    .line 658
    move-result v7

    .line 659
    const/4 v8, 0x0

    .line 660
    :goto_8
    if-ge v8, v7, :cond_12

    .line 661
    .line 662
    move-object/from16 v10, v30

    .line 663
    .line 664
    invoke-virtual {v10, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 665
    .line 666
    .line 667
    move-result-object v11

    .line 668
    add-int/lit8 v8, v8, 0x1

    .line 669
    .line 670
    check-cast v11, Lׅ/ss;

    .line 671
    .line 672
    iget-object v11, v11, Lׅ/ps;->В:Ljava/lang/Object;

    .line 673
    .line 674
    check-cast v11, Lׅ/gw1;

    .line 675
    .line 676
    invoke-virtual {v5, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 677
    .line 678
    .line 679
    goto :goto_8

    .line 680
    :cond_12
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 681
    .line 682
    .line 683
    move-result v7

    .line 684
    const/4 v8, 0x0

    .line 685
    move-object/from16 v11, p0

    .line 686
    .line 687
    :goto_9
    iget-object v10, v11, Lׅ/rs;->Х:Lׅ/k70;

    .line 688
    .line 689
    if-ge v8, v7, :cond_13

    .line 690
    .line 691
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 692
    .line 693
    .line 694
    move-result-object v12

    .line 695
    add-int/lit8 v8, v8, 0x1

    .line 696
    .line 697
    check-cast v12, Lׅ/gw1;

    .line 698
    .line 699
    iget-object v13, v12, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 700
    .line 701
    new-instance v13, Lׅ/ka;

    .line 702
    .line 703
    const/4 v14, 0x6

    .line 704
    invoke-direct {v13, v12, v14, v11}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 705
    .line 706
    .line 707
    invoke-virtual {v10, v13, v4}, Lׅ/k70;->P(Ljava/lang/Runnable;Ljava/lang/Object;)V

    .line 708
    .line 709
    .line 710
    goto :goto_9

    .line 711
    :cond_13
    new-instance v5, Lׅ/qs;

    .line 712
    .line 713
    invoke-direct {v5, v11, v1, v4}, Lׅ/qs;-><init>(Lׅ/rs;Landroid/view/ViewGroup;Ljava/lang/Object;)V

    .line 714
    .line 715
    .line 716
    const/4 v4, 0x4

    .line 717
    invoke-static {v4, v2}, Lׅ/d70;->В(ILjava/util/ArrayList;)V

    .line 718
    .line 719
    .line 720
    new-instance v4, Ljava/util/ArrayList;

    .line 721
    .line 722
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 723
    .line 724
    .line 725
    iget-object v7, v11, Lׅ/rs;->y:Ljava/util/ArrayList;

    .line 726
    .line 727
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 728
    .line 729
    .line 730
    move-result v8

    .line 731
    const/4 v12, 0x0

    .line 732
    :goto_a
    if-ge v12, v8, :cond_14

    .line 733
    .line 734
    invoke-virtual {v7, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 735
    .line 736
    .line 737
    move-result-object v13

    .line 738
    check-cast v13, Landroid/view/View;

    .line 739
    .line 740
    sget-object v14, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 741
    .line 742
    invoke-static {v13}, Lׅ/a72;->Х(Landroid/view/View;)Ljava/lang/String;

    .line 743
    .line 744
    .line 745
    move-result-object v14

    .line 746
    invoke-virtual {v4, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 747
    .line 748
    .line 749
    const/4 v14, 0x0

    .line 750
    invoke-static {v13, v14}, Lׅ/a72;->Н(Landroid/view/View;Ljava/lang/String;)V

    .line 751
    .line 752
    .line 753
    add-int/lit8 v12, v12, 0x1

    .line 754
    .line 755
    goto :goto_a

    .line 756
    :cond_14
    const/16 v23, 0x2

    .line 757
    .line 758
    invoke-static/range {v23 .. v23}, Landroidx/fragment/app/A;->l(I)Z

    .line 759
    .line 760
    .line 761
    move-result v8

    .line 762
    iget-object v12, v11, Lׅ/rs;->x:Ljava/util/ArrayList;

    .line 763
    .line 764
    if-eqz v8, :cond_16

    .line 765
    .line 766
    const-string v8, ">>>>> Beginning transition <<<<<"

    .line 767
    .line 768
    invoke-static {v6, v8}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 769
    .line 770
    .line 771
    const-string v8, ">>>>> SharedElementFirstOutViews <<<<<"

    .line 772
    .line 773
    invoke-static {v6, v8}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 774
    .line 775
    .line 776
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 777
    .line 778
    .line 779
    move-result v8

    .line 780
    const/4 v13, 0x0

    .line 781
    :goto_b
    const-string v14, " Name: "

    .line 782
    .line 783
    if-ge v13, v8, :cond_15

    .line 784
    .line 785
    invoke-virtual {v12, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 786
    .line 787
    .line 788
    move-result-object v17

    .line 789
    add-int/lit8 v13, v13, 0x1

    .line 790
    .line 791
    move-object/from16 v18, v5

    .line 792
    .line 793
    move-object/from16 v5, v17

    .line 794
    .line 795
    check-cast v5, Landroid/view/View;

    .line 796
    .line 797
    move/from16 v17, v8

    .line 798
    .line 799
    new-instance v8, Ljava/lang/StringBuilder;

    .line 800
    .line 801
    invoke-direct {v8, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 802
    .line 803
    .line 804
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 805
    .line 806
    .line 807
    invoke-virtual {v8, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 808
    .line 809
    .line 810
    sget-object v14, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 811
    .line 812
    invoke-static {v5}, Lׅ/a72;->Х(Landroid/view/View;)Ljava/lang/String;

    .line 813
    .line 814
    .line 815
    move-result-object v5

    .line 816
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 817
    .line 818
    .line 819
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 820
    .line 821
    .line 822
    move-result-object v5

    .line 823
    invoke-static {v6, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 824
    .line 825
    .line 826
    move/from16 v8, v17

    .line 827
    .line 828
    move-object/from16 v5, v18

    .line 829
    .line 830
    goto :goto_b

    .line 831
    :cond_15
    move-object/from16 v18, v5

    .line 832
    .line 833
    const-string v5, ">>>>> SharedElementLastInViews <<<<<"

    .line 834
    .line 835
    invoke-static {v6, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 836
    .line 837
    .line 838
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 839
    .line 840
    .line 841
    move-result v5

    .line 842
    const/4 v8, 0x0

    .line 843
    :goto_c
    if-ge v8, v5, :cond_17

    .line 844
    .line 845
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 846
    .line 847
    .line 848
    move-result-object v13

    .line 849
    add-int/lit8 v8, v8, 0x1

    .line 850
    .line 851
    check-cast v13, Landroid/view/View;

    .line 852
    .line 853
    move/from16 v17, v5

    .line 854
    .line 855
    new-instance v5, Ljava/lang/StringBuilder;

    .line 856
    .line 857
    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 858
    .line 859
    .line 860
    invoke-virtual {v5, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 861
    .line 862
    .line 863
    invoke-virtual {v5, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 864
    .line 865
    .line 866
    sget-object v19, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 867
    .line 868
    invoke-static {v13}, Lׅ/a72;->Х(Landroid/view/View;)Ljava/lang/String;

    .line 869
    .line 870
    .line 871
    move-result-object v13

    .line 872
    invoke-virtual {v5, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 873
    .line 874
    .line 875
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 876
    .line 877
    .line 878
    move-result-object v5

    .line 879
    invoke-static {v6, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 880
    .line 881
    .line 882
    move/from16 v5, v17

    .line 883
    .line 884
    goto :goto_c

    .line 885
    :cond_16
    move-object/from16 v18, v5

    .line 886
    .line 887
    :cond_17
    invoke-interface/range {v18 .. v18}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 888
    .line 889
    .line 890
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 891
    .line 892
    .line 893
    move-result v0

    .line 894
    new-instance v5, Ljava/util/ArrayList;

    .line 895
    .line 896
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 897
    .line 898
    .line 899
    const/4 v8, 0x0

    .line 900
    :goto_d
    if-ge v8, v0, :cond_1b

    .line 901
    .line 902
    invoke-virtual {v12, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 903
    .line 904
    .line 905
    move-result-object v13

    .line 906
    check-cast v13, Landroid/view/View;

    .line 907
    .line 908
    sget-object v14, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 909
    .line 910
    invoke-static {v13}, Lׅ/a72;->Х(Landroid/view/View;)Ljava/lang/String;

    .line 911
    .line 912
    .line 913
    move-result-object v14

    .line 914
    invoke-virtual {v5, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 915
    .line 916
    .line 917
    if-nez v14, :cond_18

    .line 918
    .line 919
    move/from16 v18, v0

    .line 920
    .line 921
    move-object/from16 v22, v5

    .line 922
    .line 923
    move/from16 v16, v8

    .line 924
    .line 925
    move-object/from16 v13, v27

    .line 926
    .line 927
    goto :goto_f

    .line 928
    :cond_18
    move-object/from16 v22, v5

    .line 929
    .line 930
    const/4 v5, 0x0

    .line 931
    invoke-static {v13, v5}, Lׅ/a72;->Н(Landroid/view/View;Ljava/lang/String;)V

    .line 932
    .line 933
    .line 934
    move-object/from16 v13, v27

    .line 935
    .line 936
    invoke-virtual {v13, v14}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 937
    .line 938
    .line 939
    move-result-object v16

    .line 940
    move-object/from16 v5, v16

    .line 941
    .line 942
    check-cast v5, Ljava/lang/String;

    .line 943
    .line 944
    move/from16 v16, v8

    .line 945
    .line 946
    const/4 v8, 0x0

    .line 947
    :goto_e
    move/from16 v18, v0

    .line 948
    .line 949
    if-ge v8, v0, :cond_1a

    .line 950
    .line 951
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 952
    .line 953
    .line 954
    move-result-object v0

    .line 955
    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 956
    .line 957
    .line 958
    move-result v0

    .line 959
    if-eqz v0, :cond_19

    .line 960
    .line 961
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 962
    .line 963
    .line 964
    move-result-object v0

    .line 965
    check-cast v0, Landroid/view/View;

    .line 966
    .line 967
    invoke-static {v0, v14}, Lׅ/a72;->Н(Landroid/view/View;Ljava/lang/String;)V

    .line 968
    .line 969
    .line 970
    goto :goto_f

    .line 971
    :cond_19
    add-int/lit8 v8, v8, 0x1

    .line 972
    .line 973
    move/from16 v0, v18

    .line 974
    .line 975
    goto :goto_e

    .line 976
    :cond_1a
    :goto_f
    add-int/lit8 v8, v16, 0x1

    .line 977
    .line 978
    move-object/from16 v27, v13

    .line 979
    .line 980
    move/from16 v0, v18

    .line 981
    .line 982
    move-object/from16 v5, v22

    .line 983
    .line 984
    goto :goto_d

    .line 985
    :cond_1b
    move/from16 v18, v0

    .line 986
    .line 987
    move-object/from16 v22, v5

    .line 988
    .line 989
    new-instance v17, Lׅ/j70;

    .line 990
    .line 991
    move-object/from16 v20, v4

    .line 992
    .line 993
    move-object/from16 v19, v7

    .line 994
    .line 995
    move-object/from16 v21, v12

    .line 996
    .line 997
    invoke-direct/range {v17 .. v22}, Lׅ/j70;-><init>(ILjava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 998
    .line 999
    .line 1000
    move-object/from16 v0, v17

    .line 1001
    .line 1002
    move-object/from16 v5, v19

    .line 1003
    .line 1004
    move-object/from16 v4, v21

    .line 1005
    .line 1006
    invoke-static {v1, v0}, Lׅ/az0;->В(Landroid/view/View;Ljava/lang/Runnable;)V

    .line 1007
    .line 1008
    .line 1009
    const/4 v12, 0x0

    .line 1010
    invoke-static {v12, v2}, Lׅ/d70;->В(ILjava/util/ArrayList;)V

    .line 1011
    .line 1012
    .line 1013
    invoke-virtual {v10, v3, v4, v5}, Lׅ/k70;->p(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 1014
    .line 1015
    .line 1016
    const/16 v23, 0x2

    .line 1017
    .line 1018
    invoke-static/range {v23 .. v23}, Landroidx/fragment/app/A;->l(I)Z

    .line 1019
    .line 1020
    .line 1021
    move-result v0

    .line 1022
    if-eqz v0, :cond_1c

    .line 1023
    .line 1024
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1025
    .line 1026
    const-string v1, "Completed executing operations from "

    .line 1027
    .line 1028
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1029
    .line 1030
    .line 1031
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1032
    .line 1033
    .line 1034
    const-string v1, " to "

    .line 1035
    .line 1036
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1037
    .line 1038
    .line 1039
    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1040
    .line 1041
    .line 1042
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v0

    .line 1046
    invoke-static {v6, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 1047
    .line 1048
    .line 1049
    :cond_1c
    return-void

    .line 1050
    :goto_10
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 1051
    .line 1052
    .line 1053
    move-result v0

    .line 1054
    const/4 v12, 0x0

    .line 1055
    :goto_11
    if-ge v12, v0, :cond_1f

    .line 1056
    .line 1057
    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1058
    .line 1059
    .line 1060
    move-result-object v2

    .line 1061
    add-int/lit8 v12, v12, 0x1

    .line 1062
    .line 1063
    check-cast v2, Lׅ/ss;

    .line 1064
    .line 1065
    iget-object v3, v2, Lׅ/ps;->В:Ljava/lang/Object;

    .line 1066
    .line 1067
    check-cast v3, Lׅ/gw1;

    .line 1068
    .line 1069
    const/16 v23, 0x2

    .line 1070
    .line 1071
    invoke-static/range {v23 .. v23}, Landroidx/fragment/app/A;->l(I)Z

    .line 1072
    .line 1073
    .line 1074
    move-result v4

    .line 1075
    if-eqz v4, :cond_1e

    .line 1076
    .line 1077
    iget-boolean v4, v11, Lׅ/rs;->P:Z

    .line 1078
    .line 1079
    if-eqz v4, :cond_1d

    .line 1080
    .line 1081
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1082
    .line 1083
    const-string v5, "SpecialEffectsController: TransitionSeekController was not created. Completing operation "

    .line 1084
    .line 1085
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1086
    .line 1087
    .line 1088
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1089
    .line 1090
    .line 1091
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1092
    .line 1093
    .line 1094
    move-result-object v3

    .line 1095
    invoke-static {v6, v3}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 1096
    .line 1097
    .line 1098
    goto :goto_12

    .line 1099
    :cond_1d
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1100
    .line 1101
    const-string v5, "SpecialEffectsController: Container "

    .line 1102
    .line 1103
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1104
    .line 1105
    .line 1106
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1107
    .line 1108
    .line 1109
    const-string v5, " has not been laid out. Completing operation "

    .line 1110
    .line 1111
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1112
    .line 1113
    .line 1114
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1115
    .line 1116
    .line 1117
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1118
    .line 1119
    .line 1120
    move-result-object v3

    .line 1121
    invoke-static {v6, v3}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 1122
    .line 1123
    .line 1124
    :cond_1e
    :goto_12
    iget-object v2, v2, Lׅ/ps;->В:Ljava/lang/Object;

    .line 1125
    .line 1126
    check-cast v2, Lׅ/gw1;

    .line 1127
    .line 1128
    invoke-virtual {v2, v11}, Lׅ/gw1;->А(Lׅ/fw1;)V

    .line 1129
    .line 1130
    .line 1131
    goto :goto_11

    .line 1132
    :cond_1f
    const/4 v12, 0x0

    .line 1133
    iput-boolean v12, v11, Lׅ/rs;->P:Z

    .line 1134
    .line 1135
    return-void
.end method

.method public final В()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/rs;->Х:Lׅ/k70;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/k70;->y()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    return v0
.end method

.method public final х(Landroid/view/ViewGroup;)V
    .locals 7

    .line 1
    const-string v0, "container"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->isLaidOut()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const-string v1, "FragmentManager"

    .line 11
    .line 12
    if-nez v0, :cond_2

    .line 13
    .line 14
    iget-object v0, p0, Lׅ/rs;->А:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x0

    .line 21
    :cond_0
    :goto_0
    if-ge v3, v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    add-int/lit8 v3, v3, 0x1

    .line 28
    .line 29
    check-cast v4, Lׅ/ss;

    .line 30
    .line 31
    iget-object v4, v4, Lׅ/ps;->В:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v4, Lׅ/gw1;

    .line 34
    .line 35
    const/4 v5, 0x2

    .line 36
    invoke-static {v5}, Landroidx/fragment/app/A;->l(I)Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_0

    .line 41
    .line 42
    new-instance v5, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    const-string v6, "SpecialEffectsController: Container "

    .line 45
    .line 46
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v6, " has not been laid out. Skipping onStart for operation "

    .line 53
    .line 54
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-static {v1, v4}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    return-void

    .line 69
    :cond_2
    iget-object p1, p0, Lׅ/rs;->А:Ljava/util/ArrayList;

    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_3

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    const/4 v2, 0x0

    .line 83
    const/4 v3, 0x0

    .line 84
    :cond_4
    if-ge v3, v0, :cond_5

    .line 85
    .line 86
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    add-int/lit8 v3, v3, 0x1

    .line 91
    .line 92
    check-cast v4, Lׅ/ss;

    .line 93
    .line 94
    iget-object v4, v4, Lׅ/ps;->В:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v4, Lׅ/gw1;

    .line 97
    .line 98
    iget-object v4, v4, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 99
    .line 100
    iget-boolean v4, v4, Landroidx/fragment/app/B;->G0:Z

    .line 101
    .line 102
    if-nez v4, :cond_4

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_5
    :goto_1
    const/4 v2, 0x1

    .line 106
    :goto_2
    if-eqz v2, :cond_6

    .line 107
    .line 108
    iget-object p1, p0, Lׅ/rs;->X:Ljava/lang/Object;

    .line 109
    .line 110
    if-eqz p1, :cond_6

    .line 111
    .line 112
    invoke-virtual {p0}, Lׅ/rs;->В()Z

    .line 113
    .line 114
    .line 115
    new-instance v0, Ljava/lang/StringBuilder;

    .line 116
    .line 117
    const-string v2, "Ignoring shared elements transition "

    .line 118
    .line 119
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    const-string p1, " between "

    .line 126
    .line 127
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    iget-object p1, p0, Lׅ/rs;->A:Lׅ/gw1;

    .line 131
    .line 132
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    const-string p1, " and "

    .line 136
    .line 137
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    iget-object p1, p0, Lׅ/rs;->х:Lׅ/gw1;

    .line 141
    .line 142
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    const-string p1, " as neither fragment has set a Transition. In order to run a SharedElementTransition, you must also set either an enter or exit transition on a fragment involved in the transaction. The sharedElementTransition will run after the back gesture has been committed."

    .line 146
    .line 147
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    invoke-static {v1, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 155
    .line 156
    .line 157
    :cond_6
    invoke-virtual {p0}, Lׅ/rs;->В()Z

    .line 158
    .line 159
    .line 160
    return-void
.end method
