.class public final synthetic Lcom/auraudio/music/media/api/protocol/core/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker$ReceiveCallback;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/media/api/protocol/core/BtServerManager;

.field public final synthetic b:Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/media/api/protocol/core/BtServerManager;Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/c;->a:Lcom/auraudio/music/media/api/protocol/core/BtServerManager;

    iput-object p2, p0, Lcom/auraudio/music/media/api/protocol/core/c;->b:Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;

    return-void
.end method


# virtual methods
.method public final onReceive(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/c;->a:Lcom/auraudio/music/media/api/protocol/core/BtServerManager;

    iget-object v1, p0, Lcom/auraudio/music/media/api/protocol/core/c;->b:Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager;->b(Lcom/auraudio/music/media/api/protocol/core/BtServerManager;Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)V

    return-void
.end method
