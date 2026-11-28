.class public final Lcom/apple/android/music/library/fragments/V;
.super Landroidx/recyclerview/widget/RecyclerView$m;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/V;->a:Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$m;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final f(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$z;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/recyclerview/widget/RecyclerView$m;->f(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 5
    .line 6
    .line 7
    move-result p3

    .line 8
    const p4, 0x7f0a062e

    .line 9
    .line 10
    .line 11
    if-eq p3, p4, :cond_0

    .line 12
    .line 13
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    const p3, 0x7f0a06c9

    .line 18
    .line 19
    .line 20
    if-eq p2, p3, :cond_0

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/V;->a:Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const p2, 0x7f0703f3

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, p2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    float-to-int p0, p0

    .line 40
    iput p0, p1, Landroid/graphics/Rect;->top:I

    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    const/4 p0, 0x0

    .line 44
    iput p0, p1, Landroid/graphics/Rect;->top:I

    .line 45
    .line 46
    return-void
.end method
