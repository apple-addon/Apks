.class public final LS1/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/a0;


# static fields
.field public static final a:LS1/z;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LS1/z;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LS1/z;->a:LS1/z;

    .line 7
    .line 8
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
    const/4 v1, 0x0

    .line 8
    if-eqz p0, :cond_2

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    if-eq p0, v2, :cond_1

    .line 12
    .line 13
    new-instance p0, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-direct {p0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 20
    .line 21
    .line 22
    move-object v2, p2

    .line 23
    check-cast v2, Ljava/util/Collection;

    .line 24
    .line 25
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    move v3, v1

    .line 30
    move v4, v3

    .line 31
    :goto_0
    if-ge v1, v2, :cond_0

    .line 32
    .line 33
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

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
    invoke-static {v3, v6}, Ljava/lang/Math;->max(II)I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    iget v6, v5, Lm1/y0;->b:I

    .line 50
    .line 51
    invoke-static {v4, v6}, Ljava/lang/Math;->max(II)I

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    invoke-virtual {p0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    add-int/lit8 v1, v1, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    new-instance p2, LS1/z$c;

    .line 62
    .line 63
    invoke-direct {p2, p0}, LS1/z$c;-><init>(Ljava/util/ArrayList;)V

    .line 64
    .line 65
    .line 66
    invoke-interface {p1, v3, v4, v0, p2}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    return-object p0

    .line 71
    :cond_1
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    check-cast p0, Lm1/Z;

    .line 76
    .line 77
    invoke-interface {p0, p3, p4}, Lm1/Z;->z(J)Lm1/y0;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    iget p2, p0, Lm1/y0;->a:I

    .line 82
    .line 83
    iget p3, p0, Lm1/y0;->b:I

    .line 84
    .line 85
    new-instance p4, LS1/z$b;

    .line 86
    .line 87
    invoke-direct {p4, p0}, LS1/z$b;-><init>(Lm1/y0;)V

    .line 88
    .line 89
    .line 90
    invoke-interface {p1, p2, p3, v0, p4}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    return-object p0

    .line 95
    :cond_2
    sget-object p0, LS1/z$a;->a:LS1/z$a;

    .line 96
    .line 97
    invoke-interface {p1, v1, v1, v0, p0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    return-object p0
.end method
