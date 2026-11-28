.class public Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$IRandomModeNextPosGetter;,
        Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$OrderPlayMode;,
        Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$SingleCylePlayMode;,
        Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;,
        Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$ListLoopPlayMode;,
        Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$FolderLoopPlayMode;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "ListLoopPlayMode"

.field private static mPlaymodes:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Lcom/auraudio/music/smartplayer/meta/PlayMode;",
            "Lcom/auraudio/music/smartplayer/meta/IPlayMode;",
            ">;"
        }
    .end annotation
.end field

.field static randomCount:I

.field private static randomModeNextPosGetter:Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$IRandomModeNextPosGetter;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;->mPlaymodes:Ljava/util/HashMap;

    .line 7
    .line 8
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/PlayMode;->ORDER:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 9
    .line 10
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$OrderPlayMode;

    .line 11
    .line 12
    invoke-direct {v2}, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$OrderPlayMode;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;->mPlaymodes:Ljava/util/HashMap;

    .line 19
    .line 20
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/PlayMode;->SINGLE:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 21
    .line 22
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$SingleCylePlayMode;

    .line 23
    .line 24
    invoke-direct {v2}, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$SingleCylePlayMode;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;->mPlaymodes:Ljava/util/HashMap;

    .line 31
    .line 32
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/PlayMode;->RANDOM:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 33
    .line 34
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;

    .line 35
    .line 36
    invoke-direct {v2}, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;->mPlaymodes:Ljava/util/HashMap;

    .line 43
    .line 44
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/PlayMode;->LIST_LOOP:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 45
    .line 46
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$ListLoopPlayMode;

    .line 47
    .line 48
    invoke-direct {v2}, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$ListLoopPlayMode;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;->mPlaymodes:Ljava/util/HashMap;

    .line 55
    .line 56
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/PlayMode;->FOLDER_LOOP:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 57
    .line 58
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$FolderLoopPlayMode;

    .line 59
    .line 60
    invoke-direct {v2}, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$FolderLoopPlayMode;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    const/4 v0, 0x0

    .line 67
    sput v0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;->randomCount:I

    .line 68
    .line 69
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static GetPlayModeImpl(Lcom/auraudio/music/smartplayer/meta/PlayMode;)Lcom/auraudio/music/smartplayer/meta/IPlayMode;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;->mPlaymodes:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/auraudio/music/smartplayer/meta/IPlayMode;

    .line 8
    .line 9
    return-object p0
.end method

.method public static synthetic access$000()Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$IRandomModeNextPosGetter;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;->randomModeNextPosGetter:Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$IRandomModeNextPosGetter;

    .line 2
    .line 3
    return-object v0
.end method

.method public static getSingleNext(ILcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)I
    .locals 0

    .line 1
    add-int/lit8 p0, p0, 0x1

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->size()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-ne p0, p1, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    :cond_0
    return p0
.end method

.method public static getSinglePrevious(ILcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)I
    .locals 0

    .line 1
    add-int/lit8 p0, p0, -0x1

    .line 2
    .line 3
    if-gtz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->size()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    add-int/lit8 p0, p0, -0x1

    .line 10
    .line 11
    :cond_0
    return p0
.end method

.method public static setRandomModeNextPosGetter(Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$IRandomModeNextPosGetter;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;->randomModeNextPosGetter:Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$IRandomModeNextPosGetter;

    .line 2
    .line 3
    return-void
.end method
