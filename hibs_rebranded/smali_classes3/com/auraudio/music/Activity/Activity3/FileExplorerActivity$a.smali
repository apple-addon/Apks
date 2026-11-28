.class public Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->f4()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFailed()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 2
    .line 3
    const v1, 0x7f130511

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onSuccess()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->P3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
