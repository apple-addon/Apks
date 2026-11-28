.class public final enum Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "DialogErrorCode"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;",
        ">;"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

.field public static final enum dialogActionNotFound:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

.field public static final enum dialogInterrupt:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

.field public static final enum noDefaultAction:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

.field public static final enum noUrlProvider:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

.field public static final enum unknown:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;


# instance fields
.field public final value:I


# direct methods
.method private static synthetic $values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;
    .locals 5

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->noUrlProvider:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->noDefaultAction:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->dialogInterrupt:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->dialogActionNotFound:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->unknown:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/16 v2, 0x2bc

    .line 5
    .line 6
    const-string v3, "noUrlProvider"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;-><init>(Ljava/lang/String;II)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->noUrlProvider:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 12
    .line 13
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const/16 v2, 0x2bd

    .line 17
    .line 18
    const-string v3, "noDefaultAction"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;-><init>(Ljava/lang/String;II)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->noDefaultAction:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 24
    .line 25
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const/16 v2, 0x2be

    .line 29
    .line 30
    const-string v3, "dialogInterrupt"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;-><init>(Ljava/lang/String;II)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->dialogInterrupt:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 36
    .line 37
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const/16 v2, 0x2bf

    .line 41
    .line 42
    const-string v3, "dialogActionNotFound"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;-><init>(Ljava/lang/String;II)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->dialogActionNotFound:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 48
    .line 49
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    const/16 v2, 0x31f

    .line 53
    .line 54
    const-string v3, "unknown"

    .line 55
    .line 56
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->unknown:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 60
    .line 61
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->$values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->$VALUES:[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 66
    .line 67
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

    iput p3, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->value:I

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iget p1, p3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->value:I

    iput p1, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->value:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->$VALUES:[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public intern()Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;
    .locals 6

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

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
    iget v4, v3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->value:I

    .line 12
    .line 13
    iget v5, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->value:I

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
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->intern()Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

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
