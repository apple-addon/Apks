.class public final Lja/c$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LK2/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lja/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LK2/e<",
        "LO2/e;",
        ">;"
    }
.end annotation


# virtual methods
.method public final e()Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LO2/e;

    .line 2
    .line 3
    sget-object p0, Lja/c;->a:Lja/c;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    sget-object p0, Lja/c;->u:LO2/e$a;

    .line 9
    .line 10
    invoke-virtual {p1, p0}, LO2/e;->b(LO2/e$a;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public final g(Ljava/lang/Object;LK2/h;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LO2/e;

    .line 2
    .line 3
    invoke-virtual {p1}, LO2/e;->d()LO2/a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    sget-object p1, Lja/c;->a:Lja/c;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object p1, Lja/c;->u:LO2/e$a;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, LO2/a;->c(LO2/e$a;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    check-cast p2, Ljava/lang/String;

    .line 19
    .line 20
    if-eqz p2, :cond_6

    .line 21
    .line 22
    sget-object v0, Lja/c;->v:LO2/e$a;

    .line 23
    .line 24
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const v2, -0x34e38dd1    # -1.0252847E7f

    .line 29
    .line 30
    .line 31
    if-eq v1, v2, :cond_4

    .line 32
    .line 33
    const v2, 0x2eef76

    .line 34
    .line 35
    .line 36
    if-eq v1, v2, :cond_2

    .line 37
    .line 38
    const v2, 0x6233516

    .line 39
    .line 40
    .line 41
    if-eq v1, v2, :cond_0

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const-string v1, "light"

    .line 45
    .line 46
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const/4 p2, 0x1

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    const-string v1, "dark"

    .line 56
    .line 57
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-nez v1, :cond_3

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_3
    const/4 p2, 0x2

    .line 65
    goto :goto_1

    .line 66
    :cond_4
    const-string v1, "system"

    .line 67
    .line 68
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-nez v1, :cond_5

    .line 73
    .line 74
    :goto_0
    invoke-static {p2}, LGj/v;->q(Ljava/lang/String;)Ljava/lang/Integer;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    if-eqz p2, :cond_5

    .line 79
    .line 80
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 81
    .line 82
    .line 83
    move-result p2

    .line 84
    goto :goto_1

    .line 85
    :cond_5
    const/4 p2, -0x1

    .line 86
    :goto_1
    new-instance v1, Ljava/lang/Integer;

    .line 87
    .line 88
    invoke-direct {v1, p2}, Ljava/lang/Integer;-><init>(I)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0, v0, v1}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    :cond_6
    invoke-virtual {p0, p1}, LO2/a;->g(LO2/e$a;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, LO2/e;->e()LO2/a;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    return-object p0
.end method
