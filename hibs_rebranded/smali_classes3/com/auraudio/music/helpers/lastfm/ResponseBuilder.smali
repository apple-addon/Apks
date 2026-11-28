.class public final Lcom/auraudio/music/helpers/lastfm/ResponseBuilder;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static buildCollection(Lcom/auraudio/music/helpers/DomElement;Lcom/auraudio/music/helpers/lastfm/ItemFactory;)Ljava/util/Collection;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/auraudio/music/helpers/DomElement;",
            "Lcom/auraudio/music/helpers/lastfm/ItemFactory<",
            "TT;>;)",
            "Ljava/util/Collection<",
            "TT;>;"
        }
    .end annotation

    if-nez p0, :cond_0

    .line 6
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object p0

    return-object p0

    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/DomElement;->getChildren()Ljava/util/List;

    move-result-object p0

    .line 8
    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p0}, Ljava/util/Collection;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 9
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/helpers/DomElement;

    .line 10
    invoke-interface {p1, v1}, Lcom/auraudio/music/helpers/lastfm/ItemFactory;->createItemFromElement(Lcom/auraudio/music/helpers/DomElement;)Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object v0
.end method

.method public static buildCollection(Lcom/auraudio/music/helpers/DomElement;Ljava/lang/Class;)Ljava/util/Collection;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/auraudio/music/helpers/DomElement;",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Ljava/util/Collection<",
            "TT;>;"
        }
    .end annotation

    .line 5
    invoke-static {p1}, Lcom/auraudio/music/helpers/lastfm/ResponseBuilder;->getItemFactory(Ljava/lang/Class;)Lcom/auraudio/music/helpers/lastfm/ItemFactory;

    move-result-object p1

    invoke-static {p0, p1}, Lcom/auraudio/music/helpers/lastfm/ResponseBuilder;->buildCollection(Lcom/auraudio/music/helpers/DomElement;Lcom/auraudio/music/helpers/lastfm/ItemFactory;)Ljava/util/Collection;

    move-result-object p0

    return-object p0
.end method

.method public static buildCollection(Lcom/auraudio/music/helpers/lastfm/Result;Lcom/auraudio/music/helpers/lastfm/ItemFactory;)Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/auraudio/music/helpers/lastfm/Result;",
            "Lcom/auraudio/music/helpers/lastfm/ItemFactory<",
            "TT;>;)",
            "Ljava/util/Collection<",
            "TT;>;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/lastfm/Result;->isSuccessful()Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object p0

    return-object p0

    .line 4
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/lastfm/Result;->getContentElement()Lcom/auraudio/music/helpers/DomElement;

    move-result-object p0

    invoke-static {p0, p1}, Lcom/auraudio/music/helpers/lastfm/ResponseBuilder;->buildCollection(Lcom/auraudio/music/helpers/DomElement;Lcom/auraudio/music/helpers/lastfm/ItemFactory;)Ljava/util/Collection;

    move-result-object p0

    return-object p0
.end method

.method public static buildCollection(Lcom/auraudio/music/helpers/lastfm/Result;Ljava/lang/Class;)Ljava/util/Collection;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/auraudio/music/helpers/lastfm/Result;",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Ljava/util/Collection<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/helpers/lastfm/ResponseBuilder;->getItemFactory(Ljava/lang/Class;)Lcom/auraudio/music/helpers/lastfm/ItemFactory;

    move-result-object p1

    invoke-static {p0, p1}, Lcom/auraudio/music/helpers/lastfm/ResponseBuilder;->buildCollection(Lcom/auraudio/music/helpers/lastfm/Result;Lcom/auraudio/music/helpers/lastfm/ItemFactory;)Ljava/util/Collection;

    move-result-object p0

    return-object p0
.end method

