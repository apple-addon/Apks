.class public final Lg0/p;
.super Landroid/view/ActionMode$Callback2;
.source "MusicApp"

# interfaces
.implements Landroid/view/ActionMode$Callback;


# instance fields
.field public final a:Lg0/v;


# direct methods
.method public constructor <init>(Lg0/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/view/ActionMode$Callback2;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg0/p;->a:Lg0/v;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onActionItemClicked(Landroid/view/ActionMode;Landroid/view/MenuItem;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lg0/p;->a:Lg0/v;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return p0
.end method

.method public final onCreateActionMode(Landroid/view/ActionMode;Landroid/view/Menu;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lg0/p;->a:Lg0/v;

    .line 2
    .line 3
    invoke-interface {p0, p2}, Lg0/v;->b(Landroid/view/Menu;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final onDestroyActionMode(Landroid/view/ActionMode;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lg0/p;->a:Lg0/v;

    .line 2
    .line 3
    invoke-interface {p0}, Lg0/v;->onDestroyActionMode()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onGetContentRect(Landroid/view/ActionMode;Landroid/view/View;Landroid/graphics/Rect;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lg0/p;->a:Lg0/v;

    .line 2
    .line 3
    invoke-interface {p0}, Lg0/v;->a()LU0/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget p1, p0, LU0/d;->a:F

    .line 8
    .line 9
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iget p2, p0, LU0/d;->b:F

    .line 14
    .line 15
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    iget v0, p0, LU0/d;->c:F

    .line 20
    .line 21
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iget p0, p0, LU0/d;->d:F

    .line 26
    .line 27
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    invoke-virtual {p3, p1, p2, v0, p0}, Landroid/graphics/Rect;->set(IIII)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final onPrepareActionMode(Landroid/view/ActionMode;Landroid/view/Menu;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lg0/p;->a:Lg0/v;

    .line 2
    .line 3
    invoke-interface {p0, p2}, Lg0/v;->c(Landroid/view/Menu;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
