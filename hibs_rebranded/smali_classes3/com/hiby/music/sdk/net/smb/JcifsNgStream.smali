.class public Lcom/hiby/music/sdk/net/smb/JcifsNgStream;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/net/smb/SmbUtils$ISmbStream;


# static fields
.field public static final TYPE:Ljava/lang/String; = "type_smb_plugin_jcifs_ng"


# instance fields
.field private mHasCredentialFileUrl:Ljava/lang/String;

.field private mPassword:Ljava/lang/String;

.field private mReadCIFSContext:Ldb/d;

.field private mSmbRandomAccessFile:LLb/b0;

.field private mUserName:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgStream;->mHasCredentialFileUrl:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method private getReadCIFSContext(Ljava/lang/String;)Ldb/d;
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
    move-result-object p1

    .line 13
    if-eqz v0, :cond_4

    .line 14
    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    goto :goto_2

    .line 18
    :cond_0
    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgStream;->mUserName:Ljava/lang/String;

    .line 19
    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgStream;->mPassword:Ljava/lang/String;

    .line 23
    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgStream;->mPassword:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgStream;->mReadCIFSContext:Ldb/d;

    .line 42
    .line 43
    if-nez v1, :cond_3

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    :goto_0
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgStream;->mUserName:Ljava/lang/String;

    .line 47
    .line 48
    iput-object p1, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgStream;->mPassword:Ljava/lang/String;

    .line 49
    .line 50
    :goto_1
    invoke-static {v0, p1}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getReadFileCIFSContext(Ljava/lang/String;Ljava/lang/String;)Ldb/d;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgStream;->mReadCIFSContext:Ldb/d;

    .line 55
    .line 56
    :cond_3
    iget-object p1, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgStream;->mReadCIFSContext:Ldb/d;

    .line 57
    .line 58
    return-object p1

    .line 59
    :cond_4
    :goto_2
    const/4 p1, 0x0

    .line 60
    return-object p1
.end method


# virtual methods
.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgStream;->mSmbRandomAccessFile:LLb/b0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/b0;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getFilePointer()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgStream;->mSmbRandomAccessFile:LLb/b0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/b0;->getFilePointer()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public length()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgStream;->mSmbRandomAccessFile:LLb/b0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/b0;->length()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public prepare()I
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgStream;->mHasCredentialFileUrl:Ljava/lang/String;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/hiby/music/sdk/net/smb/JcifsNgStream;->getReadCIFSContext(Ljava/lang/String;)Ldb/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LLb/P;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgStream;->mHasCredentialFileUrl:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {v2}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->getRealSmbPath(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-direct {v1, v2, v0}, LLb/P;-><init>(Ljava/lang/String;Ldb/d;)V

    .line 16
    .line 17
    .line 18
    new-instance v0, LLb/b0;

    .line 19
    .line 20
    const-string v2, "r"

    .line 21
    .line 22
    invoke-direct {v0, v1, v2}, LLb/b0;-><init>(LLb/P;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgStream;->mSmbRandomAccessFile:LLb/b0;
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_1
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    goto :goto_3

    .line 29
    :catch_0
    move-exception v0

    .line 30
    goto :goto_0

    .line 31
    :catch_1
    move-exception v0

    .line 32
    goto :goto_1

    .line 33
    :catch_2
    move-exception v0

    .line 34
    goto :goto_2

    .line 35
    :goto_0
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    const/4 v0, -0x4

    .line 39
    goto :goto_3

    .line 40
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    const/4 v0, -0x3

    .line 44
    goto :goto_3

    .line 45
    :goto_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    const/4 v0, -0x2

    .line 49
    :goto_3
    return v0
.end method

.method public read([BII)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgStream;->mSmbRandomAccessFile:LLb/b0;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LLb/b0;->read([BII)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public seek(J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgStream;->mSmbRandomAccessFile:LLb/b0;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LLb/b0;->seek(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
