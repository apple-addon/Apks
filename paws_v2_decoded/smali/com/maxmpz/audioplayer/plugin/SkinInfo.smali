.class public Lcom/maxmpz/audioplayer/plugin/SkinInfo;
.super Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;
.source "_"


# instance fields
.field public C:Ljava/lang/String;

.field public O:I

.field public final P:I

.field public a:Landroid/graphics/drawable/Drawable;

.field public b:Landroid/content/pm/ApplicationInfo;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:I

.field public f:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

.field public g:Z

.field public h:I

.field public i:Z

.field public j:Lׅ/tf0;

.field public o:Z

.field public p:Ljava/lang/String;

.field public О:Z

.field public Р:Z

.field public С:Ljava/lang/String;

.field public о:Ljava/lang/String;

.field public р:I

.field public с:Ljava/lang/String;


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->р:I

    .line 6
    .line 7
    const-string v0, "~"

    .line 8
    .line 9
    iput-object v0, p0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->d:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->h:I

    .line 13
    .line 14
    iput p1, p0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->P:I

    .line 15
    .line 16
    return-void
.end method

.method public static y(Landroid/content/res/XmlResourceParser;Landroid/content/res/Resources;Ljava/util/ArrayList;)Lcom/maxmpz/audioplayer/plugin/SkinMsg;
    .locals 9

    .line 1
    new-instance v0, Lcom/maxmpz/audioplayer/plugin/SkinMsg;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/maxmpz/audioplayer/plugin/SkinMsg;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Landroid/util/AttributeSet;->getAttributeCount()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v3, v1, :cond_10

    .line 13
    .line 14
    invoke-interface {p0, v3}, Landroid/util/AttributeSet;->getAttributeName(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    const/4 v6, 0x2

    .line 26
    const/4 v7, 0x1

    .line 27
    const/4 v8, -0x1

    .line 28
    sparse-switch v5, :sswitch_data_0

    .line 29
    .line 30
    .line 31
    goto/16 :goto_1

    .line 32
    .line 33
    :sswitch_0
    const-string v5, "smallLine4"

    .line 34
    .line 35
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-nez v4, :cond_0

    .line 40
    .line 41
    goto/16 :goto_1

    .line 42
    .line 43
    :cond_0
    const/16 v8, 0xb

    .line 44
    .line 45
    goto/16 :goto_1

    .line 46
    .line 47
    :sswitch_1
    const-string v5, "smallLine3"

    .line 48
    .line 49
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-nez v4, :cond_1

    .line 54
    .line 55
    goto/16 :goto_1

    .line 56
    .line 57
    :cond_1
    const/16 v8, 0xa

    .line 58
    .line 59
    goto/16 :goto_1

    .line 60
    .line 61
    :sswitch_2
    const-string v5, "smallLine2"

    .line 62
    .line 63
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    if-nez v4, :cond_2

    .line 68
    .line 69
    goto/16 :goto_1

    .line 70
    .line 71
    :cond_2
    const/16 v8, 0x9

    .line 72
    .line 73
    goto/16 :goto_1

    .line 74
    .line 75
    :sswitch_3
    const-string v5, "smallLine1"

    .line 76
    .line 77
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    if-nez v4, :cond_3

    .line 82
    .line 83
    goto/16 :goto_1

    .line 84
    .line 85
    :cond_3
    const/16 v8, 0x8

    .line 86
    .line 87
    goto/16 :goto_1

    .line 88
    .line 89
    :sswitch_4
    const-string v5, "line4"

    .line 90
    .line 91
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    if-nez v4, :cond_4

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_4
    const/4 v8, 0x7

    .line 99
    goto :goto_1

    .line 100
    :sswitch_5
    const-string v5, "line3"

    .line 101
    .line 102
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    if-nez v4, :cond_5

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_5
    const/4 v8, 0x6

    .line 110
    goto :goto_1

    .line 111
    :sswitch_6
    const-string v5, "line2"

    .line 112
    .line 113
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    if-nez v4, :cond_6

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_6
    const/4 v8, 0x5

    .line 121
    goto :goto_1

    .line 122
    :sswitch_7
    const-string v5, "line1"

    .line 123
    .line 124
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    if-nez v4, :cond_7

    .line 129
    .line 130
    goto :goto_1

    .line 131
    :cond_7
    const/4 v8, 0x4

    .line 132
    goto :goto_1

    .line 133
    :sswitch_8
    const-string v5, "align"

    .line 134
    .line 135
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    if-nez v4, :cond_8

    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_8
    const/4 v8, 0x3

    .line 143
    goto :goto_1

    .line 144
    :sswitch_9
    const-string v5, "icon"

    .line 145
    .line 146
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v4

    .line 150
    if-nez v4, :cond_9

    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_9
    const/4 v8, 0x2

    .line 154
    goto :goto_1

    .line 155
    :sswitch_a
    const-string v5, "iconTint"

    .line 156
    .line 157
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v4

    .line 161
    if-nez v4, :cond_a

    .line 162
    .line 163
    goto :goto_1

    .line 164
    :cond_a
    const/4 v8, 0x1

    .line 165
    goto :goto_1

    .line 166
    :sswitch_b
    const-string v5, "iconAlign"

    .line 167
    .line 168
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v4

    .line 172
    if-nez v4, :cond_b

    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_b
    const/4 v8, 0x0

    .line 176
    :goto_1
    const-string v4, "top"

    .line 177
    .line 178
    packed-switch v8, :pswitch_data_0

    .line 179
    .line 180
    .line 181
    goto/16 :goto_2

    .line 182
    .line 183
    :pswitch_0
    invoke-static {p1, p0, v3}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v4

    .line 187
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinMsg;->O:Ljava/lang/String;

    .line 188
    .line 189
    goto/16 :goto_2

    .line 190
    .line 191
    :pswitch_1
    invoke-static {p1, p0, v3}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinMsg;->О:Ljava/lang/String;

    .line 196
    .line 197
    goto/16 :goto_2

    .line 198
    .line 199
    :pswitch_2
    invoke-static {p1, p0, v3}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinMsg;->p:Ljava/lang/String;

    .line 204
    .line 205
    goto/16 :goto_2

    .line 206
    .line 207
    :pswitch_3
    invoke-static {p1, p0, v3}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v4

    .line 211
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinMsg;->р:Ljava/lang/String;

    .line 212
    .line 213
    goto/16 :goto_2

    .line 214
    .line 215
    :pswitch_4
    invoke-static {p1, p0, v3}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v4

    .line 219
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinMsg;->P:Ljava/lang/String;

    .line 220
    .line 221
    goto/16 :goto_2

    .line 222
    .line 223
    :pswitch_5
    invoke-static {p1, p0, v3}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v4

    .line 227
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinMsg;->Р:Ljava/lang/String;

    .line 228
    .line 229
    goto :goto_2

    .line 230
    :pswitch_6
    invoke-static {p1, p0, v3}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v4

    .line 234
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinMsg;->H:Ljava/lang/String;

    .line 235
    .line 236
    goto :goto_2

    .line 237
    :pswitch_7
    invoke-static {p1, p0, v3}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v4

    .line 241
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinMsg;->Н:Ljava/lang/String;

    .line 242
    .line 243
    goto :goto_2

    .line 244
    :pswitch_8
    invoke-interface {p0, v3}, Landroid/util/AttributeSet;->getAttributeValue(I)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v5

    .line 248
    if-eqz v5, :cond_f

    .line 249
    .line 250
    const-string v8, "bottom"

    .line 251
    .line 252
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    move-result v8

    .line 256
    if-nez v8, :cond_d

    .line 257
    .line 258
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result v4

    .line 262
    if-nez v4, :cond_c

    .line 263
    .line 264
    goto :goto_2

    .line 265
    :cond_c
    iput v7, v0, Lcom/maxmpz/audioplayer/plugin/SkinMsg;->К:I

    .line 266
    .line 267
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 268
    .line 269
    .line 270
    move-result v4

    .line 271
    if-lez v4, :cond_f

    .line 272
    .line 273
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 274
    .line 275
    .line 276
    move-result v4

    .line 277
    sub-int/2addr v4, v7

    .line 278
    invoke-interface {p2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v4

    .line 282
    check-cast v4, Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 283
    .line 284
    iput-boolean v7, v4, Lcom/maxmpz/audioplayer/plugin/SkinOption;->x:Z

    .line 285
    .line 286
    goto :goto_2

    .line 287
    :cond_d
    iput v6, v0, Lcom/maxmpz/audioplayer/plugin/SkinMsg;->К:I

    .line 288
    .line 289
    goto :goto_2

    .line 290
    :pswitch_9
    invoke-interface {p0, v3, v2}, Landroid/util/AttributeSet;->getAttributeResourceValue(II)I

    .line 291
    .line 292
    .line 293
    move-result v4

    .line 294
    if-eqz v4, :cond_f

    .line 295
    .line 296
    new-instance v5, Lׅ/yq0;

    .line 297
    .line 298
    invoke-direct {v5, v4, p1}, Lׅ/yq0;-><init>(ILandroid/content/res/Resources;)V

    .line 299
    .line 300
    .line 301
    iput-object v5, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->y:Lׅ/yq0;

    .line 302
    .line 303
    goto :goto_2

    .line 304
    :pswitch_a
    invoke-static {p0, v3, v0, p1}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->Р(Landroid/content/res/XmlResourceParser;ILcom/maxmpz/audioplayer/plugin/SkinOption;Landroid/content/res/Resources;)V

    .line 305
    .line 306
    .line 307
    goto :goto_2

    .line 308
    :pswitch_b
    invoke-interface {p0, v3}, Landroid/util/AttributeSet;->getAttributeValue(I)Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v5

    .line 312
    if-eqz v5, :cond_f

    .line 313
    .line 314
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    move-result v4

    .line 318
    if-nez v4, :cond_e

    .line 319
    .line 320
    iput v2, v0, Lcom/maxmpz/audioplayer/plugin/SkinMsg;->К:I

    .line 321
    .line 322
    goto :goto_2

    .line 323
    :cond_e
    iput v7, v0, Lcom/maxmpz/audioplayer/plugin/SkinMsg;->K:I

    .line 324
    .line 325
    :cond_f
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 326
    .line 327
    goto/16 :goto_0

    .line 328
    .line 329
    :cond_10
    return-object v0

    .line 330
    nop

    .line 331
    :sswitch_data_0
    .sparse-switch
        -0x548ab1f4 -> :sswitch_b
        -0x2bfbe0ec -> :sswitch_a
        0x313c79 -> :sswitch_9
        0x5899705 -> :sswitch_8
        0x6234ebd -> :sswitch_7
        0x6234ebe -> :sswitch_6
        0x6234ebf -> :sswitch_5
        0x6234ec0 -> :sswitch_4
        0x483fd5f6 -> :sswitch_3
        0x483fd5f7 -> :sswitch_2
        0x483fd5f8 -> :sswitch_1
        0x483fd5f9 -> :sswitch_0
    .end sparse-switch

    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static Р(Landroid/content/res/XmlResourceParser;ILcom/maxmpz/audioplayer/plugin/SkinOption;Landroid/content/res/Resources;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, p1, v0}, Landroid/util/AttributeSet;->getAttributeResourceValue(II)I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p3, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    iput p0, p2, Lcom/maxmpz/audioplayer/plugin/SkinOption;->у:I

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-interface {p0, p1}, Landroid/util/AttributeSet;->getAttributeValue(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const-string p1, "default"

    .line 20
    .line 21
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    iput p0, p2, Lcom/maxmpz/audioplayer/plugin/SkinOption;->у:I

    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    const-string p1, "none"

    .line 32
    .line 33
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    iput v0, p2, Lcom/maxmpz/audioplayer/plugin/SkinOption;->у:I

    .line 40
    .line 41
    return-void

    .line 42
    :cond_2
    invoke-virtual {p2}, Lcom/maxmpz/audioplayer/plugin/SkinOption;->А()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    invoke-static {p1, p0}, Lcom/maxmpz/utils/ParseUtils;->B(ILjava/lang/String;)I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    iput p0, p2, Lcom/maxmpz/audioplayer/plugin/SkinOption;->у:I

    .line 51
    .line 52
    return-void
.end method

.method public static Х(ILjava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "_"

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    new-instance p1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v1, "skin_"

    .line 8
    .line 9
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-static {p0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method


# virtual methods
.method public final H(Landroid/content/res/XmlResourceParser;Landroid/content/res/Resources;Landroid/content/pm/ApplicationInfo;ZLjava/util/ArrayDeque;Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v9, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move/from16 v5, p4

    .line 8
    .line 9
    const-string v10, "SkinInfo"

    .line 10
    .line 11
    :try_start_0
    invoke-interface {v9}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 12
    .line 13
    .line 14
    move-result v11

    .line 15
    move-object/from16 v0, p6

    .line 16
    .line 17
    iget-object v2, v0, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;->К:Ljava/util/ArrayList;

    .line 18
    .line 19
    move-object/from16 v8, p7

    .line 20
    .line 21
    move-object v7, v0

    .line 22
    move-object v12, v2

    .line 23
    :cond_0
    :goto_0
    invoke-interface {v9}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v2, 0x1

    .line 28
    if-eq v0, v2, :cond_24

    .line 29
    .line 30
    const/4 v13, 0x3

    .line 31
    if-ne v0, v13, :cond_1

    .line 32
    .line 33
    invoke-interface {v9}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 34
    .line 35
    .line 36
    move-result v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    if-le v2, v11, :cond_24

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :catch_0
    move-exception v0

    .line 41
    :goto_1
    move-object/from16 v4, p3

    .line 42
    .line 43
    goto/16 :goto_15

    .line 44
    .line 45
    :cond_1
    :goto_2
    const/4 v14, 0x4

    .line 46
    if-ne v0, v14, :cond_3

    .line 47
    .line 48
    :cond_2
    move-object/from16 v4, p3

    .line 49
    .line 50
    move-object v2, v9

    .line 51
    goto/16 :goto_6

    .line 52
    .line 53
    :cond_3
    const/4 v15, 0x0

    .line 54
    const-string v2, "page"

    .line 55
    .line 56
    const-string v4, "category"

    .line 57
    .line 58
    if-ne v0, v13, :cond_a

    .line 59
    .line 60
    if-eqz p5, :cond_2

    .line 61
    .line 62
    :try_start_1
    invoke-interface {v9}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    const v13, 0x34628f

    .line 71
    .line 72
    .line 73
    if-eq v6, v13, :cond_5

    .line 74
    .line 75
    const v2, 0x302bcfe

    .line 76
    .line 77
    .line 78
    if-eq v6, v2, :cond_4

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_4
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-eqz v2, :cond_0

    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_5
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    if-eqz v2, :cond_0

    .line 93
    .line 94
    :goto_3
    invoke-virtual/range {p5 .. p5}, Ljava/util/ArrayDeque;->pollLast()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    check-cast v2, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;

    .line 99
    .line 100
    invoke-virtual/range {p5 .. p5}, Ljava/util/ArrayDeque;->peekLast()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    check-cast v4, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;

    .line 105
    .line 106
    if-eqz v4, :cond_6

    .line 107
    .line 108
    iget-object v12, v4, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;->К:Ljava/util/ArrayList;

    .line 109
    .line 110
    move-object v7, v4

    .line 111
    :cond_6
    invoke-virtual/range {p5 .. p5}, Ljava/util/ArrayDeque;->descendingIterator()Ljava/util/Iterator;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    :cond_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 116
    .line 117
    .line 118
    move-result v6

    .line 119
    if-eqz v6, :cond_8

    .line 120
    .line 121
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    check-cast v6, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;

    .line 126
    .line 127
    instance-of v8, v6, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;

    .line 128
    .line 129
    if-eqz v8, :cond_7

    .line 130
    .line 131
    move-object v15, v6

    .line 132
    check-cast v15, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;

    .line 133
    .line 134
    :cond_8
    if-nez v15, :cond_9

    .line 135
    .line 136
    new-instance v4, Ljava/lang/StringBuilder;

    .line 137
    .line 138
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 139
    .line 140
    .line 141
    const-string v6, "BAD </"

    .line 142
    .line 143
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const-string v0, "> - no parent page lastCurrentCatOrPage="

    .line 150
    .line 151
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    const-string v0, " "

    .line 158
    .line 159
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-interface {v9}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    invoke-static {v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 174
    .line 175
    .line 176
    move-object v8, v1

    .line 177
    goto/16 :goto_0

    .line 178
    .line 179
    :cond_9
    move-object v8, v15

    .line 180
    goto/16 :goto_0

    .line 181
    .line 182
    :cond_a
    const/4 v6, 0x2

    .line 183
    if-ne v0, v6, :cond_2

    .line 184
    .line 185
    invoke-interface {v9}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 190
    .line 191
    .line 192
    move-result v6
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 193
    const-string v13, " for skin="

    .line 194
    .line 195
    const-string v14, " app="

    .line 196
    .line 197
    move/from16 v16, v6

    .line 198
    .line 199
    const-string v6, " at "

    .line 200
    .line 201
    sparse-switch v16, :sswitch_data_0

    .line 202
    .line 203
    .line 204
    :cond_b
    move-object/from16 v4, p3

    .line 205
    .line 206
    :goto_4
    move-object v15, v6

    .line 207
    move-object v2, v9

    .line 208
    move-object/from16 v9, p5

    .line 209
    .line 210
    goto/16 :goto_13

    .line 211
    .line 212
    :sswitch_0
    :try_start_2
    const-string v2, "seekbar"

    .line 213
    .line 214
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    move-result v2

    .line 218
    if-eqz v2, :cond_b

    .line 219
    .line 220
    invoke-virtual {v1, v9, v3, v5}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->К(Landroid/content/res/XmlResourceParser;Landroid/content/res/Resources;Z)Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    if-eqz v0, :cond_c

    .line 225
    .line 226
    invoke-interface {v12, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 227
    .line 228
    .line 229
    :cond_c
    move-object/from16 v4, p3

    .line 230
    .line 231
    :goto_5
    move-object v2, v9

    .line 232
    :goto_6
    move-object/from16 v9, p5

    .line 233
    .line 234
    goto/16 :goto_14

    .line 235
    .line 236
    :sswitch_1
    :try_start_3
    const-string v2, "include"

    .line 237
    .line 238
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v2

    .line 242
    if-eqz v2, :cond_10

    .line 243
    .line 244
    const-string v0, "file"

    .line 245
    .line 246
    const/4 v2, 0x0

    .line 247
    invoke-interface {v9, v15, v0, v2}, Landroid/util/AttributeSet;->getAttributeResourceValue(Ljava/lang/String;Ljava/lang/String;I)I

    .line 248
    .line 249
    .line 250
    move-result v0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 251
    if-eqz v0, :cond_f

    .line 252
    .line 253
    :try_start_4
    invoke-virtual {v3, v0}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 254
    .line 255
    .line 256
    move-result-object v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 257
    move-object/from16 v4, p3

    .line 258
    .line 259
    move-object/from16 v6, p5

    .line 260
    .line 261
    :try_start_5
    invoke-virtual/range {v1 .. v8}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->H(Landroid/content/res/XmlResourceParser;Landroid/content/res/Resources;Landroid/content/pm/ApplicationInfo;ZLjava/util/ArrayDeque;Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 262
    .line 263
    .line 264
    if-eqz v2, :cond_e

    .line 265
    .line 266
    :try_start_6
    invoke-interface {v2}, Landroid/content/res/XmlResourceParser;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 267
    .line 268
    .line 269
    goto :goto_9

    .line 270
    :catchall_0
    move-exception v0

    .line 271
    goto :goto_8

    .line 272
    :catchall_1
    move-exception v0

    .line 273
    move-object v1, v0

    .line 274
    if-eqz v2, :cond_d

    .line 275
    .line 276
    :try_start_7
    invoke-interface {v2}, Landroid/content/res/XmlResourceParser;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 277
    .line 278
    .line 279
    goto :goto_7

    .line 280
    :catchall_2
    move-exception v0

    .line 281
    :try_start_8
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 282
    .line 283
    .line 284
    :cond_d
    :goto_7
    throw v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 285
    :catchall_3
    move-exception v0

    .line 286
    move-object/from16 v4, p3

    .line 287
    .line 288
    :goto_8
    :try_start_9
    const-string v1, ""

    .line 289
    .line 290
    invoke-static {v10, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 291
    .line 292
    .line 293
    :cond_e
    :goto_9
    move-object/from16 v1, p0

    .line 294
    .line 295
    move-object/from16 v3, p2

    .line 296
    .line 297
    move/from16 v5, p4

    .line 298
    .line 299
    goto :goto_5

    .line 300
    :goto_a
    move-object/from16 v1, p0

    .line 301
    .line 302
    goto/16 :goto_15

    .line 303
    .line 304
    :cond_f
    move-object/from16 v4, p3

    .line 305
    .line 306
    new-instance v0, Ljava/lang/StringBuilder;

    .line 307
    .line 308
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 309
    .line 310
    .line 311
    const-string v1, "fillFromXml bad include at "

    .line 312
    .line 313
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-interface {v9}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v1

    .line 320
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    iget-object v1, v4, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 327
    .line 328
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 329
    .line 330
    .line 331
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    invoke-static {v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_1

    .line 336
    .line 337
    .line 338
    goto :goto_9

    .line 339
    :catch_1
    move-exception v0

    .line 340
    goto :goto_a

    .line 341
    :catch_2
    move-exception v0

    .line 342
    move-object/from16 v4, p3

    .line 343
    .line 344
    goto :goto_a

    .line 345
    :cond_10
    move-object/from16 v1, p0

    .line 346
    .line 347
    move-object/from16 v3, p2

    .line 348
    .line 349
    move-object/from16 v4, p3

    .line 350
    .line 351
    move/from16 v5, p4

    .line 352
    .line 353
    goto/16 :goto_4

    .line 354
    .line 355
    :sswitch_2
    move-object/from16 v4, p3

    .line 356
    .line 357
    :try_start_a
    const-string v1, "radio"

    .line 358
    .line 359
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 360
    .line 361
    .line 362
    move-result v1

    .line 363
    if-eqz v1, :cond_12

    .line 364
    .line 365
    const/4 v6, 0x0

    .line 366
    move-object/from16 v1, p0

    .line 367
    .line 368
    move-object/from16 v3, p2

    .line 369
    .line 370
    move/from16 v5, p4

    .line 371
    .line 372
    move-object v2, v9

    .line 373
    invoke-virtual/range {v1 .. v6}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->K(Landroid/content/res/XmlResourceParser;Landroid/content/res/Resources;Landroid/content/pm/ApplicationInfo;ZI)Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    if-eqz v0, :cond_11

    .line 378
    .line 379
    invoke-interface {v12, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 380
    .line 381
    .line 382
    :cond_11
    move-object/from16 v1, p0

    .line 383
    .line 384
    move-object/from16 v2, p1

    .line 385
    .line 386
    move-object/from16 v3, p2

    .line 387
    .line 388
    move-object/from16 v4, p3

    .line 389
    .line 390
    move/from16 v5, p4

    .line 391
    .line 392
    goto/16 :goto_6

    .line 393
    .line 394
    :catch_3
    move-exception v0

    .line 395
    move-object/from16 v1, p0

    .line 396
    .line 397
    goto/16 :goto_1

    .line 398
    .line 399
    :cond_12
    move-object/from16 v1, p0

    .line 400
    .line 401
    move-object/from16 v2, p1

    .line 402
    .line 403
    move-object/from16 v3, p2

    .line 404
    .line 405
    move-object/from16 v4, p3

    .line 406
    .line 407
    move/from16 v5, p4

    .line 408
    .line 409
    move-object/from16 v9, p5

    .line 410
    .line 411
    move-object v15, v6

    .line 412
    goto/16 :goto_13

    .line 413
    .line 414
    :sswitch_3
    move-object/from16 v9, p5

    .line 415
    .line 416
    const/4 v2, 0x0

    .line 417
    const-string v1, "popup"

    .line 418
    .line 419
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 420
    .line 421
    .line 422
    move-result v1
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_3

    .line 423
    if-eqz v1, :cond_19

    .line 424
    .line 425
    move-object v1, v6

    .line 426
    const/4 v6, 0x1

    .line 427
    move-object/from16 v2, p1

    .line 428
    .line 429
    move-object/from16 v3, p2

    .line 430
    .line 431
    move-object/from16 v4, p3

    .line 432
    .line 433
    move/from16 v5, p4

    .line 434
    .line 435
    move-object v0, v1

    .line 436
    const/16 v17, 0x0

    .line 437
    .line 438
    move-object/from16 v1, p0

    .line 439
    .line 440
    :try_start_b
    invoke-virtual/range {v1 .. v6}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->K(Landroid/content/res/XmlResourceParser;Landroid/content/res/Resources;Landroid/content/pm/ApplicationInfo;ZI)Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 441
    .line 442
    .line 443
    move-result-object v6

    .line 444
    move-object v5, v3

    .line 445
    move-object v3, v2

    .line 446
    if-eqz v6, :cond_18

    .line 447
    .line 448
    if-nez p4, :cond_13

    .line 449
    .line 450
    iget-object v2, v6, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 451
    .line 452
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 453
    .line 454
    .line 455
    move-result v2

    .line 456
    if-eqz v2, :cond_13

    .line 457
    .line 458
    new-instance v2, Ljava/lang/StringBuilder;

    .line 459
    .line 460
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 461
    .line 462
    .line 463
    const-string v4, "fillFromXml name required for popup="

    .line 464
    .line 465
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 466
    .line 467
    .line 468
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 469
    .line 470
    .line 471
    invoke-virtual {v2, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 472
    .line 473
    .line 474
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 475
    .line 476
    .line 477
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 478
    .line 479
    .line 480
    invoke-interface {v3}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v0

    .line 484
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 485
    .line 486
    .line 487
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 488
    .line 489
    .line 490
    move-result-object v0

    .line 491
    invoke-static {v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 492
    .line 493
    .line 494
    move-object/from16 v4, p3

    .line 495
    .line 496
    move-object v2, v3

    .line 497
    move-object v3, v5

    .line 498
    goto :goto_d

    .line 499
    :cond_13
    if-nez p4, :cond_17

    .line 500
    .line 501
    iget-boolean v0, v6, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->O:Z

    .line 502
    .line 503
    iget-object v2, v6, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->р:Ljava/util/ArrayList;

    .line 504
    .line 505
    if-nez v0, :cond_17

    .line 506
    .line 507
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 508
    .line 509
    .line 510
    move-result v0

    .line 511
    const/4 v4, 0x4

    .line 512
    if-ge v0, v4, :cond_17

    .line 513
    .line 514
    const/4 v4, 0x0

    .line 515
    :goto_b
    if-ge v4, v0, :cond_16

    .line 516
    .line 517
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 518
    .line 519
    .line 520
    move-result-object v13

    .line 521
    check-cast v13, Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 522
    .line 523
    iget-object v14, v13, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 524
    .line 525
    if-eqz v14, :cond_17

    .line 526
    .line 527
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 528
    .line 529
    .line 530
    move-result v14

    .line 531
    const/16 v15, 0x18

    .line 532
    .line 533
    if-le v14, v15, :cond_14

    .line 534
    .line 535
    goto :goto_c

    .line 536
    :cond_14
    iget-object v13, v13, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 537
    .line 538
    invoke-static {v13}, Lcom/maxmpz/utils/TUtils;->A(Ljava/lang/String;)Z

    .line 539
    .line 540
    .line 541
    move-result v13

    .line 542
    if-eqz v13, :cond_15

    .line 543
    .line 544
    goto :goto_c

    .line 545
    :cond_15
    add-int/lit8 v4, v4, 0x1

    .line 546
    .line 547
    const/4 v15, 0x0

    .line 548
    goto :goto_b

    .line 549
    :cond_16
    const/4 v0, 0x3

    .line 550
    iput v0, v6, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->p:I

    .line 551
    .line 552
    iget-object v0, v6, Lcom/maxmpz/audioplayer/plugin/SkinOption;->B:Ljava/lang/String;

    .line 553
    .line 554
    if-eqz v0, :cond_17

    .line 555
    .line 556
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->x(Ljava/lang/CharSequence;)Z

    .line 557
    .line 558
    .line 559
    move-result v0

    .line 560
    if-eqz v0, :cond_17

    .line 561
    .line 562
    const/4 v0, 0x0

    .line 563
    iput-object v0, v6, Lcom/maxmpz/audioplayer/plugin/SkinOption;->B:Ljava/lang/String;

    .line 564
    .line 565
    :cond_17
    :goto_c
    invoke-interface {v12, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 566
    .line 567
    .line 568
    :cond_18
    move-object/from16 v4, p3

    .line 569
    .line 570
    move-object v2, v3

    .line 571
    move-object v3, v5

    .line 572
    :goto_d
    move/from16 v5, p4

    .line 573
    .line 574
    goto/16 :goto_14

    .line 575
    .line 576
    :cond_19
    move-object v15, v6

    .line 577
    move-object/from16 v1, p0

    .line 578
    .line 579
    :cond_1a
    move-object/from16 v2, p1

    .line 580
    .line 581
    move-object/from16 v3, p2

    .line 582
    .line 583
    move-object/from16 v4, p3

    .line 584
    .line 585
    :goto_e
    move/from16 v5, p4

    .line 586
    .line 587
    goto/16 :goto_13

    .line 588
    .line 589
    :sswitch_4
    move-object v5, v3

    .line 590
    move-object v15, v6

    .line 591
    move-object v3, v9

    .line 592
    move-object/from16 v9, p5

    .line 593
    .line 594
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 595
    .line 596
    .line 597
    move-result v2

    .line 598
    if-eqz v2, :cond_1b

    .line 599
    .line 600
    move/from16 v4, p4

    .line 601
    .line 602
    goto :goto_f

    .line 603
    :cond_1b
    move-object/from16 v4, p3

    .line 604
    .line 605
    move-object v2, v3

    .line 606
    move-object v3, v5

    .line 607
    goto :goto_e

    .line 608
    :sswitch_5
    move v4, v5

    .line 609
    move-object v15, v6

    .line 610
    move-object v5, v3

    .line 611
    move-object v3, v9

    .line 612
    move-object/from16 v9, p5

    .line 613
    .line 614
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 615
    .line 616
    .line 617
    move-result v2

    .line 618
    if-eqz v2, :cond_1f

    .line 619
    .line 620
    if-nez v4, :cond_1c

    .line 621
    .line 622
    iget v0, v8, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;->H:I

    .line 623
    .line 624
    add-int/lit8 v2, v0, 0x1

    .line 625
    .line 626
    iput v2, v8, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;->H:I

    .line 627
    .line 628
    goto :goto_10

    .line 629
    :cond_1c
    :goto_f
    const/4 v0, -0x1

    .line 630
    :goto_10
    if-eqz v9, :cond_1e

    .line 631
    .line 632
    invoke-virtual {v1, v3, v5, v0, v4}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->у(Landroid/content/res/XmlResourceParser;Landroid/content/res/Resources;IZ)Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;

    .line 633
    .line 634
    .line 635
    move-result-object v2

    .line 636
    invoke-interface {v12, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 637
    .line 638
    .line 639
    iget-object v6, v2, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;->К:Ljava/util/ArrayList;

    .line 640
    .line 641
    invoke-virtual {v9, v2}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 642
    .line 643
    .line 644
    if-ltz v0, :cond_1d

    .line 645
    .line 646
    move-object v8, v2

    .line 647
    check-cast v8, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;

    .line 648
    .line 649
    :cond_1d
    move-object v7, v2

    .line 650
    move-object v2, v3

    .line 651
    move-object v3, v5

    .line 652
    move-object v12, v6

    .line 653
    :goto_11
    move v5, v4

    .line 654
    move-object/from16 v4, p3

    .line 655
    .line 656
    goto/16 :goto_14

    .line 657
    .line 658
    :cond_1e
    :goto_12
    move-object v2, v3

    .line 659
    move-object v3, v5

    .line 660
    goto :goto_11

    .line 661
    :cond_1f
    move-object v2, v3

    .line 662
    move-object v3, v5

    .line 663
    move v5, v4

    .line 664
    move-object/from16 v4, p3

    .line 665
    .line 666
    goto/16 :goto_13

    .line 667
    .line 668
    :sswitch_6
    move v4, v5

    .line 669
    move-object v15, v6

    .line 670
    move-object v5, v3

    .line 671
    move-object v3, v9

    .line 672
    move-object/from16 v9, p5

    .line 673
    .line 674
    const-string v2, "msg"

    .line 675
    .line 676
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 677
    .line 678
    .line 679
    move-result v2

    .line 680
    if-eqz v2, :cond_1f

    .line 681
    .line 682
    if-nez v4, :cond_1e

    .line 683
    .line 684
    invoke-static {v3, v5, v12}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->y(Landroid/content/res/XmlResourceParser;Landroid/content/res/Resources;Ljava/util/ArrayList;)Lcom/maxmpz/audioplayer/plugin/SkinMsg;

    .line 685
    .line 686
    .line 687
    move-result-object v0

    .line 688
    invoke-interface {v12, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 689
    .line 690
    .line 691
    goto :goto_12

    .line 692
    :sswitch_7
    move v4, v5

    .line 693
    move-object v15, v6

    .line 694
    move-object v5, v3

    .line 695
    move-object v3, v9

    .line 696
    move-object/from16 v9, p5

    .line 697
    .line 698
    const-string v2, "multiSwitch"

    .line 699
    .line 700
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 701
    .line 702
    .line 703
    move-result v2

    .line 704
    if-eqz v2, :cond_1a

    .line 705
    .line 706
    const/4 v6, 0x3

    .line 707
    move-object v2, v3

    .line 708
    move-object v3, v5

    .line 709
    move v5, v4

    .line 710
    move-object/from16 v4, p3

    .line 711
    .line 712
    invoke-virtual/range {v1 .. v6}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->K(Landroid/content/res/XmlResourceParser;Landroid/content/res/Resources;Landroid/content/pm/ApplicationInfo;ZI)Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 713
    .line 714
    .line 715
    move-result-object v0

    .line 716
    if-eqz v0, :cond_21

    .line 717
    .line 718
    if-nez p4, :cond_20

    .line 719
    .line 720
    iget-object v2, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 721
    .line 722
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 723
    .line 724
    .line 725
    move-result v2

    .line 726
    if-eqz v2, :cond_20

    .line 727
    .line 728
    new-instance v2, Ljava/lang/StringBuilder;

    .line 729
    .line 730
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 731
    .line 732
    .line 733
    const-string v3, "fillFromXml name required for multiSwitch="

    .line 734
    .line 735
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 736
    .line 737
    .line 738
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 739
    .line 740
    .line 741
    invoke-virtual {v2, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 742
    .line 743
    .line 744
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 745
    .line 746
    .line 747
    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 748
    .line 749
    .line 750
    invoke-interface/range {p1 .. p1}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 751
    .line 752
    .line 753
    move-result-object v0

    .line 754
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 755
    .line 756
    .line 757
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 758
    .line 759
    .line 760
    move-result-object v0

    .line 761
    invoke-static {v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 762
    .line 763
    .line 764
    move-object/from16 v2, p1

    .line 765
    .line 766
    move-object/from16 v3, p2

    .line 767
    .line 768
    move-object/from16 v4, p3

    .line 769
    .line 770
    goto/16 :goto_d

    .line 771
    .line 772
    :cond_20
    invoke-interface {v12, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 773
    .line 774
    .line 775
    :cond_21
    move-object/from16 v2, p1

    .line 776
    .line 777
    move-object/from16 v3, p2

    .line 778
    .line 779
    move-object/from16 v4, p3

    .line 780
    .line 781
    goto/16 :goto_d

    .line 782
    .line 783
    :sswitch_8
    move-object/from16 v9, p5

    .line 784
    .line 785
    move-object v15, v6

    .line 786
    const-string v2, "seekbarOptions"

    .line 787
    .line 788
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 789
    .line 790
    .line 791
    move-result v2
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_0

    .line 792
    if-eqz v2, :cond_1a

    .line 793
    .line 794
    const/4 v6, 0x2

    .line 795
    move-object/from16 v2, p1

    .line 796
    .line 797
    move-object/from16 v3, p2

    .line 798
    .line 799
    move-object/from16 v4, p3

    .line 800
    .line 801
    move/from16 v5, p4

    .line 802
    .line 803
    :try_start_c
    invoke-virtual/range {v1 .. v6}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->K(Landroid/content/res/XmlResourceParser;Landroid/content/res/Resources;Landroid/content/pm/ApplicationInfo;ZI)Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 804
    .line 805
    .line 806
    move-result-object v0

    .line 807
    if-eqz v0, :cond_23

    .line 808
    .line 809
    invoke-interface {v12, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 810
    .line 811
    .line 812
    goto :goto_14

    .line 813
    :catch_4
    move-exception v0

    .line 814
    goto :goto_15

    .line 815
    :sswitch_9
    move-object/from16 v4, p3

    .line 816
    .line 817
    move-object v15, v6

    .line 818
    move-object v2, v9

    .line 819
    move-object/from16 v9, p5

    .line 820
    .line 821
    const-string v6, "globalOption"

    .line 822
    .line 823
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 824
    .line 825
    .line 826
    move-result v6

    .line 827
    if-eqz v6, :cond_22

    .line 828
    .line 829
    invoke-virtual/range {p0 .. p1}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->x(Landroid/content/res/XmlResourceParser;)V

    .line 830
    .line 831
    .line 832
    goto :goto_14

    .line 833
    :sswitch_a
    move-object/from16 v4, p3

    .line 834
    .line 835
    move-object v15, v6

    .line 836
    move-object v2, v9

    .line 837
    const/4 v6, 0x0

    .line 838
    move-object/from16 v9, p5

    .line 839
    .line 840
    const-string v13, "option"

    .line 841
    .line 842
    invoke-virtual {v0, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 843
    .line 844
    .line 845
    move-result v13

    .line 846
    if-eqz v13, :cond_22

    .line 847
    .line 848
    invoke-virtual {v1, v2, v3, v6, v5}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->Н(Landroid/content/res/XmlResourceParser;Landroid/content/res/Resources;ZZ)Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 849
    .line 850
    .line 851
    move-result-object v0

    .line 852
    if-eqz v0, :cond_23

    .line 853
    .line 854
    invoke-interface {v12, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 855
    .line 856
    .line 857
    goto :goto_14

    .line 858
    :cond_22
    :goto_13
    new-instance v6, Ljava/lang/StringBuilder;

    .line 859
    .line 860
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 861
    .line 862
    .line 863
    const-string v13, "fillFromXml bad tag="

    .line 864
    .line 865
    invoke-virtual {v6, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 866
    .line 867
    .line 868
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 869
    .line 870
    .line 871
    invoke-virtual {v6, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 872
    .line 873
    .line 874
    invoke-interface {v2}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 875
    .line 876
    .line 877
    move-result-object v0

    .line 878
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 879
    .line 880
    .line 881
    invoke-virtual {v6, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 882
    .line 883
    .line 884
    iget-object v0, v4, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 885
    .line 886
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 887
    .line 888
    .line 889
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 890
    .line 891
    .line 892
    move-result-object v0

    .line 893
    invoke-static {v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_4

    .line 894
    .line 895
    .line 896
    :cond_23
    :goto_14
    move-object v9, v2

    .line 897
    goto/16 :goto_0

    .line 898
    .line 899
    :goto_15
    new-instance v2, Ljava/lang/StringBuilder;

    .line 900
    .line 901
    const-string v3, "fillFromXml app="

    .line 902
    .line 903
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 904
    .line 905
    .line 906
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 907
    .line 908
    .line 909
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 910
    .line 911
    .line 912
    move-result-object v2

    .line 913
    invoke-static {v10, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 914
    .line 915
    .line 916
    :cond_24
    return-void

    .line 917
    :sswitch_data_0
    .sparse-switch
        -0x3c35778b -> :sswitch_a
        -0x2e5e0e08 -> :sswitch_9
        -0x1def707d -> :sswitch_8
        -0xf591633 -> :sswitch_7
        0x1a781 -> :sswitch_6
        0x34628f -> :sswitch_5
        0x302bcfe -> :sswitch_4
        0x65e70ac -> :sswitch_3
        0x67413fb -> :sswitch_2
        0x73c954a8 -> :sswitch_1
        0x75877a9b -> :sswitch_0
    .end sparse-switch
.end method

.method public final K(Landroid/content/res/XmlResourceParser;Landroid/content/res/Resources;Landroid/content/pm/ApplicationInfo;ZI)Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move/from16 v4, p4

    .line 10
    .line 11
    move/from16 v5, p5

    .line 12
    .line 13
    const-string v6, " at "

    .line 14
    .line 15
    const-string v7, "SkinInfo"

    .line 16
    .line 17
    new-instance v8, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 18
    .line 19
    invoke-direct {v8, v5}, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v2}, Landroid/util/AttributeSet;->getAttributeCount()I

    .line 23
    .line 24
    .line 25
    move-result v9

    .line 26
    const/4 v10, 0x0

    .line 27
    const/4 v11, 0x0

    .line 28
    :goto_0
    const/4 v14, 0x1

    .line 29
    const/4 v15, 0x2

    .line 30
    if-ge v11, v9, :cond_d

    .line 31
    .line 32
    invoke-interface {v2, v11}, Landroid/util/AttributeSet;->getAttributeName(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v12

    .line 36
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v12}, Ljava/lang/String;->hashCode()I

    .line 40
    .line 41
    .line 42
    move-result v16

    .line 43
    const/16 v17, -0x1

    .line 44
    .line 45
    sparse-switch v16, :sswitch_data_0

    .line 46
    .line 47
    .line 48
    :goto_1
    const/4 v12, -0x1

    .line 49
    goto/16 :goto_2

    .line 50
    .line 51
    :sswitch_0
    const-string v13, "leftLabel"

    .line 52
    .line 53
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v12

    .line 57
    if-nez v12, :cond_0

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_0
    const/16 v12, 0xb

    .line 61
    .line 62
    goto/16 :goto_2

    .line 63
    .line 64
    :sswitch_1
    const-string v13, "centerLabel"

    .line 65
    .line 66
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v12

    .line 70
    if-nez v12, :cond_1

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    const/16 v12, 0xa

    .line 74
    .line 75
    goto/16 :goto_2

    .line 76
    .line 77
    :sswitch_2
    const-string v13, "name"

    .line 78
    .line 79
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v12

    .line 83
    if-nez v12, :cond_2

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_2
    const/16 v12, 0x9

    .line 87
    .line 88
    goto/16 :goto_2

    .line 89
    .line 90
    :sswitch_3
    const-string v13, "key"

    .line 91
    .line 92
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v12

    .line 96
    if-nez v12, :cond_3

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_3
    const/16 v12, 0x8

    .line 100
    .line 101
    goto/16 :goto_2

    .line 102
    .line 103
    :sswitch_4
    const-string v13, "dependency"

    .line 104
    .line 105
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v12

    .line 109
    if-nez v12, :cond_4

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_4
    const/4 v12, 0x7

    .line 113
    goto :goto_2

    .line 114
    :sswitch_5
    const-string v13, "defaultValue"

    .line 115
    .line 116
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v12

    .line 120
    if-nez v12, :cond_5

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_5
    const/4 v12, 0x6

    .line 124
    goto :goto_2

    .line 125
    :sswitch_6
    const-string v13, "minSdk"

    .line 126
    .line 127
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v12

    .line 131
    if-nez v12, :cond_6

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_6
    const/4 v12, 0x5

    .line 135
    goto :goto_2

    .line 136
    :sswitch_7
    const-string v13, "maxSdk"

    .line 137
    .line 138
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v12

    .line 142
    if-nez v12, :cond_7

    .line 143
    .line 144
    goto :goto_1

    .line 145
    :cond_7
    const/4 v12, 0x4

    .line 146
    goto :goto_2

    .line 147
    :sswitch_8
    const-string v13, "allowMulti"

    .line 148
    .line 149
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v12

    .line 153
    if-nez v12, :cond_8

    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_8
    const/4 v12, 0x3

    .line 157
    goto :goto_2

    .line 158
    :sswitch_9
    const-string v13, "rightLabel"

    .line 159
    .line 160
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v12

    .line 164
    if-nez v12, :cond_9

    .line 165
    .line 166
    goto :goto_1

    .line 167
    :cond_9
    const/4 v12, 0x2

    .line 168
    goto :goto_2

    .line 169
    :sswitch_a
    const-string v13, "summary2"

    .line 170
    .line 171
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v12

    .line 175
    if-nez v12, :cond_a

    .line 176
    .line 177
    goto/16 :goto_1

    .line 178
    .line 179
    :cond_a
    const/4 v12, 0x1

    .line 180
    goto :goto_2

    .line 181
    :sswitch_b
    const-string v13, "summary"

    .line 182
    .line 183
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v12

    .line 187
    if-nez v12, :cond_b

    .line 188
    .line 189
    goto/16 :goto_1

    .line 190
    .line 191
    :cond_b
    const/4 v12, 0x0

    .line 192
    :goto_2
    packed-switch v12, :pswitch_data_0

    .line 193
    .line 194
    .line 195
    goto/16 :goto_3

    .line 196
    .line 197
    :pswitch_0
    if-nez v4, :cond_c

    .line 198
    .line 199
    if-ne v5, v15, :cond_c

    .line 200
    .line 201
    invoke-static {v0, v2, v11}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v12

    .line 205
    iput-object v12, v8, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->К:Ljava/lang/String;

    .line 206
    .line 207
    goto/16 :goto_3

    .line 208
    .line 209
    :pswitch_1
    if-nez v4, :cond_c

    .line 210
    .line 211
    if-ne v5, v15, :cond_c

    .line 212
    .line 213
    invoke-static {v0, v2, v11}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v12

    .line 217
    iput-object v12, v8, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->K:Ljava/lang/String;

    .line 218
    .line 219
    goto :goto_3

    .line 220
    :pswitch_2
    if-nez v4, :cond_c

    .line 221
    .line 222
    invoke-static {v0, v2, v11}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v12

    .line 226
    iput-object v12, v8, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 227
    .line 228
    goto :goto_3

    .line 229
    :pswitch_3
    invoke-interface {v2, v11}, Landroid/util/AttributeSet;->getAttributeValue(I)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v12

    .line 233
    iput-object v12, v8, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 234
    .line 235
    goto :goto_3

    .line 236
    :pswitch_4
    invoke-interface {v2, v11}, Landroid/util/AttributeSet;->getAttributeValue(I)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v12

    .line 240
    iput-object v12, v8, Lcom/maxmpz/audioplayer/plugin/SkinOption;->А:Ljava/lang/String;

    .line 241
    .line 242
    goto :goto_3

    .line 243
    :pswitch_5
    invoke-interface {v2, v11, v10}, Landroid/util/AttributeSet;->getAttributeResourceValue(II)I

    .line 244
    .line 245
    .line 246
    move-result v12

    .line 247
    iput v12, v8, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->О:I

    .line 248
    .line 249
    goto :goto_3

    .line 250
    :pswitch_6
    if-nez v4, :cond_c

    .line 251
    .line 252
    invoke-interface {v2, v11, v10}, Landroid/util/AttributeSet;->getAttributeIntValue(II)I

    .line 253
    .line 254
    .line 255
    move-result v12

    .line 256
    iput v12, v8, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->Р:I

    .line 257
    .line 258
    goto :goto_3

    .line 259
    :pswitch_7
    if-nez v4, :cond_c

    .line 260
    .line 261
    invoke-interface {v2, v11, v10}, Landroid/util/AttributeSet;->getAttributeIntValue(II)I

    .line 262
    .line 263
    .line 264
    move-result v12

    .line 265
    iput v12, v8, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->P:I

    .line 266
    .line 267
    goto :goto_3

    .line 268
    :pswitch_8
    if-nez v4, :cond_c

    .line 269
    .line 270
    if-ne v5, v14, :cond_c

    .line 271
    .line 272
    invoke-interface {v2, v11, v10}, Landroid/util/AttributeSet;->getAttributeBooleanValue(IZ)Z

    .line 273
    .line 274
    .line 275
    move-result v12

    .line 276
    xor-int/2addr v12, v14

    .line 277
    iput-boolean v12, v8, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->O:Z

    .line 278
    .line 279
    goto :goto_3

    .line 280
    :pswitch_9
    if-nez v4, :cond_c

    .line 281
    .line 282
    if-ne v5, v15, :cond_c

    .line 283
    .line 284
    invoke-static {v0, v2, v11}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v12

    .line 288
    iput-object v12, v8, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->Н:Ljava/lang/String;

    .line 289
    .line 290
    goto :goto_3

    .line 291
    :pswitch_a
    if-nez v4, :cond_c

    .line 292
    .line 293
    if-ne v5, v15, :cond_c

    .line 294
    .line 295
    invoke-static {v0, v2, v11}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v12

    .line 299
    iput-object v12, v8, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->H:Ljava/lang/String;

    .line 300
    .line 301
    goto :goto_3

    .line 302
    :pswitch_b
    if-nez v4, :cond_c

    .line 303
    .line 304
    invoke-static {v0, v2, v11}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v12

    .line 308
    iput-object v12, v8, Lcom/maxmpz/audioplayer/plugin/SkinOption;->B:Ljava/lang/String;

    .line 309
    .line 310
    :cond_c
    :goto_3
    add-int/lit8 v11, v11, 0x1

    .line 311
    .line 312
    goto/16 :goto_0

    .line 313
    .line 314
    :cond_d
    iget-object v5, v8, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->р:Ljava/util/ArrayList;

    .line 315
    .line 316
    invoke-interface {v2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 317
    .line 318
    .line 319
    move-result v9

    .line 320
    :cond_e
    :goto_4
    :try_start_0
    invoke-interface {v2}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 321
    .line 322
    .line 323
    move-result v10

    .line 324
    if-eq v10, v14, :cond_12

    .line 325
    .line 326
    const/4 v11, 0x3

    .line 327
    if-ne v10, v11, :cond_f

    .line 328
    .line 329
    invoke-interface {v2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 330
    .line 331
    .line 332
    move-result v12

    .line 333
    if-le v12, v9, :cond_12

    .line 334
    .line 335
    goto :goto_5

    .line 336
    :catch_0
    move-exception v0

    .line 337
    goto :goto_6

    .line 338
    :cond_f
    :goto_5
    if-eq v10, v11, :cond_e

    .line 339
    .line 340
    const/4 v12, 0x4

    .line 341
    if-ne v10, v12, :cond_10

    .line 342
    .line 343
    goto :goto_4

    .line 344
    :cond_10
    if-ne v10, v15, :cond_e

    .line 345
    .line 346
    invoke-interface {v2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v10

    .line 350
    const-string v13, "option"

    .line 351
    .line 352
    invoke-virtual {v13, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    move-result v13

    .line 356
    if-eqz v13, :cond_11

    .line 357
    .line 358
    invoke-virtual {v1, v2, v0, v14, v4}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->Н(Landroid/content/res/XmlResourceParser;Landroid/content/res/Resources;ZZ)Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 359
    .line 360
    .line 361
    move-result-object v10

    .line 362
    if-eqz v10, :cond_e

    .line 363
    .line 364
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    iget-object v13, v8, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 368
    .line 369
    iput-object v13, v10, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 370
    .line 371
    goto :goto_4

    .line 372
    :cond_11
    new-instance v13, Ljava/lang/StringBuilder;

    .line 373
    .line 374
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 375
    .line 376
    .line 377
    const-string v11, "parseSelect bad tag="

    .line 378
    .line 379
    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 380
    .line 381
    .line 382
    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 383
    .line 384
    .line 385
    const-string v10, " app="

    .line 386
    .line 387
    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 388
    .line 389
    .line 390
    invoke-virtual {v13, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 391
    .line 392
    .line 393
    invoke-virtual {v13, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 394
    .line 395
    .line 396
    invoke-interface {v2}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v10

    .line 400
    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 401
    .line 402
    .line 403
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v10

    .line 407
    invoke-static {v7, v10}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 408
    .line 409
    .line 410
    goto :goto_4

    .line 411
    :goto_6
    new-instance v4, Ljava/lang/StringBuilder;

    .line 412
    .line 413
    const-string v9, "parseSelect app="

    .line 414
    .line 415
    invoke-direct {v4, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 416
    .line 417
    .line 418
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 419
    .line 420
    .line 421
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v3

    .line 425
    invoke-static {v7, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 426
    .line 427
    .line 428
    :cond_12
    iget-object v0, v8, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 429
    .line 430
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 431
    .line 432
    .line 433
    move-result v0

    .line 434
    const-string v3, " for skin="

    .line 435
    .line 436
    const/4 v4, 0x0

    .line 437
    if-eqz v0, :cond_13

    .line 438
    .line 439
    new-instance v0, Ljava/lang/StringBuilder;

    .line 440
    .line 441
    const-string v5, "parseSelect key required for select="

    .line 442
    .line 443
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 444
    .line 445
    .line 446
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 447
    .line 448
    .line 449
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 450
    .line 451
    .line 452
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 453
    .line 454
    .line 455
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 456
    .line 457
    .line 458
    invoke-interface {v2}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v2

    .line 462
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 463
    .line 464
    .line 465
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 466
    .line 467
    .line 468
    move-result-object v0

    .line 469
    invoke-static {v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 470
    .line 471
    .line 472
    return-object v4

    .line 473
    :cond_13
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 474
    .line 475
    .line 476
    move-result v0

    .line 477
    if-nez v0, :cond_14

    .line 478
    .line 479
    new-instance v0, Ljava/lang/StringBuilder;

    .line 480
    .line 481
    const-string v5, "parseSelect child options required for select="

    .line 482
    .line 483
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 484
    .line 485
    .line 486
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 487
    .line 488
    .line 489
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 490
    .line 491
    .line 492
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 493
    .line 494
    .line 495
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 496
    .line 497
    .line 498
    invoke-interface {v2}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 499
    .line 500
    .line 501
    move-result-object v2

    .line 502
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 503
    .line 504
    .line 505
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 506
    .line 507
    .line 508
    move-result-object v0

    .line 509
    invoke-static {v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 510
    .line 511
    .line 512
    return-object v4

    .line 513
    :cond_14
    iget v0, v8, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->Р:I

    .line 514
    .line 515
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 516
    .line 517
    if-gt v0, v2, :cond_16

    .line 518
    .line 519
    iget v0, v8, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->P:I

    .line 520
    .line 521
    if-ge v0, v2, :cond_15

    .line 522
    .line 523
    goto :goto_7

    .line 524
    :cond_15
    return-object v8

    .line 525
    :cond_16
    :goto_7
    return-object v4

    .line 526
    nop

    .line 527
    :sswitch_data_0
    .sparse-switch
        -0x6eb9585a -> :sswitch_b
        -0x6871b2b4 -> :sswitch_a
        -0x53ca41c8 -> :sswitch_9
        -0x50f61890 -> :sswitch_8
        -0x40710bca -> :sswitch_7
        -0x4004db78 -> :sswitch_6
        -0x27497450 -> :sswitch_5
        -0x1912cb5 -> :sswitch_4
        0x19e5f -> :sswitch_3
        0x337a8b -> :sswitch_2
        0x62952f9f -> :sswitch_1
        0x66bfdb2d -> :sswitch_0
    .end sparse-switch

    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final X()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->Р:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->р:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "SkinInfo name="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " disabled=false isBuiltin="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->Р:Z

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, " resId=0x"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget v1, p0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 29
    .line 30
    const-string v2, " container="

    .line 31
    .line 32
    invoke-static {v1, v2, v0}, Lׅ/cz0;->р(ILjava/lang/String;Ljava/lang/StringBuilder;)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->о:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v1, " description="

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->c:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v1, " author="

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    iget-object v1, p0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->с:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v1, " icon="

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    iget-object v1, p0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->a:Landroid/graphics/drawable/Drawable;

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v1, " isLight="

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->g:Z

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v1, " otherSkinInfo="

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    iget-object v1, p0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->f:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 86
    .line 87
    if-eqz v1, :cond_0

    .line 88
    .line 89
    iget-object v1, v1, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_0
    const-string v1, ""

    .line 93
    .line 94
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const-string v1, "\n"

    .line 98
    .line 99
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-super {p0}, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    return-object v0
.end method

.method public final x(Landroid/content/res/XmlResourceParser;)V
    .locals 7

    .line 1
    invoke-interface {p1}, Landroid/util/AttributeSet;->getAttributeCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    :goto_0
    if-ge v2, v0, :cond_2

    .line 10
    .line 11
    invoke-interface {p1, v2}, Landroid/util/AttributeSet;->getAttributeName(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    const-string v6, "option"

    .line 19
    .line 20
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v6

    .line 24
    if-nez v6, :cond_1

    .line 25
    .line 26
    const-string v6, "overlapAttr"

    .line 27
    .line 28
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-nez v5, :cond_0

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_0
    invoke-interface {p1, v2, v1}, Landroid/util/AttributeSet;->getAttributeResourceValue(II)I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-interface {p1, v2, v1}, Landroid/util/AttributeSet;->getAttributeResourceValue(II)I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    if-eqz v3, :cond_5

    .line 48
    .line 49
    if-nez v4, :cond_3

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_3
    iget-object p1, p0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->j:Lׅ/tf0;

    .line 53
    .line 54
    if-nez p1, :cond_4

    .line 55
    .line 56
    new-instance p1, Lׅ/tf0;

    .line 57
    .line 58
    invoke-direct {p1}, Lׅ/tf0;-><init>()V

    .line 59
    .line 60
    .line 61
    iput-object p1, p0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->j:Lׅ/tf0;

    .line 62
    .line 63
    :cond_4
    invoke-virtual {p1, v3, v4}, Lׅ/tf0;->A(II)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_5
    :goto_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    const-string v1, "parseGlobalOption bad globalOption at "

    .line 70
    .line 71
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-interface {p1}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-string v0, "SkinInfo"

    .line 86
    .line 87
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public final К(Landroid/content/res/XmlResourceParser;Landroid/content/res/Resources;Z)Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;
    .locals 7

    .line 1
    new-instance v0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Landroid/util/AttributeSet;->getAttributeCount()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v3, v1, :cond_12

    .line 13
    .line 14
    invoke-interface {p1, v3}, Landroid/util/AttributeSet;->getAttributeName(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    const/4 v6, -0x1

    .line 26
    sparse-switch v5, :sswitch_data_0

    .line 27
    .line 28
    .line 29
    goto/16 :goto_1

    .line 30
    .line 31
    :sswitch_0
    const-string v5, "leftLabel"

    .line 32
    .line 33
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-nez v4, :cond_0

    .line 38
    .line 39
    goto/16 :goto_1

    .line 40
    .line 41
    :cond_0
    const/16 v6, 0x10

    .line 42
    .line 43
    goto/16 :goto_1

    .line 44
    .line 45
    :sswitch_1
    const-string v5, "centerLabel"

    .line 46
    .line 47
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-nez v4, :cond_1

    .line 52
    .line 53
    goto/16 :goto_1

    .line 54
    .line 55
    :cond_1
    const/16 v6, 0xf

    .line 56
    .line 57
    goto/16 :goto_1

    .line 58
    .line 59
    :sswitch_2
    const-string v5, "ticks"

    .line 60
    .line 61
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    if-nez v4, :cond_2

    .line 66
    .line 67
    goto/16 :goto_1

    .line 68
    .line 69
    :cond_2
    const/16 v6, 0xe

    .line 70
    .line 71
    goto/16 :goto_1

    .line 72
    .line 73
    :sswitch_3
    const-string v5, "scale"

    .line 74
    .line 75
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    if-nez v4, :cond_3

    .line 80
    .line 81
    goto/16 :goto_1

    .line 82
    .line 83
    :cond_3
    const/16 v6, 0xd

    .line 84
    .line 85
    goto/16 :goto_1

    .line 86
    .line 87
    :sswitch_4
    const-string v5, "step"

    .line 88
    .line 89
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    if-nez v4, :cond_4

    .line 94
    .line 95
    goto/16 :goto_1

    .line 96
    .line 97
    :cond_4
    const/16 v6, 0xc

    .line 98
    .line 99
    goto/16 :goto_1

    .line 100
    .line 101
    :sswitch_5
    const-string v5, "name"

    .line 102
    .line 103
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    if-nez v4, :cond_5

    .line 108
    .line 109
    goto/16 :goto_1

    .line 110
    .line 111
    :cond_5
    const/16 v6, 0xb

    .line 112
    .line 113
    goto/16 :goto_1

    .line 114
    .line 115
    :sswitch_6
    const-string v5, "min"

    .line 116
    .line 117
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    if-nez v4, :cond_6

    .line 122
    .line 123
    goto/16 :goto_1

    .line 124
    .line 125
    :cond_6
    const/16 v6, 0xa

    .line 126
    .line 127
    goto/16 :goto_1

    .line 128
    .line 129
    :sswitch_7
    const-string v5, "max"

    .line 130
    .line 131
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v4

    .line 135
    if-nez v4, :cond_7

    .line 136
    .line 137
    goto/16 :goto_1

    .line 138
    .line 139
    :cond_7
    const/16 v6, 0x9

    .line 140
    .line 141
    goto/16 :goto_1

    .line 142
    .line 143
    :sswitch_8
    const-string v5, "key"

    .line 144
    .line 145
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v4

    .line 149
    if-nez v4, :cond_8

    .line 150
    .line 151
    goto/16 :goto_1

    .line 152
    .line 153
    :cond_8
    const/16 v6, 0x8

    .line 154
    .line 155
    goto/16 :goto_1

    .line 156
    .line 157
    :sswitch_9
    const-string v5, "id"

    .line 158
    .line 159
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v4

    .line 163
    if-nez v4, :cond_9

    .line 164
    .line 165
    goto :goto_1

    .line 166
    :cond_9
    const/4 v6, 0x7

    .line 167
    goto :goto_1

    .line 168
    :sswitch_a
    const-string v5, "dependency"

    .line 169
    .line 170
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v4

    .line 174
    if-nez v4, :cond_a

    .line 175
    .line 176
    goto :goto_1

    .line 177
    :cond_a
    const/4 v6, 0x6

    .line 178
    goto :goto_1

    .line 179
    :sswitch_b
    const-string v5, "defaultValue"

    .line 180
    .line 181
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v4

    .line 185
    if-nez v4, :cond_b

    .line 186
    .line 187
    goto :goto_1

    .line 188
    :cond_b
    const/4 v6, 0x5

    .line 189
    goto :goto_1

    .line 190
    :sswitch_c
    const-string v5, "snapTo"

    .line 191
    .line 192
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v4

    .line 196
    if-nez v4, :cond_c

    .line 197
    .line 198
    goto :goto_1

    .line 199
    :cond_c
    const/4 v6, 0x4

    .line 200
    goto :goto_1

    .line 201
    :sswitch_d
    const-string v5, "floatScale"

    .line 202
    .line 203
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v4

    .line 207
    if-nez v4, :cond_d

    .line 208
    .line 209
    goto :goto_1

    .line 210
    :cond_d
    const/4 v6, 0x3

    .line 211
    goto :goto_1

    .line 212
    :sswitch_e
    const-string v5, "rightLabel"

    .line 213
    .line 214
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    move-result v4

    .line 218
    if-nez v4, :cond_e

    .line 219
    .line 220
    goto :goto_1

    .line 221
    :cond_e
    const/4 v6, 0x2

    .line 222
    goto :goto_1

    .line 223
    :sswitch_f
    const-string v5, "summary2"

    .line 224
    .line 225
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v4

    .line 229
    if-nez v4, :cond_f

    .line 230
    .line 231
    goto :goto_1

    .line 232
    :cond_f
    const/4 v6, 0x1

    .line 233
    goto :goto_1

    .line 234
    :sswitch_10
    const-string v5, "summary"

    .line 235
    .line 236
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v4

    .line 240
    if-nez v4, :cond_10

    .line 241
    .line 242
    goto :goto_1

    .line 243
    :cond_10
    const/4 v6, 0x0

    .line 244
    :goto_1
    const/4 v4, 0x0

    .line 245
    packed-switch v6, :pswitch_data_0

    .line 246
    .line 247
    .line 248
    goto/16 :goto_2

    .line 249
    .line 250
    :pswitch_0
    if-nez p3, :cond_11

    .line 251
    .line 252
    invoke-static {p2, p1, v3}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v4

    .line 256
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->О:Ljava/lang/String;

    .line 257
    .line 258
    goto/16 :goto_2

    .line 259
    .line 260
    :pswitch_1
    if-nez p3, :cond_11

    .line 261
    .line 262
    invoke-static {p2, p1, v3}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v4

    .line 266
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->O:Ljava/lang/String;

    .line 267
    .line 268
    goto/16 :goto_2

    .line 269
    .line 270
    :pswitch_2
    if-nez p3, :cond_11

    .line 271
    .line 272
    invoke-interface {p1, v3, v2}, Landroid/util/AttributeSet;->getAttributeBooleanValue(IZ)Z

    .line 273
    .line 274
    .line 275
    move-result v4

    .line 276
    iput-boolean v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->o:Z

    .line 277
    .line 278
    goto/16 :goto_2

    .line 279
    .line 280
    :pswitch_3
    if-nez p3, :cond_11

    .line 281
    .line 282
    :try_start_0
    invoke-interface {p1, v3, v4}, Landroid/util/AttributeSet;->getAttributeFloatValue(IF)F

    .line 283
    .line 284
    .line 285
    move-result v4

    .line 286
    iput v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->р:F
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 287
    .line 288
    goto/16 :goto_2

    .line 289
    .line 290
    :catch_0
    invoke-interface {p1, v3, v2}, Landroid/util/AttributeSet;->getAttributeIntValue(II)I

    .line 291
    .line 292
    .line 293
    move-result v4

    .line 294
    int-to-float v4, v4

    .line 295
    iput v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->р:F

    .line 296
    .line 297
    goto/16 :goto_2

    .line 298
    .line 299
    :pswitch_4
    if-nez p3, :cond_11

    .line 300
    .line 301
    invoke-interface {p1, v3, v2}, Landroid/util/AttributeSet;->getAttributeIntValue(II)I

    .line 302
    .line 303
    .line 304
    move-result v4

    .line 305
    iput v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->P:I

    .line 306
    .line 307
    goto/16 :goto_2

    .line 308
    .line 309
    :pswitch_5
    if-nez p3, :cond_11

    .line 310
    .line 311
    invoke-static {p2, p1, v3}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v4

    .line 315
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 316
    .line 317
    goto :goto_2

    .line 318
    :pswitch_6
    if-nez p3, :cond_11

    .line 319
    .line 320
    invoke-interface {p1, v3, v2}, Landroid/util/AttributeSet;->getAttributeIntValue(II)I

    .line 321
    .line 322
    .line 323
    move-result v4

    .line 324
    iput v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->Р:I

    .line 325
    .line 326
    goto :goto_2

    .line 327
    :pswitch_7
    if-nez p3, :cond_11

    .line 328
    .line 329
    invoke-interface {p1, v3, v2}, Landroid/util/AttributeSet;->getAttributeIntValue(II)I

    .line 330
    .line 331
    .line 332
    move-result v4

    .line 333
    iput v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->H:I

    .line 334
    .line 335
    goto :goto_2

    .line 336
    :pswitch_8
    invoke-interface {p1, v3}, Landroid/util/AttributeSet;->getAttributeValue(I)Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v4

    .line 340
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 341
    .line 342
    goto :goto_2

    .line 343
    :pswitch_9
    invoke-interface {p1, v3, v2}, Landroid/util/AttributeSet;->getAttributeResourceValue(II)I

    .line 344
    .line 345
    .line 346
    move-result v4

    .line 347
    iput v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->К:I

    .line 348
    .line 349
    goto :goto_2

    .line 350
    :pswitch_a
    invoke-interface {p1, v3}, Landroid/util/AttributeSet;->getAttributeValue(I)Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v4

    .line 354
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->А:Ljava/lang/String;

    .line 355
    .line 356
    goto :goto_2

    .line 357
    :pswitch_b
    invoke-interface {p1, v3, v2}, Landroid/util/AttributeSet;->getAttributeIntValue(II)I

    .line 358
    .line 359
    .line 360
    move-result v4

    .line 361
    iput v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->K:I

    .line 362
    .line 363
    goto :goto_2

    .line 364
    :pswitch_c
    if-nez p3, :cond_11

    .line 365
    .line 366
    invoke-interface {p1, v3, v2}, Landroid/util/AttributeSet;->getAttributeIntValue(II)I

    .line 367
    .line 368
    .line 369
    move-result v4

    .line 370
    iput v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->p:I

    .line 371
    .line 372
    goto :goto_2

    .line 373
    :pswitch_d
    :try_start_1
    invoke-interface {p1, v3, v4}, Landroid/util/AttributeSet;->getAttributeFloatValue(IF)F

    .line 374
    .line 375
    .line 376
    move-result v4

    .line 377
    iput v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->Н:F
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    .line 378
    .line 379
    goto :goto_2

    .line 380
    :catch_1
    invoke-interface {p1, v3, v2}, Landroid/util/AttributeSet;->getAttributeIntValue(II)I

    .line 381
    .line 382
    .line 383
    move-result v4

    .line 384
    int-to-float v4, v4

    .line 385
    iput v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->Н:F

    .line 386
    .line 387
    goto :goto_2

    .line 388
    :pswitch_e
    if-nez p3, :cond_11

    .line 389
    .line 390
    invoke-static {p2, p1, v3}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v4

    .line 394
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->о:Ljava/lang/String;

    .line 395
    .line 396
    goto :goto_2

    .line 397
    :pswitch_f
    if-nez p3, :cond_11

    .line 398
    .line 399
    invoke-static {p2, p1, v3}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v4

    .line 403
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->C:Ljava/lang/String;

    .line 404
    .line 405
    goto :goto_2

    .line 406
    :pswitch_10
    if-nez p3, :cond_11

    .line 407
    .line 408
    invoke-static {p2, p1, v3}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v4

    .line 412
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->B:Ljava/lang/String;

    .line 413
    .line 414
    :cond_11
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 415
    .line 416
    goto/16 :goto_0

    .line 417
    .line 418
    :cond_12
    const/4 p2, 0x0

    .line 419
    const-string v1, " at "

    .line 420
    .line 421
    const-string v2, " for skin="

    .line 422
    .line 423
    const-string v3, "SkinInfo"

    .line 424
    .line 425
    if-nez p3, :cond_13

    .line 426
    .line 427
    iget-object p3, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 428
    .line 429
    invoke-static {p3}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 430
    .line 431
    .line 432
    move-result p3

    .line 433
    if-eqz p3, :cond_13

    .line 434
    .line 435
    new-instance p3, Ljava/lang/StringBuilder;

    .line 436
    .line 437
    const-string v4, "parseSeekbarOption name required for option="

    .line 438
    .line 439
    invoke-direct {p3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 440
    .line 441
    .line 442
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 443
    .line 444
    .line 445
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 446
    .line 447
    .line 448
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 449
    .line 450
    .line 451
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 452
    .line 453
    .line 454
    invoke-interface {p1}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 455
    .line 456
    .line 457
    move-result-object p1

    .line 458
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 459
    .line 460
    .line 461
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object p1

    .line 465
    invoke-static {v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 466
    .line 467
    .line 468
    return-object p2

    .line 469
    :cond_13
    iget-object p3, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 470
    .line 471
    invoke-static {p3}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 472
    .line 473
    .line 474
    move-result p3

    .line 475
    if-eqz p3, :cond_14

    .line 476
    .line 477
    new-instance p3, Ljava/lang/StringBuilder;

    .line 478
    .line 479
    const-string v4, "parseSeekbarOption key required for option="

    .line 480
    .line 481
    invoke-direct {p3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 482
    .line 483
    .line 484
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 485
    .line 486
    .line 487
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 488
    .line 489
    .line 490
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 491
    .line 492
    .line 493
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 494
    .line 495
    .line 496
    invoke-interface {p1}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object p1

    .line 500
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 501
    .line 502
    .line 503
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 504
    .line 505
    .line 506
    move-result-object p1

    .line 507
    invoke-static {v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 508
    .line 509
    .line 510
    return-object p2

    .line 511
    :cond_14
    iget p3, v0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->К:I

    .line 512
    .line 513
    if-nez p3, :cond_15

    .line 514
    .line 515
    new-instance p3, Ljava/lang/StringBuilder;

    .line 516
    .line 517
    const-string v4, "parseSeekbarOption id required for option="

    .line 518
    .line 519
    invoke-direct {p3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 520
    .line 521
    .line 522
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 523
    .line 524
    .line 525
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 526
    .line 527
    .line 528
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 529
    .line 530
    .line 531
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 532
    .line 533
    .line 534
    invoke-interface {p1}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 535
    .line 536
    .line 537
    move-result-object p1

    .line 538
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 539
    .line 540
    .line 541
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 542
    .line 543
    .line 544
    move-result-object p1

    .line 545
    invoke-static {v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 546
    .line 547
    .line 548
    return-object p2

    .line 549
    :cond_15
    return-object v0

    .line 550
    nop

    .line 551
    :sswitch_data_0
    .sparse-switch
        -0x6eb9585a -> :sswitch_10
        -0x6871b2b4 -> :sswitch_f
        -0x53ca41c8 -> :sswitch_e
        -0x3d4cefb2 -> :sswitch_d
        -0x3586d01b -> :sswitch_c
        -0x27497450 -> :sswitch_b
        -0x1912cb5 -> :sswitch_a
        0xd1b -> :sswitch_9
        0x19e5f -> :sswitch_8
        0x1a564 -> :sswitch_7
        0x1a652 -> :sswitch_6
        0x337a8b -> :sswitch_5
        0x3606cc -> :sswitch_4
        0x683094a -> :sswitch_3
        0x693e276 -> :sswitch_2
        0x62952f9f -> :sswitch_1
        0x66bfdb2d -> :sswitch_0
    .end sparse-switch

    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    :pswitch_data_0
    .packed-switch 0x0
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
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final Н(Landroid/content/res/XmlResourceParser;Landroid/content/res/Resources;ZZ)Lcom/maxmpz/audioplayer/plugin/SkinOption;
    .locals 7

    .line 1
    new-instance v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/maxmpz/audioplayer/plugin/SkinOption;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Landroid/util/AttributeSet;->getAttributeCount()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v3, v1, :cond_a

    .line 13
    .line 14
    invoke-interface {p1, v3}, Landroid/util/AttributeSet;->getAttributeName(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    const/4 v6, -0x1

    .line 26
    sparse-switch v5, :sswitch_data_0

    .line 27
    .line 28
    .line 29
    goto/16 :goto_1

    .line 30
    .line 31
    :sswitch_0
    const-string v5, "overlapStyle"

    .line 32
    .line 33
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-nez v4, :cond_0

    .line 38
    .line 39
    goto/16 :goto_1

    .line 40
    .line 41
    :cond_0
    const/16 v6, 0x8

    .line 42
    .line 43
    goto/16 :goto_1

    .line 44
    .line 45
    :sswitch_1
    const-string v5, "name"

    .line 46
    .line 47
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-nez v4, :cond_1

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    const/4 v6, 0x7

    .line 55
    goto :goto_1

    .line 56
    :sswitch_2
    const-string v5, "icon"

    .line 57
    .line 58
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    if-nez v4, :cond_2

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    const/4 v6, 0x6

    .line 66
    goto :goto_1

    .line 67
    :sswitch_3
    const-string v5, "key"

    .line 68
    .line 69
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    if-nez v4, :cond_3

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    const/4 v6, 0x5

    .line 77
    goto :goto_1

    .line 78
    :sswitch_4
    const-string v5, "dependency"

    .line 79
    .line 80
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    if-nez v4, :cond_4

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_4
    const/4 v6, 0x4

    .line 88
    goto :goto_1

    .line 89
    :sswitch_5
    const-string v5, "overlapAttr"

    .line 90
    .line 91
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    if-nez v4, :cond_5

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_5
    const/4 v6, 0x3

    .line 99
    goto :goto_1

    .line 100
    :sswitch_6
    const-string v5, "iconTint"

    .line 101
    .line 102
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    if-nez v4, :cond_6

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_6
    const/4 v6, 0x2

    .line 110
    goto :goto_1

    .line 111
    :sswitch_7
    const-string v5, "summary"

    .line 112
    .line 113
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    if-nez v4, :cond_7

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_7
    const/4 v6, 0x1

    .line 121
    goto :goto_1

    .line 122
    :sswitch_8
    const-string v5, "checkedByDefault"

    .line 123
    .line 124
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    if-nez v4, :cond_8

    .line 129
    .line 130
    goto :goto_1

    .line 131
    :cond_8
    const/4 v6, 0x0

    .line 132
    :goto_1
    packed-switch v6, :pswitch_data_0

    .line 133
    .line 134
    .line 135
    goto :goto_2

    .line 136
    :pswitch_0
    invoke-interface {p1, v3, v2}, Landroid/util/AttributeSet;->getAttributeResourceValue(II)I

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    iput v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->х:I

    .line 141
    .line 142
    goto :goto_2

    .line 143
    :pswitch_1
    if-nez p4, :cond_9

    .line 144
    .line 145
    invoke-static {p2, p1, v3}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 150
    .line 151
    goto :goto_2

    .line 152
    :pswitch_2
    if-nez p4, :cond_9

    .line 153
    .line 154
    invoke-interface {p1, v3, v2}, Landroid/util/AttributeSet;->getAttributeResourceValue(II)I

    .line 155
    .line 156
    .line 157
    move-result v4

    .line 158
    if-eqz v4, :cond_9

    .line 159
    .line 160
    new-instance v5, Lׅ/yq0;

    .line 161
    .line 162
    invoke-direct {v5, v4, p2}, Lׅ/yq0;-><init>(ILandroid/content/res/Resources;)V

    .line 163
    .line 164
    .line 165
    iput-object v5, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->y:Lׅ/yq0;

    .line 166
    .line 167
    goto :goto_2

    .line 168
    :pswitch_3
    invoke-interface {p1, v3}, Landroid/util/AttributeSet;->getAttributeValue(I)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 173
    .line 174
    goto :goto_2

    .line 175
    :pswitch_4
    invoke-interface {p1, v3}, Landroid/util/AttributeSet;->getAttributeValue(I)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v4

    .line 179
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->А:Ljava/lang/String;

    .line 180
    .line 181
    goto :goto_2

    .line 182
    :pswitch_5
    invoke-interface {p1, v3, v2}, Landroid/util/AttributeSet;->getAttributeResourceValue(II)I

    .line 183
    .line 184
    .line 185
    move-result v4

    .line 186
    iput v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->Х:I

    .line 187
    .line 188
    goto :goto_2

    .line 189
    :pswitch_6
    if-nez p4, :cond_9

    .line 190
    .line 191
    invoke-static {p1, v3, v0, p2}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->Р(Landroid/content/res/XmlResourceParser;ILcom/maxmpz/audioplayer/plugin/SkinOption;Landroid/content/res/Resources;)V

    .line 192
    .line 193
    .line 194
    goto :goto_2

    .line 195
    :pswitch_7
    if-nez p4, :cond_9

    .line 196
    .line 197
    invoke-static {p2, p1, v3}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v4

    .line 201
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->B:Ljava/lang/String;

    .line 202
    .line 203
    goto :goto_2

    .line 204
    :pswitch_8
    invoke-interface {p1, v3, v2}, Landroid/util/AttributeSet;->getAttributeBooleanValue(IZ)Z

    .line 205
    .line 206
    .line 207
    move-result v4

    .line 208
    iput-boolean v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->X:Z

    .line 209
    .line 210
    :cond_9
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 211
    .line 212
    goto/16 :goto_0

    .line 213
    .line 214
    :cond_a
    const/4 p2, 0x0

    .line 215
    const-string v1, " at "

    .line 216
    .line 217
    const-string v2, " for skin="

    .line 218
    .line 219
    const-string v3, "SkinInfo"

    .line 220
    .line 221
    if-nez p4, :cond_b

    .line 222
    .line 223
    iget-object p4, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 224
    .line 225
    invoke-static {p4}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 226
    .line 227
    .line 228
    move-result p4

    .line 229
    if-eqz p4, :cond_b

    .line 230
    .line 231
    new-instance p3, Ljava/lang/StringBuilder;

    .line 232
    .line 233
    const-string p4, "parseSkinOption name required for option="

    .line 234
    .line 235
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    invoke-interface {p1}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object p1

    .line 261
    invoke-static {v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 262
    .line 263
    .line 264
    return-object p2

    .line 265
    :cond_b
    if-nez p3, :cond_c

    .line 266
    .line 267
    iget p4, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->х:I

    .line 268
    .line 269
    if-nez p4, :cond_c

    .line 270
    .line 271
    iget p4, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->Х:I

    .line 272
    .line 273
    if-nez p4, :cond_c

    .line 274
    .line 275
    new-instance p3, Ljava/lang/StringBuilder;

    .line 276
    .line 277
    const-string p4, "parseSkinOption overlapStyle or overlapAttr required for option="

    .line 278
    .line 279
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    invoke-interface {p1}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object p1

    .line 298
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 299
    .line 300
    .line 301
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object p1

    .line 305
    invoke-static {v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 306
    .line 307
    .line 308
    return-object p2

    .line 309
    :cond_c
    if-nez p3, :cond_d

    .line 310
    .line 311
    iget-object p3, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 312
    .line 313
    invoke-static {p3}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 314
    .line 315
    .line 316
    move-result p3

    .line 317
    if-eqz p3, :cond_d

    .line 318
    .line 319
    new-instance p3, Ljava/lang/StringBuilder;

    .line 320
    .line 321
    const-string p4, "parseSkinOption key required for option="

    .line 322
    .line 323
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 336
    .line 337
    .line 338
    invoke-interface {p1}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    move-result-object p1

    .line 342
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 343
    .line 344
    .line 345
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object p1

    .line 349
    invoke-static {v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 350
    .line 351
    .line 352
    return-object p2

    .line 353
    :cond_d
    return-object v0

    .line 354
    nop

    .line 355
    :sswitch_data_0
    .sparse-switch
        -0x75bde1fd -> :sswitch_8
        -0x6eb9585a -> :sswitch_7
        -0x2bfbe0ec -> :sswitch_6
        -0x18c5e928 -> :sswitch_5
        -0x1912cb5 -> :sswitch_4
        0x19e5f -> :sswitch_3
        0x313c79 -> :sswitch_2
        0x337a8b -> :sswitch_1
        0x1067daa -> :sswitch_0
    .end sparse-switch

    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final у(Landroid/content/res/XmlResourceParser;Landroid/content/res/Resources;IZ)Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;
    .locals 7

    .line 1
    if-ltz p3, :cond_0

    .line 2
    .line 3
    new-instance v0, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;

    .line 4
    .line 5
    invoke-direct {v0}, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;-><init>()V

    .line 6
    .line 7
    .line 8
    iput p3, v0, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;->K:I

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    new-instance v0, Lcom/maxmpz/audioplayer/plugin/SkinCategoryOptions;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/maxmpz/audioplayer/plugin/SkinCategoryOptions;-><init>()V

    .line 14
    .line 15
    .line 16
    :goto_0
    invoke-interface {p1}, Landroid/util/AttributeSet;->getAttributeCount()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x0

    .line 21
    const/4 v3, 0x0

    .line 22
    :goto_1
    if-ge v3, v1, :cond_7

    .line 23
    .line 24
    invoke-interface {p1, v3}, Landroid/util/AttributeSet;->getAttributeName(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    const/4 v6, -0x1

    .line 36
    sparse-switch v5, :sswitch_data_0

    .line 37
    .line 38
    .line 39
    goto :goto_2

    .line 40
    :sswitch_0
    const-string v5, "name"

    .line 41
    .line 42
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-nez v4, :cond_1

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_1
    const/4 v6, 0x4

    .line 50
    goto :goto_2

    .line 51
    :sswitch_1
    const-string v5, "icon"

    .line 52
    .line 53
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-nez v4, :cond_2

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    const/4 v6, 0x3

    .line 61
    goto :goto_2

    .line 62
    :sswitch_2
    const-string v5, "dependency"

    .line 63
    .line 64
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-nez v4, :cond_3

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_3
    const/4 v6, 0x2

    .line 72
    goto :goto_2

    .line 73
    :sswitch_3
    const-string v5, "iconTint"

    .line 74
    .line 75
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    if-nez v4, :cond_4

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_4
    const/4 v6, 0x1

    .line 83
    goto :goto_2

    .line 84
    :sswitch_4
    const-string v5, "summary"

    .line 85
    .line 86
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-nez v4, :cond_5

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_5
    const/4 v6, 0x0

    .line 94
    :goto_2
    packed-switch v6, :pswitch_data_0

    .line 95
    .line 96
    .line 97
    goto :goto_3

    .line 98
    :pswitch_0
    if-nez p4, :cond_6

    .line 99
    .line 100
    invoke-static {p2, p1, v3}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :pswitch_1
    if-nez p4, :cond_6

    .line 108
    .line 109
    if-ltz p3, :cond_6

    .line 110
    .line 111
    move-object v4, v0

    .line 112
    check-cast v4, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;

    .line 113
    .line 114
    invoke-interface {p1, v3, v2}, Landroid/util/AttributeSet;->getAttributeResourceValue(II)I

    .line 115
    .line 116
    .line 117
    move-result v5

    .line 118
    iput v5, v4, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;->Н:I

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :pswitch_2
    if-ltz p3, :cond_6

    .line 122
    .line 123
    invoke-interface {p1, v3}, Landroid/util/AttributeSet;->getAttributeValue(I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->А:Ljava/lang/String;

    .line 128
    .line 129
    goto :goto_3

    .line 130
    :pswitch_3
    if-nez p4, :cond_6

    .line 131
    .line 132
    invoke-static {p1, v3, v0, p2}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->Р(Landroid/content/res/XmlResourceParser;ILcom/maxmpz/audioplayer/plugin/SkinOption;Landroid/content/res/Resources;)V

    .line 133
    .line 134
    .line 135
    goto :goto_3

    .line 136
    :pswitch_4
    if-nez p4, :cond_6

    .line 137
    .line 138
    invoke-static {p2, p1, v3}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->B:Ljava/lang/String;

    .line 143
    .line 144
    :cond_6
    :goto_3
    add-int/lit8 v3, v3, 0x1

    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_7
    iget-object p2, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 148
    .line 149
    invoke-static {p2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 150
    .line 151
    .line 152
    move-result p2

    .line 153
    if-eqz p2, :cond_8

    .line 154
    .line 155
    new-instance p2, Ljava/lang/StringBuilder;

    .line 156
    .line 157
    const-string p3, "parsePageOrCategory name required for category or page="

    .line 158
    .line 159
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    const-string p3, " for skin="

    .line 166
    .line 167
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    const-string p3, " at "

    .line 174
    .line 175
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-interface {p1}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    const-string p2, "SkinInfo"

    .line 190
    .line 191
    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 192
    .line 193
    .line 194
    const-string p1, "UNNAMED"

    .line 195
    .line 196
    iput-object p1, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 197
    .line 198
    :cond_8
    return-object v0

    .line 199
    :sswitch_data_0
    .sparse-switch
        -0x6eb9585a -> :sswitch_4
        -0x2bfbe0ec -> :sswitch_3
        -0x1912cb5 -> :sswitch_2
        0x313c79 -> :sswitch_1
        0x337a8b -> :sswitch_0
    .end sparse-switch

    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final х(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;Landroid/content/res/XmlResourceParser;Landroid/content/res/Resources;Ljava/lang/String;Ljava/io/File;ZI)Z
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v1, p3

    .line 6
    .line 7
    move-object/from16 v2, p4

    .line 8
    .line 9
    move-object/from16 v4, p5

    .line 10
    .line 11
    move/from16 v8, p7

    .line 12
    .line 13
    and-int/lit8 v5, p8, 0x4

    .line 14
    .line 15
    const/4 v6, 0x0

    .line 16
    const/4 v9, 0x1

    .line 17
    if-eqz v5, :cond_0

    .line 18
    .line 19
    const/4 v5, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v5, 0x0

    .line 22
    :goto_0
    if-eqz v8, :cond_1

    .line 23
    .line 24
    iput v9, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->h:I

    .line 25
    .line 26
    :cond_1
    invoke-interface {v1}, Landroid/util/AttributeSet;->getAttributeCount()I

    .line 27
    .line 28
    .line 29
    move-result v7

    .line 30
    const/4 v10, 0x0

    .line 31
    :goto_1
    if-ge v10, v7, :cond_e

    .line 32
    .line 33
    invoke-interface {v1, v10}, Landroid/util/AttributeSet;->getAttributeName(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v11

    .line 37
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v11}, Ljava/lang/String;->hashCode()I

    .line 41
    .line 42
    .line 43
    move-result v12

    .line 44
    const/4 v13, -0x1

    .line 45
    sparse-switch v12, :sswitch_data_0

    .line 46
    .line 47
    .line 48
    goto/16 :goto_2

    .line 49
    .line 50
    :sswitch_0
    const-string v12, "darkMode"

    .line 51
    .line 52
    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v12

    .line 56
    if-nez v12, :cond_2

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const/4 v13, 0x7

    .line 60
    goto :goto_2

    .line 61
    :sswitch_1
    const-string v12, "forceGlobalOptions"

    .line 62
    .line 63
    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v12

    .line 67
    if-nez v12, :cond_3

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_3
    const/4 v13, 0x6

    .line 71
    goto :goto_2

    .line 72
    :sswitch_2
    const-string v12, "lightMode"

    .line 73
    .line 74
    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v12

    .line 78
    if-nez v12, :cond_4

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_4
    const/4 v13, 0x5

    .line 82
    goto :goto_2

    .line 83
    :sswitch_3
    const-string v12, "style"

    .line 84
    .line 85
    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v12

    .line 89
    if-nez v12, :cond_5

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_5
    const/4 v13, 0x4

    .line 93
    goto :goto_2

    .line 94
    :sswitch_4
    const-string v12, "name"

    .line 95
    .line 96
    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v12

    .line 100
    if-nez v12, :cond_6

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_6
    const/4 v13, 0x3

    .line 104
    goto :goto_2

    .line 105
    :sswitch_5
    const-string v12, "allowNewPadding"

    .line 106
    .line 107
    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v12

    .line 111
    if-nez v12, :cond_7

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_7
    const/4 v13, 0x2

    .line 115
    goto :goto_2

    .line 116
    :sswitch_6
    const-string v12, "author"

    .line 117
    .line 118
    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v12

    .line 122
    if-nez v12, :cond_8

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_8
    const/4 v13, 0x1

    .line 126
    goto :goto_2

    .line 127
    :sswitch_7
    const-string v12, "description"

    .line 128
    .line 129
    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v12

    .line 133
    if-nez v12, :cond_9

    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_9
    const/4 v13, 0x0

    .line 137
    :goto_2
    const-string v12, " packageName="

    .line 138
    .line 139
    const-string v14, " tag="

    .line 140
    .line 141
    const-string v15, " at "

    .line 142
    .line 143
    const-string v9, "SkinInfo"

    .line 144
    .line 145
    packed-switch v13, :pswitch_data_0

    .line 146
    .line 147
    .line 148
    const-string v13, "fillFromXml unknown attribute="

    .line 149
    .line 150
    invoke-static {v13, v11, v14}, Lׅ/hw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    move-result-object v11

    .line 154
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v13

    .line 158
    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-interface {v1}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v13

    .line 168
    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v11

    .line 181
    invoke-static {v9, v11}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 182
    .line 183
    .line 184
    goto/16 :goto_3

    .line 185
    .line 186
    :pswitch_0
    iget v13, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->e:I

    .line 187
    .line 188
    if-nez v13, :cond_a

    .line 189
    .line 190
    invoke-interface {v1, v10, v6}, Landroid/util/AttributeSet;->getAttributeResourceValue(II)I

    .line 191
    .line 192
    .line 193
    move-result v9

    .line 194
    iput v9, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->e:I

    .line 195
    .line 196
    const/4 v9, 0x1

    .line 197
    iput-boolean v9, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->g:Z

    .line 198
    .line 199
    goto/16 :goto_3

    .line 200
    .line 201
    :cond_a
    const-string v13, "fillFromXml already has lightMode attribute="

    .line 202
    .line 203
    invoke-static {v13, v11, v14}, Lׅ/hw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    move-result-object v11

    .line 207
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v13

    .line 211
    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-interface {v1}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v13

    .line 221
    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v11

    .line 234
    invoke-static {v9, v11}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 235
    .line 236
    .line 237
    goto/16 :goto_3

    .line 238
    .line 239
    :pswitch_1
    invoke-interface {v1, v10, v6}, Landroid/util/AttributeSet;->getAttributeBooleanValue(IZ)Z

    .line 240
    .line 241
    .line 242
    move-result v9

    .line 243
    iput-boolean v9, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->o:Z

    .line 244
    .line 245
    goto/16 :goto_3

    .line 246
    .line 247
    :pswitch_2
    iget v13, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->e:I

    .line 248
    .line 249
    if-nez v13, :cond_b

    .line 250
    .line 251
    invoke-interface {v1, v10, v6}, Landroid/util/AttributeSet;->getAttributeResourceValue(II)I

    .line 252
    .line 253
    .line 254
    move-result v9

    .line 255
    iput v9, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->e:I

    .line 256
    .line 257
    iput-boolean v6, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->g:Z

    .line 258
    .line 259
    goto/16 :goto_3

    .line 260
    .line 261
    :cond_b
    const-string v13, "fillFromXml already has darkMode attribute="

    .line 262
    .line 263
    invoke-static {v13, v11, v14}, Lׅ/hw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    move-result-object v11

    .line 267
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v13

    .line 271
    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    invoke-interface {v1}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v13

    .line 281
    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 282
    .line 283
    .line 284
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v11

    .line 294
    invoke-static {v9, v11}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 295
    .line 296
    .line 297
    goto :goto_3

    .line 298
    :pswitch_3
    invoke-interface {v1, v10, v6}, Landroid/util/AttributeSet;->getAttributeResourceValue(II)I

    .line 299
    .line 300
    .line 301
    move-result v9

    .line 302
    iput v9, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 303
    .line 304
    goto :goto_3

    .line 305
    :pswitch_4
    invoke-static {v2, v1, v10}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v12

    .line 309
    iput-object v12, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 310
    .line 311
    invoke-static {v12}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 312
    .line 313
    .line 314
    move-result v12

    .line 315
    if-eqz v12, :cond_d

    .line 316
    .line 317
    const-string v2, "bad attribute="

    .line 318
    .line 319
    invoke-static {v2, v11, v15}, Lׅ/hw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    invoke-interface {v1}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v1

    .line 327
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 328
    .line 329
    .line 330
    const-string v1, " app="

    .line 331
    .line 332
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 336
    .line 337
    .line 338
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    move-result-object v1

    .line 342
    invoke-static {v9, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 343
    .line 344
    .line 345
    return v6

    .line 346
    :pswitch_5
    const/4 v9, 0x1

    .line 347
    invoke-interface {v1, v10, v9}, Landroid/util/AttributeSet;->getAttributeBooleanValue(IZ)Z

    .line 348
    .line 349
    .line 350
    move-result v11

    .line 351
    iput v11, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->h:I

    .line 352
    .line 353
    goto :goto_3

    .line 354
    :pswitch_6
    if-nez v5, :cond_d

    .line 355
    .line 356
    invoke-static {v2, v1, v10}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v9

    .line 360
    iput-object v9, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->с:Ljava/lang/String;

    .line 361
    .line 362
    if-eqz v9, :cond_c

    .line 363
    .line 364
    invoke-virtual {v9}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v9

    .line 368
    iput-object v9, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->с:Ljava/lang/String;

    .line 369
    .line 370
    :cond_c
    iget-object v9, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->с:Ljava/lang/String;

    .line 371
    .line 372
    invoke-static {v9}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 373
    .line 374
    .line 375
    move-result v9

    .line 376
    if-eqz v9, :cond_d

    .line 377
    .line 378
    const-string v9, "..."

    .line 379
    .line 380
    iput-object v9, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->с:Ljava/lang/String;

    .line 381
    .line 382
    goto :goto_3

    .line 383
    :pswitch_7
    if-nez v5, :cond_d

    .line 384
    .line 385
    invoke-static {v2, v1, v10}, Lׅ/ka1;->x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v9

    .line 389
    iput-object v9, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->c:Ljava/lang/String;

    .line 390
    .line 391
    if-eqz v9, :cond_d

    .line 392
    .line 393
    invoke-virtual {v9}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v9

    .line 397
    iput-object v9, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->c:Ljava/lang/String;

    .line 398
    .line 399
    :cond_d
    :goto_3
    add-int/lit8 v10, v10, 0x1

    .line 400
    .line 401
    const/4 v9, 0x1

    .line 402
    goto/16 :goto_1

    .line 403
    .line 404
    :cond_e
    const/4 v6, 0x0

    .line 405
    move-object/from16 v7, p1

    .line 406
    .line 407
    if-eqz v5, :cond_f

    .line 408
    .line 409
    move-object v9, v6

    .line 410
    goto :goto_4

    .line 411
    :cond_f
    invoke-virtual {v3, v7}, Landroid/content/pm/PackageItemInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    .line 412
    .line 413
    .line 414
    move-result-object v9

    .line 415
    invoke-interface {v9}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object v9

    .line 419
    if-eqz v9, :cond_10

    .line 420
    .line 421
    goto :goto_4

    .line 422
    :cond_10
    const-string v9, ""

    .line 423
    .line 424
    :goto_4
    iput-object v9, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->о:Ljava/lang/String;

    .line 425
    .line 426
    iput-object v3, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->b:Landroid/content/pm/ApplicationInfo;

    .line 427
    .line 428
    iput-boolean v8, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->Р:Z

    .line 429
    .line 430
    if-nez v8, :cond_11

    .line 431
    .line 432
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 433
    .line 434
    :cond_11
    if-nez v8, :cond_12

    .line 435
    .line 436
    if-eqz p6, :cond_12

    .line 437
    .line 438
    invoke-virtual/range {p6 .. p6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 439
    .line 440
    .line 441
    move-result-object v4

    .line 442
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->С:Ljava/lang/String;

    .line 443
    .line 444
    :cond_12
    const/16 v16, 0x1

    .line 445
    .line 446
    and-int/lit8 v4, p8, 0x1

    .line 447
    .line 448
    if-eqz v4, :cond_13

    .line 449
    .line 450
    invoke-static/range {p1 .. p2}, Lcom/maxmpz/utils/AUtils;->n(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;)Landroid/graphics/drawable/Drawable;

    .line 451
    .line 452
    .line 453
    move-result-object v4

    .line 454
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->a:Landroid/graphics/drawable/Drawable;

    .line 455
    .line 456
    :cond_13
    if-eqz v8, :cond_14

    .line 457
    .line 458
    move-object v4, v6

    .line 459
    goto :goto_5

    .line 460
    :cond_14
    iget-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 461
    .line 462
    :goto_5
    iget v7, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 463
    .line 464
    invoke-static {v7, v4}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->Х(ILjava/lang/String;)Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v4

    .line 468
    iput-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->d:Ljava/lang/String;

    .line 469
    .line 470
    if-nez v5, :cond_15

    .line 471
    .line 472
    new-instance v6, Ljava/util/ArrayDeque;

    .line 473
    .line 474
    invoke-direct {v6}, Ljava/util/ArrayDeque;-><init>()V

    .line 475
    .line 476
    .line 477
    invoke-virtual {v6, v0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 478
    .line 479
    .line 480
    :cond_15
    move-object/from16 v4, p0

    .line 481
    .line 482
    move-object/from16 v7, p0

    .line 483
    .line 484
    move-object/from16 v17, v6

    .line 485
    .line 486
    move-object v6, v4

    .line 487
    move v4, v5

    .line 488
    move-object/from16 v5, v17

    .line 489
    .line 490
    invoke-virtual/range {v0 .. v7}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->H(Landroid/content/res/XmlResourceParser;Landroid/content/res/Resources;Landroid/content/pm/ApplicationInfo;ZLjava/util/ArrayDeque;Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;)V

    .line 491
    .line 492
    .line 493
    if-nez v8, :cond_16

    .line 494
    .line 495
    iget-object v1, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 496
    .line 497
    if-eqz v1, :cond_16

    .line 498
    .line 499
    const-string v2, "com.ducktamine."

    .line 500
    .line 501
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 502
    .line 503
    .line 504
    move-result v1

    .line 505
    if-eqz v1, :cond_16

    .line 506
    .line 507
    iget-object v1, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->b:Landroid/content/pm/ApplicationInfo;

    .line 508
    .line 509
    iget v1, v1, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    .line 510
    .line 511
    const/16 v2, 0x1e

    .line 512
    .line 513
    if-ge v1, v2, :cond_16

    .line 514
    .line 515
    const/4 v9, 0x1

    .line 516
    iput-boolean v9, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->i:Z

    .line 517
    .line 518
    iput v9, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->h:I

    .line 519
    .line 520
    return v9

    .line 521
    :cond_16
    const/4 v9, 0x1

    .line 522
    return v9

    .line 523
    :sswitch_data_0
    .sparse-switch
        -0x66ca7c04 -> :sswitch_7
        -0x53d2de75 -> :sswitch_6
        -0x147a3186 -> :sswitch_5
        0x337a8b -> :sswitch_4
        0x68b1db1 -> :sswitch_3
        0x28db67d9 -> :sswitch_2
        0x2d524850 -> :sswitch_1
        0x67c2f239 -> :sswitch_0
    .end sparse-switch

    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
