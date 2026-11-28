.class public Lcom/hiby/music/sdk/net/smb/JcifsStream;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/net/smb/SmbUtils$ISmbStream;


# static fields
.field public static final TYPE:Ljava/lang/String; = "type_smb_plugin_jcifs"


# instance fields
.field private mHasCredentialFileUrl:Ljava/lang/String;

.field private mSmbRandomAccessFile:LXb/p0;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/hiby/music/sdk/net/smb/JcifsStream;->mHasCredentialFileUrl:Ljava/lang/String;

    .line 5
    .line 6
    return-void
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
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/JcifsStream;->mSmbRandomAccessFile:LXb/p0;

    .line 2
    .line 3
    invoke-virtual {v0}, LXb/p0;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getFilePointer()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/JcifsStream;->mSmbRandomAccessFile:LXb/p0;

    .line 2
    .line 3
    invoke-virtual {v0}, LXb/p0;->getFilePointer()J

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
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/JcifsStream;->mSmbRandomAccessFile:LXb/p0;

    .line 2
    .line 3
    invoke-virtual {v0}, LXb/p0;->length()J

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
    new-instance v0, LXb/j0;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/JcifsStream;->mHasCredentialFileUrl:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->getRealSmbPath(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, LXb/j0;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, LXb/p0;

    .line 13
    .line 14
    const-string v2, "r"

    .line 15
    .line 16
    invoke-direct {v1, v0, v2}, LXb/p0;-><init>(LXb/j0;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, Lcom/hiby/music/sdk/net/smb/JcifsStream;->mSmbRandomAccessFile:LXb/p0;
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_2
    .catch LXb/i0; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    goto :goto_4

    .line 23
    :catch_0
    move-exception v0

    .line 24
    goto :goto_0

    .line 25
    :catch_1
    move-exception v0

    .line 26
    goto :goto_1

    .line 27
    :catch_2
    move-exception v0

    .line 28
    goto :goto_2

    .line 29
    :catch_3
    move-exception v0

    .line 30
    goto :goto_3

    .line 31
    :goto_0
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    const/4 v0, -0x5

    .line 35
    goto :goto_4

    .line 36
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    const/4 v0, -0x4

    .line 40
    goto :goto_4

    .line 41
    :goto_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    const/4 v0, -0x3

    .line 45
    goto :goto_4

    .line 46
    :goto_3
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    const/4 v0, -0x2

    .line 50
    :goto_4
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
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/JcifsStream;->mSmbRandomAccessFile:LXb/p0;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LXb/p0;->read([BII)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public seek(J)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/JcifsStream;->mSmbRandomAccessFile:LXb/p0;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LXb/p0;->seek(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
