.class Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->updateData()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$3;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$3;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;)Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$SizeData;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$SizeData;->curSize:I

    .line 8
    .line 9
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->access$302(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;I)I

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$3;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;)Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$SizeData;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$SizeData;->realSize:I

    .line 19
    .line 20
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->access$502(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;I)I

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$3;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->access$600(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
