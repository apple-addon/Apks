.class public final Lcom/apple/android/music/room/b;
.super Landroidx/recyclerview/widget/RecyclerView$m;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/room/BaseRoomFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/room/BaseRoomFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/room/b;->a:Lcom/apple/android/music/room/BaseRoomFragment;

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
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Landroidx/recyclerview/widget/RecyclerView;->M(Landroid/view/View;)I

    .line 5
    .line 6
    .line 7
    move-result p2

    .line 8
    iget-object p0, p0, Lcom/apple/android/music/room/b;->a:Lcom/apple/android/music/room/BaseRoomFragment;

    .line 9
    .line 10
    iget-object p3, p0, Lcom/apple/android/music/room/BaseRoomFragment;->a:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 11
    .line 12
    check-cast p3, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 13
    .line 14
    iget-object p3, p3, Landroidx/recyclerview/widget/GridLayoutManager;->n0:Landroidx/recyclerview/widget/GridLayoutManager$c;

    .line 15
    .line 16
    invoke-virtual {p3, p2}, Landroidx/recyclerview/widget/GridLayoutManager$c;->f(I)I

    .line 17
    .line 18
    .line 19
    move-result p3

    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->t1()I

    .line 21
    .line 22
    .line 23
    move-result p4

    .line 24
    if-eq p3, p4, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->t1()I

    .line 27
    .line 28
    .line 29
    move-result p3

    .line 30
    if-lt p2, p3, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    const p2, 0x7f0703f3

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    iput p0, p1, Landroid/graphics/Rect;->top:I

    .line 44
    .line 45
    :cond_0
    return-void
.end method
