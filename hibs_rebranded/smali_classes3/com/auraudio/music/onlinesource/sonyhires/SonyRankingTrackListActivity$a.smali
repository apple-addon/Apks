.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->M3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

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
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->G3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

    .line 13
    .line 14
    const v0, 0x7f130158

    .line 15
    .line 16
    .line 17
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onLoad()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;Z)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

    .line 2
    .line 3
    const/4 p3, 0x1

    .line 4
    invoke-static {p2, p3}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

    .line 8
    .line 9
    check-cast p1, Ljava/util/List;

    .line 10
    .line 11
    invoke-static {p2, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;Ljava/util/List;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->F3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;Ljava/util/List;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
