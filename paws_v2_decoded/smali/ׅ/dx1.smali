.class public final Lׅ/dx1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/bx1;


# instance fields
.field public final synthetic A:Lׅ/bx1;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/bx1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/dx1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/dx1;->A:Lׅ/bx1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final A()Lׅ/bx1;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/dx1;->B:I

    .line 2
    .line 3
    return-object p0
.end method

.method public final B(I)Lcom/maxmpz/widget/StateBus;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/dx1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/dx1;->A:Lׅ/bx1;

    .line 7
    .line 8
    check-cast v0, Lׅ/ex1;

    .line 9
    .line 10
    iget-object v0, v0, Lׅ/ex1;->A:Lׅ/xf0;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lׅ/xf0;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ljava/lang/ref/WeakReference;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lcom/maxmpz/widget/StateBus;

    .line 25
    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    sget-object p1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 30
    .line 31
    :goto_0
    return-object p1

    .line 32
    :pswitch_0
    iget-object v0, p0, Lׅ/dx1;->A:Lׅ/bx1;

    .line 33
    .line 34
    check-cast v0, Lׅ/ex1;

    .line 35
    .line 36
    iget-object v0, v0, Lׅ/ex1;->A:Lׅ/xf0;

    .line 37
    .line 38
    invoke-virtual {v0, p1}, Lׅ/xf0;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Lcom/maxmpz/widget/StateBus;

    .line 43
    .line 44
    if-eqz p1, :cond_1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    sget-object p1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 48
    .line 49
    :goto_1
    return-object p1

    .line 50
    nop

    .line 51
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final А(Lcom/maxmpz/widget/StateBus;)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/dx1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/dx1;->A:Lׅ/bx1;

    .line 7
    .line 8
    check-cast v0, Lׅ/ex1;

    .line 9
    .line 10
    iget-object v0, v0, Lׅ/ex1;->A:Lׅ/xf0;

    .line 11
    .line 12
    invoke-static {p1, v0}, Lׅ/ex1;->X(Lcom/maxmpz/widget/StateBus;Lׅ/xf0;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object v0, p0, Lׅ/dx1;->A:Lׅ/bx1;

    .line 17
    .line 18
    check-cast v0, Lׅ/ex1;

    .line 19
    .line 20
    iget-object v0, v0, Lׅ/ex1;->A:Lׅ/xf0;

    .line 21
    .line 22
    invoke-static {p1, v0}, Lׅ/ex1;->x(Lcom/maxmpz/widget/StateBus;Lׅ/xf0;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    nop

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final В(Lcom/maxmpz/widget/StateBus;)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/dx1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/dx1;->A:Lׅ/bx1;

    .line 7
    .line 8
    check-cast v0, Lׅ/ex1;

    .line 9
    .line 10
    iget-object v0, v0, Lׅ/ex1;->A:Lׅ/xf0;

    .line 11
    .line 12
    invoke-static {p1, v0}, Lׅ/ex1;->у(Lcom/maxmpz/widget/StateBus;Lׅ/xf0;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object v0, p0, Lׅ/dx1;->A:Lׅ/bx1;

    .line 17
    .line 18
    check-cast v0, Lׅ/ex1;

    .line 19
    .line 20
    iget-object v0, v0, Lׅ/ex1;->A:Lׅ/xf0;

    .line 21
    .line 22
    invoke-static {p1, v0}, Lׅ/ex1;->К(Lcom/maxmpz/widget/StateBus;Lׅ/xf0;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    nop

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
