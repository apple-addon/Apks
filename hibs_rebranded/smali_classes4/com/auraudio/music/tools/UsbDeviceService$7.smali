.class Lcom/auraudio/music/tools/UsbDeviceService$7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/UsbDeviceService;->standardSubscribe(Lja/B;ZLcom/auraudio/music/smartplayer/user/Callback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Lcom/google/gson/JsonObject;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/UsbDeviceService;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/user/Callback;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/UsbDeviceService$7;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/UsbDeviceService$7;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Lcom/google/gson/JsonObject;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/tools/UsbDeviceService$7;->this$0:Lcom/auraudio/music/tools/UsbDeviceService;

    iget-object v1, p0, Lcom/auraudio/music/tools/UsbDeviceService$7;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    invoke-static {v0, p1, v1}, Lcom/auraudio/music/tools/UsbDeviceService;->access$600(Lcom/auraudio/music/tools/UsbDeviceService;Lcom/google/gson/JsonObject;Lcom/auraudio/music/smartplayer/user/Callback;)V

    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/google/gson/JsonObject;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/UsbDeviceService$7;->accept(Lcom/google/gson/JsonObject;)V

    return-void
.end method
