.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->requestDatasOnline(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$g;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$g;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->C3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onLoad()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$g;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->K3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Landroid/widget/ProgressBar;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 0

    .line 1
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$g;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 2
    .line 3
    invoke-static {p3, p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$g;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 7
    .line 8
    check-cast p1, Ljava/util/List;

    .line 9
    .line 10
    invoke-static {p2, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->z3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Ljava/util/List;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$g;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->B3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Ljava/util/List;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
