.class public final Lׅ/x82;
.super Landroid/app/Dialog;
.source "_"


# instance fields
.field public final synthetic B:Lׅ/y82;


# direct methods
.method public constructor <init>(ILׅ/y82;Lׅ/tv1;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lׅ/x82;->B:Lׅ/y82;

    .line 2
    .line 3
    invoke-direct {p0, p3, p1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->isShowing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 v0, 0x4

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lׅ/x82;->B:Lׅ/y82;

    .line 16
    .line 17
    iget-object p1, p1, Lׅ/y82;->x:Lׅ/v8;

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 21
    .line 22
    .line 23
    int-to-long v1, v1

    .line 24
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 25
    .line 26
    .line 27
    return v0

    .line 28
    :cond_0
    return v1
.end method
