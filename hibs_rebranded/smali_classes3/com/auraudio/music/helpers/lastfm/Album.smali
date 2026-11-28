.class public Lcom/auraudio/music/helpers/lastfm/Album;
.super Lcom/auraudio/music/helpers/lastfm/MusicEntry;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/helpers/lastfm/Album$AlbumFactory;
    }
.end annotation


# static fields
.field static final FACTORY:Lcom/auraudio/music/helpers/lastfm/ItemFactory;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/helpers/lastfm/ItemFactory<",
            "Lcom/auraudio/music/helpers/lastfm/Album;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private artist:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/helpers/lastfm/Album$AlbumFactory;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/auraudio/music/helpers/lastfm/Album$AlbumFactory;-><init>(Lcom/auraudio/music/helpers/lastfm/Album$1;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/auraudio/music/helpers/lastfm/Album;->FACTORY:Lcom/auraudio/music/helpers/lastfm/ItemFactory;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/helpers/lastfm/MusicEntry;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    iput-object p3, p0, Lcom/auraudio/music/helpers/lastfm/Album;->artist:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZLjava/lang/String;)V
    .locals 0

    .line 4
    invoke-direct/range {p0 .. p6}, Lcom/auraudio/music/helpers/lastfm/MusicEntry;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZ)V

    .line 5
    iput-object p7, p0, Lcom/auraudio/music/helpers/lastfm/Album;->artist:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/lastfm/Album$1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/helpers/lastfm/Album;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/helpers/lastfm/Album;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/helpers/lastfm/Album;->artist:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/helpers/lastfm/Album;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/lastfm/Album;->artist:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static getInfo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/helpers/lastfm/Album;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-static {p0, p1, v0, p2}, Lcom/auraudio/music/helpers/lastfm/Album;->getInfo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/helpers/lastfm/Album;

    move-result-object p0

    return-object p0
.end method

.method public static getInfo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/helpers/lastfm/Album;
    .locals 2

    .line 2
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 3
    invoke-static {p1}, Lcom/auraudio/music/tools/StringUtilities;->isMbid(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 4
    const-string p0, "mbid"

    invoke-interface {v0, p0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 5
    :cond_0
    const-string v1, "artist"

    invoke-interface {v0, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    const-string p0, "album"

    invoke-interface {v0, p0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    if-eqz p2, :cond_1

    .line 7
    const-string p0, "username"

    invoke-interface {v0, p0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    :cond_1
    invoke-static {}, Lcom/auraudio/music/helpers/lastfm/Caller;->getInstance()Lcom/auraudio/music/helpers/lastfm/Caller;

    move-result-object p0

    const-string p1, "album.getInfo"

    invoke-virtual {p0, p1, p3, v0}, Lcom/auraudio/music/helpers/lastfm/Caller;->call(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lcom/auraudio/music/helpers/lastfm/Result;

    move-result-object p0

    .line 9
    const-class p1, Lcom/auraudio/music/helpers/lastfm/Album;

    invoke-static {p0, p1}, Lcom/auraudio/music/helpers/lastfm/ResponseBuilder;->buildItem(Lcom/auraudio/music/helpers/lastfm/Result;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/auraudio/music/helpers/lastfm/Album;

    return-object p0
.end method


# virtual methods
.method public getArtist()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/lastfm/Album;->artist:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
