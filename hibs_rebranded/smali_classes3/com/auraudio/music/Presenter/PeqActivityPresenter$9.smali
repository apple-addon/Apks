.class Lcom/auraudio/music/Presenter/PeqActivityPresenter$9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/PeqActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onUsbHidDeviceAttached(Landroid/hardware/usb/UsbDevice;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 4
    .line 5
    invoke-interface {p1}, Lt5/K$a;->h1()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->updateUsbHidMessage()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public onUsbdDeviceDetached()V
    .locals 0

    return-void
.end method
