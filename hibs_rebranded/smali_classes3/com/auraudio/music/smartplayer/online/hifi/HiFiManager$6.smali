.class Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;->requestAlbumListByArtist(IIILcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestListListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/a<",
        "Lc6/b;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;

.field final synthetic val$cacheString:[Ljava/lang/String;

.field final synthetic val$idString:Ljava/lang/String;

.field final synthetic val$requestListListener:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestListListener;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;[Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestListListener;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$6;->this$0:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$6;->val$cacheString:[Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$6;->val$requestListListener:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestListListener;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$6;->val$idString:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$6;->val$requestListListener:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestListListener;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestListListener;->onFail(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onSuccess(Lc6/b;)V
    .locals 3

    .line 2
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string p1, "result"

    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    .line 3
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$6;->val$cacheString:[Ljava/lang/String;

    const/4 v2, 0x0

    aget-object v1, v1, v2

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$6;->val$requestListListener:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestListListener;

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestListListener;->onSuccess(Lorg/json/JSONObject;)V

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$6;->this$0:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;->access$000(Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$6;->val$idString:Ljava/lang/String;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$6;->this$0:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;->access$000(Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$6;->val$idString:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->remove(Ljava/lang/String;)Z

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$6;->val$requestListListener:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestListListener;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestListListener;->onFail(Ljava/lang/String;)V

    :cond_0
    :goto_0
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$6;->onSuccess(Lc6/b;)V

    return-void
.end method
