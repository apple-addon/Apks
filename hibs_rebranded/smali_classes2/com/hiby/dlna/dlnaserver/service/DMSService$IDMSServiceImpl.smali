.class Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;
.super Lcom/hiby/dlna/dlnaserver/IDMSService$Stub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/dlna/dlnaserver/service/DMSService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "IDMSServiceImpl"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;


# direct methods
.method private constructor <init>(Lcom/hiby/dlna/dlnaserver/service/DMSService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    invoke-direct {p0}, Lcom/hiby/dlna/dlnaserver/IDMSService$Stub;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/hiby/dlna/dlnaserver/service/DMSService;Lcom/hiby/dlna/dlnaserver/service/DMSService$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;-><init>(Lcom/hiby/dlna/dlnaserver/service/DMSService;)V

    return-void
.end method

.method private setShared(IZ)I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const-string v2, "DlnaServer"

    .line 11
    .line 12
    invoke-virtual {v0, v2, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    sget v2, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_AUDIO:I

    .line 23
    .line 24
    if-ne p1, v2, :cond_1

    .line 25
    .line 26
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 27
    .line 28
    invoke-static {p1, p2}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$202(Lcom/hiby/dlna/dlnaserver/service/DMSService;Z)Z

    .line 29
    .line 30
    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 34
    .line 35
    invoke-static {p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$200(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    const-string p2, "ShareAudio"

    .line 40
    .line 41
    invoke-interface {v0, p2, p1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    sget v2, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_VIDEO:I

    .line 46
    .line 47
    if-ne p1, v2, :cond_2

    .line 48
    .line 49
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 50
    .line 51
    invoke-static {p1, p2}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$002(Lcom/hiby/dlna/dlnaserver/service/DMSService;Z)Z

    .line 52
    .line 53
    .line 54
    if-eqz v0, :cond_3

    .line 55
    .line 56
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 57
    .line 58
    invoke-static {p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$000(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    const-string p2, "ShareVideo"

    .line 63
    .line 64
    invoke-interface {v0, p2, p1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    sget v2, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_IMAGE:I

    .line 69
    .line 70
    if-ne p1, v2, :cond_5

    .line 71
    .line 72
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 73
    .line 74
    invoke-static {p1, p2}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$302(Lcom/hiby/dlna/dlnaserver/service/DMSService;Z)Z

    .line 75
    .line 76
    .line 77
    if-eqz v0, :cond_3

    .line 78
    .line 79
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 80
    .line 81
    invoke-static {p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$300(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    const-string p2, "ShareImage"

    .line 86
    .line 87
    invoke-interface {v0, p2, p1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 88
    .line 89
    .line 90
    :cond_3
    :goto_1
    if-eqz v0, :cond_4

    .line 91
    .line 92
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 93
    .line 94
    .line 95
    :cond_4
    return v1

    .line 96
    :cond_5
    const/4 p1, -0x1

    .line 97
    return p1
.end method


# virtual methods
.method public addSharedContents(I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->setShared(IZ)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public getAutoStartup()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1800(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getServerFriendlyName()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1100(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getSharedType()I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$200(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget v0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_AUDIO:I

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 14
    .line 15
    invoke-static {v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$000(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    sget v1, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_VIDEO:I

    .line 22
    .line 23
    or-int/2addr v0, v1

    .line 24
    :cond_1
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 25
    .line 26
    invoke-static {v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$300(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    sget v1, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_IMAGE:I

    .line 33
    .line 34
    or-int/2addr v0, v1

    .line 35
    :cond_2
    return v0
.end method

.method public isStarted()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1700(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public removeSharedContents(I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->setShared(IZ)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public sendBroadcast(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1900(Lcom/hiby/dlna/dlnaserver/service/DMSService;I)V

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
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1800(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1802(Lcom/hiby/dlna/dlnaserver/service/DMSService;Z)Z

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, Lcom/hiby/dlna/dlnaserver/service/DMSService;->DMS_AUTOSTART_KEY:Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-static {v0, v1, v2}, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->putPreference(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 24
    .line 25
    .line 26
    return p1
.end method

.method public setServerFriendlyName(Ljava/lang/String;Z)I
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
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1100(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Ljava/lang/String;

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
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 20
    .line 21
    invoke-static {v0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1102(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1100(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const-string v2, "DMS Friendly Name"

    .line 37
    .line 38
    invoke-static {p1, v2, v0}, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->putPreference(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 42
    .line 43
    invoke-static {p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1100(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-static {p1, v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1200(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    if-eqz p2, :cond_2

    .line 51
    .line 52
    invoke-virtual {p0, v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->start_stop_DMS(Z)I

    .line 53
    .line 54
    .line 55
    const/4 p1, 0x1

    .line 56
    invoke-virtual {p0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->start_stop_DMS(Z)I

    .line 57
    .line 58
    .line 59
    :cond_2
    return v1
.end method

.method public setSharedType(I)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    sget v0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_VIDEO:I

    .line 2
    .line 3
    and-int v1, p1, v0

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-ne v1, v0, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    invoke-direct {p0, v0, v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->setShared(IZ)I

    .line 13
    .line 14
    .line 15
    sget v0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_AUDIO:I

    .line 16
    .line 17
    and-int v1, p1, v0

    .line 18
    .line 19
    if-ne v1, v0, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    const/4 v1, 0x0

    .line 24
    :goto_1
    invoke-direct {p0, v0, v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->setShared(IZ)I

    .line 25
    .line 26
    .line 27
    sget v0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_IMAGE:I

    .line 28
    .line 29
    and-int v1, p1, v0

    .line 30
    .line 31
    if-ne v1, v0, :cond_2

    .line 32
    .line 33
    const/4 v2, 0x1

    .line 34
    :cond_2
    invoke-direct {p0, v0, v2}, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->setShared(IZ)I

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 38
    .line 39
    invoke-static {v0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1000(Lcom/hiby/dlna/dlnaserver/service/DMSService;I)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public start_stop_DMS(Z)I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1300(Lcom/hiby/dlna/dlnaserver/service/DMSService;Z)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-ltz v0, :cond_3

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 12
    .line 13
    invoke-static {v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1100(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 20
    .line 21
    invoke-static {v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1100(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-static {v1, v2}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1200(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    if-nez p1, :cond_1

    .line 29
    .line 30
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 31
    .line 32
    invoke-static {v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1400(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 39
    .line 40
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1400(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-static {v0, v1, p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1500(Lcom/hiby/dlna/dlnaserver/service/DMSService;Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;Z)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 48
    .line 49
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1400(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->cleanup()V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    invoke-static {v0, v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1402(Lcom/hiby/dlna/dlnaserver/service/DMSService;Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;)Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    if-eqz p1, :cond_2

    .line 64
    .line 65
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 66
    .line 67
    new-instance v2, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 70
    .line 71
    .line 72
    const-string v3, "http://"

    .line 73
    .line 74
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    sget-object v3, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->dlnaIp:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    const-string v3, ":"

    .line 83
    .line 84
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 91
    .line 92
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$800(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-static {v1, v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1602(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 107
    .line 108
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1400(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    if-nez v0, :cond_2

    .line 113
    .line 114
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 115
    .line 116
    new-instance v1, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;

    .line 117
    .line 118
    invoke-direct {v1, v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;-><init>(Lcom/hiby/dlna/dlnaserver/service/DMSService;)V

    .line 119
    .line 120
    .line 121
    invoke-static {v0, v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1402(Lcom/hiby/dlna/dlnaserver/service/DMSService;Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;)Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;

    .line 122
    .line 123
    .line 124
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 125
    .line 126
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1400(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-virtual {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->init()V

    .line 131
    .line 132
    .line 133
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 134
    .line 135
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1400(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    const/4 v2, 0x1

    .line 140
    invoke-static {v0, v1, v2}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1500(Lcom/hiby/dlna/dlnaserver/service/DMSService;Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;Z)V

    .line 141
    .line 142
    .line 143
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 144
    .line 145
    invoke-static {v0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$1702(Lcom/hiby/dlna/dlnaserver/service/DMSService;Z)Z

    .line 146
    .line 147
    .line 148
    const/4 p1, 0x0

    .line 149
    return p1

    .line 150
    :cond_3
    const/4 p1, -0x1

    .line 151
    return p1
.end method
