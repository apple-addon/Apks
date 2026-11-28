.class public final Lp9/l$a;
.super Landroidx/room/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp9/l;-><init>(Landroidx/room/w;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/room/f<",
        "Lp9/b;",
        ">;"
    }
.end annotation


# virtual methods
.method public final bind(Lo5/c;Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p2, Lp9/b;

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
    iget-object p0, p2, Lp9/b;->a:Ljava/lang/String;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    if-eqz p0, :cond_6

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-interface {p1, v1, p0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p2, Lp9/b;->b:Ljava/lang/String;

    .line 23
    .line 24
    if-eqz p0, :cond_5

    .line 25
    .line 26
    const/4 v0, 0x2

    .line 27
    invoke-interface {p1, v0, p0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object p0, p2, Lp9/b;->c:Ljava/lang/String;

    .line 31
    .line 32
    const/4 v0, 0x3

    .line 33
    invoke-interface {p1, v0, p0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget p0, p2, Lp9/b;->d:I

    .line 37
    .line 38
    int-to-long v0, p0

    .line 39
    const/4 p0, 0x4

    .line 40
    invoke-interface {p1, p0, v0, v1}, Lo5/c;->y(IJ)V

    .line 41
    .line 42
    .line 43
    iget p0, p2, Lp9/b;->e:I

    .line 44
    .line 45
    int-to-long v0, p0

    .line 46
    const/4 p0, 0x5

    .line 47
    invoke-interface {p1, p0, v0, v1}, Lo5/c;->y(IJ)V

    .line 48
    .line 49
    .line 50
    iget-object p0, p2, Lp9/b;->f:Ljava/lang/Long;

    .line 51
    .line 52
    const/4 v0, 0x6

    .line 53
    if-nez p0, :cond_0

    .line 54
    .line 55
    invoke-interface {p1, v0}, Lo5/c;->B(I)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 60
    .line 61
    .line 62
    move-result-wide v1

    .line 63
    invoke-interface {p1, v0, v1, v2}, Lo5/c;->y(IJ)V

    .line 64
    .line 65
    .line 66
    :goto_0
    iget-object p0, p2, Lp9/b;->g:Ljava/lang/Long;

    .line 67
    .line 68
    const/4 v0, 0x7

    .line 69
    if-nez p0, :cond_1

    .line 70
    .line 71
    invoke-interface {p1, v0}, Lo5/c;->B(I)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 76
    .line 77
    .line 78
    move-result-wide v1

    .line 79
    invoke-interface {p1, v0, v1, v2}, Lo5/c;->y(IJ)V

    .line 80
    .line 81
    .line 82
    :goto_1
    iget-object p0, p2, Lp9/b;->h:Ljava/lang/String;

    .line 83
    .line 84
    const/16 v0, 0x8

    .line 85
    .line 86
    if-nez p0, :cond_2

    .line 87
    .line 88
    invoke-interface {p1, v0}, Lo5/c;->B(I)V

    .line 89
    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_2
    invoke-interface {p1, v0, p0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    :goto_2
    iget-object p0, p2, Lp9/b;->i:Ljava/lang/String;

    .line 96
    .line 97
    const/16 v0, 0x9

    .line 98
    .line 99
    if-nez p0, :cond_3

    .line 100
    .line 101
    invoke-interface {p1, v0}, Lo5/c;->B(I)V

    .line 102
    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_3
    invoke-interface {p1, v0, p0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 106
    .line 107
    .line 108
    :goto_3
    iget-object p0, p2, Lp9/b;->j:Ljava/lang/Integer;

    .line 109
    .line 110
    const/16 p2, 0xa

    .line 111
    .line 112
    if-nez p0, :cond_4

    .line 113
    .line 114
    invoke-interface {p1, p2}, Lo5/c;->B(I)V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :cond_4
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 119
    .line 120
    .line 121
    move-result p0

    .line 122
    int-to-long v0, p0

    .line 123
    invoke-interface {p1, p2, v0, v1}, Lo5/c;->y(IJ)V

    .line 124
    .line 125
    .line 126
    return-void

    .line 127
    :cond_5
    const-string p0, "type"

    .line 128
    .line 129
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    throw v0

    .line 133
    :cond_6
    const-string p0, "id"

    .line 134
    .line 135
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    throw v0
.end method

.method public final createQuery()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "INSERT OR REPLACE INTO `cached_recommendation` (`id`,`type`,`parentId`,`index`,`urlParamsHash`,`expiration`,`parentExpiration`,`parentMeta`,`data`,`dataSize`) VALUES (?,?,?,?,?,?,?,?,?,?)"

    .line 2
    .line 3
    return-object p0
.end method
