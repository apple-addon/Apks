.class public Lcom/apple/android/music/video/VideoDetailFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"


# static fields
.field public static final h:Ljava/util/ArrayList;


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Lcom/apple/android/music/common/views/Loader;

.field public e:Landroidx/recyclerview/widget/RecyclerView;

.field public final f:Lcom/apple/android/music/model/PageModule;

.field public g:Lcom/apple/android/music/model/CollectionItemView;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/video/VideoDetailFragment;->h:Ljava/util/ArrayList;

    .line 7
    .line 8
    new-instance v1, Lh8/a;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const v3, 0x7f0a0622

    .line 12
    .line 13
    .line 14
    const v4, 0x7f0a0656

    .line 15
    .line 16
    .line 17
    invoke-direct {v1, v3, v4, v2}, Lh8/a;-><init>(III)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/model/PageModule;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/apple/android/music/model/PageModule;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/video/VideoDetailFragment;->f:Lcom/apple/android/music/model/PageModule;

    .line 10
    .line 11
    return-void
.end method

.method public static r1(Lcom/apple/android/music/video/VideoDetailFragment;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;)Lcom/apple/android/music/model/PageModule;
    .locals 1

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    new-instance p0, Lcom/apple/android/music/model/PageModule;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/model/PageModule;-><init>()V

    .line 6
    .line 7
    .line 8
    const/16 v0, 0x146

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p3}, Lcom/apple/android/music/model/PageModule;->setTitle(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/PageModule;->setContentIds(Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    new-instance p3, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Ljava/lang/String;

    .line 39
    .line 40
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 45
    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    invoke-virtual {p3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-virtual {p3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-nez p1, :cond_2

    .line 57
    .line 58
    invoke-virtual {p0, p3}, Lcom/apple/android/music/model/PageModule;->setContentItems(Ljava/util/List;)V

    .line 59
    .line 60
    .line 61
    return-object p0

    .line 62
    :cond_2
    const/4 p0, 0x0

    .line 63
    return-object p0
.end method


# virtual methods
.method public final autoPlayContent()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/video/VideoDetailFragment;->g:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 v1, 0x0

    .line 10
    new-array v1, v1, [Landroid/util/Pair;

    .line 11
    .line 12
    invoke-static {v0, p0, v1}, Lcom/apple/android/music/player/L0;->u(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;[Landroid/util/Pair;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final getCallback()Lcom/apple/android/music/common/I0$b;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final getMetricPageDetails()Ljava/util/HashMap;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/video/VideoDetailFragment;->g:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/video/VideoDetailFragment;->g:Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string v1, "name"

    .line 17
    .line 18
    invoke-virtual {v0, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_0
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMetricPageDetails()Ljava/util/HashMap;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/video/VideoDetailFragment;->a:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMetricPageId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/figarometrics/events/Event$PageType;->MusicVideo:Lcom/apple/android/music/figarometrics/events/Event$PageType;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/video/VideoDetailFragment;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTitleScrollListenerViewBundles()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lh8/a;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/video/VideoDetailFragment;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isMetricImpressionEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string p1, "music_video_detail"

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->pushPlayActivityFeatureName(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const-string v0, "url"

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/apple/android/music/video/VideoDetailFragment;->b:Ljava/lang/String;

    .line 28
    .line 29
    const-string v0, "titleOfPage"

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Lcom/apple/android/music/video/VideoDetailFragment;->c:Ljava/lang/String;

    .line 36
    .line 37
    const-string v0, "adamId"

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Lcom/apple/android/music/video/VideoDetailFragment;->a:Ljava/lang/String;

    .line 44
    .line 45
    :cond_0
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 5
    .line 6
    const v0, 0x7f0d0795

    .line 7
    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lq8/If;

    .line 15
    .line 16
    iget-object p2, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 17
    .line 18
    const p3, 0x7f0a040b

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    check-cast p2, Lcom/apple/android/music/common/views/Loader;

    .line 26
    .line 27
    iput-object p2, p0, Lcom/apple/android/music/video/VideoDetailFragment;->d:Lcom/apple/android/music/common/views/Loader;

    .line 28
    .line 29
    iget-object p2, p1, Lq8/If;->Y:Landroidx/recyclerview/widget/RecyclerView;

    .line 30
    .line 31
    iput-object p2, p0, Lcom/apple/android/music/video/VideoDetailFragment;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 32
    .line 33
    invoke-virtual {p2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 34
    .line 35
    .line 36
    new-instance p2, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 37
    .line 38
    iget-object p3, p0, Lcom/apple/android/music/video/VideoDetailFragment;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 39
    .line 40
    invoke-virtual {p3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    const/4 p3, 0x1

    .line 44
    invoke-direct {p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;->v1(I)V

    .line 48
    .line 49
    .line 50
    iget-object p3, p0, Lcom/apple/android/music/video/VideoDetailFragment;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 51
    .line 52
    invoke-virtual {p3, p2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/video/VideoDetailFragment;->reload()V

    .line 56
    .line 57
    .line 58
    iget-object p0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 59
    .line 60
    return-object p0
.end method

.method public final reload()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->initLoadContent()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/video/VideoDetailFragment;->d:Lcom/apple/android/music/common/views/Loader;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/views/Loader;->e(Z)V

    .line 11
    .line 12
    .line 13
    new-instance v0, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/video/VideoDetailFragment;->b:Ljava/lang/String;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    const-class v3, Lcom/apple/android/music/model/VideoPageResponse;

    .line 22
    .line 23
    invoke-static {v1, v2, v2, v3}, Lkb/f;->a(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/Map;Ljava/lang/Class;)LMh/m;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    new-instance v2, Lhc/a;

    .line 28
    .line 29
    invoke-direct {v2, p0, v0}, Lhc/a;-><init>(Lcom/apple/android/music/video/VideoDetailFragment;Ljava/util/ArrayList;)V

    .line 30
    .line 31
    .line 32
    new-instance v0, LA6/c;

    .line 33
    .line 34
    invoke-direct {v0, p0}, LA6/c;-><init>(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v1, v2, v0}, Lcom/apple/android/music/common/fragment/a;->bindToUIAndSubscribeSingle(Lzh/m;LDh/e;LDh/e;)LAh/b;

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method
