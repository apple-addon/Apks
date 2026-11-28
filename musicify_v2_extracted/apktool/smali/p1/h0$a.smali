.class public final Lp1/h0$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lp1/V0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp1/h0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lp1/V0;

.field public final synthetic b:Lp1/V0;

.field public final synthetic c:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "LO0/l<",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic d:Lp1/i0;


# direct methods
.method public constructor <init>(Lp1/V0;Ljava/util/concurrent/atomic/AtomicReference;Lp1/i0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp1/V0;",
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "LO0/l<",
            "Lkotlin/Unit;",
            ">;>;",
            "Lp1/i0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp1/h0$a;->b:Lp1/V0;

    .line 5
    .line 6
    iput-object p2, p0, Lp1/h0$a;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    iput-object p3, p0, Lp1/h0$a;->d:Lp1/i0;

    .line 9
    .line 10
    iput-object p1, p0, Lp1/h0$a;->a:Lp1/V0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Lp1/P0;Lgi/c;)Lfi/a;
    .locals 6

    .line 1
    instance-of v0, p2, Lp1/e0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lp1/e0;

    .line 7
    .line 8
    iget v1, v0, Lp1/e0;->c:I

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
    iput v1, v0, Lp1/e0;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lp1/e0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lp1/e0;-><init>(Lp1/h0$a;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lp1/e0;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lp1/e0;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-eq v2, v3, :cond_1

    .line 35
    .line 36
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 37
    .line 38
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 39
    .line 40
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p0

    .line 44
    :cond_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance p2, Lp1/g0;

    .line 52
    .line 53
    iget-object v2, p0, Lp1/h0$a;->b:Lp1/V0;

    .line 54
    .line 55
    iget-object v4, p0, Lp1/h0$a;->d:Lp1/i0;

    .line 56
    .line 57
    const/4 v5, 0x0

    .line 58
    invoke-direct {p2, v4, p1, v2, v5}, Lp1/g0;-><init>(Lp1/i0;Lp1/P0;Lp1/V0;Lkotlin/coroutines/Continuation;)V

    .line 59
    .line 60
    .line 61
    iput v3, v0, Lp1/e0;->c:I

    .line 62
    .line 63
    iget-object p0, p0, Lp1/h0$a;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 64
    .line 65
    new-instance p1, LO0/m;

    .line 66
    .line 67
    sget-object v2, Lp1/f0;->a:Lp1/f0;

    .line 68
    .line 69
    invoke-direct {p1, v2, p0, p2, v5}, LO0/m;-><init>(Loi/l;Ljava/util/concurrent/atomic/AtomicReference;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 70
    .line 71
    .line 72
    invoke-static {p1, v0}, LNj/H;->e(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-ne p0, v1, :cond_3

    .line 77
    .line 78
    return-object v1

    .line 79
    :cond_3
    :goto_1
    new-instance p0, Lai/h;

    .line 80
    .line 81
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 82
    .line 83
    .line 84
    throw p0
.end method

.method public final getCoroutineContext()Lei/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lp1/h0$a;->a:Lp1/V0;

    .line 2
    .line 3
    invoke-interface {p0}, LNj/G;->getCoroutineContext()Lei/e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getView()Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lp1/h0$a;->a:Lp1/V0;

    .line 2
    .line 3
    invoke-interface {p0}, Lp1/U0;->getView()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
