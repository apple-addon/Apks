.class public Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;
.super Ljk/p;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0016\u0018\u0000 >2\u00020\u0001:\u0001>B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J1\u0010\u0018\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J9\u0010\u001c\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\'\u0010\u001e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008 \u0010\u0011J-\u0010&\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!2\u000c\u0010%\u001a\u0008\u0012\u0004\u0012\u00020$0#H\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u001f\u0010(\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008(\u0010)J\u001f\u0010,\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010+\u001a\u00020*H\u0016\u00a2\u0006\u0004\u0008,\u0010-J\u001f\u00100\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010/\u001a\u00020.H\u0016\u00a2\u0006\u0004\u00080\u00101J\u0017\u00102\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u00082\u0010\u0011J\u001f\u00103\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010+\u001a\u00020*H\u0016\u00a2\u0006\u0004\u00083\u0010-J\u001f\u00104\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u00084\u0010\u000fJ\u0017\u00105\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u00085\u0010\u0011J\u0017\u00106\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u00086\u0010\u0011J!\u00109\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0008\u00108\u001a\u0004\u0018\u000107H\u0016\u00a2\u0006\u0004\u00089\u0010:J\u0017\u0010;\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008;\u0010\u0011R\u0014\u0010<\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008<\u0010=\u00a8\u0006?"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;",
        "Ljk/p;",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "context",
        "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;",
        "getMetrics",
        "(Landroid/content/Context;)Lcom/apple/mediaservices/amskit/network/HTTPMetrics;",
        "Ljk/e;",
        "call",
        "Ljk/D;",
        "response",
        "",
        "cacheHit",
        "(Ljk/e;Ljk/D;)V",
        "cacheMiss",
        "(Ljk/e;)V",
        "Ljava/net/InetSocketAddress;",
        "inetSocketAddress",
        "Ljava/net/Proxy;",
        "proxy",
        "Ljk/z;",
        "protocol",
        "connectEnd",
        "(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Ljk/z;)V",
        "Ljava/io/IOException;",
        "ioe",
        "connectFailed",
        "(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Ljk/z;Ljava/io/IOException;)V",
        "connectStart",
        "(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;)V",
        "callStart",
        "",
        "domainName",
        "",
        "Ljava/net/InetAddress;",
        "inetAddressList",
        "dnsEnd",
        "(Ljk/e;Ljava/lang/String;Ljava/util/List;)V",
        "dnsStart",
        "(Ljk/e;Ljava/lang/String;)V",
        "",
        "byteCount",
        "requestBodyEnd",
        "(Ljk/e;J)V",
        "Ljk/A;",
        "request",
        "requestHeadersEnd",
        "(Ljk/e;Ljk/A;)V",
        "requestHeadersStart",
        "responseBodyEnd",
        "responseHeadersEnd",
        "responseHeadersStart",
        "responseBodyStart",
        "Ljk/s;",
        "handshake",
        "secureConnectEnd",
        "(Ljk/e;Ljk/s;)V",
        "secureConnectStart",
        "_metrics",
        "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;",
        "Companion",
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


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;


