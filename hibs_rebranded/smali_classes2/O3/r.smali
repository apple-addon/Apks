.class public LO3/r;
.super LO3/t;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final b:LO3/q;

.field public static final c:LO3/q;

.field public static final d:LO3/q;

.field public static final e:LO3/q;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:La4/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La4/q<",
            "LG3/j;",
            "LO3/q;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-class v0, Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, LZ3/k;->q0(Ljava/lang/Class;)LZ3/k;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0}, LO3/c;->e(Ljava/lang/Class;)LO3/b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static {v2, v1, v0}, LO3/q;->Q(LI3/i;LG3/j;LO3/b;)LO3/q;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, LO3/r;->b:LO3/q;

    .line 17
    .line 18
    sget-object v0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 19
    .line 20
    invoke-static {v0}, LZ3/k;->q0(Ljava/lang/Class;)LZ3/k;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v0}, LO3/c;->e(Ljava/lang/Class;)LO3/b;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v2, v1, v0}, LO3/q;->Q(LI3/i;LG3/j;LO3/b;)LO3/q;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sput-object v0, LO3/r;->c:LO3/q;

    .line 33
    .line 34
    sget-object v0, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 35
    .line 36
    invoke-static {v0}, LZ3/k;->q0(Ljava/lang/Class;)LZ3/k;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-static {v0}, LO3/c;->e(Ljava/lang/Class;)LO3/b;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v2, v1, v0}, LO3/q;->Q(LI3/i;LG3/j;LO3/b;)LO3/q;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    sput-object v0, LO3/r;->d:LO3/q;

    .line 49
    .line 50
    sget-object v0, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 51
    .line 52
    invoke-static {v0}, LZ3/k;->q0(Ljava/lang/Class;)LZ3/k;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-static {v0}, LO3/c;->e(Ljava/lang/Class;)LO3/b;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-static {v2, v1, v0}, LO3/q;->Q(LI3/i;LG3/j;LO3/b;)LO3/q;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    sput-object v0, LO3/r;->e:LO3/q;

    .line 65
    .line 66
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, LO3/t;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, La4/q;

    .line 5
    .line 6
    const/16 v1, 0x10

    .line 7
    .line 8
    const/16 v2, 0x40

    .line 9
    .line 10
    invoke-direct {v0, v1, v2}, La4/q;-><init>(II)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, LO3/r;->a:La4/q;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public a()LO3/t;
    .locals 1

    .line 1
    new-instance v0, LO3/r;

    .line 2
    .line 3
    invoke-direct {v0}, LO3/r;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public bridge synthetic b(LI3/i;LG3/j;LO3/t$a;)LG3/c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LO3/r;->p(LI3/i;LG3/j;LO3/t$a;)LO3/q;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic c(LG3/f;LG3/j;LO3/t$a;)LG3/c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LO3/r;->q(LG3/f;LG3/j;LO3/t$a;)LO3/q;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic d(LG3/f;LG3/j;LO3/t$a;)LG3/c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LO3/r;->r(LG3/f;LG3/j;LO3/t$a;)LO3/q;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic e(LG3/f;LG3/j;LO3/t$a;)LG3/c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LO3/r;->s(LG3/f;LG3/j;LO3/t$a;)LO3/q;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic f(LI3/i;LG3/j;LO3/t$a;)LG3/c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LO3/r;->t(LI3/i;LG3/j;LO3/t$a;)LO3/q;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic g(LG3/C;LG3/j;LO3/t$a;)LG3/c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LO3/r;->u(LG3/C;LG3/j;LO3/t$a;)LO3/q;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public h(LI3/i;LG3/j;)LO3/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LG3/j;",
            ")",
            "LO3/q;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, LO3/r;->j(LG3/j;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p1}, LO3/r;->k(LI3/i;LG3/j;LO3/t$a;)LO3/b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {p1, p2, v0}, LO3/q;->Q(LI3/i;LG3/j;LO3/b;)LO3/q;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return-object p1
.end method

.method public i(LG3/j;)LO3/q;
    .locals 1

    .line 1
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Class;->isPrimitive()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    sget-object v0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 12
    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    sget-object p1, LO3/r;->c:LO3/q;

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    sget-object v0, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 19
    .line 20
    if-ne p1, v0, :cond_1

    .line 21
    .line 22
    sget-object p1, LO3/r;->d:LO3/q;

    .line 23
    .line 24
    return-object p1

    .line 25
    :cond_1
    sget-object v0, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 26
    .line 27
    if-ne p1, v0, :cond_3

    .line 28
    .line 29
    sget-object p1, LO3/r;->e:LO3/q;

    .line 30
    .line 31
    return-object p1

    .line 32
    :cond_2
    const-class v0, Ljava/lang/String;

    .line 33
    .line 34
    if-ne p1, v0, :cond_3

    .line 35
    .line 36
    sget-object p1, LO3/r;->b:LO3/q;

    .line 37
    .line 38
    return-object p1

    .line 39
    :cond_3
    const/4 p1, 0x0

    .line 40
    return-object p1
