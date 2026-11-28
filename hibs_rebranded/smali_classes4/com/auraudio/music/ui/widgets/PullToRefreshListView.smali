.class public Lcom/auraudio/music/ui/widgets/PullToRefreshListView;
.super Landroid/widget/ListView;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AbsListView$OnScrollListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/widgets/PullToRefreshListView$a;
    }
.end annotation


# instance fields
.field public a:I

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:I

.field public f:Lcom/auraudio/music/ui/widgets/PullToRefreshListView$a;

.field public g:Landroid/view/View;

.field public h:I

.field public i:I

.field public j:Z

.field public k:I

.field public l:I

.field public m:Landroid/view/View;

.field public n:I

.field public o:I

.field public p:Z

.field public q:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Landroid/widget/ListView;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->b:I

    const/4 v1, 0x1

    .line 3
    iput v1, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->c:I

    const/4 v1, 0x2

    .line 4
    iput v1, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->d:I

    const/4 v1, 0x3

    .line 5
    iput v1, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->e:I

    .line 6
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->q:Z

    .line 7
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->a(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 8
    invoke-direct {p0, p1, p2}, Landroid/widget/ListView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p2, 0x0

    .line 9
    iput p2, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->b:I

    const/4 v0, 0x1

    .line 10
    iput v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->c:I

    const/4 v0, 0x2

    .line 11
    iput v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->d:I

    const/4 v0, 0x3

    .line 12
    iput v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->e:I

    .line 13
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->q:Z

    .line 14
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->a(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 15
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/ListView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p2, 0x0

    .line 16
    iput p2, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->b:I

    const/4 p3, 0x1

    .line 17
    iput p3, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->c:I

    const/4 p3, 0x2

    .line 18
    iput p3, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->d:I

    const/4 p3, 0x3

    .line 19
    iput p3, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->e:I

    .line 20
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->q:Z

    .line 21
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->a(Landroid/content/Context;)V

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->a:I

    .line 3
    .line 4
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const v0, 0x7f0d0260

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {p1, v0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iput-object v2, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->g:Landroid/view/View;

    .line 17
    .line 18
    invoke-virtual {p0, v2}, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->d(Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->g:Landroid/view/View;

    .line 22
    .line 23
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredHeight()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    iput v2, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->i:I

    .line 28
    .line 29
    neg-int v2, v2

    .line 30
    invoke-virtual {p0, v2}, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->g(I)V

    .line 31
    .line 32
    .line 33
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->g:Landroid/view/View;

    .line 34
    .line 35
    invoke-virtual {p0, v2}, Landroid/widget/ListView;->addHeaderView(Landroid/view/View;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->m:Landroid/view/View;

    .line 43
    .line 44
    const v0, 0x7f0a0500

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const/16 v0, 0x8

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->m:Landroid/view/View;

    .line 57
    .line 58
    invoke-virtual {p0, p1}, Landroid/widget/ListView;->addFooterView(Landroid/view/View;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, p0}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public b()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->a:I

    .line 3
    .line 4
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->j:Z

    .line 5
    .line 6
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->p:Z

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->m:Landroid/view/View;

    .line 9
    .line 10
    const v1, 0x7f0a0500

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/16 v1, 0x8

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->f()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public c()V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->a:I

    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->j:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->f()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final d(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Landroid/view/ViewGroup$LayoutParams;

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    const/4 v2, -0x2

    .line 11
    invoke-direct {v0, v1, v2}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget v1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-static {v2, v2, v1}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iget v0, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 22
    .line 23
    if-lez v0, :cond_1

    .line 24
    .line 25
    const/high16 v2, 0x40000000    # 2.0f

    .line 26
    .line 27
    invoke-static {v0, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-static {v2, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    :goto_0
    invoke-virtual {p1, v1, v0}, Landroid/view/View;->measure(II)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final e(Landroid/view/MotionEvent;)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->j:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    float-to-int p1, p1

    .line 11
    iget v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->l:I

    .line 12
    .line 13
    sub-int/2addr p1, v0

    .line 14
    iget v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->i:I

    .line 15
    .line 16
    sub-int v0, p1, v0

    .line 17
    .line 18
    iget v1, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->a:I

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    if-eqz v1, :cond_4

    .line 22
    .line 23
    const/4 v3, 0x2

    .line 24
    if-eq v1, v2, :cond_3

    .line 25
    .line 26
    if-eq v1, v3, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->g(I)V

    .line 30
    .line 31
    .line 32
    iget v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->i:I

    .line 33
    .line 34
    add-int/lit8 v0, v0, 0x1e

    .line 35
    .line 36
    if-ge p1, v0, :cond_2

    .line 37
    .line 38
    iput v2, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->a:I

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->f()V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    if-gtz p1, :cond_5

    .line 45
    .line 46
    const/4 p1, 0x0

    .line 47
    iput p1, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->a:I

    .line 48
    .line 49
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->j:Z

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->f()V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->g(I)V

    .line 56
    .line 57
    .line 58
    iget v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->i:I

    .line 59
    .line 60
    add-int/lit8 v0, v0, 0x1e

    .line 61
    .line 62
    if-le p1, v0, :cond_5

    .line 63
    .line 64
    iput v3, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->a:I

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->f()V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_4
    if-lez p1, :cond_5

    .line 71
    .line 72
    iput v2, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->a:I

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->f()V

    .line 75
    .line 76
    .line 77
    :cond_5
    :goto_0
    return-void
.end method

.method public final f()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->g:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a0502

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroid/widget/TextView;

    .line 11
    .line 12
    iget v1, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->a:I

    .line 13
    .line 14
    if-eqz v1, :cond_3

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    if-eq v1, v2, :cond_2

    .line 18
    .line 19
    const/4 v2, 0x2

    .line 20
    if-eq v1, v2, :cond_1

    .line 21
    .line 22
    const/4 v2, 0x3

    .line 23
    if-eq v1, v2, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v1, 0x0

    .line 27
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->g(I)V

    .line 28
    .line 29
    .line 30
    const v1, 0x7f13035a

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const v1, 0x7f13035c

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const v1, 0x7f13035b

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    iget v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->i:I

    .line 52
    .line 53
    neg-int v0, v0

    .line 54
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->g(I)V

    .line 55
    .line 56
    .line 57
    :goto_0
    return-void
.end method

.method public final g(I)V
    .locals 4

    .line 1
    const/16 v0, 0xc8

    .line 2
    .line 3
    if-le p1, v0, :cond_0

    .line 4
    .line 5
    const/16 p1, 0xc8

    .line 6
    .line 7
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->g:Landroid/view/View;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->g:Landroid/view/View;

    .line 14
    .line 15
    invoke-virtual {v2}, Landroid/view/View;->getPaddingRight()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->g:Landroid/view/View;

    .line 20
    .line 21
    invoke-virtual {v3}, Landroid/view/View;->getPaddingBottom()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    invoke-virtual {v0, v1, p1, v2, v3}, Landroid/view/View;->setPadding(IIII)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->g:Landroid/view/View;

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public onScroll(Landroid/widget/AbsListView;III)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->h:I

    .line 2
    .line 3
    add-int/2addr p2, p3

    .line 4
    iput p2, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->o:I

    .line 5
    .line 6
    iput p4, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->n:I

    .line 7
    .line 8
    return-void
.end method

.method public onScrollStateChanged(Landroid/widget/AbsListView;I)V
    .locals 1

    .line 1
    iput p2, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->k:I

    .line 2
    .line 3
    iget-boolean p1, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->q:Z

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget p1, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->n:I

    .line 8
    .line 9
    iget v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->o:I

    .line 10
    .line 11
    if-ne p1, v0, :cond_0

    .line 12
    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    iget-boolean p1, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->p:Z

    .line 16
    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->p:Z

    .line 21
    .line 22
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->m:Landroid/view/View;

    .line 23
    .line 24
    const v0, 0x7f0a0500

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 33
    .line 34
    .line 35
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->f:Lcom/auraudio/music/ui/widgets/PullToRefreshListView$a;

    .line 36
    .line 37
    if-eqz p2, :cond_0

    .line 38
    .line 39
    invoke-interface {p2, p1}, Lcom/auraudio/music/ui/widgets/PullToRefreshListView$a;->a(I)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    if-eq v0, v1, :cond_1

    .line 10
    .line 11
    if-eq v0, v2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->e(Landroid/view/MotionEvent;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->a:I

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    if-ne v0, v2, :cond_2

    .line 22
    .line 23
    const/4 v0, 0x3

    .line 24
    iput v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->a:I

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->f()V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->f:Lcom/auraudio/music/ui/widgets/PullToRefreshListView$a;

    .line 30
    .line 31
    if-eqz v0, :cond_4

    .line 32
    .line 33
    invoke-interface {v0, v3}, Lcom/auraudio/music/ui/widgets/PullToRefreshListView$a;->a(I)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    if-ne v0, v1, :cond_4

    .line 38
    .line 39
    iput v3, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->a:I

    .line 40
    .line 41
    iput-boolean v3, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->j:Z

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->f()V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_3
    iget v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->h:I

    .line 48
    .line 49
    if-nez v0, :cond_4

    .line 50
    .line 51
    iput-boolean v1, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->j:Z

    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    float-to-int v0, v0

    .line 58
    iput v0, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->l:I

    .line 59
    .line 60
    :cond_4
    :goto_0
    invoke-super {p0, p1}, Landroid/widget/ListView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    return p1
.end method

.method public setFooterEnable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->q:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPullToRefreshListener(Lcom/auraudio/music/ui/widgets/PullToRefreshListView$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->f:Lcom/auraudio/music/ui/widgets/PullToRefreshListView$a;

    .line 2
    .line 3
    return-void
.end method
