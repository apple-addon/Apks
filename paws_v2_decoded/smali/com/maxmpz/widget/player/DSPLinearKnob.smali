.class public Lcom/maxmpz/widget/player/DSPLinearKnob;
.super Lcom/maxmpz/widget/player/LinearKnob;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public A0:I

.field public B0:Z

.field public u0:Lcom/maxmpz/widget/MsgBus;

.field public v0:Lcom/maxmpz/widget/MsgBus;

.field public w0:Lcom/maxmpz/widget/StateBus;

.field public x0:Lcom/maxmpz/widget/StateBus;

.field public final y0:I

.field public z0:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, Lcom/maxmpz/widget/player/DSPLinearKnob;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    .line 2
    invoke-direct {p0, p1, p2, p3}, Lcom/maxmpz/widget/player/LinearKnob;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    iput-object v0, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->u0:Lcom/maxmpz/widget/MsgBus;

    .line 4
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    iput-object v0, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->w0:Lcom/maxmpz/widget/StateBus;

    const v0, 0x7f0d00fa

    .line 5
    iput v0, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->y0:I

    .line 6
    sget-object v0, Lׅ/m91;->c:[I

    const/4 v1, 0x0

    invoke-virtual {p1, p2, v0, p3, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 7
    invoke-virtual {p1, v1, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    iput p2, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->A0:I

    const/4 p2, 0x1

    .line 8
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    iput p2, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->z0:I

    const/4 p2, 0x2

    .line 9
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->B0:Z

    .line 10
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 11
    iput v1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->n:I

    const p1, 0x7f080a6b

    .line 12
    iput p1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->r:I

    return-void
.end method


# virtual methods
.method public final c()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i(FZ)V
    .locals 6

    .line 1
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/player/LinearKnob;->i(FZ)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->v0:Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    const v0, 0x7f0d0036

    .line 13
    .line 14
    .line 15
    invoke-static {p2, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    iput-object p2, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->v0:Lcom/maxmpz/widget/MsgBus;

    .line 20
    .line 21
    :cond_0
    move-object v0, p2

    .line 22
    iget-boolean p2, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->B0:Z

    .line 23
    .line 24
    if-eqz p2, :cond_1

    .line 25
    .line 26
    const/high16 p2, -0x40800000    # -1.0f

    .line 27
    .line 28
    const/high16 v1, 0x3f800000    # 1.0f

    .line 29
    .line 30
    invoke-static {p1, p2, v1}, Lcom/maxmpz/utils/Utils;->p(FFF)F

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    :cond_1
    iget v3, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->A0:I

    .line 35
    .line 36
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    const/4 v5, 0x0

    .line 41
    iget v2, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->y0:I

    .line 42
    .line 43
    move-object v1, p0

    .line 44
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->w0:Lcom/maxmpz/widget/StateBus;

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
    iput-object v0, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->w0:Lcom/maxmpz/widget/StateBus;

    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->w0:Lcom/maxmpz/widget/StateBus;

    .line 24
    .line 25
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->u0:Lcom/maxmpz/widget/MsgBus;

    .line 30
    .line 31
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->w0:Lcom/maxmpz/widget/StateBus;

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-virtual {p0, v0, v1}, Lcom/maxmpz/widget/player/DSPLinearKnob;->w(Lcom/maxmpz/widget/StateBus;Z)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    iget p1, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->z0:I

    .line 2
    .line 3
    const/4 p5, 0x1

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    if-ne p2, p1, :cond_0

    .line 7
    .line 8
    iget-object p1, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->w0:Lcom/maxmpz/widget/StateBus;

    .line 9
    .line 10
    invoke-virtual {p0, p1, p5}, Lcom/maxmpz/widget/player/DSPLinearKnob;->w(Lcom/maxmpz/widget/StateBus;Z)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    const p1, 0x7f0d00f1

    .line 15
    .line 16
    .line 17
    if-ne p2, p1, :cond_1

    .line 18
    .line 19
    iget-object p1, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->w0:Lcom/maxmpz/widget/StateBus;

    .line 20
    .line 21
    invoke-virtual {p0, p1, p5}, Lcom/maxmpz/widget/player/DSPLinearKnob;->w(Lcom/maxmpz/widget/StateBus;Z)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    const p1, 0x7f0d00f6

    .line 26
    .line 27
    .line 28
    if-ne p2, p1, :cond_3

    .line 29
    .line 30
    iget p1, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->A0:I

    .line 31
    .line 32
    if-ne p3, p1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/LinearKnob;->isPressed()Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-nez p1, :cond_3

    .line 39
    .line 40
    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    iget-boolean p2, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->B0:Z

    .line 45
    .line 46
    if-eqz p2, :cond_2

    .line 47
    .line 48
    const/high16 p2, -0x40800000    # -1.0f

    .line 49
    .line 50
    const/high16 p3, 0x3f800000    # 1.0f

    .line 51
    .line 52
    invoke-static {p1, p2, p3}, Lcom/maxmpz/utils/Utils;->H(FFF)F

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    :cond_2
    const/4 p2, 0x0

    .line 57
    invoke-virtual {p0, p1, p5, p2, p2}, Lcom/maxmpz/widget/player/LinearKnob;->k(FIZZ)V

    .line 58
    .line 59
    .line 60
    :cond_3
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->u0:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->u0:Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->v0:Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    invoke-super {p0}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->onDetachedFromWindow()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final u()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->x0:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    if-nez v0, :cond_0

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
    iput-object v0, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->x0:Lcom/maxmpz/widget/StateBus;

    .line 17
    .line 18
    :cond_0
    if-nez v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    return v0

    .line 22
    :cond_1
    const v1, 0x7f0d03d2

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    return v0
.end method

.method public final w(Lcom/maxmpz/widget/StateBus;Z)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->A0:I

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getFloatState(I)F

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/DSPLinearKnob;->B0:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/high16 v0, -0x40800000    # -1.0f

    .line 14
    .line 15
    const/high16 v1, 0x3f800000    # 1.0f

    .line 16
    .line 17
    invoke-static {p1, v0, v1}, Lcom/maxmpz/utils/Utils;->H(FFF)F

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    if-eqz p2, :cond_1

    .line 23
    .line 24
    const/4 p2, 0x2

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 p2, 0x0

    .line 27
    :goto_0
    invoke-virtual {p0, p1, p2, v0, v0}, Lcom/maxmpz/widget/player/LinearKnob;->k(FIZZ)V

    .line 28
    .line 29
    .line 30
    :cond_2
    return-void
.end method
