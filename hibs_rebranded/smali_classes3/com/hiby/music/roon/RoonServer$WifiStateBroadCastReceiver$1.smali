.class Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;


# direct methods
.method public constructor <init>(Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver$1;->this$1:Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver$1;->this$1:Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;->this$0:Lcom/hiby/music/roon/RoonServer;

    .line 4
    .line 5
    iget-object v1, v0, Lcom/hiby/music/roon/RoonServer;->JSonSring:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0, v1}, Lcom/hiby/music/roon/RoonServer;->access$900(Lcom/hiby/music/roon/RoonServer;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
