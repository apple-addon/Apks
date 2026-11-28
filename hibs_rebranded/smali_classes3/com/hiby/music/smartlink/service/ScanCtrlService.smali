.class public Lcom/hiby/music/smartlink/service/ScanCtrlService;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getScanState()I
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    filled-new-array {v0}, [I

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    new-instance v3, Lcom/hiby/music/smartlink/service/ScanCtrlService$4;

    .line 15
    .line 16
    invoke-direct {v3, v1}, Lcom/hiby/music/smartlink/service/ScanCtrlService$4;-><init>([I)V

    .line 17
    .line 18
    .line 19
    invoke-interface {v2, v3}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->get_scan_state(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;)V

    .line 20
    .line 21
    .line 22
    aget v0, v1, v0

    .line 23
    .line 24
    return v0
.end method

.method public static setScanMusic(Z)Ljava/lang/String;
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v1, v0, [Ljava/lang/String;

    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    new-instance v3, Lcom/hiby/music/smartlink/service/ScanCtrlService$1;

    .line 13
    .line 14
    invoke-direct {v3, v1}, Lcom/hiby/music/smartlink/service/ScanCtrlService$1;-><init>([Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v2, p0, v3, v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->checkScanEnable(ZLcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;Z)V

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    aget-object p0, v1, p0

    .line 22
    .line 23
    return-object p0
.end method

.method public static startScanMusic(Ljava/lang/String;)I
    .locals 3

    .line 1
    const/4 p0, 0x1

    .line 2
    new-array p0, p0, [I

    .line 3
    .line 4
    const-string v0, "1#1@[01]"

    .line 5
    .line 6
    invoke-static {v0}, Lcom/hiby/music/smartlink/service/BaseService;->removeCache(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lcom/auraudio/music/smartplayer/event/ScanEvent;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-direct {v1, v2, v2}, Lcom/auraudio/music/smartplayer/event/ScanEvent;-><init>(II)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v1, Lcom/hiby/music/smartlink/service/ScanCtrlService$2;

    .line 31
    .line 32
    invoke-direct {v1, p0}, Lcom/hiby/music/smartlink/service/ScanCtrlService$2;-><init>([I)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->scan_start(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;Z)V

    .line 36
    .line 37
    .line 38
    aget p0, p0, v2

    .line 39
    .line 40
    return p0
.end method

.method public static stopScanMusic(Ljava/lang/String;)I
    .locals 2

    .line 1
    const/4 p0, 0x1

    .line 2
    new-array p0, p0, [I

    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/hiby/music/smartlink/service/ScanCtrlService$3;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/hiby/music/smartlink/service/ScanCtrlService$3;-><init>([I)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->scan_cancel(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    aget p0, p0, v0

    .line 22
    .line 23
    return p0
.end method
