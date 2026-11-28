.class public final LK/M0;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/t;
.implements Lo1/r;
.implements Lo1/G0;
.implements Lo1/k0;


# instance fields
.field public L:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "LO1/c;",
            "LU0/c;",
            ">;"
        }
    .end annotation
.end field

.field public M:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "LO1/h;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public Q:F

.field public T:Z

.field public U:J

.field public V:F

.field public W:F

.field public X:Z

.field public Y:LK/c1;

.field public Z:Landroid/view/View;

.field public a0:LO1/c;

.field public b0:LK/b1;

.field public final c0:Lz0/C0;

.field public d0:Lz0/M;

.field public e0:J

.field public f0:LO1/l;

.field public g0:LPj/c;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Loi/l;Loi/l;FZJFFZLK/c1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 2
    iput-object p1, p0, LK/M0;->L:Loi/l;

    .line 3
    iput-object p2, p0, LK/M0;->M:Loi/l;

    .line 4
    iput p3, p0, LK/M0;->Q:F

    .line 5
    iput-boolean p4, p0, LK/M0;->T:Z

    .line 6
    iput-wide p5, p0, LK/M0;->U:J

    .line 7
    iput p7, p0, LK/M0;->V:F

    .line 8
    iput p8, p0, LK/M0;->W:F

    .line 9
    iput-boolean p9, p0, LK/M0;->X:Z

    .line 10
    iput-object p10, p0, LK/M0;->Y:LK/c1;

    .line 11
    sget-object p1, Lz0/v0;->a:Lz0/v0;

    .line 12
    new-instance p2, Lz0/C0;

    const/4 p3, 0x0

    .line 13
    invoke-direct {p2, p3, p1}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 14
    iput-object p2, p0, LK/M0;->c0:Lz0/C0;

    const-wide p1, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 15
    iput-wide p1, p0, LK/M0;->e0:J

    return-void
.end method


