.class public LXb/l0;
.super Ljava/io/InputStream;
.source "SourceFile"


# instance fields
.field public a:J

.field public b:I

.field public c:I

.field public d:I

.field public e:[B

.field public f:LXb/j0;


# direct methods
.method public constructor <init>(LXb/j0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;,
            Ljava/net/MalformedURLException;,
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, LXb/l0;-><init>(LXb/j0;I)V

    return-void
.end method

.method public constructor <init>(LXb/j0;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;,
            Ljava/net/MalformedURLException;,
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 4
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    const/4 v0, 0x1

    .line 5
    new-array v0, v0, [B

    iput-object v0, p0, LXb/l0;->e:[B

    .line 6
    iput-object p1, p0, LXb/l0;->f:LXb/j0;

    const v0, 0xffff

    and-int v1, p2, v0

    .line 7
    iput v1, p0, LXb/l0;->c:I

    ushr-int/lit8 v1, p2, 0x10

    and-int/2addr v0, v1

    .line 8
    iput v0, p0, LXb/l0;->d:I

    .line 9
    iget v1, p1, LXb/j0;->q:I

    const/16 v2, 0x10

    if-eq v1, v2, :cond_0

    const/16 v1, 0x80

    const/4 v2, 0x0

    .line 10
    invoke-virtual {p1, p2, v0, v1, v2}, LXb/j0;->j0(IIII)V

    .line 11
    iget p2, p0, LXb/l0;->c:I

    and-int/lit8 p2, p2, -0x51

    iput p2, p0, LXb/l0;->c:I

    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p1}, LXb/j0;->g()V

    .line 13
    :goto_0
    iget-object p1, p1, LXb/j0;->n:LXb/t0;

    iget-object p1, p1, LXb/t0;->f:LXb/q0;

    iget-object p1, p1, LXb/q0;->h:LXb/s0;

    iget p2, p1, LXb/s0;->z:I

    add-int/lit8 p2, p2, -0x46

    iget-object p1, p1, LXb/s0;->v:LXb/s0$a;

    iget p1, p1, LXb/s0$a;->d:I

    add-int/lit8 p1, p1, -0x46

    invoke-static {p2, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    iput p1, p0, LXb/l0;->b:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;,
            Ljava/net/MalformedURLException;,
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 3
    new-instance v0, LXb/j0;

    invoke-direct {v0, p1}, LXb/j0;-><init>(Ljava/lang/String;)V

    invoke-direct {p0, v0}, LXb/l0;-><init>(LXb/j0;)V

    return-void
.end method


# virtual methods
.method public available()I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/l0;->f:LXb/j0;

    .line 2
    .line 3
    iget v1, v0, LXb/j0;->q:I

    .line 4
    .line 5
    const/16 v2, 0x10

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-eq v1, v2, :cond_0

    .line 9
    .line 10
    return v3

    .line 11
    :cond_0
    :try_start_0
    move-object v1, v0

    .line 12
    check-cast v1, LXb/o0;

    .line 13
    .line 14
    iget v2, v1, LXb/o0;->y2:I

    .line 15
    .line 16
    const/high16 v4, 0xff0000

    .line 17
    .line 18
    and-int/2addr v2, v4

    .line 19
    const/16 v4, 0x80

    .line 20
    .line 21
    const/16 v5, 0x20

    .line 22
    .line 23
    invoke-virtual {v0, v5, v2, v4, v3}, LXb/j0;->j0(IIII)V

    .line 24
    .line 25
    .line 26
    new-instance v0, LXb/I0;

    .line 27
    .line 28
    iget-object v2, p0, LXb/l0;->f:LXb/j0;

    .line 29
    .line 30
    iget-object v4, v2, LXb/j0;->o:Ljava/lang/String;

    .line 31
    .line 32
    iget v2, v2, LXb/j0;->p:I

    .line 33
    .line 34
    invoke-direct {v0, v4, v2}, LXb/I0;-><init>(Ljava/lang/String;I)V

    .line 35
    .line 36
    .line 37
    new-instance v2, LXb/J0;

    .line 38
    .line 39
    invoke-direct {v2, v1}, LXb/J0;-><init>(LXb/o0;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v0, v2}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 43
    .line 44
    .line 45
    iget v0, v2, LXb/J0;->Xa:I

    .line 46
    .line 47
    const/4 v1, 0x1

    .line 48
    if-eq v0, v1, :cond_2

    .line 49
    .line 50
    const/4 v1, 0x4

    .line 51
    if-ne v0, v1, :cond_1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    iget v0, v2, LXb/J0;->Ya:I

    .line 55
    .line 56
    return v0

    .line 57
    :catch_0
    move-exception v0

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    :goto_0
    iget-object v0, p0, LXb/l0;->f:LXb/j0;

    .line 60
    .line 61
    iput-boolean v3, v0, LXb/j0;->r:Z
    :try_end_0
    .catch LXb/i0; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    .line 63
    return v3

    .line 64
    :goto_1
    invoke-virtual {p0, v0}, LXb/l0;->e(LXb/i0;)Ljava/io/IOException;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    throw v0
.end method

.method public c([BII)I
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p2

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-gtz v2, :cond_0

    .line 9
    .line 10
    return v3

    .line 11
    :cond_0
    iget-wide v4, v1, LXb/l0;->a:J

    .line 12
    .line 13
    iget-object v6, v1, LXb/l0;->e:[B

    .line 14
    .line 15
    if-eqz v6, :cond_b

    .line 16
    .line 17
    iget-object v6, v1, LXb/l0;->f:LXb/j0;

    .line 18
    .line 19
    iget v7, v1, LXb/l0;->c:I

    .line 20
    .line 21
    iget v8, v1, LXb/l0;->d:I

    .line 22
    .line 23
    const/16 v9, 0x80

    .line 24
    .line 25
    invoke-virtual {v6, v7, v8, v9, v3}, LXb/j0;->j0(IIII)V

    .line 26
    .line 27
    .line 28
    sget-object v3, LXb/j0;->q1:LYb/f;

    .line 29
    .line 30
    sget v3, LYb/f;->b:I

    .line 31
    .line 32
    const/4 v6, 0x4

    .line 33
    if-lt v3, v6, :cond_1

    .line 34
    .line 35
    sget-object v3, LXb/j0;->q1:LYb/f;

    .line 36
    .line 37
    new-instance v7, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v8, "read: fid="

    .line 43
    .line 44
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    iget-object v8, v1, LXb/l0;->f:LXb/j0;

    .line 48
    .line 49
    iget v8, v8, LXb/j0;->p:I

    .line 50
    .line 51
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v8, ",off="

    .line 55
    .line 56
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v8, ",len="

    .line 63
    .line 64
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    invoke-virtual {v3, v7}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    :cond_1
    new-instance v3, LXb/U;

    .line 78
    .line 79
    move-object/from16 v7, p1

    .line 80
    .line 81
    invoke-direct {v3, v7, v0}, LXb/U;-><init>([BI)V

    .line 82
    .line 83
    .line 84
    iget-object v0, v1, LXb/l0;->f:LXb/j0;

    .line 85
    .line 86
    iget v0, v0, LXb/j0;->q:I

    .line 87
    .line 88
    const-wide/16 v7, 0x0

    .line 89
    .line 90
    const/16 v9, 0x10

    .line 91
    .line 92
    if-ne v0, v9, :cond_2

    .line 93
    .line 94
    iput-wide v7, v3, LXb/y;->s:J

    .line 95
    .line 96
    :cond_2
    :goto_0
    iget v0, v1, LXb/l0;->b:I

    .line 97
    .line 98
    if-le v2, v0, :cond_3

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_3
    move v0, v2

    .line 102
    :goto_1
    sget-object v10, LXb/j0;->q1:LYb/f;

    .line 103
    .line 104
    sget v10, LYb/f;->b:I

    .line 105
    .line 106
    if-lt v10, v6, :cond_4

    .line 107
    .line 108
    sget-object v10, LXb/j0;->q1:LYb/f;

    .line 109
    .line 110
    new-instance v11, Ljava/lang/StringBuilder;

    .line 111
    .line 112
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 113
    .line 114
    .line 115
    const-string v12, "read: len="

    .line 116
    .line 117
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string v12, ",r="

    .line 124
    .line 125
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    const-string v12, ",fp="

    .line 132
    .line 133
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    iget-wide v12, v1, LXb/l0;->a:J

    .line 137
    .line 138
    invoke-virtual {v11, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v11

    .line 145
    invoke-virtual {v10, v11}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    :cond_4
    :try_start_0
    new-instance v15, LXb/T;

    .line 149
    .line 150
    iget-object v10, v1, LXb/l0;->f:LXb/j0;

    .line 151
    .line 152
    iget v11, v10, LXb/j0;->p:I

    .line 153
    .line 154
    iget-wide v12, v1, LXb/l0;->a:J

    .line 155
    .line 156
    const/16 v16, 0x0

    .line 157
    .line 158
    move-object v10, v15

    .line 159
    move v14, v0

    .line 160
    move-object v6, v15

    .line 161
    move-object/from16 v15, v16

    .line 162
    .line 163
    invoke-direct/range {v10 .. v15}, LXb/T;-><init>(IJILXb/y;)V

    .line 164
    .line 165
    .line 166
    iget-object v10, v1, LXb/l0;->f:LXb/j0;

    .line 167
    .line 168
    iget v11, v10, LXb/j0;->q:I

    .line 169
    .line 170
    if-ne v11, v9, :cond_5

    .line 171
    .line 172
    const/16 v11, 0x400

    .line 173
    .line 174
    iput v11, v6, LXb/T;->h3:I

    .line 175
    .line 176
    iput v11, v6, LXb/T;->I2:I

    .line 177
    .line 178
    iput v11, v6, LXb/T;->V2:I

    .line 179
    .line 180
    goto :goto_2

    .line 181
    :catch_0
    move-exception v0

    .line 182
    goto :goto_5

    .line 183
    :cond_5
    :goto_2
    invoke-virtual {v10, v6, v3}, LXb/j0;->s0(LXb/y;LXb/y;)V
    :try_end_0
    .catch LXb/i0; {:try_start_0 .. :try_end_0} :catch_0

    .line 184
    .line 185
    .line 186
    iget v6, v3, LXb/U;->I2:I

    .line 187
    .line 188
    if-gtz v6, :cond_7

    .line 189
    .line 190
    iget-wide v2, v1, LXb/l0;->a:J

    .line 191
    .line 192
    sub-long v9, v2, v4

    .line 193
    .line 194
    cmp-long v0, v9, v7

    .line 195
    .line 196
    if-lez v0, :cond_6

    .line 197
    .line 198
    sub-long/2addr v2, v4

    .line 199
    goto :goto_3

    .line 200
    :cond_6
    const-wide/16 v2, -0x1

    .line 201
    .line 202
    :goto_3
    long-to-int v0, v2

    .line 203
    return v0

    .line 204
    :cond_7
    iget-wide v10, v1, LXb/l0;->a:J

    .line 205
    .line 206
    int-to-long v12, v6

    .line 207
    add-long/2addr v10, v12

    .line 208
    iput-wide v10, v1, LXb/l0;->a:J

    .line 209
    .line 210
    sub-int/2addr v2, v6

    .line 211
    iget v12, v3, LXb/U;->y2:I

    .line 212
    .line 213
    add-int/2addr v12, v6

    .line 214
    iput v12, v3, LXb/U;->y2:I

    .line 215
    .line 216
    if-lez v2, :cond_9

    .line 217
    .line 218
    if-eq v6, v0, :cond_8

    .line 219
    .line 220
    goto :goto_4

    .line 221
    :cond_8
    const/4 v6, 0x4

    .line 222
    goto :goto_0

    .line 223
    :cond_9
    :goto_4
    sub-long/2addr v10, v4

    .line 224
    long-to-int v0, v10

    .line 225
    return v0

    .line 226
    :goto_5
    iget-object v2, v1, LXb/l0;->f:LXb/j0;

    .line 227
    .line 228
    iget v2, v2, LXb/j0;->q:I

    .line 229
    .line 230
    if-ne v2, v9, :cond_a

    .line 231
    .line 232
    invoke-virtual {v0}, LXb/i0;->c()I

    .line 233
    .line 234
    .line 235
    move-result v2

    .line 236
    const v3, -0x3ffffeb5    # -2.000079f

    .line 237
    .line 238
    .line 239
    if-ne v2, v3, :cond_a

    .line 240
    .line 241
    const/4 v0, -0x1

    .line 242
    return v0

    .line 243
    :cond_a
    invoke-virtual {v1, v0}, LXb/l0;->e(LXb/i0;)Ljava/io/IOException;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    throw v0

    .line 248
    :cond_b
    new-instance v0, Ljava/io/IOException;

    .line 249
    .line 250
    const-string v2, "Bad file descriptor"

    .line 251
    .line 252
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    throw v0
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LXb/l0;->f:LXb/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LXb/j0;->d()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, LXb/l0;->e:[B
    :try_end_0
    .catch LXb/i0; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    return-void

    .line 10
    :catch_0
    move-exception v0

    .line 11
    invoke-virtual {p0, v0}, LXb/l0;->e(LXb/i0;)Ljava/io/IOException;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    throw v0
.end method

.method public e(LXb/i0;)Ljava/io/IOException;
    .locals 2

    .line 1
    invoke-virtual {p1}, LXb/i0;->d()Ljava/lang/Throwable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, LZb/d;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    move-object p1, v0

    .line 10
    check-cast p1, LZb/d;

    .line 11
    .line 12
    invoke-virtual {p1}, LZb/d;->a()Ljava/lang/Throwable;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_0
    instance-of v1, v0, Ljava/lang/InterruptedException;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    new-instance p1, Ljava/io/InterruptedIOException;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-direct {p1, v1}, Ljava/io/InterruptedIOException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 30
    .line 31
    .line 32
    :cond_1
    return-object p1
.end method

.method public read()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/l0;->e:[B

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-virtual {p0, v0, v2, v1}, LXb/l0;->read([BII)I

    move-result v0

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    return v1

    .line 2
    :cond_0
    iget-object v0, p0, LXb/l0;->e:[B

    aget-byte v0, v0, v2

    and-int/lit16 v0, v0, 0xff

    return v0
.end method

.method public read([B)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, LXb/l0;->read([BII)I

    move-result p1

    return p1
.end method

.method public read([BII)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 4
    invoke-virtual {p0, p1, p2, p3}, LXb/l0;->c([BII)I

    move-result p1

    return p1
.end method

.method public declared-synchronized reset()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x0

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, LXb/l0;->a:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception v0

    .line 9
    monitor-exit p0

    .line 10
    throw v0
.end method

.method public skip(J)J
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-lez v2, :cond_0

    .line 6
    .line 7
    iget-wide v0, p0, LXb/l0;->a:J

    .line 8
    .line 9
    add-long/2addr v0, p1

    .line 10
    iput-wide v0, p0, LXb/l0;->a:J

    .line 11
    .line 12
    return-wide p1

    .line 13
    :cond_0
    return-wide v0
.end method
