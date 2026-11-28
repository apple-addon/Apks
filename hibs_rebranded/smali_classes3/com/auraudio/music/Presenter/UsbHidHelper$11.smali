.class Lcom/auraudio/music/Presenter/UsbHidHelper$11;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/UsbHidHelper;->verify()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$11;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFailed(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$11;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$200(Lcom/auraudio/music/Presenter/UsbHidHelper;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/16 v0, 0x6e

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onSuccess([B)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$11;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$200(Lcom/auraudio/music/Presenter/UsbHidHelper;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/16 v0, 0x69

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$11;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$2900(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
