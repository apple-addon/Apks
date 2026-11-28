.class public final Lnk/g;
.super Lqk/f$b;
.source "MusicApp"

# interfaces
.implements Ljk/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnk/g$a;
    }
.end annotation


# instance fields
.field public final b:Ljk/G;

.field public c:Ljava/net/Socket;

.field public d:Ljava/net/Socket;

.field public e:Ljk/s;

.field public f:Ljk/z;

.field public g:Lqk/f;

.field public h:Lwk/C;

.field public i:Lwk/B;

.field public j:Z

.field public k:Z

.field public l:I

.field public m:I

.field public n:I

.field public o:I

.field public final p:Ljava/util/ArrayList;

.field public q:J


# direct methods
.method public constructor <init>(Lnk/k;Ljk/G;)V
    .locals 1

    .line 1
    const-string v0, "connectionPool"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "route"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lqk/f$b;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Lnk/g;->b:Ljk/G;

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    iput p1, p0, Lnk/g;->o:I

    .line 18
    .line 19
    new-instance p1, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lnk/g;->p:Ljava/util/ArrayList;

    .line 25
    .line 26
    const-wide p1, 0x7fffffffffffffffL

    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    iput-wide p1, p0, Lnk/g;->q:J

    .line 32
    .line 33
    return-void
.end method

