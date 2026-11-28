.class public final LRb/c;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lz0/n;)LRb/b;
    .locals 1

    .line 1
    sget-object v0, LRb/n;->l:Lz0/E1;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LRb/b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static final b(Lz0/n;)LRb/d;
    .locals 1

    .line 1
    sget-object v0, LRb/n;->l:Lz0/E1;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    instance-of v0, p0, LRb/d;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    check-cast p0, LRb/d;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    :goto_0
    if-eqz p0, :cond_1

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string v0, "No CollectionArtworkColors provided \u2014 is this composable outside a collection page?"

    .line 21
    .line 22
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0
.end method

.method public static final c(Lla/a;Lz0/n;)LRb/b;
    .locals 8

    .line 1
    const v0, -0x181b018c

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0xcaae6e6

    .line 8
    .line 9
    .line 10
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p1, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 24
    .line 25
    if-ne v1, v0, :cond_2

    .line 26
    .line 27
    :cond_0
    if-eqz p0, :cond_1

    .line 28
    .line 29
    new-instance v2, LRb/b;

    .line 30
    .line 31
    invoke-virtual {p0}, Lm7/c;->d()Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    iget v0, p0, Lm7/c;->b:I

    .line 36
    .line 37
    invoke-static {v0}, LF3/m;->c(I)J

    .line 38
    .line 39
    .line 40
    move-result-wide v4

    .line 41
    invoke-virtual {p0}, Lla/a;->a()Lm7/d;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    invoke-virtual {p0}, Lm7/c;->c()Lm7/d$a;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    invoke-direct/range {v2 .. v7}, LRb/b;-><init>(ZJLm7/d;Lm7/d$a;)V

    .line 50
    .line 51
    .line 52
    move-object v1, v2

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    const/4 p0, 0x0

    .line 55
    move-object v1, p0

    .line 56
    :goto_0
    invoke-interface {p1, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :cond_2
    check-cast v1, LRb/b;

    .line 60
    .line 61
    invoke-interface {p1}, Lz0/n;->J()V

    .line 62
    .line 63
    .line 64
    invoke-interface {p1}, Lz0/n;->J()V

    .line 65
    .line 66
    .line 67
    return-object v1
.end method
