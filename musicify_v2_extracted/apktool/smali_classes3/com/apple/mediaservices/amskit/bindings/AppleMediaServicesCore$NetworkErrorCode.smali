.class public final enum Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "NetworkErrorCode"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;",
        ">;"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

.field public static final enum bodyNotObjectType:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

.field public static final enum failedToConnect:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

.field public static final enum financeError:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

.field public static final enum invalidBody:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

.field public static final enum invalidRequest:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

.field public static final enum invalidResponse:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

.field public static final enum maxRetryCount:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

.field public static final enum missingRedirectHeaderValue:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

.field public static final enum missingSignedActionField:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

.field public static final enum missingSignedActionHeaders:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

.field public static final enum networkInitFailed:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

.field public static final enum notTrusted:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

.field public static final enum tryAgainLater:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

.field public static final enum unknownContentType:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;


# instance fields
.field public final value:I


# direct methods
.method private static synthetic $values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;
    .locals 14

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->invalidRequest:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->invalidResponse:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->unknownContentType:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->bodyNotObjectType:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->financeError:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->maxRetryCount:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 12
    .line 13
    sget-object v6, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->notTrusted:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 14
    .line 15
    sget-object v7, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->failedToConnect:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 16
    .line 17
    sget-object v8, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->invalidBody:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 18
    .line 19
    sget-object v9, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->missingSignedActionHeaders:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 20
    .line 21
    sget-object v10, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->missingSignedActionField:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 22
    .line 23
    sget-object v11, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->missingRedirectHeaderValue:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 24
    .line 25
    sget-object v12, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->networkInitFailed:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 26
    .line 27
    sget-object v13, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->tryAgainLater:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 28
    .line 29
    filled-new-array/range {v0 .. v13}, [Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/16 v2, 0x12c

    .line 5
    .line 6
    const-string v3, "invalidRequest"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;-><init>(Ljava/lang/String;II)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->invalidRequest:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 12
    .line 13
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const/16 v2, 0x12d

    .line 17
    .line 18
    const-string v3, "invalidResponse"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;-><init>(Ljava/lang/String;II)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->invalidResponse:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 24
    .line 25
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const/16 v2, 0x12e

    .line 29
    .line 30
    const-string v3, "unknownContentType"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;-><init>(Ljava/lang/String;II)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->unknownContentType:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 36
    .line 37
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const/16 v2, 0x12f

    .line 41
    .line 42
    const-string v3, "bodyNotObjectType"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;-><init>(Ljava/lang/String;II)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->bodyNotObjectType:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 48
    .line 49
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    const/16 v2, 0x131

    .line 53
    .line 54
    const-string v3, "financeError"

    .line 55
    .line 56
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->financeError:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 62
    .line 63
    const/4 v1, 0x5

    .line 64
    const/16 v2, 0x132

    .line 65
    .line 66
    const-string v3, "maxRetryCount"

    .line 67
    .line 68
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;-><init>(Ljava/lang/String;II)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->maxRetryCount:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 72
    .line 73
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 74
    .line 75
    const/4 v1, 0x6

    .line 76
    const/16 v2, 0x135

    .line 77
    .line 78
    const-string v3, "notTrusted"

    .line 79
    .line 80
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;-><init>(Ljava/lang/String;II)V

    .line 81
    .line 82
    .line 83
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->notTrusted:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 84
    .line 85
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 86
    .line 87
    const/4 v1, 0x7

    .line 88
    const/16 v2, 0x136

    .line 89
    .line 90
    const-string v3, "failedToConnect"

    .line 91
    .line 92
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;-><init>(Ljava/lang/String;II)V

    .line 93
    .line 94
    .line 95
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->failedToConnect:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 96
    .line 97
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 98
    .line 99
    const/16 v1, 0x8

    .line 100
    .line 101
    const/16 v2, 0x137

    .line 102
    .line 103
    const-string v3, "invalidBody"

    .line 104
    .line 105
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;-><init>(Ljava/lang/String;II)V

    .line 106
    .line 107
    .line 108
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->invalidBody:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 109
    .line 110
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 111
    .line 112
    const/16 v1, 0x9

    .line 113
    .line 114
    const/16 v2, 0x138

    .line 115
    .line 116
    const-string v3, "missingSignedActionHeaders"

    .line 117
    .line 118
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;-><init>(Ljava/lang/String;II)V

    .line 119
    .line 120
    .line 121
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->missingSignedActionHeaders:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 122
    .line 123
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 124
    .line 125
    const/16 v1, 0xa

    .line 126
    .line 127
    const/16 v2, 0x139

    .line 128
    .line 129
    const-string v3, "missingSignedActionField"

    .line 130
    .line 131
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;-><init>(Ljava/lang/String;II)V

    .line 132
    .line 133
    .line 134
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->missingSignedActionField:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 135
    .line 136
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 137
    .line 138
    const/16 v1, 0xb

    .line 139
    .line 140
    const/16 v2, 0x13a

    .line 141
    .line 142
    const-string v3, "missingRedirectHeaderValue"

    .line 143
    .line 144
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;-><init>(Ljava/lang/String;II)V

    .line 145
    .line 146
    .line 147
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->missingRedirectHeaderValue:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 148
    .line 149
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 150
    .line 151
    const/16 v1, 0xc

    .line 152
    .line 153
    const/16 v2, 0x13b

    .line 154
    .line 155
    const-string v3, "networkInitFailed"

    .line 156
    .line 157
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;-><init>(Ljava/lang/String;II)V

    .line 158
    .line 159
    .line 160
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->networkInitFailed:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 161
    .line 162
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 163
    .line 164
    const/16 v1, 0xd

    .line 165
    .line 166
    const/16 v2, 0x13c

    .line 167
    .line 168
    const-string v3, "tryAgainLater"

    .line 169
    .line 170
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;-><init>(Ljava/lang/String;II)V

    .line 171
    .line 172
    .line 173
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->tryAgainLater:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 174
    .line 175
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->$values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->$VALUES:[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 180
    .line 181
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

    iput p3, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->value:I

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iget p1, p3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->value:I

    iput p1, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->value:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->$VALUES:[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public intern()Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;
    .locals 6

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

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
    iget v4, v3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->value:I

    .line 12
    .line 13
    iget v5, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->value:I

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
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->intern()Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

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
