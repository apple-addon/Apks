.class public interface abstract Lcom/hiby/music/sdk/DatabaseImpl$IData;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/DatabaseImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "IData"
.end annotation


# virtual methods
.method public abstract deleteSmbDevice(JLjava/lang/String;)Z
.end method

.method public abstract getAudioConfigMetaEncoding(Ljava/lang/String;)Ljava/lang/String;
.end method

.method public abstract getConfigCoverPath(Ljava/lang/String;)Ljava/lang/String;
.end method

.method public abstract getMediaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;
.end method

.method public abstract isExistsMetaedFilePath(Ljava/lang/String;)Z
.end method

.method public abstract loadSmbDevices()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/net/smb/SmbDevice;",
            ">;"
        }
    .end annotation
.end method

.method public abstract saveFilePathToMetaed(Ljava/lang/String;)V
.end method

.method public abstract saveSmbDevice(JLcom/hiby/music/sdk/net/smb/SmbDevice;)Z
.end method

.method public abstract saveSmbFav(Lcom/hiby/music/sdk/net/smb/SmbDevice;)V
.end method
