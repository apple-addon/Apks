.class Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;->onSuccess(Lc6/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/a<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$2:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1$1;->this$2:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1$1;->this$2:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;->this$1:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;->val$callback:Lc6/a;

    .line 6
    .line 7
    invoke-interface {v0, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1$1;->onSuccess(Ljava/lang/String;)V

    return-void
.end method

.method public onSuccess(Ljava/lang/String;)V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1$1;->this$2:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;->this$1:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;

    iget-object v1, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;->this$0:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    iget-object v2, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;->val$playlistId:Ljava/lang/String;

    iget-object v3, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;->val$itemId:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;->val$callback:Lc6/a;

    invoke-static {v1, v2, v3, p1, v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->access$300(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;Ljava/lang/String;Lc6/a;)V

    return-void
.end method
