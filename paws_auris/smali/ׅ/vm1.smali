.class public final Lׅ/vm1;
.super Lׅ/h5;
.source "_"


# instance fields
.field public final P:Landroid/view/View;

.field public final p:F

.field public final О:F

.field public final р:F


# direct methods
.method public constructor <init>(Landroid/view/View;F)V
    .locals 2

    .line 1
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 2
    .line 3
    const/high16 v1, 0x40000000    # 2.0f

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, v0}, Lׅ/h5;-><init>(Landroid/animation/TimeInterpolator;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/vm1;->P:Landroid/view/View;

    .line 12
    .line 13
    iput p2, p0, Lׅ/vm1;->р:F

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/view/View;->getScaleX()F

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    iput p2, p0, Lׅ/vm1;->p:F

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/View;->getScaleY()F

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    iput p1, p0, Lׅ/vm1;->О:F

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final P(D)V
    .locals 6

    .line 1
    iget v0, p0, Lׅ/vm1;->p:F

    .line 2
    .line 3
    float-to-double v1, v0

    .line 4
    iget v3, p0, Lׅ/vm1;->р:F

    .line 5
    .line 6
    sub-float v0, v3, v0

    .line 7
    .line 8
    float-to-double v4, v0

    .line 9
    mul-double v4, v4, p1

    .line 10
    .line 11
    add-double/2addr v4, v1

    .line 12
    double-to-float v0, v4

    .line 13
    iget-object v1, p0, Lׅ/vm1;->P:Landroid/view/View;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Landroid/view/View;->setScaleX(F)V

    .line 16
    .line 17
    .line 18
    iget v0, p0, Lׅ/vm1;->О:F

    .line 19
    .line 20
    float-to-double v4, v0

    .line 21
    sub-float/2addr v3, v0

    .line 22
    float-to-double v2, v3

    .line 23
    mul-double v2, v2, p1

    .line 24
    .line 25
    add-double/2addr v2, v4

    .line 26
    double-to-float p1, v2

    .line 27
    invoke-virtual {v1, p1}, Landroid/view/View;->setScaleY(F)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final А(Z)V
    .locals 0

    .line 1
    return-void
.end method
