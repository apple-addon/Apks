.class public final Lzd/S$a;
.super Lzd/U;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lzd/S;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzd/U<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final c:I


# direct methods
.method public constructor <init>(ILjava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0, p2}, Lzd/U;-><init>(ILjava/lang/Class;)V

    .line 3
    .line 4
    .line 5
    iput p1, p0, Lzd/S$a;->c:I

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget p0, p0, Lzd/S$a;->c:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p2, p0}, Lcom/fasterxml/jackson/core/f;->n(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object p0, p3, Lod/w;->a:Lod/u;

    .line 15
    .line 16
    iget-object p0, p0, Lqd/f;->b:Lqd/a;

    .line 17
    .line 18
    iget-object p0, p0, Lqd/a;->f:Lcom/fasterxml/jackson/core/a;

    .line 19
    .line 20
    check-cast p1, [B

    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    array-length p3, p1

    .line 26
    shr-int/lit8 v0, p3, 0x2

    .line 27
    .line 28
    add-int/2addr v0, p3

    .line 29
    shr-int/lit8 v1, p3, 0x3

    .line 30
    .line 31
    add-int/2addr v0, v1

    .line 32
    new-instance v1, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 35
    .line 36
    .line 37
    iget v0, p0, Lcom/fasterxml/jackson/core/a;->g:I

    .line 38
    .line 39
    const/4 v2, 0x2

    .line 40
    shr-int/2addr v0, v2

    .line 41
    add-int/lit8 v3, p3, -0x3

    .line 42
    .line 43
    const/4 v4, 0x0

    .line 44
    :goto_0
    move v5, v0

    .line 45
    :cond_0
    iget-object v6, p0, Lcom/fasterxml/jackson/core/a;->b:[C

    .line 46
    .line 47
    if-gt v4, v3, :cond_1

    .line 48
    .line 49
    add-int/lit8 v7, v4, 0x1

    .line 50
    .line 51
    aget-byte v8, p1, v4

    .line 52
    .line 53
    shl-int/lit8 v8, v8, 0x8

    .line 54
    .line 55
    add-int/lit8 v9, v4, 0x2

    .line 56
    .line 57
    aget-byte v7, p1, v7

    .line 58
    .line 59
    and-int/lit16 v7, v7, 0xff

    .line 60
    .line 61
    or-int/2addr v7, v8

    .line 62
    shl-int/lit8 v7, v7, 0x8

    .line 63
    .line 64
    add-int/lit8 v4, v4, 0x3

    .line 65
    .line 66
    aget-byte v8, p1, v9

    .line 67
    .line 68
    and-int/lit16 v8, v8, 0xff

    .line 69
    .line 70
    or-int/2addr v7, v8

    .line 71
    shr-int/lit8 v8, v7, 0x12

    .line 72
    .line 73
    and-int/lit8 v8, v8, 0x3f

    .line 74
    .line 75
    aget-char v8, v6, v8

    .line 76
    .line 77
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    shr-int/lit8 v8, v7, 0xc

    .line 81
    .line 82
    and-int/lit8 v8, v8, 0x3f

    .line 83
    .line 84
    aget-char v8, v6, v8

    .line 85
    .line 86
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    shr-int/lit8 v8, v7, 0x6

    .line 90
    .line 91
    and-int/lit8 v8, v8, 0x3f

    .line 92
    .line 93
    aget-char v8, v6, v8

    .line 94
    .line 95
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    and-int/lit8 v7, v7, 0x3f

    .line 99
    .line 100
    aget-char v6, v6, v7

    .line 101
    .line 102
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    add-int/lit8 v5, v5, -0x1

    .line 106
    .line 107
    if-gtz v5, :cond_0

    .line 108
    .line 109
    const-string v5, "\\n"

    .line 110
    .line 111
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_1
    sub-int/2addr p3, v4

    .line 116
    if-lez p3, :cond_5

    .line 117
    .line 118
    add-int/lit8 v0, v4, 0x1

    .line 119
    .line 120
    aget-byte v3, p1, v4

    .line 121
    .line 122
    shl-int/lit8 v3, v3, 0x10

    .line 123
    .line 124
    if-ne p3, v2, :cond_2

    .line 125
    .line 126
    aget-byte p1, p1, v0

    .line 127
    .line 128
    and-int/lit16 p1, p1, 0xff

    .line 129
    .line 130
    shl-int/lit8 p1, p1, 0x8

    .line 131
    .line 132
    or-int/2addr v3, p1

    .line 133
    :cond_2
    shr-int/lit8 p1, v3, 0x12

    .line 134
    .line 135
    and-int/lit8 p1, p1, 0x3f

    .line 136
    .line 137
    aget-char p1, v6, p1

    .line 138
    .line 139
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    shr-int/lit8 p1, v3, 0xc

    .line 143
    .line 144
    and-int/lit8 p1, p1, 0x3f

    .line 145
    .line 146
    aget-char p1, v6, p1

    .line 147
    .line 148
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    iget-boolean p1, p0, Lcom/fasterxml/jackson/core/a;->e:Z

    .line 152
    .line 153
    if-eqz p1, :cond_4

    .line 154
    .line 155
    iget-char p0, p0, Lcom/fasterxml/jackson/core/a;->f:C

    .line 156
    .line 157
    if-ne p3, v2, :cond_3

    .line 158
    .line 159
    shr-int/lit8 p1, v3, 0x6

    .line 160
    .line 161
    and-int/lit8 p1, p1, 0x3f

    .line 162
    .line 163
    aget-char p1, v6, p1

    .line 164
    .line 165
    goto :goto_1

    .line 166
    :cond_3
    move p1, p0

    .line 167
    :goto_1
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_4
    if-ne p3, v2, :cond_5

    .line 175
    .line 176
    shr-int/lit8 p0, v3, 0x6

    .line 177
    .line 178
    and-int/lit8 p0, p0, 0x3f

    .line 179
    .line 180
    aget-char p0, v6, p0

    .line 181
    .line 182
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    :cond_5
    :goto_2
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    invoke-virtual {p2, p0}, Lcom/fasterxml/jackson/core/f;->n(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    return-void

    .line 193
    :pswitch_1
    check-cast p1, Ljava/lang/Number;

    .line 194
    .line 195
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 196
    .line 197
    .line 198
    move-result-wide p0

    .line 199
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    .line 201
    .line 202
    invoke-static {p0, p1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    invoke-virtual {p2, p0}, Lcom/fasterxml/jackson/core/f;->n(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    return-void

    .line 210
    :pswitch_2
    sget-object p0, Lod/v;->WRITE_ENUMS_USING_TO_STRING:Lod/v;

    .line 211
    .line 212
    iget-object v0, p3, Lod/w;->a:Lod/u;

    .line 213
    .line 214
    invoke-virtual {v0, p0}, Lod/u;->j(Lod/v;)Z

    .line 215
    .line 216
    .line 217
    move-result p0

    .line 218
    if-eqz p0, :cond_6

    .line 219
    .line 220
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object p0

    .line 224
    goto :goto_3

    .line 225
    :cond_6
    check-cast p1, Ljava/lang/Enum;

    .line 226
    .line 227
    sget-object p0, Lod/v;->WRITE_ENUMS_USING_INDEX:Lod/v;

    .line 228
    .line 229
    iget-object p3, p3, Lod/w;->a:Lod/u;

    .line 230
    .line 231
    invoke-virtual {p3, p0}, Lod/u;->j(Lod/v;)Z

    .line 232
    .line 233
    .line 234
    move-result p0

    .line 235
    if-eqz p0, :cond_7

    .line 236
    .line 237
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 238
    .line 239
    .line 240
    move-result p0

    .line 241
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object p0

    .line 245
    goto :goto_3

    .line 246
    :cond_7
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object p0

    .line 250
    :goto_3
    invoke-virtual {p2, p0}, Lcom/fasterxml/jackson/core/f;->n(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    return-void

    .line 254
    :pswitch_3
    check-cast p1, Ljava/lang/Class;

    .line 255
    .line 256
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object p0

    .line 260
    invoke-virtual {p2, p0}, Lcom/fasterxml/jackson/core/f;->n(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    return-void

    .line 264
    :pswitch_4
    check-cast p1, Ljava/util/Calendar;

    .line 265
    .line 266
    invoke-virtual {p1}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 267
    .line 268
    .line 269
    move-result-wide p0

    .line 270
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 271
    .line 272
    .line 273
    sget-object v0, Lod/v;->WRITE_DATE_KEYS_AS_TIMESTAMPS:Lod/v;

    .line 274
    .line 275
    iget-object v1, p3, Lod/w;->a:Lod/u;

    .line 276
    .line 277
    invoke-virtual {v1, v0}, Lod/u;->j(Lod/v;)Z

    .line 278
    .line 279
    .line 280
    move-result v0

    .line 281
    if-eqz v0, :cond_8

    .line 282
    .line 283
    invoke-static {p0, p1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object p0

    .line 287
    invoke-virtual {p2, p0}, Lcom/fasterxml/jackson/core/f;->n(Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    return-void

    .line 291
    :cond_8
    invoke-virtual {p3}, Lod/w;->g()Ljava/text/DateFormat;

    .line 292
    .line 293
    .line 294
    move-result-object p3

    .line 295
    new-instance v0, Ljava/util/Date;

    .line 296
    .line 297
    invoke-direct {v0, p0, p1}, Ljava/util/Date;-><init>(J)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {p3, v0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object p0

    .line 304
    invoke-virtual {p2, p0}, Lcom/fasterxml/jackson/core/f;->n(Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    return-void

    .line 308
    :pswitch_5
    check-cast p1, Ljava/util/Date;

    .line 309
    .line 310
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 311
    .line 312
    .line 313
    sget-object p0, Lod/v;->WRITE_DATE_KEYS_AS_TIMESTAMPS:Lod/v;

    .line 314
    .line 315
    iget-object v0, p3, Lod/w;->a:Lod/u;

    .line 316
    .line 317
    invoke-virtual {v0, p0}, Lod/u;->j(Lod/v;)Z

    .line 318
    .line 319
    .line 320
    move-result p0

    .line 321
    if-eqz p0, :cond_9

    .line 322
    .line 323
    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    .line 324
    .line 325
    .line 326
    move-result-wide p0

    .line 327
    invoke-static {p0, p1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object p0

    .line 331
    invoke-virtual {p2, p0}, Lcom/fasterxml/jackson/core/f;->n(Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    return-void

    .line 335
    :cond_9
    invoke-virtual {p3}, Lod/w;->g()Ljava/text/DateFormat;

    .line 336
    .line 337
    .line 338
    move-result-object p0

    .line 339
    invoke-virtual {p0, p1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object p0

    .line 343
    invoke-virtual {p2, p0}, Lcom/fasterxml/jackson/core/f;->n(Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    return-void

    .line 347
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
