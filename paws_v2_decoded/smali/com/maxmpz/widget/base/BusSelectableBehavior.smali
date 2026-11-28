.class public Lcom/maxmpz/widget/base/BusSelectableBehavior;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/jg;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field public final A:I

.field public final B:I

.field public H:I

.field public final K:Landroid/view/ViewGroup;

.field public final X:I

.field public x:Lcom/maxmpz/widget/StateBus;

.field public y:Lcom/maxmpz/widget/MsgBus;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/maxmpz/widget/base/BusSelectableBehavior;->x:Lcom/maxmpz/widget/StateBus;

    .line 7
    .line 8
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/maxmpz/widget/base/BusSelectableBehavior;->y:Lcom/maxmpz/widget/MsgBus;

    .line 11
    .line 12
    const/4 v0, -0x1

    .line 13
    iput v0, p0, Lcom/maxmpz/widget/base/BusSelectableBehavior;->H:I

    .line 14
    .line 15
    instance-of v1, p5, Landroid/view/ViewGroup;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    move-object v1, p5

    .line 20
    check-cast v1, Landroid/view/ViewGroup;

    .line 21
    .line 22
    iput-object v1, p0, Lcom/maxmpz/widget/base/BusSelectableBehavior;->K:Landroid/view/ViewGroup;

    .line 23
    .line 24
    sget-object v1, Lׅ/m91;->Р:[I

    .line 25
    .line 26
    invoke-virtual {p1, p2, v1, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const/4 p2, 0x2

    .line 31
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    iput p2, p0, Lcom/maxmpz/widget/base/BusSelectableBehavior;->B:I

    .line 36
    .line 37
    const/4 p2, 0x0

    .line 38
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    iput p2, p0, Lcom/maxmpz/widget/base/BusSelectableBehavior;->A:I

    .line 43
    .line 44
    const/4 p2, 0x1

    .line 45
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    iput p2, p0, Lcom/maxmpz/widget/base/BusSelectableBehavior;->X:I

    .line 50
    .line 51
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p5, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 59
    .line 60
    new-instance p2, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    const-string p3, "view group expected, parent="

    .line 63
    .line 64
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p2, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw p1
.end method


# virtual methods
.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    iget p1, p0, Lcom/maxmpz/widget/base/BusSelectableBehavior;->A:I

    .line 2
    .line 3
    if-ne p2, p1, :cond_0

    .line 4
    .line 5
    const/4 p1, -0x1

    .line 6
    if-eq p3, p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, p3}, Lcom/maxmpz/widget/base/BusSelectableBehavior;->В(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 1

    .line 1
    const/4 p1, -0x1

    .line 2
    iget v0, p0, Lcom/maxmpz/widget/base/BusSelectableBehavior;->B:I

    .line 3
    .line 4
    if-eq v0, p1, :cond_1

    .line 5
    .line 6
    iget-object p1, p0, Lcom/maxmpz/widget/base/BusSelectableBehavior;->K:Landroid/view/ViewGroup;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1, v0}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainTh(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    iput-object p1, p0, Lcom/maxmpz/widget/base/BusSelectableBehavior;->x:Lcom/maxmpz/widget/StateBus;

    .line 19
    .line 20
    :cond_0
    iget-object p1, p0, Lcom/maxmpz/widget/base/BusSelectableBehavior;->x:Lcom/maxmpz/widget/StateBus;

    .line 21
    .line 22
    invoke-interface {p1}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Lcom/maxmpz/widget/base/BusSelectableBehavior;->y:Lcom/maxmpz/widget/MsgBus;

    .line 27
    .line 28
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 29
    .line 30
    if-eq p1, v0, :cond_1

    .line 31
    .line 32
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 33
    .line 34
    .line 35
    :cond_1
    iget-object p1, p0, Lcom/maxmpz/widget/base/BusSelectableBehavior;->x:Lcom/maxmpz/widget/StateBus;

    .line 36
    .line 37
    iget v0, p0, Lcom/maxmpz/widget/base/BusSelectableBehavior;->X:I

    .line 38
    .line 39
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/BusSelectableBehavior;->В(I)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/maxmpz/widget/base/BusSelectableBehavior;->y:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 4
    .line 5
    if-eq p1, v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final В(I)V
    .locals 6

    .line 1
    if-gez p1, :cond_0

    .line 2
    .line 3
    goto :goto_2

    .line 4
    :cond_0
    iget v0, p0, Lcom/maxmpz/widget/base/BusSelectableBehavior;->H:I

    .line 5
    .line 6
    if-eq p1, v0, :cond_4

    .line 7
    .line 8
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusSelectableBehavior;->K:Landroid/view/ViewGroup;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    :goto_0
    if-ge v3, v1, :cond_3

    .line 17
    .line 18
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    instance-of v5, v4, Lcom/maxmpz/widget/base/BusActionButton;

    .line 23
    .line 24
    if-eqz v5, :cond_2

    .line 25
    .line 26
    check-cast v4, Lcom/maxmpz/widget/base/BusActionButton;

    .line 27
    .line 28
    iget-object v5, v4, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 29
    .line 30
    iget v5, v5, Lcom/maxmpz/widget/base/BusActionBehavior;->H:I

    .line 31
    .line 32
    if-ne p1, v5, :cond_1

    .line 33
    .line 34
    const/4 v5, 0x1

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/4 v5, 0x0

    .line 37
    :goto_1
    invoke-virtual {v4, v5}, Landroid/view/View;->setActivated(Z)V

    .line 38
    .line 39
    .line 40
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_3
    iput p1, p0, Lcom/maxmpz/widget/base/BusSelectableBehavior;->H:I

    .line 44
    .line 45
    :cond_4
    :goto_2
    return-void
.end method
