.class public final Lׅ/av0;
.super Lׅ/e5;
.source "_"


# instance fields
.field public final synthetic O:Lׅ/dv0;

.field public final P:F

.field public final p:Landroid/view/animation/AnticipateInterpolator;

.field public final О:Landroid/view/animation/AnticipateInterpolator;

.field public final synthetic о:Lׅ/bv0;

.field public final р:F


# direct methods
.method public constructor <init>(Lׅ/dv0;Lׅ/bv0;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lׅ/av0;->O:Lׅ/dv0;

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/av0;->о:Lׅ/bv0;

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    invoke-direct {p0, p2}, Lׅ/e5;-><init>(Landroid/animation/TimeInterpolator;)V

    .line 7
    .line 8
    .line 9
    const/high16 p2, 0x3f800000    # 1.0f

    .line 10
    .line 11
    iput p2, p0, Lׅ/av0;->P:F

    .line 12
    .line 13
    iget-object p2, p1, Lׅ/dv0;->B:Lׅ/k0;

    .line 14
    .line 15
    invoke-interface {p2}, Lׅ/wi0;->A()I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    const/4 v0, 0x1

    .line 20
    if-ne p2, v0, :cond_0

    .line 21
    .line 22
    iget p1, p1, Lׅ/dv0;->X:F

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const p1, 0x3f88f5c3    # 1.07f

    .line 26
    .line 27
    .line 28
    :goto_0
    iput p1, p0, Lׅ/av0;->р:F

    .line 29
    .line 30
    new-instance p1, Landroid/view/animation/AnticipateInterpolator;

    .line 31
    .line 32
    invoke-direct {p1}, Landroid/view/animation/AnticipateInterpolator;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Lׅ/av0;->p:Landroid/view/animation/AnticipateInterpolator;

    .line 36
    .line 37
    new-instance p1, Landroid/view/animation/AnticipateInterpolator;

    .line 38
    .line 39
    const p2, 0x3e99999a    # 0.3f

    .line 40
    .line 41
    .line 42
    invoke-direct {p1, p2}, Landroid/view/animation/AnticipateInterpolator;-><init>(F)V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, Lׅ/av0;->О:Landroid/view/animation/AnticipateInterpolator;

    .line 46
    .line 47
    return-void
.end method


# virtual methods
.method public final K()V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/e5;->K:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/av0;->p:Landroid/view/animation/AnticipateInterpolator;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lׅ/av0;->О:Landroid/view/animation/AnticipateInterpolator;

    .line 11
    .line 12
    :goto_0
    iput-object v0, p0, Lׅ/e5;->B:Landroid/animation/TimeInterpolator;

    .line 13
    .line 14
    return-void
.end method

.method public final P(D)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/av0;->O:Lׅ/dv0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/dv0;->B:Lׅ/k0;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/av0;->о:Lׅ/bv0;

    .line 6
    .line 7
    iget-object v2, v1, Lׅ/bv0;->А:Lׅ/s51;

    .line 8
    .line 9
    iget-object v3, v2, Lׅ/s51;->A:Landroid/view/View;

    .line 10
    .line 11
    if-nez v3, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    double-to-float p1, p1

    .line 15
    iget p2, p0, Lׅ/av0;->P:F

    .line 16
    .line 17
    iget v4, p0, Lׅ/av0;->р:F

    .line 18
    .line 19
    invoke-static {p1, p2, v4}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    invoke-virtual {v3, p1}, Landroid/view/View;->setScaleY(F)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v3, p1}, Landroid/view/View;->setScaleX(F)V

    .line 27
    .line 28
    .line 29
    iget-object p2, v0, Lׅ/aj0;->B:Lׅ/p9;

    .line 30
    .line 31
    iget p2, p2, Lׅ/p9;->В:I

    .line 32
    .line 33
    invoke-virtual {v2, p2}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    if-eqz p2, :cond_1

    .line 38
    .line 39
    invoke-virtual {p2, p1}, Lׅ/bj0;->К(F)V

    .line 40
    .line 41
    .line 42
    :cond_1
    iget-object p2, v0, Lׅ/aj0;->B:Lׅ/p9;

    .line 43
    .line 44
    iget p2, p2, Lׅ/p9;->В:I

    .line 45
    .line 46
    if-nez p2, :cond_2

    .line 47
    .line 48
    const/4 p2, 0x1

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    const/4 p2, 0x0

    .line 51
    :goto_0
    invoke-virtual {v2, p2}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    if-eqz p2, :cond_3

    .line 56
    .line 57
    invoke-virtual {p2, p1}, Lׅ/bj0;->К(F)V

    .line 58
    .line 59
    .line 60
    :cond_3
    iput p1, v1, Lׅ/bv0;->m:F

    .line 61
    .line 62
    return-void
.end method

.method public final А(Z)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/av0;->O:Lׅ/dv0;

    .line 4
    .line 5
    invoke-virtual {p1}, Lׅ/dv0;->X()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
