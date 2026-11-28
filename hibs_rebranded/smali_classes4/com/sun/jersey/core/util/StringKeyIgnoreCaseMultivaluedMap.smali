.class public Lcom/sun/jersey/core/util/StringKeyIgnoreCaseMultivaluedMap;
.super Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;
.source "SourceFile"

# interfaces
.implements Ljavax/ws/rs/core/MultivaluedMap;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap<",
        "Ljava/lang/String;",
        "Ljava/util/List<",
        "TV;>;>;",
        "Ljavax/ws/rs/core/MultivaluedMap<",
        "Ljava/lang/String;",
        "TV;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/core/util/StringIgnoreCaseKeyComparator;->SINGLETON:Lcom/sun/jersey/core/util/StringIgnoreCaseKeyComparator;

    invoke-direct {p0, v0}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;-><init>(Lcom/sun/jersey/core/util/KeyComparator;)V

    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/core/util/StringKeyIgnoreCaseMultivaluedMap;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/core/util/StringKeyIgnoreCaseMultivaluedMap<",
            "TV;>;)V"
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/sun/jersey/core/util/StringIgnoreCaseKeyComparator;->SINGLETON:Lcom/sun/jersey/core/util/StringIgnoreCaseKeyComparator;

    invoke-direct {p0, v0}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;-><init>(Lcom/sun/jersey/core/util/KeyComparator;)V

    .line 3
    invoke-virtual {p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    .line 4
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    new-instance v2, Ljava/util/ArrayList;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {p0, v1, v2}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    return-void
.end method


# virtual methods
.method public bridge synthetic add(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1, p2}, Lcom/sun/jersey/core/util/StringKeyIgnoreCaseMultivaluedMap;->add(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public add(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "TV;)V"
        }
    .end annotation

    if-nez p2, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/util/StringKeyIgnoreCaseMultivaluedMap;->getList(Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    .line 3
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public bridge synthetic getFirst(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/util/StringKeyIgnoreCaseMultivaluedMap;->getFirst(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public getFirst(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TV;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_0

    const/4 v0, 0x0

    .line 4
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public getList(Ljava/lang/String;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "TV;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/util/List;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Ljava/util/LinkedList;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1, v0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    :cond_0
    return-object v0
.end method

.method public bridge synthetic putSingle(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1, p2}, Lcom/sun/jersey/core/util/StringKeyIgnoreCaseMultivaluedMap;->putSingle(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public putSingle(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "TV;)V"
        }
    .end annotation

    if-nez p2, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/util/StringKeyIgnoreCaseMultivaluedMap;->getList(Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    .line 3
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 4
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method
