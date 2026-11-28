.class public final LO/V0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lh1/a;


# instance fields
.field public final a:LO/m1;

.field public b:Z


# direct methods
.method public constructor <init>(LO/m1;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO/V0;->a:LO/m1;

    .line 5
    .line 6
    iput-boolean p2, p0, LO/V0;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final w0(IJJ)J
    .locals 0

    .line 1
    iget-boolean p1, p0, LO/V0;->b:Z

    .line 2
    .line 3
    const-wide/16 p2, 0x0

    .line 4
    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    iget-object p0, p0, LO/V0;->a:LO/m1;

    .line 8
    .line 9
    iget-object p1, p0, LO/m1;->a:LO/e1;

    .line 10
    .line 11
    invoke-interface {p1}, LO/e1;->b()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    return-wide p2

    .line 18
    :cond_0
    iget-object p1, p0, LO/m1;->a:LO/e1;

    .line 19
    .line 20
    invoke-virtual {p0, p4, p5}, LO/m1;->g(J)F

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    invoke-virtual {p0, p2}, LO/m1;->d(F)F

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    invoke-interface {p1, p2}, LO/e1;->e(F)F

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    invoke-virtual {p0, p1}, LO/m1;->d(F)F

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    invoke-virtual {p0, p1}, LO/m1;->h(F)J

    .line 37
    .line 38
    .line 39
    move-result-wide p0

    .line 40
    return-wide p0

    .line 41
    :cond_1
    return-wide p2
.end method

.method public final z(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LO1/s;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of p1, p5, LO/V0$a;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    move-object p1, p5

    .line 6
    check-cast p1, LO/V0$a;

    .line 7
    .line 8
    iget p2, p1, LO/V0$a;->d:I

    .line 9
    .line 10
    const/high16 v0, -0x80000000

    .line 11
    .line 12
    and-int v1, p2, v0

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    sub-int/2addr p2, v0

    .line 17
    iput p2, p1, LO/V0$a;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p1, LO/V0$a;

    .line 21
    .line 22
    check-cast p5, Lgi/c;

    .line 23
    .line 24
    invoke-direct {p1, p0, p5}, LO/V0$a;-><init>(LO/V0;Lgi/c;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p2, p1, LO/V0$a;->b:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object p5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v0, p1, LO/V0$a;->d:I

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    if-ne v0, v1, :cond_1

    .line 37
    .line 38
    iget-wide p3, p1, LO/V0$a;->a:J

    .line 39
    .line 40
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-boolean p2, p0, LO/V0;->b:Z

    .line 56
    .line 57
    const-wide/16 v2, 0x0

    .line 58
    .line 59
    if-eqz p2, :cond_5

    .line 60
    .line 61
    iget-object p0, p0, LO/V0;->a:LO/m1;

    .line 62
    .line 63
    iget-boolean p2, p0, LO/m1;->i:Z

    .line 64
    .line 65
    if-eqz p2, :cond_3

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_3
    iput-wide p3, p1, LO/V0$a;->a:J

    .line 69
    .line 70
    iput v1, p1, LO/V0$a;->d:I

    .line 71
    .line 72
    invoke-virtual {p0, p3, p4, p1}, LO/m1;->a(JLgi/c;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    if-ne p2, p5, :cond_4

    .line 77
    .line 78
    return-object p5

    .line 79
    :cond_4
    :goto_1
    check-cast p2, LO1/s;

    .line 80
    .line 81
    iget-wide v2, p2, LO1/s;->a:J

    .line 82
    .line 83
    :goto_2
    invoke-static {p3, p4, v2, v3}, LO1/s;->d(JJ)J

    .line 84
    .line 85
    .line 86
    move-result-wide v2

    .line 87
    :cond_5
    new-instance p0, LO1/s;

    .line 88
    .line 89
    invoke-direct {p0, v2, v3}, LO1/s;-><init>(J)V

    .line 90
    .line 91
    .line 92
    return-object p0
.end method
