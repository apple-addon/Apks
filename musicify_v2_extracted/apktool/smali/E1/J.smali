.class public final synthetic LE1/J;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LL0/w;

    .line 2
    .line 3
    check-cast p2, LE1/L;

    .line 4
    .line 5
    iget-object p0, p2, LE1/L;->a:Lz1/c;

    .line 6
    .line 7
    sget-object v0, Lz1/H;->a:LL0/u;

    .line 8
    .line 9
    invoke-static {p0, v0, p1}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    new-instance v0, Lz1/W;

    .line 14
    .line 15
    iget-wide v1, p2, LE1/L;->b:J

    .line 16
    .line 17
    invoke-direct {v0, v1, v2}, Lz1/W;-><init>(J)V

    .line 18
    .line 19
    .line 20
    sget-object p2, Lz1/H;->p:LL0/u;

    .line 21
    .line 22
    invoke-static {v0, p2, p1}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    filled-new-array {p0, p1}, [Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-static {p0}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method
