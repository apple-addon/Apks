.class public Lcom/auraudio/music/helpers/SearchOnlineHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;,
        Lcom/auraudio/music/helpers/SearchOnlineHelper$OnLoadMoreListener;,
        Lcom/auraudio/music/helpers/SearchOnlineHelper$OnReloadListener;
    }
.end annotation


# static fields
.field public static final FILTER_KEY:Ljava/lang/String; = "DTS"

.field public static final JSON_ALBUM:Ljava/lang/String; = "album"

.field public static final JSON_ALBUM_ARTISTS:Ljava/lang/String; = "artists"

.field public static final JSON_ALBUM_COLLECT:Ljava/lang/String; = "isCollect"

.field public static final JSON_ALBUM_DISKS:Ljava/lang/String; = "disks"

.field public static final JSON_ALBUM_ID:Ljava/lang/String; = "id"

.field public static final JSON_ALBUM_INTRODUCTION:Ljava/lang/String; = "introduction"

.field public static final JSON_ALBUM_INTRODUCTION_PIC_PATH:Ljava/lang/String; = "technology"

.field public static final JSON_ALBUM_INTRODUCTION_TITLE:Ljava/lang/String; = "cn_name"

.field public static final JSON_ALBUM_MUSICS:Ljava/lang/String; = "musics"

.field public static final JSON_ALBUM_MUSIC_COUNT:Ljava/lang/String; = "musiccount"

.field public static final JSON_ALBUM_NAME:Ljava/lang/String; = "name"

.field public static final JSON_ALBUM_PIC_BIG:Ljava/lang/String; = "bigimg"

.field public static final JSON_ALBUM_PIC_SMALL:Ljava/lang/String; = "smallimg"

.field public static final JSON_ALBUM_PLAYTIMES:Ljava/lang/String; = "playtimes"

.field public static final JSON_ALBUM_PLAYURL:Ljava/lang/String; = "playurl"

.field public static final JSON_ALBUM_PRICE:Ljava/lang/String; = "price"

.field public static final JSON_ALBUM_PRODUCTID:Ljava/lang/String; = "productid"

.field public static final JSON_ALBUM_SIZE:Ljava/lang/String; = "size"

.field public static final JSON_ALBUM_TRACKNO:Ljava/lang/String; = "trackno"

.field public static final JSON_ALBUM_YEAR:Ljava/lang/String; = "publishtime"

.field public static final JSON_ARTIST:Ljava/lang/String; = "artist"

.field public static final JSON_ITEMNUM:Ljava/lang/String; = "itemnum"

.field public static final JSON_LIST:Ljava/lang/String; = "list"

.field public static final JSON_MUSIC:Ljava/lang/String; = "music"

.field public static final JSON_TOTAL:Ljava/lang/String; = "total"

.field public static final RESULT_ALBUMNAME:Ljava/lang/String; = "albumname"

.field public static final RESULT_ALBUM_ID:Ljava/lang/String; = "albumid"

.field public static final RESULT_ALBUM_IMAGE_URL:Ljava/lang/String; = "albumimg"

.field public static final RESULT_ARTISTNAME:Ljava/lang/String; = "artistname"

.field public static final RESULT_CONTENT_ID:Ljava/lang/String; = "contentid"

.field public static final RESULT_IMGURL:Ljava/lang/String; = "imgurl"

.field public static final RESULT_NAME:Ljava/lang/String; = "name"

.field public static final RESULT_PLAYLIST_NAME:Ljava/lang/String; = "playlistname"

.field public static final RESULT_TYPE:Ljava/lang/String; = "type"

.field public static final SEARCH_TYPE_ALBUM:I = 0x1

.field public static final SEARCH_TYPE_ALL:I = 0x0

.field public static final SEARCH_TYPE_ARTIST:I = 0xa

.field public static final SEARCH_TYPE_MUSIC:I = 0x5

.field public static final SEARCH_TYPE_PLAYLIST:I = 0x2

