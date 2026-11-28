.class public final Lcom/apple/mediaservices/amskit/accounts/AccountIdentity$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0005\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity$Companion;",
        "",
        "<init>",
        "()V",
        "empty",
        "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;",
        "local",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final empty()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;
    .locals 1

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;->Companion:Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl$Companion;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl$Companion;->getEmptyAccountIdentity()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final local()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;
    .locals 1

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;->Companion:Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl$Companion;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl$Companion;->getLocalAccountIdentity()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method
