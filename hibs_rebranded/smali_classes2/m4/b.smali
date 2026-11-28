.class public Lm4/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm4/b$b;,
        Lm4/b$c;
    }
.end annotation


# static fields
.field public static final B:I = -0x1


# instance fields
.field public final A:Lm4/b$c;

.field public a:Lo4/c;

.field public b:Landroidx/recyclerview/widget/RecyclerView;

.field public c:Lm4/a;

.field public d:Z

.field public e:Landroidx/recyclerview/widget/RecyclerView;

.field public f:Landroidx/recyclerview/widget/RecyclerView;

.field public g:I

.field public h:I

.field public i:I

.field public j:Landroidx/recyclerview/widget/RecyclerView;

.field public k:I

.field public l:F

.field public m:F

.field public n:I

.field public o:Z

.field public p:Z

.field public q:F

.field public r:F

.field public s:I

.field public t:I

.field public u:Z

.field public v:I

.field public w:I

.field public x:Z

.field public y:Landroid/widget/ImageView;

.field public volatile z:Z


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 2
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lm4/b$b;

    .line 5
    .line 6
    invoke-direct {v0}, Lm4/b$b;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lm4/b;->a:Lo4/c;

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, Lm4/b;->i:I

    .line 13
    .line 14
    iput v0, p0, Lm4/b;->k:I

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    iput-boolean v1, p0, Lm4/b;->o:Z

    .line 18
    .line 19
    iput-boolean v1, p0, Lm4/b;->p:Z

    .line 20
    .line 21
    iput-boolean v1, p0, Lm4/b;->u:Z

    .line 22
    .line 23
    iput v0, p0, Lm4/b;->v:I

    .line 24
    .line 25
    iput v0, p0, Lm4/b;->w:I

    .line 26
    .line 27
    iput-boolean v1, p0, Lm4/b;->z:Z

    .line 28
    .line 29
    new-instance v0, Lm4/b$c;

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-direct {v0, p0, v1}, Lm4/b$c;-><init>(Lm4/b;Lm4/b$a;)V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lm4/b;->A:Lm4/b$c;

    .line 36
    .line 37
    iput-object p1, p0, Lm4/b;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 38
    .line 39
    new-instance p1, Lm4/a;

    .line 40
    .line 41
    invoke-direct {p1}, Lm4/a;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Lm4/b;->c:Lm4/a;

    .line 45
    .line 46
    return-void
.end method

