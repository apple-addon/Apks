.class public Lcom/hiby/music/smartlink/tools/ScanRecordUtil;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final DATA_TYPE_FLAGS:I = 0x1

.field private static final DATA_TYPE_LOCAL_NAME_COMPLETE:I = 0x9

.field private static final DATA_TYPE_LOCAL_NAME_SHORT:I = 0x8

.field private static final DATA_TYPE_MANUFACTURER_SPECIFIC_DATA:I = 0xff

.field private static final DATA_TYPE_SERVICE_DATA:I = 0x16

.field private static final DATA_TYPE_SERVICE_UUIDS_128_BIT_COMPLETE:I = 0x7

.field private static final DATA_TYPE_SERVICE_UUIDS_128_BIT_PARTIAL:I = 0x6

.field private static final DATA_TYPE_SERVICE_UUIDS_16_BIT_COMPLETE:I = 0x3

.field private static final DATA_TYPE_SERVICE_UUIDS_16_BIT_PARTIAL:I = 0x2

.field private static final DATA_TYPE_SERVICE_UUIDS_32_BIT_COMPLETE:I = 0x5

.field private static final DATA_TYPE_SERVICE_UUIDS_32_BIT_PARTIAL:I = 0x4

.field private static final DATA_TYPE_TX_POWER_LEVEL:I = 0xa

.field private static final TAG:Ljava/lang/String; = "ScanRecordUtil"


# instance fields
.field private final mAdvertiseFlags:I

.field private final mBytes:[B

.field private final mDeviceName:Ljava/lang/String;

.field private final mManufacturerSpecificData:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "[B>;"
        }
    .end annotation
.end field

.field private final mServiceData:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroid/os/ParcelUuid;",
            "[B>;"
        }
    .end annotation
.end field

.field private final mServiceUuids:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/os/ParcelUuid;",
            ">;"
        }
    .end annotation

    .annotation build Lna/g;
    .end annotation
.end field

.field private final mTxPowerLevel:I


