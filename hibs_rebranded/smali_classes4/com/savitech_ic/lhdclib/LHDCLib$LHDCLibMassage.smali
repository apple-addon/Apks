.class public final enum Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/savitech_ic/lhdclib/LHDCLib;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "LHDCLibMassage"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

.field public static final enum AllowBufferSizeUpdated:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

.field public static final enum AllowFrameSizeUpdate:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

.field public static final enum ButtonNotify:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

.field public static final enum DeviceConnected:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

.field public static final enum DeviceDisconnected:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

.field public static final enum EndOfTryConnectToLHDCDevice:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

.field public static final enum FileTransferEnd:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

.field public static final enum InvalidMassage:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

.field public static final enum ResetStream:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

.field public static final enum SessionOpenSuccess:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

.field public static final enum StartTryConnectToLHDCDevice:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

.field public static final enum StreamStatusChanged:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

.field public static final enum TestResultNotify:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

.field public static final enum VolumeUpdated:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;


# instance fields
.field public final id:I


# direct methods
.method static constructor <clinit>()V
    .locals 17

    .line 1
    new-instance v0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 2
    .line 3
    const-string v1, "DeviceConnected"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->DeviceConnected:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 11
    .line 12
    new-instance v1, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 13
    .line 14
    const-string v4, "DeviceDisconnected"

    .line 15
    .line 16
    const/4 v5, 0x2

    .line 17
    invoke-direct {v1, v4, v3, v5}, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->DeviceDisconnected:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 21
    .line 22
    new-instance v4, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 23
    .line 24
    const-string v6, "StreamStatusChanged"

    .line 25
    .line 26
    const/4 v7, 0x3

    .line 27
    invoke-direct {v4, v6, v5, v7}, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v4, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->StreamStatusChanged:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 31
    .line 32
    new-instance v6, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 33
    .line 34
    const-string v8, "SessionOpenSuccess"

    .line 35
    .line 36
    const/4 v9, 0x4

    .line 37
    invoke-direct {v6, v8, v7, v9}, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v6, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->SessionOpenSuccess:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 41
    .line 42
    new-instance v8, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 43
    .line 44
    const-string v10, "VolumeUpdated"

    .line 45
    .line 46
    const/4 v11, 0x5

    .line 47
    invoke-direct {v8, v10, v9, v11}, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;-><init>(Ljava/lang/String;II)V

    .line 48
    .line 49
    .line 50
    sput-object v8, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->VolumeUpdated:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 51
    .line 52
    new-instance v10, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 53
    .line 54
    const-string v12, "ButtonNotify"

    .line 55
    .line 56
    const/4 v13, 0x6

    .line 57
    invoke-direct {v10, v12, v11, v13}, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;-><init>(Ljava/lang/String;II)V

    .line 58
    .line 59
    .line 60
    sput-object v10, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->ButtonNotify:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 61
    .line 62
    new-instance v12, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 63
    .line 64
    const-string v14, "TestResultNotify"

    .line 65
    .line 66
    const/4 v15, 0x7

    .line 67
    invoke-direct {v12, v14, v13, v15}, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;-><init>(Ljava/lang/String;II)V

    .line 68
    .line 69
    .line 70
    sput-object v12, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->TestResultNotify:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 71
    .line 72
    new-instance v14, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 73
    .line 74
    const-string v13, "AllowBufferSizeUpdated"

    .line 75
    .line 76
    const/16 v11, 0x8

    .line 77
    .line 78
    invoke-direct {v14, v13, v15, v11}, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;-><init>(Ljava/lang/String;II)V

    .line 79
    .line 80
    .line 81
    sput-object v14, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->AllowBufferSizeUpdated:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 82
    .line 83
    new-instance v13, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 84
    .line 85
    const-string v15, "FileTransferEnd"

    .line 86
    .line 87
    const/16 v9, 0x9

    .line 88
    .line 89
    invoke-direct {v13, v15, v11, v9}, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;-><init>(Ljava/lang/String;II)V

    .line 90
    .line 91
    .line 92
    sput-object v13, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->FileTransferEnd:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 93
    .line 94
    new-instance v15, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 95
    .line 96
    const-string v11, "AllowFrameSizeUpdate"

    .line 97
    .line 98
    const/16 v7, 0xa

    .line 99
    .line 100
    invoke-direct {v15, v11, v9, v7}, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;-><init>(Ljava/lang/String;II)V

    .line 101
    .line 102
    .line 103
    sput-object v15, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->AllowFrameSizeUpdate:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 104
    .line 105
    new-instance v11, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 106
    .line 107
    const-string v9, "ResetStream"

    .line 108
    .line 109
    const/16 v5, 0xb

    .line 110
    .line 111
    invoke-direct {v11, v9, v7, v5}, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;-><init>(Ljava/lang/String;II)V

    .line 112
    .line 113
    .line 114
    sput-object v11, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->ResetStream:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 115
    .line 116
    new-instance v9, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 117
    .line 118
    const-string v7, "StartTryConnectToLHDCDevice"

    .line 119
    .line 120
    const/16 v3, 0xc

    .line 121
    .line 122
    invoke-direct {v9, v7, v5, v3}, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;-><init>(Ljava/lang/String;II)V

    .line 123
    .line 124
    .line 125
    sput-object v9, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->StartTryConnectToLHDCDevice:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 126
    .line 127
    new-instance v7, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 128
    .line 129
    const-string v5, "EndOfTryConnectToLHDCDevice"

    .line 130
    .line 131
    const/16 v2, 0xd

    .line 132
    .line 133
    invoke-direct {v7, v5, v3, v2}, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;-><init>(Ljava/lang/String;II)V

    .line 134
    .line 135
    .line 136
    sput-object v7, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->EndOfTryConnectToLHDCDevice:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 137
    .line 138
    new-instance v5, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 139
    .line 140
    const-string v3, "InvalidMassage"

    .line 141
    .line 142
    move-object/from16 v16, v7

    .line 143
    .line 144
    const/4 v7, 0x0

    .line 145
    invoke-direct {v5, v3, v2, v7}, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;-><init>(Ljava/lang/String;II)V

    .line 146
    .line 147
    .line 148
    sput-object v5, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->InvalidMassage:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 149
    .line 150
    const/16 v3, 0xe

    .line 151
    .line 152
    new-array v3, v3, [Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 153
    .line 154
    aput-object v0, v3, v7

    .line 155
    .line 156
    const/4 v0, 0x1

    .line 157
    aput-object v1, v3, v0

    .line 158
    .line 159
    const/4 v0, 0x2

    .line 160
    aput-object v4, v3, v0

    .line 161
    .line 162
    const/4 v0, 0x3

    .line 163
    aput-object v6, v3, v0

    .line 164
    .line 165
    const/4 v0, 0x4

    .line 166
    aput-object v8, v3, v0

    .line 167
    .line 168
    const/4 v0, 0x5

    .line 169
    aput-object v10, v3, v0

    .line 170
    .line 171
    const/4 v0, 0x6

    .line 172
    aput-object v12, v3, v0

    .line 173
    .line 174
    const/4 v0, 0x7

    .line 175
    aput-object v14, v3, v0

    .line 176
    .line 177
    const/16 v0, 0x8

    .line 178
    .line 179
    aput-object v13, v3, v0

    .line 180
    .line 181
    const/16 v0, 0x9

    .line 182
    .line 183
    aput-object v15, v3, v0

    .line 184
    .line 185
    const/16 v0, 0xa

    .line 186
    .line 187
    aput-object v11, v3, v0

    .line 188
    .line 189
    const/16 v0, 0xb

    .line 190
    .line 191
    aput-object v9, v3, v0

    .line 192
    .line 193
    const/16 v0, 0xc

    .line 194
    .line 195
    aput-object v16, v3, v0

    .line 196
    .line 197
    aput-object v5, v3, v2

    .line 198
    .line 199
    sput-object v3, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->$VALUES:[Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 200
    .line 201
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->id:I

    .line 5
    .line 6
    return-void
.end method

.method public static convert(I)Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;
    .locals 0

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->InvalidMassage:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 5
    .line 6
    return-object p0

    .line 7
    :pswitch_0
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->EndOfTryConnectToLHDCDevice:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 8
    .line 9
    return-object p0

    .line 10
    :pswitch_1
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->StartTryConnectToLHDCDevice:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 11
    .line 12
    return-object p0

    .line 13
    :pswitch_2
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->ResetStream:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 14
    .line 15
    return-object p0

    .line 16
    :pswitch_3
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->AllowFrameSizeUpdate:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 17
    .line 18
    return-object p0

    .line 19
    :pswitch_4
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->FileTransferEnd:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 20
    .line 21
    return-object p0

    .line 22
    :pswitch_5
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->AllowBufferSizeUpdated:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 23
    .line 24
    return-object p0

    .line 25
    :pswitch_6
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->TestResultNotify:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_7
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->ButtonNotify:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 29
    .line 30
    return-object p0

    .line 31
    :pswitch_8
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->VolumeUpdated:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_9
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->SessionOpenSuccess:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 35
    .line 36
    return-object p0

    .line 37
    :pswitch_a
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->StreamStatusChanged:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 38
    .line 39
    return-object p0

    .line 40
    :pswitch_b
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->DeviceDisconnected:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 41
    .line 42
    return-object p0

    .line 43
    :pswitch_c
    sget-object p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->DeviceConnected:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 44
    .line 45
    return-object p0

    .line 46
    nop

    .line 47
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;
    .locals 1

    .line 1
    const-class v0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;
    .locals 1

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->$VALUES:[Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 8
    .line 9
    return-object v0
.end method
