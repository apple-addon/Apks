.class Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/SmartPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "GetMetaInfoAsyncTask"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask<",
        "Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;",
        "Ljava/lang/Void;",
        "Ljava/util/List<",
        "Lcom/hiby/music/sdk/MediaInfo;",
        ">;>;"
    }
.end annotation


# instance fields
.field handle:Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/SmartPlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;->doInBackground([Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public varargs doInBackground([Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;",
            ")",
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/MediaInfo;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 2
    aget-object p1, p1, v0

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;->handle:Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;

    .line 3
    iput-object p0, p1, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->task:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;

    .line 4
    invoke-virtual {p0}, Landroid/os/AsyncTask;->isCancelled()Z

    move-result p1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;->handle:Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;

    sget-object v1, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;->STATE_CANCELLED:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;

    iput-object v1, p1, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->mState:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;

    return-object v0

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;->handle:Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;

    sget-object v1, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;->STATE_PROCESSING:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;

    iput-object v1, p1, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->mState:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;

    .line 7
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->mUri:Ljava/lang/String;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 8
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "iso"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    move-result-object p1

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;->handle:Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;

    iget-object v1, v1, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->mUri:Ljava/lang/String;

    invoke-interface {p1, v1}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    goto :goto_0

    .line 10
    :cond_1
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    move-result-object v1

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;->handle:Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;

    iget-object v2, v2, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->mUri:Ljava/lang/String;

    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 12
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    :cond_2
    :goto_0
    invoke-virtual {p0}, Landroid/os/AsyncTask;->isCancelled()Z

    move-result v1

    if-eqz v1, :cond_3

    .line 14
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;->handle:Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;

    sget-object v1, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;->STATE_CANCELLED:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;

    iput-object v1, p1, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->mState:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;

    return-object v0

    :cond_3
    return-object p1
.end method

.method public bridge synthetic onCancelled(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;->onCancelled(Ljava/util/List;)V

    return-void
.end method

.method public onCancelled(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/MediaInfo;",
            ">;)V"
        }
    .end annotation

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;->handle:Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;

    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;->STATE_CANCELLED:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;

    iput-object v0, p1, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->mState:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;

    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->getCallback()Lcom/auraudio/music/smartplayer/GetMetaInfoHandle$GetMetaInfoCallback;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;->handle:Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->mUri:Ljava/lang/String;

    const/4 v1, -0x1

    invoke-interface {p1, v0, v1}, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle$GetMetaInfoCallback;->onErr(Ljava/lang/String;I)V

    return-void
.end method

.method public bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;->onPostExecute(Ljava/util/List;)V

    return-void
.end method

.method public onPostExecute(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/MediaInfo;",
            ">;)V"
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;->handle:Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;

    sget-object v1, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;->STATE_COMPLETE:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;

    iput-object v1, v0, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->mState:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;

    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->getCallback()Lcom/auraudio/music/smartplayer/GetMetaInfoHandle$GetMetaInfoCallback;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;->handle:Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;

    iget-object v1, v1, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->mUri:Ljava/lang/String;

    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle$GetMetaInfoCallback;->onComplete(Ljava/lang/String;Ljava/util/List;)V

    goto :goto_0

    .line 4
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;->handle:Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;

    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;->STATE_COMPLETE:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;

    iput-object v0, p1, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->mState:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->getCallback()Lcom/auraudio/music/smartplayer/GetMetaInfoHandle$GetMetaInfoCallback;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;->handle:Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;->mUri:Ljava/lang/String;

    const/4 v1, -0x2

    invoke-interface {p1, v0, v1}, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle$GetMetaInfoCallback;->onErr(Ljava/lang/String;I)V

    :goto_0
    return-void
.end method
