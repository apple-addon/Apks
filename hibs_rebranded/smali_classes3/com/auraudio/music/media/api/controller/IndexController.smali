.class public Lcom/auraudio/music/media/api/controller/IndexController;
.super Lcom/auraudio/music/media/api/controller/BaseController;
.source "SourceFile"


# annotations
.annotation runtime Lcom/auraudio/music/media/api/annation/Controller;
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/media/api/controller/BaseController;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public index(LA7/c;LA7/e;)V
    .locals 1
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x1
    .end annotation

    .line 1
    new-instance p1, Lcom/auraudio/music/media/api/controller/IndexController$1;

    .line 2
    .line 3
    invoke-direct {p1, p0}, Lcom/auraudio/music/media/api/controller/IndexController$1;-><init>(Lcom/auraudio/music/media/api/controller/IndexController;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "ok"

    .line 7
    .line 8
    invoke-virtual {p0, p2, v0, p1}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public indexJson(LA7/c;LA7/e;)V
    .locals 3
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/info"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x2
    .end annotation

    .line 1
    const-string p1, "a"

    .line 2
    .line 3
    const-string v0, "1"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/media/api/controller/BaseController$MapPair;->of(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/media/api/controller/BaseController$MapPair;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v0, "b"

    .line 10
    .line 11
    const-string v1, "2"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/media/api/controller/BaseController$MapPair;->of(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/media/api/controller/BaseController$MapPair;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x2

    .line 18
    new-array v1, v1, [Lcom/auraudio/music/media/api/controller/BaseController$MapPair;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    aput-object p1, v1, v2

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    aput-object v0, v1, p1

    .line 25
    .line 26
    invoke-virtual {p0, v1}, Lcom/auraudio/music/media/api/controller/BaseController;->mapOf([Lcom/auraudio/music/media/api/controller/BaseController$MapPair;)Ljava/util/Map;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const-string v0, "ok"

    .line 31
    .line 32
    invoke-virtual {p0, p2, v0, p1}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
