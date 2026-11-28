.class Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->doStart(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

.field final synthetic val$onScanningEvent:Lcom/auraudio/music/smartplayer/event/OnScanningEvent;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;Lcom/auraudio/music/smartplayer/event/OnScanningEvent;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$5;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$5;->val$onScanningEvent:Lcom/auraudio/music/smartplayer/event/OnScanningEvent;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onScanDone()V
    .locals 2

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/smartplayer/event/OnScanningEvent$OnScanDoneEvent;

    .line 6
    .line 7
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/event/OnScanningEvent$OnScanDoneEvent;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$5;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->access$500(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnScanListener;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$5;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->access$500(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnScanListener;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnScanListener;->onScanDone()V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public onScanStart()V
    .locals 2

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/smartplayer/event/OnScanningEvent$OnScanStartEvent;

    .line 6
    .line 7
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/event/OnScanningEvent$OnScanStartEvent;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$5;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->access$500(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnScanListener;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$5;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->access$500(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnScanListener;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnScanListener;->onScanStart()V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public onScanning(Ljava/io/File;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$5;->val$onScanningEvent:Lcom/auraudio/music/smartplayer/event/OnScanningEvent;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/event/OnScanningEvent;->setFilePath(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$5;->val$onScanningEvent:Lcom/auraudio/music/smartplayer/event/OnScanningEvent;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$5;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->access$500(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnScanListener;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$5;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->access$500(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnScanListener;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile$OnScanListener;->onScanning(Ljava/io/File;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method
