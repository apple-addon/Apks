.class public final enum Lcom/hiby/uatlib/UATlib$UATlibMassage;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/uatlib/UATlib;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "UATlibMassage"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/hiby/uatlib/UATlib$UATlibMassage;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/hiby/uatlib/UATlib$UATlibMassage;

.field public static final enum AllowBufferSizeUpdated:Lcom/hiby/uatlib/UATlib$UATlibMassage;

.field public static final enum AllowFrameSizeUpdate:Lcom/hiby/uatlib/UATlib$UATlibMassage;

.field public static final enum ButtonNotify:Lcom/hiby/uatlib/UATlib$UATlibMassage;

.field public static final enum DeviceConnected:Lcom/hiby/uatlib/UATlib$UATlibMassage;

.field public static final enum DeviceDisconnected:Lcom/hiby/uatlib/UATlib$UATlibMassage;

.field public static final enum EndOfTryConnectToUATlibDevice:Lcom/hiby/uatlib/UATlib$UATlibMassage;

.field public static final enum FileTransferEnd:Lcom/hiby/uatlib/UATlib$UATlibMassage;

.field public static final enum InvalidMassage:Lcom/hiby/uatlib/UATlib$UATlibMassage;

.field public static final enum ResetStream:Lcom/hiby/uatlib/UATlib$UATlibMassage;

.field public static final enum SessionOpenSuccess:Lcom/hiby/uatlib/UATlib$UATlibMassage;

.field public static final enum StartTryConnectToUATlibDevice:Lcom/hiby/uatlib/UATlib$UATlibMassage;

.field public static final enum StreamStatusChanged:Lcom/hiby/uatlib/UATlib$UATlibMassage;

.field public static final enum TestResultNotify:Lcom/hiby/uatlib/UATlib$UATlibMassage;

.field public static final enum VolumeUpdated:Lcom/hiby/uatlib/UATlib$UATlibMassage;


# instance fields
.field public final id:I


