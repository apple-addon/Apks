.class public final enum Lcom/apple/android/music/model/search/SearchHintEntity;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/model/search/SearchHintEntity;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/model/search/SearchHintEntity;

.field public static final enum ALBUM:Lcom/apple/android/music/model/search/SearchHintEntity;

.field public static final enum ARTIST:Lcom/apple/android/music/model/search/SearchHintEntity;

.field public static final enum EPISODE:Lcom/apple/android/music/model/search/SearchHintEntity;

.field public static final enum LYRICS:Lcom/apple/android/music/model/search/SearchHintEntity;

.field public static final enum PEOPLE:Lcom/apple/android/music/model/search/SearchHintEntity;

.field public static final enum PLAYLIST:Lcom/apple/android/music/model/search/SearchHintEntity;

.field public static final enum SEARCH_GENRE:Lcom/apple/android/music/model/search/SearchHintEntity;

.field public static final enum SONG:Lcom/apple/android/music/model/search/SearchHintEntity;

.field public static final enum USER_PLAYLIST:Lcom/apple/android/music/model/search/SearchHintEntity;


# instance fields
.field private final hintKey:Ljava/lang/String;


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/model/search/SearchHintEntity;
    .locals 9

    .line 1
    sget-object v0, Lcom/apple/android/music/model/search/SearchHintEntity;->PEOPLE:Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/model/search/SearchHintEntity;->USER_PLAYLIST:Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/model/search/SearchHintEntity;->ARTIST:Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/model/search/SearchHintEntity;->ALBUM:Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/model/search/SearchHintEntity;->SONG:Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/android/music/model/search/SearchHintEntity;->PLAYLIST:Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 12
    .line 13
    sget-object v6, Lcom/apple/android/music/model/search/SearchHintEntity;->SEARCH_GENRE:Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 14
    .line 15
    sget-object v7, Lcom/apple/android/music/model/search/SearchHintEntity;->EPISODE:Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 16
    .line 17
    sget-object v8, Lcom/apple/android/music/model/search/SearchHintEntity;->LYRICS:Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 18
    .line 19
    filled-new-array/range {v0 .. v8}, [Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "user"

    .line 5
    .line 6
    const-string v3, "PEOPLE"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/model/search/SearchHintEntity;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/model/search/SearchHintEntity;->PEOPLE:Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 12
    .line 13
    new-instance v0, Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "userPlaylist"

    .line 17
    .line 18
    const-string v3, "USER_PLAYLIST"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/model/search/SearchHintEntity;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/apple/android/music/model/search/SearchHintEntity;->USER_PLAYLIST:Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 24
    .line 25
    new-instance v0, Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "musicalArtist"

    .line 29
    .line 30
    const-string v3, "ARTIST"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/model/search/SearchHintEntity;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/apple/android/music/model/search/SearchHintEntity;->ARTIST:Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 36
    .line 37
    new-instance v0, Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const-string v2, "album"

    .line 41
    .line 42
    const-string v3, "ALBUM"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/model/search/SearchHintEntity;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lcom/apple/android/music/model/search/SearchHintEntity;->ALBUM:Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 48
    .line 49
    new-instance v0, Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 50
    .line 51
    const-string v1, "SONG"

    .line 52
    .line 53
    const/4 v2, 0x4

    .line 54
    const-string v3, "song"

    .line 55
    .line 56
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/model/search/SearchHintEntity;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/android/music/model/search/SearchHintEntity;->SONG:Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 62
    .line 63
    const/4 v1, 0x5

    .line 64
    const-string v2, "musicPlaylist"

    .line 65
    .line 66
    const-string v4, "PLAYLIST"

    .line 67
    .line 68
    invoke-direct {v0, v4, v1, v2}, Lcom/apple/android/music/model/search/SearchHintEntity;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lcom/apple/android/music/model/search/SearchHintEntity;->PLAYLIST:Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 72
    .line 73
    new-instance v0, Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 74
    .line 75
    const/4 v1, 0x6

    .line 76
    const-string v2, "musicGenre"

    .line 77
    .line 78
    const-string v4, "SEARCH_GENRE"

    .line 79
    .line 80
    invoke-direct {v0, v4, v1, v2}, Lcom/apple/android/music/model/search/SearchHintEntity;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sput-object v0, Lcom/apple/android/music/model/search/SearchHintEntity;->SEARCH_GENRE:Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 84
    .line 85
    new-instance v0, Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 86
    .line 87
    const/4 v1, 0x7

    .line 88
    const-string v2, "tvEpisode"

    .line 89
    .line 90
    const-string v4, "EPISODE"

    .line 91
    .line 92
    invoke-direct {v0, v4, v1, v2}, Lcom/apple/android/music/model/search/SearchHintEntity;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    sput-object v0, Lcom/apple/android/music/model/search/SearchHintEntity;->EPISODE:Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 96
    .line 97
    new-instance v0, Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 98
    .line 99
    const-string v1, "LYRICS"

    .line 100
    .line 101
    const/16 v2, 0x8

    .line 102
    .line 103
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/model/search/SearchHintEntity;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 104
    .line 105
    .line 106
    sput-object v0, Lcom/apple/android/music/model/search/SearchHintEntity;->LYRICS:Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 107
    .line 108
    invoke-static {}, Lcom/apple/android/music/model/search/SearchHintEntity;->$values()[Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    sput-object v0, Lcom/apple/android/music/model/search/SearchHintEntity;->$VALUES:[Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 113
    .line 114
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/android/music/model/search/SearchHintEntity;->hintKey:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/model/search/SearchHintEntity;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/model/search/SearchHintEntity;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/model/search/SearchHintEntity;->$VALUES:[Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/model/search/SearchHintEntity;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/model/search/SearchHintEntity;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getKey()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/search/SearchHintEntity;->hintKey:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
