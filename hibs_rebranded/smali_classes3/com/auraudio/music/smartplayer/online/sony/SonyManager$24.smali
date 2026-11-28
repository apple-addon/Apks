.class Lcom/auraudio/music/smartplayer/online/sony/SonyManager$24;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->search(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V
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
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

.field final synthetic val$listListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

.field final synthetic val$searchType:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$24;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$24;->val$searchType:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$24;->val$listListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->access$100()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$24;->val$listListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onFail(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onSuccess(Lc6/b;)V
    .locals 6

    .line 2
    const-string v0, "artist"

    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 3
    const-string p1, "resultCode"

    invoke-virtual {v1, p1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result p1

    .line 4
    const-string v2, "result"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-nez p1, :cond_4

    .line 5
    const-string p1, "pagination"

    invoke-virtual {v1, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-class v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    invoke-static {p1, v1}, Lcom/auraudio/music/tools/AliJsonUtil;->getObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 6
    const-string v1, "track"

    iget-object v3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$24;->val$searchType:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v3, 0x1

    if-eqz v1, :cond_0

    .line 7
    const-class v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SearchSonyAudioInfoBean;

    invoke-static {v2, v0}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$24;->val$listListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

    invoke-interface {v1, v0, p1, v3}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V

    goto :goto_2

    :catch_0
    move-exception p1

    goto :goto_1

    .line 9
    :cond_0
    const-string v1, "album"

    iget-object v4, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$24;->val$searchType:Ljava/lang/String;

    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 10
    const-class v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;

    invoke-static {v2, v0}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$24;->val$listListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

    invoke-interface {v1, v0, p1, v3}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V

    goto :goto_2

    .line 12
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$24;->val$searchType:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    .line 13
    new-instance v1, Lorg/json/JSONArray;

    invoke-direct {v1, v2}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 14
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    const/4 v4, 0x0

    .line 15
    :goto_0
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    move-result v5

    if-ge v4, v5, :cond_2

    .line 16
    invoke-virtual {v1, v4}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v5

    .line 17
    invoke-virtual {v5, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-interface {v2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    .line 18
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$24;->val$listListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

    invoke-interface {v0, v2, p1, v3}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V

    goto :goto_2

    .line 19
    :cond_3
    const-string v0, "playlist"

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$24;->val$searchType:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    .line 20
    const-class v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistInfoBean;

    invoke-static {v2, v0}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    move-result-object v0

    .line 21
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$24;->val$listListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

    invoke-interface {v1, v0, p1, v3}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V

    goto :goto_2

    .line 22
    :cond_4
    new-instance p1, Ljava/lang/Exception;

    invoke-direct {p1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$24;->val$listListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onFail(Ljava/lang/String;)V

    :cond_5
    :goto_2
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$24;->onSuccess(Lc6/b;)V

    return-void
.end method
