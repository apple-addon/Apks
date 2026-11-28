.class public final Lcom/apple/android/music/storeapi/bplist/i;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Ljava/lang/System;->lineSeparator()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lcom/apple/android/music/storeapi/bplist/i;->a:Ljava/lang/String;

    .line 6
    .line 7
    return-void
.end method

.method public static a(Lcom/apple/android/music/storeapi/bplist/a;)Ljava/lang/String;
    .locals 6

    .line 1
    const-string v0, "<?xml version=\"1.0\" encoding=\"UTF-8\"?>"

    .line 2
    .line 3
    invoke-static {v0}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/apple/android/music/storeapi/bplist/i;->a:Ljava/lang/String;

    .line 8
    .line 9
    const-string v2, "<!DOCTYPE plist PUBLIC \"-//Apple//DTD PLIST 1.0//EN\" \"http://www.apple.com/DTDs/PropertyList-1.0.dtd\">"

    .line 10
    .line 11
    const-string v3, "<plist version=\"1.0\">"

    .line 12
    .line 13
    invoke-static {v0, v1, v2, v1, v3}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    iget-object v2, p0, Lcom/apple/android/music/storeapi/bplist/a;->a:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    const/4 v3, 0x0

    .line 26
    move v4, v3

    .line 27
    :goto_0
    if-ge v4, v2, :cond_0

    .line 28
    .line 29
    iget-object v5, p0, Lcom/apple/android/music/storeapi/bplist/a;->a:Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    invoke-static {v3, v5, v1, v0}, Lcom/apple/android/music/storeapi/bplist/i;->b(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 36
    .line 37
    .line 38
    add-int/lit8 v4, v4, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const-string p0, "</plist>"

    .line 42
    .line 43
    invoke-static {v0, p0, v1}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0
.end method

.method public static b(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    const-string v2, "\t"

    .line 4
    .line 5
    if-ge v1, p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    .line 9
    .line 10
    add-int/lit8 v1, v1, 0x1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    instance-of v1, p1, Ljava/util/Map;

    .line 14
    .line 15
    const-string v3, "</"

    .line 16
    .line 17
    const-string v4, "<"

    .line 18
    .line 19
    const-string v5, ">"

    .line 20
    .line 21
    if-eqz v1, :cond_4

    .line 22
    .line 23
    const-string v1, "dict"

    .line 24
    .line 25
    invoke-static {p3, v4, v1, v5, p2}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    check-cast p1, Ljava/util/Map;

    .line 29
    .line 30
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-eqz v4, :cond_2

    .line 43
    .line 44
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    check-cast v4, Ljava/util/Map$Entry;

    .line 49
    .line 50
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    add-int/lit8 v7, p0, 0x1

    .line 59
    .line 60
    move v8, v0

    .line 61
    :goto_2
    if-ge v8, v7, :cond_1

    .line 62
    .line 63
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    add-int/lit8 v8, v8, 0x1

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_1
    const-string v8, "key"

    .line 70
    .line 71
    invoke-static {p3, v8, v6}, Lcom/apple/android/music/storeapi/bplist/i;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    invoke-static {v7, v4, p2, p3}, Lcom/apple/android/music/storeapi/bplist/i;->b(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_2
    :goto_3
    if-ge v0, p0, :cond_3

    .line 86
    .line 87
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    add-int/lit8 v0, v0, 0x1

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_3
    invoke-static {p3, v3, v1, v5}, LT1/a;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    goto/16 :goto_b

    .line 97
    .line 98
    :cond_4
    instance-of v1, p1, Ljava/util/Collection;

    .line 99
    .line 100
    if-eqz v1, :cond_6

    .line 101
    .line 102
    const-string v1, "array"

    .line 103
    .line 104
    invoke-static {p3, v4, v1, v5, p2}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    check-cast p1, Ljava/util/Collection;

    .line 108
    .line 109
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    if-eqz v4, :cond_5

    .line 118
    .line 119
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    add-int/lit8 v6, p0, 0x1

    .line 124
    .line 125
    invoke-static {v6, v4, p2, p3}, Lcom/apple/android/music/storeapi/bplist/i;->b(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 126
    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_5
    :goto_5
    if-ge v0, p0, :cond_3

    .line 130
    .line 131
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    add-int/lit8 v0, v0, 0x1

    .line 135
    .line 136
    goto :goto_5

    .line 137
    :cond_6
    instance-of p0, p1, Ljava/lang/String;

    .line 138
    .line 139
    if-eqz p0, :cond_d

    .line 140
    .line 141
    check-cast p1, Ljava/lang/String;

    .line 142
    .line 143
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 144
    .line 145
    .line 146
    move-result p0

    .line 147
    new-instance v1, Ljava/lang/StringBuilder;

    .line 148
    .line 149
    invoke-direct {v1, p0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 150
    .line 151
    .line 152
    :goto_6
    if-ge v0, p0, :cond_c

    .line 153
    .line 154
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    const/16 v3, 0x22

    .line 159
    .line 160
    if-eq v2, v3, :cond_b

    .line 161
    .line 162
    const/16 v3, 0x3c

    .line 163
    .line 164
    if-eq v2, v3, :cond_a

    .line 165
    .line 166
    const/16 v3, 0x3e

    .line 167
    .line 168
    if-eq v2, v3, :cond_9

    .line 169
    .line 170
    const/16 v3, 0x26

    .line 171
    .line 172
    if-eq v2, v3, :cond_8

    .line 173
    .line 174
    const/16 v3, 0x27

    .line 175
    .line 176
    if-eq v2, v3, :cond_7

    .line 177
    .line 178
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    goto :goto_7

    .line 182
    :cond_7
    const-string v2, "&apos;"

    .line 183
    .line 184
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    goto :goto_7

    .line 188
    :cond_8
    const-string v2, "&amp;"

    .line 189
    .line 190
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    goto :goto_7

    .line 194
    :cond_9
    const-string v2, "&gt;"

    .line 195
    .line 196
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    goto :goto_7

    .line 200
    :cond_a
    const-string v2, "&lt;"

    .line 201
    .line 202
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    goto :goto_7

    .line 206
    :cond_b
    const-string v2, "&quot;"

    .line 207
    .line 208
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    :goto_7
    add-int/lit8 v0, v0, 0x1

    .line 212
    .line 213
    goto :goto_6

    .line 214
    :cond_c
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    const-string p1, "string"

    .line 219
    .line 220
    invoke-static {p3, p1, p0}, Lcom/apple/android/music/storeapi/bplist/i;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    goto/16 :goto_b

    .line 224
    .line 225
    :cond_d
    instance-of p0, p1, Ljava/lang/Boolean;

    .line 226
    .line 227
    if-eqz p0, :cond_f

    .line 228
    .line 229
    check-cast p1, Ljava/lang/Boolean;

    .line 230
    .line 231
    invoke-virtual {p3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 235
    .line 236
    .line 237
    move-result p0

    .line 238
    if-eqz p0, :cond_e

    .line 239
    .line 240
    const-string p0, "true"

    .line 241
    .line 242
    goto :goto_8

    .line 243
    :cond_e
    const-string p0, "false"

    .line 244
    .line 245
    :goto_8
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    const-string p0, "/>"

    .line 249
    .line 250
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    goto :goto_b

    .line 254
    :cond_f
    instance-of p0, p1, Ljava/lang/Byte;

    .line 255
    .line 256
    if-nez p0, :cond_15

    .line 257
    .line 258
    instance-of p0, p1, Ljava/lang/Short;

    .line 259
    .line 260
    if-nez p0, :cond_15

    .line 261
    .line 262
    instance-of p0, p1, Ljava/lang/Integer;

    .line 263
    .line 264
    if-nez p0, :cond_15

    .line 265
    .line 266
    instance-of p0, p1, Ljava/lang/Long;

    .line 267
    .line 268
    if-nez p0, :cond_15

    .line 269
    .line 270
    instance-of p0, p1, Ljava/math/BigInteger;

    .line 271
    .line 272
    if-eqz p0, :cond_10

    .line 273
    .line 274
    goto :goto_a

    .line 275
    :cond_10
    instance-of p0, p1, Ljava/util/Date;

    .line 276
    .line 277
    if-eqz p0, :cond_11

    .line 278
    .line 279
    sget-object p0, Lcom/apple/android/music/storeapi/bplist/g;->a:Ljava/text/SimpleDateFormat;

    .line 280
    .line 281
    check-cast p1, Ljava/util/Date;

    .line 282
    .line 283
    invoke-virtual {p0, p1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object p0

    .line 287
    const-string p1, "date"

    .line 288
    .line 289
    invoke-static {p3, p1, p0}, Lcom/apple/android/music/storeapi/bplist/i;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    goto :goto_b

    .line 293
    :cond_11
    instance-of p0, p1, Ljava/lang/Float;

    .line 294
    .line 295
    if-nez p0, :cond_14

    .line 296
    .line 297
    instance-of p0, p1, Ljava/lang/Double;

    .line 298
    .line 299
    if-nez p0, :cond_14

    .line 300
    .line 301
    instance-of p0, p1, Ljava/math/BigDecimal;

    .line 302
    .line 303
    if-eqz p0, :cond_12

    .line 304
    .line 305
    goto :goto_9

    .line 306
    :cond_12
    instance-of p0, p1, [B

    .line 307
    .line 308
    if-eqz p0, :cond_13

    .line 309
    .line 310
    new-instance p0, Ljava/lang/String;

    .line 311
    .line 312
    check-cast p1, [B

    .line 313
    .line 314
    invoke-static {p1}, Lcom/apple/android/music/storeapi/bplist/e;->b([B)[B

    .line 315
    .line 316
    .line 317
    move-result-object p1

    .line 318
    invoke-direct {p0, p1}, Ljava/lang/String;-><init>([B)V

    .line 319
    .line 320
    .line 321
    const-string p1, "data"

    .line 322
    .line 323
    invoke-static {p3, p1, p0}, Lcom/apple/android/music/storeapi/bplist/i;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    goto :goto_b

    .line 327
    :cond_13
    new-instance p0, Ljava/lang/RuntimeException;

    .line 328
    .line 329
    const-string p2, "Unknown object type: "

    .line 330
    .line 331
    invoke-static {p1, p2}, LG4/A;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object p1

    .line 335
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    throw p0

    .line 339
    :cond_14
    :goto_9
    const-string p0, "real"

    .line 340
    .line 341
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object p1

    .line 345
    invoke-static {p3, p0, p1}, Lcom/apple/android/music/storeapi/bplist/i;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    goto :goto_b

    .line 349
    :cond_15
    :goto_a
    const-string p0, "integer"

    .line 350
    .line 351
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object p1

    .line 355
    invoke-static {p3, p0, p1}, Lcom/apple/android/music/storeapi/bplist/i;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    :goto_b
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 359
    .line 360
    .line 361
    return-void
.end method

.method public static c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "<"

    .line 2
    .line 3
    const-string v1, ">"

    .line 4
    .line 5
    invoke-static {p0, v0, p1, v1, p2}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string p2, "</"

    .line 9
    .line 10
    invoke-static {p0, p2, p1, v1}, LT1/a;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
