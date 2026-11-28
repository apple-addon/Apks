.class public final Lcom/apple/mediaservices/amskit/accounts/AccountProvider;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/accounts/AccountProvider$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ \u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00080\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0087@\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ \u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00080\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0097@\u00a2\u0006\u0004\u0008\u0010\u0010\u000fJ\u001e\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00120\r2\u0006\u0010\u0011\u001a\u00020\u0008H\u0097@\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J \u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00080\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0097@\u00a2\u0006\u0004\u0008\u0015\u0010\u000fJ \u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00080\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0097@\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001e\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00180\r2\u0006\u0010\u0011\u001a\u00020\u0008H\u0097@\u00a2\u0006\u0004\u0008\u0019\u0010\u0014J&\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u00180\r2\u0006\u0010\u0011\u001a\u00020\u00082\u0006\u0010\u001b\u001a\u00020\u001aH\u0097@\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u001c\u0010\u001f\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00080\u001e0\rH\u0097@\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0013\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\"0!\u00a2\u0006\u0004\u0008#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010%R\u0014\u0010)\u001a\u00020&8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\'\u0010(\u00a8\u0006*"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/accounts/AccountProvider;",
        "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/AMSKit;)V",
        "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;",
        "identity",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "createMediaAccount",
        "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;)Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "",
        "clientIdentifier",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "getActiveOrLocalMediaAccount",
        "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getActiveMediaAccount",
        "mediaAccount",
        "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;",
        "getCookieProvider",
        "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getLocalMediaAccount",
        "getMediaAccount",
        "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "removeAccount",
        "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;",
        "option",
        "saveAccount",
        "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "getMediaAccounts",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "LQj/g;",
        "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;",
        "observe",
        "()LQj/g;",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;",
        "getImpl",
        "()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;",
        "impl",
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
.field private final amsKit:Lcom/apple/mediaservices/amskit/AMSKit;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;)V
    .locals 1

    .line 1
    const-string v0, "amsKit"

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
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;)Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getCookieProvider$lambda$0(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;)Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getImpl(Lcom/apple/mediaservices/amskit/accounts/AccountProvider;)Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getImpl()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final getCookieProvider$lambda$0(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;)Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider;

    .line 2
    .line 3
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method private final getImpl()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/AMSKit;->getAccountProvider$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "<get-accountProvider>(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method


