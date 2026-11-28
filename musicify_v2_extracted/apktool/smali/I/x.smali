.class public final LI/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LI/h;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "V:",
        "LI/s;",
        ">",
        "Ljava/lang/Object;",
        "LI/h<",
        "TT;TV;>;"
    }
.end annotation


# instance fields
.field public final a:LI/q1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/q1;"
        }
    .end annotation
.end field

.field public final b:LI/S0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/S0<",
            "TT;TV;>;"
        }
    .end annotation
.end field

.field public final c:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public final d:LI/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation
.end field

.field public final e:LI/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation
.end field

.field public final f:LI/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation
.end field

.field public final g:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public final h:J


# direct methods
.method public constructor <init>(LI/y;LI/S0;Ljava/lang/Object;LI/s;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI/y<",
            "TT;>;",
            "LI/S0<",
            "TT;TV;>;TT;TV;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, LI/y;->a()LI/q1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, LI/x;->a:LI/q1;

    .line 9
    .line 10
    iput-object p2, p0, LI/x;->b:LI/S0;

    .line 11
    .line 12
    iput-object p3, p0, LI/x;->c:Ljava/lang/Object;

    .line 13
    .line 14
    invoke-interface {p2}, LI/S0;->a()Loi/l;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0, p3}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    check-cast p3, LI/s;

    .line 23
    .line 24
    iput-object p3, p0, LI/x;->d:LI/s;

    .line 25
    .line 26
    invoke-static {p4}, LGj/r;->e(LI/s;)LI/s;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, LI/x;->e:LI/s;

    .line 31
    .line 32
    invoke-interface {p2}, LI/S0;->b()Loi/l;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-virtual {p1, p3, p4}, LI/q1;->b(LI/s;LI/s;)LI/s;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-interface {p2, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    iput-object p2, p0, LI/x;->g:Ljava/lang/Object;

    .line 45
    .line 46
    iget-object p2, p1, LI/q1;->c:LI/s;

    .line 47
    .line 48
    if-nez p2, :cond_0

    .line 49
    .line 50
    invoke-virtual {p3}, LI/s;->c()LI/s;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    iput-object p2, p1, LI/q1;->c:LI/s;

    .line 55
    .line 56
    :cond_0
    iget-object p2, p1, LI/q1;->c:LI/s;

    .line 57
    .line 58
    if-eqz p2, :cond_3

    .line 59
    .line 60
    invoke-virtual {p2}, LI/s;->b()I

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    const/4 v0, 0x0

    .line 65
    const-wide/16 v1, 0x0

    .line 66
    .line 67
    move v3, v0

    .line 68
    :goto_0
    if-ge v3, p2, :cond_1

    .line 69
    .line 70
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p4, v3}, LI/s;->a(I)F

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    iget-object v5, p1, LI/q1;->a:LI/G;

    .line 78
    .line 79
    invoke-interface {v5, v4}, LI/G;->c(F)J

    .line 80
    .line 81
    .line 82
    move-result-wide v4

    .line 83
    invoke-static {v1, v2, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 84
    .line 85
    .line 86
    move-result-wide v1

    .line 87
    add-int/lit8 v3, v3, 0x1

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_1
    iput-wide v1, p0, LI/x;->h:J

    .line 91
    .line 92
    invoke-virtual {p1, v1, v2, p3, p4}, LI/q1;->c(JLI/s;LI/s;)LI/s;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-static {p1}, LGj/r;->e(LI/s;)LI/s;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    iput-object p1, p0, LI/x;->f:LI/s;

    .line 101
    .line 102
    invoke-virtual {p1}, LI/s;->b()I

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    :goto_1
    if-ge v0, p1, :cond_2

    .line 107
    .line 108
    iget-object p2, p0, LI/x;->f:LI/s;

    .line 109
    .line 110
    invoke-virtual {p2, v0}, LI/s;->a(I)F

    .line 111
    .line 112
    .line 113
    move-result p3

    .line 114
    iget-object p4, p0, LI/x;->a:LI/q1;

    .line 115
    .line 116
    invoke-virtual {p4}, LI/q1;->a()F

    .line 117
    .line 118
    .line 119
    move-result p4

    .line 120
    neg-float p4, p4

    .line 121
    iget-object v1, p0, LI/x;->a:LI/q1;

    .line 122
    .line 123
    invoke-virtual {v1}, LI/q1;->a()F

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    invoke-static {p3, p4, v1}, Lui/j;->g(FFF)F

    .line 128
    .line 129
    .line 130
    move-result p3

    .line 131
    invoke-virtual {p2, p3, v0}, LI/s;->e(FI)V

    .line 132
    .line 133
    .line 134
    add-int/lit8 v0, v0, 0x1

    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_2
    return-void

    .line 138
    :cond_3
    const-string p0, "velocityVector"

    .line 139
    .line 140
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    const/4 p0, 0x0

    .line 144
    throw p0
.end method


# virtual methods
.method public final a()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final b(J)LI/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)TV;"
        }
    .end annotation

    .line 1
    invoke-interface {p0, p1, p2}, LI/h;->c(J)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LI/x;->e:LI/s;

    .line 8
    .line 9
    iget-object v1, p0, LI/x;->a:LI/q1;

    .line 10
    .line 11
    iget-object p0, p0, LI/x;->d:LI/s;

    .line 12
    .line 13
    invoke-virtual {v1, p1, p2, p0, v0}, LI/q1;->c(JLI/s;LI/s;)LI/s;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    iget-object p0, p0, LI/x;->f:LI/s;

    .line 19
    .line 20
    return-object p0
