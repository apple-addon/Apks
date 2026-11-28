.class public final LW/h0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:LNj/J0;

.field public b:LI/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/n<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 9

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v1, LI/i1;->a:LI/T0;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    new-instance v0, LI/n;

    .line 12
    .line 13
    iget-object v3, v1, LI/T0;->a:Loi/l;

    .line 14
    .line 15
    invoke-interface {v3, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    check-cast v3, LI/s;

    .line 20
    .line 21
    const-wide/high16 v6, -0x8000000000000000L

    .line 22
    .line 23
    const/4 v8, 0x0

    .line 24
    const-wide/high16 v4, -0x8000000000000000L

    .line 25
    .line 26
    invoke-direct/range {v0 .. v8}, LI/n;-><init>(LI/S0;Ljava/lang/Object;LI/s;JJZ)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, LW/h0;->b:LI/n;

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final a(FLO1/c;LNj/G;)V
    .locals 6

    .line 1
    sget v0, LW/i0;->a:F

    .line 2
    .line 3
    invoke-interface {p2, v0}, LO1/c;->A1(F)F

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    cmpg-float p2, p1, p2

    .line 8
    .line 9
    if-gtz p2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    const/4 v0, 0x0

    .line 17
    if-eqz p2, :cond_1

    .line 18
    .line 19
    invoke-virtual {p2}, LM0/g;->e()Loi/l;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    move-object v1, v0

    .line 25
    :goto_0
    invoke-static {p2}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    :try_start_0
    iget-object v3, p0, LW/h0;->b:LI/n;

    .line 30
    .line 31
    iget-object v3, v3, LI/n;->b:Lz0/C0;

    .line 32
    .line 33
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Ljava/lang/Number;

    .line 38
    .line 39
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    iget-object v4, p0, LW/h0;->a:LNj/J0;

    .line 44
    .line 45
    if-eqz v4, :cond_2

    .line 46
    .line 47
    invoke-virtual {v4, v0}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 48
    .line 49
    .line 50
    :cond_2
    iget-object v4, p0, LW/h0;->b:LI/n;

    .line 51
    .line 52
    iget-boolean v5, v4, LI/n;->f:Z

    .line 53
    .line 54
    if-eqz v5, :cond_3

    .line 55
    .line 56
    sub-float/2addr v3, p1

    .line 57
    const/16 p1, 0x1e

    .line 58
    .line 59
    const/4 v5, 0x0

    .line 60
    invoke-static {v4, v3, v5, p1}, LGj/p;->e(LI/n;FFI)LI/n;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iput-object p1, p0, LW/h0;->b:LI/n;

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :catchall_0
    move-exception p0

    .line 68
    goto :goto_2

    .line 69
    :cond_3
    new-instance v3, LI/n;

    .line 70
    .line 71
    sget-object v4, LI/i1;->a:LI/T0;

    .line 72
    .line 73
    neg-float p1, p1

    .line 74
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    const/16 v5, 0x3c

    .line 79
    .line 80
    invoke-direct {v3, v4, p1, v0, v5}, LI/n;-><init>(LI/S0;Ljava/lang/Object;LI/s;I)V

    .line 81
    .line 82
    .line 83
    iput-object v3, p0, LW/h0;->b:LI/n;

    .line 84
    .line 85
    :goto_1
    new-instance p1, LW/h0$a;

    .line 86
    .line 87
    invoke-direct {p1, p0, v0}, LW/h0$a;-><init>(LW/h0;Lkotlin/coroutines/Continuation;)V

    .line 88
    .line 89
    .line 90
    const/4 v3, 0x3

    .line 91
    invoke-static {p3, v0, v0, p1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    iput-object p1, p0, LW/h0;->a:LNj/J0;

    .line 96
    .line 97
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 98
    .line 99
    invoke-static {p2, v2, v1}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :goto_2
    invoke-static {p2, v2, v1}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 104
    .line 105
    .line 106
    throw p0
.end method
