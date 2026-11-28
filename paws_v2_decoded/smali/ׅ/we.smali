.class public final synthetic Lׅ/we;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final synthetic A:Lcom/maxmpz/widget/MsgBusSubscriber;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/widget/MsgBusSubscriber;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/we;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/we;->A:Lcom/maxmpz/widget/MsgBusSubscriber;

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
    .locals 3

    .line 1
    iget v0, p0, Lׅ/we;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/we;->A:Lcom/maxmpz/widget/MsgBusSubscriber;

    .line 7
    .line 8
    check-cast p1, Lׅ/y82;

    .line 9
    .line 10
    iget-object p1, p1, Lׅ/y82;->x:Lׅ/v8;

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
    :goto_0
    const/4 p1, 0x0

    .line 23
    return p1

    .line 24
    :pswitch_0
    iget-object v0, p0, Lׅ/we;->A:Lcom/maxmpz/widget/MsgBusSubscriber;

    .line 25
    .line 26
    check-cast v0, Lׅ/o51;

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
    iget-object v1, v0, Lׅ/o51;->i:Lׅ/h80;

    .line 38
    .line 39
    invoke-virtual {v1, p1, p2}, Lׅ/h80;->В(Landroid/view/View;Landroid/view/MotionEvent;)Z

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
    invoke-virtual {v0, p1}, Lׅ/o51;->B(Z)V

    .line 47
    .line 48
    .line 49
    :cond_0
    const/4 p1, 0x0

    .line 50
    return p1

    .line 51
    :pswitch_1
    iget-object v0, p0, Lׅ/we;->A:Lcom/maxmpz/widget/MsgBusSubscriber;

    .line 52
    .line 53
    check-cast v0, Lׅ/ze;

    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1}, Landroid/view/View;->getX()F

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    invoke-virtual {p1}, Landroid/view/View;->getY()F

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    invoke-virtual {p2, v1, v2}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, p2}, Lׅ/ze;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1}, Landroid/view/View;->getX()F

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    neg-float v0, v0

    .line 77
    invoke-virtual {p1}, Landroid/view/View;->getY()F

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    neg-float p1, p1

    .line 82
    invoke-virtual {p2, v0, p1}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    nop

    .line 87
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
