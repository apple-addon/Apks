.class Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->requestDatasOnline(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lorg/json/JSONArray;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$800(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lorg/json/JSONArray;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$2;->onSuccess(Lorg/json/JSONArray;)V

    return-void
.end method

.method public onSuccess(Lorg/json/JSONArray;)V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$500(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;)Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    invoke-static {v1}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$400(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    move-result p1

    invoke-static {v0, p1}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$102(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;I)I

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$600(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$500(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;)Ljava/util/Map;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/json/JSONArray;

    const/4 v1, 0x0

    .line 6
    :goto_0
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    move-result v2

    if-ge v1, v2, :cond_0

    .line 7
    :try_start_0
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    invoke-static {v2}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$600(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;)Ljava/util/List;

    move-result-object v2

    invoke-virtual {v0, v1}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v2

    .line 8
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 9
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$600(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;)Ljava/util/List;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;->access$700(Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;Ljava/util/List;)V

    return-void
.end method
