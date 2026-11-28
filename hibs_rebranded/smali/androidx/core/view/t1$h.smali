.class public Landroidx/core/view/t1$h;
.super Landroidx/core/view/t1$g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/view/t1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "h"
.end annotation

.annotation build Lf/X;
    value = 0x15
.end annotation


# instance fields
.field public m:LO/G;


# direct methods
.method public constructor <init>(Landroidx/core/view/t1;Landroid/view/WindowInsets;)V
    .locals 0
    .param p1    # Landroidx/core/view/t1;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Landroid/view/WindowInsets;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/core/view/t1$g;-><init>(Landroidx/core/view/t1;Landroid/view/WindowInsets;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Landroidx/core/view/t1$h;->m:LO/G;

    return-void
.end method

.method public constructor <init>(Landroidx/core/view/t1;Landroidx/core/view/t1$h;)V
    .locals 0
    .param p1    # Landroidx/core/view/t1;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Landroidx/core/view/t1$h;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0, p1, p2}, Landroidx/core/view/t1$g;-><init>(Landroidx/core/view/t1;Landroidx/core/view/t1$g;)V

    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Landroidx/core/view/t1$h;->m:LO/G;

    .line 5
    iget-object p1, p2, Landroidx/core/view/t1$h;->m:LO/G;

    iput-object p1, p0, Landroidx/core/view/t1$h;->m:LO/G;

    return-void
.end method


# virtual methods
.method public b()Landroidx/core/view/t1;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/core/view/t1$g;->c:Landroid/view/WindowInsets;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/WindowInsets;->consumeStableInsets()Landroid/view/WindowInsets;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroidx/core/view/t1;->K(Landroid/view/WindowInsets;)Landroidx/core/view/t1;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public c()Landroidx/core/view/t1;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/core/view/t1$g;->c:Landroid/view/WindowInsets;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/WindowInsets;->consumeSystemWindowInsets()Landroid/view/WindowInsets;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroidx/core/view/t1;->K(Landroid/view/WindowInsets;)Landroidx/core/view/t1;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final j()LO/G;
    .locals 4
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/core/view/t1$h;->m:LO/G;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/core/view/t1$g;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getStableInsetLeft()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Landroidx/core/view/t1$g;->c:Landroid/view/WindowInsets;

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/view/WindowInsets;->getStableInsetTop()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget-object v2, p0, Landroidx/core/view/t1$g;->c:Landroid/view/WindowInsets;

    .line 18
    .line 19
    invoke-virtual {v2}, Landroid/view/WindowInsets;->getStableInsetRight()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    iget-object v3, p0, Landroidx/core/view/t1$g;->c:Landroid/view/WindowInsets;

    .line 24
    .line 25
    invoke-virtual {v3}, Landroid/view/WindowInsets;->getStableInsetBottom()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    invoke-static {v0, v1, v2, v3}, LO/G;->d(IIII)LO/G;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Landroidx/core/view/t1$h;->m:LO/G;

    .line 34
    .line 35
    :cond_0
    iget-object v0, p0, Landroidx/core/view/t1$h;->m:LO/G;

    .line 36
    .line 37
    return-object v0
.end method

.method public o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/core/view/t1$g;->c:Landroid/view/WindowInsets;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/WindowInsets;->isConsumed()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public u(LO/G;)V
    .locals 0
    .param p1    # LO/G;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Landroidx/core/view/t1$h;->m:LO/G;

    .line 2
    .line 3
    return-void
.end method
