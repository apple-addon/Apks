.class public final Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/c0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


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
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment$c;->a:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lcom/airbnb/epoxy/o;)V
    .locals 1

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment$c;->a:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;

    .line 7
    .line 8
    iget-object v0, p1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, p0}, Lcom/airbnb/epoxy/r;->removeModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    sget p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->p0:I

    .line 16
    .line 17
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    instance-of p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    check-cast p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 p0, 0x0

    .line 36
    :goto_0
    if-eqz p0, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->L1()V

    .line 39
    .line 40
    .line 41
    :cond_2
    return-void
.end method
