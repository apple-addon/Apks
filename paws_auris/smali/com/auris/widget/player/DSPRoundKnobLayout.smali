.class public Lcom/auris/widget/player/DSPRoundKnobLayout;
.super Lcom/auris/widget/base/FastLayout;
.source "_"

# interfaces
.implements Lcom/auris/widget/MsgBusSubscriber;
.implements Landroid/view/View$OnLongClickListener;
.implements Lׅ/yi0;
.implements Lׅ/rx0;


# instance fields
.field public D:Lcom/auris/widget/base/FastTextView;

.field public E:Lcom/auris/widget/base/FastTextView;

.field public F:Lcom/auris/widget/base/FastTextView;

.field public G:I

.field public I:I

.field public final J:Lcom/auris/widget/StateBus;

.field public L:Ljava/lang/CharSequence;

.field public M:Z

.field public final t:Lׅ/bs;

.field public u:I

.field public v:I

.field public final w:Lcom/auris/widget/base/FastTextView;

.field public z:Lcom/auris/widget/base/FastTextView;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/auris/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/auris/widget/player/DSPRoundKnobLayout;->v1(Landroid/content/Context;Landroid/util/AttributeSet;)Ljava/lang/CharSequence;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Lׅ/bs;

    .line 10
    .line 11
    iget v3, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->u:I

    .line 12
    .line 13
    invoke-direct {v2, p1, p2, v3}, Lׅ/bs;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 14
    .line 15
    .line 16
    iput-object v2, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->t:Lׅ/bs;

    .line 17
    .line 18
    const v3, 0x7f0d000a

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2, v3}, Landroid/view/View;->setId(I)V

    .line 22
    .line 23
    .line 24
    invoke-static {v1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    const/4 v4, 0x0

    .line 29
    if-nez v3, :cond_0

    .line 30
    .line 31
    invoke-virtual {v2, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    invoke-virtual {v2, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 45
    .line 46
    .line 47
    :cond_1
    :goto_0
    new-instance v1, Lׅ/r40;

    .line 48
    .line 49
    iget v3, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->u:I

    .line 50
    .line 51
    invoke-direct {v1, p1, v4, v0, v3}, Lׅ/r40;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 52
    .line 53
    .line 54
    const/4 p1, -0x1

    .line 55
    const/4 v0, 0x1

    .line 56
    invoke-virtual {p0, v2, p1, v1, v0}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    .line 57
    .line 58
    .line 59
    iget p1, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->v:I

    .line 60
    .line 61
    if-eqz p1, :cond_2

    .line 62
    .line 63
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    iget v2, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->v:I

    .line 68
    .line 69
    const/4 v5, 0x0

    .line 70
    const/4 v6, 0x1

    .line 71
    const/4 v3, 0x0

    .line 72
    const v4, 0x7f0d03ae

    .line 73
    .line 74
    .line 75
    move-object v0, p0

    .line 76
    move-object v7, p2

    .line 77
    invoke-virtual/range {v0 .. v7}, Lcom/auris/widget/player/DSPRoundKnobLayout;->t1(Landroid/content/Context;ILjava/lang/CharSequence;IZZLandroid/util/AttributeSet;)Lcom/auris/widget/base/FastTextView;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iput-object p1, v0, Lcom/auris/widget/player/DSPRoundKnobLayout;->w:Lcom/auris/widget/base/FastTextView;

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_2
    move-object v0, p0

    .line 85
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    const p2, 0x7f0d0035

    .line 90
    .line 91
    .line 92
    invoke-static {p1, p2}, Lcom/auris/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    iput-object p1, v0, Lcom/auris/widget/player/DSPRoundKnobLayout;->J:Lcom/auris/widget/StateBus;

    .line 97
    .line 98
    return-void
.end method


# virtual methods
.method public final getValueForDialog(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->t:Lׅ/bs;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auris/widget/player/RoundKnob;->getValueForDialog(Ljava/lang/String;)Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/auris/widget/player/DSPRoundKnobLayout;->u1()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->J:Lcom/auris/widget/StateBus;

    .line 5
    .line 6
    invoke-interface {v0}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 11
    .line 12
    .line 13
    iget v1, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->I:I

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->t:Lׅ/bs;

    .line 18
    .line 19
    iput-object v0, v1, Lׅ/bs;->o0:Lcom/auris/widget/StateBus;

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    iput-boolean v2, v1, Lׅ/bs;->q0:Z

    .line 23
    .line 24
    invoke-virtual {p0, v1, v0}, Lcom/auris/widget/player/DSPRoundKnobLayout;->w1(Lׅ/bs;Lcom/auris/widget/StateBus;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 7

    .line 1
    iget v0, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->I:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->t:Lׅ/bs;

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
    iget-object v0, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->J:Lcom/auris/widget/StateBus;

    .line 13
    .line 14
    invoke-virtual {p0, v1, v0}, Lcom/auris/widget/player/DSPRoundKnobLayout;->w1(Lׅ/bs;Lcom/auris/widget/StateBus;)V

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
    invoke-virtual/range {v1 .. v6}, Lׅ/bs;->onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->J:Lcom/auris/widget/StateBus;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 8
    .line 9
    .line 10
    invoke-super {p0}, Lcom/auris/widget/base/FastLayout;->onDetachedFromWindow()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onLongClick(Landroid/view/View;)Z
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->t:Lׅ/bs;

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
    iget-object v0, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->L:Ljava/lang/CharSequence;

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const v2, 0x7f0809a1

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
    invoke-static {p1, p0, v0, v1, v2}, Lcom/auris/widget/player/KnobLabelAndValue;->e(Landroid/content/Context;Lׅ/yi0;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;)Z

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
    iget-object v0, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->t:Lׅ/bs;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auris/widget/player/RoundKnob;->setValueFromDialog(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final t1(Landroid/content/Context;ILjava/lang/CharSequence;IZZLandroid/util/AttributeSet;)Lcom/auris/widget/base/FastTextView;
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p6, :cond_1

    .line 4
    .line 5
    new-instance v2, Lcom/auris/widget/base/BusActionButton;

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
    invoke-direct/range {v2 .. v7}, Lcom/auris/widget/base/BusActionButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIZ)V

    .line 17
    .line 18
    .line 19
    if-eqz p3, :cond_2

    .line 20
    .line 21
    invoke-virtual {v2, p3}, Lcom/auris/widget/base/FastTextView;->p(Ljava/lang/CharSequence;)V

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
    new-instance v2, Lcom/auris/widget/base/FastTextView;

    .line 29
    .line 30
    invoke-direct {v2, v3, v4, v1, v6}, Lcom/auris/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 31
    .line 32
    .line 33
    if-eqz p3, :cond_2

    .line 34
    .line 35
    invoke-virtual {v2, p3}, Lcom/auris/widget/base/FastTextView;->p(Ljava/lang/CharSequence;)V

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
    new-instance p1, Lׅ/r40;

    .line 50
    .line 51
    const/4 p2, 0x0

    .line 52
    invoke-direct {p1, v3, p2, v1, v6}, Lׅ/r40;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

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

.method public final u1()V
    .locals 9

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->z:Lcom/auris/widget/base/FastTextView;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->t:Lׅ/bs;

    .line 7
    .line 8
    iput-object v0, v1, Lcom/auris/widget/player/RoundKnob;->d:Landroid/view/View;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->D:Lcom/auris/widget/base/FastTextView;

    .line 11
    .line 12
    iput-object v0, v1, Lcom/auris/widget/player/RoundKnob;->f:Landroid/view/View;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->E:Lcom/auris/widget/base/FastTextView;

    .line 15
    .line 16
    iput-object v0, v1, Lcom/auris/widget/player/RoundKnob;->g:Landroid/view/View;

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->F:Lcom/auris/widget/base/FastTextView;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget v0, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->G:I

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-static {p0}, Lׅ/yu0;->P(Landroid/view/ViewGroup;)Lׅ/yn1;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    new-instance v2, Lׅ/ex1;

    .line 33
    .line 34
    iget v6, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->G:I

    .line 35
    .line 36
    iget-object v7, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->F:Lcom/auris/widget/base/FastTextView;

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
    invoke-direct/range {v2 .. v8}, Lׅ/ex1;-><init>(Landroid/view/View;ILandroid/util/AttributeSet;ILcom/auris/widget/base/FastTextView;Z)V

    .line 43
    .line 44
    .line 45
    sget-object v4, Lׅ/rx1;->A:[I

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
    check-cast v0, Lׅ/do1;

    .line 54
    .line 55
    invoke-virtual {v0, v2, v4}, Lׅ/do1;->A(Lׅ/ex1;[I)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    move-object v3, p0

    .line 60
    :goto_0
    iget-object v0, v3, Lcom/auris/widget/player/DSPRoundKnobLayout;->F:Lcom/auris/widget/base/FastTextView;

    .line 61
    .line 62
    iput-object v0, v1, Lcom/auris/widget/player/RoundKnob;->e:Landroid/view/View;

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    move-object v3, p0

    .line 66
    :goto_1
    iget-object v0, v3, Lcom/auris/widget/player/DSPRoundKnobLayout;->w:Lcom/auris/widget/base/FastTextView;

    .line 67
    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    iput-object v0, v1, Lcom/auris/widget/player/RoundKnob;->h:Lcom/auris/widget/base/FastTextView;

    .line 71
    .line 72
    :cond_2
    return-void
.end method

.method public v1(Landroid/content/Context;Landroid/util/AttributeSet;)Ljava/lang/CharSequence;
    .locals 15

    .line 1
    sget-object v1, Lׅ/wa1;->c:[I

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    move-object/from16 v3, p1

    .line 5
    .line 6
    move-object/from16 v4, p2

    .line 7
    .line 8
    invoke-virtual {v3, v4, v1, v2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 9
    .line 10
    .line 11
    move-result-object v8

    .line 12
    invoke-virtual {v8, v2, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v4, 0x2

    .line 17
    invoke-virtual {v8, v4, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 18
    .line 19
    .line 20
    move-result v9

    .line 21
    const/4 v4, 0x4

    .line 22
    invoke-virtual {v8, v4, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 23
    .line 24
    .line 25
    move-result v10

    .line 26
    const/4 v4, 0x6

    .line 27
    invoke-virtual {v8, v4, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 28
    .line 29
    .line 30
    move-result v11

    .line 31
    const/16 v4, 0xa

    .line 32
    .line 33
    invoke-virtual {v8, v4, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    iput v4, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->v:I

    .line 38
    .line 39
    const/4 v4, 0x7

    .line 40
    invoke-virtual {v8, v4, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    iput v4, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->G:I

    .line 45
    .line 46
    const/16 v4, 0x8

    .line 47
    .line 48
    invoke-virtual {v8, v4, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    iput v4, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->u:I

    .line 53
    .line 54
    const/4 v4, 0x0

    .line 55
    const/4 v12, 0x1

    .line 56
    if-eqz v1, :cond_0

    .line 57
    .line 58
    invoke-virtual {v8, v12}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    goto :goto_0

    .line 63
    :cond_0
    move-object v5, v4

    .line 64
    :goto_0
    if-eqz v9, :cond_1

    .line 65
    .line 66
    const/4 v4, 0x3

    .line 67
    invoke-virtual {v8, v4}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    :cond_1
    move-object v13, v4

    .line 72
    const/4 v4, 0x5

    .line 73
    invoke-virtual {v8, v4}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 74
    .line 75
    .line 76
    move-result-object v14

    .line 77
    iput-object v14, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->L:Ljava/lang/CharSequence;

    .line 78
    .line 79
    const/16 v4, 0x9

    .line 80
    .line 81
    invoke-virtual {v8, v4, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    iput v2, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->I:I

    .line 86
    .line 87
    if-eqz v1, :cond_2

    .line 88
    .line 89
    const/4 v6, 0x0

    .line 90
    const/4 v7, 0x0

    .line 91
    const v4, 0x7f0d0130

    .line 92
    .line 93
    .line 94
    move-object v3, v5

    .line 95
    const/4 v5, 0x0

    .line 96
    move-object v0, p0

    .line 97
    move v2, v1

    .line 98
    move-object/from16 v1, p1

    .line 99
    .line 100
    invoke-virtual/range {v0 .. v7}, Lcom/auris/widget/player/DSPRoundKnobLayout;->t1(Landroid/content/Context;ILjava/lang/CharSequence;IZZLandroid/util/AttributeSet;)Lcom/auris/widget/base/FastTextView;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    iput-object v2, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->z:Lcom/auris/widget/base/FastTextView;

    .line 105
    .line 106
    :cond_2
    if-eqz v9, :cond_3

    .line 107
    .line 108
    const/4 v6, 0x0

    .line 109
    const/4 v7, 0x0

    .line 110
    const v4, 0x7f0d0131

    .line 111
    .line 112
    .line 113
    const/4 v5, 0x0

    .line 114
    move-object v0, p0

    .line 115
    move-object/from16 v1, p1

    .line 116
    .line 117
    move v2, v9

    .line 118
    move-object v3, v13

    .line 119
    invoke-virtual/range {v0 .. v7}, Lcom/auris/widget/player/DSPRoundKnobLayout;->t1(Landroid/content/Context;ILjava/lang/CharSequence;IZZLandroid/util/AttributeSet;)Lcom/auris/widget/base/FastTextView;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    iput-object v2, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->D:Lcom/auris/widget/base/FastTextView;

    .line 124
    .line 125
    :cond_3
    if-eqz v10, :cond_4

    .line 126
    .line 127
    const/4 v6, 0x0

    .line 128
    const/4 v7, 0x0

    .line 129
    const v4, 0x7f0d000b

    .line 130
    .line 131
    .line 132
    const/4 v5, 0x1

    .line 133
    move-object v0, p0

    .line 134
    move-object/from16 v1, p1

    .line 135
    .line 136
    move v2, v10

    .line 137
    move-object v3, v14

    .line 138
    invoke-virtual/range {v0 .. v7}, Lcom/auris/widget/player/DSPRoundKnobLayout;->t1(Landroid/content/Context;ILjava/lang/CharSequence;IZZLandroid/util/AttributeSet;)Lcom/auris/widget/base/FastTextView;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    move-object v9, v3

    .line 143
    iput-object v1, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->E:Lcom/auris/widget/base/FastTextView;

    .line 144
    .line 145
    iget-boolean v2, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->M:Z

    .line 146
    .line 147
    if-nez v2, :cond_5

    .line 148
    .line 149
    invoke-virtual {v1, v12}, Landroid/view/View;->setLongClickable(Z)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 153
    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_4
    move-object v9, v14

    .line 157
    :cond_5
    :goto_1
    iget-boolean v1, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->M:Z

    .line 158
    .line 159
    if-nez v1, :cond_6

    .line 160
    .line 161
    if-eqz v11, :cond_6

    .line 162
    .line 163
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    const/4 v6, 0x0

    .line 168
    const/4 v7, 0x0

    .line 169
    const/4 v3, 0x0

    .line 170
    const v4, 0x7f0d000c

    .line 171
    .line 172
    .line 173
    const/4 v5, 0x0

    .line 174
    move-object v0, p0

    .line 175
    move v2, v11

    .line 176
    invoke-virtual/range {v0 .. v7}, Lcom/auris/widget/player/DSPRoundKnobLayout;->t1(Landroid/content/Context;ILjava/lang/CharSequence;IZZLandroid/util/AttributeSet;)Lcom/auris/widget/base/FastTextView;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    iput-object v1, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->F:Lcom/auris/widget/base/FastTextView;

    .line 181
    .line 182
    iget-boolean v2, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->M:Z

    .line 183
    .line 184
    if-nez v2, :cond_6

    .line 185
    .line 186
    invoke-virtual {v1, v12}, Landroid/view/View;->setLongClickable(Z)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 190
    .line 191
    .line 192
    :cond_6
    invoke-virtual {v8}, Landroid/content/res/TypedArray;->recycle()V

    .line 193
    .line 194
    .line 195
    return-object v9
.end method

.method public final w1(Lׅ/bs;Lcom/auris/widget/StateBus;)V
    .locals 11

    .line 1
    iget v0, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->I:I

    .line 2
    .line 3
    invoke-interface {p2, v0}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    instance-of v0, p2, Lׅ/zr;

    .line 8
    .line 9
    if-eqz v0, :cond_4

    .line 10
    .line 11
    check-cast p2, Lׅ/zr;

    .line 12
    .line 13
    iget v0, p2, Lׅ/zr;->y:I

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->E:Lcom/auris/widget/base/FastTextView;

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
    iget v2, p2, Lׅ/zr;->B:I

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iput-object v1, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->L:Ljava/lang/CharSequence;

    .line 30
    .line 31
    iget-object v2, p0, Lcom/auris/widget/player/DSPRoundKnobLayout;->E:Lcom/auris/widget/base/FastTextView;

    .line 32
    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    invoke-virtual {v2, v1}, Lcom/auris/widget/base/FastTextView;->p(Ljava/lang/CharSequence;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const-string v3, "null cannot be cast to non-null type com.auris.widget.base.TextView"

    .line 40
    .line 41
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    check-cast v2, Lcom/auris/widget/base/TextView;

    .line 45
    .line 46
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget-wide v1, p2, Lׅ/zr;->A:D

    .line 58
    .line 59
    iget-wide v3, p2, Lׅ/zr;->K:D

    .line 60
    .line 61
    iget-wide v5, p2, Lׅ/zr;->X:D

    .line 62
    .line 63
    iget-wide v7, p2, Lׅ/zr;->H:D

    .line 64
    .line 65
    iget v9, p2, Lׅ/zr;->Р:I

    .line 66
    .line 67
    if-eqz v0, :cond_3

    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 73
    .line 74
    .line 75
    move-result v10

    .line 76
    if-nez v10, :cond_2

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_2
    iput-object v0, p1, Lcom/auris/widget/player/RoundKnob;->i:Ljava/lang/String;

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_3
    :goto_1
    const/4 v0, 0x0

    .line 83
    iput-object v0, p1, Lcom/auris/widget/player/RoundKnob;->i:Ljava/lang/String;

    .line 84
    .line 85
    :goto_2
    iput-wide v1, p1, Lcom/auris/widget/player/RoundKnob;->j:D

    .line 86
    .line 87
    iput-wide v3, p1, Lcom/auris/widget/player/RoundKnob;->l:D

    .line 88
    .line 89
    iput-wide v5, p1, Lcom/auris/widget/player/RoundKnob;->k:D

    .line 90
    .line 91
    iput-wide v7, p1, Lcom/auris/widget/player/RoundKnob;->m:D

    .line 92
    .line 93
    iput v9, p1, Lcom/auris/widget/player/RoundKnob;->b0:I

    .line 94
    .line 95
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    iput-object p2, p1, Lcom/auris/widget/player/RoundKnob;->W:Lׅ/cs;

    .line 99
    .line 100
    :cond_4
    return-void
.end method
