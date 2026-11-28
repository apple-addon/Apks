.class public Lcom/auraudio/music/broadcast/ShutdownBroadCastReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# instance fields
.field public a:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "ShutDowmBroadCastReceiver"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/broadcast/ShutdownBroadCastReceiver;->a:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string p2, "android.intent.action.ACTION_SHUTDOWN"

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/PlayerStateRecorder;->record()V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/broadcast/ShutdownBroadCastReceiver;->a:Ljava/lang/String;

    .line 17
    .line 18
    const-string p2, "\u68c0\u6d4b\u5230\u5173\u673a\u5e7f\u64ad"

    .line 19
    .line 20
    invoke-static {p1, p2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method
