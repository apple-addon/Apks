.class public final Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;
.super Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000b\u0008\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\u000c2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0014\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000cH\u0014\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;",
        "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider;",
        "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;",
        "provider",
        "LNj/G;",
        "scope",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;LNj/G;)V",
        "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;",
        "httpResponse",
        "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;",
        "callback",
        "",
        "submitRequest",
        "(Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;)V",
        "shutdown",
        "()V",
        "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;",
        "getProvider",
        "()Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;",
        "LNj/G;",
        "getScope",
        "()LNj/G;",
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
.field private final provider:Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;

.field private final scope:LNj/G;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;LNj/G;)V
    .locals 1

    .line 1
    const-string v0, "provider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "scope"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;->provider:Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;->scope:LNj/G;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final getProvider()Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;->provider:Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getScope()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;->scope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public shutdown()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;->provider:Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;->shutdown()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public submitRequest(Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;)V
    .locals 4

    .line 1
    const-string v0, "httpResponse"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "callback"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;->scope:LNj/G;

    .line 12
    .line 13
    sget-object v1, LNj/I;->UNDISPATCHED:LNj/I;

    .line 14
    .line 15
    new-instance v2, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {v2, p0, p1, p2, v3}, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    invoke-static {v0, v3, v1, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 23
    .line 24
    .line 25
    return-void
.end method
