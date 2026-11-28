.class public LO4/c;
.super LO4/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO4/c$a;
    }
.end annotation


# instance fields
.field public C1:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LO4/c$a;",
            ">;"
        }
    .end annotation
.end field

.field public h1:D

.field public k1:D

.field public p1:D

.field public q1:D

.field public x1:D

.field public y1:D


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, LO4/b;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide v0, 0x4074a00000000000L    # 330.0

    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    iput-wide v0, p0, LO4/c;->h1:D

    .line 10
    .line 11
    const-wide/high16 v0, 0x403e000000000000L    # 30.0

    .line 12
    .line 13
    iput-wide v0, p0, LO4/c;->k1:D

    .line 14
    .line 15
    const-wide v0, 0x7fefffffffffffffL    # Double.MAX_VALUE

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    iput-wide v0, p0, LO4/c;->p1:D

    .line 21
    .line 22
    const-wide v2, -0x10000000000001L

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    iput-wide v2, p0, LO4/c;->q1:D

    .line 28
    .line 29
    iput-wide v0, p0, LO4/c;->x1:D

    .line 30
    .line 31
    iput-wide v0, p0, LO4/c;->y1:D

    .line 32
    .line 33
    new-instance v0, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, LO4/c;->C1:Ljava/util/List;

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public N0()D
    .locals 2

    .line 1
    iget-wide v0, p0, LO4/c;->k1:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public O0()D
    .locals 2

    .line 1
    iget-wide v0, p0, LO4/c;->h1:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public P0()D
    .locals 2

    .line 1
    iget-wide v0, p0, LO4/c;->y1:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public Q0()D
    .locals 2

    .line 1
    iget-wide v0, p0, LO4/c;->q1:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public R0()D
    .locals 2

    .line 1
    iget-wide v0, p0, LO4/c;->p1:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public S0()D
    .locals 2

    .line 1
    iget-wide v0, p0, LO4/c;->x1:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public T0(I)LO4/c$a;
    .locals 1

    .line 1
    iget-object v0, p0, LO4/c;->C1:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-ge p1, v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO4/c;->C1:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, LO4/c$a;

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    sget-object p1, LO4/c$a;->a:LO4/c$a;

    .line 19
    .line 20
    return-object p1
.end method

.method public U0()Z
    .locals 5

    .line 1
    iget-wide v0, p0, LO4/c;->q1:D

    .line 2
    .line 3
    const-wide v2, -0x10000000000001L

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmpl-double v4, v0, v2

    .line 9
    .line 10
    if-eqz v4, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    return v0
.end method

.method public V0()Z
    .locals 5

    .line 1
    iget-wide v0, p0, LO4/c;->p1:D

    .line 2
    .line 3
    const-wide v2, 0x7fefffffffffffffL    # Double.MAX_VALUE

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmpl-double v4, v0, v2

    .line 9
    .line 10
    if-eqz v4, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    return v0
.end method

.method public W0(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, LO4/c;->k1:D

    .line 2
    .line 3
    return-void
.end method

.method public X0(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, LO4/c;->h1:D

    .line 2
    .line 3
    return-void
.end method

.method public Z0(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, LO4/c;->y1:D

    .line 2
    .line 3
    return-void
.end method

.method public a1(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, LO4/c;->q1:D

    .line 2
    .line 3
    return-void
.end method

.method public b1(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, LO4/c;->p1:D

    .line 2
    .line 3
    return-void
.end method

.method public c1(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, LO4/c;->x1:D

    .line 2
    .line 3
    return-void
.end method

.method public d1([LO4/c$a;)V
    .locals 1

    .line 1
    iget-object v0, p0, LO4/c;->C1:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LO4/c;->C1:Ljava/util/List;

    .line 7
    .line 8
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method
