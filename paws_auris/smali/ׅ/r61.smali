.class public final synthetic Lׅ/r61;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final synthetic A:Lcom/auris/widget/MsgBusSubscriber;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/auris/widget/MsgBusSubscriber;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/r61;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/r61;->A:Lcom/auris/widget/MsgBusSubscriber;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    iget v0, p0, Lׅ/r61;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/r61;->A:Lcom/auris/widget/MsgBusSubscriber;

    .line 7
    .line 8
    check-cast p1, Lׅ/j92;

    .line 9
    .line 10
    iget-object p1, p1, Lׅ/j92;->x:Lׅ/x8;

    .line 11
    .line 12
    const/4 p2, 0x1

    .line 13
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 14
    .line 15
    .line 16
    const/16 v0, 0xbb8

    .line 17
    .line 18
    int-to-long v0, v0

    .line 19
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    return p1

    .line 24
    :pswitch_0
    iget-object v0, p0, Lׅ/r61;->A:Lcom/auris/widget/MsgBusSubscriber;

    .line 25
    .line 26
    check-cast v0, Lׅ/t61;

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_0

    .line 36
    .line 37
    iget-object v1, v0, Lׅ/t61;->i:Lׅ/r90;

    .line 38
    .line 39
    invoke-virtual {v1, p1, p2}, Lׅ/r90;->В(Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-nez p1, :cond_0

    .line 44
    .line 45
    const/4 p1, 0x1

    .line 46
    invoke-virtual {v0, p1}, Lׅ/t61;->B(Z)V

    .line 47
    .line 48
    .line 49
    :cond_0
    const/4 p1, 0x0

    .line 50
    return p1

    .line 51
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
