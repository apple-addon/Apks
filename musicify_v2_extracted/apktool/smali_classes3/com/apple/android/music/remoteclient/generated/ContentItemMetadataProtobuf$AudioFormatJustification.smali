.class public final enum Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;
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
    name = "AudioFormatJustification"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;",
        ">;",
        "Lcom/google/protobuf/K$c;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

.field public static final enum AudioFormatJustification_Unknown:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

.field public static final AudioFormatJustification_Unknown_VALUE:I = 0x0

.field public static final enum BandwidthInsufficient:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

.field public static final BandwidthInsufficient_VALUE:I = 0x3e8

.field public static final enum RouteIncompatible:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

.field public static final RouteIncompatible_VALUE:I = 0x1f4

.field public static final enum RouteUnknownCompatibility:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

.field public static final RouteUnknownCompatibility_VALUE:I = 0x1f5

.field public static final enum Unavailable:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

.field public static final Unavailable_VALUE:I = 0x1

.field public static final enum UserDownload:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

.field public static final UserDownload_VALUE:I = 0x65

.field public static final enum UserPreference:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

.field public static final UserPreference_VALUE:I = 0x64

.field private static final VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

.field private static final internalValueMap:Lcom/google/protobuf/K$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/K$d<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final value:I


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;
    .locals 7

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->AudioFormatJustification_Unknown:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->Unavailable:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->UserPreference:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->UserDownload:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->RouteIncompatible:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->RouteUnknownCompatibility:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 12
    .line 13
    sget-object v6, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->BandwidthInsufficient:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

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
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 2
    .line 3
    const-string v1, "AudioFormatJustification_Unknown"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->AudioFormatJustification_Unknown:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 12
    .line 13
    const-string v1, "Unavailable"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->Unavailable:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 22
    .line 23
    const/4 v1, 0x2

    .line 24
    const/16 v2, 0x64

    .line 25
    .line 26
    const-string v3, "UserPreference"

    .line 27
    .line 28
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;-><init>(Ljava/lang/String;II)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->UserPreference:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 32
    .line 33
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 34
    .line 35
    const/4 v1, 0x3

    .line 36
    const/16 v2, 0x65

    .line 37
    .line 38
    const-string v3, "UserDownload"

    .line 39
    .line 40
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;-><init>(Ljava/lang/String;II)V

    .line 41
    .line 42
    .line 43
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->UserDownload:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 44
    .line 45
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 46
    .line 47
    const/4 v1, 0x4

    .line 48
    const/16 v2, 0x1f4

    .line 49
    .line 50
    const-string v3, "RouteIncompatible"

    .line 51
    .line 52
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;-><init>(Ljava/lang/String;II)V

    .line 53
    .line 54
    .line 55
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->RouteIncompatible:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 56
    .line 57
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 58
    .line 59
    const/4 v1, 0x5

    .line 60
    const/16 v2, 0x1f5

    .line 61
    .line 62
    const-string v3, "RouteUnknownCompatibility"

    .line 63
    .line 64
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;-><init>(Ljava/lang/String;II)V

    .line 65
    .line 66
    .line 67
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->RouteUnknownCompatibility:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 68
    .line 69
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 70
    .line 71
    const/4 v1, 0x6

    .line 72
    const/16 v2, 0x3e8

    .line 73
    .line 74
    const-string v3, "BandwidthInsufficient"

    .line 75
    .line 76
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;-><init>(Ljava/lang/String;II)V

    .line 77
    .line 78
    .line 79
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->BandwidthInsufficient:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 80
    .line 81
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->$values()[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 86
    .line 87
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification$1;

    .line 88
    .line 89
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification$1;-><init>()V

    .line 90
    .line 91
    .line 92
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 93
    .line 94
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->values()[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 99
    .line 100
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
    iput p3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static forNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;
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
    const/16 v0, 0x64

    .line 7
    .line 8
    if-eq p0, v0, :cond_4

    .line 9
    .line 10
    const/16 v0, 0x65

    .line 11
    .line 12
    if-eq p0, v0, :cond_3

    .line 13
    .line 14
    const/16 v0, 0x1f4

    .line 15
    .line 16
    if-eq p0, v0, :cond_2

    .line 17
    .line 18
    const/16 v0, 0x1f5

    .line 19
    .line 20
    if-eq p0, v0, :cond_1

    .line 21
    .line 22
    const/16 v0, 0x3e8

    .line 23
    .line 24
    if-eq p0, v0, :cond_0

    .line 25
    .line 26
    const/4 p0, 0x0

    .line 27
    return-object p0

    .line 28
    :cond_0
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->BandwidthInsufficient:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->RouteUnknownCompatibility:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_2
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->RouteIncompatible:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->UserDownload:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 38
    .line 39
    return-object p0

    .line 40
    :cond_4
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->UserPreference:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_5
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->Unavailable:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_6
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->AudioFormatJustification_Unknown:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 47
    .line 48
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
    const/4 v1, 0x3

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
            "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    move-result-object p0

    return-object p0
.end method

.method public static valueOf(Lcom/google/protobuf/q$f;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/google/protobuf/q$f;->d:Lcom/google/protobuf/q$e;

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->getDescriptor()Lcom/google/protobuf/q$e;

    move-result-object v1

    if-ne v0, v1, :cond_0

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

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

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getDescriptorForType()Lcom/google/protobuf/q$e;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->getDescriptor()Lcom/google/protobuf/q$e;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->value:I

    .line 2
    .line 3
    return p0
.end method

.method public final getValueDescriptor()Lcom/google/protobuf/q$f;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->getDescriptor()Lcom/google/protobuf/q$e;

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
