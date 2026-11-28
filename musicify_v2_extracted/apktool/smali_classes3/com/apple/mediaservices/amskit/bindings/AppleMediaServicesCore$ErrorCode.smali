.class public final enum Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "ErrorCode"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;",
        ">;"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

.field public static final enum busy:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

.field public static final enum cancelled:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

.field public static final enum exists:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

.field public static final enum failedToGetDeviceId:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

.field public static final enum fileSystemError:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

.field public static final enum inconsistentState:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

.field public static final enum invalidArgument:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

.field public static final enum invalidType:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

.field public static final enum ioError:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

.field public static final enum noBag:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

.field public static final enum noProvider:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

.field public static final enum notFound:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

.field public static final enum notSupported:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

.field public static final enum ok:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

.field public static final enum outOfMemory:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

.field public static final enum patternMatchingFailed:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

.field public static final enum permissionDenied:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

.field public static final enum playServicesUnavailable:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

.field public static final enum timeout:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

.field public static final enum unknown:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

.field public static final enum userCancelled:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

.field public static final enum valueMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;


# instance fields
.field public final value:I


# direct methods
.method private static synthetic $values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;
    .locals 23

    .line 1
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->ok:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 2
    .line 3
    sget-object v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->unknown:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 4
    .line 5
    sget-object v3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->cancelled:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 6
    .line 7
    sget-object v4, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->inconsistentState:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 8
    .line 9
    sget-object v5, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->invalidArgument:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 10
    .line 11
    sget-object v6, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->invalidType:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 12
    .line 13
    sget-object v7, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->noBag:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 14
    .line 15
    sget-object v8, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->noProvider:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 16
    .line 17
    sget-object v9, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->notFound:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 18
    .line 19
    sget-object v10, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->notSupported:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 20
    .line 21
    sget-object v11, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->timeout:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 22
    .line 23
    sget-object v12, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->userCancelled:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 24
    .line 25
    sget-object v13, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->failedToGetDeviceId:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 26
    .line 27
    sget-object v14, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->valueMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 28
    .line 29
    sget-object v15, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->outOfMemory:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 30
    .line 31
    sget-object v16, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->busy:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 32
    .line 33
    sget-object v17, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->exists:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 34
    .line 35
    sget-object v18, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->ioError:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 36
    .line 37
    sget-object v19, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->patternMatchingFailed:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 38
    .line 39
    sget-object v20, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->permissionDenied:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 40
    .line 41
    sget-object v21, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->fileSystemError:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 42
    .line 43
    sget-object v22, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->playServicesUnavailable:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 44
    .line 45
    filled-new-array/range {v1 .. v22}, [Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 2
    .line 3
    const-string v1, "ok"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->ok:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 12
    .line 13
    const/16 v1, 0x3e7

    .line 14
    .line 15
    const-string v2, "unknown"

    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->unknown:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 22
    .line 23
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 24
    .line 25
    const-string v1, "cancelled"

    .line 26
    .line 27
    const/4 v2, 0x2

    .line 28
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->cancelled:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 32
    .line 33
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 34
    .line 35
    const-string v1, "inconsistentState"

    .line 36
    .line 37
    const/4 v3, 0x3

    .line 38
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->inconsistentState:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 42
    .line 43
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 44
    .line 45
    const-string v1, "invalidArgument"

    .line 46
    .line 47
    const/4 v2, 0x4

    .line 48
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 49
    .line 50
    .line 51
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->invalidArgument:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 52
    .line 53
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 54
    .line 55
    const-string v1, "invalidType"

    .line 56
    .line 57
    const/4 v3, 0x5

    .line 58
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 59
    .line 60
    .line 61
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->invalidType:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 62
    .line 63
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 64
    .line 65
    const-string v1, "noBag"

    .line 66
    .line 67
    const/4 v2, 0x6

    .line 68
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->noBag:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 72
    .line 73
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 74
    .line 75
    const-string v1, "noProvider"

    .line 76
    .line 77
    const/4 v3, 0x7

    .line 78
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 79
    .line 80
    .line 81
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->noProvider:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 82
    .line 83
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 84
    .line 85
    const-string v1, "notFound"

    .line 86
    .line 87
    const/16 v2, 0x8

    .line 88
    .line 89
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 90
    .line 91
    .line 92
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->notFound:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 93
    .line 94
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 95
    .line 96
    const-string v1, "notSupported"

    .line 97
    .line 98
    const/16 v3, 0x9

    .line 99
    .line 100
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 101
    .line 102
    .line 103
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->notSupported:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 104
    .line 105
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 106
    .line 107
    const-string v1, "timeout"

    .line 108
    .line 109
    const/16 v2, 0xa

    .line 110
    .line 111
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 112
    .line 113
    .line 114
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->timeout:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 115
    .line 116
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 117
    .line 118
    const-string v1, "userCancelled"

    .line 119
    .line 120
    const/16 v3, 0xb

    .line 121
    .line 122
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 123
    .line 124
    .line 125
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->userCancelled:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 126
    .line 127
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 128
    .line 129
    const-string v1, "failedToGetDeviceId"

    .line 130
    .line 131
    const/16 v2, 0xc

    .line 132
    .line 133
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 134
    .line 135
    .line 136
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->failedToGetDeviceId:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 137
    .line 138
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 139
    .line 140
    const-string v1, "valueMissing"

    .line 141
    .line 142
    const/16 v3, 0xd

    .line 143
    .line 144
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 145
    .line 146
    .line 147
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->valueMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 148
    .line 149
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 150
    .line 151
    const-string v1, "outOfMemory"

    .line 152
    .line 153
    const/16 v2, 0xe

    .line 154
    .line 155
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 156
    .line 157
    .line 158
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->outOfMemory:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 159
    .line 160
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 161
    .line 162
    const-string v1, "busy"

    .line 163
    .line 164
    const/16 v3, 0xf

    .line 165
    .line 166
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 167
    .line 168
    .line 169
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->busy:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 170
    .line 171
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 172
    .line 173
    const-string v1, "exists"

    .line 174
    .line 175
    const/16 v2, 0x10

    .line 176
    .line 177
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 178
    .line 179
    .line 180
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->exists:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 181
    .line 182
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 183
    .line 184
    const-string v1, "ioError"

    .line 185
    .line 186
    const/16 v3, 0x11

    .line 187
    .line 188
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 189
    .line 190
    .line 191
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->ioError:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 192
    .line 193
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 194
    .line 195
    const-string v1, "patternMatchingFailed"

    .line 196
    .line 197
    const/16 v2, 0x12

    .line 198
    .line 199
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 200
    .line 201
    .line 202
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->patternMatchingFailed:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 203
    .line 204
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 205
    .line 206
    const-string v1, "permissionDenied"

    .line 207
    .line 208
    const/16 v3, 0x13

    .line 209
    .line 210
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 211
    .line 212
    .line 213
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->permissionDenied:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 214
    .line 215
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 216
    .line 217
    const-string v1, "fileSystemError"

    .line 218
    .line 219
    const/16 v2, 0x14

    .line 220
    .line 221
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 222
    .line 223
    .line 224
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->fileSystemError:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 225
    .line 226
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 227
    .line 228
    const-string v1, "playServicesUnavailable"

    .line 229
    .line 230
    const/16 v3, 0x15

    .line 231
    .line 232
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 233
    .line 234
    .line 235
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->playServicesUnavailable:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 236
    .line 237
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->$values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->$VALUES:[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 242
    .line 243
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

    iput p3, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->value:I

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iget p1, p3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->value:I

    iput p1, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->value:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->$VALUES:[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public intern()Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;
    .locals 6

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 8
    .line 9
    aget-object v3, v0, v2

    .line 10
    .line 11
    iget v4, v3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->value:I

    .line 12
    .line 13
    iget v5, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->value:I

    .line 14
    .line 15
    if-ne v4, v5, :cond_0

    .line 16
    .line 17
    return-object v3

    .line 18
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->intern()Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
