.class public Lcom/maxmpz/widget/base/AlphaDisabledView;
.super Lcom/maxmpz/widget/base/NonOverlappingView;
.source "_"

# interfaces
.implements Lׅ/pl;


# instance fields
.field public A:F

.field public final B:F

.field public K:Z

.field public x:F

.field public y:Lׅ/h4;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/widget/base/NonOverlappingView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    const v0, 0x3f333333    # 0.7f

    .line 5
    .line 6
    .line 7
    iput v0, p0, Lcom/maxmpz/widget/base/AlphaDisabledView;->B:F

    .line 8
    .line 9
    const/high16 v1, 0x3f800000    # 1.0f

    .line 10
    .line 11
    iput v1, p0, Lcom/maxmpz/widget/base/AlphaDisabledView;->A:F

    .line 12
    .line 13
    sget-object v2, Lׅ/m91;->Х:[I

    .line 14
    .line 15
    invoke-virtual {p1, p2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 p2, 0x0

    .line 20
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    iput p2, p0, Lcom/maxmpz/widget/base/AlphaDisabledView;->B:F

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 27
    .line 28
    .line 29
    iget-boolean p1, p0, Lcom/maxmpz/widget/base/AlphaDisabledView;->K:Z

    .line 30
    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    iget p1, p0, Lcom/maxmpz/widget/base/AlphaDisabledView;->x:F

    .line 34
    .line 35
    iget p2, p0, Lcom/maxmpz/widget/base/AlphaDisabledView;->A:F

    .line 36
    .line 37
    mul-float p1, p1, p2

    .line 38
    .line 39
    invoke-super {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    iput v1, p0, Lcom/maxmpz/widget/base/AlphaDisabledView;->x:F

    .line 44
    .line 45
    const/4 p1, 0x1

    .line 46
    iput-boolean p1, p0, Lcom/maxmpz/widget/base/AlphaDisabledView;->K:Z

    .line 47
    .line 48
    return-void
.end method


# virtual methods
.method public final K0(ZZ)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/AlphaDisabledView;->B:F

    .line 2
    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    .line 5
    if-eqz p2, :cond_5

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p2, 0x0

    .line 10
    invoke-virtual {p0, p2}, Landroid/view/View;->setPressed(Z)V

    .line 11
    .line 12
    .line 13
    :cond_0
    if-eqz p1, :cond_1

    .line 14
    .line 15
    const/high16 v0, 0x3f800000    # 1.0f

    .line 16
    .line 17
    :cond_1
    iget-object p2, p0, Lcom/maxmpz/widget/base/AlphaDisabledView;->y:Lׅ/h4;

    .line 18
    .line 19
    iget v1, p0, Lcom/maxmpz/widget/base/AlphaDisabledView;->A:F

    .line 20
    .line 21
    cmpl-float v1, v1, v0

    .line 22
    .line 23
    if-eqz v1, :cond_4

    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_3

    .line 30
    .line 31
    if-nez p2, :cond_2

    .line 32
    .line 33
    new-instance p2, Lׅ/h4;

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    invoke-direct {p2, v1, p0}, Lׅ/h4;-><init>(ILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iput-object p2, p0, Lcom/maxmpz/widget/base/AlphaDisabledView;->y:Lׅ/h4;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-virtual {p2}, Lׅ/e5;->B()Lׅ/e5;

    .line 43
    .line 44
    .line 45
    :goto_0
    iput v0, p2, Lׅ/h4;->р:F

    .line 46
    .line 47
    iget v1, p0, Lcom/maxmpz/widget/base/AlphaDisabledView;->A:F

    .line 48
    .line 49
    float-to-double v2, v1

    .line 50
    iput-wide v2, p2, Lׅ/h4;->О:D

    .line 51
    .line 52
    sub-float/2addr v0, v1

    .line 53
    float-to-double v0, v0

    .line 54
    iput-wide v0, p2, Lׅ/h4;->p:D

    .line 55
    .line 56
    const-wide/16 v0, 0xfa

    .line 57
    .line 58
    const/4 v2, 0x1

    .line 59
    invoke-virtual {p2, v0, v1, v2}, Lׅ/e5;->x(JZ)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    iput v0, p0, Lcom/maxmpz/widget/base/AlphaDisabledView;->A:F

    .line 64
    .line 65
    iget p2, p0, Lcom/maxmpz/widget/base/AlphaDisabledView;->x:F

    .line 66
    .line 67
    invoke-virtual {p0, p2}, Lcom/maxmpz/widget/base/AlphaDisabledView;->setAlpha(F)V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_4
    if-eqz p2, :cond_7

    .line 72
    .line 73
    invoke-virtual {p2}, Lׅ/e5;->B()Lׅ/e5;

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_5
    if-eqz p1, :cond_6

    .line 78
    .line 79
    const/high16 v0, 0x3f800000    # 1.0f

    .line 80
    .line 81
    :cond_6
    iput v0, p0, Lcom/maxmpz/widget/base/AlphaDisabledView;->A:F

    .line 82
    .line 83
    iget p2, p0, Lcom/maxmpz/widget/base/AlphaDisabledView;->x:F

    .line 84
    .line 85
    invoke-virtual {p0, p2}, Lcom/maxmpz/widget/base/AlphaDisabledView;->setAlpha(F)V

    .line 86
    .line 87
    .line 88
    :cond_7
    :goto_1
    invoke-super {p0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method public final getAlpha()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/AlphaDisabledView;->x:F

    .line 2
    .line 3
    return v0
.end method

.method public final setAlpha(F)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/high16 v1, 0x3f800000    # 1.0f

    .line 3
    .line 4
    invoke-static {p1, v0, v1}, Lcom/maxmpz/utils/Utils;->y(FFF)F

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iput v0, p0, Lcom/maxmpz/widget/base/AlphaDisabledView;->x:F

    .line 9
    .line 10
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/AlphaDisabledView;->K:Z

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget v0, p0, Lcom/maxmpz/widget/base/AlphaDisabledView;->A:F

    .line 15
    .line 16
    mul-float p1, p1, v0

    .line 17
    .line 18
    invoke-super {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    const/4 p1, 0x1

    .line 23
    iput-boolean p1, p0, Lcom/maxmpz/widget/base/AlphaDisabledView;->K:Z

    .line 24
    .line 25
    return-void
.end method
