.class public final Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt;->launchWithCancellationListener(Loi/l;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-TT;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amskit.utils.AsyncUtilsKt$launchWithCancellationListener$2"
    f = "AsyncUtils.kt"
    l = {
        0x21
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0006\u0008\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n"
    }
    d2 = {
        "T",
        "LNj/G;",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $nonCancellableTask:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $onCancel:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/util/concurrent/CancellationException;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private synthetic L$0:Ljava/lang/Object;

.field label:I


# direct methods
.method public constructor <init>(Loi/l;Loi/l;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/util/concurrent/CancellationException;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2;->$nonCancellableTask:Loi/l;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2;->$onCancel:Loi/l;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lkotlin/jvm/internal/l;->l()V

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    throw p0
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2;->label:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    if-ne v1, v2, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2;->L$0:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, LNj/r0;

    .line 14
    .line 15
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2;->L$0:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p1, LNj/G;

    .line 35
    .line 36
    :try_start_1
    sget-object v1, LNj/I;->UNDISPATCHED:LNj/I;

    .line 37
    .line 38
    new-instance v4, Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2$1;

    .line 39
    .line 40
    iget-object v5, p0, Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2;->$onCancel:Loi/l;

    .line 41
    .line 42
    invoke-direct {v4, v5, v3}, Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2$1;-><init>(Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p1, v3, v1, v4, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 46
    .line 47
    .line 48
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 49
    :try_start_2
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2;->$nonCancellableTask:Loi/l;

    .line 50
    .line 51
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2;->L$0:Ljava/lang/Object;

    .line 52
    .line 53
    iput v2, p0, Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2;->label:I

    .line 54
    .line 55
    invoke-interface {v1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 59
    if-ne p0, v0, :cond_2

    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_2
    move-object v6, p1

    .line 63
    move-object p1, p0

    .line 64
    move-object p0, v6

    .line 65
    :goto_0
    if-nez p0, :cond_3

    .line 66
    .line 67
    return-object p1

    .line 68
    :cond_3
    new-instance p0, Ljava/util/concurrent/CancellationException;

    .line 69
    .line 70
    invoke-static {}, Lkotlin/jvm/internal/l;->l()V

    .line 71
    .line 72
    .line 73
    throw v3

    .line 74
    :catchall_1
    move-exception p0

    .line 75
    move-object v6, p1

    .line 76
    move-object p1, p0

    .line 77
    move-object p0, v6

    .line 78
    goto :goto_1

    .line 79
    :catchall_2
    move-exception p1

    .line 80
    move-object p0, v3

    .line 81
    :goto_1
    if-eqz p0, :cond_4

    .line 82
    .line 83
    new-instance p0, Ljava/util/concurrent/CancellationException;

    .line 84
    .line 85
    invoke-static {}, Lkotlin/jvm/internal/l;->l()V

    .line 86
    .line 87
    .line 88
    throw v3

    .line 89
    :cond_4
    throw p1
.end method

.method public final invokeSuspend$$forInline(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2;->L$0:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, LNj/G;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :try_start_0
    sget-object v1, LNj/I;->UNDISPATCHED:LNj/I;

    .line 7
    .line 8
    new-instance v2, Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2$1;

    .line 9
    .line 10
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2;->$onCancel:Loi/l;

    .line 11
    .line 12
    invoke-direct {v2, v3, v0}, Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2$1;-><init>(Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-static {p1, v0, v1, v2, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 17
    .line 18
    .line 19
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 20
    :try_start_1
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2;->$nonCancellableTask:Loi/l;

    .line 21
    .line 22
    invoke-interface {v1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    .line 24
    .line 25
    new-instance p0, Ljava/util/concurrent/CancellationException;

    .line 26
    .line 27
    invoke-static {}, Lkotlin/jvm/internal/l;->l()V

    .line 28
    .line 29
    .line 30
    throw v0

    .line 31
    :catchall_0
    move-exception p0

    .line 32
    goto :goto_0

    .line 33
    :catchall_1
    move-exception p0

    .line 34
    move-object p1, v0

    .line 35
    :goto_0
    if-eqz p1, :cond_0

    .line 36
    .line 37
    new-instance p0, Ljava/util/concurrent/CancellationException;

    .line 38
    .line 39
    invoke-static {}, Lkotlin/jvm/internal/l;->l()V

    .line 40
    .line 41
    .line 42
    throw v0

    .line 43
    :cond_0
    throw p0
.end method
