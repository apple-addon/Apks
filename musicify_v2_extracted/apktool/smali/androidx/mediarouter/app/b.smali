.class public Landroidx/mediarouter/app/b;
.super Lx2/b;
.source "MusicApp"


# static fields
.field private static final TAG:Ljava/lang/String; = "MRActionProvider"


# instance fields
.field private mButton:Landroidx/mediarouter/app/c;

.field private mDialogFactory:Landroidx/mediarouter/app/m;

.field private final mRouter:LN4/m;

.field private mSelector:LN4/l;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lx2/b;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, LN4/l;->c:LN4/l;

    .line 5
    .line 6
    iput-object v0, p0, Landroidx/mediarouter/app/b;->mSelector:LN4/l;

    .line 7
    .line 8
    invoke-static {}, Landroidx/mediarouter/app/m;->getDefault()Landroidx/mediarouter/app/m;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Landroidx/mediarouter/app/b;->mDialogFactory:Landroidx/mediarouter/app/m;

    .line 13
    .line 14
    invoke-static {p1}, LN4/m;->d(Landroid/content/Context;)LN4/m;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Landroidx/mediarouter/app/b;->mRouter:LN4/m;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public enableDynamicGroup()V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/mediarouter/app/b;->mRouter:LN4/m;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LN4/m;->b()V

    .line 7
    .line 8
    .line 9
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v0, v0, LN4/a;->v:LN4/q;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    new-instance v0, LN4/q$a;

    .line 18
    .line 19
    invoke-direct {v0}, LN4/q$a;-><init>()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v1, LN4/q$a;

    .line 24
    .line 25
    invoke-direct {v1, v0}, LN4/q$a;-><init>(LN4/q;)V

    .line 26
    .line 27
    .line 28
    move-object v0, v1

    .line 29
    :goto_0
    const/4 v1, 0x2

    .line 30
    iput v1, v0, LN4/q$a;->a:I

    .line 31
    .line 32
    iget-object p0, p0, Landroidx/mediarouter/app/b;->mRouter:LN4/m;

    .line 33
    .line 34
    new-instance v1, LN4/q;

    .line 35
    .line 36
    invoke-direct {v1, v0}, LN4/q;-><init>(LN4/q$a;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    invoke-static {v1}, LN4/m;->l(LN4/q;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public getDialogFactory()Landroidx/mediarouter/app/m;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/b;->mDialogFactory:Landroidx/mediarouter/app/m;

    .line 2
    .line 3
    return-object p0
.end method

.method public getMediaRouteButton()Landroidx/mediarouter/app/c;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/b;->mButton:Landroidx/mediarouter/app/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRouteSelector()LN4/l;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/b;->mSelector:LN4/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public onCreateActionView()Landroid/view/View;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/mediarouter/app/b;->onCreateMediaRouteButton()Landroidx/mediarouter/app/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Landroidx/mediarouter/app/b;->mButton:Landroidx/mediarouter/app/c;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {v0, v1}, Landroidx/mediarouter/app/c;->setCheatSheetEnabled(Z)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Landroidx/mediarouter/app/b;->mButton:Landroidx/mediarouter/app/c;

    .line 12
    .line 13
    iget-object v1, p0, Landroidx/mediarouter/app/b;->mSelector:LN4/l;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroidx/mediarouter/app/c;->setRouteSelector(LN4/l;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Landroidx/mediarouter/app/b;->mButton:Landroidx/mediarouter/app/c;

    .line 19
    .line 20
    iget-object v1, p0, Landroidx/mediarouter/app/b;->mDialogFactory:Landroidx/mediarouter/app/m;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroidx/mediarouter/app/c;->setDialogFactory(Landroidx/mediarouter/app/m;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Landroidx/mediarouter/app/b;->mButton:Landroidx/mediarouter/app/c;

    .line 26
    .line 27
    new-instance v1, Landroid/view/ViewGroup$LayoutParams;

    .line 28
    .line 29
    const/4 v2, -0x2

    .line 30
    const/4 v3, -0x1

    .line 31
    invoke-direct {v1, v2, v3}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, Landroidx/mediarouter/app/b;->mButton:Landroidx/mediarouter/app/c;

    .line 38
    .line 39
    return-object p0
.end method

.method public onCreateMediaRouteButton()Landroidx/mediarouter/app/c;
    .locals 1

    .line 1
    new-instance v0, Landroidx/mediarouter/app/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Lx2/b;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0}, Landroidx/mediarouter/app/c;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public onPerformDefaultAction()Z
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/b;->mButton:Landroidx/mediarouter/app/c;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/mediarouter/app/c;->showDialog()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public setAlwaysVisible(Z)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method

.method public setDialogFactory(Landroidx/mediarouter/app/m;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/mediarouter/app/b;->mDialogFactory:Landroidx/mediarouter/app/m;

    .line 4
    .line 5
    if-eq v0, p1, :cond_0

    .line 6
    .line 7
    iput-object p1, p0, Landroidx/mediarouter/app/b;->mDialogFactory:Landroidx/mediarouter/app/m;

    .line 8
    .line 9
    iget-object p0, p0, Landroidx/mediarouter/app/b;->mButton:Landroidx/mediarouter/app/c;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/mediarouter/app/c;->setDialogFactory(Landroidx/mediarouter/app/m;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void

    .line 17
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 18
    .line 19
    const-string p1, "factory must not be null"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0
.end method

.method public setRouteSelector(LN4/l;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/mediarouter/app/b;->mSelector:LN4/l;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LN4/l;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iput-object p1, p0, Landroidx/mediarouter/app/b;->mSelector:LN4/l;

    .line 12
    .line 13
    iget-object p0, p0, Landroidx/mediarouter/app/b;->mButton:Landroidx/mediarouter/app/c;

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Landroidx/mediarouter/app/c;->setRouteSelector(LN4/l;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void

    .line 21
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 22
    .line 23
    const-string p1, "selector must not be null"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0
.end method
