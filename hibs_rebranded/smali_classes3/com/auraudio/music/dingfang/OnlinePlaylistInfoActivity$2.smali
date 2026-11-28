.class Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->search()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onSearchFailed(ILjava/lang/Object;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->access$400(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)Landroid/widget/ProgressBar;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/16 p2, 0x8

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onSearchResult(ILjava/lang/Object;I)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    instance-of p1, p2, Lorg/json/JSONObject;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;

    .line 8
    .line 9
    new-instance p3, Lcom/auraudio/music/online/df/PlaylistInfo;

    .line 10
    .line 11
    check-cast p2, Lorg/json/JSONObject;

    .line 12
    .line 13
    invoke-direct {p3, p2}, Lcom/auraudio/music/online/df/PlaylistInfo;-><init>(Lorg/json/JSONObject;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p1, p3}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->access$302(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;Lcom/auraudio/music/online/df/PlaylistInfo;)Lcom/auraudio/music/online/df/PlaylistInfo;

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->access$300(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)Lcom/auraudio/music/online/df/PlaylistInfo;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p1, p2}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->updateInfo(Lcom/auraudio/music/online/df/PlaylistInfo;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;

    .line 29
    .line 30
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->access$400(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)Landroid/widget/ProgressBar;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const/16 p2, 0x8

    .line 35
    .line 36
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    return-void
.end method
