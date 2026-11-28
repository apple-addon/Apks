.class Lcom/auraudio/music/helpers/lastfm/Album$AlbumFactory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/lastfm/ItemFactory;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/helpers/lastfm/Album;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "AlbumFactory"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/helpers/lastfm/ItemFactory<",
        "Lcom/auraudio/music/helpers/lastfm/Album;",
        ">;"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/helpers/lastfm/Album$1;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/auraudio/music/helpers/lastfm/Album$AlbumFactory;-><init>()V

    return-void
.end method


# virtual methods
.method public createItemFromElement(Lcom/auraudio/music/helpers/DomElement;)Lcom/auraudio/music/helpers/lastfm/Album;
    .locals 4

    .line 2
    new-instance v0, Lcom/auraudio/music/helpers/lastfm/Album;

    const/4 v1, 0x0

    invoke-direct {v0, v1, v1, v1, v1}, Lcom/auraudio/music/helpers/lastfm/Album;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/lastfm/Album$1;)V

    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/helpers/lastfm/MusicEntry;->loadStandardInfo(Lcom/auraudio/music/helpers/lastfm/MusicEntry;Lcom/auraudio/music/helpers/DomElement;)V

    .line 4
    const-string v1, "artist"

    invoke-virtual {p1, v1}, Lcom/auraudio/music/helpers/DomElement;->hasChild(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 5
    invoke-virtual {p1, v1}, Lcom/auraudio/music/helpers/DomElement;->getChild(Ljava/lang/String;)Lcom/auraudio/music/helpers/DomElement;

    move-result-object v2

    const-string v3, "name"

    invoke-virtual {v2, v3}, Lcom/auraudio/music/helpers/DomElement;->getChildText(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lcom/auraudio/music/helpers/lastfm/Album;->access$202(Lcom/auraudio/music/helpers/lastfm/Album;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    invoke-static {v0}, Lcom/auraudio/music/helpers/lastfm/Album;->access$200(Lcom/auraudio/music/helpers/lastfm/Album;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_0

    .line 7
    invoke-virtual {p1, v1}, Lcom/auraudio/music/helpers/DomElement;->getChildText(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/auraudio/music/helpers/lastfm/Album;->access$202(Lcom/auraudio/music/helpers/lastfm/Album;Ljava/lang/String;)Ljava/lang/String;

    :cond_0
    return-object v0
.end method

.method public bridge synthetic createItemFromElement(Lcom/auraudio/music/helpers/DomElement;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/helpers/lastfm/Album$AlbumFactory;->createItemFromElement(Lcom/auraudio/music/helpers/DomElement;)Lcom/auraudio/music/helpers/lastfm/Album;

    move-result-object p1

    return-object p1
.end method
