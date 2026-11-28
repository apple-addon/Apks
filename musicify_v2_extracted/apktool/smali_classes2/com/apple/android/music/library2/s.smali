.class public final Lcom/apple/android/music/library2/s;
.super Lde/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lde/f;"
    }
.end annotation


# instance fields
.field public final synthetic b:Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

.field public final synthetic c:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/s;->b:Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library2/s;->c:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 4
    .line 5
    const/16 p1, 0xa

    .line 6
    .line 7
    invoke-direct {p0, p1}, Lde/f;-><init>(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final X0(Lcom/airbnb/epoxy/w;)Z
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/k0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library2/s;->b:Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object p1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 14
    .line 15
    if-ne p0, p1, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public final Z0(IILandroid/view/View;Lcom/airbnb/epoxy/w;)V
    .locals 0

    .line 1
    check-cast p4, Lcom/apple/android/music/k0;

    .line 2
    .line 3
    iget-object p3, p0, Lcom/apple/android/music/library2/s;->b:Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 4
    .line 5
    invoke-virtual {p3}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    invoke-virtual {p3}, Lcom/apple/android/music/library2/LibraryViewModel;->getHeadersLiveResult()Landroidx/lifecycle/H;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    invoke-virtual {p3}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    check-cast p3, Ljava/util/List;

    .line 18
    .line 19
    if-eqz p3, :cond_0

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/library2/s;->c:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->getNumModelsBeforeLibrarySections()I

    .line 24
    .line 25
    .line 26
    move-result p4

    .line 27
    sub-int/2addr p1, p4

    .line 28
    invoke-interface {p3, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lcom/apple/android/music/library/model/LibrarySections;

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->getNumModelsBeforeLibrarySections()I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    sub-int/2addr p2, p0

    .line 39
    invoke-interface {p3, p2, p1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method
