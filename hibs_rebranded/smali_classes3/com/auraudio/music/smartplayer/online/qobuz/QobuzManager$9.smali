.class Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->getUserFavorites(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLc6/a;)V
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

.field final synthetic val$key:Ljava/lang/String;

.field final synthetic val$refresh:Z

.field final synthetic val$value:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;ZLjava/lang/String;Lc6/a;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$9;->this$0:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$9;->val$refresh:Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$9;->val$value:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$9;->val$callback:Lc6/a;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$9;->val$key:Ljava/lang/String;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$9;->val$callback:Lc6/a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$9;->this$0:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->access$100(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;)Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$9;->val$key:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->remove(Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onSuccess(Lc6/b;)V
    .locals 3

    .line 2
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$9;->val$refresh:Z

    if-nez v0, :cond_0

    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$9;->val$value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$9;->val$callback:Lc6/a;

    invoke-interface {v0, p1}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$9;->this$0:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->access$100(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$9;->val$key:Ljava/lang/String;

    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    move-result-object p1

    const/16 v2, 0x5460

    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$9;->onSuccess(Lc6/b;)V

    return-void
.end method
