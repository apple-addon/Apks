.class public abstract Lcom/auraudio/music/media/api/controller/BaseController;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/media/api/controller/BaseController$ApiResponse;,
        Lcom/auraudio/music/media/api/controller/BaseController$MapPair;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public assertIsTrue(ZLA7/e;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/RuntimeException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const/4 p1, 0x0

    .line 5
    invoke-virtual {p0, p2, p3, p1}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONFailed(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    new-instance p1, Ljava/lang/RuntimeException;

    .line 9
    .line 10
    const-string p2, "result is not true"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public varargs mapOf([Lcom/auraudio/music/media/api/controller/BaseController$MapPair;)Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/auraudio/music/media/api/controller/BaseController$MapPair;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    array-length v1, p1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_0

    .line 9
    .line 10
    aget-object v3, p1, v2

    .line 11
    .line 12
    invoke-static {v3}, Lcom/auraudio/music/media/api/controller/BaseController$MapPair;->access$000(Lcom/auraudio/music/media/api/controller/BaseController$MapPair;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-static {v3}, Lcom/auraudio/music/media/api/controller/BaseController$MapPair;->access$100(Lcom/auraudio/music/media/api/controller/BaseController$MapPair;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-interface {v0, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    add-int/lit8 v2, v2, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-object v0
.end method

.method public onDefaultPost(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    invoke-static {}, Lr7/y;->E()Lr7/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public writeJSON(LA7/e;ILjava/lang/String;Ljava/lang/Object;)V
    .locals 1

    .line 5
    new-instance v0, Lcom/auraudio/music/media/api/controller/BaseController$ApiResponse;

    invoke-direct {v0, p2, p3, p4}, Lcom/auraudio/music/media/api/controller/BaseController$ApiResponse;-><init>(ILjava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSON(LA7/e;Lcom/auraudio/music/media/api/controller/BaseController$ApiResponse;)V

    return-void
.end method

.method public writeJSON(LA7/e;Lcom/auraudio/music/media/api/controller/BaseController$ApiResponse;)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v0, v0, [Lcom/alibaba/fastjson/serializer/SerializerFeature;

    sget-object v1, Lcom/alibaba/fastjson/serializer/SerializerFeature;->DisableCircularReferenceDetect:Lcom/alibaba/fastjson/serializer/SerializerFeature;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    invoke-static {p2, v0}, Lcom/alibaba/fastjson/JSON;->toJSONString(Ljava/lang/Object;[Lcom/alibaba/fastjson/serializer/SerializerFeature;)Ljava/lang/String;

    move-result-object p2

    .line 3
    const-string v0, "application/json"

    invoke-interface {p1, v0, p2}, LA7/e;->send(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "write response => "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V

    return-void
.end method

.method public writeJSONFailed(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    .line 1
    const/16 v0, 0x3e8

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2, p3}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSON(LA7/e;ILjava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    .line 1
    const/16 v0, 0xc8

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2, p3}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSON(LA7/e;ILjava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
