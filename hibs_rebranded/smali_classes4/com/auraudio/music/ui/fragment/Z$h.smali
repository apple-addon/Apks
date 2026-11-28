.class public Lcom/auraudio/music/ui/fragment/Z$h;
.super Landroidx/recyclerview/widget/RecyclerView$n;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/Z;->Z1(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/recyclerview/widget/GridLayoutManager;

.field public final synthetic b:I

.field public final synthetic c:Lcom/auraudio/music/ui/fragment/Z;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/Z;Landroidx/recyclerview/widget/GridLayoutManager;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$h;->c:Lcom/auraudio/music/ui/fragment/Z;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/Z$h;->a:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/ui/fragment/Z$h;->b:I

    .line 6
    .line 7
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$n;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getItemOffsets(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V
    .locals 1
    .param p1    # Landroid/graphics/Rect;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p4    # Landroidx/recyclerview/widget/RecyclerView$B;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p3, p2}, Landroidx/recyclerview/widget/RecyclerView;->getChildAdapterPosition(Landroid/view/View;)I

    .line 2
    .line 3
    .line 4
    move-result p4

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z$h;->a:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/recyclerview/widget/GridLayoutManager;->S()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    rem-int/2addr p4, v0

    .line 12
    if-eqz p4, :cond_0

    .line 13
    .line 14
    iget p4, p0, Lcom/auraudio/music/ui/fragment/Z$h;->b:I

    .line 15
    .line 16
    iput p4, p1, Landroid/graphics/Rect;->left:I

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p3, p2}, Landroidx/recyclerview/widget/RecyclerView;->getChildAdapterPosition(Landroid/view/View;)I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/Z$h;->a:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 23
    .line 24
    invoke-virtual {p3}, Landroidx/recyclerview/widget/GridLayoutManager;->S()I

    .line 25
    .line 26
    .line 27
    move-result p3

    .line 28
    div-int/2addr p2, p3

    .line 29
    const/4 p3, 0x1

    .line 30
    if-lt p2, p3, :cond_1

    .line 31
    .line 32
    iget p2, p0, Lcom/auraudio/music/ui/fragment/Z$h;->b:I

    .line 33
    .line 34
    iput p2, p1, Landroid/graphics/Rect;->top:I

    .line 35
    .line 36
    :cond_1
    return-void
.end method
