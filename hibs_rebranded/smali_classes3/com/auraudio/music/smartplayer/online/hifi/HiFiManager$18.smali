.class Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$18;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;->requestTrackCollection(IILcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestJSONArrayDataListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;

.field final synthetic val$dataListener:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestJSONArrayDataListener;

.field final synthetic val$key:Ljava/lang/String;

.field final synthetic val$value:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestJSONArrayDataListener;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$18;->this$0:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$18;->val$value:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$18;->val$dataListener:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestJSONArrayDataListener;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$18;->val$key:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$18;->val$dataListener:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestJSONArrayDataListener;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestJSONArrayDataListener;->onFail(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$18;->onSuccess(Ljava/lang/String;)V

    return-void
.end method

.method public onSuccess(Ljava/lang/String;)V
    .locals 2

    if-eqz p1, :cond_2

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$18;->val$value:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$18;->val$dataListener:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestJSONArrayDataListener;

    if-eqz v0, :cond_1

    .line 4
    :try_start_0
    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0, p1}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$18;->val$dataListener:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestJSONArrayDataListener;

    invoke-interface {v1, v0}, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestJSONArrayDataListener;->onSuccess(Lorg/json/JSONArray;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$18;->val$dataListener:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestJSONArrayDataListener;

    invoke-interface {v1, v0}, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$RequestJSONArrayDataListener;->onFail(Ljava/lang/Throwable;)V

    .line 7
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$18;->this$0:Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;->access$000(Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/hifi/HiFiManager$18;->val$key:Ljava/lang/String;

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    :goto_1
    return-void
.end method
