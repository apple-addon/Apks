.class Lcom/auraudio/music/smartplayer/user/PayManager$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/user/PayManager;->findMmqProductPrice(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;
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
        "Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/user/PayManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/user/PayManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/PayManager$1;->this$0:Lcom/auraudio/music/smartplayer/user/PayManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public apply(Lokhttp3/ResponseBody;)Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;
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
    new-instance v0, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/PayManager$1;->this$0:Lcom/auraudio/music/smartplayer/user/PayManager;

    const-string v1, "code"

    invoke-static {p1, v0, v1}, Lcom/auraudio/music/smartplayer/user/PayManager;->access$000(Lcom/auraudio/music/smartplayer/user/PayManager;Lorg/json/JSONObject;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_1

    .line 4
    const-string p1, "data"

    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    .line 5
    const-string v0, "list"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 6
    const-class v0, Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 7
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_0

    const/4 v0, 0x0

    .line 8
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1

    .line 9
    :cond_1
    new-instance p1, Ljava/lang/Exception;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/user/PayManager$1;->this$0:Lcom/auraudio/music/smartplayer/user/PayManager;

    const-string v2, "msg"

    invoke-static {v1, v0, v2}, Lcom/auraudio/music/smartplayer/user/PayManager;->access$100(Lcom/auraudio/music/smartplayer/user/PayManager;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1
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

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/user/PayManager$1;->apply(Lokhttp3/ResponseBody;)Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;

    move-result-object p1

    return-object p1
.end method
