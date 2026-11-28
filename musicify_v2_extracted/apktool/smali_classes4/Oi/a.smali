.class public final LOi/a;
.super Lde/f;
.source "MusicApp"


# instance fields
.field public final synthetic b:Lqj/r;

.field public final synthetic c:Ljava/util/LinkedHashSet;

.field public final synthetic d:Z


# direct methods
.method public constructor <init>(Lqj/r;Ljava/util/LinkedHashSet;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LOi/a;->b:Lqj/r;

    .line 2
    .line 3
    iput-object p2, p0, LOi/a;->c:Ljava/util/LinkedHashSet;

    .line 4
    .line 5
    iput-boolean p3, p0, LOi/a;->d:Z

    .line 6
    .line 7
    const/16 p1, 0x11

    .line 8
    .line 9
    invoke-direct {p0, p1}, Lde/f;-><init>(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic h1(I)V
    .locals 7

    .line 1
    const/4 v0, 0x3

    .line 2
    new-array v1, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const/4 v2, 0x4

    .line 5
    const/4 v3, 0x1

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x2

    .line 8
    if-eq p0, v3, :cond_3

    .line 9
    .line 10
    if-eq p0, v5, :cond_2

    .line 11
    .line 12
    if-eq p0, v0, :cond_1

    .line 13
    .line 14
    if-eq p0, v2, :cond_0

    .line 15
    .line 16
    const-string v6, "fakeOverride"

    .line 17
    .line 18
    aput-object v6, v1, v4

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-string v6, "overridden"

    .line 22
    .line 23
    aput-object v6, v1, v4

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const-string v6, "member"

    .line 27
    .line 28
    aput-object v6, v1, v4

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    const-string v6, "fromCurrent"

    .line 32
    .line 33
    aput-object v6, v1, v4

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    const-string v6, "fromSuper"

    .line 37
    .line 38
    aput-object v6, v1, v4

    .line 39
    .line 40
    :goto_0
    const-string v4, "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1"

    .line 41
    .line 42
    aput-object v4, v1, v3

    .line 43
    .line 44
    if-eq p0, v3, :cond_5

    .line 45
    .line 46
    if-eq p0, v5, :cond_5

    .line 47
    .line 48
    if-eq p0, v0, :cond_4

    .line 49
    .line 50
    if-eq p0, v2, :cond_4

    .line 51
    .line 52
    const-string p0, "addFakeOverride"

    .line 53
    .line 54
    aput-object p0, v1, v5

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_4
    const-string p0, "setOverriddenDescriptors"

    .line 58
    .line 59
    aput-object p0, v1, v5

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_5
    const-string p0, "conflict"

    .line 63
    .line 64
    aput-object p0, v1, v5

    .line 65
    .line 66
    :goto_1
    const-string p0, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    .line 67
    .line 68
    invoke-static {p0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 73
    .line 74
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw v0
.end method


# virtual methods
.method public final E0(LEi/b;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, LOi/a$a;

    .line 4
    .line 5
    invoke-direct {v0, p0}, LOi/a$a;-><init>(LOi/a;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0}, Lgj/l;->r(LEi/b;LOi/a$a;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LOi/a;->c:Ljava/util/LinkedHashSet;

    .line 12
    .line 13
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    invoke-static {p0}, LOi/a;->h1(I)V

    .line 19
    .line 20
    .line 21
    const/4 p0, 0x0

    .line 22
    throw p0
.end method

.method public final G0(LEi/b;LEi/b;)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const/4 p0, 0x2

    .line 5
    invoke-static {p0}, LOi/a;->h1(I)V

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    throw p0
.end method

.method public final c1(LEi/b;Ljava/util/Collection;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LEi/b;",
            "Ljava/util/Collection<",
            "+",
            "LEi/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-boolean p0, p0, LOi/a;->d:Z

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, LEi/b;->getKind()LEi/b$a;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    sget-object v0, LEi/b$a;->FAKE_OVERRIDE:LEi/b$a;

    .line 12
    .line 13
    if-eq p0, v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-interface {p1, p2}, LEi/b;->C0(Ljava/util/Collection;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    const/4 p0, 0x3

    .line 21
    invoke-static {p0}, LOi/a;->h1(I)V

    .line 22
    .line 23
    .line 24
    const/4 p0, 0x0

    .line 25
    throw p0
.end method
