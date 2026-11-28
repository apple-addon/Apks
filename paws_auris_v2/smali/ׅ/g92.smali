.class public final Lׅ/g92;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field public final A:Lׅ/f92;

.field public final B:Lokio/BufferedSource;

.field public H:J

.field public K:I

.field public O:Lׅ/jt0;

.field public P:Z

.field public final X:Z

.field public final p:Lokio/Buffer;

.field public final x:Z

.field public y:Z

.field public final О:Lokio/Buffer;

.field public Р:Z

.field public final о:[B

.field public р:Z


# direct methods
.method public constructor <init>(Lokio/BufferedSource;Lׅ/la1;ZZ)V
    .locals 1

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "frameCallback"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lׅ/g92;->B:Lokio/BufferedSource;

    .line 15
    .line 16
    iput-object p2, p0, Lׅ/g92;->A:Lׅ/f92;

    .line 17
    .line 18
    iput-boolean p3, p0, Lׅ/g92;->X:Z

    .line 19
    .line 20
    iput-boolean p4, p0, Lׅ/g92;->x:Z

    .line 21
    .line 22
    new-instance p1, Lokio/Buffer;

    .line 23
    .line 24
    invoke-direct {p1}, Lokio/Buffer;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lׅ/g92;->p:Lokio/Buffer;

    .line 28
    .line 29
    new-instance p1, Lokio/Buffer;

    .line 30
    .line 31
    invoke-direct {p1}, Lokio/Buffer;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lׅ/g92;->О:Lokio/Buffer;

    .line 35
    .line 36
    const/4 p1, 0x0

    .line 37
    iput-object p1, p0, Lׅ/g92;->о:[B

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 8

    .line 1
    iget-wide v0, p0, Lׅ/g92;->H:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-lez v4, :cond_0

    .line 8
    .line 9
    iget-object v4, p0, Lׅ/g92;->B:Lokio/BufferedSource;

    .line 10
    .line 11
    iget-object v5, p0, Lׅ/g92;->p:Lokio/Buffer;

    .line 12
    .line 13
    invoke-interface {v4, v5, v0, v1}, Lokio/BufferedSource;->readFully(Lokio/Buffer;J)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lׅ/g92;->K:I

    .line 17
    .line 18
    packed-switch v0, :pswitch_data_0

    .line 19
    .line 20
    .line 21
    new-instance v0, Ljava/net/ProtocolException;

    .line 22
    .line 23
    iget v1, p0, Lׅ/g92;->K:I

    .line 24
    .line 25
    sget-object v2, Lׅ/vb2;->В:Ljava/util/TimeZone;

    .line 26
    .line 27
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const-string v2, "Unknown control opcode: "

    .line 32
    .line 33
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v0

    .line 41
    :pswitch_0
    iget-object v0, p0, Lׅ/g92;->A:Lׅ/f92;

    .line 42
    .line 43
    iget-object v1, p0, Lׅ/g92;->p:Lokio/Buffer;

    .line 44
    .line 45
    invoke-virtual {v1}, Lokio/Buffer;->readByteString()Lokio/ByteString;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v0, Lׅ/la1;

    .line 50
    .line 51
    monitor-enter v0

    .line 52
    :try_start_0
    const-string v2, "payload"

    .line 53
    .line 54
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const/4 v1, 0x0

    .line 58
    iput-boolean v1, v0, Lׅ/la1;->С:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    monitor-exit v0

    .line 61
    return-void

    .line 62
    :catchall_0
    move-exception v1

    .line 63
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 64
    throw v1

    .line 65
    :pswitch_1
    iget-object v0, p0, Lׅ/g92;->A:Lׅ/f92;

    .line 66
    .line 67
    iget-object v1, p0, Lׅ/g92;->p:Lokio/Buffer;

    .line 68
    .line 69
    invoke-virtual {v1}, Lokio/Buffer;->readByteString()Lokio/ByteString;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    check-cast v0, Lׅ/la1;

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Lׅ/la1;->Х(Lokio/ByteString;)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :pswitch_2
    const-string v0, ""

    .line 80
    .line 81
    iget-object v1, p0, Lׅ/g92;->p:Lokio/Buffer;

    .line 82
    .line 83
    invoke-virtual {v1}, Lokio/Buffer;->size()J

    .line 84
    .line 85
    .line 86
    move-result-wide v4

    .line 87
    const-wide/16 v6, 0x1

    .line 88
    .line 89
    cmp-long v1, v4, v6

    .line 90
    .line 91
    if-eqz v1, :cond_7

    .line 92
    .line 93
    cmp-long v1, v4, v2

    .line 94
    .line 95
    if-eqz v1, :cond_6

    .line 96
    .line 97
    iget-object v0, p0, Lׅ/g92;->p:Lokio/Buffer;

    .line 98
    .line 99
    invoke-virtual {v0}, Lokio/Buffer;->readShort()S

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    iget-object v1, p0, Lׅ/g92;->p:Lokio/Buffer;

    .line 104
    .line 105
    invoke-virtual {v1}, Lokio/Buffer;->readUtf8()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    const/16 v2, 0x3e8

    .line 110
    .line 111
    if-lt v0, v2, :cond_4

    .line 112
    .line 113
    const/16 v2, 0x1388

    .line 114
    .line 115
    if-lt v0, v2, :cond_1

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_1
    const/16 v2, 0x3ec

    .line 119
    .line 120
    if-gt v2, v0, :cond_2

    .line 121
    .line 122
    const/16 v2, 0x3ef

    .line 123
    .line 124
    if-ge v0, v2, :cond_2

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_2
    const/16 v2, 0x3f7

    .line 128
    .line 129
    if-gt v2, v0, :cond_3

    .line 130
    .line 131
    const/16 v2, 0xbb8

    .line 132
    .line 133
    if-ge v0, v2, :cond_3

    .line 134
    .line 135
    :goto_0
    const-string v2, "Code "

    .line 136
    .line 137
    const-string v3, " is reserved and may not be used."

    .line 138
    .line 139
    invoke-static {v0, v2, v3}, Lׅ/hw1;->y(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    goto :goto_2

    .line 144
    :cond_3
    const/4 v2, 0x0

    .line 145
    goto :goto_2

    .line 146
    :cond_4
    :goto_1
    const-string v2, "Code must be in range [1000,5000): "

    .line 147
    .line 148
    invoke-static {v0, v2}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    :goto_2
    if-nez v2, :cond_5

    .line 153
    .line 154
    goto :goto_3

    .line 155
    :cond_5
    new-instance v0, Ljava/net/ProtocolException;

    .line 156
    .line 157
    invoke-direct {v0, v2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    throw v0

    .line 161
    :cond_6
    const/16 v1, 0x3ed

    .line 162
    .line 163
    move-object v1, v0

    .line 164
    const/16 v0, 0x3ed

    .line 165
    .line 166
    :goto_3
    iget-object v2, p0, Lׅ/g92;->A:Lׅ/f92;

    .line 167
    .line 168
    check-cast v2, Lׅ/la1;

    .line 169
    .line 170
    invoke-virtual {v2, v0, v1}, Lׅ/la1;->х(ILjava/lang/String;)V

    .line 171
    .line 172
    .line 173
    const/4 v0, 0x1

    .line 174
    iput-boolean v0, p0, Lׅ/g92;->y:Z

    .line 175
    .line 176
    return-void

    .line 177
    :cond_7
    new-instance v0, Ljava/net/ProtocolException;

    .line 178
    .line 179
    const-string v1, "Malformed close payload length of 1."

    .line 180
    .line 181
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    throw v0

    .line 185
    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/g92;->O:Lׅ/jt0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lׅ/tb2;->B(Ljava/io/Closeable;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/g92;->B:Lokio/BufferedSource;

    .line 9
    .line 10
    invoke-static {v0}, Lׅ/tb2;->B(Ljava/io/Closeable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final А()V
    .locals 8

    .line 1
    iget-boolean v0, p0, Lׅ/g92;->y:Z

    .line 2
    .line 3
    if-nez v0, :cond_13

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/g92;->B:Lokio/BufferedSource;

    .line 6
    .line 7
    invoke-interface {v0}, Lokio/Source;->timeout()Lokio/Timeout;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Lokio/Timeout;->timeoutNanos()J

    .line 12
    .line 13
    .line 14
    move-result-wide v1

    .line 15
    invoke-interface {v0}, Lokio/Source;->timeout()Lokio/Timeout;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {v3}, Lokio/Timeout;->clearTimeout()Lokio/Timeout;

    .line 20
    .line 21
    .line 22
    :try_start_0
    invoke-interface {v0}, Lokio/BufferedSource;->readByte()B

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    sget-object v4, Lׅ/tb2;->В:[B
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    invoke-interface {v0}, Lokio/Source;->timeout()Lokio/Timeout;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    sget-object v5, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 33
    .line 34
    invoke-virtual {v4, v1, v2, v5}, Lokio/Timeout;->timeout(JLjava/util/concurrent/TimeUnit;)Lokio/Timeout;

    .line 35
    .line 36
    .line 37
    and-int/lit8 v1, v3, 0xf

    .line 38
    .line 39
    iput v1, p0, Lׅ/g92;->K:I

    .line 40
    .line 41
    and-int/lit16 v2, v3, 0x80

    .line 42
    .line 43
    const/4 v4, 0x1

    .line 44
    const/4 v5, 0x0

    .line 45
    if-eqz v2, :cond_0

    .line 46
    .line 47
    const/4 v2, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 v2, 0x0

    .line 50
    :goto_0
    iput-boolean v2, p0, Lׅ/g92;->Р:Z

    .line 51
    .line 52
    and-int/lit8 v6, v3, 0x8

    .line 53
    .line 54
    if-eqz v6, :cond_1

    .line 55
    .line 56
    const/4 v6, 0x1

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    const/4 v6, 0x0

    .line 59
    :goto_1
    iput-boolean v6, p0, Lׅ/g92;->P:Z

    .line 60
    .line 61
    if-eqz v6, :cond_3

    .line 62
    .line 63
    if-eqz v2, :cond_2

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_2
    new-instance v0, Ljava/net/ProtocolException;

    .line 67
    .line 68
    const-string v1, "Control frames must be final."

    .line 69
    .line 70
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw v0

    .line 74
    :cond_3
    :goto_2
    and-int/lit8 v2, v3, 0x40

    .line 75
    .line 76
    if-eqz v2, :cond_4

    .line 77
    .line 78
    const/4 v2, 0x1

    .line 79
    goto :goto_3

    .line 80
    :cond_4
    const/4 v2, 0x0

    .line 81
    :goto_3
    const-string v6, "Unexpected rsv1 flag"

    .line 82
    .line 83
    if-eq v1, v4, :cond_6

    .line 84
    .line 85
    const/4 v7, 0x2

    .line 86
    if-eq v1, v7, :cond_6

    .line 87
    .line 88
    if-nez v2, :cond_5

    .line 89
    .line 90
    goto :goto_5

    .line 91
    :cond_5
    new-instance v0, Ljava/net/ProtocolException;

    .line 92
    .line 93
    invoke-direct {v0, v6}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw v0

    .line 97
    :cond_6
    if-eqz v2, :cond_8

    .line 98
    .line 99
    iget-boolean v1, p0, Lׅ/g92;->X:Z

    .line 100
    .line 101
    if-eqz v1, :cond_7

    .line 102
    .line 103
    const/4 v1, 0x1

    .line 104
    goto :goto_4

    .line 105
    :cond_7
    new-instance v0, Ljava/net/ProtocolException;

    .line 106
    .line 107
    invoke-direct {v0, v6}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw v0

    .line 111
    :cond_8
    const/4 v1, 0x0

    .line 112
    :goto_4
    iput-boolean v1, p0, Lׅ/g92;->р:Z

    .line 113
    .line 114
    :goto_5
    and-int/lit8 v1, v3, 0x20

    .line 115
    .line 116
    if-nez v1, :cond_12

    .line 117
    .line 118
    and-int/lit8 v1, v3, 0x10

    .line 119
    .line 120
    if-nez v1, :cond_11

    .line 121
    .line 122
    invoke-interface {v0}, Lokio/BufferedSource;->readByte()B

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    and-int/lit16 v2, v1, 0x80

    .line 127
    .line 128
    if-eqz v2, :cond_9

    .line 129
    .line 130
    const/4 v5, 0x1

    .line 131
    :cond_9
    if-eq v5, v4, :cond_10

    .line 132
    .line 133
    and-int/lit8 v1, v1, 0x7f

    .line 134
    .line 135
    int-to-long v1, v1

    .line 136
    iput-wide v1, p0, Lׅ/g92;->H:J

    .line 137
    .line 138
    const-wide/16 v3, 0x7e

    .line 139
    .line 140
    cmp-long v6, v1, v3

    .line 141
    .line 142
    if-nez v6, :cond_a

    .line 143
    .line 144
    invoke-interface {v0}, Lokio/BufferedSource;->readShort()S

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    const v2, 0xffff

    .line 149
    .line 150
    .line 151
    and-int/2addr v1, v2

    .line 152
    int-to-long v1, v1

    .line 153
    iput-wide v1, p0, Lׅ/g92;->H:J

    .line 154
    .line 155
    goto :goto_6

    .line 156
    :cond_a
    const-wide/16 v3, 0x7f

    .line 157
    .line 158
    cmp-long v6, v1, v3

    .line 159
    .line 160
    if-nez v6, :cond_c

    .line 161
    .line 162
    invoke-interface {v0}, Lokio/BufferedSource;->readLong()J

    .line 163
    .line 164
    .line 165
    move-result-wide v1

    .line 166
    iput-wide v1, p0, Lׅ/g92;->H:J

    .line 167
    .line 168
    const-wide/16 v3, 0x0

    .line 169
    .line 170
    cmp-long v6, v1, v3

    .line 171
    .line 172
    if-ltz v6, :cond_b

    .line 173
    .line 174
    goto :goto_6

    .line 175
    :cond_b
    new-instance v0, Ljava/net/ProtocolException;

    .line 176
    .line 177
    new-instance v1, Ljava/lang/StringBuilder;

    .line 178
    .line 179
    const-string v2, "Frame length 0x"

    .line 180
    .line 181
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    iget-wide v2, p0, Lׅ/g92;->H:J

    .line 185
    .line 186
    sget-object v4, Lׅ/vb2;->В:Ljava/util/TimeZone;

    .line 187
    .line 188
    invoke-static {v2, v3}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    const-string v2, " > 0x7FFFFFFFFFFFFFFF"

    .line 196
    .line 197
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    throw v0

    .line 208
    :cond_c
    :goto_6
    iget-boolean v1, p0, Lׅ/g92;->P:Z

    .line 209
    .line 210
    if-eqz v1, :cond_e

    .line 211
    .line 212
    iget-wide v1, p0, Lׅ/g92;->H:J

    .line 213
    .line 214
    const-wide/16 v3, 0x7d

    .line 215
    .line 216
    cmp-long v6, v1, v3

    .line 217
    .line 218
    if-gtz v6, :cond_d

    .line 219
    .line 220
    goto :goto_7

    .line 221
    :cond_d
    new-instance v0, Ljava/net/ProtocolException;

    .line 222
    .line 223
    const-string v1, "Control frame must be less than 125B."

    .line 224
    .line 225
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    throw v0

    .line 229
    :cond_e
    :goto_7
    if-eqz v5, :cond_f

    .line 230
    .line 231
    iget-object v1, p0, Lׅ/g92;->о:[B

    .line 232
    .line 233
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    invoke-interface {v0, v1}, Lokio/BufferedSource;->readFully([B)V

    .line 237
    .line 238
    .line 239
    :cond_f
    return-void

    .line 240
    :cond_10
    new-instance v0, Ljava/net/ProtocolException;

    .line 241
    .line 242
    const-string v1, "Server-sent frames must not be masked."

    .line 243
    .line 244
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    throw v0

    .line 248
    :cond_11
    new-instance v0, Ljava/net/ProtocolException;

    .line 249
    .line 250
    const-string v1, "Unexpected rsv3 flag"

    .line 251
    .line 252
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    throw v0

    .line 256
    :cond_12
    new-instance v0, Ljava/net/ProtocolException;

    .line 257
    .line 258
    const-string v1, "Unexpected rsv2 flag"

    .line 259
    .line 260
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    throw v0

    .line 264
    :catchall_0
    move-exception v3

    .line 265
    invoke-interface {v0}, Lokio/Source;->timeout()Lokio/Timeout;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    sget-object v4, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 270
    .line 271
    invoke-virtual {v0, v1, v2, v4}, Lokio/Timeout;->timeout(JLjava/util/concurrent/TimeUnit;)Lokio/Timeout;

    .line 272
    .line 273
    .line 274
    throw v3

    .line 275
    :cond_13
    new-instance v0, Ljava/io/IOException;

    .line 276
    .line 277
    const-string v1, "closed"

    .line 278
    .line 279
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    throw v0
.end method

.method public final В()V
    .locals 12

    .line 1
    invoke-virtual {p0}, Lׅ/g92;->А()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lׅ/g92;->P:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lׅ/g92;->B()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget v0, p0, Lׅ/g92;->K:I

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    if-eq v0, v1, :cond_2

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-ne v0, v2, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    new-instance v1, Ljava/net/ProtocolException;

    .line 22
    .line 23
    sget-object v2, Lׅ/vb2;->В:Ljava/util/TimeZone;

    .line 24
    .line 25
    invoke-static {v0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v2, "Unknown opcode: "

    .line 30
    .line 31
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-direct {v1, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw v1

    .line 39
    :cond_2
    :goto_0
    iget-boolean v2, p0, Lׅ/g92;->y:Z

    .line 40
    .line 41
    if-nez v2, :cond_11

    .line 42
    .line 43
    iget-wide v2, p0, Lׅ/g92;->H:J

    .line 44
    .line 45
    const-wide/16 v4, 0x0

    .line 46
    .line 47
    iget-object v6, p0, Lׅ/g92;->О:Lokio/Buffer;

    .line 48
    .line 49
    cmp-long v7, v2, v4

    .line 50
    .line 51
    if-lez v7, :cond_3

    .line 52
    .line 53
    iget-object v7, p0, Lׅ/g92;->B:Lokio/BufferedSource;

    .line 54
    .line 55
    invoke-interface {v7, v6, v2, v3}, Lokio/BufferedSource;->readFully(Lokio/Buffer;J)V

    .line 56
    .line 57
    .line 58
    :cond_3
    iget-boolean v2, p0, Lׅ/g92;->Р:Z

    .line 59
    .line 60
    if-nez v2, :cond_7

    .line 61
    .line 62
    :goto_1
    iget-boolean v2, p0, Lׅ/g92;->y:Z

    .line 63
    .line 64
    if-nez v2, :cond_5

    .line 65
    .line 66
    invoke-virtual {p0}, Lׅ/g92;->А()V

    .line 67
    .line 68
    .line 69
    iget-boolean v2, p0, Lׅ/g92;->P:Z

    .line 70
    .line 71
    if-nez v2, :cond_4

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_4
    invoke-virtual {p0}, Lׅ/g92;->B()V

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_5
    :goto_2
    iget v2, p0, Lׅ/g92;->K:I

    .line 79
    .line 80
    if-nez v2, :cond_6

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_6
    new-instance v0, Ljava/net/ProtocolException;

    .line 84
    .line 85
    iget v1, p0, Lׅ/g92;->K:I

    .line 86
    .line 87
    sget-object v2, Lׅ/vb2;->В:Ljava/util/TimeZone;

    .line 88
    .line 89
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    const-string v2, "Expected continuation opcode. Got: "

    .line 94
    .line 95
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    throw v0

    .line 103
    :cond_7
    iget-boolean v2, p0, Lׅ/g92;->р:Z

    .line 104
    .line 105
    if-eqz v2, :cond_f

    .line 106
    .line 107
    iget-object v2, p0, Lׅ/g92;->O:Lׅ/jt0;

    .line 108
    .line 109
    if-nez v2, :cond_8

    .line 110
    .line 111
    new-instance v2, Lׅ/jt0;

    .line 112
    .line 113
    iget-boolean v3, p0, Lׅ/g92;->x:Z

    .line 114
    .line 115
    invoke-direct {v2, v3}, Lׅ/jt0;-><init>(Z)V

    .line 116
    .line 117
    .line 118
    iput-object v2, p0, Lׅ/g92;->O:Lׅ/jt0;

    .line 119
    .line 120
    :cond_8
    const-string v3, "buffer"

    .line 121
    .line 122
    invoke-static {v6, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    iget-object v3, v2, Lׅ/jt0;->A:Lokio/Buffer;

    .line 126
    .line 127
    invoke-virtual {v3}, Lokio/Buffer;->size()J

    .line 128
    .line 129
    .line 130
    move-result-wide v7

    .line 131
    cmp-long v9, v7, v4

    .line 132
    .line 133
    if-nez v9, :cond_e

    .line 134
    .line 135
    iget-object v4, v2, Lׅ/jt0;->X:Ljava/util/zip/Inflater;

    .line 136
    .line 137
    if-nez v4, :cond_9

    .line 138
    .line 139
    new-instance v4, Ljava/util/zip/Inflater;

    .line 140
    .line 141
    invoke-direct {v4, v1}, Ljava/util/zip/Inflater;-><init>(Z)V

    .line 142
    .line 143
    .line 144
    iput-object v4, v2, Lׅ/jt0;->X:Ljava/util/zip/Inflater;

    .line 145
    .line 146
    :cond_9
    iget-object v5, v2, Lׅ/jt0;->x:Lokio/InflaterSource;

    .line 147
    .line 148
    if-nez v5, :cond_a

    .line 149
    .line 150
    new-instance v5, Lokio/InflaterSource;

    .line 151
    .line 152
    invoke-direct {v5, v3, v4}, Lokio/InflaterSource;-><init>(Lokio/Source;Ljava/util/zip/Inflater;)V

    .line 153
    .line 154
    .line 155
    iput-object v5, v2, Lׅ/jt0;->x:Lokio/InflaterSource;

    .line 156
    .line 157
    :cond_a
    iget-boolean v7, v2, Lׅ/jt0;->B:Z

    .line 158
    .line 159
    if-eqz v7, :cond_b

    .line 160
    .line 161
    invoke-virtual {v4}, Ljava/util/zip/Inflater;->reset()V

    .line 162
    .line 163
    .line 164
    :cond_b
    invoke-virtual {v3, v6}, Lokio/Buffer;->writeAll(Lokio/Source;)J

    .line 165
    .line 166
    .line 167
    const v7, 0xffff

    .line 168
    .line 169
    .line 170
    invoke-virtual {v3, v7}, Lokio/Buffer;->writeInt(I)Lokio/Buffer;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v4}, Ljava/util/zip/Inflater;->getBytesRead()J

    .line 174
    .line 175
    .line 176
    move-result-wide v7

    .line 177
    invoke-virtual {v3}, Lokio/Buffer;->size()J

    .line 178
    .line 179
    .line 180
    move-result-wide v9

    .line 181
    add-long/2addr v9, v7

    .line 182
    :cond_c
    const-wide v7, 0x7fffffffffffffffL

    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    invoke-virtual {v5, v6, v7, v8}, Lokio/InflaterSource;->readOrInflate(Lokio/Buffer;J)J

    .line 188
    .line 189
    .line 190
    invoke-virtual {v4}, Ljava/util/zip/Inflater;->getBytesRead()J

    .line 191
    .line 192
    .line 193
    move-result-wide v7

    .line 194
    cmp-long v11, v7, v9

    .line 195
    .line 196
    if-gez v11, :cond_d

    .line 197
    .line 198
    invoke-virtual {v4}, Ljava/util/zip/Inflater;->finished()Z

    .line 199
    .line 200
    .line 201
    move-result v7

    .line 202
    if-eqz v7, :cond_c

    .line 203
    .line 204
    :cond_d
    invoke-virtual {v4}, Ljava/util/zip/Inflater;->getBytesRead()J

    .line 205
    .line 206
    .line 207
    move-result-wide v7

    .line 208
    cmp-long v4, v7, v9

    .line 209
    .line 210
    if-gez v4, :cond_f

    .line 211
    .line 212
    invoke-virtual {v3}, Lokio/Buffer;->clear()V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v5}, Lokio/InflaterSource;->close()V

    .line 216
    .line 217
    .line 218
    const/4 v3, 0x0

    .line 219
    iput-object v3, v2, Lׅ/jt0;->x:Lokio/InflaterSource;

    .line 220
    .line 221
    iput-object v3, v2, Lׅ/jt0;->X:Ljava/util/zip/Inflater;

    .line 222
    .line 223
    goto :goto_3

    .line 224
    :cond_e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 225
    .line 226
    const-string v1, "Failed requirement."

    .line 227
    .line 228
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    throw v0

    .line 232
    :cond_f
    :goto_3
    iget-object v2, p0, Lׅ/g92;->A:Lׅ/f92;

    .line 233
    .line 234
    if-ne v0, v1, :cond_10

    .line 235
    .line 236
    invoke-virtual {v6}, Lokio/Buffer;->readUtf8()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    check-cast v2, Lׅ/la1;

    .line 241
    .line 242
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 243
    .line 244
    .line 245
    const-string v1, "text"

    .line 246
    .line 247
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    iget-object v1, v2, Lׅ/la1;->B:Lokhttp3/WebSocketListener;

    .line 251
    .line 252
    invoke-virtual {v1, v2, v0}, Lokhttp3/WebSocketListener;->onMessage(Lokhttp3/WebSocket;Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    return-void

    .line 256
    :cond_10
    invoke-virtual {v6}, Lokio/Buffer;->readByteString()Lokio/ByteString;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    check-cast v2, Lׅ/la1;

    .line 261
    .line 262
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 263
    .line 264
    .line 265
    const-string v1, "bytes"

    .line 266
    .line 267
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    iget-object v1, v2, Lׅ/la1;->B:Lokhttp3/WebSocketListener;

    .line 271
    .line 272
    invoke-virtual {v1, v2, v0}, Lokhttp3/WebSocketListener;->onMessage(Lokhttp3/WebSocket;Lokio/ByteString;)V

    .line 273
    .line 274
    .line 275
    return-void

    .line 276
    :cond_11
    new-instance v0, Ljava/io/IOException;

    .line 277
    .line 278
    const-string v1, "closed"

    .line 279
    .line 280
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    throw v0
.end method
