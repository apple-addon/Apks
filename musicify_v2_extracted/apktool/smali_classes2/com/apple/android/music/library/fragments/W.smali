.class public final Lcom/apple/android/music/library/fragments/W;
.super Landroidx/recyclerview/widget/RecyclerView$h;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/layoutmanager/SpaceItemDecorationGridLayoutManager;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;Lcom/apple/android/music/common/layoutmanager/SpaceItemDecorationGridLayoutManager;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/W;->a:Lcom/apple/android/music/common/layoutmanager/SpaceItemDecorationGridLayoutManager;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$h;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final d(II)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/W;->a:Lcom/apple/android/music/common/layoutmanager/SpaceItemDecorationGridLayoutManager;

    .line 4
    .line 5
    sget p1, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->b0:I

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->e1()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->u1(II)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final e(II)V
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/W;->a:Lcom/apple/android/music/common/layoutmanager/SpaceItemDecorationGridLayoutManager;

    .line 4
    .line 5
    sget p1, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->b0:I

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->e1()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->u1(II)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method
