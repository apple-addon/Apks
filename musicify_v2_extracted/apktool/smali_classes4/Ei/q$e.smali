.class public final LEi/q$e;
.super LEi/p;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LEi/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# virtual methods
.method public final c(LEi/q$b;LEi/o;LEi/k;)Z
    .locals 1

    .line 1
    const/4 p0, 0x1

    .line 2
    if-eqz p3, :cond_3

    .line 3
    .line 4
    sget-object v0, LEi/q;->a:LEi/q$d;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2, p3}, LEi/q$d;->c(LEi/q$b;LEi/o;LEi/k;)Z

    .line 7
    .line 8
    .line 9
    move-result p3

    .line 10
    if-eqz p3, :cond_2

    .line 11
    .line 12
    sget-object p3, LEi/q;->n:LEi/q$b;

    .line 13
    .line 14
    if-ne p1, p3, :cond_0

    .line 15
    .line 16
    return p0

    .line 17
    :cond_0
    sget-object p3, LEi/q;->m:LEi/q$a;

    .line 18
    .line 19
    if-ne p1, p3, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const-class p3, LEi/e;

    .line 23
    .line 24
    invoke-static {p2, p3, p0}, Lgj/h;->i(LEi/k;Ljava/lang/Class;Z)LEi/k;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    if-eqz p0, :cond_2

    .line 29
    .line 30
    instance-of p2, p1, Loj/h;

    .line 31
    .line 32
    if-eqz p2, :cond_2

    .line 33
    .line 34
    check-cast p1, Loj/h;

    .line 35
    .line 36
    invoke-interface {p1}, Loj/h;->r()LEi/e;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-interface {p1}, LEi/e;->a()LEi/e;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-interface {p0}, LEi/k;->a()LEi/k;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    return p0

    .line 53
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 54
    return p0

    .line 55
    :cond_3
    const/4 p0, 0x3

    .line 56
    new-array p0, p0, [Ljava/lang/Object;

    .line 57
    .line 58
    const/4 p1, 0x0

    .line 59
    const/4 p2, 0x1

    .line 60
    const-string p3, "from"

    .line 61
    .line 62
    aput-object p3, p0, p1

    .line 63
    .line 64
    const-string p1, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2"

    .line 65
    .line 66
    aput-object p1, p0, p2

    .line 67
    .line 68
    const/4 p1, 0x2

    .line 69
    const-string p2, "isVisible"

    .line 70
    .line 71
    aput-object p2, p0, p1

    .line 72
    .line 73
    const-string p1, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    .line 74
    .line 75
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 80
    .line 81
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p1
.end method
