.class Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$15;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->createPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;Lc6/a;)V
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
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

.field final synthetic val$callback:Lc6/a;

.field final synthetic val$name:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Ljava/lang/String;Lc6/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$15;->this$0:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$15;->val$name:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$15;->val$callback:Lc6/a;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$15;->val$callback:Lc6/a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSuccess(Lc6/b;)V
    .locals 4

    .line 2
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    move-result-object p1

    const-class v0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;

    invoke-static {p1, v0}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/online/onlinesource/b;

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$15;->this$0:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->access$300(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;)Lcom/auraudio/music/online/qobuz/QobuzProvider;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$15;->val$name:Ljava/lang/String;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$15;->this$0:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    invoke-static {v2, p1}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->access$200(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Lcom/auraudio/music/online/onlinesource/b;)Ljava/lang/String;

    move-result-object p1

    const-string v2, ""

    iget-object v3, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$15;->val$callback:Lc6/a;

    invoke-virtual {v0, v1, p1, v2, v3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->createPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$15;->onSuccess(Lc6/b;)V

    return-void
.end method
