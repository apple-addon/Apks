.class public Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SmbSessionFileV2"
.end annotation


# instance fields
.field private file:Ljava/lang/Object;

.field private inputStream:Ljava/io/InputStream;

.field private isClosed:Z

.field private length:J

.field private name:Ljava/lang/String;

.field private sessionV2:Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;

.field private sourceUri:Ljava/lang/String;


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


# virtual methods
.method public close()V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->inputStream:Ljava/io/InputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catch_0
    move-exception v0

    .line 8
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    :goto_0
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->inputStream:Ljava/io/InputStream;

    .line 12
    .line 13
    instance-of v1, v0, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    check-cast v0, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/smb/SmbjRandomAccessInputStream2;->close2()V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->sessionV2:Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;->access$200(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->sessionV2:Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;->getSession()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    instance-of v1, v0, Lcom/hierynomus/smbj/session/Session;

    .line 37
    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    check-cast v0, Lcom/hierynomus/smbj/session/Session;

    .line 41
    .line 42
    :try_start_1
    invoke-virtual {v0}, Lcom/hierynomus/smbj/session/Session;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :catch_1
    move-exception v0

    .line 47
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    :goto_1
    const/4 v0, 0x1

    .line 51
    iput-boolean v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->isClosed:Z

    .line 52
    .line 53
    return-void
.end method

.method public getFile()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->file:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getInputStream()Ljava/io/InputStream;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->inputStream:Ljava/io/InputStream;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLength()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->length:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSessionV2()Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->sessionV2:Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSourceUri()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->sourceUri:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isClosed()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->isClosed:Z

    .line 2
    .line 3
    return v0
.end method

.method public setClosed(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->isClosed:Z

    .line 2
    .line 3
    return-void
.end method

.method public setFile(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->file:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setInputStream(Ljava/io/InputStream;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->inputStream:Ljava/io/InputStream;

    .line 2
    .line 3
    return-void
.end method

.method public setLength(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->length:J

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSessionV2(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->sessionV2:Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;

    .line 2
    .line 3
    return-void
.end method

.method public setSourceUri(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->sourceUri:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
