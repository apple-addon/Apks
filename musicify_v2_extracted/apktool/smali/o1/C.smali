.class public final Lo1/C;
.super Lo1/d0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo1/C$a;
    }
.end annotation


# static fields
.field public static final D0:LV0/i;


# instance fields
.field public A0:LO1/a;

.field public B0:Lo1/C$a;

.field public C0:Lm1/f;

.field public z0:Lo1/B;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    invoke-static {}, LV0/j;->a()LV0/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-wide v1, LV0/y;->g:J

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, LV0/i;->c(J)V

    .line 8
    .line 9
    .line 10
    const/high16 v1, 0x3f800000    # 1.0f

    .line 11
    .line 12
    invoke-virtual {v0, v1}, LV0/i;->p(F)V

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-virtual {v0, v1}, LV0/i;->i(I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lo1/C;->D0:LV0/i;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>(Lo1/E;Lo1/B;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lo1/d0;-><init>(Lo1/E;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lo1/C;->z0:Lo1/B;

    .line 5
    .line 6
    iget-object p1, p1, Lo1/E;->j:Lo1/E;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    new-instance p1, Lo1/C$a;

    .line 12
    .line 13
    invoke-direct {p1, p0}, Lo1/C$a;-><init>(Lo1/C;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object p1, v0

    .line 18
    :goto_0
    iput-object p1, p0, Lo1/C;->B0:Lo1/C$a;

    .line 19
    .line 20
    invoke-interface {p2}, Lo1/j;->g()LO0/i$c;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget p1, p1, LO0/i$c;->c:I

    .line 25
    .line 26
    and-int/lit16 p1, p1, 0x200

    .line 27
    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    new-instance v0, Lm1/f;

    .line 31
    .line 32
    check-cast p2, Lm1/d;

    .line 33
    .line 34
    invoke-direct {v0, p0, p2}, Lm1/f;-><init>(Lo1/C;Lm1/d;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    iput-object v0, p0, Lo1/C;->C0:Lm1/f;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final Q1(LV0/x;LY0/e;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lo1/d0;->U:Lo1/d0;

    .line 2
    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1, p2}, Lo1/d0;->Y0(LV0/x;LY0/e;)V

    .line 7
    .line 8
    .line 9
    iget-object p2, p0, Lo1/d0;->M:Lo1/E;

    .line 10
    .line 11
    invoke-static {p2}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-interface {p2}, Lo1/q0;->getShowLayoutBounds()Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    iget-object p2, p0, Lo1/d0;->U:Lo1/d0;

    .line 22
    .line 23
    if-eqz p2, :cond_1

    .line 24
    .line 25
    iget-wide v0, p0, Lm1/y0;->c:J

    .line 26
    .line 27
    iget-wide v2, p2, Lm1/y0;->c:J

    .line 28
    .line 29
    invoke-static {v0, v1, v2, v3}, LO1/l;->b(JJ)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    iget-wide v0, p2, Lo1/d0;->e0:J

    .line 36
    .line 37
    const-wide/16 v2, 0x0

    .line 38
    .line 39
    invoke-static {v0, v1, v2, v3}, LO1/j;->b(JJ)Z

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-nez p2, :cond_1

    .line 44
    .line 45
    :cond_0
    iget-wide v0, p0, Lm1/y0;->c:J

    .line 46
    .line 47
    const/16 p0, 0x20

    .line 48
    .line 49
    shr-long v2, v0, p0

    .line 50
    .line 51
    long-to-int p0, v2

    .line 52
    int-to-float p0, p0

    .line 53
    const/high16 p2, 0x3f000000    # 0.5f

    .line 54
    .line 55
    sub-float v5, p0, p2

    .line 56
    .line 57
    const-wide v2, 0xffffffffL

    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    and-long/2addr v0, v2

    .line 63
    long-to-int p0, v0

    .line 64
    int-to-float p0, p0

    .line 65
    sub-float v6, p0, p2

    .line 66
    .line 67
    const/high16 v3, 0x3f000000    # 0.5f

    .line 68
    .line 69
    const/high16 v4, 0x3f000000    # 0.5f

    .line 70
    .line 71
    sget-object v7, Lo1/C;->D0:LV0/i;

    .line 72
    .line 73
    move-object v2, p1

    .line 74
    invoke-interface/range {v2 .. v7}, LV0/x;->c(FFFFLV0/W;)V

    .line 75
    .line 76
    .line 77
    :cond_1
    return-void
.end method

.method public final W(JFLY0/e;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lo1/d0;->W(JFLY0/e;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lo1/C;->j2()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final X(JFLoi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JF",
            "Loi/l<",
            "-",
            "LV0/M;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lo1/d0;->X(JFLoi/l;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lo1/C;->j2()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final e0(Lm1/a;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lo1/C;->B0:Lo1/C$a;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object p0, v0, Lo1/N;->W:LF/G;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LF/N;->a(Ljava/lang/Object;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-ltz p1, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, LF/N;->c:[I

    .line 14
    .line 15
    aget p0, p0, p1

    .line 16
    .line 17
    return p0

    .line 18
    :cond_0
    const/high16 p0, -0x80000000

    .line 19
    .line 20
    return p0

    .line 21
    :cond_1
    invoke-static {p0, p1}, LE1/s;->b(Lo1/L;Lm1/a;)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0
.end method

.method public final f(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lo1/C;->C0:Lm1/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, v0, Lm1/f;->b:Lm1/d;

    .line 6
    .line 7
    iget-object p0, p0, Lo1/d0;->U:Lo1/d0;

    .line 8
    .line 9
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v1, v0, p0, p1}, Lm1/d;->S1(Lm1/c;Lm1/u;I)I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0

    .line 17
    :cond_0
    iget-object v0, p0, Lo1/C;->z0:Lo1/B;

    .line 18
    .line 19
    iget-object v1, p0, Lo1/d0;->U:Lo1/d0;

    .line 20
    .line 21
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0, p0, v1, p1}, Lo1/B;->n(Lo1/L;Lm1/u;I)I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    return p0
.end method

.method public final g1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lo1/C;->B0:Lo1/C$a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lo1/C$a;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lo1/C$a;-><init>(Lo1/C;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lo1/C;->B0:Lo1/C$a;

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final j2()V
    .locals 8

    .line 1
    iget-boolean v0, p0, Lo1/L;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Lo1/d0;->I1()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lo1/d0;->U:Lo1/d0;

    .line 10
    .line 11
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lo1/C;->C0:Lm1/f;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v1, :cond_4

    .line 18
    .line 19
    iget-object v3, p0, Lo1/C;->B0:Lo1/C$a;

    .line 20
    .line 21
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget-boolean v1, v1, Lm1/f;->c:Z

    .line 25
    .line 26
    if-nez v1, :cond_3

    .line 27
    .line 28
    iget-wide v3, p0, Lm1/y0;->c:J

    .line 29
    .line 30
    iget-object v1, p0, Lo1/C;->B0:Lo1/C$a;

    .line 31
    .line 32
    const/4 v5, 0x0

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    invoke-virtual {v1}, Lo1/N;->V0()J

    .line 36
    .line 37
    .line 38
    move-result-wide v6

    .line 39
    new-instance v1, LO1/l;

    .line 40
    .line 41
    invoke-direct {v1, v6, v7}, LO1/l;-><init>(J)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    move-object v1, v5

    .line 46
    :goto_0
    invoke-static {v3, v4, v1}, LO1/l;->a(JLjava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_3

    .line 51
    .line 52
    iget-wide v3, v0, Lm1/y0;->c:J

    .line 53
    .line 54
    invoke-virtual {v0}, Lo1/d0;->l1()Lo1/N;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    if-eqz v1, :cond_2

    .line 59
    .line 60
    invoke-virtual {v1}, Lo1/N;->V0()J

    .line 61
    .line 62
    .line 63
    move-result-wide v5

    .line 64
    new-instance v1, LO1/l;

    .line 65
    .line 66
    invoke-direct {v1, v5, v6}, LO1/l;-><init>(J)V

    .line 67
    .line 68
    .line 69
    move-object v5, v1

    .line 70
    :cond_2
    invoke-static {v3, v4, v5}, LO1/l;->a(JLjava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_3

    .line 75
    .line 76
    const/4 v1, 0x1

    .line 77
    goto :goto_1

    .line 78
    :cond_3
    move v1, v2

    .line 79
    :goto_1
    iput-boolean v1, v0, Lo1/d0;->Q:Z

    .line 80
    .line 81
    :cond_4
    iget-boolean v1, p0, Lo1/L;->l:Z

    .line 82
    .line 83
    iput-boolean v1, v0, Lo1/L;->l:Z

    .line 84
    .line 85
    invoke-virtual {p0}, Lo1/d0;->w0()Lm1/b0;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-interface {p0}, Lm1/b0;->n()V

    .line 90
    .line 91
    .line 92
    iput-boolean v2, v0, Lo1/L;->l:Z

    .line 93
    .line 94
    iput-boolean v2, v0, Lo1/d0;->Q:Z

    .line 95
    .line 96
    return-void
.end method

.method public final k2(Lo1/B;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lo1/C;->z0:Lo1/B;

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
    invoke-interface {p1}, Lo1/j;->g()LO0/i$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget v0, v0, LO0/i$c;->c:I

    .line 14
    .line 15
    and-int/lit16 v0, v0, 0x200

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    move-object v0, p1

    .line 20
    check-cast v0, Lm1/d;

    .line 21
    .line 22
    iget-object v1, p0, Lo1/C;->C0:Lm1/f;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    iput-object v0, v1, Lm1/f;->b:Lm1/d;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    new-instance v1, Lm1/f;

    .line 30
    .line 31
    invoke-direct {v1, p0, v0}, Lm1/f;-><init>(Lo1/C;Lm1/d;)V

    .line 32
    .line 33
    .line 34
    :goto_0
    iput-object v1, p0, Lo1/C;->C0:Lm1/f;

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/4 v0, 0x0

    .line 38
    iput-object v0, p0, Lo1/C;->C0:Lm1/f;

    .line 39
    .line 40
    :cond_2
    :goto_1
    iput-object p1, p0, Lo1/C;->z0:Lo1/B;

    .line 41
    .line 42
    return-void
.end method

.method public final l1()Lo1/N;
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/C;->B0:Lo1/C$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final n1()LO0/i$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/C;->z0:Lo1/B;

    .line 2
    .line 3
    invoke-interface {p0}, Lo1/j;->g()LO0/i$c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final o(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lo1/C;->C0:Lm1/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, v0, Lm1/f;->b:Lm1/d;

    .line 6
    .line 7
    iget-object p0, p0, Lo1/d0;->U:Lo1/d0;

    .line 8
    .line 9
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v1, v0, p0, p1}, Lm1/d;->N1(Lm1/c;Lm1/u;I)I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0

    .line 17
    :cond_0
    iget-object v0, p0, Lo1/C;->z0:Lo1/B;

    .line 18
    .line 19
    iget-object v1, p0, Lo1/d0;->U:Lo1/d0;

    .line 20
    .line 21
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0, p0, v1, p1}, Lo1/B;->k(Lo1/L;Lm1/u;I)I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    return p0
.end method

.method public final v(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lo1/C;->C0:Lm1/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, v0, Lm1/f;->b:Lm1/d;

    .line 6
    .line 7
    iget-object p0, p0, Lo1/d0;->U:Lo1/d0;

    .line 8
    .line 9
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v1, v0, p0, p1}, Lm1/d;->G(Lm1/c;Lm1/u;I)I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0

    .line 17
    :cond_0
    iget-object v0, p0, Lo1/C;->z0:Lo1/B;

    .line 18
    .line 19
    iget-object v1, p0, Lo1/d0;->U:Lo1/d0;

    .line 20
    .line 21
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0, p0, v1, p1}, Lo1/B;->h(Lo1/L;Lm1/u;I)I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    return p0
.end method

.method public final x(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lo1/C;->C0:Lm1/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, v0, Lm1/f;->b:Lm1/d;

    .line 6
    .line 7
    iget-object p0, p0, Lo1/d0;->U:Lo1/d0;

    .line 8
    .line 9
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v1, v0, p0, p1}, Lm1/d;->D1(Lm1/c;Lm1/u;I)I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0

    .line 17
    :cond_0
    iget-object v0, p0, Lo1/C;->z0:Lo1/B;

    .line 18
    .line 19
    iget-object v1, p0, Lo1/d0;->U:Lo1/d0;

    .line 20
    .line 21
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0, p0, v1, p1}, Lo1/B;->s(Lo1/L;Lm1/u;I)I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    return p0
.end method

.method public final z(J)Lm1/y0;
    .locals 7

    .line 1
    iget-boolean v0, p0, Lo1/d0;->T:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object p1, p0, Lo1/C;->A0:LO1/a;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-wide p1, p1, LO1/a;->a:J

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 13
    .line 14
    const-string p1, "Lookahead constraints cannot be null in approach pass."

    .line 15
    .line 16
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p0

    .line 20
    :cond_1
    :goto_0
    invoke-virtual {p0, p1, p2}, Lm1/y0;->Z(J)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lo1/C;->C0:Lm1/f;

    .line 24
    .line 25
    if-eqz v0, :cond_8

    .line 26
    .line 27
    iget-object v1, v0, Lm1/f;->b:Lm1/d;

    .line 28
    .line 29
    iget-object v2, v0, Lm1/f;->a:Lo1/C;

    .line 30
    .line 31
    iget-object v2, v2, Lo1/C;->B0:Lo1/C$a;

    .line 32
    .line 33
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2}, Lo1/N;->w0()Lm1/b0;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-interface {v2}, Lm1/b0;->g()I

    .line 41
    .line 42
    .line 43
    invoke-interface {v2}, Lm1/b0;->e()I

    .line 44
    .line 45
    .line 46
    invoke-interface {v1}, Lm1/d;->l1()Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    const/4 v3, 0x1

    .line 51
    const/4 v4, 0x0

    .line 52
    if-nez v2, :cond_4

    .line 53
    .line 54
    iget-object v2, p0, Lo1/C;->A0:LO1/a;

    .line 55
    .line 56
    if-nez v2, :cond_2

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_2
    iget-wide v5, v2, LO1/a;->a:J

    .line 60
    .line 61
    cmp-long p1, p1, v5

    .line 62
    .line 63
    if-eqz p1, :cond_3

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    move p1, v4

    .line 67
    goto :goto_2

    .line 68
    :cond_4
    :goto_1
    move p1, v3

    .line 69
    :goto_2
    iput-boolean p1, v0, Lm1/f;->c:Z

    .line 70
    .line 71
    if-nez p1, :cond_5

    .line 72
    .line 73
    iget-object p1, p0, Lo1/d0;->U:Lo1/d0;

    .line 74
    .line 75
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    iput-boolean v3, p1, Lo1/d0;->T:Z

    .line 79
    .line 80
    :cond_5
    iget-object p1, p0, Lo1/d0;->U:Lo1/d0;

    .line 81
    .line 82
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    invoke-interface {v1}, Lm1/d;->O()Lm1/b0;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    iget-object p2, p0, Lo1/d0;->U:Lo1/d0;

    .line 90
    .line 91
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    iput-boolean v4, p2, Lo1/d0;->T:Z

    .line 95
    .line 96
    invoke-interface {p1}, Lm1/b0;->g()I

    .line 97
    .line 98
    .line 99
    move-result p2

    .line 100
    iget-object v1, p0, Lo1/C;->B0:Lo1/C$a;

    .line 101
    .line 102
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    iget v1, v1, Lm1/y0;->a:I

    .line 106
    .line 107
    if-ne p2, v1, :cond_6

    .line 108
    .line 109
    invoke-interface {p1}, Lm1/b0;->e()I

    .line 110
    .line 111
    .line 112
    move-result p2

    .line 113
    iget-object v1, p0, Lo1/C;->B0:Lo1/C$a;

    .line 114
    .line 115
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    iget v1, v1, Lm1/y0;->b:I

    .line 119
    .line 120
    if-ne p2, v1, :cond_6

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_6
    move v3, v4

    .line 124
    :goto_3
    iget-boolean p2, v0, Lm1/f;->c:Z

    .line 125
    .line 126
    if-nez p2, :cond_9

    .line 127
    .line 128
    iget-object p2, p0, Lo1/d0;->U:Lo1/d0;

    .line 129
    .line 130
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    iget-wide v0, p2, Lm1/y0;->c:J

    .line 134
    .line 135
    iget-object p2, p0, Lo1/d0;->U:Lo1/d0;

    .line 136
    .line 137
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p2}, Lo1/d0;->l1()Lo1/N;

    .line 141
    .line 142
    .line 143
    move-result-object p2

    .line 144
    if-eqz p2, :cond_7

    .line 145
    .line 146
    invoke-virtual {p2}, Lo1/N;->V0()J

    .line 147
    .line 148
    .line 149
    move-result-wide v4

    .line 150
    new-instance p2, LO1/l;

    .line 151
    .line 152
    invoke-direct {p2, v4, v5}, LO1/l;-><init>(J)V

    .line 153
    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_7
    const/4 p2, 0x0

    .line 157
    :goto_4
    invoke-static {v0, v1, p2}, LO1/l;->a(JLjava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result p2

    .line 161
    if-eqz p2, :cond_9

    .line 162
    .line 163
    if-nez v3, :cond_9

    .line 164
    .line 165
    new-instance p2, Lo1/C$b;

    .line 166
    .line 167
    invoke-direct {p2, p1, p0}, Lo1/C$b;-><init>(Lm1/b0;Lo1/C;)V

    .line 168
    .line 169
    .line 170
    move-object p1, p2

    .line 171
    goto :goto_5

    .line 172
    :cond_8
    iget-object v0, p0, Lo1/C;->z0:Lo1/B;

    .line 173
    .line 174
    iget-object v1, p0, Lo1/d0;->U:Lo1/d0;

    .line 175
    .line 176
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    invoke-interface {v0, p0, v1, p1, p2}, Lo1/B;->o(Lm1/d0;Lm1/Z;J)Lm1/b0;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    :cond_9
    :goto_5
    invoke-virtual {p0, p1}, Lo1/d0;->X1(Lm1/b0;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p0}, Lo1/d0;->G1()V

    .line 187
    .line 188
    .line 189
    return-object p0
.end method
