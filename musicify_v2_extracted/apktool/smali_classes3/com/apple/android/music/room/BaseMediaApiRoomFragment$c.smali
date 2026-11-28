.class public final Lcom/apple/android/music/room/BaseMediaApiRoomFragment$c;
.super Lcom/apple/android/music/common/F0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic l:Lcom/apple/android/music/room/BaseMediaApiRoomFragment;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/room/BaseMediaApiRoomFragment<",
            "TT;TU;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ILcom/apple/android/music/room/BaseMediaApiRoomFragment;III)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lcom/apple/android/music/room/BaseMediaApiRoomFragment<",
            "TT;TU;>;III)V"
        }
    .end annotation

    .line 1
    iput-object p2, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment$c;->l:Lcom/apple/android/music/room/BaseMediaApiRoomFragment;

    .line 2
    .line 3
    invoke-direct {p0, p1, p3, p4, p5}, Lcom/apple/android/music/common/F0;-><init>(IIII)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final f(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$z;)V
    .locals 1

    .line 1
    const-string v0, "outRect"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "view"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "parent"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "state"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-super {p0, p1, p2, p3, p4}, Lcom/apple/android/music/common/F0;->f(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment$c;->l:Lcom/apple/android/music/room/BaseMediaApiRoomFragment;

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 27
    .line 28
    .line 29
    invoke-static {p2}, Landroidx/recyclerview/widget/RecyclerView;->M(Landroid/view/View;)I

    .line 30
    .line 31
    .line 32
    move-result p3

    .line 33
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 34
    .line 35
    .line 36
    move-result-object p4

    .line 37
    const-string v0, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams"

    .line 38
    .line 39
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    check-cast p4, Landroidx/recyclerview/widget/GridLayoutManager$b;

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->y1()Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-eqz p0, :cond_0

    .line 49
    .line 50
    add-int/lit8 p3, p3, -0x1

    .line 51
    .line 52
    :cond_0
    iget p0, p4, Landroidx/recyclerview/widget/GridLayoutManager$b;->e:I

    .line 53
    .line 54
    if-ne p3, p0, :cond_1

    .line 55
    .line 56
    invoke-virtual {p2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    const p2, 0x7f0703f3

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    iput p0, p1, Landroid/graphics/Rect;->top:I

    .line 68
    .line 69
    :cond_1
    return-void
.end method
