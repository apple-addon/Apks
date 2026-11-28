.class Lcom/auraudio/music/Presenter/UsbHidHelper$19$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/UsbHidHelper$19;->onSuccess([B)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$19;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/UsbHidHelper$19;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$19$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$19;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFaild(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$19$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$19;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Presenter/UsbHidHelper$19;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$900(Lcom/auraudio/music/Presenter/UsbHidHelper;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v0, "setSongInfoImage endImageTransfer failed"

    .line 10
    .line 11
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onSuccess()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$19$2;->this$1:Lcom/auraudio/music/Presenter/UsbHidHelper$19;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/UsbHidHelper$19;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$900(Lcom/auraudio/music/Presenter/UsbHidHelper;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "setSongInfoImage endImageTransfer success"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
