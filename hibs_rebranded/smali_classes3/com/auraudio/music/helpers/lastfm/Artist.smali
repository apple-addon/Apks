.class public Lcom/auraudio/music/helpers/lastfm/Artist;
.super Lcom/auraudio/music/helpers/lastfm/MusicEntry;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/helpers/lastfm/Artist$ArtistFactory;
    }
.end annotation


# static fields
.field static final FACTORY:Lcom/auraudio/music/helpers/lastfm/ItemFactory;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/helpers/lastfm/ItemFactory<",
            "Lcom/auraudio/music/helpers/lastfm/Artist;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/helpers/lastfm/Artist$ArtistFactory;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/auraudio/music/helpers/lastfm/Artist$ArtistFactory;-><init>(Lcom/auraudio/music/helpers/lastfm/Artist$1;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/auraudio/music/helpers/lastfm/Artist;->FACTORY:Lcom/auraudio/music/helpers/lastfm/ItemFactory;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/helpers/lastfm/MusicEntry;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZ)V
    .locals 0

    .line 2
    invoke-direct/range {p0 .. p6}, Lcom/auraudio/music/helpers/lastfm/MusicEntry;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZ)V

    return-void
.end method

.method public static getImages(Ljava/lang/String;IILjava/lang/String;)Lcom/auraudio/music/helpers/lastfm/PaginatedResult;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "II",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/helpers/lastfm/PaginatedResult<",
            "Lcom/auraudio/music/helpers/lastfm/Image;",
            ">;"
        }
    .end annotation

    .line 2
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 3
    invoke-static {p0}, Lcom/auraudio/music/tools/StringUtilities;->isMbid(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 4
    const-string v1, "mbid"

    invoke-interface {v0, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 5
    :cond_0
    const-string v1, "artist"

    invoke-interface {v0, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    const/4 p0, -0x1

    if-eq p1, p0, :cond_1

    .line 6
    const-string v1, "page"

    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    if-eq p2, p0, :cond_2

    .line 7
    const-string p0, "limit"

    invoke-static {p2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    :cond_2
    invoke-static {}, Lcom/auraudio/music/helpers/lastfm/Caller;->getInstance()Lcom/auraudio/music/helpers/lastfm/Caller;

    move-result-object p0

    const-string p1, "artist.getImages"

    invoke-virtual {p0, p1, p3, v0}, Lcom/auraudio/music/helpers/lastfm/Caller;->call(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lcom/auraudio/music/helpers/lastfm/Result;

    move-result-object p0

    .line 9
    const-class p1, Lcom/auraudio/music/helpers/lastfm/Image;

    invoke-static {p0, p1}, Lcom/auraudio/music/helpers/lastfm/ResponseBuilder;->buildPaginatedResult(Lcom/auraudio/music/helpers/lastfm/Result;Ljava/lang/Class;)Lcom/auraudio/music/helpers/lastfm/PaginatedResult;

    move-result-object p0

    return-object p0
.end method

.method public static getImages(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/helpers/lastfm/PaginatedResult;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/helpers/lastfm/PaginatedResult<",
            "Lcom/auraudio/music/helpers/lastfm/Image;",
            ">;"
        }
    .end annotation

    const/4 v0, -0x1

    .line 1
    invoke-static {p0, v0, v0, p1}, Lcom/auraudio/music/helpers/lastfm/Artist;->getImages(Ljava/lang/String;IILjava/lang/String;)Lcom/auraudio/music/helpers/lastfm/PaginatedResult;

    move-result-object p0

    return-object p0
.end method
