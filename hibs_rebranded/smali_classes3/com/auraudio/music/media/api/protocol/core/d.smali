.class public final synthetic Lcom/auraudio/music/media/api/protocol/core/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/media/api/protocol/core/BtServerManager;

.field public final synthetic b:Lcom/auraudio/music/media/api/protocol/core/BtServerManager$OnClientAcceptListener;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/media/api/protocol/core/BtServerManager;Lcom/auraudio/music/media/api/protocol/core/BtServerManager$OnClientAcceptListener;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/d;->a:Lcom/auraudio/music/media/api/protocol/core/BtServerManager;

    iput-object p2, p0, Lcom/auraudio/music/media/api/protocol/core/d;->b:Lcom/auraudio/music/media/api/protocol/core/BtServerManager$OnClientAcceptListener;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/d;->a:Lcom/auraudio/music/media/api/protocol/core/BtServerManager;

    iget-object v1, p0, Lcom/auraudio/music/media/api/protocol/core/d;->b:Lcom/auraudio/music/media/api/protocol/core/BtServerManager$OnClientAcceptListener;

    invoke-static {v0, v1}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager;->a(Lcom/auraudio/music/media/api/protocol/core/BtServerManager;Lcom/auraudio/music/media/api/protocol/core/BtServerManager$OnClientAcceptListener;)V

    return-void
.end method
