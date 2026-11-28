.class public final Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequestBuilder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B!\u0008\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0008\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u0004\u0010\u000cB\u0011\u0008\u0016\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0004\u0010\u000fJ\u0006\u0010\u0012\u001a\u00020\u000eJ\u0014\u0010\u0013\u001a\u00020\u00002\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u0015J\u0010\u0010\u0017\u001a\u00020\u00002\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0010\u0010\u001a\u001a\u00020\u00002\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0010\u0010\u001d\u001a\u00020\u00002\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u001cR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequestBuilder;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;)V",
        "account",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "type",
        "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;",
        "bag",
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Lcom/apple/mediaservices/amskit/bag/Bag;)V",
        "request",
        "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;",
        "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;",
        "build",
        "withActions",
        "actions",
        "",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;",
        "withAuthContext",
        "authContext",
        "Lcom/apple/mediaservices/amskit/authentication/AuthContext;",
        "withMessage",
        "message",
        "",
        "withTitle",
        "title",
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
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Lcom/apple/mediaservices/amskit/bag/Bag;)V
    .locals 1

    const-string v0, "account"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bag"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;

    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    move-result-object p1

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->getValue$AMSKit_fullRelease()B

    move-result p2

    check-cast p3, Lcom/apple/mediaservices/amskit/bag/BagImpl;

    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/bag/BagImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/IBag;

    move-result-object p3

    invoke-direct {v0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;BLcom/apple/mediaservices/amskit/bindings/IBag;)V

    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequestBuilder;-><init>(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;)V
    .locals 1

    const-string v0, "request"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;

    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;

    move-result-object p1

    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;-><init>(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;)V

    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequestBuilder;-><init>(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;)V
    .locals 1

    const-string v0, "internal"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequestBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;

    return-void
.end method


# virtual methods
.method public final build()Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequestBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;->build()Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "build(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;-><init>(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequestBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;

    .line 2
    .line 3
    return-object p0
.end method

.method public final withActions(Ljava/util/List;)Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequestBuilder;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequestBuilder;"
        }
    .end annotation

    .line 1
    const-string v0, "actions"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/DialogActionsVector;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/DialogActionsVector;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    int-to-long v1, v1

    .line 16
    invoke-interface {v0, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;->reserve(J)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/DialogAction;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-interface {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;->pushBack(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequestBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;->withActions(Lcom/apple/mediaservices/amskit/bindings/DialogActionsVector;)Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;

    .line 46
    .line 47
    .line 48
    return-object p0
.end method

.method public final withAuthContext(Lcom/apple/mediaservices/amskit/authentication/AuthContext;)Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequestBuilder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequestBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/AuthContextOptional;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/authentication/AuthContext;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/AuthContext;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v1, p1}, Lcom/apple/mediaservices/amskit/bindings/AuthContextOptional;-><init>(Lcom/apple/mediaservices/amskit/bindings/AuthContext;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/AuthContextOptional;

    .line 16
    .line 17
    invoke-direct {v1}, Lcom/apple/mediaservices/amskit/bindings/AuthContextOptional;-><init>()V

    .line 18
    .line 19
    .line 20
    :goto_0
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;->withAuthContext(Lcom/apple/mediaservices/amskit/bindings/AuthContextOptional;)Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public final withMessage(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequestBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequestBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;->withMessage(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final withTitle(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequestBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequestBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;->withTitle(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
