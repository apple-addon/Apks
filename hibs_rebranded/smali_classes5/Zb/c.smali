.class public abstract LZb/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field public static f:I

.field public static g:LYb/f;


# instance fields
.field public a:I

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/Thread;

.field public d:LZb/d;

.field public e:Ljava/util/HashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, LYb/f;->c()LYb/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, LZb/c;->g:LYb/f;

    .line 6
    .line 7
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
    iput v0, p0, LZb/c;->a:I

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
    sget v1, LZb/c;->f:I

    .line 18
    .line 19
    add-int/lit8 v2, v1, 0x1

    .line 20
    .line 21
    sput v2, LZb/c;->f:I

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
    iput-object v0, p0, LZb/c;->b:Ljava/lang/String;

    .line 31
    .line 32
    new-instance v0, Ljava/util/HashMap;

    .line 33
    .line 34
    const/4 v1, 0x4

    .line 35
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, LZb/c;->e:Ljava/util/HashMap;

    .line 39
    .line 40
    return-void
.end method

.method public static k(Ljava/io/InputStream;[BII)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    if-ge v0, p3, :cond_1

    .line 3
    .line 4
    add-int v1, p2, v0

    .line 5
    .line 6
    sub-int v2, p3, v0

    .line 7
    .line 8
    invoke-virtual {p0, p1, v1, v2}, Ljava/io/InputStream;->read([BII)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-gtz v1, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    add-int/2addr v0, v1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    :goto_1
    return v0
.end method


# virtual methods
.method public declared-synchronized a(J)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LZb/d;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x4

    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    :try_start_0
    iget v5, p0, LZb/c;->a:I

    .line 8
    .line 9
    if-eqz v5, :cond_4

    .line 10
    .line 11
    if-eq v5, v1, :cond_1

    .line 12
    .line 13
    if-eq v5, v0, :cond_0

    .line 14
    .line 15
    new-instance p1, LZb/d;

    .line 16
    .line 17
    new-instance p2, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v5, "Invalid state: "

    .line 23
    .line 24
    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    iget v5, p0, LZb/c;->a:I

    .line 28
    .line 29
    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-direct {p1, p2}, LZb/d;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iput v4, p0, LZb/c;->a:I

    .line 40
    .line 41
    throw p1

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    goto/16 :goto_3

    .line 44
    .line 45
    :catch_0
    move-exception p1

    .line 46
    goto/16 :goto_2

    .line 47
    .line 48
    :cond_0
    iput v4, p0, LZb/c;->a:I

    .line 49
    .line 50
    new-instance p1, LZb/d;

    .line 51
    .line 52
    const-string p2, "Connection in error"

    .line 53
    .line 54
    iget-object v5, p0, LZb/c;->d:LZb/d;

    .line 55
    .line 56
    invoke-direct {p1, p2, v5}, LZb/d;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    throw p1
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    :cond_1
    if-eqz v5, :cond_3

    .line 61
    .line 62
    if-eq v5, v1, :cond_3

    .line 63
    .line 64
    if-eq v5, v0, :cond_3

    .line 65
    .line 66
    :try_start_1
    sget p1, LYb/f;->b:I

    .line 67
    .line 68
    if-lt p1, v2, :cond_2

    .line 69
    .line 70
    sget-object p1, LZb/c;->g:LYb/f;

    .line 71
    .line 72
    new-instance p2, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 75
    .line 76
    .line 77
    const-string v0, "Invalid state: "

    .line 78
    .line 79
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    iget v0, p0, LZb/c;->a:I

    .line 83
    .line 84
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :catchall_1
    move-exception p1

    .line 96
    goto/16 :goto_4

    .line 97
    .line 98
    :cond_2
    :goto_0
    iput v4, p0, LZb/c;->a:I

    .line 99
    .line 100
    iput-object v3, p0, LZb/c;->c:Ljava/lang/Thread;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 101
    .line 102
    :cond_3
    monitor-exit p0

    .line 103
    return-void

    .line 104
    :cond_4
    :try_start_2
    iput v2, p0, LZb/c;->a:I

    .line 105
    .line 106
    iput-object v3, p0, LZb/c;->d:LZb/d;

    .line 107
    .line 108
    new-instance v5, Ljava/lang/Thread;

    .line 109
    .line 110
    iget-object v6, p0, LZb/c;->b:Ljava/lang/String;

    .line 111
    .line 112
    invoke-direct {v5, p0, v6}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    iput-object v5, p0, LZb/c;->c:Ljava/lang/Thread;

    .line 116
    .line 117
    invoke-virtual {v5, v2}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 118
    .line 119
    .line 120
    iget-object v5, p0, LZb/c;->c:Ljava/lang/Thread;

    .line 121
    .line 122
    monitor-enter v5
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 123
    :try_start_3
    iget-object v6, p0, LZb/c;->c:Ljava/lang/Thread;

    .line 124
    .line 125
    invoke-virtual {v6}, Ljava/lang/Thread;->start()V

    .line 126
    .line 127
    .line 128
    iget-object v6, p0, LZb/c;->c:Ljava/lang/Thread;

    .line 129
    .line 130
    invoke-virtual {v6, p1, p2}, Ljava/lang/Object;->wait(J)V

    .line 131
    .line 132
    .line 133
    iget p1, p0, LZb/c;->a:I

    .line 134
    .line 135
    if-eq p1, v2, :cond_9

    .line 136
    .line 137
    const/4 p2, 0x2

    .line 138
    if-eq p1, p2, :cond_7

    .line 139
    .line 140
    monitor-exit v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 141
    if-eqz p1, :cond_6

    .line 142
    .line 143
    if-eq p1, v1, :cond_6

    .line 144
    .line 145
    if-eq p1, v0, :cond_6

    .line 146
    .line 147
    :try_start_4
    sget p1, LYb/f;->b:I

    .line 148
    .line 149
    if-lt p1, v2, :cond_5

    .line 150
    .line 151
    sget-object p1, LZb/c;->g:LYb/f;

    .line 152
    .line 153
    new-instance p2, Ljava/lang/StringBuilder;

    .line 154
    .line 155
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 156
    .line 157
    .line 158
    const-string v0, "Invalid state: "

    .line 159
    .line 160
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    iget v0, p0, LZb/c;->a:I

    .line 164
    .line 165
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p2

    .line 172
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    :cond_5
    iput v4, p0, LZb/c;->a:I

    .line 176
    .line 177
    iput-object v3, p0, LZb/c;->c:Ljava/lang/Thread;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 178
    .line 179
    :cond_6
    monitor-exit p0

    .line 180
    return-void

    .line 181
    :catchall_2
    move-exception p1

    .line 182
    goto :goto_1

    .line 183
    :cond_7
    :try_start_5
    iget-object p1, p0, LZb/c;->d:LZb/d;

    .line 184
    .line 185
    if-nez p1, :cond_8

    .line 186
    .line 187
    iput v1, p0, LZb/c;->a:I

    .line 188
    .line 189
    monitor-exit v5
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 190
    monitor-exit p0

    .line 191
    return-void

    .line 192
    :cond_8
    :try_start_6
    iput v0, p0, LZb/c;->a:I

    .line 193
    .line 194
    iput-object v3, p0, LZb/c;->c:Ljava/lang/Thread;

    .line 195
    .line 196
    throw p1

    .line 197
    :cond_9
    iput v4, p0, LZb/c;->a:I

    .line 198
    .line 199
    iput-object v3, p0, LZb/c;->c:Ljava/lang/Thread;

    .line 200
    .line 201
    new-instance p1, LZb/d;

    .line 202
    .line 203
    const-string p2, "Connection timeout"

    .line 204
    .line 205
    invoke-direct {p1, p2}, LZb/d;-><init>(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    throw p1

    .line 209
    :goto_1
    monitor-exit v5
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 210
    :try_start_7
    throw p1
    :try_end_7
    .catch Ljava/lang/InterruptedException; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 211
    :goto_2
    :try_start_8
    iput v4, p0, LZb/c;->a:I

    .line 212
    .line 213
    iput-object v3, p0, LZb/c;->c:Ljava/lang/Thread;

    .line 214
    .line 215
    new-instance p2, LZb/d;

    .line 216
    .line 217
    invoke-direct {p2, p1}, LZb/d;-><init>(Ljava/lang/Throwable;)V

    .line 218
    .line 219
    .line 220
    throw p2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 221
    :goto_3
    :try_start_9
    iget p2, p0, LZb/c;->a:I

    .line 222
    .line 223
    if-eqz p2, :cond_b

    .line 224
    .line 225
    if-eq p2, v1, :cond_b

    .line 226
    .line 227
    if-eq p2, v0, :cond_b

    .line 228
    .line 229
    sget p2, LYb/f;->b:I

    .line 230
    .line 231
    if-lt p2, v2, :cond_a

    .line 232
    .line 233
    sget-object p2, LZb/c;->g:LYb/f;

    .line 234
    .line 235
    new-instance v0, Ljava/lang/StringBuilder;

    .line 236
    .line 237
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 238
    .line 239
    .line 240
    const-string v1, "Invalid state: "

    .line 241
    .line 242
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    iget v1, p0, LZb/c;->a:I

    .line 246
    .line 247
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    invoke-virtual {p2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    :cond_a
    iput v4, p0, LZb/c;->a:I

    .line 258
    .line 259
    iput-object v3, p0, LZb/c;->c:Ljava/lang/Thread;

    .line 260
    .line 261
    :cond_b
    throw p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 262
    :goto_4
    monitor-exit p0

    .line 263
    throw p1
.end method

.method public declared-synchronized b(Z)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, LZb/c;->a:I

    .line 3
    .line 4
    if-eqz v0, :cond_6

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    const/4 v4, 0x0

    .line 10
    if-eq v0, v1, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    if-eq v0, v1, :cond_2

    .line 14
    .line 15
    const/4 p1, 0x4

    .line 16
    if-eq v0, p1, :cond_4

    .line 17
    .line 18
    sget p1, LYb/f;->b:I

    .line 19
    .line 20
    if-lt p1, v3, :cond_0

    .line 21
    .line 22
    sget-object p1, LZb/c;->g:LYb/f;

    .line 23
    .line 24
    new-instance v0, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v1, "Invalid state: "

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    iget v1, p0, LZb/c;->a:I

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception p1

    .line 48
    goto :goto_3

    .line 49
    :cond_0
    :goto_0
    iput-object v4, p0, LZb/c;->c:Ljava/lang/Thread;

    .line 50
    .line 51
    iput v2, p0, LZb/c;->a:I

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_1
    const/4 p1, 0x1

    .line 55
    :cond_2
    iget-object v0, p0, LZb/c;->e:Ljava/util/HashMap;

    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    .line 58
    .line 59
    .line 60
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    if-eqz v0, :cond_3

    .line 62
    .line 63
    if-nez p1, :cond_3

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_3
    :try_start_1
    invoke-virtual {p0, p1}, LZb/c;->d(Z)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    .line 68
    .line 69
    :cond_4
    move-object p1, v4

    .line 70
    goto :goto_1

    .line 71
    :catch_0
    move-exception p1

    .line 72
    :goto_1
    :try_start_2
    iput-object v4, p0, LZb/c;->c:Ljava/lang/Thread;

    .line 73
    .line 74
    iput v2, p0, LZb/c;->a:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 75
    .line 76
    move-object v4, p1

    .line 77
    :goto_2
    if-nez v4, :cond_5

    .line 78
    .line 79
    monitor-exit p0

    .line 80
    return-void

    .line 81
    :cond_5
    :try_start_3
    throw v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 82
    :cond_6
    monitor-exit p0

    .line 83
    return-void

    .line 84
    :goto_3
    monitor-exit p0

    .line 85
    throw p1
.end method

.method public abstract c()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public abstract d(Z)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract e(LZb/b;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract f(LZb/a;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract g()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public final h()V
    .locals 4

    .line 1
    :goto_0
    iget-object v0, p0, LZb/c;->c:Ljava/lang/Thread;

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-ne v0, v1, :cond_5

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    :try_start_0
    invoke-virtual {p0}, LZb/c;->j()LZb/a;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_2

    .line 15
    .line 16
    monitor-enter p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    :try_start_1
    iget-object v2, p0, LZb/c;->e:Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, LZb/b;

    .line 24
    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    sget v1, LYb/f;->b:I

    .line 28
    .line 29
    const/4 v2, 0x4

    .line 30
    if-lt v1, v2, :cond_0

    .line 31
    .line 32
    sget-object v1, LZb/c;->g:LYb/f;

    .line 33
    .line 34
    const-string v2, "Invalid key, skipping message"

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :catchall_0
    move-exception v1

    .line 41
    goto :goto_3

    .line 42
    :cond_0
    :goto_1
    invoke-virtual {p0}, LZb/c;->g()V

    .line 43
    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_1
    invoke-virtual {p0, v1}, LZb/c;->e(LZb/b;)V

    .line 47
    .line 48
    .line 49
    iput-boolean v0, v1, LZb/b;->b:Z

    .line 50
    .line 51
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    .line 52
    .line 53
    .line 54
    :goto_2
    monitor-exit p0

    .line 55
    goto :goto_0

    .line 56
    :goto_3
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    :try_start_2
    throw v1

    .line 58
    :catch_0
    move-exception v1

    .line 59
    goto :goto_4

    .line 60
    :cond_2
    new-instance v1, Ljava/io/IOException;

    .line 61
    .line 62
    const-string v2, "end of stream"

    .line 63
    .line 64
    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw v1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 68
    :goto_4
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    if-eqz v2, :cond_3

    .line 73
    .line 74
    const-string v3, "Read timed out"

    .line 75
    .line 76
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_3

    .line 81
    .line 82
    goto :goto_5

    .line 83
    :cond_3
    const/4 v0, 0x0

    .line 84
    :goto_5
    xor-int/lit8 v2, v0, 0x1

    .line 85
    .line 86
    if-nez v0, :cond_4

    .line 87
    .line 88
    sget v0, LYb/f;->b:I

    .line 89
    .line 90
    const/4 v3, 0x3

    .line 91
    if-lt v0, v3, :cond_4

    .line 92
    .line 93
    sget-object v0, LZb/c;->g:LYb/f;

    .line 94
    .line 95
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 96
    .line 97
    .line 98
    :cond_4
    :try_start_3
    invoke-virtual {p0, v2}, LZb/c;->b(Z)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :catch_1
    move-exception v0

    .line 103
    sget-object v1, LZb/c;->g:LYb/f;

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_5
    return-void
.end method

.method public abstract i(LZb/a;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract j()LZb/a;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public declared-synchronized l(LZb/a;LZb/b;J)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0, p1}, LZb/c;->i(LZb/a;)V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p2, LZb/b;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 7
    .line 8
    :try_start_1
    iget-object v0, p0, LZb/c;->e:Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, LZb/c;->f(LZb/a;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    add-long/2addr v0, p3

    .line 21
    iput-wide v0, p2, LZb/b;->a:J

    .line 22
    .line 23
    :goto_0
    iget-boolean v0, p2, LZb/b;->b:Z

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0, p3, p4}, Ljava/lang/Object;->wait(J)V

    .line 28
    .line 29
    .line 30
    iget-wide p3, p2, LZb/b;->a:J

    .line 31
    .line 32
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 33
    .line 34
    .line 35
    move-result-wide v0

    .line 36
    sub-long/2addr p3, v0

    .line 37
    const-wide/16 v0, 0x0

    .line 38
    .line 39
    cmp-long v2, p3, v0

    .line 40
    .line 41
    if-lez v2, :cond_0

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    new-instance p2, LZb/d;

    .line 45
    .line 46
    new-instance p3, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    iget-object p4, p0, LZb/c;->b:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string p4, " timedout waiting for response to "

    .line 57
    .line 58
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p3

    .line 68
    invoke-direct {p2, p3}, LZb/d;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p2
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 72
    :catchall_0
    move-exception p2

    .line 73
    goto :goto_4

    .line 74
    :catch_0
    move-exception p2

    .line 75
    goto :goto_1

    .line 76
    :catch_1
    move-exception p2

    .line 77
    goto :goto_2

    .line 78
    :cond_1
    :try_start_2
    iget-object p2, p0, LZb/c;->e:Ljava/util/HashMap;

    .line 79
    .line 80
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 81
    .line 82
    .line 83
    monitor-exit p0

    .line 84
    return-void

    .line 85
    :catchall_1
    move-exception p1

    .line 86
    goto :goto_5

    .line 87
    :goto_1
    :try_start_3
    new-instance p3, LZb/d;

    .line 88
    .line 89
    invoke-direct {p3, p2}, LZb/d;-><init>(Ljava/lang/Throwable;)V

    .line 90
    .line 91
    .line 92
    throw p3

    .line 93
    :goto_2
    sget p3, LYb/f;->b:I

    .line 94
    .line 95
    const/4 p4, 0x2

    .line 96
    if-le p3, p4, :cond_2

    .line 97
    .line 98
    sget-object p3, LZb/c;->g:LYb/f;

    .line 99
    .line 100
    invoke-virtual {p2, p3}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 101
    .line 102
    .line 103
    :cond_2
    const/4 p3, 0x1

    .line 104
    :try_start_4
    invoke-virtual {p0, p3}, LZb/c;->b(Z)V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 105
    .line 106
    .line 107
    goto :goto_3

    .line 108
    :catch_2
    move-exception p3

    .line 109
    :try_start_5
    sget-object p4, LZb/c;->g:LYb/f;

    .line 110
    .line 111
    invoke-virtual {p3, p4}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 112
    .line 113
    .line 114
    :goto_3
    throw p2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 115
    :goto_4
    :try_start_6
    iget-object p3, p0, LZb/c;->e:Ljava/util/HashMap;

    .line 116
    .line 117
    invoke-virtual {p3, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    throw p2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 121
    :goto_5
    monitor-exit p0

    .line 122
    throw p1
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
    invoke-virtual {p0}, LZb/c;->c()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 7
    .line 8
    .line 9
    monitor-enter v0

    .line 10
    :try_start_1
    iget-object v2, p0, LZb/c;->c:Ljava/lang/Thread;

    .line 11
    .line 12
    if-eq v0, v2, :cond_0

    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iput v1, p0, LZb/c;->a:I

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->notify()V

    .line 21
    .line 22
    .line 23
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    invoke-virtual {p0}, LZb/c;->h()V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :goto_0
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 29
    throw v1

    .line 30
    :catchall_1
    move-exception v2

    .line 31
    monitor-enter v0

    .line 32
    :try_start_3
    iget-object v3, p0, LZb/c;->c:Ljava/lang/Thread;

    .line 33
    .line 34
    if-eq v0, v3, :cond_1

    .line 35
    .line 36
    monitor-exit v0

    .line 37
    return-void

    .line 38
    :catchall_2
    move-exception v1

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    iput v1, p0, LZb/c;->a:I

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/Object;->notify()V

    .line 43
    .line 44
    .line 45
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 46
    throw v2

    .line 47
    :goto_1
    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 48
    throw v1

    .line 49
    :catch_0
    move-exception v2

    .line 50
    monitor-enter v0

    .line 51
    :try_start_5
    iget-object v3, p0, LZb/c;->c:Ljava/lang/Thread;

    .line 52
    .line 53
    if-eq v0, v3, :cond_3

    .line 54
    .line 55
    sget v3, LYb/f;->b:I

    .line 56
    .line 57
    if-lt v3, v1, :cond_2

    .line 58
    .line 59
    sget-object v1, LZb/c;->g:LYb/f;

    .line 60
    .line 61
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 62
    .line 63
    .line 64
    goto :goto_2

    .line 65
    :catchall_3
    move-exception v1

    .line 66
    goto :goto_3

    .line 67
    :cond_2
    :goto_2
    monitor-exit v0

    .line 68
    return-void

    .line 69
    :cond_3
    new-instance v3, LZb/d;

    .line 70
    .line 71
    invoke-direct {v3, v2}, LZb/d;-><init>(Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    iput-object v3, p0, LZb/c;->d:LZb/d;

    .line 75
    .line 76
    iput v1, p0, LZb/c;->a:I

    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/Object;->notify()V

    .line 79
    .line 80
    .line 81
    monitor-exit v0

    .line 82
    return-void

    .line 83
    :goto_3
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 84
    throw v1
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LZb/c;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
