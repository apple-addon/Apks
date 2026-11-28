.class public Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment$a;
    }
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/common/views/ViewPagerSlidingTab;

.field public b:Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment$a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final getOptionsMenuLayout()I
    .locals 0

    .line 1
    const p0, 0x7f0f000a

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    const p3, 0x7f0d023a

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Landroid/view/ViewGroup;

    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 15
    .line 16
    const p2, 0x7f0a088e

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    check-cast p2, Landroidx/viewpager/widget/ViewPager;

    .line 24
    .line 25
    const p3, 0x7f0a0890

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lcom/apple/android/music/common/views/ViewPagerSlidingTab;

    .line 33
    .line 34
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment;->a:Lcom/apple/android/music/common/views/ViewPagerSlidingTab;

    .line 35
    .line 36
    const/4 p3, 0x1

    .line 37
    invoke-virtual {p1, p3}, Lcom/apple/android/music/common/views/q0;->setNonAlphaUnselectedTab(Z)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment;->b:Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment$a;

    .line 41
    .line 42
    if-nez p1, :cond_0

    .line 43
    .line 44
    new-instance p1, Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment$a;

    .line 45
    .line 46
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment$a;-><init>(Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment;Landroidx/fragment/app/G;)V

    .line 51
    .line 52
    .line 53
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment;->b:Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment$a;

    .line 54
    .line 55
    :cond_0
    new-instance p1, Lcom/apple/android/music/library/fragments/d0;

    .line 56
    .line 57
    invoke-direct {p1, p0}, Lcom/apple/android/music/library/fragments/d0;-><init>(Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p2, p1}, Landroidx/viewpager/widget/ViewPager;->b(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Ly5/a;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    if-nez p1, :cond_1

    .line 68
    .line 69
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment;->b:Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment$a;

    .line 70
    .line 71
    if-eqz p1, :cond_1

    .line 72
    .line 73
    invoke-virtual {p2, p1}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Ly5/a;)V

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment;->a:Lcom/apple/android/music/common/views/ViewPagerSlidingTab;

    .line 77
    .line 78
    invoke-virtual {p1, p2}, Lcom/apple/android/music/common/views/q0;->setViewPager(Landroidx/viewpager/widget/ViewPager;)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment;->b:Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment$a;

    .line 82
    .line 83
    iget p1, p1, Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment$a;->g:I

    .line 84
    .line 85
    if-gt p1, p3, :cond_1

    .line 86
    .line 87
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment;->a:Lcom/apple/android/music/common/views/ViewPagerSlidingTab;

    .line 88
    .line 89
    const/16 p2, 0x8

    .line 90
    .line 91
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 92
    .line 93
    .line 94
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment;->b:Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment$a;

    .line 95
    .line 96
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    const-string p1, "episodes"

    .line 100
    .line 101
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->pushPlayActivityFeatureName(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    const-string p2, "num"

    .line 109
    .line 110
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    const-string p2, "intent_key_library_detail_title"

    .line 118
    .line 119
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 123
    .line 124
    return-object p0
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 2

    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0a06cc

    .line 6
    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->setIsShowLibrarySectionEditMode(Z)V

    .line 12
    .line 13
    .line 14
    return p1

    .line 15
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public final onPrepareOptionsMenu(Landroid/view/Menu;)V
    .locals 1

    .line 1
    invoke-static {}, LA/b;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    const p0, 0x7f0a06cc

    .line 24
    .line 25
    .line 26
    invoke-interface {p1, p0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    if-eqz p0, :cond_0

    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    invoke-interface {p0, p1}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lcom/apple/android/music/library/fragments/h;->a:Lcom/apple/android/music/library/fragments/h;

    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    const p1, 0x7f0a03f4

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Landroidx/compose/ui/platform/ComposeView;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    sget-object p1, Lp1/i1$c;->a:Lp1/i1$c;

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 26
    .line 27
    .line 28
    sget-object p1, Lcom/apple/android/music/library/fragments/a;->b:LH0/h;

    .line 29
    .line 30
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method
