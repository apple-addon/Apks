.class public final Lcom/maxmpz/utils/Utils;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static A(Ljava/lang/StringBuilder;IZ)V
    .locals 0

    .line 1
    add-int/lit16 p1, p1, 0x1f4

    .line 2
    .line 3
    div-int/lit16 p1, p1, 0x3e8

    .line 4
    .line 5
    invoke-static {p0, p1, p2}, Lcom/maxmpz/utils/Utils;->х(Ljava/lang/StringBuilder;IZ)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static B(F)F
    .locals 2

    .line 1
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f7fffff    # Float.MAX_VALUE

    .line 6
    .line 7
    .line 8
    cmpg-float v0, v0, v1

    .line 9
    .line 10
    if-gtz v0, :cond_0

    .line 11
    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public static H(FFF)F
    .locals 2

    .line 1
    sub-float/2addr p2, p1

    .line 2
    const/4 v0, 0x0

    .line 3
    cmpl-float v1, p2, v0

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    sub-float/2addr p0, p1

    .line 8
    div-float/2addr p0, p2

    .line 9
    return p0

    .line 10
    :cond_0
    return v0
.end method

.method public static K(DDD)D
    .locals 3

    .line 1
    sub-double/2addr p4, p2

    .line 2
    const-wide/16 v0, 0x0

    .line 3
    .line 4
    cmpl-double v2, p4, v0

    .line 5
    .line 6
    if-eqz v2, :cond_0

    .line 7
    .line 8
    sub-double/2addr p0, p2

    .line 9
    div-double/2addr p0, p4

    .line 10
    return-wide p0

    .line 11
    :cond_0
    return-wide v0
.end method

