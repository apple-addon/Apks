.class public Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/SongCounter$ICount;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity;->p(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public count()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity;->b:Lt5/O;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity;->e:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    invoke-interface {v1, v0}, Lt5/O;->getSongCount(Lcom/auraudio/music/smartplayer/medialist/MediaList;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method

.method public update(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity;

    .line 19
    .line 20
    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity;->C3(Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity;I)V

    .line 21
    .line 22
    .line 23
    :cond_1
    :goto_0
    return-void
.end method
