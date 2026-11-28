.class public final enum LN6/i$b;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN6/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LN6/i$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[LN6/i$b;

.field public static final enum APPLE_MUSIC_PLAYLISTS:LN6/i$b;

.field public static final enum COLLABORATIVE_PLAYLISTS:LN6/i$b;

.field public static final enum FAVORITES_PLAYLIST:LN6/i$b;

.field public static final enum PERSONALIZED_PLAYLISTS:LN6/i$b;

.field public static final enum SMART_PLAYLISTS:LN6/i$b;

.field public static final enum USER_CREATED_PLAYLISTS:LN6/i$b;


# instance fields
.field private final playlistsType:I


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, LN6/i$b;

    .line 2
    .line 3
    const-string v1, "USER_CREATED_PLAYLISTS"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, LN6/i$b;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LN6/i$b;->USER_CREATED_PLAYLISTS:LN6/i$b;

    .line 11
    .line 12
    new-instance v1, LN6/i$b;

    .line 13
    .line 14
    const-string v2, "APPLE_MUSIC_PLAYLISTS"

    .line 15
    .line 16
    const/4 v4, 0x2

    .line 17
    invoke-direct {v1, v2, v3, v4}, LN6/i$b;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v1, LN6/i$b;->APPLE_MUSIC_PLAYLISTS:LN6/i$b;

    .line 21
    .line 22
    new-instance v2, LN6/i$b;

    .line 23
    .line 24
    const-string v3, "SMART_PLAYLISTS"

    .line 25
    .line 26
    const/4 v5, 0x4

    .line 27
    invoke-direct {v2, v3, v4, v5}, LN6/i$b;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v2, LN6/i$b;->SMART_PLAYLISTS:LN6/i$b;

    .line 31
    .line 32
    new-instance v3, LN6/i$b;

    .line 33
    .line 34
    const/16 v4, 0x8

    .line 35
    .line 36
    const-string v6, "PERSONALIZED_PLAYLISTS"

    .line 37
    .line 38
    const/4 v7, 0x3

    .line 39
    invoke-direct {v3, v6, v7, v4}, LN6/i$b;-><init>(Ljava/lang/String;II)V

    .line 40
    .line 41
    .line 42
    sput-object v3, LN6/i$b;->PERSONALIZED_PLAYLISTS:LN6/i$b;

    .line 43
    .line 44
    new-instance v4, LN6/i$b;

    .line 45
    .line 46
    const-string v6, "COLLABORATIVE_PLAYLISTS"

    .line 47
    .line 48
    const/16 v7, 0x10

    .line 49
    .line 50
    invoke-direct {v4, v6, v5, v7}, LN6/i$b;-><init>(Ljava/lang/String;II)V

    .line 51
    .line 52
    .line 53
    sput-object v4, LN6/i$b;->COLLABORATIVE_PLAYLISTS:LN6/i$b;

    .line 54
    .line 55
    new-instance v5, LN6/i$b;

    .line 56
    .line 57
    const/16 v6, 0x20

    .line 58
    .line 59
    const-string v7, "FAVORITES_PLAYLIST"

    .line 60
    .line 61
    const/4 v8, 0x5

    .line 62
    invoke-direct {v5, v7, v8, v6}, LN6/i$b;-><init>(Ljava/lang/String;II)V

    .line 63
    .line 64
    .line 65
    sput-object v5, LN6/i$b;->FAVORITES_PLAYLIST:LN6/i$b;

    .line 66
    .line 67
    filled-new-array/range {v0 .. v5}, [LN6/i$b;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sput-object v0, LN6/i$b;->$VALUES:[LN6/i$b;

    .line 72
    .line 73
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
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
    iput p3, p0, LN6/i$b;->playlistsType:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LN6/i$b;
    .locals 1

    .line 1
    const-class v0, LN6/i$b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LN6/i$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LN6/i$b;
    .locals 1

    .line 1
    sget-object v0, LN6/i$b;->$VALUES:[LN6/i$b;

    .line 2
    .line 3
    invoke-virtual {v0}, [LN6/i$b;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LN6/i$b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, LN6/i$b;->playlistsType:I

    .line 2
    .line 3
    return p0
.end method
