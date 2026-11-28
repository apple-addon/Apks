.class public final Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider$submitRequest$2$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljk/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;->submitRequest$suspendImpl(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;Ljava/lang/String;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;Ljava/lang/Iterable;[BILkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "com/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider$submitRequest$2$2",
        "Ljk/f;",
        "Ljk/e;",
        "call",
        "Ljava/io/IOException;",
        "e",
        "",
        "onFailure",
        "(Ljk/e;Ljava/io/IOException;)V",
        "Ljk/D;",
        "response",
        "onResponse",
        "(Ljk/e;Ljk/D;)V",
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
.field final synthetic $continuation:LNj/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LNj/j<",
            "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $listener:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;LNj/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;",
            "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;",
            "LNj/j<",
            "-",
            "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider$submitRequest$2$2;->$listener:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider$submitRequest$2$2;->this$0:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider$submitRequest$2$2;->$continuation:LNj/j;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onFailure(Ljk/e;Ljava/io/IOException;)V
    .locals 1

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "e"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider$submitRequest$2$2;->$listener:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider$submitRequest$2$2;->this$0:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;->access$getContext$p(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;)Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->getMetrics(Landroid/content/Context;)Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    new-instance v0, Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$AndroidNetworkProviderException;

    .line 24
    .line 25
    invoke-direct {v0, p2, p1}, Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$AndroidNetworkProviderException;-><init>(Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/network/HTTPMetrics;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider$submitRequest$2$2;->$continuation:LNj/j;

    .line 29
    .line 30
    invoke-static {v0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-interface {p0, p1}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public onResponse(Ljk/e;Ljk/D;)V
    .locals 5

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "response"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p2, Ljk/D;->g:Ljk/F;

    .line 12
    .line 13
    if-eqz p1, :cond_2

    .line 14
    .line 15
    invoke-virtual {p1}, Ljk/F;->b()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    const-wide/32 v2, 0x7fffffff

    .line 20
    .line 21
    .line 22
    cmp-long v2, v0, v2

    .line 23
    .line 24
    if-gtz v2, :cond_1

    .line 25
    .line 26
    invoke-virtual {p1}, Ljk/F;->h()Lwk/h;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    :try_start_0
    invoke-interface {p1}, Lwk/h;->h0()[B

    .line 31
    .line 32
    .line 33
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    invoke-interface {p1}, Ljava/io/Closeable;->close()V

    .line 35
    .line 36
    .line 37
    array-length p1, v2

    .line 38
    const-wide/16 v3, -0x1

    .line 39
    .line 40
    cmp-long v3, v0, v3

    .line 41
    .line 42
    if-eqz v3, :cond_3

    .line 43
    .line 44
    int-to-long v3, p1

    .line 45
    cmp-long v3, v0, v3

    .line 46
    .line 47
    if-nez v3, :cond_0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    new-instance p0, Ljava/io/IOException;

    .line 51
    .line 52
    new-instance p2, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    const-string v2, "Content-Length ("

    .line 55
    .line 56
    invoke-direct {p2, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v0, ") and stream length ("

    .line 63
    .line 64
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string p1, ") disagree"

    .line 71
    .line 72
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw p0

    .line 83
    :catchall_0
    move-exception p0

    .line 84
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 85
    :catchall_1
    move-exception p2

    .line 86
    invoke-static {p1, p0}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    throw p2

    .line 90
    :cond_1
    new-instance p0, Ljava/io/IOException;

    .line 91
    .line 92
    const-string p1, "Cannot buffer entire body for content length: "

    .line 93
    .line 94
    invoke-static {v0, v1, p1}, LC3/J;->b(JLjava/lang/String;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw p0

    .line 102
    :cond_2
    const/4 v2, 0x0

    .line 103
    :cond_3
    :goto_0
    new-instance p1, Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;

    .line 104
    .line 105
    if-nez v2, :cond_4

    .line 106
    .line 107
    const/4 v0, 0x0

    .line 108
    new-array v2, v0, [B

    .line 109
    .line 110
    :cond_4
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider$submitRequest$2$2;->$listener:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;

    .line 111
    .line 112
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider$submitRequest$2$2;->this$0:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;

    .line 113
    .line 114
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;->access$getContext$p(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;)Landroid/content/Context;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->getMetrics(Landroid/content/Context;)Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    iget-object v1, p2, Ljk/D;->f:Ljk/t;

    .line 123
    .line 124
    iget p2, p2, Ljk/D;->d:I

    .line 125
    .line 126
    invoke-direct {p1, p2, v1, v2, v0}, Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;-><init>(ILjava/lang/Iterable;[BLcom/apple/mediaservices/amskit/network/HTTPMetrics;)V

    .line 127
    .line 128
    .line 129
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider$submitRequest$2$2;->$continuation:LNj/j;

    .line 130
    .line 131
    invoke-interface {p0, p1}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    return-void
.end method
