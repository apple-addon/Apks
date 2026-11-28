.class public final Lm1/E0;
.super Lo1/E$e;
.source "MusicApp"


# static fields
.field public static final b:Lm1/E0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lm1/E0;

    .line 2
    .line 3
    const-string v1, "Undefined intrinsics block and it is required"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lo1/E$e;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lm1/E0;->b:Lm1/E0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/d0;",
            "Ljava/util/List<",
            "+",
            "Lm1/Z;",
            ">;J)",
            "Lm1/b0;"
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    sget-object v0, Lbi/y;->a:Lbi/y;

    .line 6
    .line 7
    if-eqz p0, :cond_2

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    const/4 v2, 0x0

    .line 11
    if-eq p0, v1, :cond_1

    .line 12
    .line 13
    new-instance p0, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-direct {p0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 20
    .line 21
    .line 22
    move-object v1, p2

    .line 23
    check-cast v1, Ljava/util/Collection;

    .line 24
    .line 25
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    move v3, v2

    .line 30
    move v4, v3

    .line 31
    :goto_0
    if-ge v2, v1, :cond_0

    .line 32
    .line 33
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    check-cast v5, Lm1/Z;

    .line 38
    .line 39
    invoke-interface {v5, p3, p4}, Lm1/Z;->z(J)Lm1/y0;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    iget v6, v5, Lm1/y0;->a:I

    .line 44
    .line 45
    invoke-static {v6, v3}, Ljava/lang/Math;->max(II)I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    iget v6, v5, Lm1/y0;->b:I

    .line 50
    .line 51
    invoke-static {v6, v4}, Ljava/lang/Math;->max(II)I

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    invoke-virtual {p0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    add-int/lit8 v2, v2, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    invoke-static {v3, p3, p4}, LO1/b;->g(IJ)I

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    invoke-static {v4, p3, p4}, LO1/b;->f(IJ)I

    .line 66
    .line 67
    .line 68
    move-result p3

    .line 69
    new-instance p4, Lm1/E0$c;

    .line 70
    .line 71
    invoke-direct {p4, p0}, Lm1/E0$c;-><init>(Ljava/util/ArrayList;)V

    .line 72
    .line 73
    .line 74
    invoke-interface {p1, p2, p3, v0, p4}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0

    .line 79
    :cond_1
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    check-cast p0, Lm1/Z;

    .line 84
    .line 85
    invoke-interface {p0, p3, p4}, Lm1/Z;->z(J)Lm1/y0;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    iget p2, p0, Lm1/y0;->a:I

    .line 90
    .line 91
    invoke-static {p2, p3, p4}, LO1/b;->g(IJ)I

    .line 92
    .line 93
    .line 94
    move-result p2

    .line 95
    iget v1, p0, Lm1/y0;->b:I

    .line 96
    .line 97
    invoke-static {v1, p3, p4}, LO1/b;->f(IJ)I

    .line 98
    .line 99
    .line 100
    move-result p3

    .line 101
    new-instance p4, Lm1/E0$b;

    .line 102
    .line 103
    invoke-direct {p4, p0}, Lm1/E0$b;-><init>(Lm1/y0;)V

    .line 104
    .line 105
    .line 106
    invoke-interface {p1, p2, p3, v0, p4}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    return-object p0

    .line 111
    :cond_2
    invoke-static {p3, p4}, LO1/a;->j(J)I

    .line 112
    .line 113
    .line 114
    move-result p0

    .line 115
    invoke-static {p3, p4}, LO1/a;->i(J)I

    .line 116
    .line 117
    .line 118
    move-result p2

    .line 119
    sget-object p3, Lm1/E0$a;->a:Lm1/E0$a;

    .line 120
    .line 121
    invoke-interface {p1, p0, p2, v0, p3}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    return-object p0
.end method
