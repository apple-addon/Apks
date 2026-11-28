.class Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$ShowContextMenu;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ShowContextMenu"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$ShowContextMenu;->this$0:Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$GetA_P;

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->isLogin()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object v0, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$ShowContextMenu;->this$0:Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->access$000(Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;)Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Landroid/app/Activity;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/tools/SettingItemTool;->goToLogin(Landroid/app/Activity;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$ShowContextMenu;->this$0:Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;

    .line 35
    .line 36
    invoke-static {v0}, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->access$000(Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;)Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget-object v1, p0, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$ShowContextMenu;->this$0:Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;

    .line 41
    .line 42
    invoke-static {v1}, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;->access$100(Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter;)Lorg/json/JSONObject;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    iget p1, p1, Lcom/auraudio/music/dingfang/CustomPlaylistInfoAdapter$GetA_P;->pos:I

    .line 47
    .line 48
    invoke-static {v0, v1, p1}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->showOptionMenuForOnlineAlbumInfo(Landroid/content/Context;Lorg/json/JSONObject;I)V

    .line 49
    .line 50
    .line 51
    return-void
.end method
