.class Lcom/hiby/music/smartlink/server/BleServer$2;
.super Landroid/bluetooth/BluetoothGattServerCallback;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/smartlink/server/BleServer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/smartlink/server/BleServer;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/server/BleServer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/server/BleServer$2;->this$0:Lcom/hiby/music/smartlink/server/BleServer;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/bluetooth/BluetoothGattServerCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCharacteristicReadRequest(Landroid/bluetooth/BluetoothDevice;IILandroid/bluetooth/BluetoothGattCharacteristic;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer$2;->this$0:Lcom/hiby/music/smartlink/server/BleServer;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/music/smartlink/server/BleServer;->access$100(Lcom/hiby/music/smartlink/server/BleServer;)Landroid/bluetooth/BluetoothGattServer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v4, 0x0

    .line 8
    invoke-virtual {p4}, Landroid/bluetooth/BluetoothGattCharacteristic;->getValue()[B

    .line 9
    .line 10
    .line 11
    move-result-object v6

    .line 12
    move-object v2, p1

    .line 13
    move v3, p2

    .line 14
    move v5, p3

    .line 15
    invoke-virtual/range {v1 .. v6}, Landroid/bluetooth/BluetoothGattServer;->sendResponse(Landroid/bluetooth/BluetoothDevice;III[B)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onCharacteristicWriteRequest(Landroid/bluetooth/BluetoothDevice;ILandroid/bluetooth/BluetoothGattCharacteristic;ZZI[B)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/hiby/music/smartlink/server/BleServer$2;->this$0:Lcom/hiby/music/smartlink/server/BleServer;

    .line 2
    .line 3
    const/4 p3, 0x1

    .line 4
    const/4 p4, 0x0

    .line 5
    invoke-static {p1, p3, p2, p7, p4}, Lcom/hiby/music/smartlink/server/BleServer;->access$600(Lcom/hiby/music/smartlink/server/BleServer;ZI[BI)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onConnectionStateChange(Landroid/bluetooth/BluetoothDevice;II)V
    .locals 2

    .line 1
    invoke-static {p1}, Lcom/hiby/music/smartlink/server/BleServer;->access$002(Landroid/bluetooth/BluetoothDevice;)Landroid/bluetooth/BluetoothDevice;

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v1, "onConnectionStateChange newState:"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, "  - status: "

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    const-string v0, "BleServer"

    .line 30
    .line 31
    invoke-static {v0, p2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    const/4 p2, 0x2

    .line 35
    const/4 v1, 0x0

    .line 36
    if-ne p3, p2, :cond_1

    .line 37
    .line 38
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 39
    .line 40
    const/16 p3, 0x17

    .line 41
    .line 42
    if-lt p2, p3, :cond_0

    .line 43
    .line 44
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p2, p1}, Landroid/bluetooth/BluetoothAdapter;->getRemoteDevice(Ljava/lang/String;)Landroid/bluetooth/BluetoothDevice;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget-object p2, p0, Lcom/hiby/music/smartlink/server/BleServer$2;->this$0:Lcom/hiby/music/smartlink/server/BleServer;

    .line 57
    .line 58
    invoke-static {p2}, Lcom/hiby/music/smartlink/server/BleServer;->access$100(Lcom/hiby/music/smartlink/server/BleServer;)Landroid/bluetooth/BluetoothGattServer;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-virtual {p2, p1, v1}, Landroid/bluetooth/BluetoothGattServer;->connect(Landroid/bluetooth/BluetoothDevice;Z)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    new-instance p2, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 69
    .line 70
    .line 71
    const-string p3, "Connection State ---> Connected, Gatt connected result = "

    .line 72
    .line 73
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_0
    const-string p1, "Connection State ---> Connected"

    .line 88
    .line 89
    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 90
    .line 91
    .line 92
    :goto_0
    const/4 p1, 0x1

    .line 93
    sput-boolean p1, Lcom/hiby/music/smartlink/server/BleServer;->mConnected:Z

    .line 94
    .line 95
    iget-object p1, p0, Lcom/hiby/music/smartlink/server/BleServer$2;->this$0:Lcom/hiby/music/smartlink/server/BleServer;

    .line 96
    .line 97
    new-instance p2, Lcom/hiby/music/smartlink/tools/RingBuffer;

    .line 98
    .line 99
    invoke-direct {p2}, Lcom/hiby/music/smartlink/tools/RingBuffer;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-static {p1, p2}, Lcom/hiby/music/smartlink/server/BleServer;->access$202(Lcom/hiby/music/smartlink/server/BleServer;Lcom/hiby/music/smartlink/tools/RingBuffer;)Lcom/hiby/music/smartlink/tools/RingBuffer;

    .line 103
    .line 104
    .line 105
    iget-object p1, p0, Lcom/hiby/music/smartlink/server/BleServer$2;->this$0:Lcom/hiby/music/smartlink/server/BleServer;

    .line 106
    .line 107
    invoke-static {p1}, Lcom/hiby/music/smartlink/server/BleServer;->access$300(Lcom/hiby/music/smartlink/server/BleServer;)Ljava/util/concurrent/Semaphore;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {p1}, Ljava/util/concurrent/Semaphore;->release()V

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_1
    if-nez p3, :cond_4

    .line 116
    .line 117
    sput-boolean v1, Lcom/hiby/music/smartlink/server/BleServer;->mConnected:Z

    .line 118
    .line 119
    iget-object p1, p0, Lcom/hiby/music/smartlink/server/BleServer$2;->this$0:Lcom/hiby/music/smartlink/server/BleServer;

    .line 120
    .line 121
    invoke-static {p1}, Lcom/hiby/music/smartlink/server/BleServer;->access$400(Lcom/hiby/music/smartlink/server/BleServer;)Ljava/util/concurrent/Semaphore;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p1}, Ljava/util/concurrent/Semaphore;->hasQueuedThreads()Z

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    if-eqz p1, :cond_2

    .line 130
    .line 131
    iget-object p1, p0, Lcom/hiby/music/smartlink/server/BleServer$2;->this$0:Lcom/hiby/music/smartlink/server/BleServer;

    .line 132
    .line 133
    invoke-static {p1}, Lcom/hiby/music/smartlink/server/BleServer;->access$400(Lcom/hiby/music/smartlink/server/BleServer;)Ljava/util/concurrent/Semaphore;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-virtual {p1}, Ljava/util/concurrent/Semaphore;->release()V

    .line 138
    .line 139
    .line 140
    :cond_2
    iget-object p1, p0, Lcom/hiby/music/smartlink/server/BleServer$2;->this$0:Lcom/hiby/music/smartlink/server/BleServer;

    .line 141
    .line 142
    invoke-static {p1}, Lcom/hiby/music/smartlink/server/BleServer;->access$300(Lcom/hiby/music/smartlink/server/BleServer;)Ljava/util/concurrent/Semaphore;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {p1}, Ljava/util/concurrent/Semaphore;->hasQueuedThreads()Z

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    if-eqz p1, :cond_3

    .line 151
    .line 152
    iget-object p1, p0, Lcom/hiby/music/smartlink/server/BleServer$2;->this$0:Lcom/hiby/music/smartlink/server/BleServer;

    .line 153
    .line 154
    invoke-static {p1}, Lcom/hiby/music/smartlink/server/BleServer;->access$300(Lcom/hiby/music/smartlink/server/BleServer;)Ljava/util/concurrent/Semaphore;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-virtual {p1}, Ljava/util/concurrent/Semaphore;->release()V

    .line 159
    .line 160
    .line 161
    :cond_3
    iget-object p1, p0, Lcom/hiby/music/smartlink/server/BleServer$2;->this$0:Lcom/hiby/music/smartlink/server/BleServer;

    .line 162
    .line 163
    invoke-static {p1}, Lcom/hiby/music/smartlink/server/BleServer;->access$500(Lcom/hiby/music/smartlink/server/BleServer;)Ljava/util/concurrent/Semaphore;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-virtual {p1}, Ljava/util/concurrent/Semaphore;->hasQueuedThreads()Z

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    if-eqz p1, :cond_4

    .line 172
    .line 173
    iget-object p1, p0, Lcom/hiby/music/smartlink/server/BleServer$2;->this$0:Lcom/hiby/music/smartlink/server/BleServer;

    .line 174
    .line 175
    invoke-static {p1}, Lcom/hiby/music/smartlink/server/BleServer;->access$500(Lcom/hiby/music/smartlink/server/BleServer;)Ljava/util/concurrent/Semaphore;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-virtual {p1}, Ljava/util/concurrent/Semaphore;->release()V

    .line 180
    .line 181
    .line 182
    :cond_4
    :goto_1
    return-void
.end method

.method public onDescriptorReadRequest(Landroid/bluetooth/BluetoothDevice;IILandroid/bluetooth/BluetoothGattDescriptor;)V
    .locals 6

    .line 1
    invoke-virtual {p4}, Landroid/bluetooth/BluetoothGattDescriptor;->getCharacteristic()Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-virtual {p3}, Landroid/bluetooth/BluetoothGattCharacteristic;->getUuid()Ljava/util/UUID;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    invoke-virtual {p3}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer$2;->this$0:Lcom/hiby/music/smartlink/server/BleServer;

    .line 14
    .line 15
    iget-object v0, v0, Lcom/hiby/music/smartlink/server/BleServer;->mWriteCharacteristic:Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothGattCharacteristic;->getUuid()Ljava/util/UUID;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p3

    .line 29
    if-eqz p3, :cond_0

    .line 30
    .line 31
    invoke-virtual {p4}, Landroid/bluetooth/BluetoothGattDescriptor;->getUuid()Ljava/util/UUID;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    invoke-virtual {p3}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p3

    .line 39
    invoke-static {}, Lcom/hiby/music/smartlink/server/BleServer;->access$700()Ljava/util/UUID;

    .line 40
    .line 41
    .line 42
    move-result-object p4

    .line 43
    invoke-virtual {p4}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p4

    .line 47
    invoke-virtual {p3, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p3

    .line 51
    if-eqz p3, :cond_0

    .line 52
    .line 53
    sget-boolean p3, Lcom/hiby/music/smartlink/server/BleServer;->mConnected:Z

    .line 54
    .line 55
    if-eqz p3, :cond_0

    .line 56
    .line 57
    iget-object p3, p0, Lcom/hiby/music/smartlink/server/BleServer$2;->this$0:Lcom/hiby/music/smartlink/server/BleServer;

    .line 58
    .line 59
    invoke-static {p3}, Lcom/hiby/music/smartlink/server/BleServer;->access$100(Lcom/hiby/music/smartlink/server/BleServer;)Landroid/bluetooth/BluetoothGattServer;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iget-object p3, p0, Lcom/hiby/music/smartlink/server/BleServer$2;->this$0:Lcom/hiby/music/smartlink/server/BleServer;

    .line 64
    .line 65
    invoke-static {p3}, Lcom/hiby/music/smartlink/server/BleServer;->access$800(Lcom/hiby/music/smartlink/server/BleServer;)[B

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    const/4 v3, 0x0

    .line 70
    const/4 v4, 0x0

    .line 71
    move-object v1, p1

    .line 72
    move v2, p2

    .line 73
    invoke-virtual/range {v0 .. v5}, Landroid/bluetooth/BluetoothGattServer;->sendResponse(Landroid/bluetooth/BluetoothDevice;III[B)Z

    .line 74
    .line 75
    .line 76
    const-string p1, "BleServer"

    .line 77
    .line 78
    const-string p2, "Read DescriptorWriteValue value"

    .line 79
    .line 80
    invoke-static {p1, p2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 81
    .line 82
    .line 83
    :cond_0
    return-void
.end method

.method public onDescriptorWriteRequest(Landroid/bluetooth/BluetoothDevice;ILandroid/bluetooth/BluetoothGattDescriptor;ZZI[B)V
    .locals 6

    .line 1
    const/4 p4, 0x0

    .line 2
    invoke-virtual {p3}, Landroid/bluetooth/BluetoothGattDescriptor;->getCharacteristic()Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 3
    .line 4
    .line 5
    move-result-object p5

    .line 6
    invoke-virtual {p5}, Landroid/bluetooth/BluetoothGattCharacteristic;->getUuid()Ljava/util/UUID;

    .line 7
    .line 8
    .line 9
    move-result-object p5

    .line 10
    invoke-virtual {p5}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p5

    .line 14
    iget-object p6, p0, Lcom/hiby/music/smartlink/server/BleServer$2;->this$0:Lcom/hiby/music/smartlink/server/BleServer;

    .line 15
    .line 16
    iget-object p6, p6, Lcom/hiby/music/smartlink/server/BleServer;->mWriteCharacteristic:Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 17
    .line 18
    invoke-virtual {p6}, Landroid/bluetooth/BluetoothGattCharacteristic;->getUuid()Ljava/util/UUID;

    .line 19
    .line 20
    .line 21
    move-result-object p6

    .line 22
    invoke-virtual {p6}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p6

    .line 26
    invoke-virtual {p5, p6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p5

    .line 30
    if-eqz p5, :cond_1

    .line 31
    .line 32
    invoke-virtual {p3}, Landroid/bluetooth/BluetoothGattDescriptor;->getUuid()Ljava/util/UUID;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    invoke-virtual {p3}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p3

    .line 40
    invoke-static {}, Lcom/hiby/music/smartlink/server/BleServer;->access$700()Ljava/util/UUID;

    .line 41
    .line 42
    .line 43
    move-result-object p5

    .line 44
    invoke-virtual {p5}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p5

    .line 48
    invoke-virtual {p3, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p3

    .line 52
    if-eqz p3, :cond_1

    .line 53
    .line 54
    sget-boolean p3, Lcom/hiby/music/smartlink/server/BleServer;->mConnected:Z

    .line 55
    .line 56
    if-eqz p3, :cond_0

    .line 57
    .line 58
    iget-object p3, p0, Lcom/hiby/music/smartlink/server/BleServer$2;->this$0:Lcom/hiby/music/smartlink/server/BleServer;

    .line 59
    .line 60
    invoke-static {p3}, Lcom/hiby/music/smartlink/server/BleServer;->access$100(Lcom/hiby/music/smartlink/server/BleServer;)Landroid/bluetooth/BluetoothGattServer;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const/4 v4, 0x0

    .line 65
    const/4 p3, 0x1

    .line 66
    new-array v5, p3, [B

    .line 67
    .line 68
    aput-byte p4, v5, p4

    .line 69
    .line 70
    const/4 v3, 0x0

    .line 71
    move-object v1, p1

    .line 72
    move v2, p2

    .line 73
    invoke-virtual/range {v0 .. v5}, Landroid/bluetooth/BluetoothGattServer;->sendResponse(Landroid/bluetooth/BluetoothDevice;III[B)Z

    .line 74
    .line 75
    .line 76
    const-string p1, "BleServer"

    .line 77
    .line 78
    const-string p2, "Write DescriptorWriteValue value"

    .line 79
    .line 80
    invoke-static {p1, p2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 81
    .line 82
    .line 83
    :cond_0
    iget-object p1, p0, Lcom/hiby/music/smartlink/server/BleServer$2;->this$0:Lcom/hiby/music/smartlink/server/BleServer;

    .line 84
    .line 85
    invoke-static {p1}, Lcom/hiby/music/smartlink/server/BleServer;->access$800(Lcom/hiby/music/smartlink/server/BleServer;)[B

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    const/4 p2, 0x2

    .line 90
    invoke-static {p7, p4, p1, p4, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 91
    .line 92
    .line 93
    :cond_1
    return-void
.end method

.method public onExecuteWrite(Landroid/bluetooth/BluetoothDevice;IZ)V
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "onExecuteWrite  requestId:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string v1, "  execute:"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p3

    .line 26
    const-string v0, "BleServer"

    .line 27
    .line 28
    invoke-static {v0, p3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    iget-object p3, p0, Lcom/hiby/music/smartlink/server/BleServer$2;->this$0:Lcom/hiby/music/smartlink/server/BleServer;

    .line 32
    .line 33
    invoke-static {p3}, Lcom/hiby/music/smartlink/server/BleServer;->access$100(Lcom/hiby/music/smartlink/server/BleServer;)Landroid/bluetooth/BluetoothGattServer;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const/4 p3, 0x1

    .line 38
    new-array v5, p3, [B

    .line 39
    .line 40
    const/4 p3, 0x0

    .line 41
    aput-byte p3, v5, p3

    .line 42
    .line 43
    const/4 v3, 0x0

    .line 44
    const/4 v4, 0x0

    .line 45
    move-object v1, p1

    .line 46
    move v2, p2

    .line 47
    invoke-virtual/range {v0 .. v5}, Landroid/bluetooth/BluetoothGattServer;->sendResponse(Landroid/bluetooth/BluetoothDevice;III[B)Z

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public onMtuChanged(Landroid/bluetooth/BluetoothDevice;I)V
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "onMtuChanged mtu:"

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
    const-string p2, "BleServer"

    .line 19
    .line 20
    invoke-static {p2, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onNotificationSent(Landroid/bluetooth/BluetoothDevice;I)V
    .locals 2

    .line 1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "BleServer receive datas completed, onNotificationSent status:"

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
    const-string v0, "BleServer"

    .line 19
    .line 20
    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    new-instance p1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v1, "onNotificationSent status is "

    .line 31
    .line 32
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    :cond_0
    iget-object p1, p0, Lcom/hiby/music/smartlink/server/BleServer$2;->this$0:Lcom/hiby/music/smartlink/server/BleServer;

    .line 46
    .line 47
    if-nez p2, :cond_1

    .line 48
    .line 49
    const/4 p2, 0x1

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    const/4 p2, 0x0

    .line 52
    :goto_0
    iput-boolean p2, p1, Lcom/hiby/music/smartlink/server/BleServer;->isWriteSuccess:Z

    .line 53
    .line 54
    invoke-static {p1}, Lcom/hiby/music/smartlink/server/BleServer;->access$500(Lcom/hiby/music/smartlink/server/BleServer;)Ljava/util/concurrent/Semaphore;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1}, Ljava/util/concurrent/Semaphore;->release()V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public onServiceAdded(ILandroid/bluetooth/BluetoothGattService;)V
    .locals 1

    .line 1
    new-instance p2, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "onServiceAdded status:"

    .line 7
    .line 8
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string p2, "BleServer"

    .line 19
    .line 20
    invoke-static {p2, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    return-void
.end method
