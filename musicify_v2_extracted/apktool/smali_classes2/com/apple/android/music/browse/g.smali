.class public final Lcom/apple/android/music/browse/g;
.super Landroidx/recyclerview/widget/RecyclerView$m;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/browse/TopChartRoomFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/browse/TopChartRoomFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/browse/g;->a:Lcom/apple/android/music/browse/TopChartRoomFragment;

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
    .locals 1

    .line 1
    sget p2, Lcom/apple/android/music/browse/TopChartRoomFragment;->x:I

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/browse/g;->a:Lcom/apple/android/music/browse/TopChartRoomFragment;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const p3, 0x7f07013a

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 17
    .line 18
    .line 19
    move-result-object p4

    .line 20
    const v0, 0x7f070194

    .line 21
    .line 22
    .line 23
    invoke-virtual {p4, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 24
    .line 25
    .line 26
    move-result p4

    .line 27
    sub-int/2addr p2, p4

    .line 28
    iput p2, p1, Landroid/graphics/Rect;->left:I

    .line 29
    .line 30
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p0, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    iput p0, p1, Landroid/graphics/Rect;->right:I

    .line 39
    .line 40
    return-void
.end method
