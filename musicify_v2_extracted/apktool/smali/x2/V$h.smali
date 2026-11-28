.class public Lx2/V$h;
.super Lx2/V$g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx2/V;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "h"
.end annotation


# instance fields
.field public j:Ln2/b;

.field public k:Ln2/b;

.field public l:Ln2/b;


# direct methods
.method public constructor <init>(Lx2/V;Landroid/view/WindowInsets;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lx2/V$g;-><init>(Lx2/V;Landroid/view/WindowInsets;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lx2/V$h;->j:Ln2/b;

    .line 3
    iput-object p1, p0, Lx2/V$h;->k:Ln2/b;

    .line 4
    iput-object p1, p0, Lx2/V$h;->l:Ln2/b;

    return-void
.end method

.method public constructor <init>(Lx2/V;Lx2/V$h;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1, p2}, Lx2/V$g;-><init>(Lx2/V;Lx2/V$g;)V

    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lx2/V$h;->j:Ln2/b;

    .line 7
    iput-object p1, p0, Lx2/V$h;->k:Ln2/b;

    .line 8
    iput-object p1, p0, Lx2/V$h;->l:Ln2/b;

    return-void
.end method


# virtual methods
.method public i()Ln2/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lx2/V$h;->k:Ln2/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lx2/V$e;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getMandatorySystemGestureInsets()Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Ln2/b;->b(Landroid/graphics/Insets;)Ln2/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lx2/V$h;->k:Ln2/b;

    .line 16
    .line 17
    :cond_0
    iget-object p0, p0, Lx2/V$h;->k:Ln2/b;

    .line 18
    .line 19
    return-object p0
.end method

.method public k()Ln2/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lx2/V$h;->j:Ln2/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lx2/V$e;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getSystemGestureInsets()Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Ln2/b;->b(Landroid/graphics/Insets;)Ln2/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lx2/V$h;->j:Ln2/b;

    .line 16
    .line 17
    :cond_0
    iget-object p0, p0, Lx2/V$h;->j:Ln2/b;

    .line 18
    .line 19
    return-object p0
.end method

.method public m()Ln2/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lx2/V$h;->l:Ln2/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lx2/V$e;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getTappableElementInsets()Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Ln2/b;->b(Landroid/graphics/Insets;)Ln2/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lx2/V$h;->l:Ln2/b;

    .line 16
    .line 17
    :cond_0
    iget-object p0, p0, Lx2/V$h;->l:Ln2/b;

    .line 18
    .line 19
    return-object p0
.end method

.method public n(IIII)Lx2/V;
    .locals 0

    .line 1
    iget-object p0, p0, Lx2/V$e;->c:Landroid/view/WindowInsets;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Landroid/view/WindowInsets;->inset(IIII)Landroid/view/WindowInsets;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-static {p1, p0}, Lx2/V;->h(Landroid/view/View;Landroid/view/WindowInsets;)Lx2/V;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method
