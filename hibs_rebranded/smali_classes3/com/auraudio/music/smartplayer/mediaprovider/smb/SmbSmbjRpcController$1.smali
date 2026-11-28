.class Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$1;
.super Lcom/hiby/music/sdk/net/smb/HiBySmbFile;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;->getSmbFile(Ljava/lang/String;)Lcom/hiby/music/sdk/net/smb/HiBySmbFile;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;

.field final synthetic val$smbSessionFile:Lcom/hiby/music/sdk/net/smb/SmbSessionFile;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;Lcom/hiby/music/sdk/net/smb/SmbSessionFile;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$1;->val$smbSessionFile:Lcom/hiby/music/sdk/net/smb/SmbSessionFile;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/hiby/music/sdk/net/smb/HiBySmbFile;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$1;->val$smbSessionFile:Lcom/hiby/music/sdk/net/smb/SmbSessionFile;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->close(Lcom/hiby/music/sdk/net/smb/SmbSessionFile;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public exists()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public getInputStream()Ljava/io/InputStream;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$1;->val$smbSessionFile:Lcom/hiby/music/sdk/net/smb/SmbSessionFile;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->getInputStream()Ljava/io/InputStream;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$1;->val$smbSessionFile:Lcom/hiby/music/sdk/net/smb/SmbSessionFile;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public length()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController$1;->val$smbSessionFile:Lcom/hiby/music/sdk/net/smb/SmbSessionFile;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->getLength()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method
