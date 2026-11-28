.class public Lcom/maxmpz/widget/player/DSPRoundKnobLayout;
.super Lcom/maxmpz/widget/base/FastLayout;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;
.implements Landroid/view/View$OnLongClickListener;
.implements Lׅ/hi0;
.implements Lׅ/lw0;


# instance fields
.field public D:Lcom/maxmpz/widget/base/FastTextView;

.field public E:Lcom/maxmpz/widget/base/FastTextView;

.field public F:Lcom/maxmpz/widget/base/FastTextView;

.field public G:I

.field public I:I

.field public final J:Lcom/maxmpz/widget/StateBus;

.field public L:Ljava/lang/CharSequence;

.field public M:Z

.field public final t:Lׅ/uq;

.field public u:I

.field public v:I

.field public final w:Lcom/maxmpz/widget/base/FastTextView;

.field public z:Lcom/maxmpz/widget/base/FastTextView;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1, v1}, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 8

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 4
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->w1(Landroid/content/Context;Landroid/util/AttributeSet;II)Ljava/lang/CharSequence;

    move-result-object p3

    .line 5
    new-instance p4, Lׅ/uq;

    iget v0, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->u:I

    invoke-direct {p4, p1, p2, v0}, Lׅ/uq;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 6
    iput-object p4, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->t:Lׅ/uq;

    const v0, 0x7f0d000a

    .line 7
    invoke-virtual {p4, v0}, Landroid/view/View;->setId(I)V

    .line 8
    invoke-static {p3}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    .line 9
    invoke-virtual {p4, p3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    move-result-object p3

    if-eqz p3, :cond_1

    .line 11
    invoke-virtual {p4, p3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 12
    invoke-virtual {p0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 13
    :cond_1
    :goto_0
    new-instance p3, Lׅ/f30;

    iget v0, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->u:I

    const/4 v2, 0x0

    invoke-direct {p3, p1, v1, v2, v0}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 p1, -0x1

    const/4 v0, 0x1

    .line 14
    invoke-virtual {p0, p4, p1, p3, v0}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    .line 15
    iget p1, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->v:I

    if-eqz p1, :cond_2

    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    iget v2, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->v:I

    const/4 v5, 0x0

    const/4 v6, 0x1

    const/4 v3, 0x0

    const v4, 0x7f0d03ae

    move-object v0, p0

    move-object v7, p2

    invoke-virtual/range {v0 .. v7}, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->u1(Landroid/content/Context;ILjava/lang/CharSequence;IZZLandroid/util/AttributeSet;)Lcom/maxmpz/widget/base/FastTextView;

    move-result-object p1

    iput-object p1, v0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->w:Lcom/maxmpz/widget/base/FastTextView;

    goto :goto_1

    :cond_2
    move-object v0, p0

    .line 17
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    const p2, 0x7f0d0035

    invoke-static {p1, p2}, Lcom/maxmpz/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    move-result-object p1

    iput-object p1, v0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->J:Lcom/maxmpz/widget/StateBus;

    return-void
.end method


# virtual methods
.method public final getValueForDialog(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->t:Lׅ/uq;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/player/RoundKnob;->getValueForDialog(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final onAttachedToWindow()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->v1()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->J:Lcom/maxmpz/widget/StateBus;

    .line 5
    .line 6
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 11
    .line 12
    .line 13
    iget v1, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->I:I

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    iget-object v1, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->t:Lׅ/uq;

    .line 18
    .line 19
    iput-object v0, v1, Lׅ/uq;->o0:Lcom/maxmpz/widget/StateBus;

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    iput-boolean v2, v1, Lׅ/uq;->q0:Z

    .line 23
    .line 24
    invoke-virtual {p0, v1, v0}, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->x1(Lׅ/uq;Lcom/maxmpz/widget/StateBus;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 7

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->I:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->t:Lׅ/uq;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const v0, 0x7f0d00f1

    .line 8
    .line 9
    .line 10
    if-ne p2, v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->J:Lcom/maxmpz/widget/StateBus;

    .line 13
    .line 14
    invoke-virtual {p0, v1, v0}, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->x1(Lׅ/uq;Lcom/maxmpz/widget/StateBus;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    move-object v2, p1

    .line 18
    move v3, p2

    .line 19
    move v4, p3

    .line 20
    move v5, p4

    .line 21
    move-object v6, p5

    .line 22
    invoke-virtual/range {v1 .. v6}, Lׅ/uq;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->J:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    .line 10
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastLayout;->onDetachedFromWindow()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onLongClick(Landroid/view/View;)Z
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->t:Lׅ/uq;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->isEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v0, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->L:Ljava/lang/CharSequence;

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const v2, 0x7f080a6b

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-static {p1, p0, v0, v1, v2}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->e(Landroid/content/Context;Lׅ/hi0;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    return p1
.end method

.method public final setValueFromDialog(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->t:Lׅ/uq;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/player/RoundKnob;->setValueFromDialog(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final u1(Landroid/content/Context;ILjava/lang/CharSequence;IZZLandroid/util/AttributeSet;)Lcom/maxmpz/widget/base/FastTextView;
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p6, :cond_1

    .line 4
    .line 5
    new-instance v2, Lcom/maxmpz/widget/base/BusActionButton;

    .line 6
    .line 7
    if-eqz p7, :cond_0

    .line 8
    .line 9
    const/4 v7, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v7, 0x0

    .line 12
    :goto_0
    const/4 v5, 0x0

    .line 13
    move-object v3, p1

    .line 14
    move v6, p2

    .line 15
    move-object v4, p7

    .line 16
    invoke-direct/range {v2 .. v7}, Lcom/maxmpz/widget/base/BusActionButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIZ)V

    .line 17
    .line 18
    .line 19
    if-eqz p3, :cond_2

    .line 20
    .line 21
    invoke-virtual {v2, p3}, Lcom/maxmpz/widget/base/FastTextView;->p(Ljava/lang/CharSequence;)V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move-object v3, p1

    .line 26
    move v6, p2

    .line 27
    move-object v4, p7

    .line 28
    new-instance v2, Lcom/maxmpz/widget/base/FastTextView;

    .line 29
    .line 30
    invoke-direct {v2, v3, v4, v1, v6}, Lcom/maxmpz/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 31
    .line 32
    .line 33
    if-eqz p3, :cond_2

    .line 34
    .line 35
    invoke-virtual {v2, p3}, Lcom/maxmpz/widget/base/FastTextView;->p(Ljava/lang/CharSequence;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    :goto_1
    invoke-virtual {v2, p4}, Landroid/view/View;->setId(I)V

    .line 39
    .line 40
    .line 41
    if-eqz p5, :cond_3

    .line 42
    .line 43
    const p1, 0x7f0d000a

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2, p1}, Landroid/view/View;->setLabelFor(I)V

    .line 47
    .line 48
    .line 49
    :cond_3
    new-instance p1, Lׅ/f30;

    .line 50
    .line 51
    const/4 p2, 0x0

    .line 52
    invoke-direct {p1, v3, p2, v1, v6}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 53
    .line 54
    .line 55
    const/4 p2, -0x1

    .line 56
    invoke-virtual {p0, v2, p2, p1, v0}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    .line 57
    .line 58
    .line 59
    return-object v2
.end method

.method public final v1()V
    .locals 9

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->z:Lcom/maxmpz/widget/base/FastTextView;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->t:Lׅ/uq;

    .line 7
    .line 8
    iput-object v0, v1, Lcom/maxmpz/widget/player/RoundKnob;->d:Landroid/view/View;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->D:Lcom/maxmpz/widget/base/FastTextView;

    .line 11
    .line 12
    iput-object v0, v1, Lcom/maxmpz/widget/player/RoundKnob;->f:Landroid/view/View;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->E:Lcom/maxmpz/widget/base/FastTextView;

    .line 15
    .line 16
    iput-object v0, v1, Lcom/maxmpz/widget/player/RoundKnob;->g:Landroid/view/View;

    .line 17
    .line 18
    iget-object v0, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->F:Lcom/maxmpz/widget/base/FastTextView;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget v0, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->G:I

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-static {p0}, Lׅ/yn1;->у(Landroid/view/ViewGroup;)Lׅ/mm1;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    new-instance v2, Lׅ/xw1;

    .line 33
    .line 34
    iget v6, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->G:I

    .line 35
    .line 36
    iget-object v7, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->F:Lcom/maxmpz/widget/base/FastTextView;

    .line 37
    .line 38
    const/4 v8, 0x0

    .line 39
    const/4 v4, -0x1

    .line 40
    const/4 v5, 0x0

    .line 41
    move-object v3, p0

    .line 42
    invoke-direct/range {v2 .. v8}, Lׅ/xw1;-><init>(Landroid/view/View;ILandroid/util/AttributeSet;ILcom/maxmpz/widget/base/FastTextView;Z)V

    .line 43
    .line 44
    .line 45
    sget-object v4, Lׅ/kx1;->A:[I

    .line 46
    .line 47
    const/4 v5, 0x0

    .line 48
    const v6, 0x7f0d008d

    .line 49
    .line 50
    .line 51
    aput v6, v4, v5

    .line 52
    .line 53
    check-cast v0, Lׅ/rm1;

    .line 54
    .line 55
    invoke-virtual {v0, v2, v4}, Lׅ/rm1;->A(Lׅ/xw1;[I)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    move-object v3, p0

    .line 60
    :goto_0
    iget-object v0, v3, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->F:Lcom/maxmpz/widget/base/FastTextView;

    .line 61
    .line 62
    iput-object v0, v1, Lcom/maxmpz/widget/player/RoundKnob;->e:Landroid/view/View;

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    move-object v3, p0

    .line 66
    :goto_1
    iget-object v0, v3, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->w:Lcom/maxmpz/widget/base/FastTextView;

    .line 67
    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    iput-object v0, v1, Lcom/maxmpz/widget/player/RoundKnob;->h:Lcom/maxmpz/widget/base/FastTextView;

    .line 71
    .line 72
    :cond_2
    return-void
.end method

.method public w1(Landroid/content/Context;Landroid/util/AttributeSet;II)Ljava/lang/CharSequence;
    .locals 15

    .line 1
    sget-object v1, Lׅ/m91;->a:[I

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move/from16 v4, p3

    .line 8
    .line 9
    move/from16 v5, p4

    .line 10
    .line 11
    invoke-virtual {v2, v3, v1, v4, v5}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 12
    .line 13
    .line 14
    move-result-object v8

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v8, v1, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x2

    .line 21
    invoke-virtual {v8, v3, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 22
    .line 23
    .line 24
    move-result v9

    .line 25
    const/4 v3, 0x4

    .line 26
    invoke-virtual {v8, v3, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 27
    .line 28
    .line 29
    move-result v10

    .line 30
    const/4 v3, 0x6

    .line 31
    invoke-virtual {v8, v3, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 32
    .line 33
    .line 34
    move-result v11

    .line 35
    const/16 v3, 0xa

    .line 36
    .line 37
    invoke-virtual {v8, v3, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    iput v3, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->v:I

    .line 42
    .line 43
    const/4 v3, 0x7

    .line 44
    invoke-virtual {v8, v3, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    iput v3, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->G:I

    .line 49
    .line 50
    const/16 v3, 0x8

    .line 51
    .line 52
    invoke-virtual {v8, v3, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    iput v3, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->u:I

    .line 57
    .line 58
    const/4 v12, 0x1

    .line 59
    const/4 v3, 0x0

    .line 60
    if-eqz v2, :cond_0

    .line 61
    .line 62
    invoke-virtual {v8, v12}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    goto :goto_0

    .line 67
    :cond_0
    move-object v4, v3

    .line 68
    :goto_0
    if-eqz v9, :cond_1

    .line 69
    .line 70
    const/4 v3, 0x3

    .line 71
    invoke-virtual {v8, v3}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    :cond_1
    move-object v13, v3

    .line 76
    const/4 v3, 0x5

    .line 77
    invoke-virtual {v8, v3}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 78
    .line 79
    .line 80
    move-result-object v14

    .line 81
    iput-object v14, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->L:Ljava/lang/CharSequence;

    .line 82
    .line 83
    const/16 v3, 0x9

    .line 84
    .line 85
    invoke-virtual {v8, v3, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    iput v1, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->I:I

    .line 90
    .line 91
    if-eqz v2, :cond_2

    .line 92
    .line 93
    const/4 v6, 0x0

    .line 94
    const/4 v7, 0x0

    .line 95
    move-object v3, v4

    .line 96
    const v4, 0x7f0d0130

    .line 97
    .line 98
    .line 99
    const/4 v5, 0x0

    .line 100
    move-object v0, p0

    .line 101
    move-object/from16 v1, p1

    .line 102
    .line 103
    invoke-virtual/range {v0 .. v7}, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->u1(Landroid/content/Context;ILjava/lang/CharSequence;IZZLandroid/util/AttributeSet;)Lcom/maxmpz/widget/base/FastTextView;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    iput-object v2, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->z:Lcom/maxmpz/widget/base/FastTextView;

    .line 108
    .line 109
    :cond_2
    if-eqz v9, :cond_3

    .line 110
    .line 111
    const/4 v6, 0x0

    .line 112
    const/4 v7, 0x0

    .line 113
    const v4, 0x7f0d0131

    .line 114
    .line 115
    .line 116
    const/4 v5, 0x0

    .line 117
    move-object v0, p0

    .line 118
    move-object/from16 v1, p1

    .line 119
    .line 120
    move v2, v9

    .line 121
    move-object v3, v13

    .line 122
    invoke-virtual/range {v0 .. v7}, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->u1(Landroid/content/Context;ILjava/lang/CharSequence;IZZLandroid/util/AttributeSet;)Lcom/maxmpz/widget/base/FastTextView;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    iput-object v2, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->D:Lcom/maxmpz/widget/base/FastTextView;

    .line 127
    .line 128
    :cond_3
    if-eqz v10, :cond_4

    .line 129
    .line 130
    const/4 v6, 0x0

    .line 131
    const/4 v7, 0x0

    .line 132
    const v4, 0x7f0d000b

    .line 133
    .line 134
    .line 135
    const/4 v5, 0x1

    .line 136
    move-object v0, p0

    .line 137
    move-object/from16 v1, p1

    .line 138
    .line 139
    move v2, v10

    .line 140
    move-object v3, v14

    .line 141
    invoke-virtual/range {v0 .. v7}, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->u1(Landroid/content/Context;ILjava/lang/CharSequence;IZZLandroid/util/AttributeSet;)Lcom/maxmpz/widget/base/FastTextView;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    move-object v9, v3

    .line 146
    iput-object v1, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->E:Lcom/maxmpz/widget/base/FastTextView;

    .line 147
    .line 148
    iget-boolean v2, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->M:Z

    .line 149
    .line 150
    if-nez v2, :cond_5

    .line 151
    .line 152
    invoke-virtual {v1, v12}, Landroid/view/View;->setLongClickable(Z)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 156
    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_4
    move-object v9, v14

    .line 160
    :cond_5
    :goto_1
    iget-boolean v1, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->M:Z

    .line 161
    .line 162
    if-nez v1, :cond_6

    .line 163
    .line 164
    if-eqz v11, :cond_6

    .line 165
    .line 166
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    const/4 v6, 0x0

    .line 171
    const/4 v7, 0x0

    .line 172
    const/4 v3, 0x0

    .line 173
    const v4, 0x7f0d000c

    .line 174
    .line 175
    .line 176
    const/4 v5, 0x0

    .line 177
    move-object v0, p0

    .line 178
    move v2, v11

    .line 179
    invoke-virtual/range {v0 .. v7}, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->u1(Landroid/content/Context;ILjava/lang/CharSequence;IZZLandroid/util/AttributeSet;)Lcom/maxmpz/widget/base/FastTextView;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    iput-object v1, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->F:Lcom/maxmpz/widget/base/FastTextView;

    .line 184
    .line 185
    iget-boolean v2, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->M:Z

    .line 186
    .line 187
    if-nez v2, :cond_6

    .line 188
    .line 189
    invoke-virtual {v1, v12}, Landroid/view/View;->setLongClickable(Z)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 193
    .line 194
    .line 195
    :cond_6
    invoke-virtual {v8}, Landroid/content/res/TypedArray;->recycle()V

    .line 196
    .line 197
    .line 198
    return-object v9
.end method

.method public final x1(Lׅ/uq;Lcom/maxmpz/widget/StateBus;)V
    .locals 11

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->I:I

    .line 2
    .line 3
    invoke-interface {p2, v0}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    instance-of v0, p2, Lׅ/sq;

    .line 8
    .line 9
    if-eqz v0, :cond_5

    .line 10
    .line 11
    check-cast p2, Lׅ/sq;

    .line 12
    .line 13
    iget v0, p2, Lׅ/sq;->y:I

    .line 14
    .line 15
    iget-object v1, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->E:Lcom/maxmpz/widget/base/FastTextView;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget v2, p2, Lׅ/sq;->B:I

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iput-object v1, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->L:Ljava/lang/CharSequence;

    .line 30
    .line 31
    iget-object v2, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->E:Lcom/maxmpz/widget/base/FastTextView;

    .line 32
    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    invoke-virtual {v2, v1}, Lcom/maxmpz/widget/base/FastTextView;->p(Ljava/lang/CharSequence;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const-string v3, "null cannot be cast to non-null type com.maxmpz.widget.base.TextView"

    .line 40
    .line 41
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    check-cast v2, Lcom/maxmpz/widget/base/TextView;

    .line 45
    .line 46
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    :goto_0
    if-eqz v0, :cond_4

    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iget-wide v1, p2, Lׅ/sq;->A:D

    .line 60
    .line 61
    iget-wide v3, p2, Lׅ/sq;->K:D

    .line 62
    .line 63
    iget-wide v5, p2, Lׅ/sq;->X:D

    .line 64
    .line 65
    iget-wide v7, p2, Lׅ/sq;->H:D

    .line 66
    .line 67
    iget v9, p2, Lׅ/sq;->Р:I

    .line 68
    .line 69
    if-eqz v0, :cond_3

    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 75
    .line 76
    .line 77
    move-result v10

    .line 78
    if-nez v10, :cond_2

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_2
    iput-object v0, p1, Lcom/maxmpz/widget/player/RoundKnob;->i:Ljava/lang/String;

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_3
    :goto_1
    const/4 v0, 0x0

    .line 85
    iput-object v0, p1, Lcom/maxmpz/widget/player/RoundKnob;->i:Ljava/lang/String;

    .line 86
    .line 87
    :goto_2
    iput-wide v1, p1, Lcom/maxmpz/widget/player/RoundKnob;->j:D

    .line 88
    .line 89
    iput-wide v3, p1, Lcom/maxmpz/widget/player/RoundKnob;->l:D

    .line 90
    .line 91
    iput-wide v5, p1, Lcom/maxmpz/widget/player/RoundKnob;->k:D

    .line 92
    .line 93
    iput-wide v7, p1, Lcom/maxmpz/widget/player/RoundKnob;->m:D

    .line 94
    .line 95
    iput v9, p1, Lcom/maxmpz/widget/player/RoundKnob;->b0:I

    .line 96
    .line 97
    :cond_4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    iput-object p2, p1, Lcom/maxmpz/widget/player/RoundKnob;->W:Lׅ/vq;

    .line 101
    .line 102
    :cond_5
    return-void
.end method
