.class public LO4/e;
.super LO4/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO4/e$a;,
        LO4/e$b;
    }
.end annotation


# instance fields
.field public C1:[D

.field public C2:D

.field public I1:I

.field public I2:I

.field public I4:[I

.field public R4:I

.field public R8:F

.field public Sa:F

.field public T1:I

.field public Ta:[Landroid/graphics/Paint$Align;

.field public Ua:I

.field public V1:LO4/e$a;

.field public V2:[D

.field public V3:F

.field public Va:[I

.field public Wa:Z

.field public Xa:Ljava/text/NumberFormat;

.field public Ya:[Ljava/text/NumberFormat;

.field public Za:F

.field public ab:D

.field public b2:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Double;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public b4:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "[D>;"
        }
    .end annotation
.end field

.field public ba:F

.field public bb:D

.field public g2:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Double;",
            "LO4/e$b;",
            ">;"
        }
    .end annotation
.end field

.field public h1:Ljava/lang/String;

.field public h2:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/Map<",
            "Ljava/lang/Double;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field public h3:[D

.field public h4:F

.field public h5:Landroid/graphics/Paint$Align;

.field public h6:[Landroid/graphics/Paint$Align;

.field public k1:[Ljava/lang/String;

.field public p1:F

.field public p2:Z

.field public q1:[D

.field public q2:Z

.field public q3:F

.field public x1:[D

.field public x2:Z

.field public y1:[D

.field public y2:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, LO4/e;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 4

    .line 3
    invoke-direct {p0}, LO4/b;-><init>()V

    .line 4
    const-string v0, ""

    iput-object v0, p0, LO4/e;->h1:Ljava/lang/String;

    const/high16 v0, 0x41400000    # 12.0f

    .line 5
    iput v0, p0, LO4/e;->p1:F

    const/4 v0, 0x5

    .line 6
    iput v0, p0, LO4/e;->I1:I

    .line 7
    iput v0, p0, LO4/e;->T1:I

    .line 8
    sget-object v0, LO4/e$a;->b:LO4/e$a;

    iput-object v0, p0, LO4/e;->V1:LO4/e$a;

    .line 9
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LO4/e;->b2:Ljava/util/Map;

    .line 10
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LO4/e;->g2:Ljava/util/Map;

    .line 11
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, LO4/e;->h2:Ljava/util/Map;

    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, LO4/e;->p2:Z

    .line 13
    iput-boolean v0, p0, LO4/e;->q2:Z

    .line 14
    iput-boolean v0, p0, LO4/e;->x2:Z

    .line 15
    iput-boolean v0, p0, LO4/e;->y2:Z

    const-wide/16 v1, 0x0

    .line 16
    iput-wide v1, p0, LO4/e;->C2:D

    const/4 v3, 0x0

    .line 17
    iput v3, p0, LO4/e;->I2:I

    .line 18
    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v3, p0, LO4/e;->b4:Ljava/util/Map;

    const/high16 v3, 0x40400000    # 3.0f

    .line 19
    iput v3, p0, LO4/e;->h4:F

    .line 20
    sget-object v3, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    iput-object v3, p0, LO4/e;->h5:Landroid/graphics/Paint$Align;

    const/4 v3, 0x0

    .line 21
    iput v3, p0, LO4/e;->R8:F

    .line 22
    iput v3, p0, LO4/e;->ba:F

    const/high16 v3, 0x40000000    # 2.0f

    .line 23
    iput v3, p0, LO4/e;->Sa:F

    const v3, -0x333334

    .line 24
    iput v3, p0, LO4/e;->Ua:I

    .line 25
    filled-new-array {v3}, [I

    move-result-object v3

    iput-object v3, p0, LO4/e;->Va:[I

    .line 26
    iput-boolean v0, p0, LO4/e;->Wa:Z

    const/high16 v0, -0x40800000    # -1.0f

    .line 27
    iput v0, p0, LO4/e;->Za:F

    .line 28
    iput-wide v1, p0, LO4/e;->ab:D

    .line 29
    iput-wide v1, p0, LO4/e;->bb:D

    .line 30
    iput p1, p0, LO4/e;->R4:I

    .line 31
    invoke-virtual {p0, p1}, LO4/e;->X1(I)V

    return-void
.end method


# virtual methods
.method public A1()D
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LO4/e;->B1(I)D

    .line 3
    .line 4
    .line 5
    move-result-wide v0

    .line 6
    return-wide v0
.end method

.method public A2([D)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, LO4/e;->B2([DI)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public B1(I)D
    .locals 3

    .line 1
    iget-object v0, p0, LO4/e;->C1:[D

    .line 2
    .line 3
    aget-wide v1, v0, p1

    .line 4
    .line 5
    return-wide v1
.end method

.method public B2([DI)V
    .locals 1

    .line 1
    iget-object v0, p0, LO4/e;->b4:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-interface {v0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public C1()D
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LO4/e;->D1(I)D

    .line 3
    .line 4
    .line 5
    move-result-wide v0

    .line 6
    return-wide v0
.end method

.method public C2(Ljava/text/NumberFormat;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO4/e;->P2(Ljava/text/NumberFormat;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public D1(I)D
    .locals 3

    .line 1
    iget-object v0, p0, LO4/e;->y1:[D

    .line 2
    .line 3
    aget-wide v1, v0, p1

    .line 4
    .line 5
    return-wide v1
.end method

.method public D2(I)V
    .locals 0

    .line 1
    iput p1, p0, LO4/e;->I2:I

    .line 2
    .line 3
    return-void
.end method

.method public E1(I)Ljava/text/NumberFormat;
    .locals 1

    .line 1
    iget-object v0, p0, LO4/e;->Ya:[Ljava/text/NumberFormat;

    .line 2
    .line 3
    aget-object p1, v0, p1

    .line 4
    .line 5
    return-object p1
.end method

.method public E2(LO4/e$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO4/e;->V1:LO4/e$a;

    .line 2
    .line 3
    return-void
.end method

.method public F1()I
    .locals 1

    .line 1
    iget v0, p0, LO4/e;->T1:I

    .line 2
    .line 3
    return v0
.end method

.method public G()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LO4/e;->j2()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, LO4/e;->k2()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    :goto_1
    return v0
.end method

.method public G1(I)Landroid/graphics/Paint$Align;
    .locals 1

    .line 1
    iget-object v0, p0, LO4/e;->h6:[Landroid/graphics/Paint$Align;

    .line 2
    .line 3
    aget-object p1, v0, p1

    .line 4
    .line 5
    return-object p1
.end method

.method public G2(ZZ)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/e;->p2:Z

    .line 2
    .line 3
    iput-boolean p2, p0, LO4/e;->q2:Z

    .line 4
    .line 5
    return-void
.end method

.method public H2([D)V
    .locals 0

    .line 1
    iput-object p1, p0, LO4/e;->V2:[D

    .line 2
    .line 3
    return-void
.end method

.method public I1()F
    .locals 1

    .line 1
    iget v0, p0, LO4/e;->V3:F

    .line 2
    .line 3
    return v0
.end method

.method public I2(F)V
    .locals 0

    .line 1
    iput p1, p0, LO4/e;->h4:F

    .line 2
    .line 3
    return-void
.end method

.method public J2([D)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, LO4/e;->K2([DI)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public K1(I)I
    .locals 1

    .line 1
    iget-object v0, p0, LO4/e;->Va:[I

    .line 2
    .line 3
    aget p1, v0, p1

    .line 4
    .line 5
    return p1
.end method

.method public K2([DI)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    aget-wide v0, p1, v0

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1, p2}, LO4/e;->O2(DI)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    aget-wide v0, p1, v0

    .line 9
    .line 10
    invoke-virtual {p0, v0, v1, p2}, LO4/e;->M2(DI)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x2

    .line 14
    aget-wide v0, p1, v0

    .line 15
    .line 16
    invoke-virtual {p0, v0, v1, p2}, LO4/e;->d3(DI)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x3

    .line 20
    aget-wide v0, p1, v0

    .line 21
    .line 22
    invoke-virtual {p0, v0, v1, p2}, LO4/e;->b3(DI)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public L1()F
    .locals 1

    .line 1
    iget v0, p0, LO4/e;->ba:F

    .line 2
    .line 3
    return v0
.end method

.method public L2(D)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, LO4/e;->M2(DI)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public M1()F
    .locals 1

    .line 1
    iget v0, p0, LO4/e;->Sa:F

    .line 2
    .line 3
    return v0
.end method

.method public M2(DI)V
    .locals 2

    .line 1
    invoke-virtual {p0, p3}, LO4/e;->c2(I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LO4/e;->b4:Ljava/util/Map;

    .line 8
    .line 9
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, [D

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    aput-wide p1, v0, v1

    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, LO4/e;->x1:[D

    .line 23
    .line 24
    aput-wide p1, v0, p3

    .line 25
    .line 26
    return-void
.end method

.method public N0(DLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LO4/e;->P0(DLjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public N1(Ljava/lang/Double;)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, LO4/e;->O1(Ljava/lang/Double;I)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public N2(D)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, LO4/e;->O2(DI)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public declared-synchronized O0(DLO4/e$b;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LO4/e;->g2:Ljava/util/Map;

    .line 3
    .line 4
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-interface {v0, p1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    monitor-exit p0

    .line 15
    throw p1
.end method

.method public declared-synchronized O1(Ljava/lang/Double;I)Ljava/lang/String;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LO4/e;->h2:Ljava/util/Map;

    .line 3
    .line 4
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    check-cast p2, Ljava/util/Map;

    .line 13
    .line 14
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    monitor-exit p0

    .line 21
    return-object p1

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    monitor-exit p0

    .line 24
    throw p1
.end method

.method public O2(DI)V
    .locals 2

    .line 1
    invoke-virtual {p0, p3}, LO4/e;->g2(I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LO4/e;->b4:Ljava/util/Map;

    .line 8
    .line 9
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, [D

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    aput-wide p1, v0, v1

    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, LO4/e;->q1:[D

    .line 23
    .line 24
    aput-wide p1, v0, p3

    .line 25
    .line 26
    return-void
.end method

.method public declared-synchronized P0(DLjava/lang/String;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LO4/e;->b2:Ljava/util/Map;

    .line 3
    .line 4
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-interface {v0, p1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    monitor-exit p0

    .line 15
    throw p1
.end method

.method public P1()[Ljava/lang/Double;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LO4/e;->Q1(I)[Ljava/lang/Double;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public P2(Ljava/text/NumberFormat;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO4/e;->Xa:Ljava/text/NumberFormat;

    .line 2
    .line 3
    return-void
.end method

.method public declared-synchronized Q0(DLjava/lang/String;LO4/e$b;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LO4/e;->b2:Ljava/util/Map;

    .line 3
    .line 4
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-interface {v0, v1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2, p4}, LO4/e;->O0(DLO4/e$b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    monitor-exit p0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    monitor-exit p0

    .line 18
    throw p1
.end method

.method public declared-synchronized Q1(I)[Ljava/lang/Double;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LO4/e;->h2:Ljava/util/Map;

    .line 3
    .line 4
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Ljava/util/Map;

    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 v0, 0x0

    .line 19
    new-array v0, v0, [Ljava/lang/Double;

    .line 20
    .line 21
    invoke-interface {p1, v0}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, [Ljava/lang/Double;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    monitor-exit p0

    .line 28
    return-object p1

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    monitor-exit p0

    .line 31
    throw p1
.end method

.method public Q2(I)V
    .locals 0

    .line 1
    iput p1, p0, LO4/e;->I1:I

    .line 2
    .line 3
    return-void
.end method

.method public R0(DLjava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, p3, v0}, LO4/e;->S0(DLjava/lang/String;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public R2(Landroid/graphics/Paint$Align;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO4/e;->h5:Landroid/graphics/Paint$Align;

    .line 2
    .line 3
    return-void
.end method

.method public declared-synchronized S0(DLjava/lang/String;I)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LO4/e;->h2:Ljava/util/Map;

    .line 3
    .line 4
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object p4

    .line 8
    invoke-interface {v0, p4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p4

    .line 12
    check-cast p4, Ljava/util/Map;

    .line 13
    .line 14
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-interface {p4, p1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    monitor-exit p0

    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    monitor-exit p0

    .line 25
    throw p1
.end method

.method public S1()Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LO4/e;->T1(I)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public S2(F)V
    .locals 0

    .line 1
    iput p1, p0, LO4/e;->q3:F

    .line 2
    .line 3
    return-void
.end method

.method public T()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LO4/e;->m2()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, LO4/e;->n2()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    :goto_1
    return v0
.end method

.method public T0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LO4/e;->U0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public T1(I)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LO4/e;->k1:[Ljava/lang/String;

    .line 2
    .line 3
    aget-object p1, v0, p1

    .line 4
    .line 5
    return-object p1
.end method

.method public declared-synchronized U0()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LO4/e;->b2:Ljava/util/Map;

    .line 3
    .line 4
    invoke-interface {v0}, Ljava/util/Map;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    monitor-exit p0

    .line 11
    throw v0
.end method

.method public U1()D
    .locals 2

    .line 1
    iget-wide v0, p0, LO4/e;->ab:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public U2(I)V
    .locals 0

    .line 1
    iput p1, p0, LO4/e;->Ua:I

    .line 2
    .line 3
    return-void
.end method

.method public V0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LO4/e;->W0(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public V1()D
    .locals 2

    .line 1
    iget-wide v0, p0, LO4/e;->bb:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public V2(F)V
    .locals 0

    .line 1
    iput p1, p0, LO4/e;->R8:F

    .line 2
    .line 3
    return-void
.end method

.method public declared-synchronized W0(I)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LO4/e;->h2:Ljava/util/Map;

    .line 3
    .line 4
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Ljava/util/Map;

    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/Map;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    monitor-exit p0

    .line 21
    throw p1
.end method

.method public W1()[D
    .locals 1

    .line 1
    iget-object v0, p0, LO4/e;->h3:[D

    .line 2
    .line 3
    return-object v0
.end method

.method public W2(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/e;->Wa:Z

    .line 2
    .line 3
    return-void
.end method

.method public X0()F
    .locals 1

    .line 1
    iget v0, p0, LO4/e;->p1:F

    .line 2
    .line 3
    return v0
.end method

.method public X1(I)V
    .locals 4

    .line 1
    new-array v0, p1, [Ljava/lang/String;

    .line 2
    .line 3
    iput-object v0, p0, LO4/e;->k1:[Ljava/lang/String;

    .line 4
    .line 5
    new-array v0, p1, [Landroid/graphics/Paint$Align;

    .line 6
    .line 7
    iput-object v0, p0, LO4/e;->h6:[Landroid/graphics/Paint$Align;

    .line 8
    .line 9
    new-array v0, p1, [Landroid/graphics/Paint$Align;

    .line 10
    .line 11
    iput-object v0, p0, LO4/e;->Ta:[Landroid/graphics/Paint$Align;

    .line 12
    .line 13
    new-array v0, p1, [I

    .line 14
    .line 15
    iput-object v0, p0, LO4/e;->Va:[I

    .line 16
    .line 17
    new-array v0, p1, [Ljava/text/NumberFormat;

    .line 18
    .line 19
    iput-object v0, p0, LO4/e;->Ya:[Ljava/text/NumberFormat;

    .line 20
    .line 21
    new-array v0, p1, [D

    .line 22
    .line 23
    iput-object v0, p0, LO4/e;->q1:[D

    .line 24
    .line 25
    new-array v0, p1, [D

    .line 26
    .line 27
    iput-object v0, p0, LO4/e;->x1:[D

    .line 28
    .line 29
    new-array v0, p1, [D

    .line 30
    .line 31
    iput-object v0, p0, LO4/e;->y1:[D

    .line 32
    .line 33
    new-array v0, p1, [D

    .line 34
    .line 35
    iput-object v0, p0, LO4/e;->C1:[D

    .line 36
    .line 37
    new-array v0, p1, [I

    .line 38
    .line 39
    iput-object v0, p0, LO4/e;->I4:[I

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    :goto_0
    if-ge v0, p1, :cond_0

    .line 43
    .line 44
    iget-object v1, p0, LO4/e;->Va:[I

    .line 45
    .line 46
    const v2, -0x333334

    .line 47
    .line 48
    .line 49
    aput v2, v1, v0

    .line 50
    .line 51
    iget-object v1, p0, LO4/e;->Ya:[Ljava/text/NumberFormat;

    .line 52
    .line 53
    invoke-static {}, Ljava/text/NumberFormat;->getNumberInstance()Ljava/text/NumberFormat;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    aput-object v2, v1, v0

    .line 58
    .line 59
    iget-object v1, p0, LO4/e;->I4:[I

    .line 60
    .line 61
    const/16 v2, 0x4b

    .line 62
    .line 63
    const/16 v3, 0xc8

    .line 64
    .line 65
    invoke-static {v2, v3, v3, v3}, Landroid/graphics/Color;->argb(IIII)I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    aput v2, v1, v0

    .line 70
    .line 71
    invoke-virtual {p0, v0}, LO4/e;->Y1(I)V

    .line 72
    .line 73
    .line 74
    add-int/lit8 v0, v0, 0x1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_0
    return-void
.end method

.method public X2(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO4/e;->h1:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public Y1(I)V
    .locals 11

    .line 1
    iget-object v0, p0, LO4/e;->q1:[D

    .line 2
    .line 3
    const-wide v1, 0x7fefffffffffffffL    # Double.MAX_VALUE

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    aput-wide v1, v0, p1

    .line 9
    .line 10
    iget-object v3, p0, LO4/e;->x1:[D

    .line 11
    .line 12
    const-wide v4, -0x10000000000001L

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    aput-wide v4, v3, p1

    .line 18
    .line 19
    iget-object v6, p0, LO4/e;->y1:[D

    .line 20
    .line 21
    aput-wide v1, v6, p1

    .line 22
    .line 23
    iget-object v1, p0, LO4/e;->C1:[D

    .line 24
    .line 25
    aput-wide v4, v1, p1

    .line 26
    .line 27
    aget-wide v1, v0, p1

    .line 28
    .line 29
    aget-wide v7, v3, p1

    .line 30
    .line 31
    aget-wide v9, v6, p1

    .line 32
    .line 33
    const/4 v0, 0x4

    .line 34
    new-array v0, v0, [D

    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    aput-wide v1, v0, v3

    .line 38
    .line 39
    const/4 v1, 0x1

    .line 40
    aput-wide v7, v0, v1

    .line 41
    .line 42
    const/4 v1, 0x2

    .line 43
    aput-wide v9, v0, v1

    .line 44
    .line 45
    const/4 v1, 0x3

    .line 46
    aput-wide v4, v0, v1

    .line 47
    .line 48
    iget-object v1, p0, LO4/e;->b4:Ljava/util/Map;

    .line 49
    .line 50
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, LO4/e;->k1:[Ljava/lang/String;

    .line 58
    .line 59
    const-string v1, ""

    .line 60
    .line 61
    aput-object v1, v0, p1

    .line 62
    .line 63
    iget-object v0, p0, LO4/e;->h2:Ljava/util/Map;

    .line 64
    .line 65
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    new-instance v2, Ljava/util/HashMap;

    .line 70
    .line 71
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, LO4/e;->h6:[Landroid/graphics/Paint$Align;

    .line 78
    .line 79
    sget-object v1, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 80
    .line 81
    aput-object v1, v0, p1

    .line 82
    .line 83
    iget-object v0, p0, LO4/e;->Ta:[Landroid/graphics/Paint$Align;

    .line 84
    .line 85
    sget-object v1, Landroid/graphics/Paint$Align;->LEFT:Landroid/graphics/Paint$Align;

    .line 86
    .line 87
    aput-object v1, v0, p1

    .line 88
    .line 89
    return-void
.end method

.method public Y2(Landroid/graphics/Paint$Align;I)V
    .locals 1

    .line 1
    iget-object v0, p0, LO4/e;->Ta:[Landroid/graphics/Paint$Align;

    .line 2
    .line 3
    aput-object p1, v0, p2

    .line 4
    .line 5
    return-void
.end method

.method public Z0()D
    .locals 2

    .line 1
    iget-wide v0, p0, LO4/e;->C2:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public Z1()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LO4/e;->a2(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    return v0
.end method

.method public Z2(D)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, LO4/e;->b3(DI)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public a1()F
    .locals 1

    .line 1
    iget v0, p0, LO4/e;->Za:F

    .line 2
    .line 3
    return v0
.end method

.method public a2(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, LO4/e;->b4:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    return p1
.end method

.method public b1()D
    .locals 2

    .line 1
    invoke-virtual {p0}, LO4/e;->Z0()D

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public b2()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LO4/e;->c2(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    return v0
.end method

.method public b3(DI)V
    .locals 2

    .line 1
    invoke-virtual {p0, p3}, LO4/e;->e2(I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LO4/e;->b4:Ljava/util/Map;

    .line 8
    .line 9
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, [D

    .line 18
    .line 19
    const/4 v1, 0x3

    .line 20
    aput-wide p1, v0, v1

    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, LO4/e;->C1:[D

    .line 23
    .line 24
    aput-wide p1, v0, p3

    .line 25
    .line 26
    return-void
.end method

.method public c1(I)I
    .locals 1

    .line 1
    iget-object v0, p0, LO4/e;->I4:[I

    .line 2
    .line 3
    aget p1, v0, p1

    .line 4
    .line 5
    return p1
.end method

.method public c2(I)Z
    .locals 5

    .line 1
    iget-object v0, p0, LO4/e;->x1:[D

    .line 2
    .line 3
    aget-wide v1, v0, p1

    .line 4
    .line 5
    const-wide v3, -0x10000000000001L

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    cmpl-double p1, v1, v3

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    return p1
.end method

.method public c3(D)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, LO4/e;->d3(DI)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public d1()[D
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LO4/e;->e1(I)[D

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public d2()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LO4/e;->e2(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    return v0
.end method

.method public d3(DI)V
    .locals 2

    .line 1
    invoke-virtual {p0, p3}, LO4/e;->i2(I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LO4/e;->b4:Ljava/util/Map;

    .line 8
    .line 9
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, [D

    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    aput-wide p1, v0, v1

    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, LO4/e;->y1:[D

    .line 23
    .line 24
    aput-wide p1, v0, p3

    .line 25
    .line 26
    return-void
.end method

.method public e1(I)[D
    .locals 1

    .line 1
    iget-object v0, p0, LO4/e;->b4:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, [D

    .line 12
    .line 13
    return-object p1
.end method

.method public e2(I)Z
    .locals 5

    .line 1
    iget-object v0, p0, LO4/e;->C1:[D

    .line 2
    .line 3
    aget-wide v1, v0, p1

    .line 4
    .line 5
    const-wide v3, -0x10000000000001L

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    cmpl-double p1, v1, v3

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    return p1
.end method

.method public e3(Ljava/text/NumberFormat;I)V
    .locals 1

    .line 1
    iget-object v0, p0, LO4/e;->Ya:[Ljava/text/NumberFormat;

    .line 2
    .line 3
    aput-object p1, v0, p2

    .line 4
    .line 5
    return-void
.end method

.method public f1()Ljava/text/NumberFormat;
    .locals 1

    .line 1
    invoke-virtual {p0}, LO4/e;->p1()Ljava/text/NumberFormat;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public f2()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LO4/e;->g2(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    return v0
.end method

.method public f3(I)V
    .locals 0

    .line 1
    iput p1, p0, LO4/e;->T1:I

    .line 2
    .line 3
    return-void
.end method

.method public g1()I
    .locals 1

    .line 1
    iget v0, p0, LO4/e;->I2:I

    .line 2
    .line 3
    return v0
.end method

.method public g2(I)Z
    .locals 5

    .line 1
    iget-object v0, p0, LO4/e;->q1:[D

    .line 2
    .line 3
    aget-wide v1, v0, p1

    .line 4
    .line 5
    const-wide v3, 0x7fefffffffffffffL    # Double.MAX_VALUE

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    cmpl-double p1, v1, v3

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    return p1
.end method

.method public g3(Landroid/graphics/Paint$Align;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, LO4/e;->h3(Landroid/graphics/Paint$Align;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public h1()LO4/e$a;
    .locals 1

    .line 1
    iget-object v0, p0, LO4/e;->V1:LO4/e$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public h2()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LO4/e;->i2(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    return v0
.end method

.method public h3(Landroid/graphics/Paint$Align;I)V
    .locals 1

    .line 1
    iget-object v0, p0, LO4/e;->h6:[Landroid/graphics/Paint$Align;

    .line 2
    .line 3
    aput-object p1, v0, p2

    .line 4
    .line 5
    return-void
.end method

.method public i1()[D
    .locals 1

    .line 1
    iget-object v0, p0, LO4/e;->V2:[D

    .line 2
    .line 3
    return-object v0
.end method

.method public i2(I)Z
    .locals 5

    .line 1
    iget-object v0, p0, LO4/e;->y1:[D

    .line 2
    .line 3
    aget-wide v1, v0, p1

    .line 4
    .line 5
    const-wide v3, 0x7fefffffffffffffL    # Double.MAX_VALUE

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    cmpl-double p1, v1, v3

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    return p1
.end method

.method public i3(F)V
    .locals 0

    .line 1
    iput p1, p0, LO4/e;->V3:F

    .line 2
    .line 3
    return-void
.end method

.method public j1()F
    .locals 1

    .line 1
    iget v0, p0, LO4/e;->h4:F

    .line 2
    .line 3
    return v0
.end method

.method public j2()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/e;->p2:Z

    .line 2
    .line 3
    return v0
.end method

.method public j3(II)V
    .locals 1

    .line 1
    iget-object v0, p0, LO4/e;->Va:[I

    .line 2
    .line 3
    aput p2, v0, p1

    .line 4
    .line 5
    return-void
.end method

.method public k1()I
    .locals 1

    .line 1
    iget v0, p0, LO4/e;->R4:I

    .line 2
    .line 3
    return v0
.end method

.method public k2()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/e;->q2:Z

    .line 2
    .line 3
    return v0
.end method

.method public k3(F)V
    .locals 0

    .line 1
    iput p1, p0, LO4/e;->ba:F

    .line 2
    .line 3
    return-void
.end method

.method public l1()D
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LO4/e;->m1(I)D

    .line 3
    .line 4
    .line 5
    move-result-wide v0

    .line 6
    return-wide v0
.end method

.method public l2()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/e;->Wa:Z

    .line 2
    .line 3
    return v0
.end method

.method public l3(F)V
    .locals 0

    .line 1
    iput p1, p0, LO4/e;->Sa:F

    .line 2
    .line 3
    return-void
.end method

.method public m1(I)D
    .locals 3

    .line 1
    iget-object v0, p0, LO4/e;->x1:[D

    .line 2
    .line 3
    aget-wide v1, v0, p1

    .line 4
    .line 5
    return-wide v1
.end method

.method public m2()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/e;->x2:Z

    .line 2
    .line 3
    return v0
.end method

.method public m3(Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, LO4/e;->n3(Ljava/lang/String;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public n1()D
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LO4/e;->o1(I)D

    .line 3
    .line 4
    .line 5
    move-result-wide v0

    .line 6
    return-wide v0
.end method

.method public n2()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/e;->y2:Z

    .line 2
    .line 3
    return v0
.end method

.method public n3(Ljava/lang/String;I)V
    .locals 1

    .line 1
    iget-object v0, p0, LO4/e;->k1:[Ljava/lang/String;

    .line 2
    .line 3
    aput-object p1, v0, p2

    .line 4
    .line 5
    return-void
.end method

.method public o0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p1}, LO4/e;->G2(ZZ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public o1(I)D
    .locals 3

    .line 1
    iget-object v0, p0, LO4/e;->q1:[D

    .line 2
    .line 3
    aget-wide v1, v0, p1

    .line 4
    .line 5
    return-wide v1
.end method

.method public declared-synchronized o2(D)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LO4/e;->b2:Ljava/util/Map;

    .line 3
    .line 4
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    monitor-exit p0

    .line 15
    throw p1
.end method

.method public o3(ZZ)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/e;->x2:Z

    .line 2
    .line 3
    iput-boolean p2, p0, LO4/e;->y2:Z

    .line 4
    .line 5
    return-void
.end method

.method public p1()Ljava/text/NumberFormat;
    .locals 1

    .line 1
    iget-object v0, p0, LO4/e;->Xa:Ljava/text/NumberFormat;

    .line 2
    .line 3
    return-object v0
.end method

.method public declared-synchronized p2(D)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LO4/e;->g2:Ljava/util/Map;

    .line 3
    .line 4
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    monitor-exit p0

    .line 15
    throw p1
.end method

.method public p3(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, LO4/e;->ab:D

    .line 2
    .line 3
    return-void
.end method

.method public declared-synchronized q1(Ljava/lang/Double;)LO4/e$b;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LO4/e;->g2:Ljava/util/Map;

    .line 3
    .line 4
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, LO4/e$b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return-object p1

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    monitor-exit p0

    .line 14
    throw p1
.end method

.method public q2(D)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, LO4/e;->r2(DI)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public q3(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, LO4/e;->bb:D

    .line 2
    .line 3
    return-void
.end method

.method public r1()I
    .locals 1

    .line 1
    iget v0, p0, LO4/e;->I1:I

    .line 2
    .line 3
    return v0
.end method

.method public declared-synchronized r2(DI)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LO4/e;->h2:Ljava/util/Map;

    .line 3
    .line 4
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object p3

    .line 8
    invoke-interface {v0, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    check-cast p3, Ljava/util/Map;

    .line 13
    .line 14
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-interface {p3, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    monitor-exit p0

    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    monitor-exit p0

    .line 25
    throw p1
.end method

.method public r3([D)V
    .locals 0

    .line 1
    iput-object p1, p0, LO4/e;->h3:[D

    .line 2
    .line 3
    return-void
.end method

.method public s1()Landroid/graphics/Paint$Align;
    .locals 1

    .line 1
    iget-object v0, p0, LO4/e;->h5:Landroid/graphics/Paint$Align;

    .line 2
    .line 3
    return-object v0
.end method

.method public t1()F
    .locals 1

    .line 1
    iget v0, p0, LO4/e;->q3:F

    .line 2
    .line 3
    return v0
.end method

.method public t2(F)V
    .locals 0

    .line 1
    iput p1, p0, LO4/e;->p1:F

    .line 2
    .line 3
    return-void
.end method

.method public u1()I
    .locals 1

    .line 1
    iget v0, p0, LO4/e;->Ua:I

    .line 2
    .line 3
    return v0
.end method

.method public u2(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, LO4/e;->C2:D

    .line 2
    .line 3
    return-void
.end method

.method public v1()F
    .locals 1

    .line 1
    iget v0, p0, LO4/e;->R8:F

    .line 2
    .line 3
    return v0
.end method

.method public declared-synchronized w1(Ljava/lang/Double;)Ljava/lang/String;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LO4/e;->b2:Ljava/util/Map;

    .line 3
    .line 4
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return-object p1

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    monitor-exit p0

    .line 14
    throw p1
.end method

.method public w2(F)V
    .locals 0

    .line 1
    iput p1, p0, LO4/e;->Za:F

    .line 2
    .line 3
    return-void
.end method

.method public declared-synchronized x1()[Ljava/lang/Double;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LO4/e;->b2:Ljava/util/Map;

    .line 3
    .line 4
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    new-array v1, v1, [Ljava/lang/Double;

    .line 10
    .line 11
    invoke-interface {v0, v1}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, [Ljava/lang/Double;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return-object v0

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    monitor-exit p0

    .line 21
    throw v0
.end method

.method public y1()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LO4/e;->h1:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public y2(I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, LO4/e;->z2(II)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public z1(I)Landroid/graphics/Paint$Align;
    .locals 1

    .line 1
    iget-object v0, p0, LO4/e;->Ta:[Landroid/graphics/Paint$Align;

    .line 2
    .line 3
    aget-object p1, v0, p1

    .line 4
    .line 5
    return-object p1
.end method

.method public z2(II)V
    .locals 1

    .line 1
    iget-object v0, p0, LO4/e;->I4:[I

    .line 2
    .line 3
    aput p1, v0, p2

    .line 4
    .line 5
    return-void
.end method
