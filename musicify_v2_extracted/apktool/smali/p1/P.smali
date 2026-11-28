.class public final Lp1/P;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lp1/V0;
.implements LNj/G;


# instance fields
.field public final a:Landroid/view/View;

.field public final b:LE1/N;

.field public final c:LNj/G;

.field public final d:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "LO0/l<",
            "Lp1/F0;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/view/View;LE1/N;LNj/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp1/P;->a:Landroid/view/View;

    .line 5
    .line 6
    iput-object p2, p0, Lp1/P;->b:LE1/N;

    .line 7
    .line 8
    iput-object p3, p0, Lp1/P;->c:LNj/G;

    .line 9
    .line 10
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lp1/P;->d:Ljava/util/concurrent/atomic/AtomicReference;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a(Lp1/P0;Lgi/c;)Lfi/a;
    .locals 5

    .line 1
    instance-of v0, p2, Lp1/M;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lp1/M;

    .line 7
    .line 8
    iget v1, v0, Lp1/M;->c:I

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
    iput v1, v0, Lp1/M;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lp1/M;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lp1/M;-><init>(Lp1/P;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lp1/M;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lp1/M;->c:I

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
    iget-object p2, p0, Lp1/P;->d:Ljava/util/concurrent/atomic/AtomicReference;

    .line 52
    .line 53
    new-instance v2, Lp1/N;

    .line 54
    .line 55
    invoke-direct {v2, p1, p0}, Lp1/N;-><init>(Lp1/P0;Lp1/P;)V

    .line 56
    .line 57
    .line 58
    new-instance p1, Lp1/O;

    .line 59
    .line 60
    const/4 v4, 0x0

    .line 61
    invoke-direct {p1, p0, v4}, Lp1/O;-><init>(Lp1/P;Lkotlin/coroutines/Continuation;)V

    .line 62
    .line 63
    .line 64
    iput v3, v0, Lp1/M;->c:I

    .line 65
    .line 66
    new-instance p0, LO0/m;

    .line 67
    .line 68
    invoke-direct {p0, v2, p2, p1, v4}, LO0/m;-><init>(Loi/l;Ljava/util/concurrent/atomic/AtomicReference;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 69
    .line 70
    .line 71
    invoke-static {p0, v0}, LNj/H;->e(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    if-ne p0, v1, :cond_3

    .line 76
    .line 77
    return-object v1

    .line 78
    :cond_3
    :goto_1
    new-instance p0, Lai/h;

    .line 79
    .line 80
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 81
    .line 82
    .line 83
    throw p0
.end method

.method public final getCoroutineContext()Lei/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lp1/P;->c:LNj/G;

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
    iget-object p0, p0, Lp1/P;->a:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method
