.class public Lcom/maxmpz/widget/base/MenuPlaceholderLayout;
.super Lcom/maxmpz/widget/base/SceneFastLayout;
.source "_"

# interfaces
.implements Lׅ/n51;
.implements Lׅ/rl;


# instance fields
.field public final v:Lׅ/o51;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 6

    .line 1
    invoke-direct {p0, p1}, Lcom/maxmpz/widget/base/SceneFastLayout;-><init>(Landroid/content/Context;)V

    .line 2
    new-instance v0, Lׅ/o51;

    const/4 v3, 0x0

    const/4 v4, 0x0

    move v5, v4

    move-object v2, p0

    move-object v1, p1

    invoke-direct/range {v0 .. v5}, Lׅ/o51;-><init>(Landroid/content/Context;Lcom/maxmpz/widget/base/MenuPlaceholderLayout;Landroid/util/AttributeSet;II)V

    iput-object v0, v2, Lcom/maxmpz/widget/base/MenuPlaceholderLayout;->v:Lׅ/o51;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 6

    .line 3
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/widget/base/SceneFastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    new-instance v0, Lׅ/o51;

    const/4 v4, 0x0

    move v5, v4

    move-object v2, p0

    move-object v1, p1

    move-object v3, p2

    invoke-direct/range {v0 .. v5}, Lׅ/o51;-><init>(Landroid/content/Context;Lcom/maxmpz/widget/base/MenuPlaceholderLayout;Landroid/util/AttributeSet;II)V

    iput-object v0, v2, Lcom/maxmpz/widget/base/MenuPlaceholderLayout;->v:Lׅ/o51;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 6

    .line 5
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/SceneFastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 6
    new-instance v0, Lׅ/o51;

    move-object v2, p0

    move-object v1, p1

    move-object v3, p2

    move v4, p3

    move v5, p4

    invoke-direct/range {v0 .. v5}, Lׅ/o51;-><init>(Landroid/content/Context;Lcom/maxmpz/widget/base/MenuPlaceholderLayout;Landroid/util/AttributeSet;II)V

    iput-object v0, v2, Lcom/maxmpz/widget/base/MenuPlaceholderLayout;->v:Lׅ/o51;

    return-void
.end method


# virtual methods
.method public final J0(Landroid/view/View;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/MenuPlaceholderLayout;->v:Lׅ/o51;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/o51;->J0(Landroid/view/View;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final dispatchUnhandledMove(Landroid/view/View;I)Z
    .locals 6

    .line 1
    iget-object v1, p0, Lcom/maxmpz/widget/base/MenuPlaceholderLayout;->v:Lׅ/o51;

    .line 2
    .line 3
    iget p1, v1, Lׅ/o51;->B:I

    .line 4
    .line 5
    const/4 p2, 0x2

    .line 6
    if-eq p1, p2, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    return p1

    .line 10
    :cond_0
    iget-object p1, v1, Lׅ/o51;->A:Landroid/content/Context;

    .line 11
    .line 12
    const p2, 0x7f0d015d

    .line 13
    .line 14
    .line 15
    invoke-static {p1, p2}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainTh(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    const p2, 0x7f0d0087

    .line 22
    .line 23
    .line 24
    invoke-interface {p1, p2}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    const p2, 0x7f0d0148

    .line 29
    .line 30
    .line 31
    if-ne p1, p2, :cond_1

    .line 32
    .line 33
    iget-object v0, v1, Lׅ/o51;->c:Lcom/maxmpz/widget/MsgBus;

    .line 34
    .line 35
    const/4 v4, 0x0

    .line 36
    const/4 v5, 0x0

    .line 37
    const v2, 0x7f0d03ba

    .line 38
    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    const/4 p1, 0x1

    .line 45
    return p1
.end method

.method public final focusSearch(I)Landroid/view/View;
    .locals 2

    .line 1
    invoke-static {}, Landroid/view/FocusFinder;->getInstance()Landroid/view/FocusFinder;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, p0, v1, p1}, Landroid/view/FocusFinder;->findNextFocus(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;

    move-result-object p1

    .line 2
    invoke-static {p0, p1}, Lcom/maxmpz/utils/AUtils;->А(Lcom/maxmpz/widget/base/FastLayout;Landroid/view/View;)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public final focusSearch(Landroid/view/View;I)Landroid/view/View;
    .locals 1

    .line 3
    invoke-static {}, Landroid/view/FocusFinder;->getInstance()Landroid/view/FocusFinder;

    move-result-object v0

    invoke-virtual {v0, p0, p1, p2}, Landroid/view/FocusFinder;->findNextFocus(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;

    move-result-object p1

    .line 4
    invoke-static {p0, p1}, Lcom/maxmpz/utils/AUtils;->А(Lcom/maxmpz/widget/base/FastLayout;Landroid/view/View;)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public final l(Landroid/view/View;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/MenuPlaceholderLayout;->v:Lׅ/o51;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/o51;->l(Landroid/view/View;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/MenuPlaceholderLayout;->v:Lׅ/o51;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/o51;->i:Lׅ/h80;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lׅ/h80;->B(Landroid/view/WindowInsets;)V

    .line 6
    .line 7
    .line 8
    invoke-super {p0, p1}, Lcom/maxmpz/widget/base/FastLayout;->onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final onAttachedToWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/base/MenuPlaceholderLayout;->v:Lׅ/o51;

    .line 5
    .line 6
    iget-object v1, v0, Lׅ/o51;->X:Lcom/maxmpz/widget/base/MenuPlaceholderLayout;

    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const v2, 0x7f0d015d

    .line 13
    .line 14
    .line 15
    invoke-static {v1, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iput-object v1, v0, Lׅ/o51;->c:Lcom/maxmpz/widget/MsgBus;

    .line 20
    .line 21
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/MenuPlaceholderLayout;->v:Lׅ/o51;

    .line 2
    .line 3
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 4
    .line 5
    iput-object v1, v0, Lׅ/o51;->c:Lcom/maxmpz/widget/MsgBus;

    .line 6
    .line 7
    invoke-super {p0}, Lcom/maxmpz/widget/base/SceneFastLayout;->onDetachedFromWindow()V

    .line 8
    .line 9
    .line 10
    return-void
.end method
