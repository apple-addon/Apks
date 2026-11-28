.class public interface abstract Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "IController"
.end annotation


# virtual methods
.method public abstract getCurrentDevice()Lcom/hiby/music/sdk/net/smb/SmbDevice;
.end method

.method public abstract getRootFileUrl(Lcom/hiby/music/sdk/net/smb/SmbDevice;)Ljava/lang/String;
.end method

.method public abstract getSmbFile(Ljava/lang/String;)Lcom/hiby/music/sdk/net/smb/HiBySmbFile;
.end method

.method public abstract loadSmbFileList(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V
.end method

.method public abstract login(Lcom/hiby/music/sdk/net/smb/SmbDevice;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;)V
.end method

.method public abstract processSmbFileUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
.end method
