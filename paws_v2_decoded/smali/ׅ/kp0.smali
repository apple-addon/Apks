.class public final Lׅ/kp0;
.super Lׅ/e5;
.source "_"


# instance fields
.field public P:D

.field public p:D

.field public final synthetic О:Lcom/maxmpz/widget/base/MarqueeFastTextView;

.field public р:I


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/base/MarqueeFastTextView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/kp0;->О:Lcom/maxmpz/widget/base/MarqueeFastTextView;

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
    .locals 2

    .line 1
    iget-wide v0, p0, Lׅ/kp0;->P:D

    .line 2
    .line 3
    mul-double v0, v0, p1

    .line 4
    .line 5
    iget-wide p1, p0, Lׅ/kp0;->p:D

    .line 6
    .line 7
    add-double/2addr p1, v0

    .line 8
    invoke-static {p1, p2}, Lkotlin/math/MathKt;->B(D)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iget-object p2, p0, Lׅ/kp0;->О:Lcom/maxmpz/widget/base/MarqueeFastTextView;

    .line 13
    .line 14
    iget v0, p2, Lcom/maxmpz/widget/base/MarqueeFastTextView;->y0:I

    .line 15
    .line 16
    if-eq p1, v0, :cond_0

    .line 17
    .line 18
    iput p1, p2, Lcom/maxmpz/widget/base/MarqueeFastTextView;->y0:I

    .line 19
    .line 20
    invoke-virtual {p2}, Landroid/view/View;->invalidate()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final А(Z)V
    .locals 2

    .line 1
    iget p1, p0, Lׅ/kp0;->р:I

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/kp0;->О:Lcom/maxmpz/widget/base/MarqueeFastTextView;

    .line 4
    .line 5
    iget v1, v0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->y0:I

    .line 6
    .line 7
    if-eq p1, v1, :cond_0

    .line 8
    .line 9
    iput p1, v0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->y0:I

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/MarqueeFastTextView;->Z()V

    .line 15
    .line 16
    .line 17
    return-void
.end method
