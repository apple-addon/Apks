.class public Lcom/maxmpz/audioplayer/widgetpackcommon/Widget2x2Configure;
.super Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Configure;
.source "_"


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Configure;-><init>()V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f140049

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
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Configure;->C(Landroid/view/ViewGroup;)V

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
    check-cast v0, Landroid/widget/CheckBox;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 18
    .line 19
    .line 20
    const v0, 0x7f0d0355

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const/16 v2, 0x8

    .line 28
    .line 29
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    const v0, 0x7f0d0587

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Landroid/widget/CheckBox;

    .line 40
    .line 41
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, p0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final H()I
    .locals 1

    .line 1
    const/16 v0, -0x40

    .line 2
    .line 3
    return v0
.end method

.method public final K()I
    .locals 1

    .line 1
    const/16 v0, -0x18

    .line 2
    .line 3
    return v0
.end method

.method public final o(Landroid/view/ViewGroup;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->o(Landroid/view/ViewGroup;)V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0d0526

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/16 v0, 0x8

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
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
    const v1, 0x7f0d0369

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
    const v1, 0x7f0d0587

    .line 22
    .line 23
    .line 24
    if-ne v0, v1, :cond_2

    .line 25
    .line 26
    xor-int/lit8 p1, p2, 0x1

    .line 27
    .line 28
    const/16 p2, 0x4000

    .line 29
    .line 30
    invoke-virtual {p0, p2, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k(IZ)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_2
    invoke-super {p0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Configure;->onCheckedChanged(Landroid/widget/CompoundButton;Z)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final q()V
    .locals 2

    .line 1
    const v0, 0x7f0b0408

    .line 2
    .line 3
    .line 4
    const v1, 0x7f0b0407

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->r(II)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final z(Lׅ/s92;Landroid/view/ViewGroup;)V
    .locals 4

    .line 1
    invoke-super {p0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Configure;->z(Lׅ/s92;Landroid/view/ViewGroup;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 6
    .line 7
    .line 8
    const v1, 0x7f0d0369

    .line 9
    .line 10
    .line 11
    const/16 v2, 0x1000

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-static {p1, p2, v1, v2, v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->w(Lׅ/s92;Landroid/view/ViewGroup;IIZ)Z

    .line 15
    .line 16
    .line 17
    const v1, 0x7f0d0587

    .line 18
    .line 19
    .line 20
    const/16 v2, 0x4000

    .line 21
    .line 22
    invoke-static {p1, p2, v1, v2, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->w(Lׅ/s92;Landroid/view/ViewGroup;IIZ)Z

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final К()I
    .locals 1

    .line 1
    const/16 v0, 0x60

    .line 2
    .line 3
    return v0
.end method

.method public final Н()I
    .locals 1

    .line 1
    const/16 v0, 0x100

    .line 2
    .line 3
    return v0
.end method

.method public final Р()I
    .locals 1

    .line 1
    const/16 v0, 0x100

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

.method public final х()Lcom/maxmpz/audioplayer/widgetpackcommon/В;
    .locals 1

    .line 1
    new-instance v0, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget2x2Provider;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget2x2Provider;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
