.class public final Lxh/o;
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
.field public final a:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LI/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/l<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "TT;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final e:LK/Q0;

.field public final f:Lxh/o$c;

.field public final g:Lz0/C0;

.field public final h:Lz0/M;

.field public final i:Lz0/M;

.field public final j:Lz0/z0;

.field public final k:Lz0/z0;

.field public final l:Lz0/C0;

.field public final m:Lz0/C0;

.field public final n:Lxh/o$a;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Loi/l;Loi/a;LI/l;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Loi/l<",
            "-",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;",
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;",
            "LI/l<",
            "Ljava/lang/Float;",
            ">;",
            "Loi/l<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lxh/o;->a:Loi/l;

    .line 5
    .line 6
    iput-object p3, p0, Lxh/o;->b:Loi/a;

    .line 7
    .line 8
    iput-object p4, p0, Lxh/o;->c:LI/l;

    .line 9
    .line 10
    iput-object p5, p0, Lxh/o;->d:Loi/l;

    .line 11
    .line 12
    new-instance p2, LK/Q0;

    .line 13
    .line 14
    invoke-direct {p2}, LK/Q0;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p2, p0, Lxh/o;->e:LK/Q0;

    .line 18
    .line 19
    new-instance p2, Lxh/o$c;

    .line 20
    .line 21
    invoke-direct {p2, p0}, Lxh/o$c;-><init>(Lxh/o;)V

    .line 22
    .line 23
    .line 24
    iput-object p2, p0, Lxh/o;->f:Lxh/o$c;

    .line 25
    .line 26
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Lxh/o;->g:Lz0/C0;

    .line 31
    .line 32
    new-instance p1, Lxh/o$e;

    .line 33
    .line 34
    invoke-direct {p1, p0}, Lxh/o$e;-><init>(Lxh/o;)V

    .line 35
    .line 36
    .line 37
    invoke-static {p1}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iput-object p1, p0, Lxh/o;->h:Lz0/M;

    .line 42
    .line 43
    new-instance p1, Lxh/o$b;

    .line 44
    .line 45
    invoke-direct {p1, p0}, Lxh/o$b;-><init>(Lxh/o;)V

    .line 46
    .line 47
    .line 48
    invoke-static {p1}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iput-object p1, p0, Lxh/o;->i:Lz0/M;

    .line 53
    .line 54
    new-instance p1, Lz0/z0;

    .line 55
    .line 56
    const/high16 p2, 0x7fc00000    # Float.NaN

    .line 57
    .line 58
    invoke-direct {p1, p2}, Lz0/z0;-><init>(F)V

    .line 59
    .line 60
    .line 61
    iput-object p1, p0, Lxh/o;->j:Lz0/z0;

    .line 62
    .line 63
    sget-object p1, Lz0/G1;->a:Lz0/G1;

    .line 64
    .line 65
    new-instance p2, Lxh/o$d;

    .line 66
    .line 67
    invoke-direct {p2, p0}, Lxh/o$d;-><init>(Lxh/o;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p2, p1}, LC4/f;->g(Loi/a;Lz0/t1;)Lz0/M;

    .line 71
    .line 72
    .line 73
    new-instance p1, Lz0/z0;

    .line 74
    .line 75
    const/4 p2, 0x0

    .line 76
    invoke-direct {p1, p2}, Lz0/z0;-><init>(F)V

    .line 77
    .line 78
    .line 79
    iput-object p1, p0, Lxh/o;->k:Lz0/z0;

    .line 80
    .line 81
    const/4 p1, 0x0

    .line 82
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    iput-object p1, p0, Lxh/o;->l:Lz0/C0;

    .line 87
    .line 88
    new-instance p1, Lxh/a0;

    .line 89
    .line 90
    sget-object p2, Lbi/y;->a:Lbi/y;

    .line 91
    .line 92
    invoke-direct {p1, p2}, Lxh/a0;-><init>(Ljava/util/Map;)V

    .line 93
    .line 94
    .line 95
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    iput-object p1, p0, Lxh/o;->m:Lz0/C0;

    .line 100
    .line 101
    new-instance p1, Lxh/o$a;

    .line 102
    .line 103
    invoke-direct {p1, p0}, Lxh/o$a;-><init>(Lxh/o;)V

    .line 104
    .line 105
    .line 106
    iput-object p1, p0, Lxh/o;->n:Lxh/o$a;

    .line 107
    .line 108
    return-void
