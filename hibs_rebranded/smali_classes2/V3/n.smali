.class public LV3/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;
.implements LV3/l;


# static fields
.field public static final b:LV3/n;

.field public static final c:LV3/n;

.field public static final d:LV3/n;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:Z


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LV3/n;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LV3/n;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LV3/n;->b:LV3/n;

    .line 8
    .line 9
    new-instance v1, LV3/n;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-direct {v1, v2}, LV3/n;-><init>(Z)V

    .line 13
    .line 14
    .line 15
    sput-object v1, LV3/n;->c:LV3/n;

    .line 16
    .line 17
    sput-object v0, LV3/n;->d:LV3/n;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, LV3/n;-><init>(Z)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, LV3/n;->a:Z

    return-void
.end method

.method public static G(Z)LV3/n;
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    sget-object p0, LV3/n;->c:LV3/n;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object p0, LV3/n;->b:LV3/n;

    .line 7
    .line 8
    :goto_0
    return-object p0
.end method


# virtual methods
.method public bridge synthetic A()LV3/A;
    .locals 1

    .line 1
    invoke-virtual {p0}, LV3/n;->n()LV3/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public B(J)LV3/u;
    .locals 0

    .line 1
    invoke-static {p1, p2}, LV3/p;->u1(J)LV3/p;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public C(Ljava/math/BigInteger;)LV3/A;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, LV3/n;->n()LV3/t;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    invoke-static {p1}, LV3/c;->u1(Ljava/math/BigInteger;)LV3/c;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public D(S)LV3/u;
    .locals 0

    .line 1
    invoke-static {p1}, LV3/x;->u1(S)LV3/x;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public E(Ljava/lang/String;)LV3/y;
    .locals 0

    .line 1
    invoke-static {p1}, LV3/y;->v1(Ljava/lang/String;)LV3/y;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic F([B)LV3/A;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV3/n;->e([B)LV3/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public K()LV3/a;
    .locals 1

    .line 1
    new-instance v0, LV3/a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LV3/a;-><init>(LV3/n;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public L()LV3/v;
    .locals 1

    .line 1
    new-instance v0, LV3/v;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LV3/v;-><init>(LV3/n;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public bridge synthetic M(Z)LV3/A;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV3/n;->j(Z)LV3/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public O(Ljava/lang/Byte;)LV3/A;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, LV3/n;->n()LV3/t;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Byte;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-static {p1}, LV3/j;->u1(I)LV3/j;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    return-object p1
.end method

.method public P(Ljava/lang/Integer;)LV3/A;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, LV3/n;->n()LV3/t;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-static {p1}, LV3/j;->u1(I)LV3/j;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    return-object p1
.end method

.method public bridge synthetic a(Ljava/lang/String;)LV3/A;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV3/n;->E(Ljava/lang/String;)LV3/y;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(J)Z
    .locals 3

    .line 1
    long-to-int v0, p1

    .line 2
    int-to-long v0, v0

    .line 3
    cmp-long v2, v0, p1

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    :goto_0
    return p1
.end method

.method public c(Ljava/lang/Long;)LV3/A;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, LV3/n;->n()LV3/t;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    invoke-static {v0, v1}, LV3/p;->u1(J)LV3/p;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public d(Ljava/math/BigDecimal;)LV3/A;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, LV3/n;->n()LV3/t;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    iget-boolean v0, p0, LV3/n;->a:Z

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-static {p1}, LV3/g;->u1(Ljava/math/BigDecimal;)LV3/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_1
    sget-object v0, Ljava/math/BigDecimal;->ZERO:Ljava/math/BigDecimal;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Ljava/math/BigDecimal;->compareTo(Ljava/math/BigDecimal;)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    sget-object p1, LV3/g;->b:LV3/g;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    invoke-static {p1}, LV3/m;->a(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {p1}, LV3/g;->u1(Ljava/math/BigDecimal;)LV3/g;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    :goto_0
    return-object p1
.end method

.method public e([B)LV3/d;
    .locals 0

    .line 1
    invoke-static {p1}, LV3/d;->t1([B)LV3/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic f([BII)LV3/A;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LV3/n;->i([BII)LV3/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public g(La4/w;)LV3/A;
    .locals 1

    .line 1
    new-instance v0, LV3/w;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LV3/w;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public h(Ljava/lang/Object;)LV3/A;
    .locals 1

    .line 1
    new-instance v0, LV3/w;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LV3/w;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public i([BII)LV3/d;
    .locals 0

    .line 1
    invoke-static {p1, p2, p3}, LV3/d;->u1([BII)LV3/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public j(Z)LV3/e;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, LV3/e;->u1()LV3/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-static {}, LV3/e;->t1()LV3/e;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :goto_0
    return-object p1
.end method

.method public k(I)LV3/a;
    .locals 1

    .line 1
    new-instance v0, LV3/a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LV3/a;-><init>(LV3/n;I)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public l()LG3/m;
    .locals 1

    .line 1
    invoke-static {}, LV3/q;->t1()LV3/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public m(Ljava/lang/Double;)LV3/A;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, LV3/n;->n()LV3/t;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    invoke-static {v0, v1}, LV3/h;->u1(D)LV3/h;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    return-object p1
.end method

.method public n()LV3/t;
    .locals 1

    .line 1
    invoke-static {}, LV3/t;->t1()LV3/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public o(B)LV3/u;
    .locals 0

    .line 1
    invoke-static {p1}, LV3/j;->u1(I)LV3/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public p(Ljava/lang/Short;)LV3/A;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, LV3/n;->n()LV3/t;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Short;->shortValue()S

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-static {p1}, LV3/x;->u1(S)LV3/x;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    return-object p1
.end method

.method public q(D)LV3/u;
    .locals 0

    .line 1
    invoke-static {p1, p2}, LV3/h;->u1(D)LV3/h;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public r(Ljava/lang/Float;)LV3/A;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, LV3/n;->n()LV3/t;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-static {p1}, LV3/i;->u1(F)LV3/i;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    return-object p1
.end method

.method public bridge synthetic s(F)LV3/A;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV3/n;->x(F)LV3/u;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic t(I)LV3/A;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV3/n;->y(I)LV3/u;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic u(B)LV3/A;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV3/n;->o(B)LV3/u;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic v(D)LV3/A;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LV3/n;->q(D)LV3/u;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic w(J)LV3/A;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LV3/n;->B(J)LV3/u;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public x(F)LV3/u;
    .locals 0

    .line 1
    invoke-static {p1}, LV3/i;->u1(F)LV3/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public y(I)LV3/u;
    .locals 0

    .line 1
    invoke-static {p1}, LV3/j;->u1(I)LV3/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic z(S)LV3/A;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV3/n;->D(S)LV3/u;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
