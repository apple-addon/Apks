.class Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFiles$ScanCancelListender;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->scan_cancel(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

.field final synthetic val$cancel:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$6;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$6;->val$cancel:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onCancelComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$6;->val$cancel:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;->onCancelComplete()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
