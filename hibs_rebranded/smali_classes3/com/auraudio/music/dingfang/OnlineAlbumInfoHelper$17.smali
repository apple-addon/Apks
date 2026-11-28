.class Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$17;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->downloadPlaylistSong(Landroid/content/Context;Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;Lorg/json/JSONObject;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$jsonObject:Lorg/json/JSONObject;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Lorg/json/JSONObject;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$17;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$17;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$17;->val$jsonObject:Lorg/json/JSONObject;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onError(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$17;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    const p2, 0x7f13028d

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public success(Ljava/lang/Object;II)V
    .locals 2

    .line 1
    :try_start_0
    check-cast p1, Lorg/json/JSONObject;

    .line 2
    .line 3
    const-string p2, "result"

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$17;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 12
    .line 13
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$17;->val$context:Landroid/content/Context;

    .line 14
    .line 15
    iget-object p3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$17;->val$jsonObject:Lorg/json/JSONObject;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-static {p1, p2, p3, v0, v1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->access$300(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Lorg/json/JSONObject;IZ)V

    .line 20
    .line 21
    .line 22
    goto :goto_1

    .line 23
    :catch_0
    move-exception p1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$17;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 26
    .line 27
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$17;->val$context:Landroid/content/Context;

    .line 28
    .line 29
    iget-object p3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$17;->val$jsonObject:Lorg/json/JSONObject;

    .line 30
    .line 31
    invoke-virtual {p1, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->showPaySongDialog(Landroid/content/Context;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$17;->val$context:Landroid/content/Context;

    .line 39
    .line 40
    const p2, 0x7f1301cf

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :goto_1
    return-void
.end method
