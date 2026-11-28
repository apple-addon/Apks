.class Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$2;
.super Ljava/util/TimerTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->startDiscovery()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$2;->this$1:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$2;->this$1:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->access$700(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
