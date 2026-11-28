.class public Lcom/hiby/music/sdk/DatabaseImpl;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/sdk/DatabaseImpl$IData;,
        Lcom/hiby/music/sdk/DatabaseImpl$InstanceHolder;
    }
.end annotation


# instance fields
.field private dataImpl:Lcom/hiby/music/sdk/DatabaseImpl$IData;


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/hiby/music/sdk/DatabaseImpl$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/sdk/DatabaseImpl;-><init>()V

    return-void
.end method

.method public static getInstance()Lcom/hiby/music/sdk/DatabaseImpl;
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/DatabaseImpl$InstanceHolder;->access$100()Lcom/hiby/music/sdk/DatabaseImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public deleteSmbDevice(JLjava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/DatabaseImpl;->dataImpl:Lcom/hiby/music/sdk/DatabaseImpl$IData;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    invoke-interface {v0, p1, p2, p3}, Lcom/hiby/music/sdk/DatabaseImpl$IData;->deleteSmbDevice(JLjava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public getAudioConfigMetaEncoding(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/DatabaseImpl;->dataImpl:Lcom/hiby/music/sdk/DatabaseImpl$IData;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/hiby/music/sdk/DatabaseImpl$IData;->getAudioConfigMetaEncoding(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string p1, ""

    .line 11
    .line 12
    :goto_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_1
    const-string p1, "UTF-16LE"

    .line 20
    .line 21
    return-object p1
.end method

.method public getMetaMediaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/DatabaseImpl;->dataImpl:Lcom/hiby/music/sdk/DatabaseImpl$IData;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/hiby/music/sdk/DatabaseImpl$IData;->getMediaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return-object p1
.end method

.method public isExistsMetaedFilePath(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/DatabaseImpl;->dataImpl:Lcom/hiby/music/sdk/DatabaseImpl$IData;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    invoke-interface {v0, p1}, Lcom/hiby/music/sdk/DatabaseImpl$IData;->isExistsMetaedFilePath(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public loadSmbDevices()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/net/smb/SmbDevice;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/DatabaseImpl;->dataImpl:Lcom/hiby/music/sdk/DatabaseImpl$IData;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    return-object v0

    .line 11
    :cond_0
    invoke-interface {v0}, Lcom/hiby/music/sdk/DatabaseImpl$IData;->loadSmbDevices()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public saveFilePathToMetaed(Ljava/lang/String;)V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/sdk/DatabaseImpl;->dataImpl:Lcom/hiby/music/sdk/DatabaseImpl$IData;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/hiby/music/sdk/DatabaseImpl$IData;->saveFilePathToMetaed(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 11
    .line 12
    .line 13
    :cond_0
    :goto_0
    return-void
.end method

.method public saveSmbDevice(JLcom/hiby/music/sdk/net/smb/SmbDevice;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/DatabaseImpl;->dataImpl:Lcom/hiby/music/sdk/DatabaseImpl$IData;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    invoke-interface {v0, p1, p2, p3}, Lcom/hiby/music/sdk/DatabaseImpl$IData;->saveSmbDevice(JLcom/hiby/music/sdk/net/smb/SmbDevice;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public saveSmbFav(Lcom/hiby/music/sdk/net/smb/SmbDevice;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/DatabaseImpl;->dataImpl:Lcom/hiby/music/sdk/DatabaseImpl$IData;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-interface {v0, p1}, Lcom/hiby/music/sdk/DatabaseImpl$IData;->saveSmbFav(Lcom/hiby/music/sdk/net/smb/SmbDevice;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public selectConfigPath(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/DatabaseImpl;->dataImpl:Lcom/hiby/music/sdk/DatabaseImpl$IData;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/hiby/music/sdk/DatabaseImpl$IData;->getConfigCoverPath(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    :cond_0
    const-string p1, ""

    .line 9
    .line 10
    return-object p1
.end method

.method public setDataImpl(Lcom/hiby/music/sdk/DatabaseImpl$IData;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/DatabaseImpl;->dataImpl:Lcom/hiby/music/sdk/DatabaseImpl$IData;

    .line 2
    .line 3
    return-void
.end method
