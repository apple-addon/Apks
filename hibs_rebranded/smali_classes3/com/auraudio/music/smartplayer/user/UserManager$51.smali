.class Lcom/auraudio/music/smartplayer/user/UserManager$51;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/user/UserManager;->loginByExt(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;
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
        "Lcom/auraudio/music/smartplayer/user/UserManager$LoginByExtResult;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/user/UserManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/user/UserManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$51;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public apply(Lokhttp3/ResponseBody;)Lcom/auraudio/music/smartplayer/user/UserManager$LoginByExtResult;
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
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$51;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    const-string v1, "resultCode"

    invoke-static {p1, v0, v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$900(Lcom/auraudio/music/smartplayer/user/UserManager;Lorg/json/JSONObject;Ljava/lang/String;)I

    move-result p1

    .line 5
    new-instance v1, Lcom/auraudio/music/smartplayer/user/UserManager$LoginByExtResult;

    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/user/UserManager$LoginByExtResult;-><init>()V

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    .line 6
    :goto_0
    iput-boolean p1, v1, Lcom/auraudio/music/smartplayer/user/UserManager$LoginByExtResult;->isSuccess:Z

    if-nez p1, :cond_1

    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$000()Lorg/apache/log4j/Logger;

    move-result-object p1

    const-string v2, "value"

    invoke-virtual {p1, v2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$51;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    const-string v2, "result"

    invoke-static {p1, v0, v2}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$1000(Lcom/auraudio/music/smartplayer/user/UserManager;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, v1, Lcom/auraudio/music/smartplayer/user/UserManager$LoginByExtResult;->failedMsg:Ljava/lang/String;

    :cond_1
    return-object v1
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

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/user/UserManager$51;->apply(Lokhttp3/ResponseBody;)Lcom/auraudio/music/smartplayer/user/UserManager$LoginByExtResult;

    move-result-object p1

    return-object p1
.end method
