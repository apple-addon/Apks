.class public final enum LEa/b$c;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LEa/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LEa/b$c$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LEa/b$c;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LEa/b$c;

.field public static final enum ALBUM:LEa/b$c;

.field public static final enum ARTIST:LEa/b$c;

.field public static final Companion:LEa/b$c$a;

.field public static final enum PLAYLIST:LEa/b$c;

.field public static final enum SONG:LEa/b$c;

.field public static final enum STATION:LEa/b$c;


# instance fields
.field private final classType:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field private final contentType:Ljava/lang/String;

.field private final searchName:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v0, LEa/b$c;

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    const-string v3, "artists"

    .line 5
    .line 6
    const-string v1, "ARTIST"

    .line 7
    .line 8
    const-string v4, "vnd.android.cursor.item/artist"

    .line 9
    .line 10
    const-class v5, Lcom/apple/android/music/model/Artist;

    .line 11
    .line 12
    invoke-direct/range {v0 .. v5}, LEa/b$c;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Class;)V

    .line 13
    .line 14
    .line 15
    sput-object v0, LEa/b$c;->ARTIST:LEa/b$c;

    .line 16
    .line 17
    new-instance v1, LEa/b$c;

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    const-string v4, "albums"

    .line 21
    .line 22
    const-string v2, "ALBUM"

    .line 23
    .line 24
    const-string v5, "vnd.android.cursor.item/album"

    .line 25
    .line 26
    const-class v6, Lcom/apple/android/music/model/Album;

    .line 27
    .line 28
    invoke-direct/range {v1 .. v6}, LEa/b$c;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Class;)V

    .line 29
    .line 30
    .line 31
    sput-object v1, LEa/b$c;->ALBUM:LEa/b$c;

    .line 32
    .line 33
    new-instance v2, LEa/b$c;

    .line 34
    .line 35
    const/4 v4, 0x2

    .line 36
    const-string v5, "playlists"

    .line 37
    .line 38
    const-string v3, "PLAYLIST"

    .line 39
    .line 40
    const-string v6, "vnd.android.cursor.item/playlist"

    .line 41
    .line 42
    const-class v7, Lcom/apple/android/music/model/Playlist;

    .line 43
    .line 44
    invoke-direct/range {v2 .. v7}, LEa/b$c;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Class;)V

    .line 45
    .line 46
    .line 47
    sput-object v2, LEa/b$c;->PLAYLIST:LEa/b$c;

    .line 48
    .line 49
    new-instance v3, LEa/b$c;

    .line 50
    .line 51
    const/4 v5, 0x3

    .line 52
    const-string v6, "songs"

    .line 53
    .line 54
    const-string v4, "SONG"

    .line 55
    .line 56
    const-string v7, "vnd.android.cursor.item/audio"

    .line 57
    .line 58
    const-class v8, Lcom/apple/android/music/model/Song;

    .line 59
    .line 60
    invoke-direct/range {v3 .. v8}, LEa/b$c;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Class;)V

    .line 61
    .line 62
    .line 63
    sput-object v3, LEa/b$c;->SONG:LEa/b$c;

    .line 64
    .line 65
    new-instance v4, LEa/b$c;

    .line 66
    .line 67
    const/4 v6, 0x4

    .line 68
    const-string v7, "stations"

    .line 69
    .line 70
    const-string v5, "STATION"

    .line 71
    .line 72
    const-string v8, "vnd.android.cursor.item/radio"

    .line 73
    .line 74
    const-class v9, Lcom/apple/android/music/model/RadioStation;

    .line 75
    .line 76
    invoke-direct/range {v4 .. v9}, LEa/b$c;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Class;)V

    .line 77
    .line 78
    .line 79
    sput-object v4, LEa/b$c;->STATION:LEa/b$c;

    .line 80
    .line 81
    filled-new-array {v0, v1, v2, v3, v4}, [LEa/b$c;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    sput-object v0, LEa/b$c;->$VALUES:[LEa/b$c;

    .line 86
    .line 87
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    sput-object v0, LEa/b$c;->$ENTRIES:Lhi/a;

    .line 92
    .line 93
    new-instance v0, LEa/b$c$a;

    .line 94
    .line 95
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 96
    .line 97
    .line 98
    sput-object v0, LEa/b$c;->Companion:LEa/b$c$a;

    .line 99
    .line 100
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LEa/b$c;->searchName:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p4, p0, LEa/b$c;->contentType:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p5, p0, LEa/b$c;->classType:Ljava/lang/Class;

    .line 9
    .line 10
    return-void
.end method

.method public static e()Lhi/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lhi/a<",
            "LEa/b$c;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LEa/b$c;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LEa/b$c;
    .locals 1

    .line 1
    const-class v0, LEa/b$c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LEa/b$c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LEa/b$c;
    .locals 1

    .line 1
    sget-object v0, LEa/b$c;->$VALUES:[LEa/b$c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LEa/b$c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LEa/b$c;->contentType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LEa/b$c;->searchName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
