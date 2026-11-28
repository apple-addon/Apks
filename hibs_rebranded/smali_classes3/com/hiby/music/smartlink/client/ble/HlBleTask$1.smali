.class Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;
.super Landroid/bluetooth/BluetoothGattCallback;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/smartlink/client/ble/HlBleTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/bluetooth/BluetoothGattCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCharacteristicChanged(Landroid/bluetooth/BluetoothGatt;Landroid/bluetooth/BluetoothGattCharacteristic;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Landroid/bluetooth/BluetoothGattCharacteristic;->getValue()[B

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v1, "tag-n debug 11-13 HlBleTask onCharacteristicChanged Client receive datas - buffer:"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-static {p1}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 32
    .line 33
    invoke-static {p2}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$1000(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Lcom/hiby/music/smartlink/tools/RingBuffer;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    if-eqz p2, :cond_0

    .line 38
    .line 39
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 40
    .line 41
    invoke-static {p2}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$1000(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Lcom/hiby/music/smartlink/tools/RingBuffer;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    array-length v0, p1

    .line 46
    invoke-virtual {p2, p1, v0}, Lcom/hiby/music/smartlink/tools/RingBuffer;->write([BI)I

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 50
    .line 51
    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$600(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Ljava/util/concurrent/Semaphore;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p1}, Ljava/util/concurrent/Semaphore;->release()V

    .line 56
    .line 57
    .line 58
    :cond_0
    return-void
.end method

.method public onCharacteristicRead(Landroid/bluetooth/BluetoothGatt;Landroid/bluetooth/BluetoothGattCharacteristic;I)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string p2, "tag-n debug 11-13 onCharacteristicRead -> status : "

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string p2, "HlBleTask"

    .line 19
    .line 20
    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onCharacteristicWrite(Landroid/bluetooth/BluetoothGatt;Landroid/bluetooth/BluetoothGattCharacteristic;I)V
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string p2, "tag-n debug 11-13 Client send datas completed, status: "

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string p2, "HlBleTask"

    .line 19
    .line 20
    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    if-eqz p3, :cond_0

    .line 24
    .line 25
    new-instance p1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v0, "onCharacteristicWrite error, status: "

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    :cond_0
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 46
    .line 47
    const/4 p2, 0x1

    .line 48
    invoke-static {p1, p2}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$302(Lcom/hiby/music/smartlink/client/ble/HlBleTask;Z)Z

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 52
    .line 53
    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$700(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Ljava/util/concurrent/Semaphore;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Ljava/util/concurrent/Semaphore;->release()V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public onConnectionStateChange(Landroid/bluetooth/BluetoothGatt;II)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string p2, "onConnectionStateChange newState\uff1a "

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string p2, "HlBleTask"

    .line 19
    .line 20
    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x2

    .line 24
    if-ne p3, p1, :cond_1

    .line 25
    .line 26
    const-string p1, "Connected to GATT server."

    .line 27
    .line 28
    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    :try_start_0
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 32
    .line 33
    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$400(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Landroid/bluetooth/BluetoothGatt;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothGatt;->discoverServices()Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_0

    .line 42
    .line 43
    const-string p1, "Attempting to start service discovery"

    .line 44
    .line 45
    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :catch_0
    move-exception p1

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 52
    .line 53
    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$500(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Ljava/util/concurrent/Semaphore;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Ljava/util/concurrent/Semaphore;->release()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    if-nez p3, :cond_5

    .line 66
    .line 67
    const-string p1, "Disconnected from GATT server."

    .line 68
    .line 69
    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 73
    .line 74
    const/4 p2, 0x0

    .line 75
    invoke-static {p1, p2}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$102(Lcom/hiby/music/smartlink/client/ble/HlBleTask;Z)Z

    .line 76
    .line 77
    .line 78
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 79
    .line 80
    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$600(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Ljava/util/concurrent/Semaphore;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p1}, Ljava/util/concurrent/Semaphore;->hasQueuedThreads()Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-eqz p1, :cond_2

    .line 89
    .line 90
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 91
    .line 92
    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$600(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Ljava/util/concurrent/Semaphore;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p1}, Ljava/util/concurrent/Semaphore;->release()V

    .line 97
    .line 98
    .line 99
    :cond_2
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 100
    .line 101
    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$500(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Ljava/util/concurrent/Semaphore;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p1}, Ljava/util/concurrent/Semaphore;->hasQueuedThreads()Z

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    if-eqz p1, :cond_3

    .line 110
    .line 111
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 112
    .line 113
    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$500(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Ljava/util/concurrent/Semaphore;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {p1}, Ljava/util/concurrent/Semaphore;->release()V

    .line 118
    .line 119
    .line 120
    :cond_3
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 121
    .line 122
    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$700(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Ljava/util/concurrent/Semaphore;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-virtual {p1}, Ljava/util/concurrent/Semaphore;->hasQueuedThreads()Z

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    if-eqz p1, :cond_4

    .line 131
    .line 132
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 133
    .line 134
    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$700(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Ljava/util/concurrent/Semaphore;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-virtual {p1}, Ljava/util/concurrent/Semaphore;->release()V

    .line 139
    .line 140
    .line 141
    :cond_4
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 142
    .line 143
    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$400(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Landroid/bluetooth/BluetoothGatt;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothGatt;->close()V

    .line 148
    .line 149
    .line 150
    :cond_5
    :goto_1
    return-void
.end method

.method public onServicesDiscovered(Landroid/bluetooth/BluetoothGatt;I)V
    .locals 2

    .line 1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "onServicesDiscovered -> status : "

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string v0, "HlBleTask"

    .line 19
    .line 20
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    if-nez p2, :cond_0

    .line 24
    .line 25
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$800(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    new-instance p2, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    const-string v1, "onServicesDiscovered -> result : "

    .line 37
    .line 38
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-static {v0, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    if-eqz p1, :cond_0

    .line 52
    .line 53
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 54
    .line 55
    const/4 p2, 0x1

    .line 56
    invoke-static {p1, p2}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$102(Lcom/hiby/music/smartlink/client/ble/HlBleTask;Z)Z

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$900(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)V

    .line 62
    .line 63
    .line 64
    :cond_0
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;->this$0:Lcom/hiby/music/smartlink/client/ble/HlBleTask;

    .line 65
    .line 66
    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->access$500(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Ljava/util/concurrent/Semaphore;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p1}, Ljava/util/concurrent/Semaphore;->release()V

    .line 71
    .line 72
    .line 73
    return-void
.end method
