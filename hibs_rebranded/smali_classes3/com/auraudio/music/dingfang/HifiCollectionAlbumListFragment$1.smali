.class Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AbsListView$OnScrollListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$1;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onScroll(Landroid/widget/AbsListView;III)V
    .locals 0

    return-void
.end method

.method public onScrollStateChanged(Landroid/widget/AbsListView;I)V
    .locals 2

    .line 1
    if-nez p2, :cond_1

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$1;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 4
    .line 5
    invoke-static {p2}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$000(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/4 v0, 0x0

    .line 10
    if-nez p2, :cond_0

    .line 11
    .line 12
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$1;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 13
    .line 14
    invoke-static {p2}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$100(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$1;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 19
    .line 20
    invoke-static {v1}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$200(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-ne p2, v1, :cond_0

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getCount()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    mul-int/lit8 v1, v1, 0x2

    .line 35
    .line 36
    div-int/lit8 v1, v1, 0x3

    .line 37
    .line 38
    if-lt p2, v1, :cond_0

    .line 39
    .line 40
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$1;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 41
    .line 42
    invoke-static {p2, v0}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$300(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;Z)V

    .line 43
    .line 44
    .line 45
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$1;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 46
    .line 47
    invoke-static {p2}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$000(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)Z

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    if-eqz p2, :cond_1

    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getCount()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    add-int/lit8 p1, p1, -0x3

    .line 62
    .line 63
    if-lt p2, p1, :cond_1

    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$1;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 66
    .line 67
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$400(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)Landroid/widget/ProgressBar;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 72
    .line 73
    .line 74
    :cond_1
    return-void
.end method
