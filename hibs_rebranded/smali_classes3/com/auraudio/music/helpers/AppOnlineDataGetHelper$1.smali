.class Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->getAppDataFromURL(Lc6/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "Lcom/google/gson/JsonObject;",
        ">;"
    }
.end annotation


# instance fields
.field disposable:Loa/c;

.field final synthetic this$0:Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

.field final synthetic val$callback:Lc6/a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;Lc6/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$1;->this$0:Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$1;->val$callback:Lc6/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$1;->disposable:Loa/c;

    .line 2
    .line 3
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$1;->disposable:Loa/c;

    .line 10
    .line 11
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$1;->val$callback:Lc6/a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$1;->disposable:Loa/c;

    .line 7
    .line 8
    invoke-interface {p1}, Loa/c;->isDisposed()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$1;->disposable:Loa/c;

    .line 15
    .line 16
    invoke-interface {p1}, Loa/c;->dispose()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public onNext(Lcom/google/gson/JsonObject;)V
    .locals 13
    .param p1    # Lcom/google/gson/JsonObject;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "onNext: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/google/gson/JsonElement;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "AppOnlineDataGetHelper"

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 3
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lcom/google/gson/JsonElement;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 4
    new-instance p1, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppDataResponse;

    iget-object v1, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$1;->this$0:Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    invoke-direct {p1, v1}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppDataResponse;-><init>(Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;)V

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 6
    const-string v2, "code"

    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v2

    .line 7
    invoke-virtual {p1, v2}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppDataResponse;->setResultCode(I)V

    .line 8
    const-string v2, "result"

    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v0

    const/4 v2, 0x0

    .line 9
    :goto_0
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    move-result v3

    if-ge v2, v3, :cond_0

    .line 10
    invoke-virtual {v0, v2}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v3

    .line 11
    const-string v4, "ossUrl"

    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 12
    const-string v4, "name"

    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 13
    const-string v4, "packageName"

    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    .line 14
    const-string v4, "iconUrl"

    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    .line 15
    const-string v4, "md5"

    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    .line 16
    const-string v4, "packageSize"

    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v4

    .line 17
    const-string v5, "versionNumber"

    invoke-virtual {v3, v5}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v12

    .line 18
    new-instance v3, Lcom/auraudio/music/tools/AppOnlineInfo;

    int-to-float v11, v4

    move-object v5, v3

    invoke-direct/range {v5 .. v12}, Lcom/auraudio/music/tools/AppOnlineInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FI)V

    .line 19
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    .line 20
    :cond_0
    invoke-virtual {p1, v1}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppDataResponse;->setResult(Ljava/util/ArrayList;)V

    .line 21
    iget-object v0, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$1;->val$callback:Lc6/a;

    invoke-interface {v0, p1}, Lc6/a;->onSuccess(Ljava/lang/Object;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    .line 22
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_2
    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/google/gson/JsonObject;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$1;->onNext(Lcom/google/gson/JsonObject;)V

    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 0
    .param p1    # Loa/c;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$1;->disposable:Loa/c;

    .line 2
    .line 3
    return-void
.end method
