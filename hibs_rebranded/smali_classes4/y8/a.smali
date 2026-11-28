.class public Ly8/a;
.super LE8/a;
.source "SourceFile"


# static fields
.field public static final b:I = 0xf003f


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

.method private u(Lc8/a;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    new-instance v1, LB8/c;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v1, p1}, LB8/c;-><init>([B)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v1}, LE8/a;->a(Lg8/f;)Lg8/g;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lg8/d;

    .line 19
    .line 20
    sget-object v1, Lh8/a;->b:Lh8/a;

    .line 21
    .line 22
    invoke-virtual {p1}, Lg8/g;->f()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-virtual {v1, v2}, Lh8/a;->c(I)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    return p1

    .line 34
    :cond_1
    sget-object v1, Lh8/a;->ds:Lh8/a;

    .line 35
    .line 36
    invoke-virtual {p1}, Lg8/g;->f()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    invoke-virtual {v1, v2}, Lh8/a;->c(I)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    return v0

    .line 47
    :cond_2
    new-instance v0, Lb8/f;

    .line 48
    .line 49
    const-string v1, "RCloseServiceHandle"

    .line 50
    .line 51
    invoke-virtual {p1}, Lg8/g;->f()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    invoke-direct {v0, v1, p1}, Lb8/f;-><init>(Ljava/lang/String;I)V

    .line 56
    .line 57
    .line 58
    throw v0
.end method


