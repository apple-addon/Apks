.class public Lcom/auris/widget/player/SelectionMenuLayout;
.super Lcom/auris/widget/base/FastLayout;
.source "_"


# instance fields
.field public final t:Lcom/auris/widget/player/SelectionMenuBehavior;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1, v1}, Lcom/auris/widget/player/SelectionMenuLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/auris/widget/player/SelectionMenuLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 7

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auris/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 4
    new-instance v0, Lcom/auris/widget/player/SelectionMenuBehavior;

    const/4 v6, 0x0

    move-object v5, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    invoke-direct/range {v0 .. v6}, Lcom/auris/widget/player/SelectionMenuBehavior;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;Z)V

    iput-object v0, v5, Lcom/auris/widget/player/SelectionMenuLayout;->t:Lcom/auris/widget/player/SelectionMenuBehavior;

    return-void
.end method


# virtual methods
.method public final dispatchUnhandledMove(Landroid/view/View;I)Z
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auris/widget/player/SelectionMenuLayout;->t:Lcom/auris/widget/player/SelectionMenuBehavior;

    .line 2
    .line 3
    iget p2, p1, Lcom/auris/widget/player/SelectionMenuBehavior;->X:I

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-ne p2, v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/auris/widget/player/SelectionMenuBehavior;->B()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method public final focusSearch(Landroid/view/View;I)Landroid/view/View;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/SelectionMenuLayout;->t:Lcom/auris/widget/player/SelectionMenuBehavior;

    .line 2
    .line 3
    iget v1, v0, Lcom/auris/widget/player/SelectionMenuBehavior;->X:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v1, v2, :cond_0

    .line 7
    .line 8
    iget-object v0, v0, Lcom/auris/widget/player/SelectionMenuBehavior;->K:Lcom/auris/widget/base/FastLayout;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const v1, 0x7f0d015d

    .line 15
    .line 16
    .line 17
    invoke-static {v0, v1}, Lcom/auris/widget/StateBusHelper;->fromContextMainTh(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const v1, 0x7f0d03b7

    .line 24
    .line 25
    .line 26
    invoke-interface {v0, v1}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    invoke-static {}, Landroid/view/FocusFinder;->getInstance()Landroid/view/FocusFinder;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0, p0, p1, p2}, Landroid/view/FocusFinder;->findNextFocus(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {p0, p1}, Lcom/auris/utils/AUtils;->А(Lcom/auris/widget/base/FastLayout;Landroid/view/View;)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    return-object p1

    .line 45
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->focusSearch(Landroid/view/View;I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    return-object p1
.end method

.method public final onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/player/SelectionMenuLayout;->t:Lcom/auris/widget/player/SelectionMenuBehavior;

    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/auris/widget/player/SelectionMenuBehavior;->onViewAttachedToWindow(Landroid/view/View;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/SelectionMenuLayout;->t:Lcom/auris/widget/player/SelectionMenuBehavior;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/auris/widget/player/SelectionMenuBehavior;->onViewDetachedFromWindow(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lcom/auris/widget/base/FastLayout;->onDetachedFromWindow()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
