.class Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->getHiFiPlayUrl(Ljava/lang/String;ZLcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;)V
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
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

.field final synthetic val$dataListener:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;

.field final synthetic val$isFlacUrl:Z

.field final synthetic val$key:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;ZLjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->this$0:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->val$dataListener:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->val$isFlacUrl:Z

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->val$key:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->val$dataListener:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;->onFail(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->onSuccess(Ljava/lang/String;)V

    return-void
.end method

.method public onSuccess(Ljava/lang/String;)V
    .locals 9

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->val$dataListener:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->val$isFlacUrl:Z

    if-nez v0, :cond_2

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->this$0:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->access$000(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 5
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->val$dataListener:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;

    new-instance v0, Ljava/lang/Throwable;

    const-string v1, "RealUrl is null"

    invoke-direct {v0, v1}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;->onFail(Ljava/lang/Throwable;)V

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->this$0:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->access$100(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;)Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->val$key:Ljava/lang/String;

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->remove(Ljava/lang/String;)Z

    goto :goto_0

    .line 8
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->val$dataListener:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;->onSuccess(Ljava/lang/String;)V

    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->this$0:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->access$100(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->val$key:Ljava/lang/String;

    const/16 v2, 0x708

    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Ljava/lang/String;I)V

    goto :goto_0

    .line 10
    :cond_2
    new-instance v0, LH2/m;

    new-instance v7, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2$1;

    invoke-direct {v7, p0}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2$1;-><init>(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;)V

    new-instance v8, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2$2;

    invoke-direct {v8, p0}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2$2;-><init>(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;)V

    const/4 v4, 0x0

    const/4 v6, 0x0

    move-object v3, v0

    move-object v5, p1

    invoke-direct/range {v3 .. v8}, LH2/m;-><init>(ILjava/lang/String;Lorg/json/JSONObject;LG2/o$b;LG2/o$a;)V

    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getRequestQueue()LG2/n;

    move-result-object p1

    invoke-virtual {p1, v0}, LG2/n;->a(LG2/m;)LG2/m;

    :goto_0
    return-void
.end method
