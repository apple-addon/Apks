.class public final enum Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/K$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/Container;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "ContainerType"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;",
        ">;",
        "Lcom/google/protobuf/K$c;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

.field public static final enum ALBUM:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

.field public static final ALBUM_VALUE:I = 0x1

.field public static final enum ARTIST:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

.field public static final ARTIST_VALUE:I = 0x2

.field public static final enum COMPOSER:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

.field public static final COMPOSER_VALUE:I = 0x4

.field public static final enum GENRE:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

.field public static final GENRE_VALUE:I = 0x3

.field public static final enum PLAYLIST:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

.field public static final PLAYLIST_VALUE:I = 0x5

.field public static final enum RADIO_STATION:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

.field public static final RADIO_STATION_VALUE:I = 0x8

.field public static final enum SEASON:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

.field public static final SEASON_VALUE:I = 0x7

.field public static final enum SHOW:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

.field public static final SHOW_VALUE:I = 0x6

.field public static final enum UNKNOWN:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

.field public static final UNKNOWN_VALUE:I

.field private static final VALUES:[Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

.field private static final internalValueMap:Lcom/google/protobuf/K$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/K$d<",
            "Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final value:I


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;
    .locals 9

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->UNKNOWN:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->ALBUM:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->ARTIST:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->GENRE:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->COMPOSER:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->PLAYLIST:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 12
    .line 13
    sget-object v6, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->SHOW:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 14
    .line 15
    sget-object v7, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->SEASON:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 16
    .line 17
    sget-object v8, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->RADIO_STATION:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 18
    .line 19
    filled-new-array/range {v0 .. v8}, [Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 2
    .line 3
    const-string v1, "UNKNOWN"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->UNKNOWN:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 12
    .line 13
    const-string v1, "ALBUM"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->ALBUM:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 22
    .line 23
    const-string v1, "ARTIST"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->ARTIST:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 32
    .line 33
    const-string v1, "GENRE"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->GENRE:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 40
    .line 41
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 42
    .line 43
    const-string v1, "COMPOSER"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->COMPOSER:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 50
    .line 51
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 52
    .line 53
    const-string v1, "PLAYLIST"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->PLAYLIST:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 62
    .line 63
    const-string v1, "SHOW"

    .line 64
    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;-><init>(Ljava/lang/String;II)V

    .line 67
    .line 68
    .line 69
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->SHOW:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 70
    .line 71
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 72
    .line 73
    const-string v1, "SEASON"

    .line 74
    .line 75
    const/4 v2, 0x7

    .line 76
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;-><init>(Ljava/lang/String;II)V

    .line 77
    .line 78
    .line 79
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->SEASON:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 80
    .line 81
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 82
    .line 83
    const-string v1, "RADIO_STATION"

    .line 84
    .line 85
    const/16 v2, 0x8

    .line 86
    .line 87
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;-><init>(Ljava/lang/String;II)V

    .line 88
    .line 89
    .line 90
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->RADIO_STATION:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 91
    .line 92
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->$values()[Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 97
    .line 98
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType$1;

    .line 99
    .line 100
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType$1;-><init>()V

    .line 101
    .line 102
    .line 103
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 104
    .line 105
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->values()[Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->VALUES:[Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 110
    .line 111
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
    iput p3, p0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static forNumber(I)Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;
    .locals 0

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return-object p0

    .line 6
    :pswitch_0
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->RADIO_STATION:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 7
    .line 8
    return-object p0

    .line 9
    :pswitch_1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->SEASON:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 10
    .line 11
    return-object p0

    .line 12
    :pswitch_2
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->SHOW:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 13
    .line 14
    return-object p0

    .line 15
    :pswitch_3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->PLAYLIST:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 16
    .line 17
    return-object p0

    .line 18
    :pswitch_4
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->COMPOSER:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 19
    .line 20
    return-object p0

    .line 21
    :pswitch_5
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->GENRE:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_6
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->ARTIST:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 25
    .line 26
    return-object p0

    .line 27
    :pswitch_7
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->ALBUM:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 28
    .line 29
    return-object p0

    .line 30
    :pswitch_8
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->UNKNOWN:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 31
    .line 32
    return-object p0

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$e;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/Container;->getDescriptor()Lcom/google/protobuf/q$b;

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
            "Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(I)Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    move-result-object p0

    return-object p0
.end method

.method public static valueOf(Lcom/google/protobuf/q$f;)Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/google/protobuf/q$f;->d:Lcom/google/protobuf/q$e;

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->getDescriptor()Lcom/google/protobuf/q$e;

    move-result-object v1

    if-ne v0, v1, :cond_0

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->VALUES:[Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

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

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getDescriptorForType()Lcom/google/protobuf/q$e;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->getDescriptor()Lcom/google/protobuf/q$e;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->value:I

    .line 2
    .line 3
    return p0
.end method

.method public final getValueDescriptor()Lcom/google/protobuf/q$f;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->getDescriptor()Lcom/google/protobuf/q$e;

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
