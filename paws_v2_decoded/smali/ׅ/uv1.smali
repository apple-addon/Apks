.class public final Lׅ/uv1;
.super Lׅ/l51;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public final l0:Lcom/maxmpz/widget/StateBus;

.field public m0:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    .line 1
    const v0, 0x7f010869

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {p0, p1, v2, v0, v1}, Lׅ/l51;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 7
    .line 8
    .line 9
    const v0, 0x7f0d0033

    .line 10
    .line 11
    .line 12
    invoke-static {p1, v0}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lׅ/uv1;->l0:Lcom/maxmpz/widget/StateBus;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final F1()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lׅ/uv1;->m0:Z

    .line 3
    .line 4
    return-void
.end method

.method public final I1(Landroid/view/View;Lׅ/yd;Z)Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/uv1;->m0:Z

    .line 3
    .line 4
    invoke-super {p0, p1, p2, p3}, Lcom/maxmpz/widget/base/В;->I1(Landroid/view/View;Lׅ/yd;Z)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    invoke-virtual {p0}, Lׅ/uv1;->J1()V

    .line 9
    .line 10
    .line 11
    return p1
.end method

.method public final J1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/uv1;->l0:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    const v1, 0x7f0d00c3

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0, v0}, Landroid/view/View;->setActivated(Z)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/В;->R:Z

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/uv1;->l0:Lcom/maxmpz/widget/StateBus;

    .line 9
    .line 10
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lׅ/uv1;->J1()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d009c

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    iget-boolean p1, p0, Lׅ/uv1;->m0:Z

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lׅ/uv1;->J1()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/maxmpz/widget/base/В;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/В;->R:Z

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/uv1;->l0:Lcom/maxmpz/widget/StateBus;

    .line 9
    .line 10
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final onFinishTemporaryDetach()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/maxmpz/widget/base/В;->R:Z

    .line 3
    .line 4
    invoke-super {p0}, Lcom/maxmpz/widget/base/В;->onFinishTemporaryDetach()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onStartTemporaryDetach()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/maxmpz/widget/base/В;->R:Z

    .line 3
    .line 4
    invoke-super {p0}, Lcom/maxmpz/widget/base/В;->onStartTemporaryDetach()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
