.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;->requestDatasOnline(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$d;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$d;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;->P3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onLoad()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$d;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;Z)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 0

    .line 1
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$d;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;

    .line 2
    .line 3
    invoke-static {p3, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/util/List;

    .line 7
    .line 8
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const/4 p3, 0x1

    .line 13
    if-ne p2, p3, :cond_0

    .line 14
    .line 15
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$d;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;

    .line 16
    .line 17
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;->N3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-interface {p2}, Ljava/util/List;->clear()V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$d;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;

    .line 25
    .line 26
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;->N3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-interface {p2, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity$d;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;

    .line 34
    .line 35
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;->N3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;->O3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyRankAlbumListMallActivity;Ljava/util/List;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
