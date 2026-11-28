.class public final Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;
.super Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderImpl;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0005\n\u0002\u0008\u0007\u0008\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ5\u0010\u0011\u001a\u00020\u00102$\u0010\u000f\u001a \u0008\u0001\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000c0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\nH\u0003\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0017\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0017\u00a2\u0006\u0004\u0008\u0017\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0017\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0017\u00a2\u0006\u0004\u0008\u001d\u0010\u0016J\u0017\u0010 \u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001eH\u0017\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010#\u001a\u00020\"H\u0017\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010\'\u001a\u00020&2\u0006\u0010%\u001a\u00020\u0018H\u0017\u00a2\u0006\u0004\u0008\'\u0010(J\u001f\u0010+\u001a\u00020&2\u0006\u0010%\u001a\u00020\u00182\u0006\u0010*\u001a\u00020)H\u0017\u00a2\u0006\u0004\u0008+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010/\u00a8\u00060"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderImpl;",
        "LNj/G;",
        "scope",
        "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;",
        "accountProvider",
        "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;",
        "accountChangedSubject",
        "<init>",
        "(LNj/G;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;)V",
        "Lkotlin/Function1;",
        "Lkotlin/coroutines/Continuation;",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "",
        "cb",
        "Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;",
        "handleMediaAccount",
        "(Loi/l;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;",
        "",
        "clientIdentifier",
        "getActiveOrLocalMediaAccount",
        "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;",
        "getActiveMediaAccount",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;",
        "account",
        "Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask;",
        "getCookieProvider",
        "(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask;",
        "getLocalMediaAccount",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;",
        "identity",
        "getMediaAccount",
        "(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;",
        "Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVectorTask;",
        "getMediaAccounts",
        "()Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVectorTask;",
        "iMediaAccount",
        "Lcom/apple/mediaservices/amskit/bindings/UnitTask;",
        "removeAccount",
        "(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;",
        "",
        "option",
        "saveAccount",
        "(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;B)Lcom/apple/mediaservices/amskit/bindings/UnitTask;",
        "LNj/G;",
        "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;",
        "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;",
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
.field private final accountChangedSubject:Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;

.field private final accountProvider:Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;

.field private final scope:LNj/G;


# direct methods
.method public constructor <init>(LNj/G;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;)V
    .locals 1

    .line 1
    const-string v0, "scope"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "accountProvider"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "accountChangedSubject"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;->getAccountChangedSubjectImpl$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderImpl;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;->scope:LNj/G;

    .line 24
    .line 25
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;->accountProvider:Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;

    .line 26
    .line 27
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;->accountChangedSubject:Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;

    .line 28
    .line 29
    return-void
.end method

.method public static final synthetic access$getAccountProvider$p(Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;)Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;->accountProvider:Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getScope$p(Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;)LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;->scope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method private final handleMediaAccount(Loi/l;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;->scope:LNj/G;

    .line 6
    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p1, v0, v2}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;-><init>(Loi/l;Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const-string p1, "takeTask(...)"

    .line 24
    .line 25
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-object p0
.end method


# virtual methods
.method public getActiveMediaAccount(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;
    .locals 2

    .line 1
    const-string v0, "clientIdentifier"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getActiveMediaAccount$1;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getActiveMediaAccount$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;->handleMediaAccount(Loi/l;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public getActiveOrLocalMediaAccount(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;
    .locals 4

    .line 1
    const-string v0, "clientIdentifier"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;->scope:LNj/G;

    .line 11
    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    new-instance v2, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getActiveOrLocalMediaAccount$1;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {v2, p0, p1, v0, v3}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getActiveOrLocalMediaAccount$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v1, v0, v2}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const-string p1, "takeTask(...)"

    .line 29
    .line 30
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-object p0
.end method

.method public getCookieProvider(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask;
    .locals 4

    .line 1
    const-string v0, "account"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask$Completable;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;->scope:LNj/G;

    .line 11
    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    new-instance v2, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {v2, p0, p1, v0, v3}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask$Completable;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v1, v0, v2}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const-string p1, "takeTask(...)"

    .line 29
    .line 30
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-object p0
.end method

.method public getLocalMediaAccount(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;
    .locals 4

    .line 1
    const-string v0, "clientIdentifier"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;->scope:LNj/G;

    .line 11
    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    new-instance v2, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {v2, p0, p1, v0, v3}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v1, v0, v2}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const-string p1, "takeTask(...)"

    .line 29
    .line 30
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-object p0
.end method

.method public getMediaAccount(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;
    .locals 2

    .line 1
    const-string v0, "identity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getMediaAccount$1;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getMediaAccount$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;->handleMediaAccount(Loi/l;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public getMediaAccounts()Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVectorTask;
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVectorTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVectorTask$Completable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;->scope:LNj/G;

    .line 6
    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getMediaAccounts$1;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct {v2, p0, v0, v3}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getMediaAccounts$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVectorTask$Completable;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v0, v2}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVectorTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVectorTask;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const-string v0, "takeTask(...)"

    .line 24
    .line 25
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-object p0
.end method

.method public removeAccount(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .locals 4

    .line 1
    const-string v0, "iMediaAccount"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;->scope:LNj/G;

    .line 11
    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    new-instance v2, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$removeAccount$1;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {v2, p0, p1, v0, v3}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$removeAccount$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v1, v0, v2}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const-string p1, "takeTask(...)"

    .line 29
    .line 30
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-object p0
.end method

.method public saveAccount(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;B)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .locals 7

    .line 1
    const-string v0, "iMediaAccount"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 7
    .line 8
    .line 9
    move-result-object v4

    .line 10
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;->scope:LNj/G;

    .line 11
    .line 12
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;

    .line 16
    .line 17
    const/4 v6, 0x0

    .line 18
    move-object v2, p0

    .line 19
    move-object v3, p1

    .line 20
    move v5, p2

    .line 21
    invoke-direct/range {v1 .. v6}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;BLkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    invoke-static {v0, v4, v1}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v4}, Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    const-string p1, "takeTask(...)"

    .line 32
    .line 33
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-object p0
.end method
