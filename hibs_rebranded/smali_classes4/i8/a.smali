.class public Li8/a;
.super LE8/a;
.source "SourceFile"


# static fields
.field public static final b:I = 0x2000000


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


# virtual methods
.method public varargs A(Lj8/f;[Lc8/b;)[Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lj8/b;->a:Lj8/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2}, Li8/a;->z(Lj8/f;Lj8/b;[Lc8/b;)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public varargs B(Lj8/f;Lj8/b;[Ljava/lang/String;)[Lc8/b;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lk8/f;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p3}, LE8/a;->e([Ljava/lang/String;)[LD8/c$a;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    invoke-virtual {p2}, Lj8/b;->a()S

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    invoke-direct {v0, p1, p3, p2}, Lk8/f;-><init>([B[LD8/c$a;S)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x3

    .line 19
    new-array p1, p1, [Lh8/a;

    .line 20
    .line 21
    sget-object p2, Lh8/a;->b:Lh8/a;

    .line 22
    .line 23
    const/4 p3, 0x0

    .line 24
    aput-object p2, p1, p3

    .line 25
    .line 26
    sget-object p2, Lh8/a;->bs:Lh8/a;

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    aput-object p2, p1, v1

    .line 30
    .line 31
    sget-object p2, Lh8/a;->ks:Lh8/a;

    .line 32
    .line 33
    const/4 v2, 0x2

    .line 34
    aput-object p2, p1, v2

    .line 35
    .line 36
    const-string p2, "LsarLookupNames"

    .line 37
    .line 38
    invoke-virtual {p0, v0, p2, p1}, LE8/a;->b(Lg8/f;Ljava/lang/String;[Lh8/a;)Lg8/g;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Lk8/g;

    .line 43
    .line 44
    invoke-virtual {p1}, Lk8/g;->j()Ll8/l;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p2}, Ll8/l;->g()[Ll8/k;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    if-nez p2, :cond_0

    .line 53
    .line 54
    new-array p2, p3, [Ll8/k;

    .line 55
    .line 56
    :cond_0
    invoke-virtual {p1}, Lk8/g;->i()Ll8/e;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1}, Ll8/e;->g()[Ll8/m;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-nez p1, :cond_1

    .line 65
    .line 66
    new-array p1, p3, [Ll8/m;

    .line 67
    .line 68
    :cond_1
    array-length v0, p2

    .line 69
    new-array v0, v0, [Lc8/b;

    .line 70
    .line 71
    const/4 v2, 0x0

    .line 72
    :goto_0
    array-length v3, p2

    .line 73
    if-ge v2, v3, :cond_5

    .line 74
    .line 75
    aget-object v3, p2, v2

    .line 76
    .line 77
    if-nez v3, :cond_2

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    invoke-virtual {v3}, Ll8/k;->g()J

    .line 81
    .line 82
    .line 83
    move-result-wide v4

    .line 84
    long-to-int v5, v4

    .line 85
    if-gez v5, :cond_3

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_3
    aget-object v4, p1, v5

    .line 89
    .line 90
    invoke-virtual {v4}, Ll8/m;->h()LD8/a;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    if-nez v4, :cond_4

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_4
    invoke-virtual {p0, v4, p3}, LE8/a;->g(LD8/a;Z)Lc8/b;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    invoke-virtual {v3}, Ll8/k;->h()J

    .line 102
    .line 103
    .line 104
    move-result-wide v5

    .line 105
    invoke-virtual {v4, v5, v6}, Lc8/b;->f(J)Lc8/b;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    aput-object v3, v0, v2

    .line 110
    .line 111
    :goto_1
    add-int/2addr v2, v1

    .line 112
    goto :goto_0

    .line 113
    :cond_5
    return-object v0
.end method

.method public varargs C(Lj8/f;[Ljava/lang/String;)[Lc8/b;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lj8/b;->a:Lj8/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2}, Li8/a;->B(Lj8/f;Lj8/b;[Ljava/lang/String;)[Lc8/b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public D()Lj8/f;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/high16 v0, 0x2000000

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Li8/a;->E(I)Lj8/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public E(I)Lj8/f;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Li8/a;->F(Ljava/lang/String;I)Lj8/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public F(Ljava/lang/String;I)Lj8/f;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, ""

    .line 4
    .line 5
    :cond_0
    new-instance v0, Lk8/j;

    .line 6
    .line 7
    invoke-static {p1}, LD8/d$b;->l(Ljava/lang/String;)LD8/d$b;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v0, p1, p2}, Lk8/j;-><init>(LD8/d$b;I)V

    .line 12
    .line 13
    .line 14
    const-string p1, "LsarOpenPolicy2"

    .line 15
    .line 16
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lg8/d;

    .line 21
    .line 22
    invoke-virtual {p1}, Lg8/d;->i()[B

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0, p1}, Li8/a;->G([B)Lj8/f;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public final G([B)Lj8/f;
    .locals 1

    .line 1
    new-instance v0, Lj8/f;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lj8/f;-><init>([B)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public t(Lj8/f;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lk8/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lk8/a;-><init>([B)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, LE8/a;->a(Lg8/f;)Lg8/g;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lg8/d;

    .line 15
    .line 16
    sget-object v0, Lh8/a;->b:Lh8/a;

    .line 17
    .line 18
    invoke-virtual {p1}, Lg8/g;->f()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {v0, v1}, Lh8/a;->c(I)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    return p1

    .line 30
    :cond_0
    sget-object v0, Lh8/a;->ds:Lh8/a;

    .line 31
    .line 32
    invoke-virtual {p1}, Lg8/g;->f()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    invoke-virtual {v0, v1}, Lh8/a;->c(I)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    const/4 p1, 0x0

    .line 43
    return p1

    .line 44
    :cond_1
    new-instance v0, Lb8/f;

    .line 45
    .line 46
    const-string v1, "LsarClose"

    .line 47
    .line 48
    invoke-virtual {p1}, Lg8/g;->f()I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    invoke-direct {v0, v1, p1}, Lb8/f;-><init>(Ljava/lang/String;I)V

    .line 53
    .line 54
    .line 55
    throw v0
.end method

.method public u(Lj8/f;Lc8/b;)[Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lk8/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p2}, LE8/a;->l(Lc8/b;)LD8/a;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-direct {v0, p1, p2}, Lk8/b;-><init>([BLD8/a;)V

    .line 12
    .line 13
    .line 14
    const-string p1, "LsarEnumerateAccountRights"

    .line 15
    .line 16
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lk8/c;

    .line 21
    .line 22
    invoke-virtual {p1}, Lk8/c;->i()[LD8/c$a;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0, p1}, LE8/a;->k([LD8/c;)[Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public v(Lj8/f;Ljava/lang/String;)[Lc8/b;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lk8/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p2}, LD8/c$a;->j(Ljava/lang/String;)LD8/c$a;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-direct {v0, p1, p2}, Lk8/d;-><init>([BLD8/c$a;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x2

    .line 15
    new-array p1, p1, [Lh8/a;

    .line 16
    .line 17
    sget-object p2, Lh8/a;->b:Lh8/a;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    aput-object p2, p1, v1

    .line 21
    .line 22
    sget-object p2, Lh8/a;->cs:Lh8/a;

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    aput-object p2, p1, v1

    .line 26
    .line 27
    const-string p2, "LsarEnumerateAccountsWithUserRight"

    .line 28
    .line 29
    invoke-virtual {p0, v0, p2, p1}, LE8/a;->b(Lg8/f;Ljava/lang/String;[Lh8/a;)Lg8/g;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Lk8/e;

    .line 34
    .line 35
    invoke-virtual {p1}, Lk8/e;->i()[LD8/a;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p0, p1}, LE8/a;->h([LD8/a;)[Lc8/b;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    return-object p1
.end method

.method public w(Lj8/f;)Lj8/e;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lk8/k$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lk8/k$a;-><init>([B)V

    .line 8
    .line 9
    .line 10
    const-string p1, "LsarQueryInformationPolicy[5]"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lk8/l;

    .line 17
    .line 18
    invoke-virtual {p1}, Lk8/l;->j()Le8/d;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Ll8/b;

    .line 23
    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    return-object p1

    .line 28
    :cond_0
    new-instance v0, Lj8/e;

    .line 29
    .line 30
    invoke-virtual {p1}, Ll8/b;->g()LD8/c$a;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {p0, v1}, LE8/a;->i(LD8/c;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1}, Ll8/b;->h()LD8/a;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p0, p1}, LE8/a;->f(LD8/a;)Lc8/b;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-direct {v0, v1, p1}, Lj8/e;-><init>(Ljava/lang/String;Lc8/b;)V

    .line 47
    .line 48
    .line 49
    return-object v0
.end method

.method public x(Lj8/f;)Lj8/d;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lk8/k$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lk8/k$b;-><init>([B)V

    .line 8
    .line 9
    .line 10
    const-string p1, "LsarQueryInformationPolicy[2]"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lk8/l;

    .line 17
    .line 18
    invoke-virtual {p1}, Lk8/l;->j()Le8/d;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Ll8/c;

    .line 23
    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    return-object p1

    .line 28
    :cond_0
    new-instance v0, Lj8/d;

    .line 29
    .line 30
    invoke-virtual {p1}, Ll8/c;->g()C

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    const/4 v1, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v1, 0x0

    .line 39
    :goto_0
    invoke-virtual {p1}, Ll8/c;->h()[I

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-direct {v0, v1, p1}, Lj8/d;-><init>(Z[I)V

    .line 44
    .line 45
    .line 46
    return-object v0
.end method

.method public y(Lj8/f;)Lj8/e;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lk8/k$c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lk8/k$c;-><init>([B)V

    .line 8
    .line 9
    .line 10
    const-string p1, "LsarQueryInformationPolicy[3]"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lk8/l;

    .line 17
    .line 18
    invoke-virtual {p1}, Lk8/l;->j()Le8/d;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Ll8/d;

    .line 23
    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    return-object p1

    .line 28
    :cond_0
    new-instance v0, Lj8/e;

    .line 29
    .line 30
    invoke-virtual {p1}, Ll8/d;->g()LD8/c$a;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {p0, v1}, LE8/a;->i(LD8/c;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1}, Ll8/d;->h()LD8/a;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p0, p1}, LE8/a;->f(LD8/a;)Lc8/b;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-direct {v0, v1, p1}, Lj8/e;-><init>(Ljava/lang/String;Lc8/b;)V

    .line 47
    .line 48
    .line 49
    return-object v0
.end method

.method public varargs z(Lj8/f;Lj8/b;[Lc8/b;)[Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lk8/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p3}, LE8/a;->m([Lc8/b;)[LD8/a;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    invoke-virtual {p2}, Lj8/b;->a()S

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    invoke-direct {v0, p1, p3, p2}, Lk8/h;-><init>([B[LD8/a;S)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x3

    .line 19
    new-array p1, p1, [Lh8/a;

    .line 20
    .line 21
    sget-object p2, Lh8/a;->b:Lh8/a;

    .line 22
    .line 23
    const/4 p3, 0x0

    .line 24
    aput-object p2, p1, p3

    .line 25
    .line 26
    sget-object p2, Lh8/a;->bs:Lh8/a;

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    aput-object p2, p1, v1

    .line 30
    .line 31
    sget-object p2, Lh8/a;->ks:Lh8/a;

    .line 32
    .line 33
    const/4 v2, 0x2

    .line 34
    aput-object p2, p1, v2

    .line 35
    .line 36
    const-string p2, "LsarLookupSIDs"

    .line 37
    .line 38
    invoke-virtual {p0, v0, p2, p1}, LE8/a;->b(Lg8/f;Ljava/lang/String;[Lh8/a;)Lg8/g;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Lk8/i;

    .line 43
    .line 44
    invoke-virtual {p1}, Lk8/i;->k()Ll8/j;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, Ll8/j;->g()[Ll8/i;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-nez p1, :cond_0

    .line 53
    .line 54
    new-array p1, p3, [Ll8/i;

    .line 55
    .line 56
    :cond_0
    array-length p2, p1

    .line 57
    new-array p2, p2, [Ljava/lang/String;

    .line 58
    .line 59
    :goto_0
    array-length v0, p1

    .line 60
    if-ge p3, v0, :cond_1

    .line 61
    .line 62
    aget-object v0, p1, p3

    .line 63
    .line 64
    invoke-virtual {v0}, Ll8/i;->h()LD8/c;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {p0, v0}, LE8/a;->i(LD8/c;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    aput-object v0, p2, p3

    .line 73
    .line 74
    add-int/2addr p3, v1

    .line 75
    goto :goto_0

    .line 76
    :cond_1
    return-object p2
.end method
