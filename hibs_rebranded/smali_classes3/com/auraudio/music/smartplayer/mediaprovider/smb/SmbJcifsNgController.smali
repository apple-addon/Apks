.class public Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaLoginThread;,
        Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaFileThread;
    }
.end annotation


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private mFilePool:Ljava/util/concurrent/ExecutorService;

.field private mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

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
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;->mFilePool:Ljava/util/concurrent/ExecutorService;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Ldb/d;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;->getReadFileCIFSContext(Lcom/hiby/music/sdk/net/smb/SmbDevice;)Ldb/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;Ljava/lang/Exception;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;->getErrorMessage(Ljava/lang/Exception;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;LLb/P;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;->processSmbFileUrl(LLb/P;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private getErrorMessage(Ljava/lang/Exception;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->UNKNOW_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->UNKNOW_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 13
    .line 14
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1

    .line 19
    :cond_1
    const-string v1, "0xC00000BB"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_a

    .line 26
    .line 27
    const-string v1, "the user has not been granted the requested logon type at this computer"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    const-string v1, "Connection refused"

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_9

    .line 43
    .line 44
    const-string v1, "Failed to connect"

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_3

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    const-string v1, "unknown user name or bad password"

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_5

    .line 60
    .line 61
    if-nez p2, :cond_4

    .line 62
    .line 63
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->PASSWORD_ERROR_NO_TOAST:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 64
    .line 65
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    return-object p1

    .line 70
    :cond_4
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->PASSWORD_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 71
    .line 72
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    return-object p1

    .line 77
    :cond_5
    instance-of p2, p1, LLb/K;

    .line 78
    .line 79
    if-eqz p2, :cond_6

    .line 80
    .line 81
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->PASSWORD_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 82
    .line 83
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    return-object p1

    .line 88
    :cond_6
    instance-of p2, p1, Ljava/lang/NullPointerException;

    .line 89
    .line 90
    if-nez p2, :cond_8

    .line 91
    .line 92
    const-string p2, "Access is denied"

    .line 93
    .line 94
    invoke-virtual {v0, p2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 95
    .line 96
    .line 97
    move-result p2

    .line 98
    if-eqz p2, :cond_7

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_7
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->UNKNOW_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 102
    .line 103
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    return-object p1

    .line 108
    :cond_8
    :goto_0
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->PASSWORD_ERROR:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 109
    .line 110
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    return-object p1

    .line 115
    :cond_9
    :goto_1
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->CONNECT_REFUSED:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 116
    .line 117
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    return-object p1

    .line 122
    :cond_a
    :goto_2
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->NO_PERMISION:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 123
    .line 124
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->setError(Ljava/lang/Exception;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    return-object p1
.end method

.method private getReadFileCIFSContext(Lcom/hiby/music/sdk/net/smb/SmbDevice;)Ldb/d;
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/hiby/music/sdk/net/smb/CIFSContextHelper;->getInstance()Lcom/hiby/music/sdk/net/smb/CIFSContextHelper;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/hiby/music/sdk/net/smb/CIFSContextHelper;->getReadCIFSContextInCache()Ldb/d;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/net/smb/CIFSContextHelper;->getInstance()Lcom/hiby/music/sdk/net/smb/CIFSContextHelper;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mDomain:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v2, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrAccount:Ljava/lang/String;

    .line 19
    .line 20
    iget-object p1, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrPassword:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v0, v1, v2, p1}, Lcom/hiby/music/sdk/net/smb/CIFSContextHelper;->getReadCIFSContext(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ldb/d;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method private processSmbFileUrl(LLb/P;)Ljava/lang/String;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;->mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    iget-object v3, v0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mDomain:Ljava/lang/String;

    .line 2
    invoke-static {p1}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getCredentials(LLb/P;)LLb/y;

    move-result-object v0

    invoke-virtual {v0}, LLb/z;->o()Ljava/lang/String;

    move-result-object v4

    .line 3
    invoke-static {p1}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getCredentials(LLb/P;)LLb/y;

    move-result-object v0

    invoke-virtual {v0}, LLb/z;->i()Ljava/lang/String;

    move-result-object v5

    .line 4
    const-string v6, "445"

    .line 5
    invoke-virtual {p1}, LLb/P;->getPath()Ljava/lang/String;

    move-result-object v2

    move-object v1, p0

    invoke-virtual/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;->processSmbFileUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method


# virtual methods
.method public getCurrentDevice()Lcom/hiby/music/sdk/net/smb/SmbDevice;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;->mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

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
    .locals 3

    .line 1
    const-string v0, "UserName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "Password"

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    :try_start_0
    new-instance v2, LLb/P;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->getRealSmbPath(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getReadFileCIFSContext(Ljava/lang/String;Ljava/lang/String;)Ldb/d;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-direct {v2, p1, v0}, LLb/P;-><init>(Ljava/lang/String;Ldb/d;)V

    .line 24
    .line 25
    .line 26
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$1;

    .line 27
    .line 28
    invoke-direct {p1, p0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;LLb/P;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    .line 31
    return-object p1

    .line 32
    :catch_0
    move-exception p1

    .line 33
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    const/4 p1, 0x0

    .line 37
    return-object p1
.end method

.method public loadSmbFileList(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;->mFilePool:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaFileThread;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaFileThread;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V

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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;->mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;->getRootFileUrl(Lcom/hiby/music/sdk/net/smb/SmbDevice;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "###url->"

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;->mFilePool:Ljava/util/concurrent/ExecutorService;

    .line 28
    .line 29
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaLoginThread;

    .line 30
    .line 31
    invoke-direct {v2, p0, v0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$SambaLoginThread;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public processSmbFileUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .line 6
    const-string v4, "type_smb_plugin_jcifs_ng"

    move-object v0, p1

    move-object v1, p2

    move-object v2, p3

    move-object v3, p4

    move-object v5, p5

    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->processSmbFileUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
