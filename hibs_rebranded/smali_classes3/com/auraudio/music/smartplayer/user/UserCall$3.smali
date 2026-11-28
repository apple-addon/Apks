.class Lcom/auraudio/music/smartplayer/user/UserCall$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/user/UserCall;->call(ZLcom/auraudio/music/smartplayer/user/Callback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/user/UserCall;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/user/Callback;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/user/UserCall;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserCall$3;->this$0:Lcom/auraudio/music/smartplayer/user/UserCall;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/user/UserCall$3;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/UserCall$3;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
