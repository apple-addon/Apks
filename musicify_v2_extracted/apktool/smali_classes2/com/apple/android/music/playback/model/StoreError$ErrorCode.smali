.class public final enum Lcom/apple/android/music/playback/model/StoreError$ErrorCode;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/model/StoreError;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "ErrorCode"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/playback/model/StoreError$ErrorCode;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

.field public static final enum Canceled:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

.field public static final enum CreateAccount:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

.field public static final enum FairPlayError:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

.field public static final enum FairPlayGUIDError:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

.field public static final enum FairPlayImportError:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

.field public static final enum FairPlayUnexpectedSubscriptionStatusError:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

.field public static final enum InvalidRequestContext:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

.field public static final enum MediaPlatformError:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

.field public static final enum MissingAccount:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

.field public static final enum NoError:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

.field public static final enum PlatformDenied:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

.field public static final enum SimulatorDenied:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

.field public static final enum URLBagKeyNotFound:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

.field public static final enum Unknown:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

.field public static final enum iTunesStoreError:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;


# instance fields
.field code:I


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/playback/model/StoreError$ErrorCode;
    .locals 15

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->NoError:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->Unknown:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->Canceled:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->CreateAccount:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->InvalidRequestContext:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->MissingAccount:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 12
    .line 13
    sget-object v6, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->PlatformDenied:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 14
    .line 15
    sget-object v7, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->SimulatorDenied:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 16
    .line 17
    sget-object v8, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->URLBagKeyNotFound:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 18
    .line 19
    sget-object v9, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->MediaPlatformError:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 20
    .line 21
    sget-object v10, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->iTunesStoreError:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 22
    .line 23
    sget-object v11, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->FairPlayError:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 24
    .line 25
    sget-object v12, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->FairPlayGUIDError:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 26
    .line 27
    sget-object v13, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->FairPlayImportError:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 28
    .line 29
    sget-object v14, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->FairPlayUnexpectedSubscriptionStatusError:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 30
    .line 31
    filled-new-array/range {v0 .. v14}, [Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 2
    .line 3
    const-string v1, "NoError"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->NoError:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 12
    .line 13
    const-string v1, "Unknown"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->Unknown:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 22
    .line 23
    const-string v1, "Canceled"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->Canceled:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 32
    .line 33
    const-string v1, "CreateAccount"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->CreateAccount:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 40
    .line 41
    new-instance v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 42
    .line 43
    const-string v1, "InvalidRequestContext"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->InvalidRequestContext:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 50
    .line 51
    new-instance v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 52
    .line 53
    const-string v1, "MissingAccount"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->MissingAccount:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 62
    .line 63
    const-string v1, "PlatformDenied"

    .line 64
    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 67
    .line 68
    .line 69
    sput-object v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->PlatformDenied:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 70
    .line 71
    new-instance v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 72
    .line 73
    const-string v1, "SimulatorDenied"

    .line 74
    .line 75
    const/4 v2, 0x7

    .line 76
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 77
    .line 78
    .line 79
    sput-object v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->SimulatorDenied:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 80
    .line 81
    new-instance v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 82
    .line 83
    const-string v1, "URLBagKeyNotFound"

    .line 84
    .line 85
    const/16 v2, 0x8

    .line 86
    .line 87
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 88
    .line 89
    .line 90
    sput-object v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->URLBagKeyNotFound:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 91
    .line 92
    new-instance v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 93
    .line 94
    const-string v1, "MediaPlatformError"

    .line 95
    .line 96
    const/16 v2, 0x9

    .line 97
    .line 98
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 99
    .line 100
    .line 101
    sput-object v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->MediaPlatformError:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 102
    .line 103
    new-instance v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 104
    .line 105
    const-string v1, "iTunesStoreError"

    .line 106
    .line 107
    const/16 v2, 0xa

    .line 108
    .line 109
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 110
    .line 111
    .line 112
    sput-object v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->iTunesStoreError:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 113
    .line 114
    new-instance v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 115
    .line 116
    const/16 v1, 0xb

    .line 117
    .line 118
    const/16 v2, 0x64

    .line 119
    .line 120
    const-string v3, "FairPlayError"

    .line 121
    .line 122
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 123
    .line 124
    .line 125
    sput-object v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->FairPlayError:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 126
    .line 127
    new-instance v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 128
    .line 129
    const/16 v1, 0xc

    .line 130
    .line 131
    const/16 v2, 0x65

    .line 132
    .line 133
    const-string v3, "FairPlayGUIDError"

    .line 134
    .line 135
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 136
    .line 137
    .line 138
    sput-object v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->FairPlayGUIDError:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 139
    .line 140
    new-instance v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 141
    .line 142
    const/16 v1, 0xd

    .line 143
    .line 144
    const/16 v2, 0x66

    .line 145
    .line 146
    const-string v3, "FairPlayImportError"

    .line 147
    .line 148
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 149
    .line 150
    .line 151
    sput-object v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->FairPlayImportError:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 152
    .line 153
    new-instance v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 154
    .line 155
    const/16 v1, 0xe

    .line 156
    .line 157
    const/16 v2, 0x67

    .line 158
    .line 159
    const-string v3, "FairPlayUnexpectedSubscriptionStatusError"

    .line 160
    .line 161
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;-><init>(Ljava/lang/String;II)V

    .line 162
    .line 163
    .line 164
    sput-object v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->FairPlayUnexpectedSubscriptionStatusError:Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 165
    .line 166
    invoke-static {}, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->$values()[Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    sput-object v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->$VALUES:[Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 171
    .line 172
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
    iput p3, p0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->code:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/playback/model/StoreError$ErrorCode;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/playback/model/StoreError$ErrorCode;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->$VALUES:[Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/playback/model/StoreError$ErrorCode;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public code()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/StoreError$ErrorCode;->code:I

    .line 2
    .line 3
    return p0
.end method
