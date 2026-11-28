.class Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->requestDatasOnline(Z)V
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
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$2;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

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
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$2;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->access$400(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)Landroid/widget/ProgressBar;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/16 v0, 0x8

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lorg/json/JSONArray;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$2;->onSuccess(Lorg/json/JSONArray;)V

    return-void
.end method

.method public onSuccess(Lorg/json/JSONArray;)V
    .locals 4

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$2;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    move-result v1

    invoke-static {v0, v1}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->access$102(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;I)I

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$2;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->access$600(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$2;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    invoke-static {v1}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->access$500(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$2;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->access$700(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$2;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->access$600(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)Ljava/util/Map;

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
    new-instance v2, Lcom/auraudio/music/dingfang/CustomPlaylistInfo;

    invoke-virtual {v0, v1}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v3

    invoke-direct {v2, v3}, Lcom/auraudio/music/dingfang/CustomPlaylistInfo;-><init>(Lorg/json/JSONObject;)V

    .line 8
    iget-object v3, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$2;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    invoke-static {v3}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->access$700(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :catch_0
    move-exception p1

    .line 9
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 10
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$2;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->access$700(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)Ljava/util/List;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->access$800(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;Ljava/util/List;)V

    return-void
.end method
