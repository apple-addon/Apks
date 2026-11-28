.class public final Lmh/f;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(Lmh/q;)LV0/v;
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lmh/q$b;

    .line 7
    .line 8
    const/16 v1, 0x14

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    instance-of v0, p0, Lmh/q$c;

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    instance-of v0, p0, Lmh/q$a;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    check-cast p0, Lmh/q$a;

    .line 22
    .line 23
    iget-object p0, p0, Lmh/q$a;->a:LV0/v;

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_0
    new-instance p0, Lai/n;

    .line 27
    .line 28
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    check-cast p0, Lmh/q$c;

    .line 33
    .line 34
    new-instance p0, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {p0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 37
    .line 38
    .line 39
    sget p0, LV0/y;->j:I

    .line 40
    .line 41
    throw v2

    .line 42
    :cond_2
    check-cast p0, Lmh/q$b;

    .line 43
    .line 44
    new-instance p0, Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-direct {p0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 47
    .line 48
    .line 49
    sget p0, LV0/y;->j:I

    .line 50
    .line 51
    throw v2
.end method
