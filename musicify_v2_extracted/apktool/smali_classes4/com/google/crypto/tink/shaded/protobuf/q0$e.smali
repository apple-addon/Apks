.class public final Lcom/google/crypto/tink/shaded/protobuf/q0$e;
.super Lcom/google/crypto/tink/shaded/protobuf/q0$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/crypto/tink/shaded/protobuf/q0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation


# direct methods
.method public static e(J[BII)I
    .locals 2

    .line 1
    if-eqz p4, :cond_2

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p4, v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-ne p4, v0, :cond_0

    .line 8
    .line 9
    invoke-static {p2, p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0;->f([BJ)B

    .line 10
    .line 11
    .line 12
    move-result p4

    .line 13
    const-wide/16 v0, 0x1

    .line 14
    .line 15
    add-long/2addr p0, v0

    .line 16
    invoke-static {p2, p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0;->f([BJ)B

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    invoke-static {p3, p4, p0}, Lcom/google/crypto/tink/shaded/protobuf/q0;->d(III)I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0

    .line 25
    :cond_0
    new-instance p0, Ljava/lang/AssertionError;

    .line 26
    .line 27
    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    .line 28
    .line 29
    .line 30
    throw p0

    .line 31
    :cond_1
    invoke-static {p2, p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0;->f([BJ)B

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    invoke-static {p3, p0}, Lcom/google/crypto/tink/shaded/protobuf/q0;->c(II)I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    return p0

    .line 40
    :cond_2
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/q0;->a:Lcom/google/crypto/tink/shaded/protobuf/q0$b;

    .line 41
    .line 42
    const/16 p0, -0xc

    .line 43
    .line 44
    if-le p3, p0, :cond_3

    .line 45
    .line 46
    const/4 p0, -0x1

    .line 47
    return p0

    .line 48
    :cond_3
    return p3
.end method


# virtual methods
.method public final a([BII)Ljava/lang/String;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/crypto/tink/shaded/protobuf/z;
        }
    .end annotation

    .line 1
    or-int p0, p2, p3

    .line 2
    .line 3
    array-length v0, p1

    .line 4
    sub-int/2addr v0, p2

    .line 5
    sub-int/2addr v0, p3

    .line 6
    or-int/2addr p0, v0

    .line 7
    if-ltz p0, :cond_9

    .line 8
    .line 9
    add-int p0, p2, p3

    .line 10
    .line 11
    new-array v4, p3, [C

    .line 12
    .line 13
    const/4 p3, 0x0

    .line 14
    move v0, p3

    .line 15
    :goto_0
    if-ge p2, p0, :cond_0

    .line 16
    .line 17
    int-to-long v1, p2

    .line 18
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->f([BJ)B

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-ltz v1, :cond_0

    .line 23
    .line 24
    add-int/lit8 p2, p2, 0x1

    .line 25
    .line 26
    add-int/lit8 v2, v0, 0x1

    .line 27
    .line 28
    int-to-char v1, v1

    .line 29
    aput-char v1, v4, v0

    .line 30
    .line 31
    move v0, v2

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v5, v0

    .line 34
    :goto_1
    if-ge p2, p0, :cond_8

    .line 35
    .line 36
    add-int/lit8 v0, p2, 0x1

    .line 37
    .line 38
    int-to-long v1, p2

    .line 39
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->f([BJ)B

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-ltz v1, :cond_2

    .line 44
    .line 45
    add-int/lit8 p2, v5, 0x1

    .line 46
    .line 47
    int-to-char v1, v1

    .line 48
    aput-char v1, v4, v5

    .line 49
    .line 50
    :goto_2
    if-ge v0, p0, :cond_1

    .line 51
    .line 52
    int-to-long v1, v0

    .line 53
    invoke-static {p1, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->f([BJ)B

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-ltz v1, :cond_1

    .line 58
    .line 59
    add-int/lit8 v0, v0, 0x1

    .line 60
    .line 61
    add-int/lit8 v2, p2, 0x1

    .line 62
    .line 63
    int-to-char v1, v1

    .line 64
    aput-char v1, v4, p2

    .line 65
    .line 66
    move p2, v2

    .line 67
    goto :goto_2

    .line 68
    :cond_1
    move v5, p2

    .line 69
    move p2, v0

    .line 70
    goto :goto_1

    .line 71
    :cond_2
    const/16 v2, -0x20

    .line 72
    .line 73
    if-ge v1, v2, :cond_4

    .line 74
    .line 75
    if-ge v0, p0, :cond_3

    .line 76
    .line 77
    add-int/lit8 p2, p2, 0x2

    .line 78
    .line 79
    int-to-long v2, v0

    .line 80
    invoke-static {p1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/p0;->f([BJ)B

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    add-int/lit8 v2, v5, 0x1

    .line 85
    .line 86
    invoke-static {v1, v0, v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/q0$a;->b(BB[CI)V

    .line 87
    .line 88
    .line 89
    move v5, v2

    .line 90
    goto :goto_1

    .line 91
    :cond_3
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->a()Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    throw p0

    .line 96
    :cond_4
    const/16 v2, -0x10

    .line 97
    .line 98
    if-ge v1, v2, :cond_6

    .line 99
    .line 100
    add-int/lit8 v2, p0, -0x1

    .line 101
    .line 102
    if-ge v0, v2, :cond_5

    .line 103
    .line 104
    add-int/lit8 v2, p2, 0x2

    .line 105
    .line 106
    int-to-long v6, v0

    .line 107
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/p0;->f([BJ)B

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    add-int/lit8 p2, p2, 0x3

    .line 112
    .line 113
    int-to-long v2, v2

    .line 114
    invoke-static {p1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/p0;->f([BJ)B

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    add-int/lit8 v3, v5, 0x1

    .line 119
    .line 120
    invoke-static {v1, v0, v2, v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/q0$a;->c(BBB[CI)V

    .line 121
    .line 122
    .line 123
    move v5, v3

    .line 124
    goto :goto_1

    .line 125
    :cond_5
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->a()Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    throw p0

    .line 130
    :cond_6
    add-int/lit8 v2, p0, -0x2

    .line 131
    .line 132
    if-ge v0, v2, :cond_7

    .line 133
    .line 134
    add-int/lit8 v2, p2, 0x2

    .line 135
    .line 136
    int-to-long v6, v0

    .line 137
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/p0;->f([BJ)B

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    add-int/lit8 v3, p2, 0x3

    .line 142
    .line 143
    int-to-long v6, v2

    .line 144
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/p0;->f([BJ)B

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    add-int/lit8 p2, p2, 0x4

    .line 149
    .line 150
    int-to-long v6, v3

    .line 151
    invoke-static {p1, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/p0;->f([BJ)B

    .line 152
    .line 153
    .line 154
    move-result v3

    .line 155
    move v8, v1

    .line 156
    move v1, v0

    .line 157
    move v0, v8

    .line 158
    invoke-static/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/q0$a;->a(BBBB[CI)V

    .line 159
    .line 160
    .line 161
    add-int/lit8 v5, v5, 0x2

    .line 162
    .line 163
    goto/16 :goto_1

    .line 164
    .line 165
    :cond_7
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->a()Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    throw p0

    .line 170
    :cond_8
    new-instance p0, Ljava/lang/String;

    .line 171
    .line 172
    invoke-direct {p0, v4, p3, v5}, Ljava/lang/String;-><init>([CII)V

    .line 173
    .line 174
    .line 175
    return-object p0

    .line 176
    :cond_9
    new-instance p0, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 177
    .line 178
    array-length p1, p1

    .line 179
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 184
    .line 185
    .line 186
    move-result-object p2

    .line 187
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 188
    .line 189
    .line 190
    move-result-object p3

    .line 191
    filled-new-array {p1, p2, p3}, [Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    const-string p2, "buffer length=%d, index=%d, size=%d"

    .line 196
    .line 197
    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    invoke-direct {p0, p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    throw p0
.end method

.method public final b(Ljava/lang/String;[BII)I
    .locals 23

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    move/from16 v3, p4

    .line 8
    .line 9
    int-to-long v4, v2

    .line 10
    int-to-long v6, v3

    .line 11
    add-long/2addr v6, v4

    .line 12
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 13
    .line 14
    .line 15
    move-result v8

    .line 16
    const-string v9, " at index "

    .line 17
    .line 18
    const-string v10, "Failed writing "

    .line 19
    .line 20
    if-gt v8, v3, :cond_c

    .line 21
    .line 22
    array-length v11, v1

    .line 23
    sub-int/2addr v11, v3

    .line 24
    if-lt v11, v2, :cond_c

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    :goto_0
    const-wide/16 v11, 0x1

    .line 28
    .line 29
    const/16 v3, 0x80

    .line 30
    .line 31
    if-ge v2, v8, :cond_0

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 34
    .line 35
    .line 36
    move-result v13

    .line 37
    if-ge v13, v3, :cond_0

    .line 38
    .line 39
    add-long/2addr v11, v4

    .line 40
    int-to-byte v3, v13

    .line 41
    invoke-static {v1, v4, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/p0;->j([BJB)V

    .line 42
    .line 43
    .line 44
    add-int/lit8 v2, v2, 0x1

    .line 45
    .line 46
    move-wide v4, v11

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    if-ne v2, v8, :cond_1

    .line 49
    .line 50
    long-to-int v0, v4

    .line 51
    return v0

    .line 52
    :cond_1
    :goto_1
    if-ge v2, v8, :cond_b

    .line 53
    .line 54
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 55
    .line 56
    .line 57
    move-result v13

    .line 58
    if-ge v13, v3, :cond_2

    .line 59
    .line 60
    cmp-long v14, v4, v6

    .line 61
    .line 62
    if-gez v14, :cond_2

    .line 63
    .line 64
    add-long v14, v4, v11

    .line 65
    .line 66
    int-to-byte v13, v13

    .line 67
    invoke-static {v1, v4, v5, v13}, Lcom/google/crypto/tink/shaded/protobuf/p0;->j([BJB)V

    .line 68
    .line 69
    .line 70
    move-wide/from16 v19, v6

    .line 71
    .line 72
    move-wide/from16 p3, v11

    .line 73
    .line 74
    move-wide v4, v14

    .line 75
    goto/16 :goto_4

    .line 76
    .line 77
    :cond_2
    const/16 v14, 0x800

    .line 78
    .line 79
    const-wide/16 v15, 0x2

    .line 80
    .line 81
    if-ge v13, v14, :cond_3

    .line 82
    .line 83
    sub-long v17, v6, v15

    .line 84
    .line 85
    cmp-long v14, v4, v17

    .line 86
    .line 87
    if-gtz v14, :cond_3

    .line 88
    .line 89
    move-wide/from16 p3, v11

    .line 90
    .line 91
    add-long v11, v4, p3

    .line 92
    .line 93
    ushr-int/lit8 v14, v13, 0x6

    .line 94
    .line 95
    or-int/lit16 v14, v14, 0x3c0

    .line 96
    .line 97
    int-to-byte v14, v14

    .line 98
    invoke-static {v1, v4, v5, v14}, Lcom/google/crypto/tink/shaded/protobuf/p0;->j([BJB)V

    .line 99
    .line 100
    .line 101
    add-long/2addr v4, v15

    .line 102
    and-int/lit8 v13, v13, 0x3f

    .line 103
    .line 104
    or-int/2addr v13, v3

    .line 105
    int-to-byte v13, v13

    .line 106
    invoke-static {v1, v11, v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/p0;->j([BJB)V

    .line 107
    .line 108
    .line 109
    move-wide/from16 v19, v6

    .line 110
    .line 111
    goto/16 :goto_4

    .line 112
    .line 113
    :cond_3
    move-wide/from16 p3, v11

    .line 114
    .line 115
    const v11, 0xdfff

    .line 116
    .line 117
    .line 118
    const v12, 0xd800

    .line 119
    .line 120
    .line 121
    const-wide/16 v17, 0x3

    .line 122
    .line 123
    if-lt v13, v12, :cond_5

    .line 124
    .line 125
    if-ge v11, v13, :cond_4

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_4
    move-wide/from16 v19, v6

    .line 129
    .line 130
    goto :goto_3

    .line 131
    :cond_5
    :goto_2
    sub-long v19, v6, v17

    .line 132
    .line 133
    cmp-long v14, v4, v19

    .line 134
    .line 135
    if-gtz v14, :cond_4

    .line 136
    .line 137
    add-long v11, v4, p3

    .line 138
    .line 139
    ushr-int/lit8 v14, v13, 0xc

    .line 140
    .line 141
    or-int/lit16 v14, v14, 0x1e0

    .line 142
    .line 143
    int-to-byte v14, v14

    .line 144
    invoke-static {v1, v4, v5, v14}, Lcom/google/crypto/tink/shaded/protobuf/p0;->j([BJB)V

    .line 145
    .line 146
    .line 147
    add-long v14, v4, v15

    .line 148
    .line 149
    ushr-int/lit8 v16, v13, 0x6

    .line 150
    .line 151
    move-wide/from16 v19, v6

    .line 152
    .line 153
    and-int/lit8 v6, v16, 0x3f

    .line 154
    .line 155
    or-int/2addr v6, v3

    .line 156
    int-to-byte v6, v6

    .line 157
    invoke-static {v1, v11, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/p0;->j([BJB)V

    .line 158
    .line 159
    .line 160
    add-long v4, v4, v17

    .line 161
    .line 162
    and-int/lit8 v6, v13, 0x3f

    .line 163
    .line 164
    or-int/2addr v6, v3

    .line 165
    int-to-byte v6, v6

    .line 166
    invoke-static {v1, v14, v15, v6}, Lcom/google/crypto/tink/shaded/protobuf/p0;->j([BJB)V

    .line 167
    .line 168
    .line 169
    goto :goto_4

    .line 170
    :goto_3
    const-wide/16 v6, 0x4

    .line 171
    .line 172
    sub-long v21, v19, v6

    .line 173
    .line 174
    cmp-long v14, v4, v21

    .line 175
    .line 176
    if-gtz v14, :cond_8

    .line 177
    .line 178
    add-int/lit8 v11, v2, 0x1

    .line 179
    .line 180
    if-eq v11, v8, :cond_7

    .line 181
    .line 182
    invoke-virtual {v0, v11}, Ljava/lang/String;->charAt(I)C

    .line 183
    .line 184
    .line 185
    move-result v2

    .line 186
    invoke-static {v13, v2}, Ljava/lang/Character;->isSurrogatePair(CC)Z

    .line 187
    .line 188
    .line 189
    move-result v12

    .line 190
    if-eqz v12, :cond_6

    .line 191
    .line 192
    invoke-static {v13, v2}, Ljava/lang/Character;->toCodePoint(CC)I

    .line 193
    .line 194
    .line 195
    move-result v2

    .line 196
    add-long v12, v4, p3

    .line 197
    .line 198
    ushr-int/lit8 v14, v2, 0x12

    .line 199
    .line 200
    or-int/lit16 v14, v14, 0xf0

    .line 201
    .line 202
    int-to-byte v14, v14

    .line 203
    invoke-static {v1, v4, v5, v14}, Lcom/google/crypto/tink/shaded/protobuf/p0;->j([BJB)V

    .line 204
    .line 205
    .line 206
    add-long v14, v4, v15

    .line 207
    .line 208
    ushr-int/lit8 v16, v2, 0xc

    .line 209
    .line 210
    move-wide/from16 v21, v6

    .line 211
    .line 212
    and-int/lit8 v6, v16, 0x3f

    .line 213
    .line 214
    or-int/2addr v6, v3

    .line 215
    int-to-byte v6, v6

    .line 216
    invoke-static {v1, v12, v13, v6}, Lcom/google/crypto/tink/shaded/protobuf/p0;->j([BJB)V

    .line 217
    .line 218
    .line 219
    add-long v6, v4, v17

    .line 220
    .line 221
    ushr-int/lit8 v12, v2, 0x6

    .line 222
    .line 223
    and-int/lit8 v12, v12, 0x3f

    .line 224
    .line 225
    or-int/2addr v12, v3

    .line 226
    int-to-byte v12, v12

    .line 227
    invoke-static {v1, v14, v15, v12}, Lcom/google/crypto/tink/shaded/protobuf/p0;->j([BJB)V

    .line 228
    .line 229
    .line 230
    add-long v4, v4, v21

    .line 231
    .line 232
    and-int/lit8 v2, v2, 0x3f

    .line 233
    .line 234
    or-int/2addr v2, v3

    .line 235
    int-to-byte v2, v2

    .line 236
    invoke-static {v1, v6, v7, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->j([BJB)V

    .line 237
    .line 238
    .line 239
    move v2, v11

    .line 240
    :goto_4
    add-int/lit8 v2, v2, 0x1

    .line 241
    .line 242
    move-wide/from16 v11, p3

    .line 243
    .line 244
    move-wide/from16 v6, v19

    .line 245
    .line 246
    goto/16 :goto_1

    .line 247
    .line 248
    :cond_6
    move v2, v11

    .line 249
    :cond_7
    new-instance v0, Lcom/google/crypto/tink/shaded/protobuf/q0$d;

    .line 250
    .line 251
    add-int/lit8 v2, v2, -0x1

    .line 252
    .line 253
    invoke-direct {v0, v2, v8}, Lcom/google/crypto/tink/shaded/protobuf/q0$d;-><init>(II)V

    .line 254
    .line 255
    .line 256
    throw v0

    .line 257
    :cond_8
    if-gt v12, v13, :cond_a

    .line 258
    .line 259
    if-gt v13, v11, :cond_a

    .line 260
    .line 261
    add-int/lit8 v1, v2, 0x1

    .line 262
    .line 263
    if-eq v1, v8, :cond_9

    .line 264
    .line 265
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 266
    .line 267
    .line 268
    move-result v0

    .line 269
    invoke-static {v13, v0}, Ljava/lang/Character;->isSurrogatePair(CC)Z

    .line 270
    .line 271
    .line 272
    move-result v0

    .line 273
    if-nez v0, :cond_a

    .line 274
    .line 275
    :cond_9
    new-instance v0, Lcom/google/crypto/tink/shaded/protobuf/q0$d;

    .line 276
    .line 277
    invoke-direct {v0, v2, v8}, Lcom/google/crypto/tink/shaded/protobuf/q0$d;-><init>(II)V

    .line 278
    .line 279
    .line 280
    throw v0

    .line 281
    :cond_a
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 282
    .line 283
    new-instance v1, Ljava/lang/StringBuilder;

    .line 284
    .line 285
    invoke-direct {v1, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    invoke-virtual {v1, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v1

    .line 301
    invoke-direct {v0, v1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    throw v0

    .line 305
    :cond_b
    long-to-int v0, v4

    .line 306
    return v0

    .line 307
    :cond_c
    new-instance v1, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 308
    .line 309
    new-instance v4, Ljava/lang/StringBuilder;

    .line 310
    .line 311
    invoke-direct {v4, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    add-int/lit8 v8, v8, -0x1

    .line 315
    .line 316
    invoke-virtual {v0, v8}, Ljava/lang/String;->charAt(I)C

    .line 317
    .line 318
    .line 319
    move-result v0

    .line 320
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    add-int v0, v2, v3

    .line 327
    .line 328
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 329
    .line 330
    .line 331
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    invoke-direct {v1, v0}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    throw v1
.end method

.method public final d([BII)I
    .locals 12

    .line 1
    or-int p0, p2, p3

    .line 2
    .line 3
    array-length v0, p1

    .line 4
    sub-int/2addr v0, p3

    .line 5
    or-int/2addr p0, v0

    .line 6
    if-ltz p0, :cond_10

    .line 7
    .line 8
    int-to-long v0, p2

    .line 9
    int-to-long p2, p3

    .line 10
    sub-long/2addr p2, v0

    .line 11
    long-to-int p0, p2

    .line 12
    const/16 p2, 0x10

    .line 13
    .line 14
    const/4 p3, 0x0

    .line 15
    const-wide/16 v2, 0x1

    .line 16
    .line 17
    if-ge p0, p2, :cond_0

    .line 18
    .line 19
    move p2, p3

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    move p2, p3

    .line 22
    move-wide v4, v0

    .line 23
    :goto_0
    if-ge p2, p0, :cond_2

    .line 24
    .line 25
    add-long v6, v4, v2

    .line 26
    .line 27
    invoke-static {p1, v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/p0;->f([BJ)B

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-gez v4, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    add-int/lit8 p2, p2, 0x1

    .line 35
    .line 36
    move-wide v4, v6

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    move p2, p0

    .line 39
    :goto_1
    sub-int/2addr p0, p2

    .line 40
    int-to-long v4, p2

    .line 41
    add-long/2addr v0, v4

    .line 42
    :cond_3
    :goto_2
    move p2, p3

    .line 43
    :goto_3
    if-lez p0, :cond_5

    .line 44
    .line 45
    add-long v4, v0, v2

    .line 46
    .line 47
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0;->f([BJ)B

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    if-ltz p2, :cond_4

    .line 52
    .line 53
    add-int/lit8 p0, p0, -0x1

    .line 54
    .line 55
    move-wide v0, v4

    .line 56
    goto :goto_3

    .line 57
    :cond_4
    move-wide v0, v4

    .line 58
    :cond_5
    if-nez p0, :cond_6

    .line 59
    .line 60
    return p3

    .line 61
    :cond_6
    add-int/lit8 v4, p0, -0x1

    .line 62
    .line 63
    const/16 v5, -0x20

    .line 64
    .line 65
    const/16 v6, -0x41

    .line 66
    .line 67
    if-ge p2, v5, :cond_9

    .line 68
    .line 69
    if-nez v4, :cond_7

    .line 70
    .line 71
    return p2

    .line 72
    :cond_7
    add-int/lit8 p0, p0, -0x2

    .line 73
    .line 74
    const/16 v4, -0x3e

    .line 75
    .line 76
    if-lt p2, v4, :cond_f

    .line 77
    .line 78
    add-long v4, v0, v2

    .line 79
    .line 80
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0;->f([BJ)B

    .line 81
    .line 82
    .line 83
    move-result p2

    .line 84
    if-le p2, v6, :cond_8

    .line 85
    .line 86
    goto :goto_4

    .line 87
    :cond_8
    move-wide v0, v4

    .line 88
    goto :goto_2

    .line 89
    :cond_9
    const/16 v7, -0x10

    .line 90
    .line 91
    const-wide/16 v8, 0x2

    .line 92
    .line 93
    if-ge p2, v7, :cond_d

    .line 94
    .line 95
    const/4 v7, 0x2

    .line 96
    if-ge v4, v7, :cond_a

    .line 97
    .line 98
    invoke-static {v0, v1, p1, p2, v4}, Lcom/google/crypto/tink/shaded/protobuf/q0$e;->e(J[BII)I

    .line 99
    .line 100
    .line 101
    move-result p0

    .line 102
    return p0

    .line 103
    :cond_a
    add-int/lit8 p0, p0, -0x3

    .line 104
    .line 105
    add-long v10, v0, v2

    .line 106
    .line 107
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0;->f([BJ)B

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    if-gt v4, v6, :cond_f

    .line 112
    .line 113
    const/16 v7, -0x60

    .line 114
    .line 115
    if-ne p2, v5, :cond_b

    .line 116
    .line 117
    if-lt v4, v7, :cond_f

    .line 118
    .line 119
    :cond_b
    const/16 v5, -0x13

    .line 120
    .line 121
    if-ne p2, v5, :cond_c

    .line 122
    .line 123
    if-ge v4, v7, :cond_f

    .line 124
    .line 125
    :cond_c
    add-long/2addr v0, v8

    .line 126
    invoke-static {p1, v10, v11}, Lcom/google/crypto/tink/shaded/protobuf/p0;->f([BJ)B

    .line 127
    .line 128
    .line 129
    move-result p2

    .line 130
    if-le p2, v6, :cond_3

    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_d
    const/4 v5, 0x3

    .line 134
    if-ge v4, v5, :cond_e

    .line 135
    .line 136
    invoke-static {v0, v1, p1, p2, v4}, Lcom/google/crypto/tink/shaded/protobuf/q0$e;->e(J[BII)I

    .line 137
    .line 138
    .line 139
    move-result p0

    .line 140
    return p0

    .line 141
    :cond_e
    add-int/lit8 p0, p0, -0x4

    .line 142
    .line 143
    add-long v4, v0, v2

    .line 144
    .line 145
    invoke-static {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0;->f([BJ)B

    .line 146
    .line 147
    .line 148
    move-result v7

    .line 149
    if-gt v7, v6, :cond_f

    .line 150
    .line 151
    shl-int/lit8 p2, p2, 0x1c

    .line 152
    .line 153
    add-int/lit8 v7, v7, 0x70

    .line 154
    .line 155
    add-int/2addr v7, p2

    .line 156
    shr-int/lit8 p2, v7, 0x1e

    .line 157
    .line 158
    if-nez p2, :cond_f

    .line 159
    .line 160
    add-long/2addr v8, v0

    .line 161
    invoke-static {p1, v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/p0;->f([BJ)B

    .line 162
    .line 163
    .line 164
    move-result p2

    .line 165
    if-gt p2, v6, :cond_f

    .line 166
    .line 167
    const-wide/16 v4, 0x3

    .line 168
    .line 169
    add-long/2addr v0, v4

    .line 170
    invoke-static {p1, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/p0;->f([BJ)B

    .line 171
    .line 172
    .line 173
    move-result p2

    .line 174
    if-le p2, v6, :cond_3

    .line 175
    .line 176
    :cond_f
    :goto_4
    const/4 p0, -0x1

    .line 177
    return p0

    .line 178
    :cond_10
    new-instance p0, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 179
    .line 180
    array-length p1, p1

    .line 181
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 186
    .line 187
    .line 188
    move-result-object p2

    .line 189
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 190
    .line 191
    .line 192
    move-result-object p3

    .line 193
    filled-new-array {p1, p2, p3}, [Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    const-string p2, "Array length=%d, index=%d, limit=%d"

    .line 198
    .line 199
    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    invoke-direct {p0, p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    throw p0
.end method
