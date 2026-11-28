.class public abstract LR3/V;
.super LR3/g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LR3/g<",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# instance fields
.field public final k:LR3/v;


# direct methods
.method public constructor <init>(LR3/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LR3/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR3/V;->k:LR3/v;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public abstract A(Lz3/M;)V
.end method

.method public final B()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LR3/V;->k:LR3/v;

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, LR3/g;->y(Ljava/lang/Object;LR3/v;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public C()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LR3/V;->B()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final b()Lz3/w;
    .locals 0

    .line 1
    iget-object p0, p0, LR3/V;->k:LR3/v;

    .line 2
    .line 3
    invoke-interface {p0}, LR3/v;->b()Lz3/w;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public i(Lz3/w;)V
    .locals 0

    .line 1
    iget-object p0, p0, LR3/V;->k:LR3/v;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LR3/v;->i(Lz3/w;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final k()Z
    .locals 0

    .line 1
    iget-object p0, p0, LR3/V;->k:LR3/v;

    .line 2
    .line 3
    invoke-interface {p0}, LR3/v;->k()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final l()Lz3/M;
    .locals 0

    .line 1
    iget-object p0, p0, LR3/V;->k:LR3/v;

    .line 2
    .line 3
    invoke-interface {p0}, LR3/v;->l()Lz3/M;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final r(LF3/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR3/g;->j:LF3/C;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-static {p1}, LC3/d0;->p(LX3/i$e;)Landroid/os/Handler;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, LR3/g;->i:Landroid/os/Handler;

    .line 9
    .line 10
    invoke-virtual {p0}, LR3/V;->C()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final u(Ljava/lang/Object;LR3/v$b;)LR3/v$b;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, LR3/V;->z(LR3/v$b;)LR3/v$b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final v(Ljava/lang/Object;J)J
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    return-wide p2
.end method

.method public final w(Ljava/lang/Object;I)I
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    return p2
.end method

.method public final x(Ljava/lang/Object;LR3/a;Lz3/M;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    invoke-virtual {p0, p3}, LR3/V;->A(Lz3/M;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public z(LR3/v$b;)LR3/v$b;
    .locals 0

    .line 1
    return-object p1
.end method
