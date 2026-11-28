.class public final Lׅ/wv0;
.super Lׅ/h5;
.source "_"


# instance fields
.field public final O:F

.field public final P:Landroid/view/View;

.field public final p:F

.field public final О:Lׅ/fx;

.field public final о:F

.field public final р:F


# direct methods
.method public constructor <init>(Landroid/view/View;FFLׅ/fx;)V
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
    iput-object p1, p0, Lׅ/wv0;->P:Landroid/view/View;

    .line 12
    .line 13
    iput p2, p0, Lׅ/wv0;->р:F

    .line 14
    .line 15
    iput p3, p0, Lׅ/wv0;->p:F

    .line 16
    .line 17
    iput-object p4, p0, Lׅ/wv0;->О:Lׅ/fx;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getTranslationX()F

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    iput p2, p0, Lׅ/wv0;->O:F

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/view/View;->getTranslationY()F

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iput p1, p0, Lׅ/wv0;->о:F

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final P(D)V
    .locals 6

    .line 1
    iget v0, p0, Lׅ/wv0;->O:F

    .line 2
    .line 3
    float-to-double v1, v0

    .line 4
    iget v3, p0, Lׅ/wv0;->р:F

    .line 5
    .line 6
    sub-float/2addr v3, v0

    .line 7
    float-to-double v3, v3

    .line 8
    mul-double v3, v3, p1

    .line 9
    .line 10
    add-double/2addr v3, v1

    .line 11
    double-to-float v0, v3

    .line 12
    iget-object v1, p0, Lׅ/wv0;->P:Landroid/view/View;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Landroid/view/View;->setTranslationX(F)V

    .line 15
    .line 16
    .line 17
    iget v0, p0, Lׅ/wv0;->о:F

    .line 18
    .line 19
    float-to-double v2, v0

    .line 20
    iget v4, p0, Lׅ/wv0;->p:F

    .line 21
    .line 22
    sub-float/2addr v4, v0

    .line 23
    float-to-double v4, v4

    .line 24
    mul-double v4, v4, p1

    .line 25
    .line 26
    add-double/2addr v4, v2

    .line 27
    double-to-float p1, v4

    .line 28
    invoke-virtual {v1, p1}, Landroid/view/View;->setTranslationY(F)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final А(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/wv0;->О:Lׅ/fx;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lׅ/fx;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
