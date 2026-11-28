.class Lcom/auraudio/music/media/api/service/MediaService$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/media/api/service/MediaService;->loadAlbumCover(JLcom/auraudio/music/media/api/service/MediaService$OnLoadCover;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
        ">;"
    }
.end annotation


# instance fields
.field D:Loa/c;

.field final synthetic this$0:Lcom/auraudio/music/media/api/service/MediaService;

.field final synthetic val$loadCover:Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/media/api/service/MediaService;Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/api/service/MediaService$6;->this$0:Lcom/auraudio/music/media/api/service/MediaService;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/media/api/service/MediaService$6;->val$loadCover:Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;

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
    iget-object v0, p0, Lcom/auraudio/music/media/api/service/MediaService$6;->D:Loa/c;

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
    iget-object v0, p0, Lcom/auraudio/music/media/api/service/MediaService$6;->D:Loa/c;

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
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/media/api/service/MediaService$6;->D:Loa/c;

    .line 2
    .line 3
    invoke-interface {p1}, Loa/c;->isDisposed()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/media/api/service/MediaService$6;->D:Loa/c;

    .line 10
    .line 11
    invoke-interface {p1}, Loa/c;->dispose()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onNext(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
    .locals 2

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "###onNext musicinfo:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/media/api/service/MediaService$6;->val$loadCover:Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;

    iget-object v1, p0, Lcom/auraudio/music/media/api/service/MediaService$6;->this$0:Lcom/auraudio/music/media/api/service/MediaService;

    invoke-virtual {v1, p1}, Lcom/auraudio/music/media/api/service/MediaService;->loadCover(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Ljava/io/InputStream;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;->onSuccess(Ljava/io/InputStream;)V

    goto :goto_0

    .line 4
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/media/api/service/MediaService$6;->val$loadCover:Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;

    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f08048f

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/auraudio/music/media/api/service/MediaService$OnLoadCover;->onSuccess(Ljava/io/InputStream;)V

    :goto_0
    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/media/api/service/MediaService$6;->onNext(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/api/service/MediaService$6;->D:Loa/c;

    .line 2
    .line 3
    return-void
.end method
