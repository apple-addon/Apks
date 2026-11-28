.class Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->search()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->access$400(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)Landroid/widget/ProgressBar;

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 2
    .line 3
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->access$300(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->updateInfo()V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->access$400(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)Landroid/widget/ProgressBar;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/16 p2, 0x8

    .line 18
    .line 19
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
