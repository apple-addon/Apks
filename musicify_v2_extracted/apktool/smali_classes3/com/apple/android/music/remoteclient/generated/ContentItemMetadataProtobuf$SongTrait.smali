.class public final enum Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;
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
    name = "SongTrait"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;",
        ">;",
        "Lcom/google/protobuf/K$c;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

.field public static final enum SongTrait_AppleDigitalMaster:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

.field public static final SongTrait_AppleDigitalMaster_VALUE:I = 0x1

.field public static final enum SongTrait_Atmos:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

.field public static final SongTrait_Atmos_VALUE:I = 0x10

.field public static final enum SongTrait_HighResolutionLossless:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

.field public static final SongTrait_HighResolutionLossless_VALUE:I = 0x4

.field public static final enum SongTrait_Loseless:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

.field public static final SongTrait_Loseless_VALUE:I = 0x2

.field public static final enum SongTrait_None:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

.field public static final SongTrait_None_VALUE:I = 0x0

.field public static final enum SongTrait_Spatial:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

.field public static final SongTrait_Spatial_VALUE:I = 0x8

.field public static final enum SongTrait_Surround:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

.field public static final SongTrait_Surround_VALUE:I = 0x20

.field private static final VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

.field private static final internalValueMap:Lcom/google/protobuf/K$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/K$d<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final value:I


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;
    .locals 7

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->SongTrait_None:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->SongTrait_AppleDigitalMaster:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->SongTrait_Loseless:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->SongTrait_HighResolutionLossless:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->SongTrait_Spatial:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->SongTrait_Atmos:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 12
    .line 13
    sget-object v6, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->SongTrait_Surround:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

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
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 2
    .line 3
    const-string v1, "SongTrait_None"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->SongTrait_None:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 12
    .line 13
    const-string v1, "SongTrait_AppleDigitalMaster"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->SongTrait_AppleDigitalMaster:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 22
    .line 23
    const-string v1, "SongTrait_Loseless"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->SongTrait_Loseless:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 32
    .line 33
    const-string v1, "SongTrait_HighResolutionLossless"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    const/4 v3, 0x4

    .line 37
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->SongTrait_HighResolutionLossless:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 41
    .line 42
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 43
    .line 44
    const-string v1, "SongTrait_Spatial"

    .line 45
    .line 46
    const/16 v2, 0x8

    .line 47
    .line 48
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;-><init>(Ljava/lang/String;II)V

    .line 49
    .line 50
    .line 51
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->SongTrait_Spatial:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 52
    .line 53
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 54
    .line 55
    const/4 v1, 0x5

    .line 56
    const/16 v2, 0x10

    .line 57
    .line 58
    const-string v3, "SongTrait_Atmos"

    .line 59
    .line 60
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;-><init>(Ljava/lang/String;II)V

    .line 61
    .line 62
    .line 63
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->SongTrait_Atmos:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 64
    .line 65
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 66
    .line 67
    const/4 v1, 0x6

    .line 68
    const/16 v2, 0x20

    .line 69
    .line 70
    const-string v3, "SongTrait_Surround"

    .line 71
    .line 72
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;-><init>(Ljava/lang/String;II)V

    .line 73
    .line 74
    .line 75
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->SongTrait_Surround:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 76
    .line 77
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->$values()[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 82
    .line 83
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait$1;

    .line 84
    .line 85
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait$1;-><init>()V

    .line 86
    .line 87
    .line 88
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 89
    .line 90
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->values()[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 95
    .line 96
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
    iput p3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static forNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;
    .locals 1

    .line 1
    if-eqz p0, :cond_6

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_5

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_4

    .line 8
    .line 9
    const/4 v0, 0x4

    .line 10
    if-eq p0, v0, :cond_3

    .line 11
    .line 12
    const/16 v0, 0x8

    .line 13
    .line 14
    if-eq p0, v0, :cond_2

    .line 15
    .line 16
    const/16 v0, 0x10

    .line 17
    .line 18
    if-eq p0, v0, :cond_1

    .line 19
    .line 20
    const/16 v0, 0x20

    .line 21
    .line 22
    if-eq p0, v0, :cond_0

    .line 23
    .line 24
    const/4 p0, 0x0

    .line 25
    return-object p0

    .line 26
    :cond_0
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->SongTrait_Surround:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->SongTrait_Atmos:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_2
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->SongTrait_Spatial:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->SongTrait_HighResolutionLossless:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_4
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->SongTrait_Loseless:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_5
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->SongTrait_AppleDigitalMaster:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 42
    .line 43
    return-object p0

    .line 44
    :cond_6
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->SongTrait_None:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 45
    .line 46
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
            "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    move-result-object p0

    return-object p0
.end method

.method public static valueOf(Lcom/google/protobuf/q$f;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/google/protobuf/q$f;->d:Lcom/google/protobuf/q$e;

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->getDescriptor()Lcom/google/protobuf/q$e;

    move-result-object v1

    if-ne v0, v1, :cond_0

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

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

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getDescriptorForType()Lcom/google/protobuf/q$e;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->getDescriptor()Lcom/google/protobuf/q$e;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->value:I

    .line 2
    .line 3
    return p0
.end method

.method public final getValueDescriptor()Lcom/google/protobuf/q$f;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->getDescriptor()Lcom/google/protobuf/q$e;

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
