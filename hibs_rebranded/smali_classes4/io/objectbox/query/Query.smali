.class public Lio/objectbox/query/Query;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/io/Closeable;"
    }
.end annotation


# static fields
.field public static final i:I = 0xa


# instance fields
.field public final a:LS9/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS9/a<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Lio/objectbox/BoxStore;

.field public final c:Lba/V;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lba/V<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lba/b<",
            "TT;*>;>;"
        }
    .end annotation

    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public final e:Lba/T;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lba/T<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public final f:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public final g:I

.field public volatile h:J


# direct methods
.method public constructor <init>(LS9/a;JLjava/util/List;Lba/T;Ljava/util/Comparator;)V
    .locals 1
    .param p4    # Ljava/util/List;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p5    # Lba/T;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p6    # Ljava/util/Comparator;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/a<",
            "TT;>;J",
            "Ljava/util/List<",
            "Lba/b<",
            "TT;*>;>;",
            "Lba/T<",
            "TT;>;",
            "Ljava/util/Comparator<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lio/objectbox/query/Query;->a:LS9/a;

    .line 3
    invoke-virtual {p1}, LS9/a;->w()Lio/objectbox/BoxStore;

    move-result-object v0

    iput-object v0, p0, Lio/objectbox/query/Query;->b:Lio/objectbox/BoxStore;

    .line 4
    invoke-virtual {v0}, Lio/objectbox/BoxStore;->k2()I

    move-result v0

    iput v0, p0, Lio/objectbox/query/Query;->g:I

    .line 5
    iput-wide p2, p0, Lio/objectbox/query/Query;->h:J

    .line 6
    new-instance p2, Lba/V;

    invoke-direct {p2, p0, p1}, Lba/V;-><init>(Lio/objectbox/query/Query;LS9/a;)V

    iput-object p2, p0, Lio/objectbox/query/Query;->c:Lba/V;

    .line 7
    iput-object p4, p0, Lio/objectbox/query/Query;->d:Ljava/util/List;

    .line 8
    iput-object p5, p0, Lio/objectbox/query/Query;->e:Lba/T;

    .line 9
    iput-object p6, p0, Lio/objectbox/query/Query;->f:Ljava/util/Comparator;

    return-void
.end method

.method public constructor <init>(Lio/objectbox/query/Query;J)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/objectbox/query/Query<",
            "TT;>;J)V"
        }
    .end annotation

    .line 10
    iget-object v1, p1, Lio/objectbox/query/Query;->a:LS9/a;

    iget-object v4, p1, Lio/objectbox/query/Query;->d:Ljava/util/List;

    iget-object v5, p1, Lio/objectbox/query/Query;->e:Lba/T;

    iget-object v6, p1, Lio/objectbox/query/Query;->f:Ljava/util/Comparator;

    move-object v0, p0

    move-wide v2, p2

    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/Query;-><init>(LS9/a;JLjava/util/List;Lba/T;Ljava/util/Comparator;)V

    return-void
.end method

