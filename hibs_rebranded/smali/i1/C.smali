.class public Li1/C;
.super Lh1/G;
.source "SourceFile"


# annotations
.annotation build Lf/c0;
    value = {
        .enum Lf/c0$a;->b:Lf/c0$a;
    }
.end annotation


# static fields
.field public static final j:Ljava/lang/String;


# instance fields
.field public final a:Li1/T;

.field public final b:Ljava/lang/String;

.field public final c:Lh1/k;

.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Lh1/L;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Li1/C;",
            ">;"
        }
    .end annotation
.end field

.field public h:Z

.field public i:Lh1/x;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "WorkContinuationImpl"

    .line 2
    .line 3
    invoke-static {v0}, Lh1/s;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Li1/C;->j:Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Li1/T;Ljava/lang/String;Lh1/k;Ljava/util/List;)V
    .locals 6
    .param p1    # Li1/T;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # Lh1/k;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p4    # Ljava/util/List;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "workManagerImpl",
            "name",
            "existingWorkPolicy",
            "work"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li1/T;",
            "Ljava/lang/String;",
            "Lh1/k;",
            "Ljava/util/List<",
            "+",
            "Lh1/L;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 2
    invoke-direct/range {v0 .. v5}, Li1/C;-><init>(Li1/T;Ljava/lang/String;Lh1/k;Ljava/util/List;Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(Li1/T;Ljava/lang/String;Lh1/k;Ljava/util/List;Ljava/util/List;)V
    .locals 4
    .param p1    # Li1/T;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # Lh1/k;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p4    # Ljava/util/List;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p5    # Ljava/util/List;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "workManagerImpl",
            "name",
            "existingWorkPolicy",
            "work",
            "parents"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li1/T;",
            "Ljava/lang/String;",
            "Lh1/k;",
            "Ljava/util/List<",
            "+",
            "Lh1/L;",
            ">;",
            "Ljava/util/List<",
            "Li1/C;",
            ">;)V"
        }
    .end annotation

    .line 4
    invoke-direct {p0}, Lh1/G;-><init>()V

    .line 5
    iput-object p1, p0, Li1/C;->a:Li1/T;

    .line 6
    iput-object p2, p0, Li1/C;->b:Ljava/lang/String;

    .line 7
    iput-object p3, p0, Li1/C;->c:Lh1/k;

    .line 8
    iput-object p4, p0, Li1/C;->d:Ljava/util/List;

    .line 9
    iput-object p5, p0, Li1/C;->g:Ljava/util/List;

    .line 10
    new-instance p1, Ljava/util/ArrayList;

    invoke-interface {p4}, Ljava/util/List;->size()I

    move-result p2

    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p1, p0, Li1/C;->e:Ljava/util/List;

    .line 11
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Li1/C;->f:Ljava/util/List;

    if-eqz p5, :cond_0

    .line 12
    invoke-interface {p5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Li1/C;

    .line 13
    iget-object p5, p0, Li1/C;->f:Ljava/util/List;

    iget-object p2, p2, Li1/C;->f:Ljava/util/List;

    invoke-interface {p5, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_1
    invoke-interface {p4}, Ljava/util/List;->size()I

    move-result p2

    if-ge p1, p2, :cond_3

    .line 15
    sget-object p2, Lh1/k;->a:Lh1/k;

    if-ne p3, p2, :cond_2

    .line 16
    invoke-interface {p4, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lh1/L;

    invoke-virtual {p2}, Lh1/L;->d()Lr1/w;

    move-result-object p2

    invoke-virtual {p2}, Lr1/w;->D()J

    move-result-wide v0

    const-wide v2, 0x7fffffffffffffffL

    cmp-long p2, v0, v2

    if-nez p2, :cond_1

    goto :goto_2

    .line 17
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 18
    :cond_2
    :goto_2
    invoke-interface {p4, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lh1/L;

    invoke-virtual {p2}, Lh1/L;->b()Ljava/lang/String;

    move-result-object p2

    .line 19
    iget-object p5, p0, Li1/C;->e:Ljava/util/List;

    invoke-interface {p5, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 20
    iget-object p5, p0, Li1/C;->f:Ljava/util/List;

    invoke-interface {p5, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 p1, p1, 0x1

    goto :goto_1

    :cond_3
    return-void
.end method

.method public constructor <init>(Li1/T;Ljava/util/List;)V
    .locals 6
    .param p1    # Li1/T;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "workManagerImpl",
            "work"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li1/T;",
            "Ljava/util/List<",
            "+",
            "Lh1/L;",
            ">;)V"
        }
    .end annotation

    .line 3
    sget-object v3, Lh1/k;->b:Lh1/k;

    const/4 v5, 0x0

    const/4 v2, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v4, p2

    invoke-direct/range {v0 .. v5}, Li1/C;-><init>(Li1/T;Ljava/lang/String;Lh1/k;Ljava/util/List;Ljava/util/List;)V

    return-void
.end method

.method public static p(Li1/C;Ljava/util/Set;)Z
    .locals 4
    .param p0    # Li1/C;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p1    # Ljava/util/Set;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "continuation",
            "visited"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li1/C;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Li1/C;->j()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1, v0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Li1/C;->s(Li1/C;)Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x1

    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Ljava/lang/String;

    .line 28
    .line 29
    invoke-interface {v0, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    return v3

    .line 36
    :cond_1
    invoke-virtual {p0}, Li1/C;->l()Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_3

    .line 47
    .line 48
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_3

    .line 57
    .line 58
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Li1/C;

    .line 63
    .line 64
    invoke-static {v1, p1}, Li1/C;->p(Li1/C;Ljava/util/Set;)Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-eqz v1, :cond_2

    .line 69
    .line 70
    return v3

    .line 71
    :cond_3
    invoke-virtual {p0}, Li1/C;->j()Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-interface {p1, p0}, Ljava/util/Set;->removeAll(Ljava/util/Collection;)Z

    .line 76
    .line 77
    .line 78
    const/4 p0, 0x0

    .line 79
    return p0
.end method

.method public static s(Li1/C;)Ljava/util/Set;
    .locals 2
    .param p0    # Li1/C;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "continuation"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li1/C;",
            ")",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Li1/C;->l()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Li1/C;

    .line 33
    .line 34
    invoke-virtual {v1}, Li1/C;->j()Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-interface {v0, v1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    return-object v0
.end method


# virtual methods
.method public b(Ljava/util/List;)Lh1/G;
    .locals 7
    .param p1    # Ljava/util/List;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "continuations"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lh1/G;",
            ">;)",
            "Lh1/G;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    new-instance v0, Lh1/v$a;

    .line 2
    .line 3
    const-class v1, Landroidx/work/impl/workers/CombineContinuationsWorker;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lh1/v$a;-><init>(Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const-class v1, Landroidx/work/ArrayCreatingInputMerger;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lh1/v$a;->C(Ljava/lang/Class;)Lh1/v$a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lh1/L$a;->b()Lh1/L;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lh1/v;

    .line 19
    .line 20
    new-instance v6, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-direct {v6, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Lh1/G;

    .line 44
    .line 45
    check-cast v1, Li1/C;

    .line 46
    .line 47
    invoke-interface {v6, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    new-instance p1, Li1/C;

    .line 52
    .line 53
    iget-object v2, p0, Li1/C;->a:Li1/T;

    .line 54
    .line 55
    sget-object v4, Lh1/k;->b:Lh1/k;

    .line 56
    .line 57
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    const/4 v3, 0x0

    .line 62
    move-object v1, p1

    .line 63
    invoke-direct/range {v1 .. v6}, Li1/C;-><init>(Li1/T;Ljava/lang/String;Lh1/k;Ljava/util/List;Ljava/util/List;)V

    .line 64
    .line 65
    .line 66
    return-object p1
.end method

.method public c()Lh1/x;
    .locals 5
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-boolean v0, p0, Li1/C;->h:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ls1/d;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Ls1/d;-><init>(Li1/C;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Li1/C;->a:Li1/T;

    .line 11
    .line 12
    invoke-virtual {v1}, Li1/T;->U()Lu1/c;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-interface {v1, v0}, Lu1/c;->d(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ls1/d;->d()Lh1/x;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Li1/C;->i:Lh1/x;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-static {}, Lh1/s;->e()Lh1/s;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget-object v1, Li1/C;->j:Ljava/lang/String;

    .line 31
    .line 32
    new-instance v2, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    const-string v3, "Already enqueued work ids ("

    .line 38
    .line 39
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v3, ", "

    .line 43
    .line 44
    iget-object v4, p0, Li1/C;->e:Ljava/util/List;

    .line 45
    .line 46
    invoke-static {v3, v4}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v3, ")"

    .line 54
    .line 55
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v0, v1, v2}, Lh1/s;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    :goto_0
    iget-object v0, p0, Li1/C;->i:Lh1/x;

    .line 66
    .line 67
    return-object v0
.end method

.method public d()Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/util/concurrent/ListenableFuture<",
            "Ljava/util/List<",
            "Lh1/I;",
            ">;>;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/C;->a:Li1/T;

    .line 2
    .line 3
    iget-object v1, p0, Li1/C;->f:Ljava/util/List;

    .line 4
    .line 5
    invoke-static {v0, v1}, Ls1/B;->a(Li1/T;Ljava/util/List;)Ls1/B;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Li1/C;->a:Li1/T;

    .line 10
    .line 11
    invoke-virtual {v1}, Li1/T;->U()Lu1/c;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v1, v0}, Lu1/c;->d(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ls1/B;->f()Lcom/google/common/util/concurrent/ListenableFuture;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public e()Landroidx/lifecycle/LiveData;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/LiveData<",
            "Ljava/util/List<",
            "Lh1/I;",
            ">;>;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/C;->a:Li1/T;

    .line 2
    .line 3
    iget-object v1, p0, Li1/C;->f:Ljava/util/List;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Li1/T;->T(Ljava/util/List;)Landroidx/lifecycle/LiveData;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public g(Ljava/util/List;)Lh1/G;
    .locals 7
    .param p1    # Ljava/util/List;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "work"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lh1/v;",
            ">;)",
            "Lh1/G;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v0, Li1/C;

    .line 9
    .line 10
    iget-object v2, p0, Li1/C;->a:Li1/T;

    .line 11
    .line 12
    iget-object v3, p0, Li1/C;->b:Ljava/lang/String;

    .line 13
    .line 14
    sget-object v4, Lh1/k;->b:Lh1/k;

    .line 15
    .line 16
    invoke-static {p0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v6

    .line 20
    move-object v1, v0

    .line 21
    move-object v5, p1

    .line 22
    invoke-direct/range {v1 .. v6}, Li1/C;-><init>(Li1/T;Ljava/lang/String;Lh1/k;Ljava/util/List;Ljava/util/List;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public h()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/C;->f:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()Lh1/k;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/C;->c:Lh1/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/C;->e:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()Ljava/lang/String;
    .locals 1
    .annotation build Lf/Q;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/C;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Li1/C;",
            ">;"
        }
    .end annotation

    .annotation build Lf/Q;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/C;->g:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lh1/L;",
            ">;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/C;->d:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Li1/T;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/C;->a:Li1/T;

    .line 2
    .line 3
    return-object v0
.end method

.method public o()Z
    .locals 1
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, v0}, Li1/C;->p(Li1/C;Ljava/util/Set;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public q()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Li1/C;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public r()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Li1/C;->h:Z

    .line 3
    .line 4
    return-void
.end method
