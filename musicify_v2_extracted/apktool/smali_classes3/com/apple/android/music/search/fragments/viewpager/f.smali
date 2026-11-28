.class public final Lcom/apple/android/music/search/fragments/viewpager/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/c0;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/f;->a:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lcom/airbnb/epoxy/o;)V
    .locals 2

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->p0:I

    .line 7
    .line 8
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/f;->a:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;

    .line 9
    .line 10
    iget-object v0, p1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 11
    .line 12
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    iget-object v0, p1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0, p0}, Lcom/airbnb/epoxy/r;->removeModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    instance-of v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    check-cast p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    move-object p0, v1

    .line 35
    :goto_0
    if-eqz p0, :cond_2

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->L1()V

    .line 38
    .line 39
    .line 40
    :cond_2
    iget-boolean p0, p1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->l0:Z

    .line 41
    .line 42
    if-eqz p0, :cond_3

    .line 43
    .line 44
    invoke-virtual {p1, v1}, Lcom/apple/android/music/common/BaseActivityFragment;->onPageContentReady(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :cond_3
    return-void
.end method
