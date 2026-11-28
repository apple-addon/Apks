.class Lcom/auraudio/music/smartplayer/user/UserManager$55;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/user/UserManager;->performThirdPartyLogin(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/o<",
        "Lokhttp3/ResponseBody;",
        "Lja/G<",
        "Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/user/UserManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/user/UserManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$55;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public apply(Lokhttp3/ResponseBody;)Lja/G;
    .locals 18
    .param p1    # Lokhttp3/ResponseBody;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/ResponseBody;",
            ")",
            "Lja/G<",
            "Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    invoke-virtual/range {p1 .. p1}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    move-result-object v1

    .line 3
    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 4
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/user/UserManager$55;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    const-string v4, "resultCode"

    invoke-static {v3, v2, v4}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$900(Lcom/auraudio/music/smartplayer/user/UserManager;Lorg/json/JSONObject;Ljava/lang/String;)I

    move-result v3

    if-nez v3, :cond_5

    .line 5
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/user/UserManager$55;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    const-string v3, "data"

    invoke-static {v1, v2, v3}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1000(Lcom/auraudio/music/smartplayer/user/UserManager;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v3, v0, Lcom/auraudio/music/smartplayer/user/UserManager$55;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    const-string v4, "key"

    .line 6
    invoke-static {v3, v2, v4}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1000(Lcom/auraudio/music/smartplayer/user/UserManager;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 7
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/user/encryption/HibyEncryptionUtil;->checkDecryptData(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 8
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_4

    .line 9
    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 10
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/user/UserManager$55;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    const-string v3, "email"

    invoke-static {v1, v2, v3}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1000(Lcom/auraudio/music/smartplayer/user/UserManager;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 11
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/user/UserManager$55;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    const-string v3, "token"

    invoke-static {v1, v2, v3}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1000(Lcom/auraudio/music/smartplayer/user/UserManager;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 12
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/user/UserManager$55;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    const-string v3, "mobilePhone"

    invoke-static {v1, v2, v3}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1000(Lcom/auraudio/music/smartplayer/user/UserManager;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v5, :cond_3

    if-eqz v6, :cond_3

    .line 13
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/user/UserManager$55;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "is"

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v7, v0, Lcom/auraudio/music/smartplayer/user/UserManager$55;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-static {v7}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1100(Lcom/auraudio/music/smartplayer/user/UserManager;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v2, v4}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1200(Lcom/auraudio/music/smartplayer/user/UserManager;Lorg/json/JSONObject;Ljava/lang/String;)Z

    move-result v3

    .line 14
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/user/UserManager$55;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    const-string v7, "isSony"

    invoke-static {v4, v2, v7}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1200(Lcom/auraudio/music/smartplayer/user/UserManager;Lorg/json/JSONObject;Ljava/lang/String;)Z

    move-result v4

    .line 15
    iget-object v7, v0, Lcom/auraudio/music/smartplayer/user/UserManager$55;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-static {v7, v5}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$300(Lcom/auraudio/music/smartplayer/user/UserManager;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    move-result-object v7

    if-nez v7, :cond_0

    .line 16
    new-instance v7, Lcom/auraudio/music/smartplayer/user/HibyUser;

    invoke-direct {v7, v6, v5}, Lcom/auraudio/music/smartplayer/user/HibyUser;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    invoke-virtual {v7, v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setMobile(Ljava/lang/String;)V

    .line 18
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/user/UserManager$55;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-static {v1, v7}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$600(Lcom/auraudio/music/smartplayer/user/UserManager;Lcom/auraudio/music/smartplayer/user/HibyUser;)V

    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {v7, v6}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setToken(Ljava/lang/String;)V

    .line 20
    invoke-virtual {v7, v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setMobile(Ljava/lang/String;)V

    :goto_0
    const/4 v1, 0x0

    if-eqz v4, :cond_1

    .line 21
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/user/UserManager$55;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    const-string v8, "sonySelectOpenId"

    invoke-static {v4, v2, v8}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1000(Lcom/auraudio/music/smartplayer/user/UserManager;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 22
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_1

    const/4 v2, 0x1

    .line 23
    invoke-virtual {v7, v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setBindSonyHires(Z)V

    .line 24
    invoke-virtual {v7, v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->updateSonyVipData(Lcom/auraudio/music/smartplayer/user/Callback;)V

    :cond_1
    if-eqz v3, :cond_2

    .line 25
    invoke-virtual {v7, v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->updateMmqStatus(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 26
    :cond_2
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/user/UserManager$55;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1400(Lcom/auraudio/music/smartplayer/user/UserManager;)Lcom/auraudio/music/smartplayer/user/HibyUserService;

    move-result-object v4

    iget-object v1, v0, Lcom/auraudio/music/smartplayer/user/UserManager$55;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->getDeviceId()Ljava/lang/String;

    move-result-object v7

    iget-object v1, v0, Lcom/auraudio/music/smartplayer/user/UserManager$55;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1300(Lcom/auraudio/music/smartplayer/user/UserManager;)Ljava/lang/String;

    move-result-object v8

    sget-object v9, Landroid/os/Build;->MODEL:Ljava/lang/String;

    sget-object v10, Landroid/os/Build;->BRAND:Ljava/lang/String;

    sget-object v11, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    sget-object v12, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    sget-object v13, Landroid/os/Build;->BOARD:Ljava/lang/String;

    .line 27
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->versionName()Ljava/lang/String;

    move-result-object v14

    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->versionCode()Ljava/lang/String;

    move-result-object v15

    const-string v16, "international"

    const-string v17, "app"

    .line 28
    invoke-interface/range {v4 .. v17}, Lcom/auraudio/music/smartplayer/user/HibyUserService;->getUserInfo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    move-result-object v1

    return-object v1

    .line 29
    :cond_3
    new-instance v1, Ljava/lang/Exception;

    const-string v2, "invalid loginResponse"

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1

    .line 30
    :cond_4
    new-instance v1, Ljava/lang/Exception;

    const-string v2, "login failed for service"

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1

    .line 31
    :cond_5
    new-instance v2, Ljava/lang/Exception;

    invoke-direct {v2, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v2
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 32
    check-cast p1, Lokhttp3/ResponseBody;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/user/UserManager$55;->apply(Lokhttp3/ResponseBody;)Lja/G;

    move-result-object p1

    return-object p1
.end method
