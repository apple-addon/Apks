.class public Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerImpl;
.super Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerAdaptor;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0010\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\u000c2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001d\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerImpl;",
        "Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerAdaptor;",
        "LNj/G;",
        "scope",
        "Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;",
        "outer",
        "<init>",
        "(LNj/G;Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;)V",
        "Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;",
        "request",
        "Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;",
        "options",
        "Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;",
        "handleAuthentication",
        "(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;)Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;",
        "Lcom/apple/mediaservices/amskit/bindings/DialogRequest;",
        "Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;",
        "handleDialog",
        "(Lcom/apple/mediaservices/amskit/bindings/DialogRequest;Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;)Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;",
        "Lcom/apple/mediaservices/amskit/bindings/AMSURL;",
        "url",
        "Lcom/apple/mediaservices/amskit/bindings/UnitTask;",
        "handleOpenUrl",
        "(Lcom/apple/mediaservices/amskit/bindings/AMSURL;Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;",
        "LNj/G;",
        "getScope",
        "()LNj/G;",
        "Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;",
        "getOuter",
        "()Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;",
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
.field private final outer:Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;

.field private final scope:LNj/G;


# direct methods
.method public constructor <init>(LNj/G;Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;)V
    .locals 1

    .line 1
    const-string v0, "scope"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "outer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerAdaptor;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerImpl;->scope:LNj/G;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerImpl;->outer:Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final getOuter()Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerImpl;->outer:Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getScope()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerImpl;->scope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public handleAuthentication(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;)Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;
    .locals 3

    .line 1
    const-string v0, "request"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "options"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask$Completable;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerImpl;->scope:LNj/G;

    .line 16
    .line 17
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    new-instance v1, Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerImpl$handleAuthentication$1;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-direct {v1, p0, p1, p2, v2}, Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerImpl$handleAuthentication$1;-><init>(Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerImpl;Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask$Completable;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v0, p2, v1}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const-string p1, "takeTask(...)"

    .line 34
    .line 35
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-object p0
.end method

.method public handleDialog(Lcom/apple/mediaservices/amskit/bindings/DialogRequest;Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;)Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;
    .locals 3

    .line 1
    const-string v0, "request"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "options"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/DialogResultTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/DialogResultTask$Completable;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerImpl;->scope:LNj/G;

    .line 16
    .line 17
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    new-instance v1, Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerImpl$handleDialog$1;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-direct {v1, p0, p1, p2, v2}, Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerImpl$handleDialog$1;-><init>(Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerImpl;Lcom/apple/mediaservices/amskit/bindings/DialogRequest;Lcom/apple/mediaservices/amskit/bindings/DialogResultTask$Completable;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v0, p2, v1}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bindings/DialogResultTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const-string p1, "takeTask(...)"

    .line 34
    .line 35
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-object p0
.end method

.method public handleOpenUrl(Lcom/apple/mediaservices/amskit/bindings/AMSURL;Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .locals 3

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "options"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerImpl;->scope:LNj/G;

    .line 16
    .line 17
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    new-instance v1, Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerImpl$handleOpenUrl$1;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-direct {v1, p1, p0, p2, v2}, Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerImpl$handleOpenUrl$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/AMSURL;Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerImpl;Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v0, p2, v1}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const-string p1, "takeTask(...)"

    .line 34
    .line 35
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-object p0
.end method
