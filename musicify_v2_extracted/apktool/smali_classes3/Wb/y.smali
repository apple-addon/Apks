.class public final LWb/y;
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
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsState$animateTo$2"
    f = "SwipeActionsState.kt"
    l = {
        0x1b5
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LWb/A;

.field public final synthetic d:F

.field public final synthetic e:F


# direct methods
.method public constructor <init>(LWb/A;FFLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LWb/A;",
            "FF",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LWb/y;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LWb/y;->c:LWb/A;

    .line 2
    .line 3
    iput p2, p0, LWb/y;->d:F

    .line 4
    .line 5
    iput p3, p0, LWb/y;->e:F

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
    new-instance v0, LWb/y;

    .line 2
    .line 3
    iget v1, p0, LWb/y;->d:F

    .line 4
    .line 5
    iget v2, p0, LWb/y;->e:F

    .line 6
    .line 7
    iget-object p0, p0, LWb/y;->c:LWb/A;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, LWb/y;-><init>(LWb/A;FFLkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, LWb/y;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, LWb/y;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LWb/y;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LWb/y;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LWb/y;->a:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    iget-object v4, p0, LWb/y;->c:LWb/A;

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-ne v1, v3, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, LWb/y;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, LNj/r0;

    .line 16
    .line 17
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    goto :goto_2

    .line 23
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    .line 27
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p0

    .line 31
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, LWb/y;->b:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p1, LNj/G;

    .line 37
    .line 38
    new-instance v1, LWb/y$a;

    .line 39
    .line 40
    iget v5, p0, LWb/y;->d:F

    .line 41
    .line 42
    iget v6, p0, LWb/y;->e:F

    .line 43
    .line 44
    invoke-direct {v1, v4, v5, v6, v2}, LWb/y$a;-><init>(LWb/A;FFLkotlin/coroutines/Continuation;)V

    .line 45
    .line 46
    .line 47
    const/4 v5, 0x3

    .line 48
    invoke-static {p1, v2, v2, v1, v5}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iput-object p1, v4, LWb/A;->m:LNj/J0;

    .line 53
    .line 54
    :try_start_1
    iput-object p1, p0, LWb/y;->b:Ljava/lang/Object;

    .line 55
    .line 56
    iput v3, p0, LWb/y;->a:I

    .line 57
    .line 58
    invoke-virtual {p1, p0}, LNj/x0;->L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 62
    if-ne p0, v0, :cond_2

    .line 63
    .line 64
    return-object v0

    .line 65
    :cond_2
    move-object p0, p1

    .line 66
    :goto_0
    iget-object p1, v4, LWb/A;->m:LNj/J0;

    .line 67
    .line 68
    if-ne p1, p0, :cond_3

    .line 69
    .line 70
    iput-object v2, v4, LWb/A;->m:LNj/J0;

    .line 71
    .line 72
    :cond_3
    invoke-interface {p0}, LNj/r0;->e0()Z

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    if-nez p0, :cond_4

    .line 77
    .line 78
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    .line 80
    return-object p0

    .line 81
    :cond_4
    new-instance p0, Ljava/util/concurrent/CancellationException;

    .line 82
    .line 83
    const-string p1, "animateTo(): swipe animation interrupted"

    .line 84
    .line 85
    invoke-direct {p0, p1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw p0

    .line 89
    :goto_1
    move-object v7, p1

    .line 90
    move-object p1, p0

    .line 91
    move-object p0, v7

    .line 92
    goto :goto_2

    .line 93
    :catchall_1
    move-exception p0

    .line 94
    goto :goto_1

    .line 95
    :goto_2
    iget-object v0, v4, LWb/A;->m:LNj/J0;

    .line 96
    .line 97
    if-ne v0, p0, :cond_5

    .line 98
    .line 99
    iput-object v2, v4, LWb/A;->m:LNj/J0;

    .line 100
    .line 101
    :cond_5
    throw p1
.end method
