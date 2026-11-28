.class public final Lcom/apple/android/music/navigation/deeplink/SongAlbumResolver$queryParentAlbum$2$observer$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/apple/android/music/navigation/deeplink/SongAlbumResolver$queryParentAlbum$2$observer$1",
        "Landroidx/lifecycle/K;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "value",
        "",
        "onChanged",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V",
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


# instance fields
.field final synthetic $continuation:LNj/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LNj/j<",
            "Lcom/apple/android/music/navigation/deeplink/E$a;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $result:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/lifecycle/H;LNj/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;",
            "LNj/j<",
            "-",
            "Lcom/apple/android/music/navigation/deeplink/E$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/navigation/deeplink/SongAlbumResolver$queryParentAlbum$2$observer$1;->$result:Landroidx/lifecycle/H;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/navigation/deeplink/SongAlbumResolver$queryParentAlbum$2$observer$1;->$continuation:LNj/j;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V
    .locals 5

    .line 2
    sget-object v0, Lcom/apple/android/music/navigation/deeplink/E;->a:Lcom/apple/android/music/navigation/deeplink/E;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    const/4 v1, 0x0

    if-eqz p1, :cond_5

    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v2

    if-eqz v2, :cond_5

    invoke-static {v2}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    if-nez v2, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object v3

    if-eqz v3, :cond_5

    sget-object v4, Lcom/apple/android/music/mediaapi/models/Type;->ALBUMS:Lcom/apple/android/music/mediaapi/models/Type;

    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz v3, :cond_5

    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v3

    if-eqz v3, :cond_5

    invoke-static {v3}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    if-nez v3, :cond_1

    goto :goto_0

    .line 6
    :cond_1
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_2

    goto :goto_0

    .line 7
    :cond_2
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getHref()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_3

    goto :goto_0

    .line 8
    :cond_3
    invoke-virtual {v2, v1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v2

    if-nez v2, :cond_4

    goto :goto_0

    .line 9
    :cond_4
    new-instance v1, Lcom/apple/android/music/navigation/deeplink/E$a;

    invoke-direct {v1, v4, v3, v2}, Lcom/apple/android/music/navigation/deeplink/E$a;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;)V

    :cond_5
    :goto_0
    const/4 v2, 0x1

    if-eqz p1, :cond_6

    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getSources()Ljava/util/Set;

    move-result-object v3

    if-eqz v3, :cond_6

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v3, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-ne v3, v2, :cond_6

    move v0, v2

    :cond_6
    if-eqz v1, :cond_7

    if-nez v0, :cond_8

    :cond_7
    if-eqz p1, :cond_9

    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->isCommandCompleted()Z

    move-result p1

    if-ne p1, v2, :cond_9

    .line 12
    :cond_8
    iget-object p1, p0, Lcom/apple/android/music/navigation/deeplink/SongAlbumResolver$queryParentAlbum$2$observer$1;->$result:Landroidx/lifecycle/H;

    invoke-virtual {p1, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 13
    iget-object p1, p0, Lcom/apple/android/music/navigation/deeplink/SongAlbumResolver$queryParentAlbum$2$observer$1;->$continuation:LNj/j;

    .line 14
    invoke-interface {p1, v1}, LNj/j;->g(Ljava/lang/Object;)LUj/y;

    move-result-object p1

    if-eqz p1, :cond_9

    .line 15
    iget-object p0, p0, Lcom/apple/android/music/navigation/deeplink/SongAlbumResolver$queryParentAlbum$2$observer$1;->$continuation:LNj/j;

    .line 16
    invoke-interface {p0, p1}, LNj/j;->N(Ljava/lang/Object;)V

    :cond_9
    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/navigation/deeplink/SongAlbumResolver$queryParentAlbum$2$observer$1;->onChanged(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V

    return-void
.end method
