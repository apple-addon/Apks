.class Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsQueryResult$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsQueryResult;->loadPlaylist(Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistQuery;)Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsQueryResult;

.field final synthetic val$sortPolicyUtil:Lcom/auraudio/music/smartplayer/sort/ISortUtil;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsQueryResult;Lcom/auraudio/music/smartplayer/sort/ISortUtil;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsQueryResult;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsQueryResult$1;->val$sortPolicyUtil:Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public compare(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)I
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsQueryResult$1;->val$sortPolicyUtil:Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->compare(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsQueryResult$1;->compare(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)I

    move-result p1

    return p1
.end method
