.class public final enum Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "SmbMessage"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

.field public static final enum CONNECTION_FAILED:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

.field public static final enum CONNECT_REFUSED:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

.field public static final enum ERR_SMBV1_NOT_SUPPORTED:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

.field public static final enum IS_ANONYMOUS:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

.field public static final enum NO_PERMISION:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

.field public static final enum PASSWORD_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

.field public static final enum PASSWORD_ERROR_NO_TOAST:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

.field public static final enum PATH_NULL:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

.field public static final enum SHARE_NOT_SUPPORTED:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

.field public static final enum STATUS_BAD_NETWORK_NAME:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

.field public static final enum STATUS_NOT_A_DIRECTORY:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

.field public static final enum STATUS_REQUEST_NOT_ACCEPTED:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

.field public static final enum SUCCESS:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

.field public static final enum TIMEOUT:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

.field public static final enum UNKNOWN_HOST:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

.field public static final enum UNKNOW_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;


# instance fields
.field private ex:Ljava/lang/Exception;


# direct methods
.method private static synthetic $values()[Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;
    .locals 3

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    new-array v0, v0, [Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 4
    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->SUCCESS:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    aput-object v1, v0, v2

    .line 9
    .line 10
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->CONNECT_REFUSED:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    aput-object v1, v0, v2

    .line 14
    .line 15
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->NO_PERMISION:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    aput-object v1, v0, v2

    .line 19
    .line 20
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->PASSWORD_ERROR_NO_TOAST:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 21
    .line 22
    const/4 v2, 0x3

    .line 23
    aput-object v1, v0, v2

    .line 24
    .line 25
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->PASSWORD_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 26
    .line 27
    const/4 v2, 0x4

    .line 28
    aput-object v1, v0, v2

    .line 29
    .line 30
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->UNKNOW_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 31
    .line 32
    const/4 v2, 0x5

    .line 33
    aput-object v1, v0, v2

    .line 34
    .line 35
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->PATH_NULL:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 36
    .line 37
    const/4 v2, 0x6

    .line 38
    aput-object v1, v0, v2

    .line 39
    .line 40
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->TIMEOUT:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 41
    .line 42
    const/4 v2, 0x7

    .line 43
    aput-object v1, v0, v2

    .line 44
    .line 45
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->CONNECTION_FAILED:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 46
    .line 47
    const/16 v2, 0x8

    .line 48
    .line 49
    aput-object v1, v0, v2

    .line 50
    .line 51
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->ERR_SMBV1_NOT_SUPPORTED:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 52
    .line 53
    const/16 v2, 0x9

    .line 54
    .line 55
    aput-object v1, v0, v2

    .line 56
    .line 57
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->STATUS_REQUEST_NOT_ACCEPTED:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 58
    .line 59
    const/16 v2, 0xa

    .line 60
    .line 61
    aput-object v1, v0, v2

    .line 62
    .line 63
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->IS_ANONYMOUS:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 64
    .line 65
    const/16 v2, 0xb

    .line 66
    .line 67
    aput-object v1, v0, v2

    .line 68
    .line 69
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->STATUS_BAD_NETWORK_NAME:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 70
    .line 71
    const/16 v2, 0xc

    .line 72
    .line 73
    aput-object v1, v0, v2

    .line 74
    .line 75
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->SHARE_NOT_SUPPORTED:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 76
    .line 77
    const/16 v2, 0xd

    .line 78
    .line 79
    aput-object v1, v0, v2

    .line 80
    .line 81
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->UNKNOWN_HOST:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 82
    .line 83
    const/16 v2, 0xe

    .line 84
    .line 85
    aput-object v1, v0, v2

    .line 86
    .line 87
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->STATUS_NOT_A_DIRECTORY:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 88
    .line 89
    const/16 v2, 0xf

    .line 90
    .line 91
    aput-object v1, v0, v2

    .line 92
    .line 93
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 2
    .line 3
    const-string v1, "SUCCESS"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;-><init>(Ljava/lang/String;ILjava/lang/Exception;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->SUCCESS:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 13
    .line 14
    const-string v1, "CONNECT_REFUSED"

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;-><init>(Ljava/lang/String;ILjava/lang/Exception;)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->CONNECT_REFUSED:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 21
    .line 22
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 23
    .line 24
    const-string v1, "NO_PERMISION"

    .line 25
    .line 26
    const/4 v2, 0x2

    .line 27
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;-><init>(Ljava/lang/String;ILjava/lang/Exception;)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->NO_PERMISION:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 31
    .line 32
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 33
    .line 34
    const-string v1, "PASSWORD_ERROR_NO_TOAST"

    .line 35
    .line 36
    const/4 v2, 0x3

    .line 37
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;-><init>(Ljava/lang/String;ILjava/lang/Exception;)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->PASSWORD_ERROR_NO_TOAST:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 41
    .line 42
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 43
    .line 44
    const-string v1, "PASSWORD_ERROR"

    .line 45
    .line 46
    const/4 v2, 0x4

    .line 47
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;-><init>(Ljava/lang/String;ILjava/lang/Exception;)V

    .line 48
    .line 49
    .line 50
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->PASSWORD_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 51
    .line 52
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 53
    .line 54
    const-string v1, "UNKNOW_ERROR"

    .line 55
    .line 56
    const/4 v2, 0x5

    .line 57
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;-><init>(Ljava/lang/String;ILjava/lang/Exception;)V

    .line 58
    .line 59
    .line 60
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->UNKNOW_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 61
    .line 62
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 63
    .line 64
    const-string v1, "PATH_NULL"

    .line 65
    .line 66
    const/4 v2, 0x6

    .line 67
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;-><init>(Ljava/lang/String;ILjava/lang/Exception;)V

    .line 68
    .line 69
    .line 70
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->PATH_NULL:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 71
    .line 72
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 73
    .line 74
    const-string v1, "TIMEOUT"

    .line 75
    .line 76
    const/4 v2, 0x7

    .line 77
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;-><init>(Ljava/lang/String;ILjava/lang/Exception;)V

    .line 78
    .line 79
    .line 80
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->TIMEOUT:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 81
    .line 82
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 83
    .line 84
    const-string v1, "CONNECTION_FAILED"

    .line 85
    .line 86
    const/16 v2, 0x8

    .line 87
    .line 88
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;-><init>(Ljava/lang/String;ILjava/lang/Exception;)V

    .line 89
    .line 90
    .line 91
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->CONNECTION_FAILED:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 92
    .line 93
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 94
    .line 95
    const-string v1, "ERR_SMBV1_NOT_SUPPORTED"

    .line 96
    .line 97
    const/16 v2, 0x9

    .line 98
    .line 99
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;-><init>(Ljava/lang/String;ILjava/lang/Exception;)V

    .line 100
    .line 101
    .line 102
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->ERR_SMBV1_NOT_SUPPORTED:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 103
    .line 104
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 105
    .line 106
    const-string v1, "STATUS_REQUEST_NOT_ACCEPTED"

    .line 107
    .line 108
    const/16 v2, 0xa

    .line 109
    .line 110
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;-><init>(Ljava/lang/String;ILjava/lang/Exception;)V

    .line 111
    .line 112
    .line 113
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->STATUS_REQUEST_NOT_ACCEPTED:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 114
    .line 115
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 116
    .line 117
    const-string v1, "IS_ANONYMOUS"

    .line 118
    .line 119
    const/16 v2, 0xb

    .line 120
    .line 121
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;-><init>(Ljava/lang/String;ILjava/lang/Exception;)V

    .line 122
    .line 123
    .line 124
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->IS_ANONYMOUS:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 125
    .line 126
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 127
    .line 128
    const-string v1, "STATUS_BAD_NETWORK_NAME"

    .line 129
    .line 130
    const/16 v2, 0xc

    .line 131
    .line 132
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;-><init>(Ljava/lang/String;ILjava/lang/Exception;)V

    .line 133
    .line 134
    .line 135
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->STATUS_BAD_NETWORK_NAME:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 136
    .line 137
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 138
    .line 139
    const-string v1, "SHARE_NOT_SUPPORTED"

    .line 140
    .line 141
    const/16 v2, 0xd

    .line 142
    .line 143
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;-><init>(Ljava/lang/String;ILjava/lang/Exception;)V

    .line 144
    .line 145
    .line 146
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->SHARE_NOT_SUPPORTED:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 147
    .line 148
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 149
    .line 150
    const-string v1, "UNKNOWN_HOST"

    .line 151
    .line 152
    const/16 v2, 0xe

    .line 153
    .line 154
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;-><init>(Ljava/lang/String;ILjava/lang/Exception;)V

    .line 155
    .line 156
    .line 157
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->UNKNOWN_HOST:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 158
    .line 159
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 160
    .line 161
    const-string v1, "STATUS_NOT_A_DIRECTORY"

    .line 162
    .line 163
    const/16 v2, 0xf

    .line 164
    .line 165
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;-><init>(Ljava/lang/String;ILjava/lang/Exception;)V

    .line 166
    .line 167
    .line 168
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->STATUS_NOT_A_DIRECTORY:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 169
    .line 170
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->$values()[Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->$VALUES:[Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 175
    .line 176
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/Exception;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Exception;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->ex:Ljava/lang/Exception;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;)Ljava/lang/Exception;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->ex:Ljava/lang/Exception;

    .line 2
    .line 3
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->$VALUES:[Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getEx()Ljava/lang/Exception;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->ex:Ljava/lang/Exception;

    .line 2
    .line 3
    return-object v0
.end method

.method public setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->ex:Ljava/lang/Exception;

    .line 2
    .line 3
    return-object p0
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
    const-string v1, "SmbMessage{ex=\'"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->ex:Ljava/lang/Exception;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const/16 v1, 0x27

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const/16 v1, 0x7d

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    return-object v0
.end method
