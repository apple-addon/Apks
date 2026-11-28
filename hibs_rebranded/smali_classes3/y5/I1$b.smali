.class public Ly5/I1$b;
.super Landroidx/recyclerview/widget/RecyclerView$n;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/I1;->k2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic b:I

.field public final synthetic c:Ly5/I1;


# direct methods
.method public constructor <init>(Ly5/I1;Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly5/I1$b;->c:Ly5/I1;

    .line 2
    .line 3
    iput-object p2, p0, Ly5/I1$b;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    iput p3, p0, Ly5/I1$b;->b:I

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
    iget-object p4, p0, Ly5/I1$b;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    invoke-virtual {p4}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    instance-of p4, p4, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 8
    .line 9
    if-nez p4, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object p4, p0, Ly5/I1$b;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 13
    .line 14
    invoke-virtual {p4}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 15
    .line 16
    .line 17
    move-result-object p4

    .line 18
    check-cast p4, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 19
    .line 20
    invoke-virtual {p3, p2}, Landroidx/recyclerview/widget/RecyclerView;->getChildAdapterPosition(Landroid/view/View;)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-virtual {p4}, Landroidx/recyclerview/widget/GridLayoutManager;->S()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    rem-int/2addr v0, v1

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    iget v0, p0, Ly5/I1$b;->b:I

    .line 32
    .line 33
    iput v0, p1, Landroid/graphics/Rect;->left:I

    .line 34
    .line 35
    :cond_1
    invoke-virtual {p3, p2}, Landroidx/recyclerview/widget/RecyclerView;->getChildAdapterPosition(Landroid/view/View;)I

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    invoke-virtual {p4}, Landroidx/recyclerview/widget/GridLayoutManager;->S()I

    .line 40
    .line 41
    .line 42
    move-result p3

    .line 43
    div-int/2addr p2, p3

    .line 44
    const/4 p3, 0x1

    .line 45
    if-lt p2, p3, :cond_2

    .line 46
    .line 47
    iget p2, p0, Ly5/I1$b;->b:I

    .line 48
    .line 49
    iput p2, p1, Landroid/graphics/Rect;->top:I

    .line 50
    .line 51
    :cond_2
    return-void
.end method
