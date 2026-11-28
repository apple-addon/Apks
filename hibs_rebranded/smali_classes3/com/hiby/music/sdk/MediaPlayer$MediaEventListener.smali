.class public interface abstract Lcom/hiby/music/sdk/MediaPlayer$MediaEventListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/MediaPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "MediaEventListener"
.end annotation


# virtual methods
.method public abstract onError(I)V
.end method

.method public abstract onRenderChange(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
.end method

.method public abstract onStreamEnd()V
.end method

.method public abstract onStreamStart(Ljava/lang/String;)V
.end method

.method public abstract onUsbStateChanged(ILandroid/hardware/usb/UsbDevice;)V
.end method