# virtual methods
.method public final I0(Lw1/L;)V
    .locals 3

    .line 1
    sget-object v0, LK/N0;->a:Lw1/K;

    .line 2
    .line 3
    new-instance v1, LK/L0;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, v2}, LK/L0;-><init>(Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, v0, v1}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final i(Lo1/H;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lo1/H;->Z1()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LK/M0;->g0:LPj/c;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    invoke-interface {p0, p1}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final j2()V
    .locals 4

    .line 1
    invoke-virtual {p0}, LK/M0;->u0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x7

    .line 7
    invoke-static {v0, v2, v1}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, LK/M0;->g0:LPj/c;

    .line 12
    .line 13
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v2, LNj/I;->UNDISPATCHED:LNj/I;

    .line 18
    .line 19
    new-instance v3, LK/M0$a;

    .line 20
    .line 21
    invoke-direct {v3, p0, v1}, LK/M0$a;-><init>(LK/M0;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    const/4 p0, 0x1

    .line 25
    invoke-static {v0, v1, v2, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final k2()V
    .locals 1

    .line 1
    iget-object v0, p0, LK/M0;->b0:LK/b1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LK/b1;->dismiss()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LK/M0;->b0:LK/b1;

    .line 10
    .line 11
    return-void
.end method

.method public final m(Lo1/d0;)V
    .locals 0

    .line 1
    iget-object p0, p0, LK/M0;->c0:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final r2()J
    .locals 2

    .line 1
    iget-object v0, p0, LK/M0;->d0:Lz0/M;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LF7/j;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, p0, v1}, LF7/j;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LK/M0;->d0:Lz0/M;

    .line 16
    .line 17
    :cond_0
    iget-object p0, p0, LK/M0;->d0:Lz0/M;

    .line 18
    .line 19
    if-eqz p0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, LU0/c;

    .line 26
    .line 27
    iget-wide v0, p0, LU0/c;->a:J

    .line 28
    .line 29
    return-wide v0

    .line 30
    :cond_1
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    return-wide v0
.end method

.method public final s2()V
    .locals 11

    .line 1
    iget-object v0, p0, LK/M0;->b0:LK/b1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LK/b1;->dismiss()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, LK/M0;->Z:Landroid/view/View;

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-static {p0}, Lo1/l;->a(Lo1/j;)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_1
    move-object v2, v0

    .line 17
    iput-object v2, p0, LK/M0;->Z:Landroid/view/View;

    .line 18
    .line 19
    iget-object v0, p0, LK/M0;->a0:LO1/c;

    .line 20
    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v0, v0, Lo1/E;->b0:LO1/c;

    .line 28
    .line 29
    :cond_2
    move-object v9, v0

    .line 30
    iput-object v9, p0, LK/M0;->a0:LO1/c;

    .line 31
    .line 32
    iget-object v1, p0, LK/M0;->Y:LK/c1;

    .line 33
    .line 34
    iget-boolean v3, p0, LK/M0;->T:Z

    .line 35
    .line 36
    iget-wide v4, p0, LK/M0;->U:J

    .line 37
    .line 38
    iget v6, p0, LK/M0;->V:F

    .line 39
    .line 40
    iget v7, p0, LK/M0;->W:F

    .line 41
    .line 42
    iget-boolean v8, p0, LK/M0;->X:Z

    .line 43
    .line 44
    iget v10, p0, LK/M0;->Q:F

    .line 45
    .line 46
    invoke-interface/range {v1 .. v10}, LK/c1;->a(Landroid/view/View;ZJFFZLO1/c;F)LK/b1;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iput-object v0, p0, LK/M0;->b0:LK/b1;

    .line 51
    .line 52
    invoke-virtual {p0}, LK/M0;->u2()V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final t2()V
    .locals 12

    .line 1
    iget-object v0, p0, LK/M0;->a0:LO1/c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v0, v0, Lo1/E;->b0:LO1/c;

    .line 10
    .line 11
    iput-object v0, p0, LK/M0;->a0:LO1/c;

    .line 12
    .line 13
    :cond_0
    iget-object v1, p0, LK/M0;->L:Loi/l;

    .line 14
    .line 15
    invoke-interface {v1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, LU0/c;

    .line 20
    .line 21
    iget-wide v0, v0, LU0/c;->a:J

    .line 22
    .line 23
    const-wide v2, 0x7fffffff7fffffffL

    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    and-long v4, v0, v2

    .line 29
    .line 30
    const-wide v9, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    cmp-long v4, v4, v9

    .line 36
    .line 37
    if-eqz v4, :cond_3

    .line 38
    .line 39
    invoke-virtual {p0}, LK/M0;->r2()J

    .line 40
    .line 41
    .line 42
    move-result-wide v4

    .line 43
    and-long/2addr v2, v4

    .line 44
    cmp-long v2, v2, v9

    .line 45
    .line 46
    if-eqz v2, :cond_3

    .line 47
    .line 48
    invoke-virtual {p0}, LK/M0;->r2()J

    .line 49
    .line 50
    .line 51
    move-result-wide v2

    .line 52
    invoke-static {v2, v3, v0, v1}, LU0/c;->f(JJ)J

    .line 53
    .line 54
    .line 55
    move-result-wide v0

    .line 56
    iput-wide v0, p0, LK/M0;->e0:J

    .line 57
    .line 58
    iget-object v0, p0, LK/M0;->b0:LK/b1;

    .line 59
    .line 60
    if-nez v0, :cond_1

    .line 61
    .line 62
    invoke-virtual {p0}, LK/M0;->s2()V

    .line 63
    .line 64
    .line 65
    :cond_1
    iget-object v6, p0, LK/M0;->b0:LK/b1;

    .line 66
    .line 67
    if-eqz v6, :cond_2

    .line 68
    .line 69
    iget-wide v7, p0, LK/M0;->e0:J

    .line 70
    .line 71
    iget v11, p0, LK/M0;->Q:F

    .line 72
    .line 73
    invoke-interface/range {v6 .. v11}, LK/b1;->b(JJF)V

    .line 74
    .line 75
    .line 76
    :cond_2
    invoke-virtual {p0}, LK/M0;->u2()V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_3
    iput-wide v9, p0, LK/M0;->e0:J

    .line 81
    .line 82
    iget-object p0, p0, LK/M0;->b0:LK/b1;

    .line 83
    .line 84
    if-eqz p0, :cond_4

    .line 85
    .line 86
    invoke-interface {p0}, LK/b1;->dismiss()V

    .line 87
    .line 88
    .line 89
    :cond_4
    return-void
.end method

.method public final u0()V
    .locals 2

    .line 1
    new-instance v0, LK/K0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LK/K0;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0, v0}, Lo1/l0;->a(LO0/i$c;Loi/a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final u2()V
    .locals 5

    .line 1
    iget-object v0, p0, LK/M0;->b0:LK/b1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v1, p0, LK/M0;->a0:LO1/c;

    .line 7
    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_1
    invoke-interface {v0}, LK/b1;->a()J

    .line 12
    .line 13
    .line 14
    move-result-wide v2

    .line 15
    iget-object v4, p0, LK/M0;->f0:LO1/l;

    .line 16
    .line 17
    invoke-static {v2, v3, v4}, LO1/l;->a(JLjava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_3

    .line 22
    .line 23
    iget-object v2, p0, LK/M0;->M:Loi/l;

    .line 24
    .line 25
    if-eqz v2, :cond_2

    .line 26
    .line 27
    invoke-interface {v0}, LK/b1;->a()J

    .line 28
    .line 29
    .line 30
    move-result-wide v3

    .line 31
    invoke-static {v3, v4}, LO1/m;->c(J)J

    .line 32
    .line 33
    .line 34
    move-result-wide v3

    .line 35
    invoke-interface {v1, v3, v4}, LO1/c;->C(J)J

    .line 36
    .line 37
    .line 38
    move-result-wide v3

    .line 39
    new-instance v1, LO1/h;

    .line 40
    .line 41
    invoke-direct {v1, v3, v4}, LO1/h;-><init>(J)V

    .line 42
    .line 43
    .line 44
    invoke-interface {v2, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    :cond_2
    invoke-interface {v0}, LK/b1;->a()J

    .line 48
    .line 49
    .line 50
    move-result-wide v0

    .line 51
    new-instance v2, LO1/l;

    .line 52
    .line 53
    invoke-direct {v2, v0, v1}, LO1/l;-><init>(J)V

    .line 54
    .line 55
    .line 56
    iput-object v2, p0, LK/M0;->f0:LO1/l;

    .line 57
    .line 58
    :cond_3
    :goto_0
    return-void
.end method
