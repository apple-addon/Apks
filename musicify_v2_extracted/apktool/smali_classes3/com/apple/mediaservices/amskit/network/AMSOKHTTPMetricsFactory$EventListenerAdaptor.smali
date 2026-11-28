.class final Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;
.super Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "EventListenerAdaptor"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u001d\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016R$\u0010\u0017\u001a\u0004\u0018\u00010\u000c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0017\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001a\"\u0004\u0008\u001b\u0010\u001cR$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008 \u0010!\"\u0004\u0008\"\u0010#R$\u0010%\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008%\u0010&\u001a\u0004\u0008\'\u0010(\"\u0004\u0008)\u0010*R$\u0010,\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008,\u0010-\u001a\u0004\u0008.\u0010/\"\u0004\u00080\u00101R\"\u00102\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00082\u0010\u001f\u001a\u0004\u00083\u0010!\"\u0004\u00084\u0010#\u00a8\u00065"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;",
        "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;",
        "Ljk/e;",
        "call",
        "Ljava/lang/ref/WeakReference;",
        "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;",
        "factory",
        "<init>",
        "(Ljk/e;Ljava/lang/ref/WeakReference;)V",
        "",
        "callEnd",
        "(Ljk/e;)V",
        "Ljava/io/IOException;",
        "ioe",
        "callFailed",
        "(Ljk/e;Ljava/io/IOException;)V",
        "Ljk/D;",
        "response",
        "responseHeadersEnd",
        "(Ljk/e;Ljk/D;)V",
        "Ljava/lang/ref/WeakReference;",
        "getFactory",
        "()Ljava/lang/ref/WeakReference;",
        "error",
        "Ljava/io/IOException;",
        "getError",
        "()Ljava/io/IOException;",
        "setError",
        "(Ljava/io/IOException;)V",
        "",
        "requestURL",
        "Ljava/lang/String;",
        "getRequestURL",
        "()Ljava/lang/String;",
        "setRequestURL",
        "(Ljava/lang/String;)V",
        "",
        "statusCode",
        "Ljava/lang/Long;",
        "getStatusCode",
        "()Ljava/lang/Long;",
        "setStatusCode",
        "(Ljava/lang/Long;)V",
        "Ljk/t;",
        "headers",
        "Ljk/t;",
        "getHeaders",
        "()Ljk/t;",
        "setHeaders",
        "(Ljk/t;)V",
        "requestMethod",
        "getRequestMethod",
        "setRequestMethod",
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
.field private error:Ljava/io/IOException;

.field private final factory:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;",
            ">;"
        }
    .end annotation
.end field

.field private headers:Ljk/t;

.field private requestMethod:Ljava/lang/String;

.field private requestURL:Ljava/lang/String;

.field private statusCode:Ljava/lang/Long;


# direct methods
.method public constructor <init>(Ljk/e;Ljava/lang/ref/WeakReference;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljk/e;",
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "factory"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->factory:Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    invoke-interface {p1}, Ljk/e;->u()Ljk/A;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p1, p1, Ljk/A;->b:Ljava/lang/String;

    .line 21
    .line 22
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->requestMethod:Ljava/lang/String;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public callEnd(Ljk/e;)V
    .locals 1

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Ljk/p;->callEnd(Ljk/e;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->factory:Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->access$enqueueMetric(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;)LNj/r0;

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public callFailed(Ljk/e;Ljava/io/IOException;)V
    .locals 1

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "ioe"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-super {p0, p1, p2}, Ljk/p;->callFailed(Ljk/e;Ljava/io/IOException;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->error:Ljava/io/IOException;

    .line 15
    .line 16
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->factory:Ljava/lang/ref/WeakReference;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;

    .line 23
    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->access$enqueueMetric(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;)LNj/r0;

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final getError()Ljava/io/IOException;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->error:Ljava/io/IOException;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFactory()Ljava/lang/ref/WeakReference;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->factory:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHeaders()Ljk/t;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->headers:Ljk/t;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRequestMethod()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->requestMethod:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRequestURL()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->requestURL:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStatusCode()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->statusCode:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public responseHeadersEnd(Ljk/e;Ljk/D;)V
    .locals 2

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "response"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-super {p0, p1, p2}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->responseHeadersEnd(Ljk/e;Ljk/D;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p2, Ljk/D;->a:Ljk/A;

    .line 15
    .line 16
    iget-object p1, p1, Ljk/A;->a:Ljk/u;

    .line 17
    .line 18
    iget-object p1, p1, Ljk/u;->i:Ljava/lang/String;

    .line 19
    .line 20
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->requestURL:Ljava/lang/String;

    .line 21
    .line 22
    iget p1, p2, Ljk/D;->d:I

    .line 23
    .line 24
    int-to-long v0, p1

    .line 25
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->statusCode:Ljava/lang/Long;

    .line 30
    .line 31
    iget-object p1, p2, Ljk/D;->f:Ljk/t;

    .line 32
    .line 33
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->headers:Ljk/t;

    .line 34
    .line 35
    return-void
.end method

.method public final setError(Ljava/io/IOException;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->error:Ljava/io/IOException;

    .line 2
    .line 3
    return-void
.end method

.method public final setHeaders(Ljk/t;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->headers:Ljk/t;

    .line 2
    .line 3
    return-void
.end method

.method public final setRequestMethod(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->requestMethod:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final setRequestURL(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->requestURL:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setStatusCode(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->statusCode:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method
