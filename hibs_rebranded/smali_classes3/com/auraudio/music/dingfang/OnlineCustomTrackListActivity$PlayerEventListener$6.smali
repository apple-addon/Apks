.class Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;->onError(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener$6;->this$1:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener$6;->this$1:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$1300(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;)Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$MyListViewAdapter;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener$6;->this$1:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$2100(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$1700(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;II)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method
