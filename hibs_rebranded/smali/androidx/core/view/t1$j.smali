.class public Landroidx/core/view/t1$j;
.super Landroidx/core/view/t1$i;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/view/t1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "j"
.end annotation

.annotation build Lf/X;
    value = 0x1d
.end annotation


# instance fields
.field public n:LO/G;

.field public o:LO/G;

.field public p:LO/G;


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
    invoke-direct {p0, p1, p2}, Landroidx/core/view/t1$i;-><init>(Landroidx/core/view/t1;Landroid/view/WindowInsets;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Landroidx/core/view/t1$j;->n:LO/G;

    .line 3
    iput-object p1, p0, Landroidx/core/view/t1$j;->o:LO/G;

    .line 4
    iput-object p1, p0, Landroidx/core/view/t1$j;->p:LO/G;

    return-void
.end method

.method public constructor <init>(Landroidx/core/view/t1;Landroidx/core/view/t1$j;)V
    .locals 0
    .param p1    # Landroidx/core/view/t1;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Landroidx/core/view/t1$j;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 5
    invoke-direct {p0, p1, p2}, Landroidx/core/view/t1$i;-><init>(Landroidx/core/view/t1;Landroidx/core/view/t1$i;)V

    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Landroidx/core/view/t1$j;->n:LO/G;

    .line 7
    iput-object p1, p0, Landroidx/core/view/t1$j;->o:LO/G;

    .line 8
    iput-object p1, p0, Landroidx/core/view/t1$j;->p:LO/G;

    return-void
.end method


# virtual methods
.method public i()LO/G;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/core/view/t1$j;->o:LO/G;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/core/view/t1$g;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-static {v0}, Landroidx/core/view/K1;->a(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, LO/G;->g(Landroid/graphics/Insets;)LO/G;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/core/view/t1$j;->o:LO/G;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/core/view/t1$j;->o:LO/G;

    .line 18
    .line 19
    return-object v0
.end method

.method public k()LO/G;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/core/view/t1$j;->n:LO/G;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/core/view/t1$g;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-static {v0}, Landroidx/core/view/L1;->a(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, LO/G;->g(Landroid/graphics/Insets;)LO/G;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/core/view/t1$j;->n:LO/G;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/core/view/t1$j;->n:LO/G;

    .line 18
    .line 19
    return-object v0
.end method

.method public m()LO/G;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/core/view/t1$j;->p:LO/G;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/core/view/t1$g;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-static {v0}, Landroidx/core/view/I1;->a(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, LO/G;->g(Landroid/graphics/Insets;)LO/G;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/core/view/t1$j;->p:LO/G;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/core/view/t1$j;->p:LO/G;

    .line 18
    .line 19
    return-object v0
.end method

.method public n(IIII)Landroidx/core/view/t1;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/core/view/t1$g;->c:Landroid/view/WindowInsets;

    .line 2
    .line 3
    invoke-static {v0, p1, p2, p3, p4}, Landroidx/core/view/J1;->a(Landroid/view/WindowInsets;IIII)Landroid/view/WindowInsets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Landroidx/core/view/t1;->K(Landroid/view/WindowInsets;)Landroidx/core/view/t1;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public u(LO/G;)V
    .locals 0
    .param p1    # LO/G;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    return-void
.end method
