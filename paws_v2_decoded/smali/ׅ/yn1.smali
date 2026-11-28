.class public abstract Lׅ/yn1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/iz;


# static fields
.field public static final A:[I

.field public static B:Ljava/lang/reflect/Method;

.field public static final X:Lׅ/sh0;

.field public static x:I

.field public static final y:Ljava/lang/Object;

.field public static final А:[I

.field public static В:Ljava/lang/Class;

.field public static К:Ljava/lang/Boolean;

.field public static final Х:Lׅ/uy;

.field public static final у:Lׅ/ra0;

.field public static final х:Lׅ/fb0;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Lׅ/yn1;->А:[I

    .line 9
    .line 10
    const/4 v0, 0x6

    .line 11
    new-array v0, v0, [I

    .line 12
    .line 13
    fill-array-data v0, :array_1

    .line 14
    .line 15
    .line 16
    sput-object v0, Lׅ/yn1;->A:[I

    .line 17
    .line 18
    new-instance v0, Lׅ/fb0;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lׅ/yn1;->х:Lׅ/fb0;

    .line 24
    .line 25
    new-instance v0, Lׅ/uy;

    .line 26
    .line 27
    const-string v1, "NULL"

    .line 28
    .line 29
    const/4 v2, 0x2

    .line 30
    invoke-direct {v0, v1, v2}, Lׅ/uy;-><init>(Ljava/lang/String;I)V

    .line 31
    .line 32
    .line 33
    sput-object v0, Lׅ/yn1;->Х:Lׅ/uy;

    .line 34
    .line 35
    new-instance v0, Lׅ/sh0;

    .line 36
    .line 37
    invoke-direct {v0, v2}, Lׅ/sh0;-><init>(I)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lׅ/yn1;->X:Lׅ/sh0;

    .line 41
    .line 42
    new-instance v0, Ljava/lang/Object;

    .line 43
    .line 44
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lׅ/yn1;->y:Ljava/lang/Object;

    .line 48
    .line 49
    new-instance v0, Lׅ/ra0;

    .line 50
    .line 51
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 52
    .line 53
    .line 54
    sput-object v0, Lׅ/yn1;->у:Lׅ/ra0;

    .line 55
    .line 56
    return-void

    .line 57
    :array_0
    .array-data 4
        0xac44
        0x1
        0xbb80
        0x2
        0x15888
        0x4
        0x17700
        0x8
        0x2b110
        0x10
        0x2ee00
        0x20
    .end array-data

    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    :array_1
    .array-data 4
        0x10
        0x1
        0x18
        0x2
        0x20
        0x4
    .end array-data
.end method

.method public static final A(Lׅ/s51;FZILׅ/aj0;ZZ)V
    .locals 5

    .line 1
    invoke-virtual {p0, p3}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz p6, :cond_1

    .line 8
    .line 9
    if-nez p3, :cond_0

    .line 10
    .line 11
    const/4 p3, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p3, 0x0

    .line 14
    :goto_0
    invoke-virtual {p0, p3}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    const/4 p3, 0x0

    .line 20
    :goto_1
    if-eqz v0, :cond_10

    .line 21
    .line 22
    invoke-virtual {v0}, Lׅ/bj0;->A()Z

    .line 23
    .line 24
    .line 25
    move-result p6

    .line 26
    if-nez p6, :cond_10

    .line 27
    .line 28
    iget-object p6, p0, Lׅ/s51;->A:Landroid/view/View;

    .line 29
    .line 30
    if-eqz p6, :cond_10

    .line 31
    .line 32
    if-eqz p5, :cond_2

    .line 33
    .line 34
    move v3, p1

    .line 35
    goto :goto_2

    .line 36
    :cond_2
    const/high16 v3, 0x3f800000    # 1.0f

    .line 37
    .line 38
    sub-float/2addr v3, p1

    .line 39
    :goto_2
    if-eqz p3, :cond_6

    .line 40
    .line 41
    invoke-virtual {p3}, Lׅ/bj0;->A()Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-nez v4, :cond_6

    .line 46
    .line 47
    instance-of p0, p6, Lׅ/ch0;

    .line 48
    .line 49
    if-eqz p0, :cond_5

    .line 50
    .line 51
    iget p0, v0, Lׅ/bj0;->х:I

    .line 52
    .line 53
    iget p2, p3, Lׅ/bj0;->х:I

    .line 54
    .line 55
    if-eq p0, p2, :cond_5

    .line 56
    .line 57
    move-object p4, p6

    .line 58
    check-cast p4, Lׅ/ch0;

    .line 59
    .line 60
    if-eqz p5, :cond_3

    .line 61
    .line 62
    invoke-interface {p4}, Lׅ/ch0;->R()I

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    if-eq p0, p2, :cond_4

    .line 67
    .line 68
    invoke-virtual {p3}, Lׅ/bj0;->Р()I

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    invoke-virtual {p3}, Lׅ/bj0;->B()I

    .line 73
    .line 74
    .line 75
    move-result p5

    .line 76
    invoke-interface {p4, p2, p0, p5}, Lׅ/ch0;->H0(III)V

    .line 77
    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_3
    invoke-interface {p4}, Lׅ/ch0;->R()I

    .line 81
    .line 82
    .line 83
    move-result p2

    .line 84
    if-eq p2, p0, :cond_4

    .line 85
    .line 86
    invoke-virtual {v0}, Lׅ/bj0;->Р()I

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    invoke-virtual {v0}, Lׅ/bj0;->B()I

    .line 91
    .line 92
    .line 93
    move-result p5

    .line 94
    invoke-interface {p4, p0, p2, p5}, Lׅ/ch0;->H0(III)V

    .line 95
    .line 96
    .line 97
    :cond_4
    :goto_3
    invoke-interface {p4, p1}, Lׅ/ch0;->о(F)V

    .line 98
    .line 99
    .line 100
    iget p0, v0, Lׅ/bj0;->K:I

    .line 101
    .line 102
    and-int/lit16 p0, p0, -0x81

    .line 103
    .line 104
    iput p0, v0, Lׅ/bj0;->K:I

    .line 105
    .line 106
    goto :goto_4

    .line 107
    :cond_5
    const/4 v1, 0x0

    .line 108
    :goto_4
    invoke-virtual {v0}, Lׅ/bj0;->Р()I

    .line 109
    .line 110
    .line 111
    move-result p0

    .line 112
    invoke-virtual {p3}, Lׅ/bj0;->Р()I

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    invoke-static {p0, p1, v3}, Lcom/maxmpz/utils/Utils;->X(IIF)I

    .line 117
    .line 118
    .line 119
    move-result p0

    .line 120
    invoke-virtual {v0}, Lׅ/bj0;->B()I

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    invoke-virtual {p3}, Lׅ/bj0;->B()I

    .line 125
    .line 126
    .line 127
    move-result p2

    .line 128
    invoke-static {p1, p2, v3}, Lcom/maxmpz/utils/Utils;->X(IIF)I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    invoke-static {p0, p1, p6, v1}, Lׅ/yn1;->n(IILandroid/view/View;Z)V

    .line 133
    .line 134
    .line 135
    iget p0, v0, Lׅ/bj0;->B:I

    .line 136
    .line 137
    iget p1, p3, Lׅ/bj0;->B:I

    .line 138
    .line 139
    invoke-static {p0, p1, v3}, Lcom/maxmpz/utils/Utils;->X(IIF)I

    .line 140
    .line 141
    .line 142
    move-result p0

    .line 143
    iget p1, v0, Lׅ/bj0;->В:I

    .line 144
    .line 145
    iget p2, p3, Lׅ/bj0;->В:I

    .line 146
    .line 147
    invoke-static {p1, p2, v3}, Lcom/maxmpz/utils/Utils;->X(IIF)I

    .line 148
    .line 149
    .line 150
    move-result p1

    .line 151
    int-to-float p0, p0

    .line 152
    invoke-virtual {p6, p0}, Landroid/view/View;->setTranslationY(F)V

    .line 153
    .line 154
    .line 155
    int-to-float p0, p1

    .line 156
    invoke-virtual {p6, p0}, Landroid/view/View;->setTranslationX(F)V

    .line 157
    .line 158
    .line 159
    iget p0, v0, Lׅ/bj0;->Х:F

    .line 160
    .line 161
    iget p1, p3, Lׅ/bj0;->Х:F

    .line 162
    .line 163
    invoke-static {v3, p0, p1}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 164
    .line 165
    .line 166
    move-result p0

    .line 167
    invoke-virtual {p6, p0}, Landroid/view/View;->setScaleX(F)V

    .line 168
    .line 169
    .line 170
    iget p0, v0, Lׅ/bj0;->X:F

    .line 171
    .line 172
    iget p1, p3, Lׅ/bj0;->X:F

    .line 173
    .line 174
    invoke-static {v3, p0, p1}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 175
    .line 176
    .line 177
    move-result p0

    .line 178
    invoke-virtual {p6, p0}, Landroid/view/View;->setScaleY(F)V

    .line 179
    .line 180
    .line 181
    iget p0, v0, Lׅ/bj0;->x:F

    .line 182
    .line 183
    iget p1, p3, Lׅ/bj0;->x:F

    .line 184
    .line 185
    invoke-static {v3, p0, p1}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 186
    .line 187
    .line 188
    move-result p0

    .line 189
    invoke-virtual {p6, p0}, Landroid/view/View;->setRotation(F)V

    .line 190
    .line 191
    .line 192
    iget p0, v0, Lׅ/bj0;->y:F

    .line 193
    .line 194
    iget p1, p3, Lׅ/bj0;->y:F

    .line 195
    .line 196
    invoke-static {v3, p0, p1}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 197
    .line 198
    .line 199
    move-result p0

    .line 200
    invoke-virtual {p6, p0}, Landroid/view/View;->setRotationX(F)V

    .line 201
    .line 202
    .line 203
    iget p0, v0, Lׅ/bj0;->у:F

    .line 204
    .line 205
    iget p1, p3, Lׅ/bj0;->у:F

    .line 206
    .line 207
    invoke-static {v3, p0, p1}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 208
    .line 209
    .line 210
    move-result p0

    .line 211
    invoke-virtual {p6, p0}, Landroid/view/View;->setRotationY(F)V

    .line 212
    .line 213
    .line 214
    iget p0, v0, Lׅ/bj0;->К:F

    .line 215
    .line 216
    iget p1, p3, Lׅ/bj0;->К:F

    .line 217
    .line 218
    invoke-static {v3, p0, p1}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 219
    .line 220
    .line 221
    move-result p0

    .line 222
    invoke-virtual {p6, p0}, Landroid/view/View;->setAlpha(F)V

    .line 223
    .line 224
    .line 225
    return-void

    .line 226
    :cond_6
    if-ne p5, p2, :cond_7

    .line 227
    .line 228
    goto :goto_5

    .line 229
    :cond_7
    const/4 v1, 0x0

    .line 230
    :goto_5
    invoke-virtual {p4, v0, p0, v3, v1}, Lׅ/aj0;->j(Lׅ/bj0;Lׅ/s51;FZ)V

    .line 231
    .line 232
    .line 233
    iget p0, v0, Lׅ/bj0;->K:I

    .line 234
    .line 235
    and-int/lit16 p1, p0, 0x80

    .line 236
    .line 237
    if-eqz p1, :cond_8

    .line 238
    .line 239
    instance-of p1, p6, Lׅ/ch0;

    .line 240
    .line 241
    if-eqz p1, :cond_8

    .line 242
    .line 243
    move-object p1, p6

    .line 244
    check-cast p1, Lׅ/ch0;

    .line 245
    .line 246
    iget p2, v0, Lׅ/bj0;->х:I

    .line 247
    .line 248
    invoke-virtual {v0}, Lׅ/bj0;->Р()I

    .line 249
    .line 250
    .line 251
    move-result p3

    .line 252
    invoke-virtual {v0}, Lׅ/bj0;->B()I

    .line 253
    .line 254
    .line 255
    move-result p4

    .line 256
    invoke-interface {p1, p2, p3, p4}, Lׅ/ch0;->T0(III)Z

    .line 257
    .line 258
    .line 259
    :cond_8
    and-int/lit8 p1, p0, 0x40

    .line 260
    .line 261
    if-eqz p1, :cond_9

    .line 262
    .line 263
    invoke-virtual {v0}, Lׅ/bj0;->Р()I

    .line 264
    .line 265
    .line 266
    move-result p1

    .line 267
    invoke-virtual {v0}, Lׅ/bj0;->B()I

    .line 268
    .line 269
    .line 270
    move-result p2

    .line 271
    invoke-static {p1, p2, p6, v2}, Lׅ/yn1;->n(IILandroid/view/View;Z)V

    .line 272
    .line 273
    .line 274
    :cond_9
    iget p1, v0, Lׅ/bj0;->В:I

    .line 275
    .line 276
    int-to-float p1, p1

    .line 277
    invoke-virtual {p6, p1}, Landroid/view/View;->setTranslationX(F)V

    .line 278
    .line 279
    .line 280
    iget p1, v0, Lׅ/bj0;->B:I

    .line 281
    .line 282
    int-to-float p1, p1

    .line 283
    invoke-virtual {p6, p1}, Landroid/view/View;->setTranslationY(F)V

    .line 284
    .line 285
    .line 286
    and-int/lit8 p1, p0, 0x1

    .line 287
    .line 288
    if-eqz p1, :cond_a

    .line 289
    .line 290
    iget p1, v0, Lׅ/bj0;->Х:F

    .line 291
    .line 292
    invoke-virtual {p6, p1}, Landroid/view/View;->setScaleX(F)V

    .line 293
    .line 294
    .line 295
    :cond_a
    and-int/lit8 p1, p0, 0x2

    .line 296
    .line 297
    if-eqz p1, :cond_b

    .line 298
    .line 299
    iget p1, v0, Lׅ/bj0;->X:F

    .line 300
    .line 301
    invoke-virtual {p6, p1}, Landroid/view/View;->setScaleY(F)V

    .line 302
    .line 303
    .line 304
    :cond_b
    and-int/lit8 p1, p0, 0x4

    .line 305
    .line 306
    if-eqz p1, :cond_c

    .line 307
    .line 308
    iget p1, v0, Lׅ/bj0;->x:F

    .line 309
    .line 310
    invoke-virtual {p6, p1}, Landroid/view/View;->setRotation(F)V

    .line 311
    .line 312
    .line 313
    :cond_c
    and-int/lit8 p1, p0, 0x8

    .line 314
    .line 315
    if-eqz p1, :cond_d

    .line 316
    .line 317
    iget p1, v0, Lׅ/bj0;->y:F

    .line 318
    .line 319
    invoke-virtual {p6, p1}, Landroid/view/View;->setRotationX(F)V

    .line 320
    .line 321
    .line 322
    :cond_d
    and-int/lit8 p1, p0, 0x10

    .line 323
    .line 324
    if-eqz p1, :cond_e

    .line 325
    .line 326
    iget p1, v0, Lׅ/bj0;->у:F

    .line 327
    .line 328
    invoke-virtual {p6, p1}, Landroid/view/View;->setRotationY(F)V

    .line 329
    .line 330
    .line 331
    :cond_e
    and-int/lit8 p0, p0, 0x20

    .line 332
    .line 333
    if-eqz p0, :cond_f

    .line 334
    .line 335
    iget p0, v0, Lׅ/bj0;->К:F

    .line 336
    .line 337
    invoke-virtual {p6, p0}, Landroid/view/View;->setAlpha(F)V

    .line 338
    .line 339
    .line 340
    :cond_f
    iput v2, v0, Lׅ/bj0;->K:I

    .line 341
    .line 342
    :cond_10
    return-void
.end method

.method public static final B(Lׅ/rt;Z)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/rt;->х:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p1, Lׅ/d82;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p1, Lׅ/d82;->x:[Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p1, [Lׅ/s51;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Lׅ/mr;->А([Lׅ/s51;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object p0, p0, Lׅ/rt;->X:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Lׅ/aj0;

    .line 21
    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Lׅ/aj0;->e()[Lׅ/s51;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    invoke-static {p0}, Lׅ/mr;->А([Lׅ/s51;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method public static final C(Lׅ/rt;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/rt;->х:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/d82;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/d82;->x:[Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, [Lׅ/s51;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {v0}, Lׅ/mr;->k([Lׅ/s51;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object p0, p0, Lׅ/rt;->X:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, Lׅ/aj0;

    .line 19
    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Lׅ/aj0;->e()[Lׅ/s51;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    invoke-static {p0}, Lׅ/mr;->k([Lׅ/s51;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public static final K(I)I
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    packed-switch p0, :pswitch_data_1

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    goto :goto_0

    .line 11
    :pswitch_0
    const/4 p0, 0x3

    .line 12
    goto :goto_0

    .line 13
    :pswitch_1
    const/16 p0, 0x8

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :pswitch_2
    const/4 p0, 0x4

    .line 17
    goto :goto_0

    .line 18
    :pswitch_3
    const/4 p0, 0x2

    .line 19
    goto :goto_0

    .line 20
    :pswitch_4
    const/4 p0, 0x1

    .line 21
    :goto_0
    mul-int/lit8 p0, p0, 0x8

    .line 22
    .line 23
    return p0

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    :pswitch_data_1
    .packed-switch 0x13
        :pswitch_2
        :pswitch_0
        :pswitch_2
        :pswitch_0
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_4
    .end packed-switch
.end method

.method public static O(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "<this>"

    .line 6
    .line 7
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v1, "defPackage"

    .line 11
    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const-string v1, "string"

    .line 20
    .line 21
    invoke-virtual {p0, p1, v1, v0}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    const/4 p0, 0x0

    .line 28
    return-object p0

    .line 29
    :cond_0
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public static P(Landroid/content/Context;Landroid/content/ComponentName;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v2, 0x1d

    .line 8
    .line 9
    if-lt v1, v2, :cond_0

    .line 10
    .line 11
    const v1, 0x100c0280

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/16 v2, 0x18

    .line 16
    .line 17
    if-lt v1, v2, :cond_1

    .line 18
    .line 19
    const v1, 0xc0280

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/16 v1, 0x280

    .line 24
    .line 25
    :goto_0
    invoke-virtual {v0, p1, v1}, Landroid/content/pm/PackageManager;->getActivityInfo(Landroid/content/ComponentName;I)Landroid/content/pm/ActivityInfo;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object v0, p1, Landroid/content/pm/ActivityInfo;->parentActivityName:Ljava/lang/String;

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    return-object v0

    .line 34
    :cond_2
    iget-object p1, p1, Landroid/content/pm/ActivityInfo;->metaData:Landroid/os/Bundle;

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    if-nez p1, :cond_3

    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_3
    const-string v1, "android.support.PARENT_ACTIVITY"

    .line 41
    .line 42
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-nez p1, :cond_4

    .line 47
    .line 48
    return-object v0

    .line 49
    :cond_4
    const/4 v0, 0x0

    .line 50
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    const/16 v1, 0x2e

    .line 55
    .line 56
    if-ne v0, v1, :cond_5

    .line 57
    .line 58
    new-instance v0, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0

    .line 78
    :cond_5
    return-object p1
.end method

.method public static final X(Lcom/maxmpz/widget/base/FastLayout;Lׅ/u81;)Lcom/maxmpz/widget/player/DSPCheckBox;
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v4, Lcom/maxmpz/widget/player/DSPCheckBox;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const v2, 0x7f010871

    .line 9
    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v4, v0, v1, v2, v3}, Lcom/maxmpz/widget/player/DSPCheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    invoke-virtual {v4, v0}, Landroid/view/View;->setLongClickable(Z)V

    .line 17
    .line 18
    .line 19
    const v0, 0x7f0d0412

    .line 20
    .line 21
    .line 22
    iput v0, v4, Lcom/maxmpz/widget/player/DSPCheckBox;->G0:I

    .line 23
    .line 24
    const v0, 0x7f0d0411

    .line 25
    .line 26
    .line 27
    iput v0, v4, Lcom/maxmpz/widget/player/DSPCheckBox;->E0:I

    .line 28
    .line 29
    const v0, 0x7f0d003e

    .line 30
    .line 31
    .line 32
    iput v0, v4, Lcom/maxmpz/widget/player/DSPCheckBox;->H0:I

    .line 33
    .line 34
    const v0, 0x7f0d015c

    .line 35
    .line 36
    .line 37
    iput v0, v4, Lcom/maxmpz/widget/player/DSPCheckBox;->I0:I

    .line 38
    .line 39
    const-string v0, "peq_compr"

    .line 40
    .line 41
    iput-object v0, v4, Lcom/maxmpz/widget/player/DSPCheckBox;->R0:Ljava/lang/String;

    .line 42
    .line 43
    const v0, 0x7f0801da

    .line 44
    .line 45
    .line 46
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    invoke-virtual {v5, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v4, v0}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const v0, 0x7f0801d9

    .line 58
    .line 59
    .line 60
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    invoke-virtual {v5, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v4, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 69
    .line 70
    .line 71
    new-instance v0, Lׅ/f30;

    .line 72
    .line 73
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    invoke-direct {v0, v5, v1, v2, v3}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 78
    .line 79
    .line 80
    invoke-static {v4}, Landroid/view/PowerUIViewWrapper;->callOnFinishInflate(Landroid/view/View;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0, v4, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 84
    .line 85
    .line 86
    if-eqz p1, :cond_0

    .line 87
    .line 88
    new-instance v5, Lׅ/x9;

    .line 89
    .line 90
    const/4 v0, 0x4

    .line 91
    invoke-direct {v5, v0}, Lׅ/x9;-><init>(I)V

    .line 92
    .line 93
    .line 94
    const/16 v6, 0xa

    .line 95
    .line 96
    const v3, 0x7f010878

    .line 97
    .line 98
    .line 99
    move-object v2, p0

    .line 100
    move-object v1, p1

    .line 101
    invoke-static/range {v1 .. v6}, Lׅ/cz0;->c(Lׅ/u81;Landroid/view/View;ILandroid/view/View;Lkotlin/jvm/functions/Function1;I)Lׅ/nm1;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    iget-object p0, p0, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 106
    .line 107
    const-string p1, "null cannot be cast to non-null type com.maxmpz.widget.base.FastTextView.InnerSceneParams"

    .line 108
    .line 109
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    check-cast p0, Lׅ/o30;

    .line 113
    .line 114
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    const v0, 0x7f0109f7

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0, p1, v0}, Lׅ/o30;->В(Landroid/content/Context;I)V

    .line 122
    .line 123
    .line 124
    :cond_0
    return-object v4
.end method

.method public static a(Lcom/maxmpz/app/base/BaseApplication;Ljava/io/File;)Z
    .locals 5

    .line 1
    const-string v0, "SoLoader"

    .line 2
    .line 3
    const-string v1, "FAIL no access to soFile="

    .line 4
    .line 5
    const-string v2, "Loaded custom soFile="

    .line 6
    .line 7
    :try_start_0
    new-instance v3, Ljava/io/File;

    .line 8
    .line 9
    const-string v4, ".load_ffmpeg_so_pref"

    .line 10
    .line 11
    invoke-direct {v3, p1, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    new-instance p1, Ljava/io/File;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-virtual {p0, v3}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const-string v3, "libffmpeg_neon.so"

    .line 28
    .line 29
    invoke-direct {p1, p0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/io/File;->canRead()Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-eqz p0, :cond_0

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-static {p0}, Ljava/lang/System;->load(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    new-instance p0, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-static {v0, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    const/4 p0, 0x1

    .line 61
    return p0

    .line 62
    :catchall_0
    move-exception p0

    .line 63
    goto :goto_0

    .line 64
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-static {v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :goto_0
    const-string p1, ""

    .line 81
    .line 82
    invoke-static {v0, p1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 83
    .line 84
    .line 85
    :cond_1
    :goto_1
    const/4 p0, 0x0

    .line 86
    return p0
.end method

.method public static b(Ljava/lang/String;)Ljava/lang/Integer;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    sparse-switch v0, :sswitch_data_0

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :sswitch_0
    const-string v0, "REPEAT_OFF"

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :sswitch_1
    const-string v0, "REPEAT_ALL"

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-eqz p0, :cond_1

    .line 33
    .line 34
    const/4 p0, 0x1

    .line 35
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :sswitch_2
    const-string v0, "REPEAT_SINGLE"

    .line 41
    .line 42
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_1

    .line 47
    .line 48
    const/4 p0, 0x2

    .line 49
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0

    .line 54
    :sswitch_3
    const-string v0, "REPEAT_ALL_AND_SHUFFLE"

    .line 55
    .line 56
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-eqz p0, :cond_1

    .line 61
    .line 62
    const/4 p0, 0x3

    .line 63
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    return-object p0

    .line 68
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 69
    return-object p0

    .line 70
    nop

    .line 71
    :sswitch_data_0
    .sparse-switch
        -0x42a82c11 -> :sswitch_3
        -0x3964a094 -> :sswitch_2
        0x621b08dd -> :sswitch_1
        0x621b3cab -> :sswitch_0
    .end sparse-switch
.end method

.method public static final c(I)Z
    .locals 1

    .line 1
    if-ltz p0, :cond_2

    .line 2
    .line 3
    const/16 v0, 0x1f

    .line 4
    .line 5
    if-lt p0, v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/16 v0, 0xc

    .line 9
    .line 10
    if-gt v0, p0, :cond_1

    .line 11
    .line 12
    const/16 v0, 0x11

    .line 13
    .line 14
    if-ge p0, v0, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public static d()Landroid/os/IBinder;
    .locals 7

    .line 1
    const-class v0, Lׅ/yn1;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lׅ/yn1;->В:Ljava/lang/Class;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    const-string v1, "android.os.ServiceManager"

    .line 11
    .line 12
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    sput-object v1, Lׅ/yn1;->В:Ljava/lang/Class;

    .line 17
    .line 18
    const-string v4, "getService"

    .line 19
    .line 20
    new-array v5, v3, [Ljava/lang/Class;

    .line 21
    .line 22
    const-class v6, Ljava/lang/String;

    .line 23
    .line 24
    aput-object v6, v5, v2

    .line 25
    .line 26
    invoke-virtual {v1, v4, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    sput-object v1, Lׅ/yn1;->B:Ljava/lang/reflect/Method;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception v1

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    sget-object v0, Lׅ/yn1;->B:Ljava/lang/reflect/Method;

    .line 37
    .line 38
    new-array v1, v3, [Ljava/lang/Object;

    .line 39
    .line 40
    const-string v3, "audio"

    .line 41
    .line 42
    aput-object v3, v1, v2

    .line 43
    .line 44
    const/4 v2, 0x0

    .line 45
    invoke-virtual {v0, v2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Landroid/os/IBinder;

    .line 50
    .line 51
    return-object v0

    .line 52
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    throw v1
.end method

.method public static e(Ljava/lang/String;)Lׅ/c7;
    .locals 8

    .line 1
    const-string v0, "statusLine"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "HTTP/1."

    .line 7
    .line 8
    invoke-static {p0, v0}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x4

    .line 13
    const/16 v2, 0x20

    .line 14
    .line 15
    const-string v3, "Unexpected status line: "

    .line 16
    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/16 v4, 0x9

    .line 24
    .line 25
    if-lt v0, v4, :cond_2

    .line 26
    .line 27
    const/16 v0, 0x8

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-ne v0, v2, :cond_2

    .line 34
    .line 35
    const/4 v0, 0x7

    .line 36
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    add-int/lit8 v0, v0, -0x30

    .line 41
    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    const/4 v5, 0x1

    .line 45
    if-ne v0, v5, :cond_0

    .line 46
    .line 47
    sget-object v0, Lokhttp3/Protocol;->HTTP_1_1:Lokhttp3/Protocol;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    new-instance v0, Ljava/net/ProtocolException;

    .line 51
    .line 52
    invoke-virtual {v3, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-direct {v0, p0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw v0

    .line 60
    :cond_1
    sget-object v0, Lokhttp3/Protocol;->HTTP_1_0:Lokhttp3/Protocol;

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    new-instance v0, Ljava/net/ProtocolException;

    .line 64
    .line 65
    invoke-virtual {v3, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-direct {v0, p0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw v0

    .line 73
    :cond_3
    const-string v0, "ICY "

    .line 74
    .line 75
    invoke-static {p0, v0}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    sget-object v0, Lokhttp3/Protocol;->HTTP_1_0:Lokhttp3/Protocol;

    .line 82
    .line 83
    const/4 v4, 0x4

    .line 84
    goto :goto_0

    .line 85
    :cond_4
    const-string v0, "SOURCETABLE "

    .line 86
    .line 87
    invoke-static {p0, v0}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-eqz v0, :cond_9

    .line 92
    .line 93
    sget-object v0, Lokhttp3/Protocol;->HTTP_1_1:Lokhttp3/Protocol;

    .line 94
    .line 95
    const/16 v4, 0xc

    .line 96
    .line 97
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    add-int/lit8 v6, v4, 0x3

    .line 102
    .line 103
    if-lt v5, v6, :cond_8

    .line 104
    .line 105
    invoke-virtual {p0, v4, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    invoke-static {v5}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    if-eqz v5, :cond_7

    .line 114
    .line 115
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 120
    .line 121
    .line 122
    move-result v7

    .line 123
    if-le v7, v6, :cond_6

    .line 124
    .line 125
    invoke-virtual {p0, v6}, Ljava/lang/String;->charAt(I)C

    .line 126
    .line 127
    .line 128
    move-result v6

    .line 129
    if-ne v6, v2, :cond_5

    .line 130
    .line 131
    add-int/2addr v4, v1

    .line 132
    invoke-virtual {p0, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    goto :goto_1

    .line 137
    :cond_5
    new-instance v0, Ljava/net/ProtocolException;

    .line 138
    .line 139
    invoke-virtual {v3, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    invoke-direct {v0, p0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    throw v0

    .line 147
    :cond_6
    const-string p0, ""

    .line 148
    .line 149
    :goto_1
    new-instance v1, Lׅ/c7;

    .line 150
    .line 151
    invoke-direct {v1, v0, v5, p0}, Lׅ/c7;-><init>(Lokhttp3/Protocol;ILjava/lang/String;)V

    .line 152
    .line 153
    .line 154
    return-object v1

    .line 155
    :cond_7
    new-instance v0, Ljava/net/ProtocolException;

    .line 156
    .line 157
    invoke-virtual {v3, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    invoke-direct {v0, p0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    throw v0

    .line 165
    :cond_8
    new-instance v0, Ljava/net/ProtocolException;

    .line 166
    .line 167
    invoke-virtual {v3, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    invoke-direct {v0, p0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    throw v0

    .line 175
    :cond_9
    new-instance v0, Ljava/net/ProtocolException;

    .line 176
    .line 177
    invoke-virtual {v3, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    invoke-direct {v0, p0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    throw v0
.end method

.method public static f(Ljava/lang/String;Lׅ/iq;Z)Z
    .locals 17

    .line 1
    invoke-virtual/range {p0 .. p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto/16 :goto_2

    .line 9
    .line 10
    :cond_0
    const/16 v0, 0x3b

    .line 11
    .line 12
    const/4 v2, -0x1

    .line 13
    move-object/from16 v3, p0

    .line 14
    .line 15
    invoke-static {v0, v3, v2, v1}, Lcom/maxmpz/utils/TUtils;->B(CLjava/lang/String;IZ)Ljava/util/ArrayList;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    const/16 v0, 0x10

    .line 20
    .line 21
    new-array v4, v0, [I

    .line 22
    .line 23
    new-array v0, v0, [F

    .line 24
    .line 25
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    const/4 v6, 0x0

    .line 30
    const/high16 v7, 0x3f800000    # 1.0f

    .line 31
    .line 32
    move-object v12, v0

    .line 33
    move-object v11, v4

    .line 34
    const/4 v4, 0x0

    .line 35
    const/4 v6, 0x0

    .line 36
    const/4 v9, 0x0

    .line 37
    const/4 v10, 0x0

    .line 38
    const/4 v13, 0x0

    .line 39
    :goto_0
    const/4 v0, 0x1

    .line 40
    if-ge v4, v5, :cond_9

    .line 41
    .line 42
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v8

    .line 46
    check-cast v8, Ljava/lang/String;

    .line 47
    .line 48
    const/16 v14, 0x3d

    .line 49
    .line 50
    const/4 v15, 0x2

    .line 51
    invoke-static {v14, v8, v15, v1}, Lcom/maxmpz/utils/TUtils;->B(CLjava/lang/String;IZ)Ljava/util/ArrayList;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 56
    .line 57
    .line 58
    move-result v14

    .line 59
    if-ne v14, v15, :cond_8

    .line 60
    .line 61
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v14

    .line 65
    check-cast v14, Ljava/lang/String;

    .line 66
    .line 67
    :try_start_0
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    check-cast v8, Ljava/lang/String;

    .line 72
    .line 73
    invoke-static {v8}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 74
    .line 75
    .line 76
    move-result v8

    .line 77
    const-string v15, "preamp"

    .line 78
    .line 79
    invoke-virtual {v15, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v15

    .line 83
    if-eqz v15, :cond_1

    .line 84
    .line 85
    move v7, v8

    .line 86
    goto/16 :goto_8

    .line 87
    .line 88
    :cond_1
    const-string v15, "bass"

    .line 89
    .line 90
    invoke-virtual {v15, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v15

    .line 94
    if-eqz v15, :cond_2

    .line 95
    .line 96
    move v9, v8

    .line 97
    goto/16 :goto_8

    .line 98
    .line 99
    :cond_2
    const-string v15, "treble"

    .line 100
    .line 101
    invoke-virtual {v15, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v15

    .line 105
    if-eqz v15, :cond_3

    .line 106
    .line 107
    move v10, v8

    .line 108
    goto/16 :goto_8

    .line 109
    .line 110
    :cond_3
    const-string v15, "K"

    .line 111
    .line 112
    invoke-static {v14, v15}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 113
    .line 114
    .line 115
    move-result v15

    .line 116
    if-eqz v15, :cond_4

    .line 117
    .line 118
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 119
    .line 120
    .line 121
    move-result v15

    .line 122
    sub-int/2addr v15, v0

    .line 123
    invoke-virtual {v14, v1, v15}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    const/high16 v14, 0x447a0000    # 1000.0f

    .line 132
    .line 133
    mul-float v0, v0, v14

    .line 134
    .line 135
    invoke-static {v0}, Lkotlin/math/MathKt;->А(F)I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    goto :goto_1

    .line 140
    :catch_0
    move-exception v0

    .line 141
    goto/16 :goto_7

    .line 142
    .line 143
    :cond_4
    const/16 v0, 0xa

    .line 144
    .line 145
    invoke-static {v0}, Lkotlin/text/CharsKt;->В(I)V

    .line 146
    .line 147
    .line 148
    invoke-static {v14, v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    :goto_1
    const/16 v14, 0x5dc0

    .line 153
    .line 154
    invoke-static {v0, v1, v14}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 155
    .line 156
    .line 157
    move-result v14
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 158
    if-lt v2, v14, :cond_5

    .line 159
    .line 160
    :goto_2
    return v1

    .line 161
    :cond_5
    :try_start_1
    array-length v0, v11

    .line 162
    const/high16 v2, 0x3fe00000    # 1.75f

    .line 163
    .line 164
    const/16 v15, 0x8

    .line 165
    .line 166
    if-ne v13, v0, :cond_6

    .line 167
    .line 168
    int-to-float v0, v13

    .line 169
    mul-float v0, v0, v2

    .line 170
    .line 171
    float-to-int v0, v0

    .line 172
    invoke-static {v15, v0}, Ljava/lang/Math;->max(II)I

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    const/high16 p0, 0x3fe00000    # 1.75f

    .line 177
    .line 178
    new-array v2, v0, [I

    .line 179
    .line 180
    invoke-static {v13, v0}, Ljava/lang/Math;->min(II)I

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    invoke-static {v11, v1, v2, v1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_4

    .line 185
    .line 186
    .line 187
    move-object v11, v2

    .line 188
    goto :goto_3

    .line 189
    :cond_6
    const/high16 p0, 0x3fe00000    # 1.75f

    .line 190
    .line 191
    move-object v2, v11

    .line 192
    :goto_3
    add-int/lit8 v16, v13, 0x1

    .line 193
    .line 194
    :try_start_2
    aput v14, v11, v13
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_3

    .line 195
    .line 196
    :try_start_3
    array-length v0, v12

    .line 197
    if-ne v6, v0, :cond_7

    .line 198
    .line 199
    int-to-float v0, v6

    .line 200
    mul-float v0, v0, p0

    .line 201
    .line 202
    float-to-int v0, v0

    .line 203
    invoke-static {v15, v0}, Ljava/lang/Math;->max(II)I

    .line 204
    .line 205
    .line 206
    move-result v0

    .line 207
    new-array v11, v0, [F

    .line 208
    .line 209
    invoke-static {v6, v0}, Ljava/lang/Math;->min(II)I

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    invoke-static {v12, v1, v11, v1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V
    :try_end_3
    .catch Ljava/lang/NumberFormatException; {:try_start_3 .. :try_end_3} :catch_2

    .line 214
    .line 215
    .line 216
    move-object v12, v11

    .line 217
    goto :goto_4

    .line 218
    :cond_7
    move-object v11, v12

    .line 219
    :goto_4
    add-int/lit8 v13, v6, 0x1

    .line 220
    .line 221
    :try_start_4
    aput v8, v12, v6
    :try_end_4
    .catch Ljava/lang/NumberFormatException; {:try_start_4 .. :try_end_4} :catch_1

    .line 222
    .line 223
    move-object v12, v11

    .line 224
    move v6, v13

    .line 225
    move/from16 v13, v16

    .line 226
    .line 227
    move-object v11, v2

    .line 228
    move v2, v14

    .line 229
    goto :goto_8

    .line 230
    :catch_1
    move-exception v0

    .line 231
    move-object v12, v11

    .line 232
    move v6, v13

    .line 233
    goto :goto_5

    .line 234
    :catch_2
    move-exception v0

    .line 235
    :goto_5
    move-object v11, v2

    .line 236
    move v2, v14

    .line 237
    move/from16 v13, v16

    .line 238
    .line 239
    goto :goto_7

    .line 240
    :catch_3
    move-exception v0

    .line 241
    move-object v11, v2

    .line 242
    move/from16 v13, v16

    .line 243
    .line 244
    goto :goto_6

    .line 245
    :catch_4
    move-exception v0

    .line 246
    :goto_6
    move v2, v14

    .line 247
    :goto_7
    const-string v8, "DSPIStringParser"

    .line 248
    .line 249
    const-string v14, ""

    .line 250
    .line 251
    invoke-static {v8, v14, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 252
    .line 253
    .line 254
    :cond_8
    :goto_8
    add-int/lit8 v4, v4, 0x1

    .line 255
    .line 256
    goto/16 :goto_0

    .line 257
    .line 258
    :cond_9
    move-object/from16 v8, p1

    .line 259
    .line 260
    move/from16 v14, p2

    .line 261
    .line 262
    invoke-virtual/range {v8 .. v14}, Lׅ/iq;->В(FF[I[FIZ)Z

    .line 263
    .line 264
    .line 265
    invoke-virtual {v8, v7}, Lׅ/iq;->Р(F)Z

    .line 266
    .line 267
    .line 268
    return v0
.end method

.method public static g(Ljava/lang/String;)Lׅ/iq;
    .locals 20

    .line 1
    invoke-virtual/range {p0 .. p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_5

    .line 8
    .line 9
    :cond_0
    const/16 v0, 0x3b

    .line 10
    .line 11
    const/4 v1, -0x1

    .line 12
    const/4 v2, 0x0

    .line 13
    move-object/from16 v3, p0

    .line 14
    .line 15
    invoke-static {v0, v3, v1, v2}, Lcom/maxmpz/utils/TUtils;->B(CLjava/lang/String;IZ)Ljava/util/ArrayList;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    new-instance v4, Ljava/util/ArrayList;

    .line 20
    .line 21
    const/16 v5, 0x20

    .line 22
    .line 23
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 24
    .line 25
    .line 26
    new-instance v6, Lcom/maxmpz/dsp/data/Band;

    .line 27
    .line 28
    const/4 v11, 0x0

    .line 29
    const/4 v12, 0x0

    .line 30
    const/4 v7, 0x0

    .line 31
    const/16 v8, 0x5a

    .line 32
    .line 33
    const v9, 0x3f4ccccd    # 0.8f

    .line 34
    .line 35
    .line 36
    const-string v10, "bass"

    .line 37
    .line 38
    invoke-direct/range {v6 .. v12}, Lcom/maxmpz/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZ)V

    .line 39
    .line 40
    .line 41
    new-instance v7, Lcom/maxmpz/dsp/data/Band;

    .line 42
    .line 43
    const/4 v13, 0x0

    .line 44
    const/4 v8, 0x1

    .line 45
    const/16 v9, 0x2710

    .line 46
    .line 47
    const v10, 0x3f19999a    # 0.6f

    .line 48
    .line 49
    .line 50
    const-string v11, "treble"

    .line 51
    .line 52
    invoke-direct/range {v7 .. v13}, Lcom/maxmpz/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZ)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 62
    .line 63
    .line 64
    move-result v8

    .line 65
    const/high16 v0, 0x3f800000    # 1.0f

    .line 66
    .line 67
    const/high16 v1, 0x3f800000    # 1.0f

    .line 68
    .line 69
    const/4 v9, -0x1

    .line 70
    const/4 v10, 0x0

    .line 71
    :goto_0
    const/4 v0, 0x2

    .line 72
    if-ge v10, v8, :cond_7

    .line 73
    .line 74
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v11

    .line 78
    check-cast v11, Ljava/lang/String;

    .line 79
    .line 80
    const/16 v12, 0x3d

    .line 81
    .line 82
    invoke-static {v12, v11, v0, v2}, Lcom/maxmpz/utils/TUtils;->B(CLjava/lang/String;IZ)Ljava/util/ArrayList;

    .line 83
    .line 84
    .line 85
    move-result-object v11

    .line 86
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 87
    .line 88
    .line 89
    move-result v12

    .line 90
    if-ne v12, v0, :cond_6

    .line 91
    .line 92
    invoke-virtual {v11, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    check-cast v0, Ljava/lang/String;

    .line 97
    .line 98
    const/4 v12, 0x1

    .line 99
    :try_start_0
    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v11

    .line 103
    check-cast v11, Ljava/lang/String;

    .line 104
    .line 105
    invoke-static {v11}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 106
    .line 107
    .line 108
    move-result v11

    .line 109
    const-string v13, "preamp"

    .line 110
    .line 111
    invoke-virtual {v13, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v13

    .line 115
    if-eqz v13, :cond_1

    .line 116
    .line 117
    move v1, v11

    .line 118
    goto/16 :goto_3

    .line 119
    .line 120
    :cond_1
    const-string v13, "bass"

    .line 121
    .line 122
    invoke-virtual {v13, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v13

    .line 126
    if-eqz v13, :cond_2

    .line 127
    .line 128
    invoke-virtual {v6, v11}, Lcom/maxmpz/dsp/data/Band;->у(F)Z

    .line 129
    .line 130
    .line 131
    goto :goto_3

    .line 132
    :catch_0
    move-exception v0

    .line 133
    goto :goto_2

    .line 134
    :cond_2
    const-string v13, "treble"

    .line 135
    .line 136
    invoke-virtual {v13, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v13

    .line 140
    if-eqz v13, :cond_3

    .line 141
    .line 142
    invoke-virtual {v7, v11}, Lcom/maxmpz/dsp/data/Band;->у(F)Z

    .line 143
    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_3
    const-string v13, "K"

    .line 147
    .line 148
    invoke-static {v0, v13}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 149
    .line 150
    .line 151
    move-result v13

    .line 152
    if-eqz v13, :cond_4

    .line 153
    .line 154
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 155
    .line 156
    .line 157
    move-result v13

    .line 158
    sub-int/2addr v13, v12

    .line 159
    invoke-virtual {v0, v2, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    const/high16 v12, 0x447a0000    # 1000.0f

    .line 168
    .line 169
    mul-float v0, v0, v12

    .line 170
    .line 171
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    goto :goto_1

    .line 176
    :cond_4
    const/16 v12, 0xa

    .line 177
    .line 178
    invoke-static {v12}, Lkotlin/text/CharsKt;->В(I)V

    .line 179
    .line 180
    .line 181
    invoke-static {v0, v12}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    :goto_1
    const/16 v12, 0x5dc0

    .line 186
    .line 187
    invoke-static {v0, v2, v12}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 188
    .line 189
    .line 190
    move-result v15
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 191
    if-lt v9, v15, :cond_5

    .line 192
    .line 193
    goto :goto_5

    .line 194
    :cond_5
    :try_start_1
    new-instance v13, Lcom/maxmpz/dsp/data/Band;

    .line 195
    .line 196
    const-string v17, ""

    .line 197
    .line 198
    const/16 v18, 0x1

    .line 199
    .line 200
    const/16 v19, 0x0

    .line 201
    .line 202
    const/4 v14, 0x2

    .line 203
    const/high16 v16, 0x3fc00000    # 1.5f

    .line 204
    .line 205
    invoke-direct/range {v13 .. v19}, Lcom/maxmpz/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZ)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v13, v11}, Lcom/maxmpz/dsp/data/Band;->у(F)Z

    .line 209
    .line 210
    .line 211
    invoke-virtual {v4, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 212
    .line 213
    .line 214
    move v9, v15

    .line 215
    goto :goto_3

    .line 216
    :catch_1
    move-exception v0

    .line 217
    move v9, v15

    .line 218
    :goto_2
    const-string v11, "DSPIStringParser"

    .line 219
    .line 220
    const-string v12, ""

    .line 221
    .line 222
    invoke-static {v11, v12, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 223
    .line 224
    .line 225
    :cond_6
    :goto_3
    add-int/lit8 v10, v10, 0x1

    .line 226
    .line 227
    goto/16 :goto_0

    .line 228
    .line 229
    :cond_7
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 230
    .line 231
    .line 232
    move-result v3

    .line 233
    const/4 v6, 0x5

    .line 234
    if-lt v3, v6, :cond_a

    .line 235
    .line 236
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 237
    .line 238
    .line 239
    move-result v3

    .line 240
    if-le v3, v5, :cond_8

    .line 241
    .line 242
    goto :goto_5

    .line 243
    :cond_8
    new-array v3, v2, [Lcom/maxmpz/dsp/data/Band;

    .line 244
    .line 245
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    check-cast v3, [Lcom/maxmpz/dsp/data/Band;

    .line 250
    .line 251
    array-length v4, v3

    .line 252
    sub-int/2addr v4, v0

    .line 253
    int-to-float v4, v4

    .line 254
    float-to-double v5, v4

    .line 255
    const-wide/high16 v7, 0x4014000000000000L    # 5.0

    .line 256
    .line 257
    const-wide/high16 v9, 0x4040000000000000L    # 32.0

    .line 258
    .line 259
    invoke-static/range {v5 .. v10}, Lcom/maxmpz/utils/Utils;->K(DDD)D

    .line 260
    .line 261
    .line 262
    move-result-wide v4

    .line 263
    double-to-float v4, v4

    .line 264
    const v5, 0x3f8ac3a0

    .line 265
    .line 266
    .line 267
    const v6, 0x40551eb8    # 3.33f

    .line 268
    .line 269
    .line 270
    invoke-static {v4, v5, v6}, Lcom/maxmpz/utils/Utils;->p(FFF)F

    .line 271
    .line 272
    .line 273
    move-result v4

    .line 274
    array-length v5, v3

    .line 275
    :goto_4
    if-ge v0, v5, :cond_9

    .line 276
    .line 277
    aget-object v6, v3, v0

    .line 278
    .line 279
    invoke-virtual {v6, v4}, Lcom/maxmpz/dsp/data/Band;->Н(F)Z

    .line 280
    .line 281
    .line 282
    add-int/lit8 v0, v0, 0x1

    .line 283
    .line 284
    goto :goto_4

    .line 285
    :cond_9
    invoke-static {v2, v3}, Lׅ/za0;->Х(Z[Lcom/maxmpz/dsp/data/Band;)Lׅ/iq;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    invoke-virtual {v0, v1}, Lׅ/iq;->Р(F)Z

    .line 290
    .line 291
    .line 292
    return-object v0

    .line 293
    :cond_a
    :goto_5
    const/4 v0, 0x0

    .line 294
    return-object v0
.end method

.method public static h(Lׅ/ls0;Ljava/lang/StringBuilder;Ljava/lang/String;Lׅ/cf1;Ljava/lang/String;Ljava/util/ArrayList;[Ljava/lang/String;ZZ)V
    .locals 3

    .line 1
    if-eqz p7, :cond_0

    .line 2
    .line 3
    const-string p7, " LEFT "

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string p7, " INNER "

    .line 7
    .line 8
    :goto_0
    sget-object v0, Lׅ/a20;->о:Lׅ/mt1;

    .line 9
    .line 10
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const-string v0, " LEFT JOIN album_artists ON album_artists._id=folder_files.album_artist_id"

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    const-string v0, ""

    .line 18
    .line 19
    :goto_1
    const-string v1, "folder_files"

    .line 20
    .line 21
    const-string v2, " JOIN folders ON folders._id=folder_id LEFT JOIN artists ON artists._id=folder_files.artist_id LEFT JOIN albums ON albums._id=folder_files.album_id"

    .line 22
    .line 23
    invoke-static {v1, p7, v2, v0}, Lׅ/hw1;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p7

    .line 27
    iput-object p7, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object p7, Lׅ/a20;->P:Lׅ/mt1;

    .line 30
    .line 31
    iget-boolean p7, p7, Lׅ/hh;->А:Z

    .line 32
    .line 33
    if-nez p7, :cond_3

    .line 34
    .line 35
    if-eqz p8, :cond_2

    .line 36
    .line 37
    const-string p7, " AND "

    .line 38
    .line 39
    invoke-virtual {p0, p7}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :cond_2
    const-string p7, "folder_files.cue_folder_id IS NULL"

    .line 43
    .line 44
    invoke-virtual {p0, p7}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :cond_3
    invoke-static {p4, p6, p1, p5}, Lׅ/i2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 48
    .line 49
    .line 50
    iput-object p2, p3, Lׅ/cf1;->B:Ljava/lang/String;

    .line 51
    .line 52
    sget-object p0, Lׅ/je1;->K:[Ljava/lang/String;

    .line 53
    .line 54
    return-void
.end method

.method public static final i(ILjava/lang/String;)I
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p0}, Ljava/lang/String;->charAt(I)C

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    add-int/lit8 p0, p0, 0x1

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Ljava/lang/String;->charAt(I)C

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    shl-int/lit8 p1, v0, 0x7

    .line 17
    .line 18
    add-int/2addr p1, p0

    .line 19
    return p1
.end method

.method public static final j(Lׅ/rt;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/rt;->х:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/d82;

    .line 4
    .line 5
    iget-object p0, p0, Lׅ/rt;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lׅ/aj0;

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    if-eqz p0, :cond_3

    .line 11
    .line 12
    iget-object p0, p0, Lׅ/aj0;->B:Lׅ/p9;

    .line 13
    .line 14
    instance-of v2, p0, Lׅ/ki0;

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    check-cast p0, Lׅ/ki0;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    :goto_0
    if-eqz p0, :cond_3

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    iput-boolean v2, v0, Lׅ/d82;->B:Z

    .line 28
    .line 29
    :cond_1
    if-eqz v0, :cond_2

    .line 30
    .line 31
    iget v2, p0, Lׅ/ki0;->А:I

    .line 32
    .line 33
    add-int/lit8 v3, v2, -0x1

    .line 34
    .line 35
    invoke-virtual {v0, v2, v3}, Lׅ/d82;->Х(II)V

    .line 36
    .line 37
    .line 38
    :cond_2
    iput v1, p0, Lׅ/ki0;->A:I

    .line 39
    .line 40
    :cond_3
    if-eqz v0, :cond_6

    .line 41
    .line 42
    iget-object p0, v0, Lׅ/d82;->x:[Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p0, [Lׅ/s51;

    .line 45
    .line 46
    if-eqz p0, :cond_6

    .line 47
    .line 48
    array-length v0, p0

    .line 49
    add-int/2addr v0, v1

    .line 50
    if-ltz v0, :cond_6

    .line 51
    .line 52
    :goto_1
    add-int/lit8 v1, v0, -0x1

    .line 53
    .line 54
    aget-object v0, p0, v0

    .line 55
    .line 56
    if-eqz v0, :cond_4

    .line 57
    .line 58
    invoke-virtual {v0}, Lׅ/s51;->Х()V

    .line 59
    .line 60
    .line 61
    :cond_4
    if-gez v1, :cond_5

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_5
    move v0, v1

    .line 65
    goto :goto_1

    .line 66
    :cond_6
    :goto_2
    return-void
.end method

.method public static final k(Lׅ/jj;Lkotlin/coroutines/Continuation;Z)V
    .locals 2

    .line 1
    sget-object v0, Lׅ/jj;->H:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Lׅ/jj;->А(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p0, v0}, Lׅ/jj;->A(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    :goto_0
    if-eqz p2, :cond_2

    .line 23
    .line 24
    const-string p2, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>"

    .line 25
    .line 26
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    check-cast p1, Lׅ/vu;

    .line 30
    .line 31
    iget-object p2, p1, Lׅ/vu;->y:Lkotlin/coroutines/jvm/internal/ContinuationImpl;

    .line 32
    .line 33
    iget-object p1, p1, Lׅ/vu;->H:Ljava/lang/Object;

    .line 34
    .line 35
    invoke-interface {p2}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-static {v0, p1}, Lׅ/vp0;->b0(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    sget-object v1, Lׅ/vp0;->р:Lׅ/uy;

    .line 44
    .line 45
    if-eq p1, v1, :cond_1

    .line 46
    .line 47
    invoke-static {p2, v0}, Lׅ/mr;->M(Lkotlin/coroutines/Continuation;Lkotlin/coroutines/CoroutineContext;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    :try_start_0
    invoke-interface {p2, p0}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    invoke-static {v0, p1}, Lׅ/vp0;->S(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :catchall_0
    move-exception p0

    .line 58
    invoke-static {v0, p1}, Lׅ/vp0;->S(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    throw p0

    .line 62
    :cond_2
    invoke-interface {p1, p0}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public static final l(Lokio/SegmentedByteString;I)I
    .locals 4

    .line 1
    invoke-virtual {p0}, Lokio/SegmentedByteString;->getDirectory$okio()[I

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    add-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    invoke-virtual {p0}, Lokio/SegmentedByteString;->getSegments$okio()[[B

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    array-length p0, p0

    .line 12
    const-string v1, "<this>"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    add-int/lit8 p0, p0, -0x1

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    :goto_0
    if-gt v1, p0, :cond_1

    .line 21
    .line 22
    add-int v2, v1, p0

    .line 23
    .line 24
    ushr-int/lit8 v2, v2, 0x1

    .line 25
    .line 26
    aget v3, v0, v2

    .line 27
    .line 28
    if-ge v3, p1, :cond_0

    .line 29
    .line 30
    add-int/lit8 v1, v2, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    if-le v3, p1, :cond_2

    .line 34
    .line 35
    add-int/lit8 p0, v2, -0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    neg-int p0, v1

    .line 39
    add-int/lit8 v2, p0, -0x1

    .line 40
    .line 41
    :cond_2
    if-ltz v2, :cond_3

    .line 42
    .line 43
    return v2

    .line 44
    :cond_3
    not-int p0, v2

    .line 45
    return p0
.end method

.method public static final n(IILandroid/view/View;Z)V
    .locals 6

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    if-nez p3, :cond_1

    .line 8
    .line 9
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 10
    .line 11
    .line 12
    move-result p3

    .line 13
    if-eqz p3, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v3, p0

    .line 17
    move v4, p1

    .line 18
    move-object v0, p2

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 v2, 0x0

    .line 21
    const/4 v5, 0x0

    .line 22
    const/4 v1, 0x0

    .line 23
    move v3, p0

    .line 24
    move v4, p1

    .line 25
    move-object v0, p2

    .line 26
    invoke-static/range {v0 .. v5}, Lׅ/rm1;->m(Landroid/view/View;IIIIZ)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :goto_1
    const/high16 p0, 0x40000000    # 2.0f

    .line 31
    .line 32
    invoke-static {v3, p0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    invoke-static {v4, p0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    invoke-virtual {v0, p1, p0}, Landroid/view/View;->measure(II)V

    .line 41
    .line 42
    .line 43
    const/4 p0, 0x0

    .line 44
    invoke-virtual {v0, p0, p0, v3, v4}, Landroid/view/View;->layout(IIII)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public static o(Lcom/maxmpz/audioplayer/rest/RestProvider;Ljava/lang/Object;)V
    .locals 46

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, ","

    .line 4
    .line 5
    const-string v2, "=?"

    .line 6
    .line 7
    const-string v3, "cached_lyrics"

    .line 8
    .line 9
    const-string v4, "WHERE"

    .line 10
    .line 11
    const-string v5, "cached_lyrics.created_by_pak"

    .line 12
    .line 13
    const-string v6, "LyricsUpdaterAPI"

    .line 14
    .line 15
    const-string v7, "handleUpdateLyrics !trackId="

    .line 16
    .line 17
    const-string v8, "handleUpdateLyrics FAIL NO such track trackId="

    .line 18
    .line 19
    const-string v9, "handleUpdateLyrics OK !lyrics trackId="

    .line 20
    .line 21
    const-string v10, "handleUpdateLyrics IGNORE no matching pak for trackId="

    .line 22
    .line 23
    const-string v11, "handleUpdateLyrics FAIL to insert trackId="

    .line 24
    .line 25
    const-string v12, "handleUpdateLyrics IGNORE !lyrics !cachedLyricsId trackId="

    .line 26
    .line 27
    const-string v13, "handleUpdateLyrics FAIL too small/large lyrics="

    .line 28
    .line 29
    :try_start_0
    instance-of v14, v0, Landroid/content/Intent;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    const-string v15, "pak"

    .line 32
    .line 33
    move-object/from16 v16, v1

    .line 34
    .line 35
    const-string v1, "info_line"

    .line 36
    .line 37
    move-object/from16 v17, v2

    .line 38
    .line 39
    const-string v2, "lyrics"

    .line 40
    .line 41
    move-object/from16 v18, v3

    .line 42
    .line 43
    const-string v3, "id"

    .line 44
    .line 45
    move-object/from16 v19, v4

    .line 46
    .line 47
    move-object/from16 v20, v5

    .line 48
    .line 49
    const-wide/16 v4, 0x0

    .line 50
    .line 51
    if-eqz v14, :cond_0

    .line 52
    .line 53
    :try_start_1
    move-object v14, v0

    .line 54
    check-cast v14, Landroid/content/Intent;

    .line 55
    .line 56
    invoke-virtual {v14, v3, v4, v5}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    .line 57
    .line 58
    .line 59
    move-result-wide v21

    .line 60
    move-object v3, v0

    .line 61
    check-cast v3, Landroid/content/Intent;

    .line 62
    .line 63
    invoke-virtual {v3, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    move-object v3, v0

    .line 68
    check-cast v3, Landroid/content/Intent;

    .line 69
    .line 70
    invoke-virtual {v3, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    check-cast v0, Landroid/content/Intent;

    .line 75
    .line 76
    invoke-virtual {v0, v15}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    :goto_0
    move-wide/from16 v14, v21

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :catchall_0
    move-exception v0

    .line 84
    goto/16 :goto_b

    .line 85
    .line 86
    :cond_0
    instance-of v14, v0, Landroid/os/Bundle;

    .line 87
    .line 88
    if-eqz v14, :cond_11

    .line 89
    .line 90
    move-object v14, v0

    .line 91
    check-cast v14, Landroid/os/Bundle;

    .line 92
    .line 93
    invoke-virtual {v14, v3, v4, v5}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 94
    .line 95
    .line 96
    move-result-wide v21

    .line 97
    move-object v3, v0

    .line 98
    check-cast v3, Landroid/os/Bundle;

    .line 99
    .line 100
    invoke-virtual {v3, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    move-object v3, v0

    .line 105
    check-cast v3, Landroid/os/Bundle;

    .line 106
    .line 107
    invoke-virtual {v3, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    check-cast v0, Landroid/os/Bundle;

    .line 112
    .line 113
    invoke-virtual {v0, v15}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    goto :goto_0

    .line 118
    :goto_1
    cmp-long v3, v14, v4

    .line 119
    .line 120
    if-eqz v3, :cond_10

    .line 121
    .line 122
    if-eqz v0, :cond_10

    .line 123
    .line 124
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 125
    .line 126
    .line 127
    move-result v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 128
    if-eqz v3, :cond_1

    .line 129
    .line 130
    goto/16 :goto_a

    .line 131
    .line 132
    :cond_1
    const-string v3, " pak="

    .line 133
    .line 134
    if-eqz v2, :cond_3

    .line 135
    .line 136
    :try_start_2
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 137
    .line 138
    .line 139
    move-result v7

    .line 140
    move-wide/from16 v21, v4

    .line 141
    .line 142
    const/16 v4, 0x20

    .line 143
    .line 144
    if-lt v7, v4, :cond_2

    .line 145
    .line 146
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 147
    .line 148
    .line 149
    move-result v5

    .line 150
    const/high16 v7, 0x100000

    .line 151
    .line 152
    if-le v5, v7, :cond_4

    .line 153
    .line 154
    :cond_2
    invoke-static {v2, v4}, Lkotlin/text/StringsKt;->take(Ljava/lang/String;I)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    new-instance v2, Ljava/lang/StringBuilder;

    .line 159
    .line 160
    invoke-direct {v2, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    const-string v1, " trackId="

    .line 167
    .line 168
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v2, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    invoke-static {v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 185
    .line 186
    .line 187
    return-void

    .line 188
    :cond_3
    move-wide/from16 v21, v4

    .line 189
    .line 190
    :cond_4
    if-eqz v1, :cond_5

    .line 191
    .line 192
    const/16 v4, 0x200

    .line 193
    .line 194
    invoke-static {v1, v4}, Lkotlin/text/StringsKt;->take(Ljava/lang/String;I)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    goto :goto_2

    .line 199
    :cond_5
    const/4 v1, 0x0

    .line 200
    :goto_2
    invoke-virtual/range {p0 .. p0}, Lcom/maxmpz/audioplayer/rest/RestProvider;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    invoke-virtual/range {p0 .. p0}, Lcom/maxmpz/audioplayer/rest/RestProvider;->B()Lׅ/bf1;

    .line 205
    .line 206
    .line 207
    move-result-object v5

    .line 208
    const-wide/16 v23, -0x2

    .line 209
    .line 210
    cmp-long v7, v14, v23

    .line 211
    .line 212
    if-nez v7, :cond_6

    .line 213
    .line 214
    invoke-virtual {v5}, Lׅ/bf1;->getRawFiles()Lׅ/mh1;

    .line 215
    .line 216
    .line 217
    move-result-object v5

    .line 218
    goto :goto_3

    .line 219
    :cond_6
    invoke-virtual {v5}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    :goto_3
    invoke-virtual {v5}, Lׅ/je1;->l()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v7

    .line 227
    const/16 v13, 0xf

    .line 228
    .line 229
    move-object/from16 p1, v5

    .line 230
    .line 231
    new-array v5, v13, [Ljava/lang/CharSequence;

    .line 232
    .line 233
    const-string v23, "SELECT"

    .line 234
    .line 235
    const/16 v24, 0xf

    .line 236
    .line 237
    const/4 v13, 0x0

    .line 238
    aput-object v23, v5, v13

    .line 239
    .line 240
    const-string v23, "cached_lyrics_id"

    .line 241
    .line 242
    const/4 v13, 0x1

    .line 243
    aput-object v23, v5, v13

    .line 244
    .line 245
    const/4 v13, 0x2

    .line 246
    aput-object v16, v5, v13

    .line 247
    .line 248
    const/16 v31, 0x3

    .line 249
    .line 250
    aput-object v20, v5, v31

    .line 251
    .line 252
    const-string v25, "FROM"

    .line 253
    .line 254
    const/16 v32, 0x4

    .line 255
    .line 256
    aput-object v25, v5, v32

    .line 257
    .line 258
    const/16 v33, 0x2

    .line 259
    .line 260
    const/4 v13, 0x5

    .line 261
    aput-object v7, v5, v13

    .line 262
    .line 263
    const-string v7, "LEFT JOIN"

    .line 264
    .line 265
    const/16 v25, 0x6

    .line 266
    .line 267
    aput-object v7, v5, v25

    .line 268
    .line 269
    const/4 v7, 0x7

    .line 270
    aput-object v18, v5, v7

    .line 271
    .line 272
    const-string v26, "ON"

    .line 273
    .line 274
    const/16 v27, 0x7

    .line 275
    .line 276
    const/16 v7, 0x8

    .line 277
    .line 278
    aput-object v26, v5, v7

    .line 279
    .line 280
    const-string v26, "cached_lyrics._id"

    .line 281
    .line 282
    const/16 v28, 0x9

    .line 283
    .line 284
    aput-object v26, v5, v28

    .line 285
    .line 286
    const-string v26, "="

    .line 287
    .line 288
    const/16 v34, 0xa

    .line 289
    .line 290
    aput-object v26, v5, v34

    .line 291
    .line 292
    const/16 v26, 0x8

    .line 293
    .line 294
    const/16 v7, 0xb

    .line 295
    .line 296
    aput-object v23, v5, v7

    .line 297
    .line 298
    const/16 v23, 0xc

    .line 299
    .line 300
    aput-object v19, v5, v23

    .line 301
    .line 302
    const-string v35, "folder_files._id"

    .line 303
    .line 304
    const/16 v36, 0xd

    .line 305
    .line 306
    aput-object v35, v5, v36

    .line 307
    .line 308
    const/16 v35, 0xe

    .line 309
    .line 310
    aput-object v17, v5, v35

    .line 311
    .line 312
    invoke-static {v5}, Lׅ/i2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v5

    .line 316
    invoke-static {v14, v15}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v37

    .line 320
    const/16 v38, 0x5

    .line 321
    .line 322
    filled-new-array/range {v37 .. v37}, [Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v13

    .line 326
    invoke-virtual {v4, v5, v13}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 327
    .line 328
    .line 329
    move-result-object v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 330
    :try_start_3
    invoke-interface {v5}, Landroid/database/Cursor;->moveToNext()Z

    .line 331
    .line 332
    .line 333
    move-result v13

    .line 334
    if-eqz v13, :cond_f

    .line 335
    .line 336
    const/4 v13, 0x0

    .line 337
    invoke-interface {v5, v13}, Landroid/database/Cursor;->isNull(I)Z

    .line 338
    .line 339
    .line 340
    move-result v8

    .line 341
    if-nez v8, :cond_8

    .line 342
    .line 343
    const/4 v8, 0x1

    .line 344
    invoke-interface {v5, v8}, Landroid/database/Cursor;->isNull(I)Z

    .line 345
    .line 346
    .line 347
    move-result v29

    .line 348
    if-eqz v29, :cond_7

    .line 349
    .line 350
    goto :goto_4

    .line 351
    :cond_7
    invoke-interface {v5, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 352
    .line 353
    .line 354
    move-result-wide v39

    .line 355
    invoke-interface {v5, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 356
    .line 357
    .line 358
    goto :goto_5

    .line 359
    :catchall_1
    move-exception v0

    .line 360
    move-object v1, v0

    .line 361
    goto/16 :goto_9

    .line 362
    .line 363
    :cond_8
    :goto_4
    move-wide/from16 v39, v21

    .line 364
    .line 365
    :goto_5
    :try_start_4
    invoke-interface {v5}, Ljava/io/Closeable;->close()V

    .line 366
    .line 367
    .line 368
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 369
    .line 370
    .line 371
    move-result-wide v41

    .line 372
    const-wide/16 v43, 0x3e8

    .line 373
    .line 374
    div-long v41, v41, v43
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 375
    .line 376
    const-string v5, "_id=?"

    .line 377
    .line 378
    const-string v8, "cached_lyrics_loading_started_at"

    .line 379
    .line 380
    const-string v13, "cached_lyrics.info_line"

    .line 381
    .line 382
    const-string v37, "cached_lyrics.updated_at"

    .line 383
    .line 384
    const-string v43, "cached_lyrics.content"

    .line 385
    .line 386
    const/16 v44, 0xb

    .line 387
    .line 388
    const-string v7, "handleUpdateLyrics OK trackId="

    .line 389
    .line 390
    cmp-long v45, v39, v21

    .line 391
    .line 392
    if-nez v45, :cond_b

    .line 393
    .line 394
    if-nez v2, :cond_9

    .line 395
    .line 396
    :try_start_5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 397
    .line 398
    invoke-direct {v1, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    invoke-virtual {v1, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 402
    .line 403
    .line 404
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 405
    .line 406
    .line 407
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 408
    .line 409
    .line 410
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v0

    .line 414
    invoke-static {v6, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 415
    .line 416
    .line 417
    return-void

    .line 418
    :cond_9
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 419
    .line 420
    .line 421
    :try_start_6
    invoke-static/range {v43 .. v43}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v9

    .line 425
    invoke-static/range {v20 .. v20}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 426
    .line 427
    .line 428
    move-result-object v10

    .line 429
    const-string v12, "cached_lyrics.created_at"

    .line 430
    .line 431
    invoke-static {v12}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v12

    .line 435
    invoke-static/range {v37 .. v37}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object v20

    .line 439
    invoke-static {v13}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object v13

    .line 443
    move-object/from16 v45, v5

    .line 444
    .line 445
    const/16 v5, 0x19

    .line 446
    .line 447
    new-array v5, v5, [Ljava/lang/CharSequence;

    .line 448
    .line 449
    const-string v37, "INSERT INTO"

    .line 450
    .line 451
    const/16 v29, 0x0

    .line 452
    .line 453
    aput-object v37, v5, v29

    .line 454
    .line 455
    const/16 v30, 0x1

    .line 456
    .line 457
    aput-object v18, v5, v30

    .line 458
    .line 459
    const-string v18, "("

    .line 460
    .line 461
    aput-object v18, v5, v33

    .line 462
    .line 463
    aput-object v9, v5, v31

    .line 464
    .line 465
    aput-object v16, v5, v32

    .line 466
    .line 467
    aput-object v10, v5, v38

    .line 468
    .line 469
    aput-object v16, v5, v25

    .line 470
    .line 471
    aput-object v12, v5, v27

    .line 472
    .line 473
    aput-object v16, v5, v26

    .line 474
    .line 475
    aput-object v20, v5, v28

    .line 476
    .line 477
    aput-object v16, v5, v34

    .line 478
    .line 479
    aput-object v13, v5, v44

    .line 480
    .line 481
    const-string v9, ")"

    .line 482
    .line 483
    aput-object v9, v5, v23

    .line 484
    .line 485
    const-string v10, "VALUES"

    .line 486
    .line 487
    aput-object v10, v5, v36

    .line 488
    .line 489
    aput-object v18, v5, v35

    .line 490
    .line 491
    const-string v10, "?"

    .line 492
    .line 493
    aput-object v10, v5, v24

    .line 494
    .line 495
    const/16 v12, 0x10

    .line 496
    .line 497
    aput-object v16, v5, v12

    .line 498
    .line 499
    const/16 v12, 0x11

    .line 500
    .line 501
    aput-object v10, v5, v12

    .line 502
    .line 503
    const/16 v12, 0x12

    .line 504
    .line 505
    aput-object v16, v5, v12

    .line 506
    .line 507
    const/16 v12, 0x13

    .line 508
    .line 509
    aput-object v10, v5, v12

    .line 510
    .line 511
    const/16 v12, 0x14

    .line 512
    .line 513
    aput-object v16, v5, v12

    .line 514
    .line 515
    const/16 v12, 0x15

    .line 516
    .line 517
    aput-object v10, v5, v12

    .line 518
    .line 519
    const/16 v12, 0x16

    .line 520
    .line 521
    aput-object v16, v5, v12

    .line 522
    .line 523
    const/16 v12, 0x17

    .line 524
    .line 525
    aput-object v10, v5, v12

    .line 526
    .line 527
    const/16 v10, 0x18

    .line 528
    .line 529
    aput-object v9, v5, v10

    .line 530
    .line 531
    invoke-static {v5}, Lׅ/i2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v5

    .line 535
    invoke-static/range {v41 .. v42}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 536
    .line 537
    .line 538
    move-result-object v9

    .line 539
    invoke-static/range {v41 .. v42}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 540
    .line 541
    .line 542
    move-result-object v10

    .line 543
    filled-new-array {v2, v0, v9, v10, v1}, [Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    move-result-object v1

    .line 547
    invoke-static {v4, v6, v5, v1}, Lׅ/vp0;->a(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)J

    .line 548
    .line 549
    .line 550
    move-result-wide v1

    .line 551
    cmp-long v5, v1, v21

    .line 552
    .line 553
    if-gtz v5, :cond_a

    .line 554
    .line 555
    new-instance v1, Ljava/lang/StringBuilder;

    .line 556
    .line 557
    invoke-direct {v1, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 558
    .line 559
    .line 560
    invoke-virtual {v1, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 561
    .line 562
    .line 563
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 564
    .line 565
    .line 566
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 567
    .line 568
    .line 569
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 570
    .line 571
    .line 572
    move-result-object v0

    .line 573
    invoke-static {v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 574
    .line 575
    .line 576
    :try_start_7
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 577
    .line 578
    .line 579
    return-void

    .line 580
    :catchall_2
    move-exception v0

    .line 581
    goto :goto_6

    .line 582
    :cond_a
    :try_start_8
    invoke-virtual/range {p1 .. p1}, Lׅ/je1;->l()Ljava/lang/String;

    .line 583
    .line 584
    .line 585
    move-result-object v5

    .line 586
    const-string v9, "cached_lyrics_id"

    .line 587
    .line 588
    invoke-static {v9}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 589
    .line 590
    .line 591
    move-result-object v9

    .line 592
    invoke-static {v8}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 593
    .line 594
    .line 595
    move-result-object v8

    .line 596
    const/16 v10, 0xb

    .line 597
    .line 598
    new-array v10, v10, [Ljava/lang/CharSequence;

    .line 599
    .line 600
    const-string v11, "UPDATE"

    .line 601
    .line 602
    const/16 v29, 0x0

    .line 603
    .line 604
    aput-object v11, v10, v29

    .line 605
    .line 606
    const/16 v30, 0x1

    .line 607
    .line 608
    aput-object v5, v10, v30

    .line 609
    .line 610
    const-string v5, "SET"

    .line 611
    .line 612
    aput-object v5, v10, v33

    .line 613
    .line 614
    aput-object v9, v10, v31

    .line 615
    .line 616
    aput-object v17, v10, v32

    .line 617
    .line 618
    aput-object v16, v10, v38

    .line 619
    .line 620
    aput-object v8, v10, v25

    .line 621
    .line 622
    const-string v5, "="

    .line 623
    .line 624
    aput-object v5, v10, v27

    .line 625
    .line 626
    const-string v5, "NULL"

    .line 627
    .line 628
    aput-object v5, v10, v26

    .line 629
    .line 630
    aput-object v19, v10, v28

    .line 631
    .line 632
    aput-object v45, v10, v34

    .line 633
    .line 634
    invoke-static {v10}, Lׅ/i2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 635
    .line 636
    .line 637
    move-result-object v5

    .line 638
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 639
    .line 640
    .line 641
    move-result-object v1

    .line 642
    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 643
    .line 644
    .line 645
    move-result-object v2

    .line 646
    const/4 v8, 0x2

    .line 647
    new-array v8, v8, [Ljava/lang/Long;

    .line 648
    .line 649
    const/16 v29, 0x0

    .line 650
    .line 651
    aput-object v1, v8, v29

    .line 652
    .line 653
    const/16 v30, 0x1

    .line 654
    .line 655
    aput-object v2, v8, v30

    .line 656
    .line 657
    invoke-virtual {v4, v5, v8}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 658
    .line 659
    .line 660
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 661
    .line 662
    .line 663
    :try_start_9
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 664
    .line 665
    .line 666
    new-instance v1, Ljava/lang/StringBuilder;

    .line 667
    .line 668
    invoke-direct {v1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 669
    .line 670
    .line 671
    invoke-virtual {v1, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 672
    .line 673
    .line 674
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 675
    .line 676
    .line 677
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 678
    .line 679
    .line 680
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 681
    .line 682
    .line 683
    move-result-object v0

    .line 684
    invoke-static {v6, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 685
    .line 686
    .line 687
    goto/16 :goto_7

    .line 688
    .line 689
    :goto_6
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 690
    .line 691
    .line 692
    throw v0

    .line 693
    :cond_b
    move-object/from16 v45, v5

    .line 694
    .line 695
    if-eqz v2, :cond_c

    .line 696
    .line 697
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 698
    .line 699
    .line 700
    :try_start_a
    invoke-static/range {v43 .. v43}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 701
    .line 702
    .line 703
    move-result-object v5

    .line 704
    invoke-static/range {v20 .. v20}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 705
    .line 706
    .line 707
    move-result-object v9

    .line 708
    invoke-static/range {v37 .. v37}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 709
    .line 710
    .line 711
    move-result-object v10

    .line 712
    invoke-static {v13}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 713
    .line 714
    .line 715
    move-result-object v11

    .line 716
    const/16 v12, 0x10

    .line 717
    .line 718
    new-array v12, v12, [Ljava/lang/CharSequence;

    .line 719
    .line 720
    const-string v13, "UPDATE"

    .line 721
    .line 722
    const/16 v29, 0x0

    .line 723
    .line 724
    aput-object v13, v12, v29

    .line 725
    .line 726
    const/16 v30, 0x1

    .line 727
    .line 728
    aput-object v18, v12, v30

    .line 729
    .line 730
    const-string v13, "SET"

    .line 731
    .line 732
    const/16 v33, 0x2

    .line 733
    .line 734
    aput-object v13, v12, v33

    .line 735
    .line 736
    aput-object v5, v12, v31

    .line 737
    .line 738
    aput-object v17, v12, v32

    .line 739
    .line 740
    aput-object v16, v12, v38

    .line 741
    .line 742
    aput-object v9, v12, v25

    .line 743
    .line 744
    aput-object v17, v12, v27

    .line 745
    .line 746
    aput-object v16, v12, v26

    .line 747
    .line 748
    aput-object v10, v12, v28

    .line 749
    .line 750
    aput-object v17, v12, v34

    .line 751
    .line 752
    const/16 v44, 0xb

    .line 753
    .line 754
    aput-object v16, v12, v44

    .line 755
    .line 756
    aput-object v11, v12, v23

    .line 757
    .line 758
    aput-object v17, v12, v36

    .line 759
    .line 760
    aput-object v19, v12, v35

    .line 761
    .line 762
    aput-object v45, v12, v24

    .line 763
    .line 764
    invoke-static {v12}, Lׅ/i2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 765
    .line 766
    .line 767
    move-result-object v5

    .line 768
    invoke-static/range {v41 .. v42}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 769
    .line 770
    .line 771
    move-result-object v9

    .line 772
    invoke-static/range {v39 .. v40}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 773
    .line 774
    .line 775
    move-result-object v10

    .line 776
    const/4 v11, 0x5

    .line 777
    new-array v12, v11, [Ljava/lang/Object;

    .line 778
    .line 779
    const/16 v29, 0x0

    .line 780
    .line 781
    aput-object v2, v12, v29

    .line 782
    .line 783
    const/16 v30, 0x1

    .line 784
    .line 785
    aput-object v0, v12, v30

    .line 786
    .line 787
    const/16 v33, 0x2

    .line 788
    .line 789
    aput-object v9, v12, v33

    .line 790
    .line 791
    aput-object v1, v12, v31

    .line 792
    .line 793
    aput-object v10, v12, v32

    .line 794
    .line 795
    invoke-virtual {v4, v5, v12}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 796
    .line 797
    .line 798
    invoke-virtual/range {p1 .. p1}, Lׅ/je1;->l()Ljava/lang/String;

    .line 799
    .line 800
    .line 801
    move-result-object v1

    .line 802
    invoke-static {v8}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 803
    .line 804
    .line 805
    move-result-object v2

    .line 806
    const/4 v5, 0x7

    .line 807
    new-array v5, v5, [Ljava/lang/CharSequence;

    .line 808
    .line 809
    const-string v8, "UPDATE"

    .line 810
    .line 811
    const/16 v29, 0x0

    .line 812
    .line 813
    aput-object v8, v5, v29

    .line 814
    .line 815
    const/16 v30, 0x1

    .line 816
    .line 817
    aput-object v1, v5, v30

    .line 818
    .line 819
    const-string v1, "SET"

    .line 820
    .line 821
    const/16 v33, 0x2

    .line 822
    .line 823
    aput-object v1, v5, v33

    .line 824
    .line 825
    aput-object v2, v5, v31

    .line 826
    .line 827
    const-string v1, "=NULL"

    .line 828
    .line 829
    aput-object v1, v5, v32

    .line 830
    .line 831
    const/16 v38, 0x5

    .line 832
    .line 833
    aput-object v19, v5, v38

    .line 834
    .line 835
    aput-object v45, v5, v25

    .line 836
    .line 837
    invoke-static {v5}, Lׅ/i2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 838
    .line 839
    .line 840
    move-result-object v1

    .line 841
    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 842
    .line 843
    .line 844
    move-result-object v2

    .line 845
    const/4 v8, 0x1

    .line 846
    new-array v5, v8, [Ljava/lang/Long;

    .line 847
    .line 848
    const/16 v29, 0x0

    .line 849
    .line 850
    aput-object v2, v5, v29

    .line 851
    .line 852
    invoke-virtual {v4, v1, v5}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 853
    .line 854
    .line 855
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 856
    .line 857
    .line 858
    :try_start_b
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 859
    .line 860
    .line 861
    new-instance v1, Ljava/lang/StringBuilder;

    .line 862
    .line 863
    invoke-direct {v1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 864
    .line 865
    .line 866
    invoke-virtual {v1, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 867
    .line 868
    .line 869
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 870
    .line 871
    .line 872
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 873
    .line 874
    .line 875
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 876
    .line 877
    .line 878
    move-result-object v0

    .line 879
    invoke-static {v6, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 880
    .line 881
    .line 882
    goto/16 :goto_7

    .line 883
    .line 884
    :catchall_3
    move-exception v0

    .line 885
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 886
    .line 887
    .line 888
    throw v0

    .line 889
    :cond_c
    const-string v24, "LyricsUpdaterAPI"

    .line 890
    .line 891
    const/4 v8, 0x1

    .line 892
    new-array v1, v8, [Ljava/lang/CharSequence;

    .line 893
    .line 894
    const-string v2, "IFNULL(LENGTH(cached_lyrics.content),-1)"

    .line 895
    .line 896
    const/16 v29, 0x0

    .line 897
    .line 898
    aput-object v2, v1, v29

    .line 899
    .line 900
    invoke-static {v1}, Lׅ/mr;->B([Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 901
    .line 902
    .line 903
    move-result-object v1

    .line 904
    const/16 v2, 0x8

    .line 905
    .line 906
    new-array v2, v2, [Ljava/lang/CharSequence;

    .line 907
    .line 908
    aput-object v1, v2, v29

    .line 909
    .line 910
    const-string v1, "FROM"

    .line 911
    .line 912
    const/16 v30, 0x1

    .line 913
    .line 914
    aput-object v1, v2, v30

    .line 915
    .line 916
    const/16 v33, 0x2

    .line 917
    .line 918
    aput-object v18, v2, v33

    .line 919
    .line 920
    aput-object v19, v2, v31

    .line 921
    .line 922
    aput-object v45, v2, v32

    .line 923
    .line 924
    const-string v1, "AND"

    .line 925
    .line 926
    const/16 v38, 0x5

    .line 927
    .line 928
    aput-object v1, v2, v38

    .line 929
    .line 930
    aput-object v20, v2, v25

    .line 931
    .line 932
    const/16 v27, 0x7

    .line 933
    .line 934
    aput-object v17, v2, v27

    .line 935
    .line 936
    invoke-static {v2}, Lׅ/i2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 937
    .line 938
    .line 939
    move-result-object v25

    .line 940
    invoke-static/range {v39 .. v40}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 941
    .line 942
    .line 943
    move-result-object v1

    .line 944
    filled-new-array {v1, v0}, [Ljava/lang/String;

    .line 945
    .line 946
    .line 947
    move-result-object v26

    .line 948
    const-wide/high16 v27, -0x8000000000000000L

    .line 949
    .line 950
    move-object/from16 v23, v4

    .line 951
    .line 952
    invoke-static/range {v23 .. v28}, Lׅ/vp0;->b(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;J)J

    .line 953
    .line 954
    .line 955
    move-result-wide v1

    .line 956
    const-wide/high16 v7, -0x8000000000000000L

    .line 957
    .line 958
    cmp-long v5, v1, v7

    .line 959
    .line 960
    if-nez v5, :cond_d

    .line 961
    .line 962
    new-instance v1, Ljava/lang/StringBuilder;

    .line 963
    .line 964
    invoke-direct {v1, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 965
    .line 966
    .line 967
    invoke-virtual {v1, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 968
    .line 969
    .line 970
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 971
    .line 972
    .line 973
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 974
    .line 975
    .line 976
    const-string v0, " !lyrics"

    .line 977
    .line 978
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 979
    .line 980
    .line 981
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 982
    .line 983
    .line 984
    move-result-object v0

    .line 985
    invoke-static {v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 986
    .line 987
    .line 988
    return-void

    .line 989
    :cond_d
    cmp-long v5, v1, v21

    .line 990
    .line 991
    if-ltz v5, :cond_e

    .line 992
    .line 993
    const/4 v13, 0x1

    .line 994
    goto :goto_8

    .line 995
    :cond_e
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 996
    .line 997
    .line 998
    const/4 v11, 0x5

    .line 999
    :try_start_c
    new-array v1, v11, [Ljava/lang/CharSequence;

    .line 1000
    .line 1001
    const-string v2, "DELETE FROM"

    .line 1002
    .line 1003
    const/16 v29, 0x0

    .line 1004
    .line 1005
    aput-object v2, v1, v29

    .line 1006
    .line 1007
    const/16 v30, 0x1

    .line 1008
    .line 1009
    aput-object v18, v1, v30

    .line 1010
    .line 1011
    const/16 v33, 0x2

    .line 1012
    .line 1013
    aput-object v19, v1, v33

    .line 1014
    .line 1015
    const-string v2, "_id"

    .line 1016
    .line 1017
    aput-object v2, v1, v31

    .line 1018
    .line 1019
    aput-object v17, v1, v32

    .line 1020
    .line 1021
    invoke-static {v1}, Lׅ/i2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 1022
    .line 1023
    .line 1024
    move-result-object v1

    .line 1025
    invoke-static/range {v39 .. v40}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1026
    .line 1027
    .line 1028
    move-result-object v2

    .line 1029
    const/4 v8, 0x1

    .line 1030
    new-array v5, v8, [Ljava/lang/Long;

    .line 1031
    .line 1032
    const/16 v29, 0x0

    .line 1033
    .line 1034
    aput-object v2, v5, v29

    .line 1035
    .line 1036
    invoke-virtual {v4, v1, v5}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 1037
    .line 1038
    .line 1039
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 1040
    .line 1041
    .line 1042
    :try_start_d
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1043
    .line 1044
    .line 1045
    new-instance v1, Ljava/lang/StringBuilder;

    .line 1046
    .line 1047
    invoke-direct {v1, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1048
    .line 1049
    .line 1050
    invoke-virtual {v1, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 1051
    .line 1052
    .line 1053
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1054
    .line 1055
    .line 1056
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1057
    .line 1058
    .line 1059
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v0

    .line 1063
    invoke-static {v6, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1064
    .line 1065
    .line 1066
    :goto_7
    const/4 v13, 0x0

    .line 1067
    :goto_8
    invoke-virtual/range {p0 .. p0}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 1068
    .line 1069
    .line 1070
    move-result-object v0

    .line 1071
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 1072
    .line 1073
    .line 1074
    const v1, 0x7f0d015b

    .line 1075
    .line 1076
    .line 1077
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 1078
    .line 1079
    .line 1080
    move-result-object v0

    .line 1081
    invoke-virtual/range {p0 .. p0}, Lcom/maxmpz/audioplayer/rest/RestProvider;->B()Lׅ/bf1;

    .line 1082
    .line 1083
    .line 1084
    move-result-object v1

    .line 1085
    invoke-virtual {v1}, Lׅ/bf1;->getLyrics()Lׅ/yg1;

    .line 1086
    .line 1087
    .line 1088
    move-result-object v1

    .line 1089
    const v2, 0x7f0d0049

    .line 1090
    .line 1091
    .line 1092
    const/4 v3, 0x0

    .line 1093
    invoke-interface {v0, v2, v3, v13, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1094
    .line 1095
    .line 1096
    return-void

    .line 1097
    :catchall_4
    move-exception v0

    .line 1098
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1099
    .line 1100
    .line 1101
    throw v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 1102
    :cond_f
    :try_start_e
    new-instance v1, Ljava/lang/StringBuilder;

    .line 1103
    .line 1104
    invoke-direct {v1, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1105
    .line 1106
    .line 1107
    invoke-virtual {v1, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 1108
    .line 1109
    .line 1110
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1111
    .line 1112
    .line 1113
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1114
    .line 1115
    .line 1116
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1117
    .line 1118
    .line 1119
    move-result-object v0

    .line 1120
    invoke-static {v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    .line 1121
    .line 1122
    .line 1123
    :try_start_f
    invoke-interface {v5}, Ljava/io/Closeable;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_0

    .line 1124
    .line 1125
    .line 1126
    return-void

    .line 1127
    :goto_9
    :try_start_10
    throw v1
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_5

    .line 1128
    :catchall_5
    move-exception v0

    .line 1129
    :try_start_11
    invoke-static {v5, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1130
    .line 1131
    .line 1132
    throw v0

    .line 1133
    :cond_10
    :goto_a
    new-instance v1, Ljava/lang/StringBuilder;

    .line 1134
    .line 1135
    invoke-direct {v1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1136
    .line 1137
    .line 1138
    invoke-virtual {v1, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 1139
    .line 1140
    .line 1141
    const-string v2, " !pak="

    .line 1142
    .line 1143
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1144
    .line 1145
    .line 1146
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1147
    .line 1148
    .line 1149
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1150
    .line 1151
    .line 1152
    move-result-object v0

    .line 1153
    invoke-static {v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_0

    .line 1154
    .line 1155
    .line 1156
    :cond_11
    return-void

    .line 1157
    :goto_b
    const-string v1, ""

    .line 1158
    .line 1159
    invoke-static {v6, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1160
    .line 1161
    .line 1162
    return-void
.end method

.method public static final p(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    packed-switch p0, :pswitch_data_1

    .line 5
    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    return-object p1

    .line 11
    :pswitch_0
    const-string p0, "DSD Raw"

    .line 12
    .line 13
    return-object p0

    .line 14
    :pswitch_1
    const-string p0, "DSD DoP"

    .line 15
    .line 16
    return-object p0

    .line 17
    :pswitch_2
    const-string p0, "32 (8.24) "

    .line 18
    .line 19
    :goto_0
    invoke-static {p0, p2}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :pswitch_3
    const-string p0, "24 "

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :pswitch_4
    const-string p0, "24-in-32 "

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :pswitch_5
    const-string p0, "16-in-32 "

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :pswitch_6
    const-string p0, "16-in-24 "

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :pswitch_7
    const-string p0, "64P "

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :pswitch_8
    const-string p0, "64 "

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :pswitch_9
    const-string p0, "Float64P"

    .line 43
    .line 44
    return-object p0

    .line 45
    :pswitch_a
    const-string p0, "Float32P"

    .line 46
    .line 47
    return-object p0

    .line 48
    :pswitch_b
    const-string p0, "32P "

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :pswitch_c
    const-string p0, "16P "

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :pswitch_d
    const-string p0, "8P "

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :pswitch_e
    const-string p0, "Float64"

    .line 58
    .line 59
    return-object p0

    .line 60
    :pswitch_f
    const-string p0, "Float32"

    .line 61
    .line 62
    return-object p0

    .line 63
    :pswitch_10
    const-string p0, "32 "

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :pswitch_11
    const-string p0, "16 "

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :pswitch_12
    const-string p0, "8 "

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :pswitch_13
    if-nez p1, :cond_1

    .line 73
    .line 74
    :goto_1
    const-string p0, "-"

    .line 75
    .line 76
    return-object p0

    .line 77
    :cond_1
    return-object p1

    .line 78
    nop

    .line 79
    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
    .end packed-switch

    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    :pswitch_data_1
    .packed-switch 0x11
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public static s(Ljava/lang/Integer;)Ljava/lang/String;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    if-eqz p0, :cond_4

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    if-eq p0, v0, :cond_3

    .line 12
    .line 13
    const/4 v0, 0x2

    .line 14
    if-eq p0, v0, :cond_2

    .line 15
    .line 16
    const/4 v0, 0x3

    .line 17
    if-eq p0, v0, :cond_1

    .line 18
    .line 19
    :goto_0
    const/4 p0, 0x0

    .line 20
    return-object p0

    .line 21
    :cond_1
    const-string p0, "REPEAT_ALL_AND_SHUFFLE"

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_2
    const-string p0, "REPEAT_SINGLE"

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_3
    const-string p0, "REPEAT_ALL"

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_4
    const-string p0, "REPEAT_OFF"

    .line 31
    .line 32
    return-object p0
.end method

.method public static final x(Lׅ/rt;Z)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/rt;->х:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/d82;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/d82;->x:[Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, [Lׅ/s51;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    array-length v2, v0

    .line 15
    const/4 v3, 0x0

    .line 16
    :goto_0
    if-ge v3, v2, :cond_1

    .line 17
    .line 18
    aget-object v4, v0, v3

    .line 19
    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    iget-object v4, v4, Lׅ/s51;->A:Landroid/view/View;

    .line 23
    .line 24
    instance-of v5, v4, Lׅ/ch0;

    .line 25
    .line 26
    if-eqz v5, :cond_0

    .line 27
    .line 28
    check-cast v4, Lׅ/ch0;

    .line 29
    .line 30
    invoke-interface {v4, p1}, Lׅ/ch0;->Р(Z)V

    .line 31
    .line 32
    .line 33
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-object p0, p0, Lׅ/rt;->X:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Lׅ/aj0;

    .line 39
    .line 40
    if-eqz p0, :cond_3

    .line 41
    .line 42
    invoke-virtual {p0}, Lׅ/aj0;->e()[Lׅ/s51;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    if-eqz p0, :cond_3

    .line 47
    .line 48
    array-length v0, p0

    .line 49
    :goto_1
    if-ge v1, v0, :cond_3

    .line 50
    .line 51
    aget-object v2, p0, v1

    .line 52
    .line 53
    if-eqz v2, :cond_2

    .line 54
    .line 55
    iget-object v2, v2, Lׅ/s51;->A:Landroid/view/View;

    .line 56
    .line 57
    instance-of v3, v2, Lׅ/ch0;

    .line 58
    .line 59
    if-eqz v3, :cond_2

    .line 60
    .line 61
    check-cast v2, Lׅ/ch0;

    .line 62
    .line 63
    invoke-interface {v2, p1}, Lׅ/ch0;->Р(Z)V

    .line 64
    .line 65
    .line 66
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    return-void
.end method

.method public static y(Landroid/view/View;)Lׅ/mm1;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    instance-of v1, p0, Lׅ/dm1;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    check-cast p0, Lׅ/dm1;

    .line 10
    .line 11
    check-cast p0, Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_1
    instance-of v1, p0, Landroid/view/ViewGroup;

    .line 17
    .line 18
    if-eqz v1, :cond_2

    .line 19
    .line 20
    check-cast p0, Landroid/view/ViewGroup;

    .line 21
    .line 22
    invoke-static {p0}, Lׅ/yn1;->у(Landroid/view/ViewGroup;)Lׅ/mm1;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    instance-of v1, p0, Landroid/view/ViewGroup;

    .line 32
    .line 33
    if-eqz v1, :cond_3

    .line 34
    .line 35
    check-cast p0, Landroid/view/ViewGroup;

    .line 36
    .line 37
    invoke-static {p0}, Lׅ/yn1;->у(Landroid/view/ViewGroup;)Lׅ/mm1;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    :cond_3
    return-object v0
.end method

.method public static final А(ILׅ/s51;)V
    .locals 5

    .line 1
    iget-boolean v0, p1, Lׅ/s51;->x:Z

    .line 2
    .line 3
    if-nez v0, :cond_9

    .line 4
    .line 5
    invoke-virtual {p1, p0}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_8

    .line 10
    .line 11
    invoke-virtual {p0}, Lׅ/bj0;->A()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_8

    .line 16
    .line 17
    iget-object p1, p1, Lׅ/s51;->A:Landroid/view/View;

    .line 18
    .line 19
    if-eqz p1, :cond_8

    .line 20
    .line 21
    iget v0, p0, Lׅ/bj0;->K:I

    .line 22
    .line 23
    and-int/lit16 v1, v0, 0x80

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    instance-of v1, p1, Lׅ/ch0;

    .line 28
    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, Lׅ/bj0;->Р()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-virtual {p0}, Lׅ/bj0;->B()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    move-object v3, p1

    .line 40
    check-cast v3, Lׅ/ch0;

    .line 41
    .line 42
    iget v4, p0, Lׅ/bj0;->х:I

    .line 43
    .line 44
    invoke-interface {v3, v4, v1, v2}, Lׅ/ch0;->T0(III)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_0

    .line 49
    .line 50
    and-int/lit8 v0, v0, -0x41

    .line 51
    .line 52
    :cond_0
    and-int/lit8 v1, v0, 0x40

    .line 53
    .line 54
    const/4 v2, 0x0

    .line 55
    if-eqz v1, :cond_1

    .line 56
    .line 57
    invoke-virtual {p0}, Lׅ/bj0;->Р()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    invoke-virtual {p0}, Lׅ/bj0;->B()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    invoke-static {v1, v3, p1, v2}, Lׅ/yn1;->n(IILandroid/view/View;Z)V

    .line 66
    .line 67
    .line 68
    :cond_1
    iget v1, p0, Lׅ/bj0;->B:I

    .line 69
    .line 70
    int-to-float v1, v1

    .line 71
    invoke-virtual {p1, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 72
    .line 73
    .line 74
    iget v1, p0, Lׅ/bj0;->В:I

    .line 75
    .line 76
    int-to-float v1, v1

    .line 77
    invoke-virtual {p1, v1}, Landroid/view/View;->setTranslationX(F)V

    .line 78
    .line 79
    .line 80
    and-int/lit8 v1, v0, 0x1

    .line 81
    .line 82
    if-eqz v1, :cond_2

    .line 83
    .line 84
    iget v1, p0, Lׅ/bj0;->Х:F

    .line 85
    .line 86
    invoke-virtual {p1, v1}, Landroid/view/View;->setScaleX(F)V

    .line 87
    .line 88
    .line 89
    :cond_2
    and-int/lit8 v1, v0, 0x2

    .line 90
    .line 91
    if-eqz v1, :cond_3

    .line 92
    .line 93
    iget v1, p0, Lׅ/bj0;->X:F

    .line 94
    .line 95
    invoke-virtual {p1, v1}, Landroid/view/View;->setScaleY(F)V

    .line 96
    .line 97
    .line 98
    :cond_3
    and-int/lit8 v1, v0, 0x4

    .line 99
    .line 100
    if-eqz v1, :cond_4

    .line 101
    .line 102
    iget v1, p0, Lׅ/bj0;->x:F

    .line 103
    .line 104
    invoke-virtual {p1, v1}, Landroid/view/View;->setRotation(F)V

    .line 105
    .line 106
    .line 107
    :cond_4
    and-int/lit8 v1, v0, 0x8

    .line 108
    .line 109
    if-eqz v1, :cond_5

    .line 110
    .line 111
    iget v1, p0, Lׅ/bj0;->y:F

    .line 112
    .line 113
    invoke-virtual {p1, v1}, Landroid/view/View;->setRotationX(F)V

    .line 114
    .line 115
    .line 116
    :cond_5
    and-int/lit8 v1, v0, 0x10

    .line 117
    .line 118
    if-eqz v1, :cond_6

    .line 119
    .line 120
    iget v1, p0, Lׅ/bj0;->у:F

    .line 121
    .line 122
    invoke-virtual {p1, v1}, Landroid/view/View;->setRotationY(F)V

    .line 123
    .line 124
    .line 125
    :cond_6
    and-int/lit8 v0, v0, 0x20

    .line 126
    .line 127
    if-eqz v0, :cond_7

    .line 128
    .line 129
    iget v0, p0, Lׅ/bj0;->К:F

    .line 130
    .line 131
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 132
    .line 133
    .line 134
    :cond_7
    iput v2, p0, Lׅ/bj0;->K:I

    .line 135
    .line 136
    :cond_8
    return-void

    .line 137
    :cond_9
    new-instance p0, Ljava/lang/RuntimeException;

    .line 138
    .line 139
    new-instance v0, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    const-string v1, "cached item="

    .line 142
    .line 143
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    throw p0
.end method

.method public static final В([I)Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    array-length v1, p0

    .line 4
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 5
    .line 6
    .line 7
    array-length v1, p0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_0

    .line 10
    .line 11
    add-int/lit8 v3, v2, 0x1

    .line 12
    .line 13
    aget v2, p0, v2

    .line 14
    .line 15
    xor-int/lit8 v2, v2, 0x5e

    .line 16
    .line 17
    int-to-char v2, v2

    .line 18
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    move v2, v3

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public static final К(I)I
    .locals 0

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    packed-switch p0, :pswitch_data_1

    .line 5
    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :pswitch_0
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :pswitch_1
    const/16 p0, 0x40

    .line 12
    .line 13
    return p0

    .line 14
    :pswitch_2
    const/16 p0, 0x35

    .line 15
    .line 16
    return p0

    .line 17
    :pswitch_3
    const/16 p0, 0x18

    .line 18
    .line 19
    return p0

    .line 20
    :pswitch_4
    const/16 p0, 0x20

    .line 21
    .line 22
    return p0

    .line 23
    :pswitch_5
    const/16 p0, 0x10

    .line 24
    .line 25
    return p0

    .line 26
    :pswitch_6
    const/16 p0, 0x8

    .line 27
    .line 28
    return p0

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
    .end packed-switch

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    :pswitch_data_1
    .packed-switch 0x13
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public static final Н(I)I
    .locals 1

    .line 1
    mul-int/lit8 p0, p0, 0x2

    .line 2
    .line 3
    sget-object v0, Lׅ/yn1;->А:[I

    .line 4
    .line 5
    aget p0, v0, p0

    .line 6
    .line 7
    return p0
.end method

.method public static О()[Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->g1:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    sget-object v0, Lׅ/a20;->a:Lׅ/mt1;

    .line 8
    .line 9
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget-object v0, Lׅ/je1;->P:[Ljava/lang/String;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    sget-object v0, Lׅ/je1;->р:[Ljava/lang/String;

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_1
    sget-object v0, Lׅ/a20;->a:Lׅ/mt1;

    .line 20
    .line 21
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    sget-object v0, Lׅ/je1;->Р:[Ljava/lang/String;

    .line 26
    .line 27
    return-object v0

    .line 28
    :cond_2
    sget-object v0, Lׅ/je1;->H:[Ljava/lang/String;

    .line 29
    .line 30
    return-object v0
.end method

.method public static Р(Landroid/content/Context;Landroid/content/ComponentName;)Landroid/content/Intent;
    .locals 2

    .line 1
    invoke-static {p0, p1}, Lׅ/yn1;->P(Landroid/content/Context;Landroid/content/ComponentName;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    new-instance v1, Landroid/content/ComponentName;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-direct {v1, p1, v0}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p0, v1}, Lׅ/yn1;->P(Landroid/content/Context;Landroid/content/ComponentName;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-nez p0, :cond_1

    .line 23
    .line 24
    invoke-static {v1}, Landroid/content/Intent;->makeMainActivity(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_1
    new-instance p0, Landroid/content/Intent;

    .line 30
    .line 31
    invoke-direct {p0}, Landroid/content/Intent;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method

.method public static С()Z
    .locals 3

    .line 1
    sget-object v0, Lׅ/yn1;->y:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget v1, Lׅ/yn1;->x:I

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    if-ne v1, v2, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    monitor-exit v0

    .line 13
    return v1

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    throw v1
.end method

.method public static Х(Landroid/content/Context;Ljava/lang/String;)I
    .locals 8

    .line 1
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p0, p1, v0, v1}, Landroid/content/Context;->checkPermission(Ljava/lang/String;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v3, -0x1

    .line 18
    if-ne v0, v3, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 22
    .line 23
    const/16 v4, 0x17

    .line 24
    .line 25
    if-lt v0, v4, :cond_1

    .line 26
    .line 27
    invoke-static {p1}, Lׅ/i2;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 p1, 0x0

    .line 33
    :goto_0
    const/4 v5, 0x0

    .line 34
    if-nez p1, :cond_2

    .line 35
    .line 36
    goto/16 :goto_6

    .line 37
    .line 38
    :cond_2
    if-nez v2, :cond_5

    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v2, v1}, Landroid/content/pm/PackageManager;->getPackagesForUid(I)[Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    if-eqz v2, :cond_4

    .line 49
    .line 50
    array-length v6, v2

    .line 51
    if-gtz v6, :cond_3

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_3
    aget-object v2, v2, v5

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_4
    :goto_1
    return v3

    .line 58
    :cond_5
    :goto_2
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    const/4 v7, 0x1

    .line 67
    if-ne v3, v1, :cond_a

    .line 68
    .line 69
    invoke-static {v6, v2}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_a

    .line 74
    .line 75
    const/16 v3, 0x1d

    .line 76
    .line 77
    if-lt v0, v3, :cond_9

    .line 78
    .line 79
    invoke-static {p0}, Lׅ/t8;->Х(Landroid/content/Context;)Landroid/app/AppOpsManager;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-nez v0, :cond_6

    .line 88
    .line 89
    const/4 v2, 0x1

    .line 90
    goto :goto_3

    .line 91
    :cond_6
    invoke-virtual {v0, p1, v3, v2}, Landroid/app/AppOpsManager;->checkOpNoThrow(Ljava/lang/String;ILjava/lang/String;)I

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    :goto_3
    if-eqz v2, :cond_7

    .line 96
    .line 97
    goto :goto_5

    .line 98
    :cond_7
    invoke-static {p0}, Lׅ/t8;->х(Landroid/content/Context;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    if-nez v0, :cond_8

    .line 103
    .line 104
    goto :goto_4

    .line 105
    :cond_8
    invoke-virtual {v0, p1, v1, p0}, Landroid/app/AppOpsManager;->checkOpNoThrow(Ljava/lang/String;ILjava/lang/String;)I

    .line 106
    .line 107
    .line 108
    move-result v7

    .line 109
    goto :goto_4

    .line 110
    :cond_9
    if-lt v0, v4, :cond_b

    .line 111
    .line 112
    invoke-static {p0}, Lׅ/i2;->О(Landroid/content/Context;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    check-cast p0, Landroid/app/AppOpsManager;

    .line 117
    .line 118
    invoke-static {p0, p1, v2}, Lׅ/i2;->c(Landroid/app/AppOpsManager;Ljava/lang/String;Ljava/lang/String;)I

    .line 119
    .line 120
    .line 121
    move-result v7

    .line 122
    goto :goto_4

    .line 123
    :cond_a
    if-lt v0, v4, :cond_b

    .line 124
    .line 125
    invoke-static {p0}, Lׅ/i2;->О(Landroid/content/Context;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    check-cast p0, Landroid/app/AppOpsManager;

    .line 130
    .line 131
    invoke-static {p0, p1, v2}, Lׅ/i2;->c(Landroid/app/AppOpsManager;Ljava/lang/String;Ljava/lang/String;)I

    .line 132
    .line 133
    .line 134
    move-result v7

    .line 135
    :cond_b
    :goto_4
    move v2, v7

    .line 136
    :goto_5
    if-nez v2, :cond_c

    .line 137
    .line 138
    :goto_6
    return v5

    .line 139
    :cond_c
    const/4 p0, -0x2

    .line 140
    return p0
.end method

.method public static о(Landroid/content/Context;JLjava/lang/String;Landroid/net/Uri;Ljava/lang/String;)V
    .locals 12

    .line 1
    move-object/from16 v0, p5

    .line 2
    .line 3
    new-instance v3, Landroid/content/ContentValues;

    .line 4
    .line 5
    invoke-direct {v3}, Landroid/content/ContentValues;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v3, v0, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v4, Landroid/os/Bundle;

    .line 12
    .line 13
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v1, "dialog_default_text"

    .line 17
    .line 18
    invoke-virtual {v4, v1, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const p3, 0x7f080867

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    const-string v1, "dialog_title"

    .line 29
    .line 30
    invoke-virtual {v4, v1, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string p3, "dialog_edit_field"

    .line 34
    .line 35
    invoke-virtual {v4, p3, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string p3, "dialog_edit_mode"

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    invoke-virtual {v4, p3, v0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 42
    .line 43
    .line 44
    const-string p3, "dialog_msg_on_update"

    .line 45
    .line 46
    const-string v1, "eq_preset_song_bind_data"

    .line 47
    .line 48
    invoke-virtual {v4, p3, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    new-instance v9, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 52
    .line 53
    new-array v2, v0, [J

    .line 54
    .line 55
    const/4 p3, 0x0

    .line 56
    aput-wide p1, v2, p3

    .line 57
    .line 58
    const/16 v5, 0x10

    .line 59
    .line 60
    move-object/from16 v1, p4

    .line 61
    .line 62
    move-object v0, v9

    .line 63
    invoke-direct/range {v0 .. v5}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 64
    .line 65
    .line 66
    const/4 v10, 0x0

    .line 67
    const/4 v11, 0x0

    .line 68
    const-string v6, "dialogs.EditNameActivity"

    .line 69
    .line 70
    const/4 v7, 0x0

    .line 71
    const/4 v8, 0x0

    .line 72
    move-object v5, p0

    .line 73
    invoke-static/range {v5 .. v11}, Lcom/maxmpz/widget/app/В;->К(Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public static final р(I)I
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_5

    .line 3
    .line 4
    const/16 v1, 0x8

    .line 5
    .line 6
    if-eq p0, v1, :cond_4

    .line 7
    .line 8
    const/16 v1, 0x10

    .line 9
    .line 10
    if-eq p0, v1, :cond_3

    .line 11
    .line 12
    const/16 v0, 0x18

    .line 13
    .line 14
    if-eq p0, v0, :cond_2

    .line 15
    .line 16
    const/16 v0, 0x20

    .line 17
    .line 18
    if-eq p0, v0, :cond_1

    .line 19
    .line 20
    const/16 v0, 0x40

    .line 21
    .line 22
    if-eq p0, v0, :cond_0

    .line 23
    .line 24
    const/4 p0, -0x1

    .line 25
    return p0

    .line 26
    :cond_0
    const/16 p0, 0xa

    .line 27
    .line 28
    return p0

    .line 29
    :cond_1
    const/4 p0, 0x2

    .line 30
    return p0

    .line 31
    :cond_2
    const/16 p0, 0x14

    .line 32
    .line 33
    return p0

    .line 34
    :cond_3
    return v0

    .line 35
    :cond_4
    const/4 p0, 0x0

    .line 36
    return p0

    .line 37
    :cond_5
    const/16 p0, 0x19

    .line 38
    .line 39
    return p0
.end method

.method public static с(III)I
    .locals 2

    .line 1
    and-int/lit8 p1, p1, 0x8

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    add-int/lit8 p0, p0, -0x1

    .line 6
    .line 7
    :cond_0
    if-gt p2, p0, :cond_1

    .line 8
    .line 9
    sub-int/2addr p0, p2

    .line 10
    return p0

    .line 11
    :cond_1
    new-instance p1, Ljava/io/IOException;

    .line 12
    .line 13
    const-string v0, "PROTOCOL_ERROR padding "

    .line 14
    .line 15
    const-string v1, " > remaining length "

    .line 16
    .line 17
    invoke-static {p2, v0, p0, v1}, Lׅ/cz0;->H(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-direct {p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p1
.end method

.method public static у(Landroid/view/ViewGroup;)Lׅ/mm1;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    :goto_0
    instance-of v1, p0, Lׅ/dm1;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    check-cast p0, Lׅ/dm1;

    .line 10
    .line 11
    check-cast p0, Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_1
    const v1, 0x7f0d0137

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lׅ/mm1;

    .line 24
    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    return-object v1

    .line 28
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    instance-of v1, p0, Landroid/view/ViewGroup;

    .line 33
    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    check-cast p0, Landroid/view/ViewGroup;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_3
    return-object v0
.end method

.method public static final varargs х([Lkotlin/Pair;)Landroid/os/Bundle;
    .locals 9

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    array-length v1, p0

    .line 4
    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(I)V

    .line 5
    .line 6
    .line 7
    array-length v1, p0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1d

    .line 10
    .line 11
    aget-object v3, p0, v2

    .line 12
    .line 13
    invoke-virtual {v3}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    check-cast v4, Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v3}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    if-nez v3, :cond_0

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-virtual {v0, v4, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    goto/16 :goto_1

    .line 30
    .line 31
    :cond_0
    instance-of v5, v3, Ljava/lang/Boolean;

    .line 32
    .line 33
    if-eqz v5, :cond_1

    .line 34
    .line 35
    check-cast v3, Ljava/lang/Boolean;

    .line 36
    .line 37
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 42
    .line 43
    .line 44
    goto/16 :goto_1

    .line 45
    .line 46
    :cond_1
    instance-of v5, v3, Ljava/lang/Byte;

    .line 47
    .line 48
    if-eqz v5, :cond_2

    .line 49
    .line 50
    check-cast v3, Ljava/lang/Number;

    .line 51
    .line 52
    invoke-virtual {v3}, Ljava/lang/Number;->byteValue()B

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putByte(Ljava/lang/String;B)V

    .line 57
    .line 58
    .line 59
    goto/16 :goto_1

    .line 60
    .line 61
    :cond_2
    instance-of v5, v3, Ljava/lang/Character;

    .line 62
    .line 63
    if-eqz v5, :cond_3

    .line 64
    .line 65
    check-cast v3, Ljava/lang/Character;

    .line 66
    .line 67
    invoke-virtual {v3}, Ljava/lang/Character;->charValue()C

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putChar(Ljava/lang/String;C)V

    .line 72
    .line 73
    .line 74
    goto/16 :goto_1

    .line 75
    .line 76
    :cond_3
    instance-of v5, v3, Ljava/lang/Double;

    .line 77
    .line 78
    if-eqz v5, :cond_4

    .line 79
    .line 80
    check-cast v3, Ljava/lang/Number;

    .line 81
    .line 82
    invoke-virtual {v3}, Ljava/lang/Number;->doubleValue()D

    .line 83
    .line 84
    .line 85
    move-result-wide v5

    .line 86
    invoke-virtual {v0, v4, v5, v6}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V

    .line 87
    .line 88
    .line 89
    goto/16 :goto_1

    .line 90
    .line 91
    :cond_4
    instance-of v5, v3, Ljava/lang/Float;

    .line 92
    .line 93
    if-eqz v5, :cond_5

    .line 94
    .line 95
    check-cast v3, Ljava/lang/Number;

    .line 96
    .line 97
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 102
    .line 103
    .line 104
    goto/16 :goto_1

    .line 105
    .line 106
    :cond_5
    instance-of v5, v3, Ljava/lang/Integer;

    .line 107
    .line 108
    if-eqz v5, :cond_6

    .line 109
    .line 110
    check-cast v3, Ljava/lang/Number;

    .line 111
    .line 112
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    invoke-virtual {v0, v4, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 117
    .line 118
    .line 119
    goto/16 :goto_1

    .line 120
    .line 121
    :cond_6
    instance-of v5, v3, Ljava/lang/Long;

    .line 122
    .line 123
    if-eqz v5, :cond_7

    .line 124
    .line 125
    check-cast v3, Ljava/lang/Number;

    .line 126
    .line 127
    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    .line 128
    .line 129
    .line 130
    move-result-wide v5

    .line 131
    invoke-virtual {v0, v4, v5, v6}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 132
    .line 133
    .line 134
    goto/16 :goto_1

    .line 135
    .line 136
    :cond_7
    instance-of v5, v3, Ljava/lang/Short;

    .line 137
    .line 138
    if-eqz v5, :cond_8

    .line 139
    .line 140
    check-cast v3, Ljava/lang/Number;

    .line 141
    .line 142
    invoke-virtual {v3}, Ljava/lang/Number;->shortValue()S

    .line 143
    .line 144
    .line 145
    move-result v3

    .line 146
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putShort(Ljava/lang/String;S)V

    .line 147
    .line 148
    .line 149
    goto/16 :goto_1

    .line 150
    .line 151
    :cond_8
    instance-of v5, v3, Landroid/os/Bundle;

    .line 152
    .line 153
    if-eqz v5, :cond_9

    .line 154
    .line 155
    check-cast v3, Landroid/os/Bundle;

    .line 156
    .line 157
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 158
    .line 159
    .line 160
    goto/16 :goto_1

    .line 161
    .line 162
    :cond_9
    instance-of v5, v3, Ljava/lang/CharSequence;

    .line 163
    .line 164
    if-eqz v5, :cond_a

    .line 165
    .line 166
    check-cast v3, Ljava/lang/CharSequence;

    .line 167
    .line 168
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 169
    .line 170
    .line 171
    goto/16 :goto_1

    .line 172
    .line 173
    :cond_a
    instance-of v5, v3, Landroid/os/Parcelable;

    .line 174
    .line 175
    if-eqz v5, :cond_b

    .line 176
    .line 177
    check-cast v3, Landroid/os/Parcelable;

    .line 178
    .line 179
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 180
    .line 181
    .line 182
    goto/16 :goto_1

    .line 183
    .line 184
    :cond_b
    instance-of v5, v3, [Z

    .line 185
    .line 186
    if-eqz v5, :cond_c

    .line 187
    .line 188
    check-cast v3, [Z

    .line 189
    .line 190
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putBooleanArray(Ljava/lang/String;[Z)V

    .line 191
    .line 192
    .line 193
    goto/16 :goto_1

    .line 194
    .line 195
    :cond_c
    instance-of v5, v3, [B

    .line 196
    .line 197
    if-eqz v5, :cond_d

    .line 198
    .line 199
    check-cast v3, [B

    .line 200
    .line 201
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 202
    .line 203
    .line 204
    goto/16 :goto_1

    .line 205
    .line 206
    :cond_d
    instance-of v5, v3, [C

    .line 207
    .line 208
    if-eqz v5, :cond_e

    .line 209
    .line 210
    check-cast v3, [C

    .line 211
    .line 212
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putCharArray(Ljava/lang/String;[C)V

    .line 213
    .line 214
    .line 215
    goto/16 :goto_1

    .line 216
    .line 217
    :cond_e
    instance-of v5, v3, [D

    .line 218
    .line 219
    if-eqz v5, :cond_f

    .line 220
    .line 221
    check-cast v3, [D

    .line 222
    .line 223
    invoke-virtual {v0, v4, v3}, Landroid/os/BaseBundle;->putDoubleArray(Ljava/lang/String;[D)V

    .line 224
    .line 225
    .line 226
    goto/16 :goto_1

    .line 227
    .line 228
    :cond_f
    instance-of v5, v3, [F

    .line 229
    .line 230
    if-eqz v5, :cond_10

    .line 231
    .line 232
    check-cast v3, [F

    .line 233
    .line 234
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putFloatArray(Ljava/lang/String;[F)V

    .line 235
    .line 236
    .line 237
    goto/16 :goto_1

    .line 238
    .line 239
    :cond_10
    instance-of v5, v3, [I

    .line 240
    .line 241
    if-eqz v5, :cond_11

    .line 242
    .line 243
    check-cast v3, [I

    .line 244
    .line 245
    invoke-virtual {v0, v4, v3}, Landroid/os/BaseBundle;->putIntArray(Ljava/lang/String;[I)V

    .line 246
    .line 247
    .line 248
    goto/16 :goto_1

    .line 249
    .line 250
    :cond_11
    instance-of v5, v3, [J

    .line 251
    .line 252
    if-eqz v5, :cond_12

    .line 253
    .line 254
    check-cast v3, [J

    .line 255
    .line 256
    invoke-virtual {v0, v4, v3}, Landroid/os/BaseBundle;->putLongArray(Ljava/lang/String;[J)V

    .line 257
    .line 258
    .line 259
    goto/16 :goto_1

    .line 260
    .line 261
    :cond_12
    instance-of v5, v3, [S

    .line 262
    .line 263
    if-eqz v5, :cond_13

    .line 264
    .line 265
    check-cast v3, [S

    .line 266
    .line 267
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putShortArray(Ljava/lang/String;[S)V

    .line 268
    .line 269
    .line 270
    goto/16 :goto_1

    .line 271
    .line 272
    :cond_13
    instance-of v5, v3, [Ljava/lang/Object;

    .line 273
    .line 274
    const/16 v6, 0x22

    .line 275
    .line 276
    const-string v7, " for key \""

    .line 277
    .line 278
    if-eqz v5, :cond_18

    .line 279
    .line 280
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 281
    .line 282
    .line 283
    move-result-object v5

    .line 284
    invoke-virtual {v5}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 285
    .line 286
    .line 287
    move-result-object v5

    .line 288
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    const-class v8, Landroid/os/Parcelable;

    .line 292
    .line 293
    invoke-virtual {v8, v5}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 294
    .line 295
    .line 296
    move-result v8

    .line 297
    if-eqz v8, :cond_14

    .line 298
    .line 299
    check-cast v3, [Landroid/os/Parcelable;

    .line 300
    .line 301
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 302
    .line 303
    .line 304
    goto/16 :goto_1

    .line 305
    .line 306
    :cond_14
    const-class v8, Ljava/lang/String;

    .line 307
    .line 308
    invoke-virtual {v8, v5}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 309
    .line 310
    .line 311
    move-result v8

    .line 312
    if-eqz v8, :cond_15

    .line 313
    .line 314
    check-cast v3, [Ljava/lang/String;

    .line 315
    .line 316
    invoke-virtual {v0, v4, v3}, Landroid/os/BaseBundle;->putStringArray(Ljava/lang/String;[Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    goto :goto_1

    .line 320
    :cond_15
    const-class v8, Ljava/lang/CharSequence;

    .line 321
    .line 322
    invoke-virtual {v8, v5}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 323
    .line 324
    .line 325
    move-result v8

    .line 326
    if-eqz v8, :cond_16

    .line 327
    .line 328
    check-cast v3, [Ljava/lang/CharSequence;

    .line 329
    .line 330
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putCharSequenceArray(Ljava/lang/String;[Ljava/lang/CharSequence;)V

    .line 331
    .line 332
    .line 333
    goto :goto_1

    .line 334
    :cond_16
    const-class v8, Ljava/io/Serializable;

    .line 335
    .line 336
    invoke-virtual {v8, v5}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 337
    .line 338
    .line 339
    move-result v8

    .line 340
    if-eqz v8, :cond_17

    .line 341
    .line 342
    check-cast v3, Ljava/io/Serializable;

    .line 343
    .line 344
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 345
    .line 346
    .line 347
    goto :goto_1

    .line 348
    :cond_17
    invoke-virtual {v5}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object p0

    .line 352
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 353
    .line 354
    new-instance v1, Ljava/lang/StringBuilder;

    .line 355
    .line 356
    const-string v2, "Illegal value array type "

    .line 357
    .line 358
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 362
    .line 363
    .line 364
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 365
    .line 366
    .line 367
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 368
    .line 369
    .line 370
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 371
    .line 372
    .line 373
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object p0

    .line 377
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 378
    .line 379
    .line 380
    throw v0

    .line 381
    :cond_18
    instance-of v5, v3, Ljava/io/Serializable;

    .line 382
    .line 383
    if-eqz v5, :cond_19

    .line 384
    .line 385
    check-cast v3, Ljava/io/Serializable;

    .line 386
    .line 387
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 388
    .line 389
    .line 390
    goto :goto_1

    .line 391
    :cond_19
    instance-of v5, v3, Landroid/os/IBinder;

    .line 392
    .line 393
    if-eqz v5, :cond_1a

    .line 394
    .line 395
    check-cast v3, Landroid/os/IBinder;

    .line 396
    .line 397
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putBinder(Ljava/lang/String;Landroid/os/IBinder;)V

    .line 398
    .line 399
    .line 400
    goto :goto_1

    .line 401
    :cond_1a
    instance-of v5, v3, Landroid/util/Size;

    .line 402
    .line 403
    if-eqz v5, :cond_1b

    .line 404
    .line 405
    check-cast v3, Landroid/util/Size;

    .line 406
    .line 407
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putSize(Ljava/lang/String;Landroid/util/Size;)V

    .line 408
    .line 409
    .line 410
    goto :goto_1

    .line 411
    :cond_1b
    instance-of v5, v3, Landroid/util/SizeF;

    .line 412
    .line 413
    if-eqz v5, :cond_1c

    .line 414
    .line 415
    check-cast v3, Landroid/util/SizeF;

    .line 416
    .line 417
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putSizeF(Ljava/lang/String;Landroid/util/SizeF;)V

    .line 418
    .line 419
    .line 420
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 421
    .line 422
    goto/16 :goto_0

    .line 423
    .line 424
    :cond_1c
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 425
    .line 426
    .line 427
    move-result-object p0

    .line 428
    invoke-virtual {p0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    move-result-object p0

    .line 432
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 433
    .line 434
    new-instance v1, Ljava/lang/StringBuilder;

    .line 435
    .line 436
    const-string v2, "Illegal value type "

    .line 437
    .line 438
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 442
    .line 443
    .line 444
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 445
    .line 446
    .line 447
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 448
    .line 449
    .line 450
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 451
    .line 452
    .line 453
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object p0

    .line 457
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 458
    .line 459
    .line 460
    throw v0

    .line 461
    :cond_1d
    return-object v0
.end method


# virtual methods
.method public abstract H([Landroid/text/InputFilter;)[Landroid/text/InputFilter;
.end method

.method public abstract m(Z)V
.end method

.method public abstract q(Z)V
.end method

.method public abstract r()V
.end method
