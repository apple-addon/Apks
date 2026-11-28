.class public final Ljd/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:Ljava/lang/String;

.field public b:[B

.field public c:[B

.field public d:[C

.field public transient e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iput-object p1, p0, Ljd/e;->a:Ljava/lang/String;

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 10
    .line 11
    const-string p1, "Null String illegal for SerializedString"

    .line 12
    .line 13
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p0
.end method

.method private readObject(Ljava/io/ObjectInputStream;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readUTF()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Ljd/e;->e:Ljava/lang/String;

    .line 6
    .line 7
    return-void
.end method

.method private writeObject(Ljava/io/ObjectOutputStream;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Ljd/e;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Ljava/io/ObjectOutputStream;->writeUTF(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(I[B)I
    .locals 3

    .line 1
    iget-object v0, p0, Ljd/e;->b:[B

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Ljd/e;->a:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0}, Lnd/b;->b(Ljava/lang/String;)[B

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Ljd/e;->b:[B

    .line 12
    .line 13
    :cond_0
    array-length p0, v0

    .line 14
    add-int v1, p1, p0

    .line 15
    .line 16
    array-length v2, p2

    .line 17
    if-le v1, v2, :cond_1

    .line 18
    .line 19
    const/4 p0, -0x1

    .line 20
    return p0

    .line 21
    :cond_1
    const/4 v1, 0x0

    .line 22
    invoke-static {v0, v1, p2, p1, p0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 23
    .line 24
    .line 25
    return p0
.end method

.method public final b()[C
    .locals 15

    .line 1
    iget-object v0, p0, Ljd/e;->d:[C

    .line 2
    .line 3
    if-nez v0, :cond_13

    .line 4
    .line 5
    invoke-static {}, Lnd/b;->a()Ljd/b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, v0, Ljd/b;->a:Lnd/h;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    new-instance v1, Lnd/h;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v1, v0, Ljd/b;->a:Lnd/h;

    .line 19
    .line 20
    :cond_0
    const/4 v2, -0x1

    .line 21
    iput v2, v1, Lnd/h;->a:I

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    iput v2, v1, Lnd/h;->f:I

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    iput-object v3, v1, Lnd/h;->g:Ljava/lang/String;

    .line 28
    .line 29
    iput-object v3, v1, Lnd/h;->h:[C

    .line 30
    .line 31
    iget-boolean v3, v1, Lnd/h;->c:Z

    .line 32
    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    iput-boolean v2, v1, Lnd/h;->c:Z

    .line 36
    .line 37
    iget-object v3, v1, Lnd/h;->b:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 40
    .line 41
    .line 42
    iput v2, v1, Lnd/h;->d:I

    .line 43
    .line 44
    iput v2, v1, Lnd/h;->f:I

    .line 45
    .line 46
    :cond_1
    iget-object v3, v1, Lnd/h;->e:[C

    .line 47
    .line 48
    if-nez v3, :cond_2

    .line 49
    .line 50
    const/16 v3, 0x3e8

    .line 51
    .line 52
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    new-array v3, v3, [C

    .line 57
    .line 58
    iput-object v3, v1, Lnd/h;->e:[C

    .line 59
    .line 60
    :cond_2
    sget-object v4, Ljd/a;->d:[I

    .line 61
    .line 62
    array-length v5, v4

    .line 63
    iget-object v6, p0, Ljd/e;->a:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    move v8, v2

    .line 70
    move v9, v8

    .line 71
    :goto_0
    const/4 v10, 0x1

    .line 72
    if-ge v8, v7, :cond_9

    .line 73
    .line 74
    :goto_1
    invoke-virtual {v6, v8}, Ljava/lang/String;->charAt(I)C

    .line 75
    .line 76
    .line 77
    move-result v11

    .line 78
    if-ge v11, v5, :cond_6

    .line 79
    .line 80
    aget v12, v4, v11

    .line 81
    .line 82
    if-eqz v12, :cond_6

    .line 83
    .line 84
    add-int/lit8 v11, v8, 0x1

    .line 85
    .line 86
    invoke-virtual {v6, v8}, Ljava/lang/String;->charAt(I)C

    .line 87
    .line 88
    .line 89
    move-result v8

    .line 90
    aget v12, v4, v8

    .line 91
    .line 92
    iget-object v13, v0, Ljd/b;->c:[C

    .line 93
    .line 94
    if-gez v12, :cond_3

    .line 95
    .line 96
    const/16 v12, 0x75

    .line 97
    .line 98
    aput-char v12, v13, v10

    .line 99
    .line 100
    shr-int/lit8 v10, v8, 0x4

    .line 101
    .line 102
    sget-object v12, Ljd/b;->d:[C

    .line 103
    .line 104
    aget-char v10, v12, v10

    .line 105
    .line 106
    const/4 v14, 0x4

    .line 107
    aput-char v10, v13, v14

    .line 108
    .line 109
    and-int/lit8 v8, v8, 0xf

    .line 110
    .line 111
    aget-char v8, v12, v8

    .line 112
    .line 113
    const/4 v10, 0x5

    .line 114
    aput-char v8, v13, v10

    .line 115
    .line 116
    const/4 v8, 0x6

    .line 117
    goto :goto_2

    .line 118
    :cond_3
    int-to-char v8, v12

    .line 119
    aput-char v8, v13, v10

    .line 120
    .line 121
    const/4 v8, 0x2

    .line 122
    :goto_2
    add-int v10, v9, v8

    .line 123
    .line 124
    array-length v12, v3

    .line 125
    if-le v10, v12, :cond_5

    .line 126
    .line 127
    array-length v10, v3

    .line 128
    sub-int/2addr v10, v9

    .line 129
    if-lez v10, :cond_4

    .line 130
    .line 131
    invoke-static {v13, v2, v3, v9, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 132
    .line 133
    .line 134
    :cond_4
    invoke-virtual {v1}, Lnd/h;->a()[C

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    sub-int/2addr v8, v10

    .line 139
    invoke-static {v13, v10, v3, v2, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 140
    .line 141
    .line 142
    move v9, v8

    .line 143
    goto :goto_3

    .line 144
    :cond_5
    invoke-static {v13, v2, v3, v9, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 145
    .line 146
    .line 147
    move v9, v10

    .line 148
    :goto_3
    move v8, v11

    .line 149
    goto :goto_0

    .line 150
    :cond_6
    array-length v12, v3

    .line 151
    if-lt v9, v12, :cond_7

    .line 152
    .line 153
    invoke-virtual {v1}, Lnd/h;->a()[C

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    move v9, v2

    .line 158
    :cond_7
    add-int/lit8 v12, v9, 0x1

    .line 159
    .line 160
    aput-char v11, v3, v9

    .line 161
    .line 162
    add-int/lit8 v8, v8, 0x1

    .line 163
    .line 164
    if-lt v8, v7, :cond_8

    .line 165
    .line 166
    move v9, v12

    .line 167
    goto :goto_4

    .line 168
    :cond_8
    move v9, v12

    .line 169
    goto :goto_1

    .line 170
    :cond_9
    :goto_4
    iput v9, v1, Lnd/h;->f:I

    .line 171
    .line 172
    iget-object v0, v1, Lnd/h;->h:[C

    .line 173
    .line 174
    if-nez v0, :cond_12

    .line 175
    .line 176
    iget-object v3, v1, Lnd/h;->g:Ljava/lang/String;

    .line 177
    .line 178
    if-eqz v3, :cond_a

    .line 179
    .line 180
    invoke-virtual {v3}, Ljava/lang/String;->toCharArray()[C

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    goto :goto_8

    .line 185
    :cond_a
    iget v4, v1, Lnd/h;->a:I

    .line 186
    .line 187
    sget-object v5, Lnd/h;->i:[C

    .line 188
    .line 189
    if-ltz v4, :cond_b

    .line 190
    .line 191
    :goto_5
    move-object v0, v5

    .line 192
    goto :goto_8

    .line 193
    :cond_b
    if-ltz v4, :cond_c

    .line 194
    .line 195
    move v0, v2

    .line 196
    goto :goto_6

    .line 197
    :cond_c
    if-eqz v0, :cond_d

    .line 198
    .line 199
    array-length v0, v0

    .line 200
    goto :goto_6

    .line 201
    :cond_d
    if-eqz v3, :cond_e

    .line 202
    .line 203
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 204
    .line 205
    .line 206
    move-result v0

    .line 207
    goto :goto_6

    .line 208
    :cond_e
    iget v0, v1, Lnd/h;->d:I

    .line 209
    .line 210
    add-int/2addr v0, v9

    .line 211
    :goto_6
    if-ge v0, v10, :cond_f

    .line 212
    .line 213
    goto :goto_5

    .line 214
    :cond_f
    new-array v0, v0, [C

    .line 215
    .line 216
    iget-object v3, v1, Lnd/h;->b:Ljava/util/ArrayList;

    .line 217
    .line 218
    if-eqz v3, :cond_10

    .line 219
    .line 220
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 221
    .line 222
    .line 223
    move-result v3

    .line 224
    move v4, v2

    .line 225
    move v5, v4

    .line 226
    :goto_7
    if-ge v4, v3, :cond_11

    .line 227
    .line 228
    iget-object v6, v1, Lnd/h;->b:Ljava/util/ArrayList;

    .line 229
    .line 230
    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v6

    .line 234
    check-cast v6, [C

    .line 235
    .line 236
    array-length v7, v6

    .line 237
    invoke-static {v6, v2, v0, v5, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 238
    .line 239
    .line 240
    add-int/2addr v5, v7

    .line 241
    add-int/lit8 v4, v4, 0x1

    .line 242
    .line 243
    goto :goto_7

    .line 244
    :cond_10
    move v5, v2

    .line 245
    :cond_11
    iget-object v3, v1, Lnd/h;->e:[C

    .line 246
    .line 247
    iget v4, v1, Lnd/h;->f:I

    .line 248
    .line 249
    invoke-static {v3, v2, v0, v5, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 250
    .line 251
    .line 252
    :goto_8
    iput-object v0, v1, Lnd/h;->h:[C

    .line 253
    .line 254
    :cond_12
    iput-object v0, p0, Ljd/e;->d:[C

    .line 255
    .line 256
    :cond_13
    return-object v0
.end method

.method public final c()[B
    .locals 1

    .line 1
    iget-object v0, p0, Ljd/e;->b:[B

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Ljd/e;->a:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0}, Lnd/b;->b(Ljava/lang/String;)[B

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Ljd/e;->b:[B

    .line 12
    .line 13
    :cond_0
    return-object v0
.end method

.method public final d()[B
    .locals 13

    .line 1
    iget-object v0, p0, Ljd/e;->c:[B

    .line 2
    .line 3
    if-nez v0, :cond_10

    .line 4
    .line 5
    invoke-static {}, Lnd/b;->a()Ljd/b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, v0, Ljd/b;->b:Lnd/c;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    new-instance v1, Lnd/c;

    .line 15
    .line 16
    invoke-direct {v1, v2}, Lnd/c;-><init>(Lnd/a;)V

    .line 17
    .line 18
    .line 19
    iput-object v1, v0, Ljd/b;->b:Lnd/c;

    .line 20
    .line 21
    :cond_0
    iget-object v3, p0, Ljd/e;->a:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    invoke-virtual {v1}, Lnd/c;->reset()V

    .line 28
    .line 29
    .line 30
    iget-object v5, v1, Lnd/c;->d:[B

    .line 31
    .line 32
    array-length v6, v5

    .line 33
    const/4 v7, 0x0

    .line 34
    move v8, v7

    .line 35
    move v9, v8

    .line 36
    :goto_0
    if-ge v8, v4, :cond_f

    .line 37
    .line 38
    add-int/lit8 v10, v8, 0x1

    .line 39
    .line 40
    invoke-virtual {v3, v8}, Ljava/lang/String;->charAt(I)C

    .line 41
    .line 42
    .line 43
    move-result v8

    .line 44
    :goto_1
    const/16 v11, 0x7f

    .line 45
    .line 46
    if-gt v8, v11, :cond_3

    .line 47
    .line 48
    if-lt v9, v6, :cond_1

    .line 49
    .line 50
    invoke-virtual {v1}, Lnd/c;->a()V

    .line 51
    .line 52
    .line 53
    iget-object v5, v1, Lnd/c;->d:[B

    .line 54
    .line 55
    array-length v6, v5

    .line 56
    move v9, v7

    .line 57
    :cond_1
    add-int/lit8 v11, v9, 0x1

    .line 58
    .line 59
    int-to-byte v8, v8

    .line 60
    aput-byte v8, v5, v9

    .line 61
    .line 62
    if-lt v10, v4, :cond_2

    .line 63
    .line 64
    move v9, v11

    .line 65
    goto/16 :goto_5

    .line 66
    .line 67
    :cond_2
    add-int/lit8 v8, v10, 0x1

    .line 68
    .line 69
    invoke-virtual {v3, v10}, Ljava/lang/String;->charAt(I)C

    .line 70
    .line 71
    .line 72
    move-result v9

    .line 73
    move v10, v8

    .line 74
    move v8, v9

    .line 75
    move v9, v11

    .line 76
    goto :goto_1

    .line 77
    :cond_3
    if-lt v9, v6, :cond_4

    .line 78
    .line 79
    invoke-virtual {v1}, Lnd/c;->a()V

    .line 80
    .line 81
    .line 82
    iget-object v5, v1, Lnd/c;->d:[B

    .line 83
    .line 84
    array-length v6, v5

    .line 85
    move v9, v7

    .line 86
    :cond_4
    const/16 v11, 0x800

    .line 87
    .line 88
    if-ge v8, v11, :cond_5

    .line 89
    .line 90
    add-int/lit8 v11, v9, 0x1

    .line 91
    .line 92
    shr-int/lit8 v12, v8, 0x6

    .line 93
    .line 94
    or-int/lit16 v12, v12, 0xc0

    .line 95
    .line 96
    int-to-byte v12, v12

    .line 97
    aput-byte v12, v5, v9

    .line 98
    .line 99
    :goto_2
    move v9, v8

    .line 100
    move v8, v10

    .line 101
    goto/16 :goto_4

    .line 102
    .line 103
    :cond_5
    const v11, 0xd800

    .line 104
    .line 105
    .line 106
    if-lt v8, v11, :cond_c

    .line 107
    .line 108
    const v11, 0xdfff

    .line 109
    .line 110
    .line 111
    if-le v8, v11, :cond_6

    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_6
    const v11, 0xdbff

    .line 115
    .line 116
    .line 117
    if-gt v8, v11, :cond_b

    .line 118
    .line 119
    if-ge v10, v4, :cond_a

    .line 120
    .line 121
    add-int/lit8 v11, v10, 0x1

    .line 122
    .line 123
    invoke-virtual {v3, v10}, Ljava/lang/String;->charAt(I)C

    .line 124
    .line 125
    .line 126
    move-result v10

    .line 127
    invoke-static {v8, v10}, Ljd/b;->a(II)I

    .line 128
    .line 129
    .line 130
    move-result v8

    .line 131
    const v10, 0x10ffff

    .line 132
    .line 133
    .line 134
    if-gt v8, v10, :cond_9

    .line 135
    .line 136
    add-int/lit8 v10, v9, 0x1

    .line 137
    .line 138
    shr-int/lit8 v12, v8, 0x12

    .line 139
    .line 140
    or-int/lit16 v12, v12, 0xf0

    .line 141
    .line 142
    int-to-byte v12, v12

    .line 143
    aput-byte v12, v5, v9

    .line 144
    .line 145
    if-lt v10, v6, :cond_7

    .line 146
    .line 147
    invoke-virtual {v1}, Lnd/c;->a()V

    .line 148
    .line 149
    .line 150
    iget-object v5, v1, Lnd/c;->d:[B

    .line 151
    .line 152
    array-length v6, v5

    .line 153
    move v10, v7

    .line 154
    :cond_7
    add-int/lit8 v9, v10, 0x1

    .line 155
    .line 156
    shr-int/lit8 v12, v8, 0xc

    .line 157
    .line 158
    and-int/lit8 v12, v12, 0x3f

    .line 159
    .line 160
    or-int/lit16 v12, v12, 0x80

    .line 161
    .line 162
    int-to-byte v12, v12

    .line 163
    aput-byte v12, v5, v10

    .line 164
    .line 165
    if-lt v9, v6, :cond_8

    .line 166
    .line 167
    invoke-virtual {v1}, Lnd/c;->a()V

    .line 168
    .line 169
    .line 170
    iget-object v5, v1, Lnd/c;->d:[B

    .line 171
    .line 172
    array-length v6, v5

    .line 173
    move v9, v7

    .line 174
    :cond_8
    add-int/lit8 v10, v9, 0x1

    .line 175
    .line 176
    shr-int/lit8 v12, v8, 0x6

    .line 177
    .line 178
    and-int/lit8 v12, v12, 0x3f

    .line 179
    .line 180
    or-int/lit16 v12, v12, 0x80

    .line 181
    .line 182
    int-to-byte v12, v12

    .line 183
    aput-byte v12, v5, v9

    .line 184
    .line 185
    move v9, v8

    .line 186
    move v8, v11

    .line 187
    move v11, v10

    .line 188
    goto :goto_4

    .line 189
    :cond_9
    invoke-static {v8}, Ljd/b;->b(I)V

    .line 190
    .line 191
    .line 192
    throw v2

    .line 193
    :cond_a
    invoke-static {v8}, Ljd/b;->b(I)V

    .line 194
    .line 195
    .line 196
    throw v2

    .line 197
    :cond_b
    invoke-static {v8}, Ljd/b;->b(I)V

    .line 198
    .line 199
    .line 200
    throw v2

    .line 201
    :cond_c
    :goto_3
    add-int/lit8 v11, v9, 0x1

    .line 202
    .line 203
    shr-int/lit8 v12, v8, 0xc

    .line 204
    .line 205
    or-int/lit16 v12, v12, 0xe0

    .line 206
    .line 207
    int-to-byte v12, v12

    .line 208
    aput-byte v12, v5, v9

    .line 209
    .line 210
    if-lt v11, v6, :cond_d

    .line 211
    .line 212
    invoke-virtual {v1}, Lnd/c;->a()V

    .line 213
    .line 214
    .line 215
    iget-object v5, v1, Lnd/c;->d:[B

    .line 216
    .line 217
    array-length v6, v5

    .line 218
    move v11, v7

    .line 219
    :cond_d
    add-int/lit8 v9, v11, 0x1

    .line 220
    .line 221
    shr-int/lit8 v12, v8, 0x6

    .line 222
    .line 223
    and-int/lit8 v12, v12, 0x3f

    .line 224
    .line 225
    or-int/lit16 v12, v12, 0x80

    .line 226
    .line 227
    int-to-byte v12, v12

    .line 228
    aput-byte v12, v5, v11

    .line 229
    .line 230
    move v11, v9

    .line 231
    goto/16 :goto_2

    .line 232
    .line 233
    :goto_4
    if-lt v11, v6, :cond_e

    .line 234
    .line 235
    invoke-virtual {v1}, Lnd/c;->a()V

    .line 236
    .line 237
    .line 238
    iget-object v5, v1, Lnd/c;->d:[B

    .line 239
    .line 240
    array-length v6, v5

    .line 241
    move v11, v7

    .line 242
    :cond_e
    add-int/lit8 v10, v11, 0x1

    .line 243
    .line 244
    and-int/lit8 v9, v9, 0x3f

    .line 245
    .line 246
    or-int/lit16 v9, v9, 0x80

    .line 247
    .line 248
    int-to-byte v9, v9

    .line 249
    aput-byte v9, v5, v11

    .line 250
    .line 251
    move v9, v10

    .line 252
    goto/16 :goto_0

    .line 253
    .line 254
    :cond_f
    :goto_5
    iget-object v0, v0, Ljd/b;->b:Lnd/c;

    .line 255
    .line 256
    iput v9, v0, Lnd/c;->e:I

    .line 257
    .line 258
    invoke-virtual {v0}, Lnd/c;->c()[B

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    iput-object v0, p0, Ljd/e;->c:[B

    .line 263
    .line 264
    :cond_10
    return-object v0
.end method

.method public final e()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Ljd/e;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    if-eqz p1, :cond_2

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-class v1, Ljd/e;

    .line 12
    .line 13
    if-eq v0, v1, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    check-cast p1, Ljd/e;

    .line 17
    .line 18
    iget-object p0, p0, Ljd/e;->a:Ljava/lang/String;

    .line 19
    .line 20
    iget-object p1, p1, Ljd/e;->a:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    return p0

    .line 27
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 28
    return p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Ljd/e;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public readResolve()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Ljd/e;

    .line 2
    .line 3
    iget-object p0, p0, Ljd/e;->e:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Ljd/e;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Ljd/e;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