.end method

.method public final d()J
    .locals 2

    .line 1
    iget-wide v0, p0, LI/x;->h:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final e()LI/S0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI/S0<",
            "TT;TV;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LI/x;->b:LI/S0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f(J)Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)TT;"
        }
    .end annotation

    .line 1
    invoke-interface {p0, p1, p2}, LI/h;->c(J)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_5

    .line 6
    .line 7
    iget-object v0, p0, LI/x;->b:LI/S0;

    .line 8
    .line 9
    invoke-interface {v0}, LI/S0;->b()Loi/l;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, LI/x;->e:LI/s;

    .line 14
    .line 15
    iget-object v2, p0, LI/x;->a:LI/q1;

    .line 16
    .line 17
    iget-object p0, p0, LI/x;->d:LI/s;

    .line 18
    .line 19
    iget-object v3, v2, LI/q1;->b:LI/s;

    .line 20
    .line 21
    if-nez v3, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, LI/s;->c()LI/s;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    iput-object v3, v2, LI/q1;->b:LI/s;

    .line 28
    .line 29
    :cond_0
    iget-object v3, v2, LI/q1;->b:LI/s;

    .line 30
    .line 31
    const/4 v4, 0x0

    .line 32
    const-string v5, "valueVector"

    .line 33
    .line 34
    if-eqz v3, :cond_4

    .line 35
    .line 36
    invoke-virtual {v3}, LI/s;->b()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    const/4 v6, 0x0

    .line 41
    :goto_0
    if-ge v6, v3, :cond_2

    .line 42
    .line 43
    iget-object v7, v2, LI/q1;->b:LI/s;

    .line 44
    .line 45
    if-eqz v7, :cond_1

    .line 46
    .line 47
    invoke-virtual {p0, v6}, LI/s;->a(I)F

    .line 48
    .line 49
    .line 50
    move-result v8

    .line 51
    invoke-virtual {v1, v6}, LI/s;->a(I)F

    .line 52
    .line 53
    .line 54
    move-result v9

    .line 55
    iget-object v10, v2, LI/q1;->a:LI/G;

    .line 56
    .line 57
    invoke-interface {v10, v8, v9, p1, p2}, LI/G;->a(FFJ)F

    .line 58
    .line 59
    .line 60
    move-result v8

    .line 61
    invoke-virtual {v7, v8, v6}, LI/s;->e(FI)V

    .line 62
    .line 63
    .line 64
    add-int/lit8 v6, v6, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw v4

    .line 71
    :cond_2
    iget-object p0, v2, LI/q1;->b:LI/s;

    .line 72
    .line 73
    if-eqz p0, :cond_3

    .line 74
    .line 75
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0

    .line 80
    :cond_3
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw v4

    .line 84
    :cond_4
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw v4

    .line 88
    :cond_5
    iget-object p0, p0, LI/x;->g:Ljava/lang/Object;

    .line 89
    .line 90
    return-object p0
.end method

.method public final g()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LI/x;->g:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method
