.class public final Lׅ/s91;
.super Lׅ/e5;
.source "_"


# instance fields
.field public P:F

.field public final synthetic p:Lcom/maxmpz/widget/base/RatingBar;

.field public р:F


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/base/RatingBar;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/s91;->p:Lcom/maxmpz/widget/base/RatingBar;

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
    .locals 1

    .line 1
    double-to-float p1, p1

    .line 2
    iget p2, p0, Lׅ/s91;->P:F

    .line 3
    .line 4
    iget v0, p0, Lׅ/s91;->р:F

    .line 5
    .line 6
    invoke-static {p1, p2, v0}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iget-object p2, p0, Lׅ/s91;->p:Lcom/maxmpz/widget/base/RatingBar;

    .line 11
    .line 12
    iput p1, p2, Lcom/maxmpz/widget/base/RatingBar;->j:F

    .line 13
    .line 14
    invoke-virtual {p2}, Lcom/maxmpz/widget/base/RatingBar;->e()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2}, Landroid/view/View;->invalidate()V

    .line 18
    .line 19
    .line 20
    return-void
.end method
