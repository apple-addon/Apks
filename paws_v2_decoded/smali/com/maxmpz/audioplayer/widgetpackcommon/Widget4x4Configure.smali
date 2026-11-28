.class public Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x4Configure;
.super Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;
.source "_"


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;-><init>()V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f14004b

    .line 5
    .line 6
    .line 7
    iput v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->D:I

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final C(Landroid/view/ViewGroup;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->C(Landroid/view/ViewGroup;)V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0d0369

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/16 v1, 0x8

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    const v0, 0x7f0d0355

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Landroid/widget/CheckBox;

    .line 24
    .line 25
    invoke-virtual {p1, p0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final K()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final P()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final b(ILׅ/s92;)V
    .locals 4

    .line 1
    invoke-super {p0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->b(ILׅ/s92;)V

    .line 2
    .line 3
    .line 4
    iget p1, p2, Lׅ/s92;->X:I

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    const v2, 0x7f0d0697

    .line 14
    .line 15
    .line 16
    const v3, 0x7f0d0698

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v2, v3, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->X(IIZ)V

    .line 20
    .line 21
    .line 22
    sget-boolean p1, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->O:Z

    .line 23
    .line 24
    if-eqz p1, :cond_2

    .line 25
    .line 26
    iget p1, p2, Lׅ/s92;->X:I

    .line 27
    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    :cond_1
    const p1, 0x7f0d04b7

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->x(IZ)V

    .line 35
    .line 36
    .line 37
    :cond_2
    return-void
.end method

.method public onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->R:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const v1, 0x7f0d0355

    .line 11
    .line 12
    .line 13
    if-ne v0, v1, :cond_1

    .line 14
    .line 15
    const/16 p1, 0x1000

    .line 16
    .line 17
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k(IZ)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    invoke-super {p0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->onCheckedChanged(Landroid/widget/CompoundButton;Z)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final q()V
    .locals 2

    .line 1
    const v0, 0x7f0b0454

    .line 2
    .line 3
    .line 4
    const v1, 0x7f0b0453

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->r(II)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final y()I
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    return v0
.end method

.method public final z(Lׅ/s92;Landroid/view/ViewGroup;)V
    .locals 3

    .line 1
    invoke-super {p0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z(Lׅ/s92;Landroid/view/ViewGroup;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 6
    .line 7
    .line 8
    const v0, 0x7f0d0355

    .line 9
    .line 10
    .line 11
    const/16 v1, 0x1000

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-static {p1, p2, v0, v1, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->w(Lׅ/s92;Landroid/view/ViewGroup;IIZ)Z

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final К()I
    .locals 1

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    return v0
.end method

.method public final Н()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final Р()I
    .locals 1

    .line 1
    const/16 v0, 0x40

    .line 2
    .line 3
    return v0
.end method

.method public final у()I
    .locals 1

    .line 1
    const/4 v0, 0x6

    .line 2
    return v0
.end method

.method public х()Lcom/maxmpz/audioplayer/widgetpackcommon/В;
    .locals 1

    .line 1
    new-instance v0, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x4Provider;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x4Provider;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
