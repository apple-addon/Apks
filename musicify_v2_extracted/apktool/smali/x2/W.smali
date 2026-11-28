.class public final Lx2/W;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx2/W$c;,
        Lx2/W$d;,
        Lx2/W$a;,
        Lx2/W$b;
    }
.end annotation


# instance fields
.field public final a:Lx2/W$a;


# direct methods
.method public constructor <init>(Landroid/view/Window;Landroid/view/View;)V
    .locals 2

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    new-instance v0, Lx2/v;

    invoke-direct {v0, p2}, Lx2/v;-><init>(Landroid/view/View;)V

    .line 9
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x23

    if-lt p2, v1, :cond_0

    .line 10
    new-instance p2, Lx2/W$c;

    .line 11
    invoke-direct {p2, p1, v0}, Lx2/W$a;-><init>(Landroid/view/Window;Lx2/v;)V

    .line 12
    iput-object p2, p0, Lx2/W;->a:Lx2/W$a;

    return-void

    .line 13
    :cond_0
    new-instance p2, Lx2/W$a;

    invoke-direct {p2, p1, v0}, Lx2/W$a;-><init>(Landroid/view/Window;Lx2/v;)V

    iput-object p2, p0, Lx2/W;->a:Lx2/W$a;

    return-void
.end method

.method public constructor <init>(Landroid/view/WindowInsetsController;)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x23

    if-lt v0, v1, :cond_0

    .line 3
    new-instance v0, Lx2/W$c;

    new-instance v1, Lx2/v;

    invoke-direct {v1, p1}, Lx2/v;-><init>(Landroid/view/WindowInsetsController;)V

    .line 4
    invoke-direct {v0, p1, v1}, Lx2/W$a;-><init>(Landroid/view/WindowInsetsController;Lx2/v;)V

    .line 5
    iput-object v0, p0, Lx2/W;->a:Lx2/W$a;

    return-void

    .line 6
    :cond_0
    new-instance v0, Lx2/W$a;

    new-instance v1, Lx2/v;

    invoke-direct {v1, p1}, Lx2/v;-><init>(Landroid/view/WindowInsetsController;)V

    invoke-direct {v0, p1, v1}, Lx2/W$a;-><init>(Landroid/view/WindowInsetsController;Lx2/v;)V

    iput-object v0, p0, Lx2/W;->a:Lx2/W$a;

    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 3

    .line 1
    iget-object p0, p0, Lx2/W;->a:Lx2/W$a;

    .line 2
    .line 3
    iget-object v0, p0, Lx2/W$a;->a:Landroid/view/WindowInsetsController;

    .line 4
    .line 5
    iget-object v1, p0, Lx2/W$a;->c:Landroid/view/Window;

    .line 6
    .line 7
    const/16 v2, 0x10

    .line 8
    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, v2}, Lx2/W$a;->d(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-interface {v0, v2, v2}, Landroid/view/WindowInsetsController;->setSystemBarsAppearance(II)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    if-eqz v1, :cond_2

    .line 21
    .line 22
    invoke-virtual {p0, v2}, Lx2/W$a;->e(I)V

    .line 23
    .line 24
    .line 25
    :cond_2
    const/4 p0, 0x0

    .line 26
    invoke-interface {v0, p0, v2}, Landroid/view/WindowInsetsController;->setSystemBarsAppearance(II)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final b(Z)V
    .locals 4

    .line 1
    iget-object p0, p0, Lx2/W;->a:Lx2/W$a;

    .line 2
    .line 3
    iget-object v0, p0, Lx2/W$a;->a:Landroid/view/WindowInsetsController;

    .line 4
    .line 5
    iget-object v1, p0, Lx2/W$a;->c:Landroid/view/Window;

    .line 6
    .line 7
    const/16 v2, 0x2000

    .line 8
    .line 9
    const/16 v3, 0x8

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, v2}, Lx2/W$a;->d(I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-interface {v0, v3, v3}, Landroid/view/WindowInsetsController;->setSystemBarsAppearance(II)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    if-eqz v1, :cond_2

    .line 23
    .line 24
    invoke-virtual {p0, v2}, Lx2/W$a;->e(I)V

    .line 25
    .line 26
    .line 27
    :cond_2
    const/4 p0, 0x0

    .line 28
    invoke-interface {v0, p0, v3}, Landroid/view/WindowInsetsController;->setSystemBarsAppearance(II)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
