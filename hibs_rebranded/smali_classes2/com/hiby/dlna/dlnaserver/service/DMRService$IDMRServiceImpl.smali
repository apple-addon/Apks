.class Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;
.super Lcom/hiby/dlna/dlnaserver/IDMRService$Stub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/dlna/dlnaserver/service/DMRService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "IDMRServiceImpl"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;


# direct methods
.method private constructor <init>(Lcom/hiby/dlna/dlnaserver/service/DMRService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    invoke-direct {p0}, Lcom/hiby/dlna/dlnaserver/IDMRService$Stub;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/hiby/dlna/dlnaserver/service/DMRService;Lcom/hiby/dlna/dlnaserver/service/DMRService$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;-><init>(Lcom/hiby/dlna/dlnaserver/service/DMRService;)V

    return-void
.end method


# virtual methods
.method public addDMRCallback(Lcom/hiby/dlna/dlnaserver/IDMRCallback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 4
    .line 5
    iput-object p1, v0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->outDMRCallback:Lcom/hiby/dlna/dlnaserver/IDMRCallback;

    .line 6
    .line 7
    :cond_0
    return-void
.end method

.method public getRenderFriendlyName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$000(Lcom/hiby/dlna/dlnaserver/service/DMRService;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public removeDMRCallback(Lcom/hiby/dlna/dlnaserver/IDMRCallback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-object v0, p1, Lcom/hiby/dlna/dlnaserver/service/DMRService;->outDMRCallback:Lcom/hiby/dlna/dlnaserver/IDMRCallback;

    .line 5
    .line 6
    return-void
.end method

.method public sendBroadcast(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$800(Lcom/hiby/dlna/dlnaserver/service/DMRService;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setAutoStartup(Z)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$700(Lcom/hiby/dlna/dlnaserver/service/DMRService;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$702(Lcom/hiby/dlna/dlnaserver/service/DMRService;Z)Z

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const-string v1, "DlnaServer"

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    :goto_0
    if-eqz v0, :cond_1

    .line 33
    .line 34
    const-string v1, "DMRAutoStart"

    .line 35
    .line 36
    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 37
    .line 38
    .line 39
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 40
    .line 41
    .line 42
    :cond_1
    return p1
.end method

.method public setRenderFriendlyName(Ljava/lang/String;Z)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, -0x1

    .line 4
    return p1

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$000(Lcom/hiby/dlna/dlnaserver/service/DMRService;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    return v1

    .line 19
    :cond_1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 20
    .line 21
    invoke-static {v0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$002(Lcom/hiby/dlna/dlnaserver/service/DMRService;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-eqz p1, :cond_2

    .line 31
    .line 32
    const-string v0, "DlnaServer"

    .line 33
    .line 34
    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 43
    .line 44
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$000(Lcom/hiby/dlna/dlnaserver/service/DMRService;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const-string v2, "DMR Friendly Name"

    .line 49
    .line 50
    invoke-interface {p1, v2, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 51
    .line 52
    .line 53
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 54
    .line 55
    .line 56
    :cond_2
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 57
    .line 58
    invoke-static {p1}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$000(Lcom/hiby/dlna/dlnaserver/service/DMRService;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-static {p1, v0}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$100(Lcom/hiby/dlna/dlnaserver/service/DMRService;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    if-eqz p2, :cond_3

    .line 66
    .line 67
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 68
    .line 69
    invoke-static {p1, v1}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$200(Lcom/hiby/dlna/dlnaserver/service/DMRService;Z)I

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 73
    .line 74
    const/4 p2, 0x1

    .line 75
    invoke-static {p1, p2}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$200(Lcom/hiby/dlna/dlnaserver/service/DMRService;Z)I

    .line 76
    .line 77
    .line 78
    :cond_3
    return v1
.end method

.method public setRenderStatus(Lcom/hiby/dlna/dlnaserver/RenderStatus;)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$300(Lcom/hiby/dlna/dlnaserver/service/DMRService;Lcom/hiby/dlna/dlnaserver/RenderStatus;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return p1
.end method

.method public start_stop_DMR(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$200(Lcom/hiby/dlna/dlnaserver/service/DMRService;Z)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$000(Lcom/hiby/dlna/dlnaserver/service/DMRService;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$000(Lcom/hiby/dlna/dlnaserver/service/DMRService;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {v0, v1}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$100(Lcom/hiby/dlna/dlnaserver/service/DMRService;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    if-nez p1, :cond_1

    .line 30
    .line 31
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 32
    .line 33
    invoke-static {v1}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$400(Lcom/hiby/dlna/dlnaserver/service/DMRService;)Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 40
    .line 41
    invoke-static {v1}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$400(Lcom/hiby/dlna/dlnaserver/service/DMRService;)Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-static {v1, v2, p1}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$500(Lcom/hiby/dlna/dlnaserver/service/DMRService;Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRObserver;Z)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 49
    .line 50
    invoke-static {p1, v0}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$402(Lcom/hiby/dlna/dlnaserver/service/DMRService;Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;)Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    if-eqz p1, :cond_2

    .line 55
    .line 56
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 57
    .line 58
    invoke-static {p1}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$400(Lcom/hiby/dlna/dlnaserver/service/DMRService;)Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    if-nez p1, :cond_2

    .line 63
    .line 64
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 65
    .line 66
    new-instance v1, Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;

    .line 67
    .line 68
    invoke-direct {v1, p1, v0}, Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;-><init>(Lcom/hiby/dlna/dlnaserver/service/DMRService;Lcom/hiby/dlna/dlnaserver/service/DMRService$1;)V

    .line 69
    .line 70
    .line 71
    invoke-static {p1, v1}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$402(Lcom/hiby/dlna/dlnaserver/service/DMRService;Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;)Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;

    .line 72
    .line 73
    .line 74
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 75
    .line 76
    invoke-static {p1}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$400(Lcom/hiby/dlna/dlnaserver/service/DMRService;)Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    const/4 v1, 0x1

    .line 81
    invoke-static {p1, v0, v1}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->access$500(Lcom/hiby/dlna/dlnaserver/service/DMRService;Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRObserver;Z)V

    .line 82
    .line 83
    .line 84
    :cond_2
    :goto_0
    return-void
.end method
