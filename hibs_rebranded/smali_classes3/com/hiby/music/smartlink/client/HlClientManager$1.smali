.class Lcom/hiby/music/smartlink/client/HlClientManager$1;
.super Ljava/util/TimerTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/smartlink/client/HlClientManager;->closeConnection()I
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/smartlink/client/HlClientManager;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/client/HlClientManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager$1;->this$0:Lcom/hiby/music/smartlink/client/HlClientManager;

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
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager$1;->this$0:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/hiby/music/smartlink/client/HlClientManager;->mConnectState:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 4
    .line 5
    sget-object v2, Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;->Disconnecting:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 6
    .line 7
    if-ne v1, v2, :cond_0

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/HlClientManager;->close(I)I

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method
