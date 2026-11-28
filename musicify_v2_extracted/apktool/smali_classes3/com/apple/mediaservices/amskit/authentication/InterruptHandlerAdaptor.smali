.class public Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor;
.super Lcom/apple/mediaservices/amskit/authentication/IInterruptHandlerAdaptor;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0010\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor;",
        "Lcom/apple/mediaservices/amskit/authentication/IInterruptHandlerAdaptor;",
        "LNj/G;",
        "scope",
        "Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;",
        "outer",
        "<init>",
        "(LNj/G;Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;)V",
        "Lcom/apple/mediaservices/amskit/bindings/DialogRequest;",
        "request",
        "Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;",
        "handleDialog",
        "(Lcom/apple/mediaservices/amskit/bindings/DialogRequest;)Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;",
        "Lcom/apple/mediaservices/amskit/bindings/AMSURL;",
        "url",
        "Lcom/apple/mediaservices/amskit/bindings/UnitTask;",
        "handleOpenUrl",
        "(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;",
        "LNj/G;",
        "getScope",
        "()LNj/G;",
        "Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;",
        "getOuter",
        "()Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;",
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
.field private final outer:Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;

.field private final scope:LNj/G;


# direct methods
.method public constructor <init>(LNj/G;Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;)V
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/authentication/IInterruptHandlerAdaptor;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor;->scope:LNj/G;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor;->outer:Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final getOuter()Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor;->outer:Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getScope()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor;->scope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public handleDialog(Lcom/apple/mediaservices/amskit/bindings/DialogRequest;)Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;
    .locals 4

    .line 1
    const-string v0, "request"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/DialogResultTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/DialogResultTask$Completable;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor;->scope:LNj/G;

    .line 11
    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    new-instance v2, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleDialog$1;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {v2, p0, p1, v0, v3}, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleDialog$1;-><init>(Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor;Lcom/apple/mediaservices/amskit/bindings/DialogRequest;Lcom/apple/mediaservices/amskit/bindings/DialogResultTask$Completable;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v1, v0, v2}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/DialogResultTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;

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

.method public handleOpenUrl(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .locals 4

    .line 1
    const-string v0, "url"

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
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor;->scope:LNj/G;

    .line 11
    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    new-instance v2, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleOpenUrl$1;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {v2, p1, p0, v0, v3}, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleOpenUrl$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/AMSURL;Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor;Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;Lkotlin/coroutines/Continuation;)V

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
