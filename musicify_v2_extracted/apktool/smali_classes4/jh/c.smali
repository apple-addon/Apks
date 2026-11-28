.class public final Ljh/c;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:[I

.field public static final b:Ljava/nio/charset/Charset;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x60

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Ljh/c;->a:[I

    .line 9
    .line 10
    sget-object v0, Ljava/nio/charset/StandardCharsets;->ISO_8859_1:Ljava/nio/charset/Charset;

    .line 11
    .line 12
    sput-object v0, Ljh/c;->b:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    return-void

    .line 15
    :array_0
    .array-data 4
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        0x24
        -0x1
        -0x1
        -0x1
        0x25
        0x26
        -0x1
        -0x1
        -0x1
        -0x1
        0x27
        0x28
        -0x1
        0x29
        0x2a
        0x2b
        0x0
        0x1
        0x2
        0x3
        0x4
        0x5
        0x6
        0x7
        0x8
        0x9
        0x2c
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        0xa
        0xb
        0xc
        0xd
        0xe
        0xf
        0x10
        0x11
        0x12
        0x13
        0x14
        0x15
        0x16
        0x17
        0x18
        0x19
        0x1a
        0x1b
        0x1c
        0x1d
        0x1e
        0x1f
        0x20
        0x21
        0x22
        0x23
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
    .end array-data
.end method

.method public static a(Ljava/lang/String;Lih/b;Lfh/a;Ljava/nio/charset/Charset;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LE8/i;
        }
    .end annotation

    .line 1
    sget-object v0, Ljh/c$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    const/4 v2, 0x4

    .line 11
    const/4 v3, 0x0

    .line 12
    if-eq v0, v1, :cond_c

    .line 13
    .line 14
    const/4 v4, -0x1

    .line 15
    const/4 v5, 0x2

    .line 16
    if-eq v0, v5, :cond_6

    .line 17
    .line 18
    const/16 v6, 0x8

    .line 19
    .line 20
    const/4 v7, 0x3

    .line 21
    if-eq v0, v7, :cond_5

    .line 22
    .line 23
    if-ne v0, v2, :cond_4

    .line 24
    .line 25
    sget-object p1, Lfh/e;->b:Ljava/nio/charset/Charset;

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    array-length p1, p0

    .line 32
    rem-int/2addr p1, v5

    .line 33
    if-nez p1, :cond_3

    .line 34
    .line 35
    array-length p1, p0

    .line 36
    sub-int/2addr p1, v1

    .line 37
    :goto_0
    if-ge v3, p1, :cond_f

    .line 38
    .line 39
    aget-byte p3, p0, v3

    .line 40
    .line 41
    and-int/lit16 p3, p3, 0xff

    .line 42
    .line 43
    add-int/lit8 v0, v3, 0x1

    .line 44
    .line 45
    aget-byte v0, p0, v0

    .line 46
    .line 47
    and-int/lit16 v0, v0, 0xff

    .line 48
    .line 49
    shl-int/2addr p3, v6

    .line 50
    or-int/2addr p3, v0

    .line 51
    const v0, 0x8140

    .line 52
    .line 53
    .line 54
    if-lt p3, v0, :cond_0

    .line 55
    .line 56
    const v1, 0x9ffc

    .line 57
    .line 58
    .line 59
    if-gt p3, v1, :cond_0

    .line 60
    .line 61
    :goto_1
    sub-int/2addr p3, v0

    .line 62
    goto :goto_2

    .line 63
    :cond_0
    const v0, 0xe040

    .line 64
    .line 65
    .line 66
    if-lt p3, v0, :cond_1

    .line 67
    .line 68
    const v0, 0xebbf

    .line 69
    .line 70
    .line 71
    if-gt p3, v0, :cond_1

    .line 72
    .line 73
    const v0, 0xc140

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_1
    move p3, v4

    .line 78
    :goto_2
    if-eq p3, v4, :cond_2

    .line 79
    .line 80
    shr-int/lit8 v0, p3, 0x8

    .line 81
    .line 82
    mul-int/lit16 v0, v0, 0xc0

    .line 83
    .line 84
    and-int/lit16 p3, p3, 0xff

    .line 85
    .line 86
    add-int/2addr v0, p3

    .line 87
    const/16 p3, 0xd

    .line 88
    .line 89
    invoke-virtual {p2, v0, p3}, Lfh/a;->b(II)V

    .line 90
    .line 91
    .line 92
    add-int/lit8 v3, v3, 0x2

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_2
    new-instance p0, LE8/i;

    .line 96
    .line 97
    const-string p1, "Invalid byte sequence"

    .line 98
    .line 99
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    throw p0

    .line 103
    :cond_3
    new-instance p0, LE8/i;

    .line 104
    .line 105
    const-string p1, "Kanji byte size not even"

    .line 106
    .line 107
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw p0

    .line 111
    :cond_4
    new-instance p0, LE8/i;

    .line 112
    .line 113
    new-instance p2, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    const-string p3, "Invalid mode: "

    .line 116
    .line 117
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    throw p0

    .line 131
    :cond_5
    invoke-virtual {p0, p3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    array-length p1, p0

    .line 136
    :goto_3
    if-ge v3, p1, :cond_f

    .line 137
    .line 138
    aget-byte p3, p0, v3

    .line 139
    .line 140
    invoke-virtual {p2, p3, v6}, Lfh/a;->b(II)V

    .line 141
    .line 142
    .line 143
    add-int/lit8 v3, v3, 0x1

    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_6
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    :goto_4
    if-ge v3, p1, :cond_f

    .line 151
    .line 152
    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    .line 153
    .line 154
    .line 155
    move-result p3

    .line 156
    sget-object v0, Ljh/c;->a:[I

    .line 157
    .line 158
    const/16 v1, 0x60

    .line 159
    .line 160
    if-ge p3, v1, :cond_7

    .line 161
    .line 162
    aget p3, v0, p3

    .line 163
    .line 164
    goto :goto_5

    .line 165
    :cond_7
    move p3, v4

    .line 166
    :goto_5
    if-eq p3, v4, :cond_b

    .line 167
    .line 168
    add-int/lit8 v2, v3, 0x1

    .line 169
    .line 170
    if-ge v2, p1, :cond_a

    .line 171
    .line 172
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 173
    .line 174
    .line 175
    move-result v2

    .line 176
    if-ge v2, v1, :cond_8

    .line 177
    .line 178
    aget v0, v0, v2

    .line 179
    .line 180
    goto :goto_6

    .line 181
    :cond_8
    move v0, v4

    .line 182
    :goto_6
    if-eq v0, v4, :cond_9

    .line 183
    .line 184
    mul-int/lit8 p3, p3, 0x2d

    .line 185
    .line 186
    add-int/2addr p3, v0

    .line 187
    const/16 v0, 0xb

    .line 188
    .line 189
    invoke-virtual {p2, p3, v0}, Lfh/a;->b(II)V

    .line 190
    .line 191
    .line 192
    add-int/lit8 v3, v3, 0x2

    .line 193
    .line 194
    goto :goto_4

    .line 195
    :cond_9
    new-instance p0, LE8/i;

    .line 196
    .line 197
    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    .line 198
    .line 199
    .line 200
    throw p0

    .line 201
    :cond_a
    const/4 v0, 0x6

    .line 202
    invoke-virtual {p2, p3, v0}, Lfh/a;->b(II)V

    .line 203
    .line 204
    .line 205
    move v3, v2

    .line 206
    goto :goto_4

    .line 207
    :cond_b
    new-instance p0, LE8/i;

    .line 208
    .line 209
    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    .line 210
    .line 211
    .line 212
    throw p0

    .line 213
    :cond_c
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 214
    .line 215
    .line 216
    move-result p1

    .line 217
    :goto_7
    if-ge v3, p1, :cond_f

    .line 218
    .line 219
    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    .line 220
    .line 221
    .line 222
    move-result p3

    .line 223
    add-int/lit8 p3, p3, -0x30

    .line 224
    .line 225
    add-int/lit8 v0, v3, 0x2

    .line 226
    .line 227
    if-ge v0, p1, :cond_d

    .line 228
    .line 229
    add-int/lit8 v1, v3, 0x1

    .line 230
    .line 231
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 232
    .line 233
    .line 234
    move-result v1

    .line 235
    add-int/lit8 v1, v1, -0x30

    .line 236
    .line 237
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 238
    .line 239
    .line 240
    move-result v0

    .line 241
    add-int/lit8 v0, v0, -0x30

    .line 242
    .line 243
    mul-int/lit8 p3, p3, 0x64

    .line 244
    .line 245
    const/16 v4, 0xa

    .line 246
    .line 247
    mul-int/2addr v1, v4

    .line 248
    add-int/2addr v1, p3

    .line 249
    add-int/2addr v1, v0

    .line 250
    invoke-virtual {p2, v1, v4}, Lfh/a;->b(II)V

    .line 251
    .line 252
    .line 253
    add-int/lit8 v3, v3, 0x3

    .line 254
    .line 255
    goto :goto_7

    .line 256
    :cond_d
    add-int/lit8 v3, v3, 0x1

    .line 257
    .line 258
    if-ge v3, p1, :cond_e

    .line 259
    .line 260
    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    .line 261
    .line 262
    .line 263
    move-result v1

    .line 264
    add-int/lit8 v1, v1, -0x30

    .line 265
    .line 266
    mul-int/lit8 p3, p3, 0xa

    .line 267
    .line 268
    add-int/2addr p3, v1

    .line 269
    const/4 v1, 0x7

    .line 270
    invoke-virtual {p2, p3, v1}, Lfh/a;->b(II)V

    .line 271
    .line 272
    .line 273
    move v3, v0

    .line 274
    goto :goto_7

    .line 275
    :cond_e
    invoke-virtual {p2, p3, v2}, Lfh/a;->b(II)V

    .line 276
    .line 277
    .line 278
    goto :goto_7

    .line 279
    :cond_f
    return-void
.end method

.method public static b(Ljava/lang/String;)Z
    .locals 5

    .line 1
    sget-object v0, Lfh/e;->b:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    array-length v0, p0

    .line 8
    rem-int/lit8 v1, v0, 0x2

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    return v2

    .line 14
    :cond_0
    move v1, v2

    .line 15
    :goto_0
    if-ge v1, v0, :cond_4

    .line 16
    .line 17
    aget-byte v3, p0, v1

    .line 18
    .line 19
    and-int/lit16 v3, v3, 0xff

    .line 20
    .line 21
    const/16 v4, 0x81

    .line 22
    .line 23
    if-lt v3, v4, :cond_1

    .line 24
    .line 25
    const/16 v4, 0x9f

    .line 26
    .line 27
    if-le v3, v4, :cond_2

    .line 28
    .line 29
    :cond_1
    const/16 v4, 0xe0

    .line 30
    .line 31
    if-lt v3, v4, :cond_3

    .line 32
    .line 33
    const/16 v4, 0xeb

    .line 34
    .line 35
    if-le v3, v4, :cond_2

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_2
    add-int/lit8 v1, v1, 0x2

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_3
    :goto_1
    return v2

    .line 42
    :cond_4
    const/4 p0, 0x1

    .line 43
    return p0
.end method

.method public static c(ILih/c;Lih/a;)Z
    .locals 6

    .line 1
    iget v0, p1, Lih/c;->c:I

    .line 2
    .line 3
    iget-object p1, p1, Lih/c;->b:[Lih/c$b;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    aget-object p1, p1, p2

    .line 10
    .line 11
    iget-object p2, p1, Lih/c$b;->b:[Lih/c$a;

    .line 12
    .line 13
    array-length v1, p2

    .line 14
    const/4 v2, 0x0

    .line 15
    move v3, v2

    .line 16
    move v4, v3

    .line 17
    :goto_0
    if-ge v3, v1, :cond_0

    .line 18
    .line 19
    aget-object v5, p2, v3

    .line 20
    .line 21
    iget v5, v5, Lih/c$a;->a:I

    .line 22
    .line 23
    add-int/2addr v4, v5

    .line 24
    add-int/lit8 v3, v3, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget p1, p1, Lih/c$b;->a:I

    .line 28
    .line 29
    mul-int/2addr v4, p1

    .line 30
    sub-int/2addr v0, v4

    .line 31
    add-int/lit8 p0, p0, 0x7

    .line 32
    .line 33
    div-int/lit8 p0, p0, 0x8

    .line 34
    .line 35
    if-lt v0, p0, :cond_1

    .line 36
    .line 37
    const/4 p0, 0x1

    .line 38
    return p0

    .line 39
    :cond_1
    return v2
.end method
