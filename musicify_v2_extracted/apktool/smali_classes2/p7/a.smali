.class public final Lp7/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ6/f;


# instance fields
.field public final a:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final b:Landroid/os/Bundle;

.field public final c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final d:[Lcom/apple/android/music/model/CollectionItemView;


# direct methods
.method public constructor <init>([Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp7/a;->a:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lp7/a;->b:Landroid/os/Bundle;

    .line 7
    .line 8
    iput-object p3, p0, Lp7/a;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    array-length p1, p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    :goto_0
    new-array p1, p1, [Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    iput-object p1, p0, Lp7/a;->d:[Lcom/apple/android/music/model/CollectionItemView;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final addObserver(LZ6/f$a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final clone()Lcom/apple/android/music/model/CollectionItemView;
    .locals 1

    .line 2
    new-instance p0, Lai/o;

    const-string v0, "An operation is not implemented: Not yet implemented"

    invoke-direct {p0, v0}, Lai/o;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public final bridge synthetic clone()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lp7/a;->clone()Lcom/apple/android/music/model/CollectionItemView;

    const/4 p0, 0x0

    throw p0
.end method

.method public final getGroupedCollectionItemAtIndex(I)Ljava/util/List;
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
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 2

    .line 1
    iget-object v0, p0, Lp7/a;->d:[Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    aget-object v1, v0, p1

    .line 4
    .line 5
    if-nez v1, :cond_2

    .line 6
    .line 7
    iget-object v1, p0, Lp7/a;->a:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    aget-object v1, v1, p1

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lp7/a;->b:Landroid/os/Bundle;

    .line 16
    .line 17
    invoke-virtual {v1, p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    :goto_0
    aput-object p0, v0, p1

    .line 24
    .line 25
    if-eqz p0, :cond_1

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_1
    new-instance p0, Ljava/lang/RuntimeException;

    .line 29
    .line 30
    const-string v0, "Error invalid item at index: "

    .line 31
    .line 32
    invoke-static {p1, v0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p0

    .line 40
    :cond_2
    return-object v1
.end method

.method public final getItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lp7/a;->a:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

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
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public final getItemPosition(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 5

    .line 1
    const/4 v0, -0x1

    .line 2
    iget-object p0, p0, Lp7/a;->a:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 3
    .line 4
    if-eqz p0, :cond_2

    .line 5
    .line 6
    array-length v1, p0

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_2

    .line 9
    .line 10
    aget-object v3, p0, v2

    .line 11
    .line 12
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    const/4 v4, 0x0

    .line 24
    :goto_1
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_1

    .line 29
    .line 30
    return v2

    .line 31
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    return v0
.end method

.method public final isGroupedCollectionItemDataSource()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final removeItemAt(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final removeObserver(LZ6/f$a;)V
    .locals 0

    .line 1
    return-void
.end method
