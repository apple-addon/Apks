.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->J3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;)Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->b:I

    .line 8
    .line 9
    if-ne p1, p3, :cond_1

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->startAudioPlayActivity()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->play()Z

    .line 32
    .line 33
    .line 34
    :goto_0
    return-void

    .line 35
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

    .line 36
    .line 37
    invoke-static {p1, p3}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->K3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;I)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

    .line 41
    .line 42
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;)Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 51
    .line 52
    invoke-static {}, Lcom/auraudio/music/onlinesource/sonyhires/c;->z()Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    iget-object p4, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    new-instance p5, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$c$a;

    .line 63
    .line 64
    invoke-direct {p5, p0, p3}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$c$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$c;I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p2, p4, p1, p5}, Lcom/auraudio/music/onlinesource/sonyhires/c;->J(Landroid/app/Activity;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method
