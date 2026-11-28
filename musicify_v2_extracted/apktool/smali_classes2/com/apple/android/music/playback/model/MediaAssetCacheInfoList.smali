.class public final Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/List;
.implements Lpi/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/List<",
        "Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;",
        ">;",
        "Lpi/c;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u001e\n\u0002\u0008\u0007\n\u0002\u0010)\n\u0002\u0008\u0002\n\u0002\u0010+\n\u0002\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u000e\u0008\u0002\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0011\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0002H\u0096\u0001J\u0019\u0010\u0006\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0008\u001a\u00020\u0002H\u0096\u0001J\u0017\u0010\u000c\u001a\u00020\u00072\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u000eH\u0096\u0001J\u001f\u0010\u000c\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u000eH\u0096\u0001J\t\u0010\u000f\u001a\u00020\tH\u0096\u0001J\u0011\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0002H\u0096\u0003J\u0017\u0010\u0011\u001a\u00020\u00072\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u000eH\u0096\u0001J\u0011\u0010\u0012\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0096\u0003J\u0011\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0008\u001a\u00020\u0002H\u0096\u0001J\t\u0010\u0014\u001a\u00020\u0007H\u0096\u0001J\u000f\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0016H\u0096\u0003J\u0011\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0008\u001a\u00020\u0002H\u0096\u0001J\u000f\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0019H\u0096\u0001J\u0017\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00192\u0006\u0010\n\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0002H\u0096\u0001J\u0017\u0010\u001b\u001a\u00020\u00072\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u000eH\u0096\u0001J\u0011\u0010\u001c\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0096\u0001J\u0017\u0010\u001d\u001a\u00020\u00072\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u000eH\u0096\u0001J\u0019\u0010\u001e\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0008\u001a\u00020\u0002H\u0096\u0003J\u001f\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000bH\u0096\u0001R\u0014\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\t\u0010\"\u001a\u00020\u000bX\u0096\u0005\u00a8\u0006#"
    }
    d2 = {
        "Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;",
        "",
        "Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;",
        "cacheInfoList",
        "<init>",
        "(Ljava/util/List;)V",
        "add",
        "",
        "element",
        "",
        "index",
        "",
        "addAll",
        "elements",
        "",
        "clear",
        "contains",
        "containsAll",
        "get",
        "indexOf",
        "isEmpty",
        "iterator",
        "",
        "lastIndexOf",
        "listIterator",
        "",
        "remove",
        "removeAll",
        "removeAt",
        "retainAll",
        "set",
        "subList",
        "fromIndex",
        "toIndex",
        "size",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final cacheInfoList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;-><init>(Ljava/util/List;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;",
            ">;)V"
        }
    .end annotation

    const-string v0, "cacheInfoList"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->cacheInfoList:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 4
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 5
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;-><init>(Ljava/util/List;)V

    return-void
.end method


# virtual methods
.method public add(ILcom/apple/android/music/playback/model/MediaAssetCacheInfo;)V
    .locals 1

    .line 1
    const-string v0, "element"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->cacheInfoList:Ljava/util/List;

    invoke-interface {p0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic add(ILjava/lang/Object;)V
    .locals 0

    .line 3
    check-cast p2, Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->add(ILcom/apple/android/music/playback/model/MediaAssetCacheInfo;)V

    return-void
.end method

.method public add(Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;)Z
    .locals 1

    .line 2
    const-string v0, "element"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->cacheInfoList:Ljava/util/List;

    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method public bridge synthetic add(Ljava/lang/Object;)Z
    .locals 0

    .line 4
    check-cast p1, Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->add(Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;)Z

    move-result p0

    return p0
.end method

.method public addAll(ILjava/util/Collection;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Collection<",
            "+",
            "Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const-string v0, "elements"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->cacheInfoList:Ljava/util/List;

    invoke-interface {p0, p1, p2}, Ljava/util/List;->addAll(ILjava/util/Collection;)Z

    move-result p0

    return p0
.end method

.method public addAll(Ljava/util/Collection;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;",
            ">;)Z"
        }
    .end annotation

    .line 2
    const-string v0, "elements"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->cacheInfoList:Ljava/util/List;

    invoke-interface {p0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    move-result p0

    return p0
.end method

.method public clear()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->cacheInfoList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public contains(Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;)Z
    .locals 1

    .line 1
    const-string v0, "element"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->cacheInfoList:Ljava/util/List;

    invoke-interface {p0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method public final bridge contains(Ljava/lang/Object;)Z
    .locals 1

    .line 2
    instance-of v0, p1, Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;

    if-nez v0, :cond_0

    const/4 p0, 0x0

    return p0

    :cond_0
    check-cast p1, Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->contains(Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;)Z

    move-result p0

    return p0
.end method

.method public containsAll(Ljava/util/Collection;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const-string v0, "elements"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->cacheInfoList:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/List;->containsAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public get(I)Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->cacheInfoList:Ljava/util/List;

    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;

    return-object p0
.end method

.method public bridge synthetic get(I)Ljava/lang/Object;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->get(I)Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;

    move-result-object p0

    return-object p0
.end method

.method public getSize()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->cacheInfoList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public indexOf(Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;)I
    .locals 1

    .line 1
    const-string v0, "element"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->cacheInfoList:Ljava/util/List;

    invoke-interface {p0, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result p0

    return p0
.end method

.method public final bridge indexOf(Ljava/lang/Object;)I
    .locals 1

    .line 2
    instance-of v0, p1, Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;

    if-nez v0, :cond_0

    const/4 p0, -0x1

    return p0

    :cond_0
    check-cast p1, Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->indexOf(Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;)I

    move-result p0

    return p0
.end method

.method public isEmpty()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->cacheInfoList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->cacheInfoList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public lastIndexOf(Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;)I
    .locals 1

    .line 1
    const-string v0, "element"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->cacheInfoList:Ljava/util/List;

    invoke-interface {p0, p1}, Ljava/util/List;->lastIndexOf(Ljava/lang/Object;)I

    move-result p0

    return p0
.end method

.method public final bridge lastIndexOf(Ljava/lang/Object;)I
    .locals 1

    .line 2
    instance-of v0, p1, Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;

    if-nez v0, :cond_0

    const/4 p0, -0x1

    return p0

    :cond_0
    check-cast p1, Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->lastIndexOf(Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;)I

    move-result p0

    return p0
.end method

.method public listIterator()Ljava/util/ListIterator;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ListIterator<",
            "Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->cacheInfoList:Ljava/util/List;

    invoke-interface {p0}, Ljava/util/List;->listIterator()Ljava/util/ListIterator;

    move-result-object p0

    return-object p0
.end method

.method public listIterator(I)Ljava/util/ListIterator;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/ListIterator<",
            "Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->cacheInfoList:Ljava/util/List;

    invoke-interface {p0, p1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object p0

    return-object p0
.end method

.method public final bridge remove(I)Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->removeAt(I)Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic remove(I)Ljava/lang/Object;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->remove(I)Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;

    move-result-object p0

    return-object p0
.end method

.method public remove(Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;)Z
    .locals 1

    .line 1
    const-string v0, "element"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->cacheInfoList:Ljava/util/List;

    invoke-interface {p0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method public final bridge remove(Ljava/lang/Object;)Z
    .locals 1

    .line 4
    instance-of v0, p1, Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;

    if-nez v0, :cond_0

    const/4 p0, 0x0

    return p0

    :cond_0
    check-cast p1, Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->remove(Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;)Z

    move-result p0

    return p0
.end method

.method public removeAll(Ljava/util/Collection;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const-string v0, "elements"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->cacheInfoList:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public removeAt(I)Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->cacheInfoList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;

    .line 8
    .line 9
    return-object p0
.end method

.method public retainAll(Ljava/util/Collection;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const-string v0, "elements"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->cacheInfoList:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/List;->retainAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public set(ILcom/apple/android/music/playback/model/MediaAssetCacheInfo;)Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;
    .locals 1

    .line 1
    const-string v0, "element"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->cacheInfoList:Ljava/util/List;

    invoke-interface {p0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;

    return-object p0
.end method

.method public bridge synthetic set(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p2, Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->set(ILcom/apple/android/music/playback/model/MediaAssetCacheInfo;)Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;

    move-result-object p0

    return-object p0
.end method

.method public final bridge size()I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->getSize()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public subList(II)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->cacheInfoList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public toArray()[Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0}, Lkotlin/jvm/internal/f;->a(Ljava/util/Collection;)[Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public toArray([Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;)[TT;"
        }
    .end annotation

    .line 2
    const-string v0, "array"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0, p1}, Lkotlin/jvm/internal/f;->b(Ljava/util/Collection;[Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
