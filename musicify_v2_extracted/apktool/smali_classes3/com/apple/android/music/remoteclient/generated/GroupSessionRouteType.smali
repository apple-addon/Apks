.class public final enum Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/K$c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;",
        ">;",
        "Lcom/google/protobuf/K$c;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

.field public static final enum GroupSessionRouteTypeAppleTV:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

.field public static final GroupSessionRouteTypeAppleTV_VALUE:I = 0xb

.field public static final enum GroupSessionRouteTypeCarKit:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

.field public static final GroupSessionRouteTypeCarKit_VALUE:I = 0x1

.field public static final enum GroupSessionRouteTypeCarPlay:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

.field public static final GroupSessionRouteTypeCarPlay_VALUE:I = 0x2

.field public static final enum GroupSessionRouteTypeHomePod:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

.field public static final GroupSessionRouteTypeHomePod_VALUE:I = 0x8

.field public static final enum GroupSessionRouteTypeSpeaker:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

.field public static final GroupSessionRouteTypeSpeaker_VALUE:I = 0x5

.field public static final enum GroupSessionRouteTypeUnknown:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

.field public static final GroupSessionRouteTypeUnknown_VALUE:I

.field private static final VALUES:[Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

.field private static final internalValueMap:Lcom/google/protobuf/K$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/K$d<",
            "Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final value:I


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;
    .locals 6

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->GroupSessionRouteTypeUnknown:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->GroupSessionRouteTypeCarKit:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->GroupSessionRouteTypeCarPlay:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->GroupSessionRouteTypeSpeaker:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->GroupSessionRouteTypeHomePod:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->GroupSessionRouteTypeAppleTV:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 2
    .line 3
    const-string v1, "GroupSessionRouteTypeUnknown"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->GroupSessionRouteTypeUnknown:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 12
    .line 13
    const-string v1, "GroupSessionRouteTypeCarKit"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->GroupSessionRouteTypeCarKit:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 22
    .line 23
    const-string v1, "GroupSessionRouteTypeCarPlay"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->GroupSessionRouteTypeCarPlay:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 32
    .line 33
    const-string v1, "GroupSessionRouteTypeSpeaker"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    const/4 v3, 0x5

    .line 37
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->GroupSessionRouteTypeSpeaker:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 41
    .line 42
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 43
    .line 44
    const/4 v1, 0x4

    .line 45
    const/16 v2, 0x8

    .line 46
    .line 47
    const-string v4, "GroupSessionRouteTypeHomePod"

    .line 48
    .line 49
    invoke-direct {v0, v4, v1, v2}, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;-><init>(Ljava/lang/String;II)V

    .line 50
    .line 51
    .line 52
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->GroupSessionRouteTypeHomePod:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 53
    .line 54
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 55
    .line 56
    const-string v1, "GroupSessionRouteTypeAppleTV"

    .line 57
    .line 58
    const/16 v2, 0xb

    .line 59
    .line 60
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;-><init>(Ljava/lang/String;II)V

    .line 61
    .line 62
    .line 63
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->GroupSessionRouteTypeAppleTV:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 64
    .line 65
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->$values()[Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 70
    .line 71
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType$1;

    .line 72
    .line 73
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType$1;-><init>()V

    .line 74
    .line 75
    .line 76
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 77
    .line 78
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->values()[Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->VALUES:[Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 83
    .line 84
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
    iput p3, p0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static forNumber(I)Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;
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
    const/4 v0, 0x5

    .line 10
    if-eq p0, v0, :cond_2

    .line 11
    .line 12
    const/16 v0, 0x8

    .line 13
    .line 14
    if-eq p0, v0, :cond_1

    .line 15
    .line 16
    const/16 v0, 0xb

    .line 17
    .line 18
    if-eq p0, v0, :cond_0

    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    return-object p0

    .line 22
    :cond_0
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->GroupSessionRouteTypeAppleTV:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->GroupSessionRouteTypeHomePod:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_2
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->GroupSessionRouteTypeSpeaker:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->GroupSessionRouteTypeCarPlay:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_4
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->GroupSessionRouteTypeCarKit:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_5
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->GroupSessionRouteTypeUnknown:Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 38
    .line 39
    return-object p0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$e;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRUserIdentityProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->p()Ljava/util/List;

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
            "Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(I)Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    move-result-object p0

    return-object p0
.end method

.method public static valueOf(Lcom/google/protobuf/q$f;)Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/google/protobuf/q$f;->d:Lcom/google/protobuf/q$e;

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->getDescriptor()Lcom/google/protobuf/q$e;

    move-result-object v1

    if-ne v0, v1, :cond_0

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->VALUES:[Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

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

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getDescriptorForType()Lcom/google/protobuf/q$e;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->getDescriptor()Lcom/google/protobuf/q$e;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->value:I

    .line 2
    .line 3
    return p0
.end method

.method public final getValueDescriptor()Lcom/google/protobuf/q$f;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GroupSessionRouteType;->getDescriptor()Lcom/google/protobuf/q$e;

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
