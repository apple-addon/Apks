.class public Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaLoginThread;,
        Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaFileThread;
    }
.end annotation


# instance fields
.field private mFilePool:Ljava/util/concurrent/ExecutorService;

.field private mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;->mFilePool:Ljava/util/concurrent/ExecutorService;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;Ljava/lang/Exception;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;->getErrorMessage(Ljava/lang/Exception;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;->processSmbFileUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private getErrorMessage(Ljava/lang/Exception;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "login error, "

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->UNKNOW_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 32
    .line 33
    return-object p1

    .line 34
    :cond_0
    const-string v1, "0xC00000BB"

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_8

    .line 41
    .line 42
    const-string v1, "the user has not been granted the requested logon type at this computer"

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_1

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_1
    const-string v1, "Connection refused"

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-nez v1, :cond_7

    .line 58
    .line 59
    const-string v1, "Failed to connect"

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_2

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    const-string v1, "unknown user name or bad password"

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_4

    .line 75
    .line 76
    if-nez p2, :cond_3

    .line 77
    .line 78
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->PASSWORD_ERROR_NO_TOAST:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_3
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->PASSWORD_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_4
    instance-of p1, p1, Ljava/lang/NullPointerException;

    .line 85
    .line 86
    if-nez p1, :cond_6

    .line 87
    .line 88
    const-string p1, "Access is denied"

    .line 89
    .line 90
    invoke-virtual {v0, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-eqz p1, :cond_5

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_5
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->UNKNOW_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_6
    :goto_0
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->PASSWORD_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_7
    :goto_1
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->CONNECT_REFUSED:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_8
    :goto_2
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->NO_PERMISION:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 107
    .line 108
    :goto_3
    return-object p1
.end method

.method private processSmbFileUrl(Ljava/lang/String;)Ljava/lang/String;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;->mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    iget-object v3, v0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mDomain:Ljava/lang/String;

    iget-object v4, v0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrAccount:Ljava/lang/String;

    iget-object v5, v0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrPassword:Ljava/lang/String;

    iget-object v6, v0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->port:Ljava/lang/String;

    move-object v1, p0

    move-object v2, p1

    invoke-virtual/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;->processSmbFileUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method


# virtual methods
.method public getCurrentDevice()Lcom/hiby/music/sdk/net/smb/SmbDevice;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;->mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRootFileUrl(Lcom/hiby/music/sdk/net/smb/SmbDevice;)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrAccount:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-string v1, "smb://"

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrPassword:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    new-instance v0, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    iget-object p1, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpAddress:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget-object v1, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrAccount:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v1, ":"

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    iget-object v1, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrPassword:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v1, "@"

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    iget-object p1, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpAddress:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    :goto_0
    return-object p1
.end method

.method public getSmbFile(Ljava/lang/String;)Lcom/hiby/music/sdk/net/smb/HiBySmbFile;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public loadSmbFileList(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;->mFilePool:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaFileThread;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaFileThread;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public login(Lcom/hiby/music/sdk/net/smb/SmbDevice;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;)V
    .locals 3

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;->mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;->getRootFileUrl(Lcom/hiby/music/sdk/net/smb/SmbDevice;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;->mFilePool:Ljava/util/concurrent/ExecutorService;

    .line 8
    .line 9
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaLoginThread;

    .line 10
    .line 11
    invoke-direct {v2, p0, v0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController$SambaLoginThread;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public processSmbFileUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .line 2
    const-string v4, "type_smb_plugin_jcifs"

    move-object v0, p1

    move-object v1, p2

    move-object v2, p3

    move-object v3, p4

    move-object v5, p5

    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->processSmbFileUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
