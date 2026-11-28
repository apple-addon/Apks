.class public interface abstract Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/smartlink/client/ControllerModelImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "OnSmartLinkEventListener"
.end annotation


# virtual methods
.method public abstract onConnect()V
.end method

.method public abstract onDeciveConfigsUpdate(Ljava/lang/String;Ljava/lang/String;Z)V
.end method

.method public abstract onDeviceInfoDataUpdate(Lcom/hiby/music/smartlink/source/DeviceInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
.end method

.method public abstract onDisconnected(Lcom/hiby/music/smartlink/source/ActionMsg;)V
.end method

.method public abstract onGetDescription(Z)V
.end method

.method public abstract onMediaInfoDataUpdate(Lcom/hiby/music/smartlink/source/MediaInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
.end method

.method public abstract onMediaListInfoUpdate(Lcom/hiby/music/smartlink/source/MediaListInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
.end method

.method public abstract onReconnect(Z)V
.end method

.method public abstract onScanInfoUpdate(Lcom/hiby/music/smartlink/source/ScanInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
.end method

.method public abstract onSendFileDatas(I)V
.end method

.method public abstract onSendFileInit(I)V
.end method
