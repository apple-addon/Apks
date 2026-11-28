.class public final Lׅ/uq;
.super Lcom/maxmpz/widget/player/RoundKnob;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public final i0:I

.field public final j0:I

.field public final k0:I

.field public final l0:Z

.field public m0:Lcom/maxmpz/widget/MsgBus;

.field public n0:Lcom/maxmpz/widget/MsgBus;

.field public o0:Lcom/maxmpz/widget/StateBus;

.field public p0:Lcom/maxmpz/widget/StateBus;

.field public q0:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, p3}, Lcom/maxmpz/widget/player/RoundKnob;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    .line 4
    .line 5
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 6
    .line 7
    iput-object v1, p0, Lׅ/uq;->m0:Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    iput-object v1, p0, Lׅ/uq;->n0:Lcom/maxmpz/widget/MsgBus;

    .line 10
    .line 11
    sget-object v1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 12
    .line 13
    iput-object v1, p0, Lׅ/uq;->o0:Lcom/maxmpz/widget/StateBus;

    .line 14
    .line 15
    sget-object v1, Lׅ/m91;->с:[I

    .line 16
    .line 17
    invoke-virtual {p1, p2, v1, v0, p3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1, v0, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    iput p2, p0, Lׅ/uq;->i0:I

    .line 26
    .line 27
    const/4 p2, 0x2

    .line 28
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    iput p2, p0, Lׅ/uq;->j0:I

    .line 33
    .line 34
    const/4 p2, 0x1

    .line 35
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    iput p2, p0, Lׅ/uq;->k0:I

    .line 40
    .line 41
    const/4 p2, 0x3

    .line 42
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    iput-boolean p2, p0, Lׅ/uq;->l0:Z

    .line 47
    .line 48
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 49
    .line 50
    .line 51
    return-void
.end method


# virtual methods
.method public final f()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/uq;->p0:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f0d015d

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v1}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainTh(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iput-object v0, p0, Lׅ/uq;->p0:Lcom/maxmpz/widget/StateBus;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    if-nez v0, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    return v0

    .line 26
    :cond_1
    const v1, 0x7f0d03d2

    .line 27
    .line 28
    .line 29
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    return v0
.end method

.method public final i(Lcom/maxmpz/widget/StateBus;Z)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget v2, p0, Lׅ/uq;->j0:I

    .line 4
    .line 5
    if-eqz v2, :cond_2

    .line 6
    .line 7
    invoke-interface {p1, v2}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ne v2, v1, :cond_0

    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v3, 0x0

    .line 16
    :goto_0
    invoke-virtual {p0, v3}, Lcom/maxmpz/widget/player/RoundKnob;->setEnabled(Z)V

    .line 17
    .line 18
    .line 19
    const/4 v3, -0x1

    .line 20
    if-ne v2, v3, :cond_1

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    const/4 v2, 0x0

    .line 25
    :goto_1
    iput-boolean v2, p0, Lׅ/n82;->A:Z

    .line 26
    .line 27
    :cond_2
    iget-boolean v2, p0, Lׅ/n82;->A:Z

    .line 28
    .line 29
    if-eqz v2, :cond_3

    .line 30
    .line 31
    invoke-virtual {p0, v1, p2}, Lcom/maxmpz/widget/player/RoundKnob;->g(ZZ)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_3
    iget v1, p0, Lׅ/uq;->i0:I

    .line 36
    .line 37
    if-eqz v1, :cond_4

    .line 38
    .line 39
    invoke-virtual {p0, v0, p2}, Lcom/maxmpz/widget/player/RoundKnob;->g(ZZ)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, v1}, Lcom/maxmpz/widget/StateBus;->getFloatState(I)F

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    float-to-double v1, p1

    .line 47
    invoke-virtual {p0, v1, v2, p2, v0}, Lcom/maxmpz/widget/player/RoundKnob;->с(DIZ)V

    .line 48
    .line 49
    .line 50
    :cond_4
    return-void
.end method

.method public final o(DZ)V
    .locals 6

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/maxmpz/widget/player/RoundKnob;->o(DZ)V

    .line 2
    .line 3
    .line 4
    if-eqz p3, :cond_2

    .line 5
    .line 6
    iget p1, p0, Lׅ/uq;->i0:I

    .line 7
    .line 8
    if-eqz p1, :cond_2

    .line 9
    .line 10
    iget-object p1, p0, Lcom/maxmpz/widget/player/RoundKnob;->W:Lׅ/vq;

    .line 11
    .line 12
    iget-boolean p2, p0, Lcom/maxmpz/widget/player/RoundKnob;->o:Z

    .line 13
    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    iget-wide p2, p0, Lcom/maxmpz/widget/player/RoundKnob;->C:D

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-wide p2, p0, Lcom/maxmpz/widget/player/RoundKnob;->O:D

    .line 20
    .line 21
    :goto_0
    const/4 v0, 0x0

    .line 22
    invoke-interface {p1, p2, p3, v0}, Lׅ/vq;->Р(DZ)D

    .line 23
    .line 24
    .line 25
    move-result-wide p1

    .line 26
    iget-object p3, p0, Lׅ/uq;->n0:Lcom/maxmpz/widget/MsgBus;

    .line 27
    .line 28
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 29
    .line 30
    if-ne p3, v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    const v0, 0x7f0d0036

    .line 37
    .line 38
    .line 39
    invoke-static {p3, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 40
    .line 41
    .line 42
    move-result-object p3

    .line 43
    iput-object p3, p0, Lׅ/uq;->n0:Lcom/maxmpz/widget/MsgBus;

    .line 44
    .line 45
    :cond_1
    iget-object v0, p0, Lׅ/uq;->n0:Lcom/maxmpz/widget/MsgBus;

    .line 46
    .line 47
    double-to-float p1, p1

    .line 48
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    const/4 v5, 0x0

    .line 53
    const v2, 0x7f0d00fa

    .line 54
    .line 55
    .line 56
    iget v3, p0, Lׅ/uq;->i0:I

    .line 57
    .line 58
    move-object v1, p0

    .line 59
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :cond_2
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/maxmpz/widget/player/RoundKnob;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Lׅ/uq;->o0:Lcom/maxmpz/widget/StateBus;

    .line 9
    .line 10
    sget-object v2, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 11
    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    const v1, 0x7f0d0035

    .line 15
    .line 16
    .line 17
    invoke-static {v0, v1}, Lcom/maxmpz/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lׅ/uq;->o0:Lcom/maxmpz/widget/StateBus;

    .line 22
    .line 23
    :cond_0
    iget-boolean v0, p0, Lׅ/uq;->q0:Z

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    iget-object v0, p0, Lׅ/uq;->o0:Lcom/maxmpz/widget/StateBus;

    .line 28
    .line 29
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lׅ/uq;->m0:Lcom/maxmpz/widget/MsgBus;

    .line 34
    .line 35
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 36
    .line 37
    .line 38
    :cond_1
    iget-object v0, p0, Lׅ/uq;->o0:Lcom/maxmpz/widget/StateBus;

    .line 39
    .line 40
    iget-boolean v1, p0, Lׅ/uq;->l0:Z

    .line 41
    .line 42
    invoke-virtual {p0, v0, v1}, Lׅ/uq;->i(Lcom/maxmpz/widget/StateBus;Z)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 3

    .line 1
    iget p1, p0, Lׅ/uq;->k0:I

    .line 2
    .line 3
    const/4 p5, 0x1

    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lׅ/uq;->o0:Lcom/maxmpz/widget/StateBus;

    .line 7
    .line 8
    invoke-virtual {p0, p1, p5}, Lׅ/uq;->i(Lcom/maxmpz/widget/StateBus;Z)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const p1, 0x7f0d00f1

    .line 13
    .line 14
    .line 15
    if-ne p2, p1, :cond_1

    .line 16
    .line 17
    iget-object p1, p0, Lׅ/uq;->o0:Lcom/maxmpz/widget/StateBus;

    .line 18
    .line 19
    invoke-virtual {p0, p1, p5}, Lׅ/uq;->i(Lcom/maxmpz/widget/StateBus;Z)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    const p1, 0x7f0d00f6

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    if-ne p2, p1, :cond_4

    .line 28
    .line 29
    iget p1, p0, Lׅ/uq;->i0:I

    .line 30
    .line 31
    if-ne p3, p1, :cond_6

    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/view/View;->isPressed()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-nez p1, :cond_6

    .line 38
    .line 39
    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iget-object p2, p0, Lcom/maxmpz/widget/player/RoundKnob;->W:Lׅ/vq;

    .line 44
    .line 45
    iget-boolean p3, p0, Lcom/maxmpz/widget/player/RoundKnob;->o:Z

    .line 46
    .line 47
    if-eqz p3, :cond_2

    .line 48
    .line 49
    iget-wide p3, p0, Lcom/maxmpz/widget/player/RoundKnob;->C:D

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    iget-wide p3, p0, Lcom/maxmpz/widget/player/RoundKnob;->O:D

    .line 53
    .line 54
    :goto_0
    invoke-interface {p2, p3, p4, v0}, Lׅ/vq;->Р(DZ)D

    .line 55
    .line 56
    .line 57
    move-result-wide p2

    .line 58
    float-to-double v1, p1

    .line 59
    cmpg-double p1, p2, v1

    .line 60
    .line 61
    if-nez p1, :cond_3

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_3
    invoke-virtual {p0, v1, v2, p5, v0}, Lcom/maxmpz/widget/player/RoundKnob;->с(DIZ)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_4
    const p1, 0x7f0d00f7

    .line 69
    .line 70
    .line 71
    if-ne p2, p1, :cond_6

    .line 72
    .line 73
    iget p1, p0, Lׅ/uq;->j0:I

    .line 74
    .line 75
    if-eqz p1, :cond_6

    .line 76
    .line 77
    if-ne p3, p1, :cond_6

    .line 78
    .line 79
    if-ne p4, p5, :cond_5

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_5
    const/4 p5, 0x0

    .line 83
    :goto_1
    invoke-virtual {p0, p5}, Lcom/maxmpz/widget/player/RoundKnob;->setEnabled(Z)V

    .line 84
    .line 85
    .line 86
    :cond_6
    :goto_2
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/uq;->m0:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    iget-boolean v2, p0, Lׅ/uq;->q0:Z

    .line 8
    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    .line 14
    :cond_0
    iput-object v1, p0, Lׅ/uq;->m0:Lcom/maxmpz/widget/MsgBus;

    .line 15
    .line 16
    :cond_1
    invoke-super {p0}, Lcom/maxmpz/widget/player/RoundKnob;->onDetachedFromWindow()V

    .line 17
    .line 18
    .line 19
    return-void
.end method
