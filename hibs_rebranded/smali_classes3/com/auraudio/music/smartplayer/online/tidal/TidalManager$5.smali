.class Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getSubscriptionType(Lc6/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/a<",
        "Lc6/e$a;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

.field final synthetic val$callback:Lc6/a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Lc6/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$5;->this$0:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$5;->val$callback:Lc6/a;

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
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$5;->val$callback:Lc6/a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSuccess(Lc6/e$a;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$5;->val$callback:Lc6/a;

    invoke-virtual {p1}, Lc6/e$a;->d()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    goto :goto_0

    .line 3
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$5;->val$callback:Lc6/a;

    new-instance v0, Ljava/lang/Exception;

    const-string v1, "Subscription in null"

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, v0}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 4
    check-cast p1, Lc6/e$a;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$5;->onSuccess(Lc6/e$a;)V

    return-void
.end method
