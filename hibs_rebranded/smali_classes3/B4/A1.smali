.class public final synthetic LB4/A1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/medialist/MediaList;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LB4/A1;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 5
    .line 6
    iput-object p2, p0, LB4/A1;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LB4/A1;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 2
    .line 3
    iget-object v1, p0, LB4/A1;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->u3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
