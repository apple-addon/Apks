.class public final LO/k;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final a(LO/p;FLO/b;LO/Y;Ljava/lang/Object;LI/l;Lgi/i;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-interface {p3, p4}, LO/Y;->c(Ljava/lang/Object;)F

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    new-instance p4, Lkotlin/jvm/internal/C;

    .line 6
    .line 7
    invoke-direct {p4}, Lkotlin/jvm/internal/C;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LO/p;->j:Lz0/z0;

    .line 11
    .line 12
    invoke-virtual {v0}, Lz0/p1;->a()F

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/4 p0, 0x0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object p0, p0, LO/p;->j:Lz0/z0;

    .line 25
    .line 26
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    :goto_0
    iput p0, p4, Lkotlin/jvm/internal/C;->a:F

    .line 31
    .line 32
    invoke-static {p3}, Ljava/lang/Float;->isNaN(F)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-nez p0, :cond_2

    .line 37
    .line 38
    iget p0, p4, Lkotlin/jvm/internal/C;->a:F

    .line 39
    .line 40
    cmpg-float v0, p0, p3

    .line 41
    .line 42
    if-nez v0, :cond_1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move-object v0, p4

    .line 46
    new-instance p4, LL1/g;

    .line 47
    .line 48
    const/4 v1, 0x1

    .line 49
    invoke-direct {p4, p2, v1, v0}, LL1/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    move p2, p1

    .line 53
    move p1, p3

    .line 54
    move-object p3, p5

    .line 55
    move-object p5, p6

    .line 56
    invoke-static/range {p0 .. p5}, LI/v0;->a(FFFLI/l;Loi/p;Lgi/i;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 61
    .line 62
    if-ne p0, p1, :cond_2

    .line 63
    .line 64
    return-object p0

    .line 65
    :cond_2
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 66
    .line 67
    return-object p0
.end method

.method public static final b(LCk/e0;LO/n$a;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p2, LO/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LO/h;

    .line 7
    .line 8
    iget v1, v0, LO/h;->b:I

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
    iput v1, v0, LO/h;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LO/h;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LO/h;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LO/h;->b:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LO/a; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    :try_start_1
    new-instance p2, LO/i;

    .line 52
    .line 53
    const/4 v2, 0x0

    .line 54
    invoke-direct {p2, p0, p1, v2}, LO/i;-><init>(LCk/e0;LO/n$a;Lkotlin/coroutines/Continuation;)V

    .line 55
    .line 56
    .line 57
    iput v3, v0, LO/h;->b:I

    .line 58
    .line 59
    invoke-static {p2, v0}, LNj/H;->e(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0
    :try_end_1
    .catch LO/a; {:try_start_1 .. :try_end_1} :catch_0

    .line 63
    if-ne p0, v1, :cond_3

    .line 64
    .line 65
    return-object v1

    .line 66
    :catch_0
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 67
    .line 68
    return-object p0
.end method

.method public static c(LO/p;LSb/C4;Lgi/i;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p0}, LO/p;->d()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, LO/p;->d:LI/R0;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const-string p0, "snapAnimationSpec"

    .line 14
    .line 15
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw v1

    .line 19
    :cond_1
    sget-object v0, LO/c;->a:LI/R0;

    .line 20
    .line 21
    :goto_0
    new-instance v2, LO/e;

    .line 22
    .line 23
    invoke-direct {v2, p0, v0, v1}, LO/e;-><init>(LO/p;LI/l;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    sget-object v0, LK/O0;->Default:LK/O0;

    .line 27
    .line 28
    invoke-virtual {p0, p1, v0, v2, p2}, LO/p;->a(Ljava/lang/Object;LK/O0;Loi/r;Lgi/c;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 33
    .line 34
    if-ne p0, p1, :cond_2

    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0
.end method

.method public static final d(LO/p;Ljava/lang/Object;LI/l;LI/y;Lgi/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p4, LO/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, LO/f;

    .line 7
    .line 8
    iget v1, v0, LO/f;->c:I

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
    iput v1, v0, LO/f;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LO/f;

    .line 21
    .line 22
    invoke-direct {v0, p4}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, LO/f;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LO/f;->c:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v4, :cond_1

    .line 36
    .line 37
    iget-object p0, v0, LO/f;->a:Lkotlin/jvm/internal/C;

    .line 38
    .line 39
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    new-instance v8, Lkotlin/jvm/internal/C;

    .line 55
    .line 56
    invoke-direct {v8}, Lkotlin/jvm/internal/C;-><init>()V

    .line 57
    .line 58
    .line 59
    iput v3, v8, Lkotlin/jvm/internal/C;->a:F

    .line 60
    .line 61
    new-instance v5, LO/g;

    .line 62
    .line 63
    const/4 v10, 0x0

    .line 64
    move-object v6, p0

    .line 65
    move-object v7, p2

    .line 66
    move-object v9, p3

    .line 67
    invoke-direct/range {v5 .. v10}, LO/g;-><init>(LO/p;LI/l;Lkotlin/jvm/internal/C;LI/y;Lkotlin/coroutines/Continuation;)V

    .line 68
    .line 69
    .line 70
    iput-object v8, v0, LO/f;->a:Lkotlin/jvm/internal/C;

    .line 71
    .line 72
    iput v4, v0, LO/f;->c:I

    .line 73
    .line 74
    sget-object p0, LK/O0;->Default:LK/O0;

    .line 75
    .line 76
    invoke-virtual {v6, p1, p0, v5, v0}, LO/p;->a(Ljava/lang/Object;LK/O0;Loi/r;Lgi/c;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    if-ne p0, v1, :cond_3

    .line 81
    .line 82
    return-object v1

    .line 83
    :cond_3
    move-object p0, v8

    .line 84
    :goto_1
    iget p0, p0, Lkotlin/jvm/internal/C;->a:F

    .line 85
    .line 86
    sub-float/2addr v3, p0

    .line 87
    new-instance p0, Ljava/lang/Float;

    .line 88
    .line 89
    invoke-direct {p0, v3}, Ljava/lang/Float;-><init>(F)V

    .line 90
    .line 91
    .line 92
    return-object p0
.end method

.method public static e(LO/p;Ljava/lang/Object;LSb/A4$a$a;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p0}, LO/p;->d()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, LO/p;->d:LI/R0;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const-string p0, "snapAnimationSpec"

    .line 14
    .line 15
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw v1

    .line 19
    :cond_1
    sget-object v0, LO/c;->a:LI/R0;

    .line 20
    .line 21
    :goto_0
    invoke-virtual {p0}, LO/p;->d()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_3

    .line 26
    .line 27
    iget-object v2, p0, LO/p;->e:LI/y;

    .line 28
    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_2
    const-string p0, "decayAnimationSpec"

    .line 33
    .line 34
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw v1

    .line 38
    :cond_3
    sget-object v2, LO/c;->b:LI/z;

    .line 39
    .line 40
    :goto_1
    invoke-static {p0, p1, v0, v2, p2}, LO/k;->d(LO/p;Ljava/lang/Object;LI/l;LI/y;Lgi/c;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method
