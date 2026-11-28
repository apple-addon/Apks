.class Lcom/auraudio/music/tools/HiByLinkDeviceTool$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$OnBtPermissionListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/HiByLinkDeviceTool;->initScanUtil()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$1;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/tools/HiByLinkDeviceTool$1;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/HiByLinkDeviceTool$1;->lambda$onRequestBtPermissionBefore$0(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/tools/HiByLinkDeviceTool$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool$1;->lambda$onRequestCompleted$1()V

    return-void
.end method

.method private synthetic lambda$onRequestBtPermissionBefore$0(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$1;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$000(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v1, p1, p2}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->addPermissionsViewToActivity(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$102(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Landroid/view/View;)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private synthetic lambda$onRequestCompleted$1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$1;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$000(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$1;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$100(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->removePermissionsViewFromActivity(Landroid/app/Activity;Landroid/view/View;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public onRequestBtPermissionBefore()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$1;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$000(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f1304fe

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$1;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 15
    .line 16
    invoke-static {v1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$000(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Landroid/app/Activity;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const v2, 0x7f130508

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    new-instance v2, Lcom/auraudio/music/tools/I0;

    .line 28
    .line 29
    invoke-direct {v2, p0, v0, v1}, Lcom/auraudio/music/tools/I0;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool$1;Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v2}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public onRequestCompleted()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/tools/H0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/H0;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool$1;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
