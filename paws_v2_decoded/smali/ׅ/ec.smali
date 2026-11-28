.class public final Lׅ/ec;
.super Lׅ/e5;
.source "_"


# instance fields
.field public final synthetic P:I

.field public final p:Ljava/lang/Object;

.field public р:I


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/base/NonOverlappingView;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/ec;->P:I

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lׅ/e5;-><init>(Landroid/animation/TimeInterpolator;)V

    .line 2
    iput-object p1, p0, Lׅ/ec;->p:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/fc;I)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/ec;->P:I

    iput-object p1, p0, Lׅ/ec;->p:Ljava/lang/Object;

    iput p2, p0, Lׅ/ec;->р:I

    const/4 p1, 0x0

    .line 3
    invoke-direct {p0, p1}, Lׅ/e5;-><init>(Landroid/animation/TimeInterpolator;)V

    return-void
.end method


# virtual methods
.method public final P(D)V
    .locals 6

    .line 1
    iget v0, p0, Lׅ/ec;->P:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ec;->p:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/maxmpz/widget/base/NonOverlappingView;

    .line 9
    .line 10
    double-to-float p1, p1

    .line 11
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :pswitch_0
    iget v0, p0, Lׅ/ec;->р:I

    .line 16
    .line 17
    iget-object v1, p0, Lׅ/ec;->p:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v1, Lׅ/fc;

    .line 20
    .line 21
    iget-object v2, v1, Lׅ/fc;->K:Lׅ/en1;

    .line 22
    .line 23
    if-nez v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Lׅ/e5;->B()Lׅ/e5;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {v2}, Lׅ/b22;->v()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-nez v3, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0}, Lׅ/e5;->B()Lׅ/e5;

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iget v3, v1, Lׅ/fc;->y:I

    .line 40
    .line 41
    const/4 v4, 0x5

    .line 42
    if-eq v3, v4, :cond_2

    .line 43
    .line 44
    invoke-virtual {p0}, Lׅ/e5;->B()Lׅ/e5;

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    iget v3, v1, Lׅ/fc;->a:F

    .line 49
    .line 50
    float-to-double v3, v3

    .line 51
    mul-double v3, v3, p1

    .line 52
    .line 53
    double-to-float v3, v3

    .line 54
    iget v4, v1, Lׅ/fc;->d:F

    .line 55
    .line 56
    float-to-double v4, v4

    .line 57
    mul-double p1, p1, v4

    .line 58
    .line 59
    double-to-float p1, p1

    .line 60
    iget p2, v1, Lׅ/fc;->b:F

    .line 61
    .line 62
    sub-float p2, v3, p2

    .line 63
    .line 64
    iget v4, v1, Lׅ/fc;->e:F

    .line 65
    .line 66
    sub-float v4, p1, v4

    .line 67
    .line 68
    iput v3, v1, Lׅ/fc;->b:F

    .line 69
    .line 70
    iput p1, v1, Lׅ/fc;->e:F

    .line 71
    .line 72
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    const/4 v1, 0x0

    .line 77
    cmpg-float p1, p1, v1

    .line 78
    .line 79
    if-nez p1, :cond_3

    .line 80
    .line 81
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    cmpg-float p1, p1, v1

    .line 86
    .line 87
    if-nez p1, :cond_3

    .line 88
    .line 89
    and-int/lit8 p1, v0, 0x2

    .line 90
    .line 91
    if-eqz p1, :cond_4

    .line 92
    .line 93
    :cond_3
    invoke-interface {v2, p2, v4, v0}, Lׅ/en1;->у(FFI)V

    .line 94
    .line 95
    .line 96
    :cond_4
    :goto_0
    return-void

    .line 97
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public А(Z)V
    .locals 1

    .line 1
    iget p1, p0, Lׅ/ec;->P:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    iget-object p1, p0, Lׅ/ec;->p:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p1, Lcom/maxmpz/widget/base/NonOverlappingView;

    .line 10
    .line 11
    iget v0, p0, Lׅ/ec;->р:I

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    const/high16 v0, 0x3f800000    # 1.0f

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public К(J)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/ec;->P:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    iget-object v0, p0, Lׅ/ec;->p:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lׅ/fc;

    .line 10
    .line 11
    invoke-virtual {v0, p1, p2}, Lׅ/fc;->Н(J)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public Р()V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/ec;->P:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    iget-object v0, p0, Lׅ/ec;->p:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lׅ/fc;

    .line 10
    .line 11
    invoke-virtual {v0}, Lׅ/fc;->К()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
