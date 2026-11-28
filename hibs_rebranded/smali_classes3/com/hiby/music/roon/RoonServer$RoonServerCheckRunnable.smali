.class Lcom/hiby/music/roon/RoonServer$RoonServerCheckRunnable;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/roon/RoonServer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "RoonServerCheckRunnable"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/roon/RoonServer;


# direct methods
.method private constructor <init>(Lcom/hiby/music/roon/RoonServer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/roon/RoonServer$RoonServerCheckRunnable;->this$0:Lcom/hiby/music/roon/RoonServer;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/hiby/music/roon/RoonServer;Lcom/hiby/music/roon/RoonServer$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/hiby/music/roon/RoonServer$RoonServerCheckRunnable;-><init>(Lcom/hiby/music/roon/RoonServer;)V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/RoonServer$RoonServerCheckRunnable;->this$0:Lcom/hiby/music/roon/RoonServer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/roon/RoonServer;->checkRoonServerJni()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/hiby/music/roon/RoonServer$RoonServerCheckRunnable;->this$0:Lcom/hiby/music/roon/RoonServer;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/hiby/music/roon/RoonServer;->access$1000(Lcom/hiby/music/roon/RoonServer;)Landroid/os/Handler;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-wide/16 v1, 0x7530

    .line 13
    .line 14
    invoke-virtual {v0, p0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method
