.class public Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJL\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0018\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00100\u000f2\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u001a\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;",
        "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;",
        "Landroid/content/Context;",
        "context",
        "Ljk/y;",
        "client",
        "<init>",
        "(Landroid/content/Context;Ljk/y;)V",
        "",
        "shutdown",
        "()V",
        "",
        "urlString",
        "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;",
        "method",
        "",
        "Lkotlin/Pair;",
        "headers",
        "",
        "body",
        "",
        "msTimeout",
        "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;",
        "submitRequest",
        "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;Ljava/lang/Iterable;[BILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroid/content/Context;",
        "Ljk/y;",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final client:Ljk/y;

.field private final context:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljk/y;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "client"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;->context:Landroid/content/Context;

    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;->client:Ljk/y;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljk/y;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    .line 4
    new-instance p2, Ljk/y$a;

    invoke-direct {p2}, Ljk/y$a;-><init>()V

    invoke-static {}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProviderKt;->getCustomHostnameVerifier()Ljavax/net/ssl/HostnameVerifier;

    move-result-object p3

    const-string p4, "hostnameVerifier"

    invoke-static {p3, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    iget-object p4, p2, Ljk/y$a;->u:Ljavax/net/ssl/HostnameVerifier;

    .line 6
    invoke-virtual {p3, p4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-nez p4, :cond_0

    const/4 p4, 0x0

    .line 7
    iput-object p4, p2, Ljk/y$a;->C:LV0/m0;

    .line 8
    :cond_0
    iput-object p3, p2, Ljk/y$a;->u:Ljavax/net/ssl/HostnameVerifier;

    .line 9
    new-instance p3, Ljk/y;

    invoke-direct {p3, p2}, Ljk/y;-><init>(Ljk/y$a;)V

    move-object p2, p3

    .line 10
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;-><init>(Landroid/content/Context;Ljk/y;)V

    return-void
.end method

.method public static final synthetic access$getClient$p(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;)Ljk/y;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;->client:Ljk/y;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getContext$p(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static submitRequest$suspendImpl(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;Ljava/lang/String;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;Ljava/lang/Iterable;[BILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;",
            "Ljava/lang/Iterable<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;[BI",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, LNj/l;

    .line 2
    .line 3
    invoke-static {p6}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p6

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1, p6}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LNj/l;->s()V

    .line 12
    .line 13
    .line 14
    new-instance p6, Ljk/A$a;

    .line 15
    .line 16
    invoke-direct {p6}, Ljk/A$a;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p6, p1}, Ljk/A$a;->h(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result p3

    .line 30
    if-eqz p3, :cond_0

    .line 31
    .line 32
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    check-cast p3, Lkotlin/Pair;

    .line 37
    .line 38
    invoke-virtual {p3}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {p3}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p3

    .line 48
    check-cast p3, Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {p6, v1, p3}, Ljk/A$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    sget-object p1, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 55
    .line 56
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    aget p1, p1, p2

    .line 61
    .line 62
    packed-switch p1, :pswitch_data_0

    .line 63
    .line 64
    .line 65
    new-instance p0, Lai/n;

    .line 66
    .line 67
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 68
    .line 69
    .line 70
    throw p0

    .line 71
    :pswitch_0
    const-string p1, "TRACE"

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :pswitch_1
    const-string p1, "PUT"

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :pswitch_2
    const-string p1, "POST"

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :pswitch_3
    const-string p1, "PATCH"

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :pswitch_4
    const-string p1, "OPTIONS"

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :pswitch_5
    const-string p1, "HEAD"

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :pswitch_6
    const-string p1, "GET"

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :pswitch_7
    const-string p1, "DELETE"

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :pswitch_8
    const-string p1, "CONNECT"

    .line 96
    .line 97
    :goto_1
    const/4 p2, 0x0

    .line 98
    const/4 p3, 0x0

    .line 99
    if-eqz p4, :cond_1

    .line 100
    .line 101
    array-length v1, p4

    .line 102
    array-length v2, p4

    .line 103
    int-to-long v3, v2

    .line 104
    int-to-long v5, p2

    .line 105
    int-to-long v7, v1

    .line 106
    invoke-static/range {v3 .. v8}, Lkk/b;->c(JJJ)V

    .line 107
    .line 108
    .line 109
    new-instance v2, Ljk/B;

    .line 110
    .line 111
    invoke-direct {v2, v1, p3, p4}, Ljk/B;-><init>(ILjk/w;[B)V

    .line 112
    .line 113
    .line 114
    move-object p3, v2

    .line 115
    :cond_1
    invoke-virtual {p6, p1, p3}, Ljk/A$a;->f(Ljava/lang/String;Ljk/C;)V

    .line 116
    .line 117
    .line 118
    new-instance p1, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;

    .line 119
    .line 120
    invoke-direct {p1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;-><init>()V

    .line 121
    .line 122
    .line 123
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;->access$getClient$p(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;)Ljk/y;

    .line 124
    .line 125
    .line 126
    move-result-object p3

    .line 127
    invoke-virtual {p3}, Ljk/y;->b()Ljk/y$a;

    .line 128
    .line 129
    .line 130
    move-result-object p3

    .line 131
    int-to-long p4, p5

    .line 132
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 133
    .line 134
    const-string v2, "unit"

    .line 135
    .line 136
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    const-string v2, "timeout"

    .line 140
    .line 141
    invoke-static {v2, p4, p5, v1}, Lkk/b;->b(Ljava/lang/String;JLjava/util/concurrent/TimeUnit;)I

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    iput v2, p3, Ljk/y$a;->x:I

    .line 146
    .line 147
    invoke-virtual {p3, p4, p5, v1}, Ljk/y$a;->b(JLjava/util/concurrent/TimeUnit;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p3, p4, p5, v1}, Ljk/y$a;->c(JLjava/util/concurrent/TimeUnit;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p3, p4, p5, v1}, Ljk/y$a;->a(JLjava/util/concurrent/TimeUnit;)V

    .line 154
    .line 155
    .line 156
    new-instance p4, LJ4/R2;

    .line 157
    .line 158
    invoke-direct {p4, p1}, LJ4/R2;-><init>(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    iput-object p4, p3, Ljk/y$a;->e:LJ4/R2;

    .line 162
    .line 163
    iput-boolean p2, p3, Ljk/y$a;->h:Z

    .line 164
    .line 165
    new-instance p2, Ljk/y;

    .line 166
    .line 167
    invoke-direct {p2, p3}, Ljk/y;-><init>(Ljk/y$a;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p6}, Ljk/A$a;->b()Ljk/A;

    .line 171
    .line 172
    .line 173
    move-result-object p3

    .line 174
    invoke-virtual {p2, p3}, Ljk/y;->a(Ljk/A;)Lnk/e;

    .line 175
    .line 176
    .line 177
    move-result-object p2

    .line 178
    new-instance p3, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider$submitRequest$2$1;

    .line 179
    .line 180
    invoke-direct {p3, p2}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider$submitRequest$2$1;-><init>(Ljk/e;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v0, p3}, LNj/l;->u(Loi/l;)V

    .line 184
    .line 185
    .line 186
    new-instance p3, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider$submitRequest$2$2;

    .line 187
    .line 188
    invoke-direct {p3, p1, p0, v0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider$submitRequest$2$2;-><init>(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;LNj/j;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p2, p3}, Lnk/e;->z0(Ljk/f;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 199
    .line 200
    return-object p0

    .line 201
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public shutdown()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;->client:Ljk/y;

    .line 2
    .line 3
    iget-object v0, v0, Ljk/y;->a:Ljk/n;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, v0, Ljk/n;->b:Ljava/util/ArrayDeque;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lnk/e$a;

    .line 23
    .line 24
    iget-object v2, v2, Lnk/e$a;->c:Lnk/e;

    .line 25
    .line 26
    invoke-virtual {v2}, Lnk/e;->cancel()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p0

    .line 31
    goto :goto_3

    .line 32
    :cond_0
    iget-object v1, v0, Ljk/n;->c:Ljava/util/ArrayDeque;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_1

    .line 43
    .line 44
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Lnk/e$a;

    .line 49
    .line 50
    iget-object v2, v2, Lnk/e$a;->c:Lnk/e;

    .line 51
    .line 52
    invoke-virtual {v2}, Lnk/e;->cancel()V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    iget-object v1, v0, Ljk/n;->d:Ljava/util/ArrayDeque;

    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->iterator()Ljava/util/Iterator;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_2

    .line 67
    .line 68
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    check-cast v2, Lnk/e;

    .line 73
    .line 74
    invoke-virtual {v2}, Lnk/e;->cancel()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_2
    monitor-exit v0

    .line 79
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;->client:Ljk/y;

    .line 80
    .line 81
    iget-object p0, p0, Ljk/y;->a:Ljk/n;

    .line 82
    .line 83
    invoke-virtual {p0}, Ljk/n;->a()Ljava/util/concurrent/ExecutorService;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    check-cast p0, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 88
    .line 89
    invoke-virtual {p0}, Ljava/util/concurrent/ThreadPoolExecutor;->shutdown()V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :goto_3
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 94
    throw p0
.end method

.method public submitRequest(Ljava/lang/String;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;Ljava/lang/Iterable;[BILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;",
            "Ljava/lang/Iterable<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;[BI",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;->submitRequest$suspendImpl(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;Ljava/lang/String;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;Ljava/lang/Iterable;[BILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
