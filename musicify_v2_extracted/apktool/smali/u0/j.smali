.class public final synthetic Lu0/j;
.super Lkotlin/jvm/internal/a;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/a;",
        "Loi/p<",
        "Ljava/lang/Float;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Ljava/lang/Float;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 8
    .line 9
    iget-object p0, p0, Lkotlin/jvm/internal/a;->a:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Lu0/m;

    .line 12
    .line 13
    invoke-virtual {p0}, Lu0/m;->b()Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    const/4 v0, 0x0

    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_0
    invoke-virtual {p0}, Lu0/m;->a()F

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    iget-object v1, p0, Lu0/m;->g:Lz0/z0;

    .line 26
    .line 27
    invoke-virtual {v1}, Lz0/p1;->a()F

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    cmpl-float p2, p2, v1

    .line 32
    .line 33
    if-lez p2, :cond_1

    .line 34
    .line 35
    iget-object p2, p0, Lu0/m;->b:Lz0/t0;

    .line 36
    .line 37
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    check-cast p2, Loi/a;

    .line 42
    .line 43
    invoke-interface {p2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    :cond_1
    new-instance p2, Lu0/l;

    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    invoke-direct {p2, p0, v0, v1}, Lu0/l;-><init>(Lu0/m;FLkotlin/coroutines/Continuation;)V

    .line 50
    .line 51
    .line 52
    const/4 v2, 0x3

    .line 53
    iget-object v3, p0, Lu0/m;->a:LNj/G;

    .line 54
    .line 55
    invoke-static {v3, v1, v1, p2, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 56
    .line 57
    .line 58
    iget-object p0, p0, Lu0/m;->f:Lz0/z0;

    .line 59
    .line 60
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    cmpg-float p2, p2, v0

    .line 65
    .line 66
    if-nez p2, :cond_2

    .line 67
    .line 68
    :goto_0
    move p1, v0

    .line 69
    goto :goto_1

    .line 70
    :cond_2
    cmpg-float p2, p1, v0

    .line 71
    .line 72
    if-gez p2, :cond_3

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_3
    :goto_1
    invoke-virtual {p0, v0}, Lz0/p1;->o(F)V

    .line 76
    .line 77
    .line 78
    move v0, p1

    .line 79
    :goto_2
    new-instance p0, Ljava/lang/Float;

    .line 80
    .line 81
    invoke-direct {p0, v0}, Ljava/lang/Float;-><init>(F)V

    .line 82
    .line 83
    .line 84
    return-object p0
.end method
