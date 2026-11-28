.class public final Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x1Configure;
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
    const v0, 0x7f140048

    .line 5
    .line 6
    .line 7
    iput v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->D:I

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final F(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final H()I
    .locals 1

    .line 1
    const/16 v0, -0x10

    .line 2
    .line 3
    return v0
.end method

.method public final K()I
    .locals 1

    .line 1
    const/16 v0, -0x20

    .line 2
    .line 3
    return v0
.end method

.method public final P()I
    .locals 1

    .line 1
    const/16 v0, -0x10

    .line 2
    .line 3
    return v0
.end method

.method public final f(Landroid/util/JsonReader;Z)Lׅ/s92;
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->f(Landroid/util/JsonReader;Z)Lׅ/s92;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    sget-boolean p2, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->O:Z

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    iget p2, p1, Lׅ/s92;->с:F

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    cmpl-float p2, p2, v0

    .line 15
    .line 16
    if-ltz p2, :cond_0

    .line 17
    .line 18
    iget p2, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->t:I

    .line 19
    .line 20
    const/16 v0, 0x6d

    .line 21
    .line 22
    if-ge p2, v0, :cond_0

    .line 23
    .line 24
    sget-boolean p2, Lׅ/p31;->o:Z

    .line 25
    .line 26
    if-nez p2, :cond_0

    .line 27
    .line 28
    const/4 p2, 0x0

    .line 29
    iput p2, p1, Lׅ/s92;->р:I

    .line 30
    .line 31
    :cond_0
    return-object p1
.end method

.method public final q()V
    .locals 2

    .line 1
    const v0, 0x7f0b0478

    .line 2
    .line 3
    .line 4
    const v1, 0x7f0b0422

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->r(II)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final К()I
    .locals 1

    .line 1
    const/16 v0, 0x24

    .line 2
    .line 3
    return v0
.end method

.method public final Н()I
    .locals 1

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    return v0
.end method

.method public final Р()I
    .locals 1

    .line 1
    const/16 v0, 0x12

    .line 2
    .line 3
    return v0
.end method

.method public final х()Lcom/maxmpz/audioplayer/widgetpackcommon/В;
    .locals 1

    .line 1
    new-instance v0, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x1Provider;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x1Provider;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
