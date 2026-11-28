.class public final LAj/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LAj/f;


# static fields
.field public static final a:LAj/m;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LAj/m;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LAj/m;->a:LAj/m;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LPi/e;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LAj/f$a;->a(LAj/f;LPi/e;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final b(LPi/e;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, LHi/D;->g()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, LEi/n0;

    .line 11
    .line 12
    sget-object p1, LBi/r;->d:LBi/r$b;

    .line 13
    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-static {p0}, Lkj/d;->j(LEi/k;)LEi/D;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    sget-object p1, LBi/s$a;->R:Ldj/b;

    .line 25
    .line 26
    invoke-static {v0, p1}, LEi/u;->a(LEi/D;Ldj/b;)LEi/e;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-nez p1, :cond_0

    .line 31
    .line 32
    const/4 p1, 0x0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    sget-object v0, Luj/W;->b:Luj/W$a;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    sget-object v0, Luj/W;->c:Luj/W;

    .line 40
    .line 41
    new-instance v1, Luj/O;

    .line 42
    .line 43
    invoke-interface {p1}, LEi/h;->i()Luj/Y;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-interface {v2}, Luj/Y;->getParameters()Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    const-string v3, "getParameters(...)"

    .line 52
    .line 53
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v2}, Lbi/v;->z0(Ljava/util/List;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    const-string v3, "single(...)"

    .line 61
    .line 62
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    check-cast v2, LEi/g0;

    .line 66
    .line 67
    invoke-direct {v1, v2}, Luj/O;-><init>(LEi/g0;)V

    .line 68
    .line 69
    .line 70
    invoke-static {v1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-static {v0, p1, v1}, Luj/C;->b(Luj/W;LEi/e;Ljava/util/List;)Luj/H;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    :goto_0
    const/4 v0, 0x0

    .line 79
    if-eqz p1, :cond_1

    .line 80
    .line 81
    invoke-interface {p0}, LEi/m0;->getType()Luj/z;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    const-string v1, "getType(...)"

    .line 86
    .line 87
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-static {p0, v0}, Luj/m0;->g(Luj/z;Z)Luj/o0;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-static {p1, p0}, LD1/c;->r(Luj/z;Luj/z;)Z

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    return p0

    .line 99
    :cond_1
    return v0
.end method

.method public final getDescription()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "second parameter must be of type KProperty<*> or its supertype"

    .line 2
    .line 3
    return-object p0
.end method
