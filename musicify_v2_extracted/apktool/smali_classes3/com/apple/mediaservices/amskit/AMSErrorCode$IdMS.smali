.class public final enum Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/AMSErrorCode;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/AMSErrorCode;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "IdMS"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;",
        ">;",
        "Lcom/apple/mediaservices/amskit/AMSErrorCode;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u001f\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0081\u0002\u0018\u00002\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008R\u0014\u0010#\u001a\u00020$8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008%\u0010&j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012j\u0002\u0008\u0013j\u0002\u0008\u0014j\u0002\u0008\u0015j\u0002\u0008\u0016j\u0002\u0008\u0017j\u0002\u0008\u0018j\u0002\u0008\u0019j\u0002\u0008\u001aj\u0002\u0008\u001bj\u0002\u0008\u001cj\u0002\u0008\u001dj\u0002\u0008\u001ej\u0002\u0008\u001fj\u0002\u0008 j\u0002\u0008!j\u0002\u0008\"\u00a8\u0006\'"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;",
        "Lcom/apple/mediaservices/amskit/AMSErrorCode;",
        "",
        "value",
        "",
        "<init>",
        "(Ljava/lang/String;II)V",
        "getValue",
        "()I",
        "ConfigFailed",
        "SrpInitFailed",
        "SrpCompleteFailed",
        "M2Mismatch",
        "IdmsResponseError",
        "IdmsAccountLoginFailed",
        "FetchUserInfoFailed",
        "HeartBeatFailed",
        "IdmsUpgradeFailed",
        "SecondaryAuthFailed",
        "ConfigValueMissing",
        "IdmsAccountCKLoginFailed",
        "CanCreateProfileFailed",
        "IdmsServiceError",
        "BackoffInfoMissing",
        "BackoffInfoMalformed",
        "BootstrapFailed",
        "UpgradeTokenFailed",
        "BackfillTokensFailed",
        "MissingPETToken",
        "SrpCompleteParseFailed",
        "SrpInitParseFailed",
        "SrpSPDDecodeFailed",
        "ValueMissing",
        "MissingTokenHeaders",
        "SignOutFailed",
        "category",
        "Lcom/apple/mediaservices/amskit/AMSException$Category;",
        "getCategory",
        "()Lcom/apple/mediaservices/amskit/AMSException$Category;",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum BackfillTokensFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum BackoffInfoMalformed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum BackoffInfoMissing:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum BootstrapFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum CanCreateProfileFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum ConfigFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum ConfigValueMissing:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum FetchUserInfoFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum HeartBeatFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum IdmsAccountCKLoginFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum IdmsAccountLoginFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum IdmsResponseError:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum IdmsServiceError:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum IdmsUpgradeFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum M2Mismatch:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum MissingPETToken:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum MissingTokenHeaders:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum SecondaryAuthFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum SignOutFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum SrpCompleteFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum SrpCompleteParseFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum SrpInitFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum SrpInitParseFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum SrpSPDDecodeFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum UpgradeTokenFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

.field public static final enum ValueMissing:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;


# instance fields
.field private final value:I


