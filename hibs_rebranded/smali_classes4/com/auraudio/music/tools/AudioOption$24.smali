.class Lcom/auraudio/music/tools/AudioOption$24;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOption;->addSongToPlayListDialog(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/tools/AudioOption$ToCreateAudioInfoList;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask<",
        "Ljava/lang/Void;",
        "Ljava/lang/Void;",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field mSelectedItem:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$mCreateAudioInfoList:Lcom/auraudio/music/tools/AudioOption$ToCreateAudioInfoList;

.field final synthetic val$playlist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/tools/AudioOption$ToCreateAudioInfoList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOption$24;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOption$24;->val$mCreateAudioInfoList:Lcom/auraudio/music/tools/AudioOption$ToCreateAudioInfoList;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/AudioOption$24;->val$playlist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 6
    .line 7
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public varargs doInBackground([Ljava/lang/Void;)Ljava/lang/Integer;
    .locals 1

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$24;->val$mCreateAudioInfoList:Lcom/auraudio/music/tools/AudioOption$ToCreateAudioInfoList;

    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p1}, Lcom/auraudio/music/tools/AudioOption$ToCreateAudioInfoList;->createAudioInfoList()Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOption$24;->mSelectedItem:Ljava/util/List;

    .line 4
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$24;->val$playlist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOption$24;->mSelectedItem:Ljava/util/List;

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->addAudioInfoList(Ljava/util/List;)I

    move-result p1

    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/AudioOption$24;->doInBackground([Ljava/lang/Void;)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method

.method public onPostExecute(Ljava/lang/Integer;)V
    .locals 4

    .line 2
    invoke-static {}, Lcom/auraudio/music/tools/AudioOption;->access$1200()Landroid/app/Dialog;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/AudioOption;->access$1200()Landroid/app/Dialog;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOption$24;->mSelectedItem:Ljava/util/List;

    if-nez v0, :cond_1

    return-void

    .line 5
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-nez v0, :cond_2

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOption$24;->val$context:Landroid/content/Context;

    const v1, 0x7f13062d

    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 8
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    goto :goto_0

    .line 9
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOption$24;->val$context:Landroid/content/Context;

    const v1, 0x7f130696

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    aput-object p1, v2, v3

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 10
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    new-instance v1, LH4/D;

    sget-object v2, LH4/D;->c:Ljava/lang/String;

    const/4 v3, 0x3

    invoke-direct {v1, v2, v3}, LH4/D;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 11
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOption$24;->mSelectedItem:Ljava/util/List;

    if-eqz v0, :cond_3

    .line 12
    invoke-static {}, Lcom/auraudio/music/tools/AudioOption;->getInstance()Lcom/auraudio/music/tools/AudioOption;

    move-result-object v0

    .line 13
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    .line 14
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/AudioOption;->access$1300(Lcom/auraudio/music/tools/AudioOption;I)V

    :cond_3
    return-void
.end method

.method public bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/AudioOption$24;->onPostExecute(Ljava/lang/Integer;)V

    return-void
.end method

.method public onPreExecute()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/AudioOption;->access$1200()Landroid/app/Dialog;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, LP6/s1;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOption$24;->val$context:Landroid/content/Context;

    .line 10
    .line 11
    const v2, 0x7f140154

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, v1, v2}, LP6/s1;-><init>(Landroid/content/Context;I)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, Lcom/auraudio/music/tools/AudioOption;->access$1202(Landroid/app/Dialog;)Landroid/app/Dialog;

    .line 18
    .line 19
    .line 20
    :cond_0
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/tools/AudioOption;->access$1200()Landroid/app/Dialog;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    :catch_0
    invoke-super {p0}, Landroid/os/AsyncTask;->onPreExecute()V

    .line 28
    .line 29
    .line 30
    return-void
.end method
