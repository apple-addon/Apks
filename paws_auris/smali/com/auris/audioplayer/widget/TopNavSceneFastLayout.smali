.class public final Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;
.super Lcom/auris/widget/base/SceneFastLayout;
.source "_"

# interfaces
.implements Lׅ/vm0;
.implements Lׅ/mv;


# instance fields
.field public final v:Lׅ/i22;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/auris/widget/base/SceneFastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    .line 4
    .line 5
    new-instance v0, Lׅ/i22;

    .line 6
    .line 7
    invoke-direct {v0, p1, p2, p0}, Lׅ/i22;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;->v:Lׅ/i22;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final A0(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;->v:Lׅ/i22;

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
    iget-object v0, p0, Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;->v:Lׅ/i22;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e0(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;->v:Lׅ/i22;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;->v:Lׅ/i22;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/j22;->X(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, Lcom/auris/widget/base/FastLayout;->n:Landroid/view/WindowInsets;

    .line 8
    .line 9
    const/high16 v0, -0x80000000

    .line 10
    .line 11
    iput v0, p0, Lcom/auris/widget/base/FastLayout;->j:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auris/widget/base/SceneFastLayout;->requestLayout()V

    .line 14
    .line 15
    .line 16
    invoke-super {p0, p1}, Lcom/auris/widget/base/FastLayout;->onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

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
    iget-object v0, p0, Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;->v:Lׅ/i22;

    .line 5
    .line 6
    invoke-virtual {v0}, Lׅ/j22;->x()V

    .line 7
    .line 8
    .line 9
    iget-boolean v1, v0, Lׅ/i22;->i:Z

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/i22;->f()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;->v:Lׅ/i22;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/i22;->d:Lׅ/ix1;

    .line 4
    .line 5
    sget-object v2, Lׅ/ix1;->Н:Lׅ/yx0;

    .line 6
    .line 7
    if-eq v1, v2, :cond_0

    .line 8
    .line 9
    invoke-interface {v1, v0}, Lׅ/ix1;->В(Lcom/auris/widget/StateBus;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-boolean v1, v0, Lׅ/i22;->i:Z

    .line 13
    .line 14
    sget-object v3, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 15
    .line 16
    if-eqz v1, :cond_3

    .line 17
    .line 18
    iget-object v1, v0, Lׅ/i22;->L:Lׅ/ac;

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Lׅ/ac;->х(Lׅ/yb;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    iget-object v1, v0, Lׅ/i22;->a:Lcom/auris/widget/MsgBus;

    .line 26
    .line 27
    invoke-interface {v1, v0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 28
    .line 29
    .line 30
    iget-object v1, v0, Lׅ/i22;->f:Lcom/auris/widget/MsgBus;

    .line 31
    .line 32
    if-eq v1, v3, :cond_2

    .line 33
    .line 34
    invoke-interface {v1, v0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 35
    .line 36
    .line 37
    :cond_2
    iget-object v1, v0, Lׅ/i22;->b:Lcom/auris/widget/MsgBus;

    .line 38
    .line 39
    invoke-interface {v1, v0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 40
    .line 41
    .line 42
    iget-object v1, v0, Lׅ/i22;->g:Lcom/auris/widget/MsgBus;

    .line 43
    .line 44
    invoke-interface {v1, v0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 45
    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    iput-object v1, v0, Lׅ/i22;->o:Lׅ/xu0;

    .line 49
    .line 50
    :cond_3
    iput-object v3, v0, Lׅ/i22;->a:Lcom/auris/widget/MsgBus;

    .line 51
    .line 52
    sget-object v1, Lcom/auris/widget/StateBus;->А:Lׅ/xx0;

    .line 53
    .line 54
    iput-object v1, v0, Lׅ/i22;->e:Lcom/auris/widget/StateBus;

    .line 55
    .line 56
    iput-object v3, v0, Lׅ/i22;->f:Lcom/auris/widget/MsgBus;

    .line 57
    .line 58
    iput-object v2, v0, Lׅ/i22;->d:Lׅ/ix1;

    .line 59
    .line 60
    iput-object v1, v0, Lׅ/i22;->h:Lcom/auris/widget/StateBus;

    .line 61
    .line 62
    iput-object v3, v0, Lׅ/i22;->g:Lcom/auris/widget/MsgBus;

    .line 63
    .line 64
    iput-object v3, v0, Lׅ/i22;->b:Lcom/auris/widget/MsgBus;

    .line 65
    .line 66
    const/4 v1, 0x0

    .line 67
    iput-boolean v1, v0, Lׅ/i22;->i:Z

    .line 68
    .line 69
    invoke-super {p0}, Lcom/auris/widget/base/SceneFastLayout;->onDetachedFromWindow()V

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
    iget-object v0, p0, Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;->v:Lׅ/i22;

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
    iget-object v0, p0, Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;->v:Lׅ/i22;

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
    iget-object v0, p0, Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;->v:Lׅ/i22;

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/i22;->K()V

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

.method public final t(Lcom/auris/widget/base/LoadableBehavior;III)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/TopNavSceneFastLayout;->v:Lׅ/i22;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lׅ/i22;->t(Lcom/auris/widget/base/LoadableBehavior;III)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
