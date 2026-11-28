.class public final Lcom/apple/android/music/library/fragments/x;
.super Landroidx/recyclerview/widget/RecyclerView$m;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/x;->a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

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
    move-result p3

    .line 17
    const p4, 0x7f0a06c9

    .line 18
    .line 19
    .line 20
    if-eq p3, p4, :cond_0

    .line 21
    .line 22
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    const p3, 0x7f0a06dc

    .line 27
    .line 28
    .line 29
    if-eq p2, p3, :cond_0

    .line 30
    .line 31
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/x;->a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 32
    .line 33
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    const p2, 0x7f0703f3

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    float-to-int p0, p0

    .line 45
    iput p0, p1, Landroid/graphics/Rect;->top:I

    .line 46
    .line 47
    return-void

    .line 48
    :cond_0
    const/4 p0, 0x0

    .line 49
    iput p0, p1, Landroid/graphics/Rect;->top:I

    .line 50
    .line 51
    return-void
.end method
