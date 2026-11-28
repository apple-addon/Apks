.class public final LO/R0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LCc/a;

.field public static final b:LO/R0$b;

.field public static final c:LO/R0$a;

.field public static final d:LO/R0$c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LCc/a;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, LCc/a;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LO/R0;->a:LCc/a;

    .line 8
    .line 9
    new-instance v0, LO/R0$b;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, LO/R0;->b:LO/R0$b;

    .line 15
    .line 16
    new-instance v0, LO/R0$a;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    sput-object v0, LO/R0;->c:LO/R0$a;

    .line 22
    .line 23
    new-instance v0, LO/R0$c;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 26
    .line 27
    .line 28
    sput-object v0, LO/R0;->d:LO/R0$c;

    .line 29
    .line 30
    return-void
.end method

.method public static final a(LO/m1;JLgi/c;)Ljava/lang/Object;
    .locals 10

    .line 1
    instance-of v0, p3, LO/S0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LO/S0;

    .line 7
    .line 8
    iget v1, v0, LO/S0;->d:I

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
    iput v1, v0, LO/S0;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LO/S0;

    .line 21
    .line 22
    invoke-direct {v0, p3}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LO/S0;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LO/S0;->d:I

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
    iget-object p0, v0, LO/S0;->b:Lkotlin/jvm/internal/C;

    .line 37
    .line 38
    iget-object p1, v0, LO/S0;->a:LO/m1;

    .line 39
    .line 40
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    move-object v8, p0

    .line 44
    move-object p0, p1

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    new-instance v8, Lkotlin/jvm/internal/C;

    .line 58
    .line 59
    invoke-direct {v8}, Lkotlin/jvm/internal/C;-><init>()V

    .line 60
    .line 61
    .line 62
    sget-object p3, LK/O0;->Default:LK/O0;

    .line 63
    .line 64
    new-instance v4, LO/U0;

    .line 65
    .line 66
    const/4 v9, 0x0

    .line 67
    move-object v5, p0

    .line 68
    move-wide v6, p1

    .line 69
    invoke-direct/range {v4 .. v9}, LO/U0;-><init>(LO/m1;JLkotlin/jvm/internal/C;Lkotlin/coroutines/Continuation;)V

    .line 70
    .line 71
    .line 72
    iput-object v5, v0, LO/S0;->a:LO/m1;

    .line 73
    .line 74
    iput-object v8, v0, LO/S0;->b:Lkotlin/jvm/internal/C;

    .line 75
    .line 76
    iput v3, v0, LO/S0;->d:I

    .line 77
    .line 78
    invoke-virtual {v5, p3, v4, v0}, LO/m1;->f(LK/O0;Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    if-ne p0, v1, :cond_3

    .line 83
    .line 84
    return-object v1

    .line 85
    :cond_3
    move-object p0, v5

    .line 86
    :goto_1
    iget p1, v8, Lkotlin/jvm/internal/C;->a:F

    .line 87
    .line 88
    invoke-virtual {p0, p1}, LO/m1;->h(F)J

    .line 89
    .line 90
    .line 91
    move-result-wide p0

    .line 92
    new-instance p2, LU0/c;

    .line 93
    .line 94
    invoke-direct {p2, p0, p1}, LU0/c;-><init>(J)V

    .line 95
    .line 96
    .line 97
    return-object p2
.end method

.method public static b(LO0/i;LO/e1;LO/D0;ZZLQ/k;)LO0/i;
    .locals 6

    .line 1
    new-instance v0, LO/Q0;

    .line 2
    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    move-object v5, p5

    .line 8
    invoke-direct/range {v0 .. v5}, LO/Q0;-><init>(LO/e1;LO/D0;ZZLQ/k;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
