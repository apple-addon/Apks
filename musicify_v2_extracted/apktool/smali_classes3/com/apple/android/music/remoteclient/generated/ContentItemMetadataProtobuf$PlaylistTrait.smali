.class public final enum Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;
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
    name = "PlaylistTrait"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;",
        ">;",
        "Lcom/google/protobuf/K$c;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

.field public static final enum PlaylistTrait_Atmos:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

.field public static final PlaylistTrait_Atmos_VALUE:I = 0x10

.field public static final enum PlaylistTrait_None:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

.field public static final PlaylistTrait_None_VALUE:I = 0x0

.field public static final enum PlaylistTrait_Sing:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

.field public static final PlaylistTrait_Sing_VALUE:I = 0x100

.field public static final enum PlaylistTrait_Spatial:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

.field public static final PlaylistTrait_Spatial_VALUE:I = 0x8

.field public static final enum PlaylistTrait_Surround:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

.field public static final PlaylistTrait_Surround_VALUE:I = 0x20

.field private static final VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

.field private static final internalValueMap:Lcom/google/protobuf/K$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/K$d<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final value:I


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;
    .locals 5

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->PlaylistTrait_None:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->PlaylistTrait_Spatial:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->PlaylistTrait_Atmos:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->PlaylistTrait_Surround:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->PlaylistTrait_Sing:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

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
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 2
    .line 3
    const-string v1, "PlaylistTrait_None"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->PlaylistTrait_None:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    const/16 v2, 0x8

    .line 15
    .line 16
    const-string v3, "PlaylistTrait_Spatial"

    .line 17
    .line 18
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;-><init>(Ljava/lang/String;II)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->PlaylistTrait_Spatial:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 22
    .line 23
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 24
    .line 25
    const/4 v1, 0x2

    .line 26
    const/16 v2, 0x10

    .line 27
    .line 28
    const-string v3, "PlaylistTrait_Atmos"

    .line 29
    .line 30
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;-><init>(Ljava/lang/String;II)V

    .line 31
    .line 32
    .line 33
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->PlaylistTrait_Atmos:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 34
    .line 35
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 36
    .line 37
    const/4 v1, 0x3

    .line 38
    const/16 v2, 0x20

    .line 39
    .line 40
    const-string v3, "PlaylistTrait_Surround"

    .line 41
    .line 42
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;-><init>(Ljava/lang/String;II)V

    .line 43
    .line 44
    .line 45
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->PlaylistTrait_Surround:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 46
    .line 47
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 48
    .line 49
    const/4 v1, 0x4

    .line 50
    const/16 v2, 0x100

    .line 51
    .line 52
    const-string v3, "PlaylistTrait_Sing"

    .line 53
    .line 54
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;-><init>(Ljava/lang/String;II)V

    .line 55
    .line 56
    .line 57
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->PlaylistTrait_Sing:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 58
    .line 59
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->$values()[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 64
    .line 65
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait$1;

    .line 66
    .line 67
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait$1;-><init>()V

    .line 68
    .line 69
    .line 70
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 71
    .line 72
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->values()[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 77
    .line 78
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
    iput p3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static forNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;
    .locals 1

    .line 1
    if-eqz p0, :cond_4

    .line 2
    .line 3
    const/16 v0, 0x8

    .line 4
    .line 5
    if-eq p0, v0, :cond_3

    .line 6
    .line 7
    const/16 v0, 0x10

    .line 8
    .line 9
    if-eq p0, v0, :cond_2

    .line 10
    .line 11
    const/16 v0, 0x20

    .line 12
    .line 13
    if-eq p0, v0, :cond_1

    .line 14
    .line 15
    const/16 v0, 0x100

    .line 16
    .line 17
    if-eq p0, v0, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    return-object p0

    .line 21
    :cond_0
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->PlaylistTrait_Sing:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->PlaylistTrait_Surround:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_2
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->PlaylistTrait_Atmos:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->PlaylistTrait_Spatial:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_4
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->PlaylistTrait_None:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 34
    .line 35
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
    const/4 v1, 0x2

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
            "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    move-result-object p0

    return-object p0
.end method

.method public static valueOf(Lcom/google/protobuf/q$f;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/google/protobuf/q$f;->d:Lcom/google/protobuf/q$e;

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->getDescriptor()Lcom/google/protobuf/q$e;

    move-result-object v1

    if-ne v0, v1, :cond_0

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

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

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getDescriptorForType()Lcom/google/protobuf/q$e;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->getDescriptor()Lcom/google/protobuf/q$e;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->value:I

    .line 2
    .line 3
    return p0
.end method

.method public final getValueDescriptor()Lcom/google/protobuf/q$f;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->getDescriptor()Lcom/google/protobuf/q$e;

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
