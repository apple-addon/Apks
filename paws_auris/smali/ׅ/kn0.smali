.class public final Lׅ/kn0;
.super Lׅ/ma2;
.source "_"


# instance fields
.field public final A:Landroid/view/Window$Callback;

.field public final synthetic X:Lׅ/ln0;


# direct methods
.method public constructor <init>(Lׅ/ln0;Landroid/view/Window$Callback;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/kn0;->X:Lׅ/ln0;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lׅ/ma2;-><init>(Landroid/view/Window$Callback;)V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lׅ/kn0;->A:Landroid/view/Window$Callback;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/kn0;->X:Lׅ/ln0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/ln0;->P:Lׅ/x8;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 13
    .line 14
    .line 15
    const-wide/16 v3, 0x1388

    .line 16
    .line 17
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 18
    .line 19
    .line 20
    iget-boolean v1, v0, Lׅ/ln0;->K:Z

    .line 21
    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Lׅ/ln0;->А(Z)V

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-object v0, p0, Lׅ/ma2;->B:Landroid/view/Window$Callback;

    .line 28
    .line 29
    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    return p1
.end method

.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/kn0;->X:Lׅ/ln0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/ln0;->P:Lׅ/x8;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 7
    .line 8
    .line 9
    const-wide/16 v3, 0x1388

    .line 10
    .line 11
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 12
    .line 13
    .line 14
    iget-boolean v1, v0, Lׅ/ln0;->K:Z

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Lׅ/ln0;->А(Z)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lׅ/ma2;->B:Landroid/view/Window$Callback;

    .line 22
    .line 23
    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1
.end method
