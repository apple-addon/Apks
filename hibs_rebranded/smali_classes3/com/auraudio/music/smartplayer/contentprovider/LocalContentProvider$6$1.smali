.class Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/E;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6;->apply(Ljava/util/List;)Lja/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/E<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6;

.field final synthetic val$chunkIndexes:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1;->this$1:Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1;->val$chunkIndexes:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public subscribe(Lja/D;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/D<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1;Lja/D;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1;->this$1:Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6;

    .line 7
    .line 8
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6;->val$tagetName:Ljava/lang/String;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6;->val$comeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 13
    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6;->val$fromList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1;->val$chunkIndexes:Ljava/util/List;

    .line 19
    .line 20
    invoke-static {p1, v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6;->val$fromList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 25
    .line 26
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1;->val$chunkIndexes:Ljava/util/List;

    .line 27
    .line 28
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6;->val$comeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 29
    .line 30
    invoke-static {v2, v3, v1, p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method