.end method

.method public j(LG3/j;)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, LG3/j;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    invoke-virtual {p1}, LG3/j;->m()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {p1}, La4/h;->L(Ljava/lang/Class;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_3

    .line 24
    .line 25
    const-string v2, "java.lang"

    .line 26
    .line 27
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_1

    .line 32
    .line 33
    const-string v2, "java.util"

    .line 34
    .line 35
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    :cond_1
    const-class v0, Ljava/util/Collection;

    .line 42
    .line 43
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_2

    .line 48
    .line 49
    const-class v0, Ljava/util/Map;

    .line 50
    .line 51
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_3

    .line 56
    .line 57
    :cond_2
    const/4 p1, 0x1

    .line 58
    return p1

    .line 59
    :cond_3
    :goto_0
    return v1
.end method

.method public k(LI3/i;LG3/j;LO3/t$a;)LO3/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LG3/j;",
            "LO3/t$a;",
            ")",
            "LO3/b;"
        }
    .end annotation

    .line 1
    invoke-static {p1, p2, p3}, LO3/c;->f(LI3/i;LG3/j;LO3/t$a;)LO3/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public l(LI3/i;LG3/j;LO3/t$a;)LO3/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LG3/j;",
            "LO3/t$a;",
            ")",
            "LO3/b;"
        }
    .end annotation

    .line 1
    invoke-static {p1, p2, p3}, LO3/c;->j(LI3/i;LG3/j;LO3/t$a;)LO3/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public m(LI3/i;LG3/j;LO3/t$a;ZLjava/lang/String;)LO3/A;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LG3/j;",
            "LO3/t$a;",
            "Z",
            "Ljava/lang/String;",
            ")",
            "LO3/A;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LO3/r;->k(LI3/i;LG3/j;LO3/t$a;)LO3/b;

    .line 2
    .line 3
    .line 4
    move-result-object v2

    .line 5
    move-object v0, p0

    .line 6
    move-object v1, p1

    .line 7
    move-object v3, p2

    .line 8
    move v4, p4

    .line 9
    move-object v5, p5

    .line 10
    invoke-virtual/range {v0 .. v5}, LO3/r;->o(LI3/i;LO3/b;LG3/j;ZLjava/lang/String;)LO3/A;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public n(LI3/i;LG3/j;LO3/t$a;Z)LO3/A;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LG3/j;",
            "LO3/t$a;",
            "Z)",
            "LO3/A;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LO3/r;->k(LI3/i;LG3/j;LO3/t$a;)LO3/b;

    .line 2
    .line 3
    .line 4
    move-result-object v2

    .line 5
    invoke-virtual {p1}, LI3/i;->S()Z

    .line 6
    .line 7
    .line 8
    move-result p3

    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p3, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, LI3/i;->l()LG3/b;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object p3, v0

    .line 18
    :goto_0
    if-nez p3, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    invoke-virtual {p3, v2}, LG3/b;->M(LO3/b;)LH3/e$a;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :goto_1
    if-nez v0, :cond_2

    .line 26
    .line 27
    const-string p3, "with"

    .line 28
    .line 29
    :goto_2
    move-object v5, p3

    .line 30
    goto :goto_3

    .line 31
    :cond_2
    iget-object p3, v0, LH3/e$a;->b:Ljava/lang/String;

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :goto_3
    move-object v0, p0

    .line 35
    move-object v1, p1

    .line 36
    move-object v3, p2

    .line 37
    move v4, p4

    .line 38
    invoke-virtual/range {v0 .. v5}, LO3/r;->o(LI3/i;LO3/b;LG3/j;ZLjava/lang/String;)LO3/A;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1
.end method

