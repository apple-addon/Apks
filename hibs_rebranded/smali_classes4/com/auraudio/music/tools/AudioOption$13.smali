.class Lcom/auraudio/music/tools/AudioOption$13;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/AudioOption$AddToPlaylistOfCreate;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOption;->createplaylist(Landroid/content/Context;Ljava/util/List;Landroid/database/Cursor;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$cursor:Landroid/database/Cursor;

.field final synthetic val$mSelectedItem:Ljava/util/List;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/List;Landroid/database/Cursor;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOption$13;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOption$13;->val$mSelectedItem:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/AudioOption$13;->val$cursor:Landroid/database/Cursor;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public createSuccess(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOption$13;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOption$13;->val$mSelectedItem:Ljava/util/List;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/tools/AudioOption$13;->val$cursor:Landroid/database/Cursor;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-static {v0, p1, v3, v1, v2}, Lcom/auraudio/music/tools/AudioOption;->access$700(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Ljava/util/List;Landroid/database/Cursor;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
