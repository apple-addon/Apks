.class public abstract LOb/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;
.implements Ljava/lang/AutoCloseable;


# static fields
.field public static i:I

.field public static final j:Lorg/slf4j/Logger;


# instance fields
.field public volatile a:I

.field public b:Ljava/lang/String;

.field public volatile c:Ljava/lang/Thread;

.field public volatile d:LOb/g;

.field public final e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;

.field public final g:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Long;",
            "LOb/e;",
            ">;"
        }
    .end annotation
.end field

.field public final h:Ljava/util/concurrent/atomic/AtomicLong;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LOb/f;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LOb/f;->j:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, LOb/f;->a:I

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v1, "Transport"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    sget v1, LOb/f;->i:I

    .line 18
    .line 19
    add-int/lit8 v2, v1, 0x1

    .line 20
    .line 21
    sput v2, LOb/f;->i:I

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, LOb/f;->b:Ljava/lang/String;

    .line 31
    .line 32
    new-instance v0, Ljava/lang/Object;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, LOb/f;->e:Ljava/lang/Object;

    .line 38
    .line 39
    new-instance v0, Ljava/lang/Object;

    .line 40
    .line 41
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, LOb/f;->f:Ljava/lang/Object;

    .line 45
    .line 46
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 47
    .line 48
    const/16 v1, 0xa

    .line 49
    .line 50
    invoke-direct {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(I)V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, LOb/f;->g:Ljava/util/Map;

    .line 54
    .line 55
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    .line 56
    .line 57
    const-wide/16 v1, 0x1

    .line 58
    .line 59
    invoke-direct {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    .line 60
    .line 61
    .line 62
    iput-object v0, p0, LOb/f;->h:Ljava/util/concurrent/atomic/AtomicLong;

    .line 63
    .line 64
    return-void
.end method

.method public static i0(Ljava/io/InputStream;[BII)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    add-int v0, p2, p3

    .line 2
    .line 3
    array-length v1, p1

    .line 4
    if-gt v0, v1, :cond_2

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    :goto_0
    if-ge v0, p3, :cond_1

    .line 8
    .line 9
    add-int v1, p2, v0

    .line 10
    .line 11
    sub-int v2, p3, v0

    .line 12
    .line 13
    invoke-virtual {p0, p1, v1, v2}, Ljava/io/InputStream;->read([BII)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-gtz v1, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    add-int/2addr v0, v1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    :goto_1
    return v0

    .line 23
    :cond_2
    new-instance p0, Ljava/io/IOException;

    .line 24
    .line 25
    new-instance p2, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v0, "Buffer too short, bufsize "

    .line 31
    .line 32
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    array-length p1, p1

    .line 36
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string p1, " read "

    .line 40
    .line 41
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0
.end method


# virtual methods
.method public C()J
    .locals 2

    .line 1
    iget-object v0, p0, LOb/f;->h:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public D(LOb/c;LOb/e;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "LOb/e;",
            ">(",
            "LOb/c;",
            "TT;)Z"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public H()Z
    .locals 2

    .line 1
    iget v0, p0, LOb/f;->a:I

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    iget v0, p0, LOb/f;->a:I

    .line 7
    .line 8
    const/4 v1, 0x6

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    :goto_1
    return v0
.end method

.method public final J()V
    .locals 9

    .line 1
    :goto_0
    iget-object v0, p0, LOb/f;->c:Ljava/lang/Thread;

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-ne v0, v1, :cond_e

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    const/4 v1, 0x0

    .line 11
    :try_start_0
    iget-object v2, p0, LOb/f;->e:Ljava/lang/Object;

    .line 12
    .line 13
    monitor-enter v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 14
    :try_start_1
    invoke-virtual {p0}, LOb/f;->a0()Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    move-result-object v3
    :try_end_1
    .catch Ljava/net/SocketTimeoutException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 18
    if-nez v3, :cond_1

    .line 19
    .line 20
    :try_start_2
    monitor-enter p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 21
    :try_start_3
    iget-object v3, p0, LOb/f;->g:Ljava/util/Map;

    .line 22
    .line 23
    invoke-interface {v3}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_0

    .line 36
    .line 37
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, LOb/e;

    .line 42
    .line 43
    invoke-interface {v4}, LOb/e;->a()V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :catchall_0
    move-exception v3

    .line 48
    goto :goto_2

    .line 49
    :cond_0
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 50
    :try_start_4
    new-instance v3, Ljava/io/IOException;

    .line 51
    .line 52
    const-string v4, "end of stream"

    .line 53
    .line 54
    invoke-direct {v3, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 58
    :catchall_1
    move-exception v3

    .line 59
    goto/16 :goto_5

    .line 60
    .line 61
    :goto_2
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 62
    :try_start_6
    throw v3

    .line 63
    :cond_1
    iget-object v4, p0, LOb/f;->g:Ljava/util/Map;

    .line 64
    .line 65
    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    check-cast v4, LOb/e;

    .line 70
    .line 71
    if-nez v4, :cond_3

    .line 72
    .line 73
    sget-object v4, LOb/f;->j:Lorg/slf4j/Logger;

    .line 74
    .line 75
    invoke-interface {v4}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    if-eqz v5, :cond_2

    .line 80
    .line 81
    new-instance v5, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 84
    .line 85
    .line 86
    const-string v6, "Unexpected message id, skipping message "

    .line 87
    .line 88
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    invoke-interface {v4, v5}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    :cond_2
    invoke-virtual {p0, v3}, LOb/f;->s(Ljava/lang/Long;)V

    .line 102
    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_3
    invoke-virtual {p0, v4}, LOb/f;->k(LOb/e;)V

    .line 106
    .line 107
    .line 108
    invoke-interface {v4}, LOb/e;->w()V

    .line 109
    .line 110
    .line 111
    :goto_3
    monitor-exit v2

    .line 112
    goto :goto_0

    .line 113
    :catch_0
    move-exception v3

    .line 114
    sget-object v4, LOb/f;->j:Lorg/slf4j/Logger;

    .line 115
    .line 116
    const-string v5, "Socket timeout during peekKey"

    .line 117
    .line 118
    invoke-interface {v4, v5, v3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0}, LOb/f;->C()J

    .line 122
    .line 123
    .line 124
    move-result-wide v4

    .line 125
    const-wide/16 v6, 0x0

    .line 126
    .line 127
    cmp-long v8, v4, v6

    .line 128
    .line 129
    if-lez v8, :cond_6

    .line 130
    .line 131
    sget-object v3, LOb/f;->j:Lorg/slf4j/Logger;

    .line 132
    .line 133
    invoke-interface {v3}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    if-eqz v4, :cond_4

    .line 138
    .line 139
    new-instance v4, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 142
    .line 143
    .line 144
    const-string v5, "Transport still in use, no idle timeout "

    .line 145
    .line 146
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    invoke-interface {v3, v4}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    :cond_4
    iget-object v3, p0, LOb/f;->g:Ljava/util/Map;

    .line 160
    .line 161
    invoke-interface {v3}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 170
    .line 171
    .line 172
    move-result v4

    .line 173
    if-eqz v4, :cond_5

    .line 174
    .line 175
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v4

    .line 179
    check-cast v4, LOb/e;

    .line 180
    .line 181
    monitor-enter v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 182
    :try_start_7
    invoke-virtual {v4}, Ljava/lang/Object;->notifyAll()V

    .line 183
    .line 184
    .line 185
    monitor-exit v4

    .line 186
    goto :goto_4

    .line 187
    :catchall_2
    move-exception v3

    .line 188
    monitor-exit v4
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 189
    :try_start_8
    throw v3

    .line 190
    :cond_5
    monitor-exit v2

    .line 191
    goto/16 :goto_0

    .line 192
    .line 193
    :cond_6
    sget-object v4, LOb/f;->j:Lorg/slf4j/Logger;

    .line 194
    .line 195
    invoke-interface {v4}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 196
    .line 197
    .line 198
    move-result v5

    .line 199
    if-eqz v5, :cond_7

    .line 200
    .line 201
    const-string v5, "Idle timeout on %s"

    .line 202
    .line 203
    new-array v6, v0, [Ljava/lang/Object;

    .line 204
    .line 205
    iget-object v7, p0, LOb/f;->b:Ljava/lang/String;

    .line 206
    .line 207
    aput-object v7, v6, v1

    .line 208
    .line 209
    invoke-static {v5, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v5

    .line 213
    invoke-interface {v4, v5}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    :cond_7
    throw v3

    .line 217
    :goto_5
    monitor-exit v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 218
    :try_start_9
    throw v3
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_1

    .line 219
    :catch_1
    move-exception v2

    .line 220
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v3

    .line 224
    instance-of v4, v2, Ljava/net/SocketTimeoutException;

    .line 225
    .line 226
    if-nez v4, :cond_9

    .line 227
    .line 228
    if-eqz v3, :cond_8

    .line 229
    .line 230
    const-string v4, "Read timed out"

    .line 231
    .line 232
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v4

    .line 236
    if-eqz v4, :cond_8

    .line 237
    .line 238
    goto :goto_6

    .line 239
    :cond_8
    const/4 v4, 0x0

    .line 240
    goto :goto_7

    .line 241
    :cond_9
    :goto_6
    const/4 v4, 0x1

    .line 242
    :goto_7
    if-eqz v3, :cond_a

    .line 243
    .line 244
    const-string v5, "Socket closed"

    .line 245
    .line 246
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result v3

    .line 250
    if-eqz v3, :cond_a

    .line 251
    .line 252
    sget-object v3, LOb/f;->j:Lorg/slf4j/Logger;

    .line 253
    .line 254
    const-string v5, "Remote closed connection"

    .line 255
    .line 256
    invoke-interface {v3, v5}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    goto :goto_8

    .line 260
    :cond_a
    if-eqz v4, :cond_b

    .line 261
    .line 262
    sget-object v3, LOb/f;->j:Lorg/slf4j/Logger;

    .line 263
    .line 264
    const-string v5, "socket timeout in non peek state"

    .line 265
    .line 266
    invoke-interface {v3, v5, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 267
    .line 268
    .line 269
    goto :goto_8

    .line 270
    :cond_b
    sget-object v3, LOb/f;->j:Lorg/slf4j/Logger;

    .line 271
    .line 272
    const-string v5, "recv failed"

    .line 273
    .line 274
    invoke-interface {v3, v5, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 275
    .line 276
    .line 277
    :goto_8
    monitor-enter p0

    .line 278
    xor-int/lit8 v3, v4, 0x1

    .line 279
    .line 280
    :try_start_a
    invoke-virtual {p0, v3, v1}, LOb/f;->J0(ZZ)Z
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_2
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 281
    .line 282
    .line 283
    goto :goto_9

    .line 284
    :catchall_3
    move-exception v0

    .line 285
    goto :goto_c

    .line 286
    :catch_2
    move-exception v3

    .line 287
    :try_start_b
    invoke-virtual {v2, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 288
    .line 289
    .line 290
    sget-object v4, LOb/f;->j:Lorg/slf4j/Logger;

    .line 291
    .line 292
    const-string v5, "Failed to disconnect"

    .line 293
    .line 294
    invoke-interface {v4, v5, v3}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 295
    .line 296
    .line 297
    :goto_9
    sget-object v3, LOb/f;->j:Lorg/slf4j/Logger;

    .line 298
    .line 299
    const-string v4, "Disconnected"

    .line 300
    .line 301
    invoke-interface {v3, v4}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    iget-object v3, p0, LOb/f;->g:Ljava/util/Map;

    .line 305
    .line 306
    invoke-interface {v3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 307
    .line 308
    .line 309
    move-result-object v3

    .line 310
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 311
    .line 312
    .line 313
    move-result-object v3

    .line 314
    :goto_a
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 315
    .line 316
    .line 317
    move-result v4

    .line 318
    if-eqz v4, :cond_c

    .line 319
    .line 320
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v1

    .line 324
    check-cast v1, Ljava/util/Map$Entry;

    .line 325
    .line 326
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v1

    .line 330
    check-cast v1, LOb/e;

    .line 331
    .line 332
    invoke-interface {v1, v2}, LOb/e;->n(Ljava/lang/Exception;)V

    .line 333
    .line 334
    .line 335
    invoke-interface {v3}, Ljava/util/Iterator;->remove()V

    .line 336
    .line 337
    .line 338
    const/4 v1, 0x1

    .line 339
    goto :goto_a

    .line 340
    :cond_c
    if-eqz v1, :cond_d

    .line 341
    .line 342
    sget-object v0, LOb/f;->j:Lorg/slf4j/Logger;

    .line 343
    .line 344
    const-string v1, "Notified clients"

    .line 345
    .line 346
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    goto :goto_b

    .line 350
    :cond_d
    sget-object v0, LOb/f;->j:Lorg/slf4j/Logger;

    .line 351
    .line 352
    const-string v1, "Exception without a request pending"

    .line 353
    .line 354
    invoke-interface {v0, v1, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 355
    .line 356
    .line 357
    :goto_b
    monitor-exit p0

    .line 358
    return-void

    .line 359
    :goto_c
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 360
    throw v0

    .line 361
    :cond_e
    return-void
.end method

.method public declared-synchronized J0(ZZ)Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, LOb/f;->a:I

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    if-eqz v0, :cond_5

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x5

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x6

    .line 11
    if-eq v0, v2, :cond_1

    .line 12
    .line 13
    const/4 v2, 0x3

    .line 14
    if-eq v0, v2, :cond_2

    .line 15
    .line 16
    const/4 p1, 0x4

    .line 17
    if-eq v0, p1, :cond_0

    .line 18
    .line 19
    if-eq v0, v3, :cond_5

    .line 20
    .line 21
    if-eq v0, v5, :cond_5

    .line 22
    .line 23
    sget-object p1, LOb/f;->j:Lorg/slf4j/Logger;

    .line 24
    .line 25
    new-instance p2, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v0, "Invalid state: "

    .line 31
    .line 32
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget v0, p0, LOb/f;->a:I

    .line 36
    .line 37
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iput-object v4, p0, LOb/f;->c:Ljava/lang/Thread;

    .line 48
    .line 49
    iput v5, p0, LOb/f;->a:I

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :catchall_0
    move-exception p1

    .line 53
    goto :goto_2

    .line 54
    :cond_0
    move-object p1, v4

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    const/4 p1, 0x1

    .line 57
    :cond_2
    iget-object v0, p0, LOb/f;->g:Ljava/util/Map;

    .line 58
    .line 59
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 60
    .line 61
    .line 62
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    if-nez p1, :cond_3

    .line 66
    .line 67
    if-eqz p2, :cond_3

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_3
    :try_start_1
    iput v3, p0, LOb/f;->a:I

    .line 71
    .line 72
    invoke-virtual {p0, p1, p2}, LOb/f;->j(ZZ)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    iput v5, p0, LOb/f;->a:I
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 77
    .line 78
    monitor-exit p0

    .line 79
    return p1

    .line 80
    :catch_0
    move-exception p1

    .line 81
    :try_start_2
    iput v5, p0, LOb/f;->a:I

    .line 82
    .line 83
    :goto_0
    iput-object v4, p0, LOb/f;->c:Ljava/lang/Thread;

    .line 84
    .line 85
    iput v5, p0, LOb/f;->a:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 86
    .line 87
    move-object v4, p1

    .line 88
    :goto_1
    if-nez v4, :cond_4

    .line 89
    .line 90
    monitor-exit p0

    .line 91
    return v1

    .line 92
    :cond_4
    :try_start_3
    throw v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 93
    :cond_5
    monitor-exit p0

    .line 94
    return v1

    .line 95
    :goto_2
    monitor-exit p0

    .line 96
    throw p1
.end method

.method public W0()Z
    .locals 2

    .line 1
    iget v0, p0, LOb/f;->a:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    iget v0, p0, LOb/f;->a:I

    .line 7
    .line 8
    const/4 v1, 0x5

    .line 9
    if-eq v0, v1, :cond_1

    .line 10
    .line 11
    iget v0, p0, LOb/f;->a:I

    .line 12
    .line 13
    const/4 v1, 0x6

    .line 14
    if-eq v0, v1, :cond_1

    .line 15
    .line 16
    iget v0, p0, LOb/f;->a:I

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 24
    :goto_1
    return v0
.end method

.method public abstract X(LOb/c;)J
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract a0()Ljava/lang/Long;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public c()LOb/f;
    .locals 5

    .line 1
    iget-object v0, p0, LOb/f;->h:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    sget-object v2, LOb/f;->j:Lorg/slf4j/Logger;

    .line 8
    .line 9
    invoke-interface {v2}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    new-instance v3, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v4, "Acquire transport "

    .line 21
    .line 22
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v0, " "

    .line 29
    .line 30
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-interface {v2, v0}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    return-object p0
.end method

.method public close()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LOb/f;->release()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final d0(LOb/c;LOb/e;Ljava/util/Set;J)J
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "LOb/e;",
            ">(",
            "LOb/c;",
            "TT;",
            "Ljava/util/Set<",
            "LLb/B;",
            ">;J)J"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    move-wide v2, v0

    .line 4
    :goto_0
    if-eqz p2, :cond_3

    .line 5
    .line 6
    invoke-interface {p2}, LOb/e;->reset()V

    .line 7
    .line 8
    .line 9
    sget-object v4, LLb/B;->d:LLb/B;

    .line 10
    .line 11
    invoke-interface {p3, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    if-eqz v4, :cond_0

    .line 16
    .line 17
    invoke-interface {p2}, LOb/b;->H()V

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0, p1}, LOb/f;->X(LOb/c;)J

    .line 21
    .line 22
    .line 23
    move-result-wide v4

    .line 24
    cmp-long v6, v2, v0

    .line 25
    .line 26
    if-nez v6, :cond_1

    .line 27
    .line 28
    move-wide v2, v4

    .line 29
    :cond_1
    cmp-long v6, p4, v0

    .line 30
    .line 31
    if-lez v6, :cond_2

    .line 32
    .line 33
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 34
    .line 35
    .line 36
    move-result-wide v6

    .line 37
    add-long/2addr v6, p4

    .line 38
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    invoke-interface {p2, v6}, LOb/e;->f0(Ljava/lang/Long;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    const/4 v6, 0x0

    .line 47
    invoke-interface {p2, v6}, LOb/e;->f0(Ljava/lang/Long;)V

    .line 48
    .line 49
    .line 50
    :goto_1
    invoke-interface {p2, v4, v5}, LOb/e;->c(J)V

    .line 51
    .line 52
    .line 53
    iget-object v6, p0, LOb/f;->g:Ljava/util/Map;

    .line 54
    .line 55
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-interface {v6, v4, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    invoke-interface {p1}, LOb/c;->getNext()LOb/c;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    if-eqz p1, :cond_3

    .line 67
    .line 68
    invoke-interface {p1}, LOb/c;->getResponse()LOb/e;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    goto :goto_0

    .line 73
    :cond_3
    return-wide v2
.end method

.method public final declared-synchronized e(J)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LOb/g;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LOb/f;->c:Ljava/lang/Thread;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    if-eq v2, v0, :cond_0

    .line 12
    .line 13
    iput-object v1, p0, LOb/f;->c:Ljava/lang/Thread;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    :try_start_1
    sget-object v1, LOb/f;->j:Lorg/slf4j/Logger;

    .line 16
    .line 17
    const-string v2, "Interrupting transport thread"

    .line 18
    .line 19
    invoke-interface {v1, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 23
    .line 24
    .line 25
    const-string v2, "Joining transport thread"

    .line 26
    .line 27
    invoke-interface {v1, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p1, p2}, Ljava/lang/Thread;->join(J)V

    .line 31
    .line 32
    .line 33
    const-string p1, "Joined transport thread"

    .line 34
    .line 35
    invoke-interface {v1, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    goto :goto_1

    .line 41
    :catch_0
    move-exception p1

    .line 42
    :try_start_2
    new-instance p2, LOb/g;

    .line 43
    .line 44
    const-string v0, "Failed to join transport thread"

    .line 45
    .line 46
    invoke-direct {p2, v0, p1}, LOb/g;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    throw p2

    .line 50
    :cond_0
    if-eqz v0, :cond_1

    .line 51
    .line 52
    iput-object v1, p0, LOb/f;->c:Ljava/lang/Thread;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 53
    .line 54
    :cond_1
    :goto_0
    monitor-exit p0

    .line 55
    return-void

    .line 56
    :goto_1
    monitor-exit p0

    .line 57
    throw p1
.end method

.method public declared-synchronized f(J)Z
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LOb/g;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, LOb/f;->a:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 3
    .line 4
    const/4 v1, 0x2

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x5

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x4

    .line 9
    const/4 v6, 0x3

    .line 10
    const/4 v7, 0x6

    .line 11
    if-eqz v0, :cond_b

    .line 12
    .line 13
    if-eq v0, v4, :cond_6

    .line 14
    .line 15
    if-eq v0, v6, :cond_4

    .line 16
    .line 17
    if-eq v0, v5, :cond_3

    .line 18
    .line 19
    if-eq v0, v3, :cond_1

    .line 20
    .line 21
    if-ne v0, v7, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    :try_start_1
    new-instance v1, LOb/g;

    .line 25
    .line 26
    new-instance v4, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v8, "Invalid state: "

    .line 32
    .line 33
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-direct {v1, v0}, LOb/g;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw v1

    .line 47
    :catchall_0
    move-exception v0

    .line 48
    goto/16 :goto_7

    .line 49
    .line 50
    :catch_0
    move-exception v0

    .line 51
    goto/16 :goto_4

    .line 52
    .line 53
    :catch_1
    move-exception v0

    .line 54
    goto/16 :goto_5

    .line 55
    .line 56
    :catch_2
    move-exception v0

    .line 57
    goto/16 :goto_6

    .line 58
    .line 59
    :cond_1
    :goto_0
    sget-object v0, LOb/f;->j:Lorg/slf4j/Logger;

    .line 60
    .line 61
    const-string v1, "Trying to connect a disconnected transport"

    .line 62
    .line 63
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V
    :try_end_1
    .catch LOb/a; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1
    .catch LOb/g; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 64
    .line 65
    .line 66
    :try_start_2
    iget v1, p0, LOb/f;->a:I

    .line 67
    .line 68
    if-eqz v1, :cond_2

    .line 69
    .line 70
    if-eq v1, v6, :cond_2

    .line 71
    .line 72
    if-eq v1, v5, :cond_2

    .line 73
    .line 74
    if-eq v1, v3, :cond_2

    .line 75
    .line 76
    if-eq v1, v7, :cond_2

    .line 77
    .line 78
    new-instance v3, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 81
    .line 82
    .line 83
    const-string v4, "Invalid state: "

    .line 84
    .line 85
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    iput v7, p0, LOb/f;->a:I

    .line 99
    .line 100
    invoke-virtual {p0, p1, p2}, LOb/f;->e(J)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :catchall_1
    move-exception p1

    .line 105
    goto/16 :goto_8

    .line 106
    .line 107
    :cond_2
    :goto_1
    monitor-exit p0

    .line 108
    return v2

    .line 109
    :cond_3
    :try_start_3
    iput v7, p0, LOb/f;->a:I

    .line 110
    .line 111
    new-instance v0, LOb/g;

    .line 112
    .line 113
    const-string v1, "Connection in error"

    .line 114
    .line 115
    iget-object v4, p0, LOb/f;->d:LOb/g;

    .line 116
    .line 117
    invoke-direct {v0, v1, v4}, LOb/g;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 118
    .line 119
    .line 120
    throw v0
    :try_end_3
    .catch LOb/a; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_1
    .catch LOb/g; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 121
    :cond_4
    :try_start_4
    iget v0, p0, LOb/f;->a:I

    .line 122
    .line 123
    if-eqz v0, :cond_5

    .line 124
    .line 125
    if-eq v0, v6, :cond_5

    .line 126
    .line 127
    if-eq v0, v5, :cond_5

    .line 128
    .line 129
    if-eq v0, v3, :cond_5

    .line 130
    .line 131
    if-eq v0, v7, :cond_5

    .line 132
    .line 133
    sget-object v1, LOb/f;->j:Lorg/slf4j/Logger;

    .line 134
    .line 135
    new-instance v2, Ljava/lang/StringBuilder;

    .line 136
    .line 137
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 138
    .line 139
    .line 140
    const-string v3, "Invalid state: "

    .line 141
    .line 142
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-interface {v1, v0}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    iput v7, p0, LOb/f;->a:I

    .line 156
    .line 157
    invoke-virtual {p0, p1, p2}, LOb/f;->e(J)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 158
    .line 159
    .line 160
    :cond_5
    monitor-exit p0

    .line 161
    return v4

    .line 162
    :cond_6
    :try_start_5
    iget-object v0, p0, LOb/f;->c:Ljava/lang/Thread;

    .line 163
    .line 164
    invoke-virtual {v0, p1, p2}, Ljava/lang/Object;->wait(J)V

    .line 165
    .line 166
    .line 167
    iget v0, p0, LOb/f;->a:I

    .line 168
    .line 169
    if-eq v0, v4, :cond_a

    .line 170
    .line 171
    if-eq v0, v1, :cond_7

    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_7
    iget-object v0, p0, LOb/f;->d:LOb/g;

    .line 175
    .line 176
    if-nez v0, :cond_9

    .line 177
    .line 178
    iput v6, p0, LOb/f;->a:I
    :try_end_5
    .catch LOb/a; {:try_start_5 .. :try_end_5} :catch_2
    .catch Ljava/lang/InterruptedException; {:try_start_5 .. :try_end_5} :catch_1
    .catch LOb/g; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 179
    .line 180
    :try_start_6
    iget v0, p0, LOb/f;->a:I

    .line 181
    .line 182
    if-eqz v0, :cond_8

    .line 183
    .line 184
    if-eq v0, v6, :cond_8

    .line 185
    .line 186
    if-eq v0, v5, :cond_8

    .line 187
    .line 188
    if-eq v0, v3, :cond_8

    .line 189
    .line 190
    if-eq v0, v7, :cond_8

    .line 191
    .line 192
    sget-object v1, LOb/f;->j:Lorg/slf4j/Logger;

    .line 193
    .line 194
    new-instance v2, Ljava/lang/StringBuilder;

    .line 195
    .line 196
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 197
    .line 198
    .line 199
    const-string v3, "Invalid state: "

    .line 200
    .line 201
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    invoke-interface {v1, v0}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    iput v7, p0, LOb/f;->a:I

    .line 215
    .line 216
    invoke-virtual {p0, p1, p2}, LOb/f;->e(J)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 217
    .line 218
    .line 219
    :cond_8
    monitor-exit p0

    .line 220
    return v4

    .line 221
    :cond_9
    :try_start_7
    iput v5, p0, LOb/f;->a:I

    .line 222
    .line 223
    invoke-virtual {p0, p1, p2}, LOb/f;->e(J)V

    .line 224
    .line 225
    .line 226
    iget-object v0, p0, LOb/f;->d:LOb/g;

    .line 227
    .line 228
    throw v0

    .line 229
    :cond_a
    iput v7, p0, LOb/f;->a:I

    .line 230
    .line 231
    invoke-virtual {p0, p1, p2}, LOb/f;->e(J)V

    .line 232
    .line 233
    .line 234
    new-instance v0, LOb/a;

    .line 235
    .line 236
    const-string v1, "Connection timeout"

    .line 237
    .line 238
    invoke-direct {v0, v1}, LOb/a;-><init>(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    throw v0

    .line 242
    :cond_b
    :goto_2
    sget-object v0, LOb/f;->j:Lorg/slf4j/Logger;

    .line 243
    .line 244
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 245
    .line 246
    .line 247
    move-result v8

    .line 248
    if-eqz v8, :cond_c

    .line 249
    .line 250
    new-instance v8, Ljava/lang/StringBuilder;

    .line 251
    .line 252
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 253
    .line 254
    .line 255
    const-string v9, "Connecting "

    .line 256
    .line 257
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    iget-object v9, p0, LOb/f;->b:Ljava/lang/String;

    .line 261
    .line 262
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v8

    .line 269
    invoke-interface {v0, v8}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    :cond_c
    iput v4, p0, LOb/f;->a:I

    .line 273
    .line 274
    const/4 v8, 0x0

    .line 275
    iput-object v8, p0, LOb/f;->d:LOb/g;

    .line 276
    .line 277
    new-instance v8, Ljava/lang/Thread;

    .line 278
    .line 279
    iget-object v9, p0, LOb/f;->b:Ljava/lang/String;

    .line 280
    .line 281
    invoke-direct {v8, p0, v9}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v8, v4}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 285
    .line 286
    .line 287
    iput-object v8, p0, LOb/f;->c:Ljava/lang/Thread;

    .line 288
    .line 289
    iget-object v9, p0, LOb/f;->c:Ljava/lang/Thread;

    .line 290
    .line 291
    monitor-enter v9
    :try_end_7
    .catch LOb/a; {:try_start_7 .. :try_end_7} :catch_2
    .catch Ljava/lang/InterruptedException; {:try_start_7 .. :try_end_7} :catch_1
    .catch LOb/g; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 292
    :try_start_8
    invoke-virtual {v8}, Ljava/lang/Thread;->start()V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v8, p1, p2}, Ljava/lang/Object;->wait(J)V

    .line 296
    .line 297
    .line 298
    iget v8, p0, LOb/f;->a:I

    .line 299
    .line 300
    if-eq v8, v4, :cond_13

    .line 301
    .line 302
    if-eq v8, v1, :cond_10

    .line 303
    .line 304
    if-eq v8, v6, :cond_e

    .line 305
    .line 306
    monitor-exit v9
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 307
    :try_start_9
    iget v1, p0, LOb/f;->a:I

    .line 308
    .line 309
    if-eqz v1, :cond_d

    .line 310
    .line 311
    if-eq v1, v6, :cond_d

    .line 312
    .line 313
    if-eq v1, v5, :cond_d

    .line 314
    .line 315
    if-eq v1, v3, :cond_d

    .line 316
    .line 317
    if-eq v1, v7, :cond_d

    .line 318
    .line 319
    new-instance v3, Ljava/lang/StringBuilder;

    .line 320
    .line 321
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 322
    .line 323
    .line 324
    const-string v4, "Invalid state: "

    .line 325
    .line 326
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 337
    .line 338
    .line 339
    iput v7, p0, LOb/f;->a:I

    .line 340
    .line 341
    invoke-virtual {p0, p1, p2}, LOb/f;->e(J)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 342
    .line 343
    .line 344
    :cond_d
    monitor-exit p0

    .line 345
    return v2

    .line 346
    :catchall_2
    move-exception v0

    .line 347
    goto :goto_3

    .line 348
    :cond_e
    :try_start_a
    monitor-exit v9
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 349
    :try_start_b
    iget v1, p0, LOb/f;->a:I

    .line 350
    .line 351
    if-eqz v1, :cond_f

    .line 352
    .line 353
    if-eq v1, v6, :cond_f

    .line 354
    .line 355
    if-eq v1, v5, :cond_f

    .line 356
    .line 357
    if-eq v1, v3, :cond_f

    .line 358
    .line 359
    if-eq v1, v7, :cond_f

    .line 360
    .line 361
    new-instance v2, Ljava/lang/StringBuilder;

    .line 362
    .line 363
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 364
    .line 365
    .line 366
    const-string v3, "Invalid state: "

    .line 367
    .line 368
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 369
    .line 370
    .line 371
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 372
    .line 373
    .line 374
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v1

    .line 378
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    iput v7, p0, LOb/f;->a:I

    .line 382
    .line 383
    invoke-virtual {p0, p1, p2}, LOb/f;->e(J)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    .line 384
    .line 385
    .line 386
    :cond_f
    monitor-exit p0

    .line 387
    return v4

    .line 388
    :cond_10
    :try_start_c
    iget-object v1, p0, LOb/f;->d:LOb/g;

    .line 389
    .line 390
    if-nez v1, :cond_12

    .line 391
    .line 392
    iput v6, p0, LOb/f;->a:I

    .line 393
    .line 394
    monitor-exit v9
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    .line 395
    :try_start_d
    iget v1, p0, LOb/f;->a:I

    .line 396
    .line 397
    if-eqz v1, :cond_11

    .line 398
    .line 399
    if-eq v1, v6, :cond_11

    .line 400
    .line 401
    if-eq v1, v5, :cond_11

    .line 402
    .line 403
    if-eq v1, v3, :cond_11

    .line 404
    .line 405
    if-eq v1, v7, :cond_11

    .line 406
    .line 407
    new-instance v2, Ljava/lang/StringBuilder;

    .line 408
    .line 409
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 410
    .line 411
    .line 412
    const-string v3, "Invalid state: "

    .line 413
    .line 414
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 415
    .line 416
    .line 417
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 418
    .line 419
    .line 420
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v1

    .line 424
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 425
    .line 426
    .line 427
    iput v7, p0, LOb/f;->a:I

    .line 428
    .line 429
    invoke-virtual {p0, p1, p2}, LOb/f;->e(J)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    .line 430
    .line 431
    .line 432
    :cond_11
    monitor-exit p0

    .line 433
    return v4

    .line 434
    :cond_12
    :try_start_e
    iput v5, p0, LOb/f;->a:I

    .line 435
    .line 436
    iget-object v0, p0, LOb/f;->d:LOb/g;

    .line 437
    .line 438
    throw v0

    .line 439
    :cond_13
    iput v7, p0, LOb/f;->a:I

    .line 440
    .line 441
    new-instance v0, LOb/a;

    .line 442
    .line 443
    const-string v1, "Connection timeout"

    .line 444
    .line 445
    invoke-direct {v0, v1}, LOb/a;-><init>(Ljava/lang/String;)V

    .line 446
    .line 447
    .line 448
    throw v0

    .line 449
    :goto_3
    monitor-exit v9
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_2

    .line 450
    :try_start_f
    throw v0
    :try_end_f
    .catch LOb/a; {:try_start_f .. :try_end_f} :catch_2
    .catch Ljava/lang/InterruptedException; {:try_start_f .. :try_end_f} :catch_1
    .catch LOb/g; {:try_start_f .. :try_end_f} :catch_0
    .catchall {:try_start_f .. :try_end_f} :catchall_0

    .line 451
    :goto_4
    :try_start_10
    invoke-virtual {p0, p1, p2}, LOb/f;->e(J)V

    .line 452
    .line 453
    .line 454
    throw v0

    .line 455
    :goto_5
    iput v7, p0, LOb/f;->a:I

    .line 456
    .line 457
    invoke-virtual {p0, p1, p2}, LOb/f;->e(J)V

    .line 458
    .line 459
    .line 460
    new-instance v1, LOb/g;

    .line 461
    .line 462
    invoke-direct {v1, v0}, LOb/g;-><init>(Ljava/lang/Throwable;)V

    .line 463
    .line 464
    .line 465
    throw v1

    .line 466
    :goto_6
    invoke-virtual {p0, p1, p2}, LOb/f;->e(J)V

    .line 467
    .line 468
    .line 469
    iput v2, p0, LOb/f;->a:I

    .line 470
    .line 471
    throw v0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_0

    .line 472
    :goto_7
    :try_start_11
    iget v1, p0, LOb/f;->a:I

    .line 473
    .line 474
    if-eqz v1, :cond_14

    .line 475
    .line 476
    if-eq v1, v6, :cond_14

    .line 477
    .line 478
    if-eq v1, v5, :cond_14

    .line 479
    .line 480
    if-eq v1, v3, :cond_14

    .line 481
    .line 482
    if-eq v1, v7, :cond_14

    .line 483
    .line 484
    sget-object v2, LOb/f;->j:Lorg/slf4j/Logger;

    .line 485
    .line 486
    new-instance v3, Ljava/lang/StringBuilder;

    .line 487
    .line 488
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 489
    .line 490
    .line 491
    const-string v4, "Invalid state: "

    .line 492
    .line 493
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 494
    .line 495
    .line 496
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 497
    .line 498
    .line 499
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    move-result-object v1

    .line 503
    invoke-interface {v2, v1}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 504
    .line 505
    .line 506
    iput v7, p0, LOb/f;->a:I

    .line 507
    .line 508
    invoke-virtual {p0, p1, p2}, LOb/f;->e(J)V

    .line 509
    .line 510
    .line 511
    :cond_14
    throw v0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_1

    .line 512
    :goto_8
    monitor-exit p0

    .line 513
    throw p1
.end method

.method public finalize()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LOb/f;->W0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LOb/f;->h:Ljava/util/concurrent/atomic/AtomicLong;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    const-wide/16 v2, 0x0

    .line 14
    .line 15
    cmp-long v4, v0, v2

    .line 16
    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    sget-object v0, LOb/f;->j:Lorg/slf4j/Logger;

    .line 20
    .line 21
    const-string v1, "Session was not properly released"

    .line 22
    .line 23
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public declared-synchronized g(Z)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    invoke-virtual {p0, p1, v0}, LOb/f;->J0(ZZ)Z

    .line 4
    .line 5
    .line 6
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    monitor-exit p0

    .line 8
    return p1

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    monitor-exit p0

    .line 11
    throw p1
.end method

.method public abstract i()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public abstract j(ZZ)Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract k(LOb/e;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public m(LOb/c;LOb/e;Ljava/util/Set;J)J
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "LOb/e;",
            ">(",
            "LOb/c;",
            "TT;",
            "Ljava/util/Set<",
            "LLb/B;",
            ">;J)J"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p5}, LOb/f;->d0(LOb/c;LOb/e;Ljava/util/Set;J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p2

    .line 5
    invoke-virtual {p0, p1}, LOb/f;->p(LOb/c;)V

    .line 6
    .line 7
    .line 8
    return-wide p2
.end method

.method public abstract p(LOb/c;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public p0(LOb/c;LOb/e;Ljava/util/Set;)LOb/e;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "LOb/e;",
            ">(",
            "LOb/c;",
            "TT;",
            "Ljava/util/Set<",
            "LLb/B;",
            ">;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LOb/f;->W0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget v0, p0, LOb/f;->a:I

    .line 8
    .line 9
    const/4 v1, 0x5

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance p1, LOb/g;

    .line 14
    .line 15
    new-instance p2, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string p3, "Transport is disconnected "

    .line 21
    .line 22
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object p3, p0, LOb/f;->b:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-direct {p1, p2}, LOb/g;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_1
    :goto_0
    :try_start_0
    sget-object v0, LLb/B;->b:LLb/B;

    .line 39
    .line 40
    invoke-interface {p3, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_2

    .line 45
    .line 46
    invoke-virtual {p0, p1}, LOb/f;->u(LOb/c;)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    int-to-long v0, v0

    .line 51
    goto :goto_1

    .line 52
    :catchall_0
    move-exception p3

    .line 53
    goto/16 :goto_9

    .line 54
    .line 55
    :catch_0
    move-exception p3

    .line 56
    goto/16 :goto_6

    .line 57
    .line 58
    :catch_1
    move-exception p3

    .line 59
    goto/16 :goto_7

    .line 60
    .line 61
    :cond_2
    const-wide/16 v0, 0x0

    .line 62
    .line 63
    :goto_1
    move-object v2, p0

    .line 64
    move-object v3, p1

    .line 65
    move-object v4, p2

    .line 66
    move-object v5, p3

    .line 67
    move-wide v6, v0

    .line 68
    invoke-virtual/range {v2 .. v7}, LOb/f;->m(LOb/c;LOb/e;Ljava/util/Set;J)J

    .line 69
    .line 70
    .line 71
    move-result-wide v2

    .line 72
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 73
    .line 74
    .line 75
    move-result-object p3

    .line 76
    iget-object v4, p0, LOb/f;->c:Ljava/lang/Thread;

    .line 77
    .line 78
    if-ne p3, v4, :cond_5

    .line 79
    .line 80
    iget-object p3, p0, LOb/f;->e:Ljava/lang/Object;

    .line 81
    .line 82
    monitor-enter p3
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 83
    :try_start_1
    invoke-virtual {p0}, LOb/f;->a0()Ljava/lang/Long;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 88
    .line 89
    .line 90
    move-result-wide v5

    .line 91
    cmp-long v7, v5, v2

    .line 92
    .line 93
    if-nez v7, :cond_4

    .line 94
    .line 95
    invoke-virtual {p0, p2}, LOb/f;->k(LOb/e;)V

    .line 96
    .line 97
    .line 98
    invoke-interface {p2}, LOb/e;->w()V

    .line 99
    .line 100
    .line 101
    monitor-exit p3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 102
    move-object p3, p2

    .line 103
    :goto_2
    if-eqz p3, :cond_3

    .line 104
    .line 105
    iget-object v0, p0, LOb/f;->g:Ljava/util/Map;

    .line 106
    .line 107
    invoke-interface {p3}, LOb/e;->b()J

    .line 108
    .line 109
    .line 110
    move-result-wide v1

    .line 111
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 112
    .line 113
    .line 114
    move-result-object p3

    .line 115
    invoke-interface {v0, p3}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    invoke-interface {p1}, LOb/c;->getNext()LOb/c;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    if-eqz p1, :cond_3

    .line 123
    .line 124
    invoke-interface {p1}, LOb/c;->getResponse()LOb/e;

    .line 125
    .line 126
    .line 127
    move-result-object p3

    .line 128
    goto :goto_2

    .line 129
    :cond_3
    return-object p2

    .line 130
    :catchall_1
    move-exception v0

    .line 131
    goto :goto_3

    .line 132
    :cond_4
    :try_start_2
    invoke-virtual {p0, v4}, LOb/f;->s(Ljava/lang/Long;)V

    .line 133
    .line 134
    .line 135
    monitor-exit p3

    .line 136
    goto :goto_4

    .line 137
    :goto_3
    monitor-exit p3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 138
    :try_start_3
    throw v0

    .line 139
    :cond_5
    :goto_4
    invoke-virtual {p0, p1, p2, v0, v1}, LOb/f;->t0(LOb/c;LOb/e;J)LOb/e;

    .line 140
    .line 141
    .line 142
    move-result-object p3
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 143
    :goto_5
    if-eqz p2, :cond_6

    .line 144
    .line 145
    iget-object v0, p0, LOb/f;->g:Ljava/util/Map;

    .line 146
    .line 147
    invoke-interface {p2}, LOb/e;->b()J

    .line 148
    .line 149
    .line 150
    move-result-wide v1

    .line 151
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    invoke-interface {v0, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    invoke-interface {p1}, LOb/c;->getNext()LOb/c;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    if-eqz p1, :cond_6

    .line 163
    .line 164
    invoke-interface {p1}, LOb/c;->getResponse()LOb/e;

    .line 165
    .line 166
    .line 167
    move-result-object p2

    .line 168
    goto :goto_5

    .line 169
    :cond_6
    return-object p3

    .line 170
    :goto_6
    :try_start_4
    new-instance v0, LOb/g;

    .line 171
    .line 172
    invoke-direct {v0, p3}, LOb/g;-><init>(Ljava/lang/Throwable;)V

    .line 173
    .line 174
    .line 175
    throw v0

    .line 176
    :goto_7
    sget-object v0, LOb/f;->j:Lorg/slf4j/Logger;

    .line 177
    .line 178
    const-string v1, "sendrecv failed"

    .line 179
    .line 180
    invoke-interface {v0, v1, p3}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 181
    .line 182
    .line 183
    const/4 v0, 0x1

    .line 184
    :try_start_5
    invoke-virtual {p0, v0}, LOb/f;->g(Z)Z
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 185
    .line 186
    .line 187
    goto :goto_8

    .line 188
    :catch_2
    move-exception v0

    .line 189
    :try_start_6
    invoke-virtual {p3, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 190
    .line 191
    .line 192
    sget-object v1, LOb/f;->j:Lorg/slf4j/Logger;

    .line 193
    .line 194
    const-string v2, "disconnect failed"

    .line 195
    .line 196
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->info(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 197
    .line 198
    .line 199
    :goto_8
    throw p3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 200
    :goto_9
    if-eqz p2, :cond_7

    .line 201
    .line 202
    iget-object v0, p0, LOb/f;->g:Ljava/util/Map;

    .line 203
    .line 204
    invoke-interface {p2}, LOb/e;->b()J

    .line 205
    .line 206
    .line 207
    move-result-wide v1

    .line 208
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 209
    .line 210
    .line 211
    move-result-object p2

    .line 212
    invoke-interface {v0, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    invoke-interface {p1}, LOb/c;->getNext()LOb/c;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    if-eqz p1, :cond_7

    .line 220
    .line 221
    invoke-interface {p1}, LOb/c;->getResponse()LOb/e;

    .line 222
    .line 223
    .line 224
    move-result-object p2

    .line 225
    goto :goto_9

    .line 226
    :cond_7
    throw p3
.end method

.method public release()V
    .locals 6

    .line 1
    iget-object v0, p0, LOb/f;->h:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->decrementAndGet()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    sget-object v2, LOb/f;->j:Lorg/slf4j/Logger;

    .line 8
    .line 9
    invoke-interface {v2}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    new-instance v3, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v4, "Release transport "

    .line 21
    .line 22
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v4, " "

    .line 29
    .line 30
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    const-wide/16 v3, 0x0

    .line 44
    .line 45
    cmp-long v5, v0, v3

    .line 46
    .line 47
    if-nez v5, :cond_1

    .line 48
    .line 49
    invoke-interface {v2}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    new-instance v0, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v1, "Transport usage dropped to zero "

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-interface {v2, v0}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    if-ltz v5, :cond_3

    .line 77
    .line 78
    :cond_2
    :goto_0
    return-void

    .line 79
    :cond_3
    new-instance v0, Ldb/x;

    .line 80
    .line 81
    const-string v1, "Usage count dropped below zero"

    .line 82
    .line 83
    invoke-direct {v0, v1}, Ldb/x;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw v0
.end method

.method public run()V
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x2

    .line 6
    :try_start_0
    iget v2, p0, LOb/f;->a:I

    .line 7
    .line 8
    const/4 v3, 0x5

    .line 9
    if-eq v2, v3, :cond_0

    .line 10
    .line 11
    iget v2, p0, LOb/f;->a:I

    .line 12
    .line 13
    const/4 v3, 0x6

    .line 14
    if-eq v2, v3, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, LOb/f;->i()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v2

    .line 21
    goto :goto_2

    .line 22
    :catch_0
    move-exception v2

    .line 23
    goto :goto_4

    .line 24
    :cond_0
    :goto_0
    monitor-enter v0

    .line 25
    :try_start_1
    iget-object v2, p0, LOb/f;->c:Ljava/lang/Thread;

    .line 26
    .line 27
    if-eq v0, v2, :cond_1

    .line 28
    .line 29
    monitor-exit v0

    .line 30
    return-void

    .line 31
    :catchall_1
    move-exception v1

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    iput v1, p0, LOb/f;->a:I

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/Object;->notify()V

    .line 36
    .line 37
    .line 38
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 39
    invoke-virtual {p0}, LOb/f;->J()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :goto_1
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 44
    throw v1

    .line 45
    :goto_2
    monitor-enter v0

    .line 46
    :try_start_3
    iget-object v3, p0, LOb/f;->c:Ljava/lang/Thread;

    .line 47
    .line 48
    if-eq v0, v3, :cond_2

    .line 49
    .line 50
    monitor-exit v0

    .line 51
    return-void

    .line 52
    :catchall_2
    move-exception v1

    .line 53
    goto :goto_3

    .line 54
    :cond_2
    iput v1, p0, LOb/f;->a:I

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/Object;->notify()V

    .line 57
    .line 58
    .line 59
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 60
    throw v2

    .line 61
    :goto_3
    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 62
    throw v1

    .line 63
    :goto_4
    monitor-enter v0

    .line 64
    :try_start_5
    iget-object v3, p0, LOb/f;->c:Ljava/lang/Thread;

    .line 65
    .line 66
    if-eq v0, v3, :cond_4

    .line 67
    .line 68
    instance-of v1, v2, Ljava/net/SocketTimeoutException;

    .line 69
    .line 70
    if-eqz v1, :cond_3

    .line 71
    .line 72
    sget-object v1, LOb/f;->j:Lorg/slf4j/Logger;

    .line 73
    .line 74
    const-string v3, "Timeout connecting"

    .line 75
    .line 76
    invoke-interface {v1, v3, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 77
    .line 78
    .line 79
    goto :goto_5

    .line 80
    :catchall_3
    move-exception v1

    .line 81
    goto :goto_7

    .line 82
    :cond_3
    sget-object v1, LOb/f;->j:Lorg/slf4j/Logger;

    .line 83
    .line 84
    const-string v3, "Exception in transport thread"

    .line 85
    .line 86
    invoke-interface {v1, v3, v2}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    :goto_5
    monitor-exit v0

    .line 90
    return-void

    .line 91
    :cond_4
    instance-of v3, v2, Ljava/net/SocketTimeoutException;

    .line 92
    .line 93
    if-eqz v3, :cond_5

    .line 94
    .line 95
    new-instance v3, LOb/a;

    .line 96
    .line 97
    invoke-direct {v3, v2}, LOb/a;-><init>(Ljava/lang/Throwable;)V

    .line 98
    .line 99
    .line 100
    iput-object v3, p0, LOb/f;->d:LOb/g;

    .line 101
    .line 102
    goto :goto_6

    .line 103
    :cond_5
    new-instance v3, LOb/g;

    .line 104
    .line 105
    invoke-direct {v3, v2}, LOb/g;-><init>(Ljava/lang/Throwable;)V

    .line 106
    .line 107
    .line 108
    iput-object v3, p0, LOb/f;->d:LOb/g;

    .line 109
    .line 110
    :goto_6
    iput v1, p0, LOb/f;->a:I

    .line 111
    .line 112
    invoke-virtual {v0}, Ljava/lang/Object;->notify()V

    .line 113
    .line 114
    .line 115
    monitor-exit v0

    .line 116
    return-void

    .line 117
    :goto_7
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 118
    throw v1
.end method

.method public abstract s(Ljava/lang/Long;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public final t0(LOb/c;LOb/e;J)LOb/e;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "LOb/e;",
            ">(",
            "LOb/c;",
            "TT;J)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            LOb/g;
        }
    .end annotation

    .line 1
    move-object v1, p1

    .line 2
    move-object v0, p2

    .line 3
    :goto_0
    if-eqz v0, :cond_b

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    invoke-interface {v0}, LOb/e;->n0()Z

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-nez v2, :cond_a

    .line 11
    .line 12
    const-wide/16 v2, 0x0

    .line 13
    .line 14
    cmp-long v4, p3, v2

    .line 15
    .line 16
    if-lez v4, :cond_6

    .line 17
    .line 18
    invoke-virtual {v0, p3, p4}, Ljava/lang/Object;->wait(J)V

    .line 19
    .line 20
    .line 21
    invoke-interface {v0}, LOb/e;->n0()Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-nez v4, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0, v1, v0}, LOb/f;->D(LOb/c;LOb/e;)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_0

    .line 32
    .line 33
    monitor-exit v0

    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    goto/16 :goto_2

    .line 37
    .line 38
    :cond_0
    invoke-interface {v0}, LOb/e;->D()Z

    .line 39
    .line 40
    .line 41
    move-result p3

    .line 42
    if-nez p3, :cond_5

    .line 43
    .line 44
    invoke-virtual {p0}, LOb/f;->W0()Z

    .line 45
    .line 46
    .line 47
    move-result p3

    .line 48
    if-eqz p3, :cond_2

    .line 49
    .line 50
    iget p3, p0, LOb/f;->a:I

    .line 51
    .line 52
    const/4 p4, 0x5

    .line 53
    if-ne p3, p4, :cond_1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    new-instance p1, LOb/g;

    .line 57
    .line 58
    const-string p2, "Transport was disconnected while waiting for a response (transport: %s state: %d),"

    .line 59
    .line 60
    const/4 p3, 0x2

    .line 61
    new-array p3, p3, [Ljava/lang/Object;

    .line 62
    .line 63
    iget-object p4, p0, LOb/f;->b:Ljava/lang/String;

    .line 64
    .line 65
    const/4 v1, 0x0

    .line 66
    aput-object p4, p3, v1

    .line 67
    .line 68
    iget p4, p0, LOb/f;->a:I

    .line 69
    .line 70
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 71
    .line 72
    .line 73
    move-result-object p4

    .line 74
    const/4 v1, 0x1

    .line 75
    aput-object p4, p3, v1

    .line 76
    .line 77
    invoke-static {p2, p3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-direct {p1, p2}, LOb/g;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p1

    .line 85
    :cond_2
    :goto_1
    invoke-interface {v0}, LOb/e;->j()Ljava/lang/Long;

    .line 86
    .line 87
    .line 88
    move-result-object p3

    .line 89
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 90
    .line 91
    .line 92
    move-result-wide p3

    .line 93
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 94
    .line 95
    .line 96
    move-result-wide v4

    .line 97
    sub-long/2addr p3, v4

    .line 98
    cmp-long v4, p3, v2

    .line 99
    .line 100
    if-gtz v4, :cond_4

    .line 101
    .line 102
    sget-object p1, LOb/f;->j:Lorg/slf4j/Logger;

    .line 103
    .line 104
    invoke-interface {p1}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 105
    .line 106
    .line 107
    move-result p2

    .line 108
    if-eqz p2, :cond_3

    .line 109
    .line 110
    new-instance p2, Ljava/lang/StringBuilder;

    .line 111
    .line 112
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 113
    .line 114
    .line 115
    const-string p3, "State is "

    .line 116
    .line 117
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    iget p3, p0, LOb/f;->a:I

    .line 121
    .line 122
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    :cond_3
    new-instance p1, LOb/d;

    .line 133
    .line 134
    new-instance p2, Ljava/lang/StringBuilder;

    .line 135
    .line 136
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 137
    .line 138
    .line 139
    iget-object p3, p0, LOb/f;->b:Ljava/lang/String;

    .line 140
    .line 141
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    const-string p3, " timedout waiting for response to "

    .line 145
    .line 146
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    invoke-direct {p1, p2}, LOb/d;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    throw p1

    .line 160
    :cond_4
    monitor-exit v0

    .line 161
    goto/16 :goto_0

    .line 162
    .line 163
    :cond_5
    new-instance p1, LOb/g;

    .line 164
    .line 165
    new-instance p2, Ljava/lang/StringBuilder;

    .line 166
    .line 167
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 168
    .line 169
    .line 170
    iget-object p3, p0, LOb/f;->b:Ljava/lang/String;

    .line 171
    .line 172
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    const-string p3, " error reading response to "

    .line 176
    .line 177
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p2

    .line 187
    invoke-interface {v0}, LOb/e;->getException()Ljava/lang/Exception;

    .line 188
    .line 189
    .line 190
    move-result-object p3

    .line 191
    invoke-direct {p1, p2, p3}, LOb/g;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 192
    .line 193
    .line 194
    throw p1

    .line 195
    :cond_6
    invoke-virtual {v0}, Ljava/lang/Object;->wait()V

    .line 196
    .line 197
    .line 198
    invoke-virtual {p0, p1, v0}, LOb/f;->D(LOb/c;LOb/e;)Z

    .line 199
    .line 200
    .line 201
    move-result v2

    .line 202
    if-eqz v2, :cond_7

    .line 203
    .line 204
    monitor-exit v0

    .line 205
    goto/16 :goto_0

    .line 206
    .line 207
    :cond_7
    sget-object v2, LOb/f;->j:Lorg/slf4j/Logger;

    .line 208
    .line 209
    invoke-interface {v2}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 210
    .line 211
    .line 212
    move-result v3

    .line 213
    if-eqz v3, :cond_8

    .line 214
    .line 215
    new-instance v3, Ljava/lang/StringBuilder;

    .line 216
    .line 217
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 218
    .line 219
    .line 220
    const-string v4, "Wait returned state is "

    .line 221
    .line 222
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    iget v4, p0, LOb/f;->a:I

    .line 226
    .line 227
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v3

    .line 234
    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    :cond_8
    invoke-virtual {p0}, LOb/f;->W0()Z

    .line 238
    .line 239
    .line 240
    move-result v2

    .line 241
    if-nez v2, :cond_9

    .line 242
    .line 243
    monitor-exit v0

    .line 244
    goto/16 :goto_0

    .line 245
    .line 246
    :cond_9
    new-instance p1, Ljava/lang/InterruptedException;

    .line 247
    .line 248
    const-string p2, "Transport was disconnected while waiting for a response"

    .line 249
    .line 250
    invoke-direct {p1, p2}, Ljava/lang/InterruptedException;-><init>(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    throw p1

    .line 254
    :cond_a
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 255
    invoke-interface {v1}, LOb/c;->getNext()LOb/c;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    if-eqz v1, :cond_b

    .line 260
    .line 261
    invoke-interface {v1}, LOb/c;->getResponse()LOb/e;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    goto/16 :goto_0

    .line 266
    .line 267
    :goto_2
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 268
    throw p1

    .line 269
    :cond_b
    return-object p2
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LOb/f;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract u(LOb/c;)I
.end method
