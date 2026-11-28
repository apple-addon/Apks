.class public final Lcom/apple/android/music/common/event/UpsellEvent;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/event/UpsellEvent$a;
    }
.end annotation


# instance fields
.field public final a:Lcom/apple/android/music/model/CollectionItemView;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_2

    .line 3
    instance-of v0, p1, Lcom/apple/android/music/model/Album;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 4
    check-cast p1, Lcom/apple/android/music/model/Album;

    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseCollectionItemView;->clone()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/common/event/UpsellEvent;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 5
    check-cast p1, Lcom/apple/android/music/model/Album;

    invoke-virtual {p1, v1}, Lcom/apple/android/music/model/Album;->setChildren(Ljava/util/Map;)V

    .line 6
    invoke-virtual {p1, v1}, Lcom/apple/android/music/model/Album;->setChildrenIds(Ljava/util/List;)V

    return-void

    .line 7
    :cond_0
    instance-of v0, p1, Lcom/apple/android/music/model/Playlist;

    if-eqz v0, :cond_1

    .line 8
    check-cast p1, Lcom/apple/android/music/model/Playlist;

    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseCollectionItemView;->clone()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/common/event/UpsellEvent;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 9
    check-cast p1, Lcom/apple/android/music/model/Playlist;

    invoke-virtual {p1, v1}, Lcom/apple/android/music/model/Playlist;->setEditorialVideos(Ljava/util/Map;)V

    .line 10
    invoke-virtual {p1, v1}, Lcom/apple/android/music/model/Playlist;->setChildren(Ljava/util/Map;)V

    .line 11
    invoke-virtual {p1, v1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setChildrenIds(Ljava/util/List;)V

    return-void

    .line 12
    :cond_1
    iput-object p1, p0, Lcom/apple/android/music/common/event/UpsellEvent;->a:Lcom/apple/android/music/model/CollectionItemView;

    :cond_2
    return-void
.end method
