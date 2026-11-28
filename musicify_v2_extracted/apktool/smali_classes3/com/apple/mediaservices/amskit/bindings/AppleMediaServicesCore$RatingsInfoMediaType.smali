.class public final enum Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "RatingsInfoMediaType"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;",
        ">;"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

.field public static final enum All:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

.field public static final enum Apps:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

.field public static final enum Books:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

.field public static final enum Music:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

.field public static final enum Podcasts:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

.field public static final enum Video:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;


# instance fields
.field public final value:B


# direct methods
.method private static synthetic $values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;
    .locals 6

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->All:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->Apps:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->Books:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->Music:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->Podcasts:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->Video:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 2
    .line 3
    const-string v1, "All"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;-><init>(Ljava/lang/String;IB)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->All:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 12
    .line 13
    const-string v1, "Apps"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;-><init>(Ljava/lang/String;IB)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->Apps:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 22
    .line 23
    const-string v1, "Books"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;-><init>(Ljava/lang/String;IB)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->Books:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 32
    .line 33
    const-string v1, "Music"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;-><init>(Ljava/lang/String;IB)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->Music:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 40
    .line 41
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 42
    .line 43
    const-string v1, "Podcasts"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;-><init>(Ljava/lang/String;IB)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->Podcasts:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 50
    .line 51
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 52
    .line 53
    const-string v1, "Video"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;-><init>(Ljava/lang/String;IB)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->Video:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 60
    .line 61
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->$values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->$VALUES:[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 66
    .line 67
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IB)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(B)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-byte p3, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->value:B

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iget-byte p1, p3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->value:B

    iput-byte p1, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->value:B

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->$VALUES:[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public intern()Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;
    .locals 6

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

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
    iget-byte v4, v3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->value:B

    .line 12
    .line 13
    iget-byte v5, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->value:B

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
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;->intern()Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;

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
