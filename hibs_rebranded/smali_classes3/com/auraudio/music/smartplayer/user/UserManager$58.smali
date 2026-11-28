.class Lcom/auraudio/music/smartplayer/user/UserManager$58;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/user/UserManager;->getHiFiMusicVipInfo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;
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

.field final synthetic val$userEmail:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/user/UserManager;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$58;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/user/UserManager$58;->val$userEmail:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Lokhttp3/ResponseBody;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/user/UserManager$58;->apply(Lokhttp3/ResponseBody;)Lorg/json/JSONObject;

    move-result-object p1

    return-object p1
.end method

.method public apply(Lokhttp3/ResponseBody;)Lorg/json/JSONObject;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    new-instance v0, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$58;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    const-string v1, "resultCode"

    invoke-static {p1, v0, v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$900(Lcom/auraudio/music/smartplayer/user/UserManager;Lorg/json/JSONObject;Ljava/lang/String;)I

    move-result p1

    .line 4
    const-string v1, "result"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    if-eqz p1, :cond_2

    const/16 v1, -0xf

    .line 5
    const-string v2, "login failed"

    if-eq p1, v1, :cond_1

    const/4 v1, -0x6

    if-eq p1, v1, :cond_0

    .line 6
    new-instance v1, Ljava/lang/Exception;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "getHifiMusicVipInfo failed, code="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ", msg="

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1

    .line 7
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$58;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$58;->val$userEmail:Ljava/lang/String;

    const/4 v3, 0x1

    invoke-static {p1, v1, v3}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1600(Lcom/auraudio/music/smartplayer/user/UserManager;Ljava/lang/String;Z)V

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$58;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    sget-object v1, Lcom/auraudio/music/smartplayer/user/UserManager$Status;->LOGOUT:Lcom/auraudio/music/smartplayer/user/UserManager$Status;

    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$502(Lcom/auraudio/music/smartplayer/user/UserManager;Lcom/auraudio/music/smartplayer/user/UserManager$Status;)Lcom/auraudio/music/smartplayer/user/UserManager$Status;

    .line 9
    new-instance p1, Lcom/auraudio/music/smartplayer/exception/NoSuchUserException;

    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v2, v0}, Lcom/auraudio/music/smartplayer/exception/NoSuchUserException;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    throw p1

    .line 10
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$58;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$400(Lcom/auraudio/music/smartplayer/user/UserManager;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    move-result-object v1

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->checkUserExist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 11
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$58;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    sget-object v1, Lcom/auraudio/music/smartplayer/user/UserManager$Status;->LOGOUT:Lcom/auraudio/music/smartplayer/user/UserManager$Status;

    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$502(Lcom/auraudio/music/smartplayer/user/UserManager;Lcom/auraudio/music/smartplayer/user/UserManager$Status;)Lcom/auraudio/music/smartplayer/user/UserManager$Status;

    .line 12
    new-instance p1, Lcom/auraudio/music/smartplayer/exception/NoSuchUserException;

    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v2, v0}, Lcom/auraudio/music/smartplayer/exception/NoSuchUserException;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    throw p1

    :cond_2
    return-object v0
.end method