.method public static O(Ljava/lang/String;)Ljava/lang/String;
    .locals 15

    .line 1
    const/16 v0, 0x26

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(I)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, -0x1

    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    array-length v3, v2

    .line 16
    new-array v3, v3, [C

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    invoke-static {v2, v4, v3, v4, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 20
    .line 21
    .line 22
    move v5, v1

    .line 23
    :goto_0
    array-length v6, v2

    .line 24
    if-ge v1, v6, :cond_10

    .line 25
    .line 26
    aget-char v6, v2, v1

    .line 27
    .line 28
    if-eq v6, v0, :cond_1

    .line 29
    .line 30
    add-int/lit8 v7, v5, 0x1

    .line 31
    .line 32
    add-int/lit8 v1, v1, 0x1

    .line 33
    .line 34
    aput-char v6, v3, v5

    .line 35
    .line 36
    move v5, v7

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    add-int/lit8 v6, v1, 0x1

    .line 39
    .line 40
    array-length v7, v2

    .line 41
    const/16 v8, 0x23

    .line 42
    .line 43
    const/4 v9, 0x1

    .line 44
    if-ge v6, v7, :cond_2

    .line 45
    .line 46
    aget-char v7, v2, v6

    .line 47
    .line 48
    if-ne v7, v8, :cond_2

    .line 49
    .line 50
    add-int/lit8 v7, v1, 0x2

    .line 51
    .line 52
    const/4 v10, 0x1

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    move v7, v6

    .line 55
    const/4 v10, 0x0

    .line 56
    :goto_1
    array-length v11, v2

    .line 57
    if-ge v7, v11, :cond_4

    .line 58
    .line 59
    aget-char v11, v2, v7

    .line 60
    .line 61
    const/16 v12, 0x78

    .line 62
    .line 63
    if-eq v11, v12, :cond_3

    .line 64
    .line 65
    const/16 v12, 0x58

    .line 66
    .line 67
    if-ne v11, v12, :cond_4

    .line 68
    .line 69
    :cond_3
    add-int/lit8 v7, v7, 0x1

    .line 70
    .line 71
    const/4 v11, 0x1

    .line 72
    goto :goto_2

    .line 73
    :cond_4
    const/4 v11, 0x0

    .line 74
    :goto_2
    array-length v12, v2

    .line 75
    if-ge v7, v12, :cond_9

    .line 76
    .line 77
    aget-char v12, v2, v7

    .line 78
    .line 79
    invoke-static {v12}, Ljava/lang/Character;->isDigit(C)Z

    .line 80
    .line 81
    .line 82
    move-result v13

    .line 83
    if-eqz v10, :cond_7

    .line 84
    .line 85
    if-nez v11, :cond_5

    .line 86
    .line 87
    if-nez v13, :cond_5

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_5
    if-eqz v11, :cond_7

    .line 91
    .line 92
    if-nez v13, :cond_7

    .line 93
    .line 94
    const/16 v14, 0x61

    .line 95
    .line 96
    if-lt v12, v14, :cond_6

    .line 97
    .line 98
    const/16 v14, 0x66

    .line 99
    .line 100
    if-le v12, v14, :cond_7

    .line 101
    .line 102
    :cond_6
    const/16 v14, 0x41

    .line 103
    .line 104
    if-lt v12, v14, :cond_9

    .line 105
    .line 106
    const/16 v14, 0x46

    .line 107
    .line 108
    if-le v12, v14, :cond_7

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_7
    if-nez v13, :cond_8

    .line 112
    .line 113
    invoke-static {v12}, Ljava/lang/Character;->isLetter(C)Z

    .line 114
    .line 115
    .line 116
    move-result v12

    .line 117
    if-nez v12, :cond_8

    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_8
    add-int/lit8 v7, v7, 0x1

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_9
    :goto_3
    array-length v10, v2

    .line 124
    if-ge v7, v10, :cond_d

    .line 125
    .line 126
    aget-char v10, v2, v7

    .line 127
    .line 128
    const/16 v12, 0x3b

    .line 129
    .line 130
    if-ne v10, v12, :cond_d

    .line 131
    .line 132
    add-int/lit8 v10, v1, 0x2

    .line 133
    .line 134
    array-length v13, v2

    .line 135
    if-ge v10, v13, :cond_c

    .line 136
    .line 137
    invoke-virtual {p0, v6}, Ljava/lang/String;->charAt(I)C

    .line 138
    .line 139
    .line 140
    move-result v6

    .line 141
    if-ne v6, v8, :cond_c

    .line 142
    .line 143
    :try_start_0
    invoke-virtual {p0, v10}, Ljava/lang/String;->charAt(I)C

    .line 144
    .line 145
    .line 146
    move-result v6

    .line 147
    const-wide/16 v13, 0x0

    .line 148
    .line 149
    if-eqz v11, :cond_a

    .line 150
    .line 151
    new-instance v6, Ljava/lang/String;

    .line 152
    .line 153
    add-int/lit8 v8, v1, 0x3

    .line 154
    .line 155
    sub-int v10, v7, v1

    .line 156
    .line 157
    add-int/lit8 v10, v10, -0x3

    .line 158
    .line 159
    invoke-direct {v6, v2, v8, v10}, Ljava/lang/String;-><init>([CII)V

    .line 160
    .line 161
    .line 162
    const/16 v8, 0x10

    .line 163
    .line 164
    invoke-static {v6, v8}, Ljava/lang/Long;->parseLong(Ljava/lang/String;I)J

    .line 165
    .line 166
    .line 167
    move-result-wide v10

    .line 168
    goto :goto_4

    .line 169
    :catch_0
    nop

    .line 170
    goto :goto_5

    .line 171
    :cond_a
    invoke-static {v6}, Ljava/lang/Character;->isDigit(C)Z

    .line 172
    .line 173
    .line 174
    move-result v6

    .line 175
    if-eqz v6, :cond_b

    .line 176
    .line 177
    new-instance v6, Ljava/lang/String;

    .line 178
    .line 179
    sub-int v8, v7, v1

    .line 180
    .line 181
    add-int/lit8 v8, v8, -0x2

    .line 182
    .line 183
    invoke-direct {v6, v2, v10, v8}, Ljava/lang/String;-><init>([CII)V

    .line 184
    .line 185
    .line 186
    invoke-static {v6}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 187
    .line 188
    .line 189
    move-result-wide v10
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 190
    goto :goto_4

    .line 191
    :cond_b
    move-wide v10, v13

    .line 192
    :goto_4
    cmp-long v6, v10, v13

    .line 193
    .line 194
    if-lez v6, :cond_c

    .line 195
    .line 196
    const-wide/32 v13, 0x10000

    .line 197
    .line 198
    .line 199
    cmp-long v6, v10, v13

    .line 200
    .line 201
    if-gez v6, :cond_c

    .line 202
    .line 203
    add-int/lit8 v6, v5, 0x1

    .line 204
    .line 205
    long-to-int v8, v10

    .line 206
    int-to-char v8, v8

    .line 207
    :try_start_1
    aput-char v8, v3, v5
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 208
    .line 209
    move v5, v6

    .line 210
    goto :goto_6

    .line 211
    :catch_1
    nop

    .line 212
    move v5, v6

    .line 213
    :cond_c
    :goto_5
    const/4 v9, 0x0

    .line 214
    :goto_6
    array-length v6, v2

    .line 215
    if-ge v7, v6, :cond_e

    .line 216
    .line 217
    aget-char v6, v2, v7

    .line 218
    .line 219
    if-ne v6, v12, :cond_e

    .line 220
    .line 221
    add-int/lit8 v7, v7, 0x1

    .line 222
    .line 223
    goto :goto_7

    .line 224
    :cond_d
    const/4 v9, 0x0

    .line 225
    :cond_e
    :goto_7
    if-nez v9, :cond_f

    .line 226
    .line 227
    sub-int v6, v7, v1

    .line 228
    .line 229
    invoke-static {v2, v1, v3, v5, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 230
    .line 231
    .line 232
    add-int/2addr v5, v6

    .line 233
    :cond_f
    move v1, v7

    .line 234
    goto/16 :goto_0

    .line 235
    .line 236
    :cond_10
    new-instance p0, Ljava/lang/String;

    .line 237
    .line 238
    invoke-direct {p0, v3, v4, v5}, Ljava/lang/String;-><init>([CII)V

    .line 239
    .line 240
    .line 241
    return-object p0
.end method

.method public static P(DDD)D
    .locals 0

    .line 1
    sub-double/2addr p4, p2

    .line 2
    mul-double p4, p4, p0

    .line 3
    .line 4
    add-double/2addr p4, p2

    .line 5
    return-wide p4
.end method

.method public static X(IIF)I
    .locals 0

    .line 1
    sub-int/2addr p1, p0

    .line 2
    int-to-float p1, p1

    .line 3
    mul-float p2, p2, p1

    .line 4
    .line 5
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    add-int/2addr p1, p0

    .line 10
    return p1
.end method

.method public static p(FFF)F
    .locals 0

    .line 1
    invoke-static {p2, p1, p0, p1}, Lׅ/hw1;->X(FFFF)F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static x(Ljava/lang/String;[Ljava/lang/String;)I
    .locals 12

    .line 1
    const/4 v0, -0x1

    .line 2
    if-eqz p0, :cond_7

    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto :goto_3

    .line 11
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/16 v2, 0x2e

    .line 16
    .line 17
    invoke-virtual {p0, v2}, Ljava/lang/String;->lastIndexOf(I)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eq v2, v0, :cond_7

    .line 22
    .line 23
    add-int/lit8 v3, v1, -0x1

    .line 24
    .line 25
    if-ne v2, v3, :cond_1

    .line 26
    .line 27
    goto :goto_3

    .line 28
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 29
    .line 30
    array-length v3, p1

    .line 31
    const/4 v4, 0x0

    .line 32
    const/4 v5, 0x0

    .line 33
    :goto_0
    if-ge v5, v3, :cond_7

    .line 34
    .line 35
    aget-object v6, p1, v5

    .line 36
    .line 37
    if-nez v6, :cond_2

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_2
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    add-int v8, v2, v7

    .line 45
    .line 46
    if-ne v8, v1, :cond_6

    .line 47
    .line 48
    const/4 v8, 0x0

    .line 49
    :goto_1
    if-ge v8, v7, :cond_5

    .line 50
    .line 51
    add-int v9, v2, v8

    .line 52
    .line 53
    invoke-virtual {v6, v8}, Ljava/lang/String;->charAt(I)C

    .line 54
    .line 55
    .line 56
    move-result v10

    .line 57
    invoke-virtual {p0, v9}, Ljava/lang/String;->charAt(I)C

    .line 58
    .line 59
    .line 60
    move-result v9

    .line 61
    const/16 v11, 0x41

    .line 62
    .line 63
    if-gt v11, v9, :cond_3

    .line 64
    .line 65
    const/16 v11, 0x5a

    .line 66
    .line 67
    if-gt v9, v11, :cond_3

    .line 68
    .line 69
    add-int/lit8 v9, v9, 0x20

    .line 70
    .line 71
    int-to-char v9, v9

    .line 72
    :cond_3
    if-eq v9, v10, :cond_4

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_4
    add-int/lit8 v8, v8, 0x1

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_5
    return v5

    .line 79
    :cond_6
    :goto_2
    add-int/lit8 v5, v5, 0x1

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_7
    :goto_3
    return v0
.end method

.method public static y(FFF)F
    .locals 1

    .line 1
    cmpg-float v0, p0, p1

    .line 2
    .line 3
    if-gez v0, :cond_0

    .line 4
    .line 5
    return p1

    .line 6
    :cond_0
    cmpl-float p1, p0, p2

    .line 7
    .line 8
    if-lez p1, :cond_1

    .line 9
    .line 10
    return p2

    .line 11
    :cond_1
    return p0
.end method

.method public static А(F)Ljava/lang/String;
    .locals 1

    .line 1
    const/high16 v0, 0x42c80000    # 100.0f

    .line 2
    .line 3
    mul-float p0, p0, v0

    .line 4
    .line 5
    const/high16 v0, 0x3f000000    # 0.5f

    .line 6
    .line 7
    add-float/2addr p0, v0

    .line 8
    float-to-int p0, p0

    .line 9
    invoke-static {p0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static В(Ljava/io/Closeable;)V
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-interface {p0}, Ljava/io/Closeable;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p0

    .line 8
    const-string v0, "Utils"

    .line 9
    .line 10
    const-string v1, ""

    .line 11
    .line 12
    invoke-static {v0, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public static К(D)D
    .locals 3

    .line 1
    const-wide v0, 0x3f82231832fcac8eL    # 0.008856

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    cmpl-double v2, p0, v0

    .line 7
    .line 8
    if-lez v2, :cond_0

    .line 9
    .line 10
    const-wide v0, 0x3fd5555555555555L    # 0.3333333333333333

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    invoke-static {p0, p1, v0, v1}, Ljava/lang/Math;->pow(DD)D

    .line 16
    .line 17
    .line 18
    move-result-wide p0

    .line 19
    return-wide p0

    .line 20
    :cond_0
    const-wide v0, 0x408c3a6666666666L    # 903.3

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    mul-double p0, p0, v0

    .line 26
    .line 27
    const-wide/high16 v0, 0x4030000000000000L    # 16.0

    .line 28
    .line 29
    add-double/2addr p0, v0

    .line 30
    const-wide/high16 v0, 0x405d000000000000L    # 116.0

    .line 31
    .line 32
    div-double/2addr p0, v0

    .line 33
    return-wide p0
.end method

.method public static Н(DDDDD)D
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmpg-double v2, p6, p4

    .line 4
    .line 5
    if-gez v2, :cond_1

    .line 6
    .line 7
    cmpl-double v2, p6, p2

    .line 8
    .line 9
    if-lez v2, :cond_1

    .line 10
    .line 11
    cmpl-double v2, p8, v0

    .line 12
    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    cmpl-double v0, p0, p6

    .line 16
    .line 17
    if-ltz v0, :cond_0

    .line 18
    .line 19
    sub-double/2addr p4, p6

    .line 20
    sub-double/2addr p0, p6

    .line 21
    div-double/2addr p0, p4

    .line 22
    const-wide/high16 p2, 0x3ff0000000000000L    # 1.0

    .line 23
    .line 24
    sub-double/2addr p2, p8

    .line 25
    mul-double p2, p2, p0

    .line 26
    .line 27
    add-double/2addr p2, p8

    .line 28
    return-wide p2

    .line 29
    :cond_0
    sub-double/2addr p6, p2

    .line 30
    sub-double/2addr p0, p2

    .line 31
    div-double/2addr p0, p6

    .line 32
    mul-double p0, p0, p8

    .line 33
    .line 34
    return-wide p0

    .line 35
    :cond_1
    sub-double/2addr p4, p2

    .line 36
    cmpl-double p6, p4, v0

    .line 37
    .line 38
    if-eqz p6, :cond_2

    .line 39
    .line 40
    sub-double/2addr p0, p2

    .line 41
    div-double/2addr p0, p4

    .line 42
    return-wide p0

    .line 43
    :cond_2
    return-wide v0
.end method

.method public static О(DDD)D
    .locals 4

    .line 1
    invoke-static {p0, p1}, Ljava/lang/Math;->signum(D)D

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {p0, p1}, Ljava/lang/Math;->abs(D)D

    .line 6
    .line 7
    .line 8
    move-result-wide p0

    .line 9
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 10
    .line 11
    invoke-static {v2, v3, p0, p1}, Ljava/lang/Math;->min(DD)D

    .line 12
    .line 13
    .line 14
    move-result-wide p0

    .line 15
    const-wide/16 v2, 0x0

    .line 16
    .line 17
    invoke-static {v2, v3, p0, p1}, Ljava/lang/Math;->max(DD)D

    .line 18
    .line 19
    .line 20
    move-result-wide p0

    .line 21
    mul-double p0, p0, p2

    .line 22
    .line 23
    invoke-static {p0, p1}, Ljava/lang/Math;->sqrt(D)D

    .line 24
    .line 25
    .line 26
    move-result-wide p0

    .line 27
    mul-double p0, p0, p4

    .line 28
    .line 29
    mul-double p0, p0, v0

    .line 30
    .line 31
    return-wide p0
.end method

.method public static Р(FFFFF)F
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p3, p2

    .line 3
    .line 4
    if-gez v1, :cond_1

    .line 5
    .line 6
    cmpl-float v1, p3, p1

    .line 7
    .line 8
    if-lez v1, :cond_1

    .line 9
    .line 10
    cmpl-float v1, p4, v0

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    cmpl-float v0, p0, p3

    .line 15
    .line 16
    if-ltz v0, :cond_0

    .line 17
    .line 18
    sub-float/2addr p2, p3

    .line 19
    sub-float/2addr p0, p3

    .line 20
    div-float/2addr p0, p2

    .line 21
    const/high16 p1, 0x3f800000    # 1.0f

    .line 22
    .line 23
    invoke-static {p1, p4, p0, p4}, Lׅ/hw1;->X(FFFF)F

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    return p0

    .line 28
    :cond_0
    sub-float/2addr p3, p1

    .line 29
    sub-float/2addr p0, p1

    .line 30
    div-float/2addr p0, p3

    .line 31
    mul-float p0, p0, p4

    .line 32
    .line 33
    return p0

    .line 34
    :cond_1
    sub-float/2addr p2, p1

    .line 35
    cmpl-float p3, p2, v0

    .line 36
    .line 37
    if-eqz p3, :cond_2

    .line 38
    .line 39
    sub-float/2addr p0, p1

    .line 40
    div-float/2addr p0, p2

    .line 41
    return p0

    .line 42
    :cond_2
    return v0
.end method

.method public static Х(FFF)F
    .locals 0

    .line 1
    invoke-static {p2, p1, p0, p1}, Lׅ/hw1;->X(FFFF)F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static р(DDDDD)D
    .locals 3

    .line 1
    cmpg-double v0, p6, p4

    .line 2
    .line 3
    if-gez v0, :cond_1

    .line 4
    .line 5
    cmpl-double v0, p6, p2

    .line 6
    .line 7
    if-lez v0, :cond_1

    .line 8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    cmpl-double v2, p8, v0

    .line 12
    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    cmpl-double v0, p0, p8

    .line 16
    .line 17
    if-ltz v0, :cond_0

    .line 18
    .line 19
    sub-double/2addr p0, p8

    .line 20
    const-wide/high16 p2, 0x3ff0000000000000L    # 1.0

    .line 21
    .line 22
    sub-double/2addr p2, p8

    .line 23
    div-double/2addr p0, p2

    .line 24
    sub-double/2addr p4, p6

    .line 25
    mul-double p4, p4, p0

    .line 26
    .line 27
    add-double/2addr p4, p6

    .line 28
    return-wide p4

    .line 29
    :cond_0
    div-double/2addr p0, p8

    .line 30
    sub-double/2addr p6, p2

    .line 31
    mul-double p6, p6, p0

    .line 32
    .line 33
    add-double/2addr p6, p2

    .line 34
    return-wide p6

    .line 35
    :cond_1
    sub-double/2addr p4, p2

    .line 36
    mul-double p4, p4, p0

    .line 37
    .line 38
    add-double/2addr p4, p2

    .line 39
    return-wide p4
.end method

.method public static у(III)I
    .locals 0

    .line 1
    if-gt p0, p1, :cond_0

    .line 2
    .line 3
    return p1

    .line 4
    :cond_0
    if-lt p0, p2, :cond_1

    .line 5
    .line 6
    return p2

    .line 7
    :cond_1
    return p0
.end method

.method public static х(Ljava/lang/StringBuilder;IZ)V
    .locals 4

    .line 1
    if-ltz p1, :cond_4

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    rem-int/lit8 p2, p1, 0x3c

    .line 9
    .line 10
    const/16 v0, 0x30

    .line 11
    .line 12
    const/16 v1, 0xa

    .line 13
    .line 14
    const/16 v2, 0xe10

    .line 15
    .line 16
    const/16 v3, 0x3a

    .line 17
    .line 18
    if-ge p1, v2, :cond_1

    .line 19
    .line 20
    div-int/lit8 p1, p1, 0x3c

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    div-int/lit16 v2, p1, 0xe10

    .line 30
    .line 31
    div-int/lit8 p1, p1, 0x3c

    .line 32
    .line 33
    rem-int/lit8 p1, p1, 0x3c

    .line 34
    .line 35
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    if-ge p1, v1, :cond_2

    .line 42
    .line 43
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    :cond_2
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    :goto_0
    if-ge p2, v1, :cond_3

    .line 53
    .line 54
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    :cond_3
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_4
    :goto_1
    sget-object p1, Lׅ/kx1;->у:[C

    .line 62
    .line 63
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append([C)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    return-void
.end method
