.class public Lcom/sun/mail/util/UUDecoderStream;
.super Ljava/io/FilterInputStream;
.source "SourceFile"


# instance fields
.field private buffer:[B

.field private bufsize:I

.field private gotEnd:Z

.field private gotPrefix:Z

.field private index:I

.field private lin:Lcom/sun/mail/util/LineInputStream;

.field private mode:I

.field private name:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/io/InputStream;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Ljava/io/FilterInputStream;-><init>(Ljava/io/InputStream;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/sun/mail/util/UUDecoderStream;->bufsize:I

    .line 6
    .line 7
    iput v0, p0, Lcom/sun/mail/util/UUDecoderStream;->index:I

    .line 8
    .line 9
    iput-boolean v0, p0, Lcom/sun/mail/util/UUDecoderStream;->gotPrefix:Z

    .line 10
    .line 11
    iput-boolean v0, p0, Lcom/sun/mail/util/UUDecoderStream;->gotEnd:Z

    .line 12
    .line 13
    new-instance v0, Lcom/sun/mail/util/LineInputStream;

    .line 14
    .line 15
    invoke-direct {v0, p1}, Lcom/sun/mail/util/LineInputStream;-><init>(Ljava/io/InputStream;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/sun/mail/util/UUDecoderStream;->lin:Lcom/sun/mail/util/LineInputStream;

    .line 19
    .line 20
    const/16 p1, 0x2d

    .line 21
    .line 22
    new-array p1, p1, [B

    .line 23
    .line 24
    iput-object p1, p0, Lcom/sun/mail/util/UUDecoderStream;->buffer:[B

    .line 25
    .line 26
    return-void
.end method

.method private decode()Z
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/sun/mail/util/UUDecoderStream;->gotEnd:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iput v1, p0, Lcom/sun/mail/util/UUDecoderStream;->bufsize:I

    .line 8
    .line 9
    :cond_1
    iget-object v0, p0, Lcom/sun/mail/util/UUDecoderStream;->lin:Lcom/sun/mail/util/LineInputStream;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/sun/mail/util/LineInputStream;->readLine()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v8, "Missing End"

    .line 16
    .line 17
    if-eqz v0, :cond_a

    .line 18
    .line 19
    const/4 v6, 0x0

    .line 20
    const/4 v7, 0x3

    .line 21
    const/4 v3, 0x1

    .line 22
    const/4 v4, 0x0

    .line 23
    const-string v5, "end"

    .line 24
    .line 25
    move-object v2, v0

    .line 26
    invoke-virtual/range {v2 .. v7}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    iput-boolean v3, p0, Lcom/sun/mail/util/UUDecoderStream;->gotEnd:Z

    .line 33
    .line 34
    return v1

    .line 35
    :cond_2
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    const/16 v4, 0x20

    .line 46
    .line 47
    if-lt v2, v4, :cond_9

    .line 48
    .line 49
    sub-int/2addr v2, v4

    .line 50
    and-int/lit8 v2, v2, 0x3f

    .line 51
    .line 52
    if-nez v2, :cond_4

    .line 53
    .line 54
    iget-object v0, p0, Lcom/sun/mail/util/UUDecoderStream;->lin:Lcom/sun/mail/util/LineInputStream;

    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/sun/mail/util/LineInputStream;->readLine()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v9

    .line 60
    if-eqz v9, :cond_3

    .line 61
    .line 62
    const/4 v13, 0x0

    .line 63
    const/4 v14, 0x3

    .line 64
    const/4 v10, 0x1

    .line 65
    const/4 v11, 0x0

    .line 66
    const-string v12, "end"

    .line 67
    .line 68
    invoke-virtual/range {v9 .. v14}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    iput-boolean v3, p0, Lcom/sun/mail/util/UUDecoderStream;->gotEnd:Z

    .line 75
    .line 76
    return v1

    .line 77
    :cond_3
    new-instance v0, Ljava/io/IOException;

    .line 78
    .line 79
    invoke-direct {v0, v8}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw v0

    .line 83
    :cond_4
    mul-int/lit8 v1, v2, 0x8

    .line 84
    .line 85
    add-int/lit8 v1, v1, 0x5

    .line 86
    .line 87
    div-int/lit8 v1, v1, 0x6

    .line 88
    .line 89
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    add-int/2addr v1, v3

    .line 94
    if-lt v5, v1, :cond_8

    .line 95
    .line 96
    const/4 v1, 0x1

    .line 97
    :cond_5
    :goto_0
    iget v5, p0, Lcom/sun/mail/util/UUDecoderStream;->bufsize:I

    .line 98
    .line 99
    if-lt v5, v2, :cond_6

    .line 100
    .line 101
    return v3

    .line 102
    :cond_6
    add-int/lit8 v5, v1, 0x1

    .line 103
    .line 104
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    sub-int/2addr v6, v4

    .line 109
    and-int/lit8 v6, v6, 0x3f

    .line 110
    .line 111
    int-to-byte v6, v6

    .line 112
    add-int/lit8 v7, v1, 0x2

    .line 113
    .line 114
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 115
    .line 116
    .line 117
    move-result v5

    .line 118
    sub-int/2addr v5, v4

    .line 119
    and-int/lit8 v5, v5, 0x3f

    .line 120
    .line 121
    int-to-byte v5, v5

    .line 122
    iget-object v8, p0, Lcom/sun/mail/util/UUDecoderStream;->buffer:[B

    .line 123
    .line 124
    iget v9, p0, Lcom/sun/mail/util/UUDecoderStream;->bufsize:I

    .line 125
    .line 126
    add-int/lit8 v10, v9, 0x1

    .line 127
    .line 128
    iput v10, p0, Lcom/sun/mail/util/UUDecoderStream;->bufsize:I

    .line 129
    .line 130
    shl-int/lit8 v6, v6, 0x2

    .line 131
    .line 132
    and-int/lit16 v6, v6, 0xfc

    .line 133
    .line 134
    ushr-int/lit8 v11, v5, 0x4

    .line 135
    .line 136
    and-int/lit8 v11, v11, 0x3

    .line 137
    .line 138
    or-int/2addr v6, v11

    .line 139
    int-to-byte v6, v6

    .line 140
    aput-byte v6, v8, v9

    .line 141
    .line 142
    if-ge v10, v2, :cond_7

    .line 143
    .line 144
    add-int/lit8 v1, v1, 0x3

    .line 145
    .line 146
    invoke-virtual {v0, v7}, Ljava/lang/String;->charAt(I)C

    .line 147
    .line 148
    .line 149
    move-result v6

    .line 150
    sub-int/2addr v6, v4

    .line 151
    and-int/lit8 v6, v6, 0x3f

    .line 152
    .line 153
    int-to-byte v6, v6

    .line 154
    iget-object v7, p0, Lcom/sun/mail/util/UUDecoderStream;->buffer:[B

    .line 155
    .line 156
    iget v8, p0, Lcom/sun/mail/util/UUDecoderStream;->bufsize:I

    .line 157
    .line 158
    add-int/lit8 v9, v8, 0x1

    .line 159
    .line 160
    iput v9, p0, Lcom/sun/mail/util/UUDecoderStream;->bufsize:I

    .line 161
    .line 162
    shl-int/lit8 v5, v5, 0x4

    .line 163
    .line 164
    and-int/lit16 v5, v5, 0xf0

    .line 165
    .line 166
    ushr-int/lit8 v9, v6, 0x2

    .line 167
    .line 168
    and-int/lit8 v9, v9, 0xf

    .line 169
    .line 170
    or-int/2addr v5, v9

    .line 171
    int-to-byte v5, v5

    .line 172
    aput-byte v5, v7, v8

    .line 173
    .line 174
    move v5, v6

    .line 175
    goto :goto_1

    .line 176
    :cond_7
    move v1, v7

    .line 177
    :goto_1
    iget v6, p0, Lcom/sun/mail/util/UUDecoderStream;->bufsize:I

    .line 178
    .line 179
    if-ge v6, v2, :cond_5

    .line 180
    .line 181
    add-int/lit8 v6, v1, 0x1

    .line 182
    .line 183
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    sub-int/2addr v1, v4

    .line 188
    and-int/lit8 v1, v1, 0x3f

    .line 189
    .line 190
    int-to-byte v1, v1

    .line 191
    iget-object v7, p0, Lcom/sun/mail/util/UUDecoderStream;->buffer:[B

    .line 192
    .line 193
    iget v8, p0, Lcom/sun/mail/util/UUDecoderStream;->bufsize:I

    .line 194
    .line 195
    add-int/lit8 v9, v8, 0x1

    .line 196
    .line 197
    iput v9, p0, Lcom/sun/mail/util/UUDecoderStream;->bufsize:I

    .line 198
    .line 199
    shl-int/lit8 v5, v5, 0x6

    .line 200
    .line 201
    and-int/lit16 v5, v5, 0xc0

    .line 202
    .line 203
    and-int/lit8 v1, v1, 0x3f

    .line 204
    .line 205
    or-int/2addr v1, v5

    .line 206
    int-to-byte v1, v1

    .line 207
    aput-byte v1, v7, v8

    .line 208
    .line 209
    move v1, v6

    .line 210
    goto :goto_0

    .line 211
    :cond_8
    new-instance v0, Ljava/io/IOException;

    .line 212
    .line 213
    const-string v1, "Short buffer error"

    .line 214
    .line 215
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    throw v0

    .line 219
    :cond_9
    new-instance v0, Ljava/io/IOException;

    .line 220
    .line 221
    const-string v1, "Buffer format error"

    .line 222
    .line 223
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    throw v0

    .line 227
    :cond_a
    new-instance v0, Ljava/io/IOException;

    .line 228
    .line 229
    invoke-direct {v0, v8}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    throw v0
.end method

.method private readPrefix()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/sun/mail/util/UUDecoderStream;->gotPrefix:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/sun/mail/util/UUDecoderStream;->lin:Lcom/sun/mail/util/LineInputStream;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/sun/mail/util/LineInputStream;->readLine()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const/4 v5, 0x0

    .line 15
    const/4 v6, 0x5

    .line 16
    const/4 v2, 0x1

    .line 17
    const/4 v3, 0x0

    .line 18
    const-string v4, "begin"

    .line 19
    .line 20
    move-object v1, v0

    .line 21
    invoke-virtual/range {v1 .. v6}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    const/4 v1, 0x6

    .line 28
    const/16 v2, 0x9

    .line 29
    .line 30
    :try_start_0
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    iput v1, p0, Lcom/sun/mail/util/UUDecoderStream;->mode:I
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    const/16 v1, 0xa

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/sun/mail/util/UUDecoderStream;->name:Ljava/lang/String;

    .line 47
    .line 48
    const/4 v0, 0x1

    .line 49
    iput-boolean v0, p0, Lcom/sun/mail/util/UUDecoderStream;->gotPrefix:Z

    .line 50
    .line 51
    return-void

    .line 52
    :catch_0
    move-exception v0

    .line 53
    new-instance v1, Ljava/io/IOException;

    .line 54
    .line 55
    new-instance v2, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    const-string v3, "UUDecoder error: "

    .line 58
    .line 59
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw v1

    .line 77
    :cond_1
    new-instance v0, Ljava/io/IOException;

    .line 78
    .line 79
    const-string v1, "UUDecoder error: No Begin"

    .line 80
    .line 81
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw v0
.end method


# virtual methods
.method public available()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ljava/io/FilterInputStream;->in:Ljava/io/InputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/InputStream;->available()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x3

    .line 8
    .line 9
    div-int/lit8 v0, v0, 0x4

    .line 10
    .line 11
    iget v1, p0, Lcom/sun/mail/util/UUDecoderStream;->bufsize:I

    .line 12
    .line 13
    iget v2, p0, Lcom/sun/mail/util/UUDecoderStream;->index:I

    .line 14
    .line 15
    sub-int/2addr v1, v2

    .line 16
    add-int/2addr v0, v1

    .line 17
    return v0
.end method

.method public getMode()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/sun/mail/util/UUDecoderStream;->readPrefix()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/sun/mail/util/UUDecoderStream;->mode:I

    .line 5
    .line 6
    return v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/sun/mail/util/UUDecoderStream;->readPrefix()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/sun/mail/util/UUDecoderStream;->name:Ljava/lang/String;

    .line 5
    .line 6
    return-object v0
.end method

.method public markSupported()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public read()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/sun/mail/util/UUDecoderStream;->index:I

    iget v1, p0, Lcom/sun/mail/util/UUDecoderStream;->bufsize:I

    if-lt v0, v1, :cond_1

    .line 2
    invoke-direct {p0}, Lcom/sun/mail/util/UUDecoderStream;->readPrefix()V

    .line 3
    invoke-direct {p0}, Lcom/sun/mail/util/UUDecoderStream;->decode()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, -0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    .line 4
    iput v0, p0, Lcom/sun/mail/util/UUDecoderStream;->index:I

    .line 5
    :cond_1
    iget-object v0, p0, Lcom/sun/mail/util/UUDecoderStream;->buffer:[B

    iget v1, p0, Lcom/sun/mail/util/UUDecoderStream;->index:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Lcom/sun/mail/util/UUDecoderStream;->index:I

    aget-byte v0, v0, v1

    and-int/lit16 v0, v0, 0xff

    return v0
.end method

.method public read([BII)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x0

    :goto_0
    if-lt v0, p3, :cond_0

    goto :goto_1

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/sun/mail/util/UUDecoderStream;->read()I

    move-result v1

    const/4 v2, -0x1

    if-ne v1, v2, :cond_2

    if-nez v0, :cond_1

    const/4 v0, -0x1

    :cond_1
    :goto_1
    return v0

    :cond_2
    add-int v2, p2, v0

    int-to-byte v1, v1

    .line 7
    aput-byte v1, p1, v2

    add-int/lit8 v0, v0, 0x1

    goto :goto_0
.end method
