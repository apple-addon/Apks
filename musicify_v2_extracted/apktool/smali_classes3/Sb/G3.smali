.class public final LSb/G3;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(LU/E;LO0/i;ILjava/util/List;Ljava/lang/String;Loi/q;Loi/p;I)V
    .locals 10

    .line 1
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 2
    .line 3
    and-int/lit8 v0, p7, 0x10

    .line 4
    .line 5
    const/4 v8, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v5, v8

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object v5, p4

    .line 11
    :goto_0
    const-string v0, "<this>"

    .line 12
    .line 13
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "rowModifier"

    .line 17
    .line 18
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "entities"

    .line 22
    .line 23
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x2

    .line 27
    if-lt p2, v0, :cond_1

    .line 28
    .line 29
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    int-to-double v0, v0

    .line 34
    int-to-double v2, p2

    .line 35
    div-double/2addr v0, v2

    .line 36
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    double-to-int v9, v0

    .line 41
    new-instance v0, LSb/F3;

    .line 42
    .line 43
    move-object v3, p1

    .line 44
    move v1, p2

    .line 45
    move-object v2, p3

    .line 46
    move-object v6, p5

    .line 47
    move-object/from16 v7, p6

    .line 48
    .line 49
    invoke-direct/range {v0 .. v7}, LSb/F3;-><init>(ILjava/util/List;LO0/i;LO0/i;Ljava/lang/String;Loi/q;Loi/p;)V

    .line 50
    .line 51
    .line 52
    new-instance p1, LH0/h;

    .line 53
    .line 54
    const p2, -0x22ec281b

    .line 55
    .line 56
    .line 57
    const/4 p3, 0x1

    .line 58
    invoke-direct {p1, p2, v0, p3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 59
    .line 60
    .line 61
    const/4 p2, 0x6

    .line 62
    invoke-static {p0, v9, v8, p1, p2}, LU/E;->d(LU/E;ILoi/l;LH0/h;I)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 67
    .line 68
    const-string p1, "numOfColumns must be at least 2. For a single-column list, use stackedListShelf."

    .line 69
    .line 70
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw p0
.end method
