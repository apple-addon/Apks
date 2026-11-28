.class public abstract Lׅ/cy0;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final A:Ljava/lang/Object;

.field public static final B:Lׅ/g00;

.field public static K:Ljava/lang/Boolean;

.field public static final X:[Ljava/lang/Integer;

.field public static final x:Lׅ/cc0;

.field public static y:Ljava/lang/Boolean;

.field public static final А:Lׅ/g00;

.field public static final В:Lׅ/g00;

.field public static К:Ljava/lang/Boolean;

.field public static final Х:[B

.field public static у:Ljava/lang/Boolean;

.field public static final х:[B


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lׅ/g00;

    .line 2
    .line 3
    const-string v1, "NO_DECISION"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/g00;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/cy0;->В:Lׅ/g00;

    .line 10
    .line 11
    new-instance v0, Lׅ/g00;

    .line 12
    .line 13
    const-string v1, "UNDEFINED"

    .line 14
    .line 15
    invoke-direct {v0, v1, v2}, Lׅ/g00;-><init>(Ljava/lang/String;I)V

    .line 16
    .line 17
    .line 18
    sput-object v0, Lׅ/cy0;->B:Lׅ/g00;

    .line 19
    .line 20
    new-instance v0, Lׅ/g00;

    .line 21
    .line 22
    const-string v1, "REUSABLE_CLAIMED"

    .line 23
    .line 24
    invoke-direct {v0, v1, v2}, Lׅ/g00;-><init>(Ljava/lang/String;I)V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lׅ/cy0;->А:Lׅ/g00;

    .line 28
    .line 29
    new-instance v0, Ljava/lang/Object;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lׅ/cy0;->A:Ljava/lang/Object;

    .line 35
    .line 36
    const/4 v0, 0x4

    .line 37
    new-array v1, v0, [B

    .line 38
    .line 39
    fill-array-data v1, :array_0

    .line 40
    .line 41
    .line 42
    sput-object v1, Lׅ/cy0;->х:[B

    .line 43
    .line 44
    new-array v0, v0, [B

    .line 45
    .line 46
    fill-array-data v0, :array_1

    .line 47
    .line 48
    .line 49
    sput-object v0, Lׅ/cy0;->Х:[B

    .line 50
    .line 51
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const/4 v1, 0x3

    .line 56
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    new-array v2, v2, [Ljava/lang/Integer;

    .line 61
    .line 62
    const/4 v3, 0x0

    .line 63
    aput-object v0, v2, v3

    .line 64
    .line 65
    const/4 v0, 0x1

    .line 66
    aput-object v1, v2, v0

    .line 67
    .line 68
    sput-object v2, Lׅ/cy0;->X:[Ljava/lang/Integer;

    .line 69
    .line 70
    new-instance v0, Lׅ/cc0;

    .line 71
    .line 72
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 73
    .line 74
    .line 75
    sput-object v0, Lׅ/cy0;->x:Lׅ/cc0;

    .line 76
    .line 77
    return-void

    .line 78
    nop

    .line 79
    :array_0
    .array-data 1
        0x70t
        0x72t
        0x6ft
        0x0t
    .end array-data

    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    :array_1
    .array-data 1
        0x70t
        0x72t
        0x6dt
        0x0t
    .end array-data
.end method

.method public static final A(Lׅ/x61;FZILׅ/rj0;ZZ)V
    .locals 5

    .line 1
    invoke-virtual {p0, p3}, Lׅ/x61;->В(I)Lׅ/sj0;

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
    invoke-virtual {p0, p3}, Lׅ/x61;->В(I)Lׅ/sj0;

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
    invoke-virtual {v0}, Lׅ/sj0;->A()Z

    .line 23
    .line 24
    .line 25
    move-result p6

    .line 26
    if-nez p6, :cond_10

    .line 27
    .line 28
    iget-object p6, p0, Lׅ/x61;->A:Landroid/view/View;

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
    invoke-virtual {p3}, Lׅ/sj0;->A()Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-nez v4, :cond_6

    .line 46
    .line 47
    instance-of p0, p6, Lׅ/th0;

    .line 48
    .line 49
    if-eqz p0, :cond_5

    .line 50
    .line 51
    iget p0, v0, Lׅ/sj0;->х:I

    .line 52
    .line 53
    iget p2, p3, Lׅ/sj0;->х:I

    .line 54
    .line 55
    if-eq p0, p2, :cond_5

    .line 56
    .line 57
    move-object p4, p6

    .line 58
    check-cast p4, Lׅ/th0;

    .line 59
    .line 60
    if-eqz p5, :cond_3

    .line 61
    .line 62
    invoke-interface {p4}, Lׅ/th0;->Q()I

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    if-eq p0, p2, :cond_4

    .line 67
    .line 68
    invoke-virtual {p3}, Lׅ/sj0;->Р()I

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    invoke-virtual {p3}, Lׅ/sj0;->B()I

    .line 73
    .line 74
    .line 75
    move-result p5

    .line 76
    invoke-interface {p4, p2, p0, p5}, Lׅ/th0;->G0(III)V

    .line 77
    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_3
    invoke-interface {p4}, Lׅ/th0;->Q()I

    .line 81
    .line 82
    .line 83
    move-result p2

    .line 84
    if-eq p2, p0, :cond_4

    .line 85
    .line 86
    invoke-virtual {v0}, Lׅ/sj0;->Р()I

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    invoke-virtual {v0}, Lׅ/sj0;->B()I

    .line 91
    .line 92
    .line 93
    move-result p5

    .line 94
    invoke-interface {p4, p0, p2, p5}, Lׅ/th0;->G0(III)V

    .line 95
    .line 96
    .line 97
    :cond_4
    :goto_3
    invoke-interface {p4, p1}, Lׅ/th0;->о(F)V

    .line 98
    .line 99
    .line 100
    iget p0, v0, Lׅ/sj0;->K:I

    .line 101
    .line 102
    and-int/lit16 p0, p0, -0x81

    .line 103
    .line 104
    iput p0, v0, Lׅ/sj0;->K:I

    .line 105
    .line 106
    goto :goto_4

    .line 107
    :cond_5
    const/4 v1, 0x0

    .line 108
    :goto_4
    invoke-virtual {v0}, Lׅ/sj0;->Р()I

    .line 109
    .line 110
    .line 111
    move-result p0

    .line 112
    invoke-virtual {p3}, Lׅ/sj0;->Р()I

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    invoke-static {p0, p1, v3}, Lcom/auris/utils/Utils;->X(IIF)I

    .line 117
    .line 118
    .line 119
    move-result p0

    .line 120
    invoke-virtual {v0}, Lׅ/sj0;->B()I

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    invoke-virtual {p3}, Lׅ/sj0;->B()I

    .line 125
    .line 126
    .line 127
    move-result p2

    .line 128
    invoke-static {p1, p2, v3}, Lcom/auris/utils/Utils;->X(IIF)I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    invoke-static {p0, p1, p6, v1}, Lׅ/cy0;->z(IILandroid/view/View;Z)V

    .line 133
    .line 134
    .line 135
    iget p0, v0, Lׅ/sj0;->B:I

    .line 136
    .line 137
    iget p1, p3, Lׅ/sj0;->B:I

    .line 138
    .line 139
    invoke-static {p0, p1, v3}, Lcom/auris/utils/Utils;->X(IIF)I

    .line 140
    .line 141
    .line 142
    move-result p0

    .line 143
    iget p1, v0, Lׅ/sj0;->В:I

    .line 144
    .line 145
    iget p2, p3, Lׅ/sj0;->В:I

    .line 146
    .line 147
    invoke-static {p1, p2, v3}, Lcom/auris/utils/Utils;->X(IIF)I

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
    iget p0, v0, Lׅ/sj0;->Х:F

    .line 160
    .line 161
    iget p1, p3, Lׅ/sj0;->Х:F

    .line 162
    .line 163
    invoke-static {v3, p0, p1}, Lcom/auris/utils/Utils;->Х(FFF)F

    .line 164
    .line 165
    .line 166
    move-result p0

    .line 167
    invoke-virtual {p6, p0}, Landroid/view/View;->setScaleX(F)V

    .line 168
    .line 169
    .line 170
    iget p0, v0, Lׅ/sj0;->X:F

    .line 171
    .line 172
    iget p1, p3, Lׅ/sj0;->X:F

    .line 173
    .line 174
    invoke-static {v3, p0, p1}, Lcom/auris/utils/Utils;->Х(FFF)F

    .line 175
    .line 176
    .line 177
    move-result p0

    .line 178
    invoke-virtual {p6, p0}, Landroid/view/View;->setScaleY(F)V

    .line 179
    .line 180
    .line 181
    iget p0, v0, Lׅ/sj0;->x:F

    .line 182
    .line 183
    iget p1, p3, Lׅ/sj0;->x:F

    .line 184
    .line 185
    invoke-static {v3, p0, p1}, Lcom/auris/utils/Utils;->Х(FFF)F

    .line 186
    .line 187
    .line 188
    move-result p0

    .line 189
    invoke-virtual {p6, p0}, Landroid/view/View;->setRotation(F)V

    .line 190
    .line 191
    .line 192
    iget p0, v0, Lׅ/sj0;->y:F

    .line 193
    .line 194
    iget p1, p3, Lׅ/sj0;->y:F

    .line 195
    .line 196
    invoke-static {v3, p0, p1}, Lcom/auris/utils/Utils;->Х(FFF)F

    .line 197
    .line 198
    .line 199
    move-result p0

    .line 200
    invoke-virtual {p6, p0}, Landroid/view/View;->setRotationX(F)V

    .line 201
    .line 202
    .line 203
    iget p0, v0, Lׅ/sj0;->у:F

    .line 204
    .line 205
    iget p1, p3, Lׅ/sj0;->у:F

    .line 206
    .line 207
    invoke-static {v3, p0, p1}, Lcom/auris/utils/Utils;->Х(FFF)F

    .line 208
    .line 209
    .line 210
    move-result p0

    .line 211
    invoke-virtual {p6, p0}, Landroid/view/View;->setRotationY(F)V

    .line 212
    .line 213
    .line 214
    iget p0, v0, Lׅ/sj0;->К:F

    .line 215
    .line 216
    iget p1, p3, Lׅ/sj0;->К:F

    .line 217
    .line 218
    invoke-static {v3, p0, p1}, Lcom/auris/utils/Utils;->Х(FFF)F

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
    invoke-virtual {p4, v0, p0, v3, v1}, Lׅ/rj0;->j(Lׅ/sj0;Lׅ/x61;FZ)V

    .line 231
    .line 232
    .line 233
    iget p0, v0, Lׅ/sj0;->K:I

    .line 234
    .line 235
    and-int/lit16 p1, p0, 0x80

    .line 236
    .line 237
    if-eqz p1, :cond_8

    .line 238
    .line 239
    instance-of p1, p6, Lׅ/th0;

    .line 240
    .line 241
    if-eqz p1, :cond_8

    .line 242
    .line 243
    move-object p1, p6

    .line 244
    check-cast p1, Lׅ/th0;

    .line 245
    .line 246
    iget p2, v0, Lׅ/sj0;->х:I

    .line 247
    .line 248
    invoke-virtual {v0}, Lׅ/sj0;->Р()I

    .line 249
    .line 250
    .line 251
    move-result p3

    .line 252
    invoke-virtual {v0}, Lׅ/sj0;->B()I

    .line 253
    .line 254
    .line 255
    move-result p4

    .line 256
    invoke-interface {p1, p2, p3, p4}, Lׅ/th0;->S0(III)Z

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
    invoke-virtual {v0}, Lׅ/sj0;->Р()I

    .line 264
    .line 265
    .line 266
    move-result p1

    .line 267
    invoke-virtual {v0}, Lׅ/sj0;->B()I

    .line 268
    .line 269
    .line 270
    move-result p2

    .line 271
    invoke-static {p1, p2, p6, v2}, Lׅ/cy0;->z(IILandroid/view/View;Z)V

    .line 272
    .line 273
    .line 274
    :cond_9
    iget p1, v0, Lׅ/sj0;->В:I

    .line 275
    .line 276
    int-to-float p1, p1

    .line 277
    invoke-virtual {p6, p1}, Landroid/view/View;->setTranslationX(F)V

    .line 278
    .line 279
    .line 280
    iget p1, v0, Lׅ/sj0;->B:I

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
    iget p1, v0, Lׅ/sj0;->Х:F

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
    iget p1, v0, Lׅ/sj0;->X:F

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
    iget p1, v0, Lׅ/sj0;->x:F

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
    iget p1, v0, Lׅ/sj0;->y:F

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
    iget p1, v0, Lׅ/sj0;->у:F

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
    iget p0, v0, Lׅ/sj0;->К:F

    .line 336
    .line 337
    invoke-virtual {p6, p0}, Landroid/view/View;->setAlpha(F)V

    .line 338
    .line 339
    .line 340
    :cond_f
    iput v2, v0, Lׅ/sj0;->K:I

    .line 341
    .line 342
    :cond_10
    return-void
.end method

.method public static B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    :cond_1
    :goto_0
    return-void
.end method

.method public static final C(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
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
    invoke-static {p0, p2}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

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
    const-string p0, "24/32 "

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :pswitch_5
    const-string p0, "16/32 "

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :pswitch_6
    const-string p0, "16/24 "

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

.method public static final D(Landroid/view/View;Ljava/lang/String;)V
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/auris/widget/base/FastTextView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/auris/widget/base/FastTextView;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/auris/widget/base/FastTextView;->p(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    const-string v0, "null cannot be cast to non-null type com.auris.widget.base.TextView"

    .line 12
    .line 13
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    check-cast p0, Lcom/auris/widget/base/TextView;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public static final E(Ljava/lang/String;)[B
    .locals 2

    .line 1
    sget-object v0, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v1, Ljava/util/zip/GZIPOutputStream;

    .line 13
    .line 14
    invoke-direct {v1, v0}, Ljava/util/zip/GZIPOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p0}, Ljava/io/OutputStream;->write([B)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/io/OutputStream;->close()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public static F(Ljava/io/ByteArrayOutputStream;[B[Lׅ/uu;)Z
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    sget-object v3, Lׅ/u31;->К:[B

    .line 8
    .line 9
    sget-object v4, Lׅ/u31;->у:[B

    .line 10
    .line 11
    sget-object v5, Lׅ/u31;->X:[B

    .line 12
    .line 13
    invoke-static {v1, v5}, Ljava/util/Arrays;->equals([B[B)Z

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    const/4 v7, 0x4

    .line 18
    const/4 v8, 0x0

    .line 19
    const/4 v9, 0x1

    .line 20
    if-eqz v6, :cond_f

    .line 21
    .line 22
    new-instance v1, Ljava/util/ArrayList;

    .line 23
    .line 24
    const/4 v3, 0x3

    .line 25
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 26
    .line 27
    .line 28
    new-instance v4, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {v4, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 31
    .line 32
    .line 33
    new-instance v6, Ljava/io/ByteArrayOutputStream;

    .line 34
    .line 35
    invoke-direct {v6}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 36
    .line 37
    .line 38
    :try_start_0
    array-length v10, v2

    .line 39
    invoke-static {v6, v10}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 40
    .line 41
    .line 42
    const/4 v10, 0x2

    .line 43
    const/4 v11, 0x0

    .line 44
    const/4 v12, 0x2

    .line 45
    :goto_0
    array-length v13, v2

    .line 46
    if-ge v11, v13, :cond_0

    .line 47
    .line 48
    aget-object v13, v2, v11

    .line 49
    .line 50
    iget-wide v14, v13, Lׅ/uu;->А:J

    .line 51
    .line 52
    invoke-static {v6, v14, v15, v7}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 53
    .line 54
    .line 55
    iget-wide v14, v13, Lׅ/uu;->A:J

    .line 56
    .line 57
    invoke-static {v6, v14, v15, v7}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 58
    .line 59
    .line 60
    iget v14, v13, Lׅ/uu;->X:I

    .line 61
    .line 62
    int-to-long v14, v14

    .line 63
    invoke-static {v6, v14, v15, v7}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 64
    .line 65
    .line 66
    iget-object v14, v13, Lׅ/uu;->В:Ljava/lang/String;

    .line 67
    .line 68
    iget-object v13, v13, Lׅ/uu;->B:Ljava/lang/String;

    .line 69
    .line 70
    invoke-static {v14, v13, v5}, Lׅ/cy0;->Р(Ljava/lang/String;Ljava/lang/String;[B)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v13

    .line 74
    add-int/lit8 v12, v12, 0xe

    .line 75
    .line 76
    sget-object v14, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 77
    .line 78
    invoke-virtual {v13, v14}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 79
    .line 80
    .line 81
    move-result-object v15

    .line 82
    array-length v15, v15

    .line 83
    invoke-static {v6, v15}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 84
    .line 85
    .line 86
    add-int/2addr v12, v15

    .line 87
    invoke-virtual {v13, v14}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 88
    .line 89
    .line 90
    move-result-object v13

    .line 91
    invoke-virtual {v6, v13}, Ljava/io/OutputStream;->write([B)V

    .line 92
    .line 93
    .line 94
    add-int/lit8 v11, v11, 0x1

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :goto_1
    move-object v1, v0

    .line 98
    goto/16 :goto_12

    .line 99
    .line 100
    :catchall_0
    move-exception v0

    .line 101
    goto :goto_1

    .line 102
    :cond_0
    invoke-virtual {v6}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    array-length v11, v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 107
    const-string v13, ", does not match actual size "

    .line 108
    .line 109
    const-string v14, "Expected size "

    .line 110
    .line 111
    if-ne v12, v11, :cond_e

    .line 112
    .line 113
    :try_start_1
    new-instance v11, Lׅ/qb2;

    .line 114
    .line 115
    invoke-direct {v11, v9, v5, v8}, Lׅ/qb2;-><init>(I[BZ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 116
    .line 117
    .line 118
    invoke-virtual {v6}, Ljava/io/ByteArrayOutputStream;->close()V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    new-instance v5, Ljava/io/ByteArrayOutputStream;

    .line 125
    .line 126
    invoke-direct {v5}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 127
    .line 128
    .line 129
    const/4 v6, 0x0

    .line 130
    const/4 v11, 0x0

    .line 131
    :goto_2
    :try_start_2
    array-length v12, v2

    .line 132
    if-ge v6, v12, :cond_2

    .line 133
    .line 134
    aget-object v12, v2, v6

    .line 135
    .line 136
    invoke-static {v5, v6}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 137
    .line 138
    .line 139
    add-int/lit8 v11, v11, 0x4

    .line 140
    .line 141
    iget v15, v12, Lׅ/uu;->х:I

    .line 142
    .line 143
    invoke-static {v5, v15}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 144
    .line 145
    .line 146
    iget v15, v12, Lׅ/uu;->х:I

    .line 147
    .line 148
    mul-int/lit8 v15, v15, 0x2

    .line 149
    .line 150
    add-int/2addr v11, v15

    .line 151
    iget-object v12, v12, Lׅ/uu;->x:[I

    .line 152
    .line 153
    array-length v15, v12

    .line 154
    const/16 p1, 0x2

    .line 155
    .line 156
    const/4 v10, 0x0

    .line 157
    const/16 v16, 0x0

    .line 158
    .line 159
    :goto_3
    if-ge v10, v15, :cond_1

    .line 160
    .line 161
    aget v17, v12, v10

    .line 162
    .line 163
    sub-int v8, v17, v16

    .line 164
    .line 165
    invoke-static {v5, v8}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 166
    .line 167
    .line 168
    add-int/lit8 v10, v10, 0x1

    .line 169
    .line 170
    move/from16 v16, v17

    .line 171
    .line 172
    const/4 v8, 0x0

    .line 173
    goto :goto_3

    .line 174
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 175
    .line 176
    const/4 v8, 0x0

    .line 177
    const/4 v10, 0x2

    .line 178
    goto :goto_2

    .line 179
    :goto_4
    move-object v1, v0

    .line 180
    goto/16 :goto_10

    .line 181
    .line 182
    :catchall_1
    move-exception v0

    .line 183
    goto :goto_4

    .line 184
    :cond_2
    const/16 p1, 0x2

    .line 185
    .line 186
    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 187
    .line 188
    .line 189
    move-result-object v6

    .line 190
    array-length v8, v6

    .line 191
    if-ne v11, v8, :cond_d

    .line 192
    .line 193
    new-instance v8, Lׅ/qb2;

    .line 194
    .line 195
    invoke-direct {v8, v3, v6, v9}, Lׅ/qb2;-><init>(I[BZ)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 196
    .line 197
    .line 198
    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->close()V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    new-instance v3, Ljava/io/ByteArrayOutputStream;

    .line 205
    .line 206
    invoke-direct {v3}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 207
    .line 208
    .line 209
    const/4 v5, 0x0

    .line 210
    const/4 v6, 0x0

    .line 211
    :goto_5
    :try_start_3
    array-length v8, v2

    .line 212
    if-ge v5, v8, :cond_4

    .line 213
    .line 214
    aget-object v8, v2, v5

    .line 215
    .line 216
    iget-object v10, v8, Lׅ/uu;->y:Ljava/util/TreeMap;

    .line 217
    .line 218
    invoke-virtual {v10}, Ljava/util/TreeMap;->entrySet()Ljava/util/Set;

    .line 219
    .line 220
    .line 221
    move-result-object v10

    .line 222
    invoke-interface {v10}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 223
    .line 224
    .line 225
    move-result-object v10

    .line 226
    const/4 v11, 0x0

    .line 227
    :goto_6
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 228
    .line 229
    .line 230
    move-result v12

    .line 231
    if-eqz v12, :cond_3

    .line 232
    .line 233
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v12

    .line 237
    check-cast v12, Ljava/util/Map$Entry;

    .line 238
    .line 239
    invoke-interface {v12}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v12

    .line 243
    check-cast v12, Ljava/lang/Integer;

    .line 244
    .line 245
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 246
    .line 247
    .line 248
    move-result v12

    .line 249
    or-int/2addr v11, v12

    .line 250
    goto :goto_6

    .line 251
    :cond_3
    new-instance v10, Ljava/io/ByteArrayOutputStream;

    .line 252
    .line 253
    invoke-direct {v10}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 254
    .line 255
    .line 256
    :try_start_4
    invoke-static {v10, v11, v8}, Lׅ/cy0;->R(Ljava/io/ByteArrayOutputStream;ILׅ/uu;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v10}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 260
    .line 261
    .line 262
    move-result-object v12
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_5

    .line 263
    :try_start_5
    invoke-virtual {v10}, Ljava/io/ByteArrayOutputStream;->close()V

    .line 264
    .line 265
    .line 266
    new-instance v10, Ljava/io/ByteArrayOutputStream;

    .line 267
    .line 268
    invoke-direct {v10}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 269
    .line 270
    .line 271
    :try_start_6
    invoke-static {v10, v8}, Lׅ/cy0;->S(Ljava/io/ByteArrayOutputStream;Lׅ/uu;)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v10}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 275
    .line 276
    .line 277
    move-result-object v8
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 278
    :try_start_7
    invoke-virtual {v10}, Ljava/io/ByteArrayOutputStream;->close()V

    .line 279
    .line 280
    .line 281
    invoke-static {v3, v5}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 282
    .line 283
    .line 284
    array-length v10, v12

    .line 285
    add-int/lit8 v10, v10, 0x2

    .line 286
    .line 287
    array-length v15, v8

    .line 288
    add-int/2addr v10, v15

    .line 289
    add-int/lit8 v6, v6, 0x6

    .line 290
    .line 291
    move v15, v5

    .line 292
    move/from16 v16, v6

    .line 293
    .line 294
    int-to-long v5, v10

    .line 295
    invoke-static {v3, v5, v6, v7}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 296
    .line 297
    .line 298
    invoke-static {v3, v11}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {v3, v12}, Ljava/io/OutputStream;->write([B)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v3, v8}, Ljava/io/OutputStream;->write([B)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 305
    .line 306
    .line 307
    add-int v6, v16, v10

    .line 308
    .line 309
    add-int/lit8 v5, v15, 0x1

    .line 310
    .line 311
    goto :goto_5

    .line 312
    :catchall_2
    move-exception v0

    .line 313
    move-object v1, v0

    .line 314
    goto/16 :goto_e

    .line 315
    .line 316
    :catchall_3
    move-exception v0

    .line 317
    move-object v1, v0

    .line 318
    :try_start_8
    invoke-virtual {v10}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 319
    .line 320
    .line 321
    goto :goto_7

    .line 322
    :catchall_4
    move-exception v0

    .line 323
    :try_start_9
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 324
    .line 325
    .line 326
    :goto_7
    throw v1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 327
    :catchall_5
    move-exception v0

    .line 328
    move-object v1, v0

    .line 329
    :try_start_a
    invoke-virtual {v10}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_6

    .line 330
    .line 331
    .line 332
    goto :goto_8

    .line 333
    :catchall_6
    move-exception v0

    .line 334
    :try_start_b
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 335
    .line 336
    .line 337
    :goto_8
    throw v1

    .line 338
    :cond_4
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 339
    .line 340
    .line 341
    move-result-object v2

    .line 342
    array-length v5, v2

    .line 343
    if-ne v6, v5, :cond_c

    .line 344
    .line 345
    new-instance v5, Lׅ/qb2;

    .line 346
    .line 347
    invoke-direct {v5, v7, v2, v9}, Lׅ/qb2;-><init>(I[BZ)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 348
    .line 349
    .line 350
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 354
    .line 355
    .line 356
    int-to-long v2, v7

    .line 357
    add-long/2addr v2, v2

    .line 358
    const-wide/16 v5, 0x4

    .line 359
    .line 360
    add-long/2addr v2, v5

    .line 361
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 362
    .line 363
    .line 364
    move-result v5

    .line 365
    mul-int/lit8 v5, v5, 0x10

    .line 366
    .line 367
    int-to-long v5, v5

    .line 368
    add-long/2addr v2, v5

    .line 369
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 370
    .line 371
    .line 372
    move-result v5

    .line 373
    int-to-long v5, v5

    .line 374
    invoke-static {v0, v5, v6, v7}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 375
    .line 376
    .line 377
    const/4 v5, 0x0

    .line 378
    :goto_9
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 379
    .line 380
    .line 381
    move-result v6

    .line 382
    if-ge v5, v6, :cond_b

    .line 383
    .line 384
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v6

    .line 388
    check-cast v6, Lׅ/qb2;

    .line 389
    .line 390
    iget v8, v6, Lׅ/qb2;->В:I

    .line 391
    .line 392
    iget-object v10, v6, Lׅ/qb2;->B:[B

    .line 393
    .line 394
    const/4 v11, 0x1

    .line 395
    if-eq v8, v11, :cond_9

    .line 396
    .line 397
    const/4 v11, 0x2

    .line 398
    if-eq v8, v11, :cond_8

    .line 399
    .line 400
    const/4 v11, 0x3

    .line 401
    if-eq v8, v11, :cond_7

    .line 402
    .line 403
    const/4 v11, 0x4

    .line 404
    if-eq v8, v11, :cond_6

    .line 405
    .line 406
    const/4 v11, 0x5

    .line 407
    if-ne v8, v11, :cond_5

    .line 408
    .line 409
    const-wide/16 v11, 0x4

    .line 410
    .line 411
    goto :goto_a

    .line 412
    :cond_5
    const/4 v0, 0x0

    .line 413
    throw v0

    .line 414
    :cond_6
    const-wide/16 v11, 0x3

    .line 415
    .line 416
    goto :goto_a

    .line 417
    :cond_7
    const-wide/16 v11, 0x2

    .line 418
    .line 419
    goto :goto_a

    .line 420
    :cond_8
    const-wide/16 v11, 0x1

    .line 421
    .line 422
    goto :goto_a

    .line 423
    :cond_9
    const-wide/16 v11, 0x0

    .line 424
    .line 425
    :goto_a
    invoke-static {v0, v11, v12, v7}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 426
    .line 427
    .line 428
    invoke-static {v0, v2, v3, v7}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 429
    .line 430
    .line 431
    iget-boolean v6, v6, Lׅ/qb2;->А:Z

    .line 432
    .line 433
    if-eqz v6, :cond_a

    .line 434
    .line 435
    array-length v6, v10

    .line 436
    int-to-long v11, v6

    .line 437
    invoke-static {v10}, Lׅ/cm2;->К([B)[B

    .line 438
    .line 439
    .line 440
    move-result-object v6

    .line 441
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 442
    .line 443
    .line 444
    array-length v8, v6

    .line 445
    int-to-long v13, v8

    .line 446
    invoke-static {v0, v13, v14, v7}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 447
    .line 448
    .line 449
    invoke-static {v0, v11, v12, v7}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 450
    .line 451
    .line 452
    array-length v6, v6

    .line 453
    :goto_b
    int-to-long v10, v6

    .line 454
    add-long/2addr v2, v10

    .line 455
    goto :goto_c

    .line 456
    :cond_a
    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 457
    .line 458
    .line 459
    array-length v6, v10

    .line 460
    int-to-long v11, v6

    .line 461
    invoke-static {v0, v11, v12, v7}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 462
    .line 463
    .line 464
    const-wide/16 v11, 0x0

    .line 465
    .line 466
    invoke-static {v0, v11, v12, v7}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 467
    .line 468
    .line 469
    array-length v6, v10

    .line 470
    goto :goto_b

    .line 471
    :goto_c
    add-int/lit8 v5, v5, 0x1

    .line 472
    .line 473
    goto :goto_9

    .line 474
    :cond_b
    const/4 v8, 0x0

    .line 475
    :goto_d
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 476
    .line 477
    .line 478
    move-result v1

    .line 479
    if-ge v8, v1, :cond_17

    .line 480
    .line 481
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 482
    .line 483
    .line 484
    move-result-object v1

    .line 485
    check-cast v1, [B

    .line 486
    .line 487
    invoke-virtual {v0, v1}, Ljava/io/OutputStream;->write([B)V

    .line 488
    .line 489
    .line 490
    add-int/lit8 v8, v8, 0x1

    .line 491
    .line 492
    goto :goto_d

    .line 493
    :cond_c
    :try_start_c
    new-instance v0, Ljava/lang/StringBuilder;

    .line 494
    .line 495
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 496
    .line 497
    .line 498
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 499
    .line 500
    .line 501
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 502
    .line 503
    .line 504
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 505
    .line 506
    .line 507
    array-length v1, v2

    .line 508
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 509
    .line 510
    .line 511
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v0

    .line 515
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 516
    .line 517
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 518
    .line 519
    .line 520
    throw v1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    .line 521
    :goto_e
    :try_start_d
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_7

    .line 522
    .line 523
    .line 524
    goto :goto_f

    .line 525
    :catchall_7
    move-exception v0

    .line 526
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 527
    .line 528
    .line 529
    :goto_f
    throw v1

    .line 530
    :cond_d
    :try_start_e
    new-instance v0, Ljava/lang/StringBuilder;

    .line 531
    .line 532
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 533
    .line 534
    .line 535
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 536
    .line 537
    .line 538
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 539
    .line 540
    .line 541
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 542
    .line 543
    .line 544
    array-length v1, v6

    .line 545
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 546
    .line 547
    .line 548
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 549
    .line 550
    .line 551
    move-result-object v0

    .line 552
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 553
    .line 554
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 555
    .line 556
    .line 557
    throw v1
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    .line 558
    :goto_10
    :try_start_f
    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_8

    .line 559
    .line 560
    .line 561
    goto :goto_11

    .line 562
    :catchall_8
    move-exception v0

    .line 563
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 564
    .line 565
    .line 566
    :goto_11
    throw v1

    .line 567
    :cond_e
    :try_start_10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 568
    .line 569
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 570
    .line 571
    .line 572
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 573
    .line 574
    .line 575
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 576
    .line 577
    .line 578
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 579
    .line 580
    .line 581
    array-length v1, v5

    .line 582
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 583
    .line 584
    .line 585
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 586
    .line 587
    .line 588
    move-result-object v0

    .line 589
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 590
    .line 591
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 592
    .line 593
    .line 594
    throw v1
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_0

    .line 595
    :goto_12
    :try_start_11
    invoke-virtual {v6}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_9

    .line 596
    .line 597
    .line 598
    goto :goto_13

    .line 599
    :catchall_9
    move-exception v0

    .line 600
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 601
    .line 602
    .line 603
    :goto_13
    throw v1

    .line 604
    :cond_f
    sget-object v5, Lׅ/u31;->x:[B

    .line 605
    .line 606
    invoke-static {v1, v5}, Ljava/util/Arrays;->equals([B[B)Z

    .line 607
    .line 608
    .line 609
    move-result v6

    .line 610
    if-eqz v6, :cond_10

    .line 611
    .line 612
    invoke-static {v2, v5}, Lׅ/cy0;->Н([Lׅ/uu;[B)[B

    .line 613
    .line 614
    .line 615
    move-result-object v1

    .line 616
    array-length v2, v2

    .line 617
    int-to-long v2, v2

    .line 618
    invoke-static {v0, v2, v3, v9}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 619
    .line 620
    .line 621
    array-length v2, v1

    .line 622
    int-to-long v2, v2

    .line 623
    invoke-static {v0, v2, v3, v7}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 624
    .line 625
    .line 626
    invoke-static {v1}, Lׅ/cm2;->К([B)[B

    .line 627
    .line 628
    .line 629
    move-result-object v1

    .line 630
    array-length v2, v1

    .line 631
    int-to-long v2, v2

    .line 632
    invoke-static {v0, v2, v3, v7}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 633
    .line 634
    .line 635
    invoke-virtual {v0, v1}, Ljava/io/OutputStream;->write([B)V

    .line 636
    .line 637
    .line 638
    return v9

    .line 639
    :cond_10
    invoke-static {v1, v4}, Ljava/util/Arrays;->equals([B[B)Z

    .line 640
    .line 641
    .line 642
    move-result v5

    .line 643
    if-eqz v5, :cond_13

    .line 644
    .line 645
    array-length v1, v2

    .line 646
    int-to-long v5, v1

    .line 647
    invoke-static {v0, v5, v6, v9}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 648
    .line 649
    .line 650
    array-length v1, v2

    .line 651
    const/4 v3, 0x0

    .line 652
    :goto_14
    if-ge v3, v1, :cond_17

    .line 653
    .line 654
    aget-object v5, v2, v3

    .line 655
    .line 656
    iget-object v6, v5, Lׅ/uu;->y:Ljava/util/TreeMap;

    .line 657
    .line 658
    invoke-virtual {v6}, Ljava/util/TreeMap;->size()I

    .line 659
    .line 660
    .line 661
    move-result v6

    .line 662
    mul-int/lit8 v6, v6, 0x4

    .line 663
    .line 664
    iget-object v8, v5, Lׅ/uu;->В:Ljava/lang/String;

    .line 665
    .line 666
    iget-object v10, v5, Lׅ/uu;->B:Ljava/lang/String;

    .line 667
    .line 668
    invoke-static {v8, v10, v4}, Lׅ/cy0;->Р(Ljava/lang/String;Ljava/lang/String;[B)Ljava/lang/String;

    .line 669
    .line 670
    .line 671
    move-result-object v8

    .line 672
    sget-object v10, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 673
    .line 674
    invoke-virtual {v8, v10}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 675
    .line 676
    .line 677
    move-result-object v11

    .line 678
    array-length v11, v11

    .line 679
    invoke-static {v0, v11}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 680
    .line 681
    .line 682
    iget-object v11, v5, Lׅ/uu;->x:[I

    .line 683
    .line 684
    array-length v11, v11

    .line 685
    invoke-static {v0, v11}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 686
    .line 687
    .line 688
    int-to-long v11, v6

    .line 689
    invoke-static {v0, v11, v12, v7}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 690
    .line 691
    .line 692
    iget-wide v11, v5, Lׅ/uu;->А:J

    .line 693
    .line 694
    invoke-static {v0, v11, v12, v7}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 695
    .line 696
    .line 697
    invoke-virtual {v8, v10}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 698
    .line 699
    .line 700
    move-result-object v6

    .line 701
    invoke-virtual {v0, v6}, Ljava/io/OutputStream;->write([B)V

    .line 702
    .line 703
    .line 704
    iget-object v6, v5, Lׅ/uu;->y:Ljava/util/TreeMap;

    .line 705
    .line 706
    invoke-virtual {v6}, Ljava/util/TreeMap;->keySet()Ljava/util/Set;

    .line 707
    .line 708
    .line 709
    move-result-object v6

    .line 710
    invoke-interface {v6}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 711
    .line 712
    .line 713
    move-result-object v6

    .line 714
    :goto_15
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 715
    .line 716
    .line 717
    move-result v8

    .line 718
    if-eqz v8, :cond_11

    .line 719
    .line 720
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 721
    .line 722
    .line 723
    move-result-object v8

    .line 724
    check-cast v8, Ljava/lang/Integer;

    .line 725
    .line 726
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 727
    .line 728
    .line 729
    move-result v8

    .line 730
    invoke-static {v0, v8}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 731
    .line 732
    .line 733
    const/4 v8, 0x0

    .line 734
    invoke-static {v0, v8}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 735
    .line 736
    .line 737
    goto :goto_15

    .line 738
    :cond_11
    iget-object v5, v5, Lׅ/uu;->x:[I

    .line 739
    .line 740
    array-length v6, v5

    .line 741
    const/4 v8, 0x0

    .line 742
    :goto_16
    if-ge v8, v6, :cond_12

    .line 743
    .line 744
    aget v10, v5, v8

    .line 745
    .line 746
    invoke-static {v0, v10}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 747
    .line 748
    .line 749
    add-int/lit8 v8, v8, 0x1

    .line 750
    .line 751
    goto :goto_16

    .line 752
    :cond_12
    add-int/lit8 v3, v3, 0x1

    .line 753
    .line 754
    goto :goto_14

    .line 755
    :cond_13
    sget-object v4, Lׅ/u31;->y:[B

    .line 756
    .line 757
    invoke-static {v1, v4}, Ljava/util/Arrays;->equals([B[B)Z

    .line 758
    .line 759
    .line 760
    move-result v5

    .line 761
    if-eqz v5, :cond_14

    .line 762
    .line 763
    invoke-static {v2, v4}, Lׅ/cy0;->Н([Lׅ/uu;[B)[B

    .line 764
    .line 765
    .line 766
    move-result-object v1

    .line 767
    array-length v2, v2

    .line 768
    int-to-long v2, v2

    .line 769
    invoke-static {v0, v2, v3, v9}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 770
    .line 771
    .line 772
    array-length v2, v1

    .line 773
    int-to-long v2, v2

    .line 774
    invoke-static {v0, v2, v3, v7}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 775
    .line 776
    .line 777
    invoke-static {v1}, Lׅ/cm2;->К([B)[B

    .line 778
    .line 779
    .line 780
    move-result-object v1

    .line 781
    array-length v2, v1

    .line 782
    int-to-long v2, v2

    .line 783
    invoke-static {v0, v2, v3, v7}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 784
    .line 785
    .line 786
    invoke-virtual {v0, v1}, Ljava/io/OutputStream;->write([B)V

    .line 787
    .line 788
    .line 789
    return v9

    .line 790
    :cond_14
    invoke-static {v1, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 791
    .line 792
    .line 793
    move-result v1

    .line 794
    if-eqz v1, :cond_18

    .line 795
    .line 796
    array-length v1, v2

    .line 797
    invoke-static {v0, v1}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 798
    .line 799
    .line 800
    array-length v1, v2

    .line 801
    const/4 v8, 0x0

    .line 802
    :goto_17
    if-ge v8, v1, :cond_17

    .line 803
    .line 804
    aget-object v4, v2, v8

    .line 805
    .line 806
    iget-object v5, v4, Lׅ/uu;->В:Ljava/lang/String;

    .line 807
    .line 808
    iget-object v6, v4, Lׅ/uu;->y:Ljava/util/TreeMap;

    .line 809
    .line 810
    iget-object v10, v4, Lׅ/uu;->B:Ljava/lang/String;

    .line 811
    .line 812
    invoke-static {v5, v10, v3}, Lׅ/cy0;->Р(Ljava/lang/String;Ljava/lang/String;[B)Ljava/lang/String;

    .line 813
    .line 814
    .line 815
    move-result-object v5

    .line 816
    sget-object v10, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 817
    .line 818
    invoke-virtual {v5, v10}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 819
    .line 820
    .line 821
    move-result-object v11

    .line 822
    array-length v11, v11

    .line 823
    invoke-static {v0, v11}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 824
    .line 825
    .line 826
    invoke-virtual {v6}, Ljava/util/TreeMap;->size()I

    .line 827
    .line 828
    .line 829
    move-result v11

    .line 830
    invoke-static {v0, v11}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 831
    .line 832
    .line 833
    iget-object v11, v4, Lׅ/uu;->x:[I

    .line 834
    .line 835
    array-length v11, v11

    .line 836
    invoke-static {v0, v11}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 837
    .line 838
    .line 839
    iget-wide v11, v4, Lׅ/uu;->А:J

    .line 840
    .line 841
    invoke-static {v0, v11, v12, v7}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 842
    .line 843
    .line 844
    invoke-virtual {v5, v10}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 845
    .line 846
    .line 847
    move-result-object v5

    .line 848
    invoke-virtual {v0, v5}, Ljava/io/OutputStream;->write([B)V

    .line 849
    .line 850
    .line 851
    invoke-virtual {v6}, Ljava/util/TreeMap;->keySet()Ljava/util/Set;

    .line 852
    .line 853
    .line 854
    move-result-object v5

    .line 855
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 856
    .line 857
    .line 858
    move-result-object v5

    .line 859
    :goto_18
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 860
    .line 861
    .line 862
    move-result v6

    .line 863
    if-eqz v6, :cond_15

    .line 864
    .line 865
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 866
    .line 867
    .line 868
    move-result-object v6

    .line 869
    check-cast v6, Ljava/lang/Integer;

    .line 870
    .line 871
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 872
    .line 873
    .line 874
    move-result v6

    .line 875
    invoke-static {v0, v6}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 876
    .line 877
    .line 878
    goto :goto_18

    .line 879
    :cond_15
    iget-object v4, v4, Lׅ/uu;->x:[I

    .line 880
    .line 881
    array-length v5, v4

    .line 882
    const/4 v6, 0x0

    .line 883
    :goto_19
    if-ge v6, v5, :cond_16

    .line 884
    .line 885
    aget v10, v4, v6

    .line 886
    .line 887
    invoke-static {v0, v10}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 888
    .line 889
    .line 890
    add-int/lit8 v6, v6, 0x1

    .line 891
    .line 892
    goto :goto_19

    .line 893
    :cond_16
    add-int/lit8 v8, v8, 0x1

    .line 894
    .line 895
    goto :goto_17

    .line 896
    :cond_17
    return v9

    .line 897
    :cond_18
    const/16 v18, 0x0

    .line 898
    .line 899
    return v18
.end method

.method public static final G(Ljava/io/BufferedReader;Ljava/lang/String;Lׅ/np;)Lׅ/pr;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :cond_0
    const/4 v1, 0x0

    .line 3
    :try_start_0
    invoke-virtual {p0}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    if-nez v2, :cond_1

    .line 8
    .line 9
    goto :goto_3

    .line 10
    :cond_1
    const-string v3, "Preamp:"

    .line 11
    .line 12
    invoke-static {v2, v3}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_2

    .line 17
    .line 18
    invoke-static {p0, v2, p2}, Lׅ/cy0;->J(Ljava/io/BufferedReader;Ljava/lang/String;Lׅ/np;)Lׅ/pr;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    :goto_0
    move-object v1, p0

    .line 23
    goto :goto_1

    .line 24
    :catchall_0
    move-exception p0

    .line 25
    goto :goto_4

    .line 26
    :cond_2
    const-string v3, "GraphicEQ:"

    .line 27
    .line 28
    invoke-static {v2, v3}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_5

    .line 33
    .line 34
    invoke-static {v2}, Lׅ/cy0;->I(Ljava/lang/String;)Lׅ/pr;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    goto :goto_0

    .line 39
    :goto_1
    if-eqz v1, :cond_4

    .line 40
    .line 41
    if-eqz p1, :cond_4

    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-nez p0, :cond_3

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_3
    invoke-static {p1}, Lׅ/uh;->G(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-static {p0}, Lׅ/uh;->u(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    iput-object p0, v1, Lׅ/pr;->Х:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    :cond_4
    :goto_2
    return-object v1

    .line 61
    :cond_5
    add-int/lit8 v0, v0, 0x1

    .line 62
    .line 63
    const/16 v2, 0x64

    .line 64
    .line 65
    if-lt v0, v2, :cond_0

    .line 66
    .line 67
    :goto_3
    return-object v1

    .line 68
    :goto_4
    const-string p1, "DSPIModelAutoEqSerializer"

    .line 69
    .line 70
    const-string p2, ""

    .line 71
    .line 72
    invoke-static {p1, p2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 73
    .line 74
    .line 75
    return-object v1
.end method

.method public static final H(Lׅ/ev;Z)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/ev;->х:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/n82;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, [Lׅ/x61;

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
    iget-object v4, v4, Lׅ/x61;->A:Landroid/view/View;

    .line 23
    .line 24
    instance-of v5, v4, Lׅ/th0;

    .line 25
    .line 26
    if-eqz v5, :cond_0

    .line 27
    .line 28
    check-cast v4, Lׅ/th0;

    .line 29
    .line 30
    invoke-interface {v4, p1}, Lׅ/th0;->Р(Z)V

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
    iget-object p0, p0, Lׅ/ev;->X:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Lׅ/rj0;

    .line 39
    .line 40
    if-eqz p0, :cond_3

    .line 41
    .line 42
    invoke-virtual {p0}, Lׅ/rj0;->e()[Lׅ/x61;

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
    iget-object v2, v2, Lׅ/x61;->A:Landroid/view/View;

    .line 56
    .line 57
    instance-of v3, v2, Lׅ/th0;

    .line 58
    .line 59
    if-eqz v3, :cond_2

    .line 60
    .line 61
    check-cast v2, Lׅ/th0;

    .line 62
    .line 63
    invoke-interface {v2, p1}, Lׅ/th0;->Р(Z)V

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

.method public static I(Ljava/lang/String;)Lׅ/pr;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "GraphicEQ:"

    .line 4
    .line 5
    const/4 v2, 0x6

    .line 6
    const/4 v6, 0x0

    .line 7
    invoke-static {v0, v1, v6, v2}, Lkotlin/text/StringsKt;->р(Ljava/lang/CharSequence;Ljava/lang/String;II)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v7, -0x1

    .line 12
    if-ne v1, v7, :cond_0

    .line 13
    .line 14
    goto/16 :goto_4

    .line 15
    .line 16
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 17
    .line 18
    .line 19
    move-result v8

    .line 20
    const/16 v2, 0x10

    .line 21
    .line 22
    new-array v3, v2, [I

    .line 23
    .line 24
    new-array v2, v2, [F

    .line 25
    .line 26
    add-int/lit8 v1, v1, 0xb

    .line 27
    .line 28
    const/4 v4, 0x1

    .line 29
    new-array v5, v4, [I

    .line 30
    .line 31
    move-object v9, v2

    .line 32
    move-object v10, v3

    .line 33
    const/4 v11, -0x1

    .line 34
    const/4 v12, 0x0

    .line 35
    const/4 v13, 0x0

    .line 36
    :goto_0
    if-lt v1, v8, :cond_1

    .line 37
    .line 38
    goto/16 :goto_4

    .line 39
    .line 40
    :cond_1
    aput v7, v5, v6

    .line 41
    .line 42
    invoke-static {v1, v0}, Lcom/auris/utils/ParseUtils;->X(ILjava/lang/String;)I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    const/16 v3, 0xa

    .line 47
    .line 48
    const/4 v4, -0x1

    .line 49
    const/4 v2, -0x1

    .line 50
    invoke-static/range {v0 .. v5}, Lcom/auris/utils/ParseUtils;->A(Ljava/lang/String;IIII[I)I

    .line 51
    .line 52
    .line 53
    move-result v14

    .line 54
    if-eq v14, v7, :cond_7

    .line 55
    .line 56
    if-gt v14, v11, :cond_2

    .line 57
    .line 58
    goto/16 :goto_4

    .line 59
    .line 60
    :cond_2
    aget v2, v5, v6

    .line 61
    .line 62
    if-le v2, v1, :cond_8

    .line 63
    .line 64
    if-ge v2, v8, :cond_8

    .line 65
    .line 66
    invoke-static {v2, v0}, Lcom/auris/utils/ParseUtils;->X(ILjava/lang/String;)I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    aput v7, v5, v6

    .line 71
    .line 72
    const/4 v2, -0x1

    .line 73
    const-wide/high16 v3, 0x7ff8000000000000L    # Double.NaN

    .line 74
    .line 75
    invoke-static/range {v0 .. v5}, Lcom/auris/utils/ParseUtils;->А(Ljava/lang/String;IID[I)D

    .line 76
    .line 77
    .line 78
    move-result-wide v2

    .line 79
    invoke-static {v2, v3}, Ljava/lang/Double;->isNaN(D)Z

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    if-nez v4, :cond_8

    .line 84
    .line 85
    array-length v4, v10

    .line 86
    const/high16 v11, 0x3fe00000    # 1.75f

    .line 87
    .line 88
    const/16 v15, 0x8

    .line 89
    .line 90
    if-ne v12, v4, :cond_3

    .line 91
    .line 92
    int-to-float v4, v12

    .line 93
    mul-float v4, v4, v11

    .line 94
    .line 95
    float-to-int v4, v4

    .line 96
    invoke-static {v15, v4}, Ljava/lang/Math;->max(II)I

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    const/high16 v16, 0x3fe00000    # 1.75f

    .line 101
    .line 102
    new-array v11, v4, [I

    .line 103
    .line 104
    invoke-static {v12, v4}, Ljava/lang/Math;->min(II)I

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    invoke-static {v10, v6, v11, v6, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 109
    .line 110
    .line 111
    move-object v10, v11

    .line 112
    goto :goto_1

    .line 113
    :cond_3
    const/high16 v16, 0x3fe00000    # 1.75f

    .line 114
    .line 115
    move-object v11, v10

    .line 116
    :goto_1
    add-int/lit8 v4, v12, 0x1

    .line 117
    .line 118
    aput v14, v10, v12

    .line 119
    .line 120
    double-to-float v2, v2

    .line 121
    const/high16 v3, 0x40c00000    # 6.0f

    .line 122
    .line 123
    add-float/2addr v2, v3

    .line 124
    const/high16 v3, 0x41700000    # 15.0f

    .line 125
    .line 126
    div-float/2addr v2, v3

    .line 127
    array-length v3, v9

    .line 128
    if-ne v13, v3, :cond_4

    .line 129
    .line 130
    int-to-float v3, v13

    .line 131
    mul-float v3, v3, v16

    .line 132
    .line 133
    float-to-int v3, v3

    .line 134
    invoke-static {v15, v3}, Ljava/lang/Math;->max(II)I

    .line 135
    .line 136
    .line 137
    move-result v3

    .line 138
    new-array v10, v3, [F

    .line 139
    .line 140
    invoke-static {v13, v3}, Ljava/lang/Math;->min(II)I

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    invoke-static {v9, v6, v10, v6, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 145
    .line 146
    .line 147
    move-object v9, v10

    .line 148
    goto :goto_2

    .line 149
    :cond_4
    move-object v10, v9

    .line 150
    :goto_2
    add-int/lit8 v3, v13, 0x1

    .line 151
    .line 152
    aput v2, v9, v13

    .line 153
    .line 154
    aget v2, v5, v6

    .line 155
    .line 156
    if-le v2, v1, :cond_5

    .line 157
    .line 158
    if-ge v2, v8, :cond_5

    .line 159
    .line 160
    invoke-static {v2, v0}, Lcom/auris/utils/ParseUtils;->X(ILjava/lang/String;)I

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    const/16 v2, 0x3b

    .line 165
    .line 166
    const/4 v9, 0x4

    .line 167
    invoke-static {v0, v2, v1, v9}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    if-ne v1, v7, :cond_6

    .line 172
    .line 173
    :cond_5
    move v13, v3

    .line 174
    move v12, v4

    .line 175
    move-object/from16 v19, v10

    .line 176
    .line 177
    move-object/from16 v18, v11

    .line 178
    .line 179
    goto :goto_3

    .line 180
    :cond_6
    add-int/lit8 v1, v1, 0x1

    .line 181
    .line 182
    move v13, v3

    .line 183
    move v12, v4

    .line 184
    move-object v9, v10

    .line 185
    move-object v10, v11

    .line 186
    move v11, v14

    .line 187
    goto/16 :goto_0

    .line 188
    .line 189
    :cond_7
    move-object/from16 v19, v9

    .line 190
    .line 191
    move-object/from16 v18, v10

    .line 192
    .line 193
    :goto_3
    if-ne v12, v13, :cond_8

    .line 194
    .line 195
    const/4 v0, 0x5

    .line 196
    if-lt v13, v0, :cond_8

    .line 197
    .line 198
    aget v0, v18, v6

    .line 199
    .line 200
    add-int/lit8 v1, v12, -0x1

    .line 201
    .line 202
    aget v1, v18, v1

    .line 203
    .line 204
    new-instance v15, Lׅ/pr;

    .line 205
    .line 206
    invoke-direct {v15, v12, v0, v1}, Lׅ/pr;-><init>(III)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v15, v12, v0, v1, v6}, Lׅ/pr;->А(IIIZ)[Lcom/auris/dsp/data/Band;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    iput-object v0, v15, Lׅ/pr;->X:[Lcom/auris/dsp/data/Band;

    .line 214
    .line 215
    const/16 v17, 0x0

    .line 216
    .line 217
    const/16 v21, 0x1

    .line 218
    .line 219
    const/16 v16, 0x0

    .line 220
    .line 221
    move/from16 v20, v13

    .line 222
    .line 223
    invoke-virtual/range {v15 .. v21}, Lׅ/pr;->В(FF[I[FIZ)Z

    .line 224
    .line 225
    .line 226
    return-object v15

    .line 227
    :cond_8
    :goto_4
    const/4 v0, 0x0

    .line 228
    return-object v0
.end method

.method public static J(Ljava/io/BufferedReader;Ljava/lang/String;Lׅ/np;)Lׅ/pr;
    .locals 23

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "Preamp:"

    .line 4
    .line 5
    const/4 v6, 0x0

    .line 6
    const/4 v7, 0x6

    .line 7
    invoke-static {v0, v1, v6, v7}, Lkotlin/text/StringsKt;->р(Ljava/lang/CharSequence;Ljava/lang/String;II)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v8, -0x1

    .line 12
    if-ne v1, v8, :cond_0

    .line 13
    .line 14
    goto/16 :goto_5

    .line 15
    .line 16
    :cond_0
    add-int/lit8 v1, v1, 0x7

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-lt v1, v2, :cond_1

    .line 23
    .line 24
    goto/16 :goto_5

    .line 25
    .line 26
    :cond_1
    invoke-static {v1, v0}, Lcom/auris/utils/ParseUtils;->X(ILjava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const-wide/high16 v3, 0x7ff8000000000000L    # Double.NaN

    .line 31
    .line 32
    const/4 v5, 0x0

    .line 33
    const/4 v2, -0x1

    .line 34
    invoke-static/range {v0 .. v5}, Lcom/auris/utils/ParseUtils;->А(Ljava/lang/String;IID[I)D

    .line 35
    .line 36
    .line 37
    move-result-wide v0

    .line 38
    invoke-static {v0, v1}, Ljava/lang/Double;->isNaN(D)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    goto/16 :goto_5

    .line 45
    .line 46
    :cond_2
    new-instance v2, Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v3, "ON"

    .line 52
    .line 53
    const-string v4, "Fc"

    .line 54
    .line 55
    const-string v5, "Gain"

    .line 56
    .line 57
    const-string v9, "Q"

    .line 58
    .line 59
    :goto_0
    :try_start_0
    invoke-virtual/range {p0 .. p0}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v10

    .line 63
    if-nez v10, :cond_3

    .line 64
    .line 65
    goto/16 :goto_4

    .line 66
    .line 67
    :cond_3
    const/16 v11, 0x3a

    .line 68
    .line 69
    invoke-static {v10, v11, v6, v7}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 70
    .line 71
    .line 72
    move-result v11

    .line 73
    if-ne v11, v8, :cond_4

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_4
    add-int/lit8 v11, v11, 0x1

    .line 77
    .line 78
    const/4 v12, 0x4

    .line 79
    invoke-static {v10, v3, v11, v12}, Lkotlin/text/StringsKt;->р(Ljava/lang/CharSequence;Ljava/lang/String;II)I

    .line 80
    .line 81
    .line 82
    move-result v11

    .line 83
    if-ne v11, v8, :cond_5

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_5
    add-int/lit8 v11, v11, 0x2

    .line 87
    .line 88
    invoke-static {v11, v10}, Lcom/auris/utils/ParseUtils;->В(ILjava/lang/String;)I

    .line 89
    .line 90
    .line 91
    move-result v11

    .line 92
    if-ne v11, v8, :cond_6

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_6
    add-int/lit8 v13, v11, 0x1

    .line 96
    .line 97
    const/16 v14, 0x20

    .line 98
    .line 99
    invoke-static {v10, v14, v13, v12}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 100
    .line 101
    .line 102
    move-result v13

    .line 103
    if-ne v13, v8, :cond_7

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_7
    invoke-static {v10, v11, v13}, Lׅ/cy0;->l(Ljava/lang/String;II)I

    .line 107
    .line 108
    .line 109
    move-result v11

    .line 110
    if-ne v11, v8, :cond_8

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_8
    invoke-static {v10, v4, v13, v12}, Lkotlin/text/StringsKt;->р(Ljava/lang/CharSequence;Ljava/lang/String;II)I

    .line 114
    .line 115
    .line 116
    move-result v13

    .line 117
    if-eq v13, v8, :cond_e

    .line 118
    .line 119
    add-int/lit8 v13, v13, 0x2

    .line 120
    .line 121
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 122
    .line 123
    .line 124
    move-result v14

    .line 125
    if-le v13, v14, :cond_9

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_9
    invoke-static {v13, v10}, Lcom/auris/utils/ParseUtils;->X(ILjava/lang/String;)I

    .line 129
    .line 130
    .line 131
    move-result v13

    .line 132
    const/16 v14, 0xa

    .line 133
    .line 134
    invoke-static {v10, v13, v8, v14, v8}, Lcom/auris/utils/ParseUtils;->parseInt(Ljava/lang/String;IIII)I

    .line 135
    .line 136
    .line 137
    move-result v14

    .line 138
    if-ne v14, v8, :cond_a

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_a
    invoke-static {v10, v5, v13, v12}, Lkotlin/text/StringsKt;->р(Ljava/lang/CharSequence;Ljava/lang/String;II)I

    .line 142
    .line 143
    .line 144
    move-result v13

    .line 145
    if-eq v13, v8, :cond_e

    .line 146
    .line 147
    add-int/lit8 v13, v13, 0x4

    .line 148
    .line 149
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 150
    .line 151
    .line 152
    move-result v15

    .line 153
    if-lt v13, v15, :cond_b

    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_b
    invoke-static {v13, v10}, Lcom/auris/utils/ParseUtils;->В(ILjava/lang/String;)I

    .line 157
    .line 158
    .line 159
    move-result v13

    .line 160
    if-ne v13, v8, :cond_c

    .line 161
    .line 162
    goto :goto_0

    .line 163
    :cond_c
    move v15, v11

    .line 164
    move v11, v13

    .line 165
    move/from16 v16, v14

    .line 166
    .line 167
    const-wide/high16 v13, 0x7ff8000000000000L    # Double.NaN

    .line 168
    .line 169
    move/from16 v17, v15

    .line 170
    .line 171
    const/4 v15, 0x0

    .line 172
    const/16 v18, 0x4

    .line 173
    .line 174
    const/4 v12, -0x1

    .line 175
    const/4 v7, 0x4

    .line 176
    invoke-static/range {v10 .. v15}, Lcom/auris/utils/ParseUtils;->А(Ljava/lang/String;IID[I)D

    .line 177
    .line 178
    .line 179
    move-result-wide v12

    .line 180
    invoke-static {v12, v13}, Ljava/lang/Double;->isNaN(D)Z

    .line 181
    .line 182
    .line 183
    move-result v14

    .line 184
    if-eqz v14, :cond_d

    .line 185
    .line 186
    const/4 v7, 0x6

    .line 187
    goto/16 :goto_0

    .line 188
    .line 189
    :cond_d
    invoke-static {v10, v9, v11, v7}, Lkotlin/text/StringsKt;->р(Ljava/lang/CharSequence;Ljava/lang/String;II)I

    .line 190
    .line 191
    .line 192
    move-result v7

    .line 193
    if-eq v7, v8, :cond_e

    .line 194
    .line 195
    add-int/lit8 v7, v7, 0x1

    .line 196
    .line 197
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 198
    .line 199
    .line 200
    move-result v11

    .line 201
    if-lt v7, v11, :cond_f

    .line 202
    .line 203
    :cond_e
    :goto_1
    move-object/from16 p1, v9

    .line 204
    .line 205
    goto :goto_3

    .line 206
    :cond_f
    invoke-static {v7, v10}, Lcom/auris/utils/ParseUtils;->В(ILjava/lang/String;)I

    .line 207
    .line 208
    .line 209
    move-result v11

    .line 210
    move-wide/from16 v18, v12

    .line 211
    .line 212
    const-wide/high16 v13, 0x7ff8000000000000L    # Double.NaN

    .line 213
    .line 214
    const/4 v15, 0x0

    .line 215
    const/4 v12, -0x1

    .line 216
    move-object/from16 p1, v9

    .line 217
    .line 218
    move-wide/from16 v8, v18

    .line 219
    .line 220
    invoke-static/range {v10 .. v15}, Lcom/auris/utils/ParseUtils;->А(Ljava/lang/String;IID[I)D

    .line 221
    .line 222
    .line 223
    move-result-wide v10

    .line 224
    invoke-static {v10, v11}, Ljava/lang/Double;->isNaN(D)Z

    .line 225
    .line 226
    .line 227
    move-result v12

    .line 228
    if-eqz v12, :cond_10

    .line 229
    .line 230
    goto :goto_5

    .line 231
    :cond_10
    new-instance v14, Lcom/auris/dsp/data/Band;

    .line 232
    .line 233
    double-to-float v10, v10

    .line 234
    const-string v18, ""

    .line 235
    .line 236
    if-eqz p2, :cond_11

    .line 237
    .line 238
    invoke-virtual/range {p2 .. p2}, Lׅ/np;->X()I

    .line 239
    .line 240
    .line 241
    move-result v11

    .line 242
    move/from16 v22, v11

    .line 243
    .line 244
    goto :goto_2

    .line 245
    :catchall_0
    nop

    .line 246
    goto :goto_4

    .line 247
    :cond_11
    const/16 v22, 0x0

    .line 248
    .line 249
    :goto_2
    const/16 v19, 0x1

    .line 250
    .line 251
    const/16 v20, 0x1

    .line 252
    .line 253
    const/16 v21, 0x0

    .line 254
    .line 255
    move/from16 v15, v17

    .line 256
    .line 257
    move/from16 v17, v10

    .line 258
    .line 259
    invoke-direct/range {v14 .. v22}, Lcom/auris/dsp/data/Band;-><init>(IIFLjava/lang/String;ZZII)V

    .line 260
    .line 261
    .line 262
    move/from16 v10, v16

    .line 263
    .line 264
    move/from16 v11, v17

    .line 265
    .line 266
    invoke-virtual {v14, v10}, Lcom/auris/dsp/data/Band;->x(I)Z

    .line 267
    .line 268
    .line 269
    invoke-virtual {v14, v11}, Lcom/auris/dsp/data/Band;->Н(F)Z

    .line 270
    .line 271
    .line 272
    double-to-float v8, v8

    .line 273
    invoke-virtual {v14, v8}, Lcom/auris/dsp/data/Band;->y(F)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v2, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 280
    .line 281
    .line 282
    move-result v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 283
    const/16 v9, 0x40

    .line 284
    .line 285
    if-ne v8, v9, :cond_12

    .line 286
    .line 287
    goto :goto_4

    .line 288
    :cond_12
    :goto_3
    move-object/from16 v9, p1

    .line 289
    .line 290
    const/4 v7, 0x6

    .line 291
    const/4 v8, -0x1

    .line 292
    goto/16 :goto_0

    .line 293
    .line 294
    :goto_4
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 295
    .line 296
    .line 297
    move-result v3

    .line 298
    if-nez v3, :cond_13

    .line 299
    .line 300
    :goto_5
    const/4 v0, 0x0

    .line 301
    return-object v0

    .line 302
    :cond_13
    new-array v3, v6, [Lcom/auris/dsp/data/Band;

    .line 303
    .line 304
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v2

    .line 308
    check-cast v2, [Lcom/auris/dsp/data/Band;

    .line 309
    .line 310
    const/4 v3, 0x1

    .line 311
    invoke-static {v3, v2}, Lׅ/lc0;->y(Z[Lcom/auris/dsp/data/Band;)Lׅ/pr;

    .line 312
    .line 313
    .line 314
    move-result-object v2

    .line 315
    double-to-float v0, v0

    .line 316
    invoke-virtual {v2, v0}, Lׅ/pr;->H(F)V

    .line 317
    .line 318
    .line 319
    return-object v2
.end method

.method public static K(Landroid/content/Context;FFZ)Lׅ/iz1;
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 10
    .line 11
    new-instance v1, Lׅ/iz1;

    .line 12
    .line 13
    const/high16 v2, 0x41000000    # 8.0f

    .line 14
    .line 15
    mul-float v2, v2, v0

    .line 16
    .line 17
    invoke-static {v2}, Lkotlin/math/MathKt;->А(F)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/high16 v3, 0x40000000    # 2.0f

    .line 22
    .line 23
    mul-float v3, v3, v0

    .line 24
    .line 25
    invoke-static {v3}, Lkotlin/math/MathKt;->А(F)I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    mul-float v0, v0, p1

    .line 30
    .line 31
    invoke-static {v0}, Lkotlin/math/MathKt;->А(F)I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    const p1, 0x1010039

    .line 36
    .line 37
    .line 38
    invoke-static {p0, p1}, Lׅ/e0;->O(Landroid/content/Context;I)I

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    const p1, 0x7f010459

    .line 43
    .line 44
    .line 45
    invoke-static {p0, p1}, Lׅ/e0;->O(Landroid/content/Context;I)I

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    move v7, p2

    .line 50
    move v8, p3

    .line 51
    invoke-direct/range {v1 .. v8}, Lׅ/iz1;-><init>(IIIIIFZ)V

    .line 52
    .line 53
    .line 54
    return-object v1
.end method

.method public static L(Lׅ/aj1;)Lׅ/lf1;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    instance-of v0, p0, Lׅ/lf1;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    check-cast p0, Lׅ/lf1;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_1
    instance-of v0, p0, Lׅ/cj1;

    .line 13
    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    check-cast p0, Lׅ/cj1;

    .line 17
    .line 18
    invoke-interface {p0}, Lׅ/cj1;->J()Lׅ/aj1;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-static {p0}, Lׅ/cy0;->L(Lׅ/aj1;)Lׅ/lf1;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_2
    new-instance v0, Ljava/lang/AssertionError;

    .line 28
    .line 29
    invoke-direct {v0, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    throw v0
.end method

.method public static M(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 14

    .line 1
    :try_start_0
    const-string v0, "CREATE TABLE IF NOT EXISTS "

    .line 2
    .line 3
    const-string v1, "milk_preset_containers"

    .line 4
    .line 5
    const-string v2, " ("

    .line 6
    .line 7
    const-string v3, "_id INTEGER PRIMARY KEY, "

    .line 8
    .line 9
    const-string v4, "uri TEXT, "

    .line 10
    .line 11
    const-string v5, "uri_extra TEXT NOT NULL DEFAULT \'\', "

    .line 12
    .line 13
    const-string v6, "name TEXT, "

    .line 14
    .line 15
    const-string v7, "type INTEGER, "

    .line 16
    .line 17
    const-string v8, "updated_at INTEGER)"

    .line 18
    .line 19
    filled-new-array/range {v0 .. v8}, [Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-string v1, "CREATE UNIQUE INDEX IF NOT EXISTS "

    .line 31
    .line 32
    const-string v2, " "

    .line 33
    .line 34
    const-string v3, "milk_preset_containers"

    .line 35
    .line 36
    const-string v4, "_uri_index on "

    .line 37
    .line 38
    const-string v5, "milk_preset_containers"

    .line 39
    .line 40
    const-string v6, "(uri)"

    .line 41
    .line 42
    filled-new-array/range {v1 .. v6}, [Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const-string v1, "CREATE TABLE IF NOT EXISTS "

    .line 54
    .line 55
    const-string v2, "milk_presets"

    .line 56
    .line 57
    const-string v3, " ("

    .line 58
    .line 59
    const-string v4, "_id INTEGER PRIMARY KEY, "

    .line 60
    .line 61
    const-string v5, "parent_id INTEGER, "

    .line 62
    .line 63
    const-string v6, "fragment TEXT, "

    .line 64
    .line 65
    const-string v7, "author TEXT, "

    .line 66
    .line 67
    const-string v8, "name TEXT, "

    .line 68
    .line 69
    const-string v9, "rating "

    .line 70
    .line 71
    const-string v10, "INTEGER NOT NULL DEFAULT 0, "

    .line 72
    .line 73
    const-string v11, "category "

    .line 74
    .line 75
    const-string v12, "INTEGER NOT NULL DEFAULT 0, "

    .line 76
    .line 77
    const-string v13, "updated_at INTEGER)"

    .line 78
    .line 79
    filled-new-array/range {v1 .. v13}, [Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    const-string v1, "CREATE INDEX IF NOT EXISTS "

    .line 91
    .line 92
    const-string v2, " "

    .line 93
    .line 94
    const-string v3, "milk_presets"

    .line 95
    .line 96
    const-string v4, "_parent_id_name_category_index on "

    .line 97
    .line 98
    const-string v5, "milk_presets"

    .line 99
    .line 100
    const-string v6, "(parent_id, name, category)"

    .line 101
    .line 102
    filled-new-array/range {v1 .. v6}, [Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    const-string v1, "CREATE TRIGGER IF NOT EXISTS "

    .line 114
    .line 115
    const-string v2, "milk_preset_containers"

    .line 116
    .line 117
    const-string v3, "_trigger DELETE ON "

    .line 118
    .line 119
    const-string v4, "milk_preset_containers"

    .line 120
    .line 121
    const-string v5, " BEGIN "

    .line 122
    .line 123
    const-string v6, "DELETE FROM "

    .line 124
    .line 125
    const-string v7, "milk_presets"

    .line 126
    .line 127
    const-string v8, " WHERE parent_id=old._id;"

    .line 128
    .line 129
    const-string v9, "END"

    .line 130
    .line 131
    filled-new-array/range {v1 .. v9}, [Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 140
    .line 141
    .line 142
    return-void

    .line 143
    :catch_0
    move-exception v0

    .line 144
    move-object p0, v0

    .line 145
    const-string v0, ""

    .line 146
    .line 147
    invoke-static {v0, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 148
    .line 149
    .line 150
    return-void
.end method

.method public static N(Ljava/io/ByteArrayOutputStream;Lׅ/uu;)V
    .locals 8

    .line 1
    invoke-static {p0, p1}, Lׅ/cy0;->S(Ljava/io/ByteArrayOutputStream;Lׅ/uu;)V

    .line 2
    .line 3
    .line 4
    iget v0, p1, Lׅ/uu;->X:I

    .line 5
    .line 6
    iget-object v1, p1, Lׅ/uu;->x:[I

    .line 7
    .line 8
    array-length v2, v1

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    :goto_0
    if-ge v3, v2, :cond_0

    .line 12
    .line 13
    aget v5, v1, v3

    .line 14
    .line 15
    sub-int v4, v5, v4

    .line 16
    .line 17
    invoke-static {p0, v4}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 18
    .line 19
    .line 20
    add-int/lit8 v3, v3, 0x1

    .line 21
    .line 22
    move v4, v5

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    mul-int/lit8 v1, v0, 0x2

    .line 25
    .line 26
    add-int/lit8 v1, v1, 0x7

    .line 27
    .line 28
    and-int/lit8 v1, v1, -0x8

    .line 29
    .line 30
    div-int/lit8 v1, v1, 0x8

    .line 31
    .line 32
    new-array v1, v1, [B

    .line 33
    .line 34
    iget-object p1, p1, Lׅ/uu;->y:Ljava/util/TreeMap;

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/util/TreeMap;->entrySet()Ljava/util/Set;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    :cond_1
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_3

    .line 49
    .line 50
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    check-cast v2, Ljava/util/Map$Entry;

    .line 55
    .line 56
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    check-cast v3, Ljava/lang/Integer;

    .line 61
    .line 62
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    check-cast v2, Ljava/lang/Integer;

    .line 71
    .line 72
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    and-int/lit8 v4, v2, 0x2

    .line 77
    .line 78
    const/4 v5, 0x1

    .line 79
    if-eqz v4, :cond_2

    .line 80
    .line 81
    div-int/lit8 v4, v3, 0x8

    .line 82
    .line 83
    aget-byte v6, v1, v4

    .line 84
    .line 85
    rem-int/lit8 v7, v3, 0x8

    .line 86
    .line 87
    shl-int v7, v5, v7

    .line 88
    .line 89
    or-int/2addr v6, v7

    .line 90
    int-to-byte v6, v6

    .line 91
    aput-byte v6, v1, v4

    .line 92
    .line 93
    :cond_2
    and-int/lit8 v2, v2, 0x4

    .line 94
    .line 95
    if-eqz v2, :cond_1

    .line 96
    .line 97
    add-int/2addr v3, v0

    .line 98
    div-int/lit8 v2, v3, 0x8

    .line 99
    .line 100
    aget-byte v4, v1, v2

    .line 101
    .line 102
    rem-int/lit8 v3, v3, 0x8

    .line 103
    .line 104
    shl-int v3, v5, v3

    .line 105
    .line 106
    or-int/2addr v3, v4

    .line 107
    int-to-byte v3, v3

    .line 108
    aput-byte v3, v1, v2

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_3
    invoke-virtual {p0, v1}, Ljava/io/OutputStream;->write([B)V

    .line 112
    .line 113
    .line 114
    return-void
.end method

.method public static O(Landroid/content/Context;Landroid/content/ComponentName;)Landroid/content/Intent;
    .locals 2

    .line 1
    invoke-static {p0, p1}, Lׅ/cy0;->о(Landroid/content/Context;Landroid/content/ComponentName;)Ljava/lang/String;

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
    invoke-static {p0, v1}, Lׅ/cy0;->о(Landroid/content/Context;Landroid/content/ComponentName;)Ljava/lang/String;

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

.method public static final P(Landroid/content/Context;Lׅ/lw1;Ljava/lang/String;Lcom/auris/widget/StateBus;)V
    .locals 3

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, Landroid/text/style/StyleSpan;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-direct {v0, v1}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p2, v0}, Lׅ/lw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    const-string p2, "\n"

    .line 20
    .line 21
    invoke-virtual {p1, p2}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    :goto_0
    const p2, 0x1010435

    .line 25
    .line 26
    .line 27
    invoke-static {p0, p2}, Lcom/auris/utils/AUtils;->u(Landroid/content/Context;I)I

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    const v0, 0x7f0804cd

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-instance v1, Landroid/text/style/ForegroundColorSpan;

    .line 39
    .line 40
    invoke-direct {v1, p2}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v0, v1}, Lׅ/lw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    const/16 p2, 0x20

    .line 47
    .line 48
    invoke-virtual {p1, p2}, Lׅ/lw1;->В(C)V

    .line 49
    .line 50
    .line 51
    const-string v0, "("

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 54
    .line 55
    .line 56
    const v0, 0x7f0d00b8

    .line 57
    .line 58
    .line 59
    invoke-interface {p3, v0}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    const v1, 0x7f0d00b9

    .line 64
    .line 65
    .line 66
    invoke-interface {p3, v1}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 67
    .line 68
    .line 69
    move-result p3

    .line 70
    const v1, 0x7f0802d1

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    const/16 v2, 0x38

    .line 78
    .line 79
    invoke-static {v1, v0, v2}, Lׅ/u31;->p(Ljava/lang/String;II)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {p1, v0}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, p2}, Lׅ/lw1;->В(C)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1, p3}, Lׅ/lw1;->B(I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1, p2}, Lׅ/lw1;->В(C)V

    .line 93
    .line 94
    .line 95
    const p2, 0x7f0800b7

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    invoke-virtual {p1, p0}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 103
    .line 104
    .line 105
    const/16 p0, 0x29

    .line 106
    .line 107
    invoke-virtual {p1, p0}, Lׅ/lw1;->В(C)V

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method public static Q(Ljava/io/ByteArrayOutputStream;Lׅ/uu;Ljava/lang/String;)V
    .locals 4

    .line 1
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    array-length v1, v1

    .line 8
    invoke-static {p0, v1}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 9
    .line 10
    .line 11
    iget v1, p1, Lׅ/uu;->х:I

    .line 12
    .line 13
    invoke-static {p0, v1}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 14
    .line 15
    .line 16
    iget v1, p1, Lׅ/uu;->Х:I

    .line 17
    .line 18
    int-to-long v1, v1

    .line 19
    const/4 v3, 0x4

    .line 20
    invoke-static {p0, v1, v2, v3}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 21
    .line 22
    .line 23
    iget-wide v1, p1, Lׅ/uu;->А:J

    .line 24
    .line 25
    invoke-static {p0, v1, v2, v3}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 26
    .line 27
    .line 28
    iget p1, p1, Lׅ/uu;->X:I

    .line 29
    .line 30
    int-to-long v1, p1

    .line 31
    invoke-static {p0, v1, v2, v3}, Lׅ/cm2;->G(Ljava/io/ByteArrayOutputStream;JI)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p0, p1}, Ljava/io/OutputStream;->write([B)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public static R(Ljava/io/ByteArrayOutputStream;ILׅ/uu;)V
    .locals 10

    .line 1
    iget v0, p2, Lׅ/uu;->X:I

    .line 2
    .line 3
    and-int/lit8 v1, p1, -0x2

    .line 4
    .line 5
    invoke-static {v1}, Ljava/lang/Integer;->bitCount(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    mul-int v1, v1, v0

    .line 10
    .line 11
    add-int/lit8 v1, v1, 0x7

    .line 12
    .line 13
    and-int/lit8 v1, v1, -0x8

    .line 14
    .line 15
    div-int/lit8 v1, v1, 0x8

    .line 16
    .line 17
    new-array v1, v1, [B

    .line 18
    .line 19
    iget-object p2, p2, Lׅ/uu;->y:Ljava/util/TreeMap;

    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/util/TreeMap;->entrySet()Ljava/util/Set;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_4

    .line 34
    .line 35
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Ljava/util/Map$Entry;

    .line 40
    .line 41
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    check-cast v3, Ljava/lang/Integer;

    .line 46
    .line 47
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    check-cast v2, Ljava/lang/Integer;

    .line 56
    .line 57
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    const/4 v4, 0x1

    .line 62
    const/4 v5, 0x0

    .line 63
    const/4 v6, 0x1

    .line 64
    :goto_0
    const/4 v7, 0x4

    .line 65
    if-gt v6, v7, :cond_0

    .line 66
    .line 67
    if-ne v6, v4, :cond_1

    .line 68
    .line 69
    :goto_1
    shl-int/lit8 v6, v6, 0x1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    and-int v7, v6, p1

    .line 73
    .line 74
    if-nez v7, :cond_2

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_2
    and-int v7, v6, v2

    .line 78
    .line 79
    if-ne v7, v6, :cond_3

    .line 80
    .line 81
    mul-int v7, v5, v0

    .line 82
    .line 83
    add-int/2addr v7, v3

    .line 84
    div-int/lit8 v8, v7, 0x8

    .line 85
    .line 86
    aget-byte v9, v1, v8

    .line 87
    .line 88
    rem-int/lit8 v7, v7, 0x8

    .line 89
    .line 90
    shl-int v7, v4, v7

    .line 91
    .line 92
    or-int/2addr v7, v9

    .line 93
    int-to-byte v7, v7

    .line 94
    aput-byte v7, v1, v8

    .line 95
    .line 96
    :cond_3
    add-int/lit8 v5, v5, 0x1

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_4
    invoke-virtual {p0, v1}, Ljava/io/OutputStream;->write([B)V

    .line 100
    .line 101
    .line 102
    return-void
.end method

.method public static S(Ljava/io/ByteArrayOutputStream;Lׅ/uu;)V
    .locals 4

    .line 1
    iget-object p1, p1, Lׅ/uu;->y:Ljava/util/TreeMap;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/util/TreeMap;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 v0, 0x0

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Ljava/util/Map$Entry;

    .line 24
    .line 25
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Ljava/lang/Integer;

    .line 30
    .line 31
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Ljava/lang/Integer;

    .line 40
    .line 41
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    and-int/lit8 v2, v2, 0x1

    .line 46
    .line 47
    if-nez v2, :cond_0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    sub-int v1, v3, v1

    .line 51
    .line 52
    invoke-static {p0, v1}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0, v0}, Lׅ/cm2;->I(Ljava/io/ByteArrayOutputStream;I)V

    .line 56
    .line 57
    .line 58
    move v1, v3

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    return-void
.end method

.method public static T(Ljava/lang/Integer;)Ljava/lang/String;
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

.method public static X(Landroid/content/Context;Ljava/lang/String;)I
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
    invoke-static {p1}, Lׅ/l2;->a(Ljava/lang/String;)Ljava/lang/String;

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
    invoke-static {p0}, Lׅ/v8;->Х(Landroid/content/Context;)Landroid/app/AppOpsManager;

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
    invoke-static {p0}, Lׅ/v8;->х(Landroid/content/Context;)Ljava/lang/String;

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
    invoke-static {p0}, Lׅ/l2;->О(Landroid/content/Context;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    check-cast p0, Landroid/app/AppOpsManager;

    .line 117
    .line 118
    invoke-static {p0, p1, v2}, Lׅ/l2;->c(Landroid/app/AppOpsManager;Ljava/lang/String;Ljava/lang/String;)I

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
    invoke-static {p0}, Lׅ/l2;->О(Landroid/content/Context;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    check-cast p0, Landroid/app/AppOpsManager;

    .line 130
    .line 131
    invoke-static {p0, p1, v2}, Lׅ/l2;->c(Landroid/app/AppOpsManager;Ljava/lang/String;Ljava/lang/String;)I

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

.method public static final a(I)Z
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

.method public static b(Landroid/content/Context;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lׅ/cy0;->y:Ljava/lang/Boolean;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    const-string v1, "android.hardware.type.watch"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lׅ/cy0;->y:Ljava/lang/Boolean;

    .line 20
    .line 21
    :cond_0
    sget-object v0, Lׅ/cy0;->y:Ljava/lang/Boolean;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 30
    .line 31
    const/16 v1, 0x18

    .line 32
    .line 33
    if-lt v0, v1, :cond_3

    .line 34
    .line 35
    :cond_1
    sget-object v0, Lׅ/cy0;->у:Ljava/lang/Boolean;

    .line 36
    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    const-string v0, "cn.google"

    .line 44
    .line 45
    invoke-virtual {p0, v0}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    sput-object p0, Lׅ/cy0;->у:Ljava/lang/Boolean;

    .line 54
    .line 55
    :cond_2
    sget-object p0, Lׅ/cy0;->у:Ljava/lang/Boolean;

    .line 56
    .line 57
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    if-eqz p0, :cond_4

    .line 62
    .line 63
    invoke-static {}, Lׅ/u31;->С()Z

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    if-eqz p0, :cond_3

    .line 68
    .line 69
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 70
    .line 71
    const/16 v0, 0x1e

    .line 72
    .line 73
    if-lt p0, v0, :cond_4

    .line 74
    .line 75
    :cond_3
    const/4 p0, 0x1

    .line 76
    return p0

    .line 77
    :cond_4
    const/4 p0, 0x0

    .line 78
    return p0
.end method

.method public static c(Landroid/view/View;)Z
    .locals 3

    .line 1
    move-object v0, p0

    .line 2
    :goto_0
    instance-of v1, v0, Lׅ/gm;

    .line 3
    .line 4
    if-eqz v1, :cond_1

    .line 5
    .line 6
    move-object v1, v0

    .line 7
    check-cast v1, Lׅ/gm;

    .line 8
    .line 9
    invoke-interface {v1, p0}, Lׅ/gm;->l(Landroid/view/View;)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x2

    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x1

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 v2, 0x3

    .line 19
    if-ne v1, v2, :cond_1

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    instance-of v1, v0, Landroid/view/View;

    .line 27
    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    check-cast v0, Landroid/view/View;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 34
    return p0
.end method

.method public static d(Landroid/content/Context;Ljava/lang/String;Lׅ/wg;Lׅ/sl1;)Landroid/graphics/Bitmap;
    .locals 2

    .line 1
    invoke-static {p1}, Lׅ/rl1;->e(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p3, p0, p1}, Lׅ/sl1;->у(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p0, p1}, Lcom/auris/audioplayer/scanner/TagReader;->B(Landroid/content/ContentResolver;Landroid/net/Uri;)Landroid/os/ParcelFileDescriptor;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object p0, v1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-static {p1}, Lׅ/rl1;->f(Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    const-string v0, "r"

    .line 32
    .line 33
    invoke-virtual {p3, p0, p1, v0, v1}, Lׅ/sl1;->Р(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    :goto_0
    if-eqz p0, :cond_2

    .line 38
    .line 39
    :try_start_0
    invoke-virtual {p0}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-static {p1, p2}, Lׅ/cy0;->e(ILׅ/wg;)Landroid/graphics/Bitmap;

    .line 44
    .line 45
    .line 46
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    invoke-static {p0}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 48
    .line 49
    .line 50
    return-object p1

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    invoke-static {p0}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 53
    .line 54
    .line 55
    throw p1

    .line 56
    :cond_2
    return-object v1

    .line 57
    :cond_3
    invoke-static {p1, p2}, Lׅ/cy0;->f(Ljava/lang/String;Lׅ/wg;)Landroid/graphics/Bitmap;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0
.end method

.method public static e(ILׅ/wg;)Landroid/graphics/Bitmap;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "BitmapUtilsFD"

    .line 3
    .line 4
    if-ltz p0, :cond_1

    .line 5
    .line 6
    iget-object v2, p1, Lׅ/wg;->H:Ljava/io/FileDescriptor;

    .line 7
    .line 8
    iget-object v3, p1, Lׅ/wg;->H:Ljava/io/FileDescriptor;

    .line 9
    .line 10
    invoke-static {v2, p0}, Lcom/auris/audioplayer/jni/NativeUtils;->native_set_fd(Ljava/io/FileDescriptor;I)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    const-string v2, "failed to set tempFD, fd="

    .line 17
    .line 18
    invoke-static {p0, v2}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-static {v1, p0}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    const/4 p0, -0x1

    .line 26
    :try_start_0
    invoke-static {v3, v0, p1}, Lׅ/xg;->x(Ljava/io/FileDescriptor;[BLׅ/wg;)Landroid/graphics/Bitmap;

    .line 27
    .line 28
    .line 29
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    invoke-static {v3, p0}, Lcom/auris/audioplayer/jni/NativeUtils;->native_set_fd(Ljava/io/FileDescriptor;I)Z

    .line 31
    .line 32
    .line 33
    return-object p1

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    invoke-static {v3, p0}, Lcom/auris/audioplayer/jni/NativeUtils;->native_set_fd(Ljava/io/FileDescriptor;I)Z

    .line 36
    .line 37
    .line 38
    throw p1

    .line 39
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    const-string v2, "bad fd="

    .line 42
    .line 43
    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-static {v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    return-object v0
.end method

.method public static f(Ljava/lang/String;Lׅ/wg;)Landroid/graphics/Bitmap;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, -0x1

    .line 4
    :try_start_0
    invoke-static {p0, v1, v1, v1}, Lcom/auris/audioplayer/jni/NativeUtils;->native_open_fd_str(Ljava/lang/String;IIZ)I

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    if-ltz v2, :cond_1

    .line 9
    .line 10
    invoke-static {v2, p1}, Lׅ/cy0;->e(ILׅ/wg;)Landroid/graphics/Bitmap;

    .line 11
    .line 12
    .line 13
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    if-ltz v2, :cond_0

    .line 15
    .line 16
    invoke-static {v2}, Lcom/auris/audioplayer/jni/NativeUtils;->native_close_fd(I)I

    .line 17
    .line 18
    .line 19
    :cond_0
    return-object p0

    .line 20
    :catchall_0
    move-exception p0

    .line 21
    goto :goto_1

    .line 22
    :catch_0
    move-exception p0

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    if-ltz v2, :cond_2

    .line 25
    .line 26
    invoke-static {v2}, Lcom/auris/audioplayer/jni/NativeUtils;->native_close_fd(I)I

    .line 27
    .line 28
    .line 29
    :cond_2
    return-object v0

    .line 30
    :goto_0
    :try_start_1
    const-string p1, "BitmapUtilsFD"

    .line 31
    .line 32
    const-string v1, ""

    .line 33
    .line 34
    invoke-static {p1, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    .line 36
    .line 37
    if-ltz v2, :cond_3

    .line 38
    .line 39
    invoke-static {v2}, Lcom/auris/audioplayer/jni/NativeUtils;->native_close_fd(I)I

    .line 40
    .line 41
    .line 42
    :cond_3
    return-object v0

    .line 43
    :goto_1
    if-ltz v2, :cond_4

    .line 44
    .line 45
    invoke-static {v2}, Lcom/auris/audioplayer/jni/NativeUtils;->native_close_fd(I)I

    .line 46
    .line 47
    .line 48
    :cond_4
    throw p0
.end method

.method public static g(Ljava/lang/String;)Ljava/lang/Integer;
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

.method public static l(Ljava/lang/String;II)I
    .locals 10

    .line 1
    sub-int v0, p2, p1

    .line 2
    .line 3
    if-ltz p1, :cond_c

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ge p2, v1, :cond_c

    .line 10
    .line 11
    const/4 p2, 0x4

    .line 12
    const/4 v1, 0x5

    .line 13
    const/16 v2, 0x48

    .line 14
    .line 15
    const/16 v3, 0x53

    .line 16
    .line 17
    const/16 v4, 0x4c

    .line 18
    .line 19
    const/4 v5, 0x3

    .line 20
    const/16 v6, 0x50

    .line 21
    .line 22
    const/4 v7, 0x2

    .line 23
    const/4 v8, 0x1

    .line 24
    if-eq v0, v7, :cond_6

    .line 25
    .line 26
    if-eq v0, v5, :cond_1

    .line 27
    .line 28
    if-eq v0, v1, :cond_0

    .line 29
    .line 30
    goto/16 :goto_5

    .line 31
    .line 32
    :cond_0
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    const/16 v1, 0x4d

    .line 37
    .line 38
    if-ne v0, v1, :cond_c

    .line 39
    .line 40
    add-int/lit8 v0, p1, 0x1

    .line 41
    .line 42
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    const/16 v1, 0x6f

    .line 47
    .line 48
    if-ne v0, v1, :cond_c

    .line 49
    .line 50
    add-int/lit8 v0, p1, 0x2

    .line 51
    .line 52
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    const/16 v1, 0x64

    .line 57
    .line 58
    if-ne v0, v1, :cond_c

    .line 59
    .line 60
    add-int/lit8 v0, p1, 0x3

    .line 61
    .line 62
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    const/16 v1, 0x61

    .line 67
    .line 68
    if-ne v0, v1, :cond_c

    .line 69
    .line 70
    add-int/2addr p1, p2

    .line 71
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    const/16 p1, 0x6c

    .line 76
    .line 77
    if-ne p0, p1, :cond_c

    .line 78
    .line 79
    goto/16 :goto_0

    .line 80
    .line 81
    :cond_1
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    const/16 v9, 0x43

    .line 86
    .line 87
    if-ne v0, v4, :cond_2

    .line 88
    .line 89
    add-int/lit8 v0, p1, 0x1

    .line 90
    .line 91
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-ne v0, v3, :cond_2

    .line 96
    .line 97
    add-int/lit8 v0, p1, 0x2

    .line 98
    .line 99
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-ne v0, v9, :cond_2

    .line 104
    .line 105
    goto/16 :goto_1

    .line 106
    .line 107
    :cond_2
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 108
    .line 109
    .line 110
    move-result p2

    .line 111
    if-ne p2, v2, :cond_3

    .line 112
    .line 113
    add-int/lit8 p2, p1, 0x1

    .line 114
    .line 115
    invoke-virtual {p0, p2}, Ljava/lang/String;->charAt(I)C

    .line 116
    .line 117
    .line 118
    move-result p2

    .line 119
    if-ne p2, v3, :cond_3

    .line 120
    .line 121
    add-int/lit8 p2, p1, 0x2

    .line 122
    .line 123
    invoke-virtual {p0, p2}, Ljava/lang/String;->charAt(I)C

    .line 124
    .line 125
    .line 126
    move-result p2

    .line 127
    if-ne p2, v9, :cond_3

    .line 128
    .line 129
    goto/16 :goto_3

    .line 130
    .line 131
    :cond_3
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 132
    .line 133
    .line 134
    move-result p2

    .line 135
    const/16 v0, 0x51

    .line 136
    .line 137
    if-ne p2, v2, :cond_4

    .line 138
    .line 139
    add-int/lit8 p2, p1, 0x1

    .line 140
    .line 141
    invoke-virtual {p0, p2}, Ljava/lang/String;->charAt(I)C

    .line 142
    .line 143
    .line 144
    move-result p2

    .line 145
    if-ne p2, v6, :cond_4

    .line 146
    .line 147
    add-int/lit8 p2, p1, 0x2

    .line 148
    .line 149
    invoke-virtual {p0, p2}, Ljava/lang/String;->charAt(I)C

    .line 150
    .line 151
    .line 152
    move-result p2

    .line 153
    if-ne p2, v0, :cond_4

    .line 154
    .line 155
    goto/16 :goto_4

    .line 156
    .line 157
    :cond_4
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 158
    .line 159
    .line 160
    move-result p2

    .line 161
    if-ne p2, v4, :cond_5

    .line 162
    .line 163
    add-int/lit8 p2, p1, 0x1

    .line 164
    .line 165
    invoke-virtual {p0, p2}, Ljava/lang/String;->charAt(I)C

    .line 166
    .line 167
    .line 168
    move-result p2

    .line 169
    if-ne p2, v6, :cond_5

    .line 170
    .line 171
    add-int/lit8 p2, p1, 0x2

    .line 172
    .line 173
    invoke-virtual {p0, p2}, Ljava/lang/String;->charAt(I)C

    .line 174
    .line 175
    .line 176
    move-result p2

    .line 177
    if-ne p2, v0, :cond_5

    .line 178
    .line 179
    goto :goto_2

    .line 180
    :cond_5
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 181
    .line 182
    .line 183
    move-result p2

    .line 184
    if-ne p2, v6, :cond_c

    .line 185
    .line 186
    add-int/lit8 p2, p1, 0x1

    .line 187
    .line 188
    invoke-virtual {p0, p2}, Ljava/lang/String;->charAt(I)C

    .line 189
    .line 190
    .line 191
    move-result p2

    .line 192
    const/16 v1, 0x45

    .line 193
    .line 194
    if-ne p2, v1, :cond_c

    .line 195
    .line 196
    add-int/2addr p1, v7

    .line 197
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 198
    .line 199
    .line 200
    move-result p0

    .line 201
    if-ne p0, v0, :cond_c

    .line 202
    .line 203
    goto :goto_0

    .line 204
    :cond_6
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    if-ne v0, v6, :cond_7

    .line 209
    .line 210
    add-int/lit8 v0, p1, 0x1

    .line 211
    .line 212
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    const/16 v9, 0x4b

    .line 217
    .line 218
    if-ne v0, v9, :cond_7

    .line 219
    .line 220
    :goto_0
    return v5

    .line 221
    :cond_7
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    if-ne v0, v4, :cond_8

    .line 226
    .line 227
    add-int/lit8 v0, p1, 0x1

    .line 228
    .line 229
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 230
    .line 231
    .line 232
    move-result v0

    .line 233
    if-ne v0, v3, :cond_8

    .line 234
    .line 235
    :goto_1
    return p2

    .line 236
    :cond_8
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 237
    .line 238
    .line 239
    move-result p2

    .line 240
    if-ne p2, v4, :cond_9

    .line 241
    .line 242
    add-int/lit8 p2, p1, 0x1

    .line 243
    .line 244
    invoke-virtual {p0, p2}, Ljava/lang/String;->charAt(I)C

    .line 245
    .line 246
    .line 247
    move-result p2

    .line 248
    if-ne p2, v6, :cond_9

    .line 249
    .line 250
    :goto_2
    const/4 p0, 0x0

    .line 251
    return p0

    .line 252
    :cond_9
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 253
    .line 254
    .line 255
    move-result p2

    .line 256
    if-ne p2, v2, :cond_a

    .line 257
    .line 258
    add-int/lit8 p2, p1, 0x1

    .line 259
    .line 260
    invoke-virtual {p0, p2}, Ljava/lang/String;->charAt(I)C

    .line 261
    .line 262
    .line 263
    move-result p2

    .line 264
    if-ne p2, v3, :cond_a

    .line 265
    .line 266
    :goto_3
    return v1

    .line 267
    :cond_a
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 268
    .line 269
    .line 270
    move-result p2

    .line 271
    if-ne p2, v2, :cond_b

    .line 272
    .line 273
    add-int/lit8 p2, p1, 0x1

    .line 274
    .line 275
    invoke-virtual {p0, p2}, Ljava/lang/String;->charAt(I)C

    .line 276
    .line 277
    .line 278
    move-result p2

    .line 279
    if-ne p2, v6, :cond_b

    .line 280
    .line 281
    :goto_4
    return v8

    .line 282
    :cond_b
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 283
    .line 284
    .line 285
    move-result p2

    .line 286
    const/16 v0, 0x42

    .line 287
    .line 288
    if-ne p2, v0, :cond_c

    .line 289
    .line 290
    add-int/2addr p1, v8

    .line 291
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 292
    .line 293
    .line 294
    move-result p0

    .line 295
    if-ne p0, v6, :cond_c

    .line 296
    .line 297
    return v7

    .line 298
    :cond_c
    :goto_5
    const/4 p0, -0x1

    .line 299
    return p0
.end method

.method public static final m(ILjava/lang/String;)I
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

.method public static n(Ljava/io/ByteArrayInputStream;I)[I
    .locals 5

    .line 1
    new-array v0, p1, [I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v1, p1, :cond_0

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    invoke-static {p0, v3}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 9
    .line 10
    .line 11
    move-result-wide v3

    .line 12
    long-to-int v4, v3

    .line 13
    add-int/2addr v2, v4

    .line 14
    aput v2, v0, v1

    .line 15
    .line 16
    add-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    return-object v0
.end method

.method public static final o(I)I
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

.method public static final p(I)I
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
    :pswitch_data_1
    .packed-switch 0x14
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

.method public static q(Ljava/io/FileInputStream;[B[B[Lׅ/uu;)[Lׅ/uu;
    .locals 6

    .line 1
    sget-object v0, Lׅ/u31;->K:[B

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const-string v2, "Unsupported meta version"

    .line 8
    .line 9
    const-string v3, "Content found after the end of file"

    .line 10
    .line 11
    const/4 v4, 0x4

    .line 12
    if-eqz v1, :cond_3

    .line 13
    .line 14
    sget-object v1, Lׅ/u31;->X:[B

    .line 15
    .line 16
    invoke-static {v1, p2}, Ljava/util/Arrays;->equals([B[B)Z

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    if-nez p2, :cond_2

    .line 21
    .line 22
    invoke-static {p1, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    invoke-static {p0, p1}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 30
    .line 31
    .line 32
    move-result-wide p1

    .line 33
    long-to-int p2, p1

    .line 34
    invoke-static {p0, v4}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 35
    .line 36
    .line 37
    move-result-wide v0

    .line 38
    invoke-static {p0, v4}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 39
    .line 40
    .line 41
    move-result-wide v4

    .line 42
    long-to-int p1, v4

    .line 43
    long-to-int v1, v0

    .line 44
    invoke-static {p0, p1, v1}, Lׅ/cm2;->l(Ljava/io/FileInputStream;II)[B

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p0}, Ljava/io/InputStream;->read()I

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    if-gtz p0, :cond_0

    .line 53
    .line 54
    new-instance p0, Ljava/io/ByteArrayInputStream;

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 57
    .line 58
    .line 59
    :try_start_0
    invoke-static {p0, p2, p3}, Lׅ/cy0;->r(Ljava/io/ByteArrayInputStream;I[Lׅ/uu;)[Lׅ/uu;

    .line 60
    .line 61
    .line 62
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V

    .line 64
    .line 65
    .line 66
    return-object p1

    .line 67
    :catchall_0
    move-exception p1

    .line 68
    :try_start_1
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :catchall_1
    move-exception p0

    .line 73
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    :goto_0
    throw p1

    .line 77
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 78
    .line 79
    invoke-direct {p0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw p0

    .line 83
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 84
    .line 85
    invoke-direct {p0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw p0

    .line 89
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 90
    .line 91
    const-string p1, "Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher"

    .line 92
    .line 93
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw p0

    .line 97
    :cond_3
    sget-object v0, Lׅ/u31;->Н:[B

    .line 98
    .line 99
    invoke-static {p1, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-eqz p1, :cond_5

    .line 104
    .line 105
    const/4 p1, 0x2

    .line 106
    invoke-static {p0, p1}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 107
    .line 108
    .line 109
    move-result-wide v0

    .line 110
    long-to-int p1, v0

    .line 111
    invoke-static {p0, v4}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 112
    .line 113
    .line 114
    move-result-wide v0

    .line 115
    invoke-static {p0, v4}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 116
    .line 117
    .line 118
    move-result-wide v4

    .line 119
    long-to-int v2, v4

    .line 120
    long-to-int v1, v0

    .line 121
    invoke-static {p0, v2, v1}, Lׅ/cm2;->l(Ljava/io/FileInputStream;II)[B

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {p0}, Ljava/io/InputStream;->read()I

    .line 126
    .line 127
    .line 128
    move-result p0

    .line 129
    if-gtz p0, :cond_4

    .line 130
    .line 131
    new-instance p0, Ljava/io/ByteArrayInputStream;

    .line 132
    .line 133
    invoke-direct {p0, v0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 134
    .line 135
    .line 136
    :try_start_2
    invoke-static {p0, p2, p1, p3}, Lׅ/cy0;->s(Ljava/io/ByteArrayInputStream;[BI[Lׅ/uu;)[Lׅ/uu;

    .line 137
    .line 138
    .line 139
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 140
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V

    .line 141
    .line 142
    .line 143
    return-object p1

    .line 144
    :catchall_2
    move-exception p1

    .line 145
    :try_start_3
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 146
    .line 147
    .line 148
    goto :goto_1

    .line 149
    :catchall_3
    move-exception p0

    .line 150
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 151
    .line 152
    .line 153
    :goto_1
    throw p1

    .line 154
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 155
    .line 156
    invoke-direct {p0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    throw p0

    .line 160
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 161
    .line 162
    invoke-direct {p0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    throw p0
.end method

.method public static r(Ljava/io/ByteArrayInputStream;I[Lׅ/uu;)[Lׅ/uu;
    .locals 7

    .line 1
    invoke-virtual {p0}, Ljava/io/InputStream;->available()I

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
    new-array p0, v1, [Lׅ/uu;

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    array-length v0, p2

    .line 12
    if-ne p1, v0, :cond_4

    .line 13
    .line 14
    new-array v0, p1, [Ljava/lang/String;

    .line 15
    .line 16
    new-array v2, p1, [I

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    :goto_0
    if-ge v3, p1, :cond_1

    .line 20
    .line 21
    const/4 v4, 0x2

    .line 22
    invoke-static {p0, v4}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 23
    .line 24
    .line 25
    move-result-wide v5

    .line 26
    long-to-int v6, v5

    .line 27
    invoke-static {p0, v4}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 28
    .line 29
    .line 30
    move-result-wide v4

    .line 31
    long-to-int v5, v4

    .line 32
    aput v5, v2, v3

    .line 33
    .line 34
    new-instance v4, Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {p0, v6}, Lׅ/cm2;->k(Ljava/io/InputStream;I)[B

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    sget-object v6, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 41
    .line 42
    invoke-direct {v4, v5, v6}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 43
    .line 44
    .line 45
    aput-object v4, v0, v3

    .line 46
    .line 47
    add-int/lit8 v3, v3, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    :goto_1
    if-ge v1, p1, :cond_3

    .line 51
    .line 52
    aget-object v3, p2, v1

    .line 53
    .line 54
    iget-object v4, v3, Lׅ/uu;->B:Ljava/lang/String;

    .line 55
    .line 56
    aget-object v5, v0, v1

    .line 57
    .line 58
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    if-eqz v4, :cond_2

    .line 63
    .line 64
    aget v4, v2, v1

    .line 65
    .line 66
    iput v4, v3, Lׅ/uu;->х:I

    .line 67
    .line 68
    invoke-static {p0, v4}, Lׅ/cy0;->n(Ljava/io/ByteArrayInputStream;I)[I

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    iput-object v4, v3, Lׅ/uu;->x:[I

    .line 73
    .line 74
    add-int/lit8 v1, v1, 0x1

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 78
    .line 79
    const-string p1, "Order of dexfiles in metadata did not match baseline"

    .line 80
    .line 81
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p0

    .line 85
    :cond_3
    return-object p2

    .line 86
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 87
    .line 88
    const-string p1, "Mismatched number of dex files found in metadata"

    .line 89
    .line 90
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    throw p0
.end method

.method public static s(Ljava/io/ByteArrayInputStream;[BI[Lׅ/uu;)[Lׅ/uu;
    .locals 10

    .line 1
    invoke-virtual {p0}, Ljava/io/InputStream;->available()I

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
    new-array p0, v1, [Lׅ/uu;

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    array-length v0, p3

    .line 12
    if-ne p2, v0, :cond_9

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-ge v0, p2, :cond_8

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    invoke-static {p0, v2}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 19
    .line 20
    .line 21
    invoke-static {p0, v2}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 22
    .line 23
    .line 24
    move-result-wide v3

    .line 25
    long-to-int v4, v3

    .line 26
    new-instance v3, Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {p0, v4}, Lׅ/cm2;->k(Ljava/io/InputStream;I)[B

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    sget-object v5, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 33
    .line 34
    invoke-direct {v3, v4, v5}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 35
    .line 36
    .line 37
    const/4 v4, 0x4

    .line 38
    invoke-static {p0, v4}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 39
    .line 40
    .line 41
    move-result-wide v4

    .line 42
    invoke-static {p0, v2}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 43
    .line 44
    .line 45
    move-result-wide v6

    .line 46
    long-to-int v2, v6

    .line 47
    array-length v6, p3

    .line 48
    const/4 v7, 0x0

    .line 49
    if-gtz v6, :cond_1

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_1
    const-string v6, "!"

    .line 53
    .line 54
    invoke-virtual {v3, v6}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    if-gez v6, :cond_2

    .line 59
    .line 60
    const-string v6, ":"

    .line 61
    .line 62
    invoke-virtual {v3, v6}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    :cond_2
    if-lez v6, :cond_3

    .line 67
    .line 68
    add-int/lit8 v6, v6, 0x1

    .line 69
    .line 70
    invoke-virtual {v3, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    goto :goto_1

    .line 75
    :cond_3
    move-object v6, v3

    .line 76
    :goto_1
    const/4 v8, 0x0

    .line 77
    :goto_2
    array-length v9, p3

    .line 78
    if-ge v8, v9, :cond_5

    .line 79
    .line 80
    aget-object v9, p3, v8

    .line 81
    .line 82
    iget-object v9, v9, Lׅ/uu;->B:Ljava/lang/String;

    .line 83
    .line 84
    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v9

    .line 88
    if-eqz v9, :cond_4

    .line 89
    .line 90
    aget-object v7, p3, v8

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_4
    add-int/lit8 v8, v8, 0x1

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_5
    :goto_3
    if-eqz v7, :cond_7

    .line 97
    .line 98
    iput-wide v4, v7, Lׅ/uu;->A:J

    .line 99
    .line 100
    invoke-static {p0, v2}, Lׅ/cy0;->n(Ljava/io/ByteArrayInputStream;I)[I

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    sget-object v4, Lׅ/u31;->К:[B

    .line 105
    .line 106
    invoke-static {p1, v4}, Ljava/util/Arrays;->equals([B[B)Z

    .line 107
    .line 108
    .line 109
    move-result v4

    .line 110
    if-eqz v4, :cond_6

    .line 111
    .line 112
    iput v2, v7, Lׅ/uu;->х:I

    .line 113
    .line 114
    iput-object v3, v7, Lׅ/uu;->x:[I

    .line 115
    .line 116
    :cond_6
    add-int/lit8 v0, v0, 0x1

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_7
    const-string p0, "Missing profile key: "

    .line 120
    .line 121
    invoke-virtual {p0, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 126
    .line 127
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    throw p1

    .line 131
    :cond_8
    return-object p3

    .line 132
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 133
    .line 134
    const-string p1, "Mismatched number of dex files found in metadata"

    .line 135
    .line 136
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    throw p0
.end method

.method public static t(Ljava/io/FileInputStream;[BLjava/lang/String;)[Lׅ/uu;
    .locals 5

    .line 1
    sget-object v0, Lׅ/u31;->x:[B

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-static {p0, p1}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    long-to-int p1, v0

    .line 15
    const/4 v0, 0x4

    .line 16
    invoke-static {p0, v0}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    invoke-static {p0, v0}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 21
    .line 22
    .line 23
    move-result-wide v3

    .line 24
    long-to-int v0, v3

    .line 25
    long-to-int v2, v1

    .line 26
    invoke-static {p0, v0, v2}, Lׅ/cm2;->l(Ljava/io/FileInputStream;II)[B

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p0}, Ljava/io/InputStream;->read()I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-gtz p0, :cond_0

    .line 35
    .line 36
    new-instance p0, Ljava/io/ByteArrayInputStream;

    .line 37
    .line 38
    invoke-direct {p0, v0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 39
    .line 40
    .line 41
    :try_start_0
    invoke-static {p0, p2, p1}, Lׅ/cy0;->u(Ljava/io/ByteArrayInputStream;Ljava/lang/String;I)[Lׅ/uu;

    .line 42
    .line 43
    .line 44
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V

    .line 46
    .line 47
    .line 48
    return-object p1

    .line 49
    :catchall_0
    move-exception p1

    .line 50
    :try_start_1
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catchall_1
    move-exception p0

    .line 55
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    :goto_0
    throw p1

    .line 59
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 60
    .line 61
    const-string p1, "Content found after the end of file"

    .line 62
    .line 63
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p0

    .line 67
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 68
    .line 69
    const-string p1, "Unsupported version"

    .line 70
    .line 71
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw p0
.end method

.method public static u(Ljava/io/ByteArrayInputStream;Ljava/lang/String;I)[Lׅ/uu;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/io/InputStream;->available()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    new-array v0, v3, [Lׅ/uu;

    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_0
    new-array v2, v1, [Lׅ/uu;

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    :goto_0
    const/4 v5, 0x2

    .line 19
    if-ge v4, v1, :cond_1

    .line 20
    .line 21
    invoke-static {v0, v5}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 22
    .line 23
    .line 24
    move-result-wide v6

    .line 25
    long-to-int v7, v6

    .line 26
    invoke-static {v0, v5}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 27
    .line 28
    .line 29
    move-result-wide v5

    .line 30
    long-to-int v13, v5

    .line 31
    const/4 v5, 0x4

    .line 32
    invoke-static {v0, v5}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 33
    .line 34
    .line 35
    move-result-wide v8

    .line 36
    invoke-static {v0, v5}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 37
    .line 38
    .line 39
    move-result-wide v11

    .line 40
    invoke-static {v0, v5}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 41
    .line 42
    .line 43
    move-result-wide v5

    .line 44
    new-instance v10, Lׅ/uu;

    .line 45
    .line 46
    move-object v14, v10

    .line 47
    new-instance v10, Ljava/lang/String;

    .line 48
    .line 49
    invoke-static {v0, v7}, Lׅ/cm2;->k(Ljava/io/InputStream;I)[B

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    sget-object v15, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 54
    .line 55
    invoke-direct {v10, v7, v15}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 56
    .line 57
    .line 58
    long-to-int v7, v8

    .line 59
    long-to-int v15, v5

    .line 60
    new-array v5, v13, [I

    .line 61
    .line 62
    new-instance v17, Ljava/util/TreeMap;

    .line 63
    .line 64
    invoke-direct/range {v17 .. v17}, Ljava/util/TreeMap;-><init>()V

    .line 65
    .line 66
    .line 67
    move-object/from16 v9, p1

    .line 68
    .line 69
    move-object/from16 v16, v5

    .line 70
    .line 71
    move-object v8, v14

    .line 72
    move v14, v7

    .line 73
    invoke-direct/range {v8 .. v17}, Lׅ/uu;-><init>(Ljava/lang/String;Ljava/lang/String;JIII[ILjava/util/TreeMap;)V

    .line 74
    .line 75
    .line 76
    move-object v14, v8

    .line 77
    aput-object v14, v2, v4

    .line 78
    .line 79
    add-int/lit8 v4, v4, 0x1

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_1
    const/4 v4, 0x0

    .line 83
    :goto_1
    if-ge v4, v1, :cond_e

    .line 84
    .line 85
    aget-object v6, v2, v4

    .line 86
    .line 87
    invoke-virtual {v0}, Ljava/io/InputStream;->available()I

    .line 88
    .line 89
    .line 90
    move-result v7

    .line 91
    iget v8, v6, Lׅ/uu;->Х:I

    .line 92
    .line 93
    iget v9, v6, Lׅ/uu;->X:I

    .line 94
    .line 95
    iget-object v10, v6, Lׅ/uu;->y:Ljava/util/TreeMap;

    .line 96
    .line 97
    sub-int/2addr v7, v8

    .line 98
    const/4 v8, 0x0

    .line 99
    :cond_2
    invoke-virtual {v0}, Ljava/io/InputStream;->available()I

    .line 100
    .line 101
    .line 102
    move-result v11

    .line 103
    const/4 v12, 0x7

    .line 104
    if-le v11, v7, :cond_7

    .line 105
    .line 106
    invoke-static {v0, v5}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 107
    .line 108
    .line 109
    move-result-wide v13

    .line 110
    long-to-int v11, v13

    .line 111
    add-int/2addr v8, v11

    .line 112
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 113
    .line 114
    .line 115
    move-result-object v11

    .line 116
    const/4 v13, 0x1

    .line 117
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 118
    .line 119
    .line 120
    move-result-object v14

    .line 121
    invoke-virtual {v10, v11, v14}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    invoke-static {v0, v5}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 125
    .line 126
    .line 127
    move-result-wide v14

    .line 128
    long-to-int v11, v14

    .line 129
    :goto_2
    if-lez v11, :cond_2

    .line 130
    .line 131
    invoke-static {v0, v5}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 132
    .line 133
    .line 134
    invoke-static {v0, v13}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 135
    .line 136
    .line 137
    move-result-wide v14

    .line 138
    long-to-int v15, v14

    .line 139
    const/4 v14, 0x6

    .line 140
    if-ne v15, v14, :cond_4

    .line 141
    .line 142
    :cond_3
    :goto_3
    move/from16 v16, v4

    .line 143
    .line 144
    const/4 v14, 0x0

    .line 145
    goto :goto_6

    .line 146
    :cond_4
    if-ne v15, v12, :cond_5

    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_5
    :goto_4
    if-lez v15, :cond_3

    .line 150
    .line 151
    invoke-static {v0, v13}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 152
    .line 153
    .line 154
    move/from16 v16, v4

    .line 155
    .line 156
    const/4 v14, 0x0

    .line 157
    invoke-static {v0, v13}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 158
    .line 159
    .line 160
    move-result-wide v3

    .line 161
    long-to-int v4, v3

    .line 162
    :goto_5
    if-lez v4, :cond_6

    .line 163
    .line 164
    invoke-static {v0, v5}, Lׅ/cm2;->m(Ljava/io/InputStream;I)J

    .line 165
    .line 166
    .line 167
    add-int/lit8 v4, v4, -0x1

    .line 168
    .line 169
    goto :goto_5

    .line 170
    :cond_6
    add-int/lit8 v15, v15, -0x1

    .line 171
    .line 172
    move/from16 v4, v16

    .line 173
    .line 174
    const/4 v3, 0x0

    .line 175
    goto :goto_4

    .line 176
    :goto_6
    add-int/lit8 v11, v11, -0x1

    .line 177
    .line 178
    move/from16 v4, v16

    .line 179
    .line 180
    const/4 v3, 0x0

    .line 181
    goto :goto_2

    .line 182
    :cond_7
    move/from16 v16, v4

    .line 183
    .line 184
    const/4 v14, 0x0

    .line 185
    invoke-virtual {v0}, Ljava/io/InputStream;->available()I

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    if-ne v3, v7, :cond_d

    .line 190
    .line 191
    iget v3, v6, Lׅ/uu;->х:I

    .line 192
    .line 193
    invoke-static {v0, v3}, Lׅ/cy0;->n(Ljava/io/ByteArrayInputStream;I)[I

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    iput-object v3, v6, Lׅ/uu;->x:[I

    .line 198
    .line 199
    mul-int/lit8 v3, v9, 0x2

    .line 200
    .line 201
    add-int/2addr v3, v12

    .line 202
    and-int/lit8 v3, v3, -0x8

    .line 203
    .line 204
    div-int/lit8 v3, v3, 0x8

    .line 205
    .line 206
    invoke-static {v0, v3}, Lׅ/cm2;->k(Ljava/io/InputStream;I)[B

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    invoke-static {v3}, Ljava/util/BitSet;->valueOf([B)Ljava/util/BitSet;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    const/4 v4, 0x0

    .line 215
    :goto_7
    if-ge v4, v9, :cond_c

    .line 216
    .line 217
    invoke-virtual {v3, v4}, Ljava/util/BitSet;->get(I)Z

    .line 218
    .line 219
    .line 220
    move-result v6

    .line 221
    if-eqz v6, :cond_8

    .line 222
    .line 223
    const/4 v6, 0x2

    .line 224
    goto :goto_8

    .line 225
    :cond_8
    const/4 v6, 0x0

    .line 226
    :goto_8
    add-int v7, v4, v9

    .line 227
    .line 228
    invoke-virtual {v3, v7}, Ljava/util/BitSet;->get(I)Z

    .line 229
    .line 230
    .line 231
    move-result v7

    .line 232
    if-eqz v7, :cond_9

    .line 233
    .line 234
    or-int/lit8 v6, v6, 0x4

    .line 235
    .line 236
    :cond_9
    if-eqz v6, :cond_b

    .line 237
    .line 238
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 239
    .line 240
    .line 241
    move-result-object v7

    .line 242
    invoke-virtual {v10, v7}, Ljava/util/TreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v7

    .line 246
    check-cast v7, Ljava/lang/Integer;

    .line 247
    .line 248
    if-nez v7, :cond_a

    .line 249
    .line 250
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 251
    .line 252
    .line 253
    move-result-object v7

    .line 254
    :cond_a
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 255
    .line 256
    .line 257
    move-result-object v8

    .line 258
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 259
    .line 260
    .line 261
    move-result v7

    .line 262
    or-int/2addr v6, v7

    .line 263
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 264
    .line 265
    .line 266
    move-result-object v6

    .line 267
    invoke-virtual {v10, v8, v6}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    :cond_b
    add-int/lit8 v4, v4, 0x1

    .line 271
    .line 272
    goto :goto_7

    .line 273
    :cond_c
    add-int/lit8 v4, v16, 0x1

    .line 274
    .line 275
    const/4 v3, 0x0

    .line 276
    goto/16 :goto_1

    .line 277
    .line 278
    :cond_d
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 279
    .line 280
    const-string v1, "Read too much data during profile line parse"

    .line 281
    .line 282
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    throw v0

    .line 286
    :cond_e
    return-object v2
.end method

.method public static final v(Lׅ/ev;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/ev;->х:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/n82;

    .line 4
    .line 5
    iget-object p0, p0, Lׅ/ev;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lׅ/rj0;

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    if-eqz p0, :cond_3

    .line 11
    .line 12
    iget-object p0, p0, Lׅ/rj0;->B:Lׅ/u9;

    .line 13
    .line 14
    instance-of v2, p0, Lׅ/bj0;

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    check-cast p0, Lׅ/bj0;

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
    iput-boolean v2, v0, Lׅ/n82;->B:Z

    .line 28
    .line 29
    :cond_1
    if-eqz v0, :cond_2

    .line 30
    .line 31
    iget v2, p0, Lׅ/bj0;->А:I

    .line 32
    .line 33
    add-int/lit8 v3, v2, -0x1

    .line 34
    .line 35
    invoke-virtual {v0, v2, v3}, Lׅ/n82;->Х(II)V

    .line 36
    .line 37
    .line 38
    :cond_2
    iput v1, p0, Lׅ/bj0;->A:I

    .line 39
    .line 40
    :cond_3
    if-eqz v0, :cond_6

    .line 41
    .line 42
    iget-object p0, v0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p0, [Lׅ/x61;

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
    invoke-virtual {v0}, Lׅ/x61;->Х()V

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

.method public static final w(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V
    .locals 9

    .line 1
    instance-of v0, p1, Lׅ/iw;

    .line 2
    .line 3
    if-eqz v0, :cond_7

    .line 4
    .line 5
    check-cast p1, Lׅ/iw;

    .line 6
    .line 7
    iget-object v0, p1, Lׅ/iw;->x:Lׅ/jq;

    .line 8
    .line 9
    iget-object v1, p1, Lׅ/iw;->y:Lkotlin/coroutines/jvm/internal/ContinuationImpl;

    .line 10
    .line 11
    invoke-static {p0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    move-object v3, p0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance v3, Lׅ/on;

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    invoke-direct {v3, v2, v4}, Lׅ/on;-><init>(Ljava/lang/Throwable;Z)V

    .line 23
    .line 24
    .line 25
    :goto_0
    invoke-interface {v1}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Lׅ/jq;->Х()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    iput-object v3, p1, Lׅ/iw;->K:Ljava/lang/Object;

    .line 36
    .line 37
    iput v4, p1, Lׅ/jw;->X:I

    .line 38
    .line 39
    invoke-interface {v1}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {v0, p0, p1}, Lׅ/jq;->х(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    invoke-static {}, Lׅ/b12;->В()Lׅ/b20;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iget-wide v5, v0, Lׅ/b20;->A:J

    .line 52
    .line 53
    const-wide v7, 0x100000000L

    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    cmp-long v2, v5, v7

    .line 59
    .line 60
    if-ltz v2, :cond_3

    .line 61
    .line 62
    iput-object v3, p1, Lׅ/iw;->K:Ljava/lang/Object;

    .line 63
    .line 64
    iput v4, p1, Lׅ/jw;->X:I

    .line 65
    .line 66
    iget-object p0, v0, Lׅ/b20;->x:Lkotlin/collections/ArrayDeque;

    .line 67
    .line 68
    if-nez p0, :cond_2

    .line 69
    .line 70
    new-instance p0, Lkotlin/collections/ArrayDeque;

    .line 71
    .line 72
    invoke-direct {p0}, Lkotlin/collections/ArrayDeque;-><init>()V

    .line 73
    .line 74
    .line 75
    iput-object p0, v0, Lׅ/b20;->x:Lkotlin/collections/ArrayDeque;

    .line 76
    .line 77
    :cond_2
    invoke-virtual {p0, p1}, Lkotlin/collections/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_3
    invoke-virtual {v0, v4}, Lׅ/b20;->y(Z)V

    .line 82
    .line 83
    .line 84
    :try_start_0
    invoke-interface {v1}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    sget-object v4, Lׅ/fc0;->B:Lׅ/fc0;

    .line 89
    .line 90
    invoke-interface {v2, v4}, Lkotlin/coroutines/CoroutineContext;->get(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    check-cast v2, Lׅ/yh0;

    .line 95
    .line 96
    if-eqz v2, :cond_4

    .line 97
    .line 98
    invoke-interface {v2}, Lׅ/yh0;->В()Z

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    if-nez v4, :cond_4

    .line 103
    .line 104
    check-cast v2, Lׅ/hi0;

    .line 105
    .line 106
    invoke-virtual {v2}, Lׅ/hi0;->К()Ljava/util/concurrent/CancellationException;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    invoke-virtual {p1, v3, p0}, Lׅ/iw;->В(Ljava/lang/Object;Ljava/util/concurrent/CancellationException;)V

    .line 111
    .line 112
    .line 113
    invoke-static {p0}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    invoke-virtual {p1, p0}, Lׅ/iw;->resumeWith(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    goto :goto_1

    .line 121
    :catchall_0
    move-exception p0

    .line 122
    goto :goto_3

    .line 123
    :cond_4
    iget-object v2, p1, Lׅ/iw;->H:Ljava/lang/Object;

    .line 124
    .line 125
    invoke-interface {v1}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    invoke-static {v3, v2}, Lׅ/vs;->k(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    sget-object v4, Lׅ/vs;->р:Lׅ/g00;

    .line 134
    .line 135
    if-eq v2, v4, :cond_5

    .line 136
    .line 137
    invoke-static {v1, v3}, Lׅ/vs;->l(Lkotlin/coroutines/Continuation;Lkotlin/coroutines/CoroutineContext;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 138
    .line 139
    .line 140
    :cond_5
    :try_start_1
    invoke-interface {v1, p0}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 141
    .line 142
    .line 143
    :try_start_2
    invoke-static {v3, v2}, Lׅ/vs;->h(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    :cond_6
    :goto_1
    invoke-virtual {v0}, Lׅ/b20;->у()Z

    .line 147
    .line 148
    .line 149
    move-result p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 150
    if-nez p0, :cond_6

    .line 151
    .line 152
    :goto_2
    invoke-virtual {v0}, Lׅ/b20;->X()V

    .line 153
    .line 154
    .line 155
    goto :goto_4

    .line 156
    :catchall_1
    move-exception p0

    .line 157
    :try_start_3
    invoke-static {v3, v2}, Lׅ/vs;->h(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 161
    :goto_3
    const/4 v1, 0x0

    .line 162
    :try_start_4
    invoke-virtual {p1, p0, v1}, Lׅ/jw;->х(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 163
    .line 164
    .line 165
    goto :goto_2

    .line 166
    :goto_4
    return-void

    .line 167
    :catchall_2
    move-exception p0

    .line 168
    invoke-virtual {v0}, Lׅ/b20;->X()V

    .line 169
    .line 170
    .line 171
    throw p0

    .line 172
    :cond_7
    invoke-interface {p1, p0}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    return-void
.end method

.method public static final x(Lokio/RealBufferedSource;Lokio/ByteString;IIJJ)J
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual/range {p1 .. p1}, Lokio/ByteString;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    int-to-long v2, v1

    .line 8
    move/from16 v8, p2

    .line 9
    .line 10
    int-to-long v4, v8

    .line 11
    move/from16 v11, p3

    .line 12
    .line 13
    int-to-long v6, v11

    .line 14
    invoke-static/range {v2 .. v7}, Lokio/-SegmentedByteString;->checkOffsetAndCount(JJJ)V

    .line 15
    .line 16
    .line 17
    move-wide v1, v6

    .line 18
    iget-boolean v3, v0, Lokio/RealBufferedSource;->closed:Z

    .line 19
    .line 20
    if-nez v3, :cond_6

    .line 21
    .line 22
    move-wide/from16 v6, p4

    .line 23
    .line 24
    :goto_0
    iget-object v4, v0, Lokio/RealBufferedSource;->bufferField:Lokio/Buffer;

    .line 25
    .line 26
    move-object/from16 v5, p1

    .line 27
    .line 28
    move v10, v8

    .line 29
    move-wide/from16 v8, p6

    .line 30
    .line 31
    invoke-static/range {v4 .. v11}, Lׅ/В;->В(Lokio/Buffer;Lokio/ByteString;JJII)J

    .line 32
    .line 33
    .line 34
    move-result-wide v3

    .line 35
    move-wide v10, v6

    .line 36
    const-wide/16 v12, -0x1

    .line 37
    .line 38
    cmp-long v5, v3, v12

    .line 39
    .line 40
    if-eqz v5, :cond_0

    .line 41
    .line 42
    return-wide v3

    .line 43
    :cond_0
    iget-object v3, v0, Lokio/RealBufferedSource;->bufferField:Lokio/Buffer;

    .line 44
    .line 45
    invoke-virtual {v3}, Lokio/Buffer;->size()J

    .line 46
    .line 47
    .line 48
    move-result-wide v3

    .line 49
    sub-long/2addr v3, v1

    .line 50
    const-wide/16 v5, 0x1

    .line 51
    .line 52
    add-long v14, v3, v5

    .line 53
    .line 54
    cmp-long v3, v14, p6

    .line 55
    .line 56
    if-ltz v3, :cond_1

    .line 57
    .line 58
    goto :goto_3

    .line 59
    :cond_1
    iget-object v4, v0, Lokio/RealBufferedSource;->bufferField:Lokio/Buffer;

    .line 60
    .line 61
    invoke-virtual {v4}, Lokio/Buffer;->size()J

    .line 62
    .line 63
    .line 64
    move-result-wide v7

    .line 65
    cmp-long v3, v7, p6

    .line 66
    .line 67
    if-gez v3, :cond_2

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_2
    invoke-virtual {v4}, Lokio/Buffer;->size()J

    .line 71
    .line 72
    .line 73
    move-result-wide v7

    .line 74
    sub-long v7, v7, p6

    .line 75
    .line 76
    add-long/2addr v7, v5

    .line 77
    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->max(JJ)J

    .line 78
    .line 79
    .line 80
    move-result-wide v7

    .line 81
    long-to-int v3, v7

    .line 82
    invoke-virtual {v4}, Lokio/Buffer;->size()J

    .line 83
    .line 84
    .line 85
    move-result-wide v7

    .line 86
    sub-long/2addr v7, v10

    .line 87
    add-long/2addr v7, v5

    .line 88
    invoke-static {v1, v2, v7, v8}, Ljava/lang/Math;->min(JJ)J

    .line 89
    .line 90
    .line 91
    move-result-wide v5

    .line 92
    long-to-int v6, v5

    .line 93
    add-int/lit8 v6, v6, -0x1

    .line 94
    .line 95
    if-gt v3, v6, :cond_5

    .line 96
    .line 97
    move v9, v6

    .line 98
    :goto_1
    invoke-virtual {v4}, Lokio/Buffer;->size()J

    .line 99
    .line 100
    .line 101
    move-result-wide v5

    .line 102
    int-to-long v7, v9

    .line 103
    sub-long/2addr v5, v7

    .line 104
    move-object/from16 v7, p1

    .line 105
    .line 106
    move/from16 v8, p2

    .line 107
    .line 108
    invoke-virtual/range {v4 .. v9}, Lokio/Buffer;->rangeEquals(JLokio/ByteString;II)Z

    .line 109
    .line 110
    .line 111
    move-result v5

    .line 112
    if-eqz v5, :cond_4

    .line 113
    .line 114
    :goto_2
    iget-object v3, v0, Lokio/RealBufferedSource;->source:Lokio/Source;

    .line 115
    .line 116
    iget-object v4, v0, Lokio/RealBufferedSource;->bufferField:Lokio/Buffer;

    .line 117
    .line 118
    const-wide/16 v5, 0x2000

    .line 119
    .line 120
    invoke-interface {v3, v4, v5, v6}, Lokio/Source;->read(Lokio/Buffer;J)J

    .line 121
    .line 122
    .line 123
    move-result-wide v3

    .line 124
    cmp-long v5, v3, v12

    .line 125
    .line 126
    if-nez v5, :cond_3

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_3
    invoke-static {v10, v11, v14, v15}, Ljava/lang/Math;->max(JJ)J

    .line 130
    .line 131
    .line 132
    move-result-wide v6

    .line 133
    move/from16 v8, p2

    .line 134
    .line 135
    move/from16 v11, p3

    .line 136
    .line 137
    goto :goto_0

    .line 138
    :cond_4
    if-eq v9, v3, :cond_5

    .line 139
    .line 140
    add-int/lit8 v9, v9, -0x1

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_5
    :goto_3
    return-wide v12

    .line 144
    :cond_6
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 145
    .line 146
    const-string v1, "closed"

    .line 147
    .line 148
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    throw v0
.end method

.method public static y(Lׅ/qc1;Lׅ/rz;Landroid/view/View;Landroid/view/View;Lׅ/kc1;Z)I
    .locals 0

    .line 1
    invoke-virtual {p4}, Lׅ/kc1;->o()I

    .line 2
    .line 3
    .line 4
    move-result p4

    .line 5
    if-eqz p4, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, Lׅ/qc1;->B()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_2

    .line 12
    .line 13
    if-eqz p2, :cond_2

    .line 14
    .line 15
    if-nez p3, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    if-nez p5, :cond_1

    .line 19
    .line 20
    invoke-static {p2}, Lׅ/kc1;->e(Landroid/view/View;)I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    invoke-static {p3}, Lׅ/kc1;->e(Landroid/view/View;)I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    sub-int/2addr p0, p1

    .line 29
    invoke-static {p0}, Ljava/lang/Math;->abs(I)I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    add-int/lit8 p0, p0, 0x1

    .line 34
    .line 35
    return p0

    .line 36
    :cond_1
    invoke-virtual {p1, p3}, Lׅ/rz;->B(Landroid/view/View;)I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    invoke-virtual {p1, p2}, Lׅ/rz;->х(Landroid/view/View;)I

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    sub-int/2addr p0, p2

    .line 45
    invoke-virtual {p1}, Lׅ/rz;->K()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    invoke-static {p1, p0}, Ljava/lang/Math;->min(II)I

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    return p0

    .line 54
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 55
    return p0
.end method

.method public static final z(IILandroid/view/View;Z)V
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
    invoke-static/range {v0 .. v5}, Lׅ/do1;->m(Landroid/view/View;IIIIZ)V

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

.method public static final А(ILׅ/x61;)V
    .locals 5

    .line 1
    iget-boolean v0, p1, Lׅ/x61;->x:Z

    .line 2
    .line 3
    if-nez v0, :cond_9

    .line 4
    .line 5
    invoke-virtual {p1, p0}, Lׅ/x61;->В(I)Lׅ/sj0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_8

    .line 10
    .line 11
    invoke-virtual {p0}, Lׅ/sj0;->A()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_8

    .line 16
    .line 17
    iget-object p1, p1, Lׅ/x61;->A:Landroid/view/View;

    .line 18
    .line 19
    if-eqz p1, :cond_8

    .line 20
    .line 21
    iget v0, p0, Lׅ/sj0;->K:I

    .line 22
    .line 23
    and-int/lit16 v1, v0, 0x80

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    instance-of v1, p1, Lׅ/th0;

    .line 28
    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, Lׅ/sj0;->Р()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-virtual {p0}, Lׅ/sj0;->B()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    move-object v3, p1

    .line 40
    check-cast v3, Lׅ/th0;

    .line 41
    .line 42
    iget v4, p0, Lׅ/sj0;->х:I

    .line 43
    .line 44
    invoke-interface {v3, v4, v1, v2}, Lׅ/th0;->S0(III)Z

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
    invoke-virtual {p0}, Lׅ/sj0;->Р()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    invoke-virtual {p0}, Lׅ/sj0;->B()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    invoke-static {v1, v3, p1, v2}, Lׅ/cy0;->z(IILandroid/view/View;Z)V

    .line 66
    .line 67
    .line 68
    :cond_1
    iget v1, p0, Lׅ/sj0;->B:I

    .line 69
    .line 70
    int-to-float v1, v1

    .line 71
    invoke-virtual {p1, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 72
    .line 73
    .line 74
    iget v1, p0, Lׅ/sj0;->В:I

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
    iget v1, p0, Lׅ/sj0;->Х:F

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
    iget v1, p0, Lׅ/sj0;->X:F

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
    iget v1, p0, Lׅ/sj0;->x:F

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
    iget v1, p0, Lׅ/sj0;->y:F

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
    iget v1, p0, Lׅ/sj0;->у:F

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
    iget v0, p0, Lׅ/sj0;->К:F

    .line 130
    .line 131
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 132
    .line 133
    .line 134
    :cond_7
    iput v2, p0, Lׅ/sj0;->K:I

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

.method public static final В(Lׅ/ev;Z)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/ev;->х:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p1, Lׅ/n82;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p1, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p1, [Lׅ/x61;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Lׅ/cm2;->В([Lׅ/x61;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object p0, p0, Lׅ/ev;->X:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Lׅ/rj0;

    .line 21
    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Lׅ/rj0;->e()[Lׅ/x61;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    invoke-static {p0}, Lׅ/cm2;->В([Lׅ/x61;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method public static К(Lׅ/qc1;Lׅ/rz;Landroid/view/View;Landroid/view/View;Lׅ/kc1;Z)I
    .locals 0

    .line 1
    invoke-virtual {p4}, Lׅ/kc1;->o()I

    .line 2
    .line 3
    .line 4
    move-result p4

    .line 5
    if-eqz p4, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, Lׅ/qc1;->B()I

    .line 8
    .line 9
    .line 10
    move-result p4

    .line 11
    if-eqz p4, :cond_2

    .line 12
    .line 13
    if-eqz p2, :cond_2

    .line 14
    .line 15
    if-nez p3, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    if-nez p5, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lׅ/qc1;->B()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0

    .line 25
    :cond_1
    invoke-virtual {p1, p3}, Lׅ/rz;->B(Landroid/view/View;)I

    .line 26
    .line 27
    .line 28
    move-result p4

    .line 29
    invoke-virtual {p1, p2}, Lׅ/rz;->х(Landroid/view/View;)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    sub-int/2addr p4, p1

    .line 34
    invoke-static {p2}, Lׅ/kc1;->e(Landroid/view/View;)I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    invoke-static {p3}, Lׅ/kc1;->e(Landroid/view/View;)I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    sub-int/2addr p1, p2

    .line 43
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    add-int/lit8 p1, p1, 0x1

    .line 48
    .line 49
    int-to-float p2, p4

    .line 50
    int-to-float p1, p1

    .line 51
    div-float/2addr p2, p1

    .line 52
    invoke-virtual {p0}, Lׅ/qc1;->B()I

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    int-to-float p0, p0

    .line 57
    mul-float p2, p2, p0

    .line 58
    .line 59
    float-to-int p0, p2

    .line 60
    return p0

    .line 61
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 62
    return p0
.end method

.method public static Н([Lׅ/uu;[B)[B
    .locals 8

    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    :goto_0
    if-ge v2, v0, :cond_0

    .line 6
    .line 7
    aget-object v4, p0, v2

    .line 8
    .line 9
    iget-object v5, v4, Lׅ/uu;->В:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v6, v4, Lׅ/uu;->B:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v5, v6, p1}, Lׅ/cy0;->Р(Ljava/lang/String;Ljava/lang/String;[B)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v5

    .line 17
    sget-object v6, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 18
    .line 19
    invoke-virtual {v5, v6}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    array-length v5, v5

    .line 24
    add-int/lit8 v5, v5, 0x10

    .line 25
    .line 26
    iget v6, v4, Lׅ/uu;->х:I

    .line 27
    .line 28
    mul-int/lit8 v6, v6, 0x2

    .line 29
    .line 30
    add-int/2addr v6, v5

    .line 31
    iget v5, v4, Lׅ/uu;->Х:I

    .line 32
    .line 33
    add-int/2addr v6, v5

    .line 34
    iget v4, v4, Lׅ/uu;->X:I

    .line 35
    .line 36
    mul-int/lit8 v4, v4, 0x2

    .line 37
    .line 38
    add-int/lit8 v4, v4, 0x7

    .line 39
    .line 40
    and-int/lit8 v4, v4, -0x8

    .line 41
    .line 42
    div-int/lit8 v4, v4, 0x8

    .line 43
    .line 44
    add-int/2addr v4, v6

    .line 45
    add-int/2addr v3, v4

    .line 46
    add-int/lit8 v2, v2, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 50
    .line 51
    invoke-direct {v0, v3}, Ljava/io/ByteArrayOutputStream;-><init>(I)V

    .line 52
    .line 53
    .line 54
    sget-object v2, Lׅ/u31;->y:[B

    .line 55
    .line 56
    invoke-static {p1, v2}, Ljava/util/Arrays;->equals([B[B)Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_1

    .line 61
    .line 62
    array-length v2, p0

    .line 63
    :goto_1
    if-ge v1, v2, :cond_3

    .line 64
    .line 65
    aget-object v4, p0, v1

    .line 66
    .line 67
    iget-object v5, v4, Lׅ/uu;->В:Ljava/lang/String;

    .line 68
    .line 69
    iget-object v6, v4, Lׅ/uu;->B:Ljava/lang/String;

    .line 70
    .line 71
    invoke-static {v5, v6, p1}, Lׅ/cy0;->Р(Ljava/lang/String;Ljava/lang/String;[B)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    invoke-static {v0, v4, v5}, Lׅ/cy0;->Q(Ljava/io/ByteArrayOutputStream;Lׅ/uu;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-static {v0, v4}, Lׅ/cy0;->N(Ljava/io/ByteArrayOutputStream;Lׅ/uu;)V

    .line 79
    .line 80
    .line 81
    add-int/lit8 v1, v1, 0x1

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_1
    array-length v2, p0

    .line 85
    const/4 v4, 0x0

    .line 86
    :goto_2
    if-ge v4, v2, :cond_2

    .line 87
    .line 88
    aget-object v5, p0, v4

    .line 89
    .line 90
    iget-object v6, v5, Lׅ/uu;->В:Ljava/lang/String;

    .line 91
    .line 92
    iget-object v7, v5, Lׅ/uu;->B:Ljava/lang/String;

    .line 93
    .line 94
    invoke-static {v6, v7, p1}, Lׅ/cy0;->Р(Ljava/lang/String;Ljava/lang/String;[B)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    invoke-static {v0, v5, v6}, Lׅ/cy0;->Q(Ljava/io/ByteArrayOutputStream;Lׅ/uu;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    add-int/lit8 v4, v4, 0x1

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_2
    array-length p1, p0

    .line 105
    :goto_3
    if-ge v1, p1, :cond_3

    .line 106
    .line 107
    aget-object v2, p0, v1

    .line 108
    .line 109
    invoke-static {v0, v2}, Lׅ/cy0;->N(Ljava/io/ByteArrayOutputStream;Lׅ/uu;)V

    .line 110
    .line 111
    .line 112
    add-int/lit8 v1, v1, 0x1

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_3
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->size()I

    .line 116
    .line 117
    .line 118
    move-result p0

    .line 119
    if-ne p0, v3, :cond_4

    .line 120
    .line 121
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    return-object p0

    .line 126
    :cond_4
    new-instance p0, Ljava/lang/StringBuilder;

    .line 127
    .line 128
    const-string p1, "The bytes saved do not match expectation. actual="

    .line 129
    .line 130
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->size()I

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    const-string p1, " expected="

    .line 141
    .line 142
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 153
    .line 154
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    throw p1
.end method

.method public static О(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    invoke-static {}, Lׅ/ce1;->A()Lׅ/ce1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0, p1}, Lׅ/ce1;->Х(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static Р(Ljava/lang/String;Ljava/lang/String;[B)Ljava/lang/String;
    .locals 6

    .line 1
    sget-object v0, Lׅ/u31;->у:[B

    .line 2
    .line 3
    sget-object v1, Lׅ/u31;->К:[B

    .line 4
    .line 5
    invoke-static {p2, v1}, Ljava/util/Arrays;->equals([B[B)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const-string v3, "!"

    .line 10
    .line 11
    const-string v4, ":"

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-static {p2, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    :goto_0
    move-object v2, v4

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move-object v2, v3

    .line 25
    :goto_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    if-gtz v5, :cond_3

    .line 30
    .line 31
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-eqz p0, :cond_2

    .line 36
    .line 37
    invoke-virtual {p1, v4, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    :cond_2
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_b

    .line 47
    .line 48
    invoke-virtual {p1, v3, v4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :cond_3
    const-string v5, "classes.dex"

    .line 54
    .line 55
    invoke-virtual {p1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-eqz v5, :cond_4

    .line 60
    .line 61
    return-object p0

    .line 62
    :cond_4
    invoke-virtual {p1, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-nez v5, :cond_9

    .line 67
    .line 68
    invoke-virtual {p1, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    if-eqz v5, :cond_5

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_5
    const-string v2, ".apk"

    .line 76
    .line 77
    invoke-virtual {p1, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_6

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_6
    new-instance v2, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-static {p2, v1}, Ljava/util/Arrays;->equals([B[B)Z

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    if-eqz p0, :cond_7

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_7
    invoke-static {p2, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    if-eqz p0, :cond_8

    .line 104
    .line 105
    :goto_2
    move-object v3, v4

    .line 106
    :cond_8
    invoke-static {v2, v3, p1}, Lׅ/fw1;->H(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    return-object p0

    .line 111
    :cond_9
    :goto_3
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result p0

    .line 115
    if-eqz p0, :cond_a

    .line 116
    .line 117
    invoke-virtual {p1, v4, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    return-object p0

    .line 122
    :cond_a
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result p0

    .line 126
    if-eqz p0, :cond_b

    .line 127
    .line 128
    invoke-virtual {p1, v3, v4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    return-object p0

    .line 133
    :cond_b
    :goto_4
    return-object p1
.end method

.method public static С(Landroid/view/View;)Z
    .locals 3

    .line 1
    move-object v0, p0

    .line 2
    :goto_0
    instance-of v1, v0, Lׅ/gm;

    .line 3
    .line 4
    if-eqz v1, :cond_1

    .line 5
    .line 6
    move-object v1, v0

    .line 7
    check-cast v1, Lׅ/gm;

    .line 8
    .line 9
    invoke-interface {v1, p0}, Lׅ/gm;->I0(Landroid/view/View;)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x2

    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x1

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 v2, 0x3

    .line 19
    if-ne v1, v2, :cond_1

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    instance-of v1, v0, Landroid/view/View;

    .line 27
    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    check-cast v0, Landroid/view/View;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 34
    return p0
.end method

.method public static о(Landroid/content/Context;Landroid/content/ComponentName;)Ljava/lang/String;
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

.method public static final р(I)I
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
    :pswitch_data_1
    .packed-switch 0x14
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

.method public static final с(Lׅ/ev;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ev;->х:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/n82;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, [Lׅ/x61;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {v0}, Lׅ/cm2;->a([Lׅ/x61;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object p0, p0, Lׅ/ev;->X:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, Lׅ/rj0;

    .line 19
    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Lׅ/rj0;->e()[Lׅ/x61;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    invoke-static {p0}, Lׅ/cm2;->a([Lׅ/x61;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public static у(Lׅ/qc1;Lׅ/rz;Landroid/view/View;Landroid/view/View;Lׅ/kc1;ZZ)I
    .locals 3

    .line 1
    invoke-virtual {p4}, Lׅ/kc1;->o()I

    .line 2
    .line 3
    .line 4
    move-result p4

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p4, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0}, Lׅ/qc1;->B()I

    .line 9
    .line 10
    .line 11
    move-result p4

    .line 12
    if-eqz p4, :cond_3

    .line 13
    .line 14
    if-eqz p2, :cond_3

    .line 15
    .line 16
    if-nez p3, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    invoke-static {p2}, Lׅ/kc1;->e(Landroid/view/View;)I

    .line 20
    .line 21
    .line 22
    move-result p4

    .line 23
    invoke-static {p3}, Lׅ/kc1;->e(Landroid/view/View;)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-static {p4, v1}, Ljava/lang/Math;->min(II)I

    .line 28
    .line 29
    .line 30
    move-result p4

    .line 31
    invoke-static {p2}, Lׅ/kc1;->e(Landroid/view/View;)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-static {p3}, Lׅ/kc1;->e(Landroid/view/View;)I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz p6, :cond_1

    .line 44
    .line 45
    invoke-virtual {p0}, Lׅ/qc1;->B()I

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    sub-int/2addr p0, v1

    .line 50
    add-int/lit8 p0, p0, -0x1

    .line 51
    .line 52
    invoke-static {v0, p0}, Ljava/lang/Math;->max(II)I

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-static {v0, p4}, Ljava/lang/Math;->max(II)I

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    :goto_0
    if-nez p5, :cond_2

    .line 62
    .line 63
    return p0

    .line 64
    :cond_2
    invoke-virtual {p1, p3}, Lׅ/rz;->B(Landroid/view/View;)I

    .line 65
    .line 66
    .line 67
    move-result p4

    .line 68
    invoke-virtual {p1, p2}, Lׅ/rz;->х(Landroid/view/View;)I

    .line 69
    .line 70
    .line 71
    move-result p5

    .line 72
    sub-int/2addr p4, p5

    .line 73
    invoke-static {p4}, Ljava/lang/Math;->abs(I)I

    .line 74
    .line 75
    .line 76
    move-result p4

    .line 77
    invoke-static {p2}, Lׅ/kc1;->e(Landroid/view/View;)I

    .line 78
    .line 79
    .line 80
    move-result p5

    .line 81
    invoke-static {p3}, Lׅ/kc1;->e(Landroid/view/View;)I

    .line 82
    .line 83
    .line 84
    move-result p3

    .line 85
    sub-int/2addr p5, p3

    .line 86
    invoke-static {p5}, Ljava/lang/Math;->abs(I)I

    .line 87
    .line 88
    .line 89
    move-result p3

    .line 90
    add-int/lit8 p3, p3, 0x1

    .line 91
    .line 92
    int-to-float p4, p4

    .line 93
    int-to-float p3, p3

    .line 94
    div-float/2addr p4, p3

    .line 95
    int-to-float p0, p0

    .line 96
    mul-float p0, p0, p4

    .line 97
    .line 98
    invoke-virtual {p1}, Lׅ/rz;->К()I

    .line 99
    .line 100
    .line 101
    move-result p3

    .line 102
    invoke-virtual {p1, p2}, Lׅ/rz;->х(Landroid/view/View;)I

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    sub-int/2addr p3, p1

    .line 107
    int-to-float p1, p3

    .line 108
    add-float/2addr p0, p1

    .line 109
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 110
    .line 111
    .line 112
    move-result p0

    .line 113
    return p0

    .line 114
    :cond_3
    :goto_1
    return v0
.end method


# virtual methods
.method public abstract h(Ljava/lang/Throwable;)V
.end method

.method public abstract i(I)V
.end method

.method public abstract j(Landroid/graphics/Typeface;)V
.end method

.method public abstract k(Lׅ/s11;)V
.end method

.method public Х(Landroid/graphics/Typeface;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lׅ/ka;

    .line 11
    .line 12
    const/16 v2, 0x14

    .line 13
    .line 14
    invoke-direct {v1, p0, v2, p1}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public х(I)V
    .locals 3

    .line 1
    new-instance v0, Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lׅ/p0;

    .line 11
    .line 12
    const/4 v2, 0x5

    .line 13
    invoke-direct {v1, p1, v2, p0}, Lׅ/p0;-><init>(IILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    return-void
.end method
