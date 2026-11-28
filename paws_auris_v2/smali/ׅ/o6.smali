.class public final Lׅ/o6;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/Window$Callback;


# instance fields
.field public A:Z

.field public final B:Landroid/view/Window$Callback;

.field public X:Z

.field public x:Z

.field public final synthetic y:Lׅ/u6;


# direct methods
.method public constructor <init>(Lׅ/u6;Landroid/view/Window$Callback;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/o6;->y:Lׅ/u6;

    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    iput-object p2, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 12
    .line 13
    const-string p2, "Window callback may not be null"

    .line 14
    .line 15
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p1
.end method


# virtual methods
.method public final A(Ljava/util/List;Landroid/view/Menu;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 2
    .line 3
    invoke-static {v0, p1, p2, p3}, Lׅ/z92;->В(Landroid/view/Window$Callback;Ljava/util/List;Landroid/view/Menu;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final B(ILandroid/view/Menu;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Landroid/view/Window$Callback;->onMenuOpened(ILandroid/view/Menu;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/o6;->X:Z

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v1, p1}, Landroid/view/Window$Callback;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    iget-object v0, p0, Lׅ/o6;->y:Lׅ/u6;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lׅ/u6;->y(Landroid/view/KeyEvent;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_2

    .line 19
    .line 20
    invoke-interface {v1, p1}, Landroid/view/Window$Callback;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 p1, 0x0

    .line 28
    return p1

    .line 29
    :cond_2
    :goto_0
    const/4 p1, 0x1

    .line 30
    return p1
.end method

.method public final dispatchKeyShortcutEvent(Landroid/view/KeyEvent;)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->dispatchKeyShortcutEvent(Landroid/view/KeyEvent;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-nez v0, :cond_2

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lׅ/o6;->y:Lׅ/u6;

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/u6;->Р()V

    .line 16
    .line 17
    .line 18
    iget-object v2, v0, Lׅ/u6;->g:Lׅ/t6;

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    invoke-virtual {v0, v2, v3, p1}, Lׅ/u6;->р(Lׅ/t6;ILandroid/view/KeyEvent;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    iget-object p1, v0, Lׅ/u6;->g:Lׅ/t6;

    .line 33
    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    iput-boolean v1, p1, Lׅ/t6;->K:Z

    .line 37
    .line 38
    return v1

    .line 39
    :cond_0
    iget-object v2, v0, Lׅ/u6;->g:Lׅ/t6;

    .line 40
    .line 41
    const/4 v3, 0x0

    .line 42
    if-nez v2, :cond_1

    .line 43
    .line 44
    invoke-virtual {v0, v3}, Lׅ/u6;->H(I)Lׅ/t6;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v0, v2, p1}, Lׅ/u6;->p(Lׅ/t6;Landroid/view/KeyEvent;)Z

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    invoke-virtual {v0, v2, v4, p1}, Lׅ/u6;->р(Lׅ/t6;ILandroid/view/KeyEvent;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    iput-boolean v3, v2, Lׅ/t6;->К:Z

    .line 60
    .line 61
    if-eqz p1, :cond_1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    return v3

    .line 65
    :cond_2
    :goto_0
    return v1
.end method

.method public final dispatchPopulateAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->dispatchPopulateAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final dispatchTrackballEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->dispatchTrackballEvent(Landroid/view/MotionEvent;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final onActionModeFinished(Landroid/view/ActionMode;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->onActionModeFinished(Landroid/view/ActionMode;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onActionModeStarted(Landroid/view/ActionMode;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->onActionModeStarted(Landroid/view/ActionMode;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/view/Window$Callback;->onAttachedToWindow()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onContentChanged()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/o6;->A:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 6
    .line 7
    invoke-interface {v0}, Landroid/view/Window$Callback;->onContentChanged()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final onCreatePanelMenu(ILandroid/view/Menu;)Z
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    instance-of v0, p2, Lׅ/ts0;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 10
    .line 11
    invoke-interface {v0, p1, p2}, Landroid/view/Window$Callback;->onCreatePanelMenu(ILandroid/view/Menu;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public final onCreatePanelView(I)Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->onCreatePanelView(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/view/Window$Callback;->onDetachedFromWindow()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onMenuItemSelected(ILandroid/view/MenuItem;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Landroid/view/Window$Callback;->onMenuItemSelected(ILandroid/view/MenuItem;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final onMenuOpened(ILandroid/view/Menu;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lׅ/o6;->B(ILandroid/view/Menu;)Z

    .line 2
    .line 3
    .line 4
    const/16 p2, 0x6c

    .line 5
    .line 6
    if-ne p1, p2, :cond_0

    .line 7
    .line 8
    iget-object p1, p0, Lׅ/o6;->y:Lׅ/u6;

    .line 9
    .line 10
    invoke-virtual {p1}, Lׅ/u6;->Р()V

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 p1, 0x1

    .line 14
    return p1
.end method

.method public final onPanelClosed(ILandroid/view/Menu;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/o6;->x:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 6
    .line 7
    invoke-interface {v0, p1, p2}, Landroid/view/Window$Callback;->onPanelClosed(ILandroid/view/Menu;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p0, p1, p2}, Lׅ/o6;->А(ILandroid/view/Menu;)V

    .line 12
    .line 13
    .line 14
    const/16 p2, 0x6c

    .line 15
    .line 16
    iget-object v0, p0, Lׅ/o6;->y:Lׅ/u6;

    .line 17
    .line 18
    if-ne p1, p2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Lׅ/u6;->Р()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    if-nez p1, :cond_2

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lׅ/u6;->H(I)Lׅ/t6;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iget-boolean p2, p1, Lׅ/t6;->Н:Z

    .line 31
    .line 32
    if-eqz p2, :cond_2

    .line 33
    .line 34
    const/4 p2, 0x0

    .line 35
    invoke-virtual {v0, p1, p2}, Lׅ/u6;->x(Lׅ/t6;Z)V

    .line 36
    .line 37
    .line 38
    :cond_2
    return-void
.end method

.method public final onPointerCaptureChanged(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lׅ/aa2;->В(Landroid/view/Window$Callback;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z
    .locals 3

    .line 1
    instance-of v0, p3, Lׅ/ts0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lׅ/ts0;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    const/4 v1, 0x0

    .line 11
    if-nez p1, :cond_1

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    return v1

    .line 16
    :cond_1
    if-eqz v0, :cond_2

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    iput-boolean v2, v0, Lׅ/ts0;->b:Z

    .line 20
    .line 21
    :cond_2
    iget-object v2, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 22
    .line 23
    invoke-interface {v2, p1, p2, p3}, Landroid/view/Window$Callback;->onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    iput-boolean v1, v0, Lׅ/ts0;->b:Z

    .line 30
    .line 31
    :cond_3
    return p1
.end method

.method public final onProvideKeyboardShortcuts(Ljava/util/List;Landroid/view/Menu;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/o6;->y:Lׅ/u6;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lׅ/u6;->H(I)Lׅ/t6;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v0, v0, Lׅ/t6;->x:Lׅ/ts0;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1, v0, p3}, Lׅ/o6;->A(Ljava/util/List;Landroid/view/Menu;I)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lׅ/o6;->A(Ljava/util/List;Landroid/view/Menu;I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final onSearchRequested()Z
    .locals 1

    .line 2
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    invoke-interface {v0}, Landroid/view/Window$Callback;->onSearchRequested()Z

    move-result v0

    return v0
.end method

.method public final onSearchRequested(Landroid/view/SearchEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    invoke-static {v0, p1}, Lׅ/y92;->В(Landroid/view/Window$Callback;Landroid/view/SearchEvent;)Z

    move-result p1

    return p1
.end method

.method public final onWindowAttributesChanged(Landroid/view/WindowManager$LayoutParams;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->onWindowAttributesChanged(Landroid/view/WindowManager$LayoutParams;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onWindowFocusChanged(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->onWindowFocusChanged(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onWindowStartingActionMode(Landroid/view/ActionMode$Callback;)Landroid/view/ActionMode;
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x17

    const/4 v2, 0x0

    if-lt v0, v1, :cond_0

    return-object v2

    .line 2
    :cond_0
    iget-object v0, p0, Lׅ/o6;->y:Lׅ/u6;

    .line 3
    iget-boolean v0, v0, Lׅ/u6;->о:Z

    if-eqz v0, :cond_1

    .line 4
    invoke-virtual {p0, p1}, Lׅ/o6;->х(Landroid/view/ActionMode$Callback;)Lׅ/ky1;

    return-object v2

    .line 5
    :cond_1
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->onWindowStartingActionMode(Landroid/view/ActionMode$Callback;)Landroid/view/ActionMode;

    move-result-object p1

    return-object p1
.end method

.method public final onWindowStartingActionMode(Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;
    .locals 1

    .line 6
    iget-object v0, p0, Lׅ/o6;->y:Lׅ/u6;

    .line 7
    iget-boolean v0, v0, Lׅ/u6;->о:Z

    if-eqz v0, :cond_1

    if-eqz p2, :cond_0

    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lׅ/o6;->х(Landroid/view/ActionMode$Callback;)Lׅ/ky1;

    const/4 p1, 0x0

    return-object p1

    .line 9
    :cond_1
    :goto_0
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    invoke-static {v0, p1, p2}, Lׅ/y92;->B(Landroid/view/Window$Callback;Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;

    move-result-object p1

    return-object p1
.end method

.method public final А(ILandroid/view/Menu;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o6;->B:Landroid/view/Window$Callback;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Landroid/view/Window$Callback;->onPanelClosed(ILandroid/view/Menu;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final В(Landroid/view/Window$Callback;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    iput-boolean v0, p0, Lׅ/o6;->A:Z

    .line 4
    .line 5
    invoke-interface {p1}, Landroid/view/Window$Callback;->onContentChanged()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    iput-boolean v1, p0, Lׅ/o6;->A:Z

    .line 9
    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    iput-boolean v1, p0, Lׅ/o6;->A:Z

    .line 13
    .line 14
    throw p1
.end method

.method public final х(Landroid/view/ActionMode$Callback;)Lׅ/ky1;
    .locals 12

    .line 1
    new-instance v0, Lׅ/p01;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/o6;->y:Lׅ/u6;

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/u6;->y:Landroid/content/Context;

    .line 6
    .line 7
    invoke-direct {v0, v2, p1}, Lׅ/p01;-><init>(Landroid/content/Context;Landroid/view/ActionMode$Callback;)V

    .line 8
    .line 9
    .line 10
    new-instance p1, Lׅ/g7;

    .line 11
    .line 12
    invoke-direct {p1, v1, v0}, Lׅ/g7;-><init>(Lׅ/u6;Lׅ/p01;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1}, Lׅ/u6;->Р()V

    .line 16
    .line 17
    .line 18
    iget-object v3, v1, Lׅ/u6;->O:Lׅ/e82;

    .line 19
    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    invoke-virtual {v3}, Lׅ/e82;->B()V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v3, v1, Lׅ/u6;->р:Lׅ/b2;

    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    const/4 v5, -0x2

    .line 29
    const/4 v6, -0x1

    .line 30
    const/4 v7, 0x0

    .line 31
    const/4 v8, 0x1

    .line 32
    if-nez v3, :cond_3

    .line 33
    .line 34
    iget-boolean v3, v1, Lׅ/u6;->d:Z

    .line 35
    .line 36
    if-eqz v3, :cond_2

    .line 37
    .line 38
    new-instance v3, Landroid/util/TypedValue;

    .line 39
    .line 40
    invoke-direct {v3}, Landroid/util/TypedValue;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 44
    .line 45
    .line 46
    move-result-object v9

    .line 47
    const v10, 0x7f010895

    .line 48
    .line 49
    .line 50
    invoke-virtual {v9, v10, v3, v8}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 51
    .line 52
    .line 53
    iget v10, v3, Landroid/util/TypedValue;->resourceId:I

    .line 54
    .line 55
    if-eqz v10, :cond_1

    .line 56
    .line 57
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 58
    .line 59
    .line 60
    move-result-object v10

    .line 61
    invoke-virtual {v10}, Landroid/content/res/Resources;->newTheme()Landroid/content/res/Resources$Theme;

    .line 62
    .line 63
    .line 64
    move-result-object v10

    .line 65
    invoke-virtual {v10, v9}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    .line 66
    .line 67
    .line 68
    iget v9, v3, Landroid/util/TypedValue;->resourceId:I

    .line 69
    .line 70
    invoke-virtual {v10, v9, v8}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 71
    .line 72
    .line 73
    new-instance v9, Lׅ/po;

    .line 74
    .line 75
    invoke-direct {v9, v2, v7}, Lׅ/po;-><init>(Landroid/content/Context;I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v9}, Lׅ/po;->getTheme()Landroid/content/res/Resources$Theme;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-virtual {v2, v10}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    .line 83
    .line 84
    .line 85
    move-object v2, v9

    .line 86
    :cond_1
    new-instance v9, Lׅ/b2;

    .line 87
    .line 88
    invoke-direct {v9, v2}, Lׅ/b2;-><init>(Landroid/content/Context;)V

    .line 89
    .line 90
    .line 91
    iput-object v9, v1, Lׅ/u6;->р:Lׅ/b2;

    .line 92
    .line 93
    new-instance v9, Landroid/widget/PopupWindow;

    .line 94
    .line 95
    const v10, 0x7f0108ab

    .line 96
    .line 97
    .line 98
    invoke-direct {v9, v2, v4, v10}, Landroid/widget/PopupWindow;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 99
    .line 100
    .line 101
    iput-object v9, v1, Lׅ/u6;->p:Landroid/widget/PopupWindow;

    .line 102
    .line 103
    const/4 v10, 0x2

    .line 104
    invoke-static {v9, v10}, Lׅ/s21;->U(Landroid/widget/PopupWindow;I)V

    .line 105
    .line 106
    .line 107
    iget-object v9, v1, Lׅ/u6;->p:Landroid/widget/PopupWindow;

    .line 108
    .line 109
    iget-object v10, v1, Lׅ/u6;->р:Lׅ/b2;

    .line 110
    .line 111
    invoke-virtual {v9, v10}, Landroid/widget/PopupWindow;->setContentView(Landroid/view/View;)V

    .line 112
    .line 113
    .line 114
    iget-object v9, v1, Lׅ/u6;->p:Landroid/widget/PopupWindow;

    .line 115
    .line 116
    invoke-virtual {v9, v6}, Landroid/widget/PopupWindow;->setWidth(I)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v2}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 120
    .line 121
    .line 122
    move-result-object v9

    .line 123
    const v10, 0x7f01088d

    .line 124
    .line 125
    .line 126
    invoke-virtual {v9, v10, v3, v8}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 127
    .line 128
    .line 129
    iget v3, v3, Landroid/util/TypedValue;->data:I

    .line 130
    .line 131
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-static {v3, v2}, Landroid/util/TypedValue;->complexToDimensionPixelSize(ILandroid/util/DisplayMetrics;)I

    .line 140
    .line 141
    .line 142
    move-result v2

    .line 143
    iget-object v3, v1, Lׅ/u6;->р:Lׅ/b2;

    .line 144
    .line 145
    iput v2, v3, Lׅ/b2;->x:I

    .line 146
    .line 147
    iget-object v2, v1, Lׅ/u6;->p:Landroid/widget/PopupWindow;

    .line 148
    .line 149
    invoke-virtual {v2, v5}, Landroid/widget/PopupWindow;->setHeight(I)V

    .line 150
    .line 151
    .line 152
    new-instance v2, Lׅ/h6;

    .line 153
    .line 154
    invoke-direct {v2, v1, v8}, Lׅ/h6;-><init>(Lׅ/u6;I)V

    .line 155
    .line 156
    .line 157
    iput-object v2, v1, Lׅ/u6;->О:Lׅ/h6;

    .line 158
    .line 159
    goto :goto_0

    .line 160
    :cond_2
    iget-object v3, v1, Lׅ/u6;->C:Landroid/view/ViewGroup;

    .line 161
    .line 162
    const v9, 0x7f0d01f4

    .line 163
    .line 164
    .line 165
    invoke-virtual {v3, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    check-cast v3, Landroidx/appcompat/widget/ViewStubCompat;

    .line 170
    .line 171
    if-eqz v3, :cond_3

    .line 172
    .line 173
    invoke-virtual {v1}, Lׅ/u6;->Р()V

    .line 174
    .line 175
    .line 176
    invoke-static {v2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    iput-object v2, v3, Landroidx/appcompat/widget/ViewStubCompat;->y:Landroid/view/LayoutInflater;

    .line 181
    .line 182
    invoke-virtual {v3}, Landroidx/appcompat/widget/ViewStubCompat;->В()Landroid/view/View;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    check-cast v2, Lׅ/b2;

    .line 187
    .line 188
    iput-object v2, v1, Lׅ/u6;->р:Lׅ/b2;

    .line 189
    .line 190
    :cond_3
    :goto_0
    iget-object v2, v1, Lׅ/u6;->р:Lׅ/b2;

    .line 191
    .line 192
    if-eqz v2, :cond_9

    .line 193
    .line 194
    iget-object v2, v1, Lׅ/u6;->O:Lׅ/e82;

    .line 195
    .line 196
    if-eqz v2, :cond_4

    .line 197
    .line 198
    invoke-virtual {v2}, Lׅ/e82;->B()V

    .line 199
    .line 200
    .line 201
    :cond_4
    iget-object v2, v1, Lׅ/u6;->р:Lׅ/b2;

    .line 202
    .line 203
    invoke-virtual {v2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 204
    .line 205
    .line 206
    iput-object v4, v2, Lׅ/b2;->p:Landroid/view/View;

    .line 207
    .line 208
    iput-object v4, v2, Lׅ/b2;->A:Lׅ/f2;

    .line 209
    .line 210
    iget-object v2, v2, Lׅ/b2;->р:Landroid/view/View;

    .line 211
    .line 212
    if-eqz v2, :cond_5

    .line 213
    .line 214
    invoke-virtual {v2, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 215
    .line 216
    .line 217
    :cond_5
    new-instance v2, Lׅ/nw1;

    .line 218
    .line 219
    iget-object v3, v1, Lׅ/u6;->р:Lׅ/b2;

    .line 220
    .line 221
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    iget-object v9, v1, Lׅ/u6;->р:Lׅ/b2;

    .line 226
    .line 227
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 228
    .line 229
    .line 230
    iput-object v3, v2, Lׅ/nw1;->X:Landroid/content/Context;

    .line 231
    .line 232
    iput-object v9, v2, Lׅ/nw1;->x:Lׅ/b2;

    .line 233
    .line 234
    iput-object p1, v2, Lׅ/nw1;->y:Lׅ/g7;

    .line 235
    .line 236
    new-instance p1, Lׅ/ts0;

    .line 237
    .line 238
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 239
    .line 240
    .line 241
    move-result-object v3

    .line 242
    invoke-direct {p1, v3}, Lׅ/ts0;-><init>(Landroid/content/Context;)V

    .line 243
    .line 244
    .line 245
    iput v8, p1, Lׅ/ts0;->p:I

    .line 246
    .line 247
    iput-object p1, v2, Lׅ/nw1;->Р:Lׅ/ts0;

    .line 248
    .line 249
    iput-object v2, p1, Lׅ/ts0;->x:Lׅ/ss0;

    .line 250
    .line 251
    iget-object v3, v0, Lׅ/p01;->A:Ljava/lang/Object;

    .line 252
    .line 253
    check-cast v3, Landroid/view/ActionMode$Callback;

    .line 254
    .line 255
    invoke-virtual {v0, v2}, Lׅ/p01;->y(Lׅ/nw1;)Lׅ/ky1;

    .line 256
    .line 257
    .line 258
    move-result-object v9

    .line 259
    iget-object v10, v0, Lׅ/p01;->y:Ljava/lang/Object;

    .line 260
    .line 261
    check-cast v10, Lׅ/wu1;

    .line 262
    .line 263
    invoke-virtual {v10, p1}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v11

    .line 267
    check-cast v11, Landroid/view/Menu;

    .line 268
    .line 269
    if-nez v11, :cond_6

    .line 270
    .line 271
    new-instance v11, Lׅ/gt0;

    .line 272
    .line 273
    iget-object v0, v0, Lׅ/p01;->X:Ljava/lang/Object;

    .line 274
    .line 275
    check-cast v0, Landroid/content/Context;

    .line 276
    .line 277
    invoke-direct {v11, v0, p1}, Lׅ/gt0;-><init>(Landroid/content/Context;Lׅ/ts0;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v10, p1, v11}, Lׅ/wu1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    :cond_6
    invoke-interface {v3, v9, v11}, Landroid/view/ActionMode$Callback;->onCreateActionMode(Landroid/view/ActionMode;Landroid/view/Menu;)Z

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    if-eqz v0, :cond_9

    .line 288
    .line 289
    invoke-virtual {v2}, Lׅ/nw1;->А()V

    .line 290
    .line 291
    .line 292
    iget-object v0, v1, Lׅ/u6;->р:Lׅ/b2;

    .line 293
    .line 294
    iget-object v1, v0, Lׅ/b2;->P:Landroid/view/View;

    .line 295
    .line 296
    if-eqz v1, :cond_7

    .line 297
    .line 298
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 299
    .line 300
    .line 301
    move-result-object v1

    .line 302
    if-nez v1, :cond_8

    .line 303
    .line 304
    iget-object v1, v0, Lׅ/b2;->P:Landroid/view/View;

    .line 305
    .line 306
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 307
    .line 308
    .line 309
    goto :goto_1

    .line 310
    :cond_7
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 311
    .line 312
    .line 313
    move-result-object v1

    .line 314
    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    iget v3, v0, Lׅ/b2;->c:I

    .line 319
    .line 320
    invoke-virtual {v1, v3, v0, v7}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 321
    .line 322
    .line 323
    move-result-object v1

    .line 324
    iput-object v1, v0, Lׅ/b2;->P:Landroid/view/View;

    .line 325
    .line 326
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 327
    .line 328
    .line 329
    :cond_8
    :goto_1
    iget-object v1, v0, Lׅ/b2;->P:Landroid/view/View;

    .line 330
    .line 331
    const v3, 0x7f0d01db

    .line 332
    .line 333
    .line 334
    invoke-virtual {v1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 335
    .line 336
    .line 337
    move-result-object v1

    .line 338
    iput-object v1, v0, Lׅ/b2;->р:Landroid/view/View;

    .line 339
    .line 340
    new-instance v3, Lׅ/a2;

    .line 341
    .line 342
    invoke-direct {v3, v7, v2}, Lׅ/a2;-><init>(ILjava/lang/Object;)V

    .line 343
    .line 344
    .line 345
    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 346
    .line 347
    .line 348
    new-instance v1, Lׅ/f2;

    .line 349
    .line 350
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 351
    .line 352
    .line 353
    move-result-object v2

    .line 354
    invoke-direct {v1, v2}, Lׅ/f2;-><init>(Landroid/content/Context;)V

    .line 355
    .line 356
    .line 357
    iput-object v1, v0, Lׅ/b2;->A:Lׅ/f2;

    .line 358
    .line 359
    iput-boolean v8, v1, Lׅ/f2;->Р:Z

    .line 360
    .line 361
    iput-boolean v8, v1, Lׅ/f2;->P:Z

    .line 362
    .line 363
    new-instance v1, Landroid/view/ViewGroup$LayoutParams;

    .line 364
    .line 365
    invoke-direct {v1, v5, v6}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 366
    .line 367
    .line 368
    iget-object v1, v0, Lׅ/b2;->A:Lׅ/f2;

    .line 369
    .line 370
    iget-object v2, v0, Lׅ/b2;->B:Landroid/content/Context;

    .line 371
    .line 372
    invoke-virtual {p1, v1, v2}, Lׅ/ts0;->B(Lׅ/et0;Landroid/content/Context;)V

    .line 373
    .line 374
    .line 375
    iget-object p1, v0, Lׅ/b2;->A:Lׅ/f2;

    .line 376
    .line 377
    iget-object v1, p1, Lׅ/f2;->x:Landroid/view/LayoutInflater;

    .line 378
    .line 379
    iget p1, p1, Lׅ/f2;->y:I

    .line 380
    .line 381
    invoke-virtual {v1, p1, v0, v7}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 382
    .line 383
    .line 384
    move-result-object p1

    .line 385
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 386
    .line 387
    .line 388
    new-instance p1, Ljava/lang/ClassCastException;

    .line 389
    .line 390
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 391
    .line 392
    .line 393
    throw p1

    .line 394
    :cond_9
    invoke-virtual {v1}, Lׅ/u6;->O()V

    .line 395
    .line 396
    .line 397
    invoke-virtual {v1}, Lׅ/u6;->O()V

    .line 398
    .line 399
    .line 400
    return-object v4
.end method
