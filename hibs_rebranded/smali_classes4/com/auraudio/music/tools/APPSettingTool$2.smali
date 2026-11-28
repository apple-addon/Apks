.class Lcom/auraudio/music/tools/APPSettingTool$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/DatabaseImpl$IData;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/APPSettingTool;->init(Landroid/media/browse/MediaBrowser;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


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
.method public deleteSmbDevice(JLjava/lang/String;)Z
    .locals 4

    .line 1
    invoke-static {}, La5/h;->g()La5/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, p1, p2, v1}, La5/h;->j(JLjava/lang/String;)Lcom/auraudio/music/database/entity/local/SmbFav;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-wide/16 v0, 0x0

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    invoke-static {}, La5/h;->g()La5/h;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1, v0, v1, p3}, La5/h;->j(JLjava/lang/String;)Lcom/auraudio/music/database/entity/local/SmbFav;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    :cond_0
    const/4 p2, 0x1

    .line 23
    if-eqz p1, :cond_2

    .line 24
    .line 25
    invoke-static {}, La5/h;->g()La5/h;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    iget-wide v2, p1, Lcom/auraudio/music/database/entity/BaseModel;->id:J

    .line 30
    .line 31
    invoke-virtual {p3, v2, v3}, La5/h;->f(J)J

    .line 32
    .line 33
    .line 34
    move-result-wide v2

    .line 35
    cmp-long p1, v2, v0

    .line 36
    .line 37
    if-lez p1, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 p2, 0x0

    .line 41
    :cond_2
    :goto_0
    return p2
.end method

.method public getAudioConfigMetaEncoding(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/database/entity/local/AudioModel;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/local/AudioModel;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, v0, Lcom/auraudio/music/database/entity/local/AudioModel;->uri:Ljava/lang/String;

    .line 7
    .line 8
    :try_start_0
    invoke-static {}, La5/d;->c()La5/d;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1, v0}, La5/d;->f(Lcom/auraudio/music/database/entity/local/AudioModel;)Lcom/auraudio/music/database/entity/local/AudioModel;

    .line 13
    .line 14
    .line 15
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-object p1, v0, Lcom/auraudio/music/database/entity/local/AudioModel;->metaEncoding:Ljava/lang/String;

    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->getAppLanguageEncoding()Lcom/hiby/music/sdk/HibyMusicSdk$IAppLanguageEncoding;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->getAppLanguageEncoding()Lcom/hiby/music/sdk/HibyMusicSdk$IAppLanguageEncoding;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-interface {p1}, Lcom/hiby/music/sdk/HibyMusicSdk$IAppLanguageEncoding;->getEncodingByAppLanguage()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_1
    const/4 p1, 0x0

    .line 42
    return-object p1
.end method

.method public getConfigCoverPath(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    new-instance v1, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;

    .line 3
    .line 4
    invoke-direct {v1}, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;-><init>()V

    .line 5
    .line 6
    .line 7
    iput-object p1, v1, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->name:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {}, La5/b;->c()La5/b;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1, v1}, La5/b;->f(Lcom/auraudio/music/database/entity/local/AlbumConfigModel;)Lcom/auraudio/music/database/entity/local/AlbumConfigModel;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    new-instance v1, Lcom/activeandroid/query/Select;

    .line 20
    .line 21
    invoke-direct {v1}, Lcom/activeandroid/query/Select;-><init>()V

    .line 22
    .line 23
    .line 24
    const-class v2, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iget-object v2, p1, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->coverAudioPath:Ljava/lang/String;

    .line 31
    .line 32
    new-array v3, v0, [Ljava/lang/Object;

    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    aput-object v2, v3, v4

    .line 36
    .line 37
    const-string v2, "Path=?"

    .line 38
    .line 39
    invoke-virtual {v1, v2, v3}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1, v0}, Lcom/activeandroid/query/From;->limit(I)Lcom/activeandroid/query/From;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    if-eqz v0, :cond_0

    .line 52
    .line 53
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-nez v0, :cond_0

    .line 58
    .line 59
    new-instance v0, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 62
    .line 63
    .line 64
    const-string v1, "audio-meta-file://"

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    iget-object p1, p1, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->coverAudioPath:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    return-object p1

    .line 79
    :cond_0
    const-string p1, ""

    .line 80
    .line 81
    return-object p1
