.class public final Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\u0011\u0008\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0008B\u0019\u0008\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0004\u0010\u000bJ\u0006\u0010\u000e\u001a\u00020\u0007J\u0008\u0010\u000f\u001a\u0004\u0018\u00010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\r\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;)V",
        "account",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V",
        "response",
        "Lcom/apple/mediaservices/amskit/network/HTTPResponse;",
        "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/network/HTTPResponse;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;",
        "getAccount",
        "getResponse",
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
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V
    .locals 2

    const-string v0, "account"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;

    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    move-result-object p1

    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;->Companion:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse$Companion;

    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/HTTPResponse$Companion;->nullType()Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    move-result-object v1

    invoke-direct {v0, p1, v1}, Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)V

    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;-><init>(Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/network/HTTPResponse;)V
    .locals 1

    const-string v0, "account"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "response"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;

    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    move-result-object p1

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getNative$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    move-result-object p2

    invoke-direct {v0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)V

    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;-><init>(Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;)V
    .locals 1

    const-string v0, "internal"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;

    return-void
.end method


# virtual methods
.method public final getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;->getAccount()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getAccount(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getResponse()Lcom/apple/mediaservices/amskit/network/HTTPResponse;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;->getResponse()Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;-><init>(Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method
