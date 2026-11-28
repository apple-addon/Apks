.class public final Lw0/Y2;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lw0/Y2;

.field public static final b:F

.field public static final c:F

.field public static final d:F

.field public static final e:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lw0/Y2;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lw0/Y2;->a:Lw0/Y2;

    .line 7
    .line 8
    const/16 v0, 0x38

    .line 9
    .line 10
    int-to-float v0, v0

    .line 11
    sput v0, Lw0/Y2;->b:F

    .line 12
    .line 13
    const/16 v0, 0x118

    .line 14
    .line 15
    int-to-float v0, v0

    .line 16
    sput v0, Lw0/Y2;->c:F

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    int-to-float v0, v0

    .line 20
    sput v0, Lw0/Y2;->d:F

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    int-to-float v0, v0

    .line 24
    sput v0, Lw0/Y2;->e:F

    .line 25
    .line 26
    return-void
.end method

.method public static c(JJJJJJJJLz0/n;I)Lw0/u5;
    .locals 87

    .line 1
    move-object/from16 v0, p16

    .line 2
    .line 3
    sget-wide v6, LV0/y;->i:J

    .line 4
    .line 5
    const/high16 v1, 0x8000000

    .line 6
    .line 7
    and-int v1, p17, v1

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    move-wide/from16 v55, v6

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-wide/from16 v55, p12

    .line 15
    .line 16
    :goto_0
    const/high16 v1, 0x10000000

    .line 17
    .line 18
    and-int v1, p17, v1

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    move-wide/from16 v57, v6

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move-wide/from16 v57, p14

    .line 26
    .line 27
    :goto_1
    sget-object v1, Lw0/q0;->a:Lz0/E1;

    .line 28
    .line 29
    invoke-interface {v0, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Lw0/o0;

    .line 34
    .line 35
    invoke-static {v1, v0}, Lw0/Y2;->d(Lw0/o0;Lz0/n;)Lw0/u5;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const/16 v22, 0x0

    .line 40
    .line 41
    move-wide v8, v6

    .line 42
    move-wide v14, v6

    .line 43
    move-wide/from16 v16, v6

    .line 44
    .line 45
    move-wide/from16 v18, v6

    .line 46
    .line 47
    move-wide/from16 v20, v6

    .line 48
    .line 49
    move-wide/from16 v27, v6

    .line 50
    .line 51
    move-wide/from16 v29, v6

    .line 52
    .line 53
    move-wide/from16 v31, v6

    .line 54
    .line 55
    move-wide/from16 v33, v6

    .line 56
    .line 57
    move-wide/from16 v35, v6

    .line 58
    .line 59
    move-wide/from16 v37, v6

    .line 60
    .line 61
    move-wide/from16 v39, v6

    .line 62
    .line 63
    move-wide/from16 v41, v6

    .line 64
    .line 65
    move-wide/from16 v43, v6

    .line 66
    .line 67
    move-wide/from16 v45, v6

    .line 68
    .line 69
    move-wide/from16 v47, v6

    .line 70
    .line 71
    move-wide/from16 v49, v6

    .line 72
    .line 73
    move-wide/from16 v51, v6

    .line 74
    .line 75
    move-wide/from16 v53, v6

    .line 76
    .line 77
    move-wide/from16 v59, v6

    .line 78
    .line 79
    move-wide/from16 v61, v6

    .line 80
    .line 81
    move-wide/from16 v63, v6

    .line 82
    .line 83
    move-wide/from16 v65, v6

    .line 84
    .line 85
    move-wide/from16 v67, v6

    .line 86
    .line 87
    move-wide/from16 v69, v6

    .line 88
    .line 89
    move-wide/from16 v71, v6

    .line 90
    .line 91
    move-wide/from16 v73, v6

    .line 92
    .line 93
    move-wide/from16 v75, v6

    .line 94
    .line 95
    move-wide/from16 v77, v6

    .line 96
    .line 97
    move-wide/from16 v79, v6

    .line 98
    .line 99
    move-wide/from16 v81, v6

    .line 100
    .line 101
    move-wide/from16 v83, v6

    .line 102
    .line 103
    move-wide/from16 v85, v6

    .line 104
    .line 105
    move-wide/from16 v2, p0

    .line 106
    .line 107
    move-wide/from16 v4, p2

    .line 108
    .line 109
    move-wide/from16 v10, p4

    .line 110
    .line 111
    move-wide/from16 v12, p6

    .line 112
    .line 113
    move-wide/from16 v23, p8

    .line 114
    .line 115
    move-wide/from16 v25, p10

    .line 116
    .line 117
    invoke-virtual/range {v1 .. v86}, Lw0/u5;->a(JJJJJJJJJJLp0/A0;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)Lw0/u5;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    return-object v0
.end method

.method public static d(Lw0/o0;Lz0/n;)Lw0/u5;
    .locals 89

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lw0/o0;->k0:Lw0/u5;

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    const v2, 0x1745d472

    .line 10
    .line 11
    .line 12
    invoke-interface {v1, v2}, Lz0/n;->P(I)V

    .line 13
    .line 14
    .line 15
    invoke-interface {v1}, Lz0/n;->J()V

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    const v3, 0x1745d473

    .line 21
    .line 22
    .line 23
    invoke-interface {v1, v3}, Lz0/n;->P(I)V

    .line 24
    .line 25
    .line 26
    sget-object v3, Lp0/B0;->a:Lz0/T;

    .line 27
    .line 28
    invoke-interface {v1, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Lp0/A0;

    .line 33
    .line 34
    iget-object v4, v2, Lw0/u5;->k:Lp0/A0;

    .line 35
    .line 36
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const-wide/16 v4, 0x0

    .line 44
    .line 45
    const/16 v6, -0x401

    .line 46
    .line 47
    invoke-static {v2, v4, v5, v3, v6}, Lw0/u5;->b(Lw0/u5;JLp0/A0;I)Lw0/u5;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    iput-object v2, v0, Lw0/o0;->k0:Lw0/u5;

    .line 52
    .line 53
    :goto_0
    invoke-interface {v1}, Lz0/n;->J()V

    .line 54
    .line 55
    .line 56
    :goto_1
    if-nez v2, :cond_2

    .line 57
    .line 58
    const v2, -0x6a979da7

    .line 59
    .line 60
    .line 61
    invoke-interface {v1, v2}, Lz0/n;->P(I)V

    .line 62
    .line 63
    .line 64
    new-instance v3, Lw0/u5;

    .line 65
    .line 66
    sget-object v2, Ly0/D;->p:Ly0/m;

    .line 67
    .line 68
    invoke-static {v0, v2}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 69
    .line 70
    .line 71
    move-result-wide v4

    .line 72
    sget-object v2, Ly0/D;->v:Ly0/m;

    .line 73
    .line 74
    invoke-static {v0, v2}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 75
    .line 76
    .line 77
    move-result-wide v6

    .line 78
    sget-object v2, Ly0/D;->c:Ly0/m;

    .line 79
    .line 80
    invoke-static {v0, v2}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 81
    .line 82
    .line 83
    move-result-wide v8

    .line 84
    const v10, 0x3ec28f5c    # 0.38f

    .line 85
    .line 86
    .line 87
    invoke-static {v8, v9, v10}, LV0/y;->b(JF)J

    .line 88
    .line 89
    .line 90
    move-result-wide v8

    .line 91
    sget-object v11, Ly0/D;->j:Ly0/m;

    .line 92
    .line 93
    invoke-static {v0, v11}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 94
    .line 95
    .line 96
    move-result-wide v11

    .line 97
    move-wide v14, v11

    .line 98
    sget-wide v12, LV0/y;->h:J

    .line 99
    .line 100
    sget-object v11, Ly0/D;->a:Ly0/m;

    .line 101
    .line 102
    invoke-static {v0, v11}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 103
    .line 104
    .line 105
    move-result-wide v20

    .line 106
    sget-object v11, Ly0/D;->i:Ly0/m;

    .line 107
    .line 108
    invoke-static {v0, v11}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 109
    .line 110
    .line 111
    move-result-wide v22

    .line 112
    sget-object v11, Lp0/B0;->a:Lz0/T;

    .line 113
    .line 114
    invoke-interface {v1, v11}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v11

    .line 118
    move-object/from16 v24, v11

    .line 119
    .line 120
    check-cast v24, Lp0/A0;

    .line 121
    .line 122
    sget-object v11, Ly0/D;->s:Ly0/m;

    .line 123
    .line 124
    invoke-static {v0, v11}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 125
    .line 126
    .line 127
    move-result-wide v25

    .line 128
    sget-object v11, Ly0/D;->B:Ly0/m;

    .line 129
    .line 130
    invoke-static {v0, v11}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 131
    .line 132
    .line 133
    move-result-wide v27

    .line 134
    sget-object v11, Ly0/D;->f:Ly0/m;

    .line 135
    .line 136
    invoke-static {v0, v11}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 137
    .line 138
    .line 139
    move-result-wide v10

    .line 140
    move-object/from16 v17, v3

    .line 141
    .line 142
    const v3, 0x3df5c28f    # 0.12f

    .line 143
    .line 144
    .line 145
    invoke-static {v10, v11, v3}, LV0/y;->b(JF)J

    .line 146
    .line 147
    .line 148
    move-result-wide v29

    .line 149
    sget-object v3, Ly0/D;->m:Ly0/m;

    .line 150
    .line 151
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 152
    .line 153
    .line 154
    move-result-wide v31

    .line 155
    sget-object v3, Ly0/D;->r:Ly0/m;

    .line 156
    .line 157
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 158
    .line 159
    .line 160
    move-result-wide v33

    .line 161
    sget-object v3, Ly0/D;->A:Ly0/m;

    .line 162
    .line 163
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 164
    .line 165
    .line 166
    move-result-wide v35

    .line 167
    sget-object v3, Ly0/D;->e:Ly0/m;

    .line 168
    .line 169
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 170
    .line 171
    .line 172
    move-result-wide v10

    .line 173
    const v3, 0x3ec28f5c    # 0.38f

    .line 174
    .line 175
    .line 176
    invoke-static {v10, v11, v3}, LV0/y;->b(JF)J

    .line 177
    .line 178
    .line 179
    move-result-wide v37

    .line 180
    sget-object v3, Ly0/D;->l:Ly0/m;

    .line 181
    .line 182
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 183
    .line 184
    .line 185
    move-result-wide v39

    .line 186
    sget-object v3, Ly0/D;->u:Ly0/m;

    .line 187
    .line 188
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 189
    .line 190
    .line 191
    move-result-wide v41

    .line 192
    sget-object v3, Ly0/D;->D:Ly0/m;

    .line 193
    .line 194
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 195
    .line 196
    .line 197
    move-result-wide v43

    .line 198
    sget-object v3, Ly0/D;->h:Ly0/m;

    .line 199
    .line 200
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 201
    .line 202
    .line 203
    move-result-wide v10

    .line 204
    const v3, 0x3ec28f5c    # 0.38f

    .line 205
    .line 206
    .line 207
    invoke-static {v10, v11, v3}, LV0/y;->b(JF)J

    .line 208
    .line 209
    .line 210
    move-result-wide v45

    .line 211
    sget-object v3, Ly0/D;->o:Ly0/m;

    .line 212
    .line 213
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 214
    .line 215
    .line 216
    move-result-wide v47

    .line 217
    sget-object v3, Ly0/D;->q:Ly0/m;

    .line 218
    .line 219
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 220
    .line 221
    .line 222
    move-result-wide v49

    .line 223
    sget-object v3, Ly0/D;->z:Ly0/m;

    .line 224
    .line 225
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 226
    .line 227
    .line 228
    move-result-wide v51

    .line 229
    sget-object v3, Ly0/D;->d:Ly0/m;

    .line 230
    .line 231
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 232
    .line 233
    .line 234
    move-result-wide v10

    .line 235
    const v3, 0x3ec28f5c    # 0.38f

    .line 236
    .line 237
    .line 238
    invoke-static {v10, v11, v3}, LV0/y;->b(JF)J

    .line 239
    .line 240
    .line 241
    move-result-wide v53

    .line 242
    sget-object v3, Ly0/D;->k:Ly0/m;

    .line 243
    .line 244
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 245
    .line 246
    .line 247
    move-result-wide v55

    .line 248
    sget-object v3, Ly0/D;->w:Ly0/m;

    .line 249
    .line 250
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 251
    .line 252
    .line 253
    move-result-wide v57

    .line 254
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 255
    .line 256
    .line 257
    move-result-wide v59

    .line 258
    invoke-static {v0, v2}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 259
    .line 260
    .line 261
    move-result-wide v10

    .line 262
    const v2, 0x3ec28f5c    # 0.38f

    .line 263
    .line 264
    .line 265
    invoke-static {v10, v11, v2}, LV0/y;->b(JF)J

    .line 266
    .line 267
    .line 268
    move-result-wide v61

    .line 269
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 270
    .line 271
    .line 272
    move-result-wide v63

    .line 273
    sget-object v2, Ly0/D;->t:Ly0/m;

    .line 274
    .line 275
    invoke-static {v0, v2}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 276
    .line 277
    .line 278
    move-result-wide v65

    .line 279
    sget-object v2, Ly0/D;->C:Ly0/m;

    .line 280
    .line 281
    invoke-static {v0, v2}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 282
    .line 283
    .line 284
    move-result-wide v67

    .line 285
    sget-object v2, Ly0/D;->g:Ly0/m;

    .line 286
    .line 287
    invoke-static {v0, v2}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 288
    .line 289
    .line 290
    move-result-wide v2

    .line 291
    const v10, 0x3ec28f5c    # 0.38f

    .line 292
    .line 293
    .line 294
    invoke-static {v2, v3, v10}, LV0/y;->b(JF)J

    .line 295
    .line 296
    .line 297
    move-result-wide v69

    .line 298
    sget-object v2, Ly0/D;->n:Ly0/m;

    .line 299
    .line 300
    invoke-static {v0, v2}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 301
    .line 302
    .line 303
    move-result-wide v71

    .line 304
    sget-object v2, Ly0/D;->x:Ly0/m;

    .line 305
    .line 306
    invoke-static {v0, v2}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 307
    .line 308
    .line 309
    move-result-wide v73

    .line 310
    invoke-static {v0, v2}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 311
    .line 312
    .line 313
    move-result-wide v75

    .line 314
    invoke-static {v0, v2}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 315
    .line 316
    .line 317
    move-result-wide v10

    .line 318
    const v3, 0x3ec28f5c    # 0.38f

    .line 319
    .line 320
    .line 321
    invoke-static {v10, v11, v3}, LV0/y;->b(JF)J

    .line 322
    .line 323
    .line 324
    move-result-wide v77

    .line 325
    invoke-static {v0, v2}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 326
    .line 327
    .line 328
    move-result-wide v79

    .line 329
    sget-object v2, Ly0/D;->y:Ly0/m;

    .line 330
    .line 331
    invoke-static {v0, v2}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 332
    .line 333
    .line 334
    move-result-wide v81

    .line 335
    invoke-static {v0, v2}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 336
    .line 337
    .line 338
    move-result-wide v83

    .line 339
    invoke-static {v0, v2}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 340
    .line 341
    .line 342
    move-result-wide v10

    .line 343
    invoke-static {v10, v11, v3}, LV0/y;->b(JF)J

    .line 344
    .line 345
    .line 346
    move-result-wide v85

    .line 347
    invoke-static {v0, v2}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 348
    .line 349
    .line 350
    move-result-wide v87

    .line 351
    move-wide v10, v14

    .line 352
    move-wide v14, v12

    .line 353
    move-object/from16 v3, v17

    .line 354
    .line 355
    move-wide/from16 v16, v12

    .line 356
    .line 357
    move-wide/from16 v18, v12

    .line 358
    .line 359
    invoke-direct/range {v3 .. v88}, Lw0/u5;-><init>(JJJJJJJJJJLp0/A0;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)V

    .line 360
    .line 361
    .line 362
    iput-object v3, v0, Lw0/o0;->k0:Lw0/u5;

    .line 363
    .line 364
    invoke-interface {v1}, Lz0/n;->J()V

    .line 365
    .line 366
    .line 367
    return-object v3

    .line 368
    :cond_2
    const v0, -0x6a9a946d

    .line 369
    .line 370
    .line 371
    invoke-interface {v1, v0}, Lz0/n;->P(I)V

    .line 372
    .line 373
    .line 374
    invoke-interface {v1}, Lz0/n;->J()V

    .line 375
    .line 376
    .line 377
    return-object v2
.end method


# virtual methods
.method public final a(ZZLQ/k;LO0/i$a;Lw0/u5;LV0/f0;FFLz0/n;II)V
    .locals 24

    .line 1
    move/from16 v2, p1

    .line 2
    .line 3
    move/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move-object/from16 v6, p5

    .line 8
    .line 9
    move-object/from16 v7, p6

    .line 10
    .line 11
    move/from16 v10, p10

    .line 12
    .line 13
    move/from16 v11, p11

    .line 14
    .line 15
    const/16 v5, 0x80

    .line 16
    .line 17
    const v8, 0x3db82288

    .line 18
    .line 19
    .line 20
    move-object/from16 v9, p9

    .line 21
    .line 22
    invoke-interface {v9, v8}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v15

    .line 26
    invoke-virtual {v15, v2}, Lz0/q;->c(Z)Z

    .line 27
    .line 28
    .line 29
    move-result v8

    .line 30
    if-eqz v8, :cond_0

    .line 31
    .line 32
    const/4 v8, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v8, 0x2

    .line 35
    :goto_0
    or-int/2addr v8, v10

    .line 36
    invoke-virtual {v15, v3}, Lz0/q;->c(Z)Z

    .line 37
    .line 38
    .line 39
    move-result v9

    .line 40
    if-eqz v9, :cond_1

    .line 41
    .line 42
    const/16 v9, 0x20

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    const/16 v9, 0x10

    .line 46
    .line 47
    :goto_1
    or-int/2addr v8, v9

    .line 48
    invoke-virtual {v15, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v9

    .line 52
    if-eqz v9, :cond_2

    .line 53
    .line 54
    const/16 v9, 0x100

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    move v9, v5

    .line 58
    :goto_2
    or-int/2addr v8, v9

    .line 59
    and-int/lit8 v9, v11, 0x8

    .line 60
    .line 61
    if-eqz v9, :cond_4

    .line 62
    .line 63
    or-int/lit16 v8, v8, 0xc00

    .line 64
    .line 65
    :cond_3
    move-object/from16 v12, p4

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_4
    and-int/lit16 v12, v10, 0xc00

    .line 69
    .line 70
    if-nez v12, :cond_3

    .line 71
    .line 72
    move-object/from16 v12, p4

    .line 73
    .line 74
    invoke-virtual {v15, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v13

    .line 78
    if-eqz v13, :cond_5

    .line 79
    .line 80
    const/16 v13, 0x800

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_5
    const/16 v13, 0x400

    .line 84
    .line 85
    :goto_3
    or-int/2addr v8, v13

    .line 86
    :goto_4
    invoke-virtual {v15, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v13

    .line 90
    if-eqz v13, :cond_6

    .line 91
    .line 92
    const/16 v13, 0x4000

    .line 93
    .line 94
    goto :goto_5

    .line 95
    :cond_6
    const/16 v13, 0x2000

    .line 96
    .line 97
    :goto_5
    or-int/2addr v8, v13

    .line 98
    invoke-virtual {v15, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v13

    .line 102
    if-eqz v13, :cond_7

    .line 103
    .line 104
    const/high16 v13, 0x20000

    .line 105
    .line 106
    goto :goto_6

    .line 107
    :cond_7
    const/high16 v13, 0x10000

    .line 108
    .line 109
    :goto_6
    or-int/2addr v8, v13

    .line 110
    const/high16 v13, 0x180000

    .line 111
    .line 112
    and-int/2addr v13, v10

    .line 113
    if-nez v13, :cond_a

    .line 114
    .line 115
    and-int/lit8 v13, v11, 0x40

    .line 116
    .line 117
    if-nez v13, :cond_8

    .line 118
    .line 119
    move/from16 v13, p7

    .line 120
    .line 121
    invoke-virtual {v15, v13}, Lz0/q;->d(F)Z

    .line 122
    .line 123
    .line 124
    move-result v14

    .line 125
    if-eqz v14, :cond_9

    .line 126
    .line 127
    const/high16 v14, 0x100000

    .line 128
    .line 129
    goto :goto_7

    .line 130
    :cond_8
    move/from16 v13, p7

    .line 131
    .line 132
    :cond_9
    const/high16 v14, 0x80000

    .line 133
    .line 134
    :goto_7
    or-int/2addr v8, v14

    .line 135
    goto :goto_8

    .line 136
    :cond_a
    move/from16 v13, p7

    .line 137
    .line 138
    :goto_8
    const/high16 v14, 0xc00000

    .line 139
    .line 140
    and-int/2addr v14, v10

    .line 141
    if-nez v14, :cond_d

    .line 142
    .line 143
    and-int/lit16 v14, v11, 0x80

    .line 144
    .line 145
    if-nez v14, :cond_b

    .line 146
    .line 147
    move/from16 v14, p8

    .line 148
    .line 149
    invoke-virtual {v15, v14}, Lz0/q;->d(F)Z

    .line 150
    .line 151
    .line 152
    move-result v16

    .line 153
    if-eqz v16, :cond_c

    .line 154
    .line 155
    const/high16 v16, 0x800000

    .line 156
    .line 157
    goto :goto_9

    .line 158
    :cond_b
    move/from16 v14, p8

    .line 159
    .line 160
    :cond_c
    const/high16 v16, 0x400000

    .line 161
    .line 162
    :goto_9
    or-int v8, v8, v16

    .line 163
    .line 164
    goto :goto_a

    .line 165
    :cond_d
    move/from16 v14, p8

    .line 166
    .line 167
    :goto_a
    const v16, 0x2492493

    .line 168
    .line 169
    .line 170
    const/16 v17, 0x1

    .line 171
    .line 172
    and-int v1, v8, v16

    .line 173
    .line 174
    const v0, 0x2492492

    .line 175
    .line 176
    .line 177
    if-eq v1, v0, :cond_e

    .line 178
    .line 179
    move/from16 v0, v17

    .line 180
    .line 181
    goto :goto_b

    .line 182
    :cond_e
    const/4 v0, 0x0

    .line 183
    :goto_b
    and-int/lit8 v1, v8, 0x1

    .line 184
    .line 185
    invoke-virtual {v15, v1, v0}, Lz0/q;->s(IZ)Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-eqz v0, :cond_1b

    .line 190
    .line 191
    invoke-virtual {v15}, Lz0/q;->z0()V

    .line 192
    .line 193
    .line 194
    and-int/lit8 v0, v10, 0x1

    .line 195
    .line 196
    const v1, -0x1c00001

    .line 197
    .line 198
    .line 199
    const v16, -0x380001

    .line 200
    .line 201
    .line 202
    if-eqz v0, :cond_12

    .line 203
    .line 204
    invoke-virtual {v15}, Lz0/q;->g0()Z

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    if-eqz v0, :cond_f

    .line 209
    .line 210
    goto :goto_d

    .line 211
    :cond_f
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 212
    .line 213
    .line 214
    and-int/lit8 v0, v11, 0x40

    .line 215
    .line 216
    if-eqz v0, :cond_10

    .line 217
    .line 218
    and-int v8, v8, v16

    .line 219
    .line 220
    :cond_10
    and-int/lit16 v0, v11, 0x80

    .line 221
    .line 222
    if-eqz v0, :cond_11

    .line 223
    .line 224
    and-int/2addr v8, v1

    .line 225
    :cond_11
    move/from16 v5, p8

    .line 226
    .line 227
    :goto_c
    move-object v0, v12

    .line 228
    move v1, v13

    .line 229
    goto :goto_e

    .line 230
    :cond_12
    :goto_d
    if-eqz v9, :cond_13

    .line 231
    .line 232
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 233
    .line 234
    move-object v12, v0

    .line 235
    :cond_13
    and-int/lit8 v0, v11, 0x40

    .line 236
    .line 237
    if-eqz v0, :cond_14

    .line 238
    .line 239
    and-int v8, v8, v16

    .line 240
    .line 241
    sget v0, Lw0/Y2;->e:F

    .line 242
    .line 243
    move v13, v0

    .line 244
    :cond_14
    and-int/lit16 v0, v11, 0x80

    .line 245
    .line 246
    if-eqz v0, :cond_11

    .line 247
    .line 248
    and-int/2addr v8, v1

    .line 249
    sget v0, Lw0/Y2;->d:F

    .line 250
    .line 251
    move v5, v0

    .line 252
    goto :goto_c

    .line 253
    :goto_e
    invoke-virtual {v15}, Lz0/q;->Z()V

    .line 254
    .line 255
    .line 256
    shr-int/lit8 v8, v8, 0x6

    .line 257
    .line 258
    and-int/lit8 v8, v8, 0xe

    .line 259
    .line 260
    invoke-static {v4, v15, v8}, LG4/L;->c(LQ/k;Lz0/n;I)Lz0/t0;

    .line 261
    .line 262
    .line 263
    move-result-object v8

    .line 264
    invoke-interface {v8}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v8

    .line 268
    check-cast v8, Ljava/lang/Boolean;

    .line 269
    .line 270
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 271
    .line 272
    .line 273
    move-result v8

    .line 274
    sget v9, Lx0/G0;->a:F

    .line 275
    .line 276
    invoke-virtual {v6, v2, v3, v8}, Lw0/u5;->c(ZZZ)J

    .line 277
    .line 278
    .line 279
    move-result-wide v12

    .line 280
    sget-object v9, Ly0/A;->FastEffects:Ly0/A;

    .line 281
    .line 282
    invoke-static {v9, v15}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    .line 283
    .line 284
    .line 285
    move-result-object v14

    .line 286
    if-eqz v2, :cond_15

    .line 287
    .line 288
    move-object/from16 p4, v0

    .line 289
    .line 290
    const v0, -0x63cef6df

    .line 291
    .line 292
    .line 293
    invoke-virtual {v15, v0}, Lz0/q;->P(I)V

    .line 294
    .line 295
    .line 296
    invoke-static {v12, v13, v14, v15}, LH/W0;->a(JLI/E;Lz0/n;)Lz0/D1;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    const/4 v14, 0x0

    .line 301
    invoke-virtual {v15, v14}, Lz0/q;->Y(Z)V

    .line 302
    .line 303
    .line 304
    goto :goto_f

    .line 305
    :cond_15
    move-object/from16 p4, v0

    .line 306
    .line 307
    const/4 v14, 0x0

    .line 308
    const v0, -0x63cdbb6c

    .line 309
    .line 310
    .line 311
    invoke-virtual {v15, v0}, Lz0/q;->P(I)V

    .line 312
    .line 313
    .line 314
    new-instance v0, LV0/y;

    .line 315
    .line 316
    invoke-direct {v0, v12, v13}, LV0/y;-><init>(J)V

    .line 317
    .line 318
    .line 319
    invoke-static {v0, v15}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    invoke-virtual {v15, v14}, Lz0/q;->Y(Z)V

    .line 324
    .line 325
    .line 326
    :goto_f
    sget-object v12, Ly0/A;->FastSpatial:Ly0/A;

    .line 327
    .line 328
    invoke-static {v12, v15}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    .line 329
    .line 330
    .line 331
    move-result-object v13

    .line 332
    if-eqz v2, :cond_17

    .line 333
    .line 334
    const v12, -0x63caf6c8

    .line 335
    .line 336
    .line 337
    invoke-virtual {v15, v12}, Lz0/q;->P(I)V

    .line 338
    .line 339
    .line 340
    if-eqz v8, :cond_16

    .line 341
    .line 342
    move v12, v1

    .line 343
    goto :goto_10

    .line 344
    :cond_16
    move v12, v5

    .line 345
    :goto_10
    const/16 v16, 0x0

    .line 346
    .line 347
    const/16 v17, 0xc

    .line 348
    .line 349
    move/from16 v18, v14

    .line 350
    .line 351
    const/4 v14, 0x0

    .line 352
    move-object/from16 p7, v0

    .line 353
    .line 354
    move/from16 v0, v18

    .line 355
    .line 356
    invoke-static/range {v12 .. v17}, LI/g;->a(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 357
    .line 358
    .line 359
    move-result-object v12

    .line 360
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 361
    .line 362
    .line 363
    goto :goto_11

    .line 364
    :cond_17
    move-object/from16 p7, v0

    .line 365
    .line 366
    move v0, v14

    .line 367
    const v12, -0x63c82f99

    .line 368
    .line 369
    .line 370
    invoke-virtual {v15, v12}, Lz0/q;->P(I)V

    .line 371
    .line 372
    .line 373
    new-instance v12, LO1/f;

    .line 374
    .line 375
    invoke-direct {v12, v5}, LO1/f;-><init>(F)V

    .line 376
    .line 377
    .line 378
    invoke-static {v12, v15}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 379
    .line 380
    .line 381
    move-result-object v12

    .line 382
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 383
    .line 384
    .line 385
    :goto_11
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    move-result-object v12

    .line 389
    check-cast v12, LO1/f;

    .line 390
    .line 391
    iget v12, v12, LO1/f;->a:F

    .line 392
    .line 393
    invoke-interface/range {p7 .. p7}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v13

    .line 397
    check-cast v13, LV0/y;

    .line 398
    .line 399
    iget-wide v13, v13, LV0/y;->a:J

    .line 400
    .line 401
    invoke-static {v13, v14, v12}, LBd/c;->b(JF)LK/M;

    .line 402
    .line 403
    .line 404
    move-result-object v12

    .line 405
    invoke-static {v12, v15}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 406
    .line 407
    .line 408
    move-result-object v12

    .line 409
    if-nez v2, :cond_18

    .line 410
    .line 411
    iget-wide v13, v6, Lw0/u5;->g:J

    .line 412
    .line 413
    goto :goto_12

    .line 414
    :cond_18
    if-eqz v3, :cond_19

    .line 415
    .line 416
    iget-wide v13, v6, Lw0/u5;->h:J

    .line 417
    .line 418
    goto :goto_12

    .line 419
    :cond_19
    if-eqz v8, :cond_1a

    .line 420
    .line 421
    iget-wide v13, v6, Lw0/u5;->e:J

    .line 422
    .line 423
    goto :goto_12

    .line 424
    :cond_1a
    iget-wide v13, v6, Lw0/u5;->f:J

    .line 425
    .line 426
    :goto_12
    invoke-static {v9, v15}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    .line 427
    .line 428
    .line 429
    move-result-object v8

    .line 430
    invoke-static {v13, v14, v8, v15}, LH/W0;->a(JLI/E;Lz0/n;)Lz0/D1;

    .line 431
    .line 432
    .line 433
    move-result-object v19

    .line 434
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 435
    .line 436
    .line 437
    move-result-object v8

    .line 438
    check-cast v8, LK/M;

    .line 439
    .line 440
    iget v9, v8, LK/M;->a:F

    .line 441
    .line 442
    iget-object v8, v8, LK/M;->b:LV0/i0;

    .line 443
    .line 444
    new-instance v12, LK/L;

    .line 445
    .line 446
    invoke-direct {v12, v9, v8, v7}, LK/L;-><init>(FLV0/i0;LV0/f0;)V

    .line 447
    .line 448
    .line 449
    invoke-virtual/range {p4 .. p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 450
    .line 451
    .line 452
    new-instance v18, Lw0/X2;

    .line 453
    .line 454
    const-class v20, Lz0/D1;

    .line 455
    .line 456
    const-string v21, "value"

    .line 457
    .line 458
    const-string v22, "getValue()Ljava/lang/Object;"

    .line 459
    .line 460
    const/16 v23, 0x0

    .line 461
    .line 462
    invoke-direct/range {v18 .. v23}, Lkotlin/jvm/internal/A;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 463
    .line 464
    .line 465
    move-object/from16 v8, v18

    .line 466
    .line 467
    new-instance v9, Lw0/B5$a;

    .line 468
    .line 469
    invoke-direct {v9, v8}, Lw0/B5$a;-><init>(Lkotlin/jvm/internal/v;)V

    .line 470
    .line 471
    .line 472
    new-instance v8, La9/c;

    .line 473
    .line 474
    const/4 v13, 0x2

    .line 475
    invoke-direct {v8, v7, v13, v9}, La9/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 476
    .line 477
    .line 478
    invoke-static {v12, v8}, LS0/l;->b(LO0/i;Loi/l;)LO0/i;

    .line 479
    .line 480
    .line 481
    move-result-object v8

    .line 482
    invoke-static {v8, v15, v0}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 483
    .line 484
    .line 485
    move v8, v1

    .line 486
    move v9, v5

    .line 487
    move-object/from16 v5, p4

    .line 488
    .line 489
    goto :goto_13

    .line 490
    :cond_1b
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 491
    .line 492
    .line 493
    move/from16 v9, p8

    .line 494
    .line 495
    move-object v5, v12

    .line 496
    move v8, v13

    .line 497
    :goto_13
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 498
    .line 499
    .line 500
    move-result-object v12

    .line 501
    if-eqz v12, :cond_1c

    .line 502
    .line 503
    new-instance v0, Lw0/V2;

    .line 504
    .line 505
    move-object/from16 v1, p0

    .line 506
    .line 507
    invoke-direct/range {v0 .. v11}, Lw0/V2;-><init>(Lw0/Y2;ZZLQ/k;LO0/i$a;Lw0/u5;LV0/f0;FFII)V

    .line 508
    .line 509
    .line 510
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 511
    .line 512
    :cond_1c
    return-void
.end method

.method public final b(Ljava/lang/String;Loi/p;ZZLE1/Z;LQ/k;ZLH0/h;LH0/h;LH0/h;Lw0/u5;LS/T0;LH0/h;Lz0/n;I)V
    .locals 37

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v6, p5

    .line 4
    .line 5
    move-object/from16 v9, p8

    .line 6
    .line 7
    move/from16 v15, p15

    .line 8
    .line 9
    const v0, -0x67408512

    .line 10
    .line 11
    .line 12
    move-object/from16 v1, p14

    .line 13
    .line 14
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    and-int/lit8 v1, v15, 0x6

    .line 19
    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    const/4 v1, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v1, 0x2

    .line 31
    :goto_0
    or-int/2addr v1, v15

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v1, v15

    .line 34
    :goto_1
    and-int/lit8 v5, v15, 0x30

    .line 35
    .line 36
    if-nez v5, :cond_3

    .line 37
    .line 38
    move-object/from16 v5, p2

    .line 39
    .line 40
    invoke-virtual {v0, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v10

    .line 44
    if-eqz v10, :cond_2

    .line 45
    .line 46
    const/16 v10, 0x20

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v10, 0x10

    .line 50
    .line 51
    :goto_2
    or-int/2addr v1, v10

    .line 52
    goto :goto_3

    .line 53
    :cond_3
    move-object/from16 v5, p2

    .line 54
    .line 55
    :goto_3
    and-int/lit16 v10, v15, 0x180

    .line 56
    .line 57
    if-nez v10, :cond_5

    .line 58
    .line 59
    move/from16 v10, p3

    .line 60
    .line 61
    invoke-virtual {v0, v10}, Lz0/q;->c(Z)Z

    .line 62
    .line 63
    .line 64
    move-result v13

    .line 65
    if-eqz v13, :cond_4

    .line 66
    .line 67
    const/16 v13, 0x100

    .line 68
    .line 69
    goto :goto_4

    .line 70
    :cond_4
    const/16 v13, 0x80

    .line 71
    .line 72
    :goto_4
    or-int/2addr v1, v13

    .line 73
    goto :goto_5

    .line 74
    :cond_5
    move/from16 v10, p3

    .line 75
    .line 76
    :goto_5
    and-int/lit16 v13, v15, 0xc00

    .line 77
    .line 78
    const/16 v14, 0x400

    .line 79
    .line 80
    const/16 v16, 0x800

    .line 81
    .line 82
    if-nez v13, :cond_7

    .line 83
    .line 84
    move/from16 v13, p4

    .line 85
    .line 86
    invoke-virtual {v0, v13}, Lz0/q;->c(Z)Z

    .line 87
    .line 88
    .line 89
    move-result v17

    .line 90
    if-eqz v17, :cond_6

    .line 91
    .line 92
    move/from16 v17, v16

    .line 93
    .line 94
    goto :goto_6

    .line 95
    :cond_6
    move/from16 v17, v14

    .line 96
    .line 97
    :goto_6
    or-int v1, v1, v17

    .line 98
    .line 99
    goto :goto_7

    .line 100
    :cond_7
    move/from16 v13, p4

    .line 101
    .line 102
    :goto_7
    and-int/lit16 v3, v15, 0x6000

    .line 103
    .line 104
    const/16 v17, 0x2000

    .line 105
    .line 106
    if-nez v3, :cond_9

    .line 107
    .line 108
    invoke-virtual {v0, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    if-eqz v3, :cond_8

    .line 113
    .line 114
    const/16 v3, 0x4000

    .line 115
    .line 116
    goto :goto_8

    .line 117
    :cond_8
    move/from16 v3, v17

    .line 118
    .line 119
    :goto_8
    or-int/2addr v1, v3

    .line 120
    :cond_9
    const/high16 v3, 0x30000

    .line 121
    .line 122
    and-int/2addr v3, v15

    .line 123
    const/high16 v19, 0x10000

    .line 124
    .line 125
    if-nez v3, :cond_b

    .line 126
    .line 127
    move-object/from16 v3, p6

    .line 128
    .line 129
    invoke-virtual {v0, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v20

    .line 133
    if-eqz v20, :cond_a

    .line 134
    .line 135
    const/high16 v20, 0x20000

    .line 136
    .line 137
    goto :goto_9

    .line 138
    :cond_a
    move/from16 v20, v19

    .line 139
    .line 140
    :goto_9
    or-int v1, v1, v20

    .line 141
    .line 142
    goto :goto_a

    .line 143
    :cond_b
    move-object/from16 v3, p6

    .line 144
    .line 145
    :goto_a
    const/high16 v20, 0x180000

    .line 146
    .line 147
    and-int v20, v15, v20

    .line 148
    .line 149
    move/from16 v8, p7

    .line 150
    .line 151
    if-nez v20, :cond_d

    .line 152
    .line 153
    invoke-virtual {v0, v8}, Lz0/q;->c(Z)Z

    .line 154
    .line 155
    .line 156
    move-result v21

    .line 157
    if-eqz v21, :cond_c

    .line 158
    .line 159
    const/high16 v21, 0x100000

    .line 160
    .line 161
    goto :goto_b

    .line 162
    :cond_c
    const/high16 v21, 0x80000

    .line 163
    .line 164
    :goto_b
    or-int v1, v1, v21

    .line 165
    .line 166
    :cond_d
    const/high16 v21, 0xc00000

    .line 167
    .line 168
    and-int v22, v15, v21

    .line 169
    .line 170
    if-nez v22, :cond_f

    .line 171
    .line 172
    invoke-virtual {v0, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v22

    .line 176
    if-eqz v22, :cond_e

    .line 177
    .line 178
    const/high16 v22, 0x800000

    .line 179
    .line 180
    goto :goto_c

    .line 181
    :cond_e
    const/high16 v22, 0x400000

    .line 182
    .line 183
    :goto_c
    or-int v1, v1, v22

    .line 184
    .line 185
    :cond_f
    const/high16 v22, 0x6000000

    .line 186
    .line 187
    and-int v22, v15, v22

    .line 188
    .line 189
    move-object/from16 v11, p9

    .line 190
    .line 191
    if-nez v22, :cond_11

    .line 192
    .line 193
    invoke-virtual {v0, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v23

    .line 197
    if-eqz v23, :cond_10

    .line 198
    .line 199
    const/high16 v23, 0x4000000

    .line 200
    .line 201
    goto :goto_d

    .line 202
    :cond_10
    const/high16 v23, 0x2000000

    .line 203
    .line 204
    :goto_d
    or-int v1, v1, v23

    .line 205
    .line 206
    :cond_11
    const/high16 v23, 0x30000000

    .line 207
    .line 208
    and-int v23, v15, v23

    .line 209
    .line 210
    const/4 v12, 0x0

    .line 211
    if-nez v23, :cond_13

    .line 212
    .line 213
    invoke-virtual {v0, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v23

    .line 217
    if-eqz v23, :cond_12

    .line 218
    .line 219
    const/high16 v23, 0x20000000

    .line 220
    .line 221
    goto :goto_e

    .line 222
    :cond_12
    const/high16 v23, 0x10000000

    .line 223
    .line 224
    :goto_e
    or-int v1, v1, v23

    .line 225
    .line 226
    :cond_13
    invoke-virtual {v0, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v23

    .line 230
    if-eqz v23, :cond_14

    .line 231
    .line 232
    const/16 v23, 0x4

    .line 233
    .line 234
    goto :goto_f

    .line 235
    :cond_14
    const/16 v23, 0x2

    .line 236
    .line 237
    :goto_f
    const/high16 v25, 0xd80000

    .line 238
    .line 239
    or-int v23, v25, v23

    .line 240
    .line 241
    invoke-virtual {v0, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    move-result v25

    .line 245
    if-eqz v25, :cond_15

    .line 246
    .line 247
    const/16 v18, 0x20

    .line 248
    .line 249
    goto :goto_10

    .line 250
    :cond_15
    const/16 v18, 0x10

    .line 251
    .line 252
    :goto_10
    or-int v18, v23, v18

    .line 253
    .line 254
    invoke-virtual {v0, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v20

    .line 258
    if-eqz v20, :cond_16

    .line 259
    .line 260
    const/16 v22, 0x100

    .line 261
    .line 262
    goto :goto_11

    .line 263
    :cond_16
    const/16 v22, 0x80

    .line 264
    .line 265
    :goto_11
    or-int v18, v18, v22

    .line 266
    .line 267
    move-object/from16 v12, p10

    .line 268
    .line 269
    invoke-virtual {v0, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-result v20

    .line 273
    if-eqz v20, :cond_17

    .line 274
    .line 275
    move/from16 v14, v16

    .line 276
    .line 277
    :cond_17
    or-int v14, v18, v14

    .line 278
    .line 279
    move-object/from16 v7, p11

    .line 280
    .line 281
    invoke-virtual {v0, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v18

    .line 285
    if-eqz v18, :cond_18

    .line 286
    .line 287
    const/16 v17, 0x4000

    .line 288
    .line 289
    :cond_18
    or-int v14, v14, v17

    .line 290
    .line 291
    or-int v14, v14, v19

    .line 292
    .line 293
    const v17, 0x12492493

    .line 294
    .line 295
    .line 296
    and-int v4, v1, v17

    .line 297
    .line 298
    const v3, 0x12492492

    .line 299
    .line 300
    .line 301
    if-ne v4, v3, :cond_1a

    .line 302
    .line 303
    const v3, 0x492493

    .line 304
    .line 305
    .line 306
    and-int/2addr v3, v14

    .line 307
    const v4, 0x492492

    .line 308
    .line 309
    .line 310
    if-eq v3, v4, :cond_19

    .line 311
    .line 312
    goto :goto_12

    .line 313
    :cond_19
    const/4 v3, 0x0

    .line 314
    goto :goto_13

    .line 315
    :cond_1a
    :goto_12
    const/4 v3, 0x1

    .line 316
    :goto_13
    and-int/lit8 v4, v1, 0x1

    .line 317
    .line 318
    invoke-virtual {v0, v4, v3}, Lz0/q;->s(IZ)Z

    .line 319
    .line 320
    .line 321
    move-result v3

    .line 322
    if-eqz v3, :cond_22

    .line 323
    .line 324
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 325
    .line 326
    .line 327
    and-int/lit8 v3, v15, 0x1

    .line 328
    .line 329
    const v4, -0x70001

    .line 330
    .line 331
    .line 332
    if-eqz v3, :cond_1c

    .line 333
    .line 334
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 335
    .line 336
    .line 337
    move-result v3

    .line 338
    if-eqz v3, :cond_1b

    .line 339
    .line 340
    goto :goto_14

    .line 341
    :cond_1b
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 342
    .line 343
    .line 344
    and-int v3, v14, v4

    .line 345
    .line 346
    move-object/from16 v30, p12

    .line 347
    .line 348
    goto :goto_15

    .line 349
    :cond_1c
    :goto_14
    sget v3, Lx0/G0;->a:F

    .line 350
    .line 351
    move/from16 v19, v4

    .line 352
    .line 353
    new-instance v4, LS/T0;

    .line 354
    .line 355
    invoke-direct {v4, v3, v3, v3, v3}, LS/T0;-><init>(FFFF)V

    .line 356
    .line 357
    .line 358
    and-int v3, v14, v19

    .line 359
    .line 360
    move-object/from16 v30, v4

    .line 361
    .line 362
    :goto_15
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 363
    .line 364
    .line 365
    and-int/lit8 v4, v1, 0xe

    .line 366
    .line 367
    const/4 v14, 0x4

    .line 368
    if-ne v4, v14, :cond_1d

    .line 369
    .line 370
    const/4 v4, 0x1

    .line 371
    goto :goto_16

    .line 372
    :cond_1d
    const/4 v4, 0x0

    .line 373
    :goto_16
    const p12, 0xe000

    .line 374
    .line 375
    .line 376
    and-int v14, v1, p12

    .line 377
    .line 378
    const/16 v5, 0x4000

    .line 379
    .line 380
    if-ne v14, v5, :cond_1e

    .line 381
    .line 382
    const/4 v5, 0x1

    .line 383
    goto :goto_17

    .line 384
    :cond_1e
    const/4 v5, 0x0

    .line 385
    :goto_17
    or-int/2addr v4, v5

    .line 386
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object v5

    .line 390
    if-nez v4, :cond_1f

    .line 391
    .line 392
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 393
    .line 394
    if-ne v5, v4, :cond_20

    .line 395
    .line 396
    :cond_1f
    new-instance v4, Lz1/c;

    .line 397
    .line 398
    invoke-direct {v4, v2}, Lz1/c;-><init>(Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    invoke-interface {v6, v4}, LE1/Z;->a(Lz1/c;)LE1/Y;

    .line 402
    .line 403
    .line 404
    move-result-object v5

    .line 405
    invoke-virtual {v0, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 406
    .line 407
    .line 408
    :cond_20
    check-cast v5, LE1/Y;

    .line 409
    .line 410
    iget-object v4, v5, LE1/Y;->a:Lz1/c;

    .line 411
    .line 412
    iget-object v4, v4, Lz1/c;->b:Ljava/lang/String;

    .line 413
    .line 414
    sget-object v16, Lx0/H0;->Outlined:Lx0/H0;

    .line 415
    .line 416
    new-instance v5, Lw0/J5$b;

    .line 417
    .line 418
    const/4 v14, 0x0

    .line 419
    invoke-direct {v5, v14}, Lw0/J5$b;-><init>(I)V

    .line 420
    .line 421
    .line 422
    if-nez v9, :cond_21

    .line 423
    .line 424
    const v14, 0x72dc957c

    .line 425
    .line 426
    .line 427
    invoke-virtual {v0, v14}, Lz0/q;->P(I)V

    .line 428
    .line 429
    .line 430
    const/4 v14, 0x0

    .line 431
    invoke-virtual {v0, v14}, Lz0/q;->Y(Z)V

    .line 432
    .line 433
    .line 434
    move/from16 p14, v3

    .line 435
    .line 436
    const/16 v20, 0x0

    .line 437
    .line 438
    goto :goto_18

    .line 439
    :cond_21
    const v14, 0x72dc957d

    .line 440
    .line 441
    .line 442
    invoke-virtual {v0, v14}, Lz0/q;->P(I)V

    .line 443
    .line 444
    .line 445
    new-instance v14, Lcom/apple/android/music/ui/modal/j0;

    .line 446
    .line 447
    const/4 v2, 0x1

    .line 448
    invoke-direct {v14, v2, v9}, Lcom/apple/android/music/ui/modal/j0;-><init>(ILoi/p;)V

    .line 449
    .line 450
    .line 451
    const v2, -0x570185d2

    .line 452
    .line 453
    .line 454
    move/from16 p14, v3

    .line 455
    .line 456
    const/4 v3, 0x1

    .line 457
    invoke-static {v2, v3, v14, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 458
    .line 459
    .line 460
    move-result-object v2

    .line 461
    const/4 v14, 0x0

    .line 462
    invoke-virtual {v0, v14}, Lz0/q;->Y(Z)V

    .line 463
    .line 464
    .line 465
    move-object/from16 v20, v2

    .line 466
    .line 467
    :goto_18
    shl-int/lit8 v2, v1, 0x3

    .line 468
    .line 469
    and-int/lit16 v2, v2, 0x380

    .line 470
    .line 471
    or-int/lit8 v2, v2, 0x6

    .line 472
    .line 473
    shr-int/lit8 v3, v1, 0x9

    .line 474
    .line 475
    const/high16 v14, 0x70000

    .line 476
    .line 477
    and-int/2addr v14, v3

    .line 478
    or-int/2addr v2, v14

    .line 479
    const/high16 v14, 0x380000

    .line 480
    .line 481
    and-int v17, v3, v14

    .line 482
    .line 483
    or-int v2, v2, v17

    .line 484
    .line 485
    shl-int/lit8 v17, p14, 0x15

    .line 486
    .line 487
    const/high16 v18, 0x1c00000

    .line 488
    .line 489
    and-int v18, v17, v18

    .line 490
    .line 491
    or-int v2, v2, v18

    .line 492
    .line 493
    const/high16 v18, 0xe000000

    .line 494
    .line 495
    and-int v18, v17, v18

    .line 496
    .line 497
    or-int v2, v2, v18

    .line 498
    .line 499
    const/high16 v18, 0x70000000

    .line 500
    .line 501
    and-int v17, v17, v18

    .line 502
    .line 503
    or-int v34, v2, v17

    .line 504
    .line 505
    shr-int/lit8 v2, p14, 0x9

    .line 506
    .line 507
    and-int/lit8 v2, v2, 0xe

    .line 508
    .line 509
    shr-int/lit8 v17, v1, 0x6

    .line 510
    .line 511
    and-int/lit8 v17, v17, 0x70

    .line 512
    .line 513
    or-int v2, v2, v17

    .line 514
    .line 515
    move/from16 v17, v14

    .line 516
    .line 517
    and-int/lit16 v14, v1, 0x380

    .line 518
    .line 519
    or-int/2addr v2, v14

    .line 520
    and-int/lit16 v3, v3, 0x1c00

    .line 521
    .line 522
    or-int/2addr v2, v3

    .line 523
    shr-int/lit8 v1, v1, 0x3

    .line 524
    .line 525
    and-int v1, v1, p12

    .line 526
    .line 527
    or-int/2addr v1, v2

    .line 528
    shl-int/lit8 v2, p14, 0x6

    .line 529
    .line 530
    and-int v2, v2, v17

    .line 531
    .line 532
    or-int/2addr v1, v2

    .line 533
    or-int v35, v1, v21

    .line 534
    .line 535
    const/16 v22, 0x0

    .line 536
    .line 537
    const/16 v23, 0x0

    .line 538
    .line 539
    const/16 v24, 0x0

    .line 540
    .line 541
    move-object/from16 v18, p2

    .line 542
    .line 543
    move-object/from16 v29, p6

    .line 544
    .line 545
    move-object/from16 v32, p13

    .line 546
    .line 547
    move-object/from16 v33, v0

    .line 548
    .line 549
    move-object/from16 v17, v4

    .line 550
    .line 551
    move-object/from16 v19, v5

    .line 552
    .line 553
    move-object/from16 v31, v7

    .line 554
    .line 555
    move/from16 v28, v8

    .line 556
    .line 557
    move/from16 v27, v10

    .line 558
    .line 559
    move-object/from16 v21, v11

    .line 560
    .line 561
    move-object/from16 v25, v12

    .line 562
    .line 563
    move/from16 v26, v13

    .line 564
    .line 565
    invoke-static/range {v16 .. v35}, Lx0/G0;->a(Lx0/H0;Ljava/lang/CharSequence;Loi/p;Lw0/J5$b;LH0/h;Loi/p;LH0/h;Loi/p;Loi/p;LH0/h;ZZZLQ/k;LS/T0;Lw0/u5;LH0/h;Lz0/n;II)V

    .line 566
    .line 567
    .line 568
    move-object/from16 v13, v30

    .line 569
    .line 570
    goto :goto_19

    .line 571
    :cond_22
    move-object/from16 v33, v0

    .line 572
    .line 573
    invoke-virtual/range {v33 .. v33}, Lz0/q;->I()V

    .line 574
    .line 575
    .line 576
    move-object/from16 v13, p12

    .line 577
    .line 578
    :goto_19
    invoke-virtual/range {v33 .. v33}, Lz0/q;->a0()Lz0/S0;

    .line 579
    .line 580
    .line 581
    move-result-object v0

    .line 582
    if-eqz v0, :cond_23

    .line 583
    .line 584
    move-object v1, v0

    .line 585
    new-instance v0, Lw0/W2;

    .line 586
    .line 587
    move-object/from16 v2, p1

    .line 588
    .line 589
    move-object/from16 v3, p2

    .line 590
    .line 591
    move/from16 v4, p3

    .line 592
    .line 593
    move/from16 v5, p4

    .line 594
    .line 595
    move-object/from16 v7, p6

    .line 596
    .line 597
    move/from16 v8, p7

    .line 598
    .line 599
    move-object/from16 v10, p9

    .line 600
    .line 601
    move-object/from16 v11, p10

    .line 602
    .line 603
    move-object/from16 v12, p11

    .line 604
    .line 605
    move-object/from16 v14, p13

    .line 606
    .line 607
    move-object/from16 v36, v1

    .line 608
    .line 609
    move-object/from16 v1, p0

    .line 610
    .line 611
    invoke-direct/range {v0 .. v15}, Lw0/W2;-><init>(Lw0/Y2;Ljava/lang/String;Loi/p;ZZLE1/Z;LQ/k;ZLH0/h;LH0/h;LH0/h;Lw0/u5;LS/T0;LH0/h;I)V

    .line 612
    .line 613
    .line 614
    move-object/from16 v1, v36

    .line 615
    .line 616
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    .line 617
    .line 618
    :cond_23
    return-void
.end method
