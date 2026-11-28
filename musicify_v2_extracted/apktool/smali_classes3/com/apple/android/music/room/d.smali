.class public final Lcom/apple/android/music/room/d;
.super Lcom/apple/android/music/common/F0;
.source "MusicApp"


# instance fields
.field public final synthetic l:I

.field public final synthetic m:Lcom/apple/android/music/room/BaseRoomFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/room/BaseRoomFragment;Landroid/content/Context;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/room/d;->m:Lcom/apple/android/music/room/BaseRoomFragment;

    .line 2
    .line 3
    iput p4, p0, Lcom/apple/android/music/room/d;->l:I

    .line 4
    .line 5
    invoke-direct {p0, p2, p3}, Lcom/apple/android/music/common/F0;-><init>(Landroid/content/Context;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final f(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$z;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/apple/android/music/common/F0;->f(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 2
    .line 3
    .line 4
    iget-object p3, p0, Lcom/apple/android/music/room/d;->m:Lcom/apple/android/music/room/BaseRoomFragment;

    .line 5
    .line 6
    iget-object p4, p3, Lcom/apple/android/music/room/BaseRoomFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 7
    .line 8
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-static {p2}, Landroidx/recyclerview/widget/RecyclerView;->M(Landroid/view/View;)I

    .line 12
    .line 13
    .line 14
    move-result p4

    .line 15
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    check-cast p2, Landroidx/recyclerview/widget/GridLayoutManager$b;

    .line 20
    .line 21
    iget p2, p2, Landroidx/recyclerview/widget/GridLayoutManager$b;->f:I

    .line 22
    .line 23
    add-int/2addr p4, p2

    .line 24
    iget p0, p0, Lcom/apple/android/music/room/d;->l:I

    .line 25
    .line 26
    if-gt p4, p0, :cond_0

    .line 27
    .line 28
    iget p0, p3, Lcom/apple/android/music/room/BaseRoomFragment;->e:I

    .line 29
    .line 30
    iput p0, p1, Landroid/graphics/Rect;->top:I

    .line 31
    .line 32
    :cond_0
    return-void
.end method
