.class public Lׅ/ae;
.super Lcom/maxmpz/widget/list/PowerList;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/StateBus;


# instance fields
.field public final synthetic q:Lׅ/be;


# direct methods
.method public constructor <init>(Lׅ/be;Landroid/content/Context;I)V
    .locals 1

    .line 1
    iput-object p1, p0, Lׅ/ae;->q:Lׅ/be;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-direct {p0, p2, p1, v0, p3}, Lcom/maxmpz/widget/list/PowerList;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final M(IIZ)V
    .locals 6

    .line 1
    iget-object v1, p0, Lׅ/ae;->q:Lׅ/be;

    .line 2
    .line 3
    iget-object v0, v1, Lׅ/be;->o0:Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-boolean p2, v1, Lׅ/be;->w0:Z

    .line 8
    .line 9
    if-eq p2, p3, :cond_0

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    const v2, 0x7f0d0162

    .line 14
    .line 15
    .line 16
    move v3, p3

    .line 17
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iput-boolean v3, v1, Lׅ/be;->w0:Z

    .line 21
    .line 22
    :cond_0
    iget-object p2, p0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 23
    .line 24
    iget v3, p2, Lׅ/wn1;->B:I

    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    const v2, 0x7f0d0165

    .line 28
    .line 29
    .line 30
    move v4, p1

    .line 31
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {v1}, Lׅ/be;->Q1()V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final N(Z)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/ae;->q:Lׅ/be;

    .line 2
    .line 3
    iget v4, v0, Lׅ/be;->n0:I

    .line 4
    .line 5
    if-eqz v4, :cond_0

    .line 6
    .line 7
    iget-object v1, v0, Lׅ/be;->h0:Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 10
    .line 11
    .line 12
    move-result v5

    .line 13
    const/4 v6, 0x0

    .line 14
    const v3, 0x7f0d017e

    .line 15
    .line 16
    .line 17
    move-object v2, p0

    .line 18
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-virtual {v0, p1}, Lׅ/be;->R1(Z)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final d()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/ae;->q:Lׅ/be;

    .line 2
    .line 3
    iget v1, v0, Lcom/maxmpz/widget/base/В;->I:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eq v1, v2, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-boolean v0, v0, Lׅ/be;->y0:Z

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    :goto_0
    const/4 v0, 0x0

    .line 14
    return v0

    .line 15
    :cond_1
    return v2
.end method

.method public final getStateMsgBus()Lcom/maxmpz/widget/MsgBus;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ae;->q:Lׅ/be;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/be;->o0:Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    check-cast v0, Lcom/maxmpz/widget/MsgBus;

    .line 6
    .line 7
    return-object v0
.end method

.method public final h(Z)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/list/PowerList;->Y(I)V

    .line 3
    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lׅ/ae;->q:Lׅ/be;

    .line 8
    .line 9
    iget-object v0, p1, Lׅ/be;->o0:Lcom/maxmpz/widget/MsgBus;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v5, 0x0

    .line 15
    const v2, 0x7f0d0161

    .line 16
    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    move-object v1, p0

    .line 20
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final q(Z)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->q(Z)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lׅ/ae;->q:Lׅ/be;

    .line 7
    .line 8
    iget-object v0, p1, Lׅ/be;->o0:Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    const v2, 0x7f0d0161

    .line 15
    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    move-object v1, p0

    .line 19
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final r(Z)V
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/ae;->q:Lׅ/be;

    .line 4
    .line 5
    iget v0, p1, Lׅ/be;->n0:I

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p1, Lׅ/be;->h0:Lcom/maxmpz/widget/MsgBus;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    const v3, 0x7f0d017f

    .line 17
    .line 18
    .line 19
    invoke-interface {p1, v3, v0, v1, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method
