.class Lcom/auraudio/music/media/dlna/DlnaManager$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ServiceConnection;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/media/dlna/DlnaManager;->startDmc(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/media/dlna/DlnaManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/media/dlna/DlnaManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/dlna/DlnaManager$2;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onBindingDied(Landroid/content/ComponentName;)V
    .locals 2

    .line 1
    const-string v0, "neal_log"

    .line 2
    .line 3
    const-string v1, "DMS Service onBindingDied"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-super {p0, p1}, Landroid/content/ServiceConnection;->onBindingDied(Landroid/content/ComponentName;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/media/dlna/DlnaManager$2;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$900(Lcom/auraudio/music/media/dlna/DlnaManager;)Landroid/content/ServiceConnection;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager$2;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$900(Lcom/auraudio/music/media/dlna/DlnaManager;)Landroid/content/ServiceConnection;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p1, v0}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/auraudio/music/media/dlna/DlnaManager$2;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-static {p1, v0}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$902(Lcom/auraudio/music/media/dlna/DlnaManager;Landroid/content/ServiceConnection;)Landroid/content/ServiceConnection;

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public onNullBinding(Landroid/content/ComponentName;)V
    .locals 2

    .line 1
    const-string v0, "neal_log"

    .line 2
    .line 3
    const-string v1, "DMS Service onNullBinding"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-super {p0, p1}, Landroid/content/ServiceConnection;->onNullBinding(Landroid/content/ComponentName;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/media/dlna/DlnaManager$2;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$900(Lcom/auraudio/music/media/dlna/DlnaManager;)Landroid/content/ServiceConnection;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager$2;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$900(Lcom/auraudio/music/media/dlna/DlnaManager;)Landroid/content/ServiceConnection;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p1, v0}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/auraudio/music/media/dlna/DlnaManager$2;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-static {p1, v0}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$902(Lcom/auraudio/music/media/dlna/DlnaManager;Landroid/content/ServiceConnection;)Landroid/content/ServiceConnection;

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 1

    .line 1
    const-string p1, "TAG"

    .line 2
    .line 3
    const-string v0, "DMC Service connected"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/media/dlna/DlnaManager$2;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 9
    .line 10
    invoke-static {p1}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$700(Lcom/auraudio/music/media/dlna/DlnaManager;)Lcom/hiby/dlna/dlnaserver/IDMCService;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/media/dlna/DlnaManager$2;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 17
    .line 18
    invoke-static {p2}, Lcom/hiby/dlna/dlnaserver/IDMCService$Stub;->asInterface(Landroid/os/IBinder;)Lcom/hiby/dlna/dlnaserver/IDMCService;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-static {p1, p2}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$702(Lcom/auraudio/music/media/dlna/DlnaManager;Lcom/hiby/dlna/dlnaserver/IDMCService;)Lcom/hiby/dlna/dlnaserver/IDMCService;

    .line 23
    .line 24
    .line 25
    :cond_0
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/media/dlna/DlnaManager$2;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$700(Lcom/auraudio/music/media/dlna/DlnaManager;)Lcom/hiby/dlna/dlnaserver/IDMCService;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const/4 p2, 0x1

    .line 32
    invoke-interface {p1, p2}, Lcom/hiby/dlna/dlnaserver/IDMCService;->start_stop_DMC(Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catch_0
    move-exception p1

    .line 37
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 38
    .line 39
    .line 40
    :goto_0
    :try_start_1
    iget-object p1, p0, Lcom/auraudio/music/media/dlna/DlnaManager$2;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 41
    .line 42
    invoke-static {p1}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$700(Lcom/auraudio/music/media/dlna/DlnaManager;)Lcom/hiby/dlna/dlnaserver/IDMCService;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iget-object p2, p0, Lcom/auraudio/music/media/dlna/DlnaManager$2;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 47
    .line 48
    invoke-static {p2}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$800(Lcom/auraudio/music/media/dlna/DlnaManager;)Lcom/hiby/dlna/dlnaserver/IDMCCallback;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-interface {p1, p2}, Lcom/hiby/dlna/dlnaserver/IDMCService;->addDMCCallback(Lcom/hiby/dlna/dlnaserver/IDMCCallback;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :catch_1
    move-exception p1

    .line 57
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 58
    .line 59
    .line 60
    :goto_1
    return-void
.end method

.method public onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 1

    .line 1
    const-string p1, "TAG"

    .line 2
    .line 3
    const-string v0, "DMS Service disconnected"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/media/dlna/DlnaManager$2;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 9
    .line 10
    invoke-static {p1}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$700(Lcom/auraudio/music/media/dlna/DlnaManager;)Lcom/hiby/dlna/dlnaserver/IDMCService;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager$2;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$800(Lcom/auraudio/music/media/dlna/DlnaManager;)Lcom/hiby/dlna/dlnaserver/IDMCCallback;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {p1, v0}, Lcom/hiby/dlna/dlnaserver/IDMCService;->removeDMCCallback(Lcom/hiby/dlna/dlnaserver/IDMCCallback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception p1

    .line 25
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/media/dlna/DlnaManager$2;->this$0:Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-static {p1, v0}, Lcom/auraudio/music/media/dlna/DlnaManager;->access$702(Lcom/auraudio/music/media/dlna/DlnaManager;Lcom/hiby/dlna/dlnaserver/IDMCService;)Lcom/hiby/dlna/dlnaserver/IDMCService;

    .line 32
    .line 33
    .line 34
    return-void
.end method
