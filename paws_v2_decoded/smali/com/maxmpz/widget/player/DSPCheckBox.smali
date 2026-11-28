.class public Lcom/maxmpz/widget/player/DSPCheckBox;
.super Lcom/maxmpz/widget/base/FastCheckBox;
.source "_"

# interfaces
.implements Lׅ/zd;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public B0:Lcom/maxmpz/widget/MsgBus;

.field public C0:Lcom/maxmpz/widget/StateBus;

.field public D0:Lcom/maxmpz/widget/StateBus;

.field public E0:I

.field public final F0:I

.field public G0:I

.field public H0:I

.field public I0:I

.field public final J0:I

.field public final K0:I

.field public final L0:Ljava/lang/String;

.field public final M0:I

.field public final N0:Ljava/lang/String;

.field public final O0:Ljava/lang/String;

.field public final P0:I

.field public final Q0:Z

.field public R0:Ljava/lang/String;

.field public S0:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 7

    .line 1
    const/16 v5, 0xe

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/DSPCheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 2
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/DSPCheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    .line 3
    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/DSPCheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 1

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/FastCheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 5
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    iput-object v0, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->B0:Lcom/maxmpz/widget/MsgBus;

    .line 6
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    iput-object v0, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->C0:Lcom/maxmpz/widget/StateBus;

    .line 7
    sget-object v0, Lׅ/m91;->C:[I

    invoke-virtual {p1, p2, v0, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    const/4 p2, 0x0

    .line 8
    invoke-virtual {p1, p2, p2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p3

    iput p3, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->G0:I

    const/4 p3, 0x2

    .line 9
    invoke-virtual {p1, p3, p2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p3

    iput p3, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->F0:I

    const/4 p3, 0x1

    .line 10
    invoke-virtual {p1, p3, p2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p4

    iput p4, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->E0:I

    const/16 p4, 0x8

    .line 11
    invoke-virtual {p1, p4, p2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p4

    iput p4, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->J0:I

    if-eqz p4, :cond_0

    const/16 p4, 0x9

    .line 12
    invoke-virtual {p1, p4, p2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p4

    iput p4, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->K0:I

    .line 13
    invoke-virtual {p0, p3}, Landroid/view/View;->setLongClickable(Z)V

    goto :goto_0

    :cond_0
    const/4 p4, 0x3

    .line 14
    invoke-virtual {p1, p4, p2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p4

    iput p4, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->H0:I

    if-eqz p4, :cond_1

    const/16 p4, 0xb

    const v0, 0x7f0d0036

    .line 15
    invoke-virtual {p1, p4, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p4

    iput p4, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->I0:I

    .line 16
    invoke-virtual {p0, p3}, Landroid/view/View;->setLongClickable(Z)V

    :cond_1
    :goto_0
    const/4 p3, 0x6

    .line 17
    invoke-virtual {p1, p3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p3

    iput-object p3, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->R0:Ljava/lang/String;

    const/4 p3, 0x4

    .line 18
    invoke-virtual {p1, p3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p3

    iput-object p3, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->L0:Ljava/lang/String;

    if-eqz p3, :cond_2

    const/4 p3, 0x5

    .line 19
    invoke-virtual {p1, p3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p3

    iput-object p3, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->N0:Ljava/lang/String;

    const/16 p3, 0xa

    .line 20
    invoke-virtual {p1, p3, p2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p3

    iput p3, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->P0:I

    :cond_2
    const/16 p3, 0xd

    .line 21
    invoke-virtual {p1, p3, p2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p3

    iput p3, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->M0:I

    const/4 p3, 0x7

    .line 22
    invoke-virtual {p1, p3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p3

    iput-object p3, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->O0:Ljava/lang/String;

    const/16 p3, 0xc

    .line 23
    invoke-virtual {p1, p3, p2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->Q0:Z

    .line 24
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_1

    const/4 p3, 0x0

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    const/4 p4, 0x0

    .line 25
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/player/DSPCheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final V(ZZ)V
    .locals 7

    .line 1
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/base/FastCheckBox;->V(ZZ)V

    .line 2
    .line 3
    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    const v0, 0x7f0d0036

    .line 11
    .line 12
    .line 13
    invoke-static {p2, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget v4, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->G0:I

    .line 18
    .line 19
    const/4 v6, 0x0

    .line 20
    const v3, 0x7f0d00fa

    .line 21
    .line 22
    .line 23
    move-object v2, p0

    .line 24
    move v5, p1

    .line 25
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public final W(ZZ)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->S0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final Y()V
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x2

    .line 4
    iget-object v3, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->N0:Ljava/lang/String;

    .line 5
    .line 6
    iget v4, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->M0:I

    .line 7
    .line 8
    if-eqz v4, :cond_1

    .line 9
    .line 10
    iget-object v5, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->C0:Lcom/maxmpz/widget/StateBus;

    .line 11
    .line 12
    invoke-interface {v5, v4}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    if-eqz v4, :cond_1

    .line 17
    .line 18
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    if-nez v5, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    if-eqz v3, :cond_2

    .line 26
    .line 27
    new-array v5, v2, [Ljava/lang/CharSequence;

    .line 28
    .line 29
    aput-object v3, v5, v1

    .line 30
    .line 31
    aput-object v4, v5, v0

    .line 32
    .line 33
    move-object v4, v5

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    :goto_0
    const/4 v4, 0x0

    .line 36
    :cond_2
    :goto_1
    if-nez v4, :cond_5

    .line 37
    .line 38
    iget-object v5, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->L0:Ljava/lang/String;

    .line 39
    .line 40
    if-eqz v5, :cond_5

    .line 41
    .line 42
    invoke-interface {v5}, Ljava/lang/CharSequence;->length()I

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    if-nez v6, :cond_3

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_3
    if-eqz v3, :cond_4

    .line 50
    .line 51
    new-array v2, v2, [Ljava/lang/CharSequence;

    .line 52
    .line 53
    aput-object v3, v2, v1

    .line 54
    .line 55
    aput-object v5, v2, v0

    .line 56
    .line 57
    move-object v4, v2

    .line 58
    goto :goto_2

    .line 59
    :cond_4
    move-object v4, v5

    .line 60
    :cond_5
    :goto_2
    move-object v10, v4

    .line 61
    if-eqz v10, :cond_6

    .line 62
    .line 63
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const v1, 0x7f0d015d

    .line 68
    .line 69
    .line 70
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    iget v8, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->P0:I

    .line 75
    .line 76
    const/4 v9, 0x0

    .line 77
    const v7, 0x7f0d0056

    .line 78
    .line 79
    .line 80
    move-object v6, p0

    .line 81
    invoke-interface/range {v5 .. v10}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    :cond_6
    return-void
.end method

.method public final Z(Lcom/maxmpz/widget/StateBus;)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->F0:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/FastTextView;->setEnabled(Z)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget v0, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->G0:I

    .line 13
    .line 14
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/widget/player/DSPCheckBox;->W(ZZ)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onAttachedToWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const v1, 0x7f0d0035

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p0}, Lcom/maxmpz/widget/MsgBusHelper;->B(Landroid/content/Context;ILcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iput-object v2, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->B0:Lcom/maxmpz/widget/MsgBus;

    .line 16
    .line 17
    invoke-static {v0, v1}, Lcom/maxmpz/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->C0:Lcom/maxmpz/widget/StateBus;

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/DSPCheckBox;->Z(Lcom/maxmpz/widget/StateBus;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 1

    .line 1
    iget p1, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->E0:I

    .line 2
    .line 3
    if-ne p2, p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->C0:Lcom/maxmpz/widget/StateBus;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/DSPCheckBox;->Z(Lcom/maxmpz/widget/StateBus;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    const p1, 0x7f0d00f1

    .line 12
    .line 13
    .line 14
    if-ne p2, p1, :cond_1

    .line 15
    .line 16
    iget-object p1, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->C0:Lcom/maxmpz/widget/StateBus;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/DSPCheckBox;->Z(Lcom/maxmpz/widget/StateBus;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    const p1, 0x7f0d00f7

    .line 23
    .line 24
    .line 25
    if-ne p2, p1, :cond_5

    .line 26
    .line 27
    iget p1, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->G0:I

    .line 28
    .line 29
    const/4 p2, 0x0

    .line 30
    const/4 p5, 0x1

    .line 31
    if-ne p3, p1, :cond_3

    .line 32
    .line 33
    if-ne p4, p5, :cond_2

    .line 34
    .line 35
    const/4 p1, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    const/4 p1, 0x0

    .line 38
    :goto_0
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/FastCheckBox;->w0:Z

    .line 39
    .line 40
    if-eq p1, v0, :cond_3

    .line 41
    .line 42
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/player/DSPCheckBox;->W(ZZ)V

    .line 43
    .line 44
    .line 45
    :cond_3
    iget p1, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->F0:I

    .line 46
    .line 47
    if-eqz p1, :cond_5

    .line 48
    .line 49
    if-ne p3, p1, :cond_5

    .line 50
    .line 51
    if-ne p4, p5, :cond_4

    .line 52
    .line 53
    const/4 p2, 0x1

    .line 54
    :cond_4
    invoke-virtual {p0, p2}, Lcom/maxmpz/widget/base/FastTextView;->setEnabled(Z)V

    .line 55
    .line 56
    .line 57
    :cond_5
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->B0:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->B0:Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->C0:Lcom/maxmpz/widget/StateBus;

    .line 13
    .line 14
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final performClick()Z
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v2, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->D0:Lcom/maxmpz/widget/StateBus;

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    const v2, 0x7f0d015d

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v2}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainTh(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iput-object v2, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->D0:Lcom/maxmpz/widget/StateBus;

    .line 17
    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    if-nez v2, :cond_1

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const v3, 0x7f0d03d2

    .line 24
    .line 25
    .line 26
    invoke-interface {v2, v3}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    :goto_0
    if-eqz v2, :cond_2

    .line 31
    .line 32
    return v0

    .line 33
    :cond_2
    iget-boolean v2, p0, Lcom/maxmpz/widget/base/FastCheckBox;->A0:Z

    .line 34
    .line 35
    const/4 v3, 0x1

    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    return v3

    .line 39
    :cond_3
    iget v2, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->J0:I

    .line 40
    .line 41
    if-eqz v2, :cond_4

    .line 42
    .line 43
    iput-boolean v3, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->S0:Z

    .line 44
    .line 45
    :cond_4
    iget-object v3, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->O0:Ljava/lang/String;

    .line 46
    .line 47
    if-eqz v3, :cond_6

    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-nez v4, :cond_5

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_5
    invoke-static {p0, v3}, Lׅ/pl2;->P(Landroid/view/View;Ljava/lang/String;)Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    goto :goto_2

    .line 61
    :cond_6
    :goto_1
    const/4 v3, 0x0

    .line 62
    :goto_2
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastCheckBox;->performClick()Z

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    if-eqz v2, :cond_7

    .line 67
    .line 68
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->S0:Z

    .line 69
    .line 70
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iget v2, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->K0:I

    .line 75
    .line 76
    invoke-static {v0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    const/4 v4, 0x0

    .line 81
    const/4 v5, 0x0

    .line 82
    iget v2, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->J0:I

    .line 83
    .line 84
    const/4 v3, 0x0

    .line 85
    move-object v1, p0

    .line 86
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->B0:Lcom/maxmpz/widget/MsgBus;

    .line 90
    .line 91
    iget v2, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->J0:I

    .line 92
    .line 93
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    return v6

    .line 97
    :cond_7
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/FastCheckBox;->w0:Z

    .line 98
    .line 99
    if-eqz v0, :cond_8

    .line 100
    .line 101
    if-nez v3, :cond_8

    .line 102
    .line 103
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/DSPCheckBox;->Y()V

    .line 104
    .line 105
    .line 106
    :cond_8
    return v6
.end method

.method public final performLongClick()Z
    .locals 10

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->D0:Lcom/maxmpz/widget/StateBus;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    const v1, 0x7f0d015d

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v1}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainTh(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iput-object v1, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->D0:Lcom/maxmpz/widget/StateBus;

    .line 17
    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const v2, 0x7f0d03d2

    .line 24
    .line 25
    .line 26
    invoke-interface {v1, v2}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    :goto_0
    if-eqz v1, :cond_2

    .line 31
    .line 32
    move-object v5, p0

    .line 33
    goto :goto_2

    .line 34
    :cond_2
    iget-boolean v1, p0, Lcom/maxmpz/widget/base/FastCheckBox;->A0:Z

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    if-nez v1, :cond_5

    .line 38
    .line 39
    iget v1, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->J0:I

    .line 40
    .line 41
    if-eqz v1, :cond_4

    .line 42
    .line 43
    iget-boolean v1, p0, Lcom/maxmpz/widget/base/FastCheckBox;->w0:Z

    .line 44
    .line 45
    xor-int/2addr v1, v2

    .line 46
    invoke-virtual {p0, v1, v2}, Lcom/maxmpz/widget/player/DSPCheckBox;->W(ZZ)V

    .line 47
    .line 48
    .line 49
    iget-boolean v1, p0, Lcom/maxmpz/widget/base/FastCheckBox;->w0:Z

    .line 50
    .line 51
    if-eqz v1, :cond_3

    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/DSPCheckBox;->Y()V

    .line 54
    .line 55
    .line 56
    :cond_3
    const/4 v1, 0x1

    .line 57
    move-object v5, p0

    .line 58
    goto :goto_1

    .line 59
    :cond_4
    iget v1, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->H0:I

    .line 60
    .line 61
    if-eqz v1, :cond_5

    .line 62
    .line 63
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    iget v3, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->I0:I

    .line 68
    .line 69
    invoke-static {v1, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    iget v6, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->H0:I

    .line 74
    .line 75
    const/4 v8, 0x0

    .line 76
    iget-object v9, p0, Lcom/maxmpz/widget/player/DSPCheckBox;->R0:Ljava/lang/String;

    .line 77
    .line 78
    const/4 v7, 0x0

    .line 79
    move-object v5, p0

    .line 80
    invoke-interface/range {v4 .. v9}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    invoke-static {p0, v2}, Lׅ/h0;->О(Landroid/view/View;I)V

    .line 84
    .line 85
    .line 86
    const/4 v1, 0x1

    .line 87
    goto :goto_1

    .line 88
    :cond_5
    move-object v5, p0

    .line 89
    const/4 v1, 0x0

    .line 90
    :goto_1
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastCheckBox;->performLongClick()Z

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    if-nez v3, :cond_7

    .line 95
    .line 96
    if-eqz v1, :cond_6

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_6
    :goto_2
    return v0

    .line 100
    :cond_7
    :goto_3
    return v2
.end method
