.class public final enum Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/K$c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;",
        ">;",
        "Lcom/google/protobuf/K$c;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

.field public static final enum PlaybackStateProtobuf_Interrupted:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

.field public static final PlaybackStateProtobuf_Interrupted_VALUE:I = 0x4

.field public static final enum PlaybackStateProtobuf_Paused:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

.field public static final PlaybackStateProtobuf_Paused_VALUE:I = 0x2

.field public static final enum PlaybackStateProtobuf_Playing:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

.field public static final PlaybackStateProtobuf_Playing_VALUE:I = 0x1

.field public static final enum PlaybackStateProtobuf_Seeking:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

.field public static final PlaybackStateProtobuf_Seeking_VALUE:I = 0x5

.field public static final enum PlaybackStateProtobuf_Stopped:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

.field public static final PlaybackStateProtobuf_Stopped_VALUE:I = 0x3

.field public static final enum PlaybackStateProtobuf_Unknown:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

.field public static final PlaybackStateProtobuf_Unknown_VALUE:I

.field private static final VALUES:[Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

.field private static final internalValueMap:Lcom/google/protobuf/K$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/K$d<",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final value:I


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;
    .locals 6

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->PlaybackStateProtobuf_Unknown:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->PlaybackStateProtobuf_Playing:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->PlaybackStateProtobuf_Paused:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->PlaybackStateProtobuf_Stopped:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->PlaybackStateProtobuf_Interrupted:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->PlaybackStateProtobuf_Seeking:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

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
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 2
    .line 3
    const-string v1, "PlaybackStateProtobuf_Unknown"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->PlaybackStateProtobuf_Unknown:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 12
    .line 13
    const-string v1, "PlaybackStateProtobuf_Playing"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->PlaybackStateProtobuf_Playing:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 22
    .line 23
    const-string v1, "PlaybackStateProtobuf_Paused"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->PlaybackStateProtobuf_Paused:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 32
    .line 33
    const-string v1, "PlaybackStateProtobuf_Stopped"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->PlaybackStateProtobuf_Stopped:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 40
    .line 41
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 42
    .line 43
    const-string v1, "PlaybackStateProtobuf_Interrupted"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->PlaybackStateProtobuf_Interrupted:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 50
    .line 51
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 52
    .line 53
    const-string v1, "PlaybackStateProtobuf_Seeking"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->PlaybackStateProtobuf_Seeking:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 60
    .line 61
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->$values()[Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 66
    .line 67
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf$1;

    .line 68
    .line 69
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf$1;-><init>()V

    .line 70
    .line 71
    .line 72
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 73
    .line 74
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->values()[Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->VALUES:[Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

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
    iput p3, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static forNumber(I)Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;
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
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->PlaybackStateProtobuf_Seeking:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->PlaybackStateProtobuf_Interrupted:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_2
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->PlaybackStateProtobuf_Stopped:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->PlaybackStateProtobuf_Paused:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_4
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->PlaybackStateProtobuf_Playing:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_5
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->PlaybackStateProtobuf_Unknown:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 36
    .line 37
    return-object p0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$e;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRSetStateMessageProto;->getDescriptor()Lcom/google/protobuf/q$h;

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
            "Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(I)Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public static valueOf(Lcom/google/protobuf/q$f;)Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/google/protobuf/q$f;->d:Lcom/google/protobuf/q$e;

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->getDescriptor()Lcom/google/protobuf/q$e;

    move-result-object v1

    if-ne v0, v1, :cond_0

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->VALUES:[Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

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

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getDescriptorForType()Lcom/google/protobuf/q$e;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->getDescriptor()Lcom/google/protobuf/q$e;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->value:I

    .line 2
    .line 3
    return p0
.end method

.method public final getValueDescriptor()Lcom/google/protobuf/q$f;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->getDescriptor()Lcom/google/protobuf/q$e;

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
