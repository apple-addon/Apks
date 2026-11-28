.class public final LC4/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LRe/Q;
.implements LDj/a$c;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LC4/f;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static final b(LQj/g;Ljava/lang/Object;Lei/e;Lz0/n;II)Lz0/t0;
    .locals 3

    .line 1
    and-int/lit8 p4, p5, 0x2

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    sget-object p2, Lei/f;->a:Lei/f;

    .line 6
    .line 7
    :cond_0
    invoke-interface {p3, p2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p4

    .line 11
    invoke-interface {p3, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p5

    .line 15
    or-int/2addr p4, p5

    .line 16
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p5

    .line 20
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    if-nez p4, :cond_1

    .line 24
    .line 25
    if-ne p5, v0, :cond_2

    .line 26
    .line 27
    :cond_1
    new-instance p5, Lz0/z1;

    .line 28
    .line 29
    invoke-direct {p5, p2, p0, v1}, Lz0/z1;-><init>(Lei/e;LQj/g;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {p3, p5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_2
    check-cast p5, Loi/p;

    .line 36
    .line 37
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p4

    .line 41
    if-ne p4, v0, :cond_3

    .line 42
    .line 43
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 44
    .line 45
    .line 46
    move-result-object p4

    .line 47
    invoke-interface {p3, p4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_3
    check-cast p4, Lz0/t0;

    .line 51
    .line 52
    invoke-interface {p3, p5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    if-nez p1, :cond_4

    .line 61
    .line 62
    if-ne v2, v0, :cond_5

    .line 63
    .line 64
    :cond_4
    new-instance v2, Lz0/x1;

    .line 65
    .line 66
    invoke-direct {v2, p5, p4, v1}, Lz0/x1;-><init>(Loi/p;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 67
    .line 68
    .line 69
    invoke-interface {p3, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    :cond_5
    check-cast v2, Loi/p;

    .line 73
    .line 74
    invoke-static {p0, p2, v2, p3}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 75
    .line 76
    .line 77
    return-object p4
.end method

.method public static final c(LQj/x0;Lz0/n;)Lz0/t0;
    .locals 6

    .line 1
    sget-object v2, Lei/f;->a:Lei/f;

    .line 2
    .line 3
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-object v3, p1

    .line 11
    invoke-static/range {v0 .. v5}, LC4/f;->b(LQj/g;Ljava/lang/Object;Lei/e;Lz0/n;II)Lz0/t0;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final e()LB0/c;
    .locals 4

    .line 1
    sget-object v0, Lz0/u1;->b:LH0/p;

    .line 2
    .line 3
    invoke-virtual {v0}, LH0/p;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, LB0/c;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    new-instance v1, LB0/c;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    new-array v3, v2, [Lz0/O;

    .line 15
    .line 16
    invoke-direct {v1, v2, v3}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, LH0/p;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-object v1
.end method

.method public static final f(Loi/a;)Lz0/M;
    .locals 2

    .line 1
    sget-object v0, Lz0/u1;->a:LH0/p;

    .line 2
    .line 3
    new-instance v0, Lz0/M;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v0, p0, v1}, Lz0/M;-><init>(Loi/a;Lz0/t1;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static final g(Loi/a;Lz0/t1;)Lz0/M;
    .locals 1

    .line 1
    sget-object v0, Lz0/u1;->a:LH0/p;

    .line 2
    .line 3
    new-instance v0, Lz0/M;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lz0/M;-><init>(Loi/a;Lz0/t1;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static h(Ljava/lang/Object;)Lz0/C0;
    .locals 2

    .line 1
    sget-object v0, Lz0/G1;->a:Lz0/G1;

    .line 2
    .line 3
    new-instance v1, Lz0/C0;

    .line 4
    .line 5
    invoke-direct {v1, p0, v0}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 6
    .line 7
    .line 8
    return-object v1
.end method

.method public static final i(Ljava/lang/Object;Loi/p;Lz0/n;)Lz0/t0;
    .locals 4

    .line 1
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {p2, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    check-cast v0, Lz0/t0;

    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    invoke-interface {p2, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    if-nez v2, :cond_1

    .line 29
    .line 30
    if-ne v3, v1, :cond_2

    .line 31
    .line 32
    :cond_1
    new-instance v3, Lz0/v1;

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-direct {v3, p1, v0, v1}, Lz0/v1;-><init>(Loi/p;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {p2, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    check-cast v3, Loi/p;

    .line 42
    .line 43
    invoke-static {p0, v3, p2}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 44
    .line 45
    .line 46
    return-object v0
.end method

.method public static final j(Ljava/lang/Object;Lz0/n;)Lz0/t0;
    .locals 2

    .line 1
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {p1, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    check-cast v0, Lz0/t0;

    .line 17
    .line 18
    invoke-interface {v0, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public static k(LC4/g;[Ljava/lang/String;Ljava/util/Map;)LC4/g;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-nez p0, :cond_3

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    array-length v2, p1

    .line 10
    if-ne v2, v1, :cond_1

    .line 11
    .line 12
    aget-object p0, p1, v0

    .line 13
    .line 14
    invoke-interface {p2, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, LC4/g;

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_1
    array-length v2, p1

    .line 22
    if-le v2, v1, :cond_5

    .line 23
    .line 24
    new-instance p0, LC4/g;

    .line 25
    .line 26
    invoke-direct {p0}, LC4/g;-><init>()V

    .line 27
    .line 28
    .line 29
    array-length v1, p1

    .line 30
    :goto_0
    if-ge v0, v1, :cond_2

    .line 31
    .line 32
    aget-object v2, p1, v0

    .line 33
    .line 34
    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, LC4/g;

    .line 39
    .line 40
    invoke-virtual {p0, v2}, LC4/g;->a(LC4/g;)V

    .line 41
    .line 42
    .line 43
    add-int/lit8 v0, v0, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    return-object p0

    .line 47
    :cond_3
    if-eqz p1, :cond_4

    .line 48
    .line 49
    array-length v2, p1

    .line 50
    if-ne v2, v1, :cond_4

    .line 51
    .line 52
    aget-object p1, p1, v0

    .line 53
    .line 54
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    check-cast p1, LC4/g;

    .line 59
    .line 60
    invoke-virtual {p0, p1}, LC4/g;->a(LC4/g;)V

    .line 61
    .line 62
    .line 63
    return-object p0

    .line 64
    :cond_4
    if-eqz p1, :cond_5

    .line 65
    .line 66
    array-length v2, p1

    .line 67
    if-le v2, v1, :cond_5

    .line 68
    .line 69
    array-length v1, p1

    .line 70
    :goto_1
    if-ge v0, v1, :cond_5

    .line 71
    .line 72
    aget-object v2, p1, v0

    .line 73
    .line 74
    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    check-cast v2, LC4/g;

    .line 79
    .line 80
    invoke-virtual {p0, v2}, LC4/g;->a(LC4/g;)V

    .line 81
    .line 82
    .line 83
    add-int/lit8 v0, v0, 0x1

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_5
    return-object p0
.end method

.method public static final l(Loi/a;)LQj/m0;
    .locals 2

    .line 1
    new-instance v0, Lz0/A1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lz0/A1;-><init>(Loi/a;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    new-instance p0, LQj/m0;

    .line 8
    .line 9
    invoke-direct {p0, v0}, LQj/m0;-><init>(Loi/p;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public static final m(Ljava/util/List;)LSb/B3;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LSb/B3;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LSb/B3;-><init>(Ljava/util/List;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    .line 1
    iget p0, p0, LC4/f;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/google/android/gms/internal/measurement/I4;->b:Lcom/google/android/gms/internal/measurement/I4;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/I4;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lcom/google/android/gms/internal/measurement/L4;

    .line 13
    .line 14
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/L4;->N()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    long-to-int p0, v0

    .line 19
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :pswitch_0
    sget-object p0, Lcom/google/android/gms/internal/measurement/t5;->b:Lcom/google/android/gms/internal/measurement/t5;

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/t5;->get()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Lcom/google/android/gms/internal/measurement/w5;

    .line 31
    .line 32
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/w5;->g()Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public d(Ljava/lang/Object;)Ljava/lang/Iterable;
    .locals 0

    .line 1
    check-cast p1, LEi/b;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, LEi/b;->k()Ljava/util/Collection;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    check-cast p0, Ljava/lang/Iterable;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 15
    .line 16
    return-object p0
.end method
