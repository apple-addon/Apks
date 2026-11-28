.class public final Lׅ/om1;
.super Lׅ/e5;
.source "_"


# instance fields
.field public O:F

.field public P:Lׅ/gm1;

.field public final synthetic o:Lׅ/rm1;

.field public p:F

.field public О:F

.field public о:Z

.field public р:I


# direct methods
.method public constructor <init>(Lׅ/rm1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/om1;->o:Lׅ/rm1;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lׅ/e5;-><init>(Landroid/animation/TimeInterpolator;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final B()Lׅ/e5;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lׅ/om1;->P:Lׅ/gm1;

    .line 3
    .line 4
    invoke-super {p0}, Lׅ/e5;->B()Lׅ/e5;

    .line 5
    .line 6
    .line 7
    return-object p0
.end method

.method public final P(D)V
    .locals 3

    .line 1
    double-to-float p1, p1

    .line 2
    iget p2, p0, Lׅ/om1;->О:F

    .line 3
    .line 4
    iget v0, p0, Lׅ/om1;->O:F

    .line 5
    .line 6
    invoke-static {p1, p2, v0}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iget p2, p0, Lׅ/om1;->р:I

    .line 11
    .line 12
    iget v0, p0, Lׅ/om1;->p:F

    .line 13
    .line 14
    iget-object v1, p0, Lׅ/om1;->o:Lׅ/rm1;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {v1, p1, v2, p2, v0}, Lׅ/rm1;->r(FZIF)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final А(Z)V
    .locals 4

    .line 1
    iget-boolean p1, p0, Lׅ/om1;->о:Z

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    xor-int/2addr p1, v0

    .line 5
    iget-object v1, p0, Lׅ/om1;->o:Lׅ/rm1;

    .line 6
    .line 7
    iget v2, v1, Lׅ/rm1;->X:I

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {v1, v3, p1}, Lׅ/rm1;->b(ZZ)Z

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lׅ/om1;->P:Lׅ/gm1;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v1, v2, p1, v0}, Lׅ/gm1;->G(IZZ)V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    iput-object p1, p0, Lׅ/om1;->P:Lׅ/gm1;

    .line 22
    .line 23
    :cond_0
    return-void
.end method
