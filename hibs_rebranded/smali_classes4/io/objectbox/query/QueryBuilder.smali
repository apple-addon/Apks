.class public Lio/objectbox/query/QueryBuilder;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/objectbox/query/QueryBuilder$a;,
        Lio/objectbox/query/QueryBuilder$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field public static final k:I = 0x1

.field public static final l:I = 0x2

.field public static final m:I = 0x8

.field public static final n:I = 0x10

.field public static final o:I = 0x4


# instance fields
.field public final a:LS9/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS9/a<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:J

.field public c:J

.field public d:J

.field public e:J

.field public f:Lio/objectbox/query/QueryBuilder$a;

.field public g:Ljava/util/List;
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

.field public h:Lba/T;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lba/T<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public i:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public final j:Z


# direct methods
.method public constructor <init>(JJ)V
    .locals 1

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    sget-object v0, Lio/objectbox/query/QueryBuilder$a;->a:Lio/objectbox/query/QueryBuilder$a;

    iput-object v0, p0, Lio/objectbox/query/QueryBuilder;->f:Lio/objectbox/query/QueryBuilder$a;

    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lio/objectbox/query/QueryBuilder;->a:LS9/a;

    .line 11
    iput-wide p1, p0, Lio/objectbox/query/QueryBuilder;->b:J

    .line 12
    iput-wide p3, p0, Lio/objectbox/query/QueryBuilder;->c:J

    const/4 p1, 0x1

    .line 13
    iput-boolean p1, p0, Lio/objectbox/query/QueryBuilder;->j:Z

    return-void
.end method

.method public constructor <init>(LS9/a;JLjava/lang/String;)V
    .locals 1
    .annotation build LV9/c;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/a<",
            "TT;>;J",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Lio/objectbox/query/QueryBuilder$a;->a:Lio/objectbox/query/QueryBuilder$a;

    iput-object v0, p0, Lio/objectbox/query/QueryBuilder;->f:Lio/objectbox/query/QueryBuilder$a;

    .line 3
    iput-object p1, p0, Lio/objectbox/query/QueryBuilder;->a:LS9/a;

    .line 4
    iput-wide p2, p0, Lio/objectbox/query/QueryBuilder;->b:J

    .line 5
    invoke-direct {p0, p2, p3, p4}, Lio/objectbox/query/QueryBuilder;->nativeCreate(JLjava/lang/String;)J

    move-result-wide p1

    iput-wide p1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    const-wide/16 p3, 0x0

    cmp-long v0, p1, p3

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    .line 6
    iput-boolean p1, p0, Lio/objectbox/query/QueryBuilder;->j:Z

    return-void

    .line 7
    :cond_0
    new-instance p1, Lio/objectbox/exception/DbException;

    const-string p2, "Could not create native query builder"

    invoke-direct {p1, p2}, Lio/objectbox/exception/DbException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private native nativeBetween(JIDD)J
.end method

.method private native nativeBetween(JIJJ)J
.end method

.method private native nativeBuild(J)J
.end method

.method private native nativeCombine(JJJZ)J
.end method

.method private native nativeContains(JILjava/lang/String;Z)J
.end method

.method private native nativeContainsElement(JILjava/lang/String;Z)J
.end method

.method private native nativeCreate(JLjava/lang/String;)J
.end method

.method private native nativeDestroy(J)V
.end method

.method private native nativeEndsWith(JILjava/lang/String;Z)J
.end method

.method private native nativeEqual(JIJ)J
.end method

.method private native nativeEqual(JILjava/lang/String;Z)J
.end method