.field private static mContextWeakReference:Ljava/lang/ref/WeakReference; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field public static mCount_Album:I = 0x0

.field public static mCount_Artist:I = 0x0

.field public static mCount_ItemMun:I = 0x0

.field public static mCount_Music:I = 0x0

.field public static mCount_Total:I = 0x0

.field private static volatile mHelper:Lcom/auraudio/music/helpers/SearchOnlineHelper; = null

.field public static final mLoadMaxCount_1:I = 0x3

.field public static final mLoadMaxCount_2:I = 0x1e

.field public static final mLoadMusicMaxCount_1:I = 0x3

.field private static final maxValue:I = 0x14


# instance fields
.field private DEBUG:Z

.field private final HANDLE_ALBUM:I

.field private final HANDLE_ARTIST:I

.field private final HANDLE_COUNT:I

.field private final HANDLE_MUSIC:I

.field private final SEARCH_ERROR:I

.field private TAG:Ljava/lang/String;

.field handler:Landroid/os/Handler;

.field private lists_history_record:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public mCurrentLoadCount_Album:I

.field public mCurrentLoadCount_Artist:I

.field public mCurrentLoadCount_Music:I

.field public mList_Album:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation
.end field

.field public mList_Artist:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation
.end field

.field public mList_Music:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation
.end field

.field public mList_Playlist:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation
.end field

.field public mResultMusicData:Ljava/lang/Object;