# direct methods
.method private constructor <init>(Ljava/util/List;Landroid/util/SparseArray;Ljava/util/Map;IILjava/lang/String;[B)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/os/ParcelUuid;",
            ">;",
            "Landroid/util/SparseArray<",
            "[B>;",
            "Ljava/util/Map<",
            "Landroid/os/ParcelUuid;",
            "[B>;II",
            "Ljava/lang/String;",
            "[B)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->mServiceUuids:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->mManufacturerSpecificData:Landroid/util/SparseArray;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->mServiceData:Ljava/util/Map;

    .line 9
    .line 10
    iput-object p6, p0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->mDeviceName:Ljava/lang/String;

    .line 11
    .line 12
    iput p4, p0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->mAdvertiseFlags:I

    .line 13
    .line 14
    iput p5, p0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->mTxPowerLevel:I

    .line 15
    .line 16
    iput-object p7, p0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->mBytes:[B

    .line 17
    .line 18
    return-void
.end method

.method private static extractBytes([BII)[B
    .locals 2

    .line 1
    new-array v0, p2, [B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p0, p1, v0, v1, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public static parseFromBytes([B)Lcom/hiby/music/smartlink/tools/ScanRecordUtil;
    .locals 15

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v4, Landroid/util/SparseArray;

    .line 11
    .line 12
    invoke-direct {v4}, Landroid/util/SparseArray;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v5, Landroid/util/ArrayMap;

    .line 16
    .line 17
    invoke-direct {v5}, Landroid/util/ArrayMap;-><init>()V

    .line 18
    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    const/4 v3, -0x1

    .line 22
    const/high16 v6, -0x80000000

    .line 23
    .line 24
    move-object v8, v0

    .line 25
    const/4 v6, -0x1

    .line 26
    const/high16 v7, -0x80000000

    .line 27
    .line 28
    :goto_0
    :try_start_0
    array-length v3, p0

    .line 29
    if-ge v2, v3, :cond_4

    .line 30
    .line 31
    add-int/lit8 v3, v2, 0x1

    .line 32
    .line 33
    aget-byte v9, p0, v2

    .line 34
    .line 35
    const/16 v10, 0xff

    .line 36
    .line 37
    and-int/2addr v9, v10

    .line 38
    if-nez v9, :cond_1

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_1
    add-int/lit8 v11, v9, -0x1

    .line 42
    .line 43
    add-int/lit8 v12, v2, 0x2

    .line 44
    .line 45
    aget-byte v3, p0, v3

    .line 46
    .line 47
    and-int/2addr v3, v10

    .line 48
    const/16 v13, 0x16

    .line 49
    .line 50
    const/4 v14, 0x2

    .line 51
    if-eq v3, v13, :cond_3

    .line 52
    .line 53
    if-eq v3, v10, :cond_2

    .line 54
    .line 55
    packed-switch v3, :pswitch_data_0

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :pswitch_0
    aget-byte v7, p0, v12

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :pswitch_1
    new-instance v8, Ljava/lang/String;

    .line 63
    .line 64
    invoke-static {p0, v12, v11}, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->extractBytes([BII)[B

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-direct {v8, v2}, Ljava/lang/String;-><init>([B)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :pswitch_2
    const/16 v2, 0x10

    .line 73
    .line 74
    invoke-static {p0, v12, v11, v2, v1}, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->parseServiceUuid([BIIILjava/util/List;)I

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :pswitch_3
    const/4 v2, 0x4

    .line 79
    invoke-static {p0, v12, v11, v2, v1}, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->parseServiceUuid([BIIILjava/util/List;)I

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :pswitch_4
    invoke-static {p0, v12, v11, v14, v1}, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->parseServiceUuid([BIIILjava/util/List;)I

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :pswitch_5
    aget-byte v2, p0, v12

    .line 88
    .line 89
    and-int/lit16 v6, v2, 0xff

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_2
    add-int/lit8 v3, v2, 0x3

    .line 93
    .line 94
    aget-byte v3, p0, v3

    .line 95
    .line 96
    and-int/2addr v3, v10

    .line 97
    shl-int/lit8 v3, v3, 0x8

    .line 98
    .line 99
    aget-byte v13, p0, v12

    .line 100
    .line 101
    and-int/2addr v10, v13

    .line 102
    add-int/2addr v3, v10

    .line 103
    add-int/lit8 v2, v2, 0x4

    .line 104
    .line 105
    add-int/lit8 v9, v9, -0x3

    .line 106
    .line 107
    invoke-static {p0, v2, v9}, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->extractBytes([BII)[B

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-virtual {v4, v3, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_3
    invoke-static {p0, v12, v14}, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->extractBytes([BII)[B

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    invoke-static {v3}, Lcom/hiby/music/smartlink/tools/MyBluetoothUuid;->parseUuidFrom([B)Landroid/os/ParcelUuid;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    add-int/lit8 v2, v2, 0x4

    .line 124
    .line 125
    add-int/lit8 v9, v9, -0x3

    .line 126
    .line 127
    invoke-static {p0, v2, v9}, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->extractBytes([BII)[B

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-interface {v5, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    :goto_1
    add-int v2, v12, v11

    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_4
    :goto_2
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    if-eqz v2, :cond_5

    .line 142
    .line 143
    move-object v3, v0

    .line 144
    goto :goto_3

    .line 145
    :cond_5
    move-object v3, v1

    .line 146
    :goto_3
    new-instance v0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;

    .line 147
    .line 148
    move-object v2, v0

    .line 149
    move-object v9, p0

    .line 150
    invoke-direct/range {v2 .. v9}, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;-><init>(Ljava/util/List;Landroid/util/SparseArray;Ljava/util/Map;IILjava/lang/String;[B)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 151
    .line 152
    .line 153
    return-object v0

    .line 154
    :catch_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 155
    .line 156
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 157
    .line 158
    .line 159
    const-string v1, "unable to parse scan record: "

    .line 160
    .line 161
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-static {p0}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    const-string v1, "ScanRecordUtil"

    .line 176
    .line 177
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 178
    .line 179
    .line 180
    new-instance v0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;

    .line 181
    .line 182
    const/high16 v7, -0x80000000

    .line 183
    .line 184
    const/4 v8, 0x0

    .line 185
    const/4 v3, 0x0

    .line 186
    const/4 v4, 0x0

    .line 187
    const/4 v5, 0x0

    .line 188
    const/4 v6, -0x1

    .line 189
    move-object v2, v0

    .line 190
    move-object v9, p0

    .line 191
    invoke-direct/range {v2 .. v9}, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;-><init>(Ljava/util/List;Landroid/util/SparseArray;Ljava/util/Map;IILjava/lang/String;[B)V

    .line 192
    .line 193
    .line 194
    return-object v0

    .line 195
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static parseServiceUuid([BIIILjava/util/List;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([BIII",
            "Ljava/util/List<",
            "Landroid/os/ParcelUuid;",
            ">;)I"
        }
    .end annotation

    .line 1
    :goto_0
    if-lez p2, :cond_0

    .line 2
    .line 3
    invoke-static {p0, p1, p3}, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->extractBytes([BII)[B

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lcom/hiby/music/smartlink/tools/MyBluetoothUuid;->parseUuidFrom([B)Landroid/os/ParcelUuid;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {p4, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    sub-int/2addr p2, p3

    .line 15
    add-int/2addr p1, p3

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return p1
.end method


# virtual methods
.method public getAdvertiseFlags()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->mAdvertiseFlags:I

    .line 2
    .line 3
    return v0
.end method

.method public getBytes()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->mBytes:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public getDeviceName()Ljava/lang/String;
    .locals 1
    .annotation build Lna/g;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->mDeviceName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getManufacturerSpecificData()Landroid/util/SparseArray;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroid/util/SparseArray<",
            "[B>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->mManufacturerSpecificData:Landroid/util/SparseArray;

    return-object v0
.end method

.method public getManufacturerSpecificData(I)[B
    .locals 1
    .annotation build Lna/g;
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->mManufacturerSpecificData:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [B

    return-object p1
.end method

.method public getServiceData()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Landroid/os/ParcelUuid;",
            "[B>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->mServiceData:Ljava/util/Map;

    return-object v0
.end method

.method public getServiceData(Landroid/os/ParcelUuid;)[B
    .locals 1
    .annotation build Lna/g;
    .end annotation

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->mServiceData:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [B

    return-object p1
.end method

.method public getServiceUuids()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/os/ParcelUuid;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->mServiceUuids:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTxPowerLevel()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->mTxPowerLevel:I

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "ScanRecord [mAdvertiseFlags="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->mAdvertiseFlags:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", mServiceUuids="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->mServiceUuids:Ljava/util/List;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", mManufacturerSpecificData="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->mManufacturerSpecificData:Landroid/util/SparseArray;

    .line 32
    .line 33
    invoke-static {v1}, Lcom/hiby/music/smartlink/tools/MyBluetoothLeUtils;->toString(Landroid/util/SparseArray;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v1, ", mServiceData="

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->mServiceData:Ljava/util/Map;

    .line 46
    .line 47
    invoke-static {v1}, Lcom/hiby/music/smartlink/tools/MyBluetoothLeUtils;->toString(Ljava/util/Map;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v1, ", mTxPowerLevel="

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    iget v1, p0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->mTxPowerLevel:I

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v1, ", mDeviceName="

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    iget-object v1, p0, Lcom/hiby/music/smartlink/tools/ScanRecordUtil;->mDeviceName:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v1, "]"

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    return-object v0
.end method
