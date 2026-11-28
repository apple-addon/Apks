.class public final LJ4/o4;
.super Lz3/M;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ4/o4$a;
    }
.end annotation


# static fields
.field public static final g:LJ4/o4;

.field public static final h:Ljava/lang/Object;


# instance fields
.field public final e:LUf/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/E<",
            "LJ4/o4$a;",
            ">;"
        }
    .end annotation
.end field

.field public final f:LJ4/o4$a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LJ4/o4;

    .line 2
    .line 3
    sget-object v1, LUf/E;->b:LUf/E$b;

    .line 4
    .line 5
    sget-object v1, LUf/l0;->e:LUf/l0;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v0, v1, v2}, LJ4/o4;-><init>(LUf/E;LJ4/o4$a;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LJ4/o4;->g:LJ4/o4;

    .line 12
    .line 13
    new-instance v0, Ljava/lang/Object;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    sput-object v0, LJ4/o4;->h:Ljava/lang/Object;

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>(LUf/E;LJ4/o4$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LUf/E<",
            "LJ4/o4$a;",
            ">;",
            "LJ4/o4$a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lz3/M;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/o4;->e:LUf/E;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/o4;->f:LJ4/o4$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;)I
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, LJ4/o4;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, LJ4/o4;

    .line 12
    .line 13
    iget-object v1, p1, LJ4/o4;->e:LUf/E;

    .line 14
    .line 15
    iget-object v3, p0, LJ4/o4;->e:LUf/E;

    .line 16
    .line 17
    invoke-static {v3, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    iget-object p0, p0, LJ4/o4;->f:LJ4/o4$a;

    .line 24
    .line 25
    iget-object p1, p1, LJ4/o4;->f:LJ4/o4$a;

    .line 26
    .line 27
    invoke-static {p0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_2

    .line 32
    .line 33
    return v0

    .line 34
    :cond_2
    return v2
.end method

.method public final f(ILz3/M$b;Z)Lz3/M$b;
    .locals 12

    .line 1
    invoke-virtual {p0, p1}, LJ4/o4;->s(I)LJ4/o4$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-wide v0, p0, LJ4/o4$a;->b:J

    .line 6
    .line 7
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    iget-wide v0, p0, LJ4/o4$a;->c:J

    .line 12
    .line 13
    invoke-static {v0, v1}, LC3/d0;->N(J)J

    .line 14
    .line 15
    .line 16
    move-result-wide v6

    .line 17
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    sget-object v10, Lz3/a;->f:Lz3/a;

    .line 21
    .line 22
    const/4 v11, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    const-wide/16 v8, 0x0

    .line 25
    .line 26
    move v5, p1

    .line 27
    move-object v2, p2

    .line 28
    invoke-virtual/range {v2 .. v11}, Lz3/M$b;->i(Ljava/lang/Object;Ljava/lang/Object;IJJLz3/a;Z)V

    .line 29
    .line 30
    .line 31
    return-object v2
.end method

.method public final h()I
    .locals 0

    .line 1
    invoke-virtual {p0}, LJ4/o4;->o()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/o4;->e:LUf/E;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o4;->f:LJ4/o4$a;

    .line 4
    .line 5
    filled-new-array {v0, p0}, [Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final l(I)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final m(ILz3/M$d;J)Lz3/M$d;
    .locals 22

    .line 1
    invoke-virtual/range {p0 .. p1}, LJ4/o4;->s(I)LJ4/o4$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v2, LJ4/o4;->h:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v3, v0, LJ4/o4$a;->a:Lz3/w;

    .line 8
    .line 9
    iget-wide v0, v0, LJ4/o4$a;->c:J

    .line 10
    .line 11
    invoke-static {v0, v1}, LC3/d0;->N(J)J

    .line 12
    .line 13
    .line 14
    move-result-wide v16

    .line 15
    const/4 v13, 0x0

    .line 16
    const-wide/16 v14, 0x0

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    const/4 v11, 0x1

    .line 35
    const/4 v12, 0x0

    .line 36
    const-wide/16 v20, 0x0

    .line 37
    .line 38
    move/from16 v19, p1

    .line 39
    .line 40
    move/from16 v18, p1

    .line 41
    .line 42
    move-object/from16 v1, p2

    .line 43
    .line 44
    invoke-virtual/range {v1 .. v21}, Lz3/M$d;->b(Ljava/lang/Object;Lz3/w;LBd/c;JJJZZLz3/w$f;JJIIJ)V

    .line 45
    .line 46
    .line 47
    return-object p2
.end method

.method public final o()I
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/o4;->e:LUf/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object p0, p0, LJ4/o4;->f:LJ4/o4$a;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p0, 0x1

    .line 14
    :goto_0
    add-int/2addr v0, p0

    .line 15
    return v0
.end method

.method public final q(ILjava/util/List;)LJ4/o4;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;)",
            "LJ4/o4;"
        }
    .end annotation

    .line 1
    new-instance v0, LUf/E$a;

    .line 2
    .line 3
    invoke-direct {v0}, LUf/E$a;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LJ4/o4;->e:LUf/E;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-virtual {v1, v2, p1}, LUf/E;->J(II)LUf/E;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v0, v3}, LUf/C$a;->e(Ljava/lang/Iterable;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-ge v2, v3, :cond_0

    .line 21
    .line 22
    new-instance v4, LJ4/o4$a;

    .line 23
    .line 24
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    move-object v5, v3

    .line 29
    check-cast v5, Lz3/w;

    .line 30
    .line 31
    const-wide/16 v6, -0x1

    .line 32
    .line 33
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    invoke-direct/range {v4 .. v9}, LJ4/o4$a;-><init>(Lz3/w;JJ)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v4}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    add-int/lit8 v2, v2, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    invoke-virtual {v1, p1, p2}, LUf/E;->J(II)LUf/E;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {v0, p1}, LUf/C$a;->e(Ljava/lang/Iterable;)V

    .line 56
    .line 57
    .line 58
    new-instance p1, LJ4/o4;

    .line 59
    .line 60
    invoke-virtual {v0}, LUf/E$a;->g()LUf/l0;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    iget-object p0, p0, LJ4/o4;->f:LJ4/o4$a;

    .line 65
    .line 66
    invoke-direct {p1, p2, p0}, LJ4/o4;-><init>(LUf/E;LJ4/o4$a;)V

    .line 67
    .line 68
    .line 69
    return-object p1
.end method

.method public final r(I)J
    .locals 1

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o4;->e:LUf/E;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ge p1, v0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, LJ4/o4$a;

    .line 16
    .line 17
    iget-wide p0, p0, LJ4/o4$a;->b:J

    .line 18
    .line 19
    return-wide p0

    .line 20
    :cond_0
    const-wide/16 p0, -0x1

    .line 21
    .line 22
    return-wide p0
.end method

.method public final s(I)LJ4/o4$a;
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/o4;->e:LUf/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-ne p1, v1, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, LJ4/o4;->f:LJ4/o4$a;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, LJ4/o4$a;

    .line 19
    .line 20
    return-object p0
.end method
