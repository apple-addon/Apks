.class Lcom/auraudio/music/smartplayer/online/sony/SonyManager$12;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestAlbumCategoryList(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V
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

.field final synthetic val$RequestListListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

.field final synthetic val$categoryType:Ljava/lang/String;

.field final synthetic val$keyValue:Ljava/lang/String;

.field final synthetic val$value:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$12;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$12;->val$value:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$12;->val$categoryType:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$12;->val$RequestListListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$12;->val$keyValue:Ljava/lang/String;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$12;->val$RequestListListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onFail(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onSuccess(Lc6/b;)V
    .locals 4

    .line 2
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 3
    const-string p1, "resultCode"

    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result p1

    .line 4
    const-string v1, "result"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez p1, :cond_2

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$12;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$12;->val$value:Ljava/lang/String;

    invoke-static {p1, v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->access$500(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_0

    return-void

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$12;->val$categoryType:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz p1, :cond_1

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$12;->val$RequestListListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

    const-class v3, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;

    invoke-static {v0, v3}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    move-result-object v3

    invoke-interface {p1, v3, v2, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    .line 8
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$12;->val$RequestListListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

    invoke-interface {p1, v0, v2, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V

    .line 9
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$12;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->access$000(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    move-result-object p1

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$12;->val$keyValue:Ljava/lang/String;

    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_2

    .line 10
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->access$100()Lorg/apache/log4j/Logger;

    move-result-object p1

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "requestAlbumCategoryList: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 11
    new-instance p1, Ljava/lang/Exception;

    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$12;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->access$000(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$12;->val$keyValue:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->remove(Ljava/lang/String;)Z

    .line 13
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$12;->val$RequestListListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onFail(Ljava/lang/String;)V

    :goto_2
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$12;->onSuccess(Lc6/b;)V

    return-void
.end method
