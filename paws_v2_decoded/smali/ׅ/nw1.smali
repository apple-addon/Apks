.class public final Lׅ/nw1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/ss0;


# instance fields
.field public A:Z

.field public B:Ljava/lang/Object;

.field public H:Z

.field public K:Ljava/lang/ref/WeakReference;

.field public X:Landroid/content/Context;

.field public x:Lׅ/b2;

.field public y:Lׅ/g7;

.field public Р:Lׅ/ts0;


# virtual methods
.method public final A(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/nw1;->x:Lׅ/b2;

    .line 2
    .line 3
    iput-object p1, v0, Lׅ/b2;->Р:Ljava/lang/CharSequence;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/b2;->В()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final B()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lׅ/nw1;->H:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lׅ/nw1;->H:Z

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/nw1;->y:Lׅ/g7;

    .line 10
    .line 11
    iget-object v2, v1, Lׅ/g7;->A:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v2, Lׅ/p01;

    .line 14
    .line 15
    iget-object v3, v2, Lׅ/p01;->A:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v3, Landroid/view/ActionMode$Callback;

    .line 18
    .line 19
    invoke-virtual {v2, p0}, Lׅ/p01;->y(Lׅ/nw1;)Lׅ/ky1;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-interface {v3, v2}, Landroid/view/ActionMode$Callback;->onDestroyActionMode(Landroid/view/ActionMode;)V

    .line 24
    .line 25
    .line 26
    iget-object v2, v1, Lׅ/g7;->X:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v2, Lׅ/u6;

    .line 29
    .line 30
    iget-object v3, v2, Lׅ/u6;->p:Landroid/widget/PopupWindow;

    .line 31
    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    iget-object v3, v2, Lׅ/u6;->K:Landroid/view/Window;

    .line 35
    .line 36
    invoke-virtual {v3}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    iget-object v4, v2, Lׅ/u6;->О:Lׅ/h6;

    .line 41
    .line 42
    invoke-virtual {v3, v4}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 43
    .line 44
    .line 45
    :cond_1
    iget-object v3, v2, Lׅ/u6;->р:Lׅ/b2;

    .line 46
    .line 47
    if-eqz v3, :cond_3

    .line 48
    .line 49
    iget-object v3, v2, Lׅ/u6;->O:Lׅ/e82;

    .line 50
    .line 51
    if-eqz v3, :cond_2

    .line 52
    .line 53
    invoke-virtual {v3}, Lׅ/e82;->B()V

    .line 54
    .line 55
    .line 56
    :cond_2
    iget-object v3, v2, Lׅ/u6;->р:Lׅ/b2;

    .line 57
    .line 58
    invoke-static {v3}, Lׅ/j72;->В(Landroid/view/View;)Lׅ/e82;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    const/4 v4, 0x0

    .line 63
    invoke-virtual {v3, v4}, Lׅ/e82;->В(F)V

    .line 64
    .line 65
    .line 66
    iput-object v3, v2, Lׅ/u6;->O:Lׅ/e82;

    .line 67
    .line 68
    new-instance v4, Lׅ/j6;

    .line 69
    .line 70
    invoke-direct {v4, v0, v1}, Lׅ/j6;-><init>(ILjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v3, v4}, Lׅ/e82;->А(Lׅ/my1;)V

    .line 74
    .line 75
    .line 76
    :cond_3
    iget-object v0, v2, Lׅ/u6;->C:Landroid/view/ViewGroup;

    .line 77
    .line 78
    sget-object v1, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 79
    .line 80
    invoke-static {v0}, Lׅ/y62;->А(Landroid/view/View;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2}, Lׅ/u6;->O()V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public final А()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/nw1;->y:Lׅ/g7;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/nw1;->Р:Lׅ/ts0;

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/g7;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Lׅ/u6;

    .line 8
    .line 9
    iget-object v2, v2, Lׅ/u6;->C:Landroid/view/ViewGroup;

    .line 10
    .line 11
    sget-object v3, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 12
    .line 13
    invoke-static {v2}, Lׅ/y62;->А(Landroid/view/View;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, v0, Lׅ/g7;->A:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Lׅ/p01;

    .line 19
    .line 20
    iget-object v2, v0, Lׅ/p01;->A:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v2, Landroid/view/ActionMode$Callback;

    .line 23
    .line 24
    invoke-virtual {v0, p0}, Lׅ/p01;->y(Lׅ/nw1;)Lׅ/ky1;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    iget-object v4, v0, Lׅ/p01;->y:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v4, Lׅ/wu1;

    .line 31
    .line 32
    invoke-virtual {v4, v1}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    check-cast v5, Landroid/view/Menu;

    .line 37
    .line 38
    if-nez v5, :cond_0

    .line 39
    .line 40
    new-instance v5, Lׅ/gt0;

    .line 41
    .line 42
    iget-object v0, v0, Lׅ/p01;->X:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Landroid/content/Context;

    .line 45
    .line 46
    invoke-direct {v5, v0, v1}, Lׅ/gt0;-><init>(Landroid/content/Context;Lׅ/ts0;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v4, v1, v5}, Lׅ/wu1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    :cond_0
    invoke-interface {v2, v3, v5}, Landroid/view/ActionMode$Callback;->onPrepareActionMode(Landroid/view/ActionMode;Landroid/view/Menu;)Z

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final В(Lׅ/ts0;Landroid/view/MenuItem;)Z
    .locals 3

    .line 1
    iget-object p1, p0, Lׅ/nw1;->y:Lׅ/g7;

    .line 2
    .line 3
    iget-object p1, p1, Lׅ/g7;->A:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p1, Lׅ/p01;

    .line 6
    .line 7
    iget-object v0, p1, Lׅ/p01;->A:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Landroid/view/ActionMode$Callback;

    .line 10
    .line 11
    invoke-virtual {p1, p0}, Lׅ/p01;->y(Lׅ/nw1;)Lׅ/ky1;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, Lׅ/ct0;

    .line 16
    .line 17
    iget-object p1, p1, Lׅ/p01;->X:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p1, Landroid/content/Context;

    .line 20
    .line 21
    check-cast p2, Lׅ/ys0;

    .line 22
    .line 23
    invoke-direct {v2, p1, p2}, Lׅ/ct0;-><init>(Landroid/content/Context;Lׅ/ys0;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v0, v1, v2}, Landroid/view/ActionMode$Callback;->onActionItemClicked(Landroid/view/ActionMode;Landroid/view/MenuItem;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    return p1
.end method

.method public final х(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/nw1;->x:Lׅ/b2;

    .line 2
    .line 3
    iput-object p1, v0, Lׅ/b2;->H:Ljava/lang/CharSequence;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/b2;->В()V

    .line 6
    .line 7
    .line 8
    invoke-static {v0, p1}, Lׅ/j72;->O(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
