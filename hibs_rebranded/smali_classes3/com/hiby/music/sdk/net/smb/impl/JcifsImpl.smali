.class public Lcom/hiby/music/sdk/net/smb/impl/JcifsImpl;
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
    .locals 3

    .line 1
    :try_start_0
    new-instance p2, LXb/j0;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;->uri:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p2, v0}, LXb/j0;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2}, LXb/j0;->C()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->setName(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2}, LXb/j0;->getContentLength()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    int-to-long v1, v1

    .line 25
    invoke-virtual {v0, v1, v2}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->setLength(J)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, p2}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->setFile(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    new-instance v1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;

    .line 32
    .line 33
    invoke-direct {v1, p2}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;-><init>(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->setSessionV2(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;->uri:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->setSourceUri(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2}, LXb/j0;->getInputStream()Ljava/io/InputStream;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->setInputStream(Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    .line 50
    .line 51
    return-object v0

    .line 52
    :catch_0
    move-exception p1

    .line 53
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 54
    .line 55
    .line 56
    const/4 p1, 0x0

    .line 57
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
    invoke-direct {p0, p1, p2}, Lcom/hiby/music/sdk/net/smb/impl/JcifsImpl;->openImpl(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;I)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;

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
