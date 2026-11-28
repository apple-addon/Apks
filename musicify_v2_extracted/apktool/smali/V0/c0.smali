.class public final LV0/c0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LV0/M;


# instance fields
.field public H:J

.field public L:LV0/f0;

.field public M:Z

.field public Q:I

.field public T:J

.field public U:LO1/c;

.field public V:LO1/n;

.field public W:LV0/b0;

.field public X:I

.field public Y:LV0/U;

.field public a:I

.field public b:F

.field public c:F

.field public d:F

.field public e:F

.field public f:F

.field public g:F

.field public h:J

.field public j:J

.field public k:F

.field public l:F

.field public x:F

.field public y:F


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, 0x3f800000    # 1.0f

    .line 5
    .line 6
    iput v0, p0, LV0/c0;->b:F

    .line 7
    .line 8
    iput v0, p0, LV0/c0;->c:F

    .line 9
    .line 10
    iput v0, p0, LV0/c0;->d:F

    .line 11
    .line 12
    sget-wide v0, LV0/N;->a:J

    .line 13
    .line 14
    iput-wide v0, p0, LV0/c0;->h:J

    .line 15
    .line 16
    iput-wide v0, p0, LV0/c0;->j:J

    .line 17
    .line 18
    const/high16 v0, 0x41000000    # 8.0f

    .line 19
    .line 20
    iput v0, p0, LV0/c0;->y:F

    .line 21
    .line 22
    sget-wide v0, LV0/l0;->b:J

    .line 23
    .line 24
    iput-wide v0, p0, LV0/c0;->H:J

    .line 25
    .line 26
    sget-object v0, LV0/a0;->a:LV0/a0$a;

    .line 27
    .line 28
    iput-object v0, p0, LV0/c0;->L:LV0/f0;

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    iput v0, p0, LV0/c0;->Q:I

    .line 32
    .line 33
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    iput-wide v0, p0, LV0/c0;->T:J

    .line 39
    .line 40
    invoke-static {}, Lg1/c;->b()LO1/d;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, LV0/c0;->U:LO1/c;

    .line 45
    .line 46
    sget-object v0, LO1/n;->Ltr:LO1/n;

    .line 47
    .line 48
    iput-object v0, p0, LV0/c0;->V:LO1/n;

    .line 49
    .line 50
    const/4 v0, 0x3

    .line 51
    iput v0, p0, LV0/c0;->X:I

    .line 52
    .line 53
    return-void
.end method


# virtual methods
.method public final B1(LV0/f0;)V
    .locals 1

    .line 1
    iget-object v0, p0, LV0/c0;->L:LV0/f0;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, LV0/c0;->a:I

    .line 10
    .line 11
    or-int/lit16 v0, v0, 0x2000

    .line 12
    .line 13
    iput v0, p0, LV0/c0;->a:I

    .line 14
    .line 15
    iput-object p1, p0, LV0/c0;->L:LV0/f0;

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final F(F)V
    .locals 1

    .line 1
    iget v0, p0, LV0/c0;->f:F

    .line 2
    .line 3
    cmpg-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, LV0/c0;->a:I

    .line 9
    .line 10
    or-int/lit8 v0, v0, 0x10

    .line 11
    .line 12
    iput v0, p0, LV0/c0;->a:I

    .line 13
    .line 14
    iput p1, p0, LV0/c0;->f:F

    .line 15
    .line 16
    return-void
.end method

.method public final K0(F)V
    .locals 1

    .line 1
    iget v0, p0, LV0/c0;->y:F

    .line 2
    .line 3
    cmpg-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, LV0/c0;->a:I

    .line 9
    .line 10
    or-int/lit16 v0, v0, 0x800

    .line 11
    .line 12
    iput v0, p0, LV0/c0;->a:I

    .line 13
    .line 14
    iput p1, p0, LV0/c0;->y:F

    .line 15
    .line 16
    return-void
.end method

.method public final L(LV0/b0;)V
    .locals 2

    .line 1
    iget-object v0, p0, LV0/c0;->W:LV0/b0;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, LV0/c0;->a:I

    .line 10
    .line 11
    const/high16 v1, 0x20000

    .line 12
    .line 13
    or-int/2addr v0, v1

    .line 14
    iput v0, p0, LV0/c0;->a:I

    .line 15
    .line 16
    iput-object p1, p0, LV0/c0;->W:LV0/b0;

    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final L0(F)V
    .locals 1

    .line 1
    iget v0, p0, LV0/c0;->k:F

    .line 2
    .line 3
    cmpg-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, LV0/c0;->a:I

    .line 9
    .line 10
    or-int/lit16 v0, v0, 0x100

    .line 11
    .line 12
    iput v0, p0, LV0/c0;->a:I

    .line 13
    .line 14
    iput p1, p0, LV0/c0;->k:F

    .line 15
    .line 16
    return-void
