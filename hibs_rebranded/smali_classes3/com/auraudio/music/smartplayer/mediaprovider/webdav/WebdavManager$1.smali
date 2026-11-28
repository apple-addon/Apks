.class Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb7/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->init(Lc7/n;Lb7/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;

.field final synthetic val$onActionListener:Lb7/b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;Lb7/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$1;->val$onActionListener:Lb7/b;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onDelete(Le7/a;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$1;->val$onActionListener:Lb7/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lb7/b;->onDelete(Le7/a;Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public onError(Le7/a;Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$1;->val$onActionListener:Lb7/b;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2}, Lb7/b;->onError(Le7/a;Ljava/lang/Throwable;)V

    :cond_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$1;->val$onActionListener:Lb7/b;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lb7/b;->onError(Ljava/lang/Throwable;)V

    :cond_0
    return-void
.end method

.method public onListFiles(Le7/a;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Le7/a;",
            "Ljava/util/List<",
            "Le7/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$1;->val$onActionListener:Lb7/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lb7/b;->onListFiles(Le7/a;Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public onRequestEnd(Le7/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$1;->val$onActionListener:Lb7/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lb7/b;->onRequestEnd(Le7/a;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public onRequestStart(Le7/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$1;->val$onActionListener:Lb7/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lb7/b;->onRequestStart(Le7/a;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public onUpload(Le7/a;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$1;->val$onActionListener:Lb7/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lb7/b;->onUpload(Le7/a;Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
