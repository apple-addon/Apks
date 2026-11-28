.class public final LQg/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQg/g;


# static fields
.field public static final m:Ljava/lang/Object;


# instance fields
.field public final a:Lkg/f;

.field public final b:LTg/c;

.field public final c:LSg/c;

.field public final d:LQg/n;

.field public final e:Lpg/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpg/p<",
            "LSg/b;",
            ">;"
        }
    .end annotation
.end field

.field public final f:LQg/l;

.field public final g:Ljava/lang/Object;

.field public final h:Ljava/util/concurrent/ExecutorService;

.field public final i:Lqg/o;

.field public j:Ljava/lang/String;

.field public final k:Ljava/util/HashSet;

.field public final l:Ljava/util/ArrayList;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LQg/f;->m:Ljava/lang/Object;

    .line 7
    .line 8
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public constructor <init>()V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ThreadPoolCreation"
        }
    .end annotation

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Lkg/f;LPg/b;Ljava/util/concurrent/ExecutorService;Lqg/o;)V
    .locals 5
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ThreadPoolCreation"
        }
    .end annotation

    .line 1
    new-instance v0, LTg/c;

    .line 2
    invoke-virtual {p1}, Lkg/f;->a()V

    .line 3
    iget-object v1, p1, Lkg/f;->a:Landroid/content/Context;

    invoke-direct {v0, v1, p2}, LTg/c;-><init>(Landroid/content/Context;LPg/b;)V

    new-instance p2, LSg/c;

    invoke-direct {p2, p1}, LSg/c;-><init>(Lkg/f;)V

    .line 4
    sget-object v1, LOc/c;->b:LOc/c;

    if-nez v1, :cond_0

    .line 5
    new-instance v1, LOc/c;

    const/4 v2, 0x3

    .line 6
    invoke-direct {v1, v2}, LOc/c;-><init>(I)V

    .line 7
    sput-object v1, LOc/c;->b:LOc/c;

    .line 8
    :cond_0
    sget-object v1, LOc/c;->b:LOc/c;

    .line 9
    sget-object v2, LQg/n;->d:LQg/n;

    if-nez v2, :cond_1

    .line 10
    new-instance v2, LQg/n;

    invoke-direct {v2, v1}, LQg/n;-><init>(LOc/c;)V

    sput-object v2, LQg/n;->d:LQg/n;

    .line 11
    :cond_1
    sget-object v1, LQg/n;->d:LQg/n;

    .line 12
    new-instance v2, Lpg/p;

    new-instance v3, LQg/c;

    invoke-direct {v3, p1}, LQg/c;-><init>(Lkg/f;)V

    invoke-direct {v2, v3}, Lpg/p;-><init>(LPg/b;)V

    new-instance v3, LQg/l;

    .line 13
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    new-instance v4, Ljava/lang/Object;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    iput-object v4, p0, LQg/f;->g:Ljava/lang/Object;

    .line 16
    new-instance v4, Ljava/util/HashSet;

    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    iput-object v4, p0, LQg/f;->k:Ljava/util/HashSet;

    .line 17
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    iput-object v4, p0, LQg/f;->l:Ljava/util/ArrayList;

    .line 18
    iput-object p1, p0, LQg/f;->a:Lkg/f;

    .line 19
    iput-object v0, p0, LQg/f;->b:LTg/c;

    .line 20
    iput-object p2, p0, LQg/f;->c:LSg/c;

    .line 21
    iput-object v1, p0, LQg/f;->d:LQg/n;

    .line 22
    iput-object v2, p0, LQg/f;->e:Lpg/p;

    .line 23
    iput-object v3, p0, LQg/f;->f:LQg/l;

    .line 24
    iput-object p3, p0, LQg/f;->h:Ljava/util/concurrent/ExecutorService;

    .line 25
    iput-object p4, p0, LQg/f;->i:Lqg/o;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    sget-object v0, LQg/f;->m:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LQg/f;->a:Lkg/f;

    .line 5
    .line 6
    invoke-virtual {v1}, Lkg/f;->a()V

    .line 7
    .line 8
    .line 9
    iget-object v1, v1, Lkg/f;->a:Landroid/content/Context;

    .line 10
    .line 11
    invoke-static {v1}, LQg/b;->c(Landroid/content/Context;)LQg/b;

    .line 12
    .line 13
    .line 14
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    :try_start_1
    iget-object v2, p0, LQg/f;->c:LSg/c;

    .line 16
    .line 17
    invoke-virtual {v2}, LSg/c;->c()LSg/a;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    sget-object v3, LSg/c$a;->NOT_GENERATED:LSg/c$a;

    .line 22
    .line 23
    iget-object v4, v2, LSg/a;->c:LSg/c$a;

    .line 24
    .line 25
    if-eq v4, v3, :cond_1

    .line 26
    .line 27
    sget-object v3, LSg/c$a;->ATTEMPT_MIGRATION:LSg/c$a;

    .line 28
    .line 29
    if-ne v4, v3, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v3, 0x0

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    const/4 v3, 0x1

    .line 35
    :goto_1
    if-eqz v3, :cond_2

    .line 36
    .line 37
    invoke-virtual {p0, v2}, LQg/f;->d(LSg/a;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    iget-object v4, p0, LQg/f;->c:LSg/c;

    .line 42
    .line 43
    invoke-virtual {v2}, LSg/a;->h()LSg/a$a;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    iput-object v3, v2, LSg/a$a;->a:Ljava/lang/String;

    .line 48
    .line 49
    sget-object v3, LSg/c$a;->UNREGISTERED:LSg/c$a;

    .line 50
    .line 51
    invoke-virtual {v2, v3}, LSg/a$a;->b(LSg/c$a;)LSg/a$a;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2}, LSg/a$a;->a()LSg/a;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v4, v2}, LSg/c;->b(LSg/a;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 59
    .line 60
    .line 61
    goto :goto_2

    .line 62
    :catchall_0
    move-exception p0

    .line 63
    goto :goto_4

    .line 64
    :cond_2
    :goto_2
    if-eqz v1, :cond_3

    .line 65
    .line 66
    :try_start_2
    invoke-virtual {v1}, LQg/b;->d()V

    .line 67
    .line 68
    .line 69
    goto :goto_3

    .line 70
    :catchall_1
    move-exception p0

    .line 71
    goto :goto_5

    .line 72
    :cond_3
    :goto_3
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 73
    invoke-virtual {p0, v2}, LQg/f;->g(LSg/a;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, LQg/f;->i:Lqg/o;

    .line 77
    .line 78
    new-instance v1, LQg/e;

    .line 79
    .line 80
    const/4 v2, 0x0

    .line 81
    invoke-direct {v1, p0, v2}, LQg/e;-><init>(Ljava/lang/Object;I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v1}, Lqg/o;->execute(Ljava/lang/Runnable;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :goto_4
    if-eqz v1, :cond_4

    .line 89
    .line 90
    :try_start_3
    invoke-virtual {v1}, LQg/b;->d()V

    .line 91
    .line 92
    .line 93
    :cond_4
    throw p0

    .line 94
    :goto_5
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 95
    throw p0
.end method

.method public final b(LSg/a;)LSg/a;
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LQg/h;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LQg/f;->a:Lkg/f;

    .line 2
    .line 3
    invoke-virtual {v0}, Lkg/f;->a()V

    .line 4
    .line 5
    .line 6
    iget-object v0, v0, Lkg/f;->c:Lkg/g;

    .line 7
    .line 8
    iget-object v0, v0, Lkg/g;->a:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v1, p1, LSg/a;->b:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v2, p0, LQg/f;->a:Lkg/f;

    .line 13
    .line 14
    invoke-virtual {v2}, Lkg/f;->a()V

    .line 15
    .line 16
    .line 17
    iget-object v2, v2, Lkg/f;->c:Lkg/g;

    .line 18
    .line 19
    iget-object v2, v2, Lkg/g;->g:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v3, p1, LSg/a;->e:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v4, p0, LQg/f;->b:LTg/c;

    .line 24
    .line 25
    iget-object v5, v4, LTg/c;->c:LTg/e;

    .line 26
    .line 27
    invoke-virtual {v5}, LTg/e;->a()Z

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    const-string v7, "Firebase Installations Service is unavailable. Please try again later."

    .line 32
    .line 33
    if-eqz v6, :cond_a

    .line 34
    .line 35
    new-instance v6, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    const-string v8, "projects/"

    .line 38
    .line 39
    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v8, "/installations/"

    .line 46
    .line 47
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, "/authTokens:generate"

    .line 54
    .line 55
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-static {v1}, LTg/c;->a(Ljava/lang/String;)Ljava/net/URL;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    const/4 v6, 0x0

    .line 67
    move v8, v6

    .line 68
    :goto_0
    const/4 v9, 0x1

    .line 69
    if-gt v8, v9, :cond_9

    .line 70
    .line 71
    const v10, 0x8003

    .line 72
    .line 73
    .line 74
    invoke-static {v10}, Landroid/net/TrafficStats;->setThreadStatsTag(I)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v4, v1, v0}, LTg/c;->c(Ljava/net/URL;Ljava/lang/String;)Ljava/net/HttpURLConnection;

    .line 78
    .line 79
    .line 80
    move-result-object v10

    .line 81
    :try_start_0
    const-string v11, "POST"

    .line 82
    .line 83
    invoke-virtual {v10, v11}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    const-string v11, "Authorization"

    .line 87
    .line 88
    new-instance v12, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    .line 93
    const-string v13, "FIS_v2 "

    .line 94
    .line 95
    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v12, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v12

    .line 105
    invoke-virtual {v10, v11, v12}, Ljava/net/URLConnection;->addRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v10, v9}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 109
    .line 110
    .line 111
    invoke-static {v10}, LTg/c;->h(Ljava/net/HttpURLConnection;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v10}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 115
    .line 116
    .line 117
    move-result v11

    .line 118
    invoke-virtual {v5, v11}, LTg/e;->b(I)V

    .line 119
    .line 120
    .line 121
    const/16 v12, 0xc8

    .line 122
    .line 123
    if-lt v11, v12, :cond_0

    .line 124
    .line 125
    const/16 v12, 0x12c

    .line 126
    .line 127
    if-ge v11, v12, :cond_0

    .line 128
    .line 129
    move v12, v9

    .line 130
    goto :goto_1

    .line 131
    :cond_0
    move v12, v6

    .line 132
    :goto_1
    const/4 v13, 0x0

    .line 133
    if-eqz v12, :cond_1

    .line 134
    .line 135
    invoke-static {v10}, LTg/c;->f(Ljava/net/HttpURLConnection;)LTg/b;

    .line 136
    .line 137
    .line 138
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/AssertionError; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 139
    :goto_2
    invoke-virtual {v10}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 140
    .line 141
    .line 142
    invoke-static {}, Landroid/net/TrafficStats;->clearThreadStatsTag()V

    .line 143
    .line 144
    .line 145
    goto :goto_4

    .line 146
    :cond_1
    :try_start_1
    invoke-static {v10, v13, v0, v2}, LTg/c;->b(Ljava/net/HttpURLConnection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/AssertionError; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 147
    .line 148
    .line 149
    const/16 v12, 0x191

    .line 150
    .line 151
    if-eq v11, v12, :cond_5

    .line 152
    .line 153
    const/16 v12, 0x194

    .line 154
    .line 155
    if-ne v11, v12, :cond_2

    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_2
    const/16 v12, 0x1ad

    .line 159
    .line 160
    if-eq v11, v12, :cond_4

    .line 161
    .line 162
    const/16 v12, 0x1f4

    .line 163
    .line 164
    if-lt v11, v12, :cond_3

    .line 165
    .line 166
    const/16 v12, 0x258

    .line 167
    .line 168
    if-ge v11, v12, :cond_3

    .line 169
    .line 170
    :catch_0
    invoke-virtual {v10}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 171
    .line 172
    .line 173
    invoke-static {}, Landroid/net/TrafficStats;->clearThreadStatsTag()V

    .line 174
    .line 175
    .line 176
    goto/16 :goto_6

    .line 177
    .line 178
    :cond_3
    :try_start_2
    invoke-static {}, LTg/f;->a()LTg/b$a;

    .line 179
    .line 180
    .line 181
    move-result-object v11

    .line 182
    sget-object v12, LTg/f$b;->BAD_CONFIG:LTg/f$b;

    .line 183
    .line 184
    iput-object v12, v11, LTg/b$a;->c:LTg/f$b;

    .line 185
    .line 186
    invoke-virtual {v11}, LTg/b$a;->a()LTg/b;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    goto :goto_2

    .line 191
    :catchall_0
    move-exception p0

    .line 192
    goto/16 :goto_5

    .line 193
    .line 194
    :cond_4
    new-instance v9, LQg/h;

    .line 195
    .line 196
    const-string v11, "Firebase servers have received too many requests from this client in a short period of time. Please try again later."

    .line 197
    .line 198
    invoke-direct {v9, v11}, LQg/h;-><init>(Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    throw v9

    .line 202
    :cond_5
    :goto_3
    invoke-static {}, LTg/f;->a()LTg/b$a;

    .line 203
    .line 204
    .line 205
    move-result-object v11

    .line 206
    sget-object v12, LTg/f$b;->AUTH_ERROR:LTg/f$b;

    .line 207
    .line 208
    iput-object v12, v11, LTg/b$a;->c:LTg/f$b;

    .line 209
    .line 210
    invoke-virtual {v11}, LTg/b$a;->a()LTg/b;

    .line 211
    .line 212
    .line 213
    move-result-object v0
    :try_end_2
    .catch Ljava/lang/AssertionError; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 214
    goto :goto_2

    .line 215
    :goto_4
    sget-object v1, LQg/f$a;->b:[I

    .line 216
    .line 217
    iget-object v2, v0, LTg/b;->c:LTg/f$b;

    .line 218
    .line 219
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 220
    .line 221
    .line 222
    move-result v2

    .line 223
    aget v1, v1, v2

    .line 224
    .line 225
    if-eq v1, v9, :cond_8

    .line 226
    .line 227
    const/4 v0, 0x2

    .line 228
    if-eq v1, v0, :cond_7

    .line 229
    .line 230
    const/4 v0, 0x3

    .line 231
    if-ne v1, v0, :cond_6

    .line 232
    .line 233
    monitor-enter p0

    .line 234
    :try_start_3
    iput-object v13, p0, LQg/f;->j:Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 235
    .line 236
    monitor-exit p0

    .line 237
    invoke-virtual {p1}, LSg/a;->h()LSg/a$a;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    sget-object p1, LSg/c$a;->NOT_GENERATED:LSg/c$a;

    .line 242
    .line 243
    invoke-virtual {p0, p1}, LSg/a$a;->b(LSg/c$a;)LSg/a$a;

    .line 244
    .line 245
    .line 246
    invoke-virtual {p0}, LSg/a$a;->a()LSg/a;

    .line 247
    .line 248
    .line 249
    move-result-object p0

    .line 250
    return-object p0

    .line 251
    :catchall_1
    move-exception p1

    .line 252
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 253
    throw p1

    .line 254
    :cond_6
    new-instance p0, LQg/h;

    .line 255
    .line 256
    invoke-direct {p0, v7}, LQg/h;-><init>(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    throw p0

    .line 260
    :cond_7
    invoke-virtual {p1}, LSg/a;->h()LSg/a$a;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    const-string p1, "BAD CONFIG"

    .line 265
    .line 266
    iput-object p1, p0, LSg/a$a;->g:Ljava/lang/String;

    .line 267
    .line 268
    sget-object p1, LSg/c$a;->REGISTER_ERROR:LSg/c$a;

    .line 269
    .line 270
    invoke-virtual {p0, p1}, LSg/a$a;->b(LSg/c$a;)LSg/a$a;

    .line 271
    .line 272
    .line 273
    invoke-virtual {p0}, LSg/a$a;->a()LSg/a;

    .line 274
    .line 275
    .line 276
    move-result-object p0

    .line 277
    return-object p0

    .line 278
    :cond_8
    iget-object p0, p0, LQg/f;->d:LQg/n;

    .line 279
    .line 280
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 281
    .line 282
    .line 283
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 284
    .line 285
    iget-object p0, p0, LQg/n;->a:LOc/c;

    .line 286
    .line 287
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 288
    .line 289
    .line 290
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 291
    .line 292
    .line 293
    move-result-wide v2

    .line 294
    invoke-virtual {v1, v2, v3}, Ljava/util/concurrent/TimeUnit;->toSeconds(J)J

    .line 295
    .line 296
    .line 297
    move-result-wide v1

    .line 298
    invoke-virtual {p1}, LSg/a;->h()LSg/a$a;

    .line 299
    .line 300
    .line 301
    move-result-object p0

    .line 302
    iget-object p1, v0, LTg/b;->a:Ljava/lang/String;

    .line 303
    .line 304
    iput-object p1, p0, LSg/a$a;->c:Ljava/lang/String;

    .line 305
    .line 306
    iget-wide v3, v0, LTg/b;->b:J

    .line 307
    .line 308
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 309
    .line 310
    .line 311
    move-result-object p1

    .line 312
    iput-object p1, p0, LSg/a$a;->e:Ljava/lang/Long;

    .line 313
    .line 314
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 315
    .line 316
    .line 317
    move-result-object p1

    .line 318
    iput-object p1, p0, LSg/a$a;->f:Ljava/lang/Long;

    .line 319
    .line 320
    invoke-virtual {p0}, LSg/a$a;->a()LSg/a;

    .line 321
    .line 322
    .line 323
    move-result-object p0

    .line 324
    return-object p0

    .line 325
    :goto_5
    invoke-virtual {v10}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 326
    .line 327
    .line 328
    invoke-static {}, Landroid/net/TrafficStats;->clearThreadStatsTag()V

    .line 329
    .line 330
    .line 331
    throw p0

    .line 332
    :goto_6
    add-int/lit8 v8, v8, 0x1

    .line 333
    .line 334
    goto/16 :goto_0

    .line 335
    .line 336
    :cond_9
    new-instance p0, LQg/h;

    .line 337
    .line 338
    invoke-direct {p0, v7}, LQg/h;-><init>(Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    throw p0

    .line 342
    :cond_a
    new-instance p0, LQg/h;

    .line 343
    .line 344
    invoke-direct {p0, v7}, LQg/h;-><init>(Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    throw p0
.end method

.method public final c()V
    .locals 4

    .line 1
    iget-object p0, p0, LQg/f;->a:Lkg/f;

    .line 2
    .line 3
    invoke-virtual {p0}, Lkg/f;->a()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lkg/f;->c:Lkg/g;

    .line 7
    .line 8
    iget-object v0, v0, Lkg/g;->b:Ljava/lang/String;

    .line 9
    .line 10
    const-string v1, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options."

    .line 11
    .line 12
    invoke-static {v0, v1}, Lne/m;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lkg/f;->a()V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lkg/f;->c:Lkg/g;

    .line 19
    .line 20
    iget-object v0, v0, Lkg/g;->g:Ljava/lang/String;

    .line 21
    .line 22
    const-string v2, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options."

    .line 23
    .line 24
    invoke-static {v0, v2}, Lne/m;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lkg/f;->a()V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lkg/f;->c:Lkg/g;

    .line 31
    .line 32
    iget-object v0, v0, Lkg/g;->a:Ljava/lang/String;

    .line 33
    .line 34
    const-string v2, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options."

    .line 35
    .line 36
    invoke-static {v0, v2}, Lne/m;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Lkg/f;->a()V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lkg/f;->c:Lkg/g;

    .line 43
    .line 44
    iget-object v0, v0, Lkg/g;->b:Ljava/lang/String;

    .line 45
    .line 46
    sget-object v3, LQg/n;->c:Ljava/util/regex/Pattern;

    .line 47
    .line 48
    const-string v3, ":"

    .line 49
    .line 50
    invoke-virtual {v0, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    invoke-static {v1, v0}, Lne/m;->a(Ljava/lang/String;Z)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lkg/f;->a()V

    .line 58
    .line 59
    .line 60
    iget-object p0, p0, Lkg/f;->c:Lkg/g;

    .line 61
    .line 62
    iget-object p0, p0, Lkg/g;->a:Ljava/lang/String;

    .line 63
    .line 64
    sget-object v0, LQg/n;->c:Ljava/util/regex/Pattern;

    .line 65
    .line 66
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->matches()Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    invoke-static {v2, p0}, Lne/m;->a(Ljava/lang/String;Z)V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public final d(LSg/a;)Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, LQg/f;->a:Lkg/f;

    .line 2
    .line 3
    invoke-virtual {v0}, Lkg/f;->a()V

    .line 4
    .line 5
    .line 6
    iget-object v0, v0, Lkg/f;->b:Ljava/lang/String;

    .line 7
    .line 8
    const-string v1, "CHIME_ANDROID_SDK"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, LQg/f;->a:Lkg/f;

    .line 17
    .line 18
    invoke-virtual {v0}, Lkg/f;->a()V

    .line 19
    .line 20
    .line 21
    const-string v1, "[DEFAULT]"

    .line 22
    .line 23
    iget-object v0, v0, Lkg/f;->b:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    :cond_0
    iget-object p1, p1, LSg/a;->c:LSg/c$a;

    .line 32
    .line 33
    sget-object v0, LSg/c$a;->ATTEMPT_MIGRATION:LSg/c$a;

    .line 34
    .line 35
    if-ne p1, v0, :cond_3

    .line 36
    .line 37
    iget-object p1, p0, LQg/f;->e:Lpg/p;

    .line 38
    .line 39
    invoke-virtual {p1}, Lpg/p;->get()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, LSg/b;

    .line 44
    .line 45
    iget-object v0, p1, LSg/b;->a:Landroid/content/SharedPreferences;

    .line 46
    .line 47
    monitor-enter v0

    .line 48
    :try_start_0
    iget-object v1, p1, LSg/b;->a:Landroid/content/SharedPreferences;

    .line 49
    .line 50
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    :try_start_1
    iget-object v2, p1, LSg/b;->a:Landroid/content/SharedPreferences;

    .line 52
    .line 53
    const-string v3, "|S|id"

    .line 54
    .line 55
    const/4 v4, 0x0

    .line 56
    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 61
    if-eqz v2, :cond_1

    .line 62
    .line 63
    :try_start_2
    monitor-exit v0

    .line 64
    goto :goto_0

    .line 65
    :catchall_0
    move-exception p0

    .line 66
    goto :goto_1

    .line 67
    :cond_1
    invoke-virtual {p1}, LSg/b;->a()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 72
    :goto_0
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-eqz p1, :cond_2

    .line 77
    .line 78
    iget-object p0, p0, LQg/f;->f:LQg/l;

    .line 79
    .line 80
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    invoke-static {}, LQg/l;->a()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    return-object p0

    .line 88
    :cond_2
    return-object v2

    .line 89
    :catchall_1
    move-exception p0

    .line 90
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 91
    :try_start_4
    throw p0

    .line 92
    :goto_1
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 93
    throw p0

    .line 94
    :cond_3
    iget-object p0, p0, LQg/f;->f:LQg/l;

    .line 95
    .line 96
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    invoke-static {}, LQg/l;->a()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    return-object p0
.end method

.method public final e(LSg/a;)LSg/a;
    .locals 22
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LQg/h;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v1, LSg/a;->b:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v4, 0x0

    .line 8
    if-eqz v2, :cond_3

    .line 9
    .line 10
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    const/16 v5, 0xb

    .line 15
    .line 16
    if-ne v2, v5, :cond_3

    .line 17
    .line 18
    iget-object v2, v0, LQg/f;->e:Lpg/p;

    .line 19
    .line 20
    invoke-virtual {v2}, Lpg/p;->get()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, LSg/b;

    .line 25
    .line 26
    iget-object v5, v2, LSg/b;->a:Landroid/content/SharedPreferences;

    .line 27
    .line 28
    monitor-enter v5

    .line 29
    :try_start_0
    sget-object v6, LSg/b;->c:[Ljava/lang/String;

    .line 30
    .line 31
    const/4 v7, 0x0

    .line 32
    :goto_0
    const/4 v8, 0x4

    .line 33
    if-ge v7, v8, :cond_2

    .line 34
    .line 35
    aget-object v8, v6, v7

    .line 36
    .line 37
    iget-object v9, v2, LSg/b;->b:Ljava/lang/String;

    .line 38
    .line 39
    new-instance v10, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    const-string v11, "|T|"

    .line 42
    .line 43
    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v9, "|"

    .line 50
    .line 51
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v8

    .line 61
    iget-object v9, v2, LSg/b;->a:Landroid/content/SharedPreferences;

    .line 62
    .line 63
    invoke-interface {v9, v8, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v8

    .line 67
    if-eqz v8, :cond_1

    .line 68
    .line 69
    invoke-virtual {v8}, Ljava/lang/String;->isEmpty()Z

    .line 70
    .line 71
    .line 72
    move-result v9

    .line 73
    if-nez v9, :cond_1

    .line 74
    .line 75
    const-string v2, "{"

    .line 76
    .line 77
    invoke-virtual {v8, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 78
    .line 79
    .line 80
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 81
    if-eqz v2, :cond_0

    .line 82
    .line 83
    :try_start_1
    new-instance v2, Lorg/json/JSONObject;

    .line 84
    .line 85
    invoke-direct {v2, v8}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    const-string v6, "token"

    .line 89
    .line 90
    invoke-virtual {v2, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v4
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 94
    goto :goto_1

    .line 95
    :cond_0
    move-object v4, v8

    .line 96
    :catch_0
    :goto_1
    :try_start_2
    monitor-exit v5

    .line 97
    goto :goto_3

    .line 98
    :catchall_0
    move-exception v0

    .line 99
    goto :goto_2

    .line 100
    :cond_1
    add-int/lit8 v7, v7, 0x1

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_2
    monitor-exit v5

    .line 104
    goto :goto_3

    .line 105
    :goto_2
    monitor-exit v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 106
    throw v0

    .line 107
    :cond_3
    :goto_3
    iget-object v2, v0, LQg/f;->b:LTg/c;

    .line 108
    .line 109
    iget-object v5, v0, LQg/f;->a:Lkg/f;

    .line 110
    .line 111
    invoke-virtual {v5}, Lkg/f;->a()V

    .line 112
    .line 113
    .line 114
    iget-object v5, v5, Lkg/f;->c:Lkg/g;

    .line 115
    .line 116
    iget-object v5, v5, Lkg/g;->a:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v6, v1, LSg/a;->b:Ljava/lang/String;

    .line 119
    .line 120
    iget-object v7, v0, LQg/f;->a:Lkg/f;

    .line 121
    .line 122
    invoke-virtual {v7}, Lkg/f;->a()V

    .line 123
    .line 124
    .line 125
    iget-object v7, v7, Lkg/f;->c:Lkg/g;

    .line 126
    .line 127
    iget-object v7, v7, Lkg/g;->g:Ljava/lang/String;

    .line 128
    .line 129
    iget-object v8, v0, LQg/f;->a:Lkg/f;

    .line 130
    .line 131
    invoke-virtual {v8}, Lkg/f;->a()V

    .line 132
    .line 133
    .line 134
    iget-object v8, v8, Lkg/f;->c:Lkg/g;

    .line 135
    .line 136
    iget-object v8, v8, Lkg/g;->b:Ljava/lang/String;

    .line 137
    .line 138
    iget-object v9, v2, LTg/c;->c:LTg/e;

    .line 139
    .line 140
    invoke-virtual {v9}, LTg/e;->a()Z

    .line 141
    .line 142
    .line 143
    move-result v10

    .line 144
    const-string v11, "Firebase Installations Service is unavailable. Please try again later."

    .line 145
    .line 146
    if-eqz v10, :cond_c

    .line 147
    .line 148
    new-instance v10, Ljava/lang/StringBuilder;

    .line 149
    .line 150
    const-string v12, "projects/"

    .line 151
    .line 152
    invoke-direct {v10, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    const-string v12, "/installations"

    .line 159
    .line 160
    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v10

    .line 167
    invoke-static {v10}, LTg/c;->a(Ljava/lang/String;)Ljava/net/URL;

    .line 168
    .line 169
    .line 170
    move-result-object v10

    .line 171
    const/4 v12, 0x0

    .line 172
    :goto_4
    const/4 v13, 0x1

    .line 173
    if-gt v12, v13, :cond_b

    .line 174
    .line 175
    const v14, 0x8001

    .line 176
    .line 177
    .line 178
    invoke-static {v14}, Landroid/net/TrafficStats;->setThreadStatsTag(I)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v2, v10, v5}, LTg/c;->c(Ljava/net/URL;Ljava/lang/String;)Ljava/net/HttpURLConnection;

    .line 182
    .line 183
    .line 184
    move-result-object v14

    .line 185
    :try_start_3
    const-string v15, "POST"

    .line 186
    .line 187
    invoke-virtual {v14, v15}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v14, v13}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 191
    .line 192
    .line 193
    if-eqz v4, :cond_4

    .line 194
    .line 195
    const-string v15, "x-goog-fis-android-iid-migration-auth"

    .line 196
    .line 197
    invoke-virtual {v14, v15, v4}, Ljava/net/URLConnection;->addRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    goto :goto_5

    .line 201
    :catchall_1
    move-exception v0

    .line 202
    goto/16 :goto_8

    .line 203
    .line 204
    :cond_4
    :goto_5
    invoke-static {v14, v6, v8}, LTg/c;->g(Ljava/net/HttpURLConnection;Ljava/lang/String;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v14}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 208
    .line 209
    .line 210
    move-result v15

    .line 211
    invoke-virtual {v9, v15}, LTg/e;->b(I)V

    .line 212
    .line 213
    .line 214
    const/16 v3, 0xc8

    .line 215
    .line 216
    if-lt v15, v3, :cond_5

    .line 217
    .line 218
    const/16 v3, 0x12c

    .line 219
    .line 220
    if-ge v15, v3, :cond_5

    .line 221
    .line 222
    move v3, v13

    .line 223
    goto :goto_6

    .line 224
    :cond_5
    const/4 v3, 0x0

    .line 225
    :goto_6
    if-eqz v3, :cond_6

    .line 226
    .line 227
    invoke-static {v14}, LTg/c;->e(Ljava/net/HttpURLConnection;)LTg/a;

    .line 228
    .line 229
    .line 230
    move-result-object v2
    :try_end_3
    .catch Ljava/lang/AssertionError; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 231
    invoke-virtual {v14}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 232
    .line 233
    .line 234
    invoke-static {}, Landroid/net/TrafficStats;->clearThreadStatsTag()V

    .line 235
    .line 236
    .line 237
    goto :goto_7

    .line 238
    :cond_6
    :try_start_4
    invoke-static {v14, v8, v5, v7}, LTg/c;->b(Ljava/net/HttpURLConnection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_4
    .catch Ljava/lang/AssertionError; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 239
    .line 240
    .line 241
    const/16 v3, 0x1ad

    .line 242
    .line 243
    if-eq v15, v3, :cond_a

    .line 244
    .line 245
    const/16 v3, 0x1f4

    .line 246
    .line 247
    if-lt v15, v3, :cond_7

    .line 248
    .line 249
    const/16 v3, 0x258

    .line 250
    .line 251
    if-ge v15, v3, :cond_7

    .line 252
    .line 253
    :catch_1
    invoke-virtual {v14}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 254
    .line 255
    .line 256
    invoke-static {}, Landroid/net/TrafficStats;->clearThreadStatsTag()V

    .line 257
    .line 258
    .line 259
    goto/16 :goto_9

    .line 260
    .line 261
    :cond_7
    :try_start_5
    sget-object v21, LTg/d$a;->BAD_CONFIG:LTg/d$a;

    .line 262
    .line 263
    new-instance v16, LTg/a;

    .line 264
    .line 265
    const/16 v18, 0x0

    .line 266
    .line 267
    const/16 v17, 0x0

    .line 268
    .line 269
    const/16 v20, 0x0

    .line 270
    .line 271
    const/16 v19, 0x0

    .line 272
    .line 273
    invoke-direct/range {v16 .. v21}, LTg/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LTg/b;LTg/d$a;)V
    :try_end_5
    .catch Ljava/lang/AssertionError; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 274
    .line 275
    .line 276
    invoke-virtual {v14}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 277
    .line 278
    .line 279
    invoke-static {}, Landroid/net/TrafficStats;->clearThreadStatsTag()V

    .line 280
    .line 281
    .line 282
    move-object/from16 v2, v16

    .line 283
    .line 284
    :goto_7
    sget-object v3, LQg/f$a;->a:[I

    .line 285
    .line 286
    iget-object v4, v2, LTg/a;->e:LTg/d$a;

    .line 287
    .line 288
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 289
    .line 290
    .line 291
    move-result v4

    .line 292
    aget v3, v3, v4

    .line 293
    .line 294
    if-eq v3, v13, :cond_9

    .line 295
    .line 296
    const/4 v0, 0x2

    .line 297
    if-ne v3, v0, :cond_8

    .line 298
    .line 299
    invoke-virtual {v1}, LSg/a;->h()LSg/a$a;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    const-string v1, "BAD CONFIG"

    .line 304
    .line 305
    iput-object v1, v0, LSg/a$a;->g:Ljava/lang/String;

    .line 306
    .line 307
    sget-object v1, LSg/c$a;->REGISTER_ERROR:LSg/c$a;

    .line 308
    .line 309
    invoke-virtual {v0, v1}, LSg/a$a;->b(LSg/c$a;)LSg/a$a;

    .line 310
    .line 311
    .line 312
    invoke-virtual {v0}, LSg/a$a;->a()LSg/a;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    return-object v0

    .line 317
    :cond_8
    new-instance v0, LQg/h;

    .line 318
    .line 319
    const-string v1, "Firebase Installations Service is unavailable. Please try again later."

    .line 320
    .line 321
    invoke-direct {v0, v1}, LQg/h;-><init>(Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    throw v0

    .line 325
    :cond_9
    iget-object v3, v2, LTg/a;->b:Ljava/lang/String;

    .line 326
    .line 327
    iget-object v4, v2, LTg/a;->c:Ljava/lang/String;

    .line 328
    .line 329
    iget-object v0, v0, LQg/f;->d:LQg/n;

    .line 330
    .line 331
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 332
    .line 333
    .line 334
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 335
    .line 336
    iget-object v0, v0, LQg/n;->a:LOc/c;

    .line 337
    .line 338
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 339
    .line 340
    .line 341
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 342
    .line 343
    .line 344
    move-result-wide v6

    .line 345
    invoke-virtual {v5, v6, v7}, Ljava/util/concurrent/TimeUnit;->toSeconds(J)J

    .line 346
    .line 347
    .line 348
    move-result-wide v5

    .line 349
    iget-object v0, v2, LTg/a;->d:LTg/b;

    .line 350
    .line 351
    iget-object v2, v0, LTg/b;->a:Ljava/lang/String;

    .line 352
    .line 353
    iget-wide v7, v0, LTg/b;->b:J

    .line 354
    .line 355
    invoke-virtual {v1}, LSg/a;->h()LSg/a$a;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    iput-object v3, v0, LSg/a$a;->a:Ljava/lang/String;

    .line 360
    .line 361
    sget-object v1, LSg/c$a;->REGISTERED:LSg/c$a;

    .line 362
    .line 363
    invoke-virtual {v0, v1}, LSg/a$a;->b(LSg/c$a;)LSg/a$a;

    .line 364
    .line 365
    .line 366
    iput-object v2, v0, LSg/a$a;->c:Ljava/lang/String;

    .line 367
    .line 368
    iput-object v4, v0, LSg/a$a;->d:Ljava/lang/String;

    .line 369
    .line 370
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 371
    .line 372
    .line 373
    move-result-object v1

    .line 374
    iput-object v1, v0, LSg/a$a;->e:Ljava/lang/Long;

    .line 375
    .line 376
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 377
    .line 378
    .line 379
    move-result-object v1

    .line 380
    iput-object v1, v0, LSg/a$a;->f:Ljava/lang/Long;

    .line 381
    .line 382
    invoke-virtual {v0}, LSg/a$a;->a()LSg/a;

    .line 383
    .line 384
    .line 385
    move-result-object v0

    .line 386
    return-object v0

    .line 387
    :cond_a
    :try_start_6
    new-instance v3, LQg/h;

    .line 388
    .line 389
    const-string v13, "Firebase servers have received too many requests from this client in a short period of time. Please try again later."

    .line 390
    .line 391
    invoke-direct {v3, v13}, LQg/h;-><init>(Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    throw v3
    :try_end_6
    .catch Ljava/lang/AssertionError; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 395
    :goto_8
    invoke-virtual {v14}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 396
    .line 397
    .line 398
    invoke-static {}, Landroid/net/TrafficStats;->clearThreadStatsTag()V

    .line 399
    .line 400
    .line 401
    throw v0

    .line 402
    :goto_9
    add-int/lit8 v12, v12, 0x1

    .line 403
    .line 404
    goto/16 :goto_4

    .line 405
    .line 406
    :cond_b
    new-instance v0, LQg/h;

    .line 407
    .line 408
    invoke-direct {v0, v11}, LQg/h;-><init>(Ljava/lang/String;)V

    .line 409
    .line 410
    .line 411
    throw v0

    .line 412
    :cond_c
    new-instance v0, LQg/h;

    .line 413
    .line 414
    invoke-direct {v0, v11}, LQg/h;-><init>(Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    throw v0
.end method

.method public final f(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    iget-object v0, p0, LQg/f;->g:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, LQg/f;->l:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, LQg/m;

    .line 21
    .line 22
    invoke-interface {v1, p1}, LQg/m;->a(Ljava/lang/Exception;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p0

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    monitor-exit v0

    .line 35
    return-void

    .line 36
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    throw p0
.end method

.method public final g(LSg/a;)V
    .locals 2

    .line 1
    iget-object v0, p0, LQg/f;->g:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, LQg/f;->l:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, LQg/m;

    .line 21
    .line 22
    invoke-interface {v1, p1}, LQg/m;->b(LSg/a;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p0

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    monitor-exit v0

    .line 35
    return-void

    .line 36
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    throw p0
.end method

.method public final getId()LVe/F;
    .locals 4

    .line 1
    invoke-virtual {p0}, LQg/f;->c()V

    .line 2
    .line 3
    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    iget-object v0, p0, LQg/f;->j:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 6
    .line 7
    monitor-exit p0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {v0}, LVe/n;->e(Ljava/lang/Object;)LVe/F;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :cond_0
    new-instance v0, LVe/l;

    .line 16
    .line 17
    invoke-direct {v0}, LVe/l;-><init>()V

    .line 18
    .line 19
    .line 20
    new-instance v1, LQg/j;

    .line 21
    .line 22
    invoke-direct {v1, v0}, LQg/j;-><init>(LVe/l;)V

    .line 23
    .line 24
    .line 25
    iget-object v2, p0, LQg/f;->g:Ljava/lang/Object;

    .line 26
    .line 27
    monitor-enter v2

    .line 28
    :try_start_1
    iget-object v3, p0, LQg/f;->l:Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    iget-object v0, v0, LVe/l;->a:LVe/F;

    .line 35
    .line 36
    iget-object v1, p0, LQg/f;->h:Ljava/util/concurrent/ExecutorService;

    .line 37
    .line 38
    new-instance v2, LA3/b;

    .line 39
    .line 40
    const/4 v3, 0x2

    .line 41
    invoke-direct {v2, p0, v3}, LA3/b;-><init>(Ljava/lang/Object;I)V

    .line 42
    .line 43
    .line 44
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 45
    .line 46
    .line 47
    return-object v0

    .line 48
    :catchall_0
    move-exception p0

    .line 49
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 50
    throw p0

    .line 51
    :catchall_1
    move-exception v0

    .line 52
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 53
    throw v0
.end method

.method public final getToken()LVe/F;
    .locals 4

    .line 1
    invoke-virtual {p0}, LQg/f;->c()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LVe/l;

    .line 5
    .line 6
    invoke-direct {v0}, LVe/l;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v1, LQg/i;

    .line 10
    .line 11
    iget-object v2, p0, LQg/f;->d:LQg/n;

    .line 12
    .line 13
    invoke-direct {v1, v2, v0}, LQg/i;-><init>(LQg/n;LVe/l;)V

    .line 14
    .line 15
    .line 16
    iget-object v2, p0, LQg/f;->g:Ljava/lang/Object;

    .line 17
    .line 18
    monitor-enter v2

    .line 19
    :try_start_0
    iget-object v3, p0, LQg/f;->l:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    new-instance v1, LQg/d;

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-direct {v1, p0, v2}, LQg/d;-><init>(Ljava/lang/Object;I)V

    .line 29
    .line 30
    .line 31
    iget-object p0, p0, LQg/f;->h:Ljava/util/concurrent/ExecutorService;

    .line 32
    .line 33
    invoke-interface {p0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 34
    .line 35
    .line 36
    iget-object p0, v0, LVe/l;->a:LVe/F;

    .line 37
    .line 38
    return-object p0

    .line 39
    :catchall_0
    move-exception p0

    .line 40
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    throw p0
.end method
