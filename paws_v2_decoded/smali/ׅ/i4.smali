.class public final Lׅ/i4;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:F

.field public final B:F

.field public А:F

.field public final В:Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;

.field public Х:Z

.field public х:Lׅ/h4;


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;F)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, 0x3f800000    # 1.0f

    .line 5
    .line 6
    iput v0, p0, Lׅ/i4;->А:F

    .line 7
    .line 8
    iput-object p1, p0, Lׅ/i4;->В:Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;

    .line 9
    .line 10
    iput p2, p0, Lׅ/i4;->B:F

    .line 11
    .line 12
    iget-boolean p2, p0, Lׅ/i4;->Х:Z

    .line 13
    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    iget p2, p0, Lׅ/i4;->A:F

    .line 17
    .line 18
    mul-float p2, p2, v0

    .line 19
    .line 20
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->Y1(F)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    iput v0, p0, Lׅ/i4;->A:F

    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    iput-boolean p1, p0, Lׅ/i4;->Х:Z

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final B(F)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/i4;->х:Lׅ/h4;

    .line 2
    .line 3
    iget v1, p0, Lׅ/i4;->А:F

    .line 4
    .line 5
    cmpl-float v1, v1, p1

    .line 6
    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/i4;->В:Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/view/View;->isShown()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    new-instance v0, Lׅ/h4;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-direct {v0, v1, p0}, Lׅ/h4;-><init>(ILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lׅ/i4;->х:Lׅ/h4;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {v0}, Lׅ/e5;->B()Lׅ/e5;

    .line 29
    .line 30
    .line 31
    :goto_0
    iput p1, v0, Lׅ/h4;->р:F

    .line 32
    .line 33
    iget v1, p0, Lׅ/i4;->А:F

    .line 34
    .line 35
    float-to-double v2, v1

    .line 36
    iput-wide v2, v0, Lׅ/h4;->О:D

    .line 37
    .line 38
    sub-float/2addr p1, v1

    .line 39
    float-to-double v1, p1

    .line 40
    iput-wide v1, v0, Lׅ/h4;->p:D

    .line 41
    .line 42
    const-wide/16 v1, 0xfa

    .line 43
    .line 44
    const/4 p1, 0x1

    .line 45
    invoke-virtual {v0, v1, v2, p1}, Lׅ/e5;->x(JZ)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    iput p1, p0, Lׅ/i4;->А:F

    .line 50
    .line 51
    iget p1, p0, Lׅ/i4;->A:F

    .line 52
    .line 53
    invoke-virtual {p0, p1}, Lׅ/i4;->В(F)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_2
    if-eqz v0, :cond_3

    .line 58
    .line 59
    invoke-virtual {v0}, Lׅ/e5;->B()Lׅ/e5;

    .line 60
    .line 61
    .line 62
    :cond_3
    return-void
.end method

.method public final В(F)V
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
    iput v0, p0, Lׅ/i4;->A:F

    .line 9
    .line 10
    iget-boolean v0, p0, Lׅ/i4;->Х:Z

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget v0, p0, Lׅ/i4;->А:F

    .line 15
    .line 16
    mul-float p1, p1, v0

    .line 17
    .line 18
    iget-object v0, p0, Lׅ/i4;->В:Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/base/BusSelectablePopupButtonLayout;->Y1(F)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    const/4 p1, 0x1

    .line 25
    iput-boolean p1, p0, Lׅ/i4;->Х:Z

    .line 26
    .line 27
    return-void
.end method
