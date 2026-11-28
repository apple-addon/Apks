.class Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$22;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkSongPermissionBySearchAudio(Landroid/content/Context;Lorg/json/JSONObject;Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$exeTask:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;

.field final synthetic val$resultJsonObject:Lorg/json/JSONObject;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;Landroid/content/Context;Lorg/json/JSONObject;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$22;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$22;->val$exeTask:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$22;->val$context:Landroid/content/Context;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$22;->val$resultJsonObject:Lorg/json/JSONObject;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onError(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$22;->val$context:Landroid/content/Context;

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
    .locals 0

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$22;->val$exeTask:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;->todo()V

    .line 16
    .line 17
    .line 18
    goto :goto_1

    .line 19
    :catch_0
    move-exception p1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$22;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 22
    .line 23
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$22;->val$context:Landroid/content/Context;

    .line 24
    .line 25
    iget-object p3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$22;->val$resultJsonObject:Lorg/json/JSONObject;

    .line 26
    .line 27
    invoke-virtual {p1, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->showPaySongDialog(Landroid/content/Context;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$22;->val$context:Landroid/content/Context;

    .line 35
    .line 36
    const p2, 0x7f1301cf

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    :goto_1
    return-void
.end method
