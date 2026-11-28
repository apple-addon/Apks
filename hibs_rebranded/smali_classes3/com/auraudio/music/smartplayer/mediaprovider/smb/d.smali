.class public final synthetic Lcom/auraudio/music/smartplayer/mediaprovider/smb/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQuery;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQuery;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/d;->a:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/d;->b:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQuery;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/d;->a:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/d;->b:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQuery;

    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->a(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQuery;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    move-result-object v0

    return-object v0
.end method