.method public o(LI3/i;LO3/b;LG3/j;ZLjava/lang/String;)LO3/A;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LO3/b;",
            "LG3/j;",
            "Z",
            "Ljava/lang/String;",
            ")",
            "LO3/A;"
        }
    .end annotation

    .line 1
    new-instance v6, LO3/A;

    .line 2
    .line 3
    move-object v0, v6

    .line 4
    move-object v1, p1

    .line 5
    move v2, p4

    .line 6
    move-object v3, p3

    .line 7
    move-object v4, p2

    .line 8
    move-object v5, p5

    .line 9
    invoke-direct/range {v0 .. v5}, LO3/A;-><init>(LI3/i;ZLG3/j;LO3/b;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v6
.end method

.method public p(LI3/i;LG3/j;LO3/t$a;)LO3/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LG3/j;",
            "LO3/t$a;",
            ")",
            "LO3/q;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, LO3/r;->i(LG3/j;)LO3/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LO3/r;->a:La4/q;

    .line 8
    .line 9
    invoke-virtual {v0, p2}, La4/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, LO3/q;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, p1, p2, p3}, LO3/r;->k(LI3/i;LG3/j;LO3/t$a;)LO3/b;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    invoke-static {p1, p2, p3}, LO3/q;->Q(LI3/i;LG3/j;LO3/b;)LO3/q;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object p1, p0, LO3/r;->a:La4/q;

    .line 26
    .line 27
    invoke-virtual {p1, p2, v0}, La4/q;->c(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    :cond_0
    return-object v0
.end method

.method public q(LG3/f;LG3/j;LO3/t$a;)LO3/q;
    .locals 7

    .line 1
    invoke-virtual {p0, p2}, LO3/r;->i(LG3/j;)LO3/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, LO3/r;->h(LI3/i;LG3/j;)LO3/q;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    const-string v6, "set"

    .line 15
    .line 16
    move-object v1, p0

    .line 17
    move-object v2, p1

    .line 18
    move-object v3, p2

    .line 19
    move-object v4, p3

    .line 20
    invoke-virtual/range {v1 .. v6}, LO3/r;->m(LI3/i;LG3/j;LO3/t$a;ZLjava/lang/String;)LO3/A;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p1}, LO3/q;->P(LO3/A;)LO3/q;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :cond_0
    return-object v0
.end method

.method public r(LG3/f;LG3/j;LO3/t$a;)LO3/q;
    .locals 7

    .line 1
    invoke-virtual {p0, p2}, LO3/r;->i(LG3/j;)LO3/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, LO3/r;->h(LI3/i;LG3/j;)LO3/q;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    const-string v6, "set"

    .line 15
    .line 16
    move-object v1, p0

    .line 17
    move-object v2, p1

    .line 18
    move-object v3, p2

    .line 19
    move-object v4, p3

    .line 20
    invoke-virtual/range {v1 .. v6}, LO3/r;->m(LI3/i;LG3/j;LO3/t$a;ZLjava/lang/String;)LO3/A;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p1}, LO3/q;->P(LO3/A;)LO3/q;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    move-object v0, p1

    .line 29
    :cond_0
    iget-object p1, p0, LO3/r;->a:La4/q;

    .line 30
    .line 31
    invoke-virtual {p1, p2, v0}, La4/q;->d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    :cond_1
    return-object v0
.end method

.method public s(LG3/f;LG3/j;LO3/t$a;)LO3/q;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, p3, v0}, LO3/r;->n(LI3/i;LG3/j;LO3/t$a;Z)LO3/A;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    invoke-static {p1}, LO3/q;->P(LO3/A;)LO3/q;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object p3, p0, LO3/r;->a:La4/q;

    .line 11
    .line 12
    invoke-virtual {p3, p2, p1}, La4/q;->d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    return-object p1
.end method

.method public t(LI3/i;LG3/j;LO3/t$a;)LO3/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LG3/j;",
            "LO3/t$a;",
            ")",
            "LO3/q;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, LO3/r;->i(LG3/j;)LO3/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, LO3/r;->l(LI3/i;LG3/j;LO3/t$a;)LO3/b;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    invoke-static {p1, p2, p3}, LO3/q;->Q(LI3/i;LG3/j;LO3/b;)LO3/q;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public u(LG3/C;LG3/j;LO3/t$a;)LO3/q;
    .locals 7

    .line 1
    invoke-virtual {p0, p2}, LO3/r;->i(LG3/j;)LO3/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, LO3/r;->h(LI3/i;LG3/j;)LO3/q;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v5, 0x1

    .line 14
    const-string v6, "set"

    .line 15
    .line 16
    move-object v1, p0

    .line 17
    move-object v2, p1

    .line 18
    move-object v3, p2

    .line 19
    move-object v4, p3

    .line 20
    invoke-virtual/range {v1 .. v6}, LO3/r;->m(LI3/i;LG3/j;LO3/t$a;ZLjava/lang/String;)LO3/A;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p1}, LO3/q;->R(LO3/A;)LO3/q;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    move-object v0, p1

    .line 29
    :cond_0
    iget-object p1, p0, LO3/r;->a:La4/q;

    .line 30
    .line 31
    invoke-virtual {p1, p2, v0}, La4/q;->d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    :cond_1
    return-object v0
.end method
