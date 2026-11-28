.class public final Lcom/apple/mediaservices/amskit/network/HTTPRequest;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0012\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0011\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008R\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\rR\u0011\u0010\u0011\u001a\u00020\u000e8F\u00a2\u0006\u0006\u001a\u0004\u0008\u000f\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u00128F\u00a2\u0006\u0006\u001a\u0004\u0008\u0013\u0010\u0014R#\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u00170\u00168F\u00a2\u0006\u0006\u001a\u0004\u0008\u0019\u0010\u001aR\u0011\u0010\u001f\u001a\u00020\u001c8F\u00a2\u0006\u0006\u001a\u0004\u0008\u001d\u0010\u001e\u00a8\u0006 "
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/HTTPRequest;",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;",
        "internal",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;)V",
        "Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;",
        "",
        "useOnlyCacheData",
        "Z",
        "getUseOnlyCacheData",
        "()Z",
        "Ljava/net/URL;",
        "getUrl",
        "()Ljava/net/URL;",
        "url",
        "",
        "getBody",
        "()[B",
        "body",
        "LFj/i;",
        "Lkotlin/Pair;",
        "",
        "getHeaders",
        "()LFj/i;",
        "headers",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;",
        "getMethod",
        "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;",
        "method",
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
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;

.field private final useOnlyCacheData:Z


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;)V
    .locals 1

    .line 1
    const-string v0, "internal"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;->getUseOnlyCacheData()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput-boolean p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPRequest;->useOnlyCacheData:Z

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final getBody()[B
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;->getBody()Lcom/apple/mediaservices/amskit/bindings/DataBufferView;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DataBufferView;->getData()[B

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getHeaders()LFj/i;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LFj/i<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;->getHeaders()Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;->asSequence()LFj/i;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMethod()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;->getMethod()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->getEntries()Lhi/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->getValue$AMSKit_fullRelease()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-ne v2, p0, :cond_0

    .line 32
    .line 33
    return-object v1

    .line 34
    :cond_1
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 35
    .line 36
    const-string v0, "Collection contains no element matching the predicate."

    .line 37
    .line 38
    invoke-direct {p0, v0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p0
.end method

.method public final getUrl()Ljava/net/URL;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;->getURL()Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AMSURL;->toURL$AMSKit_fullRelease()Ljava/net/URL;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getUseOnlyCacheData()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPRequest;->useOnlyCacheData:Z

    .line 2
    .line 3
    return p0
.end method
