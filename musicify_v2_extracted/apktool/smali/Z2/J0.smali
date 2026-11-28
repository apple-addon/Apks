.class public final synthetic LZ2/J0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LZ2/V;

    .line 2
    .line 3
    check-cast p2, LX2/s$b;

    .line 4
    .line 5
    instance-of p0, p2, Lg3/E;

    .line 6
    .line 7
    if-nez p0, :cond_1

    .line 8
    .line 9
    instance-of p0, p2, Lg3/r;

    .line 10
    .line 11
    if-nez p0, :cond_1

    .line 12
    .line 13
    instance-of p0, p2, LZ2/I;

    .line 14
    .line 15
    if-nez p0, :cond_1

    .line 16
    .line 17
    instance-of p0, p2, LZ2/h;

    .line 18
    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p0, p1, LZ2/V;->b:LX2/s;

    .line 23
    .line 24
    invoke-interface {p0, p2}, LX2/s;->d(LX2/s;)LX2/s;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    new-instance p2, LZ2/V;

    .line 29
    .line 30
    iget-object p1, p1, LZ2/V;->a:LX2/s;

    .line 31
    .line 32
    invoke-direct {p2, p1, p0}, LZ2/V;-><init>(LX2/s;LX2/s;)V

    .line 33
    .line 34
    .line 35
    return-object p2

    .line 36
    :cond_1
    :goto_0
    iget-object p0, p1, LZ2/V;->a:LX2/s;

    .line 37
    .line 38
    invoke-interface {p0, p2}, LX2/s;->d(LX2/s;)LX2/s;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    new-instance p2, LZ2/V;

    .line 43
    .line 44
    iget-object p1, p1, LZ2/V;->b:LX2/s;

    .line 45
    .line 46
    invoke-direct {p2, p0, p1}, LZ2/V;-><init>(LX2/s;LX2/s;)V

    .line 47
    .line 48
    .line 49
    return-object p2
.end method
