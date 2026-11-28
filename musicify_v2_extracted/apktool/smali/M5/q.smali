.class public final LM5/q;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LV5/a;Ljava/lang/String;Loi/a;)LT1/c$d;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LM5/o;

    .line 7
    .line 8
    invoke-direct {v0, p1, p0, p2}, LM5/o;-><init>(Ljava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LT1/c;->a(LT1/c$c;)LT1/c$d;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static b(Lei/e;Loi/p;)LT1/c$d;
    .locals 2

    .line 1
    sget-object v0, LNj/I;->DEFAULT:LNj/I;

    .line 2
    .line 3
    const-string v1, "context"

    .line 4
    .line 5
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "start"

    .line 9
    .line 10
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    new-instance v1, LJ4/N2;

    .line 14
    .line 15
    invoke-direct {v1, p0, v0, p1}, LJ4/N2;-><init>(Lei/e;LNj/I;Loi/p;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v1}, LT1/c;->a(LT1/c$c;)LT1/c$d;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
