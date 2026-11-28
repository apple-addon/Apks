.class Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->checkScanEnable(ZLcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;",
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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$1;->val$isEnable:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;)V
    .locals 1
    .param p1    # Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$1;->val$isEnable:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;

    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->access$000(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;)V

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
    check-cast p1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$1;->accept(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;)V

    return-void
.end method
