.class public final LE1/C;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:Ljava/lang/String;

.field public b:LE1/o;

.field public c:I

.field public d:I


# virtual methods
.method public final a()I
    .locals 3

    .line 1
    iget-object v0, p0, LE1/C;->b:LE1/o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, LE1/C;->a:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    iget-object v1, p0, LE1/C;->a:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    iget v2, p0, LE1/C;->d:I

    .line 19
    .line 20
    iget p0, p0, LE1/C;->c:I

    .line 21
    .line 22
    sub-int/2addr v2, p0

    .line 23
    sub-int/2addr v1, v2

    .line 24
    iget p0, v0, LE1/o;->a:I

    .line 25
    .line 26
    invoke-virtual {v0}, LE1/o;->a()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    sub-int/2addr p0, v0

    .line 31
    add-int/2addr p0, v1

    .line 32
    return p0
.end method

.method public final b(IILjava/lang/String;)V
    .locals 8

    .line 1
    if-gt p1, p2, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    const-string v1, "start index must be less than or equal to end index: "

    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string v1, " > "

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, LF1/a;->a(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    if-ltz p1, :cond_1

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    const-string v1, "start must be non-negative, but was "

    .line 35
    .line 36
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0}, LF1/a;->a(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    :goto_1
    iget-object v0, p0, LE1/C;->b:LE1/o;

    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    if-nez v0, :cond_2

    .line 53
    .line 54
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    add-int/lit16 v0, v0, 0x80

    .line 59
    .line 60
    const/16 v2, 0xff

    .line 61
    .line 62
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    new-array v2, v0, [C

    .line 67
    .line 68
    const/16 v3, 0x40

    .line 69
    .line 70
    invoke-static {p1, v3}, Ljava/lang/Math;->min(II)I

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    iget-object v5, p0, LE1/C;->a:Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    sub-int/2addr v5, p2

    .line 81
    invoke-static {v5, v3}, Ljava/lang/Math;->min(II)I

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    iget-object v5, p0, LE1/C;->a:Ljava/lang/String;

    .line 86
    .line 87
    sub-int v6, p1, v4

    .line 88
    .line 89
    const-string v7, "null cannot be cast to non-null type java.lang.String"

    .line 90
    .line 91
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v5, v6, p1, v2, v1}, Ljava/lang/String;->getChars(II[CI)V

    .line 95
    .line 96
    .line 97
    iget-object p1, p0, LE1/C;->a:Ljava/lang/String;

    .line 98
    .line 99
    sub-int v5, v0, v3

    .line 100
    .line 101
    add-int/2addr v3, p2

    .line 102
    invoke-static {p1, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1, p2, v3, v2, v5}, Ljava/lang/String;->getChars(II[CI)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    invoke-virtual {p3, v1, p1, v2, v4}, Ljava/lang/String;->getChars(II[CI)V

    .line 113
    .line 114
    .line 115
    new-instance p1, LE1/o;

    .line 116
    .line 117
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 118
    .line 119
    .line 120
    move-result p2

    .line 121
    add-int/2addr p2, v4

    .line 122
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 123
    .line 124
    .line 125
    iput v0, p1, LE1/o;->a:I

    .line 126
    .line 127
    iput-object v2, p1, LE1/o;->b:[C

    .line 128
    .line 129
    iput p2, p1, LE1/o;->c:I

    .line 130
    .line 131
    iput v5, p1, LE1/o;->d:I

    .line 132
    .line 133
    iput-object p1, p0, LE1/C;->b:LE1/o;

    .line 134
    .line 135
    iput v6, p0, LE1/C;->c:I

    .line 136
    .line 137
    iput v3, p0, LE1/C;->d:I

    .line 138
    .line 139
    return-void

    .line 140
    :cond_2
    iget v2, p0, LE1/C;->c:I

    .line 141
    .line 142
    sub-int v3, p1, v2

    .line 143
    .line 144
    sub-int v2, p2, v2

    .line 145
    .line 146
    if-ltz v3, :cond_8

    .line 147
    .line 148
    iget v4, v0, LE1/o;->a:I

    .line 149
    .line 150
    invoke-virtual {v0}, LE1/o;->a()I

    .line 151
    .line 152
    .line 153
    move-result v5

    .line 154
    sub-int/2addr v4, v5

    .line 155
    if-le v2, v4, :cond_3

    .line 156
    .line 157
    goto/16 :goto_5

    .line 158
    .line 159
    :cond_3
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 160
    .line 161
    .line 162
    move-result p0

    .line 163
    sub-int p1, v2, v3

    .line 164
    .line 165
    sub-int/2addr p0, p1

    .line 166
    invoke-virtual {v0}, LE1/o;->a()I

    .line 167
    .line 168
    .line 169
    move-result p1

    .line 170
    if-gt p0, p1, :cond_4

    .line 171
    .line 172
    goto :goto_3

    .line 173
    :cond_4
    invoke-virtual {v0}, LE1/o;->a()I

    .line 174
    .line 175
    .line 176
    move-result p1

    .line 177
    sub-int/2addr p0, p1

    .line 178
    iget p1, v0, LE1/o;->a:I

    .line 179
    .line 180
    :goto_2
    mul-int/lit8 p1, p1, 0x2

    .line 181
    .line 182
    iget p2, v0, LE1/o;->a:I

    .line 183
    .line 184
    sub-int p2, p1, p2

    .line 185
    .line 186
    if-ge p2, p0, :cond_5

    .line 187
    .line 188
    goto :goto_2

    .line 189
    :cond_5
    new-array p0, p1, [C

    .line 190
    .line 191
    iget-object p2, v0, LE1/o;->b:[C

    .line 192
    .line 193
    iget v4, v0, LE1/o;->c:I

    .line 194
    .line 195
    invoke-static {p2, p0, v1, v1, v4}, Lla/f0;->i([C[CIII)V

    .line 196
    .line 197
    .line 198
    iget p2, v0, LE1/o;->a:I

    .line 199
    .line 200
    iget v4, v0, LE1/o;->d:I

    .line 201
    .line 202
    sub-int/2addr p2, v4

    .line 203
    sub-int v5, p1, p2

    .line 204
    .line 205
    iget-object v6, v0, LE1/o;->b:[C

    .line 206
    .line 207
    add-int/2addr p2, v4

    .line 208
    invoke-static {v6, p0, v5, v4, p2}, Lla/f0;->i([C[CIII)V

    .line 209
    .line 210
    .line 211
    iput-object p0, v0, LE1/o;->b:[C

    .line 212
    .line 213
    iput p1, v0, LE1/o;->a:I

    .line 214
    .line 215
    iput v5, v0, LE1/o;->d:I

    .line 216
    .line 217
    :goto_3
    iget p0, v0, LE1/o;->c:I

    .line 218
    .line 219
    if-ge v3, p0, :cond_6

    .line 220
    .line 221
    if-gt v2, p0, :cond_6

    .line 222
    .line 223
    sub-int p1, p0, v2

    .line 224
    .line 225
    iget-object p2, v0, LE1/o;->b:[C

    .line 226
    .line 227
    iget v4, v0, LE1/o;->d:I

    .line 228
    .line 229
    sub-int/2addr v4, p1

    .line 230
    invoke-static {p2, p2, v4, v2, p0}, Lla/f0;->i([C[CIII)V

    .line 231
    .line 232
    .line 233
    iput v3, v0, LE1/o;->c:I

    .line 234
    .line 235
    iget p0, v0, LE1/o;->d:I

    .line 236
    .line 237
    sub-int/2addr p0, p1

    .line 238
    iput p0, v0, LE1/o;->d:I

    .line 239
    .line 240
    goto :goto_4

    .line 241
    :cond_6
    if-ge v3, p0, :cond_7

    .line 242
    .line 243
    if-lt v2, p0, :cond_7

    .line 244
    .line 245
    invoke-virtual {v0}, LE1/o;->a()I

    .line 246
    .line 247
    .line 248
    move-result p0

    .line 249
    add-int/2addr p0, v2

    .line 250
    iput p0, v0, LE1/o;->d:I

    .line 251
    .line 252
    iput v3, v0, LE1/o;->c:I

    .line 253
    .line 254
    goto :goto_4

    .line 255
    :cond_7
    invoke-virtual {v0}, LE1/o;->a()I

    .line 256
    .line 257
    .line 258
    move-result p0

    .line 259
    add-int/2addr p0, v3

    .line 260
    invoke-virtual {v0}, LE1/o;->a()I

    .line 261
    .line 262
    .line 263
    move-result p1

    .line 264
    add-int/2addr p1, v2

    .line 265
    iget p2, v0, LE1/o;->d:I

    .line 266
    .line 267
    sub-int v2, p0, p2

    .line 268
    .line 269
    iget-object v3, v0, LE1/o;->b:[C

    .line 270
    .line 271
    iget v4, v0, LE1/o;->c:I

    .line 272
    .line 273
    invoke-static {v3, v3, v4, p2, p0}, Lla/f0;->i([C[CIII)V

    .line 274
    .line 275
    .line 276
    iget p0, v0, LE1/o;->c:I

    .line 277
    .line 278
    add-int/2addr p0, v2

    .line 279
    iput p0, v0, LE1/o;->c:I

    .line 280
    .line 281
    iput p1, v0, LE1/o;->d:I

    .line 282
    .line 283
    :goto_4
    iget-object p0, v0, LE1/o;->b:[C

    .line 284
    .line 285
    iget p1, v0, LE1/o;->c:I

    .line 286
    .line 287
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 288
    .line 289
    .line 290
    move-result p2

    .line 291
    invoke-virtual {p3, v1, p2, p0, p1}, Ljava/lang/String;->getChars(II[CI)V

    .line 292
    .line 293
    .line 294
    iget p0, v0, LE1/o;->c:I

    .line 295
    .line 296
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 297
    .line 298
    .line 299
    move-result p1

    .line 300
    add-int/2addr p1, p0

    .line 301
    iput p1, v0, LE1/o;->c:I

    .line 302
    .line 303
    return-void

    .line 304
    :cond_8
    :goto_5
    invoke-virtual {p0}, LE1/C;->toString()Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    iput-object v0, p0, LE1/C;->a:Ljava/lang/String;

    .line 309
    .line 310
    const/4 v0, 0x0

    .line 311
    iput-object v0, p0, LE1/C;->b:LE1/o;

    .line 312
    .line 313
    const/4 v0, -0x1

    .line 314
    iput v0, p0, LE1/C;->c:I

    .line 315
    .line 316
    iput v0, p0, LE1/C;->d:I

    .line 317
    .line 318
    invoke-virtual {p0, p1, p2, p3}, LE1/C;->b(IILjava/lang/String;)V

    .line 319
    .line 320
    .line 321
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, LE1/C;->b:LE1/o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, LE1/C;->a:Ljava/lang/String;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    iget-object v2, p0, LE1/C;->a:Ljava/lang/String;

    .line 14
    .line 15
    iget v3, p0, LE1/C;->c:I

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    invoke-virtual {v1, v2, v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v2, v0, LE1/o;->b:[C

    .line 22
    .line 23
    iget v3, v0, LE1/o;->c:I

    .line 24
    .line 25
    invoke-virtual {v1, v2, v4, v3}, Ljava/lang/StringBuilder;->append([CII)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v2, v0, LE1/o;->b:[C

    .line 29
    .line 30
    iget v3, v0, LE1/o;->d:I

    .line 31
    .line 32
    iget v0, v0, LE1/o;->a:I

    .line 33
    .line 34
    sub-int/2addr v0, v3

    .line 35
    invoke-virtual {v1, v2, v3, v0}, Ljava/lang/StringBuilder;->append([CII)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, LE1/C;->a:Ljava/lang/String;

    .line 39
    .line 40
    iget p0, p0, LE1/C;->d:I

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    invoke-virtual {v1, v0, p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0
.end method