# direct methods
.method private static final synthetic $values()[Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;
    .locals 27

    .line 1
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->ConfigFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 2
    .line 3
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->SrpInitFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 4
    .line 5
    sget-object v3, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->SrpCompleteFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 6
    .line 7
    sget-object v4, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->M2Mismatch:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 8
    .line 9
    sget-object v5, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->IdmsResponseError:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 10
    .line 11
    sget-object v6, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->IdmsAccountLoginFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 12
    .line 13
    sget-object v7, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->FetchUserInfoFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 14
    .line 15
    sget-object v8, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->HeartBeatFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 16
    .line 17
    sget-object v9, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->IdmsUpgradeFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 18
    .line 19
    sget-object v10, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->SecondaryAuthFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 20
    .line 21
    sget-object v11, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->ConfigValueMissing:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 22
    .line 23
    sget-object v12, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->IdmsAccountCKLoginFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 24
    .line 25
    sget-object v13, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->CanCreateProfileFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 26
    .line 27
    sget-object v14, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->IdmsServiceError:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 28
    .line 29
    sget-object v15, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->BackoffInfoMissing:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 30
    .line 31
    sget-object v16, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->BackoffInfoMalformed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 32
    .line 33
    sget-object v17, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->BootstrapFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 34
    .line 35
    sget-object v18, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->UpgradeTokenFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 36
    .line 37
    sget-object v19, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->BackfillTokensFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 38
    .line 39
    sget-object v20, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->MissingPETToken:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 40
    .line 41
    sget-object v21, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->SrpCompleteParseFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 42
    .line 43
    sget-object v22, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->SrpInitParseFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 44
    .line 45
    sget-object v23, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->SrpSPDDecodeFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 46
    .line 47
    sget-object v24, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->ValueMissing:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 48
    .line 49
    sget-object v25, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->MissingTokenHeaders:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 50
    .line 51
    sget-object v26, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->SignOutFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 52
    .line 53
    filled-new-array/range {v1 .. v26}, [Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 2
    .line 3
    const/16 v1, 0x4b0

    .line 4
    .line 5
    const-string v2, "ConfigFailed"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->ConfigFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 12
    .line 13
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 14
    .line 15
    const/16 v1, 0x4b1

    .line 16
    .line 17
    const-string v2, "SrpInitFailed"

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->SrpInitFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 24
    .line 25
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 26
    .line 27
    const/16 v1, 0x4b2

    .line 28
    .line 29
    const-string v2, "SrpCompleteFailed"

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->SrpCompleteFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 36
    .line 37
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 38
    .line 39
    const/16 v1, 0x4b3

    .line 40
    .line 41
    const-string v2, "M2Mismatch"

    .line 42
    .line 43
    const/4 v3, 0x3

    .line 44
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->M2Mismatch:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 48
    .line 49
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 50
    .line 51
    const/16 v1, 0x4b4

    .line 52
    .line 53
    const-string v2, "IdmsResponseError"

    .line 54
    .line 55
    const/4 v3, 0x4

    .line 56
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->IdmsResponseError:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 62
    .line 63
    const/16 v1, 0x4b5

    .line 64
    .line 65
    const-string v2, "IdmsAccountLoginFailed"

    .line 66
    .line 67
    const/4 v3, 0x5

    .line 68
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->IdmsAccountLoginFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 72
    .line 73
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 74
    .line 75
    const/16 v1, 0x4b6

    .line 76
    .line 77
    const-string v2, "FetchUserInfoFailed"

    .line 78
    .line 79
    const/4 v3, 0x6

    .line 80
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 81
    .line 82
    .line 83
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->FetchUserInfoFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 84
    .line 85
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 86
    .line 87
    const/16 v1, 0x4b7

    .line 88
    .line 89
    const-string v2, "HeartBeatFailed"

    .line 90
    .line 91
    const/4 v3, 0x7

    .line 92
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 93
    .line 94
    .line 95
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->HeartBeatFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 96
    .line 97
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 98
    .line 99
    const/16 v1, 0x4b8

    .line 100
    .line 101
    const-string v2, "IdmsUpgradeFailed"

    .line 102
    .line 103
    const/16 v3, 0x8

    .line 104
    .line 105
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 106
    .line 107
    .line 108
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->IdmsUpgradeFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 109
    .line 110
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 111
    .line 112
    const/16 v1, 0x4b9

    .line 113
    .line 114
    const-string v2, "SecondaryAuthFailed"

    .line 115
    .line 116
    const/16 v3, 0x9

    .line 117
    .line 118
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 119
    .line 120
    .line 121
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->SecondaryAuthFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 122
    .line 123
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 124
    .line 125
    const/16 v1, 0x4ba

    .line 126
    .line 127
    const-string v2, "ConfigValueMissing"

    .line 128
    .line 129
    const/16 v3, 0xa

    .line 130
    .line 131
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 132
    .line 133
    .line 134
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->ConfigValueMissing:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 135
    .line 136
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 137
    .line 138
    const/16 v1, 0x4bb

    .line 139
    .line 140
    const-string v2, "IdmsAccountCKLoginFailed"

    .line 141
    .line 142
    const/16 v3, 0xb

    .line 143
    .line 144
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 145
    .line 146
    .line 147
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->IdmsAccountCKLoginFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 148
    .line 149
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 150
    .line 151
    const/16 v1, 0x4bc

    .line 152
    .line 153
    const-string v2, "CanCreateProfileFailed"

    .line 154
    .line 155
    const/16 v3, 0xc

    .line 156
    .line 157
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 158
    .line 159
    .line 160
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->CanCreateProfileFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 161
    .line 162
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 163
    .line 164
    const/16 v1, 0x4bd

    .line 165
    .line 166
    const-string v2, "IdmsServiceError"

    .line 167
    .line 168
    const/16 v3, 0xd

    .line 169
    .line 170
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 171
    .line 172
    .line 173
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->IdmsServiceError:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 174
    .line 175
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 176
    .line 177
    const/16 v1, 0x4be

    .line 178
    .line 179
    const-string v2, "BackoffInfoMissing"

    .line 180
    .line 181
    const/16 v3, 0xe

    .line 182
    .line 183
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 184
    .line 185
    .line 186
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->BackoffInfoMissing:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 187
    .line 188
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 189
    .line 190
    const/16 v1, 0x4bf

    .line 191
    .line 192
    const-string v2, "BackoffInfoMalformed"

    .line 193
    .line 194
    const/16 v3, 0xf

    .line 195
    .line 196
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 197
    .line 198
    .line 199
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->BackoffInfoMalformed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 200
    .line 201
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 202
    .line 203
    const/16 v1, 0x4c0

    .line 204
    .line 205
    const-string v2, "BootstrapFailed"

    .line 206
    .line 207
    const/16 v3, 0x10

    .line 208
    .line 209
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 210
    .line 211
    .line 212
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->BootstrapFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 213
    .line 214
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 215
    .line 216
    const/16 v1, 0x4c1

    .line 217
    .line 218
    const-string v2, "UpgradeTokenFailed"

    .line 219
    .line 220
    const/16 v3, 0x11

    .line 221
    .line 222
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 223
    .line 224
    .line 225
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->UpgradeTokenFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 226
    .line 227
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 228
    .line 229
    const/16 v1, 0x4c2

    .line 230
    .line 231
    const-string v2, "BackfillTokensFailed"

    .line 232
    .line 233
    const/16 v3, 0x12

    .line 234
    .line 235
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 236
    .line 237
    .line 238
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->BackfillTokensFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 239
    .line 240
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 241
    .line 242
    const/16 v1, 0x4c3

    .line 243
    .line 244
    const-string v2, "MissingPETToken"

    .line 245
    .line 246
    const/16 v3, 0x13

    .line 247
    .line 248
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 249
    .line 250
    .line 251
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->MissingPETToken:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 252
    .line 253
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 254
    .line 255
    const/16 v1, 0x4c4

    .line 256
    .line 257
    const-string v2, "SrpCompleteParseFailed"

    .line 258
    .line 259
    const/16 v3, 0x14

    .line 260
    .line 261
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 262
    .line 263
    .line 264
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->SrpCompleteParseFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 265
    .line 266
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 267
    .line 268
    const/16 v1, 0x4c5

    .line 269
    .line 270
    const-string v2, "SrpInitParseFailed"

    .line 271
    .line 272
    const/16 v3, 0x15

    .line 273
    .line 274
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 275
    .line 276
    .line 277
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->SrpInitParseFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 278
    .line 279
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 280
    .line 281
    const/16 v1, 0x4c6

    .line 282
    .line 283
    const-string v2, "SrpSPDDecodeFailed"

    .line 284
    .line 285
    const/16 v3, 0x16

    .line 286
    .line 287
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 288
    .line 289
    .line 290
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->SrpSPDDecodeFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 291
    .line 292
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 293
    .line 294
    const/16 v1, 0x4c7

    .line 295
    .line 296
    const-string v2, "ValueMissing"

    .line 297
    .line 298
    const/16 v3, 0x17

    .line 299
    .line 300
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 301
    .line 302
    .line 303
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->ValueMissing:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 304
    .line 305
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 306
    .line 307
    const/16 v1, 0x4c8

    .line 308
    .line 309
    const-string v2, "MissingTokenHeaders"

    .line 310
    .line 311
    const/16 v3, 0x18

    .line 312
    .line 313
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 314
    .line 315
    .line 316
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->MissingTokenHeaders:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 317
    .line 318
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 319
    .line 320
    const/16 v1, 0x4c9

    .line 321
    .line 322
    const-string v2, "SignOutFailed"

    .line 323
    .line 324
    const/16 v3, 0x19

    .line 325
    .line 326
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;-><init>(Ljava/lang/String;II)V

    .line 327
    .line 328
    .line 329
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->SignOutFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 330
    .line 331
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->$values()[Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->$VALUES:[Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 336
    .line 337
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 338
    .line 339
    .line 340
    move-result-object v0

    .line 341
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->$ENTRIES:Lhi/a;

    .line 342
    .line 343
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
    iput p3, p0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static getEntries()Lhi/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lhi/a<",
            "Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->$VALUES:[Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getCategory()Lcom/apple/mediaservices/amskit/AMSException$Category;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amskit/AMSException$Category;->Idms:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 2
    .line 3
    return-object p0
.end method

.method public getValue()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->value:I

    .line 2
    .line 3
    return p0
.end method
