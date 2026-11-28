.class public Lcom/hiby/music/sdk/net/smb/SmbSessionFileV1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private smbFile:LLb/P;


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static close(Lcom/hiby/music/sdk/net/smb/SmbSessionFileV1;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-void

    .line 5
    :cond_0
    iget-object p0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileV1;->smbFile:LLb/P;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    new-array v1, v1, [Ljava/lang/AutoCloseable;

    .line 9
    .line 10
    aput-object p0, v1, v0

    .line 11
    .line 12
    aget-object p0, v1, v0

    .line 13
    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    :try_start_0
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_0
    move-exception p0

    .line 21
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    :goto_0
    return-void
.end method

.method private static getReadCIFSContext(Ljava/lang/String;)Ldb/d;
    .locals 2

    .line 1
    const-string v0, "UserName"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "Password"

    .line 8
    .line 9
    invoke-static {p0, v1}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-static {v0, p0}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getReadFileCIFSContext(Ljava/lang/String;Ljava/lang/String;)Ldb/d;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method public static open(Ljava/lang/String;Ljava/lang/String;)Lcom/hiby/music/sdk/net/smb/SmbSessionFileV1;
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileV1;->getReadCIFSContext(Ljava/lang/String;)Ldb/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :try_start_0
    new-instance v0, LLb/P;

    .line 6
    .line 7
    invoke-static {p0}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->getRealSmbPath(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-direct {v0, p0, p1}, LLb/P;-><init>(Ljava/lang/String;Ldb/d;)V

    .line 12
    .line 13
    .line 14
    new-instance p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileV1;

    .line 15
    .line 16
    invoke-direct {p0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileV1;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileV1;->smbFile:LLb/P;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception p0

    .line 23
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    const/4 p0, 0x0

    .line 27
    return-object p0
.end method


# virtual methods
.method public getSmbFile()LLb/P;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileV1;->smbFile:LLb/P;

    .line 2
    .line 3
    return-object v0
.end method
