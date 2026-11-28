.class public final LS0/e$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LY0/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS0/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:LS0/d;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LS0/d;)V
    .locals 1
    .param p1    # LS0/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "autoCloser"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LS0/e$a;->a:LS0/d;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public A(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)I
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p3    # [Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    const-string v0, "table"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 7
    .line 8
    new-instance v1, LS0/e$a$b;

    .line 9
    .line 10
    invoke-direct {v1, p1, p2, p3}, LS0/e$a$b;-><init>(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Ljava/lang/Number;

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    return p1
.end method

.method public A0(I)Z
    .locals 2

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    new-instance v1, LS0/e$a$l;

    .line 4
    .line 5
    invoke-direct {v1, p1}, LS0/e$a$l;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Ljava/lang/Boolean;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public C0(LY0/h;)Landroid/database/Cursor;
    .locals 2
    .param p1    # LY0/h;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "query"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 7
    .line 8
    invoke-virtual {v0}, LS0/d;->n()LY0/e;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, LY0/e;->C0(LY0/h;)Landroid/database/Cursor;

    .line 13
    .line 14
    .line 15
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    new-instance v0, LS0/e$c;

    .line 17
    .line 18
    iget-object v1, p0, LS0/e$a;->a:LS0/d;

    .line 19
    .line 20
    invoke-direct {v0, p1, v1}, LS0/e$c;-><init>(Landroid/database/Cursor;LS0/d;)V

    .line 21
    .line 22
    .line 23
    return-object v0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 26
    .line 27
    invoke-virtual {v0}, LS0/d;->e()V

    .line 28
    .line 29
    .line 30
    throw p1
.end method

.method public F1(Ljava/lang/String;)LY0/j;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "sql"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LS0/e$b;

    .line 7
    .line 8
    iget-object v1, p0, LS0/e$a;->a:LS0/d;

    .line 9
    .line 10
    invoke-direct {v0, p1, v1}, LS0/e$b;-><init>(Ljava/lang/String;LS0/d;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public G()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    sget-object v1, LS0/e$a$a;->a:LS0/e$a$a;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/util/List;

    .line 10
    .line 11
    return-object v0
.end method

.method public K()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Enable/disable write ahead logging on the OpenHelper instead of on the database directly."

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public L(Ljava/lang/String;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/database/SQLException;
        }
    .end annotation

    .line 1
    const-string v0, "sql"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 7
    .line 8
    new-instance v1, LS0/e$a$c;

    .line 9
    .line 10
    invoke-direct {v1, p1}, LS0/e$a$c;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public M2(Landroid/database/sqlite/SQLiteTransactionListener;)V
    .locals 1
    .param p1    # Landroid/database/sqlite/SQLiteTransactionListener;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "transactionListener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 7
    .line 8
    invoke-virtual {v0}, LS0/d;->n()LY0/e;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :try_start_0
    invoke-interface {v0, p1}, LY0/e;->M2(Landroid/database/sqlite/SQLiteTransactionListener;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 18
    .line 19
    invoke-virtual {v0}, LS0/d;->e()V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public N2()Z
    .locals 2

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LS0/d;->h()LY0/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 12
    .line 13
    sget-object v1, LS0/e$a$e;->j:LS0/e$a$e;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/lang/Boolean;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    :goto_0
    return v0
.end method

.method public O0(LY0/h;Landroid/os/CancellationSignal;)Landroid/database/Cursor;
    .locals 1
    .param p1    # LY0/h;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Landroid/os/CancellationSignal;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lf/X;
        api = 0x18
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "query"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 7
    .line 8
    invoke-virtual {v0}, LS0/d;->n()LY0/e;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1, p2}, LY0/e;->O0(LY0/h;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 13
    .line 14
    .line 15
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    new-instance p2, LS0/e$c;

    .line 17
    .line 18
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 19
    .line 20
    invoke-direct {p2, p1, v0}, LS0/e$c;-><init>(Landroid/database/Cursor;LS0/d;)V

    .line 21
    .line 22
    .line 23
    return-object p2

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    iget-object p2, p0, LS0/e$a;->a:LS0/d;

    .line 26
    .line 27
    invoke-virtual {p2}, LS0/d;->e()V

    .line 28
    .line 29
    .line 30
    throw p1
.end method

.method public P()Z
    .locals 2

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    sget-object v1, LS0/e$a$g;->a:LS0/e$a$g;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public U2()Z
    .locals 2
    .annotation build Lf/X;
        api = 0x10
    .end annotation

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    sget-object v1, LS0/e$a$j;->a:LS0/e$a$j;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public V2(I)V
    .locals 2

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    new-instance v1, LS0/e$a$s;

    .line 4
    .line 5
    invoke-direct {v1, p1}, LS0/e$a$s;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public X2(J)V
    .locals 2

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    new-instance v1, LS0/e$a$n;

    .line 4
    .line 5
    invoke-direct {v1, p1, p2}, LS0/e$a$n;-><init>(J)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public Y1(Z)V
    .locals 2
    .annotation build Lf/X;
        api = 0x10
    .end annotation

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    new-instance v1, LS0/e$a$q;

    .line 4
    .line 5
    invoke-direct {v1, p1}, LS0/e$a$q;-><init>(Z)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public synthetic b1(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LY0/d;->a(LY0/e;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public beginTransaction()V
    .locals 2

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LS0/d;->n()LY0/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    invoke-interface {v0}, LY0/e;->beginTransaction()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    iget-object v1, p0, LS0/e$a;->a:LS0/d;

    .line 13
    .line 14
    invoke-virtual {v1}, LS0/d;->e()V

    .line 15
    .line 16
    .line 17
    throw v0
.end method

.method public final c()V
    .locals 2

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    sget-object v1, LS0/e$a$p;->a:LS0/e$a$p;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LS0/d;->d()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e2()J
    .locals 2

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    sget-object v1, LS0/e$a$k;->i:LS0/e$a$k;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    return-wide v0
.end method

.method public endTransaction()V
    .locals 2

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LS0/d;->h()LY0/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    :try_start_0
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 10
    .line 11
    invoke-virtual {v0}, LS0/d;->h()LY0/e;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lzc/L;->m(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0}, LY0/e;->endTransaction()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 22
    .line 23
    invoke-virtual {v0}, LS0/d;->e()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    iget-object v1, p0, LS0/e$a;->a:LS0/d;

    .line 29
    .line 30
    invoke-virtual {v1}, LS0/d;->e()V

    .line 31
    .line 32
    .line 33
    throw v0

    .line 34
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 35
    .line 36
    const-string v1, "End transaction called but delegateDb is null"

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw v0
.end method

.method public f0()Z
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Enable/disable write ahead logging on the OpenHelper instead of on the database directly."

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public f2(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I
    .locals 8
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Landroid/content/ContentValues;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # [Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    const-string v0, "table"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "values"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 12
    .line 13
    new-instance v7, LS0/e$a$u;

    .line 14
    .line 15
    move-object v1, v7

    .line 16
    move-object v2, p1

    .line 17
    move v3, p2

    .line 18
    move-object v4, p3

    .line 19
    move-object v5, p4

    .line 20
    move-object v6, p5

    .line 21
    invoke-direct/range {v1 .. v6}, LS0/e$a$u;-><init>(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v7}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Ljava/lang/Number;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    return p1
.end method

.method public getPageSize()J
    .locals 2

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    sget-object v1, LS0/e$a$m;->i:LS0/e$a$m;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    return-wide v0
.end method

.method public getPath()Ljava/lang/String;
    .locals 2
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    sget-object v1, LS0/e$a$o;->a:LS0/e$a$o;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/String;

    .line 10
    .line 11
    return-object v0
.end method

.method public getVersion()I
    .locals 2

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    sget-object v1, LS0/e$a$v;->i:LS0/e$a$v;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public isOpen()Z
    .locals 1

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LS0/d;->h()LY0/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_0
    invoke-interface {v0}, LY0/e;->isOpen()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public isReadOnly()Z
    .locals 2

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    sget-object v1, LS0/e$a$i;->a:LS0/e$a$i;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public j0(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # [Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/database/SQLException;
        }
    .end annotation

    .line 1
    const-string v0, "sql"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "bindArgs"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 12
    .line 13
    new-instance v1, LS0/e$a$d;

    .line 14
    .line 15
    invoke-direct {v1, p1, p2}, LS0/e$a$d;-><init>(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public k0()V
    .locals 2

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LS0/d;->n()LY0/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    invoke-interface {v0}, LY0/e;->k0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    iget-object v1, p0, LS0/e$a;->a:LS0/d;

    .line 13
    .line 14
    invoke-virtual {v1}, LS0/d;->e()V

    .line 15
    .line 16
    .line 17
    throw v0
.end method

.method public m0(J)J
    .locals 2

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    new-instance v1, LS0/e$a$t;

    .line 4
    .line 5
    invoke-direct {v1, p1, p2}, LS0/e$a$t;-><init>(J)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 15
    .line 16
    .line 17
    move-result-wide p1

    .line 18
    return-wide p1
.end method

.method public m2()Z
    .locals 2

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    sget-object v1, LS0/e$a$x;->j:LS0/e$a$x;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public n2(Ljava/lang/String;)Landroid/database/Cursor;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "query"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 7
    .line 8
    invoke-virtual {v0}, LS0/d;->n()LY0/e;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, LY0/e;->n2(Ljava/lang/String;)Landroid/database/Cursor;

    .line 13
    .line 14
    .line 15
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    new-instance v0, LS0/e$c;

    .line 17
    .line 18
    iget-object v1, p0, LS0/e$a;->a:LS0/d;

    .line 19
    .line 20
    invoke-direct {v0, p1, v1}, LS0/e$c;-><init>(Landroid/database/Cursor;LS0/d;)V

    .line 21
    .line 22
    .line 23
    return-object v0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 26
    .line 27
    invoke-virtual {v0}, LS0/d;->e()V

    .line 28
    .line 29
    .line 30
    throw p1
.end method

.method public p2(Ljava/lang/String;ILandroid/content/ContentValues;)J
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Landroid/content/ContentValues;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/database/SQLException;
        }
    .end annotation

    .line 1
    const-string v0, "table"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "values"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 12
    .line 13
    new-instance v1, LS0/e$a$f;

    .line 14
    .line 15
    invoke-direct {v1, p1, p2, p3}, LS0/e$a$f;-><init>(Ljava/lang/String;ILandroid/content/ContentValues;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Ljava/lang/Number;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 25
    .line 26
    .line 27
    move-result-wide p1

    .line 28
    return-wide p1
.end method

.method public r1(J)Z
    .locals 0

    .line 1
    iget-object p1, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    sget-object p2, LS0/e$a$y;->j:LS0/e$a$y;

    .line 4
    .line 5
    invoke-virtual {p1, p2}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public setLocale(Ljava/util/Locale;)V
    .locals 2
    .param p1    # Ljava/util/Locale;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "locale"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 7
    .line 8
    new-instance v1, LS0/e$a$r;

    .line 9
    .line 10
    invoke-direct {v1, p1}, LS0/e$a$r;-><init>(Ljava/util/Locale;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setTransactionSuccessful()V
    .locals 2

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LS0/d;->h()LY0/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0}, LY0/e;->setTransactionSuccessful()V

    .line 10
    .line 11
    .line 12
    sget-object v0, Lac/T0;->a:Lac/T0;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    if-eqz v0, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string v1, "setTransactionSuccessful called but delegateDb is null"

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw v0
.end method

.method public t1(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # [Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "query"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "bindArgs"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :try_start_0
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 12
    .line 13
    invoke-virtual {v0}, LS0/d;->n()LY0/e;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0, p1, p2}, LY0/e;->t1(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;

    .line 18
    .line 19
    .line 20
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    new-instance p2, LS0/e$c;

    .line 22
    .line 23
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 24
    .line 25
    invoke-direct {p2, p1, v0}, LS0/e$c;-><init>(Landroid/database/Cursor;LS0/d;)V

    .line 26
    .line 27
    .line 28
    return-object p2

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    iget-object p2, p0, LS0/e$a;->a:LS0/d;

    .line 31
    .line 32
    invoke-virtual {p2}, LS0/d;->e()V

    .line 33
    .line 34
    .line 35
    throw p1
.end method

.method public v0(Landroid/database/sqlite/SQLiteTransactionListener;)V
    .locals 1
    .param p1    # Landroid/database/sqlite/SQLiteTransactionListener;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "transactionListener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 7
    .line 8
    invoke-virtual {v0}, LS0/d;->n()LY0/e;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :try_start_0
    invoke-interface {v0, p1}, LY0/e;->v0(Landroid/database/sqlite/SQLiteTransactionListener;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 18
    .line 19
    invoke-virtual {v0}, LS0/d;->e()V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public synthetic w0()Z
    .locals 1

    .line 1
    invoke-static {p0}, LY0/d;->b(LY0/e;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public w1(I)V
    .locals 2

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    new-instance v1, LS0/e$a$w;

    .line 4
    .line 5
    invoke-direct {v1, p1}, LS0/e$a$w;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public x0()Z
    .locals 2

    .line 1
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LS0/d;->h()LY0/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, LS0/e$a;->a:LS0/d;

    .line 12
    .line 13
    sget-object v1, LS0/e$a$h;->i:LS0/e$a$h;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, LS0/d;->g(Lyc/l;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/lang/Boolean;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    :goto_0
    return v0
.end method
