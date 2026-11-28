.class public Lcom/hiby/music/sdk/net/smb/impl/JcifsNgImpl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$ISmb;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private openImpl(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;I)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;
    .locals 4

    .line 1
    :try_start_0
    iget-object p1, p1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;->uri:Ljava/lang/String;

    .line 2
    .line 3
    const-string p2, "UserName"

    .line 4
    .line 5
    invoke-static {p1, p2}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const-string v0, "Password"

    .line 10
    .line 11
    invoke-static {p1, v0}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, LLb/P;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->getRealSmbPath(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {p2, v0}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getReadFileCIFSContext(Ljava/lang/String;Ljava/lang/String;)Ldb/d;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-direct {v1, v2, p2}, LLb/P;-><init>(Ljava/lang/String;Ldb/d;)V

    .line 26
    .line 27
    .line 28
    new-instance p2, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;

    .line 29
    .line 30
    invoke-direct {p2}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, LLb/P;->getName()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p2, v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->setName(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, LLb/P;->getContentLength()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    int-to-long v2, v0

    .line 45
    invoke-virtual {p2, v2, v3}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->setLength(J)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p2, v1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->setFile(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance v0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;

    .line 52
    .line 53
    invoke-direct {v0, v1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;-><init>(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p2, v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->setSessionV2(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p2, p1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->setSourceUri(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1}, LLb/P;->getInputStream()Ljava/io/InputStream;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {p2, p1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->setInputStream(Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    .line 68
    .line 69
    return-object p2

    .line 70
    :catch_0
    move-exception p1

    .line 71
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    const/4 p1, 0x0

    .line 75
    return-object p1
.end method


# virtual methods
.method public close()V
    .locals 0

    return-void
.end method

.method public open(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;I)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hiby/music/sdk/net/smb/impl/JcifsNgImpl;->openImpl(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;I)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public release()V
    .locals 0

    return-void
.end method
