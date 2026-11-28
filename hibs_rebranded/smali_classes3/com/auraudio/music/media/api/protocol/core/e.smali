.class public final synthetic Lcom/auraudio/music/media/api/protocol/core/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/media/api/protocol/core/command/send/SendData$IsMyResponse;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/e;->a:Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;

    return-void
.end method


# virtual methods
.method public final isMyResponse(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/e;->a:Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;

    invoke-static {v0, p1}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;->d(Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)Z

    move-result p1

    return p1
.end method
