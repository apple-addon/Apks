.class Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->getUserInfo(Ljava/lang/String;Lc6/a;)V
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


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Lc6/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$3;->this$0:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$3;->val$callback:Lc6/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$3;->this$0:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->access$000(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/16 v1, 0x191

    .line 12
    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getCache()Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$3;->this$0:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 20
    .line 21
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->access$100(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;)Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->clearLoginStatus(Landroid/content/Context;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$3;->val$callback:Lc6/a;

    .line 29
    .line 30
    invoke-interface {v0, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public onSuccess(Lc6/b;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$3;->val$callback:Lc6/a;

    invoke-interface {v0, p1}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$3;->onSuccess(Lc6/b;)V

    return-void
.end method
