.class public Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity$c;
.super Landroidx/recyclerview/widget/RecyclerView$t;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity;->D3()V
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
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$t;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity;->B3(Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity;)Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1, p2}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->onScrollStateChanged(Landroid/widget/AbsListView;I)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/auraudio/music/Activity/Activity3/PrivateCloudExplorerActivity;->b:Lt5/O;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {v0, p1, p2}, Lt5/O;->onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method
