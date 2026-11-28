.class Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;->callback(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/o<",
        "Ljava/util/List<",
        "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
        ">;",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$3:Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1$3;->this$3:Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public apply(Ljava/util/List;)Ljava/lang/Integer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)",
            "Ljava/lang/Integer;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1$3;->this$3:Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;->this$2:Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1;->this$1:Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6;->val$toList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->addAudioInfoList(Ljava/util/List;)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1$3;->apply(Ljava/util/List;)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method
