.class public Ls1/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation build Lf/c0;
    value = {
        .enum Lf/c0$a;->b:Lf/c0$a;
    }
.end annotation


# static fields
.field public static final c:Ljava/lang/String;


# instance fields
.field public final a:Li1/C;

.field public final b:Li1/q;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "EnqueueRunnable"

    .line 2
    .line 3
    invoke-static {v0}, Lh1/s;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Ls1/d;->c:Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Li1/C;)V
    .locals 1
    .param p1    # Li1/C;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "workContinuation"
        }
    .end annotation

    .line 1
    new-instance v0, Li1/q;

    invoke-direct {v0}, Li1/q;-><init>()V

    invoke-direct {p0, p1, v0}, Ls1/d;-><init>(Li1/C;Li1/q;)V

    return-void
.end method

.method public constructor <init>(Li1/C;Li1/q;)V
    .locals 0
    .param p1    # Li1/C;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Li1/q;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "workContinuation",
            "result"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Ls1/d;->a:Li1/C;

    .line 4
    iput-object p2, p0, Ls1/d;->b:Li1/q;

    return-void
.end method

.method public static b(Li1/C;)Z
    .locals 5
    .param p0    # Li1/C;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "workContinuation"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Li1/C;->s(Li1/C;)Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Li1/C;->n()Li1/T;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Li1/C;->m()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const/4 v3, 0x0

    .line 14
    new-array v3, v3, [Ljava/lang/String;

    .line 15
    .line 16
    invoke-interface {v0, v3}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, [Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {p0}, Li1/C;->k()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {p0}, Li1/C;->i()Lh1/k;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-static {v1, v2, v0, v3, v4}, Ls1/d;->c(Li1/T;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Lh1/k;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    invoke-virtual {p0}, Li1/C;->r()V

    .line 35
    .line 36
    .line 37
    return v0
.end method

.method public static c(Li1/T;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Lh1/k;)Z
    .locals 18
    .param p1    # Ljava/util/List;
        .annotation build Lf/O;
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
            "workList",
            "prerequisiteIds",
            "name",
            "existingWorkPolicy"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li1/T;",
            "Ljava/util/List<",
            "+",
            "Lh1/L;",
            ">;[",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lh1/k;",
            ")Z"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p2

    move-object/from16 v1, p3

    move-object/from16 v2, p4

    .line 2
    invoke-virtual/range {p0 .. p0}, Li1/T;->o()Landroidx/work/a;

    move-result-object v3

    invoke-virtual {v3}, Landroidx/work/a;->a()Lh1/b;

    move-result-object v3

    invoke-interface {v3}, Lh1/b;->currentTimeMillis()J

    move-result-wide v3

    .line 3
    invoke-virtual/range {p0 .. p0}, Li1/T;->S()Landroidx/work/impl/WorkDatabase;

    move-result-object v5

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eqz v0, :cond_0

    .line 4
    array-length v8, v0

    if-lez v8, :cond_0

    const/4 v8, 0x1

    goto :goto_0

    :cond_0
    const/4 v8, 0x0

    :goto_0
    if-eqz v8, :cond_5

    .line 5
    array-length v9, v0

    const/4 v10, 0x0

    const/4 v11, 0x1

    const/4 v12, 0x0

    const/4 v13, 0x0

    :goto_1
    if-ge v10, v9, :cond_6

    aget-object v14, v0, v10

    .line 6
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->X()Lr1/x;

    move-result-object v15

    invoke-interface {v15, v14}, Lr1/x;->m(Ljava/lang/String;)Lr1/w;

    move-result-object v15

    if-nez v15, :cond_1

    .line 7
    invoke-static {}, Lh1/s;->e()Lh1/s;

    move-result-object v0

    sget-object v1, Ls1/d;->c:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Prerequisite "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " doesn\'t exist; not enqueuing"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lh1/s;->c(Ljava/lang/String;Ljava/lang/String;)V

    return v7

    .line 8
    :cond_1
    iget-object v14, v15, Lr1/w;->b:Lh1/I$c;

    .line 9
    sget-object v15, Lh1/I$c;->c:Lh1/I$c;

    if-ne v14, v15, :cond_2

    const/4 v15, 0x1

    goto :goto_2

    :cond_2
    const/4 v15, 0x0

    :goto_2
    and-int/2addr v11, v15

    .line 10
    sget-object v15, Lh1/I$c;->d:Lh1/I$c;

    if-ne v14, v15, :cond_3

    const/4 v13, 0x1

    goto :goto_3

    .line 11
    :cond_3
    sget-object v15, Lh1/I$c;->f:Lh1/I$c;

    if-ne v14, v15, :cond_4

    const/4 v12, 0x1

    :cond_4
    :goto_3
    add-int/lit8 v10, v10, 0x1

    goto :goto_1

    :cond_5
    const/4 v11, 0x1

    const/4 v12, 0x0

    const/4 v13, 0x0

    .line 12
    :cond_6
    invoke-static/range {p3 .. p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v9

    xor-int/2addr v9, v6

    if-eqz v9, :cond_15

    if-nez v8, :cond_15

    .line 13
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->X()Lr1/x;

    move-result-object v10

    invoke-interface {v10, v1}, Lr1/x;->w(Ljava/lang/String;)Ljava/util/List;

    move-result-object v10

    .line 14
    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    move-result v14

    if-nez v14, :cond_15

    .line 15
    sget-object v14, Lh1/k;->c:Lh1/k;

    if-eq v2, v14, :cond_7

    sget-object v14, Lh1/k;->d:Lh1/k;

    if-ne v2, v14, :cond_8

    :cond_7
    move-object/from16 v14, p0

    goto :goto_5

    .line 16
    :cond_8
    sget-object v14, Lh1/k;->b:Lh1/k;

    if-ne v2, v14, :cond_b

    .line 17
    invoke-interface {v10}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_9
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_b

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lr1/w$b;

    .line 18
    iget-object v14, v14, Lr1/w$b;->b:Lh1/I$c;

    sget-object v15, Lh1/I$c;->a:Lh1/I$c;

    if-eq v14, v15, :cond_a

    sget-object v15, Lh1/I$c;->b:Lh1/I$c;

    if-ne v14, v15, :cond_9

    :cond_a
    return v7

    :cond_b
    move-object/from16 v14, p0

    .line 19
    invoke-static {v1, v14, v7}, Ls1/b;->d(Ljava/lang/String;Li1/T;Z)Ls1/b;

    move-result-object v2

    invoke-virtual {v2}, Ls1/b;->run()V

    .line 20
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->X()Lr1/x;

    move-result-object v2

    .line 21
    invoke-interface {v10}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_4
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_16

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lr1/w$b;

    .line 22
    iget-object v15, v15, Lr1/w$b;->a:Ljava/lang/String;

    invoke-interface {v2, v15}, Lr1/x;->delete(Ljava/lang/String;)V

    goto :goto_4

    .line 23
    :goto_5
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->R()Lr1/b;

    move-result-object v8

    .line 24
    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 25
    invoke-interface {v10}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_6
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_10

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v6, v16

    check-cast v6, Lr1/w$b;

    .line 26
    iget-object v7, v6, Lr1/w$b;->a:Ljava/lang/String;

    invoke-interface {v8, v7}, Lr1/b;->d(Ljava/lang/String;)Z

    move-result v7

    if-nez v7, :cond_f

    .line 27
    iget-object v7, v6, Lr1/w$b;->b:Lh1/I$c;

    move-object/from16 v17, v8

    sget-object v8, Lh1/I$c;->c:Lh1/I$c;

    if-ne v7, v8, :cond_c

    const/4 v8, 0x1

    goto :goto_7

    :cond_c
    const/4 v8, 0x0

    :goto_7
    and-int/2addr v8, v11

    .line 28
    sget-object v11, Lh1/I$c;->d:Lh1/I$c;

    if-ne v7, v11, :cond_d

    const/4 v13, 0x1

    goto :goto_8

    .line 29
    :cond_d
    sget-object v11, Lh1/I$c;->f:Lh1/I$c;

    if-ne v7, v11, :cond_e

    const/4 v12, 0x1

    .line 30
    :cond_e
    :goto_8
    iget-object v6, v6, Lr1/w$b;->a:Ljava/lang/String;

    invoke-interface {v15, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move v11, v8

    goto :goto_9

    :cond_f
    move-object/from16 v17, v8

    :goto_9
    move-object/from16 v8, v17

    const/4 v6, 0x1

    const/4 v7, 0x0

    goto :goto_6

    .line 31
    :cond_10
    sget-object v6, Lh1/k;->d:Lh1/k;

    if-ne v2, v6, :cond_13

    if-nez v12, :cond_11

    if-eqz v13, :cond_13

    .line 32
    :cond_11
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->X()Lr1/x;

    move-result-object v2

    .line 33
    invoke-interface {v2, v1}, Lr1/x;->w(Ljava/lang/String;)Ljava/util/List;

    move-result-object v6

    .line 34
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_a
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_12

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lr1/w$b;

    .line 35
    iget-object v7, v7, Lr1/w$b;->a:Ljava/lang/String;

    invoke-interface {v2, v7}, Lr1/x;->delete(Ljava/lang/String;)V

    goto :goto_a

    .line 36
    :cond_12
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v15

    const/4 v12, 0x0

    const/4 v13, 0x0

    .line 37
    :cond_13
    invoke-interface {v15, v0}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    .line 38
    array-length v2, v0

    if-lez v2, :cond_14

    const/4 v8, 0x1

    goto :goto_b

    :cond_14
    const/4 v8, 0x0

    :goto_b
    const/4 v6, 0x0

    goto :goto_c

    :cond_15
    move-object/from16 v14, p0

    goto :goto_b

    .line 39
    :cond_16
    :goto_c
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_d
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1d

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lh1/L;

    .line 40
    invoke-virtual {v7}, Lh1/L;->d()Lr1/w;

    move-result-object v10

    if-eqz v8, :cond_19

    if-nez v11, :cond_19

    if-eqz v13, :cond_17

    .line 41
    sget-object v15, Lh1/I$c;->d:Lh1/I$c;

    iput-object v15, v10, Lr1/w;->b:Lh1/I$c;

    goto :goto_e

    :cond_17
    if-eqz v12, :cond_18

    .line 42
    sget-object v15, Lh1/I$c;->f:Lh1/I$c;

    iput-object v15, v10, Lr1/w;->b:Lh1/I$c;

    goto :goto_e

    .line 43
    :cond_18
    sget-object v15, Lh1/I$c;->e:Lh1/I$c;

    iput-object v15, v10, Lr1/w;->b:Lh1/I$c;

    goto :goto_e

    .line 44
    :cond_19
    iput-wide v3, v10, Lr1/w;->n:J

    .line 45
    :goto_e
    iget-object v15, v10, Lr1/w;->b:Lh1/I$c;

    move-object/from16 p1, v2

    sget-object v2, Lh1/I$c;->a:Lh1/I$c;

    if-ne v15, v2, :cond_1a

    const/4 v6, 0x1

    .line 46
    :cond_1a
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->X()Lr1/x;

    move-result-object v2

    .line 47
    invoke-virtual/range {p0 .. p0}, Li1/T;->Q()Ljava/util/List;

    move-result-object v15

    .line 48
    invoke-static {v15, v10}, Ls1/e;->d(Ljava/util/List;Lr1/w;)Lr1/w;

    move-result-object v10

    .line 49
    invoke-interface {v2, v10}, Lr1/x;->O(Lr1/w;)V

    if-eqz v8, :cond_1b

    .line 50
    array-length v2, v0

    const/4 v10, 0x0

    :goto_f
    if-ge v10, v2, :cond_1b

    aget-object v15, v0, v10

    move-object/from16 v17, v0

    .line 51
    new-instance v0, Lr1/a;

    move/from16 p2, v2

    invoke-virtual {v7}, Lh1/L;->b()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2, v15}, Lr1/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->R()Lr1/b;

    move-result-object v2

    invoke-interface {v2, v0}, Lr1/b;->c(Lr1/a;)V

    add-int/lit8 v10, v10, 0x1

    move/from16 v2, p2

    move-object/from16 v0, v17

    goto :goto_f

    :cond_1b
    move-object/from16 v17, v0

    .line 53
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->Y()Lr1/D;

    move-result-object v0

    invoke-virtual {v7}, Lh1/L;->b()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v7}, Lh1/L;->c()Ljava/util/Set;

    move-result-object v10

    invoke-interface {v0, v2, v10}, Lr1/D;->e(Ljava/lang/String;Ljava/util/Set;)V

    if-eqz v9, :cond_1c

    .line 54
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->V()Lr1/q;

    move-result-object v0

    new-instance v2, Lr1/p;

    invoke-virtual {v7}, Lh1/L;->b()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v2, v1, v7}, Lr1/p;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v2}, Lr1/q;->a(Lr1/p;)V

    :cond_1c
    move-object/from16 v2, p1

    move-object/from16 v0, v17

    goto/16 :goto_d

    :cond_1d
    return v6
.end method

.method public static e(Li1/C;)Z
    .locals 7
    .param p0    # Li1/C;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "workContinuation"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Li1/C;->l()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Li1/C;

    .line 23
    .line 24
    invoke-virtual {v2}, Li1/C;->q()Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-nez v3, :cond_0

    .line 29
    .line 30
    invoke-static {v2}, Ls1/d;->e(Li1/C;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    or-int/2addr v1, v2

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-static {}, Lh1/s;->e()Lh1/s;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    sget-object v4, Ls1/d;->c:Ljava/lang/String;

    .line 41
    .line 42
    new-instance v5, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    const-string v6, "Already enqueued work ids ("

    .line 48
    .line 49
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v6, ", "

    .line 53
    .line 54
    invoke-virtual {v2}, Li1/C;->j()Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-static {v6, v2}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v2, ")"

    .line 66
    .line 67
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v3, v4, v2}, Lh1/s;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_1
    invoke-static {p0}, Ls1/d;->b(Li1/C;)Z

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    or-int/2addr p0, v1

    .line 83
    return p0
.end method


# virtual methods
.method public a()Z
    .locals 3
    .annotation build Lf/m0;
    .end annotation

    .line 1
    iget-object v0, p0, Ls1/d;->a:Li1/C;

    .line 2
    .line 3
    invoke-virtual {v0}, Li1/C;->n()Li1/T;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Li1/T;->S()Landroidx/work/impl/WorkDatabase;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, LS0/B0;->e()V

    .line 12
    .line 13
    .line 14
    :try_start_0
    invoke-virtual {v0}, Li1/T;->o()Landroidx/work/a;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v2, p0, Ls1/d;->a:Li1/C;

    .line 19
    .line 20
    invoke-static {v1, v0, v2}, Ls1/e;->a(Landroidx/work/impl/WorkDatabase;Landroidx/work/a;Li1/C;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Ls1/d;->a:Li1/C;

    .line 24
    .line 25
    invoke-static {v0}, Ls1/d;->e(Li1/C;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-virtual {v1}, LS0/B0;->O()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, LS0/B0;->k()V

    .line 33
    .line 34
    .line 35
    return v0

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    invoke-virtual {v1}, LS0/B0;->k()V

    .line 38
    .line 39
    .line 40
    throw v0
.end method

.method public d()Lh1/x;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Ls1/d;->b:Li1/q;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()V
    .locals 3
    .annotation build Lf/m0;
    .end annotation

    .line 1
    iget-object v0, p0, Ls1/d;->a:Li1/C;

    .line 2
    .line 3
    invoke-virtual {v0}, Li1/C;->n()Li1/T;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Li1/T;->o()Landroidx/work/a;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0}, Li1/T;->S()Landroidx/work/impl/WorkDatabase;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v0}, Li1/T;->Q()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v1, v2, v0}, Li1/z;->h(Landroidx/work/a;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public run()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Ls1/d;->a:Li1/C;

    .line 2
    .line 3
    invoke-virtual {v0}, Li1/C;->o()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Ls1/d;->a()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Ls1/d;->a:Li1/C;

    .line 16
    .line 17
    invoke-virtual {v0}, Li1/C;->n()Li1/T;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Li1/T;->K()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-class v1, Landroidx/work/impl/background/systemalarm/RescheduleReceiver;

    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    invoke-static {v0, v1, v2}, Ls1/t;->e(Landroid/content/Context;Ljava/lang/Class;Z)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Ls1/d;->f()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    :goto_0
    iget-object v0, p0, Ls1/d;->b:Li1/q;

    .line 38
    .line 39
    sget-object v1, Lh1/x;->a:Lh1/x$b$c;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Li1/q;->a(Lh1/x$b;)V

    .line 42
    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    new-instance v1, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    const-string v2, "WorkContinuation has cycles ("

    .line 53
    .line 54
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    iget-object v2, p0, Ls1/d;->a:Li1/C;

    .line 58
    .line 59
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v2, ")"

    .line 63
    .line 64
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    :goto_1
    iget-object v1, p0, Ls1/d;->b:Li1/q;

    .line 76
    .line 77
    new-instance v2, Lh1/x$b$a;

    .line 78
    .line 79
    invoke-direct {v2, v0}, Lh1/x$b$a;-><init>(Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, v2}, Li1/q;->a(Lh1/x$b;)V

    .line 83
    .line 84
    .line 85
    :goto_2
    return-void
.end method
