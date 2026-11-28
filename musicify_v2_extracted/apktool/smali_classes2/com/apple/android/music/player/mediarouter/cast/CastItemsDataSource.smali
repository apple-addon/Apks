.class public final Lcom/apple/android/music/player/mediarouter/cast/CastItemsDataSource;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ6/f;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0008\u000f\u0008\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0004\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0019\u0010\u000c\u001a\u00020\u000b2\u0008\u0010\n\u001a\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00152\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u000b2\u0008\u0010\n\u001a\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\rJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\u000e2\u0008\u0010 \u001a\u0004\u0018\u00010\u0003H\u0016\u00a2\u0006\u0004\u0008!\u0010\"R\u001e\u0010\u0004\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010#\u00a8\u0006$"
    }
    d2 = {
        "Lcom/apple/android/music/player/mediarouter/cast/CastItemsDataSource;",
        "LZ6/f;",
        "",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "items",
        "<init>",
        "([Lcom/apple/android/music/model/CollectionItemView;)V",
        "clone",
        "()Lcom/apple/android/music/model/CollectionItemView;",
        "LZ6/f$a;",
        "observer",
        "",
        "addObserver",
        "(LZ6/f$a;)V",
        "",
        "index",
        "getItemAtIndex",
        "(I)Lcom/apple/android/music/model/CollectionItemView;",
        "",
        "isGroupedCollectionItemDataSource",
        "()Z",
        "",
        "getGroupedCollectionItemAtIndex",
        "(I)Ljava/util/List;",
        "getItemCount",
        "()I",
        "release",
        "()V",
        "removeObserver",
        "position",
        "removeItemAt",
        "(I)V",
        "item",
        "getItemPosition",
        "(Lcom/apple/android/music/model/CollectionItemView;)I",
        "[Lcom/apple/android/music/model/CollectionItemView;",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final items:[Lcom/apple/android/music/model/CollectionItemView;


# direct methods
.method public constructor <init>([Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastItemsDataSource;->items:[Lcom/apple/android/music/model/CollectionItemView;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public addObserver(LZ6/f$a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public clone()Lcom/apple/android/music/model/CollectionItemView;
    .locals 1

    .line 2
    new-instance p0, Lai/o;

    const-string v0, "An operation is not implemented: Not yet implemented"

    invoke-direct {p0, v0}, Lai/o;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastItemsDataSource;->clone()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p0

    return-object p0
.end method

.method public getGroupedCollectionItemAtIndex(I)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastItemsDataSource;->items:[Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    aget-object p0, p0, p1

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance p0, Ljava/lang/RuntimeException;

    .line 11
    .line 12
    const-string v0, "Error invalid item at index: "

    .line 13
    .line 14
    invoke-static {p1, v0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0
.end method

.method public getItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastItemsDataSource;->items:[Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    array-length p0, p0

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, -0x1

    .line 8
    return p0
.end method

.method public getItemPosition(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 0

    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method

.method public isGroupedCollectionItemDataSource()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public release()V
    .locals 0

    .line 1
    return-void
.end method

.method public removeItemAt(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public removeObserver(LZ6/f$a;)V
    .locals 0

    .line 1
    return-void
.end method
