.class Lcom/auraudio/music/helpers/lastfm/Image$ImageFactory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/lastfm/ItemFactory;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/helpers/lastfm/Image;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ImageFactory"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/helpers/lastfm/ItemFactory<",
        "Lcom/auraudio/music/helpers/lastfm/Image;",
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

.method public synthetic constructor <init>(Lcom/auraudio/music/helpers/lastfm/Image$1;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/auraudio/music/helpers/lastfm/Image$ImageFactory;-><init>()V

    return-void
.end method


# virtual methods
.method public createItemFromElement(Lcom/auraudio/music/helpers/DomElement;)Lcom/auraudio/music/helpers/lastfm/Image;
    .locals 5

    .line 2
    new-instance v0, Lcom/auraudio/music/helpers/lastfm/Image;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/auraudio/music/helpers/lastfm/Image;-><init>(Lcom/auraudio/music/helpers/lastfm/Image$1;)V

    .line 3
    const-string v2, "url"

    invoke-virtual {p1, v2}, Lcom/auraudio/music/helpers/DomElement;->getChildText(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lcom/auraudio/music/helpers/lastfm/Image;->access$202(Lcom/auraudio/music/helpers/lastfm/Image;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    const-string v2, "sizes"

    invoke-virtual {p1, v2}, Lcom/auraudio/music/helpers/DomElement;->getChild(Ljava/lang/String;)Lcom/auraudio/music/helpers/DomElement;

    move-result-object p1

    .line 5
    const-string v2, "size"

    invoke-virtual {p1, v2}, Lcom/auraudio/music/helpers/DomElement;->getChildren(Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/helpers/DomElement;

    .line 6
    const-string v3, "name"

    invoke-virtual {v2, v3}, Lcom/auraudio/music/helpers/DomElement;->getAttribute(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_1

    .line 7
    sget-object v3, Lcom/auraudio/music/helpers/lastfm/ImageSize;->LARGE:Lcom/auraudio/music/helpers/lastfm/ImageSize;

    goto :goto_1

    .line 8
    :cond_1
    :try_start_0
    sget-object v4, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    invoke-virtual {v3, v4}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/auraudio/music/helpers/lastfm/ImageSize;->valueOf(Ljava/lang/String;)Lcom/auraudio/music/helpers/lastfm/ImageSize;

    move-result-object v3
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    nop

    move-object v3, v1

    :goto_1
    if-eqz v3, :cond_0

    .line 9
    iget-object v4, v0, Lcom/auraudio/music/helpers/lastfm/ImageHolder;->imageUrls:Ljava/util/Map;

    invoke-virtual {v2}, Lcom/auraudio/music/helpers/DomElement;->getText()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v4, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_2
    return-object v0
.end method

.method public bridge synthetic createItemFromElement(Lcom/auraudio/music/helpers/DomElement;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/helpers/lastfm/Image$ImageFactory;->createItemFromElement(Lcom/auraudio/music/helpers/DomElement;)Lcom/auraudio/music/helpers/lastfm/Image;

    move-result-object p1

    return-object p1
.end method
