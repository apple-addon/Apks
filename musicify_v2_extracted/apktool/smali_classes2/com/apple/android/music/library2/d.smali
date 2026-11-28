.class public final Lcom/apple/android/music/library2/d;
.super Lde/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lde/f;"
    }
.end annotation


# instance fields
.field public final synthetic b:Lcom/apple/android/music/library2/e;

.field public final synthetic c:Lcom/apple/android/music/library2/LibraryEditEpoxyController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library2/e;Lcom/apple/android/music/library2/LibraryEditEpoxyController;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/d;->b:Lcom/apple/android/music/library2/e;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library2/d;->c:Lcom/apple/android/music/library2/LibraryEditEpoxyController;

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
    sget p1, Lcom/apple/android/music/library2/e;->e:I

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/library2/d;->b:Lcom/apple/android/music/library2/e;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/library2/e;->r1()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object p1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 16
    .line 17
    if-ne p0, p1, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x1

    .line 20
    return p0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return p0
.end method

.method public final Z0(IILandroid/view/View;Lcom/airbnb/epoxy/w;)V
    .locals 0

    .line 1
    check-cast p4, Lcom/apple/android/music/k0;

    .line 2
    .line 3
    sget p3, Lcom/apple/android/music/library2/e;->e:I

    .line 4
    .line 5
    iget-object p3, p0, Lcom/apple/android/music/library2/d;->b:Lcom/apple/android/music/library2/e;

    .line 6
    .line 7
    invoke-virtual {p3}, Lcom/apple/android/music/library2/e;->r1()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    invoke-virtual {p3}, Lcom/apple/android/music/library2/LibraryViewModel;->getHeadersLiveResult()Landroidx/lifecycle/H;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    invoke-virtual {p3}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    check-cast p3, Ljava/util/List;

    .line 20
    .line 21
    if-eqz p3, :cond_0

    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/library2/d;->c:Lcom/apple/android/music/library2/LibraryEditEpoxyController;

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->getNumModelsBeforeLibrarySections()I

    .line 26
    .line 27
    .line 28
    move-result p4

    .line 29
    sub-int/2addr p1, p4

    .line 30
    invoke-interface {p3, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Lcom/apple/android/music/library/model/LibrarySections;

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->getNumModelsBeforeLibrarySections()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    sub-int/2addr p2, p0

    .line 41
    invoke-interface {p3, p2, p1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
.end method
