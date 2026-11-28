.class Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->startLoad()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Landroid/database/Cursor;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask$1;->this$1:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public accept(Landroid/database/Cursor;)V
    .locals 1
    .param p1    # Landroid/database/Cursor;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask$1;->this$1:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->isCancelled()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask$1;->this$1:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->onCancelled(Landroid/database/Cursor;)V

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask$1;->this$1:Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask;->onPostExecute(Landroid/database/Cursor;)V

    :goto_0
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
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
    check-cast p1, Landroid/database/Cursor;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader$LoadTask$1;->accept(Landroid/database/Cursor;)V

    return-void
.end method