.end method

.method public getMediaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;
    .locals 1

    .line 1
    invoke-static {}, La5/f;->e()La5/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, La5/f;->h(Ljava/lang/String;)Lcom/auraudio/music/database/entity/local/MetaMediaInfo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->a()Lcom/hiby/music/sdk/MediaInfo;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return-object p1
.end method

.method public isExistsMetaedFilePath(Ljava/lang/String;)Z
    .locals 1

    .line 1
    invoke-static {}, La5/g;->f()La5/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, La5/g;->i(Ljava/lang/String;)Lcom/auraudio/music/database/entity/local/MetaFileModel;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    return p1
.end method

.method public loadSmbDevices()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/net/smb/SmbDevice;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, La5/h;->g()La5/h;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const/4 v2, 0x0

    .line 11
    const/16 v3, 0x64

    .line 12
    .line 13
    invoke-virtual {v1, v2, v3}, La5/h;->k(II)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Lcom/auraudio/music/database/entity/local/SmbFav;

    .line 32
    .line 33
    new-instance v3, Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 34
    .line 35
    invoke-direct {v3}, Lcom/hiby/music/sdk/net/smb/SmbDevice;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    iget-wide v4, v2, Lcom/auraudio/music/database/entity/BaseModel;->id:J

    .line 42
    .line 43
    iput-wide v4, v3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->id:J

    .line 44
    .line 45
    iget-object v4, v2, Lcom/auraudio/music/database/entity/local/SmbFav;->name:Ljava/lang/String;

    .line 46
    .line 47
    iput-object v4, v3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    .line 48
    .line 49
    iget-object v4, v2, Lcom/auraudio/music/database/entity/local/SmbFav;->ipAddress:Ljava/lang/String;

    .line 50
    .line 51
    iput-object v4, v3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpAddress:Ljava/lang/String;

    .line 52
    .line 53
    iget-object v4, v2, Lcom/auraudio/music/database/entity/local/SmbFav;->username:Ljava/lang/String;

    .line 54
    .line 55
    iput-object v4, v3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrAccount:Ljava/lang/String;

    .line 56
    .line 57
    iget-object v4, v2, Lcom/auraudio/music/database/entity/local/SmbFav;->password:Ljava/lang/String;

    .line 58
    .line 59
    iput-object v4, v3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrPassword:Ljava/lang/String;

    .line 60
    .line 61
    iget-object v4, v2, Lcom/auraudio/music/database/entity/local/SmbFav;->path:Ljava/lang/String;

    .line 62
    .line 63
    iput-object v4, v3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mPath:Ljava/lang/String;

    .line 64
    .line 65
    iget-object v4, v2, Lcom/auraudio/music/database/entity/local/SmbFav;->port:Ljava/lang/String;

    .line 66
    .line 67
    iput-object v4, v3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->port:Ljava/lang/String;

    .line 68
    .line 69
    const/4 v4, 0x1

    .line 70
    iput-boolean v4, v3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mAutoLogin:Z

    .line 71
    .line 72
    iget-object v2, v2, Lcom/auraudio/music/database/entity/local/SmbFav;->domain:Ljava/lang/String;

    .line 73
    .line 74
    iput-object v2, v3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mDomain:Ljava/lang/String;

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_0
    return-object v0
.end method

