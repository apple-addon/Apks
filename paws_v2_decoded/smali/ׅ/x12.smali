.class public abstract Lׅ/x12;
.super Lcom/maxmpz/widget/base/SceneFastLayout;
.source "_"

# interfaces
.implements Lׅ/cm0;
.implements Lׅ/yt;


# instance fields
.field public final v:Lׅ/v12;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 6

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/SceneFastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 2
    .line 3
    .line 4
    move-object v5, p0

    .line 5
    check-cast v5, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

    .line 6
    .line 7
    new-instance v0, Lׅ/v12;

    .line 8
    .line 9
    move-object v1, p1

    .line 10
    move-object v2, p2

    .line 11
    move v3, p3

    .line 12
    move v4, p4

    .line 13
    invoke-direct/range {v0 .. v5}, Lׅ/v12;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lׅ/x12;->v:Lׅ/v12;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final B0(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/x12;->v:Lׅ/v12;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final c()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/x12;->v:Lׅ/v12;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final f0(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/x12;->v:Lׅ/v12;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/x12;->v:Lׅ/v12;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/w12;->X(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, Lcom/maxmpz/widget/base/FastLayout;->n:Landroid/view/WindowInsets;

    .line 8
    .line 9
    const/high16 v0, -0x80000000

    .line 10
    .line 11
    iput v0, p0, Lcom/maxmpz/widget/base/FastLayout;->j:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/SceneFastLayout;->requestLayout()V

    .line 14
    .line 15
    .line 16
    invoke-super {p0, p1}, Lcom/maxmpz/widget/base/FastLayout;->onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/x12;->v:Lׅ/v12;

    .line 5
    .line 6
    invoke-virtual {v0}, Lׅ/w12;->x()V

    .line 7
    .line 8
    .line 9
    iget-boolean v1, v0, Lׅ/v12;->i:Z

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/v12;->f()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/x12;->v:Lׅ/v12;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/v12;->d:Lׅ/bx1;

    .line 4
    .line 5
    sget-object v2, Lׅ/bx1;->Н:Lׅ/sw0;

    .line 6
    .line 7
    if-eq v1, v2, :cond_0

    .line 8
    .line 9
    invoke-interface {v1, v0}, Lׅ/bx1;->В(Lcom/maxmpz/widget/StateBus;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-boolean v1, v0, Lׅ/v12;->i:Z

    .line 13
    .line 14
    sget-object v3, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 15
    .line 16
    if-eqz v1, :cond_3

    .line 17
    .line 18
    iget-object v1, v0, Lׅ/v12;->L:Lׅ/zb;

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Lׅ/zb;->х(Lׅ/xb;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    iget-object v1, v0, Lׅ/v12;->a:Lcom/maxmpz/widget/MsgBus;

    .line 26
    .line 27
    invoke-interface {v1, v0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 28
    .line 29
    .line 30
    iget-object v1, v0, Lׅ/v12;->f:Lcom/maxmpz/widget/MsgBus;

    .line 31
    .line 32
    if-eq v1, v3, :cond_2

    .line 33
    .line 34
    invoke-interface {v1, v0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 35
    .line 36
    .line 37
    :cond_2
    iget-object v1, v0, Lׅ/v12;->b:Lcom/maxmpz/widget/MsgBus;

    .line 38
    .line 39
    invoke-interface {v1, v0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 40
    .line 41
    .line 42
    iget-object v1, v0, Lׅ/v12;->g:Lcom/maxmpz/widget/MsgBus;

    .line 43
    .line 44
    invoke-interface {v1, v0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 45
    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    iput-object v1, v0, Lׅ/v12;->o:Lׅ/st0;

    .line 49
    .line 50
    :cond_3
    iput-object v3, v0, Lׅ/v12;->a:Lcom/maxmpz/widget/MsgBus;

    .line 51
    .line 52
    sget-object v1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 53
    .line 54
    iput-object v1, v0, Lׅ/v12;->e:Lcom/maxmpz/widget/StateBus;

    .line 55
    .line 56
    iput-object v3, v0, Lׅ/v12;->f:Lcom/maxmpz/widget/MsgBus;

    .line 57
    .line 58
    iput-object v2, v0, Lׅ/v12;->d:Lׅ/bx1;

    .line 59
    .line 60
    iput-object v1, v0, Lׅ/v12;->h:Lcom/maxmpz/widget/StateBus;

    .line 61
    .line 62
    iput-object v3, v0, Lׅ/v12;->g:Lcom/maxmpz/widget/MsgBus;

    .line 63
    .line 64
    iput-object v3, v0, Lׅ/v12;->b:Lcom/maxmpz/widget/MsgBus;

    .line 65
    .line 66
    const/4 v1, 0x0

    .line 67
    iput-boolean v1, v0, Lׅ/v12;->i:Z

    .line 68
    .line 69
    invoke-super {p0}, Lcom/maxmpz/widget/base/SceneFastLayout;->onDetachedFromWindow()V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public final onFinishTemporaryDetach()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onFinishTemporaryDetach()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/x12;->v:Lׅ/v12;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onSaveInstanceState()Landroid/os/Parcelable;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final onStartTemporaryDetach()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onStartTemporaryDetach()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/x12;->v:Lׅ/v12;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final requestDisallowInterceptTouchEvent(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->requestDisallowInterceptTouchEvent(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/x12;->v:Lׅ/v12;

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/v12;->K()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final t(Lcom/maxmpz/widget/base/LoadableBehavior;III)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/x12;->v:Lׅ/v12;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lׅ/v12;->t(Lcom/maxmpz/widget/base/LoadableBehavior;III)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
