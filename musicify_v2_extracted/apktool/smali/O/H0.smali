.class public final LO/H0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO/E0;
.implements LO1/c;


# instance fields
.field public final synthetic a:LO1/c;

.field public b:Z

.field public c:Z

.field public final d:LZj/c;


# direct methods
.method public constructor <init>(LO1/c;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO/H0;->a:LO1/c;

    .line 5
    .line 6
    new-instance p1, LZj/c;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p1, v0}, LZj/c;-><init>(Z)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, LO/H0;->d:LZj/c;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final A1(F)F
    .locals 0

    .line 1
    iget-object p0, p0, LO/H0;->a:LO1/c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO1/c;->A1(F)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final B(F)J
    .locals 0

    .line 1
    iget-object p0, p0, LO/H0;->a:LO1/c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO1/c;->B(F)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public final C(J)J
    .locals 0

    .line 1
    iget-object p0, p0, LO/H0;->a:LO1/c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LO1/c;->C(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public final H0(J)F
    .locals 0

    .line 1
    iget-object p0, p0, LO/H0;->a:LO1/c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LO1/c;->H0(J)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final K(J)F
    .locals 0

    .line 1
    iget-object p0, p0, LO/H0;->a:LO1/c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LO1/c;->K(J)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final U(F)J
    .locals 0

    .line 1
    iget-object p0, p0, LO/H0;->a:LO1/c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO1/c;->U(F)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public final U1(J)J
    .locals 0

    .line 1
    iget-object p0, p0, LO/H0;->a:LO1/c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LO1/c;->U1(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public final b()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LO/H0;->c:Z

    .line 3
    .line 4
    iget-object p0, p0, LO/H0;->d:LZj/c;

    .line 5
    .line 6
    invoke-virtual {p0}, LZj/c;->e()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p0, v0}, LZj/c;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final d()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LO/H0;->b:Z

    .line 3
    .line 4
    iget-object p0, p0, LO/H0;->d:LZj/c;

    .line 5
    .line 6
    invoke-virtual {p0}, LZj/c;->e()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p0, v0}, LZj/c;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final f(Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p1, LO/F0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LO/F0;

    .line 7
    .line 8
    iget v1, v0, LO/F0;->c:I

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
    iput v1, v0, LO/F0;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LO/F0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LO/F0;-><init>(LO/H0;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LO/F0;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LO/F0;->c:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iput v3, v0, LO/F0;->c:I

    .line 52
    .line 53
    iget-object p1, p0, LO/H0;->d:LZj/c;

    .line 54
    .line 55
    invoke-virtual {p1, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-ne p1, v1, :cond_3

    .line 60
    .line 61
    return-object v1

    .line 62
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 63
    iput-boolean p1, p0, LO/H0;->b:Z

    .line 64
    .line 65
    iput-boolean p1, p0, LO/H0;->c:Z

    .line 66
    .line 67
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    .line 69
    return-object p0
.end method

.method public final getDensity()F
    .locals 0

    .line 1
    iget-object p0, p0, LO/H0;->a:LO1/c;

    .line 2
    .line 3
    invoke-interface {p0}, LO1/c;->getDensity()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final m0(Lgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p1, LO/G0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LO/G0;

    .line 7
    .line 8
    iget v1, v0, LO/G0;->c:I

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
    iput v1, v0, LO/G0;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LO/G0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LO/G0;-><init>(LO/H0;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LO/G0;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LO/G0;->c:I

    .line 30
    .line 31
    iget-object v3, p0, LO/H0;->d:LZj/c;

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v4, :cond_1

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-boolean p1, p0, LO/H0;->b:Z

    .line 54
    .line 55
    if-nez p1, :cond_4

    .line 56
    .line 57
    iget-boolean p1, p0, LO/H0;->c:Z

    .line 58
    .line 59
    if-nez p1, :cond_4

    .line 60
    .line 61
    iput v4, v0, LO/G0;->c:I

    .line 62
    .line 63
    invoke-virtual {v3, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    if-ne p1, v1, :cond_3

    .line 68
    .line 69
    return-object v1

    .line 70
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 71
    invoke-virtual {v3, p1}, LZj/c;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    :cond_4
    iget-boolean p0, p0, LO/H0;->b:Z

    .line 75
    .line 76
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    return-object p0
.end method

.method public final q1(I)F
    .locals 0

    .line 1
    iget-object p0, p0, LO/H0;->a:LO1/c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO1/c;->q1(I)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final r1(F)F
    .locals 0

    .line 1
    iget-object p0, p0, LO/H0;->a:LO1/c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO1/c;->r1(F)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final x0(F)I
    .locals 0

    .line 1
    iget-object p0, p0, LO/H0;->a:LO1/c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO1/c;->x0(F)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final y1()F
    .locals 0

    .line 1
    iget-object p0, p0, LO/H0;->a:LO1/c;

    .line 2
    .line 3
    invoke-interface {p0}, LO1/c;->y1()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
