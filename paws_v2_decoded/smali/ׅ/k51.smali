.class public final Lׅ/k51;
.super Lׅ/e5;
.source "_"


# instance fields
.field public final synthetic P:I

.field public p:Ljava/lang/Object;

.field public р:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/animation/TimeInterpolator;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lׅ/k51;->P:I

    invoke-direct {p0, p1}, Lׅ/e5;-><init>(Landroid/animation/TimeInterpolator;)V

    return-void
.end method

.method public constructor <init>(Lׅ/d71;Landroid/view/View;Landroid/view/animation/DecelerateInterpolator;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/k51;->P:I

    iput-object p1, p0, Lׅ/k51;->p:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/k51;->р:Ljava/lang/Object;

    .line 5
    invoke-direct {p0, p3}, Lׅ/e5;-><init>(Landroid/animation/TimeInterpolator;)V

    return-void
.end method

.method public constructor <init>(Lׅ/rm1;)V
    .locals 2

    const/4 v0, 0x2

    iput v0, p0, Lׅ/k51;->P:I

    .line 2
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-direct {v0, v1}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    .line 3
    invoke-direct {p0, v0}, Lׅ/e5;-><init>(Landroid/animation/TimeInterpolator;)V

    .line 4
    iput-object p1, p0, Lׅ/k51;->p:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final P(D)V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/k51;->P:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/k51;->р:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/xw1;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lׅ/k51;->p:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v1, Lׅ/rm1;

    .line 15
    .line 16
    double-to-float p1, p1

    .line 17
    invoke-virtual {v1, p1, v0}, Lׅ/rm1;->q(FLׅ/xw1;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void

    .line 21
    :pswitch_0
    iget-object v0, p0, Lׅ/k51;->p:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lׅ/d71;

    .line 24
    .line 25
    iget-object v1, p0, Lׅ/k51;->р:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v1, Landroid/view/View;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lׅ/d71;->A(Landroid/view/View;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_1

    .line 34
    .line 35
    const/4 p1, 0x1

    .line 36
    invoke-virtual {p0, p1, p1}, Lׅ/e5;->Н(ZZ)Lׅ/e5;

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    double-to-float p1, p1

    .line 45
    iget p2, v0, Lׅ/d71;->K:I

    .line 46
    .line 47
    iget v0, v0, Lׅ/d71;->x:I

    .line 48
    .line 49
    invoke-static {p2, v0, p1}, Lcom/maxmpz/utils/Utils;->X(IIF)I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    iput p1, v2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 54
    .line 55
    invoke-virtual {v1}, Landroid/view/View;->requestLayout()V

    .line 56
    .line 57
    .line 58
    :goto_0
    return-void

    .line 59
    :pswitch_1
    iget-object v0, p0, Lׅ/k51;->р:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v0, Landroid/view/View;

    .line 62
    .line 63
    if-eqz v0, :cond_2

    .line 64
    .line 65
    double-to-float v1, p1

    .line 66
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 67
    .line 68
    .line 69
    :cond_2
    iget-object v0, p0, Lׅ/k51;->p:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v0, Landroid/view/View;

    .line 72
    .line 73
    if-eqz v0, :cond_3

    .line 74
    .line 75
    const/high16 v1, 0x3f800000    # 1.0f

    .line 76
    .line 77
    double-to-float p1, p1

    .line 78
    sub-float/2addr v1, p1

    .line 79
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 80
    .line 81
    .line 82
    :cond_3
    return-void

    .line 83
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final А(Z)V
    .locals 3

    .line 1
    iget p1, p0, Lׅ/k51;->P:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/k51;->р:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lׅ/xw1;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/k51;->p:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lׅ/rm1;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lׅ/rm1;->с(Lׅ/xw1;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void

    .line 20
    :pswitch_0
    iget-object p1, p0, Lׅ/k51;->р:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p1, Landroid/view/View;

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, Lׅ/k51;->p:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, Lׅ/d71;

    .line 31
    .line 32
    iget v2, v1, Lׅ/d71;->y:I

    .line 33
    .line 34
    iput v2, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, p1}, Lׅ/d71;->A(Landroid/view/View;)Z

    .line 40
    .line 41
    .line 42
    invoke-static {p1}, Lׅ/d71;->X(Landroid/view/View;)V

    .line 43
    .line 44
    .line 45
    const/4 p1, 0x0

    .line 46
    iput p1, v1, Lׅ/d71;->x:I

    .line 47
    .line 48
    iput p1, v1, Lׅ/d71;->y:I

    .line 49
    .line 50
    return-void

    .line 51
    :pswitch_1
    iget-object p1, p0, Lׅ/k51;->p:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast p1, Landroid/view/View;

    .line 54
    .line 55
    if-eqz p1, :cond_1

    .line 56
    .line 57
    const/16 v0, 0x8

    .line 58
    .line 59
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 60
    .line 61
    .line 62
    :cond_1
    return-void

    .line 63
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
