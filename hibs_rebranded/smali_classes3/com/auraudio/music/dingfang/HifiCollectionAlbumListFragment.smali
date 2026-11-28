.class public Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;
.super LM6/y;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;,
        Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MOnItemClickListener;,
        Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "updateData"

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private albumId:J

.field private albumList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation
.end field

.field private arrayMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lorg/json/JSONArray;",
            ">;"
        }
    .end annotation
.end field

.field private count:I

.field private isLoading:Z

.field private lastResultCount:I

.field private mContext:Landroid/content/Context;

.field private mOnItemClickListener:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MOnItemClickListener;

.field private mPlayerEventListener:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;

.field private myListViewAdapter:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;

.field private singerclassify_lv:Landroid/widget/ListView;

.field private singerclassify_mBar:Landroid/widget/ProgressBar;

.field private startPos:I

.field private textView:Landroid/widget/TextView;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LM6/y;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->startPos:I

    .line 6
    .line 7
    const/16 v1, 0x1e

    .line 8
    .line 9
    iput v1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->count:I

    .line 10
    .line 11
    const/4 v1, -0x1

    .line 12
    iput v1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->lastResultCount:I

    .line 13
    .line 14
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->isLoading:Z

    .line 15
    .line 16
    const-wide/16 v0, -0x1

    .line 17
    .line 18
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->albumId:J

    .line 19
    .line 20
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->arrayMap:Ljava/util/Map;

    .line 26
    .line 27
    new-instance v0, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->albumList:Ljava/util/List;

    .line 33
    .line 34
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->isLoading:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->lastResultCount:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$102(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->lastResultCount:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->albumId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic access$1102(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->albumId:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;Lcom/auraudio/music/dingfang/CollectionAlbumInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->startTrackListActivity(Lcom/auraudio/music/dingfang/CollectionAlbumInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1500(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->myListViewAdapter:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->count:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->updateData(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->singerclassify_mBar:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->startPos:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->arrayMap:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->albumList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->onRequestSuccess(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$900(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->onRequestFailed()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const v0, 0x7f08048f

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, LI2/f;->x0(I)LI2/f;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1, p2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method private onRequestFailed()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->singerclassify_lv:Landroid/widget/ListView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->singerclassify_mBar:Landroid/widget/ProgressBar;

    .line 8
    .line 9
    const/16 v2, 0x8

    .line 10
    .line 11
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->albumList:Ljava/util/List;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->textView:Landroid/widget/TextView;

    .line 26
    .line 27
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->textView:Landroid/widget/TextView;

    .line 32
    .line 33
    const-string v2, "\u5f53\u524d\u65e0\u6536\u85cf\u4e13\u8f91"

    .line 34
    .line 35
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->textView:Landroid/widget/TextView;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 41
    .line 42
    .line 43
    :goto_1
    iput-boolean v1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->isLoading:Z

    .line 44
    .line 45
    return-void
.end method

.method private onRequestSuccess(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->myListViewAdapter:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;->access$1000(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->singerclassify_lv:Landroid/widget/ListView;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->singerclassify_mBar:Landroid/widget/ProgressBar;

    .line 13
    .line 14
    const/16 v2, 0x8

    .line 15
    .line 16
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->textView:Landroid/widget/TextView;

    .line 29
    .line 30
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->textView:Landroid/widget/TextView;

    .line 35
    .line 36
    const-string v0, "\u5f53\u524d\u65e0\u6536\u85cf\u4e13\u8f91"

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->textView:Landroid/widget/TextView;

    .line 42
    .line 43
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 44
    .line 45
    .line 46
    :goto_1
    iput-boolean v1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->isLoading:Z

    .line 47
    .line 48
    return-void
.end method

.method private registerEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private startTrackListActivity(Lcom/auraudio/music/dingfang/CollectionAlbumInfo;)V
    .locals 4

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-class v2, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/CollectionAlbumInfo;->albumId()J

    .line 18
    .line 19
    .line 20
    move-result-wide v2

    .line 21
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string p1, ""

    .line 25
    .line 26
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const-string v1, "contentid"

    .line 34
    .line 35
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private unregisterEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private updateData(Z)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->isLoading:Z

    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->startPos:I

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->arrayMap:Ljava/util/Map;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->singerclassify_mBar:Landroid/widget/ProgressBar;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->albumList:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    iput p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->startPos:I

    .line 27
    .line 28
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->getInstance()Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->startPos:I

    .line 33
    .line 34
    iget v1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->count:I

    .line 35
    .line 36
    new-instance v2, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$2;

    .line 37
    .line 38
    invoke-direct {v2, p0}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$2;-><init>(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, v0, v1, v2}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->getAlbumCollection(IILcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestJSONArrayDataListener;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0

    .line 1
    const p2, 0x7f0d0293

    .line 2
    .line 3
    .line 4
    const/4 p3, 0x0

    .line 5
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->mContext:Landroid/content/Context;

    .line 14
    .line 15
    const p2, 0x7f0a07bf

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    check-cast p2, Landroid/widget/ListView;

    .line 23
    .line 24
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->singerclassify_lv:Landroid/widget/ListView;

    .line 25
    .line 26
    const p2, 0x7f0a0897

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    check-cast p2, Landroid/widget/TextView;

    .line 34
    .line 35
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->textView:Landroid/widget/TextView;

    .line 36
    .line 37
    const p2, 0x7f0a07c0

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    check-cast p2, Landroid/widget/ProgressBar;

    .line 45
    .line 46
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->singerclassify_mBar:Landroid/widget/ProgressBar;

    .line 47
    .line 48
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->textView:Landroid/widget/TextView;

    .line 49
    .line 50
    const/16 p3, 0x8

    .line 51
    .line 52
    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 53
    .line 54
    .line 55
    new-instance p2, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;

    .line 56
    .line 57
    invoke-direct {p2, p0}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;-><init>(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)V

    .line 58
    .line 59
    .line 60
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->myListViewAdapter:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MyListViewAdapter;

    .line 61
    .line 62
    iget-object p3, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->singerclassify_lv:Landroid/widget/ListView;

    .line 63
    .line 64
    invoke-virtual {p3, p2}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 65
    .line 66
    .line 67
    new-instance p2, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MOnItemClickListener;

    .line 68
    .line 69
    invoke-direct {p2, p0}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MOnItemClickListener;-><init>(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)V

    .line 70
    .line 71
    .line 72
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->mOnItemClickListener:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$MOnItemClickListener;

    .line 73
    .line 74
    iget-object p3, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->singerclassify_lv:Landroid/widget/ListView;

    .line 75
    .line 76
    invoke-virtual {p3, p2}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 77
    .line 78
    .line 79
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->registerEventBus()V

    .line 80
    .line 81
    .line 82
    const/4 p2, 0x1

    .line 83
    invoke-direct {p0, p2}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->updateData(Z)V

    .line 84
    .line 85
    .line 86
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->singerclassify_lv:Landroid/widget/ListView;

    .line 87
    .line 88
    new-instance p3, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$1;

    .line 89
    .line 90
    invoke-direct {p3, p0}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$1;-><init>(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p2, p3}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 94
    .line 95
    .line 96
    new-instance p2, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;

    .line 97
    .line 98
    iget-object p3, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->mContext:Landroid/content/Context;

    .line 99
    .line 100
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;-><init>(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;Landroid/content/Context;)V

    .line 101
    .line 102
    .line 103
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->mPlayerEventListener:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;

    .line 104
    .line 105
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    iget-object p3, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->mPlayerEventListener:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;

    .line 110
    .line 111
    invoke-virtual {p2, p3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->addOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 112
    .line 113
    .line 114
    return-object p1
.end method

.method public onDestroyView()V
    .locals 2

    .line 1
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->unregisterEventBus()V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->mPlayerEventListener:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->removeOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiCollectionMessage;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiCollectionMessage;->getType()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    sget v0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->COLLECTION_ALBUM:I

    .line 6
    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->updateData(Z)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method
