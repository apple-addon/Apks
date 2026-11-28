.class Lcom/auraudio/music/tools/AudioOptionTool$13;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOptionTool;->initContentUI(Landroid/content/Context;LP6/A;ZLcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;Landroid/widget/EditText;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$dialog:LP6/A;

.field final synthetic val$mAddToPlaylistOfCreate:Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;Landroid/content/Context;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$13;->val$mAddToPlaylistOfCreate:Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOptionTool$13;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/AudioOptionTool$13;->val$dialog:LP6/A;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Lcom/hiby/music/smartlink/source/ActionMsg;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool$13;->lambda$onError$2(Lcom/hiby/music/smartlink/source/ActionMsg;Landroid/content/Context;)V

    return-void
.end method

.method public static synthetic b(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool$13;->lambda$onError$1(Landroid/content/Context;)V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Landroid/content/Context;LP6/A;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/auraudio/music/tools/AudioOptionTool$13;->lambda$onSuccess$0(Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Landroid/content/Context;LP6/A;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$onError$1(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f130634

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private static synthetic lambda$onError$2(Lcom/hiby/music/smartlink/source/ActionMsg;Landroid/content/Context;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool$33;->$SwitchMap$com$hiby$music$smartlink$source$ActionMsg:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p0, v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$300()Landroid/os/Handler;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    new-instance v0, Lcom/auraudio/music/tools/b0;

    .line 18
    .line 19
    invoke-direct {v0, p1}, Lcom/auraudio/music/tools/b0;-><init>(Landroid/content/Context;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 23
    .line 24
    .line 25
    :goto_0
    return-void
.end method

.method private static synthetic lambda$onSuccess$0(Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Landroid/content/Context;LP6/A;)V
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;->onSuccess(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->getInstance()Lcom/auraudio/music/tools/AudioOptionTool;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->notifyUpdateView()V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    new-instance p1, LH4/D;

    .line 18
    .line 19
    sget-object v0, LH4/D;->e:Ljava/lang/String;

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    invoke-direct {p1, v0, v1}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p2}, Lcom/auraudio/music/tools/AudioOptionTool;->access$3000(Landroid/content/Context;)V

    .line 29
    .line 30
    .line 31
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-eqz p0, :cond_1

    .line 40
    .line 41
    const-string p0, "1#0@[02]"

    .line 42
    .line 43
    invoke-static {p0}, Lcom/hiby/music/smartlink/server/JNIManager;->native_notify_media_reset_data(Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    :cond_1
    invoke-virtual {p3}, LP6/A;->cancel()V

    .line 47
    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public onError(Lcom/hiby/music/smartlink/source/ActionMsg;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$13;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/tools/d0;

    .line 4
    .line 5
    invoke-direct {v1, p1, v0}, Lcom/auraudio/music/tools/d0;-><init>(Lcom/hiby/music/smartlink/source/ActionMsg;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onSuccess(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$13;->val$mAddToPlaylistOfCreate:Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$13;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$13;->val$dialog:LP6/A;

    .line 6
    .line 7
    new-instance v2, Lcom/auraudio/music/tools/c0;

    .line 8
    .line 9
    invoke-direct {v2, p1, p2, v0, v1}, Lcom/auraudio/music/tools/c0;-><init>(Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Landroid/content/Context;LP6/A;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v2}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