.method public static synthetic a(Lm4/b;)Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lm4/b;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lm4/b;)F
    .locals 0

    .line 1
    iget p0, p0, Lm4/b;->l:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic c(Lm4/b;)F
    .locals 0

    .line 1
    iget p0, p0, Lm4/b;->m:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic d(Lm4/b;Landroid/view/View;FF)[F
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lm4/b;->n(Landroid/view/View;FF)[F

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Lm4/b;)Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lm4/b;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f(Lm4/b;Landroidx/recyclerview/widget/RecyclerView;II)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lm4/b;->B(Landroidx/recyclerview/widget/RecyclerView;II)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic g(Lm4/b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lm4/b;->d:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic h(Lm4/b;FFZ)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lm4/b;->x(FFZ)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic i(Lm4/b;)Lm4/b$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lm4/b;->A:Lm4/b$c;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final A()V
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lm4/b;->t:I

    .line 3
    .line 4
    iput v0, p0, Lm4/b;->s:I

    .line 5
    .line 6
    const/high16 v1, -0x40800000    # -1.0f

    .line 7
    .line 8
    iput v1, p0, Lm4/b;->q:F

    .line 9
    .line 10
    iput v1, p0, Lm4/b;->r:F

    .line 11
    .line 12
    iput v0, p0, Lm4/b;->w:I

    .line 13
    .line 14
    iput v0, p0, Lm4/b;->v:I

    .line 15
    .line 16
    iget-object v0, p0, Lm4/b;->c:Lm4/a;

    .line 17
    .line 18
    invoke-virtual {v0}, Lm4/a;->f()V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    iput-boolean v0, p0, Lm4/b;->p:Z

    .line 23
    .line 24
    return-void
.end method

.method public final B(Landroidx/recyclerview/widget/RecyclerView;II)Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lm4/b;->d:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$o;->canScrollHorizontally()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    iget-object v2, p0, Lm4/b;->a:Lo4/c;

    .line 18
    .line 19
    invoke-virtual {v2, p1, p2, p3}, Lo4/c;->a(Landroid/view/View;II)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 v2, 0x0

    .line 25
    :goto_0
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$o;->canScrollVertically()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    iget-object v0, p0, Lm4/b;->a:Lo4/c;

    .line 32
    .line 33
    invoke-virtual {v0, p1, p2, p3}, Lo4/c;->e(Landroid/view/View;II)I

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    const/4 p2, 0x0

    .line 39
    :goto_1
    if-nez v2, :cond_3

    .line 40
    .line 41
    if-eqz p2, :cond_4

    .line 42
    .line 43
    :cond_3
    invoke-virtual {p1, v2, p2}, Landroidx/recyclerview/widget/RecyclerView;->scrollBy(II)V

    .line 44
    .line 45
    .line 46
    :cond_4
    if-nez v2, :cond_5

    .line 47
    .line 48
    if-eqz p2, :cond_6

    .line 49
    .line 50
    :cond_5
    const/4 v1, 0x1

    .line 51
    :cond_6
    return v1
.end method

.method public final C(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lm4/b;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lm4/b;->A:Lm4/b$c;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lm4/b;->A:Lm4/b$c;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lm4/b$c;->a(Z)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lm4/b;->A:Lm4/b$c;

    .line 16
    .line 17
    invoke-virtual {p1}, Lm4/b$c;->run()V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lm4/b;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final D(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;I)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroidx/recyclerview/widget/m$j;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    invoke-static {v0}, Landroidx/recyclerview/widget/w;->c(Landroidx/recyclerview/widget/RecyclerView$o;)Landroidx/recyclerview/widget/w;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1, p2}, Landroidx/recyclerview/widget/w;->g(Landroid/view/View;)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-virtual {v1, p2}, Landroidx/recyclerview/widget/w;->d(Landroid/view/View;)I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    check-cast v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 22
    .line 23
    iget v1, p0, Lm4/b;->k:I

    .line 24
    .line 25
    if-le v1, p3, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget v1, p0, Lm4/b;->n:I

    .line 29
    .line 30
    sub-int v2, p2, v1

    .line 31
    .line 32
    :goto_0
    invoke-virtual {v0, p3, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->scrollToPositionWithOffset(II)V

    .line 33
    .line 34
    .line 35
    :cond_1
    iget p2, p0, Lm4/b;->k:I

    .line 36
    .line 37
    if-eqz p2, :cond_2

    .line 38
    .line 39
    if-nez p3, :cond_3

    .line 40
    .line 41
    :cond_2
    const/4 p2, 0x0

    .line 42
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 43
    .line 44
    .line 45
    :cond_3
    return-void
.end method

.method public E(Z)V
    .locals 1

    .line 1
    const-class v0, Lm4/b;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iput-boolean p1, p0, Lm4/b;->z:Z

    .line 5
    .line 6
    iget-boolean p1, p0, Lm4/b;->p:Z

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lm4/b;->A()V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :goto_0
    monitor-exit v0

    .line 17
    return-void

    .line 18
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw p1
.end method

.method public F(Li4/a;)V
    .locals 4
    .param p1    # Li4/a;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-boolean v0, p0, Lm4/b;->p:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 7
    .line 8
    invoke-virtual {p1}, Li4/a;->c()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iget-object v2, p0, Lm4/b;->a:Lo4/c;

    .line 13
    .line 14
    invoke-virtual {v2, p1}, Lo4/c;->H(Li4/a;)V

    .line 15
    .line 16
    .line 17
    iput v1, p0, Lm4/b;->g:I

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Landroid/view/View;

    .line 24
    .line 25
    instance-of v2, p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 26
    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 30
    .line 31
    iput-object p1, p0, Lm4/b;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 32
    .line 33
    :cond_1
    iget-object p1, p0, Lm4/b;->a:Lo4/c;

    .line 34
    .line 35
    invoke-virtual {p1, v0, v1}, Lo4/c;->A(Landroid/view/View;I)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_2

    .line 40
    .line 41
    return-void

    .line 42
    :cond_2
    const/4 p1, 0x1

    .line 43
    iput-boolean p1, p0, Lm4/b;->d:Z

    .line 44
    .line 45
    invoke-virtual {p0}, Lm4/b;->q()V

    .line 46
    .line 47
    .line 48
    iput v1, p0, Lm4/b;->k:I

    .line 49
    .line 50
    iget-object p1, p0, Lm4/b;->a:Lo4/c;

    .line 51
    .line 52
    invoke-virtual {p1}, Lo4/c;->w()V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lm4/b;->c:Lm4/a;

    .line 56
    .line 57
    iget v1, p0, Lm4/b;->l:F

    .line 58
    .line 59
    iget v2, p0, Lm4/b;->m:F

    .line 60
    .line 61
    iget-object v3, p0, Lm4/b;->a:Lo4/c;

    .line 62
    .line 63
    invoke-virtual {v3}, Lo4/c;->n()F

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    invoke-virtual {p1, v0, v1, v2, v3}, Lm4/a;->b(Landroid/view/View;FFF)V

    .line 68
    .line 69
    .line 70
    iget-object p1, p0, Lm4/b;->a:Lo4/c;

    .line 71
    .line 72
    iget-object v1, p0, Lm4/b;->c:Lm4/a;

    .line 73
    .line 74
    invoke-virtual {v1}, Lm4/a;->c()Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {p1, v1}, Lo4/c;->x(Landroid/view/View;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView$p;

    .line 86
    .line 87
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    iget v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 92
    .line 93
    add-int/2addr v0, v1

    .line 94
    iget p1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 95
    .line 96
    add-int/2addr v0, p1

    .line 97
    iput v0, p0, Lm4/b;->n:I

    .line 98
    .line 99
    return-void
.end method

.method public final G()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lm4/b;->d:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    iget v0, p0, Lm4/b;->k:I

    .line 7
    .line 8
    iput v0, p0, Lm4/b;->h:I

    .line 9
    .line 10
    iget-object v2, p0, Lm4/b;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    .line 12
    iput-object v2, p0, Lm4/b;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 13
    .line 14
    iget-object v3, p0, Lm4/b;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 15
    .line 16
    if-eq v3, v2, :cond_0

    .line 17
    .line 18
    iget-boolean v4, p0, Lm4/b;->o:Z

    .line 19
    .line 20
    if-eqz v4, :cond_1

    .line 21
    .line 22
    :cond_0
    iget-object v4, p0, Lm4/b;->a:Lo4/c;

    .line 23
    .line 24
    iget v5, p0, Lm4/b;->g:I

    .line 25
    .line 26
    invoke-virtual {v4, v3, v2, v5, v0}, Lo4/c;->v(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView;II)V

    .line 27
    .line 28
    .line 29
    :cond_1
    iput-boolean v1, p0, Lm4/b;->o:Z

    .line 30
    .line 31
    iput-boolean v1, p0, Lm4/b;->x:Z

    .line 32
    .line 33
    :cond_2
    iget-object v0, p0, Lm4/b;->c:Lm4/a;

    .line 34
    .line 35
    invoke-virtual {v0}, Lm4/a;->f()V

    .line 36
    .line 37
    .line 38
    iput-boolean v1, p0, Lm4/b;->d:Z

    .line 39
    .line 40
    invoke-virtual {p0}, Lm4/b;->A()V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final j(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;IFF)I
    .locals 0

    .line 1
    const/4 p4, -0x1

    .line 2
    if-ne p3, p4, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 5
    .line 6
    .line 7
    move-result-object p4

    .line 8
    invoke-virtual {p4}, Landroidx/recyclerview/widget/RecyclerView$g;->getItemCount()I

    .line 9
    .line 10
    .line 11
    move-result p4

    .line 12
    if-nez p4, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    if-eqz p2, :cond_2

    .line 17
    .line 18
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    int-to-float p1, p1

    .line 23
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    int-to-float p2, p2

    .line 28
    iget-object p4, p0, Lm4/b;->a:Lo4/c;

    .line 29
    .line 30
    invoke-virtual {p4}, Lo4/c;->m()F

    .line 31
    .line 32
    .line 33
    move-result p4

    .line 34
    mul-float p2, p2, p4

    .line 35
    .line 36
    add-float/2addr p1, p2

    .line 37
    cmpg-float p1, p1, p5

    .line 38
    .line 39
    if-gez p1, :cond_1

    .line 40
    .line 41
    add-int/lit8 p3, p3, 0x1

    .line 42
    .line 43
    :cond_1
    move p1, p3

    .line 44
    :goto_0
    return p1

    .line 45
    :cond_2
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$g;->getItemCount()I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    return p1
.end method

.method public final k(Landroid/view/MotionEvent;)Z
    .locals 12

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, 0x1

    .line 7
    const/4 v3, 0x0

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-ne v0, v2, :cond_d

    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lm4/b;->t:I

    .line 17
    .line 18
    const/4 v1, -0x1

    .line 19
    if-eq v0, v1, :cond_d

    .line 20
    .line 21
    iget v0, p0, Lm4/b;->s:I

    .line 22
    .line 23
    if-eq v0, v1, :cond_d

    .line 24
    .line 25
    iget v0, p0, Lm4/b;->r:F

    .line 26
    .line 27
    const/high16 v4, -0x40800000    # -1.0f

    .line 28
    .line 29
    cmpl-float v0, v0, v4

    .line 30
    .line 31
    if-eqz v0, :cond_d

    .line 32
    .line 33
    iget v0, p0, Lm4/b;->q:F

    .line 34
    .line 35
    cmpl-float v0, v0, v4

    .line 36
    .line 37
    if-eqz v0, :cond_d

    .line 38
    .line 39
    iget v0, p0, Lm4/b;->v:I

    .line 40
    .line 41
    if-eq v0, v1, :cond_d

    .line 42
    .line 43
    iget v0, p0, Lm4/b;->w:I

    .line 44
    .line 45
    if-eq v0, v1, :cond_d

    .line 46
    .line 47
    iget-boolean v0, p0, Lm4/b;->d:Z

    .line 48
    .line 49
    if-nez v0, :cond_d

    .line 50
    .line 51
    iget-boolean v0, p0, Lm4/b;->z:Z

    .line 52
    .line 53
    if-eqz v0, :cond_1

    .line 54
    .line 55
    goto/16 :goto_1

    .line 56
    .line 57
    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    iget v4, p0, Lm4/b;->q:F

    .line 66
    .line 67
    sub-float/2addr v4, v0

    .line 68
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    iget v5, p0, Lm4/b;->r:F

    .line 73
    .line 74
    sub-float/2addr v5, v1

    .line 75
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-ne p1, v2, :cond_2

    .line 84
    .line 85
    const/4 p1, 0x1

    .line 86
    goto :goto_0

    .line 87
    :cond_2
    const/4 p1, 0x0

    .line 88
    :goto_0
    new-instance v6, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    .line 93
    const-string v7, "deleteIfNecessary: (mDown_rawX - rawx)="

    .line 94
    .line 95
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string v7, ",(mDwon_rawY-rawY)="

    .line 102
    .line 103
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    const-string v7, "TAG_1152"

    .line 114
    .line 115
    invoke-static {v7, v6}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 116
    .line 117
    .line 118
    float-to-double v6, v4

    .line 119
    iget v4, p0, Lm4/b;->w:I

    .line 120
    .line 121
    int-to-double v8, v4

    .line 122
    const-wide v10, 0x3fd3333333333333L    # 0.3

    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    mul-double v8, v8, v10

    .line 128
    .line 129
    cmpl-double v10, v6, v8

    .line 130
    .line 131
    if-lez v10, :cond_b

    .line 132
    .line 133
    int-to-float v4, v4

    .line 134
    cmpg-float v4, v5, v4

    .line 135
    .line 136
    if-gez v4, :cond_b

    .line 137
    .line 138
    iget-object v4, p0, Lm4/b;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 139
    .line 140
    invoke-virtual {p0, v4, v0, v1}, Lm4/b;->n(Landroid/view/View;FF)[F

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    iget-object v1, p0, Lm4/b;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 145
    .line 146
    aget v4, v0, v3

    .line 147
    .line 148
    aget v0, v0, v2

    .line 149
    .line 150
    invoke-virtual {v1, v4, v0}, Landroidx/recyclerview/widget/RecyclerView;->findChildViewUnder(FF)Landroid/view/View;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    if-nez v0, :cond_3

    .line 155
    .line 156
    return v3

    .line 157
    :cond_3
    invoke-virtual {p0, v0}, Lm4/b;->o(Landroid/view/View;)I

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    invoke-virtual {p0, v0}, Lm4/b;->l(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    if-nez v0, :cond_4

    .line 166
    .line 167
    return v3

    .line 168
    :cond_4
    iget v4, p0, Lm4/b;->q:F

    .line 169
    .line 170
    iget v5, p0, Lm4/b;->r:F

    .line 171
    .line 172
    invoke-virtual {p0, v0, v4, v5}, Lm4/b;->n(Landroid/view/View;FF)[F

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    aget v5, v4, v3

    .line 177
    .line 178
    aget v4, v4, v2

    .line 179
    .line 180
    invoke-virtual {v0, v5, v4}, Landroidx/recyclerview/widget/RecyclerView;->findChildViewUnder(FF)Landroid/view/View;

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    if-nez v4, :cond_5

    .line 185
    .line 186
    return v3

    .line 187
    :cond_5
    invoke-virtual {p0, v4}, Lm4/b;->o(Landroid/view/View;)I

    .line 188
    .line 189
    .line 190
    move-result v5

    .line 191
    iget v6, p0, Lm4/b;->s:I

    .line 192
    .line 193
    if-ne v6, v1, :cond_9

    .line 194
    .line 195
    iget v1, p0, Lm4/b;->t:I

    .line 196
    .line 197
    if-ne v5, v1, :cond_9

    .line 198
    .line 199
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    check-cast v1, Lh4/a;

    .line 204
    .line 205
    invoke-virtual {v1, v5}, Lh4/a;->getItem(I)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    iget-object v6, p0, Lm4/b;->a:Lo4/c;

    .line 210
    .line 211
    invoke-virtual {v6, v1}, Lo4/c;->l(Ljava/lang/Object;)Ln4/g;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    invoke-interface {v1}, Ln4/g;->isCanSlideRemove()Z

    .line 216
    .line 217
    .line 218
    move-result v1

    .line 219
    if-nez v1, :cond_6

    .line 220
    .line 221
    return v3

    .line 222
    :cond_6
    iget-boolean v1, p0, Lm4/b;->p:Z

    .line 223
    .line 224
    if-nez v1, :cond_7

    .line 225
    .line 226
    iget-object v1, p0, Lm4/b;->c:Lm4/a;

    .line 227
    .line 228
    iget v6, p0, Lm4/b;->q:F

    .line 229
    .line 230
    iget v7, p0, Lm4/b;->r:F

    .line 231
    .line 232
    iget-object v8, p0, Lm4/b;->a:Lo4/c;

    .line 233
    .line 234
    invoke-virtual {v8}, Lo4/c;->n()F

    .line 235
    .line 236
    .line 237
    move-result v8

    .line 238
    invoke-virtual {v1, v4, v6, v7, v8}, Lm4/a;->b(Landroid/view/View;FFF)V

    .line 239
    .line 240
    .line 241
    :cond_7
    iget-object v1, p0, Lm4/b;->a:Lo4/c;

    .line 242
    .line 243
    invoke-virtual {v1, v0, v5}, Lo4/c;->f(Landroidx/recyclerview/widget/RecyclerView;I)Z

    .line 244
    .line 245
    .line 246
    move-result v1

    .line 247
    iput-boolean v2, p0, Lm4/b;->p:Z

    .line 248
    .line 249
    if-nez v1, :cond_8

    .line 250
    .line 251
    return v3

    .line 252
    :cond_8
    iget-object v1, p0, Lm4/b;->a:Lo4/c;

    .line 253
    .line 254
    invoke-virtual {v1}, Lo4/c;->i()Landroid/graphics/drawable/Drawable;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    iget-object v4, p0, Lm4/b;->c:Lm4/a;

    .line 259
    .line 260
    invoke-virtual {v4, v1}, Lm4/a;->h(Landroid/graphics/drawable/Drawable;)V

    .line 261
    .line 262
    .line 263
    iget-object v1, p0, Lm4/b;->a:Lo4/c;

    .line 264
    .line 265
    invoke-virtual {v1, v0, v5, p1}, Lo4/c;->F(Landroidx/recyclerview/widget/RecyclerView;IZ)Z

    .line 266
    .line 267
    .line 268
    move-result v1

    .line 269
    iput-boolean v1, p0, Lm4/b;->u:Z

    .line 270
    .line 271
    if-eqz p1, :cond_a

    .line 272
    .line 273
    if-eqz v1, :cond_a

    .line 274
    .line 275
    iget-object p1, p0, Lm4/b;->a:Lo4/c;

    .line 276
    .line 277
    invoke-virtual {p1, v0, v5}, Lo4/c;->G(Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {p0}, Lm4/b;->A()V

    .line 281
    .line 282
    .line 283
    return v2

    .line 284
    :cond_9
    invoke-virtual {p0}, Lm4/b;->A()V

    .line 285
    .line 286
    .line 287
    :cond_a
    if-eqz p1, :cond_d

    .line 288
    .line 289
    invoke-virtual {p0}, Lm4/b;->A()V

    .line 290
    .line 291
    .line 292
    goto :goto_1

    .line 293
    :cond_b
    iget-boolean v0, p0, Lm4/b;->p:Z

    .line 294
    .line 295
    if-nez v0, :cond_c

    .line 296
    .line 297
    if-eqz p1, :cond_d

    .line 298
    .line 299
    :cond_c
    invoke-virtual {p0}, Lm4/b;->A()V

    .line 300
    .line 301
    .line 302
    :cond_d
    :goto_1
    return v3
.end method

.method public l(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_1
    instance-of v1, p1, Landroid/view/ViewGroup;

    .line 13
    .line 14
    if-eqz v1, :cond_3

    .line 15
    .line 16
    check-cast p1, Landroid/view/ViewGroup;

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x0

    .line 23
    :goto_0
    if-ge v2, v1, :cond_3

    .line 24
    .line 25
    invoke-virtual {p1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {p0, v3}, Lm4/b;->l(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    if-eqz v3, :cond_2

    .line 34
    .line 35
    return-object v3

    .line 36
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_3
    return-object v0
.end method

.method public m()Landroidx/recyclerview/widget/RecyclerView;
    .locals 1

    .line 1
    iget-object v0, p0, Lm4/b;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n(Landroid/view/View;FF)[F
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v1, v0, [I

    .line 3
    .line 4
    invoke-virtual {p1, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 5
    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    aget v3, v1, v2

    .line 9
    .line 10
    int-to-float v3, v3

    .line 11
    sub-float/2addr p2, v3

    .line 12
    const/4 v3, 0x1

    .line 13
    aget v1, v1, v3

    .line 14
    .line 15
    int-to-float v1, v1

    .line 16
    sub-float/2addr p3, v1

    .line 17
    new-array v0, v0, [F

    .line 18
    .line 19
    aput p2, v0, v2

    .line 20
    .line 21
    aput p3, v0, v3

    .line 22
    .line 23
    aget p2, v0, v2

    .line 24
    .line 25
    iget-object p3, p0, Lm4/b;->a:Lo4/c;

    .line 26
    .line 27
    invoke-virtual {p3}, Lo4/c;->n()F

    .line 28
    .line 29
    .line 30
    move-result p3

    .line 31
    div-float/2addr p2, p3

    .line 32
    aput p2, v0, v2

    .line 33
    .line 34
    aget p2, v0, v3

    .line 35
    .line 36
    iget-object p3, p0, Lm4/b;->a:Lo4/c;

    .line 37
    .line 38
    invoke-virtual {p3}, Lo4/c;->n()F

    .line 39
    .line 40
    .line 41
    move-result p3

    .line 42
    div-float/2addr p2, p3

    .line 43
    aput p2, v0, v3

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 50
    .line 51
    .line 52
    move-result p3

    .line 53
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    sub-int/2addr p3, p1

    .line 58
    aget p1, v0, v3

    .line 59
    .line 60
    int-to-float p2, p2

    .line 61
    invoke-static {p1, p2}, Ljava/lang/Math;->max(FF)F

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    int-to-float p2, p3

    .line 66
    invoke-static {p1, p2}, Ljava/lang/Math;->min(FF)F

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    aput p1, v0, v3

    .line 71
    .line 72
    return-object v0
.end method

.method public final o(Landroid/view/View;)I
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    :try_start_0
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView$p;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$p;->a()I

    .line 12
    .line 13
    .line 14
    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    return p1

    .line 16
    :catch_0
    move-exception p1

    .line 17
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 18
    .line 19
    .line 20
    return v0
.end method

.method public final p(Landroid/view/View;II)I
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lm4/b;->o(Landroid/view/View;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, -0x1

    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    return p1

    .line 9
    :cond_0
    iget v1, p0, Lm4/b;->k:I

    .line 10
    .line 11
    if-ne p1, v1, :cond_2

    .line 12
    .line 13
    if-eq p2, p3, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    return v0

    .line 17
    :cond_2
    :goto_0
    return p1
.end method

.method public final q()V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lm4/b;->i:I

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lm4/b;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    return-void
.end method

.method public r()Z
    .locals 2

    .line 1
    const-class v0, Lm4/b;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lm4/b;->p:Z

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return v1

    .line 8
    :catchall_0
    move-exception v1

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw v1
.end method

.method public final s(II)Z
    .locals 1

    .line 1
    if-eq p1, p2, :cond_0

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    if-eq p2, v0, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    return p1
.end method

.method public setOnItemDragListener(Lo4/c;)V
    .locals 0
    .param p1    # Lo4/c;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lm4/b;->a:Lo4/c;

    .line 2
    .line 3
    return-void
.end method

.method public final t(FLandroid/view/View;)Z
    .locals 1

    .line 1
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    cmpl-float v0, p1, v0

    .line 7
    .line 8
    if-ltz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p2}, Landroid/view/View;->getBottom()I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    int-to-float p2, p2

    .line 15
    cmpg-float p1, p1, p2

    .line 16
    .line 17
    if-gtz p1, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    :goto_0
    return p1
.end method

.method public final u(Landroid/view/View;IIF)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_3

    .line 3
    .line 4
    const/4 v1, -0x1

    .line 5
    if-eq p2, v1, :cond_3

    .line 6
    .line 7
    if-eq p3, v1, :cond_3

    .line 8
    .line 9
    if-ne p2, p3, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    int-to-float v1, v1

    .line 17
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    int-to-float p1, p1

    .line 22
    iget-object v2, p0, Lm4/b;->a:Lo4/c;

    .line 23
    .line 24
    invoke-virtual {v2}, Lo4/c;->m()F

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    mul-float p1, p1, v2

    .line 29
    .line 30
    add-float/2addr v1, p1

    .line 31
    float-to-int p1, v1

    .line 32
    const/4 v1, 0x1

    .line 33
    if-le p2, p3, :cond_2

    .line 34
    .line 35
    int-to-float p1, p1

    .line 36
    cmpg-float p1, p4, p1

    .line 37
    .line 38
    if-gez p1, :cond_1

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    :cond_1
    return v0

    .line 42
    :cond_2
    int-to-float p1, p1

    .line 43
    cmpl-float p1, p4, p1

    .line 44
    .line 45
    if-lez p1, :cond_3

    .line 46
    .line 47
    const/4 v0, 0x1

    .line 48
    :cond_3
    :goto_0
    return v0
.end method

.method public final v(II)Z
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    if-eq p2, v0, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    return p1
.end method

.method public final w(II)Z
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    if-eq p2, v0, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    return p1
.end method

.method public final x(FFZ)Z
    .locals 24

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    move/from16 v0, p1

    .line 4
    .line 5
    move/from16 v1, p2

    .line 6
    .line 7
    iget-object v2, v6, Lm4/b;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 8
    .line 9
    invoke-virtual {v6, v2, v0, v1}, Lm4/b;->n(Landroid/view/View;FF)[F

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    iget-object v3, v6, Lm4/b;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    aget v5, v2, v4

    .line 17
    .line 18
    const/4 v7, 0x1

    .line 19
    aget v2, v2, v7

    .line 20
    .line 21
    invoke-virtual {v3, v5, v2}, Landroidx/recyclerview/widget/RecyclerView;->findChildViewUnder(FF)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v6, v2}, Lm4/b;->o(Landroid/view/View;)I

    .line 26
    .line 27
    .line 28
    move-result v14

    .line 29
    invoke-virtual {v6, v2}, Lm4/b;->l(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView;

    .line 30
    .line 31
    .line 32
    move-result-object v15

    .line 33
    iget-object v2, v6, Lm4/b;->a:Lo4/c;

    .line 34
    .line 35
    invoke-virtual {v2}, Lo4/c;->h()Ln4/f;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v2, v3}, Lo4/c;->l(Ljava/lang/Object;)Ln4/g;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-interface {v2}, Ln4/g;->isCanChangeRecycler()Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    const/4 v13, -0x1

    .line 48
    if-eq v14, v13, :cond_8

    .line 49
    .line 50
    if-eqz v15, :cond_8

    .line 51
    .line 52
    if-nez v2, :cond_0

    .line 53
    .line 54
    iget-object v2, v6, Lm4/b;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 55
    .line 56
    if-eq v15, v2, :cond_0

    .line 57
    .line 58
    goto/16 :goto_1

    .line 59
    .line 60
    :cond_0
    invoke-virtual {v6, v15, v0, v1}, Lm4/b;->n(Landroid/view/View;FF)[F

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    aget v4, v0, v4

    .line 65
    .line 66
    aget v12, v0, v7

    .line 67
    .line 68
    invoke-virtual {v15, v4, v12}, Landroidx/recyclerview/widget/RecyclerView;->findChildViewUnder(FF)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object v11

    .line 72
    iget v0, v6, Lm4/b;->i:I

    .line 73
    .line 74
    invoke-virtual {v6, v11, v0, v14}, Lm4/b;->p(Landroid/view/View;II)I

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    iget v0, v6, Lm4/b;->i:I

    .line 79
    .line 80
    invoke-virtual {v6, v0, v14}, Lm4/b;->w(II)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_2

    .line 85
    .line 86
    iget-object v0, v6, Lm4/b;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 87
    .line 88
    if-ne v15, v0, :cond_2

    .line 89
    .line 90
    iget-object v0, v6, Lm4/b;->a:Lo4/c;

    .line 91
    .line 92
    invoke-virtual {v0, v15, v14}, Lo4/c;->E(Landroidx/recyclerview/widget/RecyclerView;I)Z

    .line 93
    .line 94
    .line 95
    iput v14, v6, Lm4/b;->i:I

    .line 96
    .line 97
    iput-object v15, v6, Lm4/b;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 98
    .line 99
    :cond_1
    move-object v4, v11

    .line 100
    move v1, v12

    .line 101
    move-object v11, v15

    .line 102
    const/4 v5, -0x1

    .line 103
    goto/16 :goto_0

    .line 104
    .line 105
    :cond_2
    iget v0, v6, Lm4/b;->i:I

    .line 106
    .line 107
    invoke-virtual {v6, v0, v14}, Lm4/b;->s(II)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_1

    .line 112
    .line 113
    iget-object v0, v6, Lm4/b;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 114
    .line 115
    if-eq v15, v0, :cond_1

    .line 116
    .line 117
    move-object/from16 v0, p0

    .line 118
    .line 119
    move-object v1, v15

    .line 120
    move-object v2, v11

    .line 121
    move v5, v12

    .line 122
    invoke-virtual/range {v0 .. v5}, Lm4/b;->j(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;IFF)I

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-eq v0, v13, :cond_4

    .line 127
    .line 128
    iget-object v8, v6, Lm4/b;->a:Lo4/c;

    .line 129
    .line 130
    iget-object v9, v6, Lm4/b;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 131
    .line 132
    iget v1, v6, Lm4/b;->k:I

    .line 133
    .line 134
    iget v2, v6, Lm4/b;->i:I

    .line 135
    .line 136
    move-object v10, v15

    .line 137
    move-object v4, v11

    .line 138
    move v11, v1

    .line 139
    move v1, v12

    .line 140
    move v12, v0

    .line 141
    const/4 v5, -0x1

    .line 142
    move v13, v2

    .line 143
    invoke-virtual/range {v8 .. v14}, Lo4/c;->D(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView;IIII)I

    .line 144
    .line 145
    .line 146
    move-result v2

    .line 147
    iget-object v3, v6, Lm4/b;->a:Lo4/c;

    .line 148
    .line 149
    iget-object v8, v6, Lm4/b;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 150
    .line 151
    iget v9, v6, Lm4/b;->k:I

    .line 152
    .line 153
    iget v10, v6, Lm4/b;->i:I

    .line 154
    .line 155
    move-object v11, v15

    .line 156
    move-object v15, v3

    .line 157
    move-object/from16 v16, v8

    .line 158
    .line 159
    move-object/from16 v17, v11

    .line 160
    .line 161
    move/from16 v18, v9

    .line 162
    .line 163
    move/from16 v19, v0

    .line 164
    .line 165
    move/from16 v20, v10

    .line 166
    .line 167
    move/from16 v21, v2

    .line 168
    .line 169
    invoke-virtual/range {v15 .. v21}, Lo4/c;->C(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView;IIII)I

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    iget-object v0, v6, Lm4/b;->a:Lo4/c;

    .line 174
    .line 175
    iget-object v8, v6, Lm4/b;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 176
    .line 177
    iget v9, v6, Lm4/b;->k:I

    .line 178
    .line 179
    iget v10, v6, Lm4/b;->i:I

    .line 180
    .line 181
    move-object v15, v0

    .line 182
    move-object/from16 v16, v8

    .line 183
    .line 184
    move/from16 v18, v9

    .line 185
    .line 186
    move/from16 v19, v3

    .line 187
    .line 188
    move/from16 v20, v10

    .line 189
    .line 190
    move/from16 v22, p3

    .line 191
    .line 192
    move-object/from16 v23, v0

    .line 193
    .line 194
    invoke-virtual/range {v15 .. v23}, Lo4/c;->B(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView;IIIIZLo4/c;)Z

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    iput-boolean v0, v6, Lm4/b;->o:Z

    .line 199
    .line 200
    if-nez v0, :cond_3

    .line 201
    .line 202
    return v7

    .line 203
    :cond_3
    iput v2, v6, Lm4/b;->i:I

    .line 204
    .line 205
    iput-object v11, v6, Lm4/b;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 206
    .line 207
    iput v3, v6, Lm4/b;->k:I

    .line 208
    .line 209
    goto :goto_0

    .line 210
    :cond_4
    move-object v4, v11

    .line 211
    move v1, v12

    .line 212
    move-object v11, v15

    .line 213
    const/4 v5, -0x1

    .line 214
    move v3, v0

    .line 215
    :goto_0
    iget-object v0, v6, Lm4/b;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 216
    .line 217
    iput-object v0, v6, Lm4/b;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 218
    .line 219
    if-ne v3, v5, :cond_5

    .line 220
    .line 221
    return v7

    .line 222
    :cond_5
    iget v0, v6, Lm4/b;->k:I

    .line 223
    .line 224
    invoke-virtual {v6, v4, v0, v3, v1}, Lm4/b;->u(Landroid/view/View;IIF)Z

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    if-eqz v0, :cond_7

    .line 229
    .line 230
    iget-object v0, v6, Lm4/b;->a:Lo4/c;

    .line 231
    .line 232
    iget v1, v6, Lm4/b;->k:I

    .line 233
    .line 234
    iget v2, v6, Lm4/b;->i:I

    .line 235
    .line 236
    invoke-virtual {v0, v11, v1, v3, v2}, Lo4/c;->z(Landroidx/recyclerview/widget/RecyclerView;III)I

    .line 237
    .line 238
    .line 239
    move-result v0

    .line 240
    iget-object v1, v6, Lm4/b;->a:Lo4/c;

    .line 241
    .line 242
    iget v2, v6, Lm4/b;->k:I

    .line 243
    .line 244
    iget v3, v6, Lm4/b;->i:I

    .line 245
    .line 246
    invoke-virtual {v1, v11, v2, v0, v3}, Lo4/c;->y(Landroidx/recyclerview/widget/RecyclerView;III)Z

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    if-nez v1, :cond_6

    .line 251
    .line 252
    return v7

    .line 253
    :cond_6
    invoke-virtual {v6, v11, v4, v0}, Lm4/b;->D(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;I)V

    .line 254
    .line 255
    .line 256
    iput v0, v6, Lm4/b;->k:I

    .line 257
    .line 258
    :cond_7
    return v7

    .line 259
    :cond_8
    :goto_1
    return v4
.end method

.method public y(Landroid/view/MotionEvent;)Z
    .locals 5
    .param p1    # Landroid/view/MotionEvent;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lm4/b;->l:F

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lm4/b;->m:F

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lm4/b;->z(Landroid/view/MotionEvent;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lm4/b;->k(Landroid/view/MotionEvent;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iput-boolean v0, p0, Lm4/b;->x:Z

    .line 21
    .line 22
    iget-boolean v0, p0, Lm4/b;->p:Z

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    return v1

    .line 28
    :cond_0
    iget-boolean v0, p0, Lm4/b;->d:Z

    .line 29
    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    return v1

    .line 33
    :cond_1
    iget-object v0, p0, Lm4/b;->c:Lm4/a;

    .line 34
    .line 35
    iget v2, p0, Lm4/b;->l:F

    .line 36
    .line 37
    float-to-int v2, v2

    .line 38
    iget v3, p0, Lm4/b;->m:F

    .line 39
    .line 40
    float-to-int v3, v3

    .line 41
    invoke-virtual {v0, v2, v3}, Lm4/a;->g(II)V

    .line 42
    .line 43
    .line 44
    iget v0, p0, Lm4/b;->l:F

    .line 45
    .line 46
    iget v2, p0, Lm4/b;->m:F

    .line 47
    .line 48
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    const/4 v4, 0x1

    .line 53
    if-ne v3, v4, :cond_2

    .line 54
    .line 55
    const/4 v3, 0x1

    .line 56
    goto :goto_0

    .line 57
    :cond_2
    const/4 v3, 0x0

    .line 58
    :goto_0
    invoke-virtual {p0, v0, v2, v3}, Lm4/b;->x(FFZ)Z

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-ne v0, v4, :cond_3

    .line 66
    .line 67
    const/4 v0, 0x1

    .line 68
    goto :goto_1

    .line 69
    :cond_3
    const/4 v0, 0x0

    .line 70
    :goto_1
    invoke-virtual {p0, v0}, Lm4/b;->C(Z)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eq v0, v4, :cond_4

    .line 78
    .line 79
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    const/4 v2, 0x3

    .line 84
    if-eq v0, v2, :cond_4

    .line 85
    .line 86
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    const/4 v0, 0x4

    .line 91
    if-ne p1, v0, :cond_5

    .line 92
    .line 93
    :cond_4
    invoke-virtual {p0}, Lm4/b;->G()V

    .line 94
    .line 95
    .line 96
    :cond_5
    return v1
.end method

.method public final z(Landroid/view/MotionEvent;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_3

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lm4/b;->q:F

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iput p1, p0, Lm4/b;->r:F

    .line 18
    .line 19
    iget-object v0, p0, Lm4/b;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 20
    .line 21
    iget v1, p0, Lm4/b;->q:F

    .line 22
    .line 23
    invoke-virtual {p0, v0, v1, p1}, Lm4/b;->n(Landroid/view/View;FF)[F

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget-object v0, p0, Lm4/b;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    aget v2, p1, v1

    .line 31
    .line 32
    const/4 v3, 0x1

    .line 33
    aget p1, p1, v3

    .line 34
    .line 35
    invoke-virtual {v0, v2, p1}, Landroidx/recyclerview/widget/RecyclerView;->findChildViewUnder(FF)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-nez p1, :cond_0

    .line 40
    .line 41
    return-void

    .line 42
    :cond_0
    invoke-virtual {p0, p1}, Lm4/b;->o(Landroid/view/View;)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iput v0, p0, Lm4/b;->s:I

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Lm4/b;->l(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-nez p1, :cond_1

    .line 53
    .line 54
    return-void

    .line 55
    :cond_1
    iget v0, p0, Lm4/b;->q:F

    .line 56
    .line 57
    iget v2, p0, Lm4/b;->r:F

    .line 58
    .line 59
    invoke-virtual {p0, p1, v0, v2}, Lm4/b;->n(Landroid/view/View;FF)[F

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    aget v2, v0, v1

    .line 64
    .line 65
    aget v0, v0, v3

    .line 66
    .line 67
    invoke-virtual {p1, v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->findChildViewUnder(FF)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    if-nez p1, :cond_2

    .line 72
    .line 73
    return-void

    .line 74
    :cond_2
    invoke-virtual {p0, p1}, Lm4/b;->o(Landroid/view/View;)I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    iput v0, p0, Lm4/b;->t:I

    .line 79
    .line 80
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    iput v0, p0, Lm4/b;->v:I

    .line 85
    .line 86
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    iput p1, p0, Lm4/b;->w:I

    .line 91
    .line 92
    iput-boolean v1, p0, Lm4/b;->z:Z

    .line 93
    .line 94
    :cond_3
    return-void
.end method
