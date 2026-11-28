.class Lcom/auraudio/music/smartplayer/user/PayManager$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/user/PayManager;->findSonyProductPrice()Lcom/auraudio/music/smartplayer/user/Call;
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
        "Lcom/auraudio/music/online/sony/SonyVipData;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/user/PayManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/user/PayManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/PayManager$5;->this$0:Lcom/auraudio/music/smartplayer/user/PayManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public apply(Lokhttp3/ResponseBody;)Lcom/auraudio/music/online/sony/SonyVipData;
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
    new-instance v0, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/PayManager$5;->this$0:Lcom/auraudio/music/smartplayer/user/PayManager;

    const-string v1, "code"

    invoke-static {p1, v0, v1}, Lcom/auraudio/music/smartplayer/user/PayManager;->access$000(Lcom/auraudio/music/smartplayer/user/PayManager;Lorg/json/JSONObject;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_0

    .line 4
    const-string p1, "data"

    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/PayManager$5;->this$0:Lcom/auraudio/music/smartplayer/user/PayManager;

    const-string v1, "list"

    invoke-static {v0, p1, v1}, Lcom/auraudio/music/smartplayer/user/PayManager;->access$100(Lcom/auraudio/music/smartplayer/user/PayManager;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 6
    const-string v1, "remark"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    .line 7
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/user/PayManager$5;->this$0:Lcom/auraudio/music/smartplayer/user/PayManager;

    const-string v3, "wid"

    invoke-static {v2, p1, v3}, Lcom/auraudio/music/smartplayer/user/PayManager;->access$100(Lcom/auraudio/music/smartplayer/user/PayManager;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 8
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/user/PayManager$5;->this$0:Lcom/auraudio/music/smartplayer/user/PayManager;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/user/PayManager;->access$200(Lcom/auraudio/music/smartplayer/user/PayManager;)Lcom/auraudio/music/online/sony/SonyVipData;

    move-result-object v2

    invoke-virtual {v2, p1}, Lcom/auraudio/music/online/sony/SonyVipData;->setWid(Ljava/lang/String;)V

    .line 9
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/PayManager$5;->this$0:Lcom/auraudio/music/smartplayer/user/PayManager;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/user/PayManager;->access$200(Lcom/auraudio/music/smartplayer/user/PayManager;)Lcom/auraudio/music/online/sony/SonyVipData;

    move-result-object p1

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/user/PayManager$5;->this$0:Lcom/auraudio/music/smartplayer/user/PayManager;

    const-string v3, "title"

    invoke-static {v2, v1, v3}, Lcom/auraudio/music/smartplayer/user/PayManager;->access$100(Lcom/auraudio/music/smartplayer/user/PayManager;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Lcom/auraudio/music/online/sony/SonyVipData;->setTitle(Ljava/lang/String;)V

    .line 10
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/PayManager$5;->this$0:Lcom/auraudio/music/smartplayer/user/PayManager;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/user/PayManager;->access$200(Lcom/auraudio/music/smartplayer/user/PayManager;)Lcom/auraudio/music/online/sony/SonyVipData;

    move-result-object p1

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/user/PayManager$5;->this$0:Lcom/auraudio/music/smartplayer/user/PayManager;

    const-string v3, "pageUrl"

    .line 11
    invoke-static {v2, v1, v3}, Lcom/auraudio/music/smartplayer/user/PayManager;->access$100(Lcom/auraudio/music/smartplayer/user/PayManager;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 12
    invoke-virtual {p1, v1}, Lcom/auraudio/music/online/sony/SonyVipData;->setPageUrl(Ljava/lang/String;)V

    .line 13
    const-class p1, Lcom/auraudio/music/online/sony/SonyVipTypeInfo;

    invoke-static {v0, p1}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    move-result-object p1

    .line 14
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/PayManager$5;->this$0:Lcom/auraudio/music/smartplayer/user/PayManager;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/user/PayManager;->access$200(Lcom/auraudio/music/smartplayer/user/PayManager;)Lcom/auraudio/music/online/sony/SonyVipData;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/auraudio/music/online/sony/SonyVipData;->setSonyVipTypeList(Ljava/util/List;)V

    .line 15
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/PayManager$5;->this$0:Lcom/auraudio/music/smartplayer/user/PayManager;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/user/PayManager;->access$200(Lcom/auraudio/music/smartplayer/user/PayManager;)Lcom/auraudio/music/online/sony/SonyVipData;

    move-result-object p1

    return-object p1

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/Exception;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/user/PayManager$5;->this$0:Lcom/auraudio/music/smartplayer/user/PayManager;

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

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/user/PayManager$5;->apply(Lokhttp3/ResponseBody;)Lcom/auraudio/music/online/sony/SonyVipData;

    move-result-object p1

    return-object p1
.end method
