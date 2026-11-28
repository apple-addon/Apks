.class public final Landroidx/room/u;
.super Landroidx/room/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/room/u$a;,
        Landroidx/room/u$b;
    }
.end annotation


# instance fields
.field public final c:Landroidx/room/c;

.field public final d:Landroidx/room/x;

.field public final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/room/w$b;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Lf5/b;

.field public g:Lp5/b;


# direct methods
.method public constructor <init>(Landroidx/room/c;LY9/i;)V
    .locals 27

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 29
    invoke-direct {v0}, Landroidx/room/a;-><init>()V

    .line 30
    iput-object v1, v0, Landroidx/room/u;->c:Landroidx/room/c;

    .line 31
    new-instance v2, Landroidx/room/u$a;

    const/4 v3, -0x1

    .line 32
    const-string v4, ""

    invoke-direct {v2, v3, v4, v4}, Landroidx/room/x;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 33
    iput-object v2, v0, Landroidx/room/u;->d:Landroidx/room/x;

    .line 34
    sget-object v2, Lbi/x;->a:Lbi/x;

    iget-object v3, v1, Landroidx/room/c;->e:Ljava/util/List;

    if-nez v3, :cond_0

    move-object v4, v2

    goto :goto_0

    :cond_0
    move-object v4, v3

    :goto_0
    iput-object v4, v0, Landroidx/room/u;->e:Ljava/util/List;

    .line 35
    new-instance v4, LM0/s;

    const/4 v5, 0x2

    invoke-direct {v4, v0, v5}, LM0/s;-><init>(Ljava/lang/Object;I)V

    if-nez v3, :cond_1

    goto :goto_1

    :cond_1
    move-object v2, v3

    .line 36
    :goto_1
    check-cast v2, Ljava/util/Collection;

    .line 37
    new-instance v3, Landroidx/room/v;

    invoke-direct {v3, v4}, Landroidx/room/v;-><init>(LM0/s;)V

    .line 38
    invoke-static {v3, v2}, Lbi/v;->v0(Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v10

    .line 39
    const-string v2, "context"

    iget-object v6, v1, Landroidx/room/c;->a:Landroid/content/Context;

    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "migrationContainer"

    iget-object v9, v1, Landroidx/room/c;->d:Landroidx/room/w$e;

    invoke-static {v9, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "journalMode"

    iget-object v12, v1, Landroidx/room/c;->g:Landroidx/room/w$d;

    invoke-static {v12, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "queryExecutor"

    iget-object v13, v1, Landroidx/room/c;->h:Ljava/util/concurrent/Executor;

    invoke-static {v13, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "transactionExecutor"

    iget-object v14, v1, Landroidx/room/c;->i:Ljava/util/concurrent/Executor;

    invoke-static {v14, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "typeConverters"

    iget-object v3, v1, Landroidx/room/c;->q:Ljava/util/List;

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "autoMigrationSpecs"

    iget-object v4, v1, Landroidx/room/c;->r:Ljava/util/List;

    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    new-instance v5, Landroidx/room/c;

    iget-object v2, v1, Landroidx/room/c;->p:Ljava/util/concurrent/Callable;

    iget-boolean v7, v1, Landroidx/room/c;->s:Z

    move/from16 v24, v7

    iget-object v7, v1, Landroidx/room/c;->b:Ljava/lang/String;

    iget-object v8, v1, Landroidx/room/c;->c:Lp5/c$c;

    iget-boolean v11, v1, Landroidx/room/c;->f:Z

    iget-object v15, v1, Landroidx/room/c;->j:Landroid/content/Intent;

    move-object/from16 v21, v2

    iget-boolean v2, v1, Landroidx/room/c;->k:Z

    move/from16 v16, v2

    iget-boolean v2, v1, Landroidx/room/c;->l:Z

    move/from16 v17, v2

    iget-object v2, v1, Landroidx/room/c;->m:Ljava/util/Set;

    move-object/from16 v18, v2

    iget-object v2, v1, Landroidx/room/c;->n:Ljava/lang/String;

    move-object/from16 v19, v2

    iget-object v2, v1, Landroidx/room/c;->o:Ljava/io/File;

    move-object/from16 v20, v2

    iget-object v2, v1, Landroidx/room/c;->t:Lo5/b;

    iget-object v1, v1, Landroidx/room/c;->u:Lei/e;

    move-object/from16 v26, v1

    move-object/from16 v25, v2

    move-object/from16 v22, v3

    move-object/from16 v23, v4

    invoke-direct/range {v5 .. v26}, Landroidx/room/c;-><init>(Landroid/content/Context;Ljava/lang/String;Lp5/c$c;Landroidx/room/w$e;Ljava/util/List;ZLandroidx/room/w$d;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Landroid/content/Intent;ZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Ljava/util/List;Ljava/util/List;ZLo5/b;Lei/e;)V

    .line 41
    new-instance v1, Lg5/b;

    .line 42
    new-instance v2, LDg/a;

    move-object/from16 v3, p2

    .line 43
    iget-object v3, v3, LY9/i;->b:Ljava/lang/Object;

    check-cast v3, Landroidx/room/w;

    invoke-static {v3, v5}, Landroidx/room/w;->a(Landroidx/room/w;Landroidx/room/c;)Lp5/c;

    move-result-object v3

    .line 44
    invoke-direct {v2, v3}, LDg/a;-><init>(Lp5/c;)V

    .line 45
    invoke-direct {v1, v2}, Lg5/b;-><init>(LDg/a;)V

    .line 46
    iput-object v1, v0, Landroidx/room/u;->f:Lf5/b;

    .line 47
    sget-object v1, Landroidx/room/w$d;->WRITE_AHEAD_LOGGING:Landroidx/room/w$d;

    if-ne v12, v1, :cond_2

    const/4 v1, 0x1

    goto :goto_2

    :cond_2
    const/4 v1, 0x0

    .line 48
    :goto_2
    invoke-virtual {v0}, Landroidx/room/u;->j()Lp5/c;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-interface {v0, v1}, Lp5/c;->setWriteAheadLoggingEnabled(Z)V

    :cond_3
    return-void
.end method

.method public constructor <init>(Landroidx/room/c;Landroidx/room/x;)V
    .locals 9

    .line 1
    invoke-direct {p0}, Landroidx/room/a;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/room/u;->c:Landroidx/room/c;

    .line 3
    iput-object p2, p0, Landroidx/room/u;->d:Landroidx/room/x;

    .line 4
    iget-object v0, p1, Landroidx/room/c;->e:Ljava/util/List;

    if-nez v0, :cond_0

    sget-object v0, Lbi/x;->a:Lbi/x;

    :cond_0
    iput-object v0, p0, Landroidx/room/u;->e:Ljava/util/List;

    const/4 v0, 0x1

    .line 5
    iget-object v1, p1, Landroidx/room/c;->g:Landroidx/room/w$d;

    iget-object v4, p1, Landroidx/room/c;->b:Ljava/lang/String;

    iget-object v2, p1, Landroidx/room/c;->t:Lo5/b;

    if-nez v2, :cond_2

    .line 6
    iget-object v8, p1, Landroidx/room/c;->c:Lp5/c$c;

    if-eqz v8, :cond_1

    .line 7
    iget-object v3, p1, Landroidx/room/c;->a:Landroid/content/Context;

    const-string p1, "context"

    invoke-static {v3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    new-instance v5, Landroidx/room/u$b;

    invoke-virtual {p2}, Landroidx/room/x;->getVersion()I

    move-result p1

    invoke-direct {v5, p0, p1}, Landroidx/room/u$b;-><init>(Landroidx/room/u;I)V

    .line 9
    new-instance v2, Lp5/c$b;

    const/4 v7, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v2 .. v7}, Lp5/c$b;-><init>(Landroid/content/Context;Ljava/lang/String;Lp5/c$a;ZZ)V

    .line 10
    new-instance p1, Lg5/b;

    .line 11
    new-instance p2, LDg/a;

    invoke-interface {v8, v2}, Lp5/c$c;->a(Lp5/c$b;)Lp5/c;

    move-result-object v2

    invoke-direct {p2, v2}, LDg/a;-><init>(Lp5/c;)V

    .line 12
    invoke-direct {p1, p2}, Lg5/b;-><init>(LDg/a;)V

    .line 13
    iput-object p1, p0, Landroidx/room/u;->f:Lf5/b;

    goto/16 :goto_3

    .line 14
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "SQLiteManager was constructed with both null driver and open helper factory!"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    if-nez v4, :cond_3

    .line 15
    new-instance p1, Landroidx/room/a$a;

    invoke-direct {p1, p0, v2}, Landroidx/room/a$a;-><init>(Landroidx/room/u;Lo5/b;)V

    .line 16
    new-instance p2, Lf5/d;

    invoke-direct {p2, p1}, Lf5/d;-><init>(Landroidx/room/a$a;)V

    goto :goto_2

    .line 17
    :cond_3
    new-instance p1, Landroidx/room/a$a;

    invoke-direct {p1, p0, v2}, Landroidx/room/a$a;-><init>(Landroidx/room/u;Lo5/b;)V

    .line 18
    const-string p2, "<this>"

    invoke-static {v1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    sget-object p2, Landroidx/room/a$b;->a:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v2, p2, v2

    const/16 v3, 0x27

    const/4 v5, 0x2

    if-eq v2, v0, :cond_5

    if-ne v2, v5, :cond_4

    const/4 v2, 0x4

    goto :goto_0

    .line 20
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Can\'t get max number of reader for journal mode \'"

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_5
    move v2, v0

    .line 22
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v6

    aget p2, p2, v6

    if-eq p2, v0, :cond_7

    if-ne p2, v5, :cond_6

    goto :goto_1

    .line 23
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 24
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Can\'t get max number of writers for journal mode \'"

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 25
    :cond_7
    :goto_1
    new-instance p2, Lf5/d;

    invoke-direct {p2, p1, v4, v2}, Lf5/d;-><init>(Landroidx/room/a$a;Ljava/lang/String;I)V

    .line 26
    :goto_2
    iput-object p2, p0, Landroidx/room/u;->f:Lf5/b;

    .line 27
    :goto_3
    sget-object p1, Landroidx/room/w$d;->WRITE_AHEAD_LOGGING:Landroidx/room/w$d;

    if-ne v1, p1, :cond_8

    goto :goto_4

    :cond_8
    const/4 v0, 0x0

    .line 28
    :goto_4
    invoke-virtual {p0}, Landroidx/room/u;->j()Lp5/c;

    move-result-object p0

    if-eqz p0, :cond_9

    invoke-interface {p0, v0}, Lp5/c;->setWriteAheadLoggingEnabled(Z)V

    :cond_9
    return-void
.end method


# virtual methods
.method public final c()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/room/w$b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Landroidx/room/u;->e:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()Landroidx/room/c;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/u;->c:Landroidx/room/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()Landroidx/room/x;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/u;->d:Landroidx/room/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public final j()Lp5/c;
    .locals 2

    .line 1
    iget-object p0, p0, Landroidx/room/u;->f:Lf5/b;

    .line 2
    .line 3
    instance-of v0, p0, Lg5/b;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    check-cast p0, Lg5/b;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p0, v1

    .line 12
    :goto_0
    if-eqz p0, :cond_1

    .line 13
    .line 14
    iget-object p0, p0, Lg5/b;->a:LDg/a;

    .line 15
    .line 16
    if-eqz p0, :cond_1

    .line 17
    .line 18
    iget-object p0, p0, LDg/a;->a:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Lp5/c;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    return-object v1
.end method
