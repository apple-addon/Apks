.class Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MOnItemClickListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MOnItemClickListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MOnItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MOnItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$1300(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;)Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget p1, p1, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;->mCurrentPlayPosition:I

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MOnItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MOnItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    .line 36
    .line 37
    invoke-static {p1, p3}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$1400(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;I)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MOnItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    .line 41
    .line 42
    invoke-static {p1, p3}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$1500(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;I)V

    .line 43
    .line 44
    .line 45
    return-void
.end method
