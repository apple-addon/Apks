.class public final LHi/T$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LHi/T;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public a:LEi/k;

.field public b:LEi/B;

.field public c:LEi/r;

.field public d:LEi/U;

.field public e:LEi/b$a;

.field public f:Luj/g0;

.field public g:Z

.field public final h:LEi/X;

.field public final i:Ldj/f;

.field public final j:Luj/z;

.field public final synthetic k:LHi/T;


# direct methods
.method public constructor <init>(LHi/T;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LHi/T$a;->k:LHi/T;

    .line 5
    .line 6
    invoke-virtual {p1}, LHi/t;->d()LEi/k;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, LHi/T$a;->a:LEi/k;

    .line 11
    .line 12
    invoke-virtual {p1}, LHi/T;->p()LEi/B;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, LHi/T$a;->b:LEi/B;

    .line 17
    .line 18
    invoke-virtual {p1}, LHi/T;->getVisibility()LEi/r;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, LHi/T$a;->c:LEi/r;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, LHi/T$a;->d:LEi/U;

    .line 26
    .line 27
    invoke-virtual {p1}, LHi/T;->getKind()LEi/b$a;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, LHi/T$a;->e:LEi/b$a;

    .line 32
    .line 33
    sget-object v0, Luj/g0;->a:Luj/g0$a;

    .line 34
    .line 35
    iput-object v0, p0, LHi/T$a;->f:Luj/g0;

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    iput-boolean v0, p0, LHi/T$a;->g:Z

    .line 39
    .line 40
    iget-object v0, p1, LHi/T;->V:LEi/X;

    .line 41
    .line 42
    iput-object v0, p0, LHi/T$a;->h:LEi/X;

    .line 43
    .line 44
    invoke-virtual {p1}, LHi/s;->getName()Ldj/f;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, LHi/T$a;->i:Ldj/f;

    .line 49
    .line 50
    invoke-virtual {p1}, LHi/f0;->getType()Luj/z;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p0, LHi/T$a;->j:Luj/z;

    .line 55
    .line 56
    return-void
.end method

.method public static synthetic a(I)V
    .locals 24

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    const/16 v1, 0x11

    .line 4
    .line 5
    const/16 v2, 0x10

    .line 6
    .line 7
    const/16 v3, 0xe

    .line 8
    .line 9
    const/16 v4, 0xd

    .line 10
    .line 11
    const/16 v5, 0x13

    .line 12
    .line 13
    const/16 v6, 0xb

    .line 14
    .line 15
    const/16 v7, 0x9

    .line 16
    .line 17
    const/4 v8, 0x7

    .line 18
    const/4 v9, 0x5

    .line 19
    const/4 v10, 0x3

    .line 20
    const/4 v11, 0x2

    .line 21
    const/4 v12, 0x1

    .line 22
    if-eq v0, v12, :cond_0

    .line 23
    .line 24
    if-eq v0, v11, :cond_0

    .line 25
    .line 26
    if-eq v0, v10, :cond_0

    .line 27
    .line 28
    if-eq v0, v9, :cond_0

    .line 29
    .line 30
    if-eq v0, v8, :cond_0

    .line 31
    .line 32
    if-eq v0, v7, :cond_0

    .line 33
    .line 34
    if-eq v0, v6, :cond_0

    .line 35
    .line 36
    if-eq v0, v5, :cond_0

    .line 37
    .line 38
    if-eq v0, v4, :cond_0

    .line 39
    .line 40
    if-eq v0, v3, :cond_0

    .line 41
    .line 42
    if-eq v0, v2, :cond_0

    .line 43
    .line 44
    if-eq v0, v1, :cond_0

    .line 45
    .line 46
    const-string v13, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const-string v13, "@NotNull method %s.%s must not return null"

    .line 50
    .line 51
    :goto_0
    if-eq v0, v12, :cond_1

    .line 52
    .line 53
    if-eq v0, v11, :cond_1

    .line 54
    .line 55
    if-eq v0, v10, :cond_1

    .line 56
    .line 57
    if-eq v0, v9, :cond_1

    .line 58
    .line 59
    if-eq v0, v8, :cond_1

    .line 60
    .line 61
    if-eq v0, v7, :cond_1

    .line 62
    .line 63
    if-eq v0, v6, :cond_1

    .line 64
    .line 65
    if-eq v0, v5, :cond_1

    .line 66
    .line 67
    if-eq v0, v4, :cond_1

    .line 68
    .line 69
    if-eq v0, v3, :cond_1

    .line 70
    .line 71
    if-eq v0, v2, :cond_1

    .line 72
    .line 73
    if-eq v0, v1, :cond_1

    .line 74
    .line 75
    move v14, v10

    .line 76
    goto :goto_1

    .line 77
    :cond_1
    move v14, v11

    .line 78
    :goto_1
    new-array v14, v14, [Ljava/lang/Object;

    .line 79
    .line 80
    const-string v15, "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration"

    .line 81
    .line 82
    const/16 v16, 0x0

    .line 83
    .line 84
    packed-switch v0, :pswitch_data_0

    .line 85
    .line 86
    .line 87
    const-string v17, "owner"

    .line 88
    .line 89
    aput-object v17, v14, v16

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :pswitch_0
    const-string v17, "name"

    .line 93
    .line 94
    aput-object v17, v14, v16

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :pswitch_1
    const-string v17, "substitution"

    .line 98
    .line 99
    aput-object v17, v14, v16

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :pswitch_2
    const-string v17, "typeParameters"

    .line 103
    .line 104
    aput-object v17, v14, v16

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :pswitch_3
    const-string v17, "kind"

    .line 108
    .line 109
    aput-object v17, v14, v16

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :pswitch_4
    const-string v17, "visibility"

    .line 113
    .line 114
    aput-object v17, v14, v16

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :pswitch_5
    const-string v17, "modality"

    .line 118
    .line 119
    aput-object v17, v14, v16

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :pswitch_6
    const-string v17, "type"

    .line 123
    .line 124
    aput-object v17, v14, v16

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :pswitch_7
    aput-object v15, v14, v16

    .line 128
    .line 129
    :goto_2
    const-string v16, "setOwner"

    .line 130
    .line 131
    const-string v17, "setReturnType"

    .line 132
    .line 133
    const-string v18, "setModality"

    .line 134
    .line 135
    const-string v19, "setVisibility"

    .line 136
    .line 137
    const-string v20, "setKind"

    .line 138
    .line 139
    const-string v21, "setTypeParameters"

    .line 140
    .line 141
    const-string v22, "setSubstitution"

    .line 142
    .line 143
    const-string v23, "setName"

    .line 144
    .line 145
    if-eq v0, v12, :cond_d

    .line 146
    .line 147
    if-eq v0, v11, :cond_c

    .line 148
    .line 149
    if-eq v0, v10, :cond_b

    .line 150
    .line 151
    if-eq v0, v9, :cond_a

    .line 152
    .line 153
    if-eq v0, v8, :cond_9

    .line 154
    .line 155
    if-eq v0, v7, :cond_8

    .line 156
    .line 157
    if-eq v0, v6, :cond_7

    .line 158
    .line 159
    if-eq v0, v5, :cond_6

    .line 160
    .line 161
    if-eq v0, v4, :cond_5

    .line 162
    .line 163
    if-eq v0, v3, :cond_4

    .line 164
    .line 165
    if-eq v0, v2, :cond_3

    .line 166
    .line 167
    if-eq v0, v1, :cond_2

    .line 168
    .line 169
    aput-object v15, v14, v12

    .line 170
    .line 171
    goto :goto_3

    .line 172
    :cond_2
    const-string v15, "setCopyOverrides"

    .line 173
    .line 174
    aput-object v15, v14, v12

    .line 175
    .line 176
    goto :goto_3

    .line 177
    :cond_3
    aput-object v22, v14, v12

    .line 178
    .line 179
    goto :goto_3

    .line 180
    :cond_4
    const-string v15, "setDispatchReceiverParameter"

    .line 181
    .line 182
    aput-object v15, v14, v12

    .line 183
    .line 184
    goto :goto_3

    .line 185
    :cond_5
    aput-object v21, v14, v12

    .line 186
    .line 187
    goto :goto_3

    .line 188
    :cond_6
    aput-object v23, v14, v12

    .line 189
    .line 190
    goto :goto_3

    .line 191
    :cond_7
    aput-object v20, v14, v12

    .line 192
    .line 193
    goto :goto_3

    .line 194
    :cond_8
    aput-object v19, v14, v12

    .line 195
    .line 196
    goto :goto_3

    .line 197
    :cond_9
    aput-object v18, v14, v12

    .line 198
    .line 199
    goto :goto_3

    .line 200
    :cond_a
    aput-object v17, v14, v12

    .line 201
    .line 202
    goto :goto_3

    .line 203
    :cond_b
    const-string v15, "setPreserveSourceElement"

    .line 204
    .line 205
    aput-object v15, v14, v12

    .line 206
    .line 207
    goto :goto_3

    .line 208
    :cond_c
    const-string v15, "setOriginal"

    .line 209
    .line 210
    aput-object v15, v14, v12

    .line 211
    .line 212
    goto :goto_3

    .line 213
    :cond_d
    aput-object v16, v14, v12

    .line 214
    .line 215
    :goto_3
    packed-switch v0, :pswitch_data_1

    .line 216
    .line 217
    .line 218
    aput-object v16, v14, v11

    .line 219
    .line 220
    goto :goto_4

    .line 221
    :pswitch_8
    aput-object v23, v14, v11

    .line 222
    .line 223
    goto :goto_4

    .line 224
    :pswitch_9
    aput-object v22, v14, v11

    .line 225
    .line 226
    goto :goto_4

    .line 227
    :pswitch_a
    aput-object v21, v14, v11

    .line 228
    .line 229
    goto :goto_4

    .line 230
    :pswitch_b
    aput-object v20, v14, v11

    .line 231
    .line 232
    goto :goto_4

    .line 233
    :pswitch_c
    aput-object v19, v14, v11

    .line 234
    .line 235
    goto :goto_4

    .line 236
    :pswitch_d
    aput-object v18, v14, v11

    .line 237
    .line 238
    goto :goto_4

    .line 239
    :pswitch_e
    aput-object v17, v14, v11

    .line 240
    .line 241
    :goto_4
    :pswitch_f
    invoke-static {v13, v14}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v13

    .line 245
    if-eq v0, v12, :cond_e

    .line 246
    .line 247
    if-eq v0, v11, :cond_e

    .line 248
    .line 249
    if-eq v0, v10, :cond_e

    .line 250
    .line 251
    if-eq v0, v9, :cond_e

    .line 252
    .line 253
    if-eq v0, v8, :cond_e

    .line 254
    .line 255
    if-eq v0, v7, :cond_e

    .line 256
    .line 257
    if-eq v0, v6, :cond_e

    .line 258
    .line 259
    if-eq v0, v5, :cond_e

    .line 260
    .line 261
    if-eq v0, v4, :cond_e

    .line 262
    .line 263
    if-eq v0, v3, :cond_e

    .line 264
    .line 265
    if-eq v0, v2, :cond_e

    .line 266
    .line 267
    if-eq v0, v1, :cond_e

    .line 268
    .line 269
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 270
    .line 271
    invoke-direct {v0, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    goto :goto_5

    .line 275
    :cond_e
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 276
    .line 277
    invoke-direct {v0, v13}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    :goto_5
    throw v0

    .line 281
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_7
        :pswitch_7
        :pswitch_6
        :pswitch_7
        :pswitch_5
        :pswitch_7
        :pswitch_4
        :pswitch_7
        :pswitch_3
        :pswitch_7
        :pswitch_2
        :pswitch_7
        :pswitch_7
        :pswitch_1
        :pswitch_7
        :pswitch_7
        :pswitch_0
        :pswitch_7
    .end packed-switch

    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_f
        :pswitch_f
        :pswitch_f
        :pswitch_e
        :pswitch_f
        :pswitch_d
        :pswitch_f
        :pswitch_c
        :pswitch_f
        :pswitch_b
        :pswitch_f
        :pswitch_a
        :pswitch_f
        :pswitch_f
        :pswitch_9
        :pswitch_f
        :pswitch_f
        :pswitch_8
        :pswitch_f
    .end packed-switch
.end method


# virtual methods
.method public final b()LHi/T;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LHi/T$a;->k:LHi/T;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object v2, v0, LHi/T$a;->a:LEi/k;

    .line 9
    .line 10
    iget-object v3, v0, LHi/T$a;->b:LEi/B;

    .line 11
    .line 12
    iget-object v4, v0, LHi/T$a;->c:LEi/r;

    .line 13
    .line 14
    iget-object v5, v0, LHi/T$a;->d:LEi/U;

    .line 15
    .line 16
    iget-object v6, v0, LHi/T$a;->e:LEi/b$a;

    .line 17
    .line 18
    sget-object v17, LEi/b0;->a:LEi/b0$a;

    .line 19
    .line 20
    iget-object v7, v0, LHi/T$a;->i:Ldj/f;

    .line 21
    .line 22
    invoke-virtual/range {v1 .. v7}, LHi/T;->P0(LEi/k;LEi/B;LEi/r;LEi/U;LEi/b$a;Ldj/f;)LHi/T;

    .line 23
    .line 24
    .line 25
    move-result-object v8

    .line 26
    invoke-virtual {v1}, LHi/T;->getTypeParameters()Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    new-instance v10, Ljava/util/ArrayList;

    .line 31
    .line 32
    move-object v3, v2

    .line 33
    check-cast v3, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    invoke-direct {v10, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 40
    .line 41
    .line 42
    iget-object v3, v0, LHi/T$a;->f:Luj/g0;

    .line 43
    .line 44
    invoke-static {v2, v3, v8, v10}, Lcom/apple/android/music/library3/N0;->i(Ljava/util/List;Luj/g0;LEi/k;Ljava/util/ArrayList;)Luj/k0;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    sget-object v3, Luj/p0;->OUT_VARIANCE:Luj/p0;

    .line 49
    .line 50
    iget-object v4, v0, LHi/T$a;->j:Luj/z;

    .line 51
    .line 52
    invoke-virtual {v2, v4, v3}, Luj/k0;->j(Luj/z;Luj/p0;)Luj/z;

    .line 53
    .line 54
    .line 55
    move-result-object v9

    .line 56
    const/4 v3, 0x0

    .line 57
    if-nez v9, :cond_0

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    sget-object v5, Luj/p0;->IN_VARIANCE:Luj/p0;

    .line 61
    .line 62
    invoke-virtual {v2, v4, v5}, Luj/k0;->j(Luj/z;Luj/p0;)Luj/z;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    if-eqz v4, :cond_1

    .line 67
    .line 68
    invoke-virtual {v8, v4}, LHi/T;->R0(Luj/z;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    iget-object v4, v0, LHi/T$a;->h:LEi/X;

    .line 72
    .line 73
    if-eqz v4, :cond_3

    .line 74
    .line 75
    invoke-interface {v4, v2}, LEi/X;->b(Luj/k0;)LHi/f;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    if-nez v4, :cond_2

    .line 80
    .line 81
    :goto_0
    return-object v3

    .line 82
    :cond_2
    move-object v11, v4

    .line 83
    goto :goto_1

    .line 84
    :cond_3
    move-object v11, v3

    .line 85
    :goto_1
    iget-object v4, v1, LHi/T;->W:LHi/W;

    .line 86
    .line 87
    if-eqz v4, :cond_5

    .line 88
    .line 89
    invoke-virtual {v4}, LHi/f;->getType()Luj/z;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    invoke-virtual {v2, v6, v5}, Luj/k0;->j(Luj/z;Luj/p0;)Luj/z;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    if-nez v5, :cond_4

    .line 98
    .line 99
    move-object v6, v3

    .line 100
    goto :goto_2

    .line 101
    :cond_4
    new-instance v6, LHi/W;

    .line 102
    .line 103
    new-instance v7, Loj/c;

    .line 104
    .line 105
    invoke-virtual {v4}, LHi/W;->getValue()Loj/f;

    .line 106
    .line 107
    .line 108
    move-result-object v12

    .line 109
    invoke-direct {v7, v8, v5, v12}, Loj/c;-><init>(LEi/a;Luj/z;Loj/f;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v4}, LCk/b0;->getAnnotations()LFi/g;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    invoke-direct {v6, v8, v7, v4}, LHi/W;-><init>(LEi/k;LAj/C;LFi/g;)V

    .line 117
    .line 118
    .line 119
    :goto_2
    move-object v12, v6

    .line 120
    goto :goto_3

    .line 121
    :cond_5
    move-object v12, v3

    .line 122
    :goto_3
    new-instance v13, Ljava/util/ArrayList;

    .line 123
    .line 124
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 125
    .line 126
    .line 127
    iget-object v4, v1, LHi/T;->U:Ljava/util/List;

    .line 128
    .line 129
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    if-eqz v5, :cond_8

    .line 138
    .line 139
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v5

    .line 143
    check-cast v5, LEi/X;

    .line 144
    .line 145
    invoke-interface {v5}, LEi/m0;->getType()Luj/z;

    .line 146
    .line 147
    .line 148
    move-result-object v6

    .line 149
    sget-object v7, Luj/p0;->IN_VARIANCE:Luj/p0;

    .line 150
    .line 151
    invoke-virtual {v2, v6, v7}, Luj/k0;->j(Luj/z;Luj/p0;)Luj/z;

    .line 152
    .line 153
    .line 154
    move-result-object v6

    .line 155
    if-nez v6, :cond_6

    .line 156
    .line 157
    move-object v7, v3

    .line 158
    move-object/from16 v18, v7

    .line 159
    .line 160
    goto :goto_5

    .line 161
    :cond_6
    new-instance v7, LHi/W;

    .line 162
    .line 163
    new-instance v14, Loj/b;

    .line 164
    .line 165
    invoke-interface {v5}, LEi/X;->getValue()Loj/f;

    .line 166
    .line 167
    .line 168
    move-result-object v15

    .line 169
    check-cast v15, Loj/e;

    .line 170
    .line 171
    invoke-interface {v15}, Loj/e;->a()Ldj/f;

    .line 172
    .line 173
    .line 174
    move-result-object v15

    .line 175
    move-object/from16 v18, v3

    .line 176
    .line 177
    invoke-interface {v5}, LEi/X;->getValue()Loj/f;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    invoke-direct {v14, v8, v6, v15, v3}, Loj/b;-><init>(LEi/a;Luj/z;Ldj/f;Loj/f;)V

    .line 182
    .line 183
    .line 184
    invoke-interface {v5}, LFi/a;->getAnnotations()LFi/g;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    invoke-direct {v7, v8, v14, v3}, LHi/W;-><init>(LEi/k;LAj/C;LFi/g;)V

    .line 189
    .line 190
    .line 191
    :goto_5
    if-eqz v7, :cond_7

    .line 192
    .line 193
    invoke-virtual {v13, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    :cond_7
    move-object/from16 v3, v18

    .line 197
    .line 198
    goto :goto_4

    .line 199
    :cond_8
    move-object/from16 v18, v3

    .line 200
    .line 201
    invoke-virtual/range {v8 .. v13}, LHi/T;->S0(Luj/z;Ljava/util/List;LEi/X;LHi/W;Ljava/util/List;)V

    .line 202
    .line 203
    .line 204
    iget-object v3, v1, LHi/T;->Y:LHi/U;

    .line 205
    .line 206
    if-nez v3, :cond_9

    .line 207
    .line 208
    move-object/from16 v3, v18

    .line 209
    .line 210
    goto :goto_7

    .line 211
    :cond_9
    new-instance v7, LHi/U;

    .line 212
    .line 213
    invoke-virtual {v3}, LCk/b0;->getAnnotations()LFi/g;

    .line 214
    .line 215
    .line 216
    move-result-object v9

    .line 217
    iget-object v10, v0, LHi/T$a;->b:LEi/B;

    .line 218
    .line 219
    iget-object v3, v1, LHi/T;->Y:LHi/U;

    .line 220
    .line 221
    invoke-virtual {v3}, LHi/S;->getVisibility()LEi/r;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    iget-object v4, v0, LHi/T$a;->e:LEi/b$a;

    .line 226
    .line 227
    sget-object v5, LEi/b$a;->FAKE_OVERRIDE:LEi/b$a;

    .line 228
    .line 229
    if-ne v4, v5, :cond_a

    .line 230
    .line 231
    invoke-virtual {v3}, LEi/r;->d()LEi/r;

    .line 232
    .line 233
    .line 234
    move-result-object v4

    .line 235
    invoke-static {v4}, LEi/q;->e(LEi/r;)Z

    .line 236
    .line 237
    .line 238
    move-result v4

    .line 239
    if-eqz v4, :cond_a

    .line 240
    .line 241
    sget-object v3, LEi/q;->h:LEi/q$k;

    .line 242
    .line 243
    :cond_a
    move-object v11, v3

    .line 244
    iget-object v3, v1, LHi/T;->Y:LHi/U;

    .line 245
    .line 246
    iget-boolean v12, v3, LHi/S;->e:Z

    .line 247
    .line 248
    iget-object v15, v0, LHi/T$a;->e:LEi/b$a;

    .line 249
    .line 250
    iget-object v4, v0, LHi/T$a;->d:LEi/U;

    .line 251
    .line 252
    if-nez v4, :cond_b

    .line 253
    .line 254
    move-object/from16 v16, v18

    .line 255
    .line 256
    goto :goto_6

    .line 257
    :cond_b
    invoke-interface {v4}, LEi/U;->getGetter()LHi/U;

    .line 258
    .line 259
    .line 260
    move-result-object v4

    .line 261
    move-object/from16 v16, v4

    .line 262
    .line 263
    :goto_6
    iget-boolean v13, v3, LHi/S;->f:Z

    .line 264
    .line 265
    iget-boolean v14, v3, LHi/S;->j:Z

    .line 266
    .line 267
    invoke-direct/range {v7 .. v17}, LHi/U;-><init>(LEi/U;LFi/g;LEi/B;LEi/r;ZZZLEi/b$a;LEi/V;LEi/b0;)V

    .line 268
    .line 269
    .line 270
    move-object v3, v7

    .line 271
    :goto_7
    if-eqz v3, :cond_e

    .line 272
    .line 273
    iget-object v4, v1, LHi/T;->Y:LHi/U;

    .line 274
    .line 275
    iget-object v5, v4, LHi/U;->y:Luj/z;

    .line 276
    .line 277
    invoke-virtual {v4}, LHi/S;->q0()LEi/v;

    .line 278
    .line 279
    .line 280
    move-result-object v6

    .line 281
    if-eqz v6, :cond_c

    .line 282
    .line 283
    invoke-virtual {v4}, LHi/S;->q0()LEi/v;

    .line 284
    .line 285
    .line 286
    move-result-object v4

    .line 287
    invoke-interface {v4, v2}, LEi/v;->b(Luj/k0;)LEi/v;

    .line 288
    .line 289
    .line 290
    move-result-object v4

    .line 291
    goto :goto_8

    .line 292
    :cond_c
    move-object/from16 v4, v18

    .line 293
    .line 294
    :goto_8
    iput-object v4, v3, LHi/S;->x:LEi/v;

    .line 295
    .line 296
    if-eqz v5, :cond_d

    .line 297
    .line 298
    sget-object v4, Luj/p0;->OUT_VARIANCE:Luj/p0;

    .line 299
    .line 300
    invoke-virtual {v2, v5, v4}, Luj/k0;->j(Luj/z;Luj/p0;)Luj/z;

    .line 301
    .line 302
    .line 303
    move-result-object v4

    .line 304
    goto :goto_9

    .line 305
    :cond_d
    move-object/from16 v4, v18

    .line 306
    .line 307
    :goto_9
    invoke-virtual {v3, v4}, LHi/U;->P0(Luj/z;)V

    .line 308
    .line 309
    .line 310
    :cond_e
    iget-object v4, v1, LHi/T;->Z:LHi/V;

    .line 311
    .line 312
    if-nez v4, :cond_f

    .line 313
    .line 314
    move-object/from16 v11, v18

    .line 315
    .line 316
    goto :goto_b

    .line 317
    :cond_f
    new-instance v7, LHi/V;

    .line 318
    .line 319
    invoke-virtual {v4}, LCk/b0;->getAnnotations()LFi/g;

    .line 320
    .line 321
    .line 322
    move-result-object v9

    .line 323
    iget-object v10, v0, LHi/T$a;->b:LEi/B;

    .line 324
    .line 325
    iget-object v4, v1, LHi/T;->Z:LHi/V;

    .line 326
    .line 327
    invoke-virtual {v4}, LHi/S;->getVisibility()LEi/r;

    .line 328
    .line 329
    .line 330
    move-result-object v4

    .line 331
    iget-object v5, v0, LHi/T$a;->e:LEi/b$a;

    .line 332
    .line 333
    sget-object v6, LEi/b$a;->FAKE_OVERRIDE:LEi/b$a;

    .line 334
    .line 335
    if-ne v5, v6, :cond_10

    .line 336
    .line 337
    invoke-virtual {v4}, LEi/r;->d()LEi/r;

    .line 338
    .line 339
    .line 340
    move-result-object v5

    .line 341
    invoke-static {v5}, LEi/q;->e(LEi/r;)Z

    .line 342
    .line 343
    .line 344
    move-result v5

    .line 345
    if-eqz v5, :cond_10

    .line 346
    .line 347
    sget-object v4, LEi/q;->h:LEi/q$k;

    .line 348
    .line 349
    :cond_10
    move-object v11, v4

    .line 350
    iget-object v4, v1, LHi/T;->Z:LHi/V;

    .line 351
    .line 352
    iget-boolean v12, v4, LHi/S;->e:Z

    .line 353
    .line 354
    iget-boolean v13, v4, LHi/S;->f:Z

    .line 355
    .line 356
    iget-boolean v14, v4, LHi/S;->j:Z

    .line 357
    .line 358
    iget-object v15, v0, LHi/T$a;->e:LEi/b$a;

    .line 359
    .line 360
    iget-object v4, v0, LHi/T$a;->d:LEi/U;

    .line 361
    .line 362
    if-nez v4, :cond_11

    .line 363
    .line 364
    move-object/from16 v16, v18

    .line 365
    .line 366
    goto :goto_a

    .line 367
    :cond_11
    invoke-interface {v4}, LEi/U;->e()LEi/W;

    .line 368
    .line 369
    .line 370
    move-result-object v4

    .line 371
    move-object/from16 v16, v4

    .line 372
    .line 373
    :goto_a
    invoke-direct/range {v7 .. v17}, LHi/V;-><init>(LEi/U;LFi/g;LEi/B;LEi/r;ZZZLEi/b$a;LEi/W;LEi/b0;)V

    .line 374
    .line 375
    .line 376
    move-object v11, v7

    .line 377
    :goto_b
    if-eqz v11, :cond_17

    .line 378
    .line 379
    iget-object v4, v1, LHi/T;->Z:LHi/V;

    .line 380
    .line 381
    invoke-virtual {v4}, LHi/V;->g()Ljava/util/List;

    .line 382
    .line 383
    .line 384
    move-result-object v12

    .line 385
    const/4 v14, 0x0

    .line 386
    const/4 v15, 0x0

    .line 387
    const/16 v16, 0x0

    .line 388
    .line 389
    move-object v13, v2

    .line 390
    invoke-static/range {v11 .. v16}, LHi/D;->P0(LEi/v;Ljava/util/List;Luj/k0;ZZ[Z)Ljava/util/ArrayList;

    .line 391
    .line 392
    .line 393
    move-result-object v2

    .line 394
    const/4 v4, 0x0

    .line 395
    if-nez v2, :cond_12

    .line 396
    .line 397
    iget-object v2, v0, LHi/T$a;->a:LEi/k;

    .line 398
    .line 399
    invoke-static {v2}, Lkj/d;->e(LEi/k;)LBi/m;

    .line 400
    .line 401
    .line 402
    move-result-object v2

    .line 403
    invoke-virtual {v2}, LBi/m;->o()Luj/H;

    .line 404
    .line 405
    .line 406
    move-result-object v2

    .line 407
    iget-object v5, v1, LHi/T;->Z:LHi/V;

    .line 408
    .line 409
    invoke-virtual {v5}, LHi/V;->g()Ljava/util/List;

    .line 410
    .line 411
    .line 412
    move-result-object v5

    .line 413
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    move-result-object v5

    .line 417
    check-cast v5, LEi/n0;

    .line 418
    .line 419
    invoke-interface {v5}, LFi/a;->getAnnotations()LFi/g;

    .line 420
    .line 421
    .line 422
    move-result-object v5

    .line 423
    invoke-static {v11, v2, v5}, LHi/V;->O0(LHi/V;Luj/z;LFi/g;)LHi/e0;

    .line 424
    .line 425
    .line 426
    move-result-object v2

    .line 427
    invoke-static {v2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 428
    .line 429
    .line 430
    move-result-object v2

    .line 431
    :cond_12
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 432
    .line 433
    .line 434
    move-result v5

    .line 435
    const/4 v6, 0x1

    .line 436
    if-ne v5, v6, :cond_16

    .line 437
    .line 438
    iget-object v5, v1, LHi/T;->Z:LHi/V;

    .line 439
    .line 440
    if-eqz v5, :cond_15

    .line 441
    .line 442
    invoke-virtual {v5}, LHi/S;->q0()LEi/v;

    .line 443
    .line 444
    .line 445
    move-result-object v6

    .line 446
    if-eqz v6, :cond_13

    .line 447
    .line 448
    invoke-virtual {v5}, LHi/S;->q0()LEi/v;

    .line 449
    .line 450
    .line 451
    move-result-object v5

    .line 452
    invoke-interface {v5, v13}, LEi/v;->b(Luj/k0;)LEi/v;

    .line 453
    .line 454
    .line 455
    move-result-object v5

    .line 456
    goto :goto_c

    .line 457
    :cond_13
    move-object/from16 v5, v18

    .line 458
    .line 459
    :goto_c
    iput-object v5, v11, LHi/S;->x:LEi/v;

    .line 460
    .line 461
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 462
    .line 463
    .line 464
    move-result-object v2

    .line 465
    check-cast v2, LEi/n0;

    .line 466
    .line 467
    if-eqz v2, :cond_14

    .line 468
    .line 469
    iput-object v2, v11, LHi/V;->y:LEi/n0;

    .line 470
    .line 471
    goto :goto_d

    .line 472
    :cond_14
    const/4 v0, 0x6

    .line 473
    invoke-static {v0}, LHi/V;->I0(I)V

    .line 474
    .line 475
    .line 476
    throw v18

    .line 477
    :cond_15
    const/16 v0, 0x1f

    .line 478
    .line 479
    invoke-static {v0}, LHi/T;->I0(I)V

    .line 480
    .line 481
    .line 482
    throw v18

    .line 483
    :cond_16
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 484
    .line 485
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 486
    .line 487
    .line 488
    throw v0

    .line 489
    :cond_17
    move-object v13, v2

    .line 490
    :goto_d
    iget-object v2, v1, LHi/T;->a0:LHi/A;

    .line 491
    .line 492
    if-nez v2, :cond_18

    .line 493
    .line 494
    move-object/from16 v4, v18

    .line 495
    .line 496
    goto :goto_e

    .line 497
    :cond_18
    new-instance v4, LHi/A;

    .line 498
    .line 499
    invoke-virtual {v2}, LCk/b0;->getAnnotations()LFi/g;

    .line 500
    .line 501
    .line 502
    move-result-object v2

    .line 503
    invoke-direct {v4, v2, v8}, LHi/A;-><init>(LFi/g;LHi/T;)V

    .line 504
    .line 505
    .line 506
    :goto_e
    iget-object v2, v1, LHi/T;->b0:LHi/A;

    .line 507
    .line 508
    if-nez v2, :cond_19

    .line 509
    .line 510
    move-object/from16 v5, v18

    .line 511
    .line 512
    goto :goto_f

    .line 513
    :cond_19
    new-instance v5, LHi/A;

    .line 514
    .line 515
    invoke-virtual {v2}, LCk/b0;->getAnnotations()LFi/g;

    .line 516
    .line 517
    .line 518
    move-result-object v2

    .line 519
    invoke-direct {v5, v2, v8}, LHi/A;-><init>(LFi/g;LHi/T;)V

    .line 520
    .line 521
    .line 522
    :goto_f
    invoke-virtual {v8, v3, v11, v4, v5}, LHi/T;->Q0(LHi/U;LHi/V;LHi/A;LHi/A;)V

    .line 523
    .line 524
    .line 525
    iget-boolean v0, v0, LHi/T$a;->g:Z

    .line 526
    .line 527
    if-eqz v0, :cond_1b

    .line 528
    .line 529
    new-instance v0, LDj/e;

    .line 530
    .line 531
    invoke-direct {v0}, LDj/e;-><init>()V

    .line 532
    .line 533
    .line 534
    invoke-virtual {v1}, LHi/T;->k()Ljava/util/Collection;

    .line 535
    .line 536
    .line 537
    move-result-object v2

    .line 538
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 539
    .line 540
    .line 541
    move-result-object v2

    .line 542
    :goto_10
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 543
    .line 544
    .line 545
    move-result v3

    .line 546
    if-eqz v3, :cond_1a

    .line 547
    .line 548
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 549
    .line 550
    .line 551
    move-result-object v3

    .line 552
    check-cast v3, LEi/U;

    .line 553
    .line 554
    invoke-interface {v3, v13}, LEi/U;->b(Luj/k0;)LEi/U;

    .line 555
    .line 556
    .line 557
    move-result-object v3

    .line 558
    invoke-virtual {v0, v3}, LDj/e;->add(Ljava/lang/Object;)Z

    .line 559
    .line 560
    .line 561
    goto :goto_10

    .line 562
    :cond_1a
    iput-object v0, v8, LHi/T;->l:Ljava/util/Collection;

    .line 563
    .line 564
    :cond_1b
    invoke-virtual {v1}, LHi/T;->isConst()Z

    .line 565
    .line 566
    .line 567
    move-result v0

    .line 568
    if-eqz v0, :cond_1c

    .line 569
    .line 570
    iget-object v0, v1, LHi/g0;->h:Loi/a;

    .line 571
    .line 572
    if-eqz v0, :cond_1c

    .line 573
    .line 574
    iget-object v1, v1, LHi/g0;->g:Ltj/j;

    .line 575
    .line 576
    invoke-virtual {v8, v1, v0}, LHi/g0;->M0(Ltj/j;Loi/a;)V

    .line 577
    .line 578
    .line 579
    :cond_1c
    return-object v8
.end method
