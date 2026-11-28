.class Lcom/auraudio/music/smartplayer/user/UserManager$42;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/user/UserManager;->sonyRedeemCode(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/UserCall;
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
        "Lorg/json/JSONObject;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/user/UserManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/user/UserManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$42;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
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

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/user/UserManager$42;->apply(Lokhttp3/ResponseBody;)Lorg/json/JSONObject;

    move-result-object p1

    return-object p1
.end method

.method public apply(Lokhttp3/ResponseBody;)Lorg/json/JSONObject;
    .locals 3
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
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$42;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    const-string v2, "resultCode"

    invoke-static {v1, v0, v2}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$900(Lcom/auraudio/music/smartplayer/user/UserManager;Lorg/json/JSONObject;Ljava/lang/String;)I

    move-result v1

    if-eqz v1, :cond_0

    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$000()Lorg/apache/log4j/Logger;

    move-result-object v0

    const-string v1, "value"

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 6
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    return-object v0

    .line 7
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$42;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    const-string v1, "data"

    invoke-static {p1, v0, v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1000(Lcom/auraudio/music/smartplayer/user/UserManager;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$42;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    const-string v2, "key"

    invoke-static {v1, v0, v2}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1000(Lcom/auraudio/music/smartplayer/user/UserManager;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 9
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/user/encryption/HibyEncryptionUtil;->checkDecryptData(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 10
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    return-object v0
.end method
