.class public final Lq0/V0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/a0;


# static fields
.field public static final a:Lq0/V0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lq0/V0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lq0/V0;->a:Lq0/V0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
    .locals 10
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
    new-instance p0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-direct {p0, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    .line 9
    .line 10
    move-object v0, p2

    .line 11
    check-cast v0, Ljava/util/Collection;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/high16 v1, -0x80000000

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    move v4, v1

    .line 21
    move v5, v4

    .line 22
    move v3, v2

    .line 23
    move v6, v3

    .line 24
    :goto_0
    if-ge v3, v0, :cond_4

    .line 25
    .line 26
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v7

    .line 30
    check-cast v7, Lm1/Z;

    .line 31
    .line 32
    invoke-interface {v7, p3, p4}, Lm1/Z;->z(J)Lm1/y0;

    .line 33
    .line 34
    .line 35
    move-result-object v7

    .line 36
    invoke-virtual {p0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    sget-object v8, Lm1/b;->a:Lm1/o;

    .line 40
    .line 41
    invoke-interface {v7, v8}, Lm1/e0;->h(Lm1/a;)I

    .line 42
    .line 43
    .line 44
    move-result v9

    .line 45
    if-eq v9, v1, :cond_1

    .line 46
    .line 47
    if-eq v4, v1, :cond_0

    .line 48
    .line 49
    invoke-interface {v7, v8}, Lm1/e0;->h(Lm1/a;)I

    .line 50
    .line 51
    .line 52
    move-result v9

    .line 53
    if-ge v9, v4, :cond_1

    .line 54
    .line 55
    :cond_0
    invoke-interface {v7, v8}, Lm1/e0;->h(Lm1/a;)I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    :cond_1
    sget-object v8, Lm1/b;->b:Lm1/o;

    .line 60
    .line 61
    invoke-interface {v7, v8}, Lm1/e0;->h(Lm1/a;)I

    .line 62
    .line 63
    .line 64
    move-result v9

    .line 65
    if-eq v9, v1, :cond_3

    .line 66
    .line 67
    if-eq v5, v1, :cond_2

    .line 68
    .line 69
    invoke-interface {v7, v8}, Lm1/e0;->h(Lm1/a;)I

    .line 70
    .line 71
    .line 72
    move-result v9

    .line 73
    if-le v9, v5, :cond_3

    .line 74
    .line 75
    :cond_2
    invoke-interface {v7, v8}, Lm1/e0;->h(Lm1/a;)I

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    :cond_3
    iget v7, v7, Lm1/y0;->b:I

    .line 80
    .line 81
    invoke-static {v6, v7}, Ljava/lang/Math;->max(II)I

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    add-int/lit8 v3, v3, 0x1

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_4
    if-eq v4, v1, :cond_5

    .line 89
    .line 90
    if-eq v5, v1, :cond_5

    .line 91
    .line 92
    const/4 v2, 0x1

    .line 93
    :cond_5
    if-eq v4, v5, :cond_7

    .line 94
    .line 95
    if-nez v2, :cond_6

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_6
    sget p2, Lq0/W0;->g:F

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_7
    :goto_1
    sget p2, Lq0/W0;->f:F

    .line 102
    .line 103
    :goto_2
    invoke-interface {p1, p2}, LO1/c;->x0(F)I

    .line 104
    .line 105
    .line 106
    move-result p2

    .line 107
    invoke-static {p2, v6}, Ljava/lang/Math;->max(II)I

    .line 108
    .line 109
    .line 110
    move-result p2

    .line 111
    invoke-static {p3, p4}, LO1/a;->h(J)I

    .line 112
    .line 113
    .line 114
    move-result p3

    .line 115
    new-instance p4, Lq0/U0;

    .line 116
    .line 117
    invoke-direct {p4, p2, p0}, Lq0/U0;-><init>(ILjava/util/ArrayList;)V

    .line 118
    .line 119
    .line 120
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 121
    .line 122
    invoke-interface {p1, p3, p2, p0, p4}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    return-object p0
.end method
