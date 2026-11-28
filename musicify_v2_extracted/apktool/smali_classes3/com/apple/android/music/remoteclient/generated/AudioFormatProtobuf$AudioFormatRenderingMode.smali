.class public final enum Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;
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
    name = "AudioFormatRenderingMode"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;",
        ">;",
        "Lcom/google/protobuf/K$c;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

.field public static final enum DolbyAtmos:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

.field public static final DolbyAtmos_VALUE:I = 0x5

.field public static final enum DolbyAudio:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

.field public static final DolbyAudio_VALUE:I = 0x4

.field public static final enum MonoStereo:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

.field public static final MonoStereo_VALUE:I = 0x1

.field public static final enum SpatialAudio:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

.field public static final SpatialAudio_VALUE:I = 0x3

.field public static final enum Surround:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

.field public static final Surround_VALUE:I = 0x2

.field public static final enum Unknown:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

.field public static final Unknown_VALUE:I

.field private static final VALUES:[Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

.field private static final internalValueMap:Lcom/google/protobuf/K$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/K$d<",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final value:I


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;
    .locals 6

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->Unknown:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->MonoStereo:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->Surround:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->SpatialAudio:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->DolbyAudio:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->DolbyAtmos:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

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
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 2
    .line 3
    const-string v1, "Unknown"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->Unknown:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 12
    .line 13
    const-string v1, "MonoStereo"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->MonoStereo:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 22
    .line 23
    const-string v1, "Surround"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->Surround:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 32
    .line 33
    const-string v1, "SpatialAudio"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->SpatialAudio:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 40
    .line 41
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 42
    .line 43
    const-string v1, "DolbyAudio"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->DolbyAudio:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 50
    .line 51
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 52
    .line 53
    const-string v1, "DolbyAtmos"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->DolbyAtmos:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 60
    .line 61
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->$values()[Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 66
    .line 67
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode$1;

    .line 68
    .line 69
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode$1;-><init>()V

    .line 70
    .line 71
    .line 72
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 73
    .line 74
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->values()[Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->VALUES:[Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 79
    .line 80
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
    iput p3, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static forNumber(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;
    .locals 1

    .line 1
    if-eqz p0, :cond_5

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_4

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_3

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p0, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x4

    .line 13
    if-eq p0, v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x5

    .line 16
    if-eq p0, v0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    return-object p0

    .line 20
    :cond_0
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->DolbyAtmos:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->DolbyAudio:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_2
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->SpatialAudio:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->Surround:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_4
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->MonoStereo:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_5
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->Unknown:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 36
    .line 37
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
    const/4 v1, 0x1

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
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    move-result-object p0

    return-object p0
.end method

.method public static valueOf(Lcom/google/protobuf/q$f;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/google/protobuf/q$f;->d:Lcom/google/protobuf/q$e;

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->getDescriptor()Lcom/google/protobuf/q$e;

    move-result-object v1

    if-ne v0, v1, :cond_0

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->VALUES:[Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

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

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getDescriptorForType()Lcom/google/protobuf/q$e;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->getDescriptor()Lcom/google/protobuf/q$e;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->value:I

    .line 2
    .line 3
    return p0
.end method

.method public final getValueDescriptor()Lcom/google/protobuf/q$f;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->getDescriptor()Lcom/google/protobuf/q$e;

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
