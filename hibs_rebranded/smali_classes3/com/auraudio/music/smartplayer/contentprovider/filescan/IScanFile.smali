.class public interface abstract Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;,
        Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanState;,
        Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;,
        Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$CheckHasScan;,
        Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;,
        Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;,
        Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;,
        Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;
    }
.end annotation


# virtual methods
.method public abstract checkIsBelongToRoot(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Z
.end method

.method public abstract checkIsRoot(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Z
.end method

.method public abstract checkScanEnable(ZLcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;Z)V
.end method

.method public abstract check_has_scan(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$CheckHasScan;)V
.end method

.method public abstract clearData()V
.end method

.method public abstract getCurrentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
.end method

.method public abstract getLastSelectPath()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getPathsFromRoot()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getRootName()Ljava/lang/String;
.end method

.method public abstract get_scan_config(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;)V
.end method

.method public abstract get_scan_state(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;)V
.end method

.method public abstract init(Landroid/app/Activity;)V
.end method

.method public abstract isScan()Z
.end method

.method public abstract onDestory()V
.end method

.method public abstract saveCurrentPath(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)V
.end method

.method public abstract saveSelectPath(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract scan_cancel(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;)V
.end method

.method public abstract scan_start(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;Z)V
.end method

.method public abstract set_scan_config(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;ZLcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;)V
.end method
