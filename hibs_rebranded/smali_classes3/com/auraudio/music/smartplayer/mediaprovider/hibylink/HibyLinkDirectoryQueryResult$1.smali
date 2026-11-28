.class Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->deleteAll(Ljava/util/List;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public callback(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-ne p1, p2, :cond_0

    .line 14
    .line 15
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const/4 p2, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    const/4 p2, 0x0

    .line 23
    :goto_0
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;

    .line 24
    .line 25
    invoke-static {p3}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;)V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->stopBatchMode()V

    .line 29
    .line 30
    .line 31
    sget-object p3, Lcom/auraudio/music/smartplayer/event/ComeFrom;->File:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 32
    .line 33
    invoke-static {p3, p1, p2}, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->setDeleteEnd(Lcom/auraudio/music/smartplayer/event/ComeFrom;IZ)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