.method private native nativeEqual(JI[B)J
.end method

.method private native nativeEqualKeyValue(JILjava/lang/String;D)J
.end method

.method private native nativeEqualKeyValue(JILjava/lang/String;J)J
.end method

.method private native nativeEqualKeyValue(JILjava/lang/String;Ljava/lang/String;Z)J
.end method

.method private native nativeGreater(JIDZ)J
.end method

.method private native nativeGreater(JIJZ)J
.end method

.method private native nativeGreater(JILjava/lang/String;ZZ)J
.end method

.method private native nativeGreater(JI[BZ)J
.end method

.method private native nativeGreaterEqualsKeyValue(JILjava/lang/String;D)J
.end method

.method private native nativeGreaterEqualsKeyValue(JILjava/lang/String;J)J
.end method

.method private native nativeGreaterEqualsKeyValue(JILjava/lang/String;Ljava/lang/String;Z)J
.end method

.method private native nativeGreaterKeyValue(JILjava/lang/String;D)J
.end method

.method private native nativeGreaterKeyValue(JILjava/lang/String;J)J
.end method

.method private native nativeGreaterKeyValue(JILjava/lang/String;Ljava/lang/String;Z)J
.end method

.method private native nativeIn(JI[IZ)J
.end method

.method private native nativeIn(JI[JZ)J
.end method

.method private native nativeIn(JI[Ljava/lang/String;Z)J
.end method

.method private native nativeLess(JIDZ)J
.end method

.method private native nativeLess(JIJZ)J
.end method

.method private native nativeLess(JILjava/lang/String;ZZ)J
.end method

.method private native nativeLess(JI[BZ)J
.end method

.method private native nativeLessEqualsKeyValue(JILjava/lang/String;D)J
.end method

.method private native nativeLessEqualsKeyValue(JILjava/lang/String;J)J
.end method

.method private native nativeLessEqualsKeyValue(JILjava/lang/String;Ljava/lang/String;Z)J
.end method

.method private native nativeLessKeyValue(JILjava/lang/String;D)J
.end method

.method private native nativeLessKeyValue(JILjava/lang/String;J)J
.end method

.method private native nativeLessKeyValue(JILjava/lang/String;Ljava/lang/String;Z)J
.end method

.method private native nativeLink(JJIIIIZ)J
.end method

.method private native nativeNearestNeighborsF32(JI[FI)J
.end method

.method private native nativeNotEqual(JIJ)J
.end method

.method private native nativeNotEqual(JILjava/lang/String;Z)J
.end method

.method private native nativeNotNull(JI)J
.end method

.method private native nativeNull(JI)J
.end method

.method private native nativeOrder(JII)V
.end method

.method private native nativeRelationCount(JJIII)J
.end method

.method private native nativeSetParameterAlias(JLjava/lang/String;)V
.end method

.method private native nativeStartsWith(JILjava/lang/String;Z)J
.end method


# virtual methods
.method public A(Lba/T;)Lio/objectbox/query/QueryBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lba/T<",
            "TT;>;)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->H0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lio/objectbox/query/QueryBuilder;->h:Lba/T;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iput-object p1, p0, Lio/objectbox/query/QueryBuilder;->h:Lba/T;

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 12
    .line 13
    const-string v0, "A filter was already defined, you can only assign one filter"

    .line 14
    .line 15
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p1
.end method

.method public A0(LS9/m;I)Lio/objectbox/query/QueryBuilder;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;I)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->H0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->i()V

    .line 8
    .line 9
    .line 10
    iget-wide v0, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 11
    .line 12
    invoke-virtual {p1}, LS9/m;->B()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-direct {p0, v0, v1, p1, p2}, Lio/objectbox/query/QueryBuilder;->nativeOrder(JII)V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public B(LS9/m;D)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;D)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    const/4 v6, 0x0

    .line 11
    move-object v0, p0

    .line 12
    move-wide v4, p2

    .line 13
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeGreater(JIDZ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public B0(LS9/m;)Lio/objectbox/query/QueryBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lio/objectbox/query/QueryBuilder;->A0(LS9/m;I)Lio/objectbox/query/QueryBuilder;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public C(LS9/m;J)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;J)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    const/4 v6, 0x0

    .line 11
    move-object v0, p0

    .line 12
    move-wide v4, p2

    .line 13
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeGreater(JIJZ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public C0(Ljava/lang/String;)Lio/objectbox/query/QueryBuilder;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v0, p0, Lio/objectbox/query/QueryBuilder;->e:J

    .line 5
    .line 6
    const-wide/16 v2, 0x0

    .line 7
    .line 8
    cmp-long v4, v0, v2

    .line 9
    .line 10
    if-eqz v4, :cond_0

    .line 11
    .line 12
    invoke-direct {p0, v0, v1, p1}, Lio/objectbox/query/QueryBuilder;->nativeSetParameterAlias(JLjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "No previous condition. Before you can assign an alias, you must first have a condition."

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1
.end method

.method public D(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    sget-object p1, Lio/objectbox/query/QueryBuilder$b;->b:Lio/objectbox/query/QueryBuilder$b;

    .line 11
    .line 12
    if-ne p3, p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    const/4 v5, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    :goto_0
    const/4 v6, 0x0

    .line 20
    move-object v0, p0

    .line 21
    move-object v4, p2

    .line 22
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeGreater(JILjava/lang/String;ZZ)J

    .line 23
    .line 24
    .line 25
    move-result-wide p1

    .line 26
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 27
    .line 28
    .line 29
    return-object p0
.end method

.method public D0(Lda/a;I)Lio/objectbox/query/QueryBuilder;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lda/a<",
            "TT;*>;I)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    iget-wide v3, p0, Lio/objectbox/query/QueryBuilder;->b:J

    .line 7
    .line 8
    iget-object v0, p1, Lda/a;->b:LS9/h;

    .line 9
    .line 10
    invoke-interface {v0}, LS9/h;->Y0()I

    .line 11
    .line 12
    .line 13
    move-result v5

    .line 14
    iget-object p1, p1, Lda/a;->c:LS9/m;

    .line 15
    .line 16
    iget v6, p1, LS9/m;->c:I

    .line 17
    .line 18
    move-object v0, p0

    .line 19
    move v7, p2

    .line 20
    invoke-direct/range {v0 .. v7}, Lio/objectbox/query/QueryBuilder;->nativeRelationCount(JJIII)J

    .line 21
    .line 22
    .line 23
    move-result-wide p1

    .line 24
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public E(LS9/m;Ljava/util/Date;)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/util/Date;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    invoke-virtual {p2}, Ljava/util/Date;->getTime()J

    .line 11
    .line 12
    .line 13
    move-result-wide v4

    .line 14
    const/4 v6, 0x0

    .line 15
    move-object v0, p0

    .line 16
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeGreater(JIJZ)J

    .line 17
    .line 18
    .line 19
    move-result-wide p1

    .line 20
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public E0(Ljava/util/Comparator;)Lio/objectbox/query/QueryBuilder;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Comparator<",
            "TT;>;)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lio/objectbox/query/QueryBuilder;->i:Ljava/util/Comparator;

    .line 2
    .line 3
    return-object p0
.end method

.method public F(LS9/m;[B)Lio/objectbox/query/QueryBuilder;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;[B)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    const/4 v5, 0x0

    .line 11
    move-object v0, p0

    .line 12
    move-object v4, p2

    .line 13
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/QueryBuilder;->nativeGreater(JI[BZ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public F0(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    sget-object p1, Lio/objectbox/query/QueryBuilder$b;->b:Lio/objectbox/query/QueryBuilder$b;

    .line 11
    .line 12
    if-ne p3, p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    const/4 v5, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    :goto_0
    move-object v0, p0

    .line 20
    move-object v4, p2

    .line 21
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/QueryBuilder;->nativeStartsWith(JILjava/lang/String;Z)J

    .line 22
    .line 23
    .line 24
    move-result-wide p1

    .line 25
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 26
    .line 27
    .line 28
    return-object p0
.end method

.method public G(LS9/m;Ljava/lang/String;D)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "D)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    move-object v0, p0

    .line 11
    move-object v4, p2

    .line 12
    move-wide v5, p3

    .line 13
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeGreaterKeyValue(JILjava/lang/String;D)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public final G0()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lio/objectbox/query/QueryBuilder;->c:J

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
    const-string v1, "This QueryBuilder has already been closed. Please use a new instance."

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0
.end method

.method public H(LS9/m;Ljava/lang/String;J)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "J)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    move-object v0, p0

    .line 11
    move-object v4, p2

    .line 12
    move-wide v5, p3

    .line 13
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeGreaterKeyValue(JILjava/lang/String;J)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public final H0()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lio/objectbox/query/QueryBuilder;->j:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v1, "This call is not supported on sub query builders (links)"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public I(LS9/m;Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    sget-object p1, Lio/objectbox/query/QueryBuilder$b;->b:Lio/objectbox/query/QueryBuilder$b;

    .line 11
    .line 12
    if-ne p4, p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    const/4 v6, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    const/4 v6, 0x0

    .line 19
    :goto_0
    move-object v0, p0

    .line 20
    move-object v4, p2

    .line 21
    move-object v5, p3

    .line 22
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeGreaterKeyValue(JILjava/lang/String;Ljava/lang/String;Z)J

    .line 23
    .line 24
    .line 25
    move-result-wide p1

    .line 26
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 27
    .line 28
    .line 29
    return-object p0
.end method

.method public J(LS9/m;D)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;D)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    const/4 v6, 0x1

    .line 11
    move-object v0, p0

    .line 12
    move-wide v4, p2

    .line 13
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeGreater(JIDZ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public K(LS9/m;J)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;J)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    const/4 v6, 0x1

    .line 11
    move-object v0, p0

    .line 12
    move-wide v4, p2

    .line 13
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeGreater(JIJZ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public L(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    sget-object p1, Lio/objectbox/query/QueryBuilder$b;->b:Lio/objectbox/query/QueryBuilder$b;

    .line 11
    .line 12
    if-ne p3, p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    const/4 v5, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    :goto_0
    const/4 v6, 0x1

    .line 20
    move-object v0, p0

    .line 21
    move-object v4, p2

    .line 22
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeGreater(JILjava/lang/String;ZZ)J

    .line 23
    .line 24
    .line 25
    move-result-wide p1

    .line 26
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 27
    .line 28
    .line 29
    return-object p0
.end method

.method public M(LS9/m;Ljava/util/Date;)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/util/Date;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    invoke-virtual {p2}, Ljava/util/Date;->getTime()J

    .line 11
    .line 12
    .line 13
    move-result-wide v4

    .line 14
    const/4 v6, 0x1

    .line 15
    move-object v0, p0

    .line 16
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeGreater(JIJZ)J

    .line 17
    .line 18
    .line 19
    move-result-wide p1

    .line 20
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public N(LS9/m;[B)Lio/objectbox/query/QueryBuilder;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;[B)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    const/4 v5, 0x1

    .line 11
    move-object v0, p0

    .line 12
    move-object v4, p2

    .line 13
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/QueryBuilder;->nativeGreater(JI[BZ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public O(LS9/m;Ljava/lang/String;D)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "D)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    move-object v0, p0

    .line 11
    move-object v4, p2

    .line 12
    move-wide v5, p3

    .line 13
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeGreaterEqualsKeyValue(JILjava/lang/String;D)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public P(LS9/m;Ljava/lang/String;J)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "J)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    move-object v0, p0

    .line 11
    move-object v4, p2

    .line 12
    move-wide v5, p3

    .line 13
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeGreaterEqualsKeyValue(JILjava/lang/String;J)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public Q(LS9/m;Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    sget-object p1, Lio/objectbox/query/QueryBuilder$b;->b:Lio/objectbox/query/QueryBuilder$b;

    .line 11
    .line 12
    if-ne p4, p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    const/4 v6, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    const/4 v6, 0x0

    .line 19
    :goto_0
    move-object v0, p0

    .line 20
    move-object v4, p2

    .line 21
    move-object v5, p3

    .line 22
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeGreaterEqualsKeyValue(JILjava/lang/String;Ljava/lang/String;Z)J

    .line 23
    .line 24
    .line 25
    move-result-wide p1

    .line 26
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 27
    .line 28
    .line 29
    return-object p0
.end method

.method public R(LS9/m;[I)Lio/objectbox/query/QueryBuilder;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;[I)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    const/4 v5, 0x0

    .line 11
    move-object v0, p0

    .line 12
    move-object v4, p2

    .line 13
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/QueryBuilder;->nativeIn(JI[IZ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public S(LS9/m;[J)Lio/objectbox/query/QueryBuilder;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;[J)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    const/4 v5, 0x0

    .line 11
    move-object v0, p0

    .line 12
    move-object v4, p2

    .line 13
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/QueryBuilder;->nativeIn(JI[JZ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public T(LS9/m;[Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;[",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    sget-object p1, Lio/objectbox/query/QueryBuilder$b;->b:Lio/objectbox/query/QueryBuilder$b;

    .line 11
    .line 12
    if-ne p3, p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    const/4 v5, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    :goto_0
    move-object v0, p0

    .line 20
    move-object v4, p2

    .line 21
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/QueryBuilder;->nativeIn(JI[Ljava/lang/String;Z)J

    .line 22
    .line 23
    .line 24
    move-result-wide p1

    .line 25
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 26
    .line 27
    .line 28
    return-object p0
.end method

.method public U(JJ)V
    .locals 8
    .annotation build LV9/c;
    .end annotation

    .line 1
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 2
    .line 3
    const/4 v7, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-wide v3, p1

    .line 6
    move-wide v5, p3

    .line 7
    invoke-direct/range {v0 .. v7}, Lio/objectbox/query/QueryBuilder;->nativeCombine(JJJZ)J

    .line 8
    .line 9
    .line 10
    move-result-wide p1

    .line 11
    iput-wide p1, p0, Lio/objectbox/query/QueryBuilder;->d:J

    .line 12
    .line 13
    return-void
.end method

.method public V()J
    .locals 2
    .annotation build LV9/c;
    .end annotation

    .line 1
    iget-wide v0, p0, Lio/objectbox/query/QueryBuilder;->d:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public W(JJ)V
    .locals 8
    .annotation build LV9/c;
    .end annotation

    .line 1
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 2
    .line 3
    const/4 v7, 0x1

    .line 4
    move-object v0, p0

    .line 5
    move-wide v3, p1

    .line 6
    move-wide v5, p3

    .line 7
    invoke-direct/range {v0 .. v7}, Lio/objectbox/query/QueryBuilder;->nativeCombine(JJJZ)J

    .line 8
    .line 9
    .line 10
    move-result-wide p1

    .line 11
    iput-wide p1, p0, Lio/objectbox/query/QueryBuilder;->d:J

    .line 12
    .line 13
    return-void
.end method

.method public X(LS9/m;)Lio/objectbox/query/QueryBuilder;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v0, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-direct {p0, v0, v1, p1}, Lio/objectbox/query/QueryBuilder;->nativeNull(JI)J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    invoke-virtual {p0, v0, v1}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public Y(LS9/m;D)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;D)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    const/4 v6, 0x0

    .line 11
    move-object v0, p0

    .line 12
    move-wide v4, p2

    .line 13
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeLess(JIDZ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public Z(LS9/m;J)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;J)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    const/4 v6, 0x0

    .line 11
    move-object v0, p0

    .line 12
    move-wide v4, p2

    .line 13
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeLess(JIJZ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public a()Lio/objectbox/query/QueryBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lio/objectbox/query/QueryBuilder$a;->b:Lio/objectbox/query/QueryBuilder$a;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lio/objectbox/query/QueryBuilder;->k(Lio/objectbox/query/QueryBuilder$a;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public a0(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    sget-object p1, Lio/objectbox/query/QueryBuilder$b;->b:Lio/objectbox/query/QueryBuilder$b;

    .line 11
    .line 12
    if-ne p3, p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    const/4 v5, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    :goto_0
    const/4 v6, 0x0

    .line 20
    move-object v0, p0

    .line 21
    move-object v4, p2

    .line 22
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeLess(JILjava/lang/String;ZZ)J

    .line 23
    .line 24
    .line 25
    move-result-wide p1

    .line 26
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 27
    .line 28
    .line 29
    return-object p0
.end method

.method public b(Lba/P;)Lio/objectbox/query/QueryBuilder;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lba/P<",
            "TT;>;)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    check-cast p1, Lba/Q;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lba/Q;->c(Lio/objectbox/query/QueryBuilder;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public b0(LS9/m;Ljava/util/Date;)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/util/Date;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    invoke-virtual {p2}, Ljava/util/Date;->getTime()J

    .line 11
    .line 12
    .line 13
    move-result-wide v4

    .line 14
    const/4 v6, 0x0

    .line 15
    move-object v0, p0

    .line 16
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeLess(JIJZ)J

    .line 17
    .line 18
    .line 19
    move-result-wide p1

    .line 20
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public c(Lda/a;)Lio/objectbox/query/QueryBuilder;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TARGET:",
            "Ljava/lang/Object;",
            ">(",
            "Lda/a<",
            "TTARGET;*>;)",
            "Lio/objectbox/query/QueryBuilder<",
            "TTARGET;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lda/a;->a()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p1, Lda/a;->a:LS9/h;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {p0, p1, v0, v0, v1}, Lio/objectbox/query/QueryBuilder;->p0(Lda/a;LS9/h;LS9/h;Z)Lio/objectbox/query/QueryBuilder;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 16
    .line 17
    const-string v0, "Double backlink: The relation is already a backlink, please use a regular link on the original relation instead."

    .line 18
    .line 19
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public c0(LS9/m;[B)Lio/objectbox/query/QueryBuilder;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;[B)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    const/4 v5, 0x0

    .line 11
    move-object v0, p0

    .line 12
    move-object v4, p2

    .line 13
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/QueryBuilder;->nativeLess(JI[BZ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public d(LS9/m;DD)Lio/objectbox/query/QueryBuilder;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;DD)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    move-object v0, p0

    .line 11
    move-wide v4, p2

    .line 12
    move-wide v6, p4

    .line 13
    invoke-direct/range {v0 .. v7}, Lio/objectbox/query/QueryBuilder;->nativeBetween(JIDD)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public d0(LS9/m;Ljava/lang/String;D)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "D)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    move-object v0, p0

    .line 11
    move-object v4, p2

    .line 12
    move-wide v5, p3

    .line 13
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeLessKeyValue(JILjava/lang/String;D)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public e(LS9/m;JJ)Lio/objectbox/query/QueryBuilder;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;JJ)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    move-object v0, p0

    .line 11
    move-wide v4, p2

    .line 12
    move-wide v6, p4

    .line 13
    invoke-direct/range {v0 .. v7}, Lio/objectbox/query/QueryBuilder;->nativeBetween(JIJJ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public e0(LS9/m;Ljava/lang/String;J)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "J)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    move-object v0, p0

    .line 11
    move-object v4, p2

    .line 12
    move-wide v5, p3

    .line 13
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeLessKeyValue(JILjava/lang/String;J)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public f(LS9/m;Ljava/util/Date;Ljava/util/Date;)Lio/objectbox/query/QueryBuilder;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/util/Date;",
            "Ljava/util/Date;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    invoke-virtual {p2}, Ljava/util/Date;->getTime()J

    .line 11
    .line 12
    .line 13
    move-result-wide v4

    .line 14
    invoke-virtual {p3}, Ljava/util/Date;->getTime()J

    .line 15
    .line 16
    .line 17
    move-result-wide v6

    .line 18
    move-object v0, p0

    .line 19
    invoke-direct/range {v0 .. v7}, Lio/objectbox/query/QueryBuilder;->nativeBetween(JIJJ)J

    .line 20
    .line 21
    .line 22
    move-result-wide p1

    .line 23
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 24
    .line 25
    .line 26
    return-object p0
.end method

.method public f0(LS9/m;Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    sget-object p1, Lio/objectbox/query/QueryBuilder$b;->b:Lio/objectbox/query/QueryBuilder$b;

    .line 11
    .line 12
    if-ne p4, p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    const/4 v6, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    const/4 v6, 0x0

    .line 19
    :goto_0
    move-object v0, p0

    .line 20
    move-object v4, p2

    .line 21
    move-object v5, p3

    .line 22
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeLessKeyValue(JILjava/lang/String;Ljava/lang/String;Z)J

    .line 23
    .line 24
    .line 25
    move-result-wide p1

    .line 26
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 27
    .line 28
    .line 29
    return-object p0
.end method

.method public finalize()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->j()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public g()Lio/objectbox/query/Query;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/objectbox/query/Query<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->H0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lio/objectbox/query/QueryBuilder;->f:Lio/objectbox/query/QueryBuilder$a;

    .line 8
    .line 9
    sget-object v1, Lio/objectbox/query/QueryBuilder$a;->a:Lio/objectbox/query/QueryBuilder$a;

    .line 10
    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    iget-wide v0, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 14
    .line 15
    invoke-direct {p0, v0, v1}, Lio/objectbox/query/QueryBuilder;->nativeBuild(J)J

    .line 16
    .line 17
    .line 18
    move-result-wide v4

    .line 19
    const-wide/16 v0, 0x0

    .line 20
    .line 21
    cmp-long v2, v4, v0

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    new-instance v0, Lio/objectbox/query/Query;

    .line 26
    .line 27
    iget-object v3, p0, Lio/objectbox/query/QueryBuilder;->a:LS9/a;

    .line 28
    .line 29
    iget-object v6, p0, Lio/objectbox/query/QueryBuilder;->g:Ljava/util/List;

    .line 30
    .line 31
    iget-object v7, p0, Lio/objectbox/query/QueryBuilder;->h:Lba/T;

    .line 32
    .line 33
    iget-object v8, p0, Lio/objectbox/query/QueryBuilder;->i:Ljava/util/Comparator;

    .line 34
    .line 35
    move-object v2, v0

    .line 36
    invoke-direct/range {v2 .. v8}, Lio/objectbox/query/Query;-><init>(LS9/a;JLjava/util/List;Lba/T;Ljava/util/Comparator;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->j()V

    .line 40
    .line 41
    .line 42
    return-object v0

    .line 43
    :cond_0
    new-instance v0, Lio/objectbox/exception/DbException;

    .line 44
    .line 45
    const-string v1, "Could not create native query"

    .line 46
    .line 47
    invoke-direct {v0, v1}, Lio/objectbox/exception/DbException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw v0

    .line 51
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string v1, "Incomplete logic condition. Use or()/and() between two conditions only."

    .line 54
    .line 55
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw v0
.end method

.method public g0(LS9/m;D)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;D)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    const/4 v6, 0x1

    .line 11
    move-object v0, p0

    .line 12
    move-wide v4, p2

    .line 13
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeLess(JIDZ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public final h(J)V
    .locals 10

    .line 1
    iget-object v0, p0, Lio/objectbox/query/QueryBuilder;->f:Lio/objectbox/query/QueryBuilder$a;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/QueryBuilder$a;->a:Lio/objectbox/query/QueryBuilder$a;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    sget-object v2, Lio/objectbox/query/QueryBuilder$a;->c:Lio/objectbox/query/QueryBuilder$a;

    .line 8
    .line 9
    if-ne v0, v2, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    const/4 v9, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    const/4 v9, 0x0

    .line 16
    :goto_0
    iget-wide v3, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 17
    .line 18
    iget-wide v5, p0, Lio/objectbox/query/QueryBuilder;->d:J

    .line 19
    .line 20
    move-object v2, p0

    .line 21
    move-wide v7, p1

    .line 22
    invoke-direct/range {v2 .. v9}, Lio/objectbox/query/QueryBuilder;->nativeCombine(JJJZ)J

    .line 23
    .line 24
    .line 25
    move-result-wide v2

    .line 26
    iput-wide v2, p0, Lio/objectbox/query/QueryBuilder;->d:J

    .line 27
    .line 28
    iput-object v1, p0, Lio/objectbox/query/QueryBuilder;->f:Lio/objectbox/query/QueryBuilder$a;

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    iput-wide p1, p0, Lio/objectbox/query/QueryBuilder;->d:J

    .line 32
    .line 33
    :goto_1
    iput-wide p1, p0, Lio/objectbox/query/QueryBuilder;->e:J

    .line 34
    .line 35
    return-void
.end method

.method public h0(LS9/m;J)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;J)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    const/4 v6, 0x1

    .line 11
    move-object v0, p0

    .line 12
    move-wide v4, p2

    .line 13
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeLess(JIJZ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public final i()V
    .locals 2

    .line 1
    iget-object v0, p0, Lio/objectbox/query/QueryBuilder;->f:Lio/objectbox/query/QueryBuilder$a;

    .line 2
    .line 3
    sget-object v1, Lio/objectbox/query/QueryBuilder$a;->a:Lio/objectbox/query/QueryBuilder$a;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string v1, "Another operator is pending. Use operators like and() and or() only between two conditions."

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw v0
.end method

.method public i0(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    sget-object p1, Lio/objectbox/query/QueryBuilder$b;->b:Lio/objectbox/query/QueryBuilder$b;

    .line 11
    .line 12
    if-ne p3, p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    const/4 v5, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    :goto_0
    const/4 v6, 0x1

    .line 20
    move-object v0, p0

    .line 21
    move-object v4, p2

    .line 22
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeLess(JILjava/lang/String;ZZ)J

    .line 23
    .line 24
    .line 25
    move-result-wide p1

    .line 26
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 27
    .line 28
    .line 29
    return-object p0
.end method

.method public declared-synchronized j()V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    cmp-long v4, v0, v2

    .line 7
    .line 8
    if-eqz v4, :cond_0

    .line 9
    .line 10
    iput-wide v2, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 11
    .line 12
    iget-boolean v2, p0, Lio/objectbox/query/QueryBuilder;->j:Z

    .line 13
    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    invoke-direct {p0, v0, v1}, Lio/objectbox/query/QueryBuilder;->nativeDestroy(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit p0

    .line 23
    return-void

    .line 24
    :goto_1
    monitor-exit p0

    .line 25
    throw v0
.end method

.method public j0(LS9/m;Ljava/util/Date;)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/util/Date;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    invoke-virtual {p2}, Ljava/util/Date;->getTime()J

    .line 11
    .line 12
    .line 13
    move-result-wide v4

    .line 14
    const/4 v6, 0x1

    .line 15
    move-object v0, p0

    .line 16
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeLess(JIJZ)J

    .line 17
    .line 18
    .line 19
    move-result-wide p1

    .line 20
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public final k(Lio/objectbox/query/QueryBuilder$a;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v0, p0, Lio/objectbox/query/QueryBuilder;->d:J

    .line 5
    .line 6
    const-wide/16 v2, 0x0

    .line 7
    .line 8
    cmp-long v4, v0, v2

    .line 9
    .line 10
    if-eqz v4, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->i()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lio/objectbox/query/QueryBuilder;->f:Lio/objectbox/query/QueryBuilder$a;

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string v0, "No previous condition. Use operators like and() and or() only between two conditions."

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public k0(LS9/m;[B)Lio/objectbox/query/QueryBuilder;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;[B)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    const/4 v5, 0x1

    .line 11
    move-object v0, p0

    .line 12
    move-object v4, p2

    .line 13
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/QueryBuilder;->nativeLess(JI[BZ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public l(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p1, LS9/m;->d:Ljava/lang/Class;

    .line 2
    .line 3
    const-class v1, [Ljava/lang/String;

    .line 4
    .line 5
    if-eq v1, v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 8
    .line 9
    .line 10
    iget-wide v3, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 11
    .line 12
    invoke-virtual {p1}, LS9/m;->B()I

    .line 13
    .line 14
    .line 15
    move-result v5

    .line 16
    sget-object p1, Lio/objectbox/query/QueryBuilder$b;->b:Lio/objectbox/query/QueryBuilder$b;

    .line 17
    .line 18
    if-ne p3, p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    const/4 v7, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    const/4 v7, 0x0

    .line 25
    :goto_0
    move-object v2, p0

    .line 26
    move-object v6, p2

    .line 27
    invoke-direct/range {v2 .. v7}, Lio/objectbox/query/QueryBuilder;->nativeContains(JILjava/lang/String;Z)J

    .line 28
    .line 29
    .line 30
    move-result-wide p1

    .line 31
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 32
    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 36
    .line 37
    const-string p2, "For String[] only containsElement() is supported at this time."

    .line 38
    .line 39
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p1
.end method

.method public l0(LS9/m;Ljava/lang/String;D)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "D)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    move-object v0, p0

    .line 11
    move-object v4, p2

    .line 12
    move-wide v5, p3

    .line 13
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeLessEqualsKeyValue(JILjava/lang/String;D)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public m(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    sget-object p1, Lio/objectbox/query/QueryBuilder$b;->b:Lio/objectbox/query/QueryBuilder$b;

    .line 11
    .line 12
    if-ne p3, p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    const/4 v5, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    :goto_0
    move-object v0, p0

    .line 20
    move-object v4, p2

    .line 21
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/QueryBuilder;->nativeContainsElement(JILjava/lang/String;Z)J

    .line 22
    .line 23
    .line 24
    move-result-wide p1

    .line 25
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 26
    .line 27
    .line 28
    return-object p0
.end method

.method public m0(LS9/m;Ljava/lang/String;J)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "J)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    move-object v0, p0

    .line 11
    move-object v4, p2

    .line 12
    move-wide v5, p3

    .line 13
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeLessEqualsKeyValue(JILjava/lang/String;J)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public n(LS9/m;Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    sget-object p1, Lio/objectbox/query/QueryBuilder$b;->b:Lio/objectbox/query/QueryBuilder$b;

    .line 11
    .line 12
    if-ne p4, p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    const/4 v6, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    const/4 v6, 0x0

    .line 19
    :goto_0
    move-object v0, p0

    .line 20
    move-object v4, p2

    .line 21
    move-object v5, p3

    .line 22
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeEqualKeyValue(JILjava/lang/String;Ljava/lang/String;Z)J

    .line 23
    .line 24
    .line 25
    move-result-wide p1

    .line 26
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 27
    .line 28
    .line 29
    return-object p0
.end method

.method public n0(LS9/m;Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    sget-object p1, Lio/objectbox/query/QueryBuilder$b;->b:Lio/objectbox/query/QueryBuilder$b;

    .line 11
    .line 12
    if-ne p4, p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    const/4 v6, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    const/4 v6, 0x0

    .line 19
    :goto_0
    move-object v0, p0

    .line 20
    move-object v4, p2

    .line 21
    move-object v5, p3

    .line 22
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeLessEqualsKeyValue(JILjava/lang/String;Ljava/lang/String;Z)J

    .line 23
    .line 24
    .line 25
    move-result-wide p1

    .line 26
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 27
    .line 28
    .line 29
    return-object p0
.end method

.method public varargs o(ILda/a;[Lda/a;)Lio/objectbox/query/QueryBuilder;
    .locals 4
    .param p3    # [Lda/a;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lda/a;",
            "[",
            "Lda/a;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->H0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lio/objectbox/query/QueryBuilder;->g:Ljava/util/List;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lio/objectbox/query/QueryBuilder;->g:Ljava/util/List;

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lio/objectbox/query/QueryBuilder;->g:Ljava/util/List;

    .line 16
    .line 17
    new-instance v1, Lba/b;

    .line 18
    .line 19
    invoke-direct {v1, p1, p2}, Lba/b;-><init>(ILda/a;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    if-eqz p3, :cond_1

    .line 26
    .line 27
    array-length p2, p3

    .line 28
    const/4 v0, 0x0

    .line 29
    :goto_0
    if-ge v0, p2, :cond_1

    .line 30
    .line 31
    aget-object v1, p3, v0

    .line 32
    .line 33
    iget-object v2, p0, Lio/objectbox/query/QueryBuilder;->g:Ljava/util/List;

    .line 34
    .line 35
    new-instance v3, Lba/b;

    .line 36
    .line 37
    invoke-direct {v3, p1, v1}, Lba/b;-><init>(ILda/a;)V

    .line 38
    .line 39
    .line 40
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    add-int/lit8 v0, v0, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    return-object p0
.end method

.method public o0(Lda/a;)Lio/objectbox/query/QueryBuilder;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TARGET:",
            "Ljava/lang/Object;",
            ">(",
            "Lda/a<",
            "*TTARGET;>;)",
            "Lio/objectbox/query/QueryBuilder<",
            "TTARGET;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lda/a;->a()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p1, Lda/a;->b:LS9/h;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v1, p1, Lda/a;->a:LS9/h;

    .line 11
    .line 12
    :goto_0
    iget-object v2, p1, Lda/a;->b:LS9/h;

    .line 13
    .line 14
    invoke-virtual {p0, p1, v1, v2, v0}, Lio/objectbox/query/QueryBuilder;->p0(Lda/a;LS9/h;LS9/h;Z)Lio/objectbox/query/QueryBuilder;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public varargs p(Lda/a;[Lda/a;)Lio/objectbox/query/QueryBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lda/a;",
            "[",
            "Lda/a;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1, p2}, Lio/objectbox/query/QueryBuilder;->o(ILda/a;[Lda/a;)Lio/objectbox/query/QueryBuilder;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final p0(Lda/a;LS9/h;LS9/h;Z)Lio/objectbox/query/QueryBuilder;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TARGET:",
            "Ljava/lang/Object;",
            ">(",
            "Lda/a<",
            "**>;",
            "LS9/h<",
            "*>;",
            "LS9/h<",
            "*>;Z)",
            "Lio/objectbox/query/QueryBuilder<",
            "TTARGET;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lda/a;->c:LS9/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, v0, LS9/m;->c:I

    .line 6
    .line 7
    move v8, v0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    const/4 v8, 0x0

    .line 11
    :goto_0
    iget v0, p1, Lda/a;->d:I

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    move v9, v0

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    iget p1, p1, Lda/a;->i:I

    .line 18
    .line 19
    move v9, p1

    .line 20
    :goto_1
    iget-wide v2, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 21
    .line 22
    iget-wide v4, p0, Lio/objectbox/query/QueryBuilder;->b:J

    .line 23
    .line 24
    invoke-interface {p2}, LS9/h;->Y0()I

    .line 25
    .line 26
    .line 27
    move-result v6

    .line 28
    invoke-interface {p3}, LS9/h;->Y0()I

    .line 29
    .line 30
    .line 31
    move-result v7

    .line 32
    move-object v1, p0

    .line 33
    move v10, p4

    .line 34
    invoke-direct/range {v1 .. v10}, Lio/objectbox/query/QueryBuilder;->nativeLink(JJIIIIZ)J

    .line 35
    .line 36
    .line 37
    move-result-wide p1

    .line 38
    new-instance p3, Lio/objectbox/query/QueryBuilder;

    .line 39
    .line 40
    iget-wide v0, p0, Lio/objectbox/query/QueryBuilder;->b:J

    .line 41
    .line 42
    invoke-direct {p3, v0, v1, p1, p2}, Lio/objectbox/query/QueryBuilder;-><init>(JJ)V

    .line 43
    .line 44
    .line 45
    return-object p3
.end method

.method public q(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    sget-object p1, Lio/objectbox/query/QueryBuilder$b;->b:Lio/objectbox/query/QueryBuilder$b;

    .line 11
    .line 12
    if-ne p3, p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    const/4 v5, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    :goto_0
    move-object v0, p0

    .line 20
    move-object v4, p2

    .line 21
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/QueryBuilder;->nativeEndsWith(JILjava/lang/String;Z)J

    .line 22
    .line 23
    .line 24
    move-result-wide p1

    .line 25
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 26
    .line 27
    .line 28
    return-object p0
.end method

.method public q0(LS9/m;[FI)Lio/objectbox/query/QueryBuilder;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;[FI)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    move-object v0, p0

    .line 11
    move-object v4, p2

    .line 12
    move v5, p3

    .line 13
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/QueryBuilder;->nativeNearestNeighborsF32(JI[FI)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public r(LS9/m;DD)Lio/objectbox/query/QueryBuilder;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;DD)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sub-double v2, p2, p4

    .line 2
    .line 3
    add-double v4, p2, p4

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    move-object v1, p1

    .line 7
    invoke-virtual/range {v0 .. v5}, Lio/objectbox/query/QueryBuilder;->d(LS9/m;DD)Lio/objectbox/query/QueryBuilder;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public r0(LS9/m;J)Lio/objectbox/query/QueryBuilder;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;J)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    move-object v0, p0

    .line 11
    move-wide v4, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/QueryBuilder;->nativeNotEqual(JIJ)J

    .line 13
    .line 14
    .line 15
    move-result-wide p1

    .line 16
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public s(LS9/m;J)Lio/objectbox/query/QueryBuilder;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;J)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    move-object v0, p0

    .line 11
    move-wide v4, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/QueryBuilder;->nativeEqual(JIJ)J

    .line 13
    .line 14
    .line 15
    move-result-wide p1

    .line 16
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public s0(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    sget-object p1, Lio/objectbox/query/QueryBuilder$b;->b:Lio/objectbox/query/QueryBuilder$b;

    .line 11
    .line 12
    if-ne p3, p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    const/4 v5, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    :goto_0
    move-object v0, p0

    .line 20
    move-object v4, p2

    .line 21
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/QueryBuilder;->nativeNotEqual(JILjava/lang/String;Z)J

    .line 22
    .line 23
    .line 24
    move-result-wide p1

    .line 25
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 26
    .line 27
    .line 28
    return-object p0
.end method

.method public t(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    sget-object p1, Lio/objectbox/query/QueryBuilder$b;->b:Lio/objectbox/query/QueryBuilder$b;

    .line 11
    .line 12
    if-ne p3, p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    const/4 v5, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    :goto_0
    move-object v0, p0

    .line 20
    move-object v4, p2

    .line 21
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/QueryBuilder;->nativeEqual(JILjava/lang/String;Z)J

    .line 22
    .line 23
    .line 24
    move-result-wide p1

    .line 25
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 26
    .line 27
    .line 28
    return-object p0
.end method

.method public t0(LS9/m;Ljava/util/Date;)Lio/objectbox/query/QueryBuilder;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/util/Date;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    invoke-virtual {p2}, Ljava/util/Date;->getTime()J

    .line 11
    .line 12
    .line 13
    move-result-wide v4

    .line 14
    move-object v0, p0

    .line 15
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/QueryBuilder;->nativeNotEqual(JIJ)J

    .line 16
    .line 17
    .line 18
    move-result-wide p1

    .line 19
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public u(LS9/m;Ljava/util/Date;)Lio/objectbox/query/QueryBuilder;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/util/Date;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    invoke-virtual {p2}, Ljava/util/Date;->getTime()J

    .line 11
    .line 12
    .line 13
    move-result-wide v4

    .line 14
    move-object v0, p0

    .line 15
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/QueryBuilder;->nativeEqual(JIJ)J

    .line 16
    .line 17
    .line 18
    move-result-wide p1

    .line 19
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public u0(LS9/m;Z)Lio/objectbox/query/QueryBuilder;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;Z)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    const-wide/16 p1, 0x1

    .line 13
    .line 14
    :goto_0
    move-wide v4, p1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    const-wide/16 p1, 0x0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :goto_1
    move-object v0, p0

    .line 20
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/QueryBuilder;->nativeNotEqual(JIJ)J

    .line 21
    .line 22
    .line 23
    move-result-wide p1

    .line 24
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public v(LS9/m;Z)Lio/objectbox/query/QueryBuilder;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;Z)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    const-wide/16 p1, 0x1

    .line 13
    .line 14
    :goto_0
    move-wide v4, p1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    const-wide/16 p1, 0x0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :goto_1
    move-object v0, p0

    .line 20
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/QueryBuilder;->nativeEqual(JIJ)J

    .line 21
    .line 22
    .line 23
    move-result-wide p1

    .line 24
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public v0(LS9/m;[I)Lio/objectbox/query/QueryBuilder;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;[I)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    const/4 v5, 0x1

    .line 11
    move-object v0, p0

    .line 12
    move-object v4, p2

    .line 13
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/QueryBuilder;->nativeIn(JI[IZ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public w(LS9/m;[B)Lio/objectbox/query/QueryBuilder;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;[B)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v0, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-direct {p0, v0, v1, p1, p2}, Lio/objectbox/query/QueryBuilder;->nativeEqual(JI[B)J

    .line 11
    .line 12
    .line 13
    move-result-wide p1

    .line 14
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public w0(LS9/m;[J)Lio/objectbox/query/QueryBuilder;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;[J)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    const/4 v5, 0x1

    .line 11
    move-object v0, p0

    .line 12
    move-object v4, p2

    .line 13
    invoke-direct/range {v0 .. v5}, Lio/objectbox/query/QueryBuilder;->nativeIn(JI[JZ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public x(LS9/m;Ljava/lang/String;D)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "D)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    move-object v0, p0

    .line 11
    move-object v4, p2

    .line 12
    move-wide v5, p3

    .line 13
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeEqualKeyValue(JILjava/lang/String;D)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public x0(LS9/m;)Lio/objectbox/query/QueryBuilder;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v0, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-direct {p0, v0, v1, p1}, Lio/objectbox/query/QueryBuilder;->nativeNotNull(JI)J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    invoke-virtual {p0, v0, v1}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public y(LS9/m;Ljava/lang/String;J)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "J)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    move-object v0, p0

    .line 11
    move-object v4, p2

    .line 12
    move-wide v5, p3

    .line 13
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeEqualKeyValue(JILjava/lang/String;J)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public y0()Lio/objectbox/query/QueryBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lio/objectbox/query/QueryBuilder$a;->c:Lio/objectbox/query/QueryBuilder$a;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lio/objectbox/query/QueryBuilder;->k(Lio/objectbox/query/QueryBuilder$a;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public z(LS9/m;Ljava/lang/String;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/query/QueryBuilder;->G0()V

    .line 2
    .line 3
    .line 4
    iget-wide v1, p0, Lio/objectbox/query/QueryBuilder;->c:J

    .line 5
    .line 6
    invoke-virtual {p1}, LS9/m;->B()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    sget-object p1, Lio/objectbox/query/QueryBuilder$b;->b:Lio/objectbox/query/QueryBuilder$b;

    .line 11
    .line 12
    if-ne p4, p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    const/4 v6, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    const/4 v6, 0x0

    .line 19
    :goto_0
    move-object v0, p0

    .line 20
    move-object v4, p2

    .line 21
    move-object v5, p3

    .line 22
    invoke-direct/range {v0 .. v6}, Lio/objectbox/query/QueryBuilder;->nativeEqualKeyValue(JILjava/lang/String;Ljava/lang/String;Z)J

    .line 23
    .line 24
    .line 25
    move-result-wide p1

    .line 26
    invoke-virtual {p0, p1, p2}, Lio/objectbox/query/QueryBuilder;->h(J)V

    .line 27
    .line 28
    .line 29
    return-object p0
.end method

.method public z0(LS9/m;)Lio/objectbox/query/QueryBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;)",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lio/objectbox/query/QueryBuilder;->A0(LS9/m;I)Lio/objectbox/query/QueryBuilder;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method
