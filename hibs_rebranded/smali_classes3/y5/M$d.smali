.class public Ly5/M$d;
.super Landroidx/recyclerview/widget/RecyclerView$n;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/M;->initRecyclerView()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ly5/M;


# direct methods
.method public constructor <init>(Ly5/M;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly5/M$d;->b:Ly5/M;

    .line 2
    .line 3
    iput p2, p0, Ly5/M$d;->a:I

    .line 4
    .line 5
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$n;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getItemOffsets(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$B;)V
    .locals 2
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
    iget-object p4, p0, Ly5/M$d;->b:Ly5/M;

    .line 2
    .line 3
    invoke-static {p4}, Ly5/M;->B1(Ly5/M;)Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    invoke-virtual {p4}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 8
    .line 9
    .line 10
    move-result-object p4

    .line 11
    instance-of v0, p4, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p3, p2}, Landroidx/recyclerview/widget/RecyclerView;->getChildAdapterPosition(Landroid/view/View;)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    check-cast p4, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 20
    .line 21
    invoke-virtual {p4}, Landroidx/recyclerview/widget/GridLayoutManager;->S()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    rem-int/2addr v0, v1

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    iget v0, p0, Ly5/M$d;->a:I

    .line 29
    .line 30
    iput v0, p1, Landroid/graphics/Rect;->left:I

    .line 31
    .line 32
    :cond_0
    invoke-virtual {p3, p2}, Landroidx/recyclerview/widget/RecyclerView;->getChildAdapterPosition(Landroid/view/View;)I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    invoke-virtual {p4}, Landroidx/recyclerview/widget/GridLayoutManager;->S()I

    .line 37
    .line 38
    .line 39
    move-result p3

    .line 40
    div-int/2addr p2, p3

    .line 41
    const/4 p3, 0x1

    .line 42
    if-lt p2, p3, :cond_1

    .line 43
    .line 44
    iget p2, p0, Ly5/M$d;->a:I

    .line 45
    .line 46
    iput p2, p1, Landroid/graphics/Rect;->top:I

    .line 47
    .line 48
    :cond_1
    return-void
.end method
