.class public final LJ3/K$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ3/K;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Lz3/M$b;

.field public b:LUf/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/E<",
            "LR3/v$b;",
            ">;"
        }
    .end annotation
.end field

.field public c:LUf/m0;

.field public d:LR3/v$b;

.field public e:LR3/v$b;

.field public f:LR3/v$b;


# direct methods
.method public constructor <init>(Lz3/M$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ3/K$a;->a:Lz3/M$b;

    .line 5
    .line 6
    sget-object p1, LUf/E;->b:LUf/E$b;

    .line 7
    .line 8
    sget-object p1, LUf/l0;->e:LUf/l0;

    .line 9
    .line 10
    iput-object p1, p0, LJ3/K$a;->b:LUf/E;

    .line 11
    .line 12
    sget-object p1, LUf/m0;->g:LUf/m0;

    .line 13
    .line 14
    iput-object p1, p0, LJ3/K$a;->c:LUf/m0;

    .line 15
    .line 16
    return-void
.end method

.method public static b(Landroidx/media3/exoplayer/c;LUf/E;LR3/v$b;Lz3/M$b;)LR3/v$b;
    .locals 10

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getCurrentPeriodIndex()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x0

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    move-object v5, v3

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {v0, v1}, Lz3/M;->l(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    move-object v5, v2

    .line 23
    :goto_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->isPlayingAd()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const/4 v4, 0x0

    .line 28
    if-nez v2, :cond_2

    .line 29
    .line 30
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_1
    invoke-virtual {v0, v1, p3, v4}, Lz3/M;->f(ILz3/M$b;Z)Lz3/M$b;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getCurrentPosition()J

    .line 42
    .line 43
    .line 44
    move-result-wide v1

    .line 45
    invoke-static {v1, v2}, LC3/d0;->N(J)J

    .line 46
    .line 47
    .line 48
    move-result-wide v1

    .line 49
    iget-wide v6, p3, Lz3/M$b;->e:J

    .line 50
    .line 51
    sub-long/2addr v1, v6

    .line 52
    invoke-virtual {v0, v1, v2}, Lz3/M$b;->b(J)I

    .line 53
    .line 54
    .line 55
    move-result p3

    .line 56
    :goto_1
    move v9, p3

    .line 57
    goto :goto_3

    .line 58
    :cond_2
    :goto_2
    const/4 p3, -0x1

    .line 59
    goto :goto_1

    .line 60
    :goto_3
    move p3, v4

    .line 61
    :goto_4
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-ge p3, v0, :cond_4

    .line 66
    .line 67
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    move-object v4, v0

    .line 72
    check-cast v4, LR3/v$b;

    .line 73
    .line 74
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->isPlayingAd()Z

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getCurrentAdGroupIndex()I

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getCurrentAdIndexInAdGroup()I

    .line 83
    .line 84
    .line 85
    move-result v8

    .line 86
    invoke-static/range {v4 .. v9}, LJ3/K$a;->c(LR3/v$b;Ljava/lang/Object;ZIII)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_3

    .line 91
    .line 92
    return-object v4

    .line 93
    :cond_3
    add-int/lit8 p3, p3, 0x1

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_4
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    if-eqz p1, :cond_5

    .line 101
    .line 102
    if-eqz p2, :cond_5

    .line 103
    .line 104
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->isPlayingAd()Z

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getCurrentAdGroupIndex()I

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getCurrentAdIndexInAdGroup()I

    .line 113
    .line 114
    .line 115
    move-result v8

    .line 116
    move-object v4, p2

    .line 117
    invoke-static/range {v4 .. v9}, LJ3/K$a;->c(LR3/v$b;Ljava/lang/Object;ZIII)Z

    .line 118
    .line 119
    .line 120
    move-result p0

    .line 121
    if-eqz p0, :cond_5

    .line 122
    .line 123
    return-object v4

    .line 124
    :cond_5
    return-object v3
.end method

.method public static c(LR3/v$b;Ljava/lang/Object;ZIII)Z
    .locals 1

    .line 1
    iget-object v0, p0, LR3/v$b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x0

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    iget p1, p0, LR3/v$b;->b:I

    .line 12
    .line 13
    if-eqz p2, :cond_1

    .line 14
    .line 15
    if-ne p1, p3, :cond_1

    .line 16
    .line 17
    iget p3, p0, LR3/v$b;->c:I

    .line 18
    .line 19
    if-eq p3, p4, :cond_2

    .line 20
    .line 21
    :cond_1
    if-nez p2, :cond_3

    .line 22
    .line 23
    const/4 p2, -0x1

    .line 24
    if-ne p1, p2, :cond_3

    .line 25
    .line 26
    iget p0, p0, LR3/v$b;->e:I

    .line 27
    .line 28
    if-ne p0, p5, :cond_3

    .line 29
    .line 30
    :cond_2
    const/4 p0, 0x1

    .line 31
    return p0

    .line 32
    :cond_3
    return v0
.end method


# virtual methods
.method public final a(LUf/G$a;LR3/v$b;Lz3/M;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LUf/G$a<",
            "LR3/v$b;",
            "Lz3/M;",
            ">;",
            "LR3/v$b;",
            "Lz3/M;",
            ")V"
        }
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p2, LR3/v$b;->a:Ljava/lang/Object;

    .line 5
    .line 6
    invoke-virtual {p3, v0}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, -0x1

    .line 11
    if-eq v0, v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1, p2, p3}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_1
    iget-object p0, p0, LJ3/K$a;->c:LUf/m0;

    .line 18
    .line 19
    invoke-virtual {p0, p2}, LUf/m0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Lz3/M;

    .line 24
    .line 25
    if-eqz p0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p1, p2, p0}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 28
    .line 29
    .line 30
    :cond_2
    :goto_0
    return-void
