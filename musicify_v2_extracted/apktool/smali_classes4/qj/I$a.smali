.class public final synthetic Lqj/I$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lqj/I;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "a"
.end annotation


# static fields
.field public static final synthetic a:[I

.field public static final synthetic b:[I

.field public static final synthetic c:[I

.field public static final synthetic d:[I


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    invoke-static {}, LYi/j;->values()[LYi/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v0, v0

    .line 6
    new-array v0, v0, [I

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    :try_start_0
    sget-object v2, LYi/j;->FINAL:LYi/j;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    aput v1, v0, v2
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    :catch_0
    const/4 v2, 0x2

    .line 18
    :try_start_1
    sget-object v3, LYi/j;->OPEN:LYi/j;

    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    aput v2, v0, v3
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    .line 25
    .line 26
    :catch_1
    const/4 v3, 0x3

    .line 27
    :try_start_2
    sget-object v4, LYi/j;->ABSTRACT:LYi/j;

    .line 28
    .line 29
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    aput v3, v0, v4
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    .line 34
    .line 35
    :catch_2
    const/4 v4, 0x4

    .line 36
    :try_start_3
    sget-object v5, LYi/j;->SEALED:LYi/j;

    .line 37
    .line 38
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    aput v4, v0, v5
    :try_end_3
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3 .. :try_end_3} :catch_3

    .line 43
    .line 44
    :catch_3
    sput-object v0, Lqj/I$a;->a:[I

    .line 45
    .line 46
    invoke-static {}, LEi/B;->values()[LEi/B;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    array-length v0, v0

    .line 51
    new-array v0, v0, [I

    .line 52
    .line 53
    :try_start_4
    sget-object v5, LEi/B;->FINAL:LEi/B;

    .line 54
    .line 55
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    aput v1, v0, v5
    :try_end_4
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4 .. :try_end_4} :catch_4

    .line 60
    .line 61
    :catch_4
    :try_start_5
    sget-object v5, LEi/B;->OPEN:LEi/B;

    .line 62
    .line 63
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    aput v2, v0, v5
    :try_end_5
    .catch Ljava/lang/NoSuchFieldError; {:try_start_5 .. :try_end_5} :catch_5

    .line 68
    .line 69
    :catch_5
    :try_start_6
    sget-object v5, LEi/B;->ABSTRACT:LEi/B;

    .line 70
    .line 71
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    aput v3, v0, v5
    :try_end_6
    .catch Ljava/lang/NoSuchFieldError; {:try_start_6 .. :try_end_6} :catch_6

    .line 76
    .line 77
    :catch_6
    :try_start_7
    sget-object v5, LEi/B;->SEALED:LEi/B;

    .line 78
    .line 79
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    aput v4, v0, v5
    :try_end_7
    .catch Ljava/lang/NoSuchFieldError; {:try_start_7 .. :try_end_7} :catch_7

    .line 84
    .line 85
    :catch_7
    invoke-static {}, LYi/w;->values()[LYi/w;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    array-length v0, v0

    .line 90
    new-array v0, v0, [I

    .line 91
    .line 92
    :try_start_8
    sget-object v5, LYi/w;->INTERNAL:LYi/w;

    .line 93
    .line 94
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    aput v1, v0, v5
    :try_end_8
    .catch Ljava/lang/NoSuchFieldError; {:try_start_8 .. :try_end_8} :catch_8

    .line 99
    .line 100
    :catch_8
    :try_start_9
    sget-object v5, LYi/w;->PRIVATE:LYi/w;

    .line 101
    .line 102
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    aput v2, v0, v5
    :try_end_9
    .catch Ljava/lang/NoSuchFieldError; {:try_start_9 .. :try_end_9} :catch_9

    .line 107
    .line 108
    :catch_9
    :try_start_a
    sget-object v5, LYi/w;->PRIVATE_TO_THIS:LYi/w;

    .line 109
    .line 110
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    aput v3, v0, v5
    :try_end_a
    .catch Ljava/lang/NoSuchFieldError; {:try_start_a .. :try_end_a} :catch_a

    .line 115
    .line 116
    :catch_a
    :try_start_b
    sget-object v5, LYi/w;->PROTECTED:LYi/w;

    .line 117
    .line 118
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 119
    .line 120
    .line 121
    move-result v5

    .line 122
    aput v4, v0, v5
    :try_end_b
    .catch Ljava/lang/NoSuchFieldError; {:try_start_b .. :try_end_b} :catch_b

    .line 123
    .line 124
    :catch_b
    const/4 v5, 0x5

    .line 125
    :try_start_c
    sget-object v6, LYi/w;->PUBLIC:LYi/w;

    .line 126
    .line 127
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 128
    .line 129
    .line 130
    move-result v6

    .line 131
    aput v5, v0, v6
    :try_end_c
    .catch Ljava/lang/NoSuchFieldError; {:try_start_c .. :try_end_c} :catch_c

    .line 132
    .line 133
    :catch_c
    const/4 v6, 0x6

    .line 134
    :try_start_d
    sget-object v7, LYi/w;->LOCAL:LYi/w;

    .line 135
    .line 136
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 137
    .line 138
    .line 139
    move-result v7

    .line 140
    aput v6, v0, v7
    :try_end_d
    .catch Ljava/lang/NoSuchFieldError; {:try_start_d .. :try_end_d} :catch_d

    .line 141
    .line 142
    :catch_d
    invoke-static {}, LYi/b$c;->values()[LYi/b$c;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    array-length v0, v0

    .line 147
    new-array v0, v0, [I

    .line 148
    .line 149
    :try_start_e
    sget-object v7, LYi/b$c;->CLASS:LYi/b$c;

    .line 150
    .line 151
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 152
    .line 153
    .line 154
    move-result v7

    .line 155
    aput v1, v0, v7
    :try_end_e
    .catch Ljava/lang/NoSuchFieldError; {:try_start_e .. :try_end_e} :catch_e

    .line 156
    .line 157
    :catch_e
    :try_start_f
    sget-object v7, LYi/b$c;->INTERFACE:LYi/b$c;

    .line 158
    .line 159
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 160
    .line 161
    .line 162
    move-result v7

    .line 163
    aput v2, v0, v7
    :try_end_f
    .catch Ljava/lang/NoSuchFieldError; {:try_start_f .. :try_end_f} :catch_f

    .line 164
    .line 165
    :catch_f
    :try_start_10
    sget-object v7, LYi/b$c;->ENUM_CLASS:LYi/b$c;

    .line 166
    .line 167
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 168
    .line 169
    .line 170
    move-result v7

    .line 171
    aput v3, v0, v7
    :try_end_10
    .catch Ljava/lang/NoSuchFieldError; {:try_start_10 .. :try_end_10} :catch_10

    .line 172
    .line 173
    :catch_10
    :try_start_11
    sget-object v7, LYi/b$c;->ENUM_ENTRY:LYi/b$c;

    .line 174
    .line 175
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 176
    .line 177
    .line 178
    move-result v7

    .line 179
    aput v4, v0, v7
    :try_end_11
    .catch Ljava/lang/NoSuchFieldError; {:try_start_11 .. :try_end_11} :catch_11

    .line 180
    .line 181
    :catch_11
    :try_start_12
    sget-object v7, LYi/b$c;->ANNOTATION_CLASS:LYi/b$c;

    .line 182
    .line 183
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 184
    .line 185
    .line 186
    move-result v7

    .line 187
    aput v5, v0, v7
    :try_end_12
    .catch Ljava/lang/NoSuchFieldError; {:try_start_12 .. :try_end_12} :catch_12

    .line 188
    .line 189
    :catch_12
    :try_start_13
    sget-object v7, LYi/b$c;->OBJECT:LYi/b$c;

    .line 190
    .line 191
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 192
    .line 193
    .line 194
    move-result v7

    .line 195
    aput v6, v0, v7
    :try_end_13
    .catch Ljava/lang/NoSuchFieldError; {:try_start_13 .. :try_end_13} :catch_13

    .line 196
    .line 197
    :catch_13
    :try_start_14
    sget-object v7, LYi/b$c;->COMPANION_OBJECT:LYi/b$c;

    .line 198
    .line 199
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 200
    .line 201
    .line 202
    move-result v7

    .line 203
    const/4 v8, 0x7

    .line 204
    aput v8, v0, v7
    :try_end_14
    .catch Ljava/lang/NoSuchFieldError; {:try_start_14 .. :try_end_14} :catch_14

    .line 205
    .line 206
    :catch_14
    sput-object v0, Lqj/I$a;->b:[I

    .line 207
    .line 208
    invoke-static {}, LEi/f;->values()[LEi/f;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    array-length v0, v0

    .line 213
    new-array v0, v0, [I

    .line 214
    .line 215
    :try_start_15
    sget-object v7, LEi/f;->CLASS:LEi/f;

    .line 216
    .line 217
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 218
    .line 219
    .line 220
    move-result v7

    .line 221
    aput v1, v0, v7
    :try_end_15
    .catch Ljava/lang/NoSuchFieldError; {:try_start_15 .. :try_end_15} :catch_15

    .line 222
    .line 223
    :catch_15
    :try_start_16
    sget-object v7, LEi/f;->INTERFACE:LEi/f;

    .line 224
    .line 225
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 226
    .line 227
    .line 228
    move-result v7

    .line 229
    aput v2, v0, v7
    :try_end_16
    .catch Ljava/lang/NoSuchFieldError; {:try_start_16 .. :try_end_16} :catch_16

    .line 230
    .line 231
    :catch_16
    :try_start_17
    sget-object v7, LEi/f;->ENUM_CLASS:LEi/f;

    .line 232
    .line 233
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 234
    .line 235
    .line 236
    move-result v7

    .line 237
    aput v3, v0, v7
    :try_end_17
    .catch Ljava/lang/NoSuchFieldError; {:try_start_17 .. :try_end_17} :catch_17

    .line 238
    .line 239
    :catch_17
    :try_start_18
    sget-object v7, LEi/f;->ENUM_ENTRY:LEi/f;

    .line 240
    .line 241
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 242
    .line 243
    .line 244
    move-result v7

    .line 245
    aput v4, v0, v7
    :try_end_18
    .catch Ljava/lang/NoSuchFieldError; {:try_start_18 .. :try_end_18} :catch_18

    .line 246
    .line 247
    :catch_18
    :try_start_19
    sget-object v7, LEi/f;->ANNOTATION_CLASS:LEi/f;

    .line 248
    .line 249
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 250
    .line 251
    .line 252
    move-result v7

    .line 253
    aput v5, v0, v7
    :try_end_19
    .catch Ljava/lang/NoSuchFieldError; {:try_start_19 .. :try_end_19} :catch_19

    .line 254
    .line 255
    :catch_19
    :try_start_1a
    sget-object v5, LEi/f;->OBJECT:LEi/f;

    .line 256
    .line 257
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 258
    .line 259
    .line 260
    move-result v5

    .line 261
    aput v6, v0, v5
    :try_end_1a
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1a .. :try_end_1a} :catch_1a

    .line 262
    .line 263
    :catch_1a
    invoke-static {}, LYi/r$c;->values()[LYi/r$c;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    array-length v0, v0

    .line 268
    new-array v0, v0, [I

    .line 269
    .line 270
    :try_start_1b
    sget-object v5, LYi/r$c;->IN:LYi/r$c;

    .line 271
    .line 272
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 273
    .line 274
    .line 275
    move-result v5

    .line 276
    aput v1, v0, v5
    :try_end_1b
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1b .. :try_end_1b} :catch_1b

    .line 277
    .line 278
    :catch_1b
    :try_start_1c
    sget-object v5, LYi/r$c;->OUT:LYi/r$c;

    .line 279
    .line 280
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 281
    .line 282
    .line 283
    move-result v5

    .line 284
    aput v2, v0, v5
    :try_end_1c
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1c .. :try_end_1c} :catch_1c

    .line 285
    .line 286
    :catch_1c
    :try_start_1d
    sget-object v5, LYi/r$c;->INV:LYi/r$c;

    .line 287
    .line 288
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 289
    .line 290
    .line 291
    move-result v5

    .line 292
    aput v3, v0, v5
    :try_end_1d
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1d .. :try_end_1d} :catch_1d

    .line 293
    .line 294
    :catch_1d
    sput-object v0, Lqj/I$a;->c:[I

    .line 295
    .line 296
    invoke-static {}, LYi/p$b$c;->values()[LYi/p$b$c;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    array-length v0, v0

    .line 301
    new-array v0, v0, [I

    .line 302
    .line 303
    :try_start_1e
    sget-object v5, LYi/p$b$c;->IN:LYi/p$b$c;

    .line 304
    .line 305
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 306
    .line 307
    .line 308
    move-result v5

    .line 309
    aput v1, v0, v5
    :try_end_1e
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1e .. :try_end_1e} :catch_1e

    .line 310
    .line 311
    :catch_1e
    :try_start_1f
    sget-object v5, LYi/p$b$c;->OUT:LYi/p$b$c;

    .line 312
    .line 313
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 314
    .line 315
    .line 316
    move-result v5

    .line 317
    aput v2, v0, v5
    :try_end_1f
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1f .. :try_end_1f} :catch_1f

    .line 318
    .line 319
    :catch_1f
    :try_start_20
    sget-object v5, LYi/p$b$c;->INV:LYi/p$b$c;

    .line 320
    .line 321
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 322
    .line 323
    .line 324
    move-result v5

    .line 325
    aput v3, v0, v5
    :try_end_20
    .catch Ljava/lang/NoSuchFieldError; {:try_start_20 .. :try_end_20} :catch_20

    .line 326
    .line 327
    :catch_20
    :try_start_21
    sget-object v5, LYi/p$b$c;->STAR:LYi/p$b$c;

    .line 328
    .line 329
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 330
    .line 331
    .line 332
    move-result v5

    .line 333
    aput v4, v0, v5
    :try_end_21
    .catch Ljava/lang/NoSuchFieldError; {:try_start_21 .. :try_end_21} :catch_21

    .line 334
    .line 335
    :catch_21
    sput-object v0, Lqj/I$a;->d:[I

    .line 336
    .line 337
    invoke-static {}, Luj/p0;->values()[Luj/p0;

    .line 338
    .line 339
    .line 340
    move-result-object v0

    .line 341
    array-length v0, v0

    .line 342
    new-array v0, v0, [I

    .line 343
    .line 344
    :try_start_22
    sget-object v4, Luj/p0;->IN_VARIANCE:Luj/p0;

    .line 345
    .line 346
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 347
    .line 348
    .line 349
    move-result v4

    .line 350
    aput v1, v0, v4
    :try_end_22
    .catch Ljava/lang/NoSuchFieldError; {:try_start_22 .. :try_end_22} :catch_22

    .line 351
    .line 352
    :catch_22
    :try_start_23
    sget-object v1, Luj/p0;->OUT_VARIANCE:Luj/p0;

    .line 353
    .line 354
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 355
    .line 356
    .line 357
    move-result v1

    .line 358
    aput v2, v0, v1
    :try_end_23
    .catch Ljava/lang/NoSuchFieldError; {:try_start_23 .. :try_end_23} :catch_23

    .line 359
    .line 360
    :catch_23
    :try_start_24
    sget-object v1, Luj/p0;->INVARIANT:Luj/p0;

    .line 361
    .line 362
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 363
    .line 364
    .line 365
    move-result v1

    .line 366
    aput v3, v0, v1
    :try_end_24
    .catch Ljava/lang/NoSuchFieldError; {:try_start_24 .. :try_end_24} :catch_24

    .line 367
    .line 368
    :catch_24
    return-void
.end method