# direct methods
.method private static synthetic $values()[Lcom/hiby/uatlib/UATlib$UATlibMassage;
    .locals 3

    .line 1
    const/16 v0, 0xe

    .line 2
    .line 3
    new-array v0, v0, [Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 4
    .line 5
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibMassage;->DeviceConnected:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    aput-object v1, v0, v2

    .line 9
    .line 10
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibMassage;->DeviceDisconnected:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    aput-object v1, v0, v2

    .line 14
    .line 15
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibMassage;->StreamStatusChanged:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    aput-object v1, v0, v2

    .line 19
    .line 20
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibMassage;->SessionOpenSuccess:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 21
    .line 22
    const/4 v2, 0x3

    .line 23
    aput-object v1, v0, v2

    .line 24
    .line 25
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibMassage;->VolumeUpdated:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 26
    .line 27
    const/4 v2, 0x4

    .line 28
    aput-object v1, v0, v2

    .line 29
    .line 30
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibMassage;->ButtonNotify:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 31
    .line 32
    const/4 v2, 0x5

    .line 33
    aput-object v1, v0, v2

    .line 34
    .line 35
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibMassage;->TestResultNotify:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 36
    .line 37
    const/4 v2, 0x6

    .line 38
    aput-object v1, v0, v2

    .line 39
    .line 40
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibMassage;->AllowBufferSizeUpdated:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 41
    .line 42
    const/4 v2, 0x7

    .line 43
    aput-object v1, v0, v2

    .line 44
    .line 45
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibMassage;->FileTransferEnd:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 46
    .line 47
    const/16 v2, 0x8

    .line 48
    .line 49
    aput-object v1, v0, v2

    .line 50
    .line 51
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibMassage;->AllowFrameSizeUpdate:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 52
    .line 53
    const/16 v2, 0x9

    .line 54
    .line 55
    aput-object v1, v0, v2

    .line 56
    .line 57
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibMassage;->ResetStream:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 58
    .line 59
    const/16 v2, 0xa

    .line 60
    .line 61
    aput-object v1, v0, v2

    .line 62
    .line 63
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibMassage;->StartTryConnectToUATlibDevice:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 64
    .line 65
    const/16 v2, 0xb

    .line 66
    .line 67
    aput-object v1, v0, v2

    .line 68
    .line 69
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibMassage;->EndOfTryConnectToUATlibDevice:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 70
    .line 71
    const/16 v2, 0xc

    .line 72
    .line 73
    aput-object v1, v0, v2

    .line 74
    .line 75
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibMassage;->InvalidMassage:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 76
    .line 77
    const/16 v2, 0xd

    .line 78
    .line 79
    aput-object v1, v0, v2

    .line 80
    .line 81
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 2
    .line 3
    const-string v1, "DeviceConnected"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lcom/hiby/uatlib/UATlib$UATlibMassage;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->DeviceConnected:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 11
    .line 12
    new-instance v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 13
    .line 14
    const-string v1, "DeviceDisconnected"

    .line 15
    .line 16
    const/4 v4, 0x2

    .line 17
    invoke-direct {v0, v1, v3, v4}, Lcom/hiby/uatlib/UATlib$UATlibMassage;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->DeviceDisconnected:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 21
    .line 22
    new-instance v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 23
    .line 24
    const-string v1, "StreamStatusChanged"

    .line 25
    .line 26
    const/4 v3, 0x3

    .line 27
    invoke-direct {v0, v1, v4, v3}, Lcom/hiby/uatlib/UATlib$UATlibMassage;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->StreamStatusChanged:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 31
    .line 32
    new-instance v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 33
    .line 34
    const-string v1, "SessionOpenSuccess"

    .line 35
    .line 36
    const/4 v4, 0x4

    .line 37
    invoke-direct {v0, v1, v3, v4}, Lcom/hiby/uatlib/UATlib$UATlibMassage;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->SessionOpenSuccess:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 41
    .line 42
    new-instance v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 43
    .line 44
    const-string v1, "VolumeUpdated"

    .line 45
    .line 46
    const/4 v3, 0x5

    .line 47
    invoke-direct {v0, v1, v4, v3}, Lcom/hiby/uatlib/UATlib$UATlibMassage;-><init>(Ljava/lang/String;II)V

    .line 48
    .line 49
    .line 50
    sput-object v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->VolumeUpdated:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 51
    .line 52
    new-instance v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 53
    .line 54
    const-string v1, "ButtonNotify"

    .line 55
    .line 56
    const/4 v4, 0x6

    .line 57
    invoke-direct {v0, v1, v3, v4}, Lcom/hiby/uatlib/UATlib$UATlibMassage;-><init>(Ljava/lang/String;II)V

    .line 58
    .line 59
    .line 60
    sput-object v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->ButtonNotify:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 61
    .line 62
    new-instance v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 63
    .line 64
    const-string v1, "TestResultNotify"

    .line 65
    .line 66
    const/4 v3, 0x7

    .line 67
    invoke-direct {v0, v1, v4, v3}, Lcom/hiby/uatlib/UATlib$UATlibMassage;-><init>(Ljava/lang/String;II)V

    .line 68
    .line 69
    .line 70
    sput-object v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->TestResultNotify:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 71
    .line 72
    new-instance v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 73
    .line 74
    const-string v1, "AllowBufferSizeUpdated"

    .line 75
    .line 76
    const/16 v4, 0x8

    .line 77
    .line 78
    invoke-direct {v0, v1, v3, v4}, Lcom/hiby/uatlib/UATlib$UATlibMassage;-><init>(Ljava/lang/String;II)V

    .line 79
    .line 80
    .line 81
    sput-object v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->AllowBufferSizeUpdated:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 82
    .line 83
    new-instance v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 84
    .line 85
    const-string v1, "FileTransferEnd"

    .line 86
    .line 87
    const/16 v3, 0x9

    .line 88
    .line 89
    invoke-direct {v0, v1, v4, v3}, Lcom/hiby/uatlib/UATlib$UATlibMassage;-><init>(Ljava/lang/String;II)V

    .line 90
    .line 91
    .line 92
    sput-object v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->FileTransferEnd:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 93
    .line 94
    new-instance v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 95
    .line 96
    const-string v1, "AllowFrameSizeUpdate"

    .line 97
    .line 98
    const/16 v4, 0xa

    .line 99
    .line 100
    invoke-direct {v0, v1, v3, v4}, Lcom/hiby/uatlib/UATlib$UATlibMassage;-><init>(Ljava/lang/String;II)V

    .line 101
    .line 102
    .line 103
    sput-object v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->AllowFrameSizeUpdate:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 104
    .line 105
    new-instance v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 106
    .line 107
    const-string v1, "ResetStream"

    .line 108
    .line 109
    const/16 v3, 0xb

    .line 110
    .line 111
    invoke-direct {v0, v1, v4, v3}, Lcom/hiby/uatlib/UATlib$UATlibMassage;-><init>(Ljava/lang/String;II)V

    .line 112
    .line 113
    .line 114
    sput-object v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->ResetStream:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 115
    .line 116
    new-instance v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 117
    .line 118
    const-string v1, "StartTryConnectToUATlibDevice"

    .line 119
    .line 120
    const/16 v4, 0xc

    .line 121
    .line 122
    invoke-direct {v0, v1, v3, v4}, Lcom/hiby/uatlib/UATlib$UATlibMassage;-><init>(Ljava/lang/String;II)V

    .line 123
    .line 124
    .line 125
    sput-object v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->StartTryConnectToUATlibDevice:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 126
    .line 127
    new-instance v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 128
    .line 129
    const-string v1, "EndOfTryConnectToUATlibDevice"

    .line 130
    .line 131
    const/16 v3, 0xd

    .line 132
    .line 133
    invoke-direct {v0, v1, v4, v3}, Lcom/hiby/uatlib/UATlib$UATlibMassage;-><init>(Ljava/lang/String;II)V

    .line 134
    .line 135
    .line 136
    sput-object v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->EndOfTryConnectToUATlibDevice:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 137
    .line 138
    new-instance v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 139
    .line 140
    const-string v1, "InvalidMassage"

    .line 141
    .line 142
    invoke-direct {v0, v1, v3, v2}, Lcom/hiby/uatlib/UATlib$UATlibMassage;-><init>(Ljava/lang/String;II)V

    .line 143
    .line 144
    .line 145
    sput-object v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->InvalidMassage:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 146
    .line 147
    invoke-static {}, Lcom/hiby/uatlib/UATlib$UATlibMassage;->$values()[Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    sput-object v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->$VALUES:[Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 152
    .line 153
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
    iput p3, p0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->id:I

    .line 5
    .line 6
    return-void
.end method

.method public static convert(I)Lcom/hiby/uatlib/UATlib$UATlibMassage;
    .locals 0

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    sget-object p0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->InvalidMassage:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 5
    .line 6
    return-object p0

    .line 7
    :pswitch_0
    sget-object p0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->EndOfTryConnectToUATlibDevice:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 8
    .line 9
    return-object p0

    .line 10
    :pswitch_1
    sget-object p0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->StartTryConnectToUATlibDevice:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 11
    .line 12
    return-object p0

    .line 13
    :pswitch_2
    sget-object p0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->ResetStream:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 14
    .line 15
    return-object p0

    .line 16
    :pswitch_3
    sget-object p0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->AllowFrameSizeUpdate:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 17
    .line 18
    return-object p0

    .line 19
    :pswitch_4
    sget-object p0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->FileTransferEnd:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 20
    .line 21
    return-object p0

    .line 22
    :pswitch_5
    sget-object p0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->AllowBufferSizeUpdated:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 23
    .line 24
    return-object p0

    .line 25
    :pswitch_6
    sget-object p0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->TestResultNotify:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_7
    sget-object p0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->ButtonNotify:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 29
    .line 30
    return-object p0

    .line 31
    :pswitch_8
    sget-object p0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->VolumeUpdated:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_9
    sget-object p0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->SessionOpenSuccess:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 35
    .line 36
    return-object p0

    .line 37
    :pswitch_a
    sget-object p0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->StreamStatusChanged:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 38
    .line 39
    return-object p0

    .line 40
    :pswitch_b
    sget-object p0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->DeviceDisconnected:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 41
    .line 42
    return-object p0

    .line 43
    :pswitch_c
    sget-object p0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->DeviceConnected:Lcom/hiby/uatlib/UATlib$UATlibMassage;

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

.method public static valueOf(Ljava/lang/String;)Lcom/hiby/uatlib/UATlib$UATlibMassage;
    .locals 1

    .line 1
    const-class v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/hiby/uatlib/UATlib$UATlibMassage;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->$VALUES:[Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/hiby/uatlib/UATlib$UATlibMassage;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 8
    .line 9
    return-object v0
.end method
