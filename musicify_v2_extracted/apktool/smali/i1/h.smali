.class public abstract Li1/h;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/L0;
.implements Lo1/D0;
.implements Lo1/h;


# instance fields
.field public L:Lo1/q;

.field public M:Li1/b;

.field public Q:Z


# direct methods
.method public constructor <init>(Li1/b;Lo1/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Li1/h;->L:Lo1/q;

    .line 5
    .line 6
    iput-object p1, p0, Li1/h;->M:Li1/b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final S0()J
    .locals 4

    .line 1
    iget-object v0, p0, Li1/h;->L:Lo1/q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget-object p0, p0, Lo1/E;->b0:LO1/c;

    .line 10
    .line 11
    sget v1, Lo1/J0;->b:I

    .line 12
    .line 13
    iget v1, v0, Lo1/q;->a:F

    .line 14
    .line 15
    invoke-interface {p0, v1}, LO1/c;->x0(F)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    iget v2, v0, Lo1/q;->b:F

    .line 20
    .line 21
    invoke-interface {p0, v2}, LO1/c;->x0(F)I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    iget v3, v0, Lo1/q;->c:F

    .line 26
    .line 27
    invoke-interface {p0, v3}, LO1/c;->x0(F)I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    iget v0, v0, Lo1/q;->d:F

    .line 32
    .line 33
    invoke-interface {p0, v0}, LO1/c;->x0(F)I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    invoke-static {v1, v2, v3, p0}, Lo1/J0$a;->b(IIII)J

    .line 38
    .line 39
    .line 40
    move-result-wide v0

    .line 41
    return-wide v0

    .line 42
    :cond_0
    sget-wide v0, Lo1/J0;->a:J

    .line 43
    .line 44
    return-wide v0
.end method

.method public final k2()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Li1/h;->v2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final m1()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Li1/h;->v2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final p0(Li1/o;Li1/p;J)V
    .locals 1

    .line 1
    sget-object p3, Li1/p;->Main:Li1/p;

    .line 2
    .line 3
    if-ne p2, p3, :cond_2

    .line 4
    .line 5
    iget-object p2, p1, Li1/o;->a:Ljava/lang/Object;

    .line 6
    .line 7
    move-object p3, p2

    .line 8
    check-cast p3, Ljava/util/Collection;

    .line 9
    .line 10
    invoke-interface {p3}, Ljava/util/Collection;->size()I

    .line 11
    .line 12
    .line 13
    move-result p3

    .line 14
    const/4 p4, 0x0

    .line 15
    :goto_0
    if-ge p4, p3, :cond_2

    .line 16
    .line 17
    invoke-interface {p2, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Li1/x;

    .line 22
    .line 23
    iget v0, v0, Li1/x;->i:I

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Li1/h;->u2(I)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    iget p1, p1, Li1/o;->f:I

    .line 32
    .line 33
    const/4 p2, 0x4

    .line 34
    if-ne p1, p2, :cond_0

    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    iput-boolean p1, p0, Li1/h;->Q:Z

    .line 38
    .line 39
    invoke-virtual {p0}, Li1/h;->t2()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    const/4 p2, 0x5

    .line 44
    if-ne p1, p2, :cond_2

    .line 45
    .line 46
    invoke-virtual {p0}, Li1/h;->v2()V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_1
    add-int/lit8 p4, p4, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    return-void
.end method

.method public final r2()V
    .locals 3

    .line 1
    new-instance v0, Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Li1/i;

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-direct {v1, v2}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 10
    .line 11
    .line 12
    invoke-static {p0, v1}, LR6/b;->j(Lo1/L0;Loi/l;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Li1/h;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v0, v0, Li1/h;->M:Li1/b;

    .line 22
    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Li1/h;->M:Li1/b;

    .line 26
    .line 27
    :cond_1
    invoke-virtual {p0, v0}, Li1/h;->s2(Li1/t;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public abstract s2(Li1/t;)V
.end method

.method public final t2()V
    .locals 2

    .line 1
    new-instance v0, Lkotlin/jvm/internal/B;

    .line 2
    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/B;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, v0, Lkotlin/jvm/internal/B;->a:Z

    .line 8
    .line 9
    new-instance v1, Li1/h$a;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Li1/h$a;-><init>(Lkotlin/jvm/internal/B;)V

    .line 12
    .line 13
    .line 14
    invoke-static {p0, v1}, LR6/b;->l(Lo1/L0;Loi/l;)V

    .line 15
    .line 16
    .line 17
    iget-boolean v0, v0, Lkotlin/jvm/internal/B;->a:Z

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Li1/h;->r2()V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public abstract u2(I)Z
.end method

.method public final v2()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Li1/h;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Li1/h;->Q:Z

    .line 7
    .line 8
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    new-instance v0, Lkotlin/jvm/internal/F;

    .line 13
    .line 14
    invoke-direct {v0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 15
    .line 16
    .line 17
    new-instance v1, Li1/g;

    .line 18
    .line 19
    invoke-direct {v1, v0}, Li1/g;-><init>(Lkotlin/jvm/internal/F;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0, v1}, LR6/b;->j(Lo1/L0;Loi/l;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, Li1/h;

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0}, Li1/h;->r2()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    const/4 v0, 0x0

    .line 36
    invoke-virtual {p0, v0}, Li1/h;->s2(Li1/t;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
.end method
