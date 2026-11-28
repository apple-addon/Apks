.class public final Lׅ/h4;
.super Lׅ/e5;
.source "_"


# instance fields
.field public final synthetic O:Ljava/lang/Object;

.field public final synthetic P:I

.field public p:D

.field public О:D

.field public р:F


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/h4;->P:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/h4;->O:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lׅ/e5;-><init>(Landroid/animation/TimeInterpolator;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final P(D)V
    .locals 5

    .line 1
    iget v0, p0, Lׅ/h4;->P:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/h4;->O:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/maxmpz/widget/base/FastTextView;

    .line 9
    .line 10
    iget-wide v1, p0, Lׅ/h4;->О:D

    .line 11
    .line 12
    iget-wide v3, p0, Lׅ/h4;->p:D

    .line 13
    .line 14
    mul-double v3, v3, p1

    .line 15
    .line 16
    add-double/2addr v3, v1

    .line 17
    double-to-float p1, v3

    .line 18
    iput p1, v0, Lcom/maxmpz/widget/base/FastTextView;->i0:F

    .line 19
    .line 20
    iget p1, v0, Lcom/maxmpz/widget/base/FastTextView;->h0:F

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/base/FastTextView;->setAlpha(F)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_0
    iget-object v0, p0, Lׅ/h4;->O:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Lcom/maxmpz/widget/base/AlphaDisabledView;

    .line 29
    .line 30
    iget-wide v1, p0, Lׅ/h4;->О:D

    .line 31
    .line 32
    iget-wide v3, p0, Lׅ/h4;->p:D

    .line 33
    .line 34
    mul-double v3, v3, p1

    .line 35
    .line 36
    add-double/2addr v3, v1

    .line 37
    double-to-float p1, v3

    .line 38
    iput p1, v0, Lcom/maxmpz/widget/base/AlphaDisabledView;->A:F

    .line 39
    .line 40
    iget p1, v0, Lcom/maxmpz/widget/base/AlphaDisabledView;->x:F

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/base/AlphaDisabledView;->setAlpha(F)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :pswitch_1
    iget-object v0, p0, Lׅ/h4;->O:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v0, Lׅ/i4;

    .line 49
    .line 50
    iget-wide v1, p0, Lׅ/h4;->О:D

    .line 51
    .line 52
    iget-wide v3, p0, Lׅ/h4;->p:D

    .line 53
    .line 54
    mul-double v3, v3, p1

    .line 55
    .line 56
    add-double/2addr v3, v1

    .line 57
    double-to-float p1, v3

    .line 58
    iput p1, v0, Lׅ/i4;->А:F

    .line 59
    .line 60
    iget p1, v0, Lׅ/i4;->A:F

    .line 61
    .line 62
    invoke-virtual {v0, p1}, Lׅ/i4;->В(F)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    nop

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final А(Z)V
    .locals 1

    .line 1
    iget p1, p0, Lׅ/h4;->P:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/h4;->O:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lcom/maxmpz/widget/base/FastTextView;

    .line 9
    .line 10
    iget v0, p0, Lׅ/h4;->р:F

    .line 11
    .line 12
    iput v0, p1, Lcom/maxmpz/widget/base/FastTextView;->i0:F

    .line 13
    .line 14
    iget v0, p1, Lcom/maxmpz/widget/base/FastTextView;->h0:F

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/base/FastTextView;->setAlpha(F)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    iget-object p1, p0, Lׅ/h4;->O:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p1, Lcom/maxmpz/widget/base/AlphaDisabledView;

    .line 23
    .line 24
    iget v0, p0, Lׅ/h4;->р:F

    .line 25
    .line 26
    iput v0, p1, Lcom/maxmpz/widget/base/AlphaDisabledView;->A:F

    .line 27
    .line 28
    iget v0, p1, Lcom/maxmpz/widget/base/AlphaDisabledView;->x:F

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/base/AlphaDisabledView;->setAlpha(F)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :pswitch_1
    iget-object p1, p0, Lׅ/h4;->O:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p1, Lׅ/i4;

    .line 37
    .line 38
    iget v0, p0, Lׅ/h4;->р:F

    .line 39
    .line 40
    iput v0, p1, Lׅ/i4;->А:F

    .line 41
    .line 42
    iget v0, p1, Lׅ/i4;->A:F

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Lׅ/i4;->В(F)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    nop

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
