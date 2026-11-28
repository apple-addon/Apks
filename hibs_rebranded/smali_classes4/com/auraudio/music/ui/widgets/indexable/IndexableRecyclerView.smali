.class public Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;
.super Landroidx/recyclerview/widget/RecyclerView;
.source "SourceFile"


# instance fields
.field public a:Landroid/content/Context;

.field public b:Lcom/auraudio/music/ui/widgets/indexable/a;

.field public c:Z

.field public d:Landroid/view/GestureDetector;

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->c:Z

    .line 4
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->i:Z

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->a:Landroid/content/Context;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 6
    invoke-direct {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p2, 0x0

    .line 7
    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    const/4 p2, 0x0

    .line 8
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->c:Z

    .line 9
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->i:Z

    .line 10
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->a:Landroid/content/Context;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 11
    invoke-direct {p0, p1, p2, p3}, Landroidx/recyclerview/widget/RecyclerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p2, 0x0

    .line 12
    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    const/4 p2, 0x0

    .line 13
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->c:Z

    .line 14
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->i:Z

    .line 15
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->a:Landroid/content/Context;

    return-void
.end method

.method public static synthetic G(Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->I()V

    return-void
.end method

.method public static synthetic H(Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;)Lcom/auraudio/music/ui/widgets/indexable/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final synthetic I()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public J(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->i:Z

    .line 2
    .line 3
    return-void
.end method

.method public canScrollHorizontally(I)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->i:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    return p1

    .line 7
    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->canScrollHorizontally(I)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->draw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->m(Landroid/graphics/Canvas;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public getIndexScroller()Lcom/auraudio/music/ui/widgets/indexable/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/indexable/a;->s()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/ui/widgets/indexable/a;->l(FF)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    return p1

    .line 29
    :cond_0
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    return p1
.end method

.method public onSizeChanged(IIII)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/recyclerview/widget/RecyclerView;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->e:I

    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->f:I

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->g:I

    .line 9
    .line 10
    iput p4, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->h:I

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/auraudio/music/ui/widgets/indexable/a;->t(IIII)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->u(Landroid/view/MotionEvent;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    return p1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->d:Landroid/view/GestureDetector;

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    new-instance v0, Landroid/view/GestureDetector;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->a:Landroid/content/Context;

    .line 23
    .line 24
    new-instance v2, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView$a;

    .line 25
    .line 26
    invoke-direct {v2, p0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView$a;-><init>(Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {v0, v1, v2}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->d:Landroid/view/GestureDetector;

    .line 33
    .line 34
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->d:Landroid/view/GestureDetector;

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Landroid/view/GestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 37
    .line 38
    .line 39
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    return p1
.end method

.method public setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->x(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public setFastScrollEnabled(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->c:Z

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    new-instance p1, Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->a:Landroid/content/Context;

    .line 12
    .line 13
    invoke-direct {p1, v0, p0}, Lcom/auraudio/music/ui/widgets/indexable/a;-><init>(Landroid/content/Context;Landroidx/recyclerview/widget/RecyclerView;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 17
    .line 18
    new-instance v0, LS6/c;

    .line 19
    .line 20
    invoke-direct {v0, p0}, LS6/c;-><init>(Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/indexable/a;->setOnCallBackRefreshListener(Lcom/auraudio/music/ui/widgets/indexable/a$b;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    iget p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->e:I

    .line 27
    .line 28
    if-eqz p1, :cond_2

    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 31
    .line 32
    iget v1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->f:I

    .line 33
    .line 34
    iget v2, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->g:I

    .line 35
    .line 36
    iget v3, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->h:I

    .line 37
    .line 38
    invoke-virtual {v0, p1, v1, v2, v3}, Lcom/auraudio/music/ui/widgets/indexable/a;->t(IIII)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 43
    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->r()V

    .line 47
    .line 48
    .line 49
    const/4 p1, 0x0

    .line 50
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 51
    .line 52
    :cond_2
    :goto_0
    return-void
.end method

.method public setOnIndexScrollTouchUpListener(Lcom/auraudio/music/ui/widgets/indexable/a$c;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->setOnIndexScrollerTouchUpListener(Lcom/auraudio/music/ui/widgets/indexable/a$c;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public setSelection(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
