.class public Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Configure;
.super Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;
.source "_"


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;-><init>()V

    .line 2
    .line 3
    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v1, 0x1f

    .line 7
    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    const v0, 0x7f14004a

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const v0, 0x7f140048

    .line 15
    .line 16
    .line 17
    :goto_0
    iput v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->D:I

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public C(Landroid/view/ViewGroup;)V
    .locals 1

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
    check-cast v0, Landroid/widget/CheckBox;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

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
    const/16 v0, 0x8

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public F(Z)V
    .locals 1

    .line 1
    const v0, 0x7f0d048e

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->x(IZ)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public H()I
    .locals 1

    .line 1
    const/4 v0, -0x8

    .line 2
    return v0
.end method

.method public K()I
    .locals 1

    .line 1
    const/16 v0, -0x32

    .line 2
    .line 3
    return v0
.end method

.method public P()I
    .locals 1

    .line 1
    const/16 v0, -0x10

    .line 2
    .line 3
    return v0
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
    const v1, 0x7f0d0356

    .line 22
    .line 23
    .line 24
    if-ne v0, v1, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Configure;->F(Z)V

    .line 27
    .line 28
    .line 29
    :cond_2
    invoke-super {p0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->onCheckedChanged(Landroid/widget/CompoundButton;Z)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public q()V
    .locals 2

    .line 1
    const v0, 0x7f0b0478

    .line 2
    .line 3
    .line 4
    const v1, 0x7f0b0477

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
    sget-boolean v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->O:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x10

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/16 v0, 0x8

    .line 9
    .line 10
    return v0
.end method

.method public z(Lׅ/s92;Landroid/view/ViewGroup;)V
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
    const v0, 0x7f0d0369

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

.method public К()I
    .locals 1

    .line 1
    const/16 v0, 0x48

    .line 2
    .line 3
    return v0
.end method

.method public Н()I
    .locals 1

    .line 1
    const/16 v0, 0x28

    .line 2
    .line 3
    return v0
.end method

.method public Р()I
    .locals 1

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    return v0
.end method

.method public у()I
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
    return v0
.end method

.method public х()Lcom/maxmpz/audioplayer/widgetpackcommon/В;
    .locals 1

    .line 1
    new-instance v0, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
