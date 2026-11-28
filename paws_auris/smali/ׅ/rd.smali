.class public abstract Lׅ/rd;
.super Lׅ/be;
.source "_"


# instance fields
.field public C0:Lcom/auris/widget/MsgBus;


# virtual methods
.method public final M1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/rd;->C0:Lcom/auris/widget/MsgBus;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lׅ/rd;->C0:Lcom/auris/widget/MsgBus;

    .line 10
    .line 11
    :cond_0
    invoke-super {p0}, Lׅ/be;->M1()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public N1()V
    .locals 1

    .line 1
    invoke-super {p0}, Lׅ/be;->N1()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/rd;->C0:Lcom/auris/widget/MsgBus;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lׅ/rd;->C0:Lcom/auris/widget/MsgBus;

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public R1()V
    .locals 2

    .line 1
    invoke-super {p0}, Lׅ/be;->R1()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/rd;->C0:Lcom/auris/widget/MsgBus;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const v1, 0x7f0d015b

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lׅ/rd;->C0:Lcom/auris/widget/MsgBus;

    .line 20
    .line 21
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public abstract S1()Landroid/net/Uri;
.end method

.method public T1(ILjava/lang/Object;)V
    .locals 0

    .line 1
    instance-of p1, p2, Lׅ/lf1;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    check-cast p2, Lׅ/lf1;

    .line 6
    .line 7
    invoke-virtual {p0, p2}, Lׅ/rd;->U1(Lׅ/lf1;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lׅ/rd;->V1()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public abstract U1(Lׅ/lf1;)Z
.end method

.method public final V1()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auris/widget/base/В;->I:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/be;->j0:Lׅ/e4;

    .line 7
    .line 8
    instance-of v1, v0, Lׅ/cd;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    check-cast v0, Lׅ/cd;

    .line 13
    .line 14
    invoke-virtual {v0}, Lׅ/cd;->С()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 1

    .line 1
    const v0, 0x7f0d0049

    .line 2
    .line 3
    .line 4
    if-ne p2, v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0, p3, p5}, Lׅ/rd;->T1(ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    invoke-super/range {p0 .. p5}, Lׅ/be;->onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