.end method

.method public final d(Lz3/M;)V
    .locals 3

    .line 1
    invoke-static {}, LUf/G;->a()LUf/G$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LJ3/K$a;->b:LUf/E;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    iget-object v1, p0, LJ3/K$a;->e:LR3/v$b;

    .line 14
    .line 15
    invoke-virtual {p0, v0, v1, p1}, LJ3/K$a;->a(LUf/G$a;LR3/v$b;Lz3/M;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LJ3/K$a;->f:LR3/v$b;

    .line 19
    .line 20
    iget-object v2, p0, LJ3/K$a;->e:LR3/v$b;

    .line 21
    .line 22
    invoke-static {v1, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_0

    .line 27
    .line 28
    iget-object v1, p0, LJ3/K$a;->f:LR3/v$b;

    .line 29
    .line 30
    invoke-virtual {p0, v0, v1, p1}, LJ3/K$a;->a(LUf/G$a;LR3/v$b;Lz3/M;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-object v1, p0, LJ3/K$a;->d:LR3/v$b;

    .line 34
    .line 35
    iget-object v2, p0, LJ3/K$a;->e:LR3/v$b;

    .line 36
    .line 37
    invoke-static {v1, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-nez v1, :cond_3

    .line 42
    .line 43
    iget-object v1, p0, LJ3/K$a;->d:LR3/v$b;

    .line 44
    .line 45
    iget-object v2, p0, LJ3/K$a;->f:LR3/v$b;

    .line 46
    .line 47
    invoke-static {v1, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-nez v1, :cond_3

    .line 52
    .line 53
    iget-object v1, p0, LJ3/K$a;->d:LR3/v$b;

    .line 54
    .line 55
    invoke-virtual {p0, v0, v1, p1}, LJ3/K$a;->a(LUf/G$a;LR3/v$b;Lz3/M;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    const/4 v1, 0x0

    .line 60
    :goto_0
    iget-object v2, p0, LJ3/K$a;->b:LUf/E;

    .line 61
    .line 62
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->size()I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-ge v1, v2, :cond_2

    .line 67
    .line 68
    iget-object v2, p0, LJ3/K$a;->b:LUf/E;

    .line 69
    .line 70
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    check-cast v2, LR3/v$b;

    .line 75
    .line 76
    invoke-virtual {p0, v0, v2, p1}, LJ3/K$a;->a(LUf/G$a;LR3/v$b;Lz3/M;)V

    .line 77
    .line 78
    .line 79
    add-int/lit8 v1, v1, 0x1

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    iget-object v1, p0, LJ3/K$a;->b:LUf/E;

    .line 83
    .line 84
    iget-object v2, p0, LJ3/K$a;->d:LR3/v$b;

    .line 85
    .line 86
    invoke-virtual {v1, v2}, LUf/E;->contains(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-nez v1, :cond_3

    .line 91
    .line 92
    iget-object v1, p0, LJ3/K$a;->d:LR3/v$b;

    .line 93
    .line 94
    invoke-virtual {p0, v0, v1, p1}, LJ3/K$a;->a(LUf/G$a;LR3/v$b;Lz3/M;)V

    .line 95
    .line 96
    .line 97
    :cond_3
    :goto_1
    const/4 p1, 0x1

    .line 98
    invoke-virtual {v0, p1}, LUf/G$a;->a(Z)LUf/m0;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    iput-object p1, p0, LJ3/K$a;->c:LUf/m0;

    .line 103
    .line 104
    return-void
.end method
