.class public Lu8/a;
.super LE8/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lu8/a$g;,
        Lu8/a$f;,
        Lu8/a$e;,
        Lu8/a$d;,
        Lu8/a$c;,
        Lu8/a$b;,
        Lu8/a$a;
    }
.end annotation


# static fields
.field public static final b:I = 0x100000


# direct methods
.method public constructor <init>(LF8/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LE8/a;-><init>(LF8/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic t(Lu8/a;Lx8/c;)Lv8/a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lu8/a;->N(Lx8/c;)Lv8/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic u(Lu8/a;Lx8/d;)Lv8/b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lu8/a;->O(Lx8/d;)Lv8/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic v(Lu8/a;Lx8/e;)Lv8/c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lu8/a;->P(Lx8/e;)Lv8/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic w(Lu8/a;Lx8/f;)Lv8/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lu8/a;->Q(Lx8/f;)Lv8/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic x(Lu8/a;Lx8/g;)Lv8/e;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lu8/a;->R(Lx8/g;)Lv8/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic y(Lu8/a;Lx8/h;)Lv8/f;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lu8/a;->S(Lx8/h;)Lv8/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic z(Lu8/a;Lg8/f;Ljava/lang/String;[Lh8/a;)Lg8/g;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LE8/a;->b(Lg8/f;Ljava/lang/String;[Lh8/a;)Lg8/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;III)Ljava/lang/String;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v7, Lw8/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->r(Ljava/lang/String;)LD8/d$b;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-virtual {p0, p2, p1}, LE8/a;->s(Ljava/lang/String;Z)LD8/d$b;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p0, p3, p1}, LE8/a;->s(Ljava/lang/String;Z)LD8/d$b;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    move-object v0, v7

    .line 17
    move v3, p4

    .line 18
    move v5, p5

    .line 19
    move v6, p6

    .line 20
    invoke-direct/range {v0 .. v6}, Lw8/a;-><init>(LD8/d$b;LD8/d$b;ILD8/d$b;II)V

    .line 21
    .line 22
    .line 23
    const-string p1, "NetprPathCanonicalize"

    .line 24
    .line 25
    invoke-virtual {p0, v7, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lw8/b;

    .line 30
    .line 31
    invoke-virtual {p1}, Lw8/b;->i()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method public B(Ljava/lang/String;)Lv8/a;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lw8/f$a;

    .line 2
    .line 3
    invoke-static {p1}, LD8/d$b;->l(Ljava/lang/String;)LD8/d$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lw8/f$a;-><init>(LD8/d$b;)V

    .line 8
    .line 9
    .line 10
    const-string p1, "NetrShareGetInfo[0]"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lw8/g;

    .line 17
    .line 18
    invoke-virtual {p1}, Lw8/g;->j()Lx8/i;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lx8/c;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lu8/a;->N(Lx8/c;)Lv8/a;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public C(Ljava/lang/String;)Lv8/b;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lw8/f$b;

    .line 2
    .line 3
    invoke-static {p1}, LD8/d$b;->l(Ljava/lang/String;)LD8/d$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lw8/f$b;-><init>(LD8/d$b;)V

    .line 8
    .line 9
    .line 10
    const-string p1, "NetrShareGetInfo[1]"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lw8/g;

    .line 17
    .line 18
    invoke-virtual {p1}, Lw8/g;->j()Lx8/i;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lx8/d;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lu8/a;->O(Lx8/d;)Lv8/b;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public D(Ljava/lang/String;)Lv8/c;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lw8/f$c;

    .line 2
    .line 3
    invoke-static {p1}, LD8/d$b;->l(Ljava/lang/String;)LD8/d$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lw8/f$c;-><init>(LD8/d$b;)V

    .line 8
    .line 9
    .line 10
    const-string p1, "NetrShareGetInfo[2]"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lw8/g;

    .line 17
    .line 18
    invoke-virtual {p1}, Lw8/g;->j()Lx8/i;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lx8/e;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lu8/a;->P(Lx8/e;)Lv8/c;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public E(Ljava/lang/String;)Lv8/d;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lw8/f$d;

    .line 2
    .line 3
    invoke-static {p1}, LD8/d$b;->l(Ljava/lang/String;)LD8/d$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lw8/f$d;-><init>(LD8/d$b;)V

    .line 8
    .line 9
    .line 10
    const-string p1, "NetrShareGetInfo[501]"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lw8/g;

    .line 17
    .line 18
    invoke-virtual {p1}, Lw8/g;->j()Lx8/i;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lx8/f;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lu8/a;->Q(Lx8/f;)Lv8/d;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public F(Ljava/lang/String;)Lv8/e;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lw8/f$e;

    .line 2
    .line 3
    invoke-static {p1}, LD8/d$b;->l(Ljava/lang/String;)LD8/d$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lw8/f$e;-><init>(LD8/d$b;)V

    .line 8
    .line 9
    .line 10
    const-string p1, "NetrShareGetInfo[502]"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lw8/g;

    .line 17
    .line 18
    invoke-virtual {p1}, Lw8/g;->j()Lx8/i;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lx8/g;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lu8/a;->R(Lx8/g;)Lv8/e;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public G(Ljava/lang/String;)Lv8/f;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lw8/f$f;

    .line 2
    .line 3
    invoke-static {p1}, LD8/d$b;->l(Ljava/lang/String;)LD8/d$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lw8/f$f;-><init>(LD8/d$b;)V

    .line 8
    .line 9
    .line 10
    const-string p1, "NetrShareGetInfo[503]"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lw8/g;

    .line 17
    .line 18
    invoke-virtual {p1}, Lw8/g;->j()Lx8/i;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lx8/h;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lu8/a;->S(Lx8/h;)Lv8/f;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public H()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lv8/a;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lu8/a$a;

    .line 2
    .line 3
    const-wide/32 v1, 0x100000

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p0, v1, v2}, Lu8/a$a;-><init>(Lu8/a;J)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lu8/a$g;->a()Lu8/a$g;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lu8/a$g;->e()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public I()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lv8/b;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lu8/a$b;

    .line 2
    .line 3
    const-wide/32 v1, 0x100000

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p0, v1, v2}, Lu8/a$b;-><init>(Lu8/a;J)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lu8/a$g;->a()Lu8/a$g;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lu8/a$g;->e()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public J()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lv8/c;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lu8/a$c;

    .line 2
    .line 3
    const-wide/32 v1, 0x100000

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p0, v1, v2}, Lu8/a$c;-><init>(Lu8/a;J)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lu8/a$g;->a()Lu8/a$g;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lu8/a$g;->e()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public K()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lv8/d;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lu8/a$d;

    .line 2
    .line 3
    const-wide/32 v1, 0x100000

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p0, v1, v2}, Lu8/a$d;-><init>(Lu8/a;J)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lu8/a$g;->a()Lu8/a$g;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lu8/a$g;->e()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public L()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lv8/e;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lu8/a$e;

    .line 2
    .line 3
    const-wide/32 v1, 0x100000

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p0, v1, v2}, Lu8/a$e;-><init>(Lu8/a;J)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lu8/a$g;->a()Lu8/a$g;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lu8/a$g;->e()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public M()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lv8/f;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lu8/a$f;

    .line 2
    .line 3
    const-wide/32 v1, 0x100000

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p0, v1, v2}, Lu8/a$f;-><init>(Lu8/a;J)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lu8/a$g;->a()Lu8/a$g;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lu8/a$g;->e()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public final N(Lx8/c;)Lv8/a;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    new-instance v0, Lv8/a;

    .line 6
    .line 7
    invoke-virtual {p1}, Lx8/i;->g()LD8/d$b;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, LE8/a;->p(LD8/d;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-direct {v0, p1}, Lv8/a;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public final O(Lx8/d;)Lv8/b;
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    new-instance v0, Lv8/b;

    .line 6
    .line 7
    invoke-virtual {p1}, Lx8/i;->g()LD8/d$b;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0, v1}, LE8/a;->p(LD8/d;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p1}, Lx8/d;->j()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-virtual {p1}, Lx8/d;->i()LD8/d$b;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1}, LE8/a;->p(LD8/d;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-direct {v0, v1, v2, p1}, Lv8/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-object v0
.end method

.method public final P(Lx8/e;)Lv8/c;
    .locals 10

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    new-instance v9, Lv8/c;

    .line 6
    .line 7
    invoke-virtual {p1}, Lx8/i;->g()LD8/d$b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0}, LE8/a;->p(LD8/d;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p1}, Lx8/d;->j()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-virtual {p1}, Lx8/d;->i()LD8/d$b;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, v0}, LE8/a;->p(LD8/d;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {p1}, Lx8/e;->q()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    invoke-virtual {p1}, Lx8/e;->n()I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    invoke-virtual {p1}, Lx8/e;->m()I

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    invoke-virtual {p1}, Lx8/e;->p()LD8/d$b;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p0, v0}, LE8/a;->p(LD8/d;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v7

    .line 47
    invoke-virtual {p1}, Lx8/e;->o()LD8/d$b;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p0, p1}, LE8/a;->p(LD8/d;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    move-object v0, v9

    .line 56
    invoke-direct/range {v0 .. v8}, Lv8/c;-><init>(Ljava/lang/String;ILjava/lang/String;IIILjava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    return-object v9
.end method

.method public final Q(Lx8/f;)Lv8/d;
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    new-instance v0, Lv8/d;

    .line 6
    .line 7
    invoke-virtual {p1}, Lx8/i;->g()LD8/d$b;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0, v1}, LE8/a;->p(LD8/d;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p1}, Lx8/d;->j()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-virtual {p1}, Lx8/d;->i()LD8/d$b;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {p0, v3}, LE8/a;->p(LD8/d;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {p1}, Lx8/f;->m()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-direct {v0, v1, v2, v3, p1}, Lv8/d;-><init>(Ljava/lang/String;ILjava/lang/String;I)V

    .line 32
    .line 33
    .line 34
    return-object v0
.end method

.method public final R(Lx8/g;)Lv8/e;
    .locals 11

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    new-instance v10, Lv8/e;

    .line 6
    .line 7
    invoke-virtual {p1}, Lx8/i;->g()LD8/d$b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0}, LE8/a;->p(LD8/d;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p1}, Lx8/d;->j()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-virtual {p1}, Lx8/d;->i()LD8/d$b;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, v0}, LE8/a;->p(LD8/d;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {p1}, Lx8/e;->q()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    invoke-virtual {p1}, Lx8/e;->n()I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    invoke-virtual {p1}, Lx8/e;->m()I

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    invoke-virtual {p1}, Lx8/e;->p()LD8/d$b;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p0, v0}, LE8/a;->p(LD8/d;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v7

    .line 47
    invoke-virtual {p1}, Lx8/e;->o()LD8/d$b;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {p0, v0}, LE8/a;->p(LD8/d;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    invoke-virtual {p1}, Lx8/g;->w()[B

    .line 56
    .line 57
    .line 58
    move-result-object v9

    .line 59
    move-object v0, v10

    .line 60
    invoke-direct/range {v0 .. v9}, Lv8/e;-><init>(Ljava/lang/String;ILjava/lang/String;IIILjava/lang/String;Ljava/lang/String;[B)V

    .line 61
    .line 62
    .line 63
    return-object v10
.end method

.method public final S(Lx8/h;)Lv8/f;
    .locals 12

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    new-instance v11, Lv8/f;

    .line 6
    .line 7
    invoke-virtual {p1}, Lx8/i;->g()LD8/d$b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0}, LE8/a;->p(LD8/d;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p1}, Lx8/d;->j()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-virtual {p1}, Lx8/d;->i()LD8/d$b;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, v0}, LE8/a;->p(LD8/d;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {p1}, Lx8/e;->q()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    invoke-virtual {p1}, Lx8/e;->n()I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    invoke-virtual {p1}, Lx8/e;->m()I

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    invoke-virtual {p1}, Lx8/e;->p()LD8/d$b;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p0, v0}, LE8/a;->p(LD8/d;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v7

    .line 47
    invoke-virtual {p1}, Lx8/e;->o()LD8/d$b;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {p0, v0}, LE8/a;->p(LD8/d;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    invoke-virtual {p1}, Lx8/h;->x()LD8/d$b;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p0, v0}, LE8/a;->p(LD8/d;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v9

    .line 63
    invoke-virtual {p1}, Lx8/h;->w()[B

    .line 64
    .line 65
    .line 66
    move-result-object v10

    .line 67
    move-object v0, v11

    .line 68
    invoke-direct/range {v0 .. v10}, Lv8/f;-><init>(Ljava/lang/String;ILjava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;[B)V

    .line 69
    .line 70
    .line 71
    return-object v11
.end method