.method private static buildItem(Lcom/auraudio/music/helpers/DomElement;Lcom/auraudio/music/helpers/lastfm/ItemFactory;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/auraudio/music/helpers/DomElement;",
            "Lcom/auraudio/music/helpers/lastfm/ItemFactory<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 5
    invoke-interface {p1, p0}, Lcom/auraudio/music/helpers/lastfm/ItemFactory;->createItemFromElement(Lcom/auraudio/music/helpers/DomElement;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static buildItem(Lcom/auraudio/music/helpers/DomElement;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/auraudio/music/helpers/DomElement;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 4
    invoke-static {p1}, Lcom/auraudio/music/helpers/lastfm/ResponseBuilder;->getItemFactory(Ljava/lang/Class;)Lcom/auraudio/music/helpers/lastfm/ItemFactory;

    move-result-object p1

    invoke-static {p0, p1}, Lcom/auraudio/music/helpers/lastfm/ResponseBuilder;->buildItem(Lcom/auraudio/music/helpers/DomElement;Lcom/auraudio/music/helpers/lastfm/ItemFactory;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static buildItem(Lcom/auraudio/music/helpers/lastfm/Result;Lcom/auraudio/music/helpers/lastfm/ItemFactory;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/auraudio/music/helpers/lastfm/Result;",
            "Lcom/auraudio/music/helpers/lastfm/ItemFactory<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/lastfm/Result;->isSuccessful()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p0, 0x0

    return-object p0

    .line 3
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/lastfm/Result;->getContentElement()Lcom/auraudio/music/helpers/DomElement;

    move-result-object p0

    invoke-static {p0, p1}, Lcom/auraudio/music/helpers/lastfm/ResponseBuilder;->buildItem(Lcom/auraudio/music/helpers/DomElement;Lcom/auraudio/music/helpers/lastfm/ItemFactory;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static buildItem(Lcom/auraudio/music/helpers/lastfm/Result;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/auraudio/music/helpers/lastfm/Result;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/helpers/lastfm/ResponseBuilder;->getItemFactory(Ljava/lang/Class;)Lcom/auraudio/music/helpers/lastfm/ItemFactory;

    move-result-object p1

    invoke-static {p0, p1}, Lcom/auraudio/music/helpers/lastfm/ResponseBuilder;->buildItem(Lcom/auraudio/music/helpers/lastfm/Result;Lcom/auraudio/music/helpers/lastfm/ItemFactory;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static buildPaginatedResult(Lcom/auraudio/music/helpers/DomElement;Lcom/auraudio/music/helpers/DomElement;Lcom/auraudio/music/helpers/lastfm/ItemFactory;)Lcom/auraudio/music/helpers/lastfm/PaginatedResult;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/auraudio/music/helpers/DomElement;",
            "Lcom/auraudio/music/helpers/DomElement;",
            "Lcom/auraudio/music/helpers/lastfm/ItemFactory<",
            "TT;>;)",
            "Lcom/auraudio/music/helpers/lastfm/PaginatedResult<",
            "TT;>;"
        }
    .end annotation

    .line 7
    invoke-static {p1, p2}, Lcom/auraudio/music/helpers/lastfm/ResponseBuilder;->buildCollection(Lcom/auraudio/music/helpers/DomElement;Lcom/auraudio/music/helpers/lastfm/ItemFactory;)Ljava/util/Collection;

    move-result-object p1

    .line 8
    const-string p2, "totalPages"

    invoke-virtual {p0, p2}, Lcom/auraudio/music/helpers/DomElement;->getAttribute(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_0

    .line 9
    const-string p2, "totalpages"

    invoke-virtual {p0, p2}, Lcom/auraudio/music/helpers/DomElement;->getAttribute(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 10
    :cond_0
    const-string v0, "page"

    invoke-virtual {p0, v0}, Lcom/auraudio/music/helpers/DomElement;->getAttribute(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p0

    .line 11
    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p2

    .line 12
    new-instance v0, Lcom/auraudio/music/helpers/lastfm/PaginatedResult;

    invoke-direct {v0, p0, p2, p1}, Lcom/auraudio/music/helpers/lastfm/PaginatedResult;-><init>(IILjava/util/Collection;)V

    return-object v0
.end method

.method public static buildPaginatedResult(Lcom/auraudio/music/helpers/DomElement;Lcom/auraudio/music/helpers/DomElement;Ljava/lang/Class;)Lcom/auraudio/music/helpers/lastfm/PaginatedResult;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/auraudio/music/helpers/DomElement;",
            "Lcom/auraudio/music/helpers/DomElement;",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Lcom/auraudio/music/helpers/lastfm/PaginatedResult<",
            "TT;>;"
        }
    .end annotation

    .line 6
    invoke-static {p2}, Lcom/auraudio/music/helpers/lastfm/ResponseBuilder;->getItemFactory(Ljava/lang/Class;)Lcom/auraudio/music/helpers/lastfm/ItemFactory;

    move-result-object p2

    invoke-static {p0, p1, p2}, Lcom/auraudio/music/helpers/lastfm/ResponseBuilder;->buildPaginatedResult(Lcom/auraudio/music/helpers/DomElement;Lcom/auraudio/music/helpers/DomElement;Lcom/auraudio/music/helpers/lastfm/ItemFactory;)Lcom/auraudio/music/helpers/lastfm/PaginatedResult;

    move-result-object p0

    return-object p0
.end method

.method public static buildPaginatedResult(Lcom/auraudio/music/helpers/lastfm/Result;Lcom/auraudio/music/helpers/lastfm/ItemFactory;)Lcom/auraudio/music/helpers/lastfm/PaginatedResult;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/auraudio/music/helpers/lastfm/Result;",
            "Lcom/auraudio/music/helpers/lastfm/ItemFactory<",
            "TT;>;)",
            "Lcom/auraudio/music/helpers/lastfm/PaginatedResult<",
            "TT;>;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/lastfm/Result;->isSuccessful()Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    new-instance p0, Lcom/auraudio/music/helpers/lastfm/PaginatedResult;

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object p1

    const/4 v0, 0x0

    invoke-direct {p0, v0, v0, p1}, Lcom/auraudio/music/helpers/lastfm/PaginatedResult;-><init>(IILjava/util/Collection;)V

    return-object p0

    .line 4
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/lastfm/Result;->getContentElement()Lcom/auraudio/music/helpers/DomElement;

    move-result-object p0

    .line 5
    invoke-static {p0, p0, p1}, Lcom/auraudio/music/helpers/lastfm/ResponseBuilder;->buildPaginatedResult(Lcom/auraudio/music/helpers/DomElement;Lcom/auraudio/music/helpers/DomElement;Lcom/auraudio/music/helpers/lastfm/ItemFactory;)Lcom/auraudio/music/helpers/lastfm/PaginatedResult;

    move-result-object p0

    return-object p0
.end method

.method public static buildPaginatedResult(Lcom/auraudio/music/helpers/lastfm/Result;Ljava/lang/Class;)Lcom/auraudio/music/helpers/lastfm/PaginatedResult;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/auraudio/music/helpers/lastfm/Result;",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Lcom/auraudio/music/helpers/lastfm/PaginatedResult<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/helpers/lastfm/ResponseBuilder;->getItemFactory(Ljava/lang/Class;)Lcom/auraudio/music/helpers/lastfm/ItemFactory;

    move-result-object p1

    invoke-static {p0, p1}, Lcom/auraudio/music/helpers/lastfm/ResponseBuilder;->buildPaginatedResult(Lcom/auraudio/music/helpers/lastfm/Result;Lcom/auraudio/music/helpers/lastfm/ItemFactory;)Lcom/auraudio/music/helpers/lastfm/PaginatedResult;

    move-result-object p0

    return-object p0
.end method

.method private static getItemFactory(Ljava/lang/Class;)Lcom/auraudio/music/helpers/lastfm/ItemFactory;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Lcom/auraudio/music/helpers/lastfm/ItemFactory<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/helpers/lastfm/ItemFactoryBuilder;->getFactoryBuilder()Lcom/auraudio/music/helpers/lastfm/ItemFactoryBuilder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/auraudio/music/helpers/lastfm/ItemFactoryBuilder;->getItemFactory(Ljava/lang/Class;)Lcom/auraudio/music/helpers/lastfm/ItemFactory;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
