.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->I3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onLoad()V
    .locals 0

    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;

    .line 2
    .line 3
    check-cast p1, Ljava/util/List;

    .line 4
    .line 5
    invoke-static {p2, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;Ljava/util/List;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;

    .line 9
    .line 10
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;Ljava/util/List;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method
