.class Lcom/auraudio/music/helpers/SearchOnlineHelper$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/SearchOnlineHelper;->searchPlaylist(JLcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/SearchOnlineHelper;

.field final synthetic val$key:Ljava/lang/String;

.field final synthetic val$object:Lorg/json/JSONObject;

.field final synthetic val$onSearchResult:Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/SearchOnlineHelper;Lorg/json/JSONObject;Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$3;->this$0:Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$3;->val$object:Lorg/json/JSONObject;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$3;->val$onSearchResult:Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$3;->val$key:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onResult(ILjava/lang/Object;)V
    .locals 4

    .line 1
    const/4 v0, -0x1

    .line 2
    if-nez p1, :cond_1

    .line 3
    .line 4
    iget-object v1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$3;->this$0:Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 5
    .line 6
    iget-object v2, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$3;->val$object:Lorg/json/JSONObject;

    .line 7
    .line 8
    move-object v3, p2

    .line 9
    check-cast v3, Lorg/json/JSONObject;

    .line 10
    .line 11
    invoke-static {v1, v2, v3}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->access$400(Lcom/auraudio/music/helpers/SearchOnlineHelper;Lorg/json/JSONObject;Lorg/json/JSONObject;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$3;->val$onSearchResult:Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;

    .line 19
    .line 20
    invoke-interface {v1, p1, p2, v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;->onSearchResult(ILjava/lang/Object;I)V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object p2, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$3;->val$key:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {p1, p2, v3}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$3;->val$onSearchResult:Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;

    .line 38
    .line 39
    invoke-interface {v1, p1, p2, v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;->onSearchFailed(ILjava/lang/Object;I)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$3;->this$0:Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 43
    .line 44
    invoke-static {p1}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->access$500(Lcom/auraudio/music/helpers/SearchOnlineHelper;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    new-instance v0, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    const-string v1, "onResult: "

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    check-cast p2, Ljava/lang/Exception;

    .line 59
    .line 60
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 72
    .line 73
    .line 74
    :goto_0
    return-void
.end method
