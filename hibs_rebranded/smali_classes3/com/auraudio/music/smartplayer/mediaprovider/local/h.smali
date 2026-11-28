.class public final synthetic Lcom/auraudio/music/smartplayer/mediaprovider/local/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist$SortWrapper;

    check-cast p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist$SortWrapper;

    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist;->a(Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist$SortWrapper;Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist$SortWrapper;)I

    move-result p1

    return p1
.end method
