.class public final Ll0/E0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/CharSequence;


# instance fields
.field public a:Ljava/lang/CharSequence;

.field public b:Ll0/H;

.field public c:I

.field public d:I


# direct methods
.method public static synthetic b(Ll0/E0;IILjava/lang/CharSequence;)V
    .locals 1

    .line 1
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1, p2, v0, p3}, Ll0/E0;->a(IIILjava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(IIILjava/lang/CharSequence;)V
    .locals 7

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
    const-string v1, "start="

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
    const-string v1, " > end="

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
    invoke-static {v0}, LR/d;->a(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    if-ltz p3, :cond_1

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    const-string v1, "textStart=0 > textEnd="

    .line 35
    .line 36
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0}, LR/d;->a(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    :goto_1
    if-ltz p1, :cond_2

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    const-string v1, "start must be non-negative, but was "

    .line 55
    .line 56
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-static {v0}, LR/d;->a(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :goto_2
    iget-object v0, p0, Ll0/E0;->b:Ll0/H;

    .line 70
    .line 71
    const/4 v1, 0x0

    .line 72
    if-nez v0, :cond_3

    .line 73
    .line 74
    add-int/lit16 v0, p3, 0x80

    .line 75
    .line 76
    const/16 v2, 0xff

    .line 77
    .line 78
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    new-array v2, v0, [C

    .line 83
    .line 84
    const/16 v3, 0x40

    .line 85
    .line 86
    invoke-static {p1, v3}, Ljava/lang/Math;->min(II)I

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    iget-object v5, p0, Ll0/E0;->a:Ljava/lang/CharSequence;

    .line 91
    .line 92
    invoke-interface {v5}, Ljava/lang/CharSequence;->length()I

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    sub-int/2addr v5, p2

    .line 97
    invoke-static {v5, v3}, Ljava/lang/Math;->min(II)I

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    iget-object v5, p0, Ll0/E0;->a:Ljava/lang/CharSequence;

    .line 102
    .line 103
    sub-int v6, p1, v4

    .line 104
    .line 105
    invoke-static {v5, v2, v1, v6, p1}, LIj/b;->h(Ljava/lang/CharSequence;[CIII)V

    .line 106
    .line 107
    .line 108
    iget-object p1, p0, Ll0/E0;->a:Ljava/lang/CharSequence;

    .line 109
    .line 110
    sub-int v5, v0, v3

    .line 111
    .line 112
    add-int/2addr v3, p2

    .line 113
    invoke-static {p1, v2, v5, p2, v3}, LIj/b;->h(Ljava/lang/CharSequence;[CIII)V

    .line 114
    .line 115
    .line 116
    invoke-static {p4, v2, v4, v1, p3}, LIj/b;->h(Ljava/lang/CharSequence;[CIII)V

    .line 117
    .line 118
    .line 119
    new-instance p1, Ll0/H;

    .line 120
    .line 121
    add-int/2addr v4, p3

    .line 122
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 123
    .line 124
    .line 125
    iput v0, p1, Ll0/H;->a:I

    .line 126
    .line 127
    iput-object v2, p1, Ll0/H;->b:[C

    .line 128
    .line 129
    iput v4, p1, Ll0/H;->c:I

    .line 130
    .line 131
    iput v5, p1, Ll0/H;->d:I

    .line 132
    .line 133
    iput-object p1, p0, Ll0/E0;->b:Ll0/H;

    .line 134
    .line 135
    iput v6, p0, Ll0/E0;->c:I

    .line 136
    .line 137
    iput v3, p0, Ll0/E0;->d:I

    .line 138
    .line 139
    return-void

    .line 140
    :cond_3
    iget v2, p0, Ll0/E0;->c:I

    .line 141
    .line 142
    sub-int v3, p1, v2

    .line 143
    .line 144
    sub-int v2, p2, v2

    .line 145
    .line 146
    if-ltz v3, :cond_9

    .line 147
    .line 148
    iget v4, v0, Ll0/H;->a:I

    .line 149
    .line 150
    invoke-virtual {v0}, Ll0/H;->a()I

    .line 151
    .line 152
    .line 153
    move-result v5

    .line 154
    sub-int/2addr v4, v5

    .line 155
    if-le v2, v4, :cond_4

    .line 156
    .line 157
    goto/16 :goto_6

    .line 158
    .line 159
    :cond_4
    sub-int p0, v2, v3

    .line 160
    .line 161
    sub-int p0, p3, p0

    .line 162
    .line 163
    invoke-virtual {v0}, Ll0/H;->a()I

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    if-gt p0, p1, :cond_5

    .line 168
    .line 169
    goto :goto_4

    .line 170
    :cond_5
    invoke-virtual {v0}, Ll0/H;->a()I

    .line 171
    .line 172
    .line 173
    move-result p1

    .line 174
    sub-int/2addr p0, p1

    .line 175
    iget p1, v0, Ll0/H;->a:I

    .line 176
    .line 177
    :goto_3
    mul-int/lit8 p1, p1, 0x2

    .line 178
    .line 179
    iget p2, v0, Ll0/H;->a:I

    .line 180
    .line 181
    sub-int p2, p1, p2

    .line 182
    .line 183
    if-ge p2, p0, :cond_6

    .line 184
    .line 185
    goto :goto_3

    .line 186
    :cond_6
    new-array p0, p1, [C

    .line 187
    .line 188
    iget-object p2, v0, Ll0/H;->b:[C

    .line 189
    .line 190
    iget v4, v0, Ll0/H;->c:I

    .line 191
    .line 192
    invoke-static {p2, p0, v1, v1, v4}, Lla/f0;->i([C[CIII)V

    .line 193
    .line 194
    .line 195
    iget p2, v0, Ll0/H;->a:I

    .line 196
    .line 197
    iget v4, v0, Ll0/H;->d:I

    .line 198
    .line 199
    sub-int/2addr p2, v4

    .line 200
    sub-int v5, p1, p2

    .line 201
    .line 202
    iget-object v6, v0, Ll0/H;->b:[C

    .line 203
    .line 204
    add-int/2addr p2, v4

    .line 205
    invoke-static {v6, p0, v5, v4, p2}, Lla/f0;->i([C[CIII)V

    .line 206
    .line 207
    .line 208
    iput-object p0, v0, Ll0/H;->b:[C

    .line 209
    .line 210
    iput p1, v0, Ll0/H;->a:I

    .line 211
    .line 212
    iput v5, v0, Ll0/H;->d:I

    .line 213
    .line 214
    :goto_4
    iget p0, v0, Ll0/H;->c:I

    .line 215
    .line 216
    if-ge v3, p0, :cond_7

    .line 217
    .line 218
    if-gt v2, p0, :cond_7

    .line 219
    .line 220
    sub-int p1, p0, v2

    .line 221
    .line 222
    iget-object p2, v0, Ll0/H;->b:[C

    .line 223
    .line 224
    iget v4, v0, Ll0/H;->d:I

    .line 225
    .line 226
    sub-int/2addr v4, p1

    .line 227
    invoke-static {p2, p2, v4, v2, p0}, Lla/f0;->i([C[CIII)V

    .line 228
    .line 229
    .line 230
    iput v3, v0, Ll0/H;->c:I

    .line 231
    .line 232
    iget p0, v0, Ll0/H;->d:I

    .line 233
    .line 234
    sub-int/2addr p0, p1

    .line 235
    iput p0, v0, Ll0/H;->d:I

    .line 236
    .line 237
    goto :goto_5

    .line 238
    :cond_7
    if-ge v3, p0, :cond_8

    .line 239
    .line 240
    if-lt v2, p0, :cond_8

    .line 241
    .line 242
    invoke-virtual {v0}, Ll0/H;->a()I

    .line 243
    .line 244
    .line 245
    move-result p0

    .line 246
    add-int/2addr p0, v2

    .line 247
    iput p0, v0, Ll0/H;->d:I

    .line 248
    .line 249
    iput v3, v0, Ll0/H;->c:I

    .line 250
    .line 251
    goto :goto_5

    .line 252
    :cond_8
    invoke-virtual {v0}, Ll0/H;->a()I

    .line 253
    .line 254
    .line 255
    move-result p0

    .line 256
    add-int/2addr p0, v3

    .line 257
    invoke-virtual {v0}, Ll0/H;->a()I

    .line 258
    .line 259
    .line 260
    move-result p1

    .line 261
    add-int/2addr p1, v2

    .line 262
    iget p2, v0, Ll0/H;->d:I

    .line 263
    .line 264
    sub-int v2, p0, p2

    .line 265
    .line 266
    iget-object v3, v0, Ll0/H;->b:[C

    .line 267
    .line 268
    iget v4, v0, Ll0/H;->c:I

    .line 269
    .line 270
    invoke-static {v3, v3, v4, p2, p0}, Lla/f0;->i([C[CIII)V

    .line 271
    .line 272
    .line 273
    iget p0, v0, Ll0/H;->c:I

    .line 274
    .line 275
    add-int/2addr p0, v2

    .line 276
    iput p0, v0, Ll0/H;->c:I

    .line 277
    .line 278
    iput p1, v0, Ll0/H;->d:I

    .line 279
    .line 280
    :goto_5
    iget-object p0, v0, Ll0/H;->b:[C

    .line 281
    .line 282
    iget p1, v0, Ll0/H;->c:I

    .line 283
    .line 284
    invoke-static {p4, p0, p1, v1, p3}, LIj/b;->h(Ljava/lang/CharSequence;[CIII)V

    .line 285
    .line 286
    .line 287
    iget p0, v0, Ll0/H;->c:I

    .line 288
    .line 289
    add-int/2addr p0, p3

    .line 290
    iput p0, v0, Ll0/H;->c:I

    .line 291
    .line 292
    return-void

    .line 293
    :cond_9
    :goto_6
    invoke-virtual {p0}, Ll0/E0;->toString()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    iput-object v0, p0, Ll0/E0;->a:Ljava/lang/CharSequence;

    .line 298
    .line 299
    const/4 v0, 0x0

    .line 300
    iput-object v0, p0, Ll0/E0;->b:Ll0/H;

    .line 301
    .line 302
    const/4 v0, -0x1

    .line 303
    iput v0, p0, Ll0/E0;->c:I

    .line 304
    .line 305
    iput v0, p0, Ll0/E0;->d:I

    .line 306
    .line 307
    invoke-virtual {p0, p1, p2, p3, p4}, Ll0/E0;->a(IIILjava/lang/CharSequence;)V

    .line 308
    .line 309
    .line 310
    return-void
.end method

.method public final charAt(I)C
    .locals 4

    .line 1
    iget-object v0, p0, Ll0/E0;->b:Ll0/H;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Ll0/E0;->a:Ljava/lang/CharSequence;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/lang/CharSequence;->charAt(I)C

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    iget v1, p0, Ll0/E0;->c:I

    .line 13
    .line 14
    if-ge p1, v1, :cond_1

    .line 15
    .line 16
    iget-object p0, p0, Ll0/E0;->a:Ljava/lang/CharSequence;

    .line 17
    .line 18
    invoke-interface {p0, p1}, Ljava/lang/CharSequence;->charAt(I)C

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0

    .line 23
    :cond_1
    iget v1, v0, Ll0/H;->a:I

    .line 24
    .line 25
    invoke-virtual {v0}, Ll0/H;->a()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    sub-int/2addr v1, v2

    .line 30
    iget v2, p0, Ll0/E0;->c:I

    .line 31
    .line 32
    add-int v3, v1, v2

    .line 33
    .line 34
    if-ge p1, v3, :cond_3

    .line 35
    .line 36
    sub-int/2addr p1, v2

    .line 37
    iget p0, v0, Ll0/H;->c:I

    .line 38
    .line 39
    if-ge p1, p0, :cond_2

    .line 40
    .line 41
    iget-object p0, v0, Ll0/H;->b:[C

    .line 42
    .line 43
    aget-char p0, p0, p1

    .line 44
    .line 45
    return p0

    .line 46
    :cond_2
    iget-object v1, v0, Ll0/H;->b:[C

    .line 47
    .line 48
    sub-int/2addr p1, p0

    .line 49
    iget p0, v0, Ll0/H;->d:I

    .line 50
    .line 51
    add-int/2addr p1, p0

    .line 52
    aget-char p0, v1, p1

    .line 53
    .line 54
    return p0

    .line 55
    :cond_3
    iget-object v0, p0, Ll0/E0;->a:Ljava/lang/CharSequence;

    .line 56
    .line 57
    iget p0, p0, Ll0/E0;->d:I

    .line 58
    .line 59
    sub-int/2addr v1, p0

    .line 60
    add-int/2addr v1, v2

    .line 61
    sub-int/2addr p1, v1

    .line 62
    invoke-interface {v0, p1}, Ljava/lang/CharSequence;->charAt(I)C

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    return p0
.end method

.method public final length()I
    .locals 3

    .line 1
    iget-object v0, p0, Ll0/E0;->b:Ll0/H;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Ll0/E0;->a:Ljava/lang/CharSequence;

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    iget-object v1, p0, Ll0/E0;->a:Ljava/lang/CharSequence;

    .line 13
    .line 14
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    iget v2, p0, Ll0/E0;->d:I

    .line 19
    .line 20
    iget p0, p0, Ll0/E0;->c:I

    .line 21
    .line 22
    sub-int/2addr v2, p0

    .line 23
    sub-int/2addr v1, v2

    .line 24
    iget p0, v0, Ll0/H;->a:I

    .line 25
    .line 26
    invoke-virtual {v0}, Ll0/H;->a()I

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

.method public final subSequence(II)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ll0/E0;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1, p2}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Ll0/E0;->b:Ll0/H;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Ll0/E0;->a:Ljava/lang/CharSequence;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    iget-object v2, p0, Ll0/E0;->a:Ljava/lang/CharSequence;

    .line 18
    .line 19
    iget v3, p0, Ll0/E0;->c:I

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    invoke-virtual {v1, v2, v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v2, v0, Ll0/H;->b:[C

    .line 26
    .line 27
    iget v3, v0, Ll0/H;->c:I

    .line 28
    .line 29
    invoke-virtual {v1, v2, v4, v3}, Ljava/lang/StringBuilder;->append([CII)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    iget-object v2, v0, Ll0/H;->b:[C

    .line 33
    .line 34
    iget v3, v0, Ll0/H;->d:I

    .line 35
    .line 36
    iget v0, v0, Ll0/H;->a:I

    .line 37
    .line 38
    sub-int/2addr v0, v3

    .line 39
    invoke-virtual {v1, v2, v3, v0}, Ljava/lang/StringBuilder;->append([CII)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Ll0/E0;->a:Ljava/lang/CharSequence;

    .line 43
    .line 44
    iget p0, p0, Ll0/E0;->d:I

    .line 45
    .line 46
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    invoke-virtual {v1, v0, p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0
.end method
