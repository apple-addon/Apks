.class Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener;

.field final synthetic val$_pos:[I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener;[I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener$1;->this$1:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener$1;->val$_pos:[I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener$1;->this$1:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->access$1500(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onSuccess(Ljava/lang/Boolean;)V
    .locals 2

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener$1;->this$1:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener;

    iget-object p1, p1, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->access$1200(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;

    move-result-object p1

    iget p1, p1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mCurrentPlayPosition:I

    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener$1;->val$_pos:[I

    const/4 v1, 0x0

    aget v0, v0, v1

    if-ne p1, v0, :cond_0

    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener$1;->this$1:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener;

    iget-object p1, p1, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->startAudioPlayActivity()V

    return-void

    .line 4
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener$1;->this$1:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener;

    iget-object p1, p1, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener$1;->val$_pos:[I

    aget v0, v0, v1

    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->access$1400(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;I)V

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener$1;->onSuccess(Ljava/lang/Boolean;)V

    return-void
.end method
