.class public final Lq0/j;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:LSb/N2;

.field public final b:LCk/h0;

.field public final c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "TT;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lq0/e0;

.field public final e:Lz0/C0;

.field public final f:Lz0/M;

.field public final g:Lz0/z0;

.field public final h:Lz0/z0;

.field public final i:Lz0/C0;

.field public final j:Lz0/C0;

.field public final k:Lq0/g;


# direct methods
.method public constructor <init>(Lq0/N;LSb/N2;LCk/h0;LI/R0;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lq0/j;->a:LSb/N2;

    .line 5
    .line 6
    iput-object p3, p0, Lq0/j;->b:LCk/h0;

    .line 7
    .line 8
    iput-object p5, p0, Lq0/j;->c:Loi/l;

    .line 9
    .line 10
    new-instance p2, Lq0/e0;

    .line 11
    .line 12
    invoke-direct {p2}, Lq0/e0;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p2, p0, Lq0/j;->d:Lq0/e0;

    .line 16
    .line 17
    new-instance p2, Lq0/i;

    .line 18
    .line 19
    invoke-direct {p2, p0}, Lq0/i;-><init>(Lq0/j;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Lq0/j;->e:Lz0/C0;

    .line 27
    .line 28
    new-instance p1, LO4/C;

    .line 29
    .line 30
    const/4 p2, 0x6

    .line 31
    invoke-direct {p1, p0, p2}, LO4/C;-><init>(Ljava/lang/Object;I)V

    .line 32
    .line 33
    .line 34
    invoke-static {p1}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 35
    .line 36
    .line 37
    new-instance p1, LF7/v;

    .line 38
    .line 39
    invoke-direct {p1, p0, p2}, LF7/v;-><init>(Ljava/lang/Object;I)V

    .line 40
    .line 41
    .line 42
    invoke-static {p1}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iput-object p1, p0, Lq0/j;->f:Lz0/M;

    .line 47
    .line 48
    new-instance p1, Lz0/z0;

    .line 49
    .line 50
    const/high16 p2, 0x7fc00000    # Float.NaN

    .line 51
    .line 52
    invoke-direct {p1, p2}, Lz0/z0;-><init>(F)V

    .line 53
    .line 54
    .line 55
    iput-object p1, p0, Lq0/j;->g:Lz0/z0;

    .line 56
    .line 57
    sget-object p1, Lz0/G1;->a:Lz0/G1;

    .line 58
    .line 59
    new-instance p2, LK/k1;

    .line 60
    .line 61
    const/16 p3, 0x8

    .line 62
    .line 63
    invoke-direct {p2, p0, p3}, LK/k1;-><init>(Ljava/lang/Object;I)V

    .line 64
    .line 65
    .line 66
    invoke-static {p2, p1}, LC4/f;->g(Loi/a;Lz0/t1;)Lz0/M;

    .line 67
    .line 68
    .line 69
    new-instance p1, Lz0/z0;

    .line 70
    .line 71
    const/4 p2, 0x0

    .line 72
    invoke-direct {p1, p2}, Lz0/z0;-><init>(F)V

    .line 73
    .line 74
    .line 75
    iput-object p1, p0, Lq0/j;->h:Lz0/z0;

    .line 76
    .line 77
    const/4 p1, 0x0

    .line 78
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    iput-object p1, p0, Lq0/j;->i:Lz0/C0;

    .line 83
    .line 84
    new-instance p1, Lq0/g0;

    .line 85
    .line 86
    sget-object p2, Lbi/y;->a:Lbi/y;

    .line 87
    .line 88
    invoke-direct {p1, p2}, Lq0/g0;-><init>(Ljava/util/Map;)V

    .line 89
    .line 90
    .line 91
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    iput-object p1, p0, Lq0/j;->j:Lz0/C0;

    .line 96
    .line 97
    new-instance p1, Lq0/g;

    .line 98
    .line 99
    invoke-direct {p1, p0}, Lq0/g;-><init>(Lq0/j;)V

    .line 100
    .line 101
    .line 102
    iput-object p1, p0, Lq0/j;->k:Lq0/g;

    .line 103
    .line 104
    return-void
.end method


# virtual methods
.method public final a(LK/O0;Lq0/h;Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p3, Lq0/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lq0/e;

    .line 7
    .line 8
    iget v1, v0, Lq0/e;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lq0/e;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lq0/e;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lq0/e;-><init>(Lq0/j;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lq0/e;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lq0/e;->c:I

    .line 30
    .line 31
    iget-object v3, p0, Lq0/j;->c:Loi/l;

    .line 32
    .line 33
    const/high16 v4, 0x3f000000    # 0.5f

    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    iget-object v6, p0, Lq0/j;->g:Lz0/z0;

    .line 37
    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    if-ne v2, v5, :cond_1

    .line 41
    .line 42
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    goto :goto_2

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :try_start_1
    iget-object p3, p0, Lq0/j;->d:Lq0/e0;

    .line 60
    .line 61
    new-instance v2, Lq0/f;

    .line 62
    .line 63
    const/4 v7, 0x0

    .line 64
    invoke-direct {v2, v7, p2, p0}, Lq0/f;-><init>(Lkotlin/coroutines/Continuation;Lq0/h;Lq0/j;)V

    .line 65
    .line 66
    .line 67
    iput v5, v0, Lq0/e;->c:I

    .line 68
    .line 69
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    new-instance p2, Lq0/f0;

    .line 73
    .line 74
    invoke-direct {p2, p1, p3, v2, v7}, Lq0/f0;-><init>(LK/O0;Lq0/e0;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 75
    .line 76
    .line 77
    invoke-static {p2, v0}, LNj/H;->e(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 81
    if-ne p1, v1, :cond_3

    .line 82
    .line 83
    return-object v1

    .line 84
    :cond_3
    :goto_1
    invoke-virtual {p0}, Lq0/j;->b()Lq0/J;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {v6}, Lz0/p1;->a()F

    .line 89
    .line 90
    .line 91
    move-result p2

    .line 92
    invoke-interface {p1, p2}, Lq0/J;->b(F)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    if-eqz p1, :cond_4

    .line 97
    .line 98
    invoke-virtual {v6}, Lz0/p1;->a()F

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    invoke-virtual {p0}, Lq0/j;->b()Lq0/J;

    .line 103
    .line 104
    .line 105
    move-result-object p3

    .line 106
    invoke-interface {p3, p1}, Lq0/J;->c(Ljava/lang/Object;)F

    .line 107
    .line 108
    .line 109
    move-result p3

    .line 110
    sub-float/2addr p2, p3

    .line 111
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 112
    .line 113
    .line 114
    move-result p2

    .line 115
    cmpg-float p2, p2, v4

    .line 116
    .line 117
    if-gtz p2, :cond_4

    .line 118
    .line 119
    invoke-interface {v3, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    check-cast p2, Ljava/lang/Boolean;

    .line 124
    .line 125
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 126
    .line 127
    .line 128
    move-result p2

    .line 129
    if-eqz p2, :cond_4

    .line 130
    .line 131
    invoke-virtual {p0, p1}, Lq0/j;->c(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 135
    .line 136
    return-object p0

    .line 137
    :goto_2
    invoke-virtual {p0}, Lq0/j;->b()Lq0/J;

    .line 138
    .line 139
    .line 140
    move-result-object p2

    .line 141
    invoke-virtual {v6}, Lz0/p1;->a()F

    .line 142
    .line 143
    .line 144
    move-result p3

    .line 145
    invoke-interface {p2, p3}, Lq0/J;->b(F)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    if-eqz p2, :cond_5

    .line 150
    .line 151
    invoke-virtual {v6}, Lz0/p1;->a()F

    .line 152
    .line 153
    .line 154
    move-result p3

    .line 155
    invoke-virtual {p0}, Lq0/j;->b()Lq0/J;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    invoke-interface {v0, p2}, Lq0/J;->c(Ljava/lang/Object;)F

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    sub-float/2addr p3, v0

    .line 164
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 165
    .line 166
    .line 167
    move-result p3

    .line 168
    cmpg-float p3, p3, v4

    .line 169
    .line 170
    if-gtz p3, :cond_5

    .line 171
    .line 172
    invoke-interface {v3, p2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object p3

    .line 176
    check-cast p3, Ljava/lang/Boolean;

    .line 177
    .line 178
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 179
    .line 180
    .line 181
    move-result p3

    .line 182
    if-eqz p3, :cond_5

    .line 183
    .line 184
    invoke-virtual {p0, p2}, Lq0/j;->c(Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    :cond_5
    throw p1
.end method

.method public final b()Lq0/J;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lq0/J<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lq0/j;->j:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lq0/J;

    .line 8
    .line 9
    return-object p0
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lq0/j;->e:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
