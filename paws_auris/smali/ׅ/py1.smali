.class public final Lׅ/py1;
.super Landroid/view/ActionMode;
.source "_"


# instance fields
.field public final B:Lׅ/lu;

.field public final В:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/lu;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/view/ActionMode;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/py1;->В:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/py1;->B:Lׅ/lu;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final finish()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/py1;->B:Lׅ/lu;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/lu;->X()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getCustomView()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/py1;->B:Lׅ/lu;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/lu;->H:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Ljava/lang/ref/WeakReference;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/view/View;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return-object v0
.end method

.method public final getMenu()Landroid/view/Menu;
    .locals 3

    .line 1
    new-instance v0, Lׅ/ku0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/py1;->B:Lׅ/lu;

    .line 4
    .line 5
    iget-object v1, v1, Lׅ/lu;->Р:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/ot0;

    .line 8
    .line 9
    iget-object v2, p0, Lׅ/py1;->В:Landroid/content/Context;

    .line 10
    .line 11
    invoke-direct {v0, v2, v1}, Lׅ/ku0;-><init>(Landroid/content/Context;Lׅ/ot0;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public final getMenuInflater()Landroid/view/MenuInflater;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/py1;->B:Lׅ/lu;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v1, Lׅ/ty1;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/lu;->y:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lׅ/a2;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-direct {v1, v0}, Lׅ/ty1;-><init>(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    return-object v1
.end method

.method public final getSubtitle()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/py1;->B:Lׅ/lu;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/lu;->y:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lׅ/a2;

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/a2;->P:Ljava/lang/CharSequence;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getTag()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/py1;->B:Lׅ/lu;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/lu;->X:Ljava/lang/Object;

    .line 4
    .line 5
    return-object v0
.end method

.method public final getTitle()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/py1;->B:Lׅ/lu;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/lu;->y:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lׅ/a2;

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/a2;->Р:Ljava/lang/CharSequence;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getTitleOptionalHint()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/py1;->B:Lׅ/lu;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/lu;->B:Z

    .line 4
    .line 5
    return v0
.end method

.method public final invalidate()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/py1;->B:Lׅ/lu;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/lu;->x()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final isTitleOptional()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/py1;->B:Lׅ/lu;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/lu;->y:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lׅ/a2;

    .line 6
    .line 7
    iget-boolean v0, v0, Lׅ/a2;->c:Z

    .line 8
    .line 9
    return v0
.end method

.method public final setCustomView(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/py1;->B:Lׅ/lu;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/lu;->y:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lׅ/a2;

    .line 6
    .line 7
    iget-object v2, v1, Lׅ/a2;->О:Landroid/view/View;

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iput-object p1, v1, Lׅ/a2;->О:Landroid/view/View;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    iget-object v3, v1, Lׅ/a2;->O:Landroid/widget/LinearLayout;

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1, v3}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    iput-object v2, v1, Lׅ/a2;->O:Landroid/widget/LinearLayout;

    .line 27
    .line 28
    :cond_1
    if-eqz p1, :cond_2

    .line 29
    .line 30
    invoke-virtual {v1, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 31
    .line 32
    .line 33
    :cond_2
    invoke-virtual {v1}, Landroid/view/View;->requestLayout()V

    .line 34
    .line 35
    .line 36
    if-eqz p1, :cond_3

    .line 37
    .line 38
    new-instance v2, Ljava/lang/ref/WeakReference;

    .line 39
    .line 40
    invoke-direct {v2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    :cond_3
    iput-object v2, v0, Lׅ/lu;->H:Ljava/lang/Object;

    .line 44
    .line 45
    return-void
.end method

.method public final setSubtitle(I)V
    .locals 2

    .line 2
    iget-object v0, p0, Lׅ/py1;->B:Lׅ/lu;

    .line 3
    iget-object v1, v0, Lׅ/lu;->x:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    .line 4
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lׅ/lu;->К(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final setSubtitle(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/py1;->B:Lׅ/lu;

    invoke-virtual {v0, p1}, Lׅ/lu;->К(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final setTag(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/py1;->B:Lׅ/lu;

    .line 2
    .line 3
    iput-object p1, v0, Lׅ/lu;->X:Ljava/lang/Object;

    .line 4
    .line 5
    return-void
.end method

.method public final setTitle(I)V
    .locals 2

    .line 2
    iget-object v0, p0, Lׅ/py1;->B:Lׅ/lu;

    .line 3
    iget-object v1, v0, Lׅ/lu;->x:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    .line 4
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lׅ/lu;->K(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final setTitle(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/py1;->B:Lׅ/lu;

    invoke-virtual {v0, p1}, Lׅ/lu;->K(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final setTitleOptionalHint(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/py1;->B:Lׅ/lu;

    .line 2
    .line 3
    iput-boolean p1, v0, Lׅ/lu;->B:Z

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/lu;->y:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lׅ/a2;

    .line 8
    .line 9
    iget-boolean v1, v0, Lׅ/a2;->c:Z

    .line 10
    .line 11
    if-eq p1, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 14
    .line 15
    .line 16
    :cond_0
    iput-boolean p1, v0, Lׅ/a2;->c:Z

    .line 17
    .line 18
    return-void
.end method
