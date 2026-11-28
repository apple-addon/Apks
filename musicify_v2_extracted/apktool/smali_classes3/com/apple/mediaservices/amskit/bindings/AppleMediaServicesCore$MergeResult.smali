.class public final enum Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "MergeResult"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;",
        ">;"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore::AcceptPrivacyTask"
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

.field public static final enum bothMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

.field public static final enum localMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

.field public static final enum remoteMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

.field public static final enum same:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;


# instance fields
.field public final value:I


# direct methods
.method private static synthetic $values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->same:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->localMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->remoteMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->bothMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

    .line 2
    .line 3
    const-string v1, "same"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->same:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

    .line 12
    .line 13
    const-string v1, "localMissing"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->localMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

    .line 20
    .line 21
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

    .line 22
    .line 23
    const-string v2, "remoteMissing"

    .line 24
    .line 25
    const/4 v3, 0x2

    .line 26
    invoke-direct {v1, v2, v3, v3}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->remoteMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

    .line 30
    .line 31
    new-instance v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

    .line 32
    .line 33
    iget v0, v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->value:I

    .line 34
    .line 35
    iget v1, v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->value:I

    .line 36
    .line 37
    or-int/2addr v0, v1

    .line 38
    const-string v1, "bothMissing"

    .line 39
    .line 40
    const/4 v3, 0x3

    .line 41
    invoke-direct {v2, v1, v3, v0}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;-><init>(Ljava/lang/String;II)V

    .line 42
    .line 43
    .line 44
    sput-object v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->bothMissing:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

    .line 45
    .line 46
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->$values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->$VALUES:[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

    .line 51
    .line 52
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

    iput p3, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->value:I

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iget p1, p3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->value:I

    iput p1, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->value:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->$VALUES:[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public intern()Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;
    .locals 6

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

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
    iget v4, v3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->value:I

    .line 12
    .line 13
    iget v5, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->value:I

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
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;->intern()Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;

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
