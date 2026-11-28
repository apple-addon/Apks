.class public final Lcom/apple/mediaservices/amsuikit/pageview/PageViewStateKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u001a;\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0003\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\u000cH\u0081@\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\"\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015*$\u0008\u0000\u0010\u0018\"\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00060\u00162\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00060\u0016\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;",
        "dialogRequest",
        "",
        "allowDismiss",
        "enableBackButton",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
        "",
        "onClose",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;",
        "createUIDialog",
        "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;ZZLoi/l;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
        "Landroid/app/Activity;",
        "awaitActivity",
        "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "TAG",
        "Ljava/lang/String;",
        "LHj/a;",
        "ACTIVITY_CONTEXT_TIMEOUT",
        "J",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
        "PageViewModalState",
        "AMSUIKit_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final ACTIVITY_CONTEXT_TIMEOUT:J

.field private static final TAG:Ljava/lang/String; = "PageViewState"


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, LHj/a;->d:I

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    sget-object v1, LHj/c;->SECONDS:LHj/c;

    .line 5
    .line 6
    invoke-static {v0, v1}, LGj/a;->u(ILHj/c;)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    sput-wide v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStateKt;->ACTIVITY_CONTEXT_TIMEOUT:J

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic a(Ljava/util/concurrent/atomic/AtomicBoolean;Loi/l;Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lcom/apple/mediaservices/amskit/bindings/Expected;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStateKt;->createUIDialog$lambda$2(Ljava/util/concurrent/atomic/AtomicBoolean;Loi/l;Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lcom/apple/mediaservices/amskit/bindings/Expected;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$awaitActivity$liveActivity(Ljava/lang/ref/WeakReference;)Landroid/app/Activity;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStateKt;->awaitActivity$liveActivity(Ljava/lang/ref/WeakReference;)Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$createUIDialog(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;ZZLoi/l;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStateKt;->createUIDialog(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;ZZLoi/l;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final awaitActivity(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroid/app/Activity;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getPageViewContext$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->getActivityContextHint()LQj/j0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/ref/WeakReference;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStateKt;->awaitActivity$liveActivity(Ljava/lang/ref/WeakReference;)Landroid/app/Activity;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    sget-wide v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStateKt;->ACTIVITY_CONTEXT_TIMEOUT:J

    .line 22
    .line 23
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStateKt$awaitActivity$2;

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-direct {v2, p0, v3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStateKt$awaitActivity$2;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0, v1}, LNj/S;->e(J)J

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    invoke-static {v0, v1, v2, p1}, LNj/S0;->d(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :cond_0
    return-object v0
.end method

.method private static final awaitActivity$liveActivity(Ljava/lang/ref/WeakReference;)Landroid/app/Activity;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;)",
            "Landroid/app/Activity;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroid/content/Context;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p0, :cond_1

    .line 9
    .line 10
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/utils/ContextUtilsKt;->findActivity(Landroid/content/Context;)Landroid/app/Activity;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    return-object p0

    .line 30
    :cond_1
    :goto_0
    return-object v0
.end method

.method public static synthetic b(Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$DialogResult;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStateKt;->createUIDialog$lambda$2$lambda$0(Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$DialogResult;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final createUIDialog(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;ZZLoi/l;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;",
            "ZZ",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;

    .line 8
    .line 9
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/r;

    .line 10
    .line 11
    invoke-direct {v2, v0, p3, p0}, Lcom/apple/mediaservices/amsuikit/pageview/r;-><init>(Ljava/util/concurrent/atomic/AtomicBoolean;Loi/l;Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v1, p0, p1, p2, v2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;-><init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;ZZLoi/l;)V

    .line 15
    .line 16
    .line 17
    return-object v1
.end method

.method private static final createUIDialog$lambda$2(Ljava/util/concurrent/atomic/AtomicBoolean;Loi/l;Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lcom/apple/mediaservices/amskit/bindings/Expected;)Lkotlin/Unit;
    .locals 2

    .line 1
    const-string v0, "dialogResult"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance p0, LK/Z0;

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    invoke-direct {p0, v0}, LK/Z0;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-static {p3, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    instance-of p3, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 27
    .line 28
    if-eqz p3, :cond_1

    .line 29
    .line 30
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    instance-of p3, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 38
    .line 39
    if-eqz p3, :cond_2

    .line 40
    .line 41
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 44
    .line 45
    .line 46
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$Error;

    .line 47
    .line 48
    new-instance p3, Ljava/lang/IllegalArgumentException;

    .line 49
    .line 50
    new-instance v0, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    const-string v1, "Dialog closed without valid action:  "

    .line 53
    .line 54
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-direct {p3, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-direct {p0, p3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$Error;-><init>(Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    :goto_0
    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;

    .line 71
    .line 72
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object p0

    .line 78
    :cond_2
    new-instance p0, Lai/n;

    .line 79
    .line 80
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 81
    .line 82
    .line 83
    throw p0
.end method

.method private static final createUIDialog$lambda$2$lambda$0(Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$DialogResult;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$DialogResult;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$DialogResult;-><init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
