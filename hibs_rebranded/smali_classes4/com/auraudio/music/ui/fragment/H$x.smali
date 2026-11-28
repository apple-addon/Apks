.class public Lcom/auraudio/music/ui/fragment/H$x;
.super Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/H;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "x"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/H;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/H;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H$x;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onConnect()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H$x;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H$x;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v1, Lcom/auraudio/music/ui/fragment/H$x$a;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/H$x$a;-><init>(Lcom/auraudio/music/ui/fragment/H$x;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public onDisconnected(Lcom/hiby/music/smartlink/source/ActionMsg;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H$x;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H$x;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    new-instance v0, Lcom/auraudio/music/ui/fragment/H$x$b;

    .line 17
    .line 18
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/H$x$b;-><init>(Lcom/auraudio/music/ui/fragment/H$x;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
