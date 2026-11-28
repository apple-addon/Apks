.class public final LSb/V5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/a0;


# instance fields
.field public final synthetic a:J


# direct methods
.method public constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, LSb/V5;->a:J

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
    .locals 8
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
    const-string v0, "$this$Layout"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "measurables"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lm1/Z;

    .line 17
    .line 18
    invoke-interface {v1, p3, p4}, Lm1/Z;->z(J)Lm1/y0;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const/4 v2, 0x1

    .line 23
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    check-cast p2, Lm1/Z;

    .line 28
    .line 29
    invoke-interface {p2, p3, p4}, Lm1/Z;->z(J)Lm1/y0;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    sget-object p3, Lm1/b;->b:Lm1/o;

    .line 34
    .line 35
    invoke-interface {v1, p3}, Lm1/e0;->h(Lm1/a;)I

    .line 36
    .line 37
    .line 38
    move-result p3

    .line 39
    sget-object p4, Lm1/b;->a:Lm1/o;

    .line 40
    .line 41
    invoke-interface {p2, p4}, Lm1/e0;->h(Lm1/a;)I

    .line 42
    .line 43
    .line 44
    move-result p4

    .line 45
    const/high16 v3, -0x80000000

    .line 46
    .line 47
    if-eq p3, v3, :cond_0

    .line 48
    .line 49
    if-eq p4, v3, :cond_0

    .line 50
    .line 51
    move v4, v2

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    move v4, v0

    .line 54
    :goto_0
    iget-wide v5, p0, LSb/V5;->a:J

    .line 55
    .line 56
    invoke-static {v5, v6}, LO1/p;->d(J)Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-eqz p0, :cond_1

    .line 61
    .line 62
    invoke-static {v5, v6}, LO1/p;->c(J)F

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    const/4 v7, 0x0

    .line 67
    cmpl-float p0, p0, v7

    .line 68
    .line 69
    if-lez p0, :cond_1

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_1
    move v2, v0

    .line 73
    :goto_1
    if-eqz v4, :cond_3

    .line 74
    .line 75
    if-eqz v2, :cond_3

    .line 76
    .line 77
    invoke-interface {p1, v5, v6}, LO1/c;->H0(J)F

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    invoke-static {p0}, Lqi/a;->b(F)I

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    add-int/2addr p0, p3

    .line 86
    sub-int/2addr p0, p4

    .line 87
    if-gez p0, :cond_2

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_2
    move v0, p0

    .line 91
    goto :goto_2

    .line 92
    :cond_3
    iget v0, v1, Lm1/y0;->b:I

    .line 93
    .line 94
    :goto_2
    iget p0, v1, Lm1/y0;->a:I

    .line 95
    .line 96
    iget p3, p2, Lm1/y0;->a:I

    .line 97
    .line 98
    invoke-static {p0, p3}, Ljava/lang/Math;->max(II)I

    .line 99
    .line 100
    .line 101
    move-result p0

    .line 102
    iget p3, v1, Lm1/y0;->b:I

    .line 103
    .line 104
    iget p4, p2, Lm1/y0;->b:I

    .line 105
    .line 106
    add-int/2addr p4, v0

    .line 107
    invoke-static {p3, p4}, Ljava/lang/Math;->max(II)I

    .line 108
    .line 109
    .line 110
    move-result p3

    .line 111
    sget-object p4, Lcom/apple/android/music/utils/ExtensionsKt;->a:Lm1/o;

    .line 112
    .line 113
    invoke-interface {v1, p4}, Lm1/e0;->h(Lm1/a;)I

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-ne v2, v3, :cond_4

    .line 118
    .line 119
    sget-object p4, Lbi/y;->a:Lbi/y;

    .line 120
    .line 121
    goto :goto_3

    .line 122
    :cond_4
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    new-instance v3, Lkotlin/Pair;

    .line 127
    .line 128
    invoke-direct {v3, p4, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    invoke-static {v3}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 132
    .line 133
    .line 134
    move-result-object p4

    .line 135
    :goto_3
    new-instance v2, LSb/U5;

    .line 136
    .line 137
    invoke-direct {v2, v1, p2, v0}, LSb/U5;-><init>(Lm1/y0;Lm1/y0;I)V

    .line 138
    .line 139
    .line 140
    invoke-interface {p1, p0, p3, p4, v2}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    return-object p0
.end method