.method public static synthetic C(Lio/objectbox/query/Query;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->P1()Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic c(Lio/objectbox/query/Query;JJ)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lio/objectbox/query/Query;->R1(JJ)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic e(Lio/objectbox/query/Query;J)Ljava/lang/Long;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/Query;->W1(J)Ljava/lang/Long;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic f(Lio/objectbox/query/Query;J)Ljava/lang/Long;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/Query;->t2(J)Ljava/lang/Long;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic g(Lio/objectbox/query/Query;Lba/S;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/objectbox/query/Query;->x2(Lba/S;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(Lio/objectbox/query/Query;J)Ljava/lang/Long;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/Query;->J1(J)Ljava/lang/Long;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic j(Lio/objectbox/query/Query;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->s2()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic k(Lio/objectbox/query/Query;JJJ)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, Lio/objectbox/query/Query;->k2(JJJ)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic m(Lio/objectbox/query/Query;J)Ljava/lang/Long;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/Query;->z2(J)Ljava/lang/Long;

    move-result-object p0

    return-object p0
.end method

.method private native nativeSetParameters(JIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .param p5    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public static synthetic p(Lio/objectbox/query/Query;JJJ)[J
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, Lio/objectbox/query/Query;->j2(JJJ)[J

    move-result-object p0

    return-object p0
.end method

.method public static synthetic s(Lio/objectbox/query/Query;JJ)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lio/objectbox/query/Query;->v2(JJ)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic u(Lio/objectbox/query/Query;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->V1()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public A1()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lio/objectbox/query/Query;->a:LS9/a;

    .line 5
    .line 6
    new-instance v1, Lba/M;

    .line 7
    .line 8
    invoke-direct {v1, p0}, Lba/M;-><init>(Lio/objectbox/query/Query;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, LS9/a;->y(LZ9/a;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/Long;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    return-wide v0
.end method

.method public A3(Ljava/lang/String;[I)Lio/objectbox/query/Query;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[I)",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v5, p1

    .line 10
    move-object v6, p2

    .line 11
    invoke-virtual/range {v0 .. v6}, Lio/objectbox/query/Query;->nativeSetParameters(JIILjava/lang/String;[I)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public B0(JJ)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ)",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Ljavax/annotation/Nonnull;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->t0()V

    .line 2
    .line 3
    .line 4
    new-instance v6, Lba/D;

    .line 5
    .line 6
    move-object v0, v6

    .line 7
    move-object v1, p0

    .line 8
    move-wide v2, p1

    .line 9
    move-wide v4, p3

    .line 10
    invoke-direct/range {v0 .. v5}, Lba/D;-><init>(Lio/objectbox/query/Query;JJ)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v6}, Lio/objectbox/query/Query;->D(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Ljava/util/List;

    .line 18
    .line 19
    return-object p1
.end method

.method public B3(Ljava/lang/String;[J)Lio/objectbox/query/Query;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[J)",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v5, p1

    .line 10
    move-object v6, p2

    .line 11
    invoke-virtual/range {v0 .. v6}, Lio/objectbox/query/Query;->nativeSetParameters(JIILjava/lang/String;[J)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public C3(Ljava/lang/String;[Ljava/lang/String;)Lio/objectbox/query/Query;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            ")",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v5, p1

    .line 10
    move-object v6, p2

    .line 11
    invoke-virtual/range {v0 .. v6}, Lio/objectbox/query/Query;->nativeSetParameters(JIILjava/lang/String;[Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public D(Ljava/util/concurrent/Callable;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TR;>;)TR;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lio/objectbox/query/Query;->b:Lio/objectbox/BoxStore;

    .line 5
    .line 6
    iget v1, p0, Lio/objectbox/query/Query;->g:I

    .line 7
    .line 8
    const/16 v2, 0xa

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    invoke-virtual {v0, p1, v1, v2, v3}, Lio/objectbox/BoxStore;->m(Ljava/util/concurrent/Callable;IIZ)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public D3(LS9/m;DD)Lio/objectbox/query/Query;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "*>;DD)",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->Y0()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    invoke-virtual {p1}, LS9/m;->B()I

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    const/4 v5, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move-wide v6, p2

    .line 17
    move-wide v8, p4

    .line 18
    invoke-virtual/range {v0 .. v9}, Lio/objectbox/query/Query;->nativeSetParameters(JIILjava/lang/String;DD)V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public E3(LS9/m;JJ)Lio/objectbox/query/Query;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "*>;JJ)",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->Y0()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    invoke-virtual {p1}, LS9/m;->B()I

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    const/4 v5, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move-wide v6, p2

    .line 17
    move-wide v8, p4

    .line 18
    invoke-virtual/range {v0 .. v9}, Lio/objectbox/query/Query;->nativeSetParameters(JIILjava/lang/String;JJ)V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public F2(LS9/m;)Lio/objectbox/query/PropertyQuery;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;)",
            "Lio/objectbox/query/PropertyQuery;"
        }
    .end annotation

    .line 1
    new-instance v0, Lio/objectbox/query/PropertyQuery;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lio/objectbox/query/PropertyQuery;-><init>(Lio/objectbox/query/Query;LS9/m;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public F3(LS9/m;Ljava/lang/String;Ljava/lang/String;)Lio/objectbox/query/Query;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "*>;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->Y0()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    invoke-virtual {p1}, LS9/m;->B()I

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    const/4 v5, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move-object v6, p2

    .line 17
    move-object v7, p3

    .line 18
    invoke-direct/range {v0 .. v7}, Lio/objectbox/query/Query;->nativeSetParameters(JIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public G1()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lba/h<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Ljavax/annotation/Nonnull;
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1, v0, v1}, Lio/objectbox/query/Query;->H1(JJ)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public G3(LS9/m;[I)Lio/objectbox/query/Query;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "*>;[I)",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/Query;->q3(LS9/m;[I)Lio/objectbox/query/Query;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final H()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lio/objectbox/query/Query;->h:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 11
    .line 12
    const-string v1, "This query is closed. Build and use a new one."

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0
.end method

.method public H1(JJ)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ)",
            "Ljava/util/List<",
            "Lba/h<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Ljavax/annotation/Nonnull;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->t0()V

    .line 2
    .line 3
    .line 4
    new-instance v6, Lba/F;

    .line 5
    .line 6
    move-object v0, v6

    .line 7
    move-object v1, p0

    .line 8
    move-wide v2, p1

    .line 9
    move-wide v4, p3

    .line 10
    invoke-direct/range {v0 .. v5}, Lba/F;-><init>(Lio/objectbox/query/Query;JJ)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v6}, Lio/objectbox/query/Query;->D(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Ljava/util/List;

    .line 18
    .line 19
    return-object p1
.end method

.method public H2()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lio/objectbox/query/Query;->c:Lba/V;

    .line 5
    .line 6
    invoke-virtual {v0}, Lba/V;->g()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public H3(LS9/m;[J)Lio/objectbox/query/Query;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "*>;[J)",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/Query;->r3(LS9/m;[J)Lio/objectbox/query/Query;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public I0()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->t0()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lba/N;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lba/N;-><init>(Lio/objectbox/query/Query;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lio/objectbox/query/Query;->D(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public I1(Lba/S;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lba/S<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->i0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lio/objectbox/query/Query;->a:LS9/a;

    .line 8
    .line 9
    invoke-virtual {v0}, LS9/a;->w()Lio/objectbox/BoxStore;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lba/H;

    .line 14
    .line 15
    invoke-direct {v1, p0, p1}, Lba/H;-><init>(Lio/objectbox/query/Query;Lba/S;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lio/objectbox/BoxStore;->p3(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public I3(LS9/m;[Ljava/lang/String;)Lio/objectbox/query/Query;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "*>;[",
            "Ljava/lang/String;",
            ")",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/Query;->s3(LS9/m;[Ljava/lang/String;)Lio/objectbox/query/Query;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public J()Lio/objectbox/query/Query;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lio/objectbox/query/Query;->h:J

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lio/objectbox/query/Query;->nativeClone(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    new-instance v2, Lio/objectbox/query/Query;

    .line 8
    .line 9
    invoke-direct {v2, p0, v0, v1}, Lio/objectbox/query/Query;-><init>(Lio/objectbox/query/Query;J)V

    .line 10
    .line 11
    .line 12
    return-object v2
.end method

.method public final synthetic J1(J)Ljava/lang/Long;
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/query/Query;->h:J

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1, p1, p2}, Lio/objectbox/query/Query;->nativeCount(JJ)J

    .line 4
    .line 5
    .line 6
    move-result-wide p1

    .line 7
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public J3(Ljava/lang/String;DD)Lio/objectbox/query/Query;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "DD)",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v5, p1

    .line 10
    move-wide v6, p2

    .line 11
    move-wide v8, p4

    .line 12
    invoke-virtual/range {v0 .. v9}, Lio/objectbox/query/Query;->nativeSetParameters(JIILjava/lang/String;DD)V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public K3(Ljava/lang/String;JJ)Lio/objectbox/query/Query;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "JJ)",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v5, p1

    .line 10
    move-wide v6, p2

    .line 11
    move-wide v8, p4

    .line 12
    invoke-virtual/range {v0 .. v9}, Lio/objectbox/query/Query;->nativeSetParameters(JIILjava/lang/String;JJ)V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public L2()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lio/objectbox/query/Query;->p0()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lio/objectbox/query/Query;->a:LS9/a;

    .line 8
    .line 9
    new-instance v1, Lba/E;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Lba/E;-><init>(Lio/objectbox/query/Query;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, LS9/a;->z(LZ9/a;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/Long;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    return-wide v0
.end method

.method public L3(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/objectbox/query/Query;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v5, p1

    .line 10
    move-object v6, p2

    .line 11
    move-object v7, p3

    .line 12
    invoke-direct/range {v0 .. v7}, Lio/objectbox/query/Query;->nativeSetParameters(JIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public M3(Ljava/lang/String;[I)Lio/objectbox/query/Query;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[I)",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/Query;->A3(Ljava/lang/String;[I)Lio/objectbox/query/Query;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public N0()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lio/objectbox/query/Query;->a:LS9/a;

    .line 5
    .line 6
    new-instance v1, Lba/K;

    .line 7
    .line 8
    invoke-direct {v1, p0}, Lba/K;-><init>(Lio/objectbox/query/Query;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, LS9/a;->y(LZ9/a;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/Long;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    return-wide v0
.end method

.method public N3(Ljava/lang/String;[J)Lio/objectbox/query/Query;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[J)",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/Query;->B3(Ljava/lang/String;[J)Lio/objectbox/query/Query;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public O3(Ljava/lang/String;[Ljava/lang/String;)Lio/objectbox/query/Query;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            ")",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/Query;->C3(Ljava/lang/String;[Ljava/lang/String;)Lio/objectbox/query/Query;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public P0()[J
    .locals 2
    .annotation runtime Ljavax/annotation/Nonnull;
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1, v0, v1}, Lio/objectbox/query/Query;->S0(JJ)[J

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final synthetic P1()Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 2
    .line 3
    invoke-virtual {p0}, Lio/objectbox/query/Query;->X()J

    .line 4
    .line 5
    .line 6
    move-result-wide v3

    .line 7
    const-wide/16 v5, 0x0

    .line 8
    .line 9
    const-wide/16 v7, 0x0

    .line 10
    .line 11
    move-object v0, p0

    .line 12
    invoke-virtual/range {v0 .. v8}, Lio/objectbox/query/Query;->nativeFind(JJJJ)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lio/objectbox/query/Query;->e:Lba/T;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    iget-object v3, p0, Lio/objectbox/query/Query;->e:Lba/T;

    .line 35
    .line 36
    invoke-interface {v3, v2}, Lba/T;->a(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-nez v2, :cond_0

    .line 41
    .line 42
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-virtual {p0, v0}, Lio/objectbox/query/Query;->e3(Ljava/util/List;)V

    .line 47
    .line 48
    .line 49
    iget-object v1, p0, Lio/objectbox/query/Query;->f:Ljava/util/Comparator;

    .line 50
    .line 51
    if-eqz v1, :cond_2

    .line 52
    .line 53
    invoke-static {v0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 54
    .line 55
    .line 56
    :cond_2
    return-object v0
.end method

.method public P2(Ljava/lang/Object;)V
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lio/objectbox/query/Query;->d:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lba/b;

    .line 22
    .line 23
    invoke-virtual {p0, p1, v1}, Lio/objectbox/query/Query;->T2(Ljava/lang/Object;Lba/b;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public P3()Lca/m;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lca/m<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lca/m;

    .line 5
    .line 6
    iget-object v1, p0, Lio/objectbox/query/Query;->c:Lba/V;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v0, v1, v2}, Lca/m;-><init>(Lca/b;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public Q3(Lca/f;)Lca/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lca/f;",
            ")",
            "Lca/m<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->P3()Lca/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lca/m;->e(Lca/f;)Lca/m;

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final synthetic R1(JJ)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 2
    .line 3
    invoke-virtual {p0}, Lio/objectbox/query/Query;->X()J

    .line 4
    .line 5
    .line 6
    move-result-wide v3

    .line 7
    move-object v0, p0

    .line 8
    move-wide v5, p1

    .line 9
    move-wide v7, p3

    .line 10
    invoke-virtual/range {v0 .. v8}, Lio/objectbox/query/Query;->nativeFind(JJJJ)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1}, Lio/objectbox/query/Query;->e3(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-object p1
.end method

.method public S0(JJ)[J
    .locals 8
    .annotation runtime Ljavax/annotation/Nonnull;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lio/objectbox/query/Query;->a:LS9/a;

    .line 5
    .line 6
    new-instance v7, Lba/G;

    .line 7
    .line 8
    move-object v1, v7

    .line 9
    move-object v2, p0

    .line 10
    move-wide v3, p1

    .line 11
    move-wide v5, p3

    .line 12
    invoke-direct/range {v1 .. v6}, Lba/G;-><init>(Lio/objectbox/query/Query;JJ)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v7}, LS9/a;->y(LZ9/a;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, [J

    .line 20
    .line 21
    return-object p1
.end method

.method public T2(Ljava/lang/Object;Lba/b;)V
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation runtime Ljavax/annotation/Nonnull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lba/b<",
            "TT;*>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lio/objectbox/query/Query;->d:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object p2, p2, Lba/b;->b:Lda/a;

    .line 6
    .line 7
    iget-object v0, p2, Lda/a;->e:LZ9/i;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0, p1}, LZ9/i;->s2(Ljava/lang/Object;)Lio/objectbox/relation/ToOne;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    invoke-virtual {p1}, Lio/objectbox/relation/ToOne;->f()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v0, p2, Lda/a;->f:LZ9/h;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-interface {v0, p1}, LZ9/h;->J(Ljava/lang/Object;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 36
    .line 37
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v1, "Relation info without relation getter: "

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p1

    .line 58
    :cond_2
    :goto_0
    return-void
.end method

.method public final synthetic V1()Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lio/objectbox/query/Query;->h:J

    .line 2
    .line 3
    invoke-virtual {p0}, Lio/objectbox/query/Query;->X()J

    .line 4
    .line 5
    .line 6
    move-result-wide v2

    .line 7
    invoke-virtual {p0, v0, v1, v2, v3}, Lio/objectbox/query/Query;->nativeFindFirst(JJ)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0}, Lio/objectbox/query/Query;->P2(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public final synthetic W1(J)Ljava/lang/Long;
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/query/Query;->h:J

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1, p1, p2}, Lio/objectbox/query/Query;->nativeFindFirstId(JJ)J

    .line 4
    .line 5
    .line 6
    move-result-wide p1

    .line 7
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public X()J
    .locals 2

    .line 1
    iget-object v0, p0, Lio/objectbox/query/Query;->a:LS9/a;

    .line 2
    .line 3
    invoke-static {v0}, LS9/j;->f(LS9/a;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public Y0()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lba/c;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljavax/annotation/Nonnull;
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1, v0, v1}, Lio/objectbox/query/Query;->c1(JJ)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public a0()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v0, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    invoke-virtual {p0, v0, v1}, Lio/objectbox/query/Query;->nativeToString(J)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public a3(Ljava/lang/Object;I)V
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation runtime Ljavax/annotation/Nonnull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;I)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lio/objectbox/query/Query;->d:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lba/b;

    .line 18
    .line 19
    iget v2, v1, Lba/b;->a:I

    .line 20
    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    if-ge p2, v2, :cond_0

    .line 24
    .line 25
    :cond_1
    invoke-virtual {p0, p1, v1}, Lio/objectbox/query/Query;->T2(Ljava/lang/Object;Lba/b;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    return-void
.end method

.method public c1(JJ)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ)",
            "Ljava/util/List<",
            "Lba/c;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljavax/annotation/Nonnull;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lio/objectbox/query/Query;->a:LS9/a;

    .line 5
    .line 6
    new-instance v7, Lba/I;

    .line 7
    .line 8
    move-object v1, v7

    .line 9
    move-object v2, p0

    .line 10
    move-wide v3, p1

    .line 11
    move-wide v5, p3

    .line 12
    invoke-direct/range {v1 .. v6}, Lba/I;-><init>(Lio/objectbox/query/Query;JJ)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v7}, LS9/a;->y(LZ9/a;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Ljava/util/List;

    .line 20
    .line 21
    return-object p1
.end method

.method public declared-synchronized close()V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lio/objectbox/query/Query;->c:Lba/V;

    .line 3
    .line 4
    invoke-virtual {v0}, Lba/V;->i()V

    .line 5
    .line 6
    .line 7
    iget-wide v0, p0, Lio/objectbox/query/Query;->h:J

    .line 8
    .line 9
    const-wide/16 v2, 0x0

    .line 10
    .line 11
    cmp-long v4, v0, v2

    .line 12
    .line 13
    if-eqz v4, :cond_0

    .line 14
    .line 15
    iget-wide v0, p0, Lio/objectbox/query/Query;->h:J

    .line 16
    .line 17
    iput-wide v2, p0, Lio/objectbox/query/Query;->h:J

    .line 18
    .line 19
    invoke-virtual {p0, v0, v1}, Lio/objectbox/query/Query;->nativeDestroy(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    :goto_0
    monitor-exit p0

    .line 26
    return-void

    .line 27
    :goto_1
    monitor-exit p0

    .line 28
    throw v0
.end method

.method public count()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lio/objectbox/query/Query;->p0()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lio/objectbox/query/Query;->a:LS9/a;

    .line 8
    .line 9
    new-instance v1, Lba/J;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Lba/J;-><init>(Lio/objectbox/query/Query;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, LS9/a;->y(LZ9/a;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/Long;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    return-wide v0
.end method

.method public d0()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v0, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    invoke-virtual {p0, v0, v1}, Lio/objectbox/query/Query;->nativeDescribeParameters(J)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public e3(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lio/objectbox/query/Query;->d:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {p0, v1, v0}, Lio/objectbox/query/Query;->a3(Ljava/lang/Object;I)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v0, v0, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void
.end method

.method public finalize()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->close()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final i0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lio/objectbox/query/Query;->f:Ljava/util/Comparator;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 7
    .line 8
    const-string v1, "Does not work with a sorting comparator. Only find() supports sorting with a comparator."

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public i3(LS9/m;D)Lio/objectbox/query/Query;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "*>;D)",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->Y0()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    invoke-virtual {p1}, LS9/m;->B()I

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    const/4 v5, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move-wide v6, p2

    .line 17
    invoke-virtual/range {v0 .. v7}, Lio/objectbox/query/Query;->nativeSetParameter(JIILjava/lang/String;D)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public final synthetic j2(JJJ)[J
    .locals 9

    .line 1
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-wide v3, p5

    .line 5
    move-wide v5, p1

    .line 6
    move-wide v7, p3

    .line 7
    invoke-virtual/range {v0 .. v8}, Lio/objectbox/query/Query;->nativeFindIds(JJJJ)[J

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final synthetic k2(JJJ)Ljava/util/List;
    .locals 9

    .line 1
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-wide v3, p5

    .line 5
    move-wide v5, p1

    .line 6
    move-wide v7, p3

    .line 7
    invoke-virtual/range {v0 .. v8}, Lio/objectbox/query/Query;->nativeFindIdsWithScores(JJJJ)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public k3(LS9/m;J)Lio/objectbox/query/Query;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "*>;J)",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->Y0()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    invoke-virtual {p1}, LS9/m;->B()I

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    const/4 v5, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move-wide v6, p2

    .line 17
    invoke-virtual/range {v0 .. v7}, Lio/objectbox/query/Query;->nativeSetParameter(JIILjava/lang/String;J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public l1()Lba/f;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lba/f<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Ljavax/annotation/Nonnull;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->t0()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lba/f;

    .line 5
    .line 6
    iget-object v1, p0, Lio/objectbox/query/Query;->a:LS9/a;

    .line 7
    .line 8
    invoke-virtual {p0}, Lio/objectbox/query/Query;->P0()[J

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct {v0, v1, v2, v3}, Lba/f;-><init>(LS9/a;[JZ)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public l3(LS9/m;Ljava/lang/String;)Lio/objectbox/query/Query;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "*>;",
            "Ljava/lang/String;",
            ")",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->Y0()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    invoke-virtual {p1}, LS9/m;->B()I

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    const/4 v5, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move-object v6, p2

    .line 17
    invoke-virtual/range {v0 .. v6}, Lio/objectbox/query/Query;->nativeSetParameter(JIILjava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public m3(LS9/m;Ljava/util/Date;)Lio/objectbox/query/Query;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "*>;",
            "Ljava/util/Date;",
            ")",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/util/Date;->getTime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0, p1, v0, v1}, Lio/objectbox/query/Query;->k3(LS9/m;J)Lio/objectbox/query/Query;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public n3(LS9/m;Z)Lio/objectbox/query/Query;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "*>;Z)",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    const-wide/16 v0, 0x1

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-wide/16 v0, 0x0

    .line 7
    .line 8
    :goto_0
    invoke-virtual {p0, p1, v0, v1}, Lio/objectbox/query/Query;->k3(LS9/m;J)Lio/objectbox/query/Query;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public native nativeClone(J)J
.end method

.method public native nativeCount(JJ)J
.end method

.method public native nativeDescribeParameters(J)Ljava/lang/String;
.end method

.method public native nativeDestroy(J)V
.end method

.method public native nativeFind(JJJJ)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJJ)",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public native nativeFindFirst(JJ)Ljava/lang/Object;
.end method

.method public native nativeFindFirstId(JJ)J
.end method

.method public native nativeFindIds(JJJJ)[J
.end method

.method public native nativeFindIdsWithScores(JJJJ)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJJ)",
            "Ljava/util/List<",
            "Lba/c;",
            ">;"
        }
    .end annotation
.end method

.method public native nativeFindUnique(JJ)Ljava/lang/Object;
.end method

.method public native nativeFindUniqueId(JJ)J
.end method

.method public native nativeFindWithScores(JJJJ)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJJ)",
            "Ljava/util/List<",
            "Lba/h<",
            "TT;>;>;"
        }
    .end annotation
.end method

.method public native nativeRemove(JJ)J
.end method

.method public native nativeSetParameter(JIILjava/lang/String;D)V
    .param p5    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public native nativeSetParameter(JIILjava/lang/String;J)V
    .param p5    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public native nativeSetParameter(JIILjava/lang/String;Ljava/lang/String;)V
    .param p5    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public native nativeSetParameter(JIILjava/lang/String;[B)V
    .param p5    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public native nativeSetParameter(JIILjava/lang/String;[F)V
    .param p5    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public native nativeSetParameters(JIILjava/lang/String;DD)V
    .param p5    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public native nativeSetParameters(JIILjava/lang/String;JJ)V
    .param p5    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public native nativeSetParameters(JIILjava/lang/String;[I)V
    .param p5    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public native nativeSetParameters(JIILjava/lang/String;[J)V
    .param p5    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public native nativeSetParameters(JIILjava/lang/String;[Ljava/lang/String;)V
    .param p5    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method public native nativeToString(J)Ljava/lang/String;
.end method

.method public o3(LS9/m;[B)Lio/objectbox/query/Query;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "*>;[B)",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->Y0()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    invoke-virtual {p1}, LS9/m;->B()I

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    const/4 v5, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move-object v6, p2

    .line 17
    invoke-virtual/range {v0 .. v6}, Lio/objectbox/query/Query;->nativeSetParameter(JIILjava/lang/String;[B)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public final p0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lio/objectbox/query/Query;->e:Lba/T;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 7
    .line 8
    const-string v1, "Does not work with a filter. Only find() and forEach() support filters."

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public p3(LS9/m;[F)Lio/objectbox/query/Query;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "*>;[F)",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->Y0()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    invoke-virtual {p1}, LS9/m;->B()I

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    const/4 v5, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move-object v6, p2

    .line 17
    invoke-virtual/range {v0 .. v6}, Lio/objectbox/query/Query;->nativeSetParameter(JIILjava/lang/String;[F)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public q1()Lba/f;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lba/f<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Ljavax/annotation/Nonnull;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->t0()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lba/f;

    .line 5
    .line 6
    iget-object v1, p0, Lio/objectbox/query/Query;->a:LS9/a;

    .line 7
    .line 8
    invoke-virtual {p0}, Lio/objectbox/query/Query;->P0()[J

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const/4 v3, 0x1

    .line 13
    invoke-direct {v0, v1, v2, v3}, Lba/f;-><init>(LS9/a;[JZ)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public q3(LS9/m;[I)Lio/objectbox/query/Query;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "*>;[I)",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->Y0()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    invoke-virtual {p1}, LS9/m;->B()I

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    const/4 v5, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move-object v6, p2

    .line 17
    invoke-virtual/range {v0 .. v6}, Lio/objectbox/query/Query;->nativeSetParameters(JIILjava/lang/String;[I)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public r3(LS9/m;[J)Lio/objectbox/query/Query;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "*>;[J)",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->Y0()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    invoke-virtual {p1}, LS9/m;->B()I

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    const/4 v5, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move-object v6, p2

    .line 17
    invoke-virtual/range {v0 .. v6}, Lio/objectbox/query/Query;->nativeSetParameters(JIILjava/lang/String;[J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public final synthetic s2()Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lio/objectbox/query/Query;->h:J

    .line 2
    .line 3
    invoke-virtual {p0}, Lio/objectbox/query/Query;->X()J

    .line 4
    .line 5
    .line 6
    move-result-wide v2

    .line 7
    invoke-virtual {p0, v0, v1, v2, v3}, Lio/objectbox/query/Query;->nativeFindUnique(JJ)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0}, Lio/objectbox/query/Query;->P2(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public s3(LS9/m;[Ljava/lang/String;)Lio/objectbox/query/Query;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "*>;[",
            "Ljava/lang/String;",
            ")",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->Y0()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    invoke-virtual {p1}, LS9/m;->B()I

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    const/4 v5, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move-object v6, p2

    .line 17
    invoke-virtual/range {v0 .. v6}, Lio/objectbox/query/Query;->nativeSetParameters(JIILjava/lang/String;[Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public final t0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->p0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lio/objectbox/query/Query;->i0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final synthetic t2(J)Ljava/lang/Long;
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/query/Query;->h:J

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1, p1, p2}, Lio/objectbox/query/Query;->nativeFindUniqueId(JJ)J

    .line 4
    .line 5
    .line 6
    move-result-wide p1

    .line 7
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public t3(Ljava/lang/String;D)Lio/objectbox/query/Query;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "D)",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v5, p1

    .line 10
    move-wide v6, p2

    .line 11
    invoke-virtual/range {v0 .. v7}, Lio/objectbox/query/Query;->nativeSetParameter(JIILjava/lang/String;D)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public u3(Ljava/lang/String;J)Lio/objectbox/query/Query;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J)",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v5, p1

    .line 10
    move-wide v6, p2

    .line 11
    invoke-virtual/range {v0 .. v7}, Lio/objectbox/query/Query;->nativeSetParameter(JIILjava/lang/String;J)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public final synthetic v2(JJ)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 2
    .line 3
    invoke-virtual {p0}, Lio/objectbox/query/Query;->X()J

    .line 4
    .line 5
    .line 6
    move-result-wide v3

    .line 7
    move-object v0, p0

    .line 8
    move-wide v5, p1

    .line 9
    move-wide v7, p3

    .line 10
    invoke-virtual/range {v0 .. v8}, Lio/objectbox/query/Query;->nativeFindWithScores(JJJJ)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object p2, p0, Lio/objectbox/query/Query;->d:Ljava/util/List;

    .line 15
    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    const/4 p2, 0x0

    .line 19
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result p3

    .line 23
    if-ge p2, p3, :cond_0

    .line 24
    .line 25
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    check-cast p3, Lba/h;

    .line 30
    .line 31
    invoke-virtual {p3}, Lba/h;->a()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    invoke-virtual {p0, p3, p2}, Lio/objectbox/query/Query;->a3(Ljava/lang/Object;I)V

    .line 36
    .line 37
    .line 38
    add-int/lit8 p2, p2, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-object p1
.end method

.method public v3(Ljava/lang/String;Ljava/lang/String;)Lio/objectbox/query/Query;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v5, p1

    .line 10
    move-object v6, p2

    .line 11
    invoke-virtual/range {v0 .. v6}, Lio/objectbox/query/Query;->nativeSetParameter(JIILjava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public w3(Ljava/lang/String;Ljava/util/Date;)Lio/objectbox/query/Query;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Date;",
            ")",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/util/Date;->getTime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0, p1, v0, v1}, Lio/objectbox/query/Query;->u3(Ljava/lang/String;J)Lio/objectbox/query/Query;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final synthetic x2(Lba/S;)V
    .locals 5

    .line 1
    new-instance v0, Lba/f;

    .line 2
    .line 3
    iget-object v1, p0, Lio/objectbox/query/Query;->a:LS9/a;

    .line 4
    .line 5
    invoke-virtual {p0}, Lio/objectbox/query/Query;->P0()[J

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v0, v1, v2, v3}, Lba/f;-><init>(LS9/a;[JZ)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Lba/f;->size()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    :goto_0
    if-ge v3, v1, :cond_3

    .line 18
    .line 19
    invoke-virtual {v0, v3}, Lba/f;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    if-eqz v2, :cond_2

    .line 24
    .line 25
    iget-object v4, p0, Lio/objectbox/query/Query;->e:Lba/T;

    .line 26
    .line 27
    if-eqz v4, :cond_0

    .line 28
    .line 29
    invoke-interface {v4, v2}, Lba/T;->a(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-nez v4, :cond_0

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    iget-object v4, p0, Lio/objectbox/query/Query;->d:Ljava/util/List;

    .line 37
    .line 38
    if-eqz v4, :cond_1

    .line 39
    .line 40
    invoke-virtual {p0, v2, v3}, Lio/objectbox/query/Query;->a3(Ljava/lang/Object;I)V

    .line 41
    .line 42
    .line 43
    :cond_1
    :try_start_0
    invoke-interface {p1, v2}, Lba/S;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catch Lba/a; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string v0, "Internal error: data object was null"

    .line 52
    .line 53
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1

    .line 57
    :catch_0
    :cond_3
    return-void
.end method

.method public x3(Ljava/lang/String;Z)Lio/objectbox/query/Query;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z)",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    const-wide/16 v0, 0x1

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-wide/16 v0, 0x0

    .line 7
    .line 8
    :goto_0
    invoke-virtual {p0, p1, v0, v1}, Lio/objectbox/query/Query;->u3(Ljava/lang/String;J)Lio/objectbox/query/Query;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public y0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Ljavax/annotation/Nonnull;
    .end annotation

    .line 1
    new-instance v0, Lba/O;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lba/O;-><init>(Lio/objectbox/query/Query;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lio/objectbox/query/Query;->D(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/util/List;

    .line 11
    .line 12
    return-object v0
.end method

.method public y1()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->p0()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lba/L;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lba/L;-><init>(Lio/objectbox/query/Query;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lio/objectbox/query/Query;->D(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public y3(Ljava/lang/String;[B)Lio/objectbox/query/Query;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[B)",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v5, p1

    .line 10
    move-object v6, p2

    .line 11
    invoke-virtual/range {v0 .. v6}, Lio/objectbox/query/Query;->nativeSetParameter(JIILjava/lang/String;[B)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public final synthetic z2(J)Ljava/lang/Long;
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/query/Query;->h:J

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1, p1, p2}, Lio/objectbox/query/Query;->nativeRemove(JJ)J

    .line 4
    .line 5
    .line 6
    move-result-wide p1

    .line 7
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public z3(Ljava/lang/String;[F)Lio/objectbox/query/Query;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[F)",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/Query;->H()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/Query;->h:J

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v5, p1

    .line 10
    move-object v6, p2

    .line 11
    invoke-virtual/range {v0 .. v6}, Lio/objectbox/query/Query;->nativeSetParameter(JIILjava/lang/String;[F)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method
