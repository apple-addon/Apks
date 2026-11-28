.class public final enum Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/K$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "AudioFormatTier"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;",
        ">;",
        "Lcom/google/protobuf/K$c;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

.field public static final enum HighQualityStereo:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

.field public static final HighQualityStereo_VALUE:I = 0x1

.field public static final enum HighResolutionLossless:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

.field public static final HighResolutionLossless_VALUE:I = 0x3

.field public static final enum Lossless:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

.field public static final Lossless_VALUE:I = 0x2

.field public static final enum LowBandwidthStereo:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

.field public static final LowBandwidthStereo_VALUE:I = 0x0

.field public static final enum Spatial:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

.field public static final Spatial_VALUE:I = 0x4

.field private static final VALUES:[Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

.field private static final internalValueMap:Lcom/google/protobuf/K$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/K$d<",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final value:I


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;
    .locals 5

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->LowBandwidthStereo:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->HighQualityStereo:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->Lossless:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->HighResolutionLossless:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->Spatial:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 2
    .line 3
    const-string v1, "LowBandwidthStereo"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->LowBandwidthStereo:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 12
    .line 13
    const-string v1, "HighQualityStereo"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->HighQualityStereo:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 22
    .line 23
    const-string v1, "Lossless"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->Lossless:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 32
    .line 33
    const-string v1, "HighResolutionLossless"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->HighResolutionLossless:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 40
    .line 41
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 42
    .line 43
    const-string v1, "Spatial"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->Spatial:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 50
    .line 51
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->$values()[Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 56
    .line 57
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier$1;

    .line 58
    .line 59
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier$1;-><init>()V

    .line 60
    .line 61
    .line 62
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 63
    .line 64
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->values()[Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->VALUES:[Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 69
    .line 70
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
    iput p3, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static forNumber(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;
    .locals 1

    .line 1
    if-eqz p0, :cond_4

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_3

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_2

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p0, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x4

    .line 13
    if-eq p0, v0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    return-object p0

    .line 17
    :cond_0
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->Spatial:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->HighResolutionLossless:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_2
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->Lossless:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->HighQualityStereo:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_4
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->LowBandwidthStereo:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 30
    .line 31
    return-object p0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$e;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getDescriptor()Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/q$b;->r()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/google/protobuf/q$e;

    .line 15
    .line 16
    return-object v0
.end method

.method public static internalGetValueMap()Lcom/google/protobuf/K$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/K$d<",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    move-result-object p0

    return-object p0
.end method

.method public static valueOf(Lcom/google/protobuf/q$f;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/google/protobuf/q$f;->d:Lcom/google/protobuf/q$e;

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->getDescriptor()Lcom/google/protobuf/q$e;

    move-result-object v1

    if-ne v0, v1, :cond_0

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->VALUES:[Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    iget p0, p0, Lcom/google/protobuf/q$f;->a:I

    aget-object p0, v0, p0

    return-object p0

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "EnumValueDescriptor is not for this type."

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getDescriptorForType()Lcom/google/protobuf/q$e;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->getDescriptor()Lcom/google/protobuf/q$e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->value:I

    .line 2
    .line 3
    return p0
.end method

.method public final getValueDescriptor()Lcom/google/protobuf/q$f;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->getDescriptor()Lcom/google/protobuf/q$e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/q$e;->q()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    invoke-interface {v0, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lcom/google/protobuf/q$f;

    .line 18
    .line 19
    return-object p0
.end method
