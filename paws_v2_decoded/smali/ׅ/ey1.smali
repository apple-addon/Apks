.class public final Lׅ/ey1;
.super Lׅ/e5;
.source "_"


# instance fields
.field public final P:Z

.field public final p:I

.field public final synthetic О:Lcom/maxmpz/widget/player/SubAAButtonsLayout;

.field public final р:I


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/player/SubAAButtonsLayout;ZI)V
    .locals 1

    .line 1
    iput-object p1, p0, Lׅ/ey1;->О:Lcom/maxmpz/widget/player/SubAAButtonsLayout;

    .line 2
    .line 3
    new-instance v0, Landroid/view/animation/AccelerateInterpolator;

    .line 4
    .line 5
    invoke-direct {v0}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, v0}, Lׅ/e5;-><init>(Landroid/animation/TimeInterpolator;)V

    .line 9
    .line 10
    .line 11
    iput-boolean p2, p0, Lׅ/ey1;->P:Z

    .line 12
    .line 13
    iput p3, p0, Lׅ/ey1;->р:I

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/view/View;->getScrollX()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iput p1, p0, Lׅ/ey1;->p:I

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final P(D)V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/ey1;->р:I

    .line 2
    .line 3
    int-to-double v0, v0

    .line 4
    mul-double v0, v0, p1

    .line 5
    .line 6
    invoke-static {v0, v1}, Lkotlin/math/MathKt;->B(D)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iget-boolean p2, p0, Lׅ/ey1;->P:Z

    .line 11
    .line 12
    if-eqz p2, :cond_0

    .line 13
    .line 14
    const/4 p2, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p2, -0x1

    .line 17
    :goto_0
    mul-int p1, p1, p2

    .line 18
    .line 19
    iget p2, p0, Lׅ/ey1;->p:I

    .line 20
    .line 21
    add-int/2addr p1, p2

    .line 22
    sget p2, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->k0:I

    .line 23
    .line 24
    iget-object p2, p0, Lׅ/ey1;->О:Lcom/maxmpz/widget/player/SubAAButtonsLayout;

    .line 25
    .line 26
    iget v0, p2, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-static {p1, v1, v0}, Lkotlin/text/CharsKt;->А(III)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    invoke-virtual {p2, p1}, Landroid/view/View;->setScrollX(I)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p2, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->v:Lׅ/dy1;

    .line 37
    .line 38
    if-eqz p1, :cond_1

    .line 39
    .line 40
    iget v0, p1, Lׅ/dy1;->y:F

    .line 41
    .line 42
    iget v1, p1, Lׅ/dy1;->у:F

    .line 43
    .line 44
    iget v2, p1, Lׅ/dy1;->К:F

    .line 45
    .line 46
    iget p1, p1, Lׅ/dy1;->K:F

    .line 47
    .line 48
    invoke-virtual {p2, v0, v1, v2, p1}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->z1(FFFF)V

    .line 49
    .line 50
    .line 51
    :cond_1
    return-void
.end method

.method public final А(Z)V
    .locals 4

    .line 1
    iget-boolean p1, p0, Lׅ/ey1;->P:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p1, -0x1

    .line 8
    :goto_0
    iget v0, p0, Lׅ/ey1;->р:I

    .line 9
    .line 10
    mul-int v0, v0, p1

    .line 11
    .line 12
    iget p1, p0, Lׅ/ey1;->p:I

    .line 13
    .line 14
    add-int/2addr v0, p1

    .line 15
    sget p1, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->k0:I

    .line 16
    .line 17
    iget-object p1, p0, Lׅ/ey1;->О:Lcom/maxmpz/widget/player/SubAAButtonsLayout;

    .line 18
    .line 19
    iget v1, p1, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-static {v0, v2, v1}, Lkotlin/text/CharsKt;->А(III)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->setScrollX(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->F1()V

    .line 30
    .line 31
    .line 32
    iget-object v0, p1, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->v:Lׅ/dy1;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iget v1, v0, Lׅ/dy1;->y:F

    .line 37
    .line 38
    iget v2, v0, Lׅ/dy1;->у:F

    .line 39
    .line 40
    iget v3, v0, Lׅ/dy1;->К:F

    .line 41
    .line 42
    iget v0, v0, Lׅ/dy1;->K:F

    .line 43
    .line 44
    invoke-virtual {p1, v1, v2, v3, v0}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->z1(FFFF)V

    .line 45
    .line 46
    .line 47
    :cond_1
    return-void
.end method