.method public saveFilePathToMetaed(Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/database/entity/local/MetaFileModel;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/local/MetaFileModel;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, v0, Lcom/auraudio/music/database/entity/local/MetaFileModel;->filePath:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {}, La5/g;->f()La5/g;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1, v0}, La5/g;->h(Lcom/auraudio/music/database/entity/local/MetaFileModel;)Lcom/auraudio/music/database/entity/local/MetaFileModel;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public saveSmbDevice(JLcom/hiby/music/sdk/net/smb/SmbDevice;)Z
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const-wide/16 v1, 0x0

    .line 3
    .line 4
    cmp-long v3, v1, p1

    .line 5
    .line 6
    if-nez v3, :cond_1

    .line 7
    .line 8
    invoke-static {}, La5/h;->g()La5/h;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    iget-object v4, p3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v3, v1, v2, v4}, La5/h;->j(JLjava/lang/String;)Lcom/auraudio/music/database/entity/local/SmbFav;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    return v0

    .line 21
    :cond_0
    new-instance v3, Lcom/auraudio/music/database/entity/local/SmbFav;

    .line 22
    .line 23
    invoke-direct {v3}, Lcom/auraudio/music/database/entity/local/SmbFav;-><init>()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-static {}, La5/h;->g()La5/h;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    const/4 v4, 0x0

    .line 32
    invoke-virtual {v3, p1, p2, v4}, La5/h;->j(JLjava/lang/String;)Lcom/auraudio/music/database/entity/local/SmbFav;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    if-nez v3, :cond_2

    .line 37
    .line 38
    return v0

    .line 39
    :cond_2
    :try_start_0
    iget-object v4, v3, Lcom/auraudio/music/database/entity/local/SmbFav;->name:Ljava/lang/String;

    .line 40
    .line 41
    if-eqz v4, :cond_3

    .line 42
    .line 43
    iget-object v5, p3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_3

    .line 50
    .line 51
    iget-object v4, v3, Lcom/auraudio/music/database/entity/local/SmbFav;->ipAddress:Ljava/lang/String;

    .line 52
    .line 53
    if-eqz v4, :cond_3

    .line 54
    .line 55
    iget-object v5, p3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpAddress:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-eqz v4, :cond_3

    .line 62
    .line 63
    iget-object v4, v3, Lcom/auraudio/music/database/entity/local/SmbFav;->username:Ljava/lang/String;

    .line 64
    .line 65
    if-eqz v4, :cond_3

    .line 66
    .line 67
    iget-object v5, p3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrAccount:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    if-eqz v4, :cond_3

    .line 74
    .line 75
    iget-object v4, v3, Lcom/auraudio/music/database/entity/local/SmbFav;->password:Ljava/lang/String;

    .line 76
    .line 77
    if-eqz v4, :cond_3

    .line 78
    .line 79
    iget-object v5, p3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrPassword:Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    if-eqz v4, :cond_3

    .line 86
    .line 87
    iget-object v4, v3, Lcom/auraudio/music/database/entity/local/SmbFav;->path:Ljava/lang/String;

    .line 88
    .line 89
    if-eqz v4, :cond_3

    .line 90
    .line 91
    iget-object v5, p3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mPath:Ljava/lang/String;

    .line 92
    .line 93
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    if-eqz v4, :cond_3

    .line 98
    .line 99
    iget-object v4, v3, Lcom/auraudio/music/database/entity/local/SmbFav;->port:Ljava/lang/String;

    .line 100
    .line 101
    if-eqz v4, :cond_3

    .line 102
    .line 103
    iget-object v5, p3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->port:Ljava/lang/String;

    .line 104
    .line 105
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    if-eqz v4, :cond_3

    .line 110
    .line 111
    iget-object v4, v3, Lcom/auraudio/music/database/entity/local/SmbFav;->domain:Ljava/lang/String;

    .line 112
    .line 113
    if-eqz v4, :cond_3

    .line 114
    .line 115
    iget-object v5, p3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mDomain:Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 121
    if-eqz v4, :cond_3

    .line 122
    .line 123
    return v0

    .line 124
    :catch_0
    move-exception v4

    .line 125
    invoke-static {v4}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 126
    .line 127
    .line 128
    :cond_3
    :goto_0
    iput-wide p1, v3, Lcom/auraudio/music/database/entity/BaseModel;->id:J

    .line 129
    .line 130
    iget-object p1, p3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    .line 131
    .line 132
    iput-object p1, v3, Lcom/auraudio/music/database/entity/local/SmbFav;->name:Ljava/lang/String;

    .line 133
    .line 134
    iget-object p1, p3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpAddress:Ljava/lang/String;

    .line 135
    .line 136
    iput-object p1, v3, Lcom/auraudio/music/database/entity/local/SmbFav;->ipAddress:Ljava/lang/String;

    .line 137
    .line 138
    iget-object p1, p3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrAccount:Ljava/lang/String;

    .line 139
    .line 140
    iput-object p1, v3, Lcom/auraudio/music/database/entity/local/SmbFav;->username:Ljava/lang/String;

    .line 141
    .line 142
    iget-object p1, p3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrPassword:Ljava/lang/String;

    .line 143
    .line 144
    iput-object p1, v3, Lcom/auraudio/music/database/entity/local/SmbFav;->password:Ljava/lang/String;

    .line 145
    .line 146
    iget-object p1, p3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mPath:Ljava/lang/String;

    .line 147
    .line 148
    iput-object p1, v3, Lcom/auraudio/music/database/entity/local/SmbFav;->path:Ljava/lang/String;

    .line 149
    .line 150
    iget-object p1, p3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->port:Ljava/lang/String;

    .line 151
    .line 152
    iput-object p1, v3, Lcom/auraudio/music/database/entity/local/SmbFav;->port:Ljava/lang/String;

    .line 153
    .line 154
    iget-object p1, p3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mDomain:Ljava/lang/String;

    .line 155
    .line 156
    iput-object p1, v3, Lcom/auraudio/music/database/entity/local/SmbFav;->domain:Ljava/lang/String;

    .line 157
    .line 158
    invoke-static {}, La5/h;->g()La5/h;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-virtual {p1, v3}, La5/h;->i(Lcom/auraudio/music/database/entity/local/SmbFav;)J

    .line 163
    .line 164
    .line 165
    move-result-wide p1

    .line 166
    cmp-long p3, p1, v1

    .line 167
    .line 168
    if-eqz p3, :cond_4

    .line 169
    .line 170
    const/4 v0, 0x1

    .line 171
    :cond_4
    return v0
