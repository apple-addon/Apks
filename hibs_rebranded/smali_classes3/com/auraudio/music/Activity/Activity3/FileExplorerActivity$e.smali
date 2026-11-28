.class public Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$e;
.super Landroidx/recyclerview/widget/RecyclerView$t;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->k4()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b4(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)Lcom/auraudio/music/ui/widgets/PlayPositioningView;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {v0, p1, p2}, Lt5/v;->onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method
