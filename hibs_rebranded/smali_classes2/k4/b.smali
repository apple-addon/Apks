.class public Lk4/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:I

.field public b:Z

.field public c:Z

.field public d:Lk4/c;

.field public e:J

.field public f:Landroid/view/animation/Interpolator;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lk4/b;->a:I

    .line 6
    .line 7
    const-wide/16 v0, 0x190

    .line 8
    .line 9
    iput-wide v0, p0, Lk4/b;->e:J

    .line 10
    .line 11
    new-instance v0, Landroid/view/animation/LinearInterpolator;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lk4/b;->f:Landroid/view/animation/Interpolator;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lk4/b;->a:I

    .line 3
    .line 4
    return-void
.end method

.method public b(Lk4/c;Z)V
    .locals 1
    .param p1    # Lk4/c;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lk4/b;->b:Z

    .line 3
    .line 4
    iput-boolean p2, p0, Lk4/b;->c:Z

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    new-instance p1, Lk4/f;

    .line 9
    .line 10
    invoke-direct {p1}, Lk4/f;-><init>()V

    .line 11
    .line 12
    .line 13
    :cond_0
    iput-object p1, p0, Lk4/b;->d:Lk4/c;

    .line 14
    .line 15
    return-void
.end method

.method public c()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lk4/b;->e:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public d()Lk4/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lk4/b;->d:Lk4/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()Landroid/view/animation/Interpolator;
    .locals 1

    .line 1
    iget-object v0, p0, Lk4/b;->f:Landroid/view/animation/Interpolator;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lk4/b;->b:Z

    .line 2
    .line 3
    return v0
.end method

.method public g()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lk4/b;->c:Z

    .line 2
    .line 3
    return v0
.end method

.method public h(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lk4/b;->e:J

    .line 2
    .line 3
    return-void
.end method

.method public i(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lk4/b;->b:Z

    .line 2
    .line 3
    return-void
.end method

.method public j(Lk4/c;)V
    .locals 0
    .param p1    # Lk4/c;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lk4/b;->d:Lk4/c;

    .line 2
    .line 3
    return-void
.end method

.method public k(Landroid/view/animation/Interpolator;)V
    .locals 0
    .param p1    # Landroid/view/animation/Interpolator;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lk4/b;->f:Landroid/view/animation/Interpolator;

    .line 2
    .line 3
    return-void
.end method

.method public l(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lk4/b;->c:Z

    .line 2
    .line 3
    return-void
.end method

.method public m(Landroid/animation/Animator;)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lk4/b;->e:J

    .line 2
    .line 3
    invoke-virtual {p1, v0, v1}, Landroid/animation/Animator;->setDuration(J)Landroid/animation/Animator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/animation/Animator;->start()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lk4/b;->f:Landroid/view/animation/Interpolator;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public n(Li4/a;)V
    .locals 4
    .param p1    # Li4/a;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-boolean v0, p0, Lk4/b;->b:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-boolean v0, p0, Lk4/b;->c:Z

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p1}, Li4/a;->c()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget v1, p0, Lk4/b;->a:I

    .line 15
    .line 16
    if-le v0, v1, :cond_3

    .line 17
    .line 18
    :cond_1
    iget-object v0, p0, Lk4/b;->d:Lk4/c;

    .line 19
    .line 20
    iget-object v1, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 21
    .line 22
    invoke-interface {v0, v1}, Lk4/c;->a(Landroid/view/View;)[Landroid/animation/Animator;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    array-length v1, v0

    .line 27
    const/4 v2, 0x0

    .line 28
    :goto_0
    if-ge v2, v1, :cond_2

    .line 29
    .line 30
    aget-object v3, v0, v2

    .line 31
    .line 32
    invoke-virtual {p0, v3}, Lk4/b;->m(Landroid/animation/Animator;)V

    .line 33
    .line 34
    .line 35
    add-int/lit8 v2, v2, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    invoke-virtual {p1}, Li4/a;->c()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    iput p1, p0, Lk4/b;->a:I

    .line 43
    .line 44
    :cond_3
    return-void
.end method
