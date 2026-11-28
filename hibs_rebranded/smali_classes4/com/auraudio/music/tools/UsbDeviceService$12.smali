.class Lcom/auraudio/music/tools/UsbDeviceService$12;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/UsbDeviceService;->updateMmqExplain(Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V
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
        "Lcom/auraudio/music/tools/UsbDeviceService$SupportExplain;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/UsbDeviceService;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

.field final synthetic val$language:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/UsbDeviceService;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$12;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/UsbDeviceService$12;->val$language:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/UsbDeviceService$12;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$12;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/UsbDeviceService$12;->onSuccess(Ljava/util/List;)V

    return-void
.end method

.method public onSuccess(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/UsbDeviceService$SupportExplain;",
            ">;)V"
        }
    .end annotation

    const/4 p1, 0x0

    .line 2
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$12;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    invoke-static {v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$1000(Lcom/auraudio/music/tools/UsbDeviceService;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge p1, v0, :cond_1

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$12;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    invoke-static {v0}, Lcom/auraudio/music/tools/UsbDeviceService;->access$1000(Lcom/auraudio/music/tools/UsbDeviceService;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/tools/UsbDeviceService$SupportExplain;

    .line 4
    invoke-virtual {v0}, Lcom/auraudio/music/tools/UsbDeviceService$SupportExplain;->getLanguage()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/auraudio/music/tools/UsbDeviceService$12;->val$language:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$12;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    invoke-virtual {v0}, Lcom/auraudio/music/tools/UsbDeviceService$SupportExplain;->getExplain()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V

    return-void

    :cond_0
    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method
