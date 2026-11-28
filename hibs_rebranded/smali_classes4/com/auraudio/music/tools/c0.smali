.class public final synthetic Lcom/auraudio/music/tools/c0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

.field public final synthetic c:Landroid/content/Context;

.field public final synthetic d:LP6/A;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Landroid/content/Context;LP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/tools/c0;->a:Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/tools/c0;->b:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/tools/c0;->c:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/tools/c0;->d:LP6/A;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/c0;->a:Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;

    iget-object v1, p0, Lcom/auraudio/music/tools/c0;->b:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    iget-object v2, p0, Lcom/auraudio/music/tools/c0;->c:Landroid/content/Context;

    iget-object v3, p0, Lcom/auraudio/music/tools/c0;->d:LP6/A;

    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/tools/AudioOptionTool$13;->c(Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Landroid/content/Context;LP6/A;)V

    return-void
.end method