# instance fields
.field private final _metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->Companion:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljk/p;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public cacheHit(Ljk/e;Ljk/D;)V
    .locals 1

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
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 12
    .line 13
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setResponseLoadedFromCache(Ljava/lang/Boolean;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public cacheMiss(Ljk/e;)V
    .locals 1

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 7
    .line 8
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setResponseLoadedFromCache(Ljava/lang/Boolean;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public callStart(Ljk/e;)V
    .locals 2

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 7
    .line 8
    sget-object p1, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->Companion:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;

    .line 9
    .line 10
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;->access$now-UwyO8pc(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;)J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    new-instance p1, LHj/a;

    .line 15
    .line 16
    invoke-direct {p1, v0, v1}, LHj/a;-><init>(J)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setFetchStartTime-BwNAW2A(LHj/a;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public connectEnd(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Ljk/z;)V
    .locals 2

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "inetSocketAddress"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "proxy"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 17
    .line 18
    sget-object p3, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->Companion:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;

    .line 19
    .line 20
    invoke-static {p3}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;->access$now-UwyO8pc(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;)J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    new-instance p3, LHj/a;

    .line 25
    .line 26
    invoke-direct {p3, v0, v1}, LHj/a;-><init>(J)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, p3}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setConnectionEndTime-BwNAW2A(LHj/a;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 33
    .line 34
    invoke-virtual {p2}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-virtual {p2}, Ljava/net/InetAddress;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {p1, p2}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setResolvedIPAddress(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 46
    .line 47
    if-eqz p4, :cond_0

    .line 48
    .line 49
    invoke-virtual {p4}, Ljk/z;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    const/4 p1, 0x0

    .line 55
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setNetworkProtocolName(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public connectFailed(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Ljk/z;Ljava/io/IOException;)V
    .locals 2

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "inetSocketAddress"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "proxy"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "ioe"

    .line 17
    .line 18
    invoke-static {p5, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 22
    .line 23
    sget-object p3, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->Companion:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;

    .line 24
    .line 25
    invoke-static {p3}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;->access$now-UwyO8pc(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;)J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    new-instance p3, LHj/a;

    .line 30
    .line 31
    invoke-direct {p3, v0, v1}, LHj/a;-><init>(J)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, p3}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setConnectionEndTime-BwNAW2A(LHj/a;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-virtual {p2}, Ljava/net/InetAddress;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-virtual {p1, p2}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setResolvedIPAddress(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 51
    .line 52
    if-eqz p4, :cond_0

    .line 53
    .line 54
    invoke-virtual {p4}, Ljk/z;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    const/4 p1, 0x0

    .line 60
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setNetworkProtocolName(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public connectStart(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;)V
    .locals 1

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "inetSocketAddress"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "proxy"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 17
    .line 18
    sget-object p2, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->Companion:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;

    .line 19
    .line 20
    invoke-static {p2}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;->access$now-UwyO8pc(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;)J

    .line 21
    .line 22
    .line 23
    move-result-wide p2

    .line 24
    new-instance v0, LHj/a;

    .line 25
    .line 26
    invoke-direct {v0, p2, p3}, LHj/a;-><init>(J)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setConnectionStartTime-BwNAW2A(LHj/a;)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 33
    .line 34
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setConnectionReused(Ljava/lang/Boolean;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public dnsEnd(Ljk/e;Ljava/lang/String;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljk/e;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "+",
            "Ljava/net/InetAddress;",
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
    const-string p1, "domainName"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "inetAddressList"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 17
    .line 18
    sget-object p2, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->Companion:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;

    .line 19
    .line 20
    invoke-static {p2}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;->access$now-UwyO8pc(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;)J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    new-instance p2, LHj/a;

    .line 25
    .line 26
    invoke-direct {p2, v0, v1}, LHj/a;-><init>(J)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, p2}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setDomainLookupEndTime-BwNAW2A(LHj/a;)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 33
    .line 34
    new-instance p1, Ljava/util/ArrayList;

    .line 35
    .line 36
    const/16 p2, 0xa

    .line 37
    .line 38
    invoke-static {p3, p2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(I)V

    .line 43
    .line 44
    .line 45
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result p3

    .line 53
    if-eqz p3, :cond_0

    .line 54
    .line 55
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p3

    .line 59
    check-cast p3, Ljava/net/InetAddress;

    .line 60
    .line 61
    invoke-virtual {p3}, Ljava/net/InetAddress;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p3

    .line 65
    invoke-virtual {p1, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_0
    const/4 p2, 0x0

    .line 70
    new-array p2, p2, [Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    check-cast p1, [Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setFormattedDNSAddresses([Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public dnsStart(Ljk/e;Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "domainName"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 12
    .line 13
    sget-object p2, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->Companion:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;

    .line 14
    .line 15
    invoke-static {p2}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;->access$now-UwyO8pc(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;)J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    new-instance p2, LHj/a;

    .line 20
    .line 21
    invoke-direct {p2, v0, v1}, LHj/a;-><init>(J)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, p2}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setDomainLookupStartTime-BwNAW2A(LHj/a;)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 28
    .line 29
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setConnectionReused(Ljava/lang/Boolean;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final getMetrics(Landroid/content/Context;)Lcom/apple/mediaservices/amskit/network/HTTPMetrics;
    .locals 2

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 7
    .line 8
    sget-object v1, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->Companion:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;

    .line 9
    .line 10
    invoke-virtual {v1, p1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;->getCellId(Landroid/content/Context;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setCellularDataBearerTechnology(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 18
    .line 19
    return-object p0
.end method

.method public requestBodyEnd(Ljk/e;J)V
    .locals 3

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 7
    .line 8
    sget-object v0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->Companion:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;->access$now-UwyO8pc(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;)J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    new-instance v2, LHj/a;

    .line 15
    .line 16
    invoke-direct {v2, v0, v1}, LHj/a;-><init>(J)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v2}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setRequestEndTime-BwNAW2A(LHj/a;)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->getRequestMessageSize-6VbMDqA()Lai/z;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    iget-wide v0, p1, Lai/z;->a:J

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const-wide/16 v0, 0x0

    .line 34
    .line 35
    :goto_0
    add-long/2addr v0, p2

    .line 36
    new-instance p1, Lai/z;

    .line 37
    .line 38
    invoke-direct {p1, v0, v1}, Lai/z;-><init>(J)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setRequestMessageSize-ADd3fzo(Lai/z;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public requestHeadersEnd(Ljk/e;Ljk/A;)V
    .locals 7

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "request"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 12
    .line 13
    sget-object v0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->Companion:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;->access$now-UwyO8pc(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;)J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    new-instance v2, LHj/a;

    .line 20
    .line 21
    invoke-direct {v2, v0, v1}, LHj/a;-><init>(J)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v2}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setRequestEndTime-BwNAW2A(LHj/a;)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->getRequestMessageSize-6VbMDqA()Lai/z;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    iget-wide v0, p1, Lai/z;->a:J

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const-wide/16 v0, 0x0

    .line 39
    .line 40
    :goto_0
    iget-object p1, p2, Ljk/A;->c:Ljk/t;

    .line 41
    .line 42
    iget-object p1, p1, Ljk/t;->a:[Ljava/lang/String;

    .line 43
    .line 44
    array-length p2, p1

    .line 45
    mul-int/lit8 p2, p2, 0x2

    .line 46
    .line 47
    int-to-long v2, p2

    .line 48
    array-length p2, p1

    .line 49
    const/4 v4, 0x0

    .line 50
    :goto_1
    if-ge v4, p2, :cond_1

    .line 51
    .line 52
    aget-object v5, p1, v4

    .line 53
    .line 54
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    int-to-long v5, v5

    .line 59
    add-long/2addr v2, v5

    .line 60
    add-int/lit8 v4, v4, 0x1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    add-long/2addr v2, v0

    .line 64
    new-instance p1, Lai/z;

    .line 65
    .line 66
    invoke-direct {p1, v2, v3}, Lai/z;-><init>(J)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setRequestMessageSize-ADd3fzo(Lai/z;)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public requestHeadersStart(Ljk/e;)V
    .locals 2

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->getRequestStartTime-FghU774()LHj/a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    sget-object p1, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->Companion:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;->access$now-UwyO8pc(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;)J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    new-instance p1, LHj/a;

    .line 21
    .line 22
    invoke-direct {p1, v0, v1}, LHj/a;-><init>(J)V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setRequestStartTime-BwNAW2A(LHj/a;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public responseBodyEnd(Ljk/e;J)V
    .locals 3

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 7
    .line 8
    sget-object v0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->Companion:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;->access$now-UwyO8pc(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;)J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    new-instance v2, LHj/a;

    .line 15
    .line 16
    invoke-direct {v2, v0, v1}, LHj/a;-><init>(J)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v2}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setResponseEndTime-BwNAW2A(LHj/a;)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->getCompressedResponseMessageSize-6VbMDqA()Lai/z;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    iget-wide v0, p1, Lai/z;->a:J

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const-wide/16 v0, 0x0

    .line 34
    .line 35
    :goto_0
    add-long/2addr v0, p2

    .line 36
    new-instance p1, Lai/z;

    .line 37
    .line 38
    invoke-direct {p1, v0, v1}, Lai/z;-><init>(J)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setCompressedResponseMessageSize-ADd3fzo(Lai/z;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public responseBodyStart(Ljk/e;)V
    .locals 2

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->getResponseStartTime-FghU774()LHj/a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    sget-object p1, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->Companion:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;->access$now-UwyO8pc(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;)J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    new-instance p1, LHj/a;

    .line 21
    .line 22
    invoke-direct {p1, v0, v1}, LHj/a;-><init>(J)V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setResponseStartTime-BwNAW2A(LHj/a;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public responseHeadersEnd(Ljk/e;Ljk/D;)V
    .locals 7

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
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 12
    .line 13
    sget-object v0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->Companion:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;->access$now-UwyO8pc(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;)J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    new-instance v2, LHj/a;

    .line 20
    .line 21
    invoke-direct {v2, v0, v1}, LHj/a;-><init>(J)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v2}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setResponseEndTime-BwNAW2A(LHj/a;)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->getCompressedResponseMessageSize-6VbMDqA()Lai/z;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    iget-wide v0, p1, Lai/z;->a:J

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const-wide/16 v0, 0x0

    .line 39
    .line 40
    :goto_0
    iget-object p1, p2, Ljk/D;->f:Ljk/t;

    .line 41
    .line 42
    iget-object p1, p1, Ljk/t;->a:[Ljava/lang/String;

    .line 43
    .line 44
    array-length p2, p1

    .line 45
    mul-int/lit8 p2, p2, 0x2

    .line 46
    .line 47
    int-to-long v2, p2

    .line 48
    array-length p2, p1

    .line 49
    const/4 v4, 0x0

    .line 50
    :goto_1
    if-ge v4, p2, :cond_1

    .line 51
    .line 52
    aget-object v5, p1, v4

    .line 53
    .line 54
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    int-to-long v5, v5

    .line 59
    add-long/2addr v2, v5

    .line 60
    add-int/lit8 v4, v4, 0x1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    add-long/2addr v2, v0

    .line 64
    new-instance p1, Lai/z;

    .line 65
    .line 66
    invoke-direct {p1, v2, v3}, Lai/z;-><init>(J)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setCompressedResponseMessageSize-ADd3fzo(Lai/z;)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public responseHeadersStart(Ljk/e;)V
    .locals 2

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->getResponseLoadedFromCache()Ljava/lang/Boolean;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 15
    .line 16
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setResponseLoadedFromCache(Ljava/lang/Boolean;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 22
    .line 23
    sget-object p1, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->Companion:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;->access$now-UwyO8pc(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;)J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    new-instance p1, LHj/a;

    .line 30
    .line 31
    invoke-direct {p1, v0, v1}, LHj/a;-><init>(J)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setResponseStartTime-BwNAW2A(LHj/a;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public secureConnectEnd(Ljk/e;Ljk/s;)V
    .locals 1

    .line 1
    const-string p2, "call"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 7
    .line 8
    sget-object p1, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->Companion:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;

    .line 9
    .line 10
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;->access$now-UwyO8pc(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;)J

    .line 11
    .line 12
    .line 13
    move-result-wide p1

    .line 14
    new-instance v0, LHj/a;

    .line 15
    .line 16
    invoke-direct {v0, p1, p2}, LHj/a;-><init>(J)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setSecureConnectionEndTime-BwNAW2A(LHj/a;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public secureConnectStart(Ljk/e;)V
    .locals 3

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 7
    .line 8
    sget-object v0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->Companion:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;->access$now-UwyO8pc(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;)J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    new-instance v2, LHj/a;

    .line 15
    .line 16
    invoke-direct {v2, v0, v1}, LHj/a;-><init>(J)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v2}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setSecureConnectionStartTime-BwNAW2A(LHj/a;)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->_metrics:Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 23
    .line 24
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->setConnectionReused(Ljava/lang/Boolean;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
