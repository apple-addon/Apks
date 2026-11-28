.class public final Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;
.super Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0017\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0017\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0017\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0017\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;",
        "LNj/G;",
        "scope",
        "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;",
        "cookieProvider",
        "<init>",
        "(LNj/G;Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;)V",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;",
        "cookie",
        "Lcom/apple/mediaservices/amskit/bindings/UnitTask;",
        "addCookieVirtual",
        "(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;",
        "cookies",
        "addCookiesVirtual",
        "(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;",
        "clearVirtual",
        "()Lcom/apple/mediaservices/amskit/bindings/UnitTask;",
        "Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask;",
        "getCookiesVirtual",
        "()Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask;",
        "LNj/G;",
        "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;",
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
.field private final cookieProvider:Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;

.field private final scope:LNj/G;


# direct methods
.method public constructor <init>(LNj/G;Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;)V
    .locals 1

    .line 1
    const-string v0, "scope"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "cookieProvider"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;->scope:LNj/G;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;->cookieProvider:Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic access$getCookieProvider$p(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;)Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;->cookieProvider:Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public addCookieVirtual(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .locals 4

    .line 1
    const-string v0, "cookie"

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
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;->scope:LNj/G;

    .line 11
    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    new-instance v2, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookieVirtual$1;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {v2, p0, p1, v0, v3}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookieVirtual$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;Lkotlin/coroutines/Continuation;)V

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

.method public addCookiesVirtual(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .locals 4

    .line 1
    const-string v0, "cookies"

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
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;->scope:LNj/G;

    .line 11
    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    new-instance v2, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookiesVirtual$1;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {v2, p1, p0, v0, v3}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookiesVirtual$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;Lkotlin/coroutines/Continuation;)V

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

.method public clearVirtual()Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;->scope:LNj/G;

    .line 6
    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$clearVirtual$1;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct {v2, p0, v0, v3}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$clearVirtual$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v0, v2}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/UnitTask;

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

.method public getCookiesVirtual()Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask;
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask$Completable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;->scope:LNj/G;

    .line 6
    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$getCookiesVirtual$1;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct {v2, p0, v0, v3}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$getCookiesVirtual$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask$Completable;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v0, v2}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask;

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
