.class public Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;",
        "LYb/f;",
        "LN8/q;",
        "<init>",
        "()V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic l:I


# instance fields
.field public a:Lcom/apple/android/music/common/ActivityViewModel;

.field public b:Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

.field public c:Lcom/apple/android/music/common/ActivityViewModel;

.field public d:Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

.field public e:Lcom/apple/android/music/library/model/LibraryState;

.field public final f:Landroidx/lifecycle/d0;

.field public final g:Landroidx/lifecycle/d0;

.field public h:Landroid/view/View;

.field public j:Landroid/widget/RelativeLayout;

.field public final k:Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$a;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 5
    .line 6
    const-class v1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v2, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$b;

    .line 13
    .line 14
    invoke-direct {v2, p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$b;-><init>(Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;)V

    .line 15
    .line 16
    .line 17
    new-instance v3, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$c;

    .line 18
    .line 19
    invoke-direct {v3, p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$c;-><init>(Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;)V

    .line 20
    .line 21
    .line 22
    new-instance v4, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$d;

    .line 23
    .line 24
    invoke-direct {v4, p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$d;-><init>(Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iput-object v1, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->f:Landroidx/lifecycle/d0;

    .line 32
    .line 33
    new-instance v1, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$e;

    .line 34
    .line 35
    invoke-direct {v1, p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$e;-><init>(Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;)V

    .line 36
    .line 37
    .line 38
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 39
    .line 40
    new-instance v3, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$f;

    .line 41
    .line 42
    invoke-direct {v3, v1}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$f;-><init>(Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$e;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const-class v2, Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    new-instance v2, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$g;

    .line 56
    .line 57
    invoke-direct {v2, v1}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$g;-><init>(Lai/k;)V

    .line 58
    .line 59
    .line 60
    new-instance v3, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$h;

    .line 61
    .line 62
    invoke-direct {v3, v1}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$h;-><init>(Lai/k;)V

    .line 63
    .line 64
    .line 65
    new-instance v4, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$i;

    .line 66
    .line 67
    invoke-direct {v4, p0, v1}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$i;-><init>(Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;Lai/k;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p0, v0, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iput-object v0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->g:Landroidx/lifecycle/d0;

    .line 75
    .line 76
    new-instance v0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$a;

    .line 77
    .line 78
    invoke-direct {v0, p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$a;-><init>(Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;)V

    .line 79
    .line 80
    .line 81
    iput-object v0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->k:Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$a;

    .line 82
    .line 83
    return-void
.end method


# virtual methods
.method public PageContent(Lz0/n;I)V
    .locals 0

    .line 1
    const p0, 0x3d6dd17a

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p1}, Lz0/n;->J()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    sget-object p0, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 12
    .line 13
    :cond_0
    return-object p0
.end method

.method public getEditPlaylistSessionTrackCount()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getMetricImpressionLogger()LN8/d;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getMetricPage()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getMetricPageDetails()Ljava/util/HashMap;
    .locals 0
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
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getMetricPageSearchTerm()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, ""

    .line 2
    .line 3
    return-object p0
.end method

.method public getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getMetricPageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getOpenUrl()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getPlaylistSession()LJ9/a;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->c:Lcom/apple/android/music/common/ActivityViewModel;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x20

    .line 6
    .line 7
    const-class v1, LJ9/a;

    .line 8
    .line 9
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, LJ9/a;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public getRefApp()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getRefUrl()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, ""

    .line 2
    .line 3
    return-object p0
.end method

.method public final initViewModels()V
    .locals 2

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    instance-of v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    instance-of v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    instance-of v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    instance-of v0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    :cond_0
    move-object v0, p0

    .line 22
    check-cast v0, LDa/a;

    .line 23
    .line 24
    invoke-super {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->initViewModels()V

    .line 25
    .line 26
    .line 27
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->f:Landroidx/lifecycle/d0;

    .line 28
    .line 29
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 34
    .line 35
    iput-object v1, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->a:Lcom/apple/android/music/common/ActivityViewModel;

    .line 36
    .line 37
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 42
    .line 43
    iput-object v0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->c:Lcom/apple/android/music/common/ActivityViewModel;

    .line 44
    .line 45
    iget-object v0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->g:Landroidx/lifecycle/d0;

    .line 46
    .line 47
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

    .line 52
    .line 53
    iput-object v0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->d:Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

    .line 54
    .line 55
    return-void
.end method

.method public final isAddMusicToPlaylistMode()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->c:Lcom/apple/android/music/common/ActivityViewModel;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isAddMusicMode()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public final isDownloadedMusicMode()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->c:Lcom/apple/android/music/common/ActivityViewModel;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isDownloadMode()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public isMetricEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public isMetricImpressionEnabled()Z
    .locals 0

    .line 1
    instance-of p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 2
    .line 3
    return p0
.end method

.method public isPageReadyForMetric()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public observeChangesForNavigationFragment()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesForNavigationFragment()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$observeChangesForNavigationFragment$1;

    .line 16
    .line 17
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$observeChangesForNavigationFragment$1;-><init>(Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;Landroidx/lifecycle/C;)V

    .line 18
    .line 19
    .line 20
    const/16 v1, 0x2d

    .line 21
    .line 22
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    new-instance v2, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$observeChangesForNavigationFragment$2;

    .line 34
    .line 35
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$observeChangesForNavigationFragment$2;-><init>(Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;Landroidx/lifecycle/C;)V

    .line 36
    .line 37
    .line 38
    const/16 v1, 0x2e

    .line 39
    .line 40
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 41
    .line 42
    .line 43
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 44
    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    new-instance v2, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$observeChangesForNavigationFragment$3;

    .line 52
    .line 53
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$observeChangesForNavigationFragment$3;-><init>(Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;Landroidx/lifecycle/C;)V

    .line 54
    .line 55
    .line 56
    const/16 v1, 0x3f

    .line 57
    .line 58
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 59
    .line 60
    .line 61
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryStateLiveResult()Landroidx/lifecycle/H;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    new-instance v2, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$observeChangesForNavigationFragment$4;

    .line 74
    .line 75
    invoke-direct {v2, p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$observeChangesForNavigationFragment$4;-><init>(Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onAttach(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onAttach(Landroid/content/Context;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 10
    .line 11
    if-nez p1, :cond_3

    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    :goto_0
    if-eqz p1, :cond_1

    .line 18
    .line 19
    instance-of v0, p1, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    :goto_1
    if-nez p1, :cond_2

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->g:Landroidx/lifecycle/d0;

    .line 33
    .line 34
    invoke-virtual {p1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

    .line 39
    .line 40
    iput-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 41
    .line 42
    invoke-virtual {p1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

    .line 47
    .line 48
    iput-object p1, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->b:Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

    .line 49
    .line 50
    :cond_3
    :goto_2
    return-void
.end method

.method public final onCollectionsDownloadedRefresh()V
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;

    .line 2
    .line 3
    const-wide/16 v1, -0x1

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    invoke-direct {v0, v3, v1, v2, v4}, Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;-><init>(IJLjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->onSetOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroy()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->a:Lcom/apple/android/music/common/ActivityViewModel;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->c:Lcom/apple/android/music/common/ActivityViewModel;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->d:Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

    .line 10
    .line 11
    return-void
.end method

.method public onDestroyView()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p0}, Lcom/apple/android/music/viewmodel/d;->clearAllObservers(Landroidx/lifecycle/C;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->b:Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->h:Landroid/view/View;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->k:Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$a;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    if-eqz p0, :cond_2

    .line 35
    .line 36
    const v0, 0x7f0a036e

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    if-eqz p0, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    if-eqz p0, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0, v1}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 52
    .line 53
    .line 54
    :cond_2
    return-void
.end method

.method public onRemoveFromLibraryFailedMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSetOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;)V
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onStop()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/apple/android/music/download/controller/a;->u(Lt8/c;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final postAndNotifyActivityAttributeChange(ILjava/lang/Object;)V
    .locals 1

    .line 1
    const-string v0, "payload"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->shouldNotify()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->a:Lcom/apple/android/music/common/ActivityViewModel;

    .line 14
    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/viewmodel/c;->setAndPostAttributeChange(ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    :goto_0
    return-void
.end method

.method public s1()V
    .locals 0

    .line 1
    return-void
.end method

.method public final setAndNotifyActivityAttributeChange(ILjava/lang/Object;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->shouldNotify()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->a:Lcom/apple/android/music/common/ActivityViewModel;

    .line 9
    .line 10
    if-eqz p0, :cond_1

    .line 11
    .line 12
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/viewmodel/c;->setAndNotifyAttributeChange(ILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    :cond_1
    :goto_0
    return-void
.end method

.method public final setIsShowLibrarySectionEditMode(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->a:Lcom/apple/android/music/common/ActivityViewModel;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/16 v0, 0x47

    .line 10
    .line 11
    invoke-interface {p0, v0, p1}, Lcom/apple/android/music/viewmodel/c;->notifyEvent(ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public setPageReadyForMetric(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final shouldNotify()Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v2

    .line 14
    :goto_0
    const/4 v1, 0x0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    return v1

    .line 18
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Z0()Lcom/apple/android/music/common/BaseActivityFragment;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {v0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Y0()Lcom/apple/android/music/common/BaseActivityFragment;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    if-eq v3, v4, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    if-eq v0, v4, :cond_2

    .line 37
    .line 38
    if-eq v3, p0, :cond_2

    .line 39
    .line 40
    if-eq v0, p0, :cond_2

    .line 41
    .line 42
    return v1

    .line 43
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const/4 v3, 0x1

    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    if-eqz v0, :cond_3

    .line 55
    .line 56
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-ne v0, v3, :cond_3

    .line 61
    .line 62
    return v1

    .line 63
    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-eqz v0, :cond_5

    .line 68
    .line 69
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    if-eqz v0, :cond_4

    .line 74
    .line 75
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    :cond_4
    if-eqz v2, :cond_5

    .line 80
    .line 81
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    if-eqz p0, :cond_5

    .line 86
    .line 87
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    if-eqz p0, :cond_5

    .line 92
    .line 93
    invoke-static {p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 94
    .line 95
    .line 96
    move-result p0

    .line 97
    if-ne p0, v3, :cond_5

    .line 98
    .line 99
    return v1

    .line 100
    :cond_5
    return v3
.end method

.method public t1()V
    .locals 0

    .line 1
    return-void
.end method

.method public u1()V
    .locals 0

    .line 1
    return-void
.end method

.method public final v1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->h:Landroid/view/View;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->k:Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$a;

    .line 15
    .line 16
    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    :goto_0
    return-void
.end method
