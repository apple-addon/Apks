.class public final enum Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "FairPlayDeviceIdentityType"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;

.field public static final enum basic:Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;

.field public static final enum full:Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;


# instance fields
.field public final value:B


# direct methods
.method private static synthetic $values()[Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;->basic:Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;->full:Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;

    .line 2
    .line 3
    const-string v1, "basic"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;-><init>(Ljava/lang/String;IB)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;->basic:Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;

    .line 12
    .line 13
    const-string v1, "full"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;-><init>(Ljava/lang/String;IB)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;->full:Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;

    .line 20
    .line 21
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;->$values()[Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;->$VALUES:[Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;

    .line 26
    .line 27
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

    iput-byte p3, p0, Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;->value:B

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iget-byte p1, p3, Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;->value:B

    iput-byte p1, p0, Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;->value:B

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;->$VALUES:[Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public intern()Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;
    .locals 6

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;->values()[Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;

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
    iget-byte v4, v3, Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;->value:B

    .line 12
    .line 13
    iget-byte v5, p0, Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;->value:B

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
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;->intern()Lcom/apple/mediaservices/amskit/bindings/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;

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
