.class Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;->doAsync()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/o<",
        "Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;",
        "Ljava/lang/Long;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public apply(Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;)Ljava/lang/Long;
    .locals 2
    .param p1    # Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v0

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDelete;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->deleteAlbum(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDelete;)J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult$2;->apply(Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;)Ljava/lang/Long;

    move-result-object p1

    return-object p1
.end method
