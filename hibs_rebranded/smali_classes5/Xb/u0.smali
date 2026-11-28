.class public LXb/u0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public a:I

.field public b:I

.field public c:J

.field public d:Ljava/lang/String;

.field public e:I

.field public f:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, LXb/u0;->a:I

    .line 6
    .line 7
    iput v0, p0, LXb/u0;->b:I

    .line 8
    .line 9
    const-wide/16 v0, 0x64

    .line 10
    .line 11
    iput-wide v0, p0, LXb/u0;->c:J

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, LXb/u0;->d:Ljava/lang/String;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput v0, p0, LXb/u0;->e:I

    .line 18
    .line 19
    const-wide/16 v0, 0x0

    .line 20
    .line 21
    iput-wide v0, p0, LXb/u0;->f:J

    .line 22
    .line 23
    return-void
.end method

.method public static a([Ljava/lang/String;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-ge v0, v1, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 6
    .line 7
    const-string v2, "usage: TestLocking [-t <numThreads>] [-i <numIter>] [-d <delay>] url"

    .line 8
    .line 9
    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v1}, Ljava/lang/System;->exit(I)V

    .line 13
    .line 14
    .line 15
    :cond_0
    new-instance v0, LXb/u0;

    .line 16
    .line 17
    invoke-direct {v0}, LXb/u0;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 21
    .line 22
    .line 23
    move-result-wide v2

    .line 24
    iput-wide v2, v0, LXb/u0;->f:J

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    const/4 v3, 0x0

    .line 28
    :goto_0
    array-length v4, p0

    .line 29
    if-ge v3, v4, :cond_4

    .line 30
    .line 31
    aget-object v4, p0, v3

    .line 32
    .line 33
    const-string v5, "-t"

    .line 34
    .line 35
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_1

    .line 40
    .line 41
    add-int/lit8 v3, v3, 0x1

    .line 42
    .line 43
    aget-object v4, p0, v3

    .line 44
    .line 45
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    iput v4, v0, LXb/u0;->a:I

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    aget-object v4, p0, v3

    .line 53
    .line 54
    const-string v5, "-i"

    .line 55
    .line 56
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_2

    .line 61
    .line 62
    add-int/lit8 v3, v3, 0x1

    .line 63
    .line 64
    aget-object v4, p0, v3

    .line 65
    .line 66
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    iput v4, v0, LXb/u0;->b:I

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    aget-object v4, p0, v3

    .line 74
    .line 75
    const-string v5, "-d"

    .line 76
    .line 77
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    if-eqz v4, :cond_3

    .line 82
    .line 83
    add-int/lit8 v3, v3, 0x1

    .line 84
    .line 85
    aget-object v4, p0, v3

    .line 86
    .line 87
    invoke-static {v4}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 88
    .line 89
    .line 90
    move-result-wide v4

    .line 91
    iput-wide v4, v0, LXb/u0;->c:J

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_3
    aget-object v4, p0, v3

    .line 95
    .line 96
    iput-object v4, v0, LXb/u0;->d:Ljava/lang/String;

    .line 97
    .line 98
    :goto_1
    add-int/2addr v3, v1

    .line 99
    goto :goto_0

    .line 100
    :cond_4
    iget p0, v0, LXb/u0;->a:I

    .line 101
    .line 102
    new-array p0, p0, [Ljava/lang/Thread;

    .line 103
    .line 104
    const/4 v1, 0x0

    .line 105
    :goto_2
    iget v3, v0, LXb/u0;->a:I

    .line 106
    .line 107
    if-ge v1, v3, :cond_5

    .line 108
    .line 109
    new-instance v3, Ljava/lang/Thread;

    .line 110
    .line 111
    invoke-direct {v3, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 112
    .line 113
    .line 114
    aput-object v3, p0, v1

    .line 115
    .line 116
    sget-object v4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 117
    .line 118
    invoke-virtual {v3}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    invoke-virtual {v4, v3}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    aget-object v3, p0, v1

    .line 126
    .line 127
    invoke-virtual {v3}, Ljava/lang/Thread;->start()V

    .line 128
    .line 129
    .line 130
    add-int/lit8 v1, v1, 0x1

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_5
    :goto_3
    iget v1, v0, LXb/u0;->e:I

    .line 134
    .line 135
    iget v3, v0, LXb/u0;->a:I

    .line 136
    .line 137
    if-ge v1, v3, :cond_9

    .line 138
    .line 139
    :cond_6
    monitor-enter v0

    .line 140
    :try_start_0
    iget-wide v3, v0, LXb/u0;->f:J

    .line 141
    .line 142
    iget-wide v5, v0, LXb/u0;->c:J

    .line 143
    .line 144
    add-long/2addr v3, v5

    .line 145
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 146
    .line 147
    .line 148
    move-result-wide v5

    .line 149
    const-wide/16 v7, 0x2

    .line 150
    .line 151
    cmp-long v1, v3, v5

    .line 152
    .line 153
    if-lez v1, :cond_7

    .line 154
    .line 155
    sub-long/2addr v3, v5

    .line 156
    goto :goto_4

    .line 157
    :cond_7
    move-wide v3, v7

    .line 158
    :goto_4
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 159
    cmp-long v1, v3, v7

    .line 160
    .line 161
    if-lez v1, :cond_8

    .line 162
    .line 163
    sget-object v5, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 164
    .line 165
    new-instance v6, Ljava/lang/StringBuilder;

    .line 166
    .line 167
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 168
    .line 169
    .line 170
    const-string v7, "delay="

    .line 171
    .line 172
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v6, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v6

    .line 182
    invoke-virtual {v5, v6}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    :cond_8
    invoke-static {v3, v4}, Ljava/lang/Thread;->sleep(J)V

    .line 186
    .line 187
    .line 188
    if-gtz v1, :cond_6

    .line 189
    .line 190
    monitor-enter v0

    .line 191
    :try_start_1
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 192
    .line 193
    .line 194
    monitor-exit v0

    .line 195
    goto :goto_3

    .line 196
    :catchall_0
    move-exception p0

    .line 197
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 198
    throw p0

    .line 199
    :catchall_1
    move-exception p0

    .line 200
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 201
    throw p0

    .line 202
    :cond_9
    :goto_5
    iget v1, v0, LXb/u0;->a:I

    .line 203
    .line 204
    if-ge v2, v1, :cond_a

    .line 205
    .line 206
    aget-object v1, p0, v2

    .line 207
    .line 208
    invoke-virtual {v1}, Ljava/lang/Thread;->join()V

    .line 209
    .line 210
    .line 211
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 212
    .line 213
    aget-object v3, p0, v2

    .line 214
    .line 215
    invoke-virtual {v3}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    invoke-virtual {v1, v3}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    add-int/lit8 v2, v2, 0x1

    .line 223
    .line 224
    goto :goto_5

    .line 225
    :cond_a
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 226
    .line 227
    invoke-virtual {p0}, Ljava/io/PrintStream;->println()V

    .line 228
    .line 229
    .line 230
    return-void
.end method


# virtual methods
.method public run()V
    .locals 9

    .line 1
    :try_start_0
    new-instance v0, LXb/j0;

    .line 2
    .line 3
    iget-object v1, p0, LXb/u0;->d:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LXb/j0;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, LXb/j0;

    .line 9
    .line 10
    invoke-virtual {v0}, LXb/j0;->E()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-direct {v1, v2}, LXb/j0;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/16 v2, 0x400

    .line 18
    .line 19
    new-array v2, v2, [B

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    :goto_0
    iget v4, p0, LXb/u0;->b:I

    .line 23
    .line 24
    if-ge v3, v4, :cond_4

    .line 25
    .line 26
    monitor-enter p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    :try_start_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 28
    .line 29
    .line 30
    move-result-wide v4

    .line 31
    iput-wide v4, p0, LXb/u0;->f:J

    .line 32
    .line 33
    invoke-virtual {p0}, Ljava/lang/Object;->wait()V

    .line 34
    .line 35
    .line 36
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 37
    :try_start_2
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 38
    .line 39
    .line 40
    move-result-wide v4

    .line 41
    const-wide v6, 0x3fd54fdf3b645a1dL    # 0.333

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    cmpg-double v8, v4, v6

    .line 47
    .line 48
    if-gez v8, :cond_0

    .line 49
    .line 50
    invoke-virtual {v0}, LXb/j0;->v()Z

    .line 51
    .line 52
    .line 53
    goto :goto_3

    .line 54
    :catchall_0
    move-exception v0

    .line 55
    goto :goto_7

    .line 56
    :catch_0
    move-exception v0

    .line 57
    goto :goto_5

    .line 58
    :catch_1
    move-exception v4

    .line 59
    goto :goto_2

    .line 60
    :cond_0
    const-wide v6, 0x3fe55810624dd2f2L    # 0.667

    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    cmpg-double v8, v4, v6

    .line 66
    .line 67
    if-gez v8, :cond_1

    .line 68
    .line 69
    invoke-virtual {v1}, LXb/j0;->c0()[LXb/j0;

    .line 70
    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_1
    const-wide/high16 v6, 0x3ff0000000000000L    # 1.0

    .line 74
    .line 75
    cmpg-double v8, v4, v6

    .line 76
    .line 77
    if-gez v8, :cond_3

    .line 78
    .line 79
    invoke-virtual {v0}, LXb/j0;->getInputStream()Ljava/io/InputStream;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    :goto_1
    invoke-virtual {v4, v2}, Ljava/io/InputStream;->read([B)I

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    if-lez v5, :cond_2

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_2
    invoke-virtual {v4}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 91
    .line 92
    .line 93
    goto :goto_3

    .line 94
    :goto_2
    :try_start_3
    sget-object v5, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 95
    .line 96
    invoke-virtual {v4}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    invoke-virtual {v5, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 101
    .line 102
    .line 103
    :cond_3
    :goto_3
    add-int/lit8 v3, v3, 0x1

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :catchall_1
    move-exception v0

    .line 107
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 108
    :try_start_5
    throw v0
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 109
    :cond_4
    :goto_4
    iget v0, p0, LXb/u0;->e:I

    .line 110
    .line 111
    add-int/lit8 v0, v0, 0x1

    .line 112
    .line 113
    iput v0, p0, LXb/u0;->e:I

    .line 114
    .line 115
    goto :goto_6

    .line 116
    :goto_5
    :try_start_6
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 117
    .line 118
    .line 119
    goto :goto_4

    .line 120
    :goto_6
    return-void

    .line 121
    :goto_7
    iget v1, p0, LXb/u0;->e:I

    .line 122
    .line 123
    add-int/lit8 v1, v1, 0x1

    .line 124
    .line 125
    iput v1, p0, LXb/u0;->e:I

    .line 126
    .line 127
    throw v0
.end method
