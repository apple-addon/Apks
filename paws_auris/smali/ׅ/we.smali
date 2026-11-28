.class public final Lׅ/we;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/we;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/we;->A:Ljava/lang/Object;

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
    .locals 5

    .line 1
    iget v0, p0, Lׅ/we;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Landroid/widget/Checkable;

    .line 7
    .line 8
    invoke-interface {p1}, Landroid/widget/Checkable;->isChecked()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lׅ/we;->A:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p1, Landroid/view/GestureDetector;

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/view/GestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    :goto_0
    return p1

    .line 25
    :pswitch_0
    iget-object p1, p0, Lׅ/we;->A:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, Landroid/content/Context;

    .line 28
    .line 29
    instance-of p2, p1, Lׅ/du1;

    .line 30
    .line 31
    if-eqz p2, :cond_1

    .line 32
    .line 33
    check-cast p1, Lׅ/du1;

    .line 34
    .line 35
    invoke-interface {p1}, Lׅ/du1;->tryToHideKeyboard()V

    .line 36
    .line 37
    .line 38
    :cond_1
    const/4 p1, 0x0

    .line 39
    return p1

    .line 40
    :pswitch_1
    iget-object p1, p0, Lׅ/we;->A:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Lׅ/cm0;

    .line 43
    .line 44
    iget-object v0, p1, Lׅ/cm0;->С:Lׅ/zl0;

    .line 45
    .line 46
    iget-object v1, p1, Lׅ/cm0;->b:Landroid/os/Handler;

    .line 47
    .line 48
    iget-object p1, p1, Lׅ/cm0;->g:Lׅ/h7;

    .line 49
    .line 50
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    float-to-int v3, v3

    .line 59
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 60
    .line 61
    .line 62
    move-result p2

    .line 63
    float-to-int p2, p2

    .line 64
    if-nez v2, :cond_2

    .line 65
    .line 66
    if-eqz p1, :cond_2

    .line 67
    .line 68
    invoke-virtual {p1}, Landroid/widget/PopupWindow;->isShowing()Z

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-eqz v4, :cond_2

    .line 73
    .line 74
    if-ltz v3, :cond_2

    .line 75
    .line 76
    invoke-virtual {p1}, Landroid/widget/PopupWindow;->getWidth()I

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    if-ge v3, v4, :cond_2

    .line 81
    .line 82
    if-ltz p2, :cond_2

    .line 83
    .line 84
    invoke-virtual {p1}, Landroid/widget/PopupWindow;->getHeight()I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-ge p2, p1, :cond_2

    .line 89
    .line 90
    const-wide/16 p1, 0xfa

    .line 91
    .line 92
    invoke-virtual {v1, v0, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_2
    const/4 p1, 0x1

    .line 97
    if-ne v2, p1, :cond_3

    .line 98
    .line 99
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 100
    .line 101
    .line 102
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 103
    return p1

    .line 104
    :pswitch_2
    iget-object p1, p0, Lׅ/we;->A:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast p1, Lcom/auris/widget/base/DialogBehavior;

    .line 107
    .line 108
    iget-boolean v0, p1, Lcom/auris/widget/base/DialogBehavior;->c:Z

    .line 109
    .line 110
    if-eqz v0, :cond_4

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_4
    iget-object p1, p1, Lcom/auris/widget/base/DialogBehavior;->p:Lׅ/wm;

    .line 114
    .line 115
    if-eqz p1, :cond_5

    .line 116
    .line 117
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    const/4 v1, 0x1

    .line 122
    if-eqz v0, :cond_6

    .line 123
    .line 124
    invoke-virtual {p1, p2}, Lׅ/j0;->х(Landroid/view/MotionEvent;)I

    .line 125
    .line 126
    .line 127
    goto :goto_3

    .line 128
    :cond_5
    :goto_2
    const/4 v1, 0x0

    .line 129
    :cond_6
    :goto_3
    return v1

    .line 130
    :pswitch_3
    invoke-virtual {p1}, Landroid/view/View;->getX()F

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    invoke-virtual {p1}, Landroid/view/View;->getY()F

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    invoke-virtual {p2, v0, v1}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 139
    .line 140
    .line 141
    iget-object v0, p0, Lׅ/we;->A:Ljava/lang/Object;

    .line 142
    .line 143
    check-cast v0, Lׅ/ye;

    .line 144
    .line 145
    invoke-virtual {v0, p2}, Lׅ/ye;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 146
    .line 147
    .line 148
    invoke-virtual {p1}, Landroid/view/View;->getX()F

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    neg-float v0, v0

    .line 153
    invoke-virtual {p1}, Landroid/view/View;->getY()F

    .line 154
    .line 155
    .line 156
    move-result p1

    .line 157
    neg-float p1, p1

    .line 158
    invoke-virtual {p2, v0, p1}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 159
    .line 160
    .line 161
    const/4 p1, 0x0

    .line 162
    return p1

    .line 163
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
