.class Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->addToPlaylistBatch(Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V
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
        "Ljava/lang/Integer;",
        ">;",
        "Lja/B<",
        "Ljava/lang/Integer;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;

.field final synthetic val$comeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

.field final synthetic val$fromList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field final synthetic val$tagetName:Ljava/lang/String;

.field final synthetic val$toList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6;->val$toList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6;->val$tagetName:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6;->val$comeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6;->val$fromList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public apply(Ljava/util/List;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Lja/B<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1;

    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6;Ljava/util/List;)V

    invoke-static {v0}, Lja/B;->create(Lja/E;)Lja/B;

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

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6;->apply(Ljava/util/List;)Lja/B;

    move-result-object p1

    return-object p1
.end method
