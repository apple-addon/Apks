.class public final Lׅ/lg;
.super Lׅ/e5;
.source "_"


# instance fields
.field public final synthetic O:Lcom/maxmpz/widget/base/В;

.field public P:F

.field public p:F

.field public О:I

.field public р:F


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/base/В;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/lg;->O:Lcom/maxmpz/widget/base/В;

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
.method public final P(D)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/lg;->O:Lcom/maxmpz/widget/base/В;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/widget/base/В;->v:Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    double-to-float p1, p1

    .line 8
    iget p2, p0, Lׅ/lg;->P:F

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-static {p1, p2, v2}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    iget v3, p0, Lׅ/lg;->р:F

    .line 16
    .line 17
    invoke-static {p1, v3, v2}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    neg-float p2, p2

    .line 22
    float-to-int p2, p2

    .line 23
    iget v2, p0, Lׅ/lg;->p:F

    .line 24
    .line 25
    sub-float/2addr v2, p1

    .line 26
    float-to-int p1, v2

    .line 27
    iget v2, p0, Lׅ/lg;->О:I

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-virtual {v1, p2, v3, p1, v2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method