.end method

.method public final L1(F)V
    .locals 1

    .line 1
    iget v0, p0, LV0/c0;->e:F

    .line 2
    .line 3
    cmpg-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, LV0/c0;->a:I

    .line 9
    .line 10
    or-int/lit8 v0, v0, 0x8

    .line 11
    .line 12
    iput v0, p0, LV0/c0;->a:I

    .line 13
    .line 14
    iput p1, p0, LV0/c0;->e:F

    .line 15
    .line 16
    return-void
.end method

.method public final N0(F)V
    .locals 1

    .line 1
    iget v0, p0, LV0/c0;->l:F

    .line 2
    .line 3
    cmpg-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, LV0/c0;->a:I

    .line 9
    .line 10
    or-int/lit16 v0, v0, 0x200

    .line 11
    .line 12
    iput v0, p0, LV0/c0;->a:I

    .line 13
    .line 14
    iput p1, p0, LV0/c0;->l:F

    .line 15
    .line 16
    return-void
.end method

.method public final P(I)V
    .locals 2

    .line 1
    iget v0, p0, LV0/c0;->Q:I

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p0, LV0/c0;->a:I

    .line 7
    .line 8
    const v1, 0x8000

    .line 9
    .line 10
    .line 11
    or-int/2addr v0, v1

    .line 12
    iput v0, p0, LV0/c0;->a:I

    .line 13
    .line 14
    iput p1, p0, LV0/c0;->Q:I

    .line 15
    .line 16
    return-void
.end method

.method public final Q0(F)V
    .locals 1

    .line 1
    iget v0, p0, LV0/c0;->g:F

    .line 2
    .line 3
    cmpg-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, LV0/c0;->a:I

    .line 9
    .line 10
    or-int/lit8 v0, v0, 0x20

    .line 11
    .line 12
    iput v0, p0, LV0/c0;->a:I

    .line 13
    .line 14
    iput p1, p0, LV0/c0;->g:F

    .line 15
    .line 16
    return-void
.end method

.method public final a1(F)V
    .locals 1

    .line 1
    iget v0, p0, LV0/c0;->x:F

    .line 2
    .line 3
    cmpg-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, LV0/c0;->a:I

    .line 9
    .line 10
    or-int/lit16 v0, v0, 0x400

    .line 11
    .line 12
    iput v0, p0, LV0/c0;->a:I

    .line 13
    .line 14
    iput p1, p0, LV0/c0;->x:F

    .line 15
    .line 16
    return-void
.end method

.method public final b()V
    .locals 4

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LV0/c0;->r0(F)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LV0/c0;->f1(F)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0}, LV0/c0;->r(F)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p0, v0}, LV0/c0;->L1(F)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, LV0/c0;->F(F)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v0}, LV0/c0;->Q0(F)V

    .line 20
    .line 21
    .line 22
    sget-wide v1, LV0/N;->a:J

    .line 23
    .line 24
    invoke-virtual {p0, v1, v2}, LV0/c0;->o0(J)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v1, v2}, LV0/c0;->z0(J)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v0}, LV0/c0;->L0(F)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v0}, LV0/c0;->N0(F)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0}, LV0/c0;->a1(F)V

    .line 37
    .line 38
    .line 39
    const/high16 v0, 0x41000000    # 8.0f

    .line 40
    .line 41
    invoke-virtual {p0, v0}, LV0/c0;->K0(F)V

    .line 42
    .line 43
    .line 44
    sget-wide v0, LV0/l0;->b:J

    .line 45
    .line 46
    invoke-virtual {p0, v0, v1}, LV0/c0;->y0(J)V

    .line 47
    .line 48
    .line 49
    sget-object v0, LV0/a0;->a:LV0/a0$a;

    .line 50
    .line 51
    invoke-virtual {p0, v0}, LV0/c0;->B1(LV0/f0;)V

    .line 52
    .line 53
    .line 54
    const/4 v0, 0x0

    .line 55
    invoke-virtual {p0, v0}, LV0/c0;->v0(Z)V

    .line 56
    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    invoke-virtual {p0, v1}, LV0/c0;->L(LV0/b0;)V

    .line 60
    .line 61
    .line 62
    const/4 v2, 0x3

    .line 63
    invoke-virtual {p0, v2}, LV0/c0;->e(I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v0}, LV0/c0;->P(I)V

    .line 67
    .line 68
    .line 69
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    iput-wide v2, p0, LV0/c0;->T:J

    .line 75
    .line 76
    iput-object v1, p0, LV0/c0;->Y:LV0/U;

    .line 77
    .line 78
    iput v0, p0, LV0/c0;->a:I

    .line 79
    .line 80
    return-void
