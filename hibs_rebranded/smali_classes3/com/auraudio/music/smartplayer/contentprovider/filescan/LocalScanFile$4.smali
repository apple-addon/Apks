.class Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->requestPermissions(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

.field final synthetic val$isEnable:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$4;->val$isEnable:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Boolean;)V
    .locals 2
    .param p1    # Ljava/lang/Boolean;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "#Check Scan sate# checkEnableScan request permission  "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "LocalScanFile"

    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->access$300(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnFilesPermissionListener;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->access$300(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnFilesPermissionListener;

    move-result-object v0

    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnFilesPermissionListener;->onRequestCompleted()V

    .line 4
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_1

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$4;->val$isEnable:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;

    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;->onEnable()V

    goto :goto_0

    .line 6
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->access$400(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;)V

    :goto_0
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$4;->accept(Ljava/lang/Boolean;)V

    return-void
.end method
