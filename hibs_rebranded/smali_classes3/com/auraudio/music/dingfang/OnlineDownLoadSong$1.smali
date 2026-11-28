.class Lcom/auraudio/music/dingfang/OnlineDownLoadSong$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestJSONObjectDataListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->downloadAll(Landroid/content/Context;Lorg/json/JSONObject;Lorg/json/JSONArray;IZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$disks:Lorg/json/JSONArray;

.field final synthetic val$isNeedPrice:Z

.field final synthetic val$position:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lorg/json/JSONArray;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$1;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$1;->val$disks:Lorg/json/JSONArray;

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$1;->val$position:I

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$1;->val$isNeedPrice:Z

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$1;->val$context:Landroid/content/Context;

    .line 11
    .line 12
    const-string v1, "resultCode"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->access$100(Landroid/content/Context;I)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception p1

    .line 23
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void
.end method

.method public onSuccess(Lorg/json/JSONObject;)V
    .locals 3

    .line 1
    :try_start_0
    const-string v0, "resultcode"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x5

    .line 8
    if-eq p1, v0, :cond_1

    .line 9
    .line 10
    const/16 v0, 0x1e

    .line 11
    .line 12
    if-ne p1, v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$1;->val$context:Landroid/content/Context;

    .line 16
    .line 17
    invoke-static {v0, p1}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->access$000(Landroid/content/Context;I)V

    .line 18
    .line 19
    .line 20
    goto :goto_2

    .line 21
    :catch_0
    move-exception p1

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$1;->val$context:Landroid/content/Context;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$1;->val$disks:Lorg/json/JSONArray;

    .line 26
    .line 27
    iget v1, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$1;->val$position:I

    .line 28
    .line 29
    iget-boolean v2, p0, Lcom/auraudio/music/dingfang/OnlineDownLoadSong$1;->val$isNeedPrice:Z

    .line 30
    .line 31
    invoke-static {p1, v0, v1, v2}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->downloadAll(Landroid/content/Context;Lorg/json/JSONArray;IZ)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    .line 34
    goto :goto_2

    .line 35
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :goto_2
    return-void
.end method
