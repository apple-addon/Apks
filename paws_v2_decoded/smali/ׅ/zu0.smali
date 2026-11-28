.class public final Lׅ/zu0;
.super Lׅ/e5;
.source "_"


# instance fields
.field public P:F

.field public final synthetic p:Lׅ/bv0;

.field public final synthetic О:Lׅ/dv0;

.field public р:F


# direct methods
.method public constructor <init>(Lׅ/bv0;Lׅ/dv0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/zu0;->p:Lׅ/bv0;

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/zu0;->О:Lׅ/dv0;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lׅ/e5;-><init>(Landroid/animation/TimeInterpolator;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Landroid/view/animation/DecelerateInterpolator;

    .line 10
    .line 11
    invoke-direct {p1}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lׅ/e5;->B:Landroid/animation/TimeInterpolator;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final K()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/zu0;->p:Lׅ/bv0;

    .line 2
    .line 3
    iget v1, v0, Lׅ/bv0;->o:F

    .line 4
    .line 5
    iput v1, p0, Lׅ/zu0;->P:F

    .line 6
    .line 7
    iget v0, v0, Lׅ/bv0;->C:F

    .line 8
    .line 9
    iput v0, p0, Lׅ/zu0;->р:F

    .line 10
    .line 11
    return-void
.end method

.method public final P(D)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/zu0;->p:Lׅ/bv0;

    .line 2
    .line 3
    iget v1, v0, Lׅ/bv0;->O:I

    .line 4
    .line 5
    int-to-float v1, v1

    .line 6
    iget v2, v0, Lׅ/bv0;->о:I

    .line 7
    .line 8
    int-to-float v2, v2

    .line 9
    double-to-float p1, p1

    .line 10
    iget p2, p0, Lׅ/zu0;->P:F

    .line 11
    .line 12
    invoke-static {p1, p2, v1}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    iput p2, v0, Lׅ/bv0;->o:F

    .line 17
    .line 18
    iget p2, p0, Lׅ/zu0;->р:F

    .line 19
    .line 20
    invoke-static {p1, p2, v2}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iput p1, v0, Lׅ/bv0;->C:F

    .line 25
    .line 26
    iget-object p1, v0, Lׅ/bv0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 27
    .line 28
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 29
    .line 30
    const/4 p2, 0x1

    .line 31
    invoke-virtual {p1, p2, p2}, Lׅ/ej0;->р(ZZ)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final А(Z)V
    .locals 4

    .line 1
    iget-object p1, p0, Lׅ/zu0;->p:Lׅ/bv0;

    .line 2
    .line 3
    iget-object v0, p1, Lׅ/bv0;->А:Lׅ/s51;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/zu0;->О:Lׅ/dv0;

    .line 6
    .line 7
    iget-object v1, v1, Lׅ/dv0;->B:Lׅ/k0;

    .line 8
    .line 9
    iget-object v1, v1, Lׅ/aj0;->B:Lׅ/p9;

    .line 10
    .line 11
    iget v1, v1, Lׅ/p9;->В:I

    .line 12
    .line 13
    const/4 v2, -0x1

    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {v0, v1}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const/4 v3, 0x0

    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v1, 0x0

    .line 27
    :goto_0
    invoke-virtual {v0, v1}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    invoke-virtual {v0, v2}, Lׅ/bj0;->В(Lׅ/bj0;)V

    .line 36
    .line 37
    .line 38
    iget v1, p1, Lׅ/bv0;->m:F

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lׅ/bj0;->К(F)V

    .line 41
    .line 42
    .line 43
    :cond_2
    if-eqz v2, :cond_3

    .line 44
    .line 45
    iget v0, p1, Lׅ/bv0;->m:F

    .line 46
    .line 47
    invoke-virtual {v2, v0}, Lׅ/bj0;->К(F)V

    .line 48
    .line 49
    .line 50
    :cond_3
    invoke-static {p1, v3}, Lׅ/dv0;->K(Lׅ/bv0;Z)V

    .line 51
    .line 52
    .line 53
    return-void
.end method
