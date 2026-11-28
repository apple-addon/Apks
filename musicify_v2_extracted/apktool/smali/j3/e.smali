.class public final Lj3/e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "Ljava/lang/Object;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.glance.session.IdleEventBroadcastReceiverKt$observeIdleEvents$2"
    f = "IdleEventBroadcastReceiver.kt"
    l = {
        0x51
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Landroid/content/Context;

.field public final synthetic d:Landroidx/glance/session/SessionWorker$d$b;

.field public final synthetic e:Landroidx/glance/session/SessionWorker$d$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/glance/session/SessionWorker$d$b;Landroidx/glance/session/SessionWorker$d$a;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lj3/e;->c:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lj3/e;->d:Landroidx/glance/session/SessionWorker$d$b;

    .line 4
    .line 5
    iput-object p3, p0, Lj3/e;->e:Landroidx/glance/session/SessionWorker$d$a;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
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
    new-instance v0, Lj3/e;

    .line 2
    .line 3
    iget-object v1, p0, Lj3/e;->d:Landroidx/glance/session/SessionWorker$d$b;

    .line 4
    .line 5
    iget-object v2, p0, Lj3/e;->e:Landroidx/glance/session/SessionWorker$d$a;

    .line 6
    .line 7
    iget-object p0, p0, Lj3/e;->c:Landroid/content/Context;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, Lj3/e;-><init>(Landroid/content/Context;Landroidx/glance/session/SessionWorker$d$b;Landroidx/glance/session/SessionWorker$d$a;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lj3/e;->b:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lj3/e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lj3/e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lj3/e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lj3/e;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, p0, Lj3/e;->c:Landroid/content/Context;

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lj3/e;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Lj3/d;

    .line 15
    .line 16
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lj3/e;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p1, LNj/G;

    .line 36
    .line 37
    new-instance v1, Lj3/d;

    .line 38
    .line 39
    new-instance v4, Lcom/apple/android/music/profiles/E;

    .line 40
    .line 41
    iget-object v5, p0, Lj3/e;->e:Landroidx/glance/session/SessionWorker$d$a;

    .line 42
    .line 43
    const/4 v6, 0x1

    .line 44
    invoke-direct {v4, p1, v6, v5}, Lcom/apple/android/music/profiles/E;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-direct {v1, v4}, Lj3/d;-><init>(Lcom/apple/android/music/profiles/E;)V

    .line 48
    .line 49
    .line 50
    sget-object p1, Lj3/d;->c:Landroid/content/IntentFilter;

    .line 51
    .line 52
    invoke-virtual {v3, v1, p1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 53
    .line 54
    .line 55
    :try_start_1
    invoke-virtual {v1, v3}, Lj3/d;->a(Landroid/content/Context;)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lj3/e;->d:Landroidx/glance/session/SessionWorker$d$b;

    .line 59
    .line 60
    iput-object v1, p0, Lj3/e;->b:Ljava/lang/Object;

    .line 61
    .line 62
    iput v2, p0, Lj3/e;->a:I

    .line 63
    .line 64
    invoke-virtual {p1, p0}, Landroidx/glance/session/SessionWorker$d$b;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 68
    if-ne p1, v0, :cond_2

    .line 69
    .line 70
    return-object v0

    .line 71
    :cond_2
    move-object p0, v1

    .line 72
    :goto_0
    invoke-virtual {v3, p0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 73
    .line 74
    .line 75
    return-object p1

    .line 76
    :catchall_1
    move-exception p1

    .line 77
    move-object p0, v1

    .line 78
    :goto_1
    invoke-virtual {v3, p0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 79
    .line 80
    .line 81
    throw p1
.end method
