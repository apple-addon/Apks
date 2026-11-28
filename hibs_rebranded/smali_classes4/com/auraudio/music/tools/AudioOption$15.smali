.class Lcom/auraudio/music/tools/AudioOption$15;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/AudioOption$AddToPlaylistOfCreate;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOption;->createplaylist(Ljava/io/File;Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$file:Ljava/io/File;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/io/File;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOption$15;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOption$15;->val$file:Ljava/io/File;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public createSuccess(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOption$15;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOption$15;->val$file:Ljava/io/File;

    .line 4
    .line 5
    invoke-static {v0, p1, v1}, Lcom/auraudio/music/tools/AudioOption;->access$400(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/io/File;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
