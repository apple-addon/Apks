.class public Lׅ/ki;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;
.implements Lׅ/zw1;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public A:Lcom/maxmpz/widget/MsgBus;

.field public final B:Landroid/view/View;

.field public final H:I

.field public final K:I

.field public final P:Z

.field public X:Lcom/maxmpz/widget/StateBus;

.field public x:I

.field public final y:I

.field public final Р:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 5
    .line 6
    iput-object v0, p0, Lׅ/ki;->A:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 9
    .line 10
    iput-object v0, p0, Lׅ/ki;->X:Lcom/maxmpz/widget/StateBus;

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/ki;->B:Landroid/view/View;

    .line 13
    .line 14
    sget-object p5, Lׅ/m91;->р:[I

    .line 15
    .line 16
    invoke-virtual {p1, p2, p5, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const/4 p2, 0x1

    .line 21
    const/4 p3, -0x1

    .line 22
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 23
    .line 24
    .line 25
    move-result p4

    .line 26
    iput p4, p0, Lׅ/ki;->x:I

    .line 27
    .line 28
    const/4 p4, 0x0

    .line 29
    invoke-virtual {p1, p4, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 30
    .line 31
    .line 32
    move-result p3

    .line 33
    iput p3, p0, Lׅ/ki;->y:I

    .line 34
    .line 35
    const/4 p5, 0x4

    .line 36
    invoke-virtual {p1, p5, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 37
    .line 38
    .line 39
    move-result p3

    .line 40
    iput p3, p0, Lׅ/ki;->K:I

    .line 41
    .line 42
    const/4 p3, 0x2

    .line 43
    invoke-virtual {p1, p3, p4}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 44
    .line 45
    .line 46
    move-result p3

    .line 47
    iput p3, p0, Lׅ/ki;->H:I

    .line 48
    .line 49
    const/4 p3, 0x3

    .line 50
    invoke-virtual {p1, p3}, Landroid/content/res/TypedArray;->getType(I)I

    .line 51
    .line 52
    .line 53
    move-result p5

    .line 54
    if-ne p5, p2, :cond_0

    .line 55
    .line 56
    invoke-virtual {p1, p3, p4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    iput p2, p0, Lׅ/ki;->Р:I

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    invoke-virtual {p1, p3, p4}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    iput p2, p0, Lׅ/ki;->Р:I

    .line 68
    .line 69
    :goto_0
    const/4 p2, 0x5

    .line 70
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 71
    .line 72
    .line 73
    move-result p2

    .line 74
    iput-boolean p2, p0, Lׅ/ki;->P:Z

    .line 75
    .line 76
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 77
    .line 78
    .line 79
    return-void
.end method


# virtual methods
.method public final A(Lcom/maxmpz/widget/StateBus;Z)V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/ki;->y:I

    .line 2
    .line 3
    iget v1, p0, Lׅ/ki;->H:I

    .line 4
    .line 5
    if-eqz v1, :cond_2

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eq v1, v2, :cond_2

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    if-eq v1, v2, :cond_1

    .line 12
    .line 13
    const/4 v2, 0x3

    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 18
    .line 19
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 20
    .line 21
    .line 22
    throw p1

    .line 23
    :cond_1
    :goto_0
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    goto :goto_1

    .line 28
    :cond_2
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    :goto_1
    invoke-virtual {p0, p1, p2}, Lׅ/ki;->А(IZ)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final B()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ki;->A:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    .line 10
    iput-object v1, p0, Lׅ/ki;->A:Lcom/maxmpz/widget/MsgBus;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 13
    .line 14
    iput-object v0, p0, Lׅ/ki;->X:Lcom/maxmpz/widget/StateBus;

    .line 15
    .line 16
    return-void
.end method

.method public final S(I)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/ki;->x:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/ki;->B()V

    .line 6
    .line 7
    .line 8
    iput p1, p0, Lׅ/ki;->x:I

    .line 9
    .line 10
    const/4 v0, -0x1

    .line 11
    if-eq p1, v0, :cond_0

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lׅ/ki;->В()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final getStateBusId()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/ki;->x:I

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
    iget p1, p0, Lׅ/ki;->K:I

    .line 5
    .line 6
    if-ne p2, p1, :cond_1

    .line 7
    .line 8
    iget-boolean p2, p0, Lׅ/ki;->P:Z

    .line 9
    .line 10
    const/4 p4, 0x1

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    iget p2, p0, Lׅ/ki;->y:I

    .line 14
    .line 15
    if-ne p1, p2, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, p3, p4}, Lׅ/ki;->А(IZ)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object p1, p0, Lׅ/ki;->X:Lcom/maxmpz/widget/StateBus;

    .line 22
    .line 23
    invoke-virtual {p0, p1, p4}, Lׅ/ki;->A(Lcom/maxmpz/widget/StateBus;Z)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/ki;->В()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/ki;->B()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final А(IZ)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget v2, p0, Lׅ/ki;->H:I

    .line 4
    .line 5
    if-eqz v2, :cond_3

    .line 6
    .line 7
    if-eq v2, v1, :cond_2

    .line 8
    .line 9
    const/4 v3, 0x2

    .line 10
    iget v4, p0, Lׅ/ki;->Р:I

    .line 11
    .line 12
    if-eq v2, v3, :cond_1

    .line 13
    .line 14
    const/4 v3, 0x3

    .line 15
    if-ne v2, v3, :cond_0

    .line 16
    .line 17
    if-eq p1, v4, :cond_4

    .line 18
    .line 19
    :goto_0
    const/4 v0, 0x1

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 22
    .line 23
    invoke-direct {p1, v2}, Ljava/lang/AssertionError;-><init>(I)V

    .line 24
    .line 25
    .line 26
    throw p1

    .line 27
    :cond_1
    if-ne p1, v4, :cond_4

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    if-eq p1, v1, :cond_4

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_3
    if-ne p1, v1, :cond_4

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_4
    :goto_1
    iget-object p1, p0, Lׅ/ki;->B:Landroid/view/View;

    .line 37
    .line 38
    instance-of v1, p1, Lׅ/pl;

    .line 39
    .line 40
    if-eqz v1, :cond_5

    .line 41
    .line 42
    check-cast p1, Lׅ/pl;

    .line 43
    .line 44
    invoke-interface {p1, v0, p2}, Lׅ/pl;->K0(ZZ)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_5
    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final В()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/ki;->x:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/ki;->B:Landroid/view/View;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lׅ/cx1;->В(Landroid/content/Context;)Lׅ/bx1;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, Lׅ/bx1;->A()Lׅ/bx1;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget v1, p0, Lׅ/ki;->x:I

    .line 23
    .line 24
    invoke-interface {v0, v1}, Lׅ/bx1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lׅ/ki;->X:Lcom/maxmpz/widget/StateBus;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-virtual {p0, v0, v1}, Lׅ/ki;->A(Lcom/maxmpz/widget/StateBus;Z)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lׅ/ki;->A:Lcom/maxmpz/widget/MsgBus;

    .line 39
    .line 40
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void
.end method
