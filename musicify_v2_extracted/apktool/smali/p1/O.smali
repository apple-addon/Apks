.class public final Lp1/O;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Lp1/F0;",
        "Lkotlin/coroutines/Continuation<",
        "*>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$3"
    f = "AndroidPlatformTextInputSession.android.kt"
    l = {
        0xb8
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lp1/P;


# direct methods
.method public constructor <init>(Lp1/P;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp1/P;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lp1/O;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lp1/O;->c:Lp1/P;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance v0, Lp1/O;

    .line 2
    .line 3
    iget-object p0, p0, Lp1/O;->c:Lp1/P;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lp1/O;-><init>(Lp1/P;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lp1/O;->b:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lp1/F0;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lp1/O;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lp1/O;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lp1/O;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lp1/O;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-eq v1, v2, :cond_0

    .line 9
    .line 10
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 11
    .line 12
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 13
    .line 14
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p0

    .line 18
    :cond_0
    iget-object p0, p0, Lp1/O;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Lp1/F0;

    .line 21
    .line 22
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lp1/O;->b:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p1, Lp1/F0;

    .line 32
    .line 33
    iput-object p1, p0, Lp1/O;->b:Ljava/lang/Object;

    .line 34
    .line 35
    iget-object v1, p0, Lp1/O;->c:Lp1/P;

    .line 36
    .line 37
    iput v2, p0, Lp1/O;->a:I

    .line 38
    .line 39
    new-instance v3, LNj/l;

    .line 40
    .line 41
    invoke-static {p0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-direct {v3, v2, p0}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3}, LNj/l;->s()V

    .line 49
    .line 50
    .line 51
    iget-object p0, v1, Lp1/P;->b:LE1/N;

    .line 52
    .line 53
    iget-object v2, p0, LE1/N;->a:LE1/E;

    .line 54
    .line 55
    invoke-interface {v2}, LE1/E;->a()V

    .line 56
    .line 57
    .line 58
    new-instance v4, LE1/X;

    .line 59
    .line 60
    invoke-direct {v4, p0, v2}, LE1/X;-><init>(LE1/N;LE1/E;)V

    .line 61
    .line 62
    .line 63
    iget-object p0, p0, LE1/N;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 64
    .line 65
    invoke-virtual {p0, v4}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    new-instance p0, Lp1/O$a;

    .line 69
    .line 70
    invoke-direct {p0, p1, v1}, Lp1/O$a;-><init>(Lp1/F0;Lp1/P;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v3, p0}, LNj/l;->u(Loi/l;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v3}, LNj/l;->r()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    if-ne p0, v0, :cond_2

    .line 81
    .line 82
    return-object v0

    .line 83
    :cond_2
    :goto_0
    new-instance p0, Lai/h;

    .line 84
    .line 85
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 86
    .line 87
    .line 88
    throw p0
.end method
