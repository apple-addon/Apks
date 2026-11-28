.class public final Lׅ/nt;
.super Lׅ/ba2;
.source "_"


# instance fields
.field public final synthetic A:Lcom/maxmpz/widget/base/DialogBehavior;


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/base/DialogBehavior;Landroid/view/Window$Callback;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/nt;->A:Lcom/maxmpz/widget/base/DialogBehavior;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lׅ/ba2;-><init>(Landroid/view/Window$Callback;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_4

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v2, 0x4

    .line 13
    if-ne v0, v2, :cond_4

    .line 14
    .line 15
    iget-object p1, p0, Lׅ/nt;->A:Lcom/maxmpz/widget/base/DialogBehavior;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    sget-boolean v0, Lׅ/zb;->Р:Z

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 25
    .line 26
    const/16 v2, 0x21

    .line 27
    .line 28
    if-lt v0, v2, :cond_0

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_0
    iget-boolean v0, p1, Lׅ/zb;->K:Z

    .line 32
    .line 33
    if-eqz v0, :cond_3

    .line 34
    .line 35
    iget-object p1, p1, Lׅ/zb;->y:Lׅ/zl0;

    .line 36
    .line 37
    iget v0, p1, Lׅ/bx;->A:I

    .line 38
    .line 39
    add-int/lit8 v0, v0, -0x1

    .line 40
    .line 41
    :goto_0
    const/4 v2, -0x1

    .line 42
    if-ge v2, v0, :cond_2

    .line 43
    .line 44
    iget-object v2, p1, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v2, [Lׅ/xb;

    .line 47
    .line 48
    aget-object v2, v2, v0

    .line 49
    .line 50
    if-eqz v2, :cond_1

    .line 51
    .line 52
    invoke-interface {v2}, Lׅ/xb;->s0()Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    add-int/lit8 v0, v0, -0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    :goto_1
    invoke-virtual {p1}, Lׅ/zl0;->y()V

    .line 63
    .line 64
    .line 65
    :cond_3
    :goto_2
    return v1

    .line 66
    :cond_4
    iget-object v0, p0, Lׅ/ba2;->B:Landroid/view/Window$Callback;

    .line 67
    .line 68
    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    return p1
.end method

.method public final onDetachedFromWindow()V
    .locals 3

    .line 1
    sget v0, Lcom/maxmpz/widget/base/DialogBehavior;->r:I

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/nt;->A:Lcom/maxmpz/widget/base/DialogBehavior;

    .line 4
    .line 5
    iget-object v1, v0, Lcom/maxmpz/widget/base/DialogBehavior;->a:Landroid/os/Handler;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v1, v0, Lcom/maxmpz/widget/base/DialogBehavior;->p:Lׅ/gm;

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v1}, Lׅ/m0;->B()V

    .line 18
    .line 19
    .line 20
    :cond_1
    iget-object v1, v0, Lׅ/zb;->B:Landroid/app/Activity;

    .line 21
    .line 22
    invoke-static {v1}, Lׅ/l2;->В(Landroid/content/Context;)Lׅ/l2;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    invoke-virtual {v1}, Lׅ/l2;->А()V

    .line 29
    .line 30
    .line 31
    :cond_2
    invoke-virtual {v0, v0}, Lׅ/zb;->х(Lׅ/xb;)V

    .line 32
    .line 33
    .line 34
    invoke-super {p0}, Lׅ/ba2;->onDetachedFromWindow()V

    .line 35
    .line 36
    .line 37
    return-void
.end method
