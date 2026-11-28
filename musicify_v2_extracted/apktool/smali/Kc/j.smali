.class public final LKc/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LKc/h$a;
.implements Ljava/lang/Runnable;
.implements Ljava/lang/Comparable;
.implements Lfd/a$d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LKc/j$c;,
        LKc/j$d;,
        LKc/j$e;,
        LKc/j$f;,
        LKc/j$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LKc/h$a;",
        "Ljava/lang/Runnable;",
        "Ljava/lang/Comparable<",
        "LKc/j<",
        "*>;>;",
        "Lfd/a$d;"
    }
.end annotation


# instance fields
.field public H:LKc/l;

.field public L:LIc/i;

.field public M:LKc/n;

.field public Q:I

.field public T:LKc/j$f;

.field public U:LKc/j$e;

.field public V:Z

.field public W:Ljava/lang/Object;

.field public X:Ljava/lang/Thread;

.field public Y:LIc/f;

.field public Z:LIc/f;

.field public final a:LKc/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKc/i<",
            "TR;>;"
        }
    .end annotation
.end field

.field public a0:Ljava/lang/Object;

.field public final b:Ljava/util/ArrayList;

.field public b0:LIc/a;

.field public final c:Lfd/d$a;

.field public c0:Lcom/bumptech/glide/load/data/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/bumptech/glide/load/data/d<",
            "*>;"
        }
    .end annotation
.end field

.field public final d:LKc/m$c;

.field public volatile d0:LKc/h;

.field public final e:Lfd/a$c;

.field public volatile e0:Z

.field public final f:LKc/j$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKc/j$c<",
            "*>;"
        }
    .end annotation
.end field

.field public volatile f0:Z

.field public final g:LKc/j$d;

.field public g0:Z

.field public h:Lcom/bumptech/glide/e;

.field public j:LIc/f;

.field public k:Lcom/bumptech/glide/g;

.field public l:LKc/o;

.field public x:I

.field public y:I


