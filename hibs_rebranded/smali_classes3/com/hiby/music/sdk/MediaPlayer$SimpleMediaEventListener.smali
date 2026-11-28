.class public Lcom/hiby/music/sdk/MediaPlayer$SimpleMediaEventListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/MediaPlayer$MediaEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/MediaPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SimpleMediaEventListener"
.end annotation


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


# virtual methods
.method public onError(I)V
    .locals 0

    return-void
.end method

.method public onRenderChange(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
    .locals 0

    return-void
.end method

.method public onStreamEnd()V
    .locals 0

    return-void
.end method

.method public onStreamStart(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public onUsbStateChanged(ILandroid/hardware/usb/UsbDevice;)V
    .locals 0

    return-void
.end method
