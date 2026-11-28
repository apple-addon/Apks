.class Lcom/auraudio/music/smartplayer/user/UserManager$57;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/user/UserManager;->getSonyUserVipInfo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;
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
        "Lcom/auraudio/music/online/sony/SonyUserVipData;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/user/UserManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/user/UserManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$57;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public apply(Lokhttp3/ResponseBody;)Lcom/auraudio/music/online/sony/SonyUserVipData;
    .locals 4
    .param p1    # Lokhttp3/ResponseBody;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 2
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    move-result-object p1

    .line 3
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$57;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    const-string v1, "resultCode"

    invoke-static {p1, v0, v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$900(Lcom/auraudio/music/smartplayer/user/UserManager;Lorg/json/JSONObject;Ljava/lang/String;)I

    move-result p1

    if-eqz p1, :cond_2

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$57;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    const-string v2, "result"

    invoke-static {v1, v0, v2}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1000(Lcom/auraudio/music/smartplayer/user/UserManager;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/16 v1, -0x8b

    if-eq p1, v1, :cond_1

    const/16 v1, -0x77

    if-eq p1, v1, :cond_1

    const/16 v1, -0xf

    if-eq p1, v1, :cond_0

    const/4 v1, -0x6

    if-eq p1, v1, :cond_0

    .line 6
    new-instance v1, Ljava/lang/Exception;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "getSonyInfo failed, code="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ", msg="

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1

    .line 7
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$57;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$400(Lcom/auraudio/music/smartplayer/user/UserManager;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    move-result-object v1

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->checkUserExist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$57;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    sget-object v1, Lcom/auraudio/music/smartplayer/user/UserManager$Status;->LOGOUT:Lcom/auraudio/music/smartplayer/user/UserManager$Status;

    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$502(Lcom/auraudio/music/smartplayer/user/UserManager;Lcom/auraudio/music/smartplayer/user/UserManager$Status;)Lcom/auraudio/music/smartplayer/user/UserManager$Status;

    .line 9
    new-instance p1, Lcom/auraudio/music/smartplayer/exception/NoSuchUserException;

    const-string v1, "login failed"

    invoke-direct {p1, v1, v0}, Lcom/auraudio/music/smartplayer/exception/NoSuchUserException;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    throw p1

    .line 10
    :cond_1
    new-instance v1, Lcom/auraudio/music/smartplayer/exception/SonyRefreshTokenException;

    invoke-direct {v1, v0, p1}, Lcom/auraudio/music/smartplayer/exception/SonyRefreshTokenException;-><init>(Ljava/lang/String;I)V

    throw v1

    .line 11
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$57;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    const-string v1, "data"

    invoke-static {p1, v0, v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1000(Lcom/auraudio/music/smartplayer/user/UserManager;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$57;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    const-string v2, "key"

    .line 12
    invoke-static {v1, v0, v2}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1000(Lcom/auraudio/music/smartplayer/user/UserManager;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 13
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/user/encryption/HibyEncryptionUtil;->checkDecryptData(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 14
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_3

    .line 15
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 16
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$57;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    const-string v1, "vipInfo"

    invoke-static {p1, v0, v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1000(Lcom/auraudio/music/smartplayer/user/UserManager;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$57;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    const-string v2, "phoneTailNo"

    invoke-static {v1, v0, v2}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1000(Lcom/auraudio/music/smartplayer/user/UserManager;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 18
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_3

    .line 19
    const-class v1, Lcom/auraudio/music/online/sony/SonyUserVipData;

    invoke-static {p1, v1}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/online/sony/SonyUserVipData;

    .line 20
    invoke-virtual {p1, v0}, Lcom/auraudio/music/online/sony/SonyUserVipData;->setPhoneTailNo(Ljava/lang/String;)V

    return-object p1

    .line 21
    :cond_3
    new-instance p1, Lcom/auraudio/music/online/sony/SonyUserVipData;

    invoke-direct {p1}, Lcom/auraudio/music/online/sony/SonyUserVipData;-><init>()V

    return-object p1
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

    .annotation build Lna/f;
    .end annotation

    .line 1
    check-cast p1, Lokhttp3/ResponseBody;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/user/UserManager$57;->apply(Lokhttp3/ResponseBody;)Lcom/auraudio/music/online/sony/SonyUserVipData;

    move-result-object p1

    return-object p1
.end method
