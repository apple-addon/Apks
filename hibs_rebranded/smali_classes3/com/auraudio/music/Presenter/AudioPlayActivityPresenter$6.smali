.class Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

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
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 4
    .line 5
    instance-of v0, p1, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p1, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->a5()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onUsbdDeviceDetached()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 4
    .line 5
    instance-of v1, v0, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->Z4()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Lcom/auraudio/music/widget/b;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Lcom/auraudio/music/widget/b;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 35
    .line 36
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Lcom/auraudio/music/widget/b;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Landroidx/appcompat/app/x;->dismiss()V

    .line 41
    .line 42
    .line 43
    :cond_1
    return-void
.end method