.end method

.method public final c()J
    .locals 2

    .line 1
    iget-wide v0, p0, LV0/c0;->T:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final e(I)V
    .locals 2

    .line 1
    iget v0, p0, LV0/c0;->X:I

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p0, LV0/c0;->a:I

    .line 7
    .line 8
    const/high16 v1, 0x80000

    .line 9
    .line 10
    or-int/2addr v0, v1

    .line 11
    iput v0, p0, LV0/c0;->a:I

    .line 12
    .line 13
    iput p1, p0, LV0/c0;->X:I

    .line 14
    .line 15
    return-void
.end method

.method public final f1(F)V
    .locals 1

    .line 1
    iget v0, p0, LV0/c0;->c:F

    .line 2
    .line 3
    cmpg-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, LV0/c0;->a:I

    .line 9
    .line 10
    or-int/lit8 v0, v0, 0x2

    .line 11
    .line 12
    iput v0, p0, LV0/c0;->a:I

    .line 13
    .line 14
    iput p1, p0, LV0/c0;->c:F

    .line 15
    .line 16
    return-void
.end method

.method public final getDensity()F
    .locals 0

    .line 1
    iget-object p0, p0, LV0/c0;->U:LO1/c;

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

.method public final o0(J)V
    .locals 2

    .line 1
    iget-wide v0, p0, LV0/c0;->h:J

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, LV0/y;->c(JJ)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, LV0/c0;->a:I

    .line 10
    .line 11
    or-int/lit8 v0, v0, 0x40

    .line 12
    .line 13
    iput v0, p0, LV0/c0;->a:I

    .line 14
    .line 15
    iput-wide p1, p0, LV0/c0;->h:J

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final q0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final r(F)V
    .locals 1

    .line 1
    iget v0, p0, LV0/c0;->d:F

    .line 2
    .line 3
    cmpg-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, LV0/c0;->a:I

    .line 9
    .line 10
    or-int/lit8 v0, v0, 0x4

    .line 11
    .line 12
    iput v0, p0, LV0/c0;->a:I

    .line 13
    .line 14
    iput p1, p0, LV0/c0;->d:F

    .line 15
    .line 16
    return-void
.end method

.method public final r0(F)V
    .locals 1

    .line 1
    iget v0, p0, LV0/c0;->b:F

    .line 2
    .line 3
    cmpg-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, LV0/c0;->a:I

    .line 9
    .line 10
    or-int/lit8 v0, v0, 0x1

    .line 11
    .line 12
    iput v0, p0, LV0/c0;->a:I

    .line 13
    .line 14
    iput p1, p0, LV0/c0;->b:F

    .line 15
    .line 16
    return-void
.end method

.method public final v0(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LV0/c0;->M:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iget v0, p0, LV0/c0;->a:I

    .line 6
    .line 7
    or-int/lit16 v0, v0, 0x4000

    .line 8
    .line 9
    iput v0, p0, LV0/c0;->a:I

    .line 10
    .line 11
    iput-boolean p1, p0, LV0/c0;->M:Z

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final y0(J)V
    .locals 2

    .line 1
    iget-wide v0, p0, LV0/c0;->H:J

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, LV0/l0;->a(JJ)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, LV0/c0;->a:I

    .line 10
    .line 11
    or-int/lit16 v0, v0, 0x1000

    .line 12
    .line 13
    iput v0, p0, LV0/c0;->a:I

    .line 14
    .line 15
    iput-wide p1, p0, LV0/c0;->H:J

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final y1()F
    .locals 0

    .line 1
    iget-object p0, p0, LV0/c0;->U:LO1/c;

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

.method public final z0(J)V
    .locals 2

    .line 1
    iget-wide v0, p0, LV0/c0;->j:J

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, LV0/y;->c(JJ)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, LV0/c0;->a:I

    .line 10
    .line 11
    or-int/lit16 v0, v0, 0x80

    .line 12
    .line 13
    iput v0, p0, LV0/c0;->a:I

    .line 14
    .line 15
    iput-wide p1, p0, LV0/c0;->j:J

    .line 16
    .line 17
    :cond_0
    return-void
.end method
