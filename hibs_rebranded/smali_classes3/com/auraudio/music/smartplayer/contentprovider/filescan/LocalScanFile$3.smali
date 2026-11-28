.class Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->showPersionDialog(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

.field final synthetic val$checkBox:Landroid/widget/CheckBox;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;Landroid/widget/CheckBox;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$3;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$3;->val$checkBox:Landroid/widget/CheckBox;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onDismiss(Landroid/content/DialogInterface;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$3;->val$checkBox:Landroid/widget/CheckBox;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$3;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    .line 12
    .line 13
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->access$200(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;)Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string v2, "permission_request_flag"

    .line 18
    .line 19
    invoke-virtual {p1, v2, v0, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
