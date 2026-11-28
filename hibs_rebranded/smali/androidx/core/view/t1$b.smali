.class public final Landroidx/core/view/t1$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/view/t1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:Landroidx/core/view/t1$f;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    .line 3
    new-instance v0, Landroidx/core/view/t1$e;

    invoke-direct {v0}, Landroidx/core/view/t1$e;-><init>()V

    iput-object v0, p0, Landroidx/core/view/t1$b;->a:Landroidx/core/view/t1$f;

    goto :goto_0

    :cond_0
    const/16 v1, 0x1d

    if-lt v0, v1, :cond_1

    .line 4
    new-instance v0, Landroidx/core/view/t1$d;

    invoke-direct {v0}, Landroidx/core/view/t1$d;-><init>()V

    iput-object v0, p0, Landroidx/core/view/t1$b;->a:Landroidx/core/view/t1$f;

    goto :goto_0

    .line 5
    :cond_1
    new-instance v0, Landroidx/core/view/t1$c;

    invoke-direct {v0}, Landroidx/core/view/t1$c;-><init>()V

    iput-object v0, p0, Landroidx/core/view/t1$b;->a:Landroidx/core/view/t1$f;

    :goto_0
    return-void
.end method

.method public constructor <init>(Landroidx/core/view/t1;)V
    .locals 2
    .param p1    # Landroidx/core/view/t1;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    .line 8
    new-instance v0, Landroidx/core/view/t1$e;

    invoke-direct {v0, p1}, Landroidx/core/view/t1$e;-><init>(Landroidx/core/view/t1;)V

    iput-object v0, p0, Landroidx/core/view/t1$b;->a:Landroidx/core/view/t1$f;

    goto :goto_0

    :cond_0
    const/16 v1, 0x1d

    if-lt v0, v1, :cond_1

    .line 9
    new-instance v0, Landroidx/core/view/t1$d;

    invoke-direct {v0, p1}, Landroidx/core/view/t1$d;-><init>(Landroidx/core/view/t1;)V

    iput-object v0, p0, Landroidx/core/view/t1$b;->a:Landroidx/core/view/t1$f;

    goto :goto_0

    .line 10
    :cond_1
    new-instance v0, Landroidx/core/view/t1$c;

    invoke-direct {v0, p1}, Landroidx/core/view/t1$c;-><init>(Landroidx/core/view/t1;)V

    iput-object v0, p0, Landroidx/core/view/t1$b;->a:Landroidx/core/view/t1$f;

    :goto_0
    return-void
.end method


# virtual methods
.method public a()Landroidx/core/view/t1;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/core/view/t1$b;->a:Landroidx/core/view/t1$f;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/core/view/t1$f;->b()Landroidx/core/view/t1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public b(Landroidx/core/view/z;)Landroidx/core/view/t1$b;
    .locals 1
    .param p1    # Landroidx/core/view/z;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/core/view/t1$b;->a:Landroidx/core/view/t1$f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/t1$f;->c(Landroidx/core/view/z;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public c(ILO/G;)Landroidx/core/view/t1$b;
    .locals 1
    .param p2    # LO/G;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/core/view/t1$b;->a:Landroidx/core/view/t1$f;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/core/view/t1$f;->d(ILO/G;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public d(ILO/G;)Landroidx/core/view/t1$b;
    .locals 1
    .param p2    # LO/G;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/core/view/t1$b;->a:Landroidx/core/view/t1$f;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/core/view/t1$f;->e(ILO/G;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public e(LO/G;)Landroidx/core/view/t1$b;
    .locals 1
    .param p1    # LO/G;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/core/view/t1$b;->a:Landroidx/core/view/t1$f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/t1$f;->f(LO/G;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public f(LO/G;)Landroidx/core/view/t1$b;
    .locals 1
    .param p1    # LO/G;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/core/view/t1$b;->a:Landroidx/core/view/t1$f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/t1$f;->g(LO/G;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public g(LO/G;)Landroidx/core/view/t1$b;
    .locals 1
    .param p1    # LO/G;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/core/view/t1$b;->a:Landroidx/core/view/t1$f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/t1$f;->h(LO/G;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public h(LO/G;)Landroidx/core/view/t1$b;
    .locals 1
    .param p1    # LO/G;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/core/view/t1$b;->a:Landroidx/core/view/t1$f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/t1$f;->i(LO/G;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public i(LO/G;)Landroidx/core/view/t1$b;
    .locals 1
    .param p1    # LO/G;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/core/view/t1$b;->a:Landroidx/core/view/t1$f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/t1$f;->j(LO/G;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public j(IZ)Landroidx/core/view/t1$b;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/core/view/t1$b;->a:Landroidx/core/view/t1$f;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/core/view/t1$f;->k(IZ)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
