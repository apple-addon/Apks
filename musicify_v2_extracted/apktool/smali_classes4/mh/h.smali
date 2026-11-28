.class public final Lmh/h;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Lmh/w;Lmh/x;Loi/l;)LO0/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Lmh/w;",
            "Lmh/x;",
            "Loi/l<",
            "-",
            "Lmh/o;",
            "Lkotlin/Unit;",
            ">;)",
            "LO0/i;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "style"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lmh/l;

    .line 12
    .line 13
    invoke-direct {v0, p1, p2, p3}, Lmh/l;-><init>(Lmh/w;Lmh/x;Loi/l;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static b(LO0/i;Lmh/w;Lmh/x;Loi/l;I)LO0/i;
    .locals 1

    .line 1
    and-int/lit8 v0, p4, 0x2

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p2, Lmh/x;->f:Lmh/x;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    const/4 p3, 0x0

    .line 12
    :cond_1
    invoke-static {p0, p1, p2, p3}, Lmh/h;->a(LO0/i;Lmh/w;Lmh/x;Loi/l;)LO0/i;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