# virtual methods
.method public createMediaAccount(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;)Lcom/apple/mediaservices/amskit/accounts/MediaAccount;
    .locals 1

    .line 1
    const-string v0, "identity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getImpl()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getNative$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;->createMediaAccount(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public getActiveMediaAccount(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getImpl()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;->getActiveMediaAccount(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getImpl()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p1, p0, p2}, Lcom/apple/mediaservices/amskit/accounts/AccountProviderKt;->access$adapt(Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final getActiveOrLocalMediaAccount(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getImpl()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;->getActiveOrLocalMediaAccount(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getImpl()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p1, p0, p2}, Lcom/apple/mediaservices/amskit/accounts/AccountProviderKt;->access$adapt(Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public getCookieProvider(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amskit/accounts/AccountProvider$getCookieProvider$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/AccountProvider$getCookieProvider$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/accounts/AccountProvider$getCookieProvider$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amskit/accounts/AccountProvider$getCookieProvider$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/AccountProvider$getCookieProvider$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider$getCookieProvider$1;-><init>(Lcom/apple/mediaservices/amskit/accounts/AccountProvider;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/mediaservices/amskit/accounts/AccountProvider$getCookieProvider$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/accounts/AccountProvider$getCookieProvider$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getImpl()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p2, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;->getCookieProvider(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getImpl()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    iput v3, v0, Lcom/apple/mediaservices/amskit/accounts/AccountProvider$getCookieProvider$1;->label:I

    .line 68
    .line 69
    invoke-virtual {p1, p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    if-ne p2, v1, :cond_3

    .line 74
    .line 75
    return-object v1

    .line 76
    :cond_3
    :goto_1
    check-cast p2, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 77
    .line 78
    new-instance p0, LO4/a;

    .line 79
    .line 80
    const/4 p1, 0x4

    .line 81
    invoke-direct {p0, p1}, LO4/a;-><init>(I)V

    .line 82
    .line 83
    .line 84
    invoke-static {p2, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    return-object p0
.end method

.method public getLocalMediaAccount(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getImpl()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;->getLocalMediaAccount(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getImpl()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p1, p0, p2}, Lcom/apple/mediaservices/amskit/accounts/AccountProviderKt;->access$adapt(Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public getMediaAccount(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getImpl()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getNative$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;->getMediaAccount(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getImpl()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {p1, p0, p2}, Lcom/apple/mediaservices/amskit/accounts/AccountProviderKt;->access$adapt(Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public getMediaAccounts(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/accounts/AccountProvider$getMediaAccounts$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/AccountProvider$getMediaAccounts$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/accounts/AccountProvider$getMediaAccounts$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amskit/accounts/AccountProvider$getMediaAccounts$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/AccountProvider$getMediaAccounts$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider$getMediaAccounts$1;-><init>(Lcom/apple/mediaservices/amskit/accounts/AccountProvider;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/AccountProvider$getMediaAccounts$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/accounts/AccountProvider$getMediaAccounts$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getImpl()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;->getMediaAccounts()Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVectorTask;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getImpl()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    iput v3, v0, Lcom/apple/mediaservices/amskit/accounts/AccountProvider$getMediaAccounts$1;->label:I

    .line 64
    .line 65
    invoke-virtual {p1, p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-ne p1, v1, :cond_3

    .line 70
    .line 71
    return-object v1

    .line 72
    :cond_3
    :goto_1
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 73
    .line 74
    instance-of p0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 75
    .line 76
    if-eqz p0, :cond_5

    .line 77
    .line 78
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 79
    .line 80
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVector;

    .line 85
    .line 86
    new-instance p1, Ljava/util/ArrayList;

    .line 87
    .line 88
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVector;->size()J

    .line 92
    .line 93
    .line 94
    move-result-wide v0

    .line 95
    const-wide/16 v2, 0x0

    .line 96
    .line 97
    :goto_2
    cmp-long v4, v2, v0

    .line 98
    .line 99
    if-gez v4, :cond_4

    .line 100
    .line 101
    invoke-virtual {p0, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVector;->toShared(J)Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    new-instance v5, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 106
    .line 107
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    invoke-direct {v5, v4}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    const-wide/16 v4, 0x1

    .line 117
    .line 118
    add-long/2addr v2, v4

    .line 119
    goto :goto_2

    .line 120
    :cond_4
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 121
    .line 122
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    return-object p0

    .line 127
    :cond_5
    instance-of p0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 128
    .line 129
    if-eqz p0, :cond_6

    .line 130
    .line 131
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 132
    .line 133
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 138
    .line 139
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    return-object p0

    .line 144
    :cond_6
    new-instance p0, Lai/n;

    .line 145
    .line 146
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 147
    .line 148
    .line 149
    throw p0
.end method

.method public final observe()LQj/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/AccountProvider$observe$$inlined$observeAsFlow$1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, p0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider$observe$$inlined$observeAsFlow$1;-><init>(Lkotlin/coroutines/Continuation;Lcom/apple/mediaservices/amskit/accounts/AccountProvider;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->h(Loi/p;)LQj/b;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public removeAccount(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getImpl()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;->removeAccount(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getImpl()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p1, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public saveAccount(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/accounts/AccountProvider$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    aget p2, v0, p2

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p2, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p2, v0, :cond_0

    .line 14
    .line 15
    sget-object p2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountSaveOption;->Create:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountSaveOption;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p0, Lai/n;

    .line 19
    .line 20
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    sget-object p2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountSaveOption;->Update:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountSaveOption;

    .line 25
    .line 26
    :goto_0
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getImpl()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget-byte p2, p2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountSaveOption;->value:B

    .line 35
    .line 36
    invoke-virtual {v0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;->saveAccount(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;B)Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getImpl()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p1, p0, p3}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method
