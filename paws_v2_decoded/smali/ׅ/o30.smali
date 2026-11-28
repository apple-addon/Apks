.class public final Lׅ/o30;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Cloneable;


# instance fields
.field public A:Lׅ/n30;

.field public B:Lׅ/n30;

.field public H:I

.field public K:I

.field public P:I

.field public X:Lׅ/n30;

.field public p:I

.field public x:Landroid/content/res/ColorStateList;

.field public y:Landroid/content/res/ColorStateList;

.field public О:I

.field public Р:I

.field public р:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, -0x80000000

    .line 5
    .line 6
    iput v0, p0, Lׅ/o30;->K:I

    .line 7
    .line 8
    iput v0, p0, Lׅ/o30;->H:I

    .line 9
    .line 10
    iput v0, p0, Lׅ/o30;->Р:I

    .line 11
    .line 12
    iput v0, p0, Lׅ/o30;->P:I

    .line 13
    .line 14
    iput v0, p0, Lׅ/o30;->р:I

    .line 15
    .line 16
    iput v0, p0, Lׅ/o30;->p:I

    .line 17
    .line 18
    iput v0, p0, Lׅ/o30;->О:I

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final clone()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 14

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lׅ/o30;->B:Lׅ/n30;

    .line 6
    .line 7
    iget-object v2, p0, Lׅ/o30;->x:Landroid/content/res/ColorStateList;

    .line 8
    .line 9
    iget-object v3, p0, Lׅ/o30;->y:Landroid/content/res/ColorStateList;

    .line 10
    .line 11
    iget v4, p0, Lׅ/o30;->K:I

    .line 12
    .line 13
    iget-object v5, p0, Lׅ/o30;->A:Lׅ/n30;

    .line 14
    .line 15
    iget-object v6, p0, Lׅ/o30;->X:Lׅ/n30;

    .line 16
    .line 17
    iget v7, p0, Lׅ/o30;->H:I

    .line 18
    .line 19
    iget v8, p0, Lׅ/o30;->Р:I

    .line 20
    .line 21
    new-instance v9, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    and-int/lit8 v10, v8, 0x77

    .line 27
    .line 28
    const/16 v11, 0x77

    .line 29
    .line 30
    if-ne v10, v11, :cond_0

    .line 31
    .line 32
    const-string v10, "FILL "

    .line 33
    .line 34
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_0
    and-int/lit8 v10, v8, 0x70

    .line 39
    .line 40
    const/16 v11, 0x70

    .line 41
    .line 42
    if-ne v10, v11, :cond_1

    .line 43
    .line 44
    const-string v10, "FILL_VERTICAL "

    .line 45
    .line 46
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    and-int/lit8 v10, v8, 0x30

    .line 51
    .line 52
    const/16 v11, 0x30

    .line 53
    .line 54
    if-ne v10, v11, :cond_2

    .line 55
    .line 56
    const-string v10, "TOP "

    .line 57
    .line 58
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    :cond_2
    and-int/lit8 v10, v8, 0x50

    .line 62
    .line 63
    const/16 v11, 0x50

    .line 64
    .line 65
    if-ne v10, v11, :cond_3

    .line 66
    .line 67
    const-string v10, "BOTTOM "

    .line 68
    .line 69
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    :cond_3
    :goto_0
    and-int/lit8 v10, v8, 0x7

    .line 73
    .line 74
    const/4 v11, 0x7

    .line 75
    if-ne v10, v11, :cond_4

    .line 76
    .line 77
    const-string v10, "FILL_HORIZONTAL "

    .line 78
    .line 79
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_4
    const v10, 0x800003

    .line 84
    .line 85
    .line 86
    and-int v11, v8, v10

    .line 87
    .line 88
    if-ne v11, v10, :cond_5

    .line 89
    .line 90
    const-string v10, "START "

    .line 91
    .line 92
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_5
    and-int/lit8 v10, v8, 0x3

    .line 97
    .line 98
    const/4 v11, 0x3

    .line 99
    if-ne v10, v11, :cond_6

    .line 100
    .line 101
    const-string v10, "LEFT "

    .line 102
    .line 103
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    :cond_6
    :goto_1
    const v10, 0x800005

    .line 107
    .line 108
    .line 109
    and-int v11, v8, v10

    .line 110
    .line 111
    if-ne v11, v10, :cond_7

    .line 112
    .line 113
    const-string v10, "END "

    .line 114
    .line 115
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_7
    and-int/lit8 v10, v8, 0x5

    .line 120
    .line 121
    const/4 v11, 0x5

    .line 122
    if-ne v10, v11, :cond_8

    .line 123
    .line 124
    const-string v10, "RIGHT "

    .line 125
    .line 126
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    :cond_8
    :goto_2
    and-int/lit8 v10, v8, 0x11

    .line 130
    .line 131
    const/16 v11, 0x11

    .line 132
    .line 133
    if-ne v10, v11, :cond_9

    .line 134
    .line 135
    const-string v10, "CENTER "

    .line 136
    .line 137
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    goto :goto_3

    .line 141
    :cond_9
    and-int/lit8 v10, v8, 0x10

    .line 142
    .line 143
    const/16 v11, 0x10

    .line 144
    .line 145
    if-ne v10, v11, :cond_a

    .line 146
    .line 147
    const-string v10, "CENTER_VERTICAL "

    .line 148
    .line 149
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    :cond_a
    and-int/lit8 v10, v8, 0x1

    .line 153
    .line 154
    const/4 v11, 0x1

    .line 155
    if-ne v10, v11, :cond_b

    .line 156
    .line 157
    const-string v10, "CENTER_HORIZONTAL "

    .line 158
    .line 159
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    :cond_b
    :goto_3
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->length()I

    .line 163
    .line 164
    .line 165
    move-result v10

    .line 166
    const/16 v11, 0x20

    .line 167
    .line 168
    if-nez v10, :cond_c

    .line 169
    .line 170
    const-string v10, "NO GRAVITY"

    .line 171
    .line 172
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v9, v11}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    :cond_c
    const/high16 v10, 0x10000000

    .line 179
    .line 180
    and-int v12, v8, v10

    .line 181
    .line 182
    if-ne v12, v10, :cond_d

    .line 183
    .line 184
    const-string v10, "DISPLAY_CLIP_VERTICAL"

    .line 185
    .line 186
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v9, v11}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    :cond_d
    const/high16 v10, 0x1000000

    .line 193
    .line 194
    and-int v12, v8, v10

    .line 195
    .line 196
    if-ne v12, v10, :cond_e

    .line 197
    .line 198
    const-string v10, "DISPLAY_CLIP_HORIZONTAL"

    .line 199
    .line 200
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v9, v11}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    :cond_e
    const-string v10, "["

    .line 207
    .line 208
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    const-string v10, " 0x"

    .line 215
    .line 216
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    invoke-static {v8}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v8

    .line 223
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    const-string v8, "]"

    .line 227
    .line 228
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v8

    .line 235
    iget v9, p0, Lׅ/o30;->P:I

    .line 236
    .line 237
    iget v10, p0, Lׅ/o30;->р:I

    .line 238
    .line 239
    iget v11, p0, Lׅ/o30;->p:I

    .line 240
    .line 241
    iget v12, p0, Lׅ/o30;->О:I

    .line 242
    .line 243
    new-instance v13, Ljava/lang/StringBuilder;

    .line 244
    .line 245
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    const-string v0, " lineBackground="

    .line 252
    .line 253
    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    const-string v0, " textColor="

    .line 260
    .line 261
    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    invoke-virtual {v13, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 265
    .line 266
    .line 267
    const-string v0, " drawableTint="

    .line 268
    .line 269
    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    invoke-virtual {v13, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    const-string v0, " maxLines="

    .line 276
    .line 277
    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    invoke-virtual {v13, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 281
    .line 282
    .line 283
    const-string v0, " background="

    .line 284
    .line 285
    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    const-string v0, " drawable="

    .line 292
    .line 293
    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    invoke-virtual {v13, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 297
    .line 298
    .line 299
    const-string v0, " ellipsize="

    .line 300
    .line 301
    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 302
    .line 303
    .line 304
    invoke-virtual {v13, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    const-string v0, " textGravity="

    .line 308
    .line 309
    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 310
    .line 311
    .line 312
    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 313
    .line 314
    .line 315
    const-string v0, " drawablePaddingStart="

    .line 316
    .line 317
    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 318
    .line 319
    .line 320
    invoke-virtual {v13, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    const-string v0, " drawablePadding="

    .line 324
    .line 325
    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    .line 328
    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 329
    .line 330
    .line 331
    const-string v0, " drawablePos="

    .line 332
    .line 333
    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 337
    .line 338
    .line 339
    const-string v0, " drawableOnly="

    .line 340
    .line 341
    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 342
    .line 343
    .line 344
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 345
    .line 346
    .line 347
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    return-object v0
.end method

.method public final В(Landroid/content/Context;I)V
    .locals 1

    .line 1
    invoke-static {p1, p2}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    invoke-virtual {p1, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance v0, Lׅ/n30;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p2, 0x0

    .line 15
    :goto_0
    invoke-direct {v0, p1, p2}, Lׅ/n30;-><init>(Landroid/graphics/drawable/Drawable;I)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lׅ/o30;->X:Lׅ/n30;

    .line 19
    .line 20
    return-void
.end method
