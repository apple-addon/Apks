.class Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestJSONObjectDataListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->getDownloadAudio2(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;JLcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;

.field final synthetic val$name:Ljava/lang/String;

.field final synthetic val$playurl:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$5;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$5;->val$name:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$5;->val$playurl:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$5;->val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$5;->val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;->onError(ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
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
    move-result v0

    .line 7
    const/4 v1, 0x5

    .line 8
    if-eq v0, v1, :cond_1

    .line 9
    .line 10
    const/16 v1, 0x1e

    .line 11
    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$5;->val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;

    .line 16
    .line 17
    const/4 v1, 0x6

    .line 18
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;->onError(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto :goto_2

    .line 22
    :catch_0
    move-exception p1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$5;->val$context:Landroid/content/Context;

    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$5;->val$name:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$5;->val$playurl:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$5;->val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;

    .line 31
    .line 32
    invoke-static {p1, v0, v1, v2}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->getDownloadAudio3(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    goto :goto_2

    .line 36
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    :goto_2
    return-void
.end method
