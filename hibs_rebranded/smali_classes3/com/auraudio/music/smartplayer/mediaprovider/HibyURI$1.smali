.class Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser$ParserCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;-><init>(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onContent(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->access$202(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onEncryptMethod(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->access$102(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onProject(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->access$002(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onProtocol(Ljava/lang/String;)V
    .locals 0

    return-void
.end method
