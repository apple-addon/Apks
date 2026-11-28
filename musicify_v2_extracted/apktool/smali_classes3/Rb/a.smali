.class public final LRb/a;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(JLz0/n;I)J
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    sget-wide p0, LV0/y;->h:J

    .line 6
    .line 7
    :cond_0
    invoke-static {p2}, LRb/c;->a(Lz0/n;)LRb/b;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    if-eqz p2, :cond_1

    .line 12
    .line 13
    iget-wide p0, p2, LRb/b;->b:J

    .line 14
    .line 15
    :cond_1
    return-wide p0
.end method

.method public static final b(Lz0/n;)J
    .locals 2

    .line 1
    sget-wide v0, LV0/y;->e:J

    .line 2
    .line 3
    invoke-static {p0}, LRb/c;->a(Lz0/n;)LRb/b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    return-wide v0

    .line 10
    :cond_0
    iget-object p0, p0, LRb/b;->c:Lm7/d;

    .line 11
    .line 12
    iget p0, p0, Lm7/d;->i:I

    .line 13
    .line 14
    invoke-static {p0}, LF3/m;->c(I)J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    return-wide v0
.end method

.method public static final c(Lz0/n;)J
    .locals 2

    .line 1
    invoke-static {p0}, LRb/c;->a(Lz0/n;)LRb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 8
    .line 9
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Lbc/a;

    .line 14
    .line 15
    iget-wide v0, p0, Lbc/a;->I:J

    .line 16
    .line 17
    return-wide v0

    .line 18
    :cond_0
    iget-object p0, v0, LRb/b;->d:Lm7/d$a;

    .line 19
    .line 20
    iget p0, p0, Lm7/d$a;->j:I

    .line 21
    .line 22
    invoke-static {p0}, LF3/m;->c(I)J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    return-wide v0
.end method

.method public static final d(Lz0/n;)J
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    const-wide/16 v1, 0x0

    .line 3
    .line 4
    invoke-static {v1, v2, p0, v0}, LRb/a;->g(JLz0/n;I)J

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    return-wide v0
.end method

.method public static final e(Lz0/n;)J
    .locals 2

    .line 1
    invoke-static {p0}, LRb/c;->a(Lz0/n;)LRb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 8
    .line 9
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Lbc/a;

    .line 14
    .line 15
    iget-wide v0, p0, Lbc/a;->d0:J

    .line 16
    .line 17
    return-wide v0

    .line 18
    :cond_0
    iget-object p0, v0, LRb/b;->d:Lm7/d$a;

    .line 19
    .line 20
    iget p0, p0, Lm7/d$a;->a:I

    .line 21
    .line 22
    invoke-static {p0}, LF3/m;->c(I)J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    return-wide v0
.end method

.method public static final f(Lz0/n;)J
    .locals 2

    .line 1
    invoke-static {p0}, LRb/c;->a(Lz0/n;)LRb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 8
    .line 9
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Lbc/a;

    .line 14
    .line 15
    iget-wide v0, p0, Lbc/a;->z:J

    .line 16
    .line 17
    return-wide v0

    .line 18
    :cond_0
    iget-object p0, v0, LRb/b;->c:Lm7/d;

    .line 19
    .line 20
    iget p0, p0, Lm7/d;->a:I

    .line 21
    .line 22
    invoke-static {p0}, LF3/m;->c(I)J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    return-wide v0
.end method

.method public static final g(JLz0/n;I)J
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    sget-object p0, LRb/n;->d:Lz0/E1;

    .line 6
    .line 7
    invoke-interface {p2, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lbc/a;

    .line 12
    .line 13
    iget-wide p0, p0, Lbc/a;->A:J

    .line 14
    .line 15
    :cond_0
    invoke-static {p2}, LRb/c;->a(Lz0/n;)LRb/b;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    if-nez p2, :cond_1

    .line 20
    .line 21
    return-wide p0

    .line 22
    :cond_1
    iget-object p0, p2, LRb/b;->d:Lm7/d$a;

    .line 23
    .line 24
    iget p0, p0, Lm7/d$a;->b:I

    .line 25
    .line 26
    invoke-static {p0}, LF3/m;->c(I)J

    .line 27
    .line 28
    .line 29
    move-result-wide p0

    .line 30
    return-wide p0
.end method

.method public static final h(JLz0/n;I)J
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    sget-object p0, LRb/n;->d:Lz0/E1;

    .line 6
    .line 7
    invoke-interface {p2, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lbc/a;

    .line 12
    .line 13
    iget-wide p0, p0, Lbc/a;->C:J

    .line 14
    .line 15
    :cond_0
    invoke-static {p2}, LRb/c;->a(Lz0/n;)LRb/b;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    if-nez p2, :cond_1

    .line 20
    .line 21
    return-wide p0

    .line 22
    :cond_1
    iget-object p0, p2, LRb/b;->d:Lm7/d$a;

    .line 23
    .line 24
    iget p0, p0, Lm7/d$a;->c:I

    .line 25
    .line 26
    invoke-static {p0}, LF3/m;->c(I)J

    .line 27
    .line 28
    .line 29
    move-result-wide p0

    .line 30
    return-wide p0
.end method
