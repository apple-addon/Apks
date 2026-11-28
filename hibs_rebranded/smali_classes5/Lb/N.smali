.class public final LLb/N;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LLb/N$d;,
        LLb/N$c;
    }
.end annotation


# static fields
.field public static final a:Lorg/slf4j/Logger;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LLb/N;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/N;->a:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Ldb/d;Ldb/G;Ldb/b;)[LLb/k;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "\\PIPE\\netdfs"

    .line 2
    .line 3
    invoke-static {p0, p1, p2, v0}, LLb/N;->f(Ldb/d;Ldb/G;Ldb/b;Ljava/lang/String;)Lgb/f;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :try_start_0
    new-instance p2, Lhb/c;

    .line 8
    .line 9
    invoke-interface {p1}, Ldb/G;->getServer()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {p2, p1}, Lhb/c;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p2}, Lgb/f;->a0(Lgb/g;)V

    .line 17
    .line 18
    .line 19
    iget p1, p2, Lhb/u$k;->g:I

    .line 20
    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p2}, Lhb/c;->d0()[LLb/k;

    .line 24
    .line 25
    .line 26
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    invoke-virtual {p0}, Lgb/f;->close()V

    .line 28
    .line 29
    .line 30
    return-object p1

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    :try_start_1
    new-instance p1, LLb/O;

    .line 34
    .line 35
    iget p2, p2, Lhb/u$k;->g:I

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    invoke-direct {p1, p2, v0}, LLb/O;-><init>(IZ)V

    .line 39
    .line 40
    .line 41
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    :goto_0
    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 43
    :catchall_1
    move-exception p2

    .line 44
    if-eqz p0, :cond_1

    .line 45
    .line 46
    :try_start_3
    invoke-virtual {p0}, Lgb/f;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :catchall_2
    move-exception p0

    .line 51
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    :goto_1
    throw p2
.end method

.method public static b(LLb/P;Ljava/lang/String;ILdb/w;Ldb/v;)Ldb/g;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LLb/P;",
            "Ljava/lang/String;",
            "I",
            "Ldb/w;",
            "Ldb/v;",
            ")",
            "Ldb/g<",
            "Ldb/F;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-static {p4}, LLb/N;->i(Ldb/v;)LLb/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object p2, v0, LLb/j;->a:Ljava/lang/String;

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    move-object p1, p2

    .line 12
    :cond_0
    iget p2, v0, LLb/j;->b:I

    .line 13
    .line 14
    :cond_1
    move-object v3, p1

    .line 15
    move v5, p2

    .line 16
    invoke-virtual {p0}, LLb/P;->X1()Ldb/G;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p1}, Ldb/G;->getURL()Ljava/net/URL;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-virtual {p2}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    if-eqz p2, :cond_6

    .line 33
    .line 34
    :try_start_0
    invoke-interface {p1}, Ldb/G;->c()Ldb/b;

    .line 35
    .line 36
    .line 37
    move-result-object p1
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    invoke-interface {p1}, Ldb/b;->e()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p0, p1}, LLb/P;->resolve(Ljava/lang/String;)Ldb/F;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, LLb/P;

    .line 47
    .line 48
    :try_start_1
    invoke-virtual {p1}, LLb/P;->k()LLb/m0;

    .line 49
    .line 50
    .line 51
    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 52
    :try_start_2
    invoke-virtual {p2}, LLb/m0;->o()Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-nez v0, :cond_2

    .line 57
    .line 58
    new-instance v6, LLb/s;

    .line 59
    .line 60
    new-instance v7, LLb/r;

    .line 61
    .line 62
    move-object v0, v7

    .line 63
    move-object v1, p0

    .line 64
    move-object v2, p2

    .line 65
    move v4, v5

    .line 66
    move-object v5, p3

    .line 67
    invoke-direct/range {v0 .. v5}, LLb/r;-><init>(LLb/P;LLb/m0;Ljava/lang/String;ILdb/w;)V

    .line 68
    .line 69
    .line 70
    invoke-direct {v6, p0, v7, p4}, LLb/s;-><init>(Ldb/F;LLb/r;Ldb/v;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 71
    .line 72
    .line 73
    :try_start_3
    invoke-virtual {p2}, LLb/m0;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1}, LLb/P;->close()V

    .line 77
    .line 78
    .line 79
    return-object v6

    .line 80
    :catchall_0
    move-exception p0

    .line 81
    goto :goto_2

    .line 82
    :catchall_1
    move-exception p0

    .line 83
    goto :goto_0

    .line 84
    :cond_2
    :try_start_4
    new-instance p0, LLb/q0;

    .line 85
    .line 86
    invoke-direct {p0}, LLb/q0;-><init>()V

    .line 87
    .line 88
    .line 89
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 90
    :goto_0
    :try_start_5
    throw p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 91
    :catchall_2
    move-exception p3

    .line 92
    if-eqz p2, :cond_3

    .line 93
    .line 94
    :try_start_6
    invoke-virtual {p2}, LLb/m0;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :catchall_3
    move-exception p2

    .line 99
    :try_start_7
    invoke-virtual {p0, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 100
    .line 101
    .line 102
    :cond_3
    :goto_1
    throw p3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 103
    :goto_2
    :try_start_8
    throw p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 104
    :catchall_4
    move-exception p2

    .line 105
    if-eqz p1, :cond_4

    .line 106
    .line 107
    :try_start_9
    invoke-virtual {p1}, LLb/P;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 108
    .line 109
    .line 110
    goto :goto_3

    .line 111
    :catchall_5
    move-exception p1

    .line 112
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 113
    .line 114
    .line 115
    :cond_4
    :goto_3
    throw p2

    .line 116
    :catch_0
    move-exception p0

    .line 117
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    instance-of p1, p1, Ljava/net/UnknownHostException;

    .line 122
    .line 123
    if-eqz p1, :cond_5

    .line 124
    .line 125
    sget-object p1, LLb/N;->a:Lorg/slf4j/Logger;

    .line 126
    .line 127
    const-string p2, "Failed to find master browser"

    .line 128
    .line 129
    invoke-interface {p1, p2, p0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 130
    .line 131
    .line 132
    new-instance p0, LLb/q0;

    .line 133
    .line 134
    invoke-direct {p0}, LLb/q0;-><init>()V

    .line 135
    .line 136
    .line 137
    throw p0

    .line 138
    :cond_5
    throw p0

    .line 139
    :cond_6
    invoke-interface {p1}, Ldb/G;->getType()I

    .line 140
    .line 141
    .line 142
    move-result p2

    .line 143
    const/4 v0, 0x2

    .line 144
    if-ne p2, v0, :cond_9

    .line 145
    .line 146
    invoke-virtual {p0}, LLb/P;->k()LLb/m0;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    :try_start_a
    invoke-virtual {p1}, LLb/m0;->o()Z

    .line 151
    .line 152
    .line 153
    move-result p2

    .line 154
    if-nez p2, :cond_7

    .line 155
    .line 156
    new-instance p2, LLb/s;

    .line 157
    .line 158
    new-instance v6, LLb/r;

    .line 159
    .line 160
    move-object v0, v6

    .line 161
    move-object v1, p0

    .line 162
    move-object v2, p1

    .line 163
    move v4, v5

    .line 164
    move-object v5, p3

    .line 165
    invoke-direct/range {v0 .. v5}, LLb/r;-><init>(LLb/P;LLb/m0;Ljava/lang/String;ILdb/w;)V

    .line 166
    .line 167
    .line 168
    invoke-direct {p2, p0, v6, p4}, LLb/s;-><init>(Ldb/F;LLb/r;Ldb/v;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_6

    .line 169
    .line 170
    .line 171
    invoke-virtual {p1}, LLb/m0;->close()V

    .line 172
    .line 173
    .line 174
    return-object p2

    .line 175
    :catchall_6
    move-exception p0

    .line 176
    goto :goto_4

    .line 177
    :cond_7
    :try_start_b
    new-instance p0, LLb/q0;

    .line 178
    .line 179
    invoke-direct {p0}, LLb/q0;-><init>()V

    .line 180
    .line 181
    .line 182
    throw p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 183
    :goto_4
    :try_start_c
    throw p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_7

    .line 184
    :catchall_7
    move-exception p2

    .line 185
    if-eqz p1, :cond_8

    .line 186
    .line 187
    :try_start_d
    invoke-virtual {p1}, LLb/m0;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_8

    .line 188
    .line 189
    .line 190
    goto :goto_5

    .line 191
    :catchall_8
    move-exception p1

    .line 192
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 193
    .line 194
    .line 195
    :cond_8
    :goto_5
    throw p2

    .line 196
    :cond_9
    invoke-interface {p1}, Ldb/G;->isRoot()Z

    .line 197
    .line 198
    .line 199
    move-result p1

    .line 200
    if-eqz p1, :cond_a

    .line 201
    .line 202
    invoke-static {p0, v3, v5, p3, p4}, LLb/N;->e(LLb/P;Ljava/lang/String;ILdb/w;Ldb/v;)Ldb/g;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    return-object p0

    .line 207
    :cond_a
    invoke-virtual {p0}, LLb/P;->k()LLb/m0;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    :try_start_e
    invoke-virtual {p1}, LLb/m0;->o()Z

    .line 212
    .line 213
    .line 214
    move-result p2

    .line 215
    if-eqz p2, :cond_b

    .line 216
    .line 217
    new-instance p2, LLb/e;

    .line 218
    .line 219
    new-instance v6, LLb/g;

    .line 220
    .line 221
    move-object v0, v6

    .line 222
    move-object v1, p1

    .line 223
    move-object v2, p0

    .line 224
    move-object v4, p3

    .line 225
    invoke-direct/range {v0 .. v5}, LLb/g;-><init>(LLb/m0;Ldb/F;Ljava/lang/String;Ldb/w;I)V

    .line 226
    .line 227
    .line 228
    invoke-direct {p2, p0, v6, p4}, LLb/e;-><init>(Ldb/F;Ldb/g;Ldb/v;)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_9

    .line 229
    .line 230
    .line 231
    invoke-virtual {p1}, LLb/m0;->close()V

    .line 232
    .line 233
    .line 234
    return-object p2

    .line 235
    :catchall_9
    move-exception p0

    .line 236
    goto :goto_6

    .line 237
    :cond_b
    :try_start_f
    new-instance p2, LLb/e;

    .line 238
    .line 239
    new-instance v6, LLb/f;

    .line 240
    .line 241
    move-object v0, v6

    .line 242
    move-object v1, p1

    .line 243
    move-object v2, p0

    .line 244
    move-object v4, p3

    .line 245
    invoke-direct/range {v0 .. v5}, LLb/f;-><init>(LLb/m0;Ldb/F;Ljava/lang/String;Ldb/w;I)V

    .line 246
    .line 247
    .line 248
    invoke-direct {p2, p0, v6, p4}, LLb/e;-><init>(Ldb/F;Ldb/g;Ldb/v;)V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_9

    .line 249
    .line 250
    .line 251
    invoke-virtual {p1}, LLb/m0;->close()V

    .line 252
    .line 253
    .line 254
    return-object p2

    .line 255
    :goto_6
    :try_start_10
    throw p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_a

    .line 256
    :catchall_a
    move-exception p2

    .line 257
    if-eqz p1, :cond_c

    .line 258
    .line 259
    :try_start_11
    invoke-virtual {p1}, LLb/m0;->close()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_b

    .line 260
    .line 261
    .line 262
    goto :goto_7

    .line 263
    :catchall_b
    move-exception p1

    .line 264
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 265
    .line 266
    .line 267
    :cond_c
    :goto_7
    throw p2
.end method

.method public static c(Ldb/d;Ldb/G;Ldb/b;)[LLb/k;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "\\PIPE\\srvsvc"

    .line 2
    .line 3
    invoke-static {p0, p1, p2, v0}, LLb/N;->f(Ldb/d;Ldb/G;Ldb/b;Ljava/lang/String;)Lgb/f;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :try_start_0
    new-instance p2, Lhb/o;

    .line 8
    .line 9
    invoke-interface {p1}, Ldb/G;->getServer()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {p2, p1}, Lhb/o;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p2}, Lgb/f;->a0(Lgb/g;)V

    .line 17
    .line 18
    .line 19
    iget p1, p2, Lhb/w$d;->g:I

    .line 20
    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p2}, Lhb/o;->d0()[LLb/k;

    .line 24
    .line 25
    .line 26
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    invoke-virtual {p0}, Lgb/f;->close()V

    .line 28
    .line 29
    .line 30
    return-object p1

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    :try_start_1
    new-instance p1, LLb/O;

    .line 34
    .line 35
    iget p2, p2, Lhb/w$d;->g:I

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    invoke-direct {p1, p2, v0}, LLb/O;-><init>(IZ)V

    .line 39
    .line 40
    .line 41
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    :goto_0
    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 43
    :catchall_1
    move-exception p2

    .line 44
    if-eqz p0, :cond_1

    .line 45
    .line 46
    :try_start_3
    invoke-virtual {p0}, Lgb/f;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :catchall_2
    move-exception p0

    .line 51
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    :goto_1
    throw p2
.end method

.method public static d(LLb/m0;)[LLb/k;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    new-instance v0, Lrb/c;

    .line 2
    .line 3
    invoke-virtual {p0}, LLb/m0;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lrb/c;-><init>(Ldb/i;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lrb/d;

    .line 11
    .line 12
    invoke-virtual {p0}, LLb/m0;->b()Ldb/i;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-direct {v1, v2}, Lrb/d;-><init>(Ldb/i;)V

    .line 17
    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    new-array v2, v2, [LLb/B;

    .line 21
    .line 22
    invoke-virtual {p0, v0, v1, v2}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Lsb/b;->b1()I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-nez p0, :cond_0

    .line 30
    .line 31
    invoke-virtual {v1}, Lsb/b;->a1()[LLb/k;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_0
    new-instance p0, LLb/O;

    .line 37
    .line 38
    invoke-virtual {v1}, Lsb/b;->b1()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    const/4 v1, 0x1

    .line 43
    invoke-direct {p0, v0, v1}, LLb/O;-><init>(IZ)V

    .line 44
    .line 45
    .line 46
    throw p0
.end method

.method public static e(LLb/P;Ljava/lang/String;ILdb/w;Ldb/v;)Ldb/g;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LLb/P;",
            "Ljava/lang/String;",
            "I",
            "Ldb/w;",
            "Ldb/v;",
            ")",
            "Ldb/g<",
            "Ldb/F;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object p1, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {p1}, LLb/d0;->o()LLb/d0;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0}, LLb/P;->getContext()Ldb/d;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p1}, LLb/d0;->getURL()Ljava/net/URL;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/net/URL;->getPath()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const/16 v2, 0x2f

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/String;->lastIndexOf(I)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-virtual {v0}, Ljava/net/URL;->getPath()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    add-int/lit8 v2, v2, -0x1

    .line 34
    .line 35
    if-ne v1, v2, :cond_c

    .line 36
    .line 37
    invoke-virtual {p1}, LLb/d0;->getType()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    const/4 v2, 0x4

    .line 42
    if-ne v1, v2, :cond_b

    .line 43
    .line 44
    new-instance v1, Ljava/util/HashSet;

    .line 45
    .line 46
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-interface {p2}, Ldb/d;->i()Ldb/m;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {p1}, LLb/d0;->getServer()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-interface {v2, p2, v3}, Ldb/m;->a(Ldb/d;Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    const/4 v3, 0x0

    .line 62
    if-eqz v2, :cond_2

    .line 63
    .line 64
    :try_start_0
    invoke-virtual {p1}, LLb/d0;->c()Ldb/b;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-static {p2, p1, v2}, LLb/N;->a(Ldb/d;Ldb/G;Ldb/b;)[LLb/k;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    const/4 v4, 0x0

    .line 73
    :goto_0
    array-length v5, v2

    .line 74
    if-ge v4, v5, :cond_2

    .line 75
    .line 76
    aget-object v5, v2, v4

    .line 77
    .line 78
    invoke-interface {v1, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v6

    .line 82
    if-nez v6, :cond_1

    .line 83
    .line 84
    if-eqz p3, :cond_0

    .line 85
    .line 86
    invoke-interface {v5}, LLb/k;->getName()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    invoke-interface {p3, p0, v6}, Ldb/w;->a(Ldb/F;Ljava/lang/String;)Z

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    if-eqz v6, :cond_1

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :catch_0
    move-exception v2

    .line 98
    goto :goto_2

    .line 99
    :cond_0
    :goto_1
    invoke-interface {v1, v5}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 100
    .line 101
    .line 102
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :goto_2
    sget-object v4, LLb/N;->a:Lorg/slf4j/Logger;

    .line 106
    .line 107
    const-string v5, "DS enumeration failed"

    .line 108
    .line 109
    invoke-interface {v4, v5, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 110
    .line 111
    .line 112
    :cond_2
    invoke-static {p2}, LLb/k0;->i(Ldb/d;)LLb/k0;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    :try_start_1
    invoke-virtual {p1}, LLb/d0;->f()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    invoke-virtual {v2, p1, v4}, LLb/k0;->d(LLb/d0;Ljava/lang/String;)LLb/m0;

    .line 121
    .line 122
    .line 123
    move-result-object v2
    :try_end_1
    .catch LLb/O; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2

    .line 124
    :try_start_2
    invoke-virtual {v2}, LLb/m0;->e()LLb/f0;

    .line 125
    .line 126
    .line 127
    move-result-object v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 128
    :try_start_3
    invoke-virtual {v4}, LLb/f0;->s()LLb/h0;

    .line 129
    .line 130
    .line 131
    move-result-object v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 132
    :try_start_4
    invoke-virtual {v5}, LLb/h0;->getRemoteAddress()Ldb/b;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    invoke-static {p2, p1, v6}, LLb/N;->c(Ldb/d;Ldb/G;Ldb/b;)[LLb/k;

    .line 137
    .line 138
    .line 139
    move-result-object p1
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 140
    goto :goto_3

    .line 141
    :catchall_0
    move-exception p0

    .line 142
    goto :goto_5

    .line 143
    :catch_1
    move-exception p1

    .line 144
    :try_start_5
    invoke-virtual {v2}, LLb/m0;->o()Z

    .line 145
    .line 146
    .line 147
    move-result p2

    .line 148
    if-nez p2, :cond_7

    .line 149
    .line 150
    sget-object p2, LLb/N;->a:Lorg/slf4j/Logger;

    .line 151
    .line 152
    const-string v6, "doMsrpcShareEnum failed"

    .line 153
    .line 154
    invoke-interface {p2, v6, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 155
    .line 156
    .line 157
    invoke-static {v2}, LLb/N;->d(LLb/m0;)[LLb/k;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    :goto_3
    array-length p2, p1

    .line 162
    if-ge v3, p2, :cond_5

    .line 163
    .line 164
    aget-object p2, p1, v3

    .line 165
    .line 166
    invoke-interface {v1, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v6

    .line 170
    if-nez v6, :cond_4

    .line 171
    .line 172
    if-eqz p3, :cond_3

    .line 173
    .line 174
    invoke-interface {p2}, LLb/k;->getName()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v6

    .line 178
    invoke-interface {p3, p0, v6}, Ldb/w;->a(Ldb/F;Ljava/lang/String;)Z

    .line 179
    .line 180
    .line 181
    move-result v6

    .line 182
    if-eqz v6, :cond_4

    .line 183
    .line 184
    :cond_3
    invoke-interface {v1, p2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 185
    .line 186
    .line 187
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 188
    .line 189
    goto :goto_3

    .line 190
    :cond_5
    if-eqz v5, :cond_6

    .line 191
    .line 192
    :try_start_6
    invoke-virtual {v5}, LOb/f;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 193
    .line 194
    .line 195
    goto :goto_4

    .line 196
    :catchall_1
    move-exception p0

    .line 197
    goto :goto_7

    .line 198
    :cond_6
    :goto_4
    :try_start_7
    invoke-virtual {v4}, LLb/f0;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 199
    .line 200
    .line 201
    :try_start_8
    invoke-virtual {v2}, LLb/m0;->close()V
    :try_end_8
    .catch LLb/O; {:try_start_8 .. :try_end_8} :catch_3
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_2

    .line 202
    .line 203
    .line 204
    new-instance p1, LLb/J;

    .line 205
    .line 206
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 207
    .line 208
    .line 209
    move-result-object p2

    .line 210
    invoke-direct {p1, p0, p2, p4}, LLb/J;-><init>(Ldb/F;Ljava/util/Iterator;Ldb/v;)V

    .line 211
    .line 212
    .line 213
    return-object p1

    .line 214
    :catch_2
    move-exception p0

    .line 215
    goto :goto_b

    .line 216
    :catch_3
    move-exception p0

    .line 217
    goto :goto_c

    .line 218
    :catchall_2
    move-exception p0

    .line 219
    goto :goto_9

    .line 220
    :cond_7
    :try_start_9
    throw p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 221
    :goto_5
    :try_start_a
    throw p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 222
    :catchall_3
    move-exception p1

    .line 223
    if-eqz v5, :cond_8

    .line 224
    .line 225
    :try_start_b
    invoke-virtual {v5}, LOb/f;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 226
    .line 227
    .line 228
    goto :goto_6

    .line 229
    :catchall_4
    move-exception p2

    .line 230
    :try_start_c
    invoke-virtual {p0, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 231
    .line 232
    .line 233
    :cond_8
    :goto_6
    throw p1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    .line 234
    :goto_7
    :try_start_d
    throw p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_5

    .line 235
    :catchall_5
    move-exception p1

    .line 236
    if-eqz v4, :cond_9

    .line 237
    .line 238
    :try_start_e
    invoke-virtual {v4}, LLb/f0;->close()V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_6

    .line 239
    .line 240
    .line 241
    goto :goto_8

    .line 242
    :catchall_6
    move-exception p2

    .line 243
    :try_start_f
    invoke-virtual {p0, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 244
    .line 245
    .line 246
    :cond_9
    :goto_8
    throw p1
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_2

    .line 247
    :goto_9
    :try_start_10
    throw p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_7

    .line 248
    :catchall_7
    move-exception p1

    .line 249
    if-eqz v2, :cond_a

    .line 250
    .line 251
    :try_start_11
    invoke-virtual {v2}, LLb/m0;->close()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 252
    .line 253
    .line 254
    goto :goto_a

    .line 255
    :catchall_8
    move-exception p2

    .line 256
    :try_start_12
    invoke-virtual {p0, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 257
    .line 258
    .line 259
    :cond_a
    :goto_a
    throw p1
    :try_end_12
    .catch LLb/O; {:try_start_12 .. :try_end_12} :catch_3
    .catch Ljava/io/IOException; {:try_start_12 .. :try_end_12} :catch_2

    .line 260
    :goto_b
    sget-object p1, LLb/N;->a:Lorg/slf4j/Logger;

    .line 261
    .line 262
    const-string p2, "doNetShareEnum failed"

    .line 263
    .line 264
    invoke-interface {p1, p2, p0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 265
    .line 266
    .line 267
    new-instance p1, LLb/O;

    .line 268
    .line 269
    invoke-virtual {v0}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object p2

    .line 273
    invoke-direct {p1, p2, p0}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 274
    .line 275
    .line 276
    throw p1

    .line 277
    :goto_c
    throw p0

    .line 278
    :cond_b
    new-instance p0, LLb/O;

    .line 279
    .line 280
    new-instance p1, Ljava/lang/StringBuilder;

    .line 281
    .line 282
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 283
    .line 284
    .line 285
    const-string p2, "The requested list operations is invalid: "

    .line 286
    .line 287
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    invoke-virtual {v0}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object p2

    .line 294
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object p1

    .line 301
    invoke-direct {p0, p1}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    throw p0

    .line 305
    :cond_c
    new-instance p0, LLb/O;

    .line 306
    .line 307
    new-instance p1, Ljava/lang/StringBuilder;

    .line 308
    .line 309
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v0}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object p2

    .line 316
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    const-string p2, " directory must end with \'/\'"

    .line 320
    .line 321
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object p1

    .line 328
    invoke-direct {p0, p1}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    throw p0
.end method

.method public static f(Ldb/d;Ldb/G;Ldb/b;Ljava/lang/String;)Lgb/f;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;,
            Lgb/e;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ldb/G;->getServer()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p2}, Ldb/b;->e()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const/4 v0, 0x3

    .line 10
    new-array v0, v0, [Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    aput-object p1, v0, v1

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    aput-object p3, v0, p1

    .line 17
    .line 18
    const/4 p1, 0x2

    .line 19
    aput-object p2, v0, p1

    .line 20
    .line 21
    const-string p1, "ncacn_np:%s[endpoint=%s,address=%s]"

    .line 22
    .line 23
    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-static {p1, p0}, Lgb/f;->k(Ljava/lang/String;Ldb/d;)Lgb/f;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method public static g(LLb/P;Ljava/lang/String;ILLb/V;LLb/Q;)[Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p3, :cond_0

    .line 3
    .line 4
    move-object v1, v0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    new-instance v1, LLb/N$a;

    .line 7
    .line 8
    invoke-direct {v1, p3}, LLb/N$a;-><init>(LLb/V;)V

    .line 9
    .line 10
    .line 11
    :goto_0
    if-nez p4, :cond_1

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_1
    new-instance v0, LLb/N$b;

    .line 15
    .line 16
    invoke-direct {v0, p4}, LLb/N$b;-><init>(LLb/Q;)V

    .line 17
    .line 18
    .line 19
    :goto_1
    invoke-static {p0, p1, p2, v1, v0}, LLb/N;->b(LLb/P;Ljava/lang/String;ILdb/w;Ldb/v;)Ldb/g;

    .line 20
    .line 21
    .line 22
    move-result-object p0
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    :try_start_1
    new-instance p1, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    if-eqz p2, :cond_3

    .line 33
    .line 34
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    check-cast p2, Ldb/F;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    .line 40
    :try_start_2
    invoke-interface {p2}, Ldb/F;->getName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p3

    .line 44
    invoke-interface {p1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 45
    .line 46
    .line 47
    :try_start_3
    invoke-interface {p2}, Ldb/F;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 48
    .line 49
    .line 50
    goto :goto_2

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    goto :goto_4

    .line 53
    :catchall_1
    move-exception p1

    .line 54
    :try_start_4
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 55
    :catchall_2
    move-exception p3

    .line 56
    if-eqz p2, :cond_2

    .line 57
    .line 58
    :try_start_5
    invoke-interface {p2}, Ldb/F;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 59
    .line 60
    .line 61
    goto :goto_3

    .line 62
    :catchall_3
    move-exception p2

    .line 63
    :try_start_6
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    :cond_2
    :goto_3
    throw p3

    .line 67
    :cond_3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    new-array p2, p2, [Ljava/lang/String;

    .line 72
    .line 73
    invoke-interface {p1, p2}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, [Ljava/lang/String;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 78
    .line 79
    :try_start_7
    invoke-interface {p0}, Ldb/g;->close()V
    :try_end_7
    .catch Ldb/e; {:try_start_7 .. :try_end_7} :catch_0

    .line 80
    .line 81
    .line 82
    return-object p1

    .line 83
    :catch_0
    move-exception p0

    .line 84
    goto :goto_6

    .line 85
    :goto_4
    :try_start_8
    throw p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 86
    :catchall_4
    move-exception p2

    .line 87
    if-eqz p0, :cond_4

    .line 88
    .line 89
    :try_start_9
    invoke-interface {p0}, Ldb/g;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 90
    .line 91
    .line 92
    goto :goto_5

    .line 93
    :catchall_5
    move-exception p0

    .line 94
    :try_start_a
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 95
    .line 96
    .line 97
    :cond_4
    :goto_5
    throw p2
    :try_end_a
    .catch Ldb/e; {:try_start_a .. :try_end_a} :catch_0

    .line 98
    :goto_6
    invoke-static {p0}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    throw p0
.end method

.method public static h(LLb/P;Ljava/lang/String;ILLb/V;LLb/Q;)[LLb/P;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p3, :cond_0

    .line 3
    .line 4
    move-object v1, v0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    new-instance v1, LLb/N$d;

    .line 7
    .line 8
    invoke-direct {v1, p3}, LLb/N$d;-><init>(LLb/V;)V

    .line 9
    .line 10
    .line 11
    :goto_0
    if-nez p4, :cond_1

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_1
    new-instance v0, LLb/N$c;

    .line 15
    .line 16
    invoke-direct {v0, p4}, LLb/N$c;-><init>(LLb/Q;)V

    .line 17
    .line 18
    .line 19
    :goto_1
    invoke-static {p0, p1, p2, v1, v0}, LLb/N;->b(LLb/P;Ljava/lang/String;ILdb/w;Ldb/v;)Ldb/g;

    .line 20
    .line 21
    .line 22
    move-result-object p0
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    :try_start_1
    new-instance p1, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    :cond_2
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    if-eqz p2, :cond_5

    .line 33
    .line 34
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    check-cast p2, Ldb/F;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 39
    .line 40
    :try_start_2
    instance-of p3, p2, LLb/P;

    .line 41
    .line 42
    if-eqz p3, :cond_3

    .line 43
    .line 44
    move-object p3, p2

    .line 45
    check-cast p3, LLb/P;

    .line 46
    .line 47
    invoke-interface {p1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 48
    .line 49
    .line 50
    goto :goto_3

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    goto :goto_4

    .line 53
    :cond_3
    :goto_3
    if-eqz p2, :cond_2

    .line 54
    .line 55
    :try_start_3
    invoke-interface {p2}, Ldb/F;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 56
    .line 57
    .line 58
    goto :goto_2

    .line 59
    :catchall_1
    move-exception p1

    .line 60
    goto :goto_6

    .line 61
    :goto_4
    :try_start_4
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 62
    :catchall_2
    move-exception p3

    .line 63
    if-eqz p2, :cond_4

    .line 64
    .line 65
    :try_start_5
    invoke-interface {p2}, Ldb/F;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 66
    .line 67
    .line 68
    goto :goto_5

    .line 69
    :catchall_3
    move-exception p2

    .line 70
    :try_start_6
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 71
    .line 72
    .line 73
    :cond_4
    :goto_5
    throw p3

    .line 74
    :cond_5
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    new-array p2, p2, [LLb/P;

    .line 79
    .line 80
    invoke-interface {p1, p2}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    check-cast p1, [LLb/P;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 85
    .line 86
    :try_start_7
    invoke-interface {p0}, Ldb/g;->close()V
    :try_end_7
    .catch Ldb/e; {:try_start_7 .. :try_end_7} :catch_0

    .line 87
    .line 88
    .line 89
    return-object p1

    .line 90
    :catch_0
    move-exception p0

    .line 91
    goto :goto_8

    .line 92
    :goto_6
    :try_start_8
    throw p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 93
    :catchall_4
    move-exception p2

    .line 94
    if-eqz p0, :cond_6

    .line 95
    .line 96
    :try_start_9
    invoke-interface {p0}, Ldb/g;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 97
    .line 98
    .line 99
    goto :goto_7

    .line 100
    :catchall_5
    move-exception p0

    .line 101
    :try_start_a
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 102
    .line 103
    .line 104
    :cond_6
    :goto_7
    throw p2
    :try_end_a
    .catch Ldb/e; {:try_start_a .. :try_end_a} :catch_0

    .line 105
    :goto_8
    invoke-static {p0}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    throw p0
.end method

.method public static i(Ldb/v;)LLb/j;
    .locals 1

    .line 1
    instance-of v0, p0, LLb/N$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, LLb/N$c;

    .line 6
    .line 7
    invoke-virtual {p0}, LLb/N$c;->b()LLb/Q;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    instance-of v0, p0, LLb/j;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    check-cast p0, LLb/j;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method
