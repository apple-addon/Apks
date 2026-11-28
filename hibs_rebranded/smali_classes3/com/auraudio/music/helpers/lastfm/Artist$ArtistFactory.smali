.class Lcom/auraudio/music/helpers/lastfm/Artist$ArtistFactory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/lastfm/ItemFactory;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/helpers/lastfm/Artist;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ArtistFactory"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/helpers/lastfm/ItemFactory<",
        "Lcom/auraudio/music/helpers/lastfm/Artist;",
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

.method public synthetic constructor <init>(Lcom/auraudio/music/helpers/lastfm/Artist$1;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/auraudio/music/helpers/lastfm/Artist$ArtistFactory;-><init>()V

    return-void
.end method


# virtual methods
.method public createItemFromElement(Lcom/auraudio/music/helpers/DomElement;)Lcom/auraudio/music/helpers/lastfm/Artist;
    .locals 2

    .line 2
    new-instance v0, Lcom/auraudio/music/helpers/lastfm/Artist;

    const/4 v1, 0x0

    invoke-direct {v0, v1, v1}, Lcom/auraudio/music/helpers/lastfm/Artist;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/helpers/lastfm/MusicEntry;->loadStandardInfo(Lcom/auraudio/music/helpers/lastfm/MusicEntry;Lcom/auraudio/music/helpers/DomElement;)V

    return-object v0
.end method

.method public bridge synthetic createItemFromElement(Lcom/auraudio/music/helpers/DomElement;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/helpers/lastfm/Artist$ArtistFactory;->createItemFromElement(Lcom/auraudio/music/helpers/DomElement;)Lcom/auraudio/music/helpers/lastfm/Artist;

    move-result-object p1

    return-object p1
.end method
