.class Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/o$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3;->exchangeUserStage3(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LG2/o$b<",
        "Lorg/json/JSONObject;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$5;->val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic onResponse(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lorg/json/JSONObject;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$5;->onResponse(Lorg/json/JSONObject;)V

    return-void
.end method

.method public onResponse(Lorg/json/JSONObject;)V
    .locals 5

    .line 2
    :try_start_0
    const-string v0, "resultCode"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v0

    const/16 v1, -0x14

    const/16 v2, 0x15

    if-eq v0, v1, :cond_6

    const/16 v1, -0x9

    if-eq v0, v1, :cond_5

    const/4 v1, -0x4

    if-eq v0, v1, :cond_4

    const/4 v1, -0x3

    if-eq v0, v1, :cond_3

    const/4 v1, -0x1

    if-eq v0, v1, :cond_2

    if-eqz v0, :cond_0

    .line 3
    const-string v0, "failed"

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$5;->val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;

    if-eqz v0, :cond_1

    .line 5
    invoke-interface {v0, p1, v2, v1}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;->success(Ljava/lang/Object;II)V

    .line 6
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3;->access$000()Lorg/apache/log4j/Logger;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "response = "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    return-void

    .line 7
    :cond_2
    const-string v0, "parameter is invalid"

    goto :goto_0

    .line 8
    :cond_3
    const-string v0, "User Not Exist"

    goto :goto_0

    .line 9
    :cond_4
    const-string v0, "User Not Active"

    goto :goto_0

    .line 10
    :cond_5
    const-string v0, "Internal Server Error"

    goto :goto_0

    .line 11
    :cond_6
    const-string v0, "User And Device Not Match"

    .line 12
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3;->access$000()Lorg/apache/log4j/Logger;

    move-result-object v1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "exchangeDeviceStage3 : "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 13
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$5;->val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;

    if-eqz v0, :cond_7

    .line 14
    invoke-interface {v0, v2, p1}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;->onError(ILjava/lang/Object;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    .line 15
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :cond_7
    :goto_2
    return-void
.end method
