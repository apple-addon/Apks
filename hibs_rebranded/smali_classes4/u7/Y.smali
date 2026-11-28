.class public Lu7/Y;
.super Lu7/M;
.source "SourceFile"

# interfaces
.implements Lu7/u;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lu7/Y$b;,
        Lu7/Y$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lu7/M;",
        "Lu7/u<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public f:Lr7/n;

.field public g:Ljava/lang/Exception;

.field public h:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public i:Z

.field public j:Lu7/Y$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lu7/Y$a<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lu7/M;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Exception;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Lu7/M;-><init>()V

    .line 5
    invoke-virtual {p0, p1}, Lu7/Y;->O(Ljava/lang/Exception;)Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Lu7/M;-><init>()V

    .line 3
    invoke-virtual {p0, p1}, Lu7/Y;->R(Ljava/lang/Object;)Z

    return-void
.end method

.method public constructor <init>(Lu7/B;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu7/B<",
            "TT;>;)V"
        }
    .end annotation

    .line 6
    invoke-direct {p0}, Lu7/M;-><init>()V

    .line 7
    invoke-virtual {p0, p1}, Lu7/Y;->M(Lu7/B;)Lu7/B;

    return-void
.end method

.method public static synthetic A(Lu7/w;Ljava/lang/Exception;)Lu7/B;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-interface {p0, p1}, Lu7/w;->a(Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    new-instance p0, Lu7/Y;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    invoke-direct {p0, p1}, Lu7/Y;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public static synthetic B(Lu7/x;Ljava/lang/Exception;)Lu7/B;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, Lu7/Y;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lu7/x;->a(Ljava/lang/Exception;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0}, Lu7/Y;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public static synthetic C(Lu7/Y;Lu7/y;Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)V
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p2, p3, p4}, Lu7/Y;->Q(Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)Z

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    :try_start_0
    invoke-interface {p1, p2}, Lu7/y;->a(Ljava/lang/Exception;)Lu7/B;

    .line 8
    .line 9
    .line 10
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    invoke-virtual {p0, p1, p4}, Lu7/Y;->N(Lu7/B;Lu7/Y$b;)Lu7/B;

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :catch_0
    move-exception p1

    .line 16
    const/4 p2, 0x0

    .line 17
    invoke-virtual {p0, p1, p2, p4}, Lu7/Y;->Q(Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static synthetic D(Lu7/C;Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)V
    .locals 0

    .line 1
    invoke-interface {p0, p1, p2}, Lu7/C;->c(Ljava/lang/Exception;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G(Lu7/Z;Lu7/Y;Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)V
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-interface {p0, p3}, Lu7/Z;->a(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catch_0
    move-exception p2

    .line 8
    :cond_0
    :goto_0
    invoke-virtual {p1, p2, p3, p4}, Lu7/Y;->Q(Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic H(Lu7/Y;Lu7/b0;Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0, p2, v0, p4}, Lu7/Y;->Q(Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)Z

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_0
    invoke-interface {p1, p3}, Lu7/b0;->then(Ljava/lang/Object;)Lu7/B;

    .line 9
    .line 10
    .line 11
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    invoke-virtual {p0, p1, p4}, Lu7/Y;->N(Lu7/B;Lu7/Y$b;)Lu7/B;

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catch_0
    move-exception p1

    .line 17
    invoke-virtual {p0, p1, v0, p4}, Lu7/Y;->Q(Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static synthetic I(Lu7/a0;Ljava/lang/Object;)Lu7/B;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, Lu7/Y;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lu7/a0;->then(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0}, Lu7/Y;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public static synthetic i(Lu7/Y;Lu7/Y;Ljava/lang/Exception;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lu7/Y;->F(Lu7/Y;Ljava/lang/Exception;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic j(Lu7/x;Ljava/lang/Exception;)Lu7/B;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lu7/Y;->B(Lu7/x;Ljava/lang/Exception;)Lu7/B;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Lu7/Y;Lu7/y;Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lu7/Y;->C(Lu7/Y;Lu7/y;Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Lu7/a0;Ljava/lang/Object;)Lu7/B;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lu7/Y;->I(Lu7/a0;Ljava/lang/Object;)Lu7/B;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic m(Lu7/Y;Lu7/Y;Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lu7/Y;->E(Lu7/Y;Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic n(Lu7/Y;Lu7/b0;Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lu7/Y;->H(Lu7/Y;Lu7/b0;Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic o(Lu7/C;Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lu7/Y;->D(Lu7/C;Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic p(Lu7/w;Ljava/lang/Exception;)Lu7/B;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lu7/Y;->A(Lu7/w;Ljava/lang/Exception;)Lu7/B;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic q(Lu7/v;Lu7/Y;Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lu7/Y;->z(Lu7/v;Lu7/Y;Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic r(Lu7/Z;Lu7/Y;Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lu7/Y;->G(Lu7/Z;Lu7/Y;Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z(Lu7/v;Lu7/Y;Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)V
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-interface {p0, p2, p3}, Lu7/v;->a(Ljava/lang/Exception;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catch_0
    move-exception p2

    .line 8
    :cond_0
    :goto_0
    invoke-virtual {p1, p2, p3, p4}, Lu7/Y;->Q(Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public A1(Lu7/b0;)Lu7/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lu7/b0<",
            "TR;TT;>;)",
            "Lu7/B<",
            "TR;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lu7/Y;

    .line 2
    .line 3
    invoke-direct {v0}, Lu7/Y;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lu7/Y;->b(Lu7/a;)Z

    .line 7
    .line 8
    .line 9
    new-instance v1, Lu7/N;

    .line 10
    .line 11
    invoke-direct {v1, v0, p1}, Lu7/N;-><init>(Lu7/Y;Lu7/b0;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    invoke-virtual {p0, p1, v1}, Lu7/Y;->L(Lu7/Y$b;Lu7/Y$a;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public final synthetic E(Lu7/Y;Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2, p3, p4}, Lu7/Y;->Q(Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    new-instance p2, Ljava/util/concurrent/CancellationException;

    .line 10
    .line 11
    invoke-direct {p2}, Ljava/util/concurrent/CancellationException;-><init>()V

    .line 12
    .line 13
    .line 14
    :goto_0
    invoke-virtual {p1, p2, p3, p4}, Lu7/Y;->Q(Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final synthetic F(Lu7/Y;Ljava/lang/Exception;Ljava/lang/Object;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p2, p3, v0}, Lu7/Y;->Q(Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)Z

    .line 3
    .line 4
    .line 5
    move-result p2

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    new-instance v0, Ljava/util/concurrent/CancellationException;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/concurrent/CancellationException;-><init>()V

    .line 12
    .line 13
    .line 14
    :goto_0
    invoke-virtual {p1, v0}, Lu7/Y;->O(Ljava/lang/Exception;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public G1(Lu7/a0;)Lu7/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lu7/a0<",
            "TR;TT;>;)",
            "Lu7/B<",
            "TR;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lu7/W;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lu7/W;-><init>(Lu7/a0;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lu7/Y;->A1(Lu7/b0;)Lu7/B;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public I1(Lu7/w;)Lu7/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu7/w;",
            ")",
            "Lu7/B<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lu7/O;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lu7/O;-><init>(Lu7/w;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lu7/Y;->c1(Lu7/y;)Lu7/B;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public J()V
    .locals 1

    .line 1
    iget-object v0, p0, Lu7/Y;->f:Lr7/n;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lr7/n;->b()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lu7/Y;->f:Lr7/n;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public K()Lu7/Y;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lu7/Y<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lu7/M;->g()Lu7/a;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lu7/Y;->h:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object v0, p0, Lu7/Y;->g:Ljava/lang/Exception;

    .line 8
    .line 9
    iput-object v0, p0, Lu7/Y;->f:Lr7/n;

    .line 10
    .line 11
    iput-object v0, p0, Lu7/Y;->j:Lu7/Y$a;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-boolean v0, p0, Lu7/Y;->i:Z

    .line 15
    .line 16
    return-object p0
.end method

.method public L(Lu7/Y$b;Lu7/Y$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu7/Y$b;",
            "Lu7/Y$a<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p2, p0, Lu7/Y;->j:Lu7/Y$a;

    .line 3
    .line 4
    invoke-virtual {p0}, Lu7/M;->isDone()Z

    .line 5
    .line 6
    .line 7
    move-result p2

    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lu7/M;->isCancelled()Z

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    if-nez p2, :cond_0

    .line 15
    .line 16
    monitor-exit p0

    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0}, Lu7/Y;->y()Lu7/Y$a;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    invoke-virtual {p0, p1, p2}, Lu7/Y;->x(Lu7/Y$b;Lu7/Y$a;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 30
    throw p1
.end method

.method public M(Lu7/B;)Lu7/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu7/B<",
            "TT;>;)",
            "Lu7/B<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lu7/Y;->N(Lu7/B;Lu7/Y$b;)Lu7/B;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final N(Lu7/B;Lu7/Y$b;)Lu7/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu7/B<",
            "TT;>;",
            "Lu7/Y$b;",
            ")",
            "Lu7/B<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lu7/Y;->b(Lu7/a;)Z

    .line 2
    .line 3
    .line 4
    new-instance v0, Lu7/Y;

    .line 5
    .line 6
    invoke-direct {v0}, Lu7/Y;-><init>()V

    .line 7
    .line 8
    .line 9
    instance-of v1, p1, Lu7/Y;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast p1, Lu7/Y;

    .line 14
    .line 15
    new-instance v1, Lu7/S;

    .line 16
    .line 17
    invoke-direct {v1, p0, v0}, Lu7/S;-><init>(Lu7/Y;Lu7/Y;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p2, v1}, Lu7/Y;->L(Lu7/Y$b;Lu7/Y$a;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p2, Lu7/T;

    .line 25
    .line 26
    invoke-direct {p2, p0, v0}, Lu7/T;-><init>(Lu7/Y;Lu7/Y;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p1, p2}, Lu7/B;->N0(Lu7/C;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    return-object v0
.end method

.method public N0(Lu7/C;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu7/C<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0, v0, v0}, Lu7/Y;->L(Lu7/Y$b;Lu7/Y$a;)V

    .line 5
    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance v1, Lu7/Q;

    .line 9
    .line 10
    invoke-direct {v1, p1}, Lu7/Q;-><init>(Lu7/C;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0, v1}, Lu7/Y;->L(Lu7/Y$b;Lu7/Y$a;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-void
.end method

.method public O(Ljava/lang/Exception;)Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, Lu7/Y;->Q(Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)Z

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public P(Ljava/lang/Exception;Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Exception;",
            "TT;)Z"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lu7/Y;->Q(Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)Z

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public P2()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lu7/Y;->h:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public final Q(Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Exception;",
            "TT;",
            "Lu7/Y$b;",
            ")Z"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-super {p0}, Lu7/M;->h()Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    monitor-exit p0

    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iput-object p2, p0, Lu7/Y;->h:Ljava/lang/Object;

    .line 14
    .line 15
    iput-object p1, p0, Lu7/Y;->g:Ljava/lang/Exception;

    .line 16
    .line 17
    invoke-virtual {p0}, Lu7/Y;->J()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lu7/Y;->y()Lu7/Y$a;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    invoke-virtual {p0, p3, p1}, Lu7/Y;->x(Lu7/Y$b;Lu7/Y$a;)V

    .line 26
    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    return p1

    .line 30
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    throw p1
.end method

.method public R(Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1, v0}, Lu7/Y;->Q(Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)Z

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public S(Ljava/lang/Exception;)Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, Lu7/Y;->Q(Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)Z

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public T(Lu7/B;)Lu7/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu7/B<",
            "TT;>;)",
            "Lu7/B<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lu7/Y;->N(Lu7/B;Lu7/Y$b;)Lu7/B;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public U(Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1, v0}, Lu7/Y;->Q(Ljava/lang/Exception;Ljava/lang/Object;Lu7/Y$b;)Z

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public V1(Lu7/x;)Lu7/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu7/x<",
            "TT;>;)",
            "Lu7/B<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lu7/X;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lu7/X;-><init>(Lu7/x;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lu7/Y;->c1(Lu7/y;)Lu7/B;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public X()Ljava/lang/Exception;
    .locals 1

    .line 1
    iget-object v0, p0, Lu7/Y;->g:Ljava/lang/Exception;

    .line 2
    .line 3
    return-object v0
.end method

.method public b(Lu7/a;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lu7/M;->b(Lu7/a;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public c1(Lu7/y;)Lu7/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu7/y<",
            "TT;>;)",
            "Lu7/B<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lu7/Y;

    .line 2
    .line 3
    invoke-direct {v0}, Lu7/Y;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lu7/Y;->b(Lu7/a;)Z

    .line 7
    .line 8
    .line 9
    new-instance v1, Lu7/U;

    .line 10
    .line 11
    invoke-direct {v1, v0, p1}, Lu7/U;-><init>(Lu7/Y;Lu7/y;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    invoke-virtual {p0, p1, v1}, Lu7/Y;->L(Lu7/Y$b;Lu7/Y$a;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public cancel()Z
    .locals 1

    .line 2
    iget-boolean v0, p0, Lu7/Y;->i:Z

    invoke-virtual {p0, v0}, Lu7/Y;->s(Z)Z

    move-result v0

    return v0
.end method

.method public cancel(Z)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lu7/Y;->cancel()Z

    move-result p1

    return p1
.end method

.method public bridge synthetic g()Lu7/a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lu7/Y;->K()Lu7/Y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public get()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/util/concurrent/ExecutionException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lu7/M;->isCancelled()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lu7/M;->isDone()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {p0}, Lu7/Y;->u()Lr7/n;

    move-result-object v0

    .line 4
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    invoke-virtual {v0}, Lr7/n;->a()V

    .line 6
    invoke-virtual {p0}, Lu7/Y;->w()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :catchall_0
    move-exception v0

    goto :goto_1

    .line 7
    :cond_1
    :goto_0
    :try_start_1
    invoke-virtual {p0}, Lu7/Y;->w()Ljava/lang/Object;

    move-result-object v0

    monitor-exit p0

    return-object v0

    .line 8
    :goto_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/util/concurrent/ExecutionException;,
            Ljava/util/concurrent/TimeoutException;
        }
    .end annotation

    .line 9
    monitor-enter p0

    .line 10
    :try_start_0
    invoke-virtual {p0}, Lu7/M;->isCancelled()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p0}, Lu7/M;->isDone()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p0}, Lu7/Y;->u()Lr7/n;

    move-result-object v0

    .line 12
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    invoke-virtual {v0, p1, p2, p3}, Lr7/n;->c(JLjava/util/concurrent/TimeUnit;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 14
    invoke-virtual {p0}, Lu7/Y;->w()Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 15
    :cond_1
    new-instance p1, Ljava/util/concurrent/TimeoutException;

    invoke-direct {p1}, Ljava/util/concurrent/TimeoutException;-><init>()V

    throw p1

    :catchall_0
    move-exception p1

    goto :goto_1

    .line 16
    :cond_2
    :goto_0
    :try_start_1
    invoke-virtual {p0}, Lu7/Y;->w()Ljava/lang/Object;

    move-result-object p1

    monitor-exit p0

    return-object p1

    .line 17
    :goto_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public h()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lu7/Y;->R(Ljava/lang/Object;)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    return v0
.end method

.method public j2(Lu7/v;)Lu7/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu7/v<",
            "TT;>;)",
            "Lu7/B<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lu7/Y;

    .line 2
    .line 3
    invoke-direct {v0}, Lu7/Y;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lu7/Y;->b(Lu7/a;)Z

    .line 7
    .line 8
    .line 9
    new-instance v1, Lu7/P;

    .line 10
    .line 11
    invoke-direct {v1, p1, v0}, Lu7/P;-><init>(Lu7/v;Lu7/Y;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    invoke-virtual {p0, p1, v1}, Lu7/Y;->L(Lu7/Y$b;Lu7/Y$a;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public final s(Z)Z
    .locals 1

    .line 1
    invoke-super {p0}, Lu7/M;->cancel()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    monitor-enter p0

    .line 10
    :try_start_0
    new-instance v0, Ljava/util/concurrent/CancellationException;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/util/concurrent/CancellationException;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lu7/Y;->g:Ljava/lang/Exception;

    .line 16
    .line 17
    invoke-virtual {p0}, Lu7/Y;->J()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lu7/Y;->y()Lu7/Y$a;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-boolean p1, p0, Lu7/Y;->i:Z

    .line 25
    .line 26
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    const/4 p1, 0x0

    .line 28
    invoke-virtual {p0, p1, v0}, Lu7/Y;->x(Lu7/Y$b;Lu7/Y$a;)V

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    return p1

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    throw p1
.end method

.method public t()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lu7/Y;->s(Z)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    return v0
.end method

.method public t2(Lu7/Z;)Lu7/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu7/Z<",
            "TT;>;)",
            "Lu7/B<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lu7/Y;

    .line 2
    .line 3
    invoke-direct {v0}, Lu7/Y;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lu7/Y;->b(Lu7/a;)Z

    .line 7
    .line 8
    .line 9
    new-instance v1, Lu7/V;

    .line 10
    .line 11
    invoke-direct {v1, p1, v0}, Lu7/V;-><init>(Lu7/Z;Lu7/Y;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    invoke-virtual {p0, p1, v1}, Lu7/Y;->L(Lu7/Y$b;Lu7/Y$a;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public u()Lr7/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lu7/Y;->f:Lr7/n;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lr7/n;

    .line 6
    .line 7
    invoke-direct {v0}, Lr7/n;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lu7/Y;->f:Lr7/n;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lu7/Y;->f:Lr7/n;

    .line 13
    .line 14
    return-object v0
.end method

.method public v()Ljava/lang/Object;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lu7/Y;->j:Lu7/Y$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final w()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/concurrent/ExecutionException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lu7/Y;->g:Ljava/lang/Exception;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lu7/Y;->h:Ljava/lang/Object;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    new-instance v0, Ljava/util/concurrent/ExecutionException;

    .line 9
    .line 10
    iget-object v1, p0, Lu7/Y;->g:Ljava/lang/Exception;

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/util/concurrent/ExecutionException;-><init>(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    throw v0
.end method

.method public final x(Lu7/Y$b;Lu7/Y$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu7/Y$b;",
            "Lu7/Y$a<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lu7/Y;->i:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    if-nez p2, :cond_1

    .line 7
    .line 8
    return-void

    .line 9
    :cond_1
    if-nez p1, :cond_2

    .line 10
    .line 11
    new-instance p1, Lu7/Y$b;

    .line 12
    .line 13
    invoke-direct {p1}, Lu7/Y$b;-><init>()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_2
    const/4 v0, 0x0

    .line 19
    :goto_0
    iput-object p2, p1, Lu7/Y$b;->c:Lu7/Y$a;

    .line 20
    .line 21
    iget-object p2, p0, Lu7/Y;->g:Ljava/lang/Exception;

    .line 22
    .line 23
    iput-object p2, p1, Lu7/Y$b;->a:Ljava/lang/Exception;

    .line 24
    .line 25
    iget-object p2, p0, Lu7/Y;->h:Ljava/lang/Object;

    .line 26
    .line 27
    iput-object p2, p1, Lu7/Y$b;->b:Ljava/lang/Object;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    invoke-virtual {p1}, Lu7/Y$b;->a()V

    .line 32
    .line 33
    .line 34
    :cond_3
    return-void
.end method

.method public final y()Lu7/Y$a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lu7/Y$a<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lu7/Y;->j:Lu7/Y$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Lu7/Y;->j:Lu7/Y$a;

    .line 5
    .line 6
    return-object v0
.end method

.method public synthetic z2(Ljava/util/concurrent/Executor;)Lu7/B;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lu7/A;->a(Lu7/B;Ljava/util/concurrent/Executor;)Lu7/B;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