.method public static d(Ljk/y;Ljk/G;Ljava/io/IOException;)V
    .locals 3

    .line 1
    const-string v0, "client"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "failedRoute"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "failure"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p1, Ljk/G;->b:Ljava/net/Proxy;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget-object v1, Ljava/net/Proxy$Type;->DIRECT:Ljava/net/Proxy$Type;

    .line 23
    .line 24
    if-eq v0, v1, :cond_0

    .line 25
    .line 26
    iget-object v0, p1, Ljk/G;->a:Ljk/a;

    .line 27
    .line 28
    iget-object v1, v0, Ljk/a;->h:Ljava/net/ProxySelector;

    .line 29
    .line 30
    iget-object v0, v0, Ljk/a;->i:Ljk/u;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljk/u;->i()Ljava/net/URI;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object v2, p1, Ljk/G;->b:Ljava/net/Proxy;

    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/net/Proxy;->address()Ljava/net/SocketAddress;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v0, v2, p2}, Ljava/net/ProxySelector;->connectFailed(Ljava/net/URI;Ljava/net/SocketAddress;Ljava/io/IOException;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    iget-object p0, p0, Ljk/y;->e0:LV0/m0;

    .line 46
    .line 47
    monitor-enter p0

    .line 48
    :try_start_0
    iget-object p2, p0, LV0/m0;->a:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p2, Ljava/util/LinkedHashSet;

    .line 51
    .line 52
    invoke-interface {p2, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    .line 54
    .line 55
    monitor-exit p0

    .line 56
    return-void

    .line 57
    :catchall_0
    move-exception p1

    .line 58
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 59
    throw p1
.end method


# virtual methods
.method public final declared-synchronized a(Lqk/f;Lqk/v;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "connection"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string p1, "settings"

    .line 8
    .line 9
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget p1, p2, Lqk/v;->a:I

    .line 13
    .line 14
    and-int/lit8 p1, p1, 0x10

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    iget-object p1, p2, Lqk/v;->b:[I

    .line 19
    .line 20
    const/4 p2, 0x4

    .line 21
    aget p1, p1, p2

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const p1, 0x7fffffff

    .line 25
    .line 26
    .line 27
    :goto_0
    iput p1, p0, Lnk/g;->o:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    monitor-exit p0

    .line 30
    return-void

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    throw p1
.end method

.method public final b(Lqk/r;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object p0, Lqk/b;->REFUSED_STREAM:Lqk/b;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, p0, v0}, Lqk/r;->c(Lqk/b;Ljava/io/IOException;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final c(IIIZLjk/e;Ljk/p;)V
    .locals 12

    .line 1
    move-object/from16 v2, p5

    .line 2
    .line 3
    move-object/from16 v1, p6

    .line 4
    .line 5
    const-string v0, "call"

    .line 6
    .line 7
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v0, "eventListener"

    .line 11
    .line 12
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lnk/g;->f:Ljk/z;

    .line 16
    .line 17
    if-nez v0, :cond_e

    .line 18
    .line 19
    iget-object v0, p0, Lnk/g;->b:Ljk/G;

    .line 20
    .line 21
    iget-object v0, v0, Ljk/G;->a:Ljk/a;

    .line 22
    .line 23
    iget-object v0, v0, Ljk/a;->k:Ljava/util/List;

    .line 24
    .line 25
    new-instance v7, Lnk/b;

    .line 26
    .line 27
    invoke-direct {v7, v0}, Lnk/b;-><init>(Ljava/util/List;)V

    .line 28
    .line 29
    .line 30
    iget-object v3, p0, Lnk/g;->b:Ljk/G;

    .line 31
    .line 32
    iget-object v3, v3, Ljk/G;->a:Ljk/a;

    .line 33
    .line 34
    iget-object v4, v3, Ljk/a;->c:Ljavax/net/ssl/SSLSocketFactory;

    .line 35
    .line 36
    if-nez v4, :cond_2

    .line 37
    .line 38
    sget-object v3, Ljk/k;->f:Ljk/k;

    .line 39
    .line 40
    invoke-interface {v0, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    iget-object v0, p0, Lnk/g;->b:Ljk/G;

    .line 47
    .line 48
    iget-object v0, v0, Ljk/G;->a:Ljk/a;

    .line 49
    .line 50
    iget-object v0, v0, Ljk/a;->i:Ljk/u;

    .line 51
    .line 52
    iget-object v0, v0, Ljk/u;->d:Ljava/lang/String;

    .line 53
    .line 54
    sget-object v3, Lsk/h;->a:Lsk/h;

    .line 55
    .line 56
    sget-object v3, Lsk/h;->a:Lsk/h;

    .line 57
    .line 58
    invoke-virtual {v3, v0}, Lsk/h;->f(Ljava/lang/String;)Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-eqz v3, :cond_0

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    new-instance p0, Lnk/l;

    .line 66
    .line 67
    new-instance p1, Ljava/net/UnknownServiceException;

    .line 68
    .line 69
    const-string p2, "CLEARTEXT communication to "

    .line 70
    .line 71
    const-string p3, " not permitted by network security policy"

    .line 72
    .line 73
    invoke-static {p2, v0, p3}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    invoke-direct {p1, p2}, Ljava/net/UnknownServiceException;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-direct {p0, p1}, Lnk/l;-><init>(Ljava/io/IOException;)V

    .line 81
    .line 82
    .line 83
    throw p0

    .line 84
    :cond_1
    new-instance p0, Lnk/l;

    .line 85
    .line 86
    new-instance p1, Ljava/net/UnknownServiceException;

    .line 87
    .line 88
    const-string p2, "CLEARTEXT communication not enabled for client"

    .line 89
    .line 90
    invoke-direct {p1, p2}, Ljava/net/UnknownServiceException;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-direct {p0, p1}, Lnk/l;-><init>(Ljava/io/IOException;)V

    .line 94
    .line 95
    .line 96
    throw p0

    .line 97
    :cond_2
    iget-object v0, v3, Ljk/a;->j:Ljava/util/List;

    .line 98
    .line 99
    sget-object v3, Ljk/z;->H2_PRIOR_KNOWLEDGE:Ljk/z;

    .line 100
    .line 101
    invoke-interface {v0, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-nez v0, :cond_d

    .line 106
    .line 107
    :goto_0
    const/4 v8, 0x0

    .line 108
    move-object v9, v8

    .line 109
    :goto_1
    const/4 v10, 0x1

    .line 110
    :try_start_0
    iget-object v0, p0, Lnk/g;->b:Ljk/G;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_3

    .line 111
    .line 112
    :try_start_1
    iget-object v3, v0, Ljk/G;->a:Ljk/a;

    .line 113
    .line 114
    iget-object v3, v3, Ljk/a;->c:Ljavax/net/ssl/SSLSocketFactory;

    .line 115
    .line 116
    if-eqz v3, :cond_3

    .line 117
    .line 118
    iget-object v0, v0, Ljk/G;->b:Ljava/net/Proxy;

    .line 119
    .line 120
    invoke-virtual {v0}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    sget-object v3, Ljava/net/Proxy$Type;->HTTP:Ljava/net/Proxy$Type;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2

    .line 125
    .line 126
    if-ne v0, v3, :cond_3

    .line 127
    .line 128
    move v0, v10

    .line 129
    goto :goto_2

    .line 130
    :cond_3
    const/4 v0, 0x0

    .line 131
    :goto_2
    if-eqz v0, :cond_4

    .line 132
    .line 133
    move v3, p2

    .line 134
    move v4, p3

    .line 135
    move-object v6, v1

    .line 136
    move-object v5, v2

    .line 137
    move-object v1, p0

    .line 138
    move v2, p1

    .line 139
    :try_start_2
    invoke-virtual/range {v1 .. v6}, Lnk/g;->f(IIILjk/e;Ljk/p;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 140
    .line 141
    .line 142
    move v11, v3

    .line 143
    move-object v2, v5

    .line 144
    move-object v1, v6

    .line 145
    :try_start_3
    iget-object v0, p0, Lnk/g;->c:Ljava/net/Socket;

    .line 146
    .line 147
    if-nez v0, :cond_5

    .line 148
    .line 149
    goto :goto_4

    .line 150
    :catch_0
    move-exception v0

    .line 151
    :goto_3
    move-object v6, v0

    .line 152
    goto :goto_7

    .line 153
    :catch_1
    move-exception v0

    .line 154
    move v11, v3

    .line 155
    move-object v2, v5

    .line 156
    move-object v1, v6

    .line 157
    goto :goto_3

    .line 158
    :cond_4
    move v11, p2

    .line 159
    invoke-virtual {p0, p1, p2, v2, v1}, Lnk/g;->e(IILjk/e;Ljk/p;)V

    .line 160
    .line 161
    .line 162
    :cond_5
    invoke-virtual {p0, v7, v2, v1}, Lnk/g;->g(Lnk/b;Ljk/e;Ljk/p;)V

    .line 163
    .line 164
    .line 165
    iget-object v0, p0, Lnk/g;->b:Ljk/G;

    .line 166
    .line 167
    iget-object v3, v0, Ljk/G;->c:Ljava/net/InetSocketAddress;

    .line 168
    .line 169
    iget-object v0, v0, Ljk/G;->b:Ljava/net/Proxy;

    .line 170
    .line 171
    iget-object v4, p0, Lnk/g;->f:Ljk/z;

    .line 172
    .line 173
    invoke-virtual {v1, v2, v3, v0, v4}, Ljk/p;->connectEnd(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Ljk/z;)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    .line 174
    .line 175
    .line 176
    :goto_4
    iget-object p1, p0, Lnk/g;->b:Ljk/G;

    .line 177
    .line 178
    iget-object p2, p1, Ljk/G;->a:Ljk/a;

    .line 179
    .line 180
    iget-object p2, p2, Ljk/a;->c:Ljavax/net/ssl/SSLSocketFactory;

    .line 181
    .line 182
    if-eqz p2, :cond_7

    .line 183
    .line 184
    iget-object p1, p1, Ljk/G;->b:Ljava/net/Proxy;

    .line 185
    .line 186
    invoke-virtual {p1}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    sget-object p2, Ljava/net/Proxy$Type;->HTTP:Ljava/net/Proxy$Type;

    .line 191
    .line 192
    if-ne p1, p2, :cond_7

    .line 193
    .line 194
    iget-object p1, p0, Lnk/g;->c:Ljava/net/Socket;

    .line 195
    .line 196
    if-eqz p1, :cond_6

    .line 197
    .line 198
    goto :goto_5

    .line 199
    :cond_6
    new-instance p0, Lnk/l;

    .line 200
    .line 201
    new-instance p1, Ljava/net/ProtocolException;

    .line 202
    .line 203
    const-string p2, "Too many tunnel connections attempted: 21"

    .line 204
    .line 205
    invoke-direct {p1, p2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    invoke-direct {p0, p1}, Lnk/l;-><init>(Ljava/io/IOException;)V

    .line 209
    .line 210
    .line 211
    throw p0

    .line 212
    :cond_7
    :goto_5
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 213
    .line 214
    .line 215
    move-result-wide p1

    .line 216
    iput-wide p1, p0, Lnk/g;->q:J

    .line 217
    .line 218
    return-void

    .line 219
    :catch_2
    move-exception v0

    .line 220
    goto :goto_6

    .line 221
    :catch_3
    move-exception v0

    .line 222
    :goto_6
    move v11, p2

    .line 223
    goto :goto_3

    .line 224
    :goto_7
    iget-object v0, p0, Lnk/g;->d:Ljava/net/Socket;

    .line 225
    .line 226
    if-eqz v0, :cond_8

    .line 227
    .line 228
    invoke-static {v0}, Lkk/b;->e(Ljava/net/Socket;)V

    .line 229
    .line 230
    .line 231
    :cond_8
    iget-object v0, p0, Lnk/g;->c:Ljava/net/Socket;

    .line 232
    .line 233
    if-eqz v0, :cond_9

    .line 234
    .line 235
    invoke-static {v0}, Lkk/b;->e(Ljava/net/Socket;)V

    .line 236
    .line 237
    .line 238
    :cond_9
    iput-object v8, p0, Lnk/g;->d:Ljava/net/Socket;

    .line 239
    .line 240
    iput-object v8, p0, Lnk/g;->c:Ljava/net/Socket;

    .line 241
    .line 242
    iput-object v8, p0, Lnk/g;->h:Lwk/C;

    .line 243
    .line 244
    iput-object v8, p0, Lnk/g;->i:Lwk/B;

    .line 245
    .line 246
    iput-object v8, p0, Lnk/g;->e:Ljk/s;

    .line 247
    .line 248
    iput-object v8, p0, Lnk/g;->f:Ljk/z;

    .line 249
    .line 250
    iput-object v8, p0, Lnk/g;->g:Lqk/f;

    .line 251
    .line 252
    iput v10, p0, Lnk/g;->o:I

    .line 253
    .line 254
    iget-object v0, p0, Lnk/g;->b:Ljk/G;

    .line 255
    .line 256
    iget-object v3, v0, Ljk/G;->c:Ljava/net/InetSocketAddress;

    .line 257
    .line 258
    iget-object v4, v0, Ljk/G;->b:Ljava/net/Proxy;

    .line 259
    .line 260
    const/4 v5, 0x0

    .line 261
    invoke-virtual/range {v1 .. v6}, Ljk/p;->connectFailed(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Ljk/z;Ljava/io/IOException;)V

    .line 262
    .line 263
    .line 264
    if-nez v9, :cond_a

    .line 265
    .line 266
    new-instance v9, Lnk/l;

    .line 267
    .line 268
    invoke-direct {v9, v6}, Lnk/l;-><init>(Ljava/io/IOException;)V

    .line 269
    .line 270
    .line 271
    goto :goto_8

    .line 272
    :cond_a
    iget-object v0, v9, Lnk/l;->a:Ljava/io/IOException;

    .line 273
    .line 274
    invoke-static {v0, v6}, LL0/a;->g(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 275
    .line 276
    .line 277
    iput-object v6, v9, Lnk/l;->b:Ljava/io/IOException;

    .line 278
    .line 279
    :goto_8
    if-eqz p4, :cond_c

    .line 280
    .line 281
    iput-boolean v10, v7, Lnk/b;->d:Z

    .line 282
    .line 283
    iget-boolean v0, v7, Lnk/b;->c:Z

    .line 284
    .line 285
    if-eqz v0, :cond_c

    .line 286
    .line 287
    instance-of v0, v6, Ljava/net/ProtocolException;

    .line 288
    .line 289
    if-nez v0, :cond_c

    .line 290
    .line 291
    instance-of v0, v6, Ljava/io/InterruptedIOException;

    .line 292
    .line 293
    if-nez v0, :cond_c

    .line 294
    .line 295
    instance-of v0, v6, Ljavax/net/ssl/SSLHandshakeException;

    .line 296
    .line 297
    if-eqz v0, :cond_b

    .line 298
    .line 299
    invoke-virtual {v6}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    instance-of v0, v0, Ljava/security/cert/CertificateException;

    .line 304
    .line 305
    if-nez v0, :cond_c

    .line 306
    .line 307
    :cond_b
    instance-of v0, v6, Ljavax/net/ssl/SSLPeerUnverifiedException;

    .line 308
    .line 309
    if-nez v0, :cond_c

    .line 310
    .line 311
    instance-of v0, v6, Ljavax/net/ssl/SSLException;

    .line 312
    .line 313
    if-eqz v0, :cond_c

    .line 314
    .line 315
    move-object/from16 v2, p5

    .line 316
    .line 317
    move-object/from16 v1, p6

    .line 318
    .line 319
    goto/16 :goto_1

    .line 320
    .line 321
    :cond_c
    throw v9

    .line 322
    :cond_d
    new-instance p0, Lnk/l;

    .line 323
    .line 324
    new-instance p1, Ljava/net/UnknownServiceException;

    .line 325
    .line 326
    const-string p2, "H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"

    .line 327
    .line 328
    invoke-direct {p1, p2}, Ljava/net/UnknownServiceException;-><init>(Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    invoke-direct {p0, p1}, Lnk/l;-><init>(Ljava/io/IOException;)V

    .line 332
    .line 333
    .line 334
    throw p0

    .line 335
    :cond_e
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 336
    .line 337
    const-string p1, "already connected"

    .line 338
    .line 339
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    throw p0
.end method

.method public final e(IILjk/e;Ljk/p;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lnk/g;->b:Ljk/G;

    .line 2
    .line 3
    iget-object v1, v0, Ljk/G;->b:Ljava/net/Proxy;

    .line 4
    .line 5
    iget-object v0, v0, Ljk/G;->a:Ljk/a;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    const/4 v2, -0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    sget-object v3, Lnk/g$a;->a:[I

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    aget v2, v3, v2

    .line 22
    .line 23
    :goto_0
    const/4 v3, 0x1

    .line 24
    if-eq v2, v3, :cond_1

    .line 25
    .line 26
    const/4 v3, 0x2

    .line 27
    if-eq v2, v3, :cond_1

    .line 28
    .line 29
    new-instance v0, Ljava/net/Socket;

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/net/Socket;-><init>(Ljava/net/Proxy;)V

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    iget-object v0, v0, Ljk/a;->b:Ljavax/net/SocketFactory;

    .line 36
    .line 37
    invoke-virtual {v0}, Ljavax/net/SocketFactory;->createSocket()Ljava/net/Socket;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    :goto_1
    iput-object v0, p0, Lnk/g;->c:Ljava/net/Socket;

    .line 45
    .line 46
    iget-object v2, p0, Lnk/g;->b:Ljk/G;

    .line 47
    .line 48
    iget-object v2, v2, Ljk/G;->c:Ljava/net/InetSocketAddress;

    .line 49
    .line 50
    invoke-virtual {p4, p3, v2, v1}, Ljk/p;->connectStart(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, p2}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 54
    .line 55
    .line 56
    :try_start_0
    sget-object p2, Lsk/h;->a:Lsk/h;

    .line 57
    .line 58
    sget-object p2, Lsk/h;->a:Lsk/h;

    .line 59
    .line 60
    iget-object p3, p0, Lnk/g;->b:Ljk/G;

    .line 61
    .line 62
    iget-object p3, p3, Ljk/G;->c:Ljava/net/InetSocketAddress;

    .line 63
    .line 64
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    const-string p2, "address"

    .line 68
    .line 69
    invoke-static {p3, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, p3, p1}, Ljava/net/Socket;->connect(Ljava/net/SocketAddress;I)V
    :try_end_0
    .catch Ljava/net/ConnectException; {:try_start_0 .. :try_end_0} :catch_1

    .line 73
    .line 74
    .line 75
    :try_start_1
    invoke-static {v0}, Lwk/v;->e(Ljava/net/Socket;)Lwk/d;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-static {p1}, Lwk/v;->b(Lwk/I;)Lwk/C;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    iput-object p1, p0, Lnk/g;->h:Lwk/C;

    .line 84
    .line 85
    invoke-static {v0}, Lwk/v;->d(Ljava/net/Socket;)Lwk/c;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-static {p1}, Lwk/v;->a(Lwk/G;)Lwk/B;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    iput-object p1, p0, Lnk/g;->i:Lwk/B;
    :try_end_1
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_0

    .line 94
    .line 95
    return-void

    .line 96
    :catch_0
    move-exception p0

    .line 97
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    const-string p2, "throw with null exception"

    .line 102
    .line 103
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    if-nez p1, :cond_2

    .line 108
    .line 109
    return-void

    .line 110
    :cond_2
    new-instance p1, Ljava/io/IOException;

    .line 111
    .line 112
    invoke-direct {p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 113
    .line 114
    .line 115
    throw p1

    .line 116
    :catch_1
    move-exception p1

    .line 117
    new-instance p2, Ljava/net/ConnectException;

    .line 118
    .line 119
    new-instance p3, Ljava/lang/StringBuilder;

    .line 120
    .line 121
    const-string p4, "Failed to connect to "

    .line 122
    .line 123
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    iget-object p0, p0, Lnk/g;->b:Ljk/G;

    .line 127
    .line 128
    iget-object p0, p0, Ljk/G;->c:Ljava/net/InetSocketAddress;

    .line 129
    .line 130
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    invoke-direct {p2, p0}, Ljava/net/ConnectException;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 141
    .line 142
    .line 143
    throw p2
.end method

.method public final f(IIILjk/e;Ljk/p;)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v1, Ljk/A$a;

    .line 2
    .line 3
    invoke-direct {v1}, Ljk/A$a;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v2, p0, Lnk/g;->b:Ljk/G;

    .line 7
    .line 8
    iget-object v3, v2, Ljk/G;->a:Ljk/a;

    .line 9
    .line 10
    const-string v4, "url"

    .line 11
    .line 12
    iget-object v3, v3, Ljk/a;->i:Ljk/u;

    .line 13
    .line 14
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iput-object v3, v1, Ljk/A$a;->a:Ljk/u;

    .line 18
    .line 19
    const-string v3, "CONNECT"

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    invoke-virtual {v1, v3, v4}, Ljk/A$a;->f(Ljava/lang/String;Ljk/C;)V

    .line 23
    .line 24
    .line 25
    iget-object v2, v2, Ljk/G;->a:Ljk/a;

    .line 26
    .line 27
    iget-object v3, v2, Ljk/a;->i:Ljk/u;

    .line 28
    .line 29
    const/4 v5, 0x1

    .line 30
    invoke-static {v3, v5}, Lkk/b;->w(Ljk/u;Z)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const-string v6, "Host"

    .line 35
    .line 36
    invoke-virtual {v1, v6, v3}, Ljk/A$a;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string v3, "Proxy-Connection"

    .line 40
    .line 41
    const-string v6, "Keep-Alive"

    .line 42
    .line 43
    invoke-virtual {v1, v3, v6}, Ljk/A$a;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string v3, "User-Agent"

    .line 47
    .line 48
    const-string v6, "okhttp/4.12.0"

    .line 49
    .line 50
    invoke-virtual {v1, v3, v6}, Ljk/A$a;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1}, Ljk/A$a;->b()Ljk/A;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    new-instance v3, Ljk/D$a;

    .line 58
    .line 59
    invoke-direct {v3}, Ljk/D$a;-><init>()V

    .line 60
    .line 61
    .line 62
    iput-object v1, v3, Ljk/D$a;->a:Ljk/A;

    .line 63
    .line 64
    sget-object v6, Ljk/z;->HTTP_1_1:Ljk/z;

    .line 65
    .line 66
    const-string v7, "protocol"

    .line 67
    .line 68
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    iput-object v6, v3, Ljk/D$a;->b:Ljk/z;

    .line 72
    .line 73
    const/16 v6, 0x197

    .line 74
    .line 75
    iput v6, v3, Ljk/D$a;->c:I

    .line 76
    .line 77
    const-string v7, "Preemptive Authenticate"

    .line 78
    .line 79
    iput-object v7, v3, Ljk/D$a;->d:Ljava/lang/String;

    .line 80
    .line 81
    sget-object v7, Lkk/b;->c:Ljk/E;

    .line 82
    .line 83
    iput-object v7, v3, Ljk/D$a;->g:Ljk/F;

    .line 84
    .line 85
    const-wide/16 v7, -0x1

    .line 86
    .line 87
    iput-wide v7, v3, Ljk/D$a;->k:J

    .line 88
    .line 89
    iput-wide v7, v3, Ljk/D$a;->l:J

    .line 90
    .line 91
    iget-object v9, v3, Ljk/D$a;->f:Ljk/t$a;

    .line 92
    .line 93
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    .line 95
    .line 96
    const-string v10, "Proxy-Authenticate"

    .line 97
    .line 98
    invoke-static {v10}, Ljk/t$b;->a(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    const-string v11, "OkHttp-Preemptive"

    .line 102
    .line 103
    invoke-static {v11, v10}, Ljk/t$b;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v9, v10}, Ljk/t$a;->g(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v9, v10, v11}, Ljk/t$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v3}, Ljk/D$a;->a()Ljk/D;

    .line 113
    .line 114
    .line 115
    iget-object v3, v2, Ljk/a;->f:Ljk/b;

    .line 116
    .line 117
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    .line 119
    .line 120
    move-object/from16 v3, p4

    .line 121
    .line 122
    move-object/from16 v9, p5

    .line 123
    .line 124
    invoke-virtual {p0, p1, p2, v3, v9}, Lnk/g;->e(IILjk/e;Ljk/p;)V

    .line 125
    .line 126
    .line 127
    new-instance p1, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    const-string v3, "CONNECT "

    .line 130
    .line 131
    invoke-direct {p1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    iget-object v3, v1, Ljk/A;->a:Ljk/u;

    .line 135
    .line 136
    invoke-static {v3, v5}, Lkk/b;->w(Ljk/u;Z)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-string v3, " HTTP/1.1"

    .line 144
    .line 145
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    iget-object v3, p0, Lnk/g;->h:Lwk/C;

    .line 153
    .line 154
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    iget-object v5, p0, Lnk/g;->i:Lwk/B;

    .line 158
    .line 159
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    new-instance v9, Lpk/b;

    .line 163
    .line 164
    invoke-direct {v9, v4, p0, v3, v5}, Lpk/b;-><init>(Ljk/y;Lnk/g;Lwk/C;Lwk/B;)V

    .line 165
    .line 166
    .line 167
    iget-object p0, v3, Lwk/C;->a:Lwk/I;

    .line 168
    .line 169
    invoke-interface {p0}, Lwk/I;->q()Lwk/J;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    int-to-long v10, p2

    .line 174
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 175
    .line 176
    invoke-virtual {p0, v10, v11}, Lwk/J;->g(J)Lwk/J;

    .line 177
    .line 178
    .line 179
    iget-object p0, v5, Lwk/B;->a:Lwk/G;

    .line 180
    .line 181
    invoke-interface {p0}, Lwk/G;->q()Lwk/J;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    int-to-long v10, p3

    .line 186
    invoke-virtual {p0, v10, v11}, Lwk/J;->g(J)Lwk/J;

    .line 187
    .line 188
    .line 189
    iget-object p0, v1, Ljk/A;->c:Ljk/t;

    .line 190
    .line 191
    invoke-virtual {v9, p0, p1}, Lpk/b;->k(Ljk/t;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v9}, Lpk/b;->a()V

    .line 195
    .line 196
    .line 197
    const/4 p0, 0x0

    .line 198
    invoke-virtual {v9, p0}, Lpk/b;->f(Z)Ljk/D$a;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    iput-object v1, p0, Ljk/D$a;->a:Ljk/A;

    .line 206
    .line 207
    invoke-virtual {p0}, Ljk/D$a;->a()Ljk/D;

    .line 208
    .line 209
    .line 210
    move-result-object p0

    .line 211
    invoke-static {p0}, Lkk/b;->k(Ljk/D;)J

    .line 212
    .line 213
    .line 214
    move-result-wide v0

    .line 215
    cmp-long p1, v0, v7

    .line 216
    .line 217
    if-nez p1, :cond_0

    .line 218
    .line 219
    goto :goto_0

    .line 220
    :cond_0
    invoke-virtual {v9, v0, v1}, Lpk/b;->j(J)Lpk/b$d;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    const v0, 0x7fffffff

    .line 225
    .line 226
    .line 227
    invoke-static {p1, v0}, Lkk/b;->u(Lwk/I;I)Z

    .line 228
    .line 229
    .line 230
    invoke-virtual {p1}, Lpk/b$d;->close()V

    .line 231
    .line 232
    .line 233
    :goto_0
    const/16 p1, 0xc8

    .line 234
    .line 235
    iget p0, p0, Ljk/D;->d:I

    .line 236
    .line 237
    if-eq p0, p1, :cond_2

    .line 238
    .line 239
    if-ne p0, v6, :cond_1

    .line 240
    .line 241
    iget-object p0, v2, Ljk/a;->f:Ljk/b;

    .line 242
    .line 243
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 244
    .line 245
    .line 246
    new-instance p0, Ljava/io/IOException;

    .line 247
    .line 248
    const-string p1, "Failed to authenticate with proxy"

    .line 249
    .line 250
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    throw p0

    .line 254
    :cond_1
    new-instance p1, Ljava/io/IOException;

    .line 255
    .line 256
    const-string v0, "Unexpected response code for CONNECT: "

    .line 257
    .line 258
    invoke-static {p0, v0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object p0

    .line 262
    invoke-direct {p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    throw p1

    .line 266
    :cond_2
    iget-object p0, v3, Lwk/C;->b:Lwk/f;

    .line 267
    .line 268
    invoke-virtual {p0}, Lwk/f;->h()Z

    .line 269
    .line 270
    .line 271
    move-result p0

    .line 272
    if-eqz p0, :cond_3

    .line 273
    .line 274
    iget-object p0, v5, Lwk/B;->b:Lwk/f;

    .line 275
    .line 276
    invoke-virtual {p0}, Lwk/f;->h()Z

    .line 277
    .line 278
    .line 279
    move-result p0

    .line 280
    if-eqz p0, :cond_3

    .line 281
    .line 282
    return-void

    .line 283
    :cond_3
    new-instance p0, Ljava/io/IOException;

    .line 284
    .line 285
    const-string p1, "TLS tunnel buffered too many bytes!"

    .line 286
    .line 287
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    throw p0
.end method

.method public final g(Lnk/b;Ljk/e;Ljk/p;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lnk/g;->b:Ljk/G;

    .line 2
    .line 3
    iget-object v0, v0, Ljk/G;->a:Ljk/a;

    .line 4
    .line 5
    iget-object v1, v0, Ljk/a;->c:Ljavax/net/ssl/SSLSocketFactory;

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    iget-object p1, v0, Ljk/a;->j:Ljava/util/List;

    .line 10
    .line 11
    sget-object p2, Ljk/z;->H2_PRIOR_KNOWLEDGE:Ljk/z;

    .line 12
    .line 13
    invoke-interface {p1, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, Lnk/g;->c:Ljava/net/Socket;

    .line 20
    .line 21
    iput-object p1, p0, Lnk/g;->d:Ljava/net/Socket;

    .line 22
    .line 23
    iput-object p2, p0, Lnk/g;->f:Ljk/z;

    .line 24
    .line 25
    invoke-virtual {p0}, Lnk/g;->l()V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    iget-object p1, p0, Lnk/g;->c:Ljava/net/Socket;

    .line 30
    .line 31
    iput-object p1, p0, Lnk/g;->d:Ljava/net/Socket;

    .line 32
    .line 33
    sget-object p1, Ljk/z;->HTTP_1_1:Ljk/z;

    .line 34
    .line 35
    iput-object p1, p0, Lnk/g;->f:Ljk/z;

    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    invoke-virtual {p3, p2}, Ljk/p;->secureConnectStart(Ljk/e;)V

    .line 39
    .line 40
    .line 41
    const-string v0, "Hostname "

    .line 42
    .line 43
    const-string v1, "\n              |Hostname "

    .line 44
    .line 45
    iget-object v2, p0, Lnk/g;->b:Ljk/G;

    .line 46
    .line 47
    iget-object v2, v2, Ljk/G;->a:Ljk/a;

    .line 48
    .line 49
    iget-object v3, v2, Ljk/a;->c:Ljavax/net/ssl/SSLSocketFactory;

    .line 50
    .line 51
    const/4 v4, 0x0

    .line 52
    :try_start_0
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object v5, p0, Lnk/g;->c:Ljava/net/Socket;

    .line 56
    .line 57
    iget-object v6, v2, Ljk/a;->i:Ljk/u;

    .line 58
    .line 59
    iget-object v7, v6, Ljk/u;->d:Ljava/lang/String;

    .line 60
    .line 61
    iget v6, v6, Ljk/u;->e:I

    .line 62
    .line 63
    const/4 v8, 0x1

    .line 64
    invoke-virtual {v3, v5, v7, v6, v8}, Ljavax/net/ssl/SSLSocketFactory;->createSocket(Ljava/net/Socket;Ljava/lang/String;IZ)Ljava/net/Socket;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    const-string v5, "null cannot be cast to non-null type javax.net.ssl.SSLSocket"

    .line 69
    .line 70
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    check-cast v3, Ljavax/net/ssl/SSLSocket;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 74
    .line 75
    :try_start_1
    invoke-virtual {p1, v3}, Lnk/b;->a(Ljavax/net/ssl/SSLSocket;)Ljk/k;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    iget-boolean v5, p1, Ljk/k;->b:Z

    .line 80
    .line 81
    if-eqz v5, :cond_2

    .line 82
    .line 83
    sget-object v5, Lsk/h;->a:Lsk/h;

    .line 84
    .line 85
    sget-object v5, Lsk/h;->a:Lsk/h;

    .line 86
    .line 87
    iget-object v6, v2, Ljk/a;->i:Ljk/u;

    .line 88
    .line 89
    iget-object v6, v6, Ljk/u;->d:Ljava/lang/String;

    .line 90
    .line 91
    iget-object v7, v2, Ljk/a;->j:Ljava/util/List;

    .line 92
    .line 93
    invoke-virtual {v5, v3, v6, v7}, Lsk/h;->d(Ljavax/net/ssl/SSLSocket;Ljava/lang/String;Ljava/util/List;)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :catchall_0
    move-exception p0

    .line 98
    move-object v4, v3

    .line 99
    goto/16 :goto_2

    .line 100
    .line 101
    :cond_2
    :goto_0
    invoke-virtual {v3}, Ljavax/net/ssl/SSLSocket;->startHandshake()V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v3}, Ljavax/net/ssl/SSLSocket;->getSession()Ljavax/net/ssl/SSLSession;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    const-string v6, "sslSocketSession"

    .line 109
    .line 110
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-static {v5}, Ljk/s$a;->a(Ljavax/net/ssl/SSLSession;)Ljk/s;

    .line 114
    .line 115
    .line 116
    move-result-object v6

    .line 117
    iget-object v7, v2, Ljk/a;->d:Ljavax/net/ssl/HostnameVerifier;

    .line 118
    .line 119
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    iget-object v8, v2, Ljk/a;->i:Ljk/u;

    .line 123
    .line 124
    iget-object v8, v8, Ljk/u;->d:Ljava/lang/String;

    .line 125
    .line 126
    invoke-interface {v7, v8, v5}, Ljavax/net/ssl/HostnameVerifier;->verify(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z

    .line 127
    .line 128
    .line 129
    move-result v5

    .line 130
    if-nez v5, :cond_4

    .line 131
    .line 132
    invoke-virtual {v6}, Ljk/s;->a()Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    move-object p1, p0

    .line 137
    check-cast p1, Ljava/util/Collection;

    .line 138
    .line 139
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    if-nez p1, :cond_3

    .line 144
    .line 145
    const/4 p1, 0x0

    .line 146
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    const-string p1, "null cannot be cast to non-null type java.security.cert.X509Certificate"

    .line 151
    .line 152
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    check-cast p0, Ljava/security/cert/X509Certificate;

    .line 156
    .line 157
    new-instance p1, Ljavax/net/ssl/SSLPeerUnverifiedException;

    .line 158
    .line 159
    new-instance p2, Ljava/lang/StringBuilder;

    .line 160
    .line 161
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    iget-object p3, v2, Ljk/a;->i:Ljk/u;

    .line 165
    .line 166
    iget-object p3, p3, Ljk/u;->d:Ljava/lang/String;

    .line 167
    .line 168
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    const-string p3, " not verified:\n              |    certificate: "

    .line 172
    .line 173
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    sget-object p3, Ljk/g;->c:Ljk/g;

    .line 177
    .line 178
    new-instance p3, Ljava/lang/StringBuilder;

    .line 179
    .line 180
    const-string v0, "sha256/"

    .line 181
    .line 182
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    sget-object v0, Lwk/i;->d:Lwk/i;

    .line 186
    .line 187
    invoke-virtual {p0}, Ljava/security/cert/Certificate;->getPublicKey()Ljava/security/PublicKey;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    invoke-interface {v0}, Ljava/security/Key;->getEncoded()[B

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    const-string v1, "publicKey.encoded"

    .line 196
    .line 197
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    invoke-static {v0}, Lwk/i$a;->d([B)Lwk/i;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    const-string v1, "SHA-256"

    .line 205
    .line 206
    invoke-virtual {v0, v1}, Lwk/i;->g(Ljava/lang/String;)Lwk/i;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    invoke-virtual {v0}, Lwk/i;->a()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object p3

    .line 221
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    const-string p3, "\n              |    DN: "

    .line 225
    .line 226
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    invoke-virtual {p0}, Ljava/security/cert/X509Certificate;->getSubjectDN()Ljava/security/Principal;

    .line 230
    .line 231
    .line 232
    move-result-object p3

    .line 233
    invoke-interface {p3}, Ljava/security/Principal;->getName()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object p3

    .line 237
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    const-string p3, "\n              |    subjectAltNames: "

    .line 241
    .line 242
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    const/4 p3, 0x7

    .line 246
    invoke-static {p0, p3}, Lvk/d;->a(Ljava/security/cert/X509Certificate;I)Ljava/util/List;

    .line 247
    .line 248
    .line 249
    move-result-object p3

    .line 250
    const/4 v0, 0x2

    .line 251
    invoke-static {p0, v0}, Lvk/d;->a(Ljava/security/cert/X509Certificate;I)Ljava/util/List;

    .line 252
    .line 253
    .line 254
    move-result-object p0

    .line 255
    check-cast p3, Ljava/util/Collection;

    .line 256
    .line 257
    check-cast p0, Ljava/lang/Iterable;

    .line 258
    .line 259
    invoke-static {p0, p3}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 260
    .line 261
    .line 262
    move-result-object p0

    .line 263
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    const-string p0, "\n              "

    .line 267
    .line 268
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object p0

    .line 275
    invoke-static {p0}, LGj/s;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object p0

    .line 279
    invoke-direct {p1, p0}, Ljavax/net/ssl/SSLPeerUnverifiedException;-><init>(Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    throw p1

    .line 283
    :cond_3
    new-instance p0, Ljavax/net/ssl/SSLPeerUnverifiedException;

    .line 284
    .line 285
    new-instance p1, Ljava/lang/StringBuilder;

    .line 286
    .line 287
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    iget-object p2, v2, Ljk/a;->i:Ljk/u;

    .line 291
    .line 292
    iget-object p2, p2, Ljk/u;->d:Ljava/lang/String;

    .line 293
    .line 294
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    const-string p2, " not verified (no certificates)"

    .line 298
    .line 299
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object p1

    .line 306
    invoke-direct {p0, p1}, Ljavax/net/ssl/SSLPeerUnverifiedException;-><init>(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    throw p0

    .line 310
    :cond_4
    iget-object v0, v2, Ljk/a;->e:Ljk/g;

    .line 311
    .line 312
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 313
    .line 314
    .line 315
    new-instance v1, Ljk/s;

    .line 316
    .line 317
    iget-object v5, v6, Ljk/s;->a:Ljk/H;

    .line 318
    .line 319
    iget-object v7, v6, Ljk/s;->b:Ljk/i;

    .line 320
    .line 321
    iget-object v8, v6, Ljk/s;->c:Ljava/util/List;

    .line 322
    .line 323
    new-instance v9, Lnk/h;

    .line 324
    .line 325
    invoke-direct {v9, v0, v6, v2}, Lnk/h;-><init>(Ljk/g;Ljk/s;Ljk/a;)V

    .line 326
    .line 327
    .line 328
    invoke-direct {v1, v5, v7, v8, v9}, Ljk/s;-><init>(Ljk/H;Ljk/i;Ljava/util/List;Loi/a;)V

    .line 329
    .line 330
    .line 331
    iput-object v1, p0, Lnk/g;->e:Ljk/s;

    .line 332
    .line 333
    iget-object v1, v2, Ljk/a;->i:Ljk/u;

    .line 334
    .line 335
    iget-object v1, v1, Ljk/u;->d:Ljava/lang/String;

    .line 336
    .line 337
    new-instance v2, Lnk/i;

    .line 338
    .line 339
    invoke-direct {v2, p0}, Lnk/i;-><init>(Lnk/g;)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v0, v1, v2}, Ljk/g;->a(Ljava/lang/String;Loi/a;)V

    .line 343
    .line 344
    .line 345
    iget-boolean p1, p1, Ljk/k;->b:Z

    .line 346
    .line 347
    if-eqz p1, :cond_5

    .line 348
    .line 349
    sget-object p1, Lsk/h;->a:Lsk/h;

    .line 350
    .line 351
    sget-object p1, Lsk/h;->a:Lsk/h;

    .line 352
    .line 353
    invoke-virtual {p1, v3}, Lsk/h;->e(Ljavax/net/ssl/SSLSocket;)Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v4

    .line 357
    :cond_5
    iput-object v3, p0, Lnk/g;->d:Ljava/net/Socket;

    .line 358
    .line 359
    invoke-static {v3}, Lwk/v;->e(Ljava/net/Socket;)Lwk/d;

    .line 360
    .line 361
    .line 362
    move-result-object p1

    .line 363
    invoke-static {p1}, Lwk/v;->b(Lwk/I;)Lwk/C;

    .line 364
    .line 365
    .line 366
    move-result-object p1

    .line 367
    iput-object p1, p0, Lnk/g;->h:Lwk/C;

    .line 368
    .line 369
    invoke-static {v3}, Lwk/v;->d(Ljava/net/Socket;)Lwk/c;

    .line 370
    .line 371
    .line 372
    move-result-object p1

    .line 373
    invoke-static {p1}, Lwk/v;->a(Lwk/G;)Lwk/B;

    .line 374
    .line 375
    .line 376
    move-result-object p1

    .line 377
    iput-object p1, p0, Lnk/g;->i:Lwk/B;

    .line 378
    .line 379
    if-eqz v4, :cond_6

    .line 380
    .line 381
    sget-object p1, Ljk/z;->Companion:Ljk/z$a;

    .line 382
    .line 383
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 384
    .line 385
    .line 386
    invoke-static {v4}, Ljk/z$a;->a(Ljava/lang/String;)Ljk/z;

    .line 387
    .line 388
    .line 389
    move-result-object p1

    .line 390
    goto :goto_1

    .line 391
    :cond_6
    sget-object p1, Ljk/z;->HTTP_1_1:Ljk/z;

    .line 392
    .line 393
    :goto_1
    iput-object p1, p0, Lnk/g;->f:Ljk/z;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 394
    .line 395
    sget-object p1, Lsk/h;->a:Lsk/h;

    .line 396
    .line 397
    sget-object p1, Lsk/h;->a:Lsk/h;

    .line 398
    .line 399
    invoke-virtual {p1, v3}, Lsk/h;->a(Ljavax/net/ssl/SSLSocket;)V

    .line 400
    .line 401
    .line 402
    iget-object p1, p0, Lnk/g;->e:Ljk/s;

    .line 403
    .line 404
    invoke-virtual {p3, p2, p1}, Ljk/p;->secureConnectEnd(Ljk/e;Ljk/s;)V

    .line 405
    .line 406
    .line 407
    iget-object p1, p0, Lnk/g;->f:Ljk/z;

    .line 408
    .line 409
    sget-object p2, Ljk/z;->HTTP_2:Ljk/z;

    .line 410
    .line 411
    if-ne p1, p2, :cond_7

    .line 412
    .line 413
    invoke-virtual {p0}, Lnk/g;->l()V

    .line 414
    .line 415
    .line 416
    :cond_7
    return-void

    .line 417
    :catchall_1
    move-exception p0

    .line 418
    :goto_2
    if-eqz v4, :cond_8

    .line 419
    .line 420
    sget-object p1, Lsk/h;->a:Lsk/h;

    .line 421
    .line 422
    sget-object p1, Lsk/h;->a:Lsk/h;

    .line 423
    .line 424
    invoke-virtual {p1, v4}, Lsk/h;->a(Ljavax/net/ssl/SSLSocket;)V

    .line 425
    .line 426
    .line 427
    :cond_8
    if-eqz v4, :cond_9

    .line 428
    .line 429
    invoke-static {v4}, Lkk/b;->e(Ljava/net/Socket;)V

    .line 430
    .line 431
    .line 432
    :cond_9
    throw p0
.end method

.method public final h(Ljk/a;Ljava/util/ArrayList;)Z
    .locals 8

    .line 1
    sget-object v0, Lkk/b;->a:[B

    .line 2
    .line 3
    iget-object v0, p0, Lnk/g;->p:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget v1, p0, Lnk/g;->o:I

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-ge v0, v1, :cond_9

    .line 13
    .line 14
    iget-boolean v0, p0, Lnk/g;->j:Z

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto/16 :goto_1

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lnk/g;->b:Ljk/G;

    .line 21
    .line 22
    iget-object v1, v0, Ljk/G;->a:Ljk/a;

    .line 23
    .line 24
    invoke-virtual {v1, p1}, Ljk/a;->a(Ljk/a;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_1

    .line 29
    .line 30
    goto/16 :goto_1

    .line 31
    .line 32
    :cond_1
    iget-object v1, p1, Ljk/a;->i:Ljk/u;

    .line 33
    .line 34
    iget-object v3, v1, Ljk/u;->d:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v4, v0, Ljk/G;->a:Ljk/a;

    .line 37
    .line 38
    iget-object v5, v4, Ljk/a;->i:Ljk/u;

    .line 39
    .line 40
    iget-object v5, v5, Ljk/u;->d:Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    const/4 v5, 0x1

    .line 47
    if-eqz v3, :cond_2

    .line 48
    .line 49
    return v5

    .line 50
    :cond_2
    iget-object v3, p0, Lnk/g;->g:Lqk/f;

    .line 51
    .line 52
    if-nez v3, :cond_3

    .line 53
    .line 54
    goto/16 :goto_1

    .line 55
    .line 56
    :cond_3
    if-eqz p2, :cond_9

    .line 57
    .line 58
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-eqz v3, :cond_4

    .line 63
    .line 64
    goto/16 :goto_1

    .line 65
    .line 66
    :cond_4
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    :cond_5
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    if-eqz v3, :cond_9

    .line 75
    .line 76
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    check-cast v3, Ljk/G;

    .line 81
    .line 82
    iget-object v6, v3, Ljk/G;->b:Ljava/net/Proxy;

    .line 83
    .line 84
    invoke-virtual {v6}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    sget-object v7, Ljava/net/Proxy$Type;->DIRECT:Ljava/net/Proxy$Type;

    .line 89
    .line 90
    if-ne v6, v7, :cond_5

    .line 91
    .line 92
    iget-object v6, v0, Ljk/G;->b:Ljava/net/Proxy;

    .line 93
    .line 94
    invoke-virtual {v6}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    if-ne v6, v7, :cond_5

    .line 99
    .line 100
    iget-object v3, v3, Ljk/G;->c:Ljava/net/InetSocketAddress;

    .line 101
    .line 102
    iget-object v6, v0, Ljk/G;->c:Ljava/net/InetSocketAddress;

    .line 103
    .line 104
    invoke-static {v6, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    if-eqz v3, :cond_5

    .line 109
    .line 110
    sget-object p2, Lvk/d;->a:Lvk/d;

    .line 111
    .line 112
    iget-object v0, p1, Ljk/a;->d:Ljavax/net/ssl/HostnameVerifier;

    .line 113
    .line 114
    if-eq v0, p2, :cond_6

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_6
    sget-object p2, Lkk/b;->a:[B

    .line 118
    .line 119
    iget-object p2, v4, Ljk/a;->i:Ljk/u;

    .line 120
    .line 121
    iget v0, p2, Ljk/u;->e:I

    .line 122
    .line 123
    iget v3, v1, Ljk/u;->e:I

    .line 124
    .line 125
    if-eq v3, v0, :cond_7

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_7
    iget-object p2, p2, Ljk/u;->d:Ljava/lang/String;

    .line 129
    .line 130
    iget-object v0, v1, Ljk/u;->d:Ljava/lang/String;

    .line 131
    .line 132
    invoke-static {v0, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result p2

    .line 136
    if-eqz p2, :cond_8

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_8
    iget-boolean p2, p0, Lnk/g;->k:Z

    .line 140
    .line 141
    if-nez p2, :cond_9

    .line 142
    .line 143
    iget-object p2, p0, Lnk/g;->e:Ljk/s;

    .line 144
    .line 145
    if-eqz p2, :cond_9

    .line 146
    .line 147
    invoke-virtual {p2}, Ljk/s;->a()Ljava/util/List;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    move-object v1, p2

    .line 152
    check-cast v1, Ljava/util/Collection;

    .line 153
    .line 154
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    if-nez v1, :cond_9

    .line 159
    .line 160
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    const-string v1, "null cannot be cast to non-null type java.security.cert.X509Certificate"

    .line 165
    .line 166
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    check-cast p2, Ljava/security/cert/X509Certificate;

    .line 170
    .line 171
    invoke-static {v0, p2}, Lvk/d;->c(Ljava/lang/String;Ljava/security/cert/X509Certificate;)Z

    .line 172
    .line 173
    .line 174
    move-result p2

    .line 175
    if-eqz p2, :cond_9

    .line 176
    .line 177
    :goto_0
    :try_start_0
    iget-object p1, p1, Ljk/a;->e:Ljk/g;

    .line 178
    .line 179
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    iget-object p0, p0, Lnk/g;->e:Ljk/s;

    .line 183
    .line 184
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p0}, Ljk/s;->a()Ljava/util/List;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    const-string p2, "hostname"

    .line 192
    .line 193
    invoke-static {v0, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    const-string p2, "peerCertificates"

    .line 197
    .line 198
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    new-instance p2, Ljk/h;

    .line 202
    .line 203
    invoke-direct {p2, p1, p0, v0}, Ljk/h;-><init>(Ljk/g;Ljava/util/List;Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p1, v0, p2}, Ljk/g;->a(Ljava/lang/String;Loi/a;)V
    :try_end_0
    .catch Ljavax/net/ssl/SSLPeerUnverifiedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 207
    .line 208
    .line 209
    return v5

    .line 210
    :catch_0
    :cond_9
    :goto_1
    return v2
.end method

.method public final i(Z)Z
    .locals 9

    .line 1
    sget-object v0, Lkk/b;->a:[B

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-object v2, p0, Lnk/g;->c:Ljava/net/Socket;

    .line 8
    .line 9
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object v3, p0, Lnk/g;->d:Ljava/net/Socket;

    .line 13
    .line 14
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v4, p0, Lnk/g;->h:Lwk/C;

    .line 18
    .line 19
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/net/Socket;->isClosed()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/4 v5, 0x0

    .line 27
    if-nez v2, :cond_5

    .line 28
    .line 29
    invoke-virtual {v3}, Ljava/net/Socket;->isClosed()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_5

    .line 34
    .line 35
    invoke-virtual {v3}, Ljava/net/Socket;->isInputShutdown()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_5

    .line 40
    .line 41
    invoke-virtual {v3}, Ljava/net/Socket;->isOutputShutdown()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_0

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_0
    iget-object v2, p0, Lnk/g;->g:Lqk/f;

    .line 49
    .line 50
    const/4 v6, 0x1

    .line 51
    if-eqz v2, :cond_3

    .line 52
    .line 53
    monitor-enter v2

    .line 54
    :try_start_0
    iget-boolean p0, v2, Lqk/f;->f:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    .line 56
    if-eqz p0, :cond_1

    .line 57
    .line 58
    monitor-exit v2

    .line 59
    return v5

    .line 60
    :cond_1
    :try_start_1
    iget-wide p0, v2, Lqk/f;->H:J

    .line 61
    .line 62
    iget-wide v3, v2, Lqk/f;->y:J

    .line 63
    .line 64
    cmp-long p0, p0, v3

    .line 65
    .line 66
    if-gez p0, :cond_2

    .line 67
    .line 68
    iget-wide p0, v2, Lqk/f;->L:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 69
    .line 70
    cmp-long p0, v0, p0

    .line 71
    .line 72
    if-ltz p0, :cond_2

    .line 73
    .line 74
    monitor-exit v2

    .line 75
    return v5

    .line 76
    :catchall_0
    move-exception p0

    .line 77
    goto :goto_0

    .line 78
    :cond_2
    monitor-exit v2

    .line 79
    return v6

    .line 80
    :goto_0
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 81
    throw p0

    .line 82
    :cond_3
    monitor-enter p0

    .line 83
    :try_start_3
    iget-wide v7, p0, Lnk/g;->q:J
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 84
    .line 85
    sub-long/2addr v0, v7

    .line 86
    monitor-exit p0

    .line 87
    const-wide v7, 0x2540be400L

    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    cmp-long p0, v0, v7

    .line 93
    .line 94
    if-ltz p0, :cond_4

    .line 95
    .line 96
    if-eqz p1, :cond_4

    .line 97
    .line 98
    :try_start_4
    invoke-virtual {v3}, Ljava/net/Socket;->getSoTimeout()I

    .line 99
    .line 100
    .line 101
    move-result p0
    :try_end_4
    .catch Ljava/net/SocketTimeoutException; {:try_start_4 .. :try_end_4} :catch_0
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1

    .line 102
    :try_start_5
    invoke-virtual {v3, v6}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v4}, Lwk/C;->a()Z

    .line 106
    .line 107
    .line 108
    move-result p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 109
    xor-int/2addr p1, v6

    .line 110
    :try_start_6
    invoke-virtual {v3, p0}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 111
    .line 112
    .line 113
    return p1

    .line 114
    :catchall_1
    move-exception p1

    .line 115
    invoke-virtual {v3, p0}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 116
    .line 117
    .line 118
    throw p1
    :try_end_6
    .catch Ljava/net/SocketTimeoutException; {:try_start_6 .. :try_end_6} :catch_0
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_1

    .line 119
    :catch_0
    move v5, v6

    .line 120
    :catch_1
    return v5

    .line 121
    :cond_4
    return v6

    .line 122
    :catchall_2
    move-exception p1

    .line 123
    monitor-exit p0

    .line 124
    throw p1

    .line 125
    :cond_5
    :goto_1
    return v5
.end method

.method public final j(Ljk/y;Lok/f;)Lok/d;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/SocketException;
        }
    .end annotation

    .line 1
    const-string v0, "client"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lnk/g;->d:Ljava/net/Socket;

    .line 7
    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lnk/g;->h:Lwk/C;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object v2, p0, Lnk/g;->i:Lwk/B;

    .line 17
    .line 18
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object v3, p0, Lnk/g;->g:Lqk/f;

    .line 22
    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    new-instance v0, Lqk/p;

    .line 26
    .line 27
    invoke-direct {v0, p1, p0, p2, v3}, Lqk/p;-><init>(Ljk/y;Lnk/g;Lok/f;Lqk/f;)V

    .line 28
    .line 29
    .line 30
    return-object v0

    .line 31
    :cond_0
    iget v3, p2, Lok/f;->g:I

    .line 32
    .line 33
    invoke-virtual {v0, v3}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 34
    .line 35
    .line 36
    iget-object v0, v1, Lwk/C;->a:Lwk/I;

    .line 37
    .line 38
    invoke-interface {v0}, Lwk/I;->q()Lwk/J;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    int-to-long v3, v3

    .line 43
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 44
    .line 45
    invoke-virtual {v0, v3, v4}, Lwk/J;->g(J)Lwk/J;

    .line 46
    .line 47
    .line 48
    iget-object v0, v2, Lwk/B;->a:Lwk/G;

    .line 49
    .line 50
    invoke-interface {v0}, Lwk/G;->q()Lwk/J;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iget p2, p2, Lok/f;->h:I

    .line 55
    .line 56
    int-to-long v3, p2

    .line 57
    invoke-virtual {v0, v3, v4}, Lwk/J;->g(J)Lwk/J;

    .line 58
    .line 59
    .line 60
    new-instance p2, Lpk/b;

    .line 61
    .line 62
    invoke-direct {p2, p1, p0, v1, v2}, Lpk/b;-><init>(Ljk/y;Lnk/g;Lwk/C;Lwk/B;)V

    .line 63
    .line 64
    .line 65
    return-object p2
.end method

.method public final declared-synchronized k()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    iput-boolean v0, p0, Lnk/g;->j:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    monitor-exit p0

    .line 6
    return-void

    .line 7
    :catchall_0
    move-exception v0

    .line 8
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 9
    throw v0
.end method

.method public final l()V
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lnk/g;->d:Ljava/net/Socket;

    .line 2
    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lnk/g;->h:Lwk/C;

    .line 7
    .line 8
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Lnk/g;->i:Lwk/B;

    .line 12
    .line 13
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-virtual {v0, v3}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 18
    .line 19
    .line 20
    new-instance v4, Lqk/f$a;

    .line 21
    .line 22
    sget-object v5, Lmk/d;->h:Lmk/d;

    .line 23
    .line 24
    invoke-direct {v4, v5}, Lqk/f$a;-><init>(Lmk/d;)V

    .line 25
    .line 26
    .line 27
    iget-object v6, p0, Lnk/g;->b:Ljk/G;

    .line 28
    .line 29
    iget-object v6, v6, Ljk/G;->a:Ljk/a;

    .line 30
    .line 31
    iget-object v6, v6, Ljk/a;->i:Ljk/u;

    .line 32
    .line 33
    iget-object v6, v6, Ljk/u;->d:Ljava/lang/String;

    .line 34
    .line 35
    const-string v7, "peerName"

    .line 36
    .line 37
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iput-object v0, v4, Lqk/f$a;->b:Ljava/net/Socket;

    .line 41
    .line 42
    new-instance v0, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    sget-object v7, Lkk/b;->g:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const/16 v7, 0x20

    .line 53
    .line 54
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const-string v6, "<set-?>"

    .line 65
    .line 66
    invoke-static {v0, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    iput-object v0, v4, Lqk/f$a;->c:Ljava/lang/String;

    .line 70
    .line 71
    iput-object v1, v4, Lqk/f$a;->d:Lwk/C;

    .line 72
    .line 73
    iput-object v2, v4, Lqk/f$a;->e:Lwk/B;

    .line 74
    .line 75
    iput-object p0, v4, Lqk/f$a;->f:Lqk/f$b;

    .line 76
    .line 77
    new-instance v0, Lqk/f;

    .line 78
    .line 79
    invoke-direct {v0, v4}, Lqk/f;-><init>(Lqk/f$a;)V

    .line 80
    .line 81
    .line 82
    iput-object v0, p0, Lnk/g;->g:Lqk/f;

    .line 83
    .line 84
    sget-object v1, Lqk/f;->b0:Lqk/v;

    .line 85
    .line 86
    iget v2, v1, Lqk/v;->a:I

    .line 87
    .line 88
    and-int/lit8 v2, v2, 0x10

    .line 89
    .line 90
    const/4 v4, 0x4

    .line 91
    if-eqz v2, :cond_0

    .line 92
    .line 93
    iget-object v1, v1, Lqk/v;->b:[I

    .line 94
    .line 95
    aget v1, v1, v4

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_0
    const v1, 0x7fffffff

    .line 99
    .line 100
    .line 101
    :goto_0
    iput v1, p0, Lnk/g;->o:I

    .line 102
    .line 103
    iget-object p0, v0, Lqk/f;->Y:Lqk/s;

    .line 104
    .line 105
    const-string v1, ">> CONNECTION "

    .line 106
    .line 107
    monitor-enter p0

    .line 108
    :try_start_0
    iget-boolean v2, p0, Lqk/s;->d:Z

    .line 109
    .line 110
    if-nez v2, :cond_a

    .line 111
    .line 112
    sget-object v2, Lqk/s;->f:Ljava/util/logging/Logger;

    .line 113
    .line 114
    sget-object v6, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 115
    .line 116
    invoke-virtual {v2, v6}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    .line 117
    .line 118
    .line 119
    move-result v6

    .line 120
    if-eqz v6, :cond_1

    .line 121
    .line 122
    new-instance v6, Ljava/lang/StringBuilder;

    .line 123
    .line 124
    invoke-direct {v6, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    sget-object v1, Lqk/e;->b:Lwk/i;

    .line 128
    .line 129
    invoke-virtual {v1}, Lwk/i;->o()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    new-array v6, v3, [Ljava/lang/Object;

    .line 141
    .line 142
    invoke-static {v1, v6}, Lkk/b;->i(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-virtual {v2, v1}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    goto :goto_1

    .line 150
    :catchall_0
    move-exception v0

    .line 151
    goto/16 :goto_7

    .line 152
    .line 153
    :cond_1
    :goto_1
    iget-object v1, p0, Lqk/s;->a:Lwk/B;

    .line 154
    .line 155
    sget-object v2, Lqk/e;->b:Lwk/i;

    .line 156
    .line 157
    invoke-virtual {v1, v2}, Lwk/B;->X(Lwk/i;)Lwk/g;

    .line 158
    .line 159
    .line 160
    iget-object v1, p0, Lqk/s;->a:Lwk/B;

    .line 161
    .line 162
    invoke-virtual {v1}, Lwk/B;->flush()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 163
    .line 164
    .line 165
    monitor-exit p0

    .line 166
    iget-object v1, v0, Lqk/f;->Y:Lqk/s;

    .line 167
    .line 168
    iget-object p0, v0, Lqk/f;->M:Lqk/v;

    .line 169
    .line 170
    monitor-enter v1

    .line 171
    :try_start_1
    const-string v2, "settings"

    .line 172
    .line 173
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    iget-boolean v2, v1, Lqk/s;->d:Z

    .line 177
    .line 178
    if-nez v2, :cond_9

    .line 179
    .line 180
    iget v2, p0, Lqk/v;->a:I

    .line 181
    .line 182
    invoke-static {v2}, Ljava/lang/Integer;->bitCount(I)I

    .line 183
    .line 184
    .line 185
    move-result v2

    .line 186
    mul-int/lit8 v2, v2, 0x6

    .line 187
    .line 188
    invoke-virtual {v1, v3, v2, v4, v3}, Lqk/s;->c(IIII)V

    .line 189
    .line 190
    .line 191
    move v2, v3

    .line 192
    :goto_2
    const/16 v6, 0xa

    .line 193
    .line 194
    if-ge v2, v6, :cond_7

    .line 195
    .line 196
    const/4 v6, 0x1

    .line 197
    shl-int v7, v6, v2

    .line 198
    .line 199
    iget v8, p0, Lqk/v;->a:I

    .line 200
    .line 201
    and-int/2addr v7, v8

    .line 202
    if-eqz v7, :cond_2

    .line 203
    .line 204
    goto :goto_3

    .line 205
    :cond_2
    move v6, v3

    .line 206
    :goto_3
    if-eqz v6, :cond_6

    .line 207
    .line 208
    if-eq v2, v4, :cond_4

    .line 209
    .line 210
    const/4 v6, 0x7

    .line 211
    if-eq v2, v6, :cond_3

    .line 212
    .line 213
    move v6, v2

    .line 214
    goto :goto_4

    .line 215
    :cond_3
    move v6, v4

    .line 216
    goto :goto_4

    .line 217
    :cond_4
    const/4 v6, 0x3

    .line 218
    :goto_4
    iget-object v7, v1, Lqk/s;->a:Lwk/B;

    .line 219
    .line 220
    iget-boolean v8, v7, Lwk/B;->c:Z

    .line 221
    .line 222
    if-nez v8, :cond_5

    .line 223
    .line 224
    iget-object v8, v7, Lwk/B;->b:Lwk/f;

    .line 225
    .line 226
    const/4 v9, 0x2

    .line 227
    invoke-virtual {v8, v9}, Lwk/f;->S(I)Lwk/D;

    .line 228
    .line 229
    .line 230
    move-result-object v10

    .line 231
    iget v11, v10, Lwk/D;->c:I

    .line 232
    .line 233
    add-int/lit8 v12, v11, 0x1

    .line 234
    .line 235
    ushr-int/lit8 v13, v6, 0x8

    .line 236
    .line 237
    and-int/lit16 v13, v13, 0xff

    .line 238
    .line 239
    int-to-byte v13, v13

    .line 240
    iget-object v14, v10, Lwk/D;->a:[B

    .line 241
    .line 242
    aput-byte v13, v14, v11

    .line 243
    .line 244
    add-int/2addr v11, v9

    .line 245
    and-int/lit16 v6, v6, 0xff

    .line 246
    .line 247
    int-to-byte v6, v6

    .line 248
    aput-byte v6, v14, v12

    .line 249
    .line 250
    iput v11, v10, Lwk/D;->c:I

    .line 251
    .line 252
    iget-wide v9, v8, Lwk/f;->b:J

    .line 253
    .line 254
    const-wide/16 v11, 0x2

    .line 255
    .line 256
    add-long/2addr v9, v11

    .line 257
    iput-wide v9, v8, Lwk/f;->b:J

    .line 258
    .line 259
    invoke-virtual {v7}, Lwk/B;->a()Lwk/g;

    .line 260
    .line 261
    .line 262
    iget-object v6, v1, Lqk/s;->a:Lwk/B;

    .line 263
    .line 264
    iget-object v7, p0, Lqk/v;->b:[I

    .line 265
    .line 266
    aget v7, v7, v2

    .line 267
    .line 268
    invoke-virtual {v6, v7}, Lwk/B;->b(I)Lwk/g;

    .line 269
    .line 270
    .line 271
    goto :goto_5

    .line 272
    :catchall_1
    move-exception p0

    .line 273
    goto :goto_6

    .line 274
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 275
    .line 276
    const-string v0, "closed"

    .line 277
    .line 278
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    throw p0

    .line 282
    :cond_6
    :goto_5
    add-int/lit8 v2, v2, 0x1

    .line 283
    .line 284
    goto :goto_2

    .line 285
    :cond_7
    iget-object p0, v1, Lqk/s;->a:Lwk/B;

    .line 286
    .line 287
    invoke-virtual {p0}, Lwk/B;->flush()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 288
    .line 289
    .line 290
    monitor-exit v1

    .line 291
    iget-object p0, v0, Lqk/f;->M:Lqk/v;

    .line 292
    .line 293
    invoke-virtual {p0}, Lqk/v;->a()I

    .line 294
    .line 295
    .line 296
    move-result p0

    .line 297
    const v1, 0xffff

    .line 298
    .line 299
    .line 300
    if-eq p0, v1, :cond_8

    .line 301
    .line 302
    iget-object v2, v0, Lqk/f;->Y:Lqk/s;

    .line 303
    .line 304
    sub-int/2addr p0, v1

    .line 305
    int-to-long v6, p0

    .line 306
    invoke-virtual {v2, v3, v6, v7}, Lqk/s;->l(IJ)V

    .line 307
    .line 308
    .line 309
    :cond_8
    invoke-virtual {v5}, Lmk/d;->e()Lmk/c;

    .line 310
    .line 311
    .line 312
    move-result-object p0

    .line 313
    iget-object v1, v0, Lqk/f;->c:Ljava/lang/String;

    .line 314
    .line 315
    iget-object v0, v0, Lqk/f;->Z:Lqk/f$c;

    .line 316
    .line 317
    new-instance v2, Lmk/b;

    .line 318
    .line 319
    invoke-direct {v2, v1, v0}, Lmk/b;-><init>(Ljava/lang/String;Lqk/f$c;)V

    .line 320
    .line 321
    .line 322
    const-wide/16 v0, 0x0

    .line 323
    .line 324
    invoke-virtual {p0, v2, v0, v1}, Lmk/c;->c(Lmk/a;J)V

    .line 325
    .line 326
    .line 327
    return-void

    .line 328
    :cond_9
    :try_start_2
    new-instance p0, Ljava/io/IOException;

    .line 329
    .line 330
    const-string v0, "closed"

    .line 331
    .line 332
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    throw p0

    .line 336
    :goto_6
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 337
    throw p0

    .line 338
    :cond_a
    :try_start_3
    new-instance v0, Ljava/io/IOException;

    .line 339
    .line 340
    const-string v1, "closed"

    .line 341
    .line 342
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    throw v0

    .line 346
    :goto_7
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 347
    throw v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Connection{"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lnk/g;->b:Ljk/G;

    .line 9
    .line 10
    iget-object v2, v1, Ljk/G;->a:Ljk/a;

    .line 11
    .line 12
    iget-object v2, v2, Ljk/a;->i:Ljk/u;

    .line 13
    .line 14
    iget-object v2, v2, Ljk/u;->d:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const/16 v2, 0x3a

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget-object v2, v1, Ljk/G;->a:Ljk/a;

    .line 25
    .line 26
    iget-object v2, v2, Ljk/a;->i:Ljk/u;

    .line 27
    .line 28
    iget v2, v2, Ljk/u;->e:I

    .line 29
    .line 30
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v2, ", proxy="

    .line 34
    .line 35
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v2, v1, Ljk/G;->b:Ljava/net/Proxy;

    .line 39
    .line 40
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v2, " hostAddress="

    .line 44
    .line 45
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, v1, Ljk/G;->c:Ljava/net/InetSocketAddress;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, " cipherSuite="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Lnk/g;->e:Ljk/s;

    .line 59
    .line 60
    if-eqz v1, :cond_0

    .line 61
    .line 62
    iget-object v1, v1, Ljk/s;->b:Ljk/i;

    .line 63
    .line 64
    if-nez v1, :cond_1

    .line 65
    .line 66
    :cond_0
    const-string v1, "none"

    .line 67
    .line 68
    :cond_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string v1, " protocol="

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    iget-object p0, p0, Lnk/g;->f:Ljk/z;

    .line 77
    .line 78
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    const/16 p0, 0x7d

    .line 82
    .line 83
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    return-object p0
.end method
