.class public final LEi/q$g;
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
    if-eqz p3, :cond_1

    .line 3
    .line 4
    invoke-static {p2}, Lgj/h;->d(LEi/k;)LEi/D;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-static {p3}, Lgj/h;->d(LEi/k;)LEi/D;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, LEi/D;->w(LEi/D;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    return p0

    .line 20
    :cond_0
    sget-object p1, LEi/q;->p:LAj/o;

    .line 21
    .line 22
    invoke-interface {p1, p2, p3}, LAj/o;->a(LEi/o;LEi/k;)V

    .line 23
    .line 24
    .line 25
    return p0

    .line 26
    :cond_1
    const/4 p0, 0x3

    .line 27
    new-array p0, p0, [Ljava/lang/Object;

    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    const/4 p2, 0x1

    .line 31
    const-string p3, "from"

    .line 32
    .line 33
    aput-object p3, p0, p1

    .line 34
    .line 35
    const-string p1, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4"

    .line 36
    .line 37
    aput-object p1, p0, p2

    .line 38
    .line 39
    const/4 p1, 0x2

    .line 40
    const-string p2, "isVisible"

    .line 41
    .line 42
    aput-object p2, p0, p1

    .line 43
    .line 44
    const-string p1, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    .line 45
    .line 46
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 51
    .line 52
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p1
.end method
