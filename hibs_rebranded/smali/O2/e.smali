.class public LO2/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LO2/j$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO2/e$c;,
        LO2/e$b;
    }
.end annotation


# static fields
.field public static final q:LO2/e$b;

.field public static final r:Landroid/os/Handler;

.field public static final s:I = 0x1

.field public static final t:I = 0x2


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lh3/g;",
            ">;"
        }
    .end annotation
.end field

.field public final b:LO2/e$b;

.field public final c:LO2/f;

.field public final d:LM2/c;

.field public final e:Ljava/util/concurrent/ExecutorService;

.field public final f:Ljava/util/concurrent/ExecutorService;

.field public final g:Z

.field public h:Z

.field public i:LO2/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/l<",
            "*>;"
        }
    .end annotation
.end field

.field public j:Z

.field public k:Ljava/lang/Exception;

.field public l:Z

.field public m:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lh3/g;",
            ">;"
        }
    .end annotation
.end field

.field public n:LO2/j;

.field public o:LO2/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/i<",
            "*>;"
        }
    .end annotation
.end field

.field public volatile p:Ljava/util/concurrent/Future;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Future<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LO2/e$b;

    .line 2
    .line 3
    invoke-direct {v0}, LO2/e$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LO2/e;->q:LO2/e$b;

    .line 7
    .line 8
    new-instance v0, Landroid/os/Handler;

    .line 9
    .line 10
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    new-instance v2, LO2/e$c;

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-direct {v2, v3}, LO2/e$c;-><init>(LO2/e$a;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {v0, v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, LO2/e;->r:Landroid/os/Handler;

    .line 24
    .line 25
    return-void
.end method

.method public constructor <init>(LM2/c;Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;ZLO2/f;)V
    .locals 7

    .line 1
    sget-object v6, LO2/e;->q:LO2/e$b;

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move v4, p4

    move-object v5, p5

    invoke-direct/range {v0 .. v6}, LO2/e;-><init>(LM2/c;Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;ZLO2/f;LO2/e$b;)V

    return-void
.end method

.method public constructor <init>(LM2/c;Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;ZLO2/f;LO2/e$b;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LO2/e;->a:Ljava/util/List;

    .line 4
    iput-object p1, p0, LO2/e;->d:LM2/c;

    .line 5
    iput-object p2, p0, LO2/e;->e:Ljava/util/concurrent/ExecutorService;

    .line 6
    iput-object p3, p0, LO2/e;->f:Ljava/util/concurrent/ExecutorService;

    .line 7
    iput-boolean p4, p0, LO2/e;->g:Z

    .line 8
    iput-object p5, p0, LO2/e;->c:LO2/f;

    .line 9
    iput-object p6, p0, LO2/e;->b:LO2/e$b;

    return-void
.end method

.method public static synthetic a(LO2/e;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LO2/e;->j()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LO2/e;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LO2/e;->i()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public b(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iput-object p1, p0, LO2/e;->k:Ljava/lang/Exception;

    .line 2
    .line 3
    sget-object p1, LO2/e;->r:Landroid/os/Handler;

    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    invoke-virtual {p1, v0, p0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public d(Lh3/g;)V
    .locals 1

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, LO2/e;->j:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, LO2/e;->o:LO2/i;

    .line 9
    .line 10
    invoke-interface {p1, v0}, Lh3/g;->e(LO2/l;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-boolean v0, p0, LO2/e;->l:Z

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, LO2/e;->k:Ljava/lang/Exception;

    .line 19
    .line 20
    invoke-interface {p1, v0}, Lh3/g;->b(Ljava/lang/Exception;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object v0, p0, LO2/e;->a:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void
.end method

.method public e(LO2/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO2/l<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LO2/e;->i:LO2/l;

    .line 2
    .line 3
    sget-object p1, LO2/e;->r:Landroid/os/Handler;

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p1, v0, p0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final f(Lh3/g;)V
    .locals 1

    .line 1
    iget-object v0, p0, LO2/e;->m:Ljava/util/Set;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/HashSet;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LO2/e;->m:Ljava/util/Set;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, LO2/e;->m:Ljava/util/Set;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public g(LO2/j;)V
    .locals 1

    .line 1
    iget-object v0, p0, LO2/e;->f:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, LO2/e;->p:Ljava/util/concurrent/Future;

    .line 8
    .line 9
    return-void
.end method

.method public h()V
    .locals 2

    .line 1
    iget-boolean v0, p0, LO2/e;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-boolean v0, p0, LO2/e;->j:Z

    .line 6
    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    iget-boolean v0, p0, LO2/e;->h:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, LO2/e;->n:LO2/j;

    .line 15
    .line 16
    invoke-virtual {v0}, LO2/j;->a()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LO2/e;->p:Ljava/util/concurrent/Future;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-interface {v0, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 25
    .line 26
    .line 27
    :cond_1
    iput-boolean v1, p0, LO2/e;->h:Z

    .line 28
    .line 29
    iget-object v0, p0, LO2/e;->c:LO2/f;

    .line 30
    .line 31
    iget-object v1, p0, LO2/e;->d:LM2/c;

    .line 32
    .line 33
    invoke-interface {v0, p0, v1}, LO2/f;->b(LO2/e;LM2/c;)V

    .line 34
    .line 35
    .line 36
    :cond_2
    :goto_0
    return-void
.end method

.method public final i()V
    .locals 3

    .line 1
    iget-boolean v0, p0, LO2/e;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, LO2/e;->a:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_3

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, LO2/e;->l:Z

    .line 16
    .line 17
    iget-object v0, p0, LO2/e;->c:LO2/f;

    .line 18
    .line 19
    iget-object v1, p0, LO2/e;->d:LM2/c;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-interface {v0, v1, v2}, LO2/f;->c(LM2/c;LO2/i;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, LO2/e;->a:Ljava/util/List;

    .line 26
    .line 27
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Lh3/g;

    .line 42
    .line 43
    invoke-virtual {p0, v1}, LO2/e;->l(Lh3/g;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-nez v2, :cond_1

    .line 48
    .line 49
    iget-object v2, p0, LO2/e;->k:Ljava/lang/Exception;

    .line 50
    .line 51
    invoke-interface {v1, v2}, Lh3/g;->b(Ljava/lang/Exception;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    return-void

    .line 56
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string v1, "Received an exception without any callbacks to notify"

    .line 59
    .line 60
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw v0
.end method

.method public final j()V
    .locals 3

    .line 1
    iget-boolean v0, p0, LO2/e;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LO2/e;->i:LO2/l;

    .line 6
    .line 7
    invoke-interface {v0}, LO2/l;->a()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, LO2/e;->a:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_3

    .line 18
    .line 19
    iget-object v0, p0, LO2/e;->b:LO2/e$b;

    .line 20
    .line 21
    iget-object v1, p0, LO2/e;->i:LO2/l;

    .line 22
    .line 23
    iget-boolean v2, p0, LO2/e;->g:Z

    .line 24
    .line 25
    invoke-virtual {v0, v1, v2}, LO2/e$b;->a(LO2/l;Z)LO2/i;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, LO2/e;->o:LO2/i;

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    iput-boolean v1, p0, LO2/e;->j:Z

    .line 33
    .line 34
    invoke-virtual {v0}, LO2/i;->b()V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, LO2/e;->c:LO2/f;

    .line 38
    .line 39
    iget-object v1, p0, LO2/e;->d:LM2/c;

    .line 40
    .line 41
    iget-object v2, p0, LO2/e;->o:LO2/i;

    .line 42
    .line 43
    invoke-interface {v0, v1, v2}, LO2/f;->c(LM2/c;LO2/i;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, LO2/e;->a:Ljava/util/List;

    .line 47
    .line 48
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Lh3/g;

    .line 63
    .line 64
    invoke-virtual {p0, v1}, LO2/e;->l(Lh3/g;)Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-nez v2, :cond_1

    .line 69
    .line 70
    iget-object v2, p0, LO2/e;->o:LO2/i;

    .line 71
    .line 72
    invoke-virtual {v2}, LO2/i;->b()V

    .line 73
    .line 74
    .line 75
    iget-object v2, p0, LO2/e;->o:LO2/i;

    .line 76
    .line 77
    invoke-interface {v1, v2}, Lh3/g;->e(LO2/l;)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    iget-object v0, p0, LO2/e;->o:LO2/i;

    .line 82
    .line 83
    invoke-virtual {v0}, LO2/i;->d()V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 88
    .line 89
    const-string v1, "Received a resource without any callbacks to notify"

    .line 90
    .line 91
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    throw v0
.end method

.method public k()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO2/e;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public final l(Lh3/g;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LO2/e;->m:Ljava/util/Set;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    return p1
.end method

.method public m(Lh3/g;)V
    .locals 1

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, LO2/e;->j:Z

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    iget-boolean v0, p0, LO2/e;->l:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, LO2/e;->a:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, LO2/e;->a:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0}, LO2/e;->h()V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    invoke-virtual {p0, p1}, LO2/e;->f(Lh3/g;)V

    .line 31
    .line 32
    .line 33
    :cond_2
    :goto_1
    return-void
.end method

.method public n(LO2/j;)V
    .locals 1

    .line 1
    iput-object p1, p0, LO2/e;->n:LO2/j;

    .line 2
    .line 3
    iget-object v0, p0, LO2/e;->e:Ljava/util/concurrent/ExecutorService;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, LO2/e;->p:Ljava/util/concurrent/Future;

    .line 10
    .line 11
    return-void
.end method
