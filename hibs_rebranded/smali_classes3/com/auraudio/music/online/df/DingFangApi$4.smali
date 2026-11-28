.class Lcom/auraudio/music/online/df/DingFangApi$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/o$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/online/df/DingFangApi;->requestArtistGroup(Lcom/auraudio/music/online/e;)V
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
.field final synthetic val$callback:Lcom/auraudio/music/online/e;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/online/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/DingFangApi$4;->val$callback:Lcom/auraudio/music/online/e;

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

    invoke-virtual {p0, p1}, Lcom/auraudio/music/online/df/DingFangApi$4;->onResponse(Lorg/json/JSONObject;)V

    return-void
.end method

.method public onResponse(Lorg/json/JSONObject;)V
    .locals 2

    .line 2
    invoke-static {p1}, Lcom/auraudio/music/online/df/DingFangApi;->access$100(Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "resultList"

    invoke-static {v0, v1}, Lcom/auraudio/music/online/df/DingFangApi;->access$300(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 3
    :try_start_0
    new-instance v1, Lorg/json/JSONArray;

    invoke-direct {v1, v0}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 4
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    const/4 v1, 0x0

    .line 5
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/online/df/DingFangApi$4;->val$callback:Lcom/auraudio/music/online/e;

    invoke-static {p1}, Lcom/auraudio/music/online/df/DingFangApi;->access$000(Lorg/json/JSONObject;)I

    move-result p1

    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/online/e;->onResult(ILjava/lang/Object;)V

    return-void
.end method