.field private mSearchText:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method private constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->DEBUG:Z

    .line 6
    .line 7
    const-string v1, "SearchOnlineHelper"

    .line 8
    .line 9
    iput-object v1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->TAG:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    iput v1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCurrentLoadCount_Album:I

    .line 13
    .line 14
    iput v1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCurrentLoadCount_Artist:I

    .line 15
    .line 16
    iput v1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCurrentLoadCount_Music:I

    .line 17
    .line 18
    new-instance v2, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v2, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mList_Album:Ljava/util/List;

    .line 24
    .line 25
    new-instance v2, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v2, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mList_Artist:Ljava/util/List;

    .line 31
    .line 32
    new-instance v2, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v2, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mList_Music:Ljava/util/List;

    .line 38
    .line 39
    new-instance v2, Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object v2, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mList_Playlist:Ljava/util/List;

    .line 45
    .line 46
    iput v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->HANDLE_COUNT:I

    .line 47
    .line 48
    const/4 v0, 0x1

    .line 49
    iput v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->HANDLE_ALBUM:I

    .line 50
    .line 51
    const/4 v0, 0x2

    .line 52
    iput v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->HANDLE_ARTIST:I

    .line 53
    .line 54
    iput v1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->HANDLE_MUSIC:I

    .line 55
    .line 56
    const/4 v0, -0x1

    .line 57
    iput v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->SEARCH_ERROR:I

    .line 58
    .line 59
    new-instance v0, Lcom/auraudio/music/helpers/SearchOnlineHelper$4;

    .line 60
    .line 61
    invoke-direct {v0, p0}, Lcom/auraudio/music/helpers/SearchOnlineHelper$4;-><init>(Lcom/auraudio/music/helpers/SearchOnlineHelper;)V

    .line 62
    .line 63
    .line 64
    iput-object v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->handler:Landroid/os/Handler;

    .line 65
    .line 66
    invoke-direct {p0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->init()V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/helpers/SearchOnlineHelper;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->handleAlbumDatas(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/helpers/SearchOnlineHelper;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->handleArtistDatas(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/helpers/SearchOnlineHelper;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->handleMusicDatas(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/helpers/SearchOnlineHelper;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->handlePlaylistDatas(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/helpers/SearchOnlineHelper;Lorg/json/JSONObject;Lorg/json/JSONObject;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->isSame(Lorg/json/JSONObject;Lorg/json/JSONObject;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/helpers/SearchOnlineHelper;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/helpers/SearchOnlineHelper;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->getResultCount(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private changeCurrentMaxCount(I)I
    .locals 2

    const/16 v0, 0x1e

    const/4 v1, 0x3

    if-eq p1, v1, :cond_1

    if-ne p1, v1, :cond_0

    goto :goto_0

    :cond_0
    add-int/2addr v0, p1

    :cond_1
    :goto_0
    return v0
.end method

.method public static getInstance(Landroid/content/Context;)Lcom/auraudio/music/helpers/SearchOnlineHelper;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mContextWeakReference:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mContextWeakReference:Ljava/lang/ref/WeakReference;

    .line 11
    .line 12
    :cond_0
    sget-object p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mHelper:Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 13
    .line 14
    if-nez p0, :cond_2

    .line 15
    .line 16
    const-class p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 17
    .line 18
    monitor-enter p0

    .line 19
    :try_start_0
    sget-object v0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mHelper:Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    new-instance v0, Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 24
    .line 25
    invoke-direct {v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;-><init>()V

    .line 26
    .line 27
    .line 28
    sput-object v0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mHelper:Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    :goto_0
    monitor-exit p0

    .line 34
    goto :goto_2

    .line 35
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    throw v0

    .line 37
    :cond_2
    :goto_2
    sget-object p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mHelper:Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 38
    .line 39
    return-object p0
.end method

.method private getInvalidStringList()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "DTS"

    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method private getListForCount(Ljava/util/List;I)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lt5/s0;",
            ">;I)",
            "Ljava/util/List<",
            "Lt5/s0;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    if-ne p2, v1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-ge v1, p2, :cond_1

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    :cond_1
    :goto_0
    const/4 v1, 0x0

    .line 25
    :goto_1
    if-ge v1, p2, :cond_2

    .line 26
    .line 27
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Lt5/s0;

    .line 32
    .line 33
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    add-int/lit8 v1, v1, 0x1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    return-object v0
.end method

.method private getResultCount(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    check-cast p1, Lorg/json/JSONObject;

    .line 2
    .line 3
    const-string v0, "total"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    sput v0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCount_Total:I

    .line 10
    .line 11
    const-string v0, "album"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    sput v0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCount_Album:I

    .line 18
    .line 19
    const-string v0, "artist"

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    sput v0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCount_Artist:I

    .line 26
    .line 27
    const-string v0, "music"

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    sput v0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCount_Music:I

    .line 34
    .line 35
    const-string v0, "itemnum"

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    sput p1, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCount_ItemMun:I

    .line 42
    .line 43
    iget-boolean p1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->DEBUG:Z

    .line 44
    .line 45
    if-eqz p1, :cond_0

    .line 46
    .line 47
    iget-object p1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->TAG:Ljava/lang/String;

    .line 48
    .line 49
    new-instance v0, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    .line 53
    .line 54
    const-string v1, "mCount_Total"

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    sget v2, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCount_Total:I

    .line 60
    .line 61
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->TAG:Ljava/lang/String;

    .line 72
    .line 73
    new-instance v0, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    sget v2, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCount_Album:I

    .line 82
    .line 83
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    iget-object p1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->TAG:Ljava/lang/String;

    .line 94
    .line 95
    new-instance v0, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    sget v2, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCount_Artist:I

    .line 104
    .line 105
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 113
    .line 114
    .line 115
    iget-object p1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->TAG:Ljava/lang/String;

    .line 116
    .line 117
    new-instance v0, Ljava/lang/StringBuilder;

    .line 118
    .line 119
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    sget v2, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCount_Music:I

    .line 126
    .line 127
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 135
    .line 136
    .line 137
    iget-object p1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->TAG:Ljava/lang/String;

    .line 138
    .line 139
    new-instance v0, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    sget v1, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCount_ItemMun:I

    .line 148
    .line 149
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 157
    .line 158
    .line 159
    :cond_0
    return-void
.end method

.method private handleAlbumDatas(Ljava/lang/Object;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mList_Album:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 7
    .line 8
    .line 9
    check-cast p1, Lorg/json/JSONObject;

    .line 10
    .line 11
    const-string v0, "list"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "total"

    .line 18
    .line 19
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    sput p1, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCount_Album:I

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    const/4 v1, 0x0

    .line 27
    :goto_0
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-ge p1, v2, :cond_3

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    const-string v3, "name"

    .line 38
    .line 39
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const-string v3, "DTS"

    .line 44
    .line 45
    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_1

    .line 50
    .line 51
    add-int/lit8 v1, v1, 0x1

    .line 52
    .line 53
    iget-boolean v3, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->DEBUG:Z

    .line 54
    .line 55
    if-eqz v3, :cond_2

    .line 56
    .line 57
    iget-object v3, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->TAG:Ljava/lang/String;

    .line 58
    .line 59
    new-instance v4, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v5, "       album name  --      ###Filter###      "

    .line 68
    .line 69
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-static {v3, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_1
    iget-object v3, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mList_Album:Ljava/util/List;

    .line 84
    .line 85
    invoke-virtual {v0, p1}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    iget-boolean v3, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->DEBUG:Z

    .line 93
    .line 94
    if-eqz v3, :cond_2

    .line 95
    .line 96
    iget-object v3, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->TAG:Ljava/lang/String;

    .line 97
    .line 98
    new-instance v4, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string v5, "       album name  --  "

    .line 107
    .line 108
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    invoke-static {v3, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 119
    .line 120
    .line 121
    :cond_2
    :goto_1
    add-int/lit8 p1, p1, 0x1

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_3
    sget p1, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCount_Album:I

    .line 125
    .line 126
    sub-int/2addr p1, v1

    .line 127
    sput p1, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCount_Album:I

    .line 128
    .line 129
    return-void
.end method

.method private handleArtistDatas(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mList_Artist:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 7
    .line 8
    .line 9
    check-cast p1, Lorg/json/JSONObject;

    .line 10
    .line 11
    const-string v0, "list"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "total"

    .line 18
    .line 19
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    sput p1, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCount_Artist:I

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    :goto_0
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-ge p1, v1, :cond_1

    .line 31
    .line 32
    iget-object v1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mList_Artist:Ljava/util/List;

    .line 33
    .line 34
    invoke-virtual {v0, p1}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    add-int/lit8 p1, p1, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    return-void
.end method

.method private handleMusicDatas(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mResultMusicData:Ljava/lang/Object;

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mList_Music:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 9
    .line 10
    .line 11
    check-cast p1, Lorg/json/JSONObject;

    .line 12
    .line 13
    const-string v0, "list"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "total"

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    sput p1, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCount_Music:I

    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    :goto_0
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-ge p1, v1, :cond_1

    .line 33
    .line 34
    iget-object v1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mList_Music:Ljava/util/List;

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    add-int/lit8 p1, p1, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    return-void
.end method

.method private handlePlaylistDatas(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mList_Playlist:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 7
    .line 8
    .line 9
    check-cast p1, Lorg/json/JSONObject;

    .line 10
    .line 11
    const-string v0, "list"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "total"

    .line 18
    .line 19
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    sput p1, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCount_Music:I

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    :goto_0
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-ge p1, v1, :cond_1

    .line 31
    .line 32
    iget-object v1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mList_Playlist:Ljava/util/List;

    .line 33
    .line 34
    invoke-virtual {v0, p1}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    add-int/lit8 p1, p1, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    return-void
.end method

.method private init()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->getSearchHistoryRecord()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->lists_history_record:Ljava/util/List;

    .line 6
    .line 7
    return-void
.end method

.method public static isConnectNetwork(Landroid/content/Context;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-string v1, "connectivity"

    .line 3
    .line 4
    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    check-cast p0, Landroid/net/ConnectivityManager;

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/net/NetworkInfo;->isAvailable()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 23
    .line 24
    .line 25
    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    goto :goto_0

    .line 30
    :catch_0
    move-exception p0

    .line 31
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    :goto_0
    return v0
.end method

.method private isSame(Lorg/json/JSONObject;Lorg/json/JSONObject;)Z
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return p1
.end method

.method private keepMaxValue(Ljava/util/List;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;I)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-le v0, p2, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    :goto_0
    if-le v0, p2, :cond_0

    .line 12
    .line 13
    add-int/lit8 v1, v0, -0x1

    .line 14
    .line 15
    invoke-interface {p1, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    add-int/lit8 v0, v0, -0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    return-void
.end method


# virtual methods
.method public addRecord(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->lists_history_record:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->lists_history_record:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->lists_history_record:Ljava/util/List;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-interface {v0, v1, p1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->lists_history_record:Ljava/util/List;

    .line 21
    .line 22
    const/16 v0, 0x14

    .line 23
    .line 24
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->keepMaxValue(Ljava/util/List;I)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->lists_history_record:Ljava/util/List;

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->saveSearchHistoryRecord(Ljava/util/List;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public checkCanSearchOnline()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "checkCanSearchOnline: is reture false!!!!!"

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public cleanHistoryRecord()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->lists_history_record:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->lists_history_record:Ljava/util/List;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->saveSearchHistoryRecord(Ljava/util/List;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public getHistoryRecordForPosition(I)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->lists_history_record:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/String;

    .line 8
    .line 9
    return-object p1
.end method

.method public getHistoryRecordSize()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->lists_history_record:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getSearchHistoryRecord()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "sp_search_history_key"

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getSringArray2(Ljava/lang/String;Landroid/content/Context;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-ge v1, v2, :cond_1

    .line 21
    .line 22
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Ljava/lang/String;

    .line 27
    .line 28
    const-string v3, ""

    .line 29
    .line 30
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    invoke-interface {v0, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    return-object v0
.end method

.method public loadMore(ILcom/auraudio/music/helpers/SearchOnlineHelper$OnLoadMoreListener;)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p1, v0, :cond_2

    .line 3
    .line 4
    const/4 v0, 0x5

    .line 5
    if-eq p1, v0, :cond_1

    .line 6
    .line 7
    const/16 v0, 0xa

    .line 8
    .line 9
    if-eq p1, v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCurrentLoadCount_Artist:I

    .line 15
    .line 16
    invoke-direct {p0, v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->changeCurrentMaxCount(I)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iput v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCurrentLoadCount_Artist:I

    .line 21
    .line 22
    :goto_0
    move v4, v0

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    iget v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCurrentLoadCount_Music:I

    .line 25
    .line 26
    invoke-direct {p0, v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->changeCurrentMaxCount(I)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iput v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCurrentLoadCount_Music:I

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    iget v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCurrentLoadCount_Album:I

    .line 34
    .line 35
    invoke-direct {p0, v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->changeCurrentMaxCount(I)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iput v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCurrentLoadCount_Album:I

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :goto_1
    iget-object v2, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mSearchText:Ljava/lang/String;

    .line 43
    .line 44
    new-instance v6, Lcom/auraudio/music/helpers/SearchOnlineHelper$5;

    .line 45
    .line 46
    invoke-direct {v6, p0, p2}, Lcom/auraudio/music/helpers/SearchOnlineHelper$5;-><init>(Lcom/auraudio/music/helpers/SearchOnlineHelper;Lcom/auraudio/music/helpers/SearchOnlineHelper$OnLoadMoreListener;)V

    .line 47
    .line 48
    .line 49
    const/4 v3, 0x0

    .line 50
    move-object v1, p0

    .line 51
    move v5, p1

    .line 52
    invoke-virtual/range {v1 .. v6}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->search(Ljava/lang/String;IIILcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public onDestory()V
    .locals 0

    return-void
.end method

.method public reload(ILcom/auraudio/music/helpers/SearchOnlineHelper$OnReloadListener;)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p1, v0, :cond_2

    .line 3
    .line 4
    const/4 v0, 0x5

    .line 5
    if-eq p1, v0, :cond_1

    .line 6
    .line 7
    const/16 v0, 0xa

    .line 8
    .line 9
    if-eq p1, v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCurrentLoadCount_Artist:I

    .line 15
    .line 16
    :goto_0
    move v4, v0

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    iget v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCurrentLoadCount_Music:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_2
    iget v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCurrentLoadCount_Album:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :goto_1
    iget-object v2, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mSearchText:Ljava/lang/String;

    .line 25
    .line 26
    new-instance v6, Lcom/auraudio/music/helpers/SearchOnlineHelper$6;

    .line 27
    .line 28
    invoke-direct {v6, p0, p2}, Lcom/auraudio/music/helpers/SearchOnlineHelper$6;-><init>(Lcom/auraudio/music/helpers/SearchOnlineHelper;Lcom/auraudio/music/helpers/SearchOnlineHelper$OnReloadListener;)V

    .line 29
    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    move-object v1, p0

    .line 33
    move v5, p1

    .line 34
    invoke-virtual/range {v1 .. v6}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->search(Ljava/lang/String;IIILcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public saveSearchHistoryRecord(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "sp_search_history_key"

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setSringArray2(Ljava/lang/String;Ljava/util/List;Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public search(Ljava/lang/String;IIILcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V
    .locals 5

    if-nez p1, :cond_0

    return-void

    .line 13
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->getInvalidStringList()Ljava/util/List;

    move-result-object v0

    .line 14
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 15
    invoke-virtual {p1, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 p1, 0x0

    .line 16
    invoke-interface {p5, p1, v2, p4}, Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;->onSearchResult(ILjava/lang/Object;I)V

    return-void

    .line 17
    :cond_2
    const-string v0, "hiby://hibymusic/content/search"

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    .line 18
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    move-result-object v1

    const-string v3, "www.dfim.com"

    invoke-virtual {v1, v3}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    move-result-object v1

    if-eqz v1, :cond_3

    .line 19
    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 20
    const-string v4, "searchContent"

    invoke-interface {v3, v4, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    const-string p2, "startIndex"

    invoke-interface {v3, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    const-string p2, "searchType"

    invoke-interface {v3, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    const-string p2, "maxCount"

    invoke-interface {v3, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    new-instance p1, Lcom/auraudio/music/helpers/SearchOnlineHelper$1;

    invoke-direct {p1, p0, p4, p5}, Lcom/auraudio/music/helpers/SearchOnlineHelper$1;-><init>(Lcom/auraudio/music/helpers/SearchOnlineHelper;ILcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V

    invoke-interface {v1, v0, v3, v2, p1}, Lcom/auraudio/music/online/k;->query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;Lcom/auraudio/music/online/e;)V

    :cond_3
    return-void
.end method

.method public search(Ljava/lang/String;Ljava/lang/String;IILcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V
    .locals 7

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mSearchText:Ljava/lang/String;

    const/4 v0, 0x3

    .line 2
    iput v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCurrentLoadCount_Album:I

    .line 3
    iput v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCurrentLoadCount_Artist:I

    .line 4
    iput v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCurrentLoadCount_Music:I

    .line 5
    const-string v0, "TRACKS"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v5, 0x5

    move-object v1, p0

    move-object v2, p1

    move v3, p3

    move v4, p4

    move-object v6, p5

    .line 6
    invoke-virtual/range {v1 .. v6}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->search(Ljava/lang/String;IIILcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V

    goto :goto_0

    .line 7
    :cond_0
    const-string v0, "ALBUMS"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v5, 0x1

    move-object v1, p0

    move-object v2, p1

    move v3, p3

    move v4, p4

    move-object v6, p5

    .line 8
    invoke-virtual/range {v1 .. v6}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->search(Ljava/lang/String;IIILcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V

    goto :goto_0

    .line 9
    :cond_1
    const-string v0, "ARTISTS"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    const/16 v5, 0xa

    move-object v1, p0

    move-object v2, p1

    move v3, p3

    move v4, p4

    move-object v6, p5

    .line 10
    invoke-virtual/range {v1 .. v6}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->search(Ljava/lang/String;IIILcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V

    goto :goto_0

    .line 11
    :cond_2
    const-string v0, "PLAYLISTS"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_3

    const/4 v4, 0x2

    move-object v0, p0

    move-object v1, p1

    move v2, p3

    move v3, p4

    move-object v5, p5

    .line 12
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->search(Ljava/lang/String;IIILcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V

    :cond_3
    :goto_0
    return-void
.end method

.method public searchAlbum(Ljava/lang/String;Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V
    .locals 6

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mSearchText:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v3, 0x3

    .line 4
    iput v3, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCurrentLoadCount_Album:I

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v4, 0x1

    .line 8
    move-object v0, p0

    .line 9
    move-object v1, p1

    .line 10
    move-object v5, p2

    .line 11
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->search(Ljava/lang/String;IIILcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public searchAlubm(JLcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V
    .locals 3

    .line 1
    const-string v0, "hiby://hibymusic/content/album/"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "www.dfim.com"

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-static {v0, p1, p2}, Landroid/content/ContentUris;->withAppendedId(Landroid/net/Uri;J)Landroid/net/Uri;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    new-instance p2, Lcom/auraudio/music/helpers/SearchOnlineHelper$2;

    .line 24
    .line 25
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/helpers/SearchOnlineHelper$2;-><init>(Lcom/auraudio/music/helpers/SearchOnlineHelper;Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V

    .line 26
    .line 27
    .line 28
    const/4 p3, 0x0

    .line 29
    invoke-interface {v1, p1, p3, p3, p2}, Lcom/auraudio/music/online/k;->query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;Lcom/auraudio/music/online/e;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public searchArtist(Ljava/lang/String;Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V
    .locals 6

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mSearchText:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v3, 0x3

    .line 4
    iput v3, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCurrentLoadCount_Artist:I

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    const/16 v4, 0xa

    .line 8
    .line 9
    move-object v0, p0

    .line 10
    move-object v1, p1

    .line 11
    move-object v5, p2

    .line 12
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->search(Ljava/lang/String;IIILcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public searchAudio(Ljava/lang/String;Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V
    .locals 6

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mSearchText:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v3, 0x3

    .line 4
    iput v3, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mCurrentLoadCount_Music:I

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v4, 0x5

    .line 8
    move-object v0, p0

    .line 9
    move-object v1, p1

    .line 10
    move-object v5, p2

    .line 11
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->search(Ljava/lang/String;IIILcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public searchPlaylist(JLcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "HiFiPlaylist"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-nez v2, :cond_0

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    const/4 v3, -0x1

    .line 44
    invoke-interface {p3, v2, v1, v3}, Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;->onSearchResult(ILjava/lang/Object;I)V

    .line 45
    .line 46
    .line 47
    :cond_0
    const-string v2, "hiby://hibymusic/content/playlist/"

    .line 48
    .line 49
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    const-string v4, "www.dfim.com"

    .line 58
    .line 59
    invoke-virtual {v3, v4}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    if-eqz v3, :cond_1

    .line 64
    .line 65
    invoke-static {v2, p1, p2}, Landroid/content/ContentUris;->withAppendedId(Landroid/net/Uri;J)Landroid/net/Uri;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    new-instance p2, Lcom/auraudio/music/helpers/SearchOnlineHelper$3;

    .line 70
    .line 71
    invoke-direct {p2, p0, v1, p3, v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper$3;-><init>(Lcom/auraudio/music/helpers/SearchOnlineHelper;Lorg/json/JSONObject;Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const/4 p3, 0x0

    .line 75
    invoke-interface {v3, p1, p3, p3, p2}, Lcom/auraudio/music/online/k;->query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;Lcom/auraudio/music/online/e;)V

    .line 76
    .line 77
    .line 78
    :cond_1
    return-void
.end method
