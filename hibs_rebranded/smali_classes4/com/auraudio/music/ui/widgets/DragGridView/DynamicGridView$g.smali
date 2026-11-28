.class public Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AbsListView$OnScrollListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public final synthetic f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, -0x1

    .line 7
    iput p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->a:I

    .line 8
    .line 9
    iput p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->b:I

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->c:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->a:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->o(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->A(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    const-wide/16 v2, -0x1

    .line 22
    .line 23
    cmp-long v4, v0, v2

    .line 24
    .line 25
    if-eqz v4, :cond_0

    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->A(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)J

    .line 30
    .line 31
    .line 32
    move-result-wide v1

    .line 33
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->t(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;J)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 37
    .line 38
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->u(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method public b()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->c:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->d:I

    .line 4
    .line 5
    add-int/2addr v0, v1

    .line 6
    iget v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->a:I

    .line 7
    .line 8
    iget v2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->b:I

    .line 9
    .line 10
    add-int/2addr v1, v2

    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->o(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->A(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)J

    .line 24
    .line 25
    .line 26
    move-result-wide v0

    .line 27
    const-wide/16 v2, -0x1

    .line 28
    .line 29
    cmp-long v4, v0, v2

    .line 30
    .line 31
    if-eqz v4, :cond_0

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 34
    .line 35
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->A(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)J

    .line 36
    .line 37
    .line 38
    move-result-wide v1

    .line 39
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->t(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;J)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 43
    .line 44
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->u(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method public final c()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->d:I

    .line 2
    .line 3
    if-lez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->e:I

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->o(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->p(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->q(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 32
    .line 33
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->r(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 40
    .line 41
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->s(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    :goto_0
    return-void
.end method

.method public final d(I)V
    .locals 8
    .annotation build Landroid/annotation/TargetApi;
        value = 0xb
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    if-ge v0, p1, :cond_3

    .line 3
    .line 4
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 5
    .line 6
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 13
    .line 14
    invoke-static {v2}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->A(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)J

    .line 15
    .line 16
    .line 17
    move-result-wide v2

    .line 18
    const-wide/16 v4, -0x1

    .line 19
    .line 20
    const v6, 0x7f0a0253

    .line 21
    .line 22
    .line 23
    cmp-long v7, v2, v4

    .line 24
    .line 25
    if-eqz v7, :cond_1

    .line 26
    .line 27
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 28
    .line 29
    invoke-virtual {v1, v6}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    if-eq v2, v3, :cond_1

    .line 34
    .line 35
    rem-int/lit8 v3, v0, 0x2

    .line 36
    .line 37
    if-nez v3, :cond_0

    .line 38
    .line 39
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 40
    .line 41
    invoke-static {v3, v1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->k(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;Landroid/view/View;)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_0
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 46
    .line 47
    invoke-static {v3, v1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->l(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;Landroid/view/View;)V

    .line 48
    .line 49
    .line 50
    :goto_1
    invoke-virtual {v1, v6, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_1
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 55
    .line 56
    invoke-static {v2}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->A(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)J

    .line 57
    .line 58
    .line 59
    move-result-wide v2

    .line 60
    cmp-long v7, v2, v4

    .line 61
    .line 62
    if-nez v7, :cond_2

    .line 63
    .line 64
    invoke-virtual {v1}, Landroid/view/View;->getRotation()F

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    const/4 v3, 0x0

    .line 69
    cmpl-float v2, v2, v3

    .line 70
    .line 71
    if-eqz v2, :cond_2

    .line 72
    .line 73
    invoke-virtual {v1, v3}, Landroid/view/View;->setRotation(F)V

    .line 74
    .line 75
    .line 76
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 77
    .line 78
    invoke-virtual {v1, v6, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    :cond_2
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_3
    return-void
.end method

.method public onScroll(Landroid/widget/AbsListView;III)V
    .locals 2

    .line 1
    iput p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->c:I

    .line 2
    .line 3
    iput p3, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->d:I

    .line 4
    .line 5
    iget v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->a:I

    .line 6
    .line 7
    const/4 v1, -0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    move v0, p2

    .line 11
    :cond_0
    iput v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->a:I

    .line 12
    .line 13
    iget v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->b:I

    .line 14
    .line 15
    if-ne v0, v1, :cond_1

    .line 16
    .line 17
    move v0, p3

    .line 18
    :cond_1
    iput v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->b:I

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->a()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->b()V

    .line 24
    .line 25
    .line 26
    iget v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->c:I

    .line 27
    .line 28
    iput v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->a:I

    .line 29
    .line 30
    iget v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->d:I

    .line 31
    .line 32
    iput v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->b:I

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 35
    .line 36
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->h(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 43
    .line 44
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->i(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    invoke-virtual {p0, p3}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->d(I)V

    .line 51
    .line 52
    .line 53
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 54
    .line 55
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->j(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Landroid/widget/AbsListView$OnScrollListener;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 62
    .line 63
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->j(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Landroid/widget/AbsListView$OnScrollListener;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-interface {v0, p1, p2, p3, p4}, Landroid/widget/AbsListView$OnScrollListener;->onScroll(Landroid/widget/AbsListView;III)V

    .line 68
    .line 69
    .line 70
    :cond_3
    return-void
.end method

.method public onScrollStateChanged(Landroid/widget/AbsListView;I)V
    .locals 1

    .line 1
    iput p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->e:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 4
    .line 5
    invoke-static {v0, p2}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->m(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;I)I

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->c()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->j(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Landroid/widget/AbsListView$OnScrollListener;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$g;->f:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->j(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Landroid/widget/AbsListView$OnScrollListener;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0, p1, p2}, Landroid/widget/AbsListView$OnScrollListener;->onScrollStateChanged(Landroid/widget/AbsListView;I)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method
