.class public final Lmh/k;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/h;
.implements Lo1/t;
.implements Lo1/A;
.implements Lo1/k0;
.implements Lo1/r;
.implements Lo1/L0;
.implements Lmh/o;


# instance fields
.field public L:Lmh/w;

.field public M:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "Lmh/o;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public Q:I

.field public T:Lmh/p;

.field public U:Lmh/x;

.field public V:Lmh/x;

.field public W:J

.field public X:LU0/d;

.field public Y:Ljava/lang/Object;

.field public Z:J

.field public a0:J

.field public b0:J

.field public c0:F

.field public d0:F

.field public final e0:J

.field public f0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lmh/z;",
            ">;"
        }
    .end annotation
.end field

.field public final g0:Lmh/z;

.field public final h0:F

.field public i0:Lmh/q$a;

.field public j0:Landroid/view/WindowId;

.field public k0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lmh/g;",
            ">;"
        }
    .end annotation
.end field

.field public final l0:Lai/t;

.field public m0:Lmh/a;

.field public n0:LV0/a0$a;

.field public final o0:Lmh/j;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    sget-object v0, Lmh/x;->f:Lmh/x;

    const/4 v1, 0x0

    .line 2
    invoke-direct {p0, v1, v0, v1}, Lmh/k;-><init>(Lmh/w;Lmh/x;Loi/l;)V

    return-void
.end method

