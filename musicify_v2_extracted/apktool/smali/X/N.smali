.class public final LX/N;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LW/j0;
.implements LO/O0;


# instance fields
.field public final synthetic a:LO/O0;

.field public final synthetic b:LX/U;


# direct methods
.method public constructor <init>(LO/O0;LX/U;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LX/N;->b:LX/U;

    .line 5
    .line 6
    iput-object p1, p0, LX/N;->a:LO/O0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget-object p0, p0, LX/N;->b:LX/U;

    .line 2
    .line 3
    invoke-virtual {p0}, LX/U;->n()LX/B;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, LX/B;->i()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, LX/m;

    .line 16
    .line 17
    invoke-interface {p0}, LX/m;->getIndex()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final b(I)I
    .locals 10

    .line 1
    iget-object p0, p0, LX/N;->b:LX/U;

    .line 2
    .line 3
    invoke-virtual {p0}, LX/U;->l()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    sub-int/2addr p1, v0

    .line 8
    invoke-virtual {p0}, LX/U;->q()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    mul-int/2addr v0, p1

    .line 13
    int-to-float p1, v0

    .line 14
    invoke-virtual {p0}, LX/U;->m()F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-virtual {p0}, LX/U;->q()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    int-to-float v1, v1

    .line 23
    mul-float/2addr v0, v1

    .line 24
    sub-float/2addr p1, v0

    .line 25
    const/4 v0, 0x0

    .line 26
    int-to-float v0, v0

    .line 27
    add-float/2addr p1, v0

    .line 28
    invoke-static {p1}, Lqi/a;->b(F)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    invoke-static {p0}, LJ2/a;->c(LX/U;)J

    .line 33
    .line 34
    .line 35
    move-result-wide v0

    .line 36
    int-to-long v2, p1

    .line 37
    add-long v4, v0, v2

    .line 38
    .line 39
    iget-wide v6, p0, LX/U;->h:J

    .line 40
    .line 41
    iget-wide v8, p0, LX/U;->g:J

    .line 42
    .line 43
    invoke-static/range {v4 .. v9}, Lui/j;->j(JJJ)J

    .line 44
    .line 45
    .line 46
    move-result-wide v0

    .line 47
    invoke-static {p0}, LJ2/a;->c(LX/U;)J

    .line 48
    .line 49
    .line 50
    move-result-wide p0

    .line 51
    sub-long/2addr v0, p0

    .line 52
    long-to-int p0, v0

    .line 53
    return p0
.end method

.method public final c(F)F
    .locals 0

    .line 1
    iget-object p0, p0, LX/N;->a:LO/O0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO/O0;->c(F)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final d(I)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    int-to-float v0, v0

    .line 3
    iget-object p0, p0, LX/N;->b:LX/U;

    .line 4
    .line 5
    invoke-virtual {p0}, LX/U;->q()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    int-to-float v1, v1

    .line 10
    div-float/2addr v0, v1

    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {p0, v0, p1, v1}, LX/U;->v(FIZ)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final getItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, LX/N;->b:LX/U;

    .line 2
    .line 3
    invoke-virtual {p0}, LX/U;->o()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final t()I
    .locals 0

    .line 1
    iget-object p0, p0, LX/N;->b:LX/U;

    .line 2
    .line 3
    iget p0, p0, LX/U;->f:I

    .line 4
    .line 5
    return p0
.end method

.method public final u()I
    .locals 0

    .line 1
    iget-object p0, p0, LX/N;->b:LX/U;

    .line 2
    .line 3
    iget p0, p0, LX/U;->e:I

    .line 4
    .line 5
    return p0
.end method
