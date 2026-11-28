.class public final enum Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/K$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "ContentType"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;",
        ">;",
        "Lcom/google/protobuf/K$c;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

.field public static final enum MUSIC_VIDEO:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

.field public static final MUSIC_VIDEO_VALUE:I = 0x2

.field public static final enum SONG:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

.field public static final SONG_VALUE:I = 0x1

.field public static final enum UNKNOWN:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

.field public static final UNKNOWN_VALUE:I = 0x0

.field public static final enum UPLOADED_AUDIO:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

.field public static final UPLOADED_AUDIO_VALUE:I = 0x3

.field public static final enum UPLOADED_VIDEO:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

.field public static final UPLOADED_VIDEO_VALUE:I = 0x4

.field private static final VALUES:[Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

.field private static final internalValueMap:Lcom/google/protobuf/K$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/K$d<",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final value:I


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;
    .locals 5

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->UNKNOWN:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->SONG:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->MUSIC_VIDEO:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->UPLOADED_AUDIO:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->UPLOADED_VIDEO:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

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
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 2
    .line 3
    const-string v1, "UNKNOWN"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->UNKNOWN:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 12
    .line 13
    const-string v1, "SONG"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->SONG:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 22
    .line 23
    const-string v1, "MUSIC_VIDEO"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->MUSIC_VIDEO:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 32
    .line 33
    const-string v1, "UPLOADED_AUDIO"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->UPLOADED_AUDIO:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 40
    .line 41
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 42
    .line 43
    const-string v1, "UPLOADED_VIDEO"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->UPLOADED_VIDEO:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 50
    .line 51
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->$values()[Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 56
    .line 57
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType$1;

    .line 58
    .line 59
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType$1;-><init>()V

    .line 60
    .line 61
    .line 62
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 63
    .line 64
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->values()[Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->VALUES:[Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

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
    iput p3, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static forNumber(I)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;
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
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->UPLOADED_VIDEO:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->UPLOADED_AUDIO:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_2
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->MUSIC_VIDEO:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->SONG:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_4
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->UNKNOWN:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 30
    .line 31
    return-object p0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$e;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDescriptor()Lcom/google/protobuf/q$b;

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
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(I)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 6
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    move-result-object p0

    return-object p0
.end method

.method public static valueOf(Lcom/google/protobuf/q$f;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/q$f;->d:Lcom/google/protobuf/q$e;

    .line 2
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->getDescriptor()Lcom/google/protobuf/q$e;

    move-result-object v1

    if-ne v0, v1, :cond_0

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->VALUES:[Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    iget p0, p0, Lcom/google/protobuf/q$f;->a:I

    aget-object p0, v0, p0

    return-object p0

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "EnumValueDescriptor is not for this type."

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;
    .locals 1

    .line 5
    const-class v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getDescriptorForType()Lcom/google/protobuf/q$e;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->getDescriptor()Lcom/google/protobuf/q$e;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->value:I

    .line 2
    .line 3
    return p0
.end method

.method public final getValueDescriptor()Lcom/google/protobuf/q$f;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->getDescriptor()Lcom/google/protobuf/q$e;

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
