.class public final LK/v0;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/D0;


# instance fields
.field public L:LQ/k;

.field public M:LQ/g;


# direct methods
.method public static final r2(LK/v0;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, LK/t0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, LK/t0;

    .line 10
    .line 11
    iget v1, v0, LK/t0;->d:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, LK/t0;->d:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LK/t0;

    .line 24
    .line 25
    invoke-direct {v0, p0, p1}, LK/t0;-><init>(LK/v0;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p1, v0, LK/t0;->b:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, LK/t0;->d:I

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object v0, v0, LK/t0;->a:LQ/g;

    .line 40
    .line 41
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, LK/v0;->M:LQ/g;

    .line 57
    .line 58
    if-nez p1, :cond_4

    .line 59
    .line 60
    new-instance p1, LQ/g;

    .line 61
    .line 62
    invoke-direct {p1}, LQ/g;-><init>()V

    .line 63
    .line 64
    .line 65
    iget-object v2, p0, LK/v0;->L:LQ/k;

    .line 66
    .line 67
    iput-object p1, v0, LK/t0;->a:LQ/g;

    .line 68
    .line 69
    iput v3, v0, LK/t0;->d:I

    .line 70
    .line 71
    invoke-interface {v2, p1, v0}, LQ/k;->b(LQ/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    if-ne v0, v1, :cond_3

    .line 76
    .line 77
    return-object v1

    .line 78
    :cond_3
    move-object v0, p1

    .line 79
    :goto_1
    iput-object v0, p0, LK/v0;->M:LQ/g;

    .line 80
    .line 81
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0
.end method

.method public static final s2(LK/v0;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, LK/u0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, LK/u0;

    .line 10
    .line 11
    iget v1, v0, LK/u0;->c:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, LK/u0;->c:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LK/u0;

    .line 24
    .line 25
    invoke-direct {v0, p0, p1}, LK/u0;-><init>(LK/v0;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p1, v0, LK/u0;->a:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, LK/u0;->c:I

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, LK/v0;->M:LQ/g;

    .line 55
    .line 56
    if-eqz p1, :cond_4

    .line 57
    .line 58
    new-instance v2, LQ/h;

    .line 59
    .line 60
    invoke-direct {v2, p1}, LQ/h;-><init>(LQ/g;)V

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, LK/v0;->L:LQ/k;

    .line 64
    .line 65
    iput v3, v0, LK/u0;->c:I

    .line 66
    .line 67
    invoke-interface {p1, v2, v0}, LQ/k;->b(LQ/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    if-ne p1, v1, :cond_3

    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 75
    iput-object p1, p0, LK/v0;->M:LQ/g;

    .line 76
    .line 77
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0
.end method


# virtual methods
.method public final k2()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LK/v0;->t2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final m1()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LK/v0;->t2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final p0(Li1/o;Li1/p;J)V
    .locals 0

    .line 1
    sget-object p3, Li1/p;->Main:Li1/p;

    .line 2
    .line 3
    if-ne p2, p3, :cond_1

    .line 4
    .line 5
    iget p1, p1, Li1/o;->f:I

    .line 6
    .line 7
    const/4 p2, 0x4

    .line 8
    const/4 p3, 0x3

    .line 9
    const/4 p4, 0x0

    .line 10
    if-ne p1, p2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    new-instance p2, LK/v0$a;

    .line 17
    .line 18
    invoke-direct {p2, p0, p4}, LK/v0$a;-><init>(LK/v0;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p1, p4, p4, p2, p3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    const/4 p2, 0x5

    .line 26
    if-ne p1, p2, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance p2, LK/v0$b;

    .line 33
    .line 34
    invoke-direct {p2, p0, p4}, LK/v0$b;-><init>(LK/v0;Lkotlin/coroutines/Continuation;)V

    .line 35
    .line 36
    .line 37
    invoke-static {p1, p4, p4, p2, p3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void
.end method

.method public final t2()V
    .locals 2

    .line 1
    iget-object v0, p0, LK/v0;->M:LQ/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, LQ/h;

    .line 6
    .line 7
    invoke-direct {v1, v0}, LQ/h;-><init>(LQ/g;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LK/v0;->L:LQ/k;

    .line 11
    .line 12
    invoke-interface {v0, v1}, LQ/k;->a(LQ/j;)Z

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, LK/v0;->M:LQ/g;

    .line 17
    .line 18
    :cond_0
    return-void
.end method
