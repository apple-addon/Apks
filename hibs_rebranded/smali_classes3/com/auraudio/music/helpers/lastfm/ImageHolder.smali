.class public abstract Lcom/auraudio/music/helpers/lastfm/ImageHolder;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected imageUrls:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/auraudio/music/helpers/lastfm/ImageSize;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/helpers/lastfm/ImageHolder;->imageUrls:Ljava/util/Map;

    .line 10
    .line 11
    return-void
.end method

.method public static loadImages(Lcom/auraudio/music/helpers/lastfm/ImageHolder;Lcom/auraudio/music/helpers/DomElement;)V
    .locals 3

    .line 1
    const-string v0, "image"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/auraudio/music/helpers/DomElement;->getChildren(Ljava/lang/String;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lcom/auraudio/music/helpers/DomElement;

    .line 22
    .line 23
    const-string v1, "size"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lcom/auraudio/music/helpers/DomElement;->getAttribute(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-nez v1, :cond_1

    .line 30
    .line 31
    sget-object v1, Lcom/auraudio/music/helpers/lastfm/ImageSize;->LARGE:Lcom/auraudio/music/helpers/lastfm/ImageSize;

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :try_start_0
    sget-object v2, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-static {v1}, Lcom/auraudio/music/helpers/lastfm/ImageSize;->valueOf(Ljava/lang/String;)Lcom/auraudio/music/helpers/lastfm/ImageSize;

    .line 41
    .line 42
    .line 43
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    goto :goto_1

    .line 45
    :catch_0
    const/4 v1, 0x0

    .line 46
    :goto_1
    if-eqz v1, :cond_0

    .line 47
    .line 48
    iget-object v2, p0, Lcom/auraudio/music/helpers/lastfm/ImageHolder;->imageUrls:Ljava/util/Map;

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/DomElement;->getText()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-interface {v2, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    return-void
.end method


# virtual methods
.method public availableSizes()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/auraudio/music/helpers/lastfm/ImageSize;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/lastfm/ImageHolder;->imageUrls:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getImageURL(Lcom/auraudio/music/helpers/lastfm/ImageSize;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/lastfm/ImageHolder;->imageUrls:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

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

.method public getLargestImage()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/lastfm/ImageHolder;->availableSizes()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/helpers/lastfm/ImageSize;->MEGA:Lcom/auraudio/music/helpers/lastfm/ImageSize;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, v1}, Lcom/auraudio/music/helpers/lastfm/ImageHolder;->getImageURL(Lcom/auraudio/music/helpers/lastfm/ImageSize;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0

    .line 18
    :cond_0
    sget-object v1, Lcom/auraudio/music/helpers/lastfm/ImageSize;->EXTRALARGE:Lcom/auraudio/music/helpers/lastfm/ImageSize;

    .line 19
    .line 20
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0, v1}, Lcom/auraudio/music/helpers/lastfm/ImageHolder;->getImageURL(Lcom/auraudio/music/helpers/lastfm/ImageSize;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    return-object v0

    .line 31
    :cond_1
    sget-object v1, Lcom/auraudio/music/helpers/lastfm/ImageSize;->LARGE:Lcom/auraudio/music/helpers/lastfm/ImageSize;

    .line 32
    .line 33
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0, v1}, Lcom/auraudio/music/helpers/lastfm/ImageHolder;->getImageURL(Lcom/auraudio/music/helpers/lastfm/ImageSize;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    return-object v0

    .line 44
    :cond_2
    sget-object v2, Lcom/auraudio/music/helpers/lastfm/ImageSize;->MEDIUM:Lcom/auraudio/music/helpers/lastfm/ImageSize;

    .line 45
    .line 46
    invoke-interface {v0, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    invoke-virtual {p0, v2}, Lcom/auraudio/music/helpers/lastfm/ImageHolder;->getImageURL(Lcom/auraudio/music/helpers/lastfm/ImageSize;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    return-object v0

    .line 57
    :cond_3
    invoke-virtual {p0, v1}, Lcom/auraudio/music/helpers/lastfm/ImageHolder;->getImageURL(Lcom/auraudio/music/helpers/lastfm/ImageSize;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    return-object v0
.end method
