.class Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$ListViewItemClickListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ListViewItemClickListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$ListViewItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;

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
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->isLogin()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$ListViewItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;

    .line 16
    .line 17
    const/4 p3, 0x0

    .line 18
    invoke-virtual {p1, p2, p3}, Lcom/auraudio/music/tools/SettingItemTool;->goToLogin(Landroid/app/Activity;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$ListViewItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;

    .line 23
    .line 24
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->access$900(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget p1, p1, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->mCurrentPlayPosition:I

    .line 29
    .line 30
    if-ne p1, p3, :cond_1

    .line 31
    .line 32
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$ListViewItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->startAudioPlayActivity()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$ListViewItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;

    .line 39
    .line 40
    invoke-static {p1, p3}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->access$700(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;I)V

    .line 41
    .line 42
    .line 43
    return-void
.end method
