.class Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/o$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->createPurchaseOrder(Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)V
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
.field final synthetic val$ci:Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$5;->val$ci:Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;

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

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$5;->onResponse(Lorg/json/JSONObject;)V

    return-void
.end method

.method public onResponse(Lorg/json/JSONObject;)V
    .locals 4

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->access$000()Lorg/apache/log4j/Logger;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "response : "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 3
    const-string v0, "result"

    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    move-result v0

    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->access$000()Lorg/apache/log4j/Logger;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "result : "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    const/4 v1, 0x1

    const/4 v2, 0x2

    if-ne v0, v1, :cond_0

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$5;->val$ci:Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;

    if-eqz v0, :cond_0

    .line 6
    invoke-interface {v0, v2, p1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;->onSuccess(ILorg/json/JSONObject;)V

    goto :goto_0

    .line 7
    :cond_0
    const-string v0, "msg"

    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->access$000()Lorg/apache/log4j/Logger;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "createPurchaseOrder fail msg : "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$5;->val$ci:Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;

    if-eqz v0, :cond_1

    .line 10
    invoke-interface {v0, v2, p1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;->onError(ILjava/lang/String;)V

    :cond_1
    :goto_0
    return-void
.end method
