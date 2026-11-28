.class public Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/jg;
.implements Landroid/view/View$OnAttachStateChangeListener;
.implements Lׅ/zw1;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public A:Lcom/maxmpz/widget/MsgBus;

.field public final B:Landroid/view/View;

.field public H:I

.field public final K:I

.field public final P:I

.field public X:Lcom/maxmpz/widget/StateBus;

.field public x:I

.field public y:I

.field public Р:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;)V
    .locals 10

    const/16 v8, 0x40

    const/4 v9, 0x0

    const/4 v6, 0x1

    const/4 v7, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    move-object v5, p5

    .line 21
    invoke-direct/range {v0 .. v9}, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;ZZ)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p5, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->B:Landroid/view/View;

    .line 3
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    iput-object v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->A:Lcom/maxmpz/widget/MsgBus;

    .line 4
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    iput-object v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->X:Lcom/maxmpz/widget/StateBus;

    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->x:I

    .line 6
    iput v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->y:I

    .line 7
    iput v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->K:I

    .line 8
    iput v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->H:I

    .line 9
    iput v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->Р:I

    .line 10
    iput v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->P:I

    if-eqz p7, :cond_2

    .line 11
    sget-object p7, Lׅ/m91;->H:[I

    invoke-virtual {p1, p2, p7, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    const/4 p2, 0x0

    .line 12
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    iput p2, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->x:I

    if-eq p2, v0, :cond_1

    const/4 p2, 0x1

    .line 13
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    iput p2, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->y:I

    if-eq p2, v0, :cond_0

    const/4 p2, 0x2

    .line 14
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    iput p2, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->K:I

    :cond_0
    const/4 p2, 0x5

    .line 15
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    iput p2, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->H:I

    const/4 p2, 0x3

    .line 16
    iget p3, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->y:I

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    iput p2, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->Р:I

    if-eq p2, v0, :cond_1

    const/4 p2, 0x4

    .line 17
    iget p3, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->K:I

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    iput p2, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->P:I

    .line 18
    :cond_1
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :cond_2
    if-eqz p6, :cond_3

    .line 19
    invoke-virtual {p5, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    :cond_3
    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 9

    and-int/lit8 v0, p8, 0x40

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    const/4 v8, 0x1

    :goto_0
    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p3

    move v5, p4

    move-object v6, p5

    move v7, p6

    goto :goto_1

    :cond_0
    move/from16 v8, p7

    goto :goto_0

    .line 20
    :goto_1
    invoke-direct/range {v1 .. v8}, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;ZZ)V

    return-void
.end method


# virtual methods
.method public final B()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->x:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->A:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->A:Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 16
    .line 17
    iput-object v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->X:Lcom/maxmpz/widget/StateBus;

    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final S(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->x:I

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->B()V

    .line 6
    .line 7
    .line 8
    iput p1, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->x:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->B:Landroid/view/View;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->В()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final getStateBusId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->x:I

    .line 2
    .line 3
    return v0
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const/4 p1, -0x1

    .line 2
    if-eq p2, p1, :cond_1

    .line 3
    .line 4
    iget p1, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->Р:I

    .line 5
    .line 6
    if-eq p2, p1, :cond_0

    .line 7
    .line 8
    iget p1, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->P:I

    .line 9
    .line 10
    if-ne p2, p1, :cond_1

    .line 11
    .line 12
    :cond_0
    const/4 p1, 0x1

    .line 13
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->А(Z)V

    .line 14
    .line 15
    .line 16
    :cond_1
    return-void
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->В()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->B()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v0, " mView="

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->B:Landroid/view/View;

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method public А(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->X:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    iget v1, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->H:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, -0x1

    .line 7
    if-eq v1, v3, :cond_0

    .line 8
    .line 9
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v1, 0x1

    .line 18
    :goto_0
    iget v4, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->y:I

    .line 19
    .line 20
    if-eq v4, v3, :cond_1

    .line 21
    .line 22
    invoke-interface {v0, v4}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_1

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    :cond_1
    iget v4, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->K:I

    .line 30
    .line 31
    if-eq v4, v3, :cond_2

    .line 32
    .line 33
    invoke-interface {v0, v4}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v2, v1

    .line 41
    :goto_1
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->B:Landroid/view/View;

    .line 42
    .line 43
    instance-of v1, v0, Lׅ/pl;

    .line 44
    .line 45
    if-eqz v1, :cond_3

    .line 46
    .line 47
    const-string v1, "null cannot be cast to non-null type com.maxmpz.widget.base.ClickHandlerTarget.ExtendedSetEnabled"

    .line 48
    .line 49
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    check-cast v0, Lׅ/pl;

    .line 53
    .line 54
    invoke-interface {v0, v2, p1}, Lׅ/pl;->K0(ZZ)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_3
    invoke-virtual {v0, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final В()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->A:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    iget v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->x:I

    .line 12
    .line 13
    const/4 v1, -0x1

    .line 14
    iget-object v2, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->B:Landroid/view/View;

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    const-class v3, Lׅ/c2;

    .line 19
    .line 20
    invoke-static {v2, v3}, Lcom/maxmpz/utils/AUtils;->p(Landroid/view/View;Ljava/lang/Class;)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    check-cast v3, Lׅ/c2;

    .line 25
    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    check-cast v3, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;

    .line 29
    .line 30
    iget-object v0, v3, Lׅ/be;->i0:Lׅ/ae;

    .line 31
    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v0, -0x1

    .line 40
    :cond_1
    :goto_0
    if-eq v0, v1, :cond_2

    .line 41
    .line 42
    iput v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->x:I

    .line 43
    .line 44
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-static {v1}, Lׅ/cx1;->В(Landroid/content/Context;)Lׅ/bx1;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-interface {v1}, Lׅ/bx1;->A()Lׅ/bx1;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-interface {v1, v0}, Lׅ/bx1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->X:Lcom/maxmpz/widget/StateBus;

    .line 61
    .line 62
    const/4 v0, 0x0

    .line 63
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->А(Z)V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->X:Lcom/maxmpz/widget/StateBus;

    .line 67
    .line 68
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iput-object v0, p0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->A:Lcom/maxmpz/widget/MsgBus;

    .line 73
    .line 74
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 75
    .line 76
    .line 77
    :cond_2
    return-void
.end method
