.class Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$11;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;->requestPlaylistDetail(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestTrackListListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;

.field final synthetic val$cacheString:[Ljava/lang/String;

.field final synthetic val$idString:Ljava/lang/String;

.field final synthetic val$requestListListener:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestTrackListListener;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;[Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestTrackListListener;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$11;->this$0:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$11;->val$cacheString:[Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$11;->val$requestListListener:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestTrackListListener;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$11;->val$idString:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public bridge synthetic onResult(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$11;->onResult(Ljava/lang/String;)V

    return-void
.end method

.method public onResult(Ljava/lang/String;)V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$11;->val$cacheString:[Ljava/lang/String;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    .line 3
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$11;->val$requestListListener:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestTrackListListener;

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestTrackListListener;->onSuccess(Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 5
    :catch_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$11;->this$0:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;->access$000(Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;)Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$11;->val$idString:Ljava/lang/String;

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->remove(Ljava/lang/String;)Z

    :cond_0
    :goto_0
    return-void
.end method