.end method


# virtual methods
.method public final a(LK/O0;Lxh/p;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p3, Lxh/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lxh/k;

    .line 7
    .line 8
    iget v1, v0, Lxh/k;->d:I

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
    iput v1, v0, Lxh/k;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lxh/k;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lxh/k;-><init>(Lxh/o;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lxh/k;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lxh/k;->d:I

    .line 30
    .line 31
    const/high16 v3, 0x3f000000    # 0.5f

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v4, :cond_1

    .line 37
    .line 38
    iget-object p0, v0, Lxh/k;->a:Lxh/o;

    .line 39
    .line 40
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    goto :goto_2

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :try_start_1
    iget-object p3, p0, Lxh/o;->e:LK/Q0;

    .line 58
    .line 59
    new-instance v2, Lxh/l;

    .line 60
    .line 61
    const/4 v5, 0x0

    .line 62
    invoke-direct {v2, v5, p2, p0}, Lxh/l;-><init>(Lkotlin/coroutines/Continuation;Lxh/p;Lxh/o;)V

    .line 63
    .line 64
    .line 65
    iput-object p0, v0, Lxh/k;->a:Lxh/o;

    .line 66
    .line 67
    iput v4, v0, Lxh/k;->d:I

    .line 68
    .line 69
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    new-instance p2, LK/R0;

    .line 73
    .line 74
    invoke-direct {p2, p1, p3, v2, v5}, LK/R0;-><init>(LK/O0;LK/Q0;Loi/l;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0}, Lxh/o;->e()Lxh/Y;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    iget-object p2, p0, Lxh/o;->j:Lz0/z0;

    .line 89
    .line 90
    invoke-virtual {p2}, Lz0/p1;->a()F

    .line 91
    .line 92
    .line 93
    move-result p3

    .line 94
    invoke-interface {p1, p3}, Lxh/Y;->b(F)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    if-eqz p1, :cond_4

    .line 99
    .line 100
    invoke-virtual {p2}, Lz0/p1;->a()F

    .line 101
    .line 102
    .line 103
    move-result p2

    .line 104
    invoke-virtual {p0}, Lxh/o;->e()Lxh/Y;

    .line 105
    .line 106
    .line 107
    move-result-object p3

    .line 108
    invoke-interface {p3, p1}, Lxh/Y;->c(Ljava/lang/Object;)F

    .line 109
    .line 110
    .line 111
    move-result p3

    .line 112
    sub-float/2addr p2, p3

    .line 113
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 114
    .line 115
    .line 116
    move-result p2

    .line 117
    cmpg-float p2, p2, v3

    .line 118
    .line 119
    if-gtz p2, :cond_4

    .line 120
    .line 121
    iget-object p2, p0, Lxh/o;->d:Loi/l;

    .line 122
    .line 123
    invoke-interface {p2, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    check-cast p2, Ljava/lang/Boolean;

    .line 128
    .line 129
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 130
    .line 131
    .line 132
    move-result p2

    .line 133
    if-eqz p2, :cond_4

    .line 134
    .line 135
    invoke-virtual {p0, p1}, Lxh/o;->h(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 139
    .line 140
    return-object p0

    .line 141
    :goto_2
    invoke-virtual {p0}, Lxh/o;->e()Lxh/Y;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    iget-object p3, p0, Lxh/o;->j:Lz0/z0;

    .line 146
    .line 147
    invoke-virtual {p3}, Lz0/p1;->a()F

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    invoke-interface {p2, v0}, Lxh/Y;->b(F)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    if-eqz p2, :cond_5

    .line 156
    .line 157
    invoke-virtual {p3}, Lz0/p1;->a()F

    .line 158
    .line 159
    .line 160
    move-result p3

    .line 161
    invoke-virtual {p0}, Lxh/o;->e()Lxh/Y;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-interface {v0, p2}, Lxh/Y;->c(Ljava/lang/Object;)F

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    sub-float/2addr p3, v0

    .line 170
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 171
    .line 172
    .line 173
    move-result p3

    .line 174
    cmpg-float p3, p3, v3

    .line 175
    .line 176
    if-gtz p3, :cond_5

    .line 177
    .line 178
    iget-object p3, p0, Lxh/o;->d:Loi/l;

    .line 179
    .line 180
    invoke-interface {p3, p2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object p3

    .line 184
    check-cast p3, Ljava/lang/Boolean;

    .line 185
    .line 186
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 187
    .line 188
    .line 189
    move-result p3

    .line 190
    if-eqz p3, :cond_5

    .line 191
    .line 192
    invoke-virtual {p0, p2}, Lxh/o;->h(Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    :cond_5
    throw p1
.end method

.method public final b(Ljava/lang/Object;LK/O0;Lxh/f;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p4, Lxh/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lxh/m;

    .line 7
    .line 8
    iget v1, v0, Lxh/m;->d:I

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
    iput v1, v0, Lxh/m;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lxh/m;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lxh/m;-><init>(Lxh/o;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Lxh/m;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lxh/m;->d:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/high16 v4, 0x3f000000    # 0.5f

    .line 33
    .line 34
    const/4 v5, 0x1

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v5, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lxh/m;->a:Lxh/o;

    .line 40
    .line 41
    :try_start_0
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    goto :goto_2

    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Lxh/o;->e()Lxh/Y;

    .line 59
    .line 60
    .line 61
    move-result-object p4

    .line 62
    invoke-interface {p4, p1}, Lxh/Y;->f(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result p4

    .line 66
    if-eqz p4, :cond_5

    .line 67
    .line 68
    :try_start_1
    iget-object p4, p0, Lxh/o;->e:LK/Q0;

    .line 69
    .line 70
    new-instance v2, Lxh/n;

    .line 71
    .line 72
    invoke-direct {v2, p0, p1, p3, v3}, Lxh/n;-><init>(Lxh/o;Ljava/lang/Object;Lxh/f;Lkotlin/coroutines/Continuation;)V

    .line 73
    .line 74
    .line 75
    iput-object p0, v0, Lxh/m;->a:Lxh/o;

    .line 76
    .line 77
    iput v5, v0, Lxh/m;->d:I

    .line 78
    .line 79
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    new-instance p1, LK/R0;

    .line 83
    .line 84
    invoke-direct {p1, p2, p4, v2, v3}, LK/R0;-><init>(LK/O0;LK/Q0;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 85
    .line 86
    .line 87
    invoke-static {p1, v0}, LNj/H;->e(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 91
    if-ne p1, v1, :cond_3

    .line 92
    .line 93
    return-object v1

    .line 94
    :cond_3
    :goto_1
    iget-object p1, p0, Lxh/o;->l:Lz0/C0;

    .line 95
    .line 96
    invoke-virtual {p1, v3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0}, Lxh/o;->e()Lxh/Y;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    iget-object p2, p0, Lxh/o;->j:Lz0/z0;

    .line 104
    .line 105
    invoke-virtual {p2}, Lz0/p1;->a()F

    .line 106
    .line 107
    .line 108
    move-result p3

    .line 109
    invoke-interface {p1, p3}, Lxh/Y;->b(F)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    if-eqz p1, :cond_6

    .line 114
    .line 115
    invoke-virtual {p2}, Lz0/p1;->a()F

    .line 116
    .line 117
    .line 118
    move-result p2

    .line 119
    invoke-virtual {p0}, Lxh/o;->e()Lxh/Y;

    .line 120
    .line 121
    .line 122
    move-result-object p3

    .line 123
    invoke-interface {p3, p1}, Lxh/Y;->c(Ljava/lang/Object;)F

    .line 124
    .line 125
    .line 126
    move-result p3

    .line 127
    sub-float/2addr p2, p3

    .line 128
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 129
    .line 130
    .line 131
    move-result p2

    .line 132
    cmpg-float p2, p2, v4

    .line 133
    .line 134
    if-gtz p2, :cond_6

    .line 135
    .line 136
    iget-object p2, p0, Lxh/o;->d:Loi/l;

    .line 137
    .line 138
    invoke-interface {p2, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    check-cast p2, Ljava/lang/Boolean;

    .line 143
    .line 144
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 145
    .line 146
    .line 147
    move-result p2

    .line 148
    if-eqz p2, :cond_6

    .line 149
    .line 150
    invoke-virtual {p0, p1}, Lxh/o;->h(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    goto :goto_3

    .line 154
    :goto_2
    iget-object p2, p0, Lxh/o;->l:Lz0/C0;

    .line 155
    .line 156
    invoke-virtual {p2, v3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0}, Lxh/o;->e()Lxh/Y;

    .line 160
    .line 161
    .line 162
    move-result-object p2

    .line 163
    iget-object p3, p0, Lxh/o;->j:Lz0/z0;

    .line 164
    .line 165
    invoke-virtual {p3}, Lz0/p1;->a()F

    .line 166
    .line 167
    .line 168
    move-result p4

    .line 169
    invoke-interface {p2, p4}, Lxh/Y;->b(F)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    if-eqz p2, :cond_4

    .line 174
    .line 175
    invoke-virtual {p3}, Lz0/p1;->a()F

    .line 176
    .line 177
    .line 178
    move-result p3

    .line 179
    invoke-virtual {p0}, Lxh/o;->e()Lxh/Y;

    .line 180
    .line 181
    .line 182
    move-result-object p4

    .line 183
    invoke-interface {p4, p2}, Lxh/Y;->c(Ljava/lang/Object;)F

    .line 184
    .line 185
    .line 186
    move-result p4

    .line 187
    sub-float/2addr p3, p4

    .line 188
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 189
    .line 190
    .line 191
    move-result p3

    .line 192
    cmpg-float p3, p3, v4

    .line 193
    .line 194
    if-gtz p3, :cond_4

    .line 195
    .line 196
    iget-object p3, p0, Lxh/o;->d:Loi/l;

    .line 197
    .line 198
    invoke-interface {p3, p2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object p3

    .line 202
    check-cast p3, Ljava/lang/Boolean;

    .line 203
    .line 204
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 205
    .line 206
    .line 207
    move-result p3

    .line 208
    if-eqz p3, :cond_4

    .line 209
    .line 210
    invoke-virtual {p0, p2}, Lxh/o;->h(Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    :cond_4
    throw p1

    .line 214
    :cond_5
    invoke-virtual {p0, p1}, Lxh/o;->h(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    :cond_6
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 218
    .line 219
    return-object p0
.end method

.method public final c(FFLjava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lxh/o;->e()Lxh/Y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p3}, Lxh/Y;->c(Ljava/lang/Object;)F

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lxh/o;->b:Loi/a;

    .line 10
    .line 11
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    check-cast v2, Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    cmpg-float v3, v1, p1

    .line 22
    .line 23
    if-nez v3, :cond_0

    .line 24
    .line 25
    return-object p3

    .line 26
    :cond_0
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    cmpl-float p2, p2, v2

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    const/4 v3, 0x1

    .line 45
    const/4 v4, 0x0

    .line 46
    if-ltz p2, :cond_3

    .line 47
    .line 48
    sub-float p0, p1, v1

    .line 49
    .line 50
    cmpl-float p0, p0, v4

    .line 51
    .line 52
    if-lez p0, :cond_2

    .line 53
    .line 54
    move v2, v3

    .line 55
    :cond_2
    invoke-interface {v0, p1, v2}, Lxh/Y;->a(FZ)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-object p0

    .line 63
    :cond_3
    sub-float p2, p1, v1

    .line 64
    .line 65
    cmpl-float p2, p2, v4

    .line 66
    .line 67
    if-lez p2, :cond_4

    .line 68
    .line 69
    move v2, v3

    .line 70
    :cond_4
    invoke-interface {v0, p1, v2}, Lxh/Y;->a(FZ)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    invoke-interface {v0, p2}, Lxh/Y;->c(Ljava/lang/Object;)F

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    sub-float v0, v1, v0

    .line 82
    .line 83
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    iget-object p0, p0, Lxh/o;->a:Loi/l;

    .line 92
    .line 93
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    check-cast p0, Ljava/lang/Number;

    .line 98
    .line 99
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    sub-float/2addr v1, p1

    .line 108
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    cmpg-float p0, p1, p0

    .line 113
    .line 114
    if-gtz p0, :cond_5

    .line 115
    .line 116
    :goto_0
    return-object p3

    .line 117
    :cond_5
    return-object p2
.end method

.method public final d(F)F
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lxh/o;->f(F)F

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object p0, p0, Lxh/o;->j:Lz0/z0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    :goto_0
    invoke-virtual {p0, p1}, Lz0/p1;->o(F)V

    .line 24
    .line 25
    .line 26
    sub-float/2addr p1, v0

    .line 27
    return p1
.end method

.method public final e()Lxh/Y;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lxh/Y<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lxh/o;->m:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lxh/Y;

    .line 8
    .line 9
    return-object p0
.end method

.method public final f(F)F
    .locals 2

    .line 1
    iget-object v0, p0, Lxh/o;->j:Lz0/z0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/p1;->a()F

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {v0}, Lz0/p1;->a()F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    :goto_0
    add-float/2addr v0, p1

    .line 20
    invoke-virtual {p0}, Lxh/o;->e()Lxh/Y;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-interface {p1}, Lxh/Y;->d()F

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    invoke-virtual {p0}, Lxh/o;->e()Lxh/Y;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-interface {p0}, Lxh/Y;->e()F

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    invoke-static {v0, p1, p0}, Lui/j;->g(FFF)F

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    return p0
.end method

.method public final g()F
    .locals 1

    .line 1
    iget-object p0, p0, Lxh/o;->j:Lz0/z0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string v0, "The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?"

    .line 21
    .line 22
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0
.end method

.method public final h(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lxh/o;->g:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final i(FLgi/i;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lxh/o;->g:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Lxh/o;->g()F

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-virtual {p0, v1, p1, v0}, Lxh/o;->c(FFLjava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Lxh/o;->d:Loi/l;

    .line 16
    .line 17
    invoke-interface {v2, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Ljava/lang/Boolean;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    invoke-static {p0, v1, p1, p2}, Lcom/google/android/gms/internal/measurement/h0;->c(Lxh/o;Ljava/lang/Object;FLgi/i;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    if-ne p0, p1, :cond_0

    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_1
    invoke-static {p0, v0, p1, p2}, Lcom/google/android/gms/internal/measurement/h0;->c(Lxh/o;Ljava/lang/Object;FLgi/i;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 46
    .line 47
    if-ne p0, p1, :cond_2

    .line 48
    .line 49
    return-object p0

    .line 50
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object p0
.end method

.method public final j(Lxh/Y;Ljava/lang/Object;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lxh/Y<",
            "TT;>;TT;)V"
        }
    .end annotation

    .line 1
    const-string v0, "newAnchors"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lxh/o;->e()Lxh/Y;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_2

    .line 15
    .line 16
    iget-object v0, p0, Lxh/o;->m:Lz0/C0;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lxh/o;->e:LK/Q0;

    .line 22
    .line 23
    iget-object v0, p1, LK/Q0;->b:LZj/c;

    .line 24
    .line 25
    iget-object p1, p1, LK/Q0;->b:LZj/c;

    .line 26
    .line 27
    invoke-virtual {v0}, LZj/c;->f()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget-object v1, p0, Lxh/o;->l:Lz0/C0;

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    :try_start_0
    iget-object v3, p0, Lxh/o;->n:Lxh/o$a;

    .line 37
    .line 38
    invoke-virtual {p0}, Lxh/o;->e()Lxh/Y;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-interface {v4, p2}, Lxh/Y;->c(Ljava/lang/Object;)F

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    if-nez v5, :cond_0

    .line 51
    .line 52
    const/4 v5, 0x0

    .line 53
    invoke-virtual {v3, v4, v5}, Lxh/o$a;->a(FF)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :cond_0
    invoke-virtual {p0, p2}, Lxh/o;->h(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v2}, LZj/c;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catchall_0
    move-exception p0

    .line 67
    invoke-virtual {p1, v2}, LZj/c;->b(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    throw p0

    .line 71
    :cond_1
    :goto_0
    if-nez v0, :cond_2

    .line 72
    .line 73
    invoke-virtual {v1, p2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    :cond_2
    return-void
.end method
