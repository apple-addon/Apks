.class public final LAj/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# static fields
.field public static final a:LAj/u;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LAj/u;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LAj/u;->a:LAj/u;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, LEi/v;

    .line 2
    .line 3
    sget-object p0, LAj/v;->a:LAj/v;

    .line 4
    .line 5
    const-string p0, "$this$Checks"

    .line 6
    .line 7
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1}, LEi/a;->L()LEi/X;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    invoke-interface {p1}, LEi/a;->O()LEi/X;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    const/4 v1, 0x0

    .line 22
    if-eqz p0, :cond_9

    .line 23
    .line 24
    invoke-interface {p1}, LEi/a;->getReturnType()Luj/z;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    invoke-interface {p0}, LEi/m0;->getType()Luj/z;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const-string v4, "getType(...)"

    .line 35
    .line 36
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v2, v3}, LD1/c;->r(Luj/z;Luj/z;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    move v2, v1

    .line 45
    :goto_0
    if-nez v2, :cond_8

    .line 46
    .line 47
    sget-object v2, LAj/v;->a:LAj/v;

    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    invoke-interface {p0}, LEi/X;->getValue()Loj/f;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    const-string v2, "getValue(...)"

    .line 57
    .line 58
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    instance-of v2, p0, Loj/d;

    .line 62
    .line 63
    if-nez v2, :cond_3

    .line 64
    .line 65
    :cond_2
    :goto_1
    move p0, v1

    .line 66
    goto :goto_3

    .line 67
    :cond_3
    check-cast p0, Loj/d;

    .line 68
    .line 69
    iget-object p0, p0, Loj/d;->a:LEi/e;

    .line 70
    .line 71
    invoke-interface {p0}, LEi/A;->h0()Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-nez v2, :cond_4

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_4
    invoke-static {p0}, Lkj/d;->f(LEi/h;)Ldj/b;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    if-nez v2, :cond_5

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_5
    invoke-static {p0}, Lkj/d;->j(LEi/k;)LEi/D;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-static {p0, v2}, LEi/u;->b(LEi/D;Ldj/b;)LEi/h;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    instance-of v2, p0, LEi/f0;

    .line 94
    .line 95
    if-eqz v2, :cond_6

    .line 96
    .line 97
    check-cast p0, LEi/f0;

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_6
    move-object p0, v0

    .line 101
    :goto_2
    if-nez p0, :cond_7

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_7
    invoke-interface {p1}, LEi/a;->getReturnType()Luj/z;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    if-eqz p1, :cond_2

    .line 109
    .line 110
    invoke-interface {p0}, LEi/f0;->H()Luj/H;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-static {p1, p0}, LD1/c;->r(Luj/z;Luj/z;)Z

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    :goto_3
    if-eqz p0, :cond_9

    .line 119
    .line 120
    :cond_8
    const/4 v1, 0x1

    .line 121
    :cond_9
    if-nez v1, :cond_a

    .line 122
    .line 123
    const-string p0, "receiver must be a supertype of the return type"

    .line 124
    .line 125
    return-object p0

    .line 126
    :cond_a
    return-object v0
.end method
