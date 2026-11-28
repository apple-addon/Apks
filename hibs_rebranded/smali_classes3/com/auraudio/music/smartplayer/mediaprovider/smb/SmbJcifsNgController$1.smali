.class Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$1;
.super Lcom/hiby/music/sdk/net/smb/HiBySmbFile;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;->getSmbFile(Ljava/lang/String;)Lcom/hiby/music/sdk/net/smb/HiBySmbFile;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;

.field final synthetic val$smbFile:LLb/P;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;LLb/P;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$1;->val$smbFile:LLb/P;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$1;->val$smbFile:LLb/P;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/P;->close()V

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
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$1;->val$smbFile:LLb/P;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/P;->getInputStream()Ljava/io/InputStream;

    .line 4
    .line 5
    .line 6
    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-object v0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$1;->val$smbFile:LLb/P;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/P;->getName()Ljava/lang/String;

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
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController$1;->val$smbFile:LLb/P;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/P;->length()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-wide v0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 10
    .line 11
    .line 12
    const-wide/16 v0, 0x0

    .line 13
    .line 14
    return-wide v0
.end method
