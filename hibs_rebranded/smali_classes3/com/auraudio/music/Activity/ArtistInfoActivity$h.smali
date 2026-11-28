.class public Lcom/auraudio/music/Activity/ArtistInfoActivity$h;
.super Landroidx/recyclerview/widget/RecyclerView$n;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/ArtistInfoActivity;->d4()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/auraudio/music/Activity/ArtistInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity$h;->b:Lcom/auraudio/music/Activity/ArtistInfoActivity;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity$h;->a:I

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
    iget-object p4, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity$h;->b:Lcom/auraudio/music/Activity/ArtistInfoActivity;

    .line 2
    .line 3
    invoke-static {p4}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->M3(Lcom/auraudio/music/Activity/ArtistInfoActivity;)Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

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
    instance-of p4, p4, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 12
    .line 13
    if-nez p4, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object p4, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity$h;->b:Lcom/auraudio/music/Activity/ArtistInfoActivity;

    .line 17
    .line 18
    invoke-static {p4}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->M3(Lcom/auraudio/music/Activity/ArtistInfoActivity;)Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 19
    .line 20
    .line 21
    move-result-object p4

    .line 22
    invoke-virtual {p4}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 23
    .line 24
    .line 25
    move-result-object p4

    .line 26
    check-cast p4, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 27
    .line 28
    invoke-virtual {p3, p2}, Landroidx/recyclerview/widget/RecyclerView;->getChildAdapterPosition(Landroid/view/View;)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    invoke-virtual {p4}, Landroidx/recyclerview/widget/GridLayoutManager;->S()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    rem-int/2addr v0, v1

    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    iget v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity$h;->a:I

    .line 40
    .line 41
    iput v0, p1, Landroid/graphics/Rect;->left:I

    .line 42
    .line 43
    :cond_1
    invoke-virtual {p3, p2}, Landroidx/recyclerview/widget/RecyclerView;->getChildAdapterPosition(Landroid/view/View;)I

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    invoke-virtual {p4}, Landroidx/recyclerview/widget/GridLayoutManager;->S()I

    .line 48
    .line 49
    .line 50
    move-result p3

    .line 51
    div-int/2addr p2, p3

    .line 52
    const/4 p3, 0x1

    .line 53
    if-lt p2, p3, :cond_2

    .line 54
    .line 55
    iget p2, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity$h;->a:I

    .line 56
    .line 57
    iput p2, p1, Landroid/graphics/Rect;->top:I

    .line 58
    .line 59
    :cond_2
    return-void
.end method
