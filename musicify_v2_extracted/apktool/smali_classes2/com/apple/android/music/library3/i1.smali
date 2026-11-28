.class public final Lcom/apple/android/music/library3/i1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lmh/w;Loi/a;Lz0/n;I)V
    .locals 20

    .line 1
    move-object/from16 v2, p0

    .line 2
    .line 3
    move-object/from16 v5, p1

    .line 4
    .line 5
    move/from16 v7, p3

    .line 6
    .line 7
    const-string v0, "onUpsellButtonClicked"

    .line 8
    .line 9
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v0, 0x267712e

    .line 13
    .line 14
    .line 15
    move-object/from16 v1, p2

    .line 16
    .line 17
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v8

    .line 21
    invoke-virtual {v8, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const/4 v1, 0x4

    .line 26
    const/4 v3, 0x2

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    move v0, v1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move v0, v3

    .line 32
    :goto_0
    or-int/2addr v0, v7

    .line 33
    invoke-virtual {v8, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_1

    .line 38
    .line 39
    const/16 v4, 0x20

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/16 v4, 0x10

    .line 43
    .line 44
    :goto_1
    or-int/2addr v0, v4

    .line 45
    and-int/lit8 v4, v0, 0x13

    .line 46
    .line 47
    const/16 v9, 0x12

    .line 48
    .line 49
    if-ne v4, v9, :cond_3

    .line 50
    .line 51
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-nez v4, :cond_2

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 59
    .line 60
    .line 61
    move-object/from16 v17, v8

    .line 62
    .line 63
    goto/16 :goto_7

    .line 64
    .line 65
    :cond_3
    :goto_2
    sget-object v4, Lja/a1;->a:Lja/a1;

    .line 66
    .line 67
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    invoke-static {}, Lja/a1;->a()LQj/g;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    const/16 v9, 0x30

    .line 75
    .line 76
    const-string v10, ""

    .line 77
    .line 78
    invoke-static {v4, v10, v8, v9}, Lq3/b;->b(LQj/g;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v9

    .line 86
    check-cast v9, Ljava/lang/String;

    .line 87
    .line 88
    const v10, 0x676c95b7

    .line 89
    .line 90
    .line 91
    invoke-virtual {v8, v10}, Lz0/q;->P(I)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v8, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v9

    .line 98
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v10

    .line 102
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    .line 103
    .line 104
    const/4 v12, 0x0

    .line 105
    if-nez v9, :cond_4

    .line 106
    .line 107
    if-ne v10, v11, :cond_6

    .line 108
    .line 109
    :cond_4
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v9

    .line 113
    check-cast v9, Ljava/lang/String;

    .line 114
    .line 115
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 116
    .line 117
    .line 118
    move-result v9

    .line 119
    if-nez v9, :cond_5

    .line 120
    .line 121
    invoke-static {}, Lcom/apple/android/music/utils/i;->s()Lcom/apple/android/music/utils/x;

    .line 122
    .line 123
    .line 124
    move-result-object v9

    .line 125
    sget-object v10, Lcom/apple/android/music/utils/x;->NOT_CIP_ELIGIBLE:Lcom/apple/android/music/utils/x;

    .line 126
    .line 127
    if-ne v9, v10, :cond_5

    .line 128
    .line 129
    const/4 v9, 0x1

    .line 130
    goto :goto_3

    .line 131
    :cond_5
    move v9, v12

    .line 132
    :goto_3
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 133
    .line 134
    .line 135
    move-result-object v9

    .line 136
    invoke-static {v9}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 137
    .line 138
    .line 139
    move-result-object v10

    .line 140
    invoke-virtual {v8, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    :cond_6
    check-cast v10, Lz0/t0;

    .line 144
    .line 145
    invoke-virtual {v8, v12}, Lz0/q;->Y(Z)V

    .line 146
    .line 147
    .line 148
    sget-object v9, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->STOREFRONTID_US:Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;

    .line 149
    .line 150
    invoke-virtual {v9}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->getStoreFrontId()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v9

    .line 154
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 155
    .line 156
    .line 157
    move-result-object v14

    .line 158
    invoke-virtual {v14}, Llb/b;->k()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v14

    .line 162
    invoke-static {v9, v14}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v9

    .line 166
    if-eqz v9, :cond_7

    .line 167
    .line 168
    const v9, 0x7f140621

    .line 169
    .line 170
    .line 171
    goto :goto_4

    .line 172
    :cond_7
    const v9, 0x7f140620

    .line 173
    .line 174
    .line 175
    :goto_4
    invoke-static {v8, v9}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v9

    .line 179
    invoke-static {v8}, LRb/I;->a(Lz0/n;)Z

    .line 180
    .line 181
    .line 182
    move-result v14

    .line 183
    sget-object v15, LO0/i$a;->a:LO0/i$a;

    .line 184
    .line 185
    const/4 v13, 0x0

    .line 186
    if-eqz v2, :cond_8

    .line 187
    .line 188
    const/4 v6, 0x6

    .line 189
    invoke-static {v15, v2, v13, v6}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 190
    .line 191
    .line 192
    move-result-object v15

    .line 193
    :cond_8
    sget-object v6, LSb/v;->a:LSb/v;

    .line 194
    .line 195
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 196
    .line 197
    .line 198
    const/16 v6, 0x186

    .line 199
    .line 200
    invoke-static {v12, v13, v8, v6, v3}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 201
    .line 202
    .line 203
    move-result-object v13

    .line 204
    const v3, 0x676d008c

    .line 205
    .line 206
    .line 207
    invoke-virtual {v8, v3}, Lz0/q;->P(I)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v8, v14}, Lz0/q;->c(Z)Z

    .line 211
    .line 212
    .line 213
    move-result v3

    .line 214
    and-int/lit8 v6, v0, 0xe

    .line 215
    .line 216
    if-ne v6, v1, :cond_9

    .line 217
    .line 218
    const/4 v1, 0x1

    .line 219
    goto :goto_5

    .line 220
    :cond_9
    move v1, v12

    .line 221
    :goto_5
    or-int/2addr v1, v3

    .line 222
    invoke-virtual {v8, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v3

    .line 226
    or-int/2addr v1, v3

    .line 227
    invoke-virtual {v8, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v3

    .line 231
    or-int/2addr v1, v3

    .line 232
    invoke-virtual {v8, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v3

    .line 236
    or-int/2addr v1, v3

    .line 237
    and-int/lit8 v0, v0, 0x70

    .line 238
    .line 239
    const/16 v3, 0x20

    .line 240
    .line 241
    if-ne v0, v3, :cond_a

    .line 242
    .line 243
    const/4 v0, 0x1

    .line 244
    goto :goto_6

    .line 245
    :cond_a
    move v0, v12

    .line 246
    :goto_6
    or-int/2addr v0, v1

    .line 247
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    if-nez v0, :cond_b

    .line 252
    .line 253
    if-ne v1, v11, :cond_c

    .line 254
    .line 255
    :cond_b
    new-instance v0, Lcom/apple/android/music/library3/e1;

    .line 256
    .line 257
    move-object v3, v9

    .line 258
    move-object v6, v10

    .line 259
    move v1, v14

    .line 260
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/library3/e1;-><init>(ZLmh/w;Ljava/lang/String;Lz0/t0;Loi/a;Lz0/t0;)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v8, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 264
    .line 265
    .line 266
    move-object v1, v0

    .line 267
    :cond_c
    move-object/from16 v16, v1

    .line 268
    .line 269
    check-cast v16, Loi/l;

    .line 270
    .line 271
    invoke-virtual {v8, v12}, Lz0/q;->Y(Z)V

    .line 272
    .line 273
    .line 274
    const/4 v14, 0x0

    .line 275
    move-object/from16 v17, v8

    .line 276
    .line 277
    move-object v8, v15

    .line 278
    const/4 v15, 0x0

    .line 279
    const/4 v9, 0x0

    .line 280
    const/4 v11, 0x0

    .line 281
    const/4 v12, 0x0

    .line 282
    move-object v10, v13

    .line 283
    const/4 v13, 0x0

    .line 284
    const/16 v18, 0x0

    .line 285
    .line 286
    const/16 v19, 0x1fa

    .line 287
    .line 288
    invoke-static/range {v8 .. v19}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 289
    .line 290
    .line 291
    :goto_7
    invoke-virtual/range {v17 .. v17}, Lz0/q;->a0()Lz0/S0;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    if-eqz v0, :cond_d

    .line 296
    .line 297
    new-instance v1, LTa/b0;

    .line 298
    .line 299
    invoke-direct {v1, v2, v5, v7}, LTa/b0;-><init>(Lmh/w;Loi/a;I)V

    .line 300
    .line 301
    .line 302
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 303
    .line 304
    :cond_d
    return-void
.end method
