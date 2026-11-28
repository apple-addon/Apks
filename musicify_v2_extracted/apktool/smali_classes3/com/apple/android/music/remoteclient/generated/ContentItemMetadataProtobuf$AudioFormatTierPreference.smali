.class public final enum Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/K$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "AudioFormatTierPreference"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;",
        ">;",
        "Lcom/google/protobuf/K$c;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

.field public static final enum HighQualityStereo:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

.field public static final HighQualityStereo_VALUE:I = 0x2

.field public static final enum HighResolutionLossless:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

.field public static final HighResolutionLossless_VALUE:I = 0x8

.field public static final enum Lossless:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

.field public static final Lossless_VALUE:I = 0x4

.field public static final enum LowBandwidthStereo:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

.field public static final LowBandwidthStereo_VALUE:I = 0x1

.field public static final enum Spatial:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

.field public static final Spatial_VALUE:I = 0x10

.field private static final VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

.field private static final internalValueMap:Lcom/google/protobuf/K$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/K$d<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final value:I


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;
    .locals 5

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->LowBandwidthStereo:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->HighQualityStereo:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->Lossless:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->HighResolutionLossless:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->Spatial:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 2
    .line 3
    const-string v1, "LowBandwidthStereo"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->LowBandwidthStereo:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 11
    .line 12
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 13
    .line 14
    const-string v1, "HighQualityStereo"

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->HighQualityStereo:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 21
    .line 22
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 23
    .line 24
    const-string v1, "Lossless"

    .line 25
    .line 26
    const/4 v3, 0x4

    .line 27
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->Lossless:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 31
    .line 32
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 33
    .line 34
    const/4 v1, 0x3

    .line 35
    const/16 v2, 0x8

    .line 36
    .line 37
    const-string v4, "HighResolutionLossless"

    .line 38
    .line 39
    invoke-direct {v0, v4, v1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;-><init>(Ljava/lang/String;II)V

    .line 40
    .line 41
    .line 42
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->HighResolutionLossless:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 43
    .line 44
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 45
    .line 46
    const-string v1, "Spatial"

    .line 47
    .line 48
    const/16 v2, 0x10

    .line 49
    .line 50
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;-><init>(Ljava/lang/String;II)V

    .line 51
    .line 52
    .line 53
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->Spatial:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 54
    .line 55
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->$values()[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference$1;

    .line 62
    .line 63
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference$1;-><init>()V

    .line 64
    .line 65
    .line 66
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 67
    .line 68
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->values()[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 73
    .line 74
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
    iput p3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static forNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_4

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p0, v0, :cond_3

    .line 6
    .line 7
    const/4 v0, 0x4

    .line 8
    if-eq p0, v0, :cond_2

    .line 9
    .line 10
    const/16 v0, 0x8

    .line 11
    .line 12
    if-eq p0, v0, :cond_1

    .line 13
    .line 14
    const/16 v0, 0x10

    .line 15
    .line 16
    if-eq p0, v0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    return-object p0

    .line 20
    :cond_0
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->Spatial:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->HighResolutionLossless:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_2
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->Lossless:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->HighQualityStereo:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_4
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->LowBandwidthStereo:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 33
    .line 34
    return-object p0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$e;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDescriptor()Lcom/google/protobuf/q$b;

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
    const/4 v1, 0x4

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
            "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    move-result-object p0

    return-object p0
.end method

.method public static valueOf(Lcom/google/protobuf/q$f;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/google/protobuf/q$f;->d:Lcom/google/protobuf/q$e;

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->getDescriptor()Lcom/google/protobuf/q$e;

    move-result-object v1

    if-ne v0, v1, :cond_0

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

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

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getDescriptorForType()Lcom/google/protobuf/q$e;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->getDescriptor()Lcom/google/protobuf/q$e;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->value:I

    .line 2
    .line 3
    return p0
.end method

.method public final getValueDescriptor()Lcom/google/protobuf/q$f;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->getDescriptor()Lcom/google/protobuf/q$e;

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
