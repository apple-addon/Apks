.class Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsJSONObject(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;)V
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
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

.field final synthetic val$result:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$8;->this$0:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$8;->val$result:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic onResult(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$8;->onResult(Ljava/lang/String;)V

    return-void
.end method

.method public onResult(Ljava/lang/String;)V
    .locals 1

    .line 2
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$8;->val$result:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;

    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;->onResult(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 4
    :catch_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$8;->val$result:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;->onResult(Ljava/lang/Object;)V

    :goto_0
    return-void
.end method
