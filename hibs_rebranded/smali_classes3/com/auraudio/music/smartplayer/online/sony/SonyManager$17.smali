.class Lcom/auraudio/music/smartplayer/online/sony/SonyManager$17;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestPlaylistList(Ljava/lang/String;IILcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V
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

.field final synthetic val$current:I

.field final synthetic val$readjsonObject:Lorg/json/JSONObject;

.field final synthetic val$requestListListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

.field final synthetic val$sub:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lorg/json/JSONObject;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$17;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$17;->val$readjsonObject:Lorg/json/JSONObject;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$17;->val$requestListListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$17;->val$sub:Ljava/lang/String;

    .line 8
    .line 9
    iput p5, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$17;->val$current:I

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
    .locals 0

    return-void
.end method

.method public onSuccess(Lc6/b;)V
    .locals 4

    .line 2
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 3
    const-string v1, "resultCode"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v1

    .line 4
    const-string v2, "result"

    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-nez v1, :cond_1

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$17;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$17;->val$readjsonObject:Lorg/json/JSONObject;

    invoke-static {p1, v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->access$200(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lorg/json/JSONObject;Lorg/json/JSONObject;)Z

    move-result p1

    if-eqz p1, :cond_0

    return-void

    .line 6
    :cond_0
    const-class p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistInfoBean;

    invoke-static {v2, p1}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    move-result-object p1

    .line 7
    const-string v1, "pagination"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-class v2, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    invoke-static {v1, v2}, Lcom/auraudio/music/tools/AliJsonUtil;->getObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 8
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$17;->val$requestListListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

    const/4 v3, 0x1

    invoke-interface {v2, p1, v1, v3}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V

    .line 9
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$17;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->access$000(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    move-result-object p1

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$17;->val$sub:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$17;->val$current:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Lorg/json/JSONObject;)V

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_0

    .line 10
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->access$100()Lorg/apache/log4j/Logger;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "requestPlaylistList: "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 11
    new-instance p1, Ljava/lang/Exception;

    invoke-direct {p1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 13
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$17;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->access$000(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$17;->val$sub:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$17;->val$current:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->remove(Ljava/lang/String;)Z

    .line 14
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$17;->val$requestListListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onFail(Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$17;->onSuccess(Lc6/b;)V

    return-void
.end method
