.class Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AbsListView$OnScrollListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->initListener(Landroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$1;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onScroll(Landroid/widget/AbsListView;III)V
    .locals 0

    return-void
.end method

.method public onScrollStateChanged(Landroid/widget/AbsListView;I)V
    .locals 1

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$1;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    .line 4
    .line 5
    invoke-static {p2}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$000(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$1;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    .line 12
    .line 13
    invoke-static {p2}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$100(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;)I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$1;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$200(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-ne p2, v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getCount()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    add-int/lit8 p1, p1, -0xa

    .line 34
    .line 35
    if-ne p2, p1, :cond_0

    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$1;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    .line 38
    .line 39
    const/4 p2, 0x0

    .line 40
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$300(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;Z)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$1;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    .line 44
    .line 45
    const/4 p2, 0x1

    .line 46
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$002(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;Z)Z

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void
.end method
