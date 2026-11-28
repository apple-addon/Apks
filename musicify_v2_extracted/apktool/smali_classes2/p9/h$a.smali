.class public final Lp9/h$a;
.super Landroidx/room/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp9/h;-><init>(Landroidx/room/w;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/room/f<",
        "Lp9/a;",
        ">;"
    }
.end annotation


# virtual methods
.method public final bind(Lo5/c;Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p2, Lp9/a;

    .line 2
    .line 3
    const-string p0, "statement"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string p0, "entity"

    .line 9
    .line 10
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p2, Lp9/a;->a:Ljava/lang/String;

    .line 14
    .line 15
    if-eqz p0, :cond_4

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    invoke-interface {p1, v0, p0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2}, Lp9/a;->a()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const/4 v0, 0x2

    .line 26
    invoke-interface {p1, v0, p0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget p0, p2, Lp9/a;->c:I

    .line 30
    .line 31
    int-to-long v0, p0

    .line 32
    const/4 p0, 0x3

    .line 33
    invoke-interface {p1, p0, v0, v1}, Lo5/c;->y(IJ)V

    .line 34
    .line 35
    .line 36
    iget-object p0, p2, Lp9/a;->d:Ljava/lang/Long;

    .line 37
    .line 38
    const/4 v0, 0x4

    .line 39
    if-nez p0, :cond_0

    .line 40
    .line 41
    invoke-interface {p1, v0}, Lo5/c;->B(I)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 46
    .line 47
    .line 48
    move-result-wide v1

    .line 49
    invoke-interface {p1, v0, v1, v2}, Lo5/c;->y(IJ)V

    .line 50
    .line 51
    .line 52
    :goto_0
    iget-object p0, p2, Lp9/a;->e:Ljava/lang/String;

    .line 53
    .line 54
    const/4 v0, 0x5

    .line 55
    if-nez p0, :cond_1

    .line 56
    .line 57
    invoke-interface {p1, v0}, Lo5/c;->B(I)V

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    invoke-interface {p1, v0, p0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 62
    .line 63
    .line 64
    :goto_1
    iget-object p0, p2, Lp9/a;->f:Ljava/lang/Integer;

    .line 65
    .line 66
    const/4 v0, 0x6

    .line 67
    if-nez p0, :cond_2

    .line 68
    .line 69
    invoke-interface {p1, v0}, Lo5/c;->B(I)V

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    int-to-long v1, p0

    .line 78
    invoke-interface {p1, v0, v1, v2}, Lo5/c;->y(IJ)V

    .line 79
    .line 80
    .line 81
    :goto_2
    iget-object p0, p2, Lp9/a;->g:Ljava/lang/String;

    .line 82
    .line 83
    const/4 p2, 0x7

    .line 84
    if-nez p0, :cond_3

    .line 85
    .line 86
    invoke-interface {p1, p2}, Lo5/c;->B(I)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_3
    invoke-interface {p1, p2, p0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_4
    const-string p0, "id"

    .line 95
    .line 96
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    const/4 p0, 0x0

    .line 100
    throw p0
.end method

.method public final createQuery()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "INSERT OR REPLACE INTO `cached_entity` (`id`,`type`,`urlParamsHash`,`expiration`,`data`,`dataSize`,`customPath`) VALUES (?,?,?,?,?,?,?)"

    .line 2
    .line 3
    return-object p0
.end method
