.class public LO2/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LO2/f;
.implements LQ2/i$a;
.implements LO2/i$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO2/d$a;,
        LO2/d$d;,
        LO2/d$e;,
        LO2/d$b;,
        LO2/d$c;
    }
.end annotation


# static fields
.field public static final i:Ljava/lang/String; = "Engine"


# instance fields
.field public final a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "LM2/c;",
            "LO2/e;",
            ">;"
        }
    .end annotation
.end field

.field public final b:LO2/h;

.field public final c:LQ2/i;

.field public final d:LO2/d$a;

.field public final e:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "LM2/c;",
            "Ljava/lang/ref/WeakReference<",
            "LO2/i<",
            "*>;>;>;"
        }
    .end annotation
.end field

.field public final f:LO2/m;

.field public final g:LO2/d$b;

.field public h:Ljava/lang/ref/ReferenceQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/ReferenceQueue<",
            "LO2/i<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LQ2/i;LQ2/a$a;Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;)V
    .locals 10

    .line 1
    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 2
    invoke-direct/range {v0 .. v9}, LO2/d;-><init>(LQ2/i;LQ2/a$a;Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;Ljava/util/Map;LO2/h;Ljava/util/Map;LO2/d$a;LO2/m;)V

    return-void
.end method

.method public constructor <init>(LQ2/i;LQ2/a$a;Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;Ljava/util/Map;LO2/h;Ljava/util/Map;LO2/d$a;LO2/m;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQ2/i;",
            "LQ2/a$a;",
            "Ljava/util/concurrent/ExecutorService;",
            "Ljava/util/concurrent/ExecutorService;",
            "Ljava/util/Map<",
            "LM2/c;",
            "LO2/e;",
            ">;",
            "LO2/h;",
            "Ljava/util/Map<",
            "LM2/c;",
            "Ljava/lang/ref/WeakReference<",
            "LO2/i<",
            "*>;>;>;",
            "LO2/d$a;",
            "LO2/m;",
            ")V"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LO2/d;->c:LQ2/i;

    .line 5
    new-instance v0, LO2/d$b;

    invoke-direct {v0, p2}, LO2/d$b;-><init>(LQ2/a$a;)V

    iput-object v0, p0, LO2/d;->g:LO2/d$b;

    if-nez p7, :cond_0

    .line 6
    new-instance p7, Ljava/util/HashMap;

    invoke-direct {p7}, Ljava/util/HashMap;-><init>()V

    .line 7
    :cond_0
    iput-object p7, p0, LO2/d;->e:Ljava/util/Map;

    if-nez p6, :cond_1

    .line 8
    new-instance p6, LO2/h;

    invoke-direct {p6}, LO2/h;-><init>()V

    .line 9
    :cond_1
    iput-object p6, p0, LO2/d;->b:LO2/h;

    if-nez p5, :cond_2

    .line 10
    new-instance p5, Ljava/util/HashMap;

    invoke-direct {p5}, Ljava/util/HashMap;-><init>()V

    .line 11
    :cond_2
    iput-object p5, p0, LO2/d;->a:Ljava/util/Map;

    if-nez p8, :cond_3

    .line 12
    new-instance p8, LO2/d$a;

    invoke-direct {p8, p3, p4, p0}, LO2/d$a;-><init>(Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;LO2/f;)V

    .line 13
    :cond_3
    iput-object p8, p0, LO2/d;->d:LO2/d$a;

    if-nez p9, :cond_4

    .line 14
    new-instance p9, LO2/m;

    invoke-direct {p9}, LO2/m;-><init>()V

    .line 15
    :cond_4
    iput-object p9, p0, LO2/d;->f:LO2/m;

    .line 16
    invoke-interface {p1, p0}, LQ2/i;->g(LQ2/i$a;)V

    return-void
.end method

.method public static k(Ljava/lang/String;JLM2/c;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string p0, " in "

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-static {p1, p2}, Lk3/e;->a(J)D

    .line 15
    .line 16
    .line 17
    move-result-wide p0

    .line 18
    invoke-virtual {v0, p0, p1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string p0, "ms, key: "

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const-string p1, "Engine"

    .line 34
    .line 35
    invoke-static {p1, p0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public a(LM2/c;LO2/i;)V
    .locals 1

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LO2/d;->e:Ljava/util/Map;

    .line 5
    .line 6
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2}, LO2/i;->c()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, LO2/d;->c:LQ2/i;

    .line 16
    .line 17
    invoke-interface {v0, p1, p2}, LQ2/i;->h(LM2/c;LO2/l;)LO2/l;

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p1, p0, LO2/d;->f:LO2/m;

    .line 22
    .line 23
    invoke-virtual {p1, p2}, LO2/m;->a(LO2/l;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void
.end method

.method public b(LO2/e;LM2/c;)V
    .locals 1

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LO2/d;->a:Ljava/util/Map;

    .line 5
    .line 6
    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, LO2/e;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, LO2/d;->a:Ljava/util/Map;

    .line 19
    .line 20
    invoke-interface {p1, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public c(LM2/c;LO2/i;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/c;",
            "LO2/i<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    invoke-virtual {p2, p1, p0}, LO2/i;->e(LM2/c;LO2/i$a;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2}, LO2/i;->c()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, LO2/d;->e:Ljava/util/Map;

    .line 16
    .line 17
    new-instance v1, LO2/d$e;

    .line 18
    .line 19
    invoke-virtual {p0}, LO2/d;->g()Ljava/lang/ref/ReferenceQueue;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-direct {v1, p1, p2, v2}, LO2/d$e;-><init>(LM2/c;LO2/i;Ljava/lang/ref/ReferenceQueue;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-object p2, p0, LO2/d;->a:Ljava/util/Map;

    .line 30
    .line 31
    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public d(LO2/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO2/l<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LO2/d;->f:LO2/m;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, LO2/m;->a(LO2/l;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public e()V
    .locals 1

    .line 1
    iget-object v0, p0, LO2/d;->g:LO2/d$b;

    .line 2
    .line 3
    invoke-virtual {v0}, LO2/d$b;->a()LQ2/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LQ2/a;->clear()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final f(LM2/c;)LO2/i;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/c;",
            ")",
            "LO2/i<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO2/d;->c:LQ2/i;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LQ2/i;->f(LM2/c;)LO2/l;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    instance-of v0, p1, LO2/i;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    check-cast p1, LO2/i;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    new-instance v0, LO2/i;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-direct {v0, p1, v1}, LO2/i;-><init>(LO2/l;Z)V

    .line 22
    .line 23
    .line 24
    move-object p1, v0

    .line 25
    :goto_0
    return-object p1
.end method

.method public final g()Ljava/lang/ref/ReferenceQueue;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/ref/ReferenceQueue<",
            "LO2/i<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO2/d;->h:Ljava/lang/ref/ReferenceQueue;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/lang/ref/ReferenceQueue;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/ref/ReferenceQueue;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LO2/d;->h:Ljava/lang/ref/ReferenceQueue;

    .line 11
    .line 12
    invoke-static {}, Landroid/os/Looper;->myQueue()Landroid/os/MessageQueue;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v1, LO2/d$d;

    .line 17
    .line 18
    iget-object v2, p0, LO2/d;->e:Ljava/util/Map;

    .line 19
    .line 20
    iget-object v3, p0, LO2/d;->h:Ljava/lang/ref/ReferenceQueue;

    .line 21
    .line 22
    invoke-direct {v1, v2, v3}, LO2/d$d;-><init>(Ljava/util/Map;Ljava/lang/ref/ReferenceQueue;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/os/MessageQueue;->addIdleHandler(Landroid/os/MessageQueue$IdleHandler;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object v0, p0, LO2/d;->h:Ljava/lang/ref/ReferenceQueue;

    .line 29
    .line 30
    return-object v0
.end method

.method public h(LM2/c;IILN2/c;Lg3/b;LM2/g;Ld3/f;LI2/p;ZLO2/c;Lh3/g;)LO2/d$c;
    .locals 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "Z:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "LM2/c;",
            "II",
            "LN2/c<",
            "TT;>;",
            "Lg3/b<",
            "TT;TZ;>;",
            "LM2/g<",
            "TZ;>;",
            "Ld3/f<",
            "TZ;TR;>;",
            "LI2/p;",
            "Z",
            "LO2/c;",
            "Lh3/g;",
            ")",
            "LO2/d$c;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    move/from16 v1, p9

    move-object/from16 v2, p11

    .line 2
    invoke-static {}, Lk3/i;->b()V

    .line 3
    invoke-static {}, Lk3/e;->b()J

    move-result-wide v3

    .line 4
    invoke-interface/range {p4 .. p4}, LN2/c;->getId()Ljava/lang/String;

    move-result-object v6

    .line 5
    iget-object v5, v0, LO2/d;->b:LO2/h;

    invoke-interface/range {p5 .. p5}, Lg3/b;->e()LM2/e;

    move-result-object v10

    invoke-interface/range {p5 .. p5}, Lg3/b;->d()LM2/e;

    move-result-object v11

    invoke-interface/range {p5 .. p5}, Lg3/b;->c()LM2/f;

    move-result-object v13

    invoke-interface/range {p5 .. p5}, Lg3/b;->a()LM2/b;

    move-result-object v15

    move-object/from16 v7, p1

    move/from16 v8, p2

    move/from16 v9, p3

    move-object/from16 v12, p6

    move-object/from16 v14, p7

    invoke-virtual/range {v5 .. v15}, LO2/h;->a(Ljava/lang/String;LM2/c;IILM2/e;LM2/e;LM2/g;LM2/f;Ld3/f;LM2/b;)LO2/g;

    move-result-object v5

    .line 6
    invoke-virtual {v0, v5, v1}, LO2/d;->j(LM2/c;Z)LO2/i;

    move-result-object v6

    const/4 v7, 0x0

    const/4 v8, 0x2

    .line 7
    const-string v9, "Engine"

    if-eqz v6, :cond_1

    .line 8
    invoke-interface {v2, v6}, Lh3/g;->e(LO2/l;)V

    .line 9
    invoke-static {v9, v8}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 10
    const-string v1, "Loaded resource from cache"

    invoke-static {v1, v3, v4, v5}, LO2/d;->k(Ljava/lang/String;JLM2/c;)V

    :cond_0
    return-object v7

    .line 11
    :cond_1
    invoke-virtual {v0, v5, v1}, LO2/d;->i(LM2/c;Z)LO2/i;

    move-result-object v6

    if-eqz v6, :cond_3

    .line 12
    invoke-interface {v2, v6}, Lh3/g;->e(LO2/l;)V

    .line 13
    invoke-static {v9, v8}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 14
    const-string v1, "Loaded resource from active resources"

    invoke-static {v1, v3, v4, v5}, LO2/d;->k(Ljava/lang/String;JLM2/c;)V

    :cond_2
    return-object v7

    .line 15
    :cond_3
    iget-object v6, v0, LO2/d;->a:Ljava/util/Map;

    invoke-interface {v6, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LO2/e;

    if-eqz v6, :cond_5

    .line 16
    invoke-virtual {v6, v2}, LO2/e;->d(Lh3/g;)V

    .line 17
    invoke-static {v9, v8}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 18
    const-string v1, "Added to existing load"

    invoke-static {v1, v3, v4, v5}, LO2/d;->k(Ljava/lang/String;JLM2/c;)V

    .line 19
    :cond_4
    new-instance v1, LO2/d$c;

    invoke-direct {v1, v2, v6}, LO2/d$c;-><init>(Lh3/g;LO2/e;)V

    return-object v1

    .line 20
    :cond_5
    iget-object v6, v0, LO2/d;->d:LO2/d$a;

    invoke-virtual {v6, v5, v1}, LO2/d$a;->a(LM2/c;Z)LO2/e;

    move-result-object v1

    .line 21
    new-instance v6, LO2/b;

    iget-object v7, v0, LO2/d;->g:LO2/d$b;

    move-object/from16 v16, v6

    move-object/from16 v17, v5

    move/from16 v18, p2

    move/from16 v19, p3

    move-object/from16 v20, p4

    move-object/from16 v21, p5

    move-object/from16 v22, p6

    move-object/from16 v23, p7

    move-object/from16 v24, v7

    move-object/from16 v25, p10

    move-object/from16 v26, p8

    invoke-direct/range {v16 .. v26}, LO2/b;-><init>(LO2/g;IILN2/c;Lg3/b;LM2/g;Ld3/f;LO2/b$a;LO2/c;LI2/p;)V

    .line 22
    new-instance v7, LO2/j;

    move-object/from16 v10, p8

    invoke-direct {v7, v1, v6, v10}, LO2/j;-><init>(LO2/j$a;LO2/b;LI2/p;)V

    .line 23
    iget-object v6, v0, LO2/d;->a:Ljava/util/Map;

    invoke-interface {v6, v5, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    invoke-virtual {v1, v2}, LO2/e;->d(Lh3/g;)V

    .line 25
    invoke-virtual {v1, v7}, LO2/e;->n(LO2/j;)V

    .line 26
    invoke-static {v9, v8}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v6

    if-eqz v6, :cond_6

    .line 27
    const-string v6, "Started new load"

    invoke-static {v6, v3, v4, v5}, LO2/d;->k(Ljava/lang/String;JLM2/c;)V

    .line 28
    :cond_6
    new-instance v3, LO2/d$c;

    invoke-direct {v3, v2, v1}, LO2/d$c;-><init>(Lh3/g;LO2/e;)V

    return-object v3
.end method

.method public final i(LM2/c;Z)LO2/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/c;",
            "Z)",
            "LO2/i<",
            "*>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    iget-object p2, p0, LO2/d;->e:Ljava/util/Map;

    .line 6
    .line 7
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    check-cast p2, Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    if-eqz p2, :cond_2

    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    move-object v0, p2

    .line 20
    check-cast v0, LO2/i;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, LO2/i;->b()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-object p2, p0, LO2/d;->e:Ljava/util/Map;

    .line 29
    .line 30
    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    :cond_2
    :goto_0
    return-object v0
.end method

.method public final j(LM2/c;Z)LO2/i;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/c;",
            "Z)",
            "LO2/i<",
            "*>;"
        }
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    invoke-virtual {p0, p1}, LO2/d;->f(LM2/c;)LO2/i;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    if-eqz p2, :cond_1

    .line 10
    .line 11
    invoke-virtual {p2}, LO2/i;->b()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LO2/d;->e:Ljava/util/Map;

    .line 15
    .line 16
    new-instance v1, LO2/d$e;

    .line 17
    .line 18
    invoke-virtual {p0}, LO2/d;->g()Ljava/lang/ref/ReferenceQueue;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-direct {v1, p1, p2, v2}, LO2/d$e;-><init>(LM2/c;LO2/i;Ljava/lang/ref/ReferenceQueue;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    :cond_1
    return-object p2
.end method

.method public l(LO2/l;)V
    .locals 1

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, LO2/i;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    check-cast p1, LO2/i;

    .line 9
    .line 10
    invoke-virtual {p1}, LO2/i;->d()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 15
    .line 16
    const-string v0, "Cannot release anything but an EngineResource"

    .line 17
    .line 18
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1
.end method
