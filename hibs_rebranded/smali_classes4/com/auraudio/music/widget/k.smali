.class public final synthetic Lcom/auraudio/music/widget/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$OnPlaylistEvent;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/widget/m;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/widget/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/widget/k;->a:Lcom/auraudio/music/widget/m;

    return-void
.end method


# virtual methods
.method public final onCompleted(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/k;->a:Lcom/auraudio/music/widget/m;

    invoke-static {v0, p1}, Lcom/auraudio/music/widget/m;->g(Lcom/auraudio/music/widget/m;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    return-void
.end method
