.class Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;
.super Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyPlayListViewAdapter"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter$PlayListViewHolder;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter<",
        "Landroidx/recyclerview/widget/RecyclerView$E;",
        ">;",
        "Landroid/view/View$OnClickListener;"
    }
.end annotation


# instance fields
.field private onClickListener:Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$OnClickItemListener;

.field private resourceList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;->resourceList:Ljava/util/List;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;->setData(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private setData(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;->resourceList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;->resourceList:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;->resourceList:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public getItemId(I)J
    .locals 2

    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 4

    .line 1
    check-cast p1, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter$PlayListViewHolder;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;->resourceList:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;

    .line 10
    .line 11
    iget-object v1, p1, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter$PlayListViewHolder;->playlist_title_tv:Landroid/widget/TextView;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p1, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter$PlayListViewHolder;->playlist_item_count:Landroid/widget/TextView;

    .line 21
    .line 22
    new-instance v2, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v3, "\u5171"

    .line 28
    .line 29
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;->getTrackstotal()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v3, "\u9996"

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;->getBigimg()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget-object v2, p1, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter$PlayListViewHolder;->playlist_img_iv:Landroid/widget/ImageView;

    .line 58
    .line 59
    invoke-static {v1, v0, v2}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->access$1200(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 60
    .line 61
    .line 62
    iget-object p1, p1, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter$PlayListViewHolder;->view_content:Landroid/view/View;

    .line 63
    .line 64
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-virtual {p1, p2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;->onClickListener:Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$OnClickItemListener;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;->resourceList:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;

    .line 22
    .line 23
    invoke-interface {v0, p1}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$OnClickItemListener;->onItemClick(Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const p2, 0x7f0d0191

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 20
    .line 21
    .line 22
    new-instance p2, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter$PlayListViewHolder;

    .line 23
    .line 24
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter$PlayListViewHolder;-><init>(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;Landroid/view/View;)V

    .line 25
    .line 26
    .line 27
    return-object p2
.end method

.method public setOnItemClickListener(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$OnClickItemListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;->onClickListener:Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$OnClickItemListener;

    .line 2
    .line 3
    return-void
.end method
