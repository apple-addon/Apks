.class public final LH/W0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final a(JLI/E;Lz0/n;)Lz0/D1;
    .locals 10

    .line 1
    invoke-static {p0, p1}, LV0/y;->f(J)LW0/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p3, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 16
    .line 17
    if-ne v1, v0, :cond_1

    .line 18
    .line 19
    :cond_0
    sget-object v0, LH/a0;->a:LH/a0$a;

    .line 20
    .line 21
    invoke-static {p0, p1}, LV0/y;->f(J)LW0/c;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, LH/a0$a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    move-object v1, v0

    .line 30
    check-cast v1, LI/S0;

    .line 31
    .line 32
    invoke-interface {p3, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    move-object v3, v1

    .line 36
    check-cast v3, LI/S0;

    .line 37
    .line 38
    new-instance v2, LV0/y;

    .line 39
    .line 40
    invoke-direct {v2, p0, p1}, LV0/y;-><init>(J)V

    .line 41
    .line 42
    .line 43
    const/16 v9, 0x8

    .line 44
    .line 45
    const/4 v5, 0x0

    .line 46
    const-string v6, "ColorAnimation"

    .line 47
    .line 48
    const/4 v8, 0x0

    .line 49
    move-object v4, p2

    .line 50
    move-object v7, p3

    .line 51
    invoke-static/range {v2 .. v9}, LI/g;->c(Ljava/lang/Object;LI/S0;LI/E;Ljava/lang/Float;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method
