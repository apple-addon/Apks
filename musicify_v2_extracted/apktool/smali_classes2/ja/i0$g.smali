.class public final Lja/i0$g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LK2/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lja/i0;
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
    sget-object p0, Lja/i0;->h:LO2/e$a;

    .line 4
    .line 5
    invoke-virtual {p1, p0}, LO2/e;->b(LO2/e$a;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final g(Ljava/lang/Object;LK2/h;)Ljava/lang/Object;
    .locals 1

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
    sget-object p1, Lja/i0;->h:LO2/e$a;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LO2/a;->c(LO2/e$a;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Ljava/lang/String;

    .line 14
    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    :try_start_0
    invoke-static {p1}, Lcom/apple/android/music/player/O;->valueOf(Ljava/lang/String;)Lcom/apple/android/music/player/O;

    .line 18
    .line 19
    .line 20
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    invoke-static {p1}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    :goto_0
    sget-object p2, Lcom/apple/android/music/player/O;->LYRICS:Lcom/apple/android/music/player/O;

    .line 28
    .line 29
    instance-of v0, p1, Lai/q$a;

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    move-object p1, p2

    .line 34
    :cond_0
    check-cast p1, Lcom/apple/android/music/player/O;

    .line 35
    .line 36
    sget-object p2, Lcom/apple/android/music/player/O;->PRONUNCIATION:Lcom/apple/android/music/player/O;

    .line 37
    .line 38
    if-ne p1, p2, :cond_1

    .line 39
    .line 40
    sget-object p1, Lcom/apple/android/music/player/O;->TRANSLITERATION:Lcom/apple/android/music/player/O;

    .line 41
    .line 42
    :cond_1
    sget-object p2, Lja/i0;->i:LO2/e$a;

    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    new-instance v0, Ljava/lang/Integer;

    .line 49
    .line 50
    invoke-direct {v0, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, p2, v0}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    :cond_2
    sget-object p1, Lja/i0;->h:LO2/e$a;

    .line 57
    .line 58
    invoke-virtual {p0, p1}, LO2/a;->g(LO2/e$a;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, LO2/e;->e()LO2/a;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    return-object p0
.end method