# virtual methods
.method public final A(LC8/a;)Lz8/c;
    .locals 12

    .line 1
    invoke-virtual {p1}, LC8/a;->h()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, LA8/g;->a(I)LA8/g;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {p1}, LC8/a;->i()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {v0}, LA8/d;->a(I)LA8/d;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {p1}, LC8/a;->g()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {v0}, LA8/b;->a(I)LA8/b;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-virtual {p1}, LC8/a;->k()LD8/d$b;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p0, v0}, LE8/a;->p(LD8/d;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-virtual {p1}, LC8/a;->n()LD8/d$b;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p0, v0}, LE8/a;->p(LD8/d;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    invoke-virtual {p1}, LC8/a;->j()I

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    invoke-virtual {p1}, LC8/a;->l()[Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v8

    .line 49
    invoke-virtual {p1}, LC8/a;->o()LD8/d$b;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p0, v0}, LE8/a;->p(LD8/d;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v9

    .line 57
    invoke-virtual {p1}, LC8/a;->m()LD8/d$b;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p0, p1}, LE8/a;->p(LD8/d;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v10

    .line 65
    new-instance p1, Lz8/c;

    .line 66
    .line 67
    const/4 v11, 0x0

    .line 68
    move-object v1, p1

    .line 69
    invoke-direct/range {v1 .. v11}, Lz8/c;-><init>(LA8/g;LA8/d;LA8/b;Ljava/lang/String;Ljava/lang/String;I[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    return-object p1
.end method

.method public final B(LC8/b;)Lz8/f;
    .locals 9

    .line 1
    invoke-virtual {p1}, LC8/b;->k()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, LA8/g;->a(I)LA8/g;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {p1}, LC8/b;->i()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {v0}, LA8/f;->a(I)LA8/f;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {p1}, LC8/b;->h()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {v0}, LA8/h;->a(I)LA8/h;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    new-instance v0, Lz8/f;

    .line 26
    .line 27
    invoke-virtual {p1}, LC8/b;->m()I

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    invoke-virtual {p1}, LC8/b;->j()I

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    invoke-virtual {p1}, LC8/b;->g()I

    .line 36
    .line 37
    .line 38
    move-result v7

    .line 39
    invoke-virtual {p1}, LC8/b;->l()I

    .line 40
    .line 41
    .line 42
    move-result v8

    .line 43
    move-object v1, v0

    .line 44
    invoke-direct/range {v1 .. v8}, Lz8/f;-><init>(LA8/g;LA8/f;LA8/h;IIII)V

    .line 45
    .line 46
    .line 47
    return-object v0
.end method

.method public C(Lz8/d;)Lz8/b;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LB8/i;

    .line 2
    .line 3
    invoke-virtual {p1}, Lc8/a;->b()[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, LB8/i;-><init>([B)V

    .line 8
    .line 9
    .line 10
    const-string p1, "RQueryServiceStatus"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, LB8/j;

    .line 17
    .line 18
    invoke-virtual {p1}, LB8/j;->i()LC8/b;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0, p1}, Ly8/a;->B(LC8/b;)Lz8/f;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public D(Lz8/d;)Lz8/a;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LB8/g;

    .line 2
    .line 3
    invoke-virtual {p1}, Lc8/a;->b()[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/16 v1, 0x2000

    .line 8
    .line 9
    invoke-direct {v0, p1, v1}, LB8/g;-><init>([BI)V

    .line 10
    .line 11
    .line 12
    const-string p1, "RQueryServiceConfigW"

    .line 13
    .line 14
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, LB8/h;

    .line 19
    .line 20
    invoke-virtual {p1}, LB8/h;->i()LC8/a;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, Ly8/a;->A(LC8/a;)Lz8/c;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public E(Lz8/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LB8/k;

    .line 2
    .line 3
    invoke-virtual {p1}, Lc8/a;->b()[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, LB8/k;-><init>([B)V

    .line 8
    .line 9
    .line 10
    const-string p1, "RStartServiceW"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public F(Lz8/d;)Lz8/b;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, LA8/a;->b:LA8/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Ly8/a;->x(Lz8/d;LA8/a;)Lz8/b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public t(Lz8/d;Lz8/a;)V
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v12, LB8/a;

    .line 2
    .line 3
    invoke-virtual {p1}, Lc8/a;->b()[B

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {p2}, Lz8/a;->a()LA8/g;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, LA8/g;->b()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-interface {p2}, Lz8/a;->b()LA8/d;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, LA8/d;->b()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    invoke-interface {p2}, Lz8/a;->i()LA8/b;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, LA8/b;->b()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    invoke-interface {p2}, Lz8/a;->f()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1}, LE8/a;->r(Ljava/lang/String;)LD8/d$b;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    invoke-interface {p2}, Lz8/a;->e()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p0, p1}, LE8/a;->r(Ljava/lang/String;)LD8/d$b;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    invoke-interface {p2}, Lz8/a;->c()I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object v7

    .line 55
    invoke-interface {p2}, Lz8/a;->h()[Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    invoke-interface {p2}, Lz8/a;->g()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p0, p1}, LE8/a;->r(Ljava/lang/String;)LD8/d$b;

    .line 64
    .line 65
    .line 66
    move-result-object v9

    .line 67
    invoke-interface {p2}, Lz8/a;->getPassword()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v10

    .line 71
    invoke-interface {p2}, Lz8/a;->d()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p0, p1}, LE8/a;->r(Ljava/lang/String;)LD8/d$b;

    .line 76
    .line 77
    .line 78
    move-result-object v11

    .line 79
    move-object v0, v12

    .line 80
    invoke-direct/range {v0 .. v11}, LB8/a;-><init>([BIIILD8/d$b;LD8/d$b;Ljava/lang/Integer;[Ljava/lang/String;LD8/d$b;Ljava/lang/String;LD8/d$b;)V

    .line 81
    .line 82
    .line 83
    const-string p1, "RChangeServiceConfigW"

    .line 84
    .line 85
    invoke-virtual {p0, v12, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public v(Lz8/d;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ly8/a;->u(Lc8/a;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public w(Lz8/e;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ly8/a;->u(Lc8/a;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public x(Lz8/d;LA8/a;)Lz8/b;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LB8/d;

    .line 2
    .line 3
    invoke-virtual {p1}, Lc8/a;->b()[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p2}, LA8/a;->a()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    invoke-direct {v0, p1, p2}, LB8/d;-><init>([BI)V

    .line 12
    .line 13
    .line 14
    const-string p1, "RControlServiceRequest"

    .line 15
    .line 16
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, LB8/j;

    .line 21
    .line 22
    invoke-virtual {p1}, LB8/j;->i()LC8/b;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0, p1}, Ly8/a;->B(LC8/b;)Lz8/f;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public y(Lz8/e;Ljava/lang/String;)Lz8/d;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LB8/f;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p2}, LE8/a;->r(Ljava/lang/String;)LD8/d$b;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    const v1, 0xf003f

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p1, p2, v1}, LB8/f;-><init>([BLD8/d$b;I)V

    .line 15
    .line 16
    .line 17
    new-instance p1, Lz8/d;

    .line 18
    .line 19
    const-string p2, "ROpenServiceWRequest"

    .line 20
    .line 21
    invoke-virtual {p0, v0, p2}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    check-cast p2, Lg8/d;

    .line 26
    .line 27
    invoke-virtual {p2}, Lg8/d;->i()[B

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-direct {p1, p2}, Lz8/d;-><init>([B)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public z()Lz8/e;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LB8/e;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const v2, 0xf003f

    .line 5
    .line 6
    .line 7
    invoke-direct {v0, v1, v1, v2}, LB8/e;-><init>(LD8/d$b;LD8/d$b;I)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lz8/e;

    .line 11
    .line 12
    const-string v2, "ROpenSCManagerW"

    .line 13
    .line 14
    invoke-virtual {p0, v0, v2}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lg8/d;

    .line 19
    .line 20
    invoke-virtual {v0}, Lg8/d;->i()[B

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-direct {v1, v0}, Lz8/e;-><init>([B)V

    .line 25
    .line 26
    .line 27
    return-object v1
.end method