.method public constructor <init>(Lmh/w;Lmh/x;Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lmh/w;",
            "Lmh/x;",
            "Loi/l<",
            "-",
            "Lmh/o;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    const-string v0, "style"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 4
    iput-object p1, p0, Lmh/k;->L:Lmh/w;

    .line 5
    iput-object p3, p0, Lmh/k;->M:Loi/l;

    const/4 p1, 0x0

    .line 6
    iput p1, p0, Lmh/k;->Q:I

    .line 7
    invoke-static {p0}, Lmh/m;->e(Lmh/k;)Z

    .line 8
    sget-object p1, Lmh/p$c;->a:Lmh/p$c;

    .line 9
    iput-object p1, p0, Lmh/k;->T:Lmh/p;

    .line 10
    sget-object p1, Lmh/x;->f:Lmh/x;

    .line 11
    iput-object p1, p0, Lmh/k;->U:Lmh/x;

    .line 12
    iput-object p2, p0, Lmh/k;->V:Lmh/x;

    const-wide p1, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 13
    iput-wide p1, p0, Lmh/k;->W:J

    .line 14
    sget-object p3, LU0/d;->e:LU0/d;

    iput-object p3, p0, Lmh/k;->X:LU0/d;

    .line 15
    sget-object p3, Lbi/y;->a:Lbi/y;

    iput-object p3, p0, Lmh/k;->Y:Ljava/lang/Object;

    .line 16
    iput-wide p1, p0, Lmh/k;->Z:J

    .line 17
    iput-wide p1, p0, Lmh/k;->a0:J

    const-wide/16 p1, 0x0

    .line 18
    iput-wide p1, p0, Lmh/k;->b0:J

    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 19
    iput p1, p0, Lmh/k;->c0:F

    const/high16 p1, -0x40800000    # -1.0f

    .line 20
    iput p1, p0, Lmh/k;->d0:F

    .line 21
    sget-wide p1, LV0/y;->i:J

    .line 22
    iput-wide p1, p0, Lmh/k;->e0:J

    .line 23
    sget-object p1, Lbi/x;->a:Lbi/x;

    iput-object p1, p0, Lmh/k;->f0:Ljava/util/List;

    .line 24
    sget-object p2, Lmh/z;->d:Lmh/z;

    .line 25
    iput-object p2, p0, Lmh/k;->g0:Lmh/z;

    const/high16 p2, 0x3f800000    # 1.0f

    .line 26
    iput p2, p0, Lmh/k;->h0:F

    .line 27
    iput-object p1, p0, Lmh/k;->k0:Ljava/util/List;

    .line 28
    new-instance p1, LSa/j;

    const/4 p2, 0x4

    invoke-direct {p1, p2}, LSa/j;-><init>(I)V

    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    move-result-object p1

    iput-object p1, p0, Lmh/k;->l0:Lai/t;

    .line 29
    new-instance p1, Lmh/V;

    invoke-direct {p1, p0}, Lmh/V;-><init>(Lmh/k;)V

    iput-object p1, p0, Lmh/k;->m0:Lmh/a;

    .line 30
    sget-object p1, Lmh/i;->b:LV0/a0$a;

    .line 31
    iput-object p1, p0, Lmh/k;->n0:LV0/a0$a;

    .line 32
    new-instance p1, Lmh/j;

    invoke-direct {p1, p0}, Lmh/j;-><init>(Lmh/k;)V

    iput-object p1, p0, Lmh/k;->o0:Lmh/j;

    return-void
.end method


# virtual methods
.method public final G1()V
    .locals 2

    .line 1
    iget v0, p0, Lmh/k;->c0:F

    .line 2
    .line 3
    const v1, 0x43a99999    # 339.19998f

    .line 4
    .line 5
    .line 6
    invoke-static {v1, v0}, LO1/f;->e(FF)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget v0, p0, Lmh/k;->Q:I

    .line 13
    .line 14
    or-int/lit8 v0, v0, 0x20

    .line 15
    .line 16
    iput v0, p0, Lmh/k;->Q:I

    .line 17
    .line 18
    iput v1, p0, Lmh/k;->c0:F

    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final J0()V
    .locals 2

    .line 1
    iget v0, p0, Lmh/k;->d0:F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    cmpg-float v0, v1, v0

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget v0, p0, Lmh/k;->Q:I

    .line 10
    .line 11
    or-int/lit8 v0, v0, 0x40

    .line 12
    .line 13
    iput v0, p0, Lmh/k;->Q:I

    .line 14
    .line 15
    iput v1, p0, Lmh/k;->d0:F

    .line 16
    .line 17
    return-void
.end method

.method public final P1()V
    .locals 3

    .line 1
    iget-object v0, p0, Lmh/k;->n0:LV0/a0$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iget v0, p0, Lmh/k;->Q:I

    .line 11
    .line 12
    const/high16 v2, 0x10000

    .line 13
    .line 14
    or-int/2addr v0, v2

    .line 15
    iput v0, p0, Lmh/k;->Q:I

    .line 16
    .line 17
    iput-object v1, p0, Lmh/k;->n0:LV0/a0$a;

    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final g2()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final i(Lo1/H;)V
    .locals 6

    .line 1
    iget-object v0, p1, Lo1/H;->a:LX0/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    iget-boolean v2, p0, LO0/i$c;->H:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-nez v2, :cond_0

    .line 7
    .line 8
    iput v1, p0, Lmh/k;->Q:I

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    :try_start_1
    invoke-interface {v0}, LX0/e;->c()J

    .line 12
    .line 13
    .line 14
    move-result-wide v2

    .line 15
    const-wide v4, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    cmp-long v2, v2, v4

    .line 21
    .line 22
    if-eqz v2, :cond_6

    .line 23
    .line 24
    iget-wide v2, p0, Lmh/k;->a0:J

    .line 25
    .line 26
    cmp-long v2, v2, v4

    .line 27
    .line 28
    if-eqz v2, :cond_6

    .line 29
    .line 30
    iget-object v2, p0, Lmh/k;->L:Lmh/w;

    .line 31
    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    iget-object v0, p0, Lmh/k;->k0:Ljava/util/List;

    .line 35
    .line 36
    check-cast v0, Ljava/util/Collection;

    .line 37
    .line 38
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_1

    .line 43
    .line 44
    invoke-static {p0, p1}, Lmh/n;->a(Lmh/k;LX0/c;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lmh/k;->m0:Lmh/a;

    .line 48
    .line 49
    invoke-interface {v0, p1}, Lmh/a;->a(LX0/c;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    goto :goto_4

    .line 55
    :cond_1
    :goto_0
    invoke-static {p1}, Lg1/c;->h(Lo1/H;)V

    .line 56
    .line 57
    .line 58
    goto :goto_3

    .line 59
    :cond_2
    invoke-virtual {p0}, Lmh/k;->r2()Lmh/g;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v2}, Lmh/g;->a()LY0/e;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    if-eqz v2, :cond_4

    .line 68
    .line 69
    iget-boolean v3, v2, LY0/e;->s:Z

    .line 70
    .line 71
    if-nez v3, :cond_3

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_3
    const/4 v2, 0x0

    .line 75
    :goto_1
    if-eqz v2, :cond_4

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_4
    invoke-static {p0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-interface {v2}, Lo1/q0;->getGraphicsContext()LV0/I;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-interface {v2}, LV0/I;->c()LY0/e;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    invoke-virtual {p0}, Lmh/k;->r2()Lmh/g;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    iget-object v3, v3, Lmh/g;->f:Lz0/C0;

    .line 95
    .line 96
    invoke-virtual {v3, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :goto_2
    invoke-interface {v0}, LX0/e;->c()J

    .line 100
    .line 101
    .line 102
    move-result-wide v3

    .line 103
    invoke-static {v3, v4}, LO1/m;->b(J)J

    .line 104
    .line 105
    .line 106
    move-result-wide v3

    .line 107
    new-instance v0, LS/o1;

    .line 108
    .line 109
    const/16 v5, 0x9

    .line 110
    .line 111
    invoke-direct {v0, p1, v5}, LS/o1;-><init>(Ljava/lang/Object;I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1, v3, v4, v2, v0}, Lo1/H;->h1(JLY0/e;Loi/l;)V

    .line 115
    .line 116
    .line 117
    invoke-static {p0, p1}, Lmh/n;->a(Lmh/k;LX0/c;)V

    .line 118
    .line 119
    .line 120
    iget-object v0, p0, Lmh/k;->m0:Lmh/a;

    .line 121
    .line 122
    instance-of v0, v0, Lmh/V;

    .line 123
    .line 124
    if-eqz v0, :cond_5

    .line 125
    .line 126
    invoke-static {p1, v2}, LY0/g;->a(LX0/e;LY0/e;)V

    .line 127
    .line 128
    .line 129
    :cond_5
    iget-object v0, p0, Lmh/k;->m0:Lmh/a;

    .line 130
    .line 131
    invoke-interface {v0, p1}, Lmh/a;->a(LX0/c;)V

    .line 132
    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_6
    invoke-static {p1}, Lg1/c;->h(Lo1/H;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 136
    .line 137
    .line 138
    :goto_3
    iput v1, p0, Lmh/k;->Q:I

    .line 139
    .line 140
    return-void

    .line 141
    :goto_4
    iput v1, p0, Lmh/k;->Q:I

    .line 142
    .line 143
    throw p1
.end method

.method public final j(Lm1/A;)V
    .locals 7

    .line 1
    const-string v0, "coordinates"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, LM0/g;->e()Loi/l;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v1, 0x0

    .line 18
    :goto_0
    invoke-static {v0}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    :try_start_0
    iget-wide v3, p0, Lmh/k;->W:J

    .line 23
    .line 24
    const-wide v5, 0x7fffffff7fffffffL

    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    and-long/2addr v3, v5

    .line 30
    const-wide v5, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    cmp-long v3, v3, v5

    .line 36
    .line 37
    if-nez v3, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Lmh/k;->s2(Lm1/A;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :catchall_0
    move-exception p0

    .line 44
    goto :goto_2

    .line 45
    :cond_1
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    invoke-static {v0, v2, v1}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :goto_2
    invoke-static {v0, v2, v1}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 52
    .line 53
    .line 54
    throw p0
.end method

.method public final j1(Lmh/p;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lmh/k;->T:Lmh/p;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iput-object p1, p0, Lmh/k;->T:Lmh/p;

    .line 15
    .line 16
    iget p1, p0, Lmh/k;->Q:I

    .line 17
    .line 18
    or-int/lit8 p1, p1, 0x2

    .line 19
    .line 20
    iput p1, p0, Lmh/k;->Q:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final j2()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lmh/k;->u0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final l0(Lmh/q$a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmh/k;->i0:Lmh/q$a;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lmh/q$a;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, Lmh/k;->Q:I

    .line 10
    .line 11
    or-int/lit16 v0, v0, 0x1000

    .line 12
    .line 13
    iput v0, p0, Lmh/k;->Q:I

    .line 14
    .line 15
    iput-object p1, p0, Lmh/k;->i0:Lmh/q$a;

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final m(Lo1/d0;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lmh/k;->s2(Lm1/A;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final r2()Lmh/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lmh/k;->l0:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lmh/g;

    .line 8
    .line 9
    return-object p0
.end method

.method public final s2(Lm1/A;)V
    .locals 6

    .line 1
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const-string v0, "<this>"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    invoke-interface {p1, v0, v1}, Lm1/A;->y(J)J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    iget-wide v4, p0, Lmh/k;->W:J

    .line 18
    .line 19
    invoke-static {v2, v3, v4, v5}, LU0/c;->b(JJ)Z

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-nez v4, :cond_1

    .line 24
    .line 25
    iget v4, p0, Lmh/k;->Q:I

    .line 26
    .line 27
    or-int/lit8 v4, v4, 0x4

    .line 28
    .line 29
    iput v4, p0, Lmh/k;->Q:I

    .line 30
    .line 31
    iput-wide v2, p0, Lmh/k;->W:J

    .line 32
    .line 33
    :cond_1
    invoke-interface {p1}, Lm1/A;->a()J

    .line 34
    .line 35
    .line 36
    move-result-wide v2

    .line 37
    invoke-static {v2, v3}, LO1/m;->c(J)J

    .line 38
    .line 39
    .line 40
    move-result-wide v2

    .line 41
    iget-wide v4, p0, Lmh/k;->Z:J

    .line 42
    .line 43
    invoke-static {v2, v3, v4, v5}, LU0/f;->a(JJ)Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-nez v4, :cond_2

    .line 48
    .line 49
    iget v4, p0, Lmh/k;->Q:I

    .line 50
    .line 51
    or-int/lit8 v4, v4, 0x10

    .line 52
    .line 53
    iput v4, p0, Lmh/k;->Q:I

    .line 54
    .line 55
    iput-wide v2, p0, Lmh/k;->Z:J

    .line 56
    .line 57
    :cond_2
    sget-object v2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:Lz0/E1;

    .line 58
    .line 59
    invoke-static {p0, v2}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    check-cast v2, Landroid/view/View;

    .line 64
    .line 65
    invoke-virtual {v2}, Landroid/view/View;->getWindowId()Landroid/view/WindowId;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    iput-object v2, p0, Lmh/k;->j0:Landroid/view/WindowId;

    .line 70
    .line 71
    invoke-static {p1}, LGj/a;->m(Lm1/A;)Lm1/A;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-interface {p1, v0, v1}, Lm1/A;->y(J)J

    .line 76
    .line 77
    .line 78
    move-result-wide v0

    .line 79
    invoke-interface {p1}, Lm1/A;->a()J

    .line 80
    .line 81
    .line 82
    move-result-wide v2

    .line 83
    invoke-static {v2, v3}, LO1/m;->c(J)J

    .line 84
    .line 85
    .line 86
    move-result-wide v2

    .line 87
    invoke-static {v0, v1, v2, v3}, LL0/a;->e(JJ)LU0/d;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    iget-object v0, p0, Lmh/k;->X:LU0/d;

    .line 92
    .line 93
    invoke-virtual {p1, v0}, LU0/d;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-nez v0, :cond_3

    .line 98
    .line 99
    iget v0, p0, Lmh/k;->Q:I

    .line 100
    .line 101
    or-int/lit8 v0, v0, 0x4

    .line 102
    .line 103
    iput v0, p0, Lmh/k;->Q:I

    .line 104
    .line 105
    iput-object p1, p0, Lmh/k;->X:LU0/d;

    .line 106
    .line 107
    :cond_3
    invoke-virtual {p0}, Lmh/k;->y2()V

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method public final t2(Lmh/x;Lmh/x;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    iget-object v1, p1, Lmh/x;->b:Ljava/util/List;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object v1, v0

    .line 8
    :goto_0
    if-eqz p2, :cond_1

    .line 9
    .line 10
    iget-object v2, p2, Lmh/x;->b:Ljava/util/List;

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_1
    move-object v2, v0

    .line 14
    :goto_1
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_2

    .line 19
    .line 20
    iget v1, p0, Lmh/k;->Q:I

    .line 21
    .line 22
    or-int/lit16 v1, v1, 0x200

    .line 23
    .line 24
    iput v1, p0, Lmh/k;->Q:I

    .line 25
    .line 26
    :cond_2
    if-eqz p1, :cond_3

    .line 27
    .line 28
    iget-object v1, p1, Lmh/x;->e:Lmh/z;

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_3
    move-object v1, v0

    .line 32
    :goto_2
    if-eqz p2, :cond_4

    .line 33
    .line 34
    iget-object v2, p2, Lmh/x;->e:Lmh/z;

    .line 35
    .line 36
    goto :goto_3

    .line 37
    :cond_4
    move-object v2, v0

    .line 38
    :goto_3
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_5

    .line 43
    .line 44
    iget v1, p0, Lmh/k;->Q:I

    .line 45
    .line 46
    or-int/lit16 v1, v1, 0x200

    .line 47
    .line 48
    iput v1, p0, Lmh/k;->Q:I

    .line 49
    .line 50
    :cond_5
    if-eqz p1, :cond_6

    .line 51
    .line 52
    new-instance v1, LV0/y;

    .line 53
    .line 54
    iget-wide v2, p1, Lmh/x;->a:J

    .line 55
    .line 56
    invoke-direct {v1, v2, v3}, LV0/y;-><init>(J)V

    .line 57
    .line 58
    .line 59
    goto :goto_4

    .line 60
    :cond_6
    move-object v1, v0

    .line 61
    :goto_4
    if-eqz p2, :cond_7

    .line 62
    .line 63
    new-instance v2, LV0/y;

    .line 64
    .line 65
    iget-wide v3, p2, Lmh/x;->a:J

    .line 66
    .line 67
    invoke-direct {v2, v3, v4}, LV0/y;-><init>(J)V

    .line 68
    .line 69
    .line 70
    goto :goto_5

    .line 71
    :cond_7
    move-object v2, v0

    .line 72
    :goto_5
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_8

    .line 77
    .line 78
    iget v1, p0, Lmh/k;->Q:I

    .line 79
    .line 80
    or-int/lit16 v1, v1, 0x100

    .line 81
    .line 82
    iput v1, p0, Lmh/k;->Q:I

    .line 83
    .line 84
    :cond_8
    if-eqz p1, :cond_9

    .line 85
    .line 86
    iget v1, p1, Lmh/x;->d:F

    .line 87
    .line 88
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    goto :goto_6

    .line 93
    :cond_9
    move-object v1, v0

    .line 94
    :goto_6
    if-eqz p2, :cond_a

    .line 95
    .line 96
    iget v2, p2, Lmh/x;->d:F

    .line 97
    .line 98
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    goto :goto_7

    .line 103
    :cond_a
    move-object v2, v0

    .line 104
    :goto_7
    if-nez v1, :cond_b

    .line 105
    .line 106
    if-nez v2, :cond_c

    .line 107
    .line 108
    goto :goto_8

    .line 109
    :cond_b
    if-eqz v2, :cond_c

    .line 110
    .line 111
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    cmpl-float v1, v1, v2

    .line 120
    .line 121
    if-nez v1, :cond_c

    .line 122
    .line 123
    goto :goto_8

    .line 124
    :cond_c
    iget v1, p0, Lmh/k;->Q:I

    .line 125
    .line 126
    or-int/lit8 v1, v1, 0x40

    .line 127
    .line 128
    iput v1, p0, Lmh/k;->Q:I

    .line 129
    .line 130
    :goto_8
    if-eqz p1, :cond_d

    .line 131
    .line 132
    new-instance v1, LO1/f;

    .line 133
    .line 134
    iget p1, p1, Lmh/x;->c:F

    .line 135
    .line 136
    invoke-direct {v1, p1}, LO1/f;-><init>(F)V

    .line 137
    .line 138
    .line 139
    goto :goto_9

    .line 140
    :cond_d
    move-object v1, v0

    .line 141
    :goto_9
    if-eqz p2, :cond_e

    .line 142
    .line 143
    new-instance v0, LO1/f;

    .line 144
    .line 145
    iget p1, p2, Lmh/x;->c:F

    .line 146
    .line 147
    invoke-direct {v0, p1}, LO1/f;-><init>(F)V

    .line 148
    .line 149
    .line 150
    :cond_e
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    if-nez p1, :cond_f

    .line 155
    .line 156
    iget p1, p0, Lmh/k;->Q:I

    .line 157
    .line 158
    or-int/lit8 p1, p1, 0x20

    .line 159
    .line 160
    iput p1, p0, Lmh/k;->Q:I

    .line 161
    .line 162
    :cond_f
    return-void
.end method

.method public final u0()V
    .locals 7

    .line 1
    new-instance v0, Lmh/k$a;

    .line 2
    .line 3
    const-string v5, "updateEffect()V"

    .line 4
    .line 5
    const/4 v6, 0x0

    .line 6
    const/4 v1, 0x0

    .line 7
    const-class v3, Lmh/k;

    .line 8
    .line 9
    const-string v4, "updateEffect"

    .line 10
    .line 11
    move-object v2, p0

    .line 12
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 13
    .line 14
    .line 15
    invoke-static {v2, v0}, Lo1/l0;->a(LO0/i$c;Loi/a;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final u2(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lmh/g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lmh/k;->k0:Ljava/util/List;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    iget v0, p0, Lmh/k;->Q:I

    .line 10
    .line 11
    or-int/lit16 v0, v0, 0x2000

    .line 12
    .line 13
    iput v0, p0, Lmh/k;->Q:I

    .line 14
    .line 15
    iget-object v0, p0, Lmh/k;->k0:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    iget-object v2, p0, Lmh/k;->o0:Lmh/j;

    .line 26
    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Lmh/g;

    .line 34
    .line 35
    iget-object v1, v1, Lmh/g;->e:Ljava/util/LinkedHashSet;

    .line 36
    .line 37
    invoke-interface {v1, v2}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Lmh/g;

    .line 56
    .line 57
    iget-object v1, v1, Lmh/g;->e:Ljava/util/LinkedHashSet;

    .line 58
    .line 59
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    iput-object p1, p0, Lmh/k;->k0:Ljava/util/List;

    .line 64
    .line 65
    :cond_2
    return-void
.end method

.method public final v2(Lmh/a;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lmh/k;->m0:Lmh/a;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lmh/k;->m0:Lmh/a;

    .line 15
    .line 16
    invoke-interface {v0}, Lmh/a;->b()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lmh/k;->m0:Lmh/a;

    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final w2(J)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lmh/k;->b0:J

    .line 2
    .line 3
    invoke-static {p1, p2, v0, v1}, LU0/c;->b(JJ)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, Lmh/k;->Q:I

    .line 10
    .line 11
    const v1, 0x8000

    .line 12
    .line 13
    .line 14
    or-int/2addr v0, v1

    .line 15
    iput v0, p0, Lmh/k;->Q:I

    .line 16
    .line 17
    iput-wide p1, p0, Lmh/k;->b0:J

    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final x()Ljava/lang/Object;
    .locals 0

    .line 1
    sget-object p0, Lmh/A;->Effect:Lmh/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public final x2(J)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lmh/k;->a0:J

    .line 2
    .line 3
    invoke-static {p1, p2, v0, v1}, LU0/f;->a(JJ)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, Lmh/k;->Q:I

    .line 10
    .line 11
    or-int/lit16 v0, v0, 0x4000

    .line 12
    .line 13
    iput v0, p0, Lmh/k;->Q:I

    .line 14
    .line 15
    iput-wide p1, p0, Lmh/k;->a0:J

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final y(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lmh/z;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lmh/k;->f0:Ljava/util/List;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget v0, p0, Lmh/k;->Q:I

    .line 15
    .line 16
    or-int/lit16 v0, v0, 0x200

    .line 17
    .line 18
    iput v0, p0, Lmh/k;->Q:I

    .line 19
    .line 20
    iput-object p1, p0, Lmh/k;->f0:Ljava/util/List;

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final y2()V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "HazeEffectNode-updateEffect"

    .line 4
    .line 5
    invoke-static {v1}, Lu5/a;->b(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    iget-boolean v1, v0, LO0/i$c;->H:Z

    .line 9
    .line 10
    if-eqz v1, :cond_19

    .line 11
    .line 12
    sget-object v1, Lmh/y;->a:Lz0/T;

    .line 13
    .line 14
    invoke-static {v0, v1}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Lmh/x;

    .line 19
    .line 20
    const-string v2, "value"

    .line 21
    .line 22
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v2, v0, Lmh/k;->U:Lmh/x;

    .line 26
    .line 27
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_0

    .line 32
    .line 33
    iget-object v2, v0, Lmh/k;->U:Lmh/x;

    .line 34
    .line 35
    invoke-virtual {v0, v2, v1}, Lmh/k;->t2(Lmh/x;Lmh/x;)V

    .line 36
    .line 37
    .line 38
    iput-object v1, v0, Lmh/k;->U:Lmh/x;

    .line 39
    .line 40
    :cond_0
    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:Lz0/E1;

    .line 41
    .line 42
    invoke-static {v0, v1}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Landroid/view/View;

    .line 47
    .line 48
    invoke-virtual {v1}, Landroid/view/View;->getWindowId()Landroid/view/WindowId;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    iput-object v1, v0, Lmh/k;->j0:Landroid/view/WindowId;

    .line 53
    .line 54
    iget-object v1, v0, Lmh/k;->M:Loi/l;

    .line 55
    .line 56
    if-eqz v1, :cond_1

    .line 57
    .line 58
    invoke-interface {v1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    :cond_1
    iget-object v1, v0, Lmh/k;->L:Lmh/w;

    .line 62
    .line 63
    const/4 v2, 0x0

    .line 64
    const/4 v3, 0x1

    .line 65
    if-eqz v1, :cond_2

    .line 66
    .line 67
    move v1, v3

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    move v1, v2

    .line 70
    :goto_0
    if-eqz v1, :cond_8

    .line 71
    .line 72
    sget-object v5, Lmh/A;->Source:Lmh/A;

    .line 73
    .line 74
    invoke-static {v0, v5}, LR6/b;->h(LO0/i$c;Ljava/lang/Object;)Lo1/L0;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    instance-of v6, v5, Lmh/u;

    .line 79
    .line 80
    if-eqz v6, :cond_3

    .line 81
    .line 82
    check-cast v5, Lmh/u;

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    const/4 v5, 0x0

    .line 86
    :goto_1
    if-eqz v5, :cond_4

    .line 87
    .line 88
    iget-object v6, v5, Lmh/u;->Q:Lmh/w;

    .line 89
    .line 90
    iget-object v7, v0, Lmh/k;->L:Lmh/w;

    .line 91
    .line 92
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    if-eqz v6, :cond_4

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_4
    const/4 v5, 0x0

    .line 100
    :goto_2
    iget-object v6, v0, Lmh/k;->L:Lmh/w;

    .line 101
    .line 102
    if-eqz v6, :cond_5

    .line 103
    .line 104
    iget-object v6, v6, Lmh/w;->a:LM0/q;

    .line 105
    .line 106
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    invoke-static {v6}, LM0/r;->c(LM0/q;)LM0/v;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    iget-object v6, v6, LM0/v;->c:LD0/c;

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_5
    const/4 v6, 0x0

    .line 117
    :goto_3
    if-nez v6, :cond_6

    .line 118
    .line 119
    sget-object v6, Lbi/x;->a:Lbi/x;

    .line 120
    .line 121
    :cond_6
    check-cast v6, Ljava/lang/Iterable;

    .line 122
    .line 123
    invoke-static {v6}, Lbi/v;->Q(Ljava/lang/Iterable;)Lbi/u;

    .line 124
    .line 125
    .line 126
    move-result-object v6

    .line 127
    new-instance v7, LS/u1;

    .line 128
    .line 129
    const/4 v8, 0x4

    .line 130
    invoke-direct {v7, v0, v8, v5}, LS/u1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    new-instance v5, LFj/e;

    .line 134
    .line 135
    invoke-direct {v5, v6, v3, v7}, LFj/e;-><init>(LFj/i;ZLoi/l;)V

    .line 136
    .line 137
    .line 138
    new-instance v6, Ljava/util/ArrayList;

    .line 139
    .line 140
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v5}, LFj/e;->iterator()Ljava/util/Iterator;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    :goto_4
    move-object v7, v5

    .line 148
    check-cast v7, LFj/e$a;

    .line 149
    .line 150
    invoke-virtual {v7}, LFj/e$a;->hasNext()Z

    .line 151
    .line 152
    .line 153
    move-result v8

    .line 154
    if-eqz v8, :cond_7

    .line 155
    .line 156
    invoke-virtual {v7}, LFj/e$a;->next()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v7

    .line 160
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    goto :goto_4

    .line 164
    :cond_7
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 165
    .line 166
    .line 167
    move-result v5

    .line 168
    if-le v5, v3, :cond_9

    .line 169
    .line 170
    new-instance v5, Lmh/k$b;

    .line 171
    .line 172
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 173
    .line 174
    .line 175
    invoke-static {v6, v5}, Lbi/s;->P(Ljava/util/List;Ljava/util/Comparator;)V

    .line 176
    .line 177
    .line 178
    goto :goto_5

    .line 179
    :cond_8
    invoke-virtual {v0}, Lmh/k;->r2()Lmh/g;

    .line 180
    .line 181
    .line 182
    move-result-object v5

    .line 183
    iget-wide v6, v0, Lmh/k;->Z:J

    .line 184
    .line 185
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 186
    .line 187
    .line 188
    new-instance v8, LU0/f;

    .line 189
    .line 190
    invoke-direct {v8, v6, v7}, LU0/f;-><init>(J)V

    .line 191
    .line 192
    .line 193
    iget-object v5, v5, Lmh/g;->b:Lz0/C0;

    .line 194
    .line 195
    invoke-virtual {v5, v8}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v0}, Lmh/k;->r2()Lmh/g;

    .line 199
    .line 200
    .line 201
    move-result-object v5

    .line 202
    iget-wide v6, v0, Lmh/k;->W:J

    .line 203
    .line 204
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 205
    .line 206
    .line 207
    new-instance v8, LU0/c;

    .line 208
    .line 209
    invoke-direct {v8, v6, v7}, LU0/c;-><init>(J)V

    .line 210
    .line 211
    .line 212
    iget-object v5, v5, Lmh/g;->a:Lz0/C0;

    .line 213
    .line 214
    invoke-virtual {v5, v8}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v0}, Lmh/k;->r2()Lmh/g;

    .line 218
    .line 219
    .line 220
    move-result-object v5

    .line 221
    iget-object v6, v0, Lmh/k;->j0:Landroid/view/WindowId;

    .line 222
    .line 223
    iput-object v6, v5, Lmh/g;->d:Landroid/view/WindowId;

    .line 224
    .line 225
    invoke-virtual {v0}, Lmh/k;->r2()Lmh/g;

    .line 226
    .line 227
    .line 228
    move-result-object v5

    .line 229
    invoke-static {v5}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 230
    .line 231
    .line 232
    move-result-object v6

    .line 233
    :cond_9
    :goto_5
    invoke-virtual {v0, v6}, Lmh/k;->u2(Ljava/util/List;)V

    .line 234
    .line 235
    .line 236
    iget-object v5, v0, Lmh/k;->k0:Ljava/util/List;

    .line 237
    .line 238
    check-cast v5, Ljava/util/Collection;

    .line 239
    .line 240
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 241
    .line 242
    .line 243
    move-result v5

    .line 244
    if-nez v5, :cond_b

    .line 245
    .line 246
    iget-object v5, v0, Lmh/k;->k0:Ljava/util/List;

    .line 247
    .line 248
    check-cast v5, Ljava/lang/Iterable;

    .line 249
    .line 250
    new-instance v6, Ljava/util/LinkedHashMap;

    .line 251
    .line 252
    const/16 v7, 0xa

    .line 253
    .line 254
    invoke-static {v5, v7}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 255
    .line 256
    .line 257
    move-result v7

    .line 258
    invoke-static {v7}, Lbi/G;->n(I)I

    .line 259
    .line 260
    .line 261
    move-result v7

    .line 262
    const/16 v8, 0x10

    .line 263
    .line 264
    if-ge v7, v8, :cond_a

    .line 265
    .line 266
    move v7, v8

    .line 267
    :cond_a
    invoke-direct {v6, v7}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 268
    .line 269
    .line 270
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 271
    .line 272
    .line 273
    move-result-object v5

    .line 274
    :goto_6
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 275
    .line 276
    .line 277
    move-result v7

    .line 278
    if-eqz v7, :cond_c

    .line 279
    .line 280
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v7

    .line 284
    move-object v8, v7

    .line 285
    check-cast v8, Lmh/g;

    .line 286
    .line 287
    iget-wide v9, v0, Lmh/k;->W:J

    .line 288
    .line 289
    invoke-virtual {v8}, Lmh/g;->b()J

    .line 290
    .line 291
    .line 292
    move-result-wide v11

    .line 293
    invoke-static {v9, v10, v11, v12}, LU0/c;->e(JJ)J

    .line 294
    .line 295
    .line 296
    move-result-wide v8

    .line 297
    new-instance v10, LU0/c;

    .line 298
    .line 299
    invoke-direct {v10, v8, v9}, LU0/c;-><init>(J)V

    .line 300
    .line 301
    .line 302
    invoke-interface {v6, v7, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    goto :goto_6

    .line 306
    :cond_b
    sget-object v6, Lbi/y;->a:Lbi/y;

    .line 307
    .line 308
    :cond_c
    iget-object v5, v0, Lmh/k;->Y:Ljava/lang/Object;

    .line 309
    .line 310
    invoke-virtual {v6, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 311
    .line 312
    .line 313
    move-result v5

    .line 314
    if-nez v5, :cond_d

    .line 315
    .line 316
    iget v5, v0, Lmh/k;->Q:I

    .line 317
    .line 318
    or-int/lit8 v5, v5, 0x8

    .line 319
    .line 320
    iput v5, v0, Lmh/k;->Q:I

    .line 321
    .line 322
    iput-object v6, v0, Lmh/k;->Y:Ljava/lang/Object;

    .line 323
    .line 324
    :cond_d
    sget-object v5, Lp1/o0;->h:Lz0/E1;

    .line 325
    .line 326
    invoke-static {v0, v5}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v5

    .line 330
    check-cast v5, LO1/c;

    .line 331
    .line 332
    invoke-static {v0}, Lmh/m;->f(Lmh/k;)F

    .line 333
    .line 334
    .line 335
    move-result v6

    .line 336
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 337
    .line 338
    .line 339
    move-result v7

    .line 340
    if-nez v7, :cond_e

    .line 341
    .line 342
    goto :goto_7

    .line 343
    :cond_e
    int-to-float v6, v2

    .line 344
    :goto_7
    invoke-interface {v5, v6}, LO1/c;->A1(F)F

    .line 345
    .line 346
    .line 347
    move-result v5

    .line 348
    const-wide v9, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    if-eqz v1, :cond_16

    .line 354
    .line 355
    iget-object v11, v0, Lmh/k;->k0:Ljava/util/List;

    .line 356
    .line 357
    check-cast v11, Ljava/util/Collection;

    .line 358
    .line 359
    invoke-interface {v11}, Ljava/util/Collection;->isEmpty()Z

    .line 360
    .line 361
    .line 362
    move-result v11

    .line 363
    if-nez v11, :cond_16

    .line 364
    .line 365
    iget-wide v11, v0, Lmh/k;->Z:J

    .line 366
    .line 367
    cmp-long v11, v11, v9

    .line 368
    .line 369
    if-eqz v11, :cond_16

    .line 370
    .line 371
    iget-wide v11, v0, Lmh/k;->W:J

    .line 372
    .line 373
    const-wide v13, 0x7fffffff7fffffffL

    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    and-long/2addr v11, v13

    .line 379
    cmp-long v11, v11, v9

    .line 380
    .line 381
    if-eqz v11, :cond_16

    .line 382
    .line 383
    invoke-static {v0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 384
    .line 385
    .line 386
    move-result-object v1

    .line 387
    iget-object v1, v1, Lo1/E;->b0:LO1/c;

    .line 388
    .line 389
    invoke-static {v0}, Lmh/m;->f(Lmh/k;)F

    .line 390
    .line 391
    .line 392
    move-result v5

    .line 393
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 394
    .line 395
    .line 396
    move-result v11

    .line 397
    if-nez v11, :cond_f

    .line 398
    .line 399
    goto :goto_8

    .line 400
    :cond_f
    int-to-float v5, v2

    .line 401
    :goto_8
    invoke-interface {v1, v5}, LO1/c;->A1(F)F

    .line 402
    .line 403
    .line 404
    move-result v1

    .line 405
    iget-wide v11, v0, Lmh/k;->W:J

    .line 406
    .line 407
    iget-wide v2, v0, Lmh/k;->Z:J

    .line 408
    .line 409
    invoke-static {v11, v12, v2, v3}, LL0/a;->e(JJ)LU0/d;

    .line 410
    .line 411
    .line 412
    move-result-object v2

    .line 413
    new-instance v3, LU0/d;

    .line 414
    .line 415
    iget v5, v2, LU0/d;->a:F

    .line 416
    .line 417
    sub-float/2addr v5, v1

    .line 418
    iget v11, v2, LU0/d;->b:F

    .line 419
    .line 420
    sub-float/2addr v11, v1

    .line 421
    iget v12, v2, LU0/d;->c:F

    .line 422
    .line 423
    add-float/2addr v12, v1

    .line 424
    iget v2, v2, LU0/d;->d:F

    .line 425
    .line 426
    add-float/2addr v2, v1

    .line 427
    invoke-direct {v3, v5, v11, v12, v2}, LU0/d;-><init>(FFFF)V

    .line 428
    .line 429
    .line 430
    invoke-static {v0}, Lmh/m;->d(Lmh/k;)J

    .line 431
    .line 432
    .line 433
    move-result-wide v1

    .line 434
    invoke-static {v1, v2}, LV0/y;->d(J)F

    .line 435
    .line 436
    .line 437
    move-result v1

    .line 438
    const v2, 0x3f666666    # 0.9f

    .line 439
    .line 440
    .line 441
    cmpg-float v1, v1, v2

    .line 442
    .line 443
    if-gtz v1, :cond_13

    .line 444
    .line 445
    iget-object v1, v0, Lmh/k;->k0:Ljava/util/List;

    .line 446
    .line 447
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 448
    .line 449
    .line 450
    move-result-object v1

    .line 451
    const/high16 v2, -0x800000    # Float.NEGATIVE_INFINITY

    .line 452
    .line 453
    const/high16 v5, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 454
    .line 455
    move v11, v5

    .line 456
    move v12, v11

    .line 457
    move v5, v2

    .line 458
    :goto_9
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 459
    .line 460
    .line 461
    move-result v15

    .line 462
    if-eqz v15, :cond_12

    .line 463
    .line 464
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    move-result-object v15

    .line 468
    move-object v4, v15

    .line 469
    check-cast v4, Lmh/g;

    .line 470
    .line 471
    const-wide v16, 0xffffffffL

    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    iget-object v6, v4, Lmh/g;->b:Lz0/C0;

    .line 477
    .line 478
    invoke-virtual {v6}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 479
    .line 480
    .line 481
    move-result-object v6

    .line 482
    check-cast v6, LU0/f;

    .line 483
    .line 484
    iget-wide v6, v6, LU0/f;->a:J

    .line 485
    .line 486
    cmp-long v6, v6, v9

    .line 487
    .line 488
    if-eqz v6, :cond_10

    .line 489
    .line 490
    invoke-virtual {v4}, Lmh/g;->b()J

    .line 491
    .line 492
    .line 493
    move-result-wide v6

    .line 494
    and-long/2addr v6, v13

    .line 495
    cmp-long v6, v6, v9

    .line 496
    .line 497
    if-eqz v6, :cond_10

    .line 498
    .line 499
    invoke-virtual {v4}, Lmh/g;->b()J

    .line 500
    .line 501
    .line 502
    move-result-wide v6

    .line 503
    iget-object v4, v4, Lmh/g;->b:Lz0/C0;

    .line 504
    .line 505
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    move-result-object v4

    .line 509
    check-cast v4, LU0/f;

    .line 510
    .line 511
    move-wide/from16 v18, v9

    .line 512
    .line 513
    const/16 v15, 0x20

    .line 514
    .line 515
    iget-wide v8, v4, LU0/f;->a:J

    .line 516
    .line 517
    invoke-static {v6, v7, v8, v9}, LL0/a;->e(JJ)LU0/d;

    .line 518
    .line 519
    .line 520
    move-result-object v4

    .line 521
    goto :goto_a

    .line 522
    :cond_10
    move-wide/from16 v18, v9

    .line 523
    .line 524
    const/16 v15, 0x20

    .line 525
    .line 526
    const/4 v4, 0x0

    .line 527
    :goto_a
    if-nez v4, :cond_11

    .line 528
    .line 529
    :goto_b
    move-wide/from16 v9, v18

    .line 530
    .line 531
    goto :goto_9

    .line 532
    :cond_11
    iget v6, v4, LU0/d;->a:F

    .line 533
    .line 534
    invoke-static {v11, v6}, Ljava/lang/Math;->min(FF)F

    .line 535
    .line 536
    .line 537
    move-result v11

    .line 538
    iget v6, v4, LU0/d;->b:F

    .line 539
    .line 540
    invoke-static {v12, v6}, Ljava/lang/Math;->min(FF)F

    .line 541
    .line 542
    .line 543
    move-result v12

    .line 544
    iget v6, v4, LU0/d;->c:F

    .line 545
    .line 546
    invoke-static {v2, v6}, Ljava/lang/Math;->max(FF)F

    .line 547
    .line 548
    .line 549
    move-result v2

    .line 550
    iget v4, v4, LU0/d;->d:F

    .line 551
    .line 552
    invoke-static {v5, v4}, Ljava/lang/Math;->max(FF)F

    .line 553
    .line 554
    .line 555
    move-result v5

    .line 556
    goto :goto_b

    .line 557
    :cond_12
    const/16 v15, 0x20

    .line 558
    .line 559
    const-wide v16, 0xffffffffL

    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    new-instance v1, LU0/d;

    .line 565
    .line 566
    iget v4, v3, LU0/d;->a:F

    .line 567
    .line 568
    invoke-static {v4, v11}, Ljava/lang/Math;->max(FF)F

    .line 569
    .line 570
    .line 571
    move-result v4

    .line 572
    iget v6, v3, LU0/d;->b:F

    .line 573
    .line 574
    invoke-static {v6, v12}, Ljava/lang/Math;->max(FF)F

    .line 575
    .line 576
    .line 577
    move-result v6

    .line 578
    iget v7, v3, LU0/d;->c:F

    .line 579
    .line 580
    invoke-static {v7, v2}, Ljava/lang/Math;->min(FF)F

    .line 581
    .line 582
    .line 583
    move-result v2

    .line 584
    iget v3, v3, LU0/d;->d:F

    .line 585
    .line 586
    invoke-static {v3, v5}, Ljava/lang/Math;->min(FF)F

    .line 587
    .line 588
    .line 589
    move-result v3

    .line 590
    invoke-direct {v1, v4, v6, v2, v3}, LU0/d;-><init>(FFFF)V

    .line 591
    .line 592
    .line 593
    move-object v3, v1

    .line 594
    goto :goto_c

    .line 595
    :cond_13
    const/16 v15, 0x20

    .line 596
    .line 597
    const-wide v16, 0xffffffffL

    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    :goto_c
    iget-object v1, v0, Lmh/k;->X:LU0/d;

    .line 603
    .line 604
    invoke-virtual {v3, v1}, LU0/d;->g(LU0/d;)LU0/d;

    .line 605
    .line 606
    .line 607
    move-result-object v1

    .line 608
    iget v2, v1, LU0/d;->c:F

    .line 609
    .line 610
    iget v3, v1, LU0/d;->a:F

    .line 611
    .line 612
    sub-float/2addr v2, v3

    .line 613
    const/4 v3, 0x0

    .line 614
    cmpg-float v4, v2, v3

    .line 615
    .line 616
    if-gez v4, :cond_14

    .line 617
    .line 618
    move v2, v3

    .line 619
    :cond_14
    iget v4, v1, LU0/d;->d:F

    .line 620
    .line 621
    iget v5, v1, LU0/d;->b:F

    .line 622
    .line 623
    sub-float/2addr v4, v5

    .line 624
    cmpg-float v5, v4, v3

    .line 625
    .line 626
    if-gez v5, :cond_15

    .line 627
    .line 628
    goto :goto_d

    .line 629
    :cond_15
    move v3, v4

    .line 630
    :goto_d
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 631
    .line 632
    .line 633
    move-result v2

    .line 634
    int-to-long v4, v2

    .line 635
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 636
    .line 637
    .line 638
    move-result v2

    .line 639
    int-to-long v2, v2

    .line 640
    shl-long/2addr v4, v15

    .line 641
    and-long v2, v2, v16

    .line 642
    .line 643
    or-long/2addr v2, v4

    .line 644
    invoke-virtual {v0, v2, v3}, Lmh/k;->x2(J)V

    .line 645
    .line 646
    .line 647
    iget-wide v2, v0, Lmh/k;->W:J

    .line 648
    .line 649
    invoke-virtual {v1}, LU0/d;->f()J

    .line 650
    .line 651
    .line 652
    move-result-wide v4

    .line 653
    invoke-static {v2, v3, v4, v5}, LU0/c;->e(JJ)J

    .line 654
    .line 655
    .line 656
    move-result-wide v1

    .line 657
    invoke-virtual {v0, v1, v2}, Lmh/k;->w2(J)V

    .line 658
    .line 659
    .line 660
    goto :goto_e

    .line 661
    :cond_16
    move-wide/from16 v18, v9

    .line 662
    .line 663
    const/16 v15, 0x20

    .line 664
    .line 665
    const-wide v16, 0xffffffffL

    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    if-nez v1, :cond_17

    .line 671
    .line 672
    iget-wide v1, v0, Lmh/k;->Z:J

    .line 673
    .line 674
    cmp-long v1, v1, v18

    .line 675
    .line 676
    if-eqz v1, :cond_17

    .line 677
    .line 678
    invoke-static {v0}, Lmh/m;->i(Lmh/k;)Z

    .line 679
    .line 680
    .line 681
    move-result v1

    .line 682
    if-nez v1, :cond_17

    .line 683
    .line 684
    iget-wide v1, v0, Lmh/k;->Z:J

    .line 685
    .line 686
    shr-long/2addr v1, v15

    .line 687
    long-to-int v1, v1

    .line 688
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 689
    .line 690
    .line 691
    move-result v1

    .line 692
    const/4 v2, 0x2

    .line 693
    int-to-float v2, v2

    .line 694
    mul-float/2addr v2, v5

    .line 695
    add-float/2addr v1, v2

    .line 696
    iget-wide v3, v0, Lmh/k;->Z:J

    .line 697
    .line 698
    and-long v3, v3, v16

    .line 699
    .line 700
    long-to-int v3, v3

    .line 701
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 702
    .line 703
    .line 704
    move-result v3

    .line 705
    add-float/2addr v3, v2

    .line 706
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 707
    .line 708
    .line 709
    move-result v1

    .line 710
    int-to-long v1, v1

    .line 711
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 712
    .line 713
    .line 714
    move-result v3

    .line 715
    int-to-long v3, v3

    .line 716
    shl-long/2addr v1, v15

    .line 717
    and-long v3, v3, v16

    .line 718
    .line 719
    or-long/2addr v1, v3

    .line 720
    invoke-virtual {v0, v1, v2}, Lmh/k;->x2(J)V

    .line 721
    .line 722
    .line 723
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 724
    .line 725
    .line 726
    move-result v1

    .line 727
    int-to-long v1, v1

    .line 728
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 729
    .line 730
    .line 731
    move-result v3

    .line 732
    int-to-long v3, v3

    .line 733
    shl-long/2addr v1, v15

    .line 734
    and-long v3, v3, v16

    .line 735
    .line 736
    or-long/2addr v1, v3

    .line 737
    invoke-virtual {v0, v1, v2}, Lmh/k;->w2(J)V

    .line 738
    .line 739
    .line 740
    goto :goto_e

    .line 741
    :cond_17
    iget-wide v1, v0, Lmh/k;->Z:J

    .line 742
    .line 743
    invoke-virtual {v0, v1, v2}, Lmh/k;->x2(J)V

    .line 744
    .line 745
    .line 746
    const-wide/16 v1, 0x0

    .line 747
    .line 748
    invoke-virtual {v0, v1, v2}, Lmh/k;->w2(J)V

    .line 749
    .line 750
    .line 751
    :goto_e
    iget v1, v0, Lmh/k;->Q:I

    .line 752
    .line 753
    const v2, 0x7fffb

    .line 754
    .line 755
    .line 756
    and-int/2addr v1, v2

    .line 757
    if-eqz v1, :cond_18

    .line 758
    .line 759
    const/4 v2, 0x1

    .line 760
    goto :goto_f

    .line 761
    :cond_18
    const/4 v2, 0x0

    .line 762
    :goto_f
    if-eqz v2, :cond_19

    .line 763
    .line 764
    invoke-static {v0}, Lo1/s;->a(Lo1/r;)V

    .line 765
    .line 766
    .line 767
    :cond_19
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 768
    .line 769
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 770
    .line 771
    .line 772
    return-void

    .line 773
    :catchall_0
    move-exception v0

    .line 774
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 775
    .line 776
    .line 777
    throw v0
.end method
