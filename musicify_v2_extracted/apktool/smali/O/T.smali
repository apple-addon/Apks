.class public abstract LO/T;
.super Lo1/m;
.source "MusicApp"

# interfaces
.implements Lo1/D0;
.implements Lf1/d;
.implements Lo1/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO/T$a;
    }
.end annotation


# instance fields
.field public Q:LO/D0;

.field public T:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "Li1/I;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public U:Z

.field public V:LQ/k;

.field public W:LPj/c;

.field public X:LQ/b;

.field public Y:Z

.field public Z:Z

.field public a0:LO/E$a;

.field public b0:LO/E$d;

.field public c0:LO/E$c;

.field public d0:LO/E$b;

.field public e0:LO/E;

.field public f0:LWi/v;

.field public g0:J

.field public h0:LO/x1;

.field public i0:LO/j0;

.field public j0:J


# direct methods
.method public constructor <init>(Loi/l;ZLQ/k;LO/D0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Li1/I;",
            "Ljava/lang/Boolean;",
            ">;Z",
            "LQ/k;",
            "LO/D0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lo1/m;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, LO/T;->Q:LO/D0;

    .line 5
    .line 6
    iput-object p1, p0, LO/T;->T:Loi/l;

    .line 7
    .line 8
    iput-boolean p2, p0, LO/T;->U:Z

    .line 9
    .line 10
    iput-object p3, p0, LO/T;->V:LQ/k;

    .line 11
    .line 12
    const-wide p1, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    iput-wide p1, p0, LO/T;->g0:J

    .line 18
    .line 19
    const-wide/16 p1, 0x0

    .line 20
    .line 21
    iput-wide p1, p0, LO/T;->j0:J

    .line 22
    .line 23
    return-void
.end method

.method public static B2(LO/T;Li1/x;JJI)V
    .locals 3

    .line 1
    and-int/lit8 p6, p6, 0x4

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    const-wide/16 p4, 0x0

    .line 6
    .line 7
    :cond_0
    iget-object p6, p0, LO/T;->c0:LO/E$c;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    if-nez p6, :cond_1

    .line 11
    .line 12
    new-instance p6, LO/E$c;

    .line 13
    .line 14
    invoke-direct {p6}, LO/E;-><init>()V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    iput-object v1, p6, LO/E$c;->a:Li1/x;

    .line 19
    .line 20
    const-wide v1, 0x7fffffffffffffffL

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    iput-wide v1, p6, LO/E$c;->b:J

    .line 26
    .line 27
    iput-boolean v0, p6, LO/E$c;->c:Z

    .line 28
    .line 29
    iput-object p6, p0, LO/T;->c0:LO/E$c;

    .line 30
    .line 31
    :cond_1
    iput-object p1, p6, LO/E$c;->a:Li1/x;

    .line 32
    .line 33
    iput-wide p2, p6, LO/E$c;->b:J

    .line 34
    .line 35
    iget-object p1, p0, LO/T;->h0:LO/x1;

    .line 36
    .line 37
    if-nez p1, :cond_2

    .line 38
    .line 39
    new-instance p1, LO/x1;

    .line 40
    .line 41
    iget-object p2, p0, LO/T;->Q:LO/D0;

    .line 42
    .line 43
    invoke-direct {p1, p2}, LO/x1;-><init>(LO/D0;)V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, LO/T;->h0:LO/x1;

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    iget-object p2, p0, LO/T;->Q:LO/D0;

    .line 50
    .line 51
    iput-object p2, p1, LO/x1;->a:LO/D0;

    .line 52
    .line 53
    iput-wide p4, p1, LO/x1;->b:J

    .line 54
    .line 55
    :goto_0
    iput-boolean v0, p6, LO/E$c;->c:Z

    .line 56
    .line 57
    iput-object p6, p0, LO/T;->e0:LO/E;

    .line 58
    .line 59
    return-void
.end method

.method public static final u2(LO/T;Lgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, LO/U;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, LO/U;

    .line 10
    .line 11
    iget v1, v0, LO/U;->c:I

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
    iput v1, v0, LO/U;->c:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LO/U;

    .line 24
    .line 25
    invoke-direct {v0, p0, p1}, LO/U;-><init>(LO/T;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p1, v0, LO/U;->a:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, LO/U;->c:I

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
    iget-object p1, p0, LO/T;->X:LQ/b;

    .line 55
    .line 56
    if-eqz p1, :cond_4

    .line 57
    .line 58
    iget-object v2, p0, LO/T;->V:LQ/k;

    .line 59
    .line 60
    if-eqz v2, :cond_3

    .line 61
    .line 62
    new-instance v4, LQ/a;

    .line 63
    .line 64
    invoke-direct {v4, p1}, LQ/a;-><init>(LQ/b;)V

    .line 65
    .line 66
    .line 67
    iput v3, v0, LO/U;->c:I

    .line 68
    .line 69
    invoke-interface {v2, v4, v0}, LQ/k;->b(LQ/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-ne p1, v1, :cond_3

    .line 74
    .line 75
    return-object v1

    .line 76
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 77
    iput-object p1, p0, LO/T;->X:LQ/b;

    .line 78
    .line 79
    :cond_4
    new-instance p1, LO/F$d;

    .line 80
    .line 81
    const-wide/16 v0, 0x0

    .line 82
    .line 83
    const/4 v2, 0x0

    .line 84
    invoke-direct {p1, v0, v1, v2}, LO/F$d;-><init>(JZ)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, p1}, LO/T;->E2(LO/F$d;)V

    .line 88
    .line 89
    .line 90
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    return-object p0
.end method

.method public static final v2(LO/T;LO/F$c;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p2, LO/V;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p2

    .line 9
    check-cast v0, LO/V;

    .line 10
    .line 11
    iget v1, v0, LO/V;->e:I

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
    iput v1, v0, LO/V;->e:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LO/V;

    .line 24
    .line 25
    invoke-direct {v0, p0, p2}, LO/V;-><init>(LO/T;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p2, v0, LO/V;->c:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, LO/V;->e:I

    .line 33
    .line 34
    const/4 v3, 0x2

    .line 35
    const/4 v4, 0x1

    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    if-eq v2, v4, :cond_2

    .line 39
    .line 40
    if-ne v2, v3, :cond_1

    .line 41
    .line 42
    iget-object p1, v0, LO/V;->b:LQ/b;

    .line 43
    .line 44
    iget-object v0, v0, LO/V;->a:LO/F$c;

    .line 45
    .line 46
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p0

    .line 58
    :cond_2
    iget-object p1, v0, LO/V;->a:LO/F$c;

    .line 59
    .line 60
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object p2, p0, LO/T;->X:LQ/b;

    .line 68
    .line 69
    if-eqz p2, :cond_4

    .line 70
    .line 71
    iget-object v2, p0, LO/T;->V:LQ/k;

    .line 72
    .line 73
    if-eqz v2, :cond_4

    .line 74
    .line 75
    new-instance v5, LQ/a;

    .line 76
    .line 77
    invoke-direct {v5, p2}, LQ/a;-><init>(LQ/b;)V

    .line 78
    .line 79
    .line 80
    iput-object p1, v0, LO/V;->a:LO/F$c;

    .line 81
    .line 82
    iput v4, v0, LO/V;->e:I

    .line 83
    .line 84
    invoke-interface {v2, v5, v0}, LQ/k;->b(LQ/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    if-ne p2, v1, :cond_4

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_4
    :goto_1
    new-instance p2, LQ/b;

    .line 92
    .line 93
    invoke-direct {p2}, LQ/b;-><init>()V

    .line 94
    .line 95
    .line 96
    iget-object v2, p0, LO/T;->V:LQ/k;

    .line 97
    .line 98
    if-eqz v2, :cond_6

    .line 99
    .line 100
    iput-object p1, v0, LO/V;->a:LO/F$c;

    .line 101
    .line 102
    iput-object p2, v0, LO/V;->b:LQ/b;

    .line 103
    .line 104
    iput v3, v0, LO/V;->e:I

    .line 105
    .line 106
    invoke-interface {v2, p2, v0}, LQ/k;->b(LQ/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    if-ne v0, v1, :cond_5

    .line 111
    .line 112
    :goto_2
    return-object v1

    .line 113
    :cond_5
    move-object v0, p1

    .line 114
    move-object p1, p2

    .line 115
    :goto_3
    move-object p2, p1

    .line 116
    move-object p1, v0

    .line 117
    :cond_6
    iput-object p2, p0, LO/T;->X:LQ/b;

    .line 118
    .line 119
    iget-wide p1, p1, LO/F$c;->a:J

    .line 120
    .line 121
    invoke-virtual {p0, p1, p2}, LO/T;->D2(J)V

    .line 122
    .line 123
    .line 124
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0
.end method

.method public static final w2(LO/T;LO/F$d;Lgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p2, LO/W;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p2

    .line 9
    check-cast v0, LO/W;

    .line 10
    .line 11
    iget v1, v0, LO/W;->d:I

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
    iput v1, v0, LO/W;->d:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LO/W;

    .line 24
    .line 25
    invoke-direct {v0, p0, p2}, LO/W;-><init>(LO/T;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p2, v0, LO/W;->b:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, LO/W;->d:I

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
    iget-object p1, v0, LO/W;->a:LO/F$d;

    .line 40
    .line 41
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object p2, p0, LO/T;->X:LQ/b;

    .line 57
    .line 58
    if-eqz p2, :cond_4

    .line 59
    .line 60
    iget-object v2, p0, LO/T;->V:LQ/k;

    .line 61
    .line 62
    if-eqz v2, :cond_3

    .line 63
    .line 64
    new-instance v4, LQ/c;

    .line 65
    .line 66
    invoke-direct {v4, p2}, LQ/c;-><init>(LQ/b;)V

    .line 67
    .line 68
    .line 69
    iput-object p1, v0, LO/W;->a:LO/F$d;

    .line 70
    .line 71
    iput v3, v0, LO/W;->d:I

    .line 72
    .line 73
    invoke-interface {v2, v4, v0}, LQ/k;->b(LQ/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    if-ne p2, v1, :cond_3

    .line 78
    .line 79
    return-object v1

    .line 80
    :cond_3
    :goto_1
    const/4 p2, 0x0

    .line 81
    iput-object p2, p0, LO/T;->X:LQ/b;

    .line 82
    .line 83
    :cond_4
    invoke-virtual {p0, p1}, LO/T;->E2(LO/F$d;)V

    .line 84
    .line 85
    .line 86
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    .line 88
    return-object p0
.end method


# virtual methods
.method public final A2(Li1/x;JLO/x1;)V
    .locals 3

    .line 1
    iget-object v0, p0, LO/T;->d0:LO/E$b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LO/E$b;

    .line 6
    .line 7
    invoke-direct {v0}, LO/E;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iput-object v1, v0, LO/E$b;->a:Li1/x;

    .line 12
    .line 13
    const-wide v1, 0x7fffffffffffffffL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    iput-wide v1, v0, LO/E$b;->b:J

    .line 19
    .line 20
    iput-object v0, p0, LO/T;->d0:LO/E$b;

    .line 21
    .line 22
    :cond_0
    iput-object p1, v0, LO/E$b;->a:Li1/x;

    .line 23
    .line 24
    iput-wide p2, v0, LO/E$b;->b:J

    .line 25
    .line 26
    const-wide/16 p1, 0x0

    .line 27
    .line 28
    iput-wide p1, p4, LO/x1;->b:J

    .line 29
    .line 30
    iput-object v0, p0, LO/T;->e0:LO/E;

    .line 31
    .line 32
    return-void
.end method

.method public final C1()V
    .locals 2

    .line 1
    iget-object p0, p0, LO/T;->i0:LO/j0;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, LO/j0;->a()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LO/j0;->a:LO/T;

    .line 9
    .line 10
    iget-boolean v1, v0, LO/T;->Y:Z

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    sget-object v1, LO/F$a;->a:LO/F$a;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, LO/T;->C2(LO/F;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    iput-object v0, p0, LO/j0;->g:LWi/v;

    .line 21
    .line 22
    iget-object p0, p0, LO/j0;->k:LO/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput v0, p0, LO/C0;->a:I

    .line 26
    .line 27
    iget-object p0, p0, LO/C0;->b:Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-void
.end method

.method public final C2(LO/F;)V
    .locals 1

    .line 1
    instance-of v0, p1, LO/F$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, LO/T;->Y:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, LO/T;->Y:Z

    .line 11
    .line 12
    invoke-virtual {p0}, LO/T;->K2()V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, LO/T;->F2()LPj/h;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p0, p1}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public abstract D2(J)V
.end method

.method public abstract E2(LO/F$d;)V
.end method

.method public final F2()LPj/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LPj/h<",
            "LO/F;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LO/T;->W:LPj/c;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "Events channel not initialized."

    .line 9
    .line 10
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
.end method

.method public final G2()LWi/v;
    .locals 1

    .line 1
    iget-object p0, p0, LO/T;->f0:LWi/v;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "Velocity Tracker not initialized."

    .line 9
    .line 10
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
.end method

.method public final H2(Li1/x;J)V
    .locals 6

    .line 1
    iget-object v0, p0, LO0/i$c;->a:LO0/i$c;

    .line 2
    .line 3
    invoke-static {v0}, Lo1/k;->f(Lo1/j;)Lo1/d0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2}, Lo1/d0;->y(J)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    iget-wide v2, p0, LO/T;->g0:J

    .line 14
    .line 15
    const-wide v4, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    invoke-static {v2, v3, v4, v5}, LU0/c;->b(JJ)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_0

    .line 25
    .line 26
    iget-wide v2, p0, LO/T;->g0:J

    .line 27
    .line 28
    invoke-static {v0, v1, v2, v3}, LU0/c;->b(JJ)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-nez v2, :cond_0

    .line 33
    .line 34
    iget-wide v2, p0, LO/T;->g0:J

    .line 35
    .line 36
    invoke-static {v0, v1, v2, v3}, LU0/c;->e(JJ)J

    .line 37
    .line 38
    .line 39
    move-result-wide v2

    .line 40
    iget-wide v4, p0, LO/T;->j0:J

    .line 41
    .line 42
    invoke-static {v4, v5, v2, v3}, LU0/c;->f(JJ)J

    .line 43
    .line 44
    .line 45
    move-result-wide v2

    .line 46
    iput-wide v2, p0, LO/T;->j0:J

    .line 47
    .line 48
    :cond_0
    iput-wide v0, p0, LO/T;->g0:J

    .line 49
    .line 50
    invoke-virtual {p0}, LO/T;->G2()LWi/v;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iget-wide v1, p0, LO/T;->j0:J

    .line 55
    .line 56
    invoke-static {v0, p1, v1, v2}, Lcom/apple/android/music/library3/librarypin/p;->c(LWi/v;Li1/x;J)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, LO/T;->F2()LPj/h;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    new-instance p1, LO/F$b;

    .line 64
    .line 65
    const/4 v0, 0x0

    .line 66
    invoke-direct {p1, p2, p3, v0}, LO/F$b;-><init>(JZ)V

    .line 67
    .line 68
    .line 69
    invoke-interface {p0, p1}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public final I2(Li1/x;Li1/x;J)V
    .locals 5

    .line 1
    iget-object v0, p0, LO/T;->f0:LWi/v;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LWi/v;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1}, LWi/v;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LO/T;->f0:LWi/v;

    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0}, LO/T;->G2()LWi/v;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-wide/16 v1, 0x0

    .line 18
    .line 19
    invoke-static {v0, p1, v1, v2}, Lcom/apple/android/music/library3/librarypin/p;->c(LWi/v;Li1/x;J)V

    .line 20
    .line 21
    .line 22
    iget-wide v3, p2, Li1/x;->c:J

    .line 23
    .line 24
    invoke-static {v3, v4, p3, p4}, LU0/c;->e(JJ)J

    .line 25
    .line 26
    .line 27
    move-result-wide p2

    .line 28
    iput-wide v1, p0, LO/T;->j0:J

    .line 29
    .line 30
    iget-object p4, p0, LO/T;->T:Loi/l;

    .line 31
    .line 32
    new-instance v0, Li1/I;

    .line 33
    .line 34
    iget p1, p1, Li1/x;->i:I

    .line 35
    .line 36
    invoke-direct {v0, p1}, Li1/I;-><init>(I)V

    .line 37
    .line 38
    .line 39
    invoke-interface {p4, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Ljava/lang/Boolean;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_3

    .line 50
    .line 51
    iget-boolean p1, p0, LO/T;->Y:Z

    .line 52
    .line 53
    if-nez p1, :cond_2

    .line 54
    .line 55
    iget-object p1, p0, LO/T;->W:LPj/c;

    .line 56
    .line 57
    if-nez p1, :cond_1

    .line 58
    .line 59
    const p1, 0x7fffffff

    .line 60
    .line 61
    .line 62
    const/4 p4, 0x6

    .line 63
    const/4 v0, 0x0

    .line 64
    invoke-static {p1, p4, v0}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iput-object p1, p0, LO/T;->W:LPj/c;

    .line 69
    .line 70
    :cond_1
    invoke-virtual {p0}, LO/T;->K2()V

    .line 71
    .line 72
    .line 73
    :cond_2
    invoke-static {p0}, Lo1/k;->f(Lo1/j;)Lo1/d0;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1, v1, v2}, Lo1/d0;->y(J)J

    .line 78
    .line 79
    .line 80
    move-result-wide v0

    .line 81
    iput-wide v0, p0, LO/T;->g0:J

    .line 82
    .line 83
    invoke-virtual {p0}, LO/T;->F2()LPj/h;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    new-instance p1, LO/F$c;

    .line 88
    .line 89
    invoke-direct {p1, p2, p3}, LO/F$c;-><init>(J)V

    .line 90
    .line 91
    .line 92
    invoke-interface {p0, p1}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    :cond_3
    return-void
.end method

.method public abstract J2()Z
.end method

.method public final K2()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LO/T;->Y:Z

    .line 3
    .line 4
    iget-object v0, p0, LO/T;->W:LPj/c;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const v0, 0x7fffffff

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x6

    .line 13
    invoke-static {v0, v2, v1}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, LO/T;->W:LPj/c;

    .line 18
    .line 19
    :cond_0
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v2, LO/T$b;

    .line 24
    .line 25
    invoke-direct {v2, p0, v1}, LO/T$b;-><init>(LO/T;Lkotlin/coroutines/Continuation;)V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x3

    .line 29
    invoke-static {v0, v1, v1, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final L2(Loi/l;ZLQ/k;LO/D0;Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Li1/I;",
            "Ljava/lang/Boolean;",
            ">;Z",
            "LQ/k;",
            "LO/D0;",
            "Z)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LO/T;->T:Loi/l;

    .line 2
    .line 3
    iget-boolean p1, p0, LO/T;->U:Z

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    if-eq p1, p2, :cond_1

    .line 8
    .line 9
    iput-boolean p2, p0, LO/T;->U:Z

    .line 10
    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, LO/T;->x2()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LO/T;->i0:LO/j0;

    .line 17
    .line 18
    :cond_0
    move p5, v1

    .line 19
    :cond_1
    iget-object p1, p0, LO/T;->V:LQ/k;

    .line 20
    .line 21
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, LO/T;->x2()V

    .line 28
    .line 29
    .line 30
    iput-object p3, p0, LO/T;->V:LQ/k;

    .line 31
    .line 32
    :cond_2
    iget-object p1, p0, LO/T;->Q:LO/D0;

    .line 33
    .line 34
    if-eq p1, p4, :cond_3

    .line 35
    .line 36
    iput-object p4, p0, LO/T;->Q:LO/D0;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_3
    move v1, p5

    .line 40
    :goto_0
    if-eqz v1, :cond_7

    .line 41
    .line 42
    iget-boolean p1, p0, LO/T;->Z:Z

    .line 43
    .line 44
    if-eqz p1, :cond_5

    .line 45
    .line 46
    invoke-virtual {p0}, LO/T;->z2()V

    .line 47
    .line 48
    .line 49
    iget-boolean p1, p0, LO/T;->Y:Z

    .line 50
    .line 51
    if-eqz p1, :cond_4

    .line 52
    .line 53
    invoke-virtual {p0}, LO/T;->F2()LPj/h;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    sget-object p2, LO/F$a;->a:LO/F$a;

    .line 58
    .line 59
    invoke-interface {p1, p2}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    :cond_4
    iput-object v0, p0, LO/T;->f0:LWi/v;

    .line 63
    .line 64
    :cond_5
    iget-object p0, p0, LO/T;->i0:LO/j0;

    .line 65
    .line 66
    if-eqz p0, :cond_7

    .line 67
    .line 68
    invoke-virtual {p0}, LO/j0;->a()V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, LO/j0;->a:LO/T;

    .line 72
    .line 73
    iget-boolean p2, p1, LO/T;->Y:Z

    .line 74
    .line 75
    if-eqz p2, :cond_6

    .line 76
    .line 77
    sget-object p2, LO/F$a;->a:LO/F$a;

    .line 78
    .line 79
    invoke-virtual {p1, p2}, LO/T;->C2(LO/F;)V

    .line 80
    .line 81
    .line 82
    :cond_6
    iput-object v0, p0, LO/j0;->g:LWi/v;

    .line 83
    .line 84
    iget-object p0, p0, LO/j0;->k:LO/C0;

    .line 85
    .line 86
    const/4 p1, 0x0

    .line 87
    iput p1, p0, LO/C0;->a:I

    .line 88
    .line 89
    iget-object p0, p0, LO/C0;->b:Ljava/util/ArrayList;

    .line 90
    .line 91
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 92
    .line 93
    .line 94
    :cond_7
    return-void
.end method

.method public final V0(Lf1/a;Li1/p;)V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    iget-boolean v4, v0, LO/T;->U:Z

    .line 9
    .line 10
    if-eqz v4, :cond_3c

    .line 11
    .line 12
    iget-object v4, v0, LO/T;->i0:LO/j0;

    .line 13
    .line 14
    if-nez v4, :cond_0

    .line 15
    .line 16
    new-instance v4, LO/j0;

    .line 17
    .line 18
    invoke-direct {v4, v0}, LO/j0;-><init>(LO/T;)V

    .line 19
    .line 20
    .line 21
    iput-object v4, v0, LO/T;->i0:LO/j0;

    .line 22
    .line 23
    :cond_0
    iget-object v5, v0, LO/T;->i0:LO/j0;

    .line 24
    .line 25
    if-eqz v5, :cond_3c

    .line 26
    .line 27
    iget-object v0, v5, LO/j0;->f:LO/j0$a;

    .line 28
    .line 29
    const/4 v4, 0x0

    .line 30
    if-nez v0, :cond_2

    .line 31
    .line 32
    iget-object v0, v5, LO/j0;->b:LO/j0$a$a;

    .line 33
    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    new-instance v0, LO/j0$a$a;

    .line 37
    .line 38
    invoke-direct {v0, v4}, LO/j0$a$a;-><init>(I)V

    .line 39
    .line 40
    .line 41
    iput-object v0, v5, LO/j0;->b:LO/j0$a$a;

    .line 42
    .line 43
    :cond_1
    iput-object v0, v5, LO/j0;->f:LO/j0$a;

    .line 44
    .line 45
    :cond_2
    iget-object v0, v5, LO/j0;->f:LO/j0$a;

    .line 46
    .line 47
    if-eqz v0, :cond_3b

    .line 48
    .line 49
    instance-of v6, v0, LO/j0$a$a;

    .line 50
    .line 51
    const-wide v11, 0x7fffffffffffffffL

    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    const-wide/16 v13, 0x0

    .line 57
    .line 58
    iget v15, v1, Lf1/a;->b:I

    .line 59
    .line 60
    iget-object v1, v1, Lf1/a;->a:Ljava/util/ArrayList;

    .line 61
    .line 62
    iget-object v7, v5, LO/j0;->a:LO/T;

    .line 63
    .line 64
    if-eqz v6, :cond_b

    .line 65
    .line 66
    check-cast v0, LO/j0$a$a;

    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    if-eqz v6, :cond_3

    .line 73
    .line 74
    goto/16 :goto_17

    .line 75
    .line 76
    :cond_3
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    :goto_0
    if-ge v4, v6, :cond_5

    .line 81
    .line 82
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v8

    .line 86
    check-cast v8, Lf1/c;

    .line 87
    .line 88
    iget-boolean v9, v8, Lf1/c;->h:Z

    .line 89
    .line 90
    if-nez v9, :cond_4

    .line 91
    .line 92
    iget-boolean v8, v8, Lf1/c;->d:Z

    .line 93
    .line 94
    if-eqz v8, :cond_4

    .line 95
    .line 96
    add-int/2addr v4, v3

    .line 97
    goto :goto_0

    .line 98
    :cond_4
    return-void

    .line 99
    :cond_5
    invoke-static {v1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    move-object v6, v1

    .line 104
    check-cast v6, Lf1/c;

    .line 105
    .line 106
    iget-object v1, v0, LO/j0$a$a;->a:LO/j0$a$a$a;

    .line 107
    .line 108
    sget-object v4, LO/j0$b;->a:[I

    .line 109
    .line 110
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    aget v1, v4, v1

    .line 115
    .line 116
    if-ne v1, v3, :cond_7

    .line 117
    .line 118
    invoke-virtual {v7}, LO/T;->J2()Z

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-nez v1, :cond_6

    .line 123
    .line 124
    sget-object v1, LO/j0$a$a$a;->Yes:LO/j0$a$a$a;

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_6
    sget-object v1, LO/j0$a$a$a;->No:LO/j0$a$a$a;

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_7
    iget-object v1, v0, LO/j0$a$a;->a:LO/j0$a$a$a;

    .line 131
    .line 132
    :goto_1
    iput-object v1, v0, LO/j0$a$a;->a:LO/j0$a$a$a;

    .line 133
    .line 134
    sget-object v4, Li1/p;->Initial:Li1/p;

    .line 135
    .line 136
    if-ne v2, v4, :cond_8

    .line 137
    .line 138
    sget-object v4, LO/j0$a$a$a;->No:LO/j0$a$a$a;

    .line 139
    .line 140
    if-ne v1, v4, :cond_8

    .line 141
    .line 142
    iput-boolean v3, v6, Lf1/c;->i:Z

    .line 143
    .line 144
    iput-boolean v3, v0, LO/j0$a$a;->b:Z

    .line 145
    .line 146
    :cond_8
    sget-object v3, Li1/p;->Main:Li1/p;

    .line 147
    .line 148
    if-ne v2, v3, :cond_3c

    .line 149
    .line 150
    sget-object v2, LO/j0$a$a$a;->Yes:LO/j0$a$a$a;

    .line 151
    .line 152
    if-ne v1, v2, :cond_9

    .line 153
    .line 154
    iget-wide v7, v6, Lf1/c;->a:J

    .line 155
    .line 156
    const/16 v11, 0xc

    .line 157
    .line 158
    const-wide/16 v9, 0x0

    .line 159
    .line 160
    invoke-static/range {v5 .. v11}, LO/j0;->c(LO/j0;Lf1/c;JJI)V

    .line 161
    .line 162
    .line 163
    return-void

    .line 164
    :cond_9
    iget-boolean v0, v0, LO/j0$a$a;->b:Z

    .line 165
    .line 166
    if-eqz v0, :cond_3c

    .line 167
    .line 168
    new-instance v8, Lf1/b;

    .line 169
    .line 170
    invoke-direct {v8, v15}, Lf1/b;-><init>(I)V

    .line 171
    .line 172
    .line 173
    const-wide/16 v9, 0x0

    .line 174
    .line 175
    move-object v7, v6

    .line 176
    invoke-virtual/range {v5 .. v10}, LO/j0;->f(Lf1/c;Lf1/c;Lf1/b;J)V

    .line 177
    .line 178
    .line 179
    new-instance v0, Lf1/b;

    .line 180
    .line 181
    invoke-direct {v0, v15}, Lf1/b;-><init>(I)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v5, v6, v0, v13, v14}, LO/j0;->e(Lf1/c;Lf1/b;J)V

    .line 185
    .line 186
    .line 187
    iget-object v0, v5, LO/j0;->c:LO/j0$a$d;

    .line 188
    .line 189
    if-nez v0, :cond_a

    .line 190
    .line 191
    new-instance v0, LO/j0$a$d;

    .line 192
    .line 193
    invoke-direct {v0}, LO/j0$a;-><init>()V

    .line 194
    .line 195
    .line 196
    iput-wide v11, v0, LO/j0$a$d;->a:J

    .line 197
    .line 198
    iput-object v0, v5, LO/j0;->c:LO/j0$a$d;

    .line 199
    .line 200
    :cond_a
    iget-wide v1, v6, Lf1/c;->a:J

    .line 201
    .line 202
    iput-wide v1, v0, LO/j0$a$d;->a:J

    .line 203
    .line 204
    iput-object v0, v5, LO/j0;->f:LO/j0$a;

    .line 205
    .line 206
    return-void

    .line 207
    :cond_b
    instance-of v6, v0, LO/j0$a$c;

    .line 208
    .line 209
    if-eqz v6, :cond_25

    .line 210
    .line 211
    check-cast v0, LO/j0$a$c;

    .line 212
    .line 213
    sget-object v6, Li1/p;->Initial:Li1/p;

    .line 214
    .line 215
    if-ne v2, v6, :cond_c

    .line 216
    .line 217
    goto/16 :goto_17

    .line 218
    .line 219
    :cond_c
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 220
    .line 221
    .line 222
    move-result v6

    .line 223
    move v10, v4

    .line 224
    :goto_2
    if-ge v10, v6, :cond_e

    .line 225
    .line 226
    invoke-virtual {v1, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v13

    .line 230
    move-object v14, v13

    .line 231
    check-cast v14, Lf1/c;

    .line 232
    .line 233
    const/16 p0, 0x0

    .line 234
    .line 235
    iget-wide v8, v14, Lf1/c;->a:J

    .line 236
    .line 237
    iget-wide v11, v0, LO/j0$a$c;->b:J

    .line 238
    .line 239
    invoke-static {v8, v9, v11, v12}, Li1/w;->a(JJ)Z

    .line 240
    .line 241
    .line 242
    move-result v8

    .line 243
    if-eqz v8, :cond_d

    .line 244
    .line 245
    goto :goto_3

    .line 246
    :cond_d
    add-int/2addr v10, v3

    .line 247
    const-wide v11, 0x7fffffffffffffffL

    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    goto :goto_2

    .line 253
    :cond_e
    const/16 p0, 0x0

    .line 254
    .line 255
    const/4 v13, 0x0

    .line 256
    :goto_3
    check-cast v13, Lf1/c;

    .line 257
    .line 258
    if-nez v13, :cond_12

    .line 259
    .line 260
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 261
    .line 262
    .line 263
    move-result v6

    .line 264
    move v8, v4

    .line 265
    :goto_4
    if-ge v8, v6, :cond_10

    .line 266
    .line 267
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v9

    .line 271
    move-object v10, v9

    .line 272
    check-cast v10, Lf1/c;

    .line 273
    .line 274
    iget-boolean v10, v10, Lf1/c;->d:Z

    .line 275
    .line 276
    if-eqz v10, :cond_f

    .line 277
    .line 278
    goto :goto_5

    .line 279
    :cond_f
    add-int/2addr v8, v3

    .line 280
    goto :goto_4

    .line 281
    :cond_10
    const/4 v9, 0x0

    .line 282
    :goto_5
    move-object v13, v9

    .line 283
    check-cast v13, Lf1/c;

    .line 284
    .line 285
    if-nez v13, :cond_11

    .line 286
    .line 287
    invoke-virtual {v5}, LO/j0;->a()V

    .line 288
    .line 289
    .line 290
    return-void

    .line 291
    :cond_11
    iget-wide v8, v13, Lf1/c;->a:J

    .line 292
    .line 293
    iput-wide v8, v0, LO/j0$a$c;->b:J

    .line 294
    .line 295
    :cond_12
    sget-object v6, Li1/p;->Main:Li1/p;

    .line 296
    .line 297
    const-string v11, "AwaitTouchSlop.touchSlopDetector was not initialized"

    .line 298
    .line 299
    const-string v12, "AwaitTouchSlop.initialDown was not initialized"

    .line 300
    .line 301
    if-ne v2, v6, :cond_15

    .line 302
    .line 303
    iget-boolean v6, v13, Lf1/c;->i:Z

    .line 304
    .line 305
    if-nez v6, :cond_1f

    .line 306
    .line 307
    invoke-static {v13}, LB3/h;->d(Lf1/c;)Z

    .line 308
    .line 309
    .line 310
    move-result v6

    .line 311
    if-eqz v6, :cond_17

    .line 312
    .line 313
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 314
    .line 315
    .line 316
    move-result v6

    .line 317
    move v7, v4

    .line 318
    :goto_6
    if-ge v7, v6, :cond_14

    .line 319
    .line 320
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v8

    .line 324
    move-object v9, v8

    .line 325
    check-cast v9, Lf1/c;

    .line 326
    .line 327
    iget-boolean v9, v9, Lf1/c;->d:Z

    .line 328
    .line 329
    if-eqz v9, :cond_13

    .line 330
    .line 331
    move-object v9, v8

    .line 332
    goto :goto_7

    .line 333
    :cond_13
    add-int/2addr v7, v3

    .line 334
    goto :goto_6

    .line 335
    :cond_14
    const/4 v9, 0x0

    .line 336
    :goto_7
    check-cast v9, Lf1/c;

    .line 337
    .line 338
    if-nez v9, :cond_16

    .line 339
    .line 340
    invoke-virtual {v5}, LO/j0;->a()V

    .line 341
    .line 342
    .line 343
    :cond_15
    :goto_8
    move-object v7, v13

    .line 344
    goto/16 :goto_c

    .line 345
    .line 346
    :cond_16
    iget-wide v6, v9, Lf1/c;->a:J

    .line 347
    .line 348
    iput-wide v6, v0, LO/j0$a$c;->b:J

    .line 349
    .line 350
    goto :goto_8

    .line 351
    :cond_17
    sget-object v1, Lp1/o0;->s:Lz0/E1;

    .line 352
    .line 353
    invoke-static {v7, v1}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    check-cast v1, Lp1/p1;

    .line 358
    .line 359
    sget v6, LO/S;->a:F

    .line 360
    .line 361
    invoke-interface {v1}, Lp1/p1;->g()F

    .line 362
    .line 363
    .line 364
    move-result v23

    .line 365
    iget-object v1, v5, LO/j0;->i:LO/x1;

    .line 366
    .line 367
    if-eqz v1, :cond_1e

    .line 368
    .line 369
    iget-object v6, v7, LO/T;->Q:LO/D0;

    .line 370
    .line 371
    new-instance v8, Lf1/b;

    .line 372
    .line 373
    invoke-direct {v8, v15}, Lf1/b;-><init>(I)V

    .line 374
    .line 375
    .line 376
    invoke-static {v13, v6, v8}, LB3/h;->o(Lf1/c;LO/D0;Lf1/b;)J

    .line 377
    .line 378
    .line 379
    move-result-wide v19

    .line 380
    iget-object v6, v7, LO/T;->Q:LO/D0;

    .line 381
    .line 382
    iget-wide v7, v13, Lf1/c;->g:J

    .line 383
    .line 384
    if-nez v6, :cond_19

    .line 385
    .line 386
    :cond_18
    :goto_9
    move-object/from16 v18, v1

    .line 387
    .line 388
    move-wide/from16 v21, v7

    .line 389
    .line 390
    goto :goto_b

    .line 391
    :cond_19
    const/16 v14, 0x20

    .line 392
    .line 393
    if-ne v15, v3, :cond_1a

    .line 394
    .line 395
    shr-long/2addr v7, v14

    .line 396
    long-to-int v7, v7

    .line 397
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 398
    .line 399
    .line 400
    move-result v7

    .line 401
    const-wide v21, 0xffffffffL

    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    goto :goto_a

    .line 407
    :cond_1a
    const-wide v21, 0xffffffffL

    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    const/4 v9, 0x2

    .line 413
    if-ne v15, v9, :cond_18

    .line 414
    .line 415
    and-long v7, v7, v21

    .line 416
    .line 417
    long-to-int v7, v7

    .line 418
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 419
    .line 420
    .line 421
    move-result v7

    .line 422
    :goto_a
    sget-object v8, LO/D0;->Horizontal:LO/D0;

    .line 423
    .line 424
    if-ne v6, v8, :cond_1b

    .line 425
    .line 426
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 427
    .line 428
    .line 429
    move-result v6

    .line 430
    int-to-long v6, v6

    .line 431
    invoke-static/range {p0 .. p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 432
    .line 433
    .line 434
    move-result v8

    .line 435
    int-to-long v8, v8

    .line 436
    shl-long/2addr v6, v14

    .line 437
    and-long v8, v8, v21

    .line 438
    .line 439
    or-long v7, v6, v8

    .line 440
    .line 441
    goto :goto_9

    .line 442
    :cond_1b
    invoke-static/range {p0 .. p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 443
    .line 444
    .line 445
    move-result v6

    .line 446
    int-to-long v8, v6

    .line 447
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 448
    .line 449
    .line 450
    move-result v6

    .line 451
    int-to-long v6, v6

    .line 452
    shl-long/2addr v8, v14

    .line 453
    and-long v6, v6, v21

    .line 454
    .line 455
    or-long v7, v8, v6

    .line 456
    .line 457
    goto :goto_9

    .line 458
    :goto_b
    invoke-virtual/range {v18 .. v23}, LO/x1;->a(JJF)J

    .line 459
    .line 460
    .line 461
    move-result-wide v9

    .line 462
    const-wide v6, 0x7fffffff7fffffffL

    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    and-long/2addr v6, v9

    .line 468
    const-wide v18, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    cmp-long v1, v6, v18

    .line 474
    .line 475
    if-eqz v1, :cond_1d

    .line 476
    .line 477
    iput-boolean v3, v13, Lf1/c;->i:Z

    .line 478
    .line 479
    iget-object v6, v0, LO/j0$a$c;->a:Lf1/c;

    .line 480
    .line 481
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 482
    .line 483
    .line 484
    new-instance v8, Lf1/b;

    .line 485
    .line 486
    invoke-direct {v8, v15}, Lf1/b;-><init>(I)V

    .line 487
    .line 488
    .line 489
    move-object v7, v13

    .line 490
    invoke-virtual/range {v5 .. v10}, LO/j0;->f(Lf1/c;Lf1/c;Lf1/b;J)V

    .line 491
    .line 492
    .line 493
    new-instance v1, Lf1/b;

    .line 494
    .line 495
    invoke-direct {v1, v15}, Lf1/b;-><init>(I)V

    .line 496
    .line 497
    .line 498
    invoke-virtual {v5, v7, v1, v9, v10}, LO/j0;->e(Lf1/c;Lf1/b;J)V

    .line 499
    .line 500
    .line 501
    iget-object v1, v5, LO/j0;->c:LO/j0$a$d;

    .line 502
    .line 503
    if-nez v1, :cond_1c

    .line 504
    .line 505
    new-instance v1, LO/j0$a$d;

    .line 506
    .line 507
    invoke-direct {v1}, LO/j0$a;-><init>()V

    .line 508
    .line 509
    .line 510
    const-wide v8, 0x7fffffffffffffffL

    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    iput-wide v8, v1, LO/j0$a$d;->a:J

    .line 516
    .line 517
    iput-object v1, v5, LO/j0;->c:LO/j0$a$d;

    .line 518
    .line 519
    :cond_1c
    iget-wide v8, v7, Lf1/c;->a:J

    .line 520
    .line 521
    iput-wide v8, v1, LO/j0$a$d;->a:J

    .line 522
    .line 523
    iput-object v1, v5, LO/j0;->f:LO/j0$a;

    .line 524
    .line 525
    goto :goto_c

    .line 526
    :cond_1d
    move-object v7, v13

    .line 527
    iput-boolean v3, v0, LO/j0$a$c;->c:Z

    .line 528
    .line 529
    goto :goto_c

    .line 530
    :cond_1e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 531
    .line 532
    const-string v1, "Touch slop detector not initialized."

    .line 533
    .line 534
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 535
    .line 536
    .line 537
    throw v0

    .line 538
    :cond_1f
    move-object v7, v13

    .line 539
    iget-object v1, v0, LO/j0$a$c;->a:Lf1/c;

    .line 540
    .line 541
    if-eqz v1, :cond_21

    .line 542
    .line 543
    iget-wide v8, v0, LO/j0$a$c;->b:J

    .line 544
    .line 545
    iget-object v3, v5, LO/j0;->i:LO/x1;

    .line 546
    .line 547
    if-eqz v3, :cond_20

    .line 548
    .line 549
    invoke-virtual {v5, v1, v8, v9, v3}, LO/j0;->b(Lf1/c;JLO/x1;)V

    .line 550
    .line 551
    .line 552
    goto :goto_c

    .line 553
    :cond_20
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 554
    .line 555
    invoke-direct {v0, v11}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 556
    .line 557
    .line 558
    throw v0

    .line 559
    :cond_21
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 560
    .line 561
    invoke-direct {v0, v12}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 562
    .line 563
    .line 564
    throw v0

    .line 565
    :goto_c
    sget-object v1, Li1/p;->Final:Li1/p;

    .line 566
    .line 567
    if-ne v2, v1, :cond_3c

    .line 568
    .line 569
    iget-boolean v1, v0, LO/j0$a$c;->c:Z

    .line 570
    .line 571
    if-eqz v1, :cond_3c

    .line 572
    .line 573
    iget-boolean v1, v7, Lf1/c;->i:Z

    .line 574
    .line 575
    if-eqz v1, :cond_24

    .line 576
    .line 577
    iget-object v1, v0, LO/j0$a$c;->a:Lf1/c;

    .line 578
    .line 579
    if-eqz v1, :cond_23

    .line 580
    .line 581
    iget-wide v2, v0, LO/j0$a$c;->b:J

    .line 582
    .line 583
    iget-object v0, v5, LO/j0;->i:LO/x1;

    .line 584
    .line 585
    if-eqz v0, :cond_22

    .line 586
    .line 587
    invoke-virtual {v5, v1, v2, v3, v0}, LO/j0;->b(Lf1/c;JLO/x1;)V

    .line 588
    .line 589
    .line 590
    return-void

    .line 591
    :cond_22
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 592
    .line 593
    invoke-direct {v0, v11}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 594
    .line 595
    .line 596
    throw v0

    .line 597
    :cond_23
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 598
    .line 599
    invoke-direct {v0, v12}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 600
    .line 601
    .line 602
    throw v0

    .line 603
    :cond_24
    iput-boolean v4, v0, LO/j0$a$c;->c:Z

    .line 604
    .line 605
    return-void

    .line 606
    :cond_25
    const/16 p0, 0x0

    .line 607
    .line 608
    instance-of v6, v0, LO/j0$a$b;

    .line 609
    .line 610
    if-eqz v6, :cond_2d

    .line 611
    .line 612
    check-cast v0, LO/j0$a$b;

    .line 613
    .line 614
    sget-object v6, Li1/p;->Final:Li1/p;

    .line 615
    .line 616
    if-eq v2, v6, :cond_26

    .line 617
    .line 618
    goto/16 :goto_17

    .line 619
    .line 620
    :cond_26
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 621
    .line 622
    .line 623
    move-result v2

    .line 624
    move v6, v4

    .line 625
    :goto_d
    if-ge v6, v2, :cond_28

    .line 626
    .line 627
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 628
    .line 629
    .line 630
    move-result-object v8

    .line 631
    check-cast v8, Lf1/c;

    .line 632
    .line 633
    iget-boolean v8, v8, Lf1/c;->i:Z

    .line 634
    .line 635
    if-eqz v8, :cond_27

    .line 636
    .line 637
    move v2, v4

    .line 638
    goto :goto_e

    .line 639
    :cond_27
    add-int/2addr v6, v3

    .line 640
    goto :goto_d

    .line 641
    :cond_28
    move v2, v3

    .line 642
    :goto_e
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 643
    .line 644
    .line 645
    move-result v6

    .line 646
    :goto_f
    if-ge v4, v6, :cond_2c

    .line 647
    .line 648
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 649
    .line 650
    .line 651
    move-result-object v8

    .line 652
    check-cast v8, Lf1/c;

    .line 653
    .line 654
    iget-boolean v8, v8, Lf1/c;->d:Z

    .line 655
    .line 656
    if-eqz v8, :cond_2b

    .line 657
    .line 658
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 659
    .line 660
    .line 661
    move-result v3

    .line 662
    if-eqz v3, :cond_29

    .line 663
    .line 664
    goto :goto_10

    .line 665
    :cond_29
    if-eqz v2, :cond_3c

    .line 666
    .line 667
    invoke-static {v1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 668
    .line 669
    .line 670
    move-result-object v1

    .line 671
    check-cast v1, Lf1/c;

    .line 672
    .line 673
    iget-object v2, v7, LO/T;->Q:LO/D0;

    .line 674
    .line 675
    new-instance v3, Lf1/b;

    .line 676
    .line 677
    invoke-direct {v3, v15}, Lf1/b;-><init>(I)V

    .line 678
    .line 679
    .line 680
    invoke-static {v1, v2, v3}, LB3/h;->o(Lf1/c;LO/D0;Lf1/b;)J

    .line 681
    .line 682
    .line 683
    move-result-wide v1

    .line 684
    iget-object v3, v0, LO/j0$a$b;->a:Lf1/c;

    .line 685
    .line 686
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 687
    .line 688
    .line 689
    iget-object v4, v7, LO/T;->Q:LO/D0;

    .line 690
    .line 691
    new-instance v6, Lf1/b;

    .line 692
    .line 693
    invoke-direct {v6, v15}, Lf1/b;-><init>(I)V

    .line 694
    .line 695
    .line 696
    invoke-static {v3, v4, v6}, LB3/h;->o(Lf1/c;LO/D0;Lf1/b;)J

    .line 697
    .line 698
    .line 699
    move-result-wide v3

    .line 700
    invoke-static {v1, v2, v3, v4}, LU0/c;->e(JJ)J

    .line 701
    .line 702
    .line 703
    move-result-wide v9

    .line 704
    iget-object v6, v0, LO/j0$a$b;->a:Lf1/c;

    .line 705
    .line 706
    if-eqz v6, :cond_2a

    .line 707
    .line 708
    iget-wide v7, v0, LO/j0$a$b;->b:J

    .line 709
    .line 710
    const/16 v11, 0x8

    .line 711
    .line 712
    invoke-static/range {v5 .. v11}, LO/j0;->c(LO/j0;Lf1/c;JJI)V

    .line 713
    .line 714
    .line 715
    return-void

    .line 716
    :cond_2a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 717
    .line 718
    const-string v1, "AwaitGesturePickup.initialDown was not initialized."

    .line 719
    .line 720
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 721
    .line 722
    .line 723
    throw v0

    .line 724
    :cond_2b
    add-int/2addr v4, v3

    .line 725
    goto :goto_f

    .line 726
    :cond_2c
    :goto_10
    invoke-virtual {v5}, LO/j0;->a()V

    .line 727
    .line 728
    .line 729
    return-void

    .line 730
    :cond_2d
    instance-of v6, v0, LO/j0$a$d;

    .line 731
    .line 732
    if-eqz v6, :cond_3a

    .line 733
    .line 734
    check-cast v0, LO/j0$a$d;

    .line 735
    .line 736
    sget-object v6, Li1/p;->Main:Li1/p;

    .line 737
    .line 738
    if-eq v2, v6, :cond_2e

    .line 739
    .line 740
    goto/16 :goto_17

    .line 741
    .line 742
    :cond_2e
    iget-wide v8, v0, LO/j0$a$d;->a:J

    .line 743
    .line 744
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 745
    .line 746
    .line 747
    move-result v2

    .line 748
    move v6, v4

    .line 749
    :goto_11
    if-ge v6, v2, :cond_30

    .line 750
    .line 751
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 752
    .line 753
    .line 754
    move-result-object v10

    .line 755
    move-object v11, v10

    .line 756
    check-cast v11, Lf1/c;

    .line 757
    .line 758
    iget-wide v11, v11, Lf1/c;->a:J

    .line 759
    .line 760
    invoke-static {v11, v12, v8, v9}, Li1/w;->a(JJ)Z

    .line 761
    .line 762
    .line 763
    move-result v11

    .line 764
    if-eqz v11, :cond_2f

    .line 765
    .line 766
    goto :goto_12

    .line 767
    :cond_2f
    add-int/2addr v6, v3

    .line 768
    goto :goto_11

    .line 769
    :cond_30
    const/4 v10, 0x0

    .line 770
    :goto_12
    check-cast v10, Lf1/c;

    .line 771
    .line 772
    if-nez v10, :cond_31

    .line 773
    .line 774
    goto/16 :goto_17

    .line 775
    .line 776
    :cond_31
    invoke-static {v10}, LB3/h;->d(Lf1/c;)Z

    .line 777
    .line 778
    .line 779
    move-result v2

    .line 780
    if-eqz v2, :cond_36

    .line 781
    .line 782
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 783
    .line 784
    .line 785
    move-result v2

    .line 786
    move v6, v4

    .line 787
    :goto_13
    if-ge v6, v2, :cond_33

    .line 788
    .line 789
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 790
    .line 791
    .line 792
    move-result-object v8

    .line 793
    move-object v9, v8

    .line 794
    check-cast v9, Lf1/c;

    .line 795
    .line 796
    iget-boolean v9, v9, Lf1/c;->d:Z

    .line 797
    .line 798
    if-eqz v9, :cond_32

    .line 799
    .line 800
    goto :goto_14

    .line 801
    :cond_32
    add-int/2addr v6, v3

    .line 802
    goto :goto_13

    .line 803
    :cond_33
    const/4 v8, 0x0

    .line 804
    :goto_14
    check-cast v8, Lf1/c;

    .line 805
    .line 806
    if-nez v8, :cond_35

    .line 807
    .line 808
    iget-boolean v0, v10, Lf1/c;->i:Z

    .line 809
    .line 810
    if-nez v0, :cond_34

    .line 811
    .line 812
    invoke-static {v10}, LB3/h;->d(Lf1/c;)Z

    .line 813
    .line 814
    .line 815
    move-result v0

    .line 816
    if-eqz v0, :cond_34

    .line 817
    .line 818
    new-instance v0, Lf1/b;

    .line 819
    .line 820
    invoke-direct {v0, v15}, Lf1/b;-><init>(I)V

    .line 821
    .line 822
    .line 823
    invoke-virtual {v5}, LO/j0;->d()LWi/v;

    .line 824
    .line 825
    .line 826
    move-result-object v16

    .line 827
    iget-object v1, v7, LO/T;->Q:LO/D0;

    .line 828
    .line 829
    iget-object v2, v5, LO/j0;->j:LO/k0;

    .line 830
    .line 831
    iget-wide v8, v5, LO/j0;->l:J

    .line 832
    .line 833
    move-object/from16 v19, v0

    .line 834
    .line 835
    move-object/from16 v18, v1

    .line 836
    .line 837
    move-object/from16 v20, v2

    .line 838
    .line 839
    move-wide/from16 v21, v8

    .line 840
    .line 841
    move-object/from16 v17, v10

    .line 842
    .line 843
    invoke-static/range {v16 .. v22}, LB3/h;->c(LWi/v;Lf1/c;LO/D0;Lf1/b;LO/k0;J)V

    .line 844
    .line 845
    .line 846
    sget-object v0, Lp1/o0;->s:Lz0/E1;

    .line 847
    .line 848
    invoke-static {v7, v0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 849
    .line 850
    .line 851
    move-result-object v0

    .line 852
    check-cast v0, Lp1/p1;

    .line 853
    .line 854
    invoke-interface {v0}, Lp1/p1;->f()F

    .line 855
    .line 856
    .line 857
    move-result v0

    .line 858
    invoke-virtual {v5}, LO/j0;->d()LWi/v;

    .line 859
    .line 860
    .line 861
    move-result-object v1

    .line 862
    invoke-static {v0, v0}, LJi/e;->b(FF)J

    .line 863
    .line 864
    .line 865
    move-result-wide v8

    .line 866
    invoke-virtual {v1, v8, v9}, LWi/v;->c(J)J

    .line 867
    .line 868
    .line 869
    move-result-wide v0

    .line 870
    invoke-virtual {v5}, LO/j0;->d()LWi/v;

    .line 871
    .line 872
    .line 873
    move-result-object v2

    .line 874
    iget-object v2, v2, LWi/v;->c:Ljava/lang/Object;

    .line 875
    .line 876
    check-cast v2, Lj1/b;

    .line 877
    .line 878
    iget-object v6, v2, Lj1/b;->a:Lj1/d;

    .line 879
    .line 880
    iget-object v8, v6, Lj1/d;->d:[Lj1/a;

    .line 881
    .line 882
    const/4 v9, 0x0

    .line 883
    invoke-static {v8, v9}, Lla/f0;->y([Ljava/lang/Object;LUj/y;)V

    .line 884
    .line 885
    .line 886
    iput v4, v6, Lj1/d;->e:I

    .line 887
    .line 888
    iget-object v6, v2, Lj1/b;->b:Lj1/d;

    .line 889
    .line 890
    iget-object v8, v6, Lj1/d;->d:[Lj1/a;

    .line 891
    .line 892
    invoke-static {v8, v9}, Lla/f0;->y([Ljava/lang/Object;LUj/y;)V

    .line 893
    .line 894
    .line 895
    iput v4, v6, Lj1/d;->e:I

    .line 896
    .line 897
    iput-wide v13, v2, Lj1/b;->c:J

    .line 898
    .line 899
    new-instance v2, LO/F$d;

    .line 900
    .line 901
    invoke-static {v0, v1}, LO/a0;->b(J)J

    .line 902
    .line 903
    .line 904
    move-result-wide v0

    .line 905
    invoke-direct {v2, v0, v1, v3}, LO/F$d;-><init>(JZ)V

    .line 906
    .line 907
    .line 908
    invoke-virtual {v7, v2}, LO/T;->C2(LO/F;)V

    .line 909
    .line 910
    .line 911
    goto :goto_15

    .line 912
    :cond_34
    sget-object v0, LO/F$a;->a:LO/F$a;

    .line 913
    .line 914
    invoke-virtual {v7, v0}, LO/T;->C2(LO/F;)V

    .line 915
    .line 916
    .line 917
    :goto_15
    invoke-virtual {v5}, LO/j0;->a()V

    .line 918
    .line 919
    .line 920
    return-void

    .line 921
    :cond_35
    iget-wide v1, v8, Lf1/c;->a:J

    .line 922
    .line 923
    iput-wide v1, v0, LO/j0$a$d;->a:J

    .line 924
    .line 925
    return-void

    .line 926
    :cond_36
    iget-boolean v0, v10, Lf1/c;->i:Z

    .line 927
    .line 928
    if-eqz v0, :cond_37

    .line 929
    .line 930
    sget-object v0, LO/F$a;->a:LO/F$a;

    .line 931
    .line 932
    invoke-virtual {v7, v0}, LO/T;->C2(LO/F;)V

    .line 933
    .line 934
    .line 935
    return-void

    .line 936
    :cond_37
    iget-object v0, v7, LO/T;->Q:LO/D0;

    .line 937
    .line 938
    new-instance v1, Lf1/b;

    .line 939
    .line 940
    invoke-direct {v1, v15}, Lf1/b;-><init>(I)V

    .line 941
    .line 942
    .line 943
    invoke-static {v10, v0, v1}, LB3/h;->p(Lf1/c;LO/D0;Lf1/b;)J

    .line 944
    .line 945
    .line 946
    move-result-wide v8

    .line 947
    invoke-static {v10, v0, v1}, LB3/h;->o(Lf1/c;LO/D0;Lf1/b;)J

    .line 948
    .line 949
    .line 950
    move-result-wide v0

    .line 951
    invoke-static {v0, v1, v8, v9}, LU0/c;->e(JJ)J

    .line 952
    .line 953
    .line 954
    move-result-wide v0

    .line 955
    invoke-static {v0, v1}, LU0/c;->c(J)F

    .line 956
    .line 957
    .line 958
    move-result v0

    .line 959
    cmpg-float v0, v0, p0

    .line 960
    .line 961
    if-nez v0, :cond_38

    .line 962
    .line 963
    goto :goto_17

    .line 964
    :cond_38
    iget-object v0, v7, LO/T;->Q:LO/D0;

    .line 965
    .line 966
    new-instance v1, Lf1/b;

    .line 967
    .line 968
    invoke-direct {v1, v15}, Lf1/b;-><init>(I)V

    .line 969
    .line 970
    .line 971
    invoke-static {v10, v0, v1}, LB3/h;->p(Lf1/c;LO/D0;Lf1/b;)J

    .line 972
    .line 973
    .line 974
    move-result-wide v6

    .line 975
    invoke-static {v10, v0, v1}, LB3/h;->o(Lf1/c;LO/D0;Lf1/b;)J

    .line 976
    .line 977
    .line 978
    move-result-wide v0

    .line 979
    invoke-static {v0, v1, v6, v7}, LU0/c;->e(JJ)J

    .line 980
    .line 981
    .line 982
    move-result-wide v0

    .line 983
    iget-boolean v2, v10, Lf1/c;->i:Z

    .line 984
    .line 985
    if-eqz v2, :cond_39

    .line 986
    .line 987
    goto :goto_16

    .line 988
    :cond_39
    move-wide v13, v0

    .line 989
    :goto_16
    new-instance v0, Lf1/b;

    .line 990
    .line 991
    invoke-direct {v0, v15}, Lf1/b;-><init>(I)V

    .line 992
    .line 993
    .line 994
    invoke-virtual {v5, v10, v0, v13, v14}, LO/j0;->e(Lf1/c;Lf1/b;J)V

    .line 995
    .line 996
    .line 997
    iput-boolean v3, v10, Lf1/c;->i:Z

    .line 998
    .line 999
    return-void

    .line 1000
    :cond_3a
    new-instance v0, Lai/n;

    .line 1001
    .line 1002
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 1003
    .line 1004
    .line 1005
    throw v0

    .line 1006
    :cond_3b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1007
    .line 1008
    const-string v1, "currentDragState should not be null"

    .line 1009
    .line 1010
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1011
    .line 1012
    .line 1013
    throw v0

    .line 1014
    :cond_3c
    :goto_17
    return-void
.end method

.method public final k2()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LO/T;->Y:Z

    .line 3
    .line 4
    invoke-virtual {p0}, LO/T;->x2()V

    .line 5
    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, LO/T;->j0:J

    .line 10
    .line 11
    return-void
.end method

.method public final m1()V
    .locals 2

    .line 1
    iget-boolean v0, p0, LO/T;->Z:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, LO/T;->z2()V

    .line 6
    .line 7
    .line 8
    iget-boolean v0, p0, LO/T;->Y:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, LO/T;->F2()LPj/h;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v1, LO/F$a;->a:LO/F$a;

    .line 17
    .line 18
    invoke-interface {v0, v1}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    iput-object v0, p0, LO/T;->f0:LWi/v;

    .line 23
    .line 24
    :cond_1
    const/4 v0, 0x0

    .line 25
    iput-boolean v0, p0, LO/T;->Z:Z

    .line 26
    .line 27
    return-void
.end method

.method public p0(Li1/o;Li1/p;J)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    iput-boolean v3, v0, LO/T;->Z:Z

    .line 9
    .line 10
    iget-boolean v4, v0, LO/T;->U:Z

    .line 11
    .line 12
    if-eqz v4, :cond_35

    .line 13
    .line 14
    iget-object v4, v0, LO/T;->e0:LO/E;

    .line 15
    .line 16
    const/4 v5, 0x0

    .line 17
    if-nez v4, :cond_1

    .line 18
    .line 19
    iget-object v4, v0, LO/T;->a0:LO/E$a;

    .line 20
    .line 21
    if-nez v4, :cond_0

    .line 22
    .line 23
    new-instance v4, LO/E$a;

    .line 24
    .line 25
    invoke-direct {v4, v5}, LO/E$a;-><init>(I)V

    .line 26
    .line 27
    .line 28
    iput-object v4, v0, LO/T;->a0:LO/E$a;

    .line 29
    .line 30
    :cond_0
    iput-object v4, v0, LO/T;->e0:LO/E;

    .line 31
    .line 32
    :cond_1
    iget-object v4, v0, LO/T;->e0:LO/E;

    .line 33
    .line 34
    if-eqz v4, :cond_34

    .line 35
    .line 36
    instance-of v6, v4, LO/E$a;

    .line 37
    .line 38
    const-wide v7, 0x7fffffffffffffffL

    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    const-wide/16 v9, 0x0

    .line 44
    .line 45
    if-eqz v6, :cond_9

    .line 46
    .line 47
    check-cast v4, LO/E$a;

    .line 48
    .line 49
    iget-object v6, v1, Li1/o;->a:Ljava/lang/Object;

    .line 50
    .line 51
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    if-eqz v6, :cond_2

    .line 56
    .line 57
    goto/16 :goto_11

    .line 58
    .line 59
    :cond_2
    invoke-static {v1, v5}, LO/n1;->f(Li1/o;Z)Z

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    if-nez v5, :cond_3

    .line 64
    .line 65
    goto/16 :goto_11

    .line 66
    .line 67
    :cond_3
    iget-object v1, v1, Li1/o;->a:Ljava/lang/Object;

    .line 68
    .line 69
    invoke-static {v1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    check-cast v1, Li1/x;

    .line 74
    .line 75
    iget-object v5, v4, LO/E$a;->a:LO/E$a$a;

    .line 76
    .line 77
    sget-object v6, LO/T$a;->a:[I

    .line 78
    .line 79
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    aget v5, v6, v5

    .line 84
    .line 85
    if-ne v5, v3, :cond_5

    .line 86
    .line 87
    invoke-virtual {v0}, LO/T;->J2()Z

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    if-nez v5, :cond_4

    .line 92
    .line 93
    sget-object v5, LO/E$a$a;->Yes:LO/E$a$a;

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_4
    sget-object v5, LO/E$a$a;->No:LO/E$a$a;

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_5
    iget-object v5, v4, LO/E$a;->a:LO/E$a$a;

    .line 100
    .line 101
    :goto_0
    iput-object v5, v4, LO/E$a;->a:LO/E$a$a;

    .line 102
    .line 103
    sget-object v6, Li1/p;->Initial:Li1/p;

    .line 104
    .line 105
    if-ne v2, v6, :cond_6

    .line 106
    .line 107
    sget-object v6, LO/E$a$a;->No:LO/E$a$a;

    .line 108
    .line 109
    if-ne v5, v6, :cond_6

    .line 110
    .line 111
    invoke-virtual {v1}, Li1/x;->a()V

    .line 112
    .line 113
    .line 114
    iput-boolean v3, v4, LO/E$a;->b:Z

    .line 115
    .line 116
    :cond_6
    sget-object v3, Li1/p;->Main:Li1/p;

    .line 117
    .line 118
    if-ne v2, v3, :cond_35

    .line 119
    .line 120
    sget-object v2, LO/E$a$a;->Yes:LO/E$a$a;

    .line 121
    .line 122
    if-ne v5, v2, :cond_7

    .line 123
    .line 124
    iget-wide v2, v1, Li1/x;->a:J

    .line 125
    .line 126
    const/16 v6, 0xc

    .line 127
    .line 128
    const-wide/16 v4, 0x0

    .line 129
    .line 130
    invoke-static/range {v0 .. v6}, LO/T;->B2(LO/T;Li1/x;JJI)V

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :cond_7
    iget-boolean v2, v4, LO/E$a;->b:Z

    .line 135
    .line 136
    if-eqz v2, :cond_35

    .line 137
    .line 138
    invoke-virtual {v0, v1, v1, v9, v10}, LO/T;->I2(Li1/x;Li1/x;J)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0, v1, v9, v10}, LO/T;->H2(Li1/x;J)V

    .line 142
    .line 143
    .line 144
    iget-object v2, v0, LO/T;->b0:LO/E$d;

    .line 145
    .line 146
    if-nez v2, :cond_8

    .line 147
    .line 148
    new-instance v2, LO/E$d;

    .line 149
    .line 150
    invoke-direct {v2}, LO/E;-><init>()V

    .line 151
    .line 152
    .line 153
    iput-wide v7, v2, LO/E$d;->a:J

    .line 154
    .line 155
    iput-object v2, v0, LO/T;->b0:LO/E$d;

    .line 156
    .line 157
    :cond_8
    iget-wide v3, v1, Li1/x;->a:J

    .line 158
    .line 159
    iput-wide v3, v2, LO/E$d;->a:J

    .line 160
    .line 161
    iput-object v2, v0, LO/T;->e0:LO/E;

    .line 162
    .line 163
    return-void

    .line 164
    :cond_9
    instance-of v6, v4, LO/E$c;

    .line 165
    .line 166
    if-eqz v6, :cond_1f

    .line 167
    .line 168
    check-cast v4, LO/E$c;

    .line 169
    .line 170
    sget-object v6, Li1/p;->Initial:Li1/p;

    .line 171
    .line 172
    if-ne v2, v6, :cond_a

    .line 173
    .line 174
    goto/16 :goto_11

    .line 175
    .line 176
    :cond_a
    iget-object v6, v1, Li1/o;->a:Ljava/lang/Object;

    .line 177
    .line 178
    move-object v9, v6

    .line 179
    check-cast v9, Ljava/util/Collection;

    .line 180
    .line 181
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 182
    .line 183
    .line 184
    move-result v9

    .line 185
    move v10, v5

    .line 186
    :goto_1
    if-ge v10, v9, :cond_c

    .line 187
    .line 188
    invoke-interface {v6, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v12

    .line 192
    move-object v13, v12

    .line 193
    check-cast v13, Li1/x;

    .line 194
    .line 195
    iget-wide v13, v13, Li1/x;->a:J

    .line 196
    .line 197
    move-object/from16 p4, v12

    .line 198
    .line 199
    iget-wide v11, v4, LO/E$c;->b:J

    .line 200
    .line 201
    invoke-static {v13, v14, v11, v12}, Li1/w;->a(JJ)Z

    .line 202
    .line 203
    .line 204
    move-result v11

    .line 205
    if-eqz v11, :cond_b

    .line 206
    .line 207
    move-object/from16 v12, p4

    .line 208
    .line 209
    goto :goto_2

    .line 210
    :cond_b
    add-int/lit8 v10, v10, 0x1

    .line 211
    .line 212
    goto :goto_1

    .line 213
    :cond_c
    const/4 v12, 0x0

    .line 214
    :goto_2
    check-cast v12, Li1/x;

    .line 215
    .line 216
    iget-object v1, v1, Li1/o;->a:Ljava/lang/Object;

    .line 217
    .line 218
    if-nez v12, :cond_10

    .line 219
    .line 220
    move-object v6, v1

    .line 221
    check-cast v6, Ljava/util/Collection;

    .line 222
    .line 223
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 224
    .line 225
    .line 226
    move-result v6

    .line 227
    move v9, v5

    .line 228
    :goto_3
    if-ge v9, v6, :cond_e

    .line 229
    .line 230
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v10

    .line 234
    move-object v11, v10

    .line 235
    check-cast v11, Li1/x;

    .line 236
    .line 237
    iget-boolean v11, v11, Li1/x;->d:Z

    .line 238
    .line 239
    if-eqz v11, :cond_d

    .line 240
    .line 241
    goto :goto_4

    .line 242
    :cond_d
    add-int/lit8 v9, v9, 0x1

    .line 243
    .line 244
    goto :goto_3

    .line 245
    :cond_e
    const/4 v10, 0x0

    .line 246
    :goto_4
    move-object v12, v10

    .line 247
    check-cast v12, Li1/x;

    .line 248
    .line 249
    if-nez v12, :cond_f

    .line 250
    .line 251
    invoke-virtual {v0}, LO/T;->z2()V

    .line 252
    .line 253
    .line 254
    return-void

    .line 255
    :cond_f
    iget-wide v9, v12, Li1/x;->a:J

    .line 256
    .line 257
    iput-wide v9, v4, LO/E$c;->b:J

    .line 258
    .line 259
    :cond_10
    sget-object v6, Li1/p;->Main:Li1/p;

    .line 260
    .line 261
    const-string v9, "AwaitTouchSlop.touchSlopDetector was not initialized"

    .line 262
    .line 263
    const-string v10, "AwaitTouchSlop.initialDown was not initialized"

    .line 264
    .line 265
    if-ne v2, v6, :cond_1b

    .line 266
    .line 267
    invoke-virtual {v12}, Li1/x;->b()Z

    .line 268
    .line 269
    .line 270
    move-result v6

    .line 271
    if-nez v6, :cond_18

    .line 272
    .line 273
    invoke-static {v12}, LOc/c;->g(Li1/x;)Z

    .line 274
    .line 275
    .line 276
    move-result v6

    .line 277
    if-eqz v6, :cond_14

    .line 278
    .line 279
    move-object v3, v1

    .line 280
    check-cast v3, Ljava/util/Collection;

    .line 281
    .line 282
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 283
    .line 284
    .line 285
    move-result v3

    .line 286
    move v6, v5

    .line 287
    :goto_5
    if-ge v6, v3, :cond_12

    .line 288
    .line 289
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object v7

    .line 293
    move-object v8, v7

    .line 294
    check-cast v8, Li1/x;

    .line 295
    .line 296
    iget-boolean v8, v8, Li1/x;->d:Z

    .line 297
    .line 298
    if-eqz v8, :cond_11

    .line 299
    .line 300
    move-object v11, v7

    .line 301
    goto :goto_6

    .line 302
    :cond_11
    add-int/lit8 v6, v6, 0x1

    .line 303
    .line 304
    goto :goto_5

    .line 305
    :cond_12
    const/4 v11, 0x0

    .line 306
    :goto_6
    check-cast v11, Li1/x;

    .line 307
    .line 308
    if-nez v11, :cond_13

    .line 309
    .line 310
    invoke-virtual {v0}, LO/T;->z2()V

    .line 311
    .line 312
    .line 313
    goto/16 :goto_7

    .line 314
    .line 315
    :cond_13
    iget-wide v6, v11, Li1/x;->a:J

    .line 316
    .line 317
    iput-wide v6, v4, LO/E$c;->b:J

    .line 318
    .line 319
    goto/16 :goto_7

    .line 320
    .line 321
    :cond_14
    sget-object v1, Lp1/o0;->s:Lz0/E1;

    .line 322
    .line 323
    invoke-static {v0, v1}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object v1

    .line 327
    check-cast v1, Lp1/p1;

    .line 328
    .line 329
    iget v6, v12, Li1/x;->i:I

    .line 330
    .line 331
    invoke-static {v1, v6}, LO/S;->i(Lp1/p1;I)F

    .line 332
    .line 333
    .line 334
    move-result v18

    .line 335
    iget-object v13, v0, LO/T;->h0:LO/x1;

    .line 336
    .line 337
    if-eqz v13, :cond_17

    .line 338
    .line 339
    iget-wide v14, v12, Li1/x;->c:J

    .line 340
    .line 341
    iget-wide v5, v12, Li1/x;->g:J

    .line 342
    .line 343
    move-wide/from16 v16, v5

    .line 344
    .line 345
    invoke-virtual/range {v13 .. v18}, LO/x1;->a(JJF)J

    .line 346
    .line 347
    .line 348
    move-result-wide v5

    .line 349
    const-wide v13, 0x7fffffff7fffffffL

    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    and-long/2addr v13, v5

    .line 355
    const-wide v15, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    cmp-long v1, v13, v15

    .line 361
    .line 362
    if-eqz v1, :cond_16

    .line 363
    .line 364
    invoke-virtual {v12}, Li1/x;->a()V

    .line 365
    .line 366
    .line 367
    iget-object v1, v4, LO/E$c;->a:Li1/x;

    .line 368
    .line 369
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 370
    .line 371
    .line 372
    invoke-virtual {v0, v1, v12, v5, v6}, LO/T;->I2(Li1/x;Li1/x;J)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v0, v12, v5, v6}, LO/T;->H2(Li1/x;J)V

    .line 376
    .line 377
    .line 378
    iget-object v1, v0, LO/T;->b0:LO/E$d;

    .line 379
    .line 380
    if-nez v1, :cond_15

    .line 381
    .line 382
    new-instance v1, LO/E$d;

    .line 383
    .line 384
    invoke-direct {v1}, LO/E;-><init>()V

    .line 385
    .line 386
    .line 387
    iput-wide v7, v1, LO/E$d;->a:J

    .line 388
    .line 389
    iput-object v1, v0, LO/T;->b0:LO/E$d;

    .line 390
    .line 391
    :cond_15
    iget-wide v5, v12, Li1/x;->a:J

    .line 392
    .line 393
    iput-wide v5, v1, LO/E$d;->a:J

    .line 394
    .line 395
    iput-object v1, v0, LO/T;->e0:LO/E;

    .line 396
    .line 397
    goto :goto_7

    .line 398
    :cond_16
    iput-boolean v3, v4, LO/E$c;->c:Z

    .line 399
    .line 400
    goto :goto_7

    .line 401
    :cond_17
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 402
    .line 403
    const-string v1, "Touch slop detector not initialized."

    .line 404
    .line 405
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 406
    .line 407
    .line 408
    throw v0

    .line 409
    :cond_18
    iget-object v1, v4, LO/E$c;->a:Li1/x;

    .line 410
    .line 411
    if-eqz v1, :cond_1a

    .line 412
    .line 413
    iget-wide v5, v4, LO/E$c;->b:J

    .line 414
    .line 415
    iget-object v3, v0, LO/T;->h0:LO/x1;

    .line 416
    .line 417
    if-eqz v3, :cond_19

    .line 418
    .line 419
    invoke-virtual {v0, v1, v5, v6, v3}, LO/T;->A2(Li1/x;JLO/x1;)V

    .line 420
    .line 421
    .line 422
    goto :goto_7

    .line 423
    :cond_19
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 424
    .line 425
    invoke-direct {v0, v9}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    throw v0

    .line 429
    :cond_1a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 430
    .line 431
    invoke-direct {v0, v10}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 432
    .line 433
    .line 434
    throw v0

    .line 435
    :cond_1b
    :goto_7
    sget-object v1, Li1/p;->Final:Li1/p;

    .line 436
    .line 437
    if-ne v2, v1, :cond_35

    .line 438
    .line 439
    iget-boolean v1, v4, LO/E$c;->c:Z

    .line 440
    .line 441
    if-eqz v1, :cond_35

    .line 442
    .line 443
    invoke-virtual {v12}, Li1/x;->b()Z

    .line 444
    .line 445
    .line 446
    move-result v1

    .line 447
    if-eqz v1, :cond_1e

    .line 448
    .line 449
    iget-object v1, v4, LO/E$c;->a:Li1/x;

    .line 450
    .line 451
    if-eqz v1, :cond_1d

    .line 452
    .line 453
    iget-wide v2, v4, LO/E$c;->b:J

    .line 454
    .line 455
    iget-object v4, v0, LO/T;->h0:LO/x1;

    .line 456
    .line 457
    if-eqz v4, :cond_1c

    .line 458
    .line 459
    invoke-virtual {v0, v1, v2, v3, v4}, LO/T;->A2(Li1/x;JLO/x1;)V

    .line 460
    .line 461
    .line 462
    return-void

    .line 463
    :cond_1c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 464
    .line 465
    invoke-direct {v0, v9}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 466
    .line 467
    .line 468
    throw v0

    .line 469
    :cond_1d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 470
    .line 471
    invoke-direct {v0, v10}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 472
    .line 473
    .line 474
    throw v0

    .line 475
    :cond_1e
    const/4 v0, 0x0

    .line 476
    iput-boolean v0, v4, LO/E$c;->c:Z

    .line 477
    .line 478
    return-void

    .line 479
    :cond_1f
    instance-of v5, v4, LO/E$b;

    .line 480
    .line 481
    if-eqz v5, :cond_27

    .line 482
    .line 483
    check-cast v4, LO/E$b;

    .line 484
    .line 485
    sget-object v5, Li1/p;->Final:Li1/p;

    .line 486
    .line 487
    if-eq v2, v5, :cond_20

    .line 488
    .line 489
    goto/16 :goto_11

    .line 490
    .line 491
    :cond_20
    iget-object v2, v1, Li1/o;->a:Ljava/lang/Object;

    .line 492
    .line 493
    move-object v5, v2

    .line 494
    check-cast v5, Ljava/util/Collection;

    .line 495
    .line 496
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 497
    .line 498
    .line 499
    move-result v5

    .line 500
    const/4 v6, 0x0

    .line 501
    :goto_8
    if-ge v6, v5, :cond_22

    .line 502
    .line 503
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 504
    .line 505
    .line 506
    move-result-object v7

    .line 507
    check-cast v7, Li1/x;

    .line 508
    .line 509
    invoke-virtual {v7}, Li1/x;->b()Z

    .line 510
    .line 511
    .line 512
    move-result v7

    .line 513
    if-eqz v7, :cond_21

    .line 514
    .line 515
    const/4 v3, 0x0

    .line 516
    goto :goto_9

    .line 517
    :cond_21
    add-int/lit8 v6, v6, 0x1

    .line 518
    .line 519
    goto :goto_8

    .line 520
    :cond_22
    :goto_9
    iget-object v1, v1, Li1/o;->a:Ljava/lang/Object;

    .line 521
    .line 522
    move-object v2, v1

    .line 523
    check-cast v2, Ljava/util/Collection;

    .line 524
    .line 525
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 526
    .line 527
    .line 528
    move-result v2

    .line 529
    const/4 v5, 0x0

    .line 530
    :goto_a
    if-ge v5, v2, :cond_26

    .line 531
    .line 532
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 533
    .line 534
    .line 535
    move-result-object v6

    .line 536
    check-cast v6, Li1/x;

    .line 537
    .line 538
    iget-boolean v6, v6, Li1/x;->d:Z

    .line 539
    .line 540
    if-eqz v6, :cond_25

    .line 541
    .line 542
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 543
    .line 544
    .line 545
    move-result v2

    .line 546
    if-eqz v2, :cond_23

    .line 547
    .line 548
    goto :goto_b

    .line 549
    :cond_23
    if-eqz v3, :cond_35

    .line 550
    .line 551
    invoke-static {v1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 552
    .line 553
    .line 554
    move-result-object v1

    .line 555
    check-cast v1, Li1/x;

    .line 556
    .line 557
    iget-wide v1, v1, Li1/x;->c:J

    .line 558
    .line 559
    iget-object v3, v4, LO/E$b;->a:Li1/x;

    .line 560
    .line 561
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 562
    .line 563
    .line 564
    iget-wide v5, v3, Li1/x;->c:J

    .line 565
    .line 566
    invoke-static {v1, v2, v5, v6}, LU0/c;->e(JJ)J

    .line 567
    .line 568
    .line 569
    move-result-wide v1

    .line 570
    move-wide v2, v1

    .line 571
    iget-object v1, v4, LO/E$b;->a:Li1/x;

    .line 572
    .line 573
    if-eqz v1, :cond_24

    .line 574
    .line 575
    move-wide v5, v2

    .line 576
    iget-wide v2, v4, LO/E$b;->b:J

    .line 577
    .line 578
    move-wide v4, v5

    .line 579
    const/16 v6, 0x8

    .line 580
    .line 581
    invoke-static/range {v0 .. v6}, LO/T;->B2(LO/T;Li1/x;JJI)V

    .line 582
    .line 583
    .line 584
    return-void

    .line 585
    :cond_24
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 586
    .line 587
    const-string v1, "AwaitGesturePickup.initialDown was not initialized."

    .line 588
    .line 589
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 590
    .line 591
    .line 592
    throw v0

    .line 593
    :cond_25
    add-int/lit8 v5, v5, 0x1

    .line 594
    .line 595
    goto :goto_a

    .line 596
    :cond_26
    :goto_b
    invoke-virtual {v0}, LO/T;->z2()V

    .line 597
    .line 598
    .line 599
    return-void

    .line 600
    :cond_27
    instance-of v5, v4, LO/E$d;

    .line 601
    .line 602
    if-eqz v5, :cond_33

    .line 603
    .line 604
    check-cast v4, LO/E$d;

    .line 605
    .line 606
    sget-object v5, Li1/p;->Main:Li1/p;

    .line 607
    .line 608
    if-eq v2, v5, :cond_28

    .line 609
    .line 610
    goto/16 :goto_11

    .line 611
    .line 612
    :cond_28
    iget-wide v5, v4, LO/E$d;->a:J

    .line 613
    .line 614
    iget-object v2, v1, Li1/o;->a:Ljava/lang/Object;

    .line 615
    .line 616
    move-object v7, v2

    .line 617
    check-cast v7, Ljava/util/Collection;

    .line 618
    .line 619
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 620
    .line 621
    .line 622
    move-result v7

    .line 623
    const/4 v8, 0x0

    .line 624
    :goto_c
    if-ge v8, v7, :cond_2a

    .line 625
    .line 626
    invoke-interface {v2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 627
    .line 628
    .line 629
    move-result-object v11

    .line 630
    move-object v12, v11

    .line 631
    check-cast v12, Li1/x;

    .line 632
    .line 633
    iget-wide v12, v12, Li1/x;->a:J

    .line 634
    .line 635
    invoke-static {v12, v13, v5, v6}, Li1/w;->a(JJ)Z

    .line 636
    .line 637
    .line 638
    move-result v12

    .line 639
    if-eqz v12, :cond_29

    .line 640
    .line 641
    goto :goto_d

    .line 642
    :cond_29
    add-int/lit8 v8, v8, 0x1

    .line 643
    .line 644
    goto :goto_c

    .line 645
    :cond_2a
    const/4 v11, 0x0

    .line 646
    :goto_d
    check-cast v11, Li1/x;

    .line 647
    .line 648
    if-nez v11, :cond_2b

    .line 649
    .line 650
    goto/16 :goto_11

    .line 651
    .line 652
    :cond_2b
    invoke-static {v11}, LOc/c;->g(Li1/x;)Z

    .line 653
    .line 654
    .line 655
    move-result v2

    .line 656
    if-eqz v2, :cond_30

    .line 657
    .line 658
    iget-object v1, v1, Li1/o;->a:Ljava/lang/Object;

    .line 659
    .line 660
    move-object v2, v1

    .line 661
    check-cast v2, Ljava/util/Collection;

    .line 662
    .line 663
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 664
    .line 665
    .line 666
    move-result v2

    .line 667
    const/4 v3, 0x0

    .line 668
    :goto_e
    if-ge v3, v2, :cond_2d

    .line 669
    .line 670
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 671
    .line 672
    .line 673
    move-result-object v5

    .line 674
    move-object v6, v5

    .line 675
    check-cast v6, Li1/x;

    .line 676
    .line 677
    iget-boolean v6, v6, Li1/x;->d:Z

    .line 678
    .line 679
    if-eqz v6, :cond_2c

    .line 680
    .line 681
    goto :goto_f

    .line 682
    :cond_2c
    add-int/lit8 v3, v3, 0x1

    .line 683
    .line 684
    goto :goto_e

    .line 685
    :cond_2d
    const/4 v5, 0x0

    .line 686
    :goto_f
    check-cast v5, Li1/x;

    .line 687
    .line 688
    if-nez v5, :cond_2f

    .line 689
    .line 690
    invoke-virtual {v11}, Li1/x;->b()Z

    .line 691
    .line 692
    .line 693
    move-result v1

    .line 694
    if-nez v1, :cond_2e

    .line 695
    .line 696
    invoke-static {v11}, LOc/c;->g(Li1/x;)Z

    .line 697
    .line 698
    .line 699
    move-result v1

    .line 700
    if-eqz v1, :cond_2e

    .line 701
    .line 702
    invoke-virtual {v0}, LO/T;->G2()LWi/v;

    .line 703
    .line 704
    .line 705
    move-result-object v1

    .line 706
    invoke-static {v1, v11, v9, v10}, Lcom/apple/android/music/library3/librarypin/p;->c(LWi/v;Li1/x;J)V

    .line 707
    .line 708
    .line 709
    sget-object v1, Lp1/o0;->s:Lz0/E1;

    .line 710
    .line 711
    invoke-static {v0, v1}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 712
    .line 713
    .line 714
    move-result-object v1

    .line 715
    check-cast v1, Lp1/p1;

    .line 716
    .line 717
    invoke-interface {v1}, Lp1/p1;->f()F

    .line 718
    .line 719
    .line 720
    move-result v1

    .line 721
    invoke-virtual {v0}, LO/T;->G2()LWi/v;

    .line 722
    .line 723
    .line 724
    move-result-object v2

    .line 725
    invoke-static {v1, v1}, LJi/e;->b(FF)J

    .line 726
    .line 727
    .line 728
    move-result-wide v3

    .line 729
    invoke-virtual {v2, v3, v4}, LWi/v;->c(J)J

    .line 730
    .line 731
    .line 732
    move-result-wide v1

    .line 733
    invoke-virtual {v0}, LO/T;->G2()LWi/v;

    .line 734
    .line 735
    .line 736
    move-result-object v3

    .line 737
    iget-object v3, v3, LWi/v;->c:Ljava/lang/Object;

    .line 738
    .line 739
    check-cast v3, Lj1/b;

    .line 740
    .line 741
    iget-object v4, v3, Lj1/b;->a:Lj1/d;

    .line 742
    .line 743
    iget-object v5, v4, Lj1/d;->d:[Lj1/a;

    .line 744
    .line 745
    const/4 v6, 0x0

    .line 746
    invoke-static {v5, v6}, Lla/f0;->y([Ljava/lang/Object;LUj/y;)V

    .line 747
    .line 748
    .line 749
    const/4 v5, 0x0

    .line 750
    iput v5, v4, Lj1/d;->e:I

    .line 751
    .line 752
    iget-object v4, v3, Lj1/b;->b:Lj1/d;

    .line 753
    .line 754
    iget-object v7, v4, Lj1/d;->d:[Lj1/a;

    .line 755
    .line 756
    invoke-static {v7, v6}, Lla/f0;->y([Ljava/lang/Object;LUj/y;)V

    .line 757
    .line 758
    .line 759
    iput v5, v4, Lj1/d;->e:I

    .line 760
    .line 761
    iput-wide v9, v3, Lj1/b;->c:J

    .line 762
    .line 763
    invoke-virtual {v0}, LO/T;->F2()LPj/h;

    .line 764
    .line 765
    .line 766
    move-result-object v3

    .line 767
    new-instance v4, LO/F$d;

    .line 768
    .line 769
    invoke-static {v1, v2}, LO/a0;->b(J)J

    .line 770
    .line 771
    .line 772
    move-result-wide v1

    .line 773
    invoke-direct {v4, v1, v2, v5}, LO/F$d;-><init>(JZ)V

    .line 774
    .line 775
    .line 776
    invoke-interface {v3, v4}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 777
    .line 778
    .line 779
    iput-boolean v5, v0, LO/T;->Z:Z

    .line 780
    .line 781
    goto :goto_10

    .line 782
    :cond_2e
    invoke-virtual {v0}, LO/T;->F2()LPj/h;

    .line 783
    .line 784
    .line 785
    move-result-object v1

    .line 786
    sget-object v2, LO/F$a;->a:LO/F$a;

    .line 787
    .line 788
    invoke-interface {v1, v2}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 789
    .line 790
    .line 791
    :goto_10
    invoke-virtual {v0}, LO/T;->z2()V

    .line 792
    .line 793
    .line 794
    return-void

    .line 795
    :cond_2f
    iget-wide v0, v5, Li1/x;->a:J

    .line 796
    .line 797
    iput-wide v0, v4, LO/E$d;->a:J

    .line 798
    .line 799
    return-void

    .line 800
    :cond_30
    invoke-virtual {v11}, Li1/x;->b()Z

    .line 801
    .line 802
    .line 803
    move-result v1

    .line 804
    if-eqz v1, :cond_31

    .line 805
    .line 806
    invoke-virtual {v0}, LO/T;->F2()LPj/h;

    .line 807
    .line 808
    .line 809
    move-result-object v0

    .line 810
    sget-object v1, LO/F$a;->a:LO/F$a;

    .line 811
    .line 812
    invoke-interface {v0, v1}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 813
    .line 814
    .line 815
    return-void

    .line 816
    :cond_31
    invoke-static {v11, v3}, LOc/c;->m(Li1/x;Z)J

    .line 817
    .line 818
    .line 819
    move-result-wide v1

    .line 820
    invoke-static {v1, v2}, LU0/c;->c(J)F

    .line 821
    .line 822
    .line 823
    move-result v1

    .line 824
    const/4 v2, 0x0

    .line 825
    cmpg-float v1, v1, v2

    .line 826
    .line 827
    if-nez v1, :cond_32

    .line 828
    .line 829
    goto :goto_11

    .line 830
    :cond_32
    const/4 v5, 0x0

    .line 831
    invoke-static {v11, v5}, LOc/c;->m(Li1/x;Z)J

    .line 832
    .line 833
    .line 834
    move-result-wide v1

    .line 835
    invoke-virtual {v0, v11, v1, v2}, LO/T;->H2(Li1/x;J)V

    .line 836
    .line 837
    .line 838
    invoke-virtual {v11}, Li1/x;->a()V

    .line 839
    .line 840
    .line 841
    return-void

    .line 842
    :cond_33
    new-instance v0, Lai/n;

    .line 843
    .line 844
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 845
    .line 846
    .line 847
    throw v0

    .line 848
    :cond_34
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 849
    .line 850
    const-string v1, "currentDragState should not be null"

    .line 851
    .line 852
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 853
    .line 854
    .line 855
    throw v0

    .line 856
    :cond_35
    :goto_11
    return-void
.end method

.method public final x2()V
    .locals 3

    .line 1
    iget-object v0, p0, LO/T;->X:LQ/b;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, LO/T;->V:LQ/k;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v2, LQ/a;

    .line 10
    .line 11
    invoke-direct {v2, v0}, LQ/a;-><init>(LQ/b;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v1, v2}, LQ/k;->a(LQ/j;)Z

    .line 15
    .line 16
    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, LO/T;->X:LQ/b;

    .line 19
    .line 20
    :cond_1
    return-void
.end method

.method public abstract y2(LO/T$b$a;LO/T$b;)Ljava/lang/Object;
.end method

.method public final z2()V
    .locals 3

    .line 1
    iget-object v0, p0, LO/T;->a0:LO/E$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, LO/E$a;

    .line 7
    .line 8
    invoke-direct {v0, v1}, LO/E$a;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LO/T;->a0:LO/E$a;

    .line 12
    .line 13
    :cond_0
    sget-object v2, LO/E$a$a;->NotInitialized:LO/E$a$a;

    .line 14
    .line 15
    iput-object v2, v0, LO/E$a;->a:LO/E$a$a;

    .line 16
    .line 17
    iput-boolean v1, v0, LO/E$a;->b:Z

    .line 18
    .line 19
    iput-object v0, p0, LO/T;->e0:LO/E;

    .line 20
    .line 21
    return-void
.end method
