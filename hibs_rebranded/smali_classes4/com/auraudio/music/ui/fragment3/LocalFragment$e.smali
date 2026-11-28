.class public Lcom/auraudio/music/ui/fragment3/LocalFragment$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/PopupWindow$OnDismissListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment3/LocalFragment;->N1(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment3/LocalFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment3/LocalFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$e;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onDismiss()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$e;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, v0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->j:Z

    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/tools/MenuListTool;->isLocalNeedRefresh()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$e;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->onResume()V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$e;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->E1(Lcom/auraudio/music/ui/fragment3/LocalFragment;)Landroid/app/Activity;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$e;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 34
    .line 35
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->F1(Lcom/auraudio/music/ui/fragment3/LocalFragment;)Landroid/widget/RelativeLayout;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const/4 v1, 0x4

    .line 40
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 41
    .line 42
    .line 43
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$e;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 44
    .line 45
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->f:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 49
    .line 50
    .line 51
    return-void
.end method