.end method

.method public saveSmbFav(Lcom/hiby/music/sdk/net/smb/SmbDevice;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/database/entity/local/SmbFav;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/local/SmbFav;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v1, v0, Lcom/auraudio/music/database/entity/local/SmbFav;->name:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v1, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpAddress:Ljava/lang/String;

    .line 11
    .line 12
    iput-object v1, v0, Lcom/auraudio/music/database/entity/local/SmbFav;->ipAddress:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v1, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrAccount:Ljava/lang/String;

    .line 15
    .line 16
    iput-object v1, v0, Lcom/auraudio/music/database/entity/local/SmbFav;->username:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v1, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrPassword:Ljava/lang/String;

    .line 19
    .line 20
    iput-object v1, v0, Lcom/auraudio/music/database/entity/local/SmbFav;->password:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v1, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mDomain:Ljava/lang/String;

    .line 23
    .line 24
    iput-object v1, v0, Lcom/auraudio/music/database/entity/local/SmbFav;->domain:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v1, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mPath:Ljava/lang/String;

    .line 27
    .line 28
    iput-object v1, v0, Lcom/auraudio/music/database/entity/local/SmbFav;->path:Ljava/lang/String;

    .line 29
    .line 30
    iget-object p1, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->port:Ljava/lang/String;

    .line 31
    .line 32
    iput-object p1, v0, Lcom/auraudio/music/database/entity/local/SmbFav;->port:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 35
    .line 36
    .line 37
    move-result-wide v1

    .line 38
    iput-wide v1, v0, Lcom/auraudio/music/database/entity/BaseModel;->updated_at:J

    .line 39
    .line 40
    invoke-static {}, La5/h;->g()La5/h;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1, v0}, La5/h;->h(Lcom/auraudio/music/database/entity/local/SmbFav;)J

    .line 45
    .line 46
    .line 47
    return-void
.end method
