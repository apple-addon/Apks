.class public final LS0/k0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LY0/e;


# instance fields
.field public final a:LY0/e;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final b:Ljava/util/concurrent/Executor;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final c:LS0/B0$g;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LY0/e;Ljava/util/concurrent/Executor;LS0/B0$g;)V
    .locals 1
    .param p1    # LY0/e;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/Executor;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # LS0/B0$g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "queryCallbackExecutor"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "queryCallback"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LS0/k0;->a:LY0/e;

    .line 20
    .line 21
    iput-object p2, p0, LS0/k0;->b:Ljava/util/concurrent/Executor;

    .line 22
    .line 23
    iput-object p3, p0, LS0/k0;->c:LS0/B0$g;

    .line 24
    .line 25
    return-void
.end method

.method public static final B0(LS0/k0;LY0/h;LS0/n0;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$query"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$queryInterceptorProgram"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LS0/k0;->c:LS0/B0$g;

    .line 17
    .line 18
    invoke-interface {p1}, LY0/h;->e()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p2}, LS0/n0;->c()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-interface {p0, p1, p2}, LS0/B0$g;->a(Ljava/lang/String;Ljava/util/List;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public static synthetic C(LS0/k0;LY0/h;LS0/n0;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LS0/k0;->B0(LS0/k0;LY0/h;LS0/n0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final D(LS0/k0;)V
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LS0/k0;->c:LS0/B0$g;

    .line 7
    .line 8
    const-string v0, "BEGIN EXCLUSIVE TRANSACTION"

    .line 9
    .line 10
    invoke-static {}, Lcc/u;->E()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-interface {p0, v0, v1}, LS0/B0$g;->a(Ljava/lang/String;Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static final H(LS0/k0;)V
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LS0/k0;->c:LS0/B0$g;

    .line 7
    .line 8
    const-string v0, "BEGIN DEFERRED TRANSACTION"

    .line 9
    .line 10
    invoke-static {}, Lcc/u;->E()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-interface {p0, v0, v1}, LS0/B0$g;->a(Ljava/lang/String;Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static final I0(LS0/k0;)V
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LS0/k0;->c:LS0/B0$g;

    .line 7
    .line 8
    const-string v0, "TRANSACTION SUCCESSFUL"

    .line 9
    .line 10
    invoke-static {}, Lcc/u;->E()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-interface {p0, v0, v1}, LS0/B0$g;->a(Ljava/lang/String;Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static final J(LS0/k0;)V
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LS0/k0;->c:LS0/B0$g;

    .line 7
    .line 8
    const-string v0, "BEGIN EXCLUSIVE TRANSACTION"

    .line 9
    .line 10
    invoke-static {}, Lcc/u;->E()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-interface {p0, v0, v1}, LS0/B0$g;->a(Ljava/lang/String;Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static final X(LS0/k0;)V
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LS0/k0;->c:LS0/B0$g;

    .line 7
    .line 8
    const-string v0, "BEGIN DEFERRED TRANSACTION"

    .line 9
    .line 10
    invoke-static {}, Lcc/u;->E()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-interface {p0, v0, v1}, LS0/B0$g;->a(Ljava/lang/String;Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static final a0(LS0/k0;)V
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LS0/k0;->c:LS0/B0$g;

    .line 7
    .line 8
    const-string v0, "END TRANSACTION"

    .line 9
    .line 10
    invoke-static {}, Lcc/u;->E()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-interface {p0, v0, v1}, LS0/B0$g;->a(Ljava/lang/String;Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static synthetic c(LS0/k0;Ljava/lang/String;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LS0/k0;->i0(LS0/k0;Ljava/lang/String;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final d0(LS0/k0;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$sql"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LS0/k0;->c:LS0/B0$g;

    .line 12
    .line 13
    invoke-static {}, Lcc/u;->E()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {p0, p1, v0}, LS0/B0$g;->a(Ljava/lang/String;Ljava/util/List;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static synthetic e(LS0/k0;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LS0/k0;->d0(LS0/k0;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(LS0/k0;)V
    .locals 0

    .line 1
    invoke-static {p0}, LS0/k0;->a0(LS0/k0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(LS0/k0;)V
    .locals 0

    .line 1
    invoke-static {p0}, LS0/k0;->I0(LS0/k0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(LS0/k0;)V
    .locals 0

    .line 1
    invoke-static {p0}, LS0/k0;->D(LS0/k0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final i0(LS0/k0;Ljava/lang/String;Ljava/util/List;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$sql"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$inputArguments"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LS0/k0;->c:LS0/B0$g;

    .line 17
    .line 18
    invoke-interface {p0, p1, p2}, LS0/B0$g;->a(Ljava/lang/String;Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public static synthetic j(LS0/k0;)V
    .locals 0

    .line 1
    invoke-static {p0}, LS0/k0;->H(LS0/k0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(LS0/k0;Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LS0/k0;->t0(LS0/k0;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic m(LS0/k0;)V
    .locals 0

    .line 1
    invoke-static {p0}, LS0/k0;->J(LS0/k0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic p(LS0/k0;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LS0/k0;->p0(LS0/k0;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final p0(LS0/k0;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$query"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LS0/k0;->c:LS0/B0$g;

    .line 12
    .line 13
    invoke-static {}, Lcc/u;->E()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {p0, p1, v0}, LS0/B0$g;->a(Ljava/lang/String;Ljava/util/List;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static synthetic s(LS0/k0;)V
    .locals 0

    .line 1
    invoke-static {p0}, LS0/k0;->X(LS0/k0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final t0(LS0/k0;Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$query"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$bindArgs"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LS0/k0;->c:LS0/B0$g;

    .line 17
    .line 18
    invoke-static {p2}, Lcc/l;->kz([Ljava/lang/Object;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-interface {p0, p1, p2}, LS0/B0$g;->a(Ljava/lang/String;Ljava/util/List;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public static synthetic u(LS0/k0;LY0/h;LS0/n0;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LS0/k0;->y0(LS0/k0;LY0/h;LS0/n0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final y0(LS0/k0;LY0/h;LS0/n0;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$query"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$queryInterceptorProgram"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LS0/k0;->c:LS0/B0$g;

    .line 17
    .line 18
    invoke-interface {p1}, LY0/h;->e()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p2}, LS0/n0;->c()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-interface {p0, p1, p2}, LS0/B0$g;->a(Ljava/lang/String;Ljava/util/List;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public A(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)I
    .locals 1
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
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 7
    .line 8
    invoke-interface {v0, p1, p2, p3}, LY0/e;->A(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public A0(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LY0/e;->A0(I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public C0(LY0/h;)Landroid/database/Cursor;
    .locals 3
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
    new-instance v0, LS0/n0;

    .line 7
    .line 8
    invoke-direct {v0}, LS0/n0;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, v0}, LY0/h;->f(LY0/g;)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, LS0/k0;->b:Ljava/util/concurrent/Executor;

    .line 15
    .line 16
    new-instance v2, LS0/h0;

    .line 17
    .line 18
    invoke-direct {v2, p0, p1, v0}, LS0/h0;-><init>(LS0/k0;LY0/h;LS0/n0;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 25
    .line 26
    invoke-interface {v0, p1}, LY0/e;->C0(LY0/h;)Landroid/database/Cursor;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public F1(Ljava/lang/String;)LY0/j;
    .locals 4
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
    new-instance v0, LS0/t0;

    .line 7
    .line 8
    iget-object v1, p0, LS0/k0;->a:LY0/e;

    .line 9
    .line 10
    invoke-interface {v1, p1}, LY0/e;->F1(Ljava/lang/String;)LY0/j;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v2, p0, LS0/k0;->b:Ljava/util/concurrent/Executor;

    .line 15
    .line 16
    iget-object v3, p0, LS0/k0;->c:LS0/B0$g;

    .line 17
    .line 18
    invoke-direct {v0, v1, p1, v2, v3}, LS0/t0;-><init>(LY0/j;Ljava/lang/String;Ljava/util/concurrent/Executor;LS0/B0$g;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public G()Ljava/util/List;
    .locals 1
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
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0}, LY0/e;->G()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public K()V
    .locals 1
    .annotation build Lf/X;
        api = 0x10
    .end annotation

    .line 1
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0}, LY0/e;->K()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public L(Ljava/lang/String;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "sql"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS0/k0;->b:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    new-instance v1, LS0/c0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, LS0/c0;-><init>(LS0/k0;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 17
    .line 18
    invoke-interface {v0, p1}, LY0/e;->L(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public M2(Landroid/database/sqlite/SQLiteTransactionListener;)V
    .locals 2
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
    iget-object v0, p0, LS0/k0;->b:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    new-instance v1, LS0/Z;

    .line 9
    .line 10
    invoke-direct {v1, p0}, LS0/Z;-><init>(LS0/k0;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 17
    .line 18
    invoke-interface {v0, p1}, LY0/e;->M2(Landroid/database/sqlite/SQLiteTransactionListener;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public N2()Z
    .locals 1

    .line 1
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0}, LY0/e;->N2()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public O0(LY0/h;Landroid/os/CancellationSignal;)Landroid/database/Cursor;
    .locals 2
    .param p1    # LY0/h;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Landroid/os/CancellationSignal;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string p2, "query"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p2, LS0/n0;

    .line 7
    .line 8
    invoke-direct {p2}, LS0/n0;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, p2}, LY0/h;->f(LY0/g;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LS0/k0;->b:Ljava/util/concurrent/Executor;

    .line 15
    .line 16
    new-instance v1, LS0/j0;

    .line 17
    .line 18
    invoke-direct {v1, p0, p1, p2}, LS0/j0;-><init>(LS0/k0;LY0/h;LS0/n0;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    iget-object p2, p0, LS0/k0;->a:LY0/e;

    .line 25
    .line 26
    invoke-interface {p2, p1}, LY0/e;->C0(LY0/h;)Landroid/database/Cursor;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public P()Z
    .locals 1

    .line 1
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0}, LY0/e;->P()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public U2()Z
    .locals 1
    .annotation build Lf/X;
        api = 0x10
    .end annotation

    .line 1
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0}, LY0/e;->U2()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public V2(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LY0/e;->V2(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public X2(J)V
    .locals 1

    .line 1
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LY0/e;->X2(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Y1(Z)V
    .locals 1
    .annotation build Lf/X;
        api = 0x10
    .end annotation

    .line 1
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LY0/e;->Y1(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b1(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # [Ljava/lang/Object;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "ArrayReturn"
            }
        .end annotation

        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    const-string v0, "sql"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 7
    .line 8
    invoke-interface {v0, p1, p2}, LY0/e;->b1(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public beginTransaction()V
    .locals 2

    .line 1
    iget-object v0, p0, LS0/k0;->b:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    new-instance v1, LS0/d0;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LS0/d0;-><init>(LS0/k0;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 12
    .line 13
    invoke-interface {v0}, LY0/e;->beginTransaction()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/io/Closeable;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e2()J
    .locals 2

    .line 1
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0}, LY0/e;->e2()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public endTransaction()V
    .locals 2

    .line 1
    iget-object v0, p0, LS0/k0;->b:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    new-instance v1, LS0/Y;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LS0/Y;-><init>(LS0/k0;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 12
    .line 13
    invoke-interface {v0}, LY0/e;->endTransaction()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public f0()Z
    .locals 1

    .line 1
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0}, LY0/e;->f0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public f2(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I
    .locals 7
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
    iget-object v1, p0, LS0/k0;->a:LY0/e;

    .line 12
    .line 13
    move-object v2, p1

    .line 14
    move v3, p2

    .line 15
    move-object v4, p3

    .line 16
    move-object v5, p4

    .line 17
    move-object v6, p5

    .line 18
    invoke-interface/range {v1 .. v6}, LY0/e;->f2(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1
.end method

.method public getPageSize()J
    .locals 2

    .line 1
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0}, LY0/e;->getPageSize()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getPath()Ljava/lang/String;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0}, LY0/e;->getPath()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getVersion()I
    .locals 1

    .line 1
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0}, LY0/e;->getVersion()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isOpen()Z
    .locals 1

    .line 1
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0}, LY0/e;->isOpen()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isReadOnly()Z
    .locals 1

    .line 1
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0}, LY0/e;->isReadOnly()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public j0(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 3
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # [Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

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
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-static {p2}, Lcc/u;->k(Ljava/lang/Object;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-interface {v0, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 21
    .line 22
    .line 23
    iget-object p2, p0, LS0/k0;->b:Ljava/util/concurrent/Executor;

    .line 24
    .line 25
    new-instance v1, LS0/g0;

    .line 26
    .line 27
    invoke-direct {v1, p0, p1, v0}, LS0/g0;-><init>(LS0/k0;Ljava/lang/String;Ljava/util/List;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p2, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 31
    .line 32
    .line 33
    iget-object p2, p0, LS0/k0;->a:LY0/e;

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    new-array v1, v1, [Ljava/util/List;

    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    aput-object v0, v1, v2

    .line 40
    .line 41
    invoke-interface {p2, p1, v1}, LY0/e;->j0(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public k0()V
    .locals 2

    .line 1
    iget-object v0, p0, LS0/k0;->b:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    new-instance v1, LS0/f0;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LS0/f0;-><init>(LS0/k0;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 12
    .line 13
    invoke-interface {v0}, LY0/e;->k0()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public m0(J)J
    .locals 1

    .line 1
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LY0/e;->m0(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public m2()Z
    .locals 1

    .line 1
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0}, LY0/e;->m2()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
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
    iget-object v0, p0, LS0/k0;->b:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    new-instance v1, LS0/a0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, LS0/a0;-><init>(LS0/k0;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 17
    .line 18
    invoke-interface {v0, p1}, LY0/e;->n2(Ljava/lang/String;)Landroid/database/Cursor;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public p2(Ljava/lang/String;ILandroid/content/ContentValues;)J
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Landroid/content/ContentValues;
        .annotation build Lorg/jetbrains/annotations/NotNull;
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
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 12
    .line 13
    invoke-interface {v0, p1, p2, p3}, LY0/e;->p2(Ljava/lang/String;ILandroid/content/ContentValues;)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    return-wide p1
.end method

.method public r1(J)Z
    .locals 1

    .line 1
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LY0/e;->r1(J)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public setLocale(Ljava/util/Locale;)V
    .locals 1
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
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 7
    .line 8
    invoke-interface {v0, p1}, LY0/e;->setLocale(Ljava/util/Locale;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setTransactionSuccessful()V
    .locals 2

    .line 1
    iget-object v0, p0, LS0/k0;->b:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    new-instance v1, LS0/e0;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LS0/e0;-><init>(LS0/k0;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 12
    .line 13
    invoke-interface {v0}, LY0/e;->setTransactionSuccessful()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public t1(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;
    .locals 2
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
    iget-object v0, p0, LS0/k0;->b:Ljava/util/concurrent/Executor;

    .line 12
    .line 13
    new-instance v1, LS0/b0;

    .line 14
    .line 15
    invoke-direct {v1, p0, p1, p2}, LS0/b0;-><init>(LS0/k0;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 22
    .line 23
    invoke-interface {v0, p1, p2}, LY0/e;->t1(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public v0(Landroid/database/sqlite/SQLiteTransactionListener;)V
    .locals 2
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
    iget-object v0, p0, LS0/k0;->b:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    new-instance v1, LS0/i0;

    .line 9
    .line 10
    invoke-direct {v1, p0}, LS0/i0;-><init>(LS0/k0;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 17
    .line 18
    invoke-interface {v0, p1}, LY0/e;->v0(Landroid/database/sqlite/SQLiteTransactionListener;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public w0()Z
    .locals 1

    .line 1
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0}, LY0/e;->w0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public w1(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LY0/e;->w1(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public x0()Z
    .locals 1

    .line 1
    iget-object v0, p0, LS0/k0;->a:LY0/e;

    .line 2
    .line 3
    invoke-interface {v0}, LY0/e;->x0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
