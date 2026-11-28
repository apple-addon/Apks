.class public final Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1$cb$1;
.super Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderObserverCallback;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\u0007\u001a\u00020\u0008H\u0016\u00a8\u0006\t"
    }
    d2 = {
        "com/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1$cb$1",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderObserverCallback;",
        "call",
        "",
        "accountIdentifier",
        "",
        "Lcom/apple/mediaservices/amskit/accounts/AccountIdentifier;",
        "accountChangedMetadata",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl$AccountChangedMetadata;",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0xb0
.end annotation


# instance fields
.field final synthetic $$this$callbackFlow:LPj/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPj/t<",
            "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LPj/t;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LPj/t<",
            "-",
            "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1$cb$1;->$$this$callbackFlow:LPj/t;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderObserverCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public call(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl$AccountChangedMetadata;)V
    .locals 3

    .line 1
    const-string v0, "accountIdentifier"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "accountChangedMetadata"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl$AccountChangedMetadata;->type()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x2

    .line 21
    if-ne v0, v1, :cond_0

    .line 22
    .line 23
    sget-object v0, Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;->Removed:Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    new-instance p1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    const-string p2, "unknown AccountChangedMetadata enum value of "

    .line 31
    .line 32
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_1
    sget-object v0, Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;->Modified:Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    sget-object v0, Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;->Added:Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;

    .line 54
    .line 55
    :goto_0
    new-instance v1, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 56
    .line 57
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl$AccountChangedMetadata;->identity()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-direct {v1, p2}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V

    .line 62
    .line 63
    .line 64
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1$cb$1;->$$this$callbackFlow:LPj/t;

    .line 65
    .line 66
    new-instance p2, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;

    .line 67
    .line 68
    new-instance v2, Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;

    .line 69
    .line 70
    invoke-direct {v2, v0, v1}, Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;-><init>(Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;)V

    .line 71
    .line 72
    .line 73
    invoke-direct {p2, p1, v2}, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;)V

    .line 74
    .line 75
    .line 76
    invoke-static {p0, p2}, LIj/b;->i(LPj/w;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    return-void
.end method
