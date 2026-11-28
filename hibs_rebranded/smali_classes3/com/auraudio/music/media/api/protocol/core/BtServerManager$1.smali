.class Lcom/auraudio/music/media/api/protocol/core/BtServerManager$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$SerialOpenCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/media/api/protocol/core/BtServerManager;->doAcceptClient(Lcom/auraudio/music/media/api/protocol/core/BtServerManager$OnClientAcceptListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/media/api/protocol/core/BtServerManager;

.field final synthetic val$clientId:I

.field final synthetic val$onClientAcceptListener:Lcom/auraudio/music/media/api/protocol/core/BtServerManager$OnClientAcceptListener;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/media/api/protocol/core/BtServerManager;Lcom/auraudio/music/media/api/protocol/core/BtServerManager$OnClientAcceptListener;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$1;->this$0:Lcom/auraudio/music/media/api/protocol/core/BtServerManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$1;->val$onClientAcceptListener:Lcom/auraudio/music/media/api/protocol/core/BtServerManager$OnClientAcceptListener;

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$1;->val$clientId:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onFailure(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onSuccess()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$1;->val$onClientAcceptListener:Lcom/auraudio/music/media/api/protocol/core/BtServerManager$OnClientAcceptListener;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$1;->val$clientId:I

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$OnClientAcceptListener;->onClientAccept(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
