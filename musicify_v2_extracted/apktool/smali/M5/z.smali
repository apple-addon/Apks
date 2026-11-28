.class public final LM5/z;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LM5/c;Ljava/lang/String;LV5/a;Loi/a;)LM5/w;
    .locals 7

    .line 1
    const-string v0, "tracer"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "label"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "executor"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v6, Landroidx/lifecycle/MutableLiveData;

    .line 17
    .line 18
    sget-object v0, LM5/v;->b:LM5/v$a$b;

    .line 19
    .line 20
    invoke-direct {v6, v0}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    new-instance v1, LM5/x;

    .line 24
    .line 25
    move-object v3, p0

    .line 26
    move-object v4, p1

    .line 27
    move-object v2, p2

    .line 28
    move-object v5, p3

    .line 29
    invoke-direct/range {v1 .. v6}, LM5/x;-><init>(LV5/a;LM5/c;Ljava/lang/String;Loi/a;Landroidx/lifecycle/MutableLiveData;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v1}, LT1/c;->a(LT1/c$c;)LT1/c$d;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    new-instance p1, LM5/w;

    .line 37
    .line 38
    invoke-direct {p1, v6, p0}, LM5/w;-><init>(Landroidx/lifecycle/MutableLiveData;LT1/c$d;)V

    .line 39
    .line 40
    .line 41
    return-object p1
.end method
