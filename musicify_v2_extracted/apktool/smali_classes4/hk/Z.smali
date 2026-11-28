.class public final Lhk/Z;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lgk/c;Ljava/lang/Object;Lbk/j;)Lgk/l;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lgk/c;",
            "TT;",
            "Lbk/j<",
            "-TT;>;)",
            "Lgk/l;"
        }
    .end annotation

    .line 1
    const-string v0, "json"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "serializer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lkotlin/jvm/internal/F;

    .line 12
    .line 13
    invoke-direct {v0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v1, Lhk/J;

    .line 17
    .line 18
    new-instance v2, LK/F;

    .line 19
    .line 20
    const/4 v3, 0x6

    .line 21
    invoke-direct {v2, v0, v3}, LK/F;-><init>(Ljava/lang/Object;I)V

    .line 22
    .line 23
    .line 24
    invoke-direct {v1, p0, v2}, Lhk/J;-><init>(Lgk/c;Loi/l;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, p2, p1}, Lhk/e;->P(Lbk/j;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object p0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 31
    .line 32
    if-eqz p0, :cond_0

    .line 33
    .line 34
    check-cast p0, Lgk/l;

    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_0
    const-string p0, "result"

    .line 38
    .line 39
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const/4 p0, 0x0

    .line 43
    throw p0
.end method
