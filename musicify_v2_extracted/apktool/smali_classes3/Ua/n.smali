.class public final synthetic LUa/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LTa/m0;

.field public final synthetic b:LUa/A;

.field public final synthetic c:LI/c;


# direct methods
.method public synthetic constructor <init>(LTa/m0;LUa/A;LI/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LUa/n;->a:LTa/m0;

    .line 5
    .line 6
    iput-object p2, p0, LUa/n;->b:LUa/A;

    .line 7
    .line 8
    iput-object p3, p0, LUa/n;->c:LI/c;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS0/f;

    .line 6
    .line 7
    const-string v2, "$this$drawWithCache"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v2, v1, LS0/f;->a:LS0/b;

    .line 13
    .line 14
    invoke-interface {v2}, LS0/b;->c()J

    .line 15
    .line 16
    .line 17
    move-result-wide v2

    .line 18
    const-wide v4, 0xffffffffL

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    and-long/2addr v2, v4

    .line 24
    long-to-int v2, v2

    .line 25
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    iget-object v3, v1, LS0/f;->a:LS0/b;

    .line 30
    .line 31
    invoke-interface {v3}, LS0/b;->c()J

    .line 32
    .line 33
    .line 34
    move-result-wide v6

    .line 35
    const/16 v3, 0x20

    .line 36
    .line 37
    shr-long/2addr v6, v3

    .line 38
    long-to-int v6, v6

    .line 39
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    const/high16 v7, 0x40000000    # 2.0f

    .line 44
    .line 45
    div-float v8, v6, v7

    .line 46
    .line 47
    div-float v7, v2, v7

    .line 48
    .line 49
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 50
    .line 51
    .line 52
    move-result v8

    .line 53
    int-to-long v8, v8

    .line 54
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    int-to-long v10, v7

    .line 59
    shl-long v7, v8, v3

    .line 60
    .line 61
    and-long v3, v10, v4

    .line 62
    .line 63
    or-long v13, v7, v3

    .line 64
    .line 65
    new-instance v15, Lkotlin/Pair;

    .line 66
    .line 67
    const v3, -0x4270a3d7    # -0.07f

    .line 68
    .line 69
    .line 70
    mul-float/2addr v3, v6

    .line 71
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    const v5, -0x41666666    # -0.3f

    .line 76
    .line 77
    .line 78
    mul-float/2addr v5, v2

    .line 79
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    invoke-direct {v15, v4, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    new-instance v4, Lkotlin/Pair;

    .line 87
    .line 88
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    invoke-direct {v4, v3, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    new-instance v3, Lkotlin/Pair;

    .line 100
    .line 101
    const v5, -0x421eb852    # -0.11f

    .line 102
    .line 103
    .line 104
    mul-float/2addr v5, v6

    .line 105
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    const v7, -0x4128f5c3    # -0.42f

    .line 110
    .line 111
    .line 112
    mul-float/2addr v7, v2

    .line 113
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    invoke-direct {v3, v5, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    new-instance v5, Lkotlin/Pair;

    .line 121
    .line 122
    const v7, 0x3c23d70a    # 0.01f

    .line 123
    .line 124
    .line 125
    mul-float/2addr v7, v6

    .line 126
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 127
    .line 128
    .line 129
    move-result-object v8

    .line 130
    const v9, -0x41147ae1    # -0.46f

    .line 131
    .line 132
    .line 133
    mul-float/2addr v9, v2

    .line 134
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 135
    .line 136
    .line 137
    move-result-object v9

    .line 138
    invoke-direct {v5, v8, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    new-instance v8, Lkotlin/Pair;

    .line 142
    .line 143
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 144
    .line 145
    .line 146
    move-result-object v7

    .line 147
    const v9, -0x4119999a    # -0.45f

    .line 148
    .line 149
    .line 150
    mul-float/2addr v9, v2

    .line 151
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 152
    .line 153
    .line 154
    move-result-object v9

    .line 155
    invoke-direct {v8, v7, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    new-instance v7, Lkotlin/Pair;

    .line 159
    .line 160
    const v9, 0x3c9374bc    # 0.018f

    .line 161
    .line 162
    .line 163
    mul-float/2addr v9, v6

    .line 164
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 165
    .line 166
    .line 167
    move-result-object v9

    .line 168
    const v10, -0x412e147b    # -0.41f

    .line 169
    .line 170
    .line 171
    mul-float/2addr v10, v2

    .line 172
    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 173
    .line 174
    .line 175
    move-result-object v10

    .line 176
    invoke-direct {v7, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    new-instance v9, Lkotlin/Pair;

    .line 180
    .line 181
    const v10, -0x40533333    # -1.35f

    .line 182
    .line 183
    .line 184
    mul-float/2addr v10, v6

    .line 185
    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 186
    .line 187
    .line 188
    move-result-object v11

    .line 189
    const/16 p1, 0x0

    .line 190
    .line 191
    invoke-static/range {p1 .. p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 192
    .line 193
    .line 194
    move-result-object v12

    .line 195
    invoke-direct {v9, v11, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    new-instance v11, Lkotlin/Pair;

    .line 199
    .line 200
    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 201
    .line 202
    .line 203
    move-result-object v10

    .line 204
    invoke-static/range {p1 .. p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 205
    .line 206
    .line 207
    move-result-object v12

    .line 208
    invoke-direct {v11, v10, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    new-instance v10, Lkotlin/Pair;

    .line 212
    .line 213
    const v12, 0x3ecccccd    # 0.4f

    .line 214
    .line 215
    .line 216
    mul-float/2addr v12, v6

    .line 217
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 218
    .line 219
    .line 220
    move-result-object v12

    .line 221
    const v16, -0x40f0a3d7    # -0.56f

    .line 222
    .line 223
    .line 224
    mul-float v16, v16, v2

    .line 225
    .line 226
    move/from16 p1, v2

    .line 227
    .line 228
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    invoke-direct {v10, v12, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    new-instance v2, Lkotlin/Pair;

    .line 236
    .line 237
    const v12, -0x41333333    # -0.4f

    .line 238
    .line 239
    .line 240
    mul-float/2addr v12, v6

    .line 241
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 242
    .line 243
    .line 244
    move-result-object v12

    .line 245
    const v16, -0x40cccccd    # -0.7f

    .line 246
    .line 247
    .line 248
    mul-float v16, v16, p1

    .line 249
    .line 250
    move-object/from16 v17, v3

    .line 251
    .line 252
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 253
    .line 254
    .line 255
    move-result-object v3

    .line 256
    invoke-direct {v2, v12, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    new-instance v3, Lkotlin/Pair;

    .line 260
    .line 261
    const v12, 0x3f733333    # 0.95f

    .line 262
    .line 263
    .line 264
    mul-float/2addr v6, v12

    .line 265
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 266
    .line 267
    .line 268
    move-result-object v6

    .line 269
    const/high16 v12, -0x40800000    # -1.0f

    .line 270
    .line 271
    mul-float v12, v12, p1

    .line 272
    .line 273
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 274
    .line 275
    .line 276
    move-result-object v12

    .line 277
    invoke-direct {v3, v6, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    move-object/from16 v21, v9

    .line 281
    .line 282
    new-instance v9, LUa/r;

    .line 283
    .line 284
    move-object/from16 v22, v11

    .line 285
    .line 286
    iget-object v11, v0, LUa/n;->b:LUa/A;

    .line 287
    .line 288
    iget-object v12, v0, LUa/n;->c:LI/c;

    .line 289
    .line 290
    iget-object v0, v0, LUa/n;->a:LTa/m0;

    .line 291
    .line 292
    move-object/from16 v24, v2

    .line 293
    .line 294
    move-object/from16 v25, v3

    .line 295
    .line 296
    move-object/from16 v16, v4

    .line 297
    .line 298
    move-object/from16 v18, v5

    .line 299
    .line 300
    move-object/from16 v20, v7

    .line 301
    .line 302
    move-object/from16 v19, v8

    .line 303
    .line 304
    move-object/from16 v23, v10

    .line 305
    .line 306
    move-object v10, v0

    .line 307
    invoke-direct/range {v9 .. v25}, LUa/r;-><init>(LTa/m0;LUa/A;LI/c;JLkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v1, v9}, LS0/f;->d(Loi/l;)Llh/f;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    return-object v0
.end method
