.class public final enum Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "ChannelLinkErrorCode"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;",
        ">;"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

.field public static final enum accountMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

.field public static final enum channelLinkFailed:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

.field public static final enum channelLinkInvalidBody:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

.field public static final enum channelLinkParamsMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

.field public static final enum channelLinkServerError:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

.field public static final enum inlineAuthenticationFailed:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

.field public static final enum productCodeMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;


# instance fields
.field public final value:I


# direct methods
.method private static synthetic $values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;
    .locals 7

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->channelLinkFailed:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->channelLinkParamsMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->productCodeMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->inlineAuthenticationFailed:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->accountMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->channelLinkInvalidBody:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 12
    .line 13
    sget-object v6, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->channelLinkServerError:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/16 v2, 0x578

    .line 5
    .line 6
    const-string v3, "channelLinkFailed"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;-><init>(Ljava/lang/String;II)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->channelLinkFailed:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 12
    .line 13
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const/16 v2, 0x579

    .line 17
    .line 18
    const-string v3, "channelLinkParamsMissing"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;-><init>(Ljava/lang/String;II)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->channelLinkParamsMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 24
    .line 25
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const/16 v2, 0x57a

    .line 29
    .line 30
    const-string v3, "productCodeMissing"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;-><init>(Ljava/lang/String;II)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->productCodeMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 36
    .line 37
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const/16 v2, 0x57b

    .line 41
    .line 42
    const-string v3, "inlineAuthenticationFailed"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;-><init>(Ljava/lang/String;II)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->inlineAuthenticationFailed:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 48
    .line 49
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    const/16 v2, 0x57c

    .line 53
    .line 54
    const-string v3, "accountMissing"

    .line 55
    .line 56
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->accountMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 62
    .line 63
    const/4 v1, 0x5

    .line 64
    const/16 v2, 0x57d

    .line 65
    .line 66
    const-string v3, "channelLinkInvalidBody"

    .line 67
    .line 68
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;-><init>(Ljava/lang/String;II)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->channelLinkInvalidBody:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 72
    .line 73
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 74
    .line 75
    const/4 v1, 0x6

    .line 76
    const/16 v2, 0x57e

    .line 77
    .line 78
    const-string v3, "channelLinkServerError"

    .line 79
    .line 80
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;-><init>(Ljava/lang/String;II)V

    .line 81
    .line 82
    .line 83
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->channelLinkServerError:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 84
    .line 85
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->$values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->$VALUES:[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 90
    .line 91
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

    iput p3, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->value:I

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iget p1, p3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->value:I

    iput p1, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->value:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->$VALUES:[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public intern()Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;
    .locals 6

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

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
    iget v4, v3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->value:I

    .line 12
    .line 13
    iget v5, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->value:I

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
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;->intern()Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;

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
