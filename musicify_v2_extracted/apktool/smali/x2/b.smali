.class public abstract Lx2/b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx2/b$b;,
        Lx2/b$a;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "ActionProvider(support)"


# instance fields
.field private final mContext:Landroid/content/Context;

.field private mSubUiVisibilityListener:Lx2/b$a;

.field private mVisibilityListener:Lx2/b$b;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx2/b;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getContext()Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lx2/b;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasSubMenu()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isVisible()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public abstract onCreateActionView()Landroid/view/View;
.end method

.method public onCreateActionView(Landroid/view/MenuItem;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lx2/b;->onCreateActionView()Landroid/view/View;

    move-result-object p0

    return-object p0
.end method

.method public onPerformDefaultAction()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public onPrepareSubMenu(Landroid/view/SubMenu;)V
    .locals 0

    .line 1
    return-void
.end method

.method public overridesItemVisibility()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public refreshVisibility()V
    .locals 1

    .line 1
    iget-object v0, p0, Lx2/b;->mVisibilityListener:Lx2/b$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lx2/b;->overridesItemVisibility()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lx2/b;->mVisibilityListener:Lx2/b$b;

    .line 12
    .line 13
    invoke-virtual {p0}, Lx2/b;->isVisible()Z

    .line 14
    .line 15
    .line 16
    check-cast v0, Landroidx/appcompat/view/menu/h$a;

    .line 17
    .line 18
    iget-object p0, v0, Landroidx/appcompat/view/menu/h$a;->a:Landroidx/appcompat/view/menu/h;

    .line 19
    .line 20
    iget-object p0, p0, Landroidx/appcompat/view/menu/h;->n:Landroidx/appcompat/view/menu/f;

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    iput-boolean v0, p0, Landroidx/appcompat/view/menu/f;->h:Z

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Landroidx/appcompat/view/menu/f;->p(Z)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public reset()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lx2/b;->mVisibilityListener:Lx2/b$b;

    .line 3
    .line 4
    iput-object v0, p0, Lx2/b;->mSubUiVisibilityListener:Lx2/b$a;

    .line 5
    .line 6
    return-void
.end method

.method public setSubUiVisibilityListener(Lx2/b$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lx2/b;->mSubUiVisibilityListener:Lx2/b$a;

    .line 2
    .line 3
    return-void
.end method

.method public setVisibilityListener(Lx2/b$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lx2/b;->mVisibilityListener:Lx2/b$b;

    .line 2
    .line 3
    return-void
.end method

.method public subUiVisibilityChanged(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lx2/b;->mSubUiVisibilityListener:Lx2/b$a;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    check-cast p0, Landroidx/appcompat/widget/a;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Landroidx/appcompat/view/menu/a;->e:Landroidx/appcompat/view/menu/j$a;

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    iget-object p0, p0, Landroidx/appcompat/view/menu/a;->c:Landroidx/appcompat/view/menu/f;

    .line 14
    .line 15
    invoke-interface {p1, p0}, Landroidx/appcompat/view/menu/j$a;->d(Landroidx/appcompat/view/menu/f;)Z

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p0, p0, Landroidx/appcompat/view/menu/a;->c:Landroidx/appcompat/view/menu/f;

    .line 20
    .line 21
    if-eqz p0, :cond_1

    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    invoke-virtual {p0, p1}, Landroidx/appcompat/view/menu/f;->c(Z)V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method