# direct methods
.method public constructor <init>(LKc/m$c;Lfd/a$c;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LKc/i;

    .line 5
    .line 6
    invoke-direct {v0}, LKc/i;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LKc/j;->a:LKc/i;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LKc/j;->b:Ljava/util/ArrayList;

    .line 17
    .line 18
    new-instance v0, Lfd/d$a;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LKc/j;->c:Lfd/d$a;

    .line 24
    .line 25
    new-instance v0, LKc/j$c;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, LKc/j;->f:LKc/j$c;

    .line 31
    .line 32
    new-instance v0, LKc/j$d;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, LKc/j;->g:LKc/j$d;

    .line 38
    .line 39
    iput-object p1, p0, LKc/j;->d:LKc/m$c;

    .line 40
    .line 41
    iput-object p2, p0, LKc/j;->e:Lfd/a$c;

    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public final a(LIc/f;Ljava/lang/Object;Lcom/bumptech/glide/load/data/d;LIc/a;LIc/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LIc/f;",
            "Ljava/lang/Object;",
            "Lcom/bumptech/glide/load/data/d<",
            "*>;",
            "LIc/a;",
            "LIc/f;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LKc/j;->Y:LIc/f;

    .line 2
    .line 3
    iput-object p2, p0, LKc/j;->a0:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LKc/j;->c0:Lcom/bumptech/glide/load/data/d;

    .line 6
    .line 7
    iput-object p4, p0, LKc/j;->b0:LIc/a;

    .line 8
    .line 9
    iput-object p5, p0, LKc/j;->Z:LIc/f;

    .line 10
    .line 11
    iget-object p2, p0, LKc/j;->a:LKc/i;

    .line 12
    .line 13
    invoke-virtual {p2}, LKc/i;->a()Ljava/util/ArrayList;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    const/4 p3, 0x0

    .line 18
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    if-eq p1, p2, :cond_0

    .line 23
    .line 24
    const/4 p3, 0x1

    .line 25
    :cond_0
    iput-boolean p3, p0, LKc/j;->g0:Z

    .line 26
    .line 27
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object p2, p0, LKc/j;->X:Ljava/lang/Thread;

    .line 32
    .line 33
    if-eq p1, p2, :cond_1

    .line 34
    .line 35
    sget-object p1, LKc/j$e;->DECODE_DATA:LKc/j$e;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, LKc/j;->u(LKc/j$e;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    invoke-virtual {p0}, LKc/j;->p()V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final compareTo(Ljava/lang/Object;)I
    .locals 2

    .line 1
    check-cast p1, LKc/j;

    .line 2
    .line 3
    iget-object v0, p0, LKc/j;->k:Lcom/bumptech/glide/g;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p1, LKc/j;->k:Lcom/bumptech/glide/g;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    sub-int/2addr v0, v1

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    iget p0, p0, LKc/j;->Q:I

    .line 19
    .line 20
    iget p1, p1, LKc/j;->Q:I

    .line 21
    .line 22
    sub-int/2addr p0, p1

    .line 23
    return p0

    .line 24
    :cond_0
    return v0
.end method

.method public final e()Lfd/d$a;
    .locals 0

    .line 1
    iget-object p0, p0, LKc/j;->c:Lfd/d$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g(LIc/f;Ljava/lang/Exception;Lcom/bumptech/glide/load/data/d;LIc/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LIc/f;",
            "Ljava/lang/Exception;",
            "Lcom/bumptech/glide/load/data/d<",
            "*>;",
            "LIc/a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-interface {p3}, Lcom/bumptech/glide/load/data/d;->b()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LKc/q;

    .line 5
    .line 6
    invoke-static {p2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    const-string v1, "Fetching data failed"

    .line 11
    .line 12
    invoke-direct {v0, v1, p2}, LKc/q;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p3}, Lcom/bumptech/glide/load/data/d;->a()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    iput-object p1, v0, LKc/q;->b:LIc/f;

    .line 20
    .line 21
    iput-object p4, v0, LKc/q;->c:LIc/a;

    .line 22
    .line 23
    iput-object p2, v0, LKc/q;->d:Ljava/lang/Class;

    .line 24
    .line 25
    iget-object p1, p0, LKc/j;->b:Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget-object p2, p0, LKc/j;->X:Ljava/lang/Thread;

    .line 35
    .line 36
    if-eq p1, p2, :cond_0

    .line 37
    .line 38
    sget-object p1, LKc/j$e;->SWITCH_TO_SOURCE_SERVICE:LKc/j$e;

    .line 39
    .line 40
    invoke-virtual {p0, p1}, LKc/j;->u(LKc/j$e;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    invoke-virtual {p0}, LKc/j;->v()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final n(Lcom/bumptech/glide/load/data/d;Ljava/lang/Object;LIc/a;)LKc/v;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Data:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/bumptech/glide/load/data/d<",
            "*>;TData;",
            "LIc/a;",
            ")",
            "LKc/v<",
            "TR;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LKc/q;
        }
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/bumptech/glide/load/data/d;->b()V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return-object p0

    .line 8
    :cond_0
    :try_start_0
    sget v0, Led/h;->a:I

    .line 9
    .line 10
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, LKc/j;->o(Ljava/lang/Object;LIc/a;)LKc/v;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    const-string p3, "DecodeJob"

    .line 18
    .line 19
    const/4 v0, 0x2

    .line 20
    invoke-static {p3, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 21
    .line 22
    .line 23
    move-result p3

    .line 24
    if-eqz p3, :cond_1

    .line 25
    .line 26
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, LKc/j;->l:LKc/o;

    .line 33
    .line 34
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0}, Ljava/lang/Thread;->getName()Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception p0

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    :goto_0
    invoke-interface {p1}, Lcom/bumptech/glide/load/data/d;->b()V

    .line 48
    .line 49
    .line 50
    return-object p2

    .line 51
    :goto_1
    invoke-interface {p1}, Lcom/bumptech/glide/load/data/d;->b()V

    .line 52
    .line 53
    .line 54
    throw p0
.end method

.method public final o(Ljava/lang/Object;LIc/a;)LKc/v;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Data:",
            "Ljava/lang/Object;",
            ">(TData;",
            "LIc/a;",
            ")",
            "LKc/v<",
            "TR;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LKc/q;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LKc/j;->a:LKc/i;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, LKc/i;->c(Ljava/lang/Class;)LKc/t;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v0, p0, LKc/j;->L:LIc/i;

    .line 12
    .line 13
    sget-object v3, LIc/a;->RESOURCE_DISK_CACHE:LIc/a;

    .line 14
    .line 15
    if-eq p2, v3, :cond_1

    .line 16
    .line 17
    iget-boolean v1, v1, LKc/i;->r:Z

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v1, 0x0

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 25
    :goto_1
    sget-object v3, LRc/n;->i:LIc/h;

    .line 26
    .line 27
    invoke-virtual {v0, v3}, LIc/i;->c(LIc/h;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    check-cast v4, Ljava/lang/Boolean;

    .line 32
    .line 33
    if-eqz v4, :cond_3

    .line 34
    .line 35
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_2

    .line 40
    .line 41
    if-eqz v1, :cond_3

    .line 42
    .line 43
    :cond_2
    :goto_2
    move-object v5, v0

    .line 44
    goto :goto_3

    .line 45
    :cond_3
    new-instance v0, LIc/i;

    .line 46
    .line 47
    invoke-direct {v0}, LIc/i;-><init>()V

    .line 48
    .line 49
    .line 50
    iget-object v4, p0, LKc/j;->L:LIc/i;

    .line 51
    .line 52
    iget-object v4, v4, LIc/i;->b:Led/b;

    .line 53
    .line 54
    iget-object v5, v0, LIc/i;->b:Led/b;

    .line 55
    .line 56
    invoke-virtual {v5, v4}, Led/b;->i(LF/a;)V

    .line 57
    .line 58
    .line 59
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v5, v3, v1}, Led/b;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    goto :goto_2

    .line 67
    :goto_3
    iget-object v0, p0, LKc/j;->h:Lcom/bumptech/glide/e;

    .line 68
    .line 69
    invoke-virtual {v0}, Lcom/bumptech/glide/e;->a()Lcom/bumptech/glide/h;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0, p1}, Lcom/bumptech/glide/h;->g(Ljava/lang/Object;)Lcom/bumptech/glide/load/data/e;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    :try_start_0
    iget v3, p0, LKc/j;->x:I

    .line 78
    .line 79
    iget v4, p0, LKc/j;->y:I

    .line 80
    .line 81
    new-instance v6, LKc/j$b;

    .line 82
    .line 83
    invoke-direct {v6, p0, p2}, LKc/j$b;-><init>(LKc/j;LIc/a;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual/range {v2 .. v7}, LKc/t;->a(IILIc/i;LKc/j$b;Lcom/bumptech/glide/load/data/e;)LKc/v;

    .line 87
    .line 88
    .line 89
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    invoke-interface {v7}, Lcom/bumptech/glide/load/data/e;->b()V

    .line 91
    .line 92
    .line 93
    return-object p0

    .line 94
    :catchall_0
    move-exception v0

    .line 95
    move-object p0, v0

    .line 96
    invoke-interface {v7}, Lcom/bumptech/glide/load/data/e;->b()V

    .line 97
    .line 98
    .line 99
    throw p0
.end method

.method public final p()V
    .locals 13

    .line 1
    const-string v0, "DecodeJob"

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v1, "data: "

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, LKc/j;->a0:Ljava/lang/Object;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v1, ", cache key: "

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, LKc/j;->Y:LIc/f;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v1, ", fetcher: "

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, LKc/j;->c0:Lcom/bumptech/glide/load/data/d;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sget v1, Led/h;->a:I

    .line 47
    .line 48
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, LKc/j;->l:LKc/o;

    .line 52
    .line 53
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    if-eqz v0, :cond_0

    .line 57
    .line 58
    const-string v1, ", "

    .line 59
    .line 60
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    :cond_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    :cond_1
    const/4 v1, 0x0

    .line 71
    :try_start_0
    iget-object v0, p0, LKc/j;->c0:Lcom/bumptech/glide/load/data/d;

    .line 72
    .line 73
    iget-object v2, p0, LKc/j;->a0:Ljava/lang/Object;

    .line 74
    .line 75
    iget-object v3, p0, LKc/j;->b0:LIc/a;

    .line 76
    .line 77
    invoke-virtual {p0, v0, v2, v3}, LKc/j;->n(Lcom/bumptech/glide/load/data/d;Ljava/lang/Object;LIc/a;)LKc/v;

    .line 78
    .line 79
    .line 80
    move-result-object v0
    :try_end_0
    .catch LKc/q; {:try_start_0 .. :try_end_0} :catch_0

    .line 81
    goto :goto_0

    .line 82
    :catch_0
    move-exception v0

    .line 83
    iget-object v2, p0, LKc/j;->Z:LIc/f;

    .line 84
    .line 85
    iget-object v3, p0, LKc/j;->b0:LIc/a;

    .line 86
    .line 87
    iput-object v2, v0, LKc/q;->b:LIc/f;

    .line 88
    .line 89
    iput-object v3, v0, LKc/q;->c:LIc/a;

    .line 90
    .line 91
    iput-object v1, v0, LKc/q;->d:Ljava/lang/Class;

    .line 92
    .line 93
    iget-object v2, p0, LKc/j;->b:Ljava/util/ArrayList;

    .line 94
    .line 95
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-object v0, v1

    .line 99
    :goto_0
    if-eqz v0, :cond_c

    .line 100
    .line 101
    iget-object v2, p0, LKc/j;->b0:LIc/a;

    .line 102
    .line 103
    iget-boolean v3, p0, LKc/j;->g0:Z

    .line 104
    .line 105
    instance-of v4, v0, LKc/r;

    .line 106
    .line 107
    if-eqz v4, :cond_2

    .line 108
    .line 109
    move-object v4, v0

    .line 110
    check-cast v4, LKc/r;

    .line 111
    .line 112
    invoke-interface {v4}, LKc/r;->a()V

    .line 113
    .line 114
    .line 115
    :cond_2
    iget-object v4, p0, LKc/j;->f:LKc/j$c;

    .line 116
    .line 117
    iget-object v4, v4, LKc/j$c;->c:LKc/u;

    .line 118
    .line 119
    const/4 v5, 0x0

    .line 120
    const/4 v6, 0x1

    .line 121
    if-eqz v4, :cond_3

    .line 122
    .line 123
    sget-object v1, LKc/u;->e:Lfd/a$c;

    .line 124
    .line 125
    invoke-virtual {v1}, Lfd/a$c;->a()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    check-cast v1, LKc/u;

    .line 130
    .line 131
    iput-boolean v5, v1, LKc/u;->d:Z

    .line 132
    .line 133
    iput-boolean v6, v1, LKc/u;->c:Z

    .line 134
    .line 135
    iput-object v0, v1, LKc/u;->b:LKc/v;

    .line 136
    .line 137
    move-object v0, v1

    .line 138
    :cond_3
    invoke-virtual {p0}, LKc/j;->x()V

    .line 139
    .line 140
    .line 141
    iget-object v4, p0, LKc/j;->M:LKc/n;

    .line 142
    .line 143
    monitor-enter v4

    .line 144
    :try_start_1
    iput-object v0, v4, LKc/n;->L:LKc/v;

    .line 145
    .line 146
    iput-object v2, v4, LKc/n;->M:LIc/a;

    .line 147
    .line 148
    iput-boolean v3, v4, LKc/n;->Y:Z

    .line 149
    .line 150
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 151
    monitor-enter v4

    .line 152
    :try_start_2
    iget-object v0, v4, LKc/n;->b:Lfd/d$a;

    .line 153
    .line 154
    invoke-virtual {v0}, Lfd/d$a;->a()V

    .line 155
    .line 156
    .line 157
    iget-boolean v0, v4, LKc/n;->X:Z

    .line 158
    .line 159
    if-eqz v0, :cond_4

    .line 160
    .line 161
    iget-object v0, v4, LKc/n;->L:LKc/v;

    .line 162
    .line 163
    invoke-interface {v0}, LKc/v;->b()V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v4}, LKc/n;->g()V

    .line 167
    .line 168
    .line 169
    monitor-exit v4

    .line 170
    goto :goto_2

    .line 171
    :catchall_0
    move-exception v0

    .line 172
    move-object p0, v0

    .line 173
    goto/16 :goto_5

    .line 174
    .line 175
    :cond_4
    iget-object v0, v4, LKc/n;->a:LKc/n$e;

    .line 176
    .line 177
    iget-object v0, v0, LKc/n$e;->a:Ljava/util/ArrayList;

    .line 178
    .line 179
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    if-nez v0, :cond_b

    .line 184
    .line 185
    iget-boolean v0, v4, LKc/n;->Q:Z

    .line 186
    .line 187
    if-nez v0, :cond_a

    .line 188
    .line 189
    iget-object v0, v4, LKc/n;->e:LKc/n$c;

    .line 190
    .line 191
    iget-object v8, v4, LKc/n;->L:LKc/v;

    .line 192
    .line 193
    iget-boolean v9, v4, LKc/n;->x:Z

    .line 194
    .line 195
    iget-object v11, v4, LKc/n;->l:LKc/o;

    .line 196
    .line 197
    iget-object v12, v4, LKc/n;->c:LKc/m;

    .line 198
    .line 199
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    .line 201
    .line 202
    new-instance v7, LKc/p;

    .line 203
    .line 204
    const/4 v10, 0x1

    .line 205
    invoke-direct/range {v7 .. v12}, LKc/p;-><init>(LKc/v;ZZLKc/o;LKc/m;)V

    .line 206
    .line 207
    .line 208
    iput-object v7, v4, LKc/n;->V:LKc/p;

    .line 209
    .line 210
    iput-boolean v6, v4, LKc/n;->Q:Z

    .line 211
    .line 212
    iget-object v0, v4, LKc/n;->a:LKc/n$e;

    .line 213
    .line 214
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 215
    .line 216
    .line 217
    new-instance v2, Ljava/util/ArrayList;

    .line 218
    .line 219
    iget-object v0, v0, LKc/n$e;->a:Ljava/util/ArrayList;

    .line 220
    .line 221
    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    add-int/2addr v0, v6

    .line 229
    invoke-virtual {v4, v0}, LKc/n;->d(I)V

    .line 230
    .line 231
    .line 232
    iget-object v0, v4, LKc/n;->l:LKc/o;

    .line 233
    .line 234
    iget-object v3, v4, LKc/n;->V:LKc/p;

    .line 235
    .line 236
    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 237
    iget-object v7, v4, LKc/n;->f:LKc/m;

    .line 238
    .line 239
    invoke-virtual {v7, v4, v0, v3}, LKc/m;->c(LKc/n;LKc/o;LKc/p;)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 247
    .line 248
    .line 249
    move-result v2

    .line 250
    if-eqz v2, :cond_5

    .line 251
    .line 252
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    check-cast v2, LKc/n$d;

    .line 257
    .line 258
    iget-object v3, v2, LKc/n$d;->b:Ljava/util/concurrent/Executor;

    .line 259
    .line 260
    new-instance v7, LKc/n$b;

    .line 261
    .line 262
    iget-object v2, v2, LKc/n$d;->a:Lad/i;

    .line 263
    .line 264
    invoke-direct {v7, v4, v2}, LKc/n$b;-><init>(LKc/n;Lad/i;)V

    .line 265
    .line 266
    .line 267
    invoke-interface {v3, v7}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 268
    .line 269
    .line 270
    goto :goto_1

    .line 271
    :cond_5
    invoke-virtual {v4}, LKc/n;->c()V

    .line 272
    .line 273
    .line 274
    :goto_2
    sget-object v0, LKc/j$f;->ENCODE:LKc/j$f;

    .line 275
    .line 276
    iput-object v0, p0, LKc/j;->T:LKc/j$f;

    .line 277
    .line 278
    :try_start_3
    iget-object v2, p0, LKc/j;->f:LKc/j$c;

    .line 279
    .line 280
    iget-object v0, v2, LKc/j$c;->c:LKc/u;

    .line 281
    .line 282
    if-eqz v0, :cond_6

    .line 283
    .line 284
    move v5, v6

    .line 285
    :cond_6
    if-eqz v5, :cond_7

    .line 286
    .line 287
    iget-object v0, p0, LKc/j;->d:LKc/m$c;

    .line 288
    .line 289
    iget-object v3, p0, LKc/j;->L:LIc/i;

    .line 290
    .line 291
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 292
    .line 293
    .line 294
    :try_start_4
    invoke-virtual {v0}, LKc/m$c;->a()LMc/a;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    iget-object v4, v2, LKc/j$c;->a:LIc/f;

    .line 299
    .line 300
    new-instance v5, LKc/g;

    .line 301
    .line 302
    iget-object v7, v2, LKc/j$c;->b:LIc/l;

    .line 303
    .line 304
    iget-object v8, v2, LKc/j$c;->c:LKc/u;

    .line 305
    .line 306
    invoke-direct {v5, v7, v8, v3}, LKc/g;-><init>(LIc/d;Ljava/lang/Object;LIc/i;)V

    .line 307
    .line 308
    .line 309
    invoke-interface {v0, v4, v5}, LMc/a;->c(LIc/f;LKc/g;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 310
    .line 311
    .line 312
    :try_start_5
    iget-object v0, v2, LKc/j$c;->c:LKc/u;

    .line 313
    .line 314
    invoke-virtual {v0}, LKc/u;->a()V

    .line 315
    .line 316
    .line 317
    goto :goto_3

    .line 318
    :catchall_1
    move-exception v0

    .line 319
    move-object p0, v0

    .line 320
    iget-object v0, v2, LKc/j$c;->c:LKc/u;

    .line 321
    .line 322
    invoke-virtual {v0}, LKc/u;->a()V

    .line 323
    .line 324
    .line 325
    throw p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 326
    :catchall_2
    move-exception v0

    .line 327
    move-object p0, v0

    .line 328
    goto :goto_4

    .line 329
    :cond_7
    :goto_3
    if-eqz v1, :cond_8

    .line 330
    .line 331
    invoke-virtual {v1}, LKc/u;->a()V

    .line 332
    .line 333
    .line 334
    :cond_8
    iget-object v2, p0, LKc/j;->g:LKc/j$d;

    .line 335
    .line 336
    monitor-enter v2

    .line 337
    :try_start_6
    iput-boolean v6, v2, LKc/j$d;->b:Z

    .line 338
    .line 339
    invoke-virtual {v2}, LKc/j$d;->a()Z

    .line 340
    .line 341
    .line 342
    move-result v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 343
    monitor-exit v2

    .line 344
    if-eqz v0, :cond_d

    .line 345
    .line 346
    invoke-virtual {p0}, LKc/j;->t()V

    .line 347
    .line 348
    .line 349
    goto :goto_6

    .line 350
    :catchall_3
    move-exception v0

    .line 351
    move-object p0, v0

    .line 352
    :try_start_7
    monitor-exit v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 353
    throw p0

    .line 354
    :goto_4
    if-eqz v1, :cond_9

    .line 355
    .line 356
    invoke-virtual {v1}, LKc/u;->a()V

    .line 357
    .line 358
    .line 359
    :cond_9
    throw p0

    .line 360
    :cond_a
    :try_start_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 361
    .line 362
    const-string v0, "Already have resource"

    .line 363
    .line 364
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 365
    .line 366
    .line 367
    throw p0

    .line 368
    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 369
    .line 370
    const-string v0, "Received a resource without any callbacks to notify"

    .line 371
    .line 372
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    throw p0

    .line 376
    :goto_5
    monitor-exit v4
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 377
    throw p0

    .line 378
    :catchall_4
    move-exception v0

    .line 379
    move-object p0, v0

    .line 380
    :try_start_9
    monitor-exit v4
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 381
    throw p0

    .line 382
    :cond_c
    invoke-virtual {p0}, LKc/j;->v()V

    .line 383
    .line 384
    .line 385
    :cond_d
    :goto_6
    return-void
.end method

.method public final q()LKc/h;
    .locals 3

    .line 1
    sget-object v0, LKc/j$a;->b:[I

    .line 2
    .line 3
    iget-object v1, p0, LKc/j;->T:LKc/j$f;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    aget v0, v0, v1

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    iget-object v2, p0, LKc/j;->a:LKc/i;

    .line 13
    .line 14
    if-eq v0, v1, :cond_3

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    if-eq v0, v1, :cond_2

    .line 18
    .line 19
    const/4 v1, 0x3

    .line 20
    if-eq v0, v1, :cond_1

    .line 21
    .line 22
    const/4 v1, 0x4

    .line 23
    if-ne v0, v1, :cond_0

    .line 24
    .line 25
    const/4 p0, 0x0

    .line 26
    return-object p0

    .line 27
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    new-instance v1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    const-string v2, "Unrecognized stage: "

    .line 32
    .line 33
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object p0, p0, LKc/j;->T:LKc/j$f;

    .line 37
    .line 38
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw v0

    .line 49
    :cond_1
    new-instance v0, LKc/A;

    .line 50
    .line 51
    invoke-direct {v0, v2, p0}, LKc/A;-><init>(LKc/i;LKc/j;)V

    .line 52
    .line 53
    .line 54
    return-object v0

    .line 55
    :cond_2
    new-instance v0, LKc/e;

    .line 56
    .line 57
    invoke-virtual {v2}, LKc/i;->a()Ljava/util/ArrayList;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-direct {v0, v1, v2, p0}, LKc/e;-><init>(Ljava/util/List;LKc/i;LKc/h$a;)V

    .line 62
    .line 63
    .line 64
    return-object v0

    .line 65
    :cond_3
    new-instance v0, LKc/w;

    .line 66
    .line 67
    invoke-direct {v0, v2, p0}, LKc/w;-><init>(LKc/i;LKc/j;)V

    .line 68
    .line 69
    .line 70
    return-object v0
.end method

.method public final r(LKc/j$f;)LKc/j$f;
    .locals 2

    .line 1
    sget-object v0, LKc/j$a;->b:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_5

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq v0, v1, :cond_3

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    if-eq v0, v1, :cond_2

    .line 17
    .line 18
    const/4 v1, 0x4

    .line 19
    if-eq v0, v1, :cond_2

    .line 20
    .line 21
    const/4 v1, 0x5

    .line 22
    if-ne v0, v1, :cond_1

    .line 23
    .line 24
    iget-object p1, p0, LKc/j;->H:LKc/l;

    .line 25
    .line 26
    invoke-virtual {p1}, LKc/l;->b()Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    sget-object p0, LKc/j$f;->RESOURCE_CACHE:LKc/j$f;

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_0
    sget-object p1, LKc/j$f;->RESOURCE_CACHE:LKc/j$f;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, LKc/j;->r(LKc/j$f;)LKc/j$f;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 43
    .line 44
    new-instance v0, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    const-string v1, "Unrecognized stage: "

    .line 47
    .line 48
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0

    .line 62
    :cond_2
    sget-object p0, LKc/j$f;->FINISHED:LKc/j$f;

    .line 63
    .line 64
    return-object p0

    .line 65
    :cond_3
    iget-boolean p0, p0, LKc/j;->V:Z

    .line 66
    .line 67
    if-eqz p0, :cond_4

    .line 68
    .line 69
    sget-object p0, LKc/j$f;->FINISHED:LKc/j$f;

    .line 70
    .line 71
    return-object p0

    .line 72
    :cond_4
    sget-object p0, LKc/j$f;->SOURCE:LKc/j$f;

    .line 73
    .line 74
    return-object p0

    .line 75
    :cond_5
    iget-object p1, p0, LKc/j;->H:LKc/l;

    .line 76
    .line 77
    invoke-virtual {p1}, LKc/l;->a()Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-eqz p1, :cond_6

    .line 82
    .line 83
    sget-object p0, LKc/j$f;->DATA_CACHE:LKc/j$f;

    .line 84
    .line 85
    return-object p0

    .line 86
    :cond_6
    sget-object p1, LKc/j$f;->DATA_CACHE:LKc/j$f;

    .line 87
    .line 88
    invoke-virtual {p0, p1}, LKc/j;->r(LKc/j$f;)LKc/j$f;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    return-object p0
.end method

.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LKc/j;->c0:Lcom/bumptech/glide/load/data/d;

    .line 2
    .line 3
    :try_start_0
    iget-boolean v1, p0, LKc/j;->f0:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LKc/j;->s()V
    :try_end_0
    .catch LKc/d; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-interface {v0}, Lcom/bumptech/glide/load/data/d;->b()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception p0

    .line 19
    goto :goto_2

    .line 20
    :cond_0
    :try_start_1
    invoke-virtual {p0}, LKc/j;->w()V
    :try_end_1
    .catch LKc/d; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-interface {v0}, Lcom/bumptech/glide/load/data/d;->b()V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void

    .line 29
    :goto_0
    :try_start_2
    const-string v2, "DecodeJob"

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    invoke-static {v2, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    iget-object v2, p0, LKc/j;->T:LKc/j$f;

    .line 39
    .line 40
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :catchall_1
    move-exception p0

    .line 45
    goto :goto_3

    .line 46
    :cond_2
    :goto_1
    iget-object v2, p0, LKc/j;->T:LKc/j$f;

    .line 47
    .line 48
    sget-object v3, LKc/j$f;->ENCODE:LKc/j$f;

    .line 49
    .line 50
    if-eq v2, v3, :cond_3

    .line 51
    .line 52
    iget-object v2, p0, LKc/j;->b:Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, LKc/j;->s()V

    .line 58
    .line 59
    .line 60
    :cond_3
    iget-boolean p0, p0, LKc/j;->f0:Z

    .line 61
    .line 62
    if-nez p0, :cond_4

    .line 63
    .line 64
    throw v1

    .line 65
    :cond_4
    throw v1

    .line 66
    :goto_2
    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 67
    :goto_3
    if-eqz v0, :cond_5

    .line 68
    .line 69
    invoke-interface {v0}, Lcom/bumptech/glide/load/data/d;->b()V

    .line 70
    .line 71
    .line 72
    :cond_5
    throw p0
.end method

.method public final s()V
    .locals 6

    .line 1
    invoke-virtual {p0}, LKc/j;->x()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LKc/q;

    .line 5
    .line 6
    const-string v1, "Failed to load resource"

    .line 7
    .line 8
    new-instance v2, Ljava/util/ArrayList;

    .line 9
    .line 10
    iget-object v3, p0, LKc/j;->b:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, v1, v2}, LKc/q;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LKc/j;->M:LKc/n;

    .line 19
    .line 20
    monitor-enter v1

    .line 21
    :try_start_0
    iput-object v0, v1, LKc/n;->T:LKc/q;

    .line 22
    .line 23
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 24
    monitor-enter v1

    .line 25
    :try_start_1
    iget-object v0, v1, LKc/n;->b:Lfd/d$a;

    .line 26
    .line 27
    invoke-virtual {v0}, Lfd/d$a;->a()V

    .line 28
    .line 29
    .line 30
    iget-boolean v0, v1, LKc/n;->X:Z

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    invoke-virtual {v1}, LKc/n;->g()V

    .line 36
    .line 37
    .line 38
    monitor-exit v1

    .line 39
    goto :goto_1

    .line 40
    :catchall_0
    move-exception p0

    .line 41
    goto :goto_2

    .line 42
    :cond_0
    iget-object v0, v1, LKc/n;->a:LKc/n$e;

    .line 43
    .line 44
    iget-object v0, v0, LKc/n$e;->a:Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_4

    .line 51
    .line 52
    iget-boolean v0, v1, LKc/n;->U:Z

    .line 53
    .line 54
    if-nez v0, :cond_3

    .line 55
    .line 56
    iput-boolean v2, v1, LKc/n;->U:Z

    .line 57
    .line 58
    iget-object v0, v1, LKc/n;->l:LKc/o;

    .line 59
    .line 60
    iget-object v3, v1, LKc/n;->a:LKc/n$e;

    .line 61
    .line 62
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    new-instance v4, Ljava/util/ArrayList;

    .line 66
    .line 67
    iget-object v3, v3, LKc/n$e;->a:Ljava/util/ArrayList;

    .line 68
    .line 69
    invoke-direct {v4, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    add-int/2addr v3, v2

    .line 77
    invoke-virtual {v1, v3}, LKc/n;->d(I)V

    .line 78
    .line 79
    .line 80
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 81
    iget-object v3, v1, LKc/n;->f:LKc/m;

    .line 82
    .line 83
    const/4 v5, 0x0

    .line 84
    invoke-virtual {v3, v1, v0, v5}, LKc/m;->c(LKc/n;LKc/o;LKc/p;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    if-eqz v3, :cond_1

    .line 96
    .line 97
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    check-cast v3, LKc/n$d;

    .line 102
    .line 103
    iget-object v4, v3, LKc/n$d;->b:Ljava/util/concurrent/Executor;

    .line 104
    .line 105
    new-instance v5, LKc/n$a;

    .line 106
    .line 107
    iget-object v3, v3, LKc/n$d;->a:Lad/i;

    .line 108
    .line 109
    invoke-direct {v5, v1, v3}, LKc/n$a;-><init>(LKc/n;Lad/i;)V

    .line 110
    .line 111
    .line 112
    invoke-interface {v4, v5}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_1
    invoke-virtual {v1}, LKc/n;->c()V

    .line 117
    .line 118
    .line 119
    :goto_1
    iget-object v0, p0, LKc/j;->g:LKc/j$d;

    .line 120
    .line 121
    monitor-enter v0

    .line 122
    :try_start_2
    iput-boolean v2, v0, LKc/j$d;->c:Z

    .line 123
    .line 124
    invoke-virtual {v0}, LKc/j$d;->a()Z

    .line 125
    .line 126
    .line 127
    move-result v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 128
    monitor-exit v0

    .line 129
    if-eqz v1, :cond_2

    .line 130
    .line 131
    invoke-virtual {p0}, LKc/j;->t()V

    .line 132
    .line 133
    .line 134
    :cond_2
    return-void

    .line 135
    :catchall_1
    move-exception p0

    .line 136
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 137
    throw p0

    .line 138
    :cond_3
    :try_start_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 139
    .line 140
    const-string v0, "Already failed once"

    .line 141
    .line 142
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    throw p0

    .line 146
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 147
    .line 148
    const-string v0, "Received an exception without any callbacks to notify"

    .line 149
    .line 150
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    throw p0

    .line 154
    :goto_2
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 155
    throw p0

    .line 156
    :catchall_2
    move-exception p0

    .line 157
    :try_start_5
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 158
    throw p0
.end method

.method public final t()V
    .locals 4

    .line 1
    iget-object v0, p0, LKc/j;->g:LKc/j$d;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :try_start_0
    iput-boolean v1, v0, LKc/j$d;->b:Z

    .line 6
    .line 7
    iput-boolean v1, v0, LKc/j$d;->a:Z

    .line 8
    .line 9
    iput-boolean v1, v0, LKc/j$d;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    monitor-exit v0

    .line 12
    iget-object v0, p0, LKc/j;->f:LKc/j$c;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    iput-object v2, v0, LKc/j$c;->a:LIc/f;

    .line 16
    .line 17
    iput-object v2, v0, LKc/j$c;->b:LIc/l;

    .line 18
    .line 19
    iput-object v2, v0, LKc/j$c;->c:LKc/u;

    .line 20
    .line 21
    iget-object v0, p0, LKc/j;->a:LKc/i;

    .line 22
    .line 23
    iput-object v2, v0, LKc/i;->c:Lcom/bumptech/glide/e;

    .line 24
    .line 25
    iput-object v2, v0, LKc/i;->d:Ljava/lang/Object;

    .line 26
    .line 27
    iput-object v2, v0, LKc/i;->n:LIc/f;

    .line 28
    .line 29
    iput-object v2, v0, LKc/i;->g:Ljava/lang/Class;

    .line 30
    .line 31
    iput-object v2, v0, LKc/i;->k:Ljava/lang/Class;

    .line 32
    .line 33
    iput-object v2, v0, LKc/i;->i:LIc/i;

    .line 34
    .line 35
    iput-object v2, v0, LKc/i;->o:Lcom/bumptech/glide/g;

    .line 36
    .line 37
    iput-object v2, v0, LKc/i;->j:Led/b;

    .line 38
    .line 39
    iput-object v2, v0, LKc/i;->p:LKc/l;

    .line 40
    .line 41
    iget-object v3, v0, LKc/i;->a:Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 44
    .line 45
    .line 46
    iput-boolean v1, v0, LKc/i;->l:Z

    .line 47
    .line 48
    iget-object v3, v0, LKc/i;->b:Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 51
    .line 52
    .line 53
    iput-boolean v1, v0, LKc/i;->m:Z

    .line 54
    .line 55
    iput-boolean v1, p0, LKc/j;->e0:Z

    .line 56
    .line 57
    iput-object v2, p0, LKc/j;->h:Lcom/bumptech/glide/e;

    .line 58
    .line 59
    iput-object v2, p0, LKc/j;->j:LIc/f;

    .line 60
    .line 61
    iput-object v2, p0, LKc/j;->L:LIc/i;

    .line 62
    .line 63
    iput-object v2, p0, LKc/j;->k:Lcom/bumptech/glide/g;

    .line 64
    .line 65
    iput-object v2, p0, LKc/j;->l:LKc/o;

    .line 66
    .line 67
    iput-object v2, p0, LKc/j;->M:LKc/n;

    .line 68
    .line 69
    iput-object v2, p0, LKc/j;->T:LKc/j$f;

    .line 70
    .line 71
    iput-object v2, p0, LKc/j;->d0:LKc/h;

    .line 72
    .line 73
    iput-object v2, p0, LKc/j;->X:Ljava/lang/Thread;

    .line 74
    .line 75
    iput-object v2, p0, LKc/j;->Y:LIc/f;

    .line 76
    .line 77
    iput-object v2, p0, LKc/j;->a0:Ljava/lang/Object;

    .line 78
    .line 79
    iput-object v2, p0, LKc/j;->b0:LIc/a;

    .line 80
    .line 81
    iput-object v2, p0, LKc/j;->c0:Lcom/bumptech/glide/load/data/d;

    .line 82
    .line 83
    iput-boolean v1, p0, LKc/j;->f0:Z

    .line 84
    .line 85
    iput-object v2, p0, LKc/j;->W:Ljava/lang/Object;

    .line 86
    .line 87
    iget-object v0, p0, LKc/j;->b:Ljava/util/ArrayList;

    .line 88
    .line 89
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, LKc/j;->e:Lfd/a$c;

    .line 93
    .line 94
    invoke-virtual {v0, p0}, Lfd/a$c;->b(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :catchall_0
    move-exception p0

    .line 99
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 100
    throw p0
.end method

.method public final u(LKc/j$e;)V
    .locals 1

    .line 1
    iput-object p1, p0, LKc/j;->U:LKc/j$e;

    .line 2
    .line 3
    iget-object p1, p0, LKc/j;->M:LKc/n;

    .line 4
    .line 5
    iget-boolean v0, p1, LKc/n;->y:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p1, LKc/n;->j:LNc/a;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p1, p1, LKc/n;->h:LNc/a;

    .line 13
    .line 14
    :goto_0
    invoke-virtual {p1, p0}, LNc/a;->execute(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final v()V
    .locals 3

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, LKc/j;->X:Ljava/lang/Thread;

    .line 6
    .line 7
    sget v0, Led/h;->a:I

    .line 8
    .line 9
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    :cond_0
    iget-boolean v1, p0, LKc/j;->f0:Z

    .line 14
    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    iget-object v1, p0, LKc/j;->d0:LKc/h;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, LKc/j;->d0:LKc/h;

    .line 22
    .line 23
    invoke-interface {v0}, LKc/h;->b()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    iget-object v1, p0, LKc/j;->T:LKc/j$f;

    .line 30
    .line 31
    invoke-virtual {p0, v1}, LKc/j;->r(LKc/j$f;)LKc/j$f;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iput-object v1, p0, LKc/j;->T:LKc/j$f;

    .line 36
    .line 37
    invoke-virtual {p0}, LKc/j;->q()LKc/h;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iput-object v1, p0, LKc/j;->d0:LKc/h;

    .line 42
    .line 43
    iget-object v1, p0, LKc/j;->T:LKc/j$f;

    .line 44
    .line 45
    sget-object v2, LKc/j$f;->SOURCE:LKc/j$f;

    .line 46
    .line 47
    if-ne v1, v2, :cond_0

    .line 48
    .line 49
    sget-object v0, LKc/j$e;->SWITCH_TO_SOURCE_SERVICE:LKc/j$e;

    .line 50
    .line 51
    invoke-virtual {p0, v0}, LKc/j;->u(LKc/j$e;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_1
    iget-object v1, p0, LKc/j;->T:LKc/j$f;

    .line 56
    .line 57
    sget-object v2, LKc/j$f;->FINISHED:LKc/j$f;

    .line 58
    .line 59
    if-eq v1, v2, :cond_2

    .line 60
    .line 61
    iget-boolean v1, p0, LKc/j;->f0:Z

    .line 62
    .line 63
    if-eqz v1, :cond_3

    .line 64
    .line 65
    :cond_2
    if-nez v0, :cond_3

    .line 66
    .line 67
    invoke-virtual {p0}, LKc/j;->s()V

    .line 68
    .line 69
    .line 70
    :cond_3
    return-void
.end method

.method public final w()V
    .locals 3

    .line 1
    sget-object v0, LKc/j$a;->a:[I

    .line 2
    .line 3
    iget-object v1, p0, LKc/j;->U:LKc/j$e;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    aget v0, v0, v1

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_2

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_1

    .line 16
    .line 17
    const/4 v1, 0x3

    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, LKc/j;->p()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    new-instance v1, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    const-string v2, "Unrecognized run reason: "

    .line 29
    .line 30
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object p0, p0, LKc/j;->U:LKc/j$e;

    .line 34
    .line 35
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw v0

    .line 46
    :cond_1
    invoke-virtual {p0}, LKc/j;->v()V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_2
    sget-object v0, LKc/j$f;->INITIALIZE:LKc/j$f;

    .line 51
    .line 52
    invoke-virtual {p0, v0}, LKc/j;->r(LKc/j$f;)LKc/j$f;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iput-object v0, p0, LKc/j;->T:LKc/j$f;

    .line 57
    .line 58
    invoke-virtual {p0}, LKc/j;->q()LKc/h;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iput-object v0, p0, LKc/j;->d0:LKc/h;

    .line 63
    .line 64
    invoke-virtual {p0}, LKc/j;->v()V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public final x()V
    .locals 2

    .line 1
    iget-object v0, p0, LKc/j;->c:Lfd/d$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lfd/d$a;->a()V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, LKc/j;->e0:Z

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, LKc/j;->b:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p0, p0, LKc/j;->b:Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-static {v1, p0}, LJ3/c;->b(ILjava/util/ArrayList;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Ljava/lang/Throwable;

    .line 28
    .line 29
    :goto_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 30
    .line 31
    const-string v1, "Already notified"

    .line 32
    .line 33
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    throw v0

    .line 37
    :cond_1
    iput-boolean v1, p0, LKc/j;->e0:Z

    .line 38
    .line 39
    return-void
.end method
