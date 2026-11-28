.class Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread$BleScanCallBack;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/bluetooth/BluetoothAdapter$LeScanCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "BleScanCallBack"
.end annotation


# instance fields
.field final synthetic this$1:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;


# direct methods
.method private constructor <init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread$BleScanCallBack;->this$1:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread$BleScanCallBack;-><init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;)V

    return-void
.end method


# virtual methods
.method public onLeScan(Landroid/bluetooth/BluetoothDevice;I[B)V
    .locals 4

    .line 1
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread$BleScanCallBack;->this$1:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;

    .line 2
    .line 3
    iget-object p2, p2, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->mList_BleDevices:Ljava/util/List;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {p2, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-nez p2, :cond_2

    .line 14
    .line 15
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread$BleScanCallBack;->this$1:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;

    .line 16
    .line 17
    iget-object p2, p2, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->mList_BleDevices:Ljava/util/List;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {p2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    invoke-static {p3}, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->parseFromBytes([B)Lcom/hiby/music/smartlink/tools/ScanRecordUtil;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->getServiceUuids()Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    const/4 v0, 0x0

    .line 35
    if-eqz p2, :cond_1

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-ge v1, v2, :cond_1

    .line 43
    .line 44
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Landroid/os/ParcelUuid;

    .line 49
    .line 50
    invoke-virtual {v2}, Landroid/os/ParcelUuid;->getUuid()Ljava/util/UUID;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    sget-object v3, Lcom/hiby/music/smartlink/client/ble/UuidList;->BLE_SERVICE:Ljava/util/UUID;

    .line 55
    .line 56
    invoke-virtual {v2, v3}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_0

    .line 61
    .line 62
    const/4 v0, 0x1

    .line 63
    goto :goto_1

    .line 64
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    :goto_1
    new-instance p2, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 70
    .line 71
    .line 72
    const-string v1, " onLeScan  "

    .line 73
    .line 74
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    const-string v2, " - "

    .line 85
    .line 86
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-static {p3}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p3

    .line 93
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    const-string p3, "ServerDiscoverUtil"

    .line 101
    .line 102
    invoke-static {p3, p2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 103
    .line 104
    .line 105
    if-eqz v0, :cond_2

    .line 106
    .line 107
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread$BleScanCallBack;->this$1:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;

    .line 108
    .line 109
    invoke-static {p2, p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->access$1300(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;Landroid/bluetooth/BluetoothDevice;)V

    .line 110
    .line 111
    .line 112
    new-instance p2, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    const-string v0, " is HiByLink Device  deviceType:"

    .line 128
    .line 129
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getType()I

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-static {p3, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 144
    .line 145
    .line 146
    :cond_2
    return-void
.end method
