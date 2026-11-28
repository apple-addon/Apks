.class Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->removeAll(Ljava/util/List;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/String;Lcom/hiby/music/smartlink/source/ActionMsg;)V
    .locals 1

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p2, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->access$300(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;Ljava/lang/String;Z)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onSuccess(Ljava/lang/String;Z)V
    .locals 1

    .line 1
    const-string p2, "2#1@[02]"

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-static {p2, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->access$300(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;Ljava/lang/String;Z)V

    .line 14
    .line 15
    .line 16
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;

    .line 17
    .line 18
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
