.class Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/o$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->onSuccess(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LG2/o$b<",
        "Lorg/json/JSONObject;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2$1;->this$1:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic onResponse(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lorg/json/JSONObject;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2$1;->onResponse(Lorg/json/JSONObject;)V

    return-void
.end method

.method public onResponse(Lorg/json/JSONObject;)V
    .locals 3

    .line 2
    :try_start_0
    const-string v0, "url"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2$1;->this$1:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->val$dataListener:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;->onSuccess(Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2$1;->this$1:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->this$0:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->access$100(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2$1;->this$1:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;

    iget-object v1, v1, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->val$key:Ljava/lang/String;

    const/16 v2, 0x708

    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Ljava/lang/String;I)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2$1;->this$1:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->val$dataListener:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;->onFail(Ljava/lang/Throwable;)V

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2$1;->this$1:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->this$0:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->access$100(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;)Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2$1;->this$1:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->val$key:Ljava/lang/String;

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->remove(Ljava/lang/String;)Z

    :goto_0
    return-void
.end method
