.class public final Lׅ/ml0;
.super Lׅ/e5;
.source "_"


# instance fields
.field public final synthetic P:I

.field public final synthetic р:Lcom/maxmpz/widget/list/ListScrollerView;


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/widget/list/ListScrollerView;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ml0;->P:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ml0;->р:Lcom/maxmpz/widget/list/ListScrollerView;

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
.method public final K()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/ml0;->P:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ml0;->р:Lcom/maxmpz/widget/list/ListScrollerView;

    .line 7
    .line 8
    iget v1, v0, Lcom/maxmpz/widget/list/ListScrollerView;->w:I

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    add-int/2addr v1, v2

    .line 12
    iput v1, v0, Lcom/maxmpz/widget/list/ListScrollerView;->w:I

    .line 13
    .line 14
    iget v1, p0, Lׅ/e5;->K:I

    .line 15
    .line 16
    and-int/2addr v1, v2

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v1, 0x0

    .line 22
    :goto_0
    xor-int/2addr v1, v2

    .line 23
    iput-boolean v1, v0, Lcom/maxmpz/widget/list/ListScrollerView;->v:Z

    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_0
    iget-object v0, p0, Lׅ/ml0;->р:Lcom/maxmpz/widget/list/ListScrollerView;

    .line 27
    .line 28
    iget v1, v0, Lcom/maxmpz/widget/list/ListScrollerView;->w:I

    .line 29
    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    iput v1, v0, Lcom/maxmpz/widget/list/ListScrollerView;->w:I

    .line 33
    .line 34
    return-void

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final P(D)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/ml0;->P:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/16 v0, 0xff

    .line 7
    .line 8
    int-to-double v0, v0

    .line 9
    mul-double v0, v0, p1

    .line 10
    .line 11
    const-wide/high16 p1, 0x3fe0000000000000L    # 0.5

    .line 12
    .line 13
    add-double/2addr v0, p1

    .line 14
    double-to-int p1, v0

    .line 15
    const/4 p2, 0x1

    .line 16
    iget-object v0, p0, Lׅ/ml0;->р:Lcom/maxmpz/widget/list/ListScrollerView;

    .line 17
    .line 18
    iput-boolean p2, v0, Lcom/maxmpz/widget/list/ListScrollerView;->s:Z

    .line 19
    .line 20
    iget-object p2, v0, Lcom/maxmpz/widget/list/ListScrollerView;->y:Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    if-eqz p2, :cond_0

    .line 23
    .line 24
    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-object p2, v0, Lcom/maxmpz/widget/list/ListScrollerView;->K:Landroid/graphics/drawable/Drawable;

    .line 28
    .line 29
    if-eqz p2, :cond_1

    .line 30
    .line 31
    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 32
    .line 33
    .line 34
    :cond_1
    const/4 p1, 0x0

    .line 35
    iput-boolean p1, v0, Lcom/maxmpz/widget/list/ListScrollerView;->s:Z

    .line 36
    .line 37
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :pswitch_0
    const/16 v0, 0xff

    .line 42
    .line 43
    int-to-double v0, v0

    .line 44
    mul-double v0, v0, p1

    .line 45
    .line 46
    const-wide/high16 p1, 0x3fe0000000000000L    # 0.5

    .line 47
    .line 48
    add-double/2addr v0, p1

    .line 49
    double-to-int p1, v0

    .line 50
    const/4 p2, 0x1

    .line 51
    iget-object v0, p0, Lׅ/ml0;->р:Lcom/maxmpz/widget/list/ListScrollerView;

    .line 52
    .line 53
    iput-boolean p2, v0, Lcom/maxmpz/widget/list/ListScrollerView;->s:Z

    .line 54
    .line 55
    iget-object p2, v0, Lcom/maxmpz/widget/list/ListScrollerView;->b:Landroid/graphics/Paint;

    .line 56
    .line 57
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 58
    .line 59
    .line 60
    iget-object p2, v0, Lcom/maxmpz/widget/list/ListScrollerView;->i:Landroid/graphics/drawable/Drawable;

    .line 61
    .line 62
    if-eqz p2, :cond_2

    .line 63
    .line 64
    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 65
    .line 66
    .line 67
    :cond_2
    const/4 p1, 0x0

    .line 68
    iput-boolean p1, v0, Lcom/maxmpz/widget/list/ListScrollerView;->s:Z

    .line 69
    .line 70
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    nop

    .line 75
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final А(Z)V
    .locals 3

    .line 1
    iget p1, p0, Lׅ/ml0;->P:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/ml0;->р:Lcom/maxmpz/widget/list/ListScrollerView;

    .line 7
    .line 8
    iget v0, p1, Lcom/maxmpz/widget/list/ListScrollerView;->B:I

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    invoke-virtual {p1, v0}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    .line 18
    .line 19
    .line 20
    iput-boolean v2, p1, Lcom/maxmpz/widget/list/ListScrollerView;->v:Z

    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_0
    iget-object p1, p0, Lׅ/ml0;->р:Lcom/maxmpz/widget/list/ListScrollerView;

    .line 24
    .line 25
    iget v0, p1, Lcom/maxmpz/widget/list/ListScrollerView;->B:I

    .line 26
    .line 27
    const/4 v1, -0x1

    .line 28
    if-ne v0, v1, :cond_1

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    const/4 v0, 0x0

    .line 33
    :goto_1
    invoke-virtual {p1, v0}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    .line 34
    .line 35
    .line 36
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final Р()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/ml0;->P:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ml0;->р:Lcom/maxmpz/widget/list/ListScrollerView;

    .line 7
    .line 8
    iget v1, v0, Lcom/maxmpz/widget/list/ListScrollerView;->w:I

    .line 9
    .line 10
    add-int/lit8 v1, v1, -0x1

    .line 11
    .line 12
    iput v1, v0, Lcom/maxmpz/widget/list/ListScrollerView;->w:I

    .line 13
    .line 14
    return-void

    .line 15
    :pswitch_0
    iget-object v0, p0, Lׅ/ml0;->р:Lcom/maxmpz/widget/list/ListScrollerView;

    .line 16
    .line 17
    iget v1, v0, Lcom/maxmpz/widget/list/ListScrollerView;->w:I

    .line 18
    .line 19
    add-int/lit8 v1, v1, -0x1

    .line 20
    .line 21
    iput v1, v0, Lcom/maxmpz/widget/list/ListScrollerView;->w:I

    .line 22
    .line 23
    return-void

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
