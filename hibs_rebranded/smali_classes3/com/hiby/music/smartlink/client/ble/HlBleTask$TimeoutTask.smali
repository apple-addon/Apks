.class Lcom/hiby/music/smartlink/client/ble/HlBleTask$TimeoutTask;
.super Ljava/util/TimerTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/smartlink/client/ble/HlBleTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "TimeoutTask"
.end annotation


# instance fields
.field private bleTask:Lcom/hiby/music/smartlink/client/ble/HlBleTask$BleTask;

.field private handle:I

.field private sem:Ljava/util/concurrent/Semaphore;

.field final synthetic this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/client/ble/HlBleTask;Ljava/util/concurrent/Semaphore;Lcom/hiby/music/smartlink/client/ble/HlBleTask$BleTask;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$TimeoutTask;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$TimeoutTask;->sem:Ljava/util/concurrent/Semaphore;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$TimeoutTask;->bleTask:Lcom/hiby/music/smartlink/client/ble/HlBleTask$BleTask;

    .line 9
    .line 10
    iput p4, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$TimeoutTask;->handle:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$2;->$SwitchMap$com$hiby$music$smartlink$client$ble$HlBleTask$BleTask:[I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$TimeoutTask;->bleTask:Lcom/hiby/music/smartlink/client/ble/HlBleTask$BleTask;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    aget v0, v0, v1

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_1

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$TimeoutTask;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 19
    .line 20
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$200(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iget v1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$TimeoutTask;->handle:I

    .line 25
    .line 26
    if-ne v0, v1, :cond_2

    .line 27
    .line 28
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$TimeoutTask;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 29
    .line 30
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$300(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$TimeoutTask;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 36
    .line 37
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$000(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    iget v1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$TimeoutTask;->handle:I

    .line 42
    .line 43
    if-ne v0, v1, :cond_2

    .line 44
    .line 45
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$TimeoutTask;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 46
    .line 47
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$100(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    :goto_0
    if-nez v0, :cond_2

    .line 52
    .line 53
    :goto_1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$TimeoutTask;->sem:Ljava/util/concurrent/Semaphore;

    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/util/concurrent/Semaphore;->release()V

    .line 56
    .line 57
    .line 58
    :cond_2
    return-void
.end method
