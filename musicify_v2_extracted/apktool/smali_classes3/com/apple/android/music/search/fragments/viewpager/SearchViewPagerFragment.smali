.class public final Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;
.super LDa/a;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;",
        "LDa/a;",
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
.field public static final synthetic k0:I


# instance fields
.field public f0:Landroidx/viewpager2/widget/ViewPager2;

.field public g0:Lcom/apple/android/music/search/a;

.field public h0:Lcom/google/android/material/tabs/TabLayout;

.field public i0:I

.field public j0:Lcom/google/android/material/tabs/c;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LDa/a;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final B1()Lt8/c;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->I1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->h0:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 19
    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->getContainerDownloadProgressListener()Lt8/c;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_0
    return-object v1

    .line 28
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    const/4 v2, 0x1

    .line 37
    if-ne v0, v2, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->J1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    if-eqz p0, :cond_2

    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 46
    .line 47
    if-eqz p0, :cond_2

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->getContainerDownloadProgressListener()Lt8/c;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0

    .line 54
    :cond_2
    return-object v1
.end method

.method public final I1()Lcom/apple/android/music/search/fragments/viewpager/b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "f0"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    check-cast p0, Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public final J1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "f1"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    check-cast p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public final K1(I)Landroid/widget/LinearLayout$LayoutParams;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x11

    .line 10
    .line 11
    const/4 v2, -0x2

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    new-instance p0, Landroid/widget/LinearLayout$LayoutParams;

    .line 15
    .line 16
    const/4 p1, -0x1

    .line 17
    invoke-direct {p0, p1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 18
    .line 19
    .line 20
    iput v1, p0, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    const/4 v0, 0x2

    .line 24
    if-ne p1, v0, :cond_1

    .line 25
    .line 26
    invoke-static {}, Lcom/apple/android/music/utils/f1;->g()Landroid/util/DisplayMetrics;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    iget p0, p0, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 31
    .line 32
    invoke-static {p0}, Ljava/lang/Math;->abs(I)I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-static {}, Lcom/apple/android/music/utils/f1;->g()Landroid/util/DisplayMetrics;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget p1, p1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 42
    .line 43
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    int-to-float v0, v0

    .line 48
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    const v3, 0x7f07013a

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    mul-float/2addr p0, v0

    .line 60
    float-to-int p0, p0

    .line 61
    sub-int p0, p1, p0

    .line 62
    .line 63
    :goto_0
    new-instance p1, Landroid/widget/LinearLayout$LayoutParams;

    .line 64
    .line 65
    invoke-direct {p1, p0, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 66
    .line 67
    .line 68
    iput v1, p1, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 69
    .line 70
    return-object p1
.end method

.method public final getMetricPage()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Search_SearchHints"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Search"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "SearchHints"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Search"

    .line 2
    .line 3
    return-object p0
.end method

.method public final isMetricEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V
    .locals 2

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->I1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    if-eqz p0, :cond_2

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->h0:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 23
    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void

    .line 30
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    const/4 v1, 0x1

    .line 39
    if-ne v0, v1, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->J1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-eqz p0, :cond_2

    .line 46
    .line 47
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 48
    .line 49
    if-eqz p0, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V

    .line 52
    .line 53
    .line 54
    :cond_2
    return-void
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    .line 1
    const-string v0, "newConfig"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 7
    .line 8
    .line 9
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->K1(I)Landroid/widget/LinearLayout$LayoutParams;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    const p0, 0x7f0d025a

    .line 10
    .line 11
    .line 12
    const/4 p3, 0x0

    .line 13
    invoke-virtual {p1, p0, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final onDestroyView()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->j0:Lcom/google/android/material/tabs/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-boolean v2, v0, Lcom/google/android/material/tabs/c;->g:Z

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    if-ne v2, v3, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/google/android/material/tabs/c;->b()V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->j0:Lcom/google/android/material/tabs/c;

    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroidx/viewpager2/widget/ViewPager2;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    iput-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->g0:Lcom/apple/android/music/search/a;

    .line 24
    .line 25
    iput-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->h0:Lcom/google/android/material/tabs/TabLayout;

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 28
    .line 29
    invoke-super {p0}, LDa/a;->onDestroyView()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final onRemoveFromLibraryFailedMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V
    .locals 2

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->I1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    if-eqz p0, :cond_2

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->h0:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 23
    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->onRemoveFromLibraryFailedMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void

    .line 30
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    const/4 v1, 0x1

    .line 39
    if-ne v0, v1, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->J1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-eqz p0, :cond_2

    .line 46
    .line 47
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 48
    .line 49
    if-eqz p0, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->onRemoveFromLibraryFailedMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V

    .line 52
    .line 53
    .line 54
    :cond_2
    return-void
.end method

.method public final onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 2

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->I1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    if-eqz p0, :cond_2

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->h0:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 23
    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void

    .line 30
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    const/4 v1, 0x1

    .line 39
    if-ne v0, v1, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->J1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-eqz p0, :cond_2

    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->J1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    if-eqz p0, :cond_2

    .line 52
    .line 53
    sget-object v0, Lz9/f;->TOP_RESULTS:Lz9/f;

    .line 54
    .line 55
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->removeItemForSearchSection(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;Lz9/f;)V

    .line 56
    .line 57
    .line 58
    :cond_2
    return-void
.end method

.method public final onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
    .locals 2

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->I1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    if-eqz p0, :cond_2

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->h0:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 23
    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void

    .line 30
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    const/4 v1, 0x1

    .line 39
    if-ne v0, v1, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->J1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-eqz p0, :cond_2

    .line 46
    .line 47
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 48
    .line 49
    if-eqz p0, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V

    .line 52
    .line 53
    .line 54
    :cond_2
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, LDa/a;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    const p2, 0x7f0a088e

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    const-string v0, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2"

    .line 17
    .line 18
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    check-cast p2, Landroidx/viewpager2/widget/ViewPager2;

    .line 22
    .line 23
    iput-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 24
    .line 25
    const p2, 0x7f0a0959

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    const-string v0, "null cannot be cast to non-null type android.widget.LinearLayout"

    .line 33
    .line 34
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    check-cast p2, Landroid/widget/LinearLayout;

    .line 38
    .line 39
    const p2, 0x7f0a0a9a

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Lcom/google/android/material/tabs/TabLayout;

    .line 47
    .line 48
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->h0:Lcom/google/android/material/tabs/TabLayout;

    .line 49
    .line 50
    if-eqz p1, :cond_0

    .line 51
    .line 52
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    const v0, 0x7f0705ab

    .line 57
    .line 58
    .line 59
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 60
    .line 61
    .line 62
    move-result p2

    .line 63
    const/4 v0, 0x0

    .line 64
    invoke-virtual {p1, v0, p2, v0, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 65
    .line 66
    .line 67
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->h0:Lcom/google/android/material/tabs/TabLayout;

    .line 68
    .line 69
    if-eqz p1, :cond_1

    .line 70
    .line 71
    const/16 p2, 0x11

    .line 72
    .line 73
    invoke-virtual {p1, p2}, Landroid/view/View;->setForegroundGravity(I)V

    .line 74
    .line 75
    .line 76
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->h0:Lcom/google/android/material/tabs/TabLayout;

    .line 77
    .line 78
    if-eqz p1, :cond_2

    .line 79
    .line 80
    sget p2, Lcom/apple/android/music/utils/f1;->a:I

    .line 81
    .line 82
    sget-object p2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 83
    .line 84
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-virtual {p2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    iget p2, p2, Landroid/content/res/Configuration;->orientation:I

    .line 97
    .line 98
    invoke-virtual {p0, p2}, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->K1(I)Landroid/widget/LinearLayout$LayoutParams;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    invoke-virtual {p1, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 103
    .line 104
    .line 105
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 106
    .line 107
    if-eqz p1, :cond_3

    .line 108
    .line 109
    new-instance p2, Lcom/apple/android/music/search/fragments/viewpager/G;

    .line 110
    .line 111
    invoke-direct {p2, p0}, Lcom/apple/android/music/search/fragments/viewpager/G;-><init>(Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1, p2}, Landroidx/viewpager2/widget/ViewPager2;->b(Landroidx/viewpager2/widget/ViewPager2$g;)V

    .line 115
    .line 116
    .line 117
    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    const-string p2, "getViewLifecycleOwner(...)"

    .line 122
    .line 123
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    new-instance p2, Lcom/apple/android/music/search/fragments/viewpager/H;

    .line 131
    .line 132
    const/4 v0, 0x0

    .line 133
    invoke-direct {p2, p0, v0}, Lcom/apple/android/music/search/fragments/viewpager/H;-><init>(Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;Lkotlin/coroutines/Continuation;)V

    .line 134
    .line 135
    .line 136
    const/4 p0, 0x3

    .line 137
    invoke-static {p1, v0, v0, p2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 138
    .line 139
    .line 140
    return-void
.end method
