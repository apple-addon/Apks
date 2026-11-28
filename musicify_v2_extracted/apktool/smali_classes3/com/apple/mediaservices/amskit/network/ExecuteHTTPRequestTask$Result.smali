.class public final Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Result"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;",
        "",
        "result",
        "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;)V",
        "httpResponse",
        "Lcom/apple/mediaservices/amskit/network/HTTPResponse;",
        "getHttpResponse",
        "()Lcom/apple/mediaservices/amskit/network/HTTPResponse;",
        "account",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "getAccount",
        "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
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
.field private final account:Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

.field private final httpResponse:Lcom/apple/mediaservices/amskit/network/HTTPResponse;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;)V
    .locals 2

    .line 1
    const-string v0, "result"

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
    new-instance v0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;->getResponse()Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;-><init>(Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;->httpResponse:Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;->getAccount()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 27
    .line 28
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v0, 0x0

    .line 33
    :goto_0
    iput-object v0, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;->account:Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public final getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;->account:Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHttpResponse()Lcom/apple/mediaservices/amskit/network/HTTPResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;->httpResponse:Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 2
    .line 3
    return-object p0
.end method
