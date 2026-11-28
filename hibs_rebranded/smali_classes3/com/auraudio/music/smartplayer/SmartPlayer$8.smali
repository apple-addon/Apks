.class Lcom/auraudio/music/smartplayer/SmartPlayer$8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/SmartPlayer;->updateSupportDevice()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Ljava/util/List<",
        "Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/SmartPlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$8;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$8;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$1400(Lcom/auraudio/music/smartplayer/SmartPlayer;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$8;->onSuccess(Ljava/util/List;)V

    return-void
.end method

.method public onSuccess(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;",
            ">;)V"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$8;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$1302(Lcom/auraudio/music/smartplayer/SmartPlayer;Ljava/util/List;)Ljava/util/List;

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$8;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->access$1400(Lcom/auraudio/music/smartplayer/SmartPlayer;)V

    return-void
.end method
