.class public final Lw0/M4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO/e0;


# instance fields
.field public final a:I

.field public b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lui/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lui/b<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lz0/z0;

.field public e:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Z

.field public final g:[F

.field public final h:Lz0/A0;

.field public final i:Lz0/A0;

.field public j:Z

.field public final k:Lz0/A0;

.field public final l:Lz0/A0;

.field public final m:LO/D0;

.field public final n:Lz0/C0;

.field public final o:LAa/f;

.field public final p:Lz0/z0;

.field public final q:Lz0/z0;

.field public final r:Lw0/M4$a;

.field public final s:LK/Q0;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    new-instance v0, Lui/a;

    const/high16 v1, 0x3f800000    # 1.0f

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Lui/a;-><init>(FF)V

    const/4 v1, 0x0

    const/4 v3, 0x0

    .line 2
    invoke-direct {p0, v2, v1, v3, v0}, Lw0/M4;-><init>(FILoi/a;Lui/b;)V

    return-void
.end method

.method public constructor <init>(FILoi/a;Lui/b;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FI",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lui/b<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    const/4 v0, 0x1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p2, p0, Lw0/M4;->a:I

    .line 5
    iput-object p3, p0, Lw0/M4;->b:Loi/a;

    .line 6
    iput-object p4, p0, Lw0/M4;->c:Lui/b;

    .line 7
    new-instance p3, Lz0/z0;

    invoke-direct {p3, p1}, Lz0/z0;-><init>(F)V

    .line 8
    iput-object p3, p0, Lw0/M4;->d:Lz0/z0;

    .line 9
    iput-boolean v0, p0, Lw0/M4;->f:Z

    .line 10
    sget p3, Lw0/D4;->a:F

    const/4 p3, 0x0

    if-nez p2, :cond_0

    .line 11
    new-array p2, p3, [F

    goto :goto_1

    :cond_0
    add-int/lit8 p4, p2, 0x2

    new-array v1, p4, [F

    move v2, p3

    :goto_0
    if-ge v2, p4, :cond_1

    int-to-float v3, v2

    add-int/lit8 v4, p2, 0x1

    int-to-float v4, v4

    div-float/2addr v3, v4

    aput v3, v1, v2

    add-int/2addr v2, v0

    goto :goto_0

    :cond_1
    move-object p2, v1

    .line 12
    :goto_1
    iput-object p2, p0, Lw0/M4;->g:[F

    .line 13
    new-instance p2, Lz0/A0;

    invoke-direct {p2, p3}, Lz0/A0;-><init>(I)V

    .line 14
    iput-object p2, p0, Lw0/M4;->h:Lz0/A0;

    .line 15
    new-instance p2, Lz0/A0;

    invoke-direct {p2, p3}, Lz0/A0;-><init>(I)V

    .line 16
    iput-object p2, p0, Lw0/M4;->i:Lz0/A0;

    .line 17
    new-instance p2, Lz0/A0;

    invoke-direct {p2, p3}, Lz0/A0;-><init>(I)V

    .line 18
    iput-object p2, p0, Lw0/M4;->k:Lz0/A0;

    .line 19
    new-instance p2, Lz0/A0;

    invoke-direct {p2, p3}, Lz0/A0;-><init>(I)V

    .line 20
    iput-object p2, p0, Lw0/M4;->l:Lz0/A0;

    .line 21
    sget-object p2, LO/D0;->Horizontal:LO/D0;

    iput-object p2, p0, Lw0/M4;->m:LO/D0;

    .line 22
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p2

    iput-object p2, p0, Lw0/M4;->n:Lz0/C0;

    .line 23
    new-instance p2, LAa/f;

    const/16 p3, 0x10

    invoke-direct {p2, p0, p3}, LAa/f;-><init>(Ljava/lang/Object;I)V

    iput-object p2, p0, Lw0/M4;->o:LAa/f;

    .line 24
    iget-object p2, p0, Lw0/M4;->c:Lui/b;

    invoke-interface {p2}, Lui/c;->e()Ljava/lang/Comparable;

    move-result-object p3

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    move-result p3

    invoke-interface {p2}, Lui/c;->f()Ljava/lang/Comparable;

    move-result-object p2

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    move-result p2

    sub-float/2addr p2, p3

    const/4 p4, 0x0

    cmpg-float v0, p2, p4

    if-nez v0, :cond_2

    move p1, p4

    goto :goto_2

    :cond_2
    sub-float/2addr p1, p3

    div-float/2addr p1, p2

    :goto_2
    const/high16 p2, 0x3f800000    # 1.0f

    .line 25
    invoke-static {p1, p4, p2}, Lui/j;->g(FFF)F

    move-result p1

    .line 26
    invoke-static {p4, p4, p1}, LO1/q;->m(FFF)F

    move-result p1

    .line 27
    new-instance p2, Lz0/z0;

    invoke-direct {p2, p1}, Lz0/z0;-><init>(F)V

    .line 28
    iput-object p2, p0, Lw0/M4;->p:Lz0/z0;

    .line 29
    new-instance p1, Lz0/z0;

    invoke-direct {p1, p4}, Lz0/z0;-><init>(F)V

    .line 30
    iput-object p1, p0, Lw0/M4;->q:Lz0/z0;

    .line 31
    new-instance p1, Lw0/M4$a;

    invoke-direct {p1, p0}, Lw0/M4$a;-><init>(Lw0/M4;)V

    iput-object p1, p0, Lw0/M4;->r:Lw0/M4$a;

    .line 32
    new-instance p1, LK/Q0;

    invoke-direct {p1}, LK/Q0;-><init>()V

    iput-object p1, p0, Lw0/M4;->s:LK/Q0;

    return-void
.end method


# virtual methods
.method public final a(LK/O0;LO/c0;LO/T$b;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Lw0/L4;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, p2, v1}, Lw0/L4;-><init>(Lw0/M4;LK/O0;LO/c0;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0, p3}, LNj/H;->e(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 12
    .line 13
    if-ne p0, p1, :cond_0

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method

.method public final b(F)V
    .locals 6

    .line 1
    iget-object v0, p0, Lw0/M4;->m:LO/D0;

    .line 2
    .line 3
    sget-object v1, LO/D0;->Vertical:LO/D0;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/high16 v3, 0x40000000    # 2.0f

    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lw0/M4;->i:Lz0/A0;

    .line 11
    .line 12
    invoke-virtual {v0}, Lz0/q1;->p()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    int-to-float v0, v0

    .line 17
    iget-object v1, p0, Lw0/M4;->l:Lz0/A0;

    .line 18
    .line 19
    invoke-virtual {v1}, Lz0/q1;->p()I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    int-to-float v4, v4

    .line 24
    div-float/2addr v4, v3

    .line 25
    sub-float/2addr v0, v4

    .line 26
    invoke-static {v0, v2}, Ljava/lang/Math;->max(FF)F

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    invoke-virtual {v1}, Lz0/q1;->p()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    int-to-float v1, v1

    .line 35
    div-float/2addr v1, v3

    .line 36
    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    iget-object v0, p0, Lw0/M4;->h:Lz0/A0;

    .line 42
    .line 43
    invoke-virtual {v0}, Lz0/q1;->p()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    int-to-float v0, v0

    .line 48
    iget-object v1, p0, Lw0/M4;->k:Lz0/A0;

    .line 49
    .line 50
    invoke-virtual {v1}, Lz0/q1;->p()I

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    int-to-float v4, v4

    .line 55
    div-float/2addr v4, v3

    .line 56
    sub-float/2addr v0, v4

    .line 57
    invoke-static {v0, v2}, Ljava/lang/Math;->max(FF)F

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    invoke-virtual {v1}, Lz0/q1;->p()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    int-to-float v1, v1

    .line 66
    div-float/2addr v1, v3

    .line 67
    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    :goto_0
    iget-object v3, p0, Lw0/M4;->p:Lz0/z0;

    .line 72
    .line 73
    invoke-virtual {v3}, Lz0/p1;->a()F

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    add-float/2addr v4, p1

    .line 78
    iget-object p1, p0, Lw0/M4;->q:Lz0/z0;

    .line 79
    .line 80
    invoke-virtual {p1}, Lz0/p1;->a()F

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    add-float/2addr v5, v4

    .line 85
    invoke-virtual {v3, v5}, Lz0/p1;->o(F)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v2}, Lz0/p1;->o(F)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v3}, Lz0/p1;->a()F

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    iget-object v3, p0, Lw0/M4;->g:[F

    .line 96
    .line 97
    invoke-static {p1, v3, v1, v0}, Lw0/D4;->e(F[FFF)F

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    iget-object v3, p0, Lw0/M4;->c:Lui/b;

    .line 102
    .line 103
    invoke-interface {v3}, Lui/c;->e()Ljava/lang/Comparable;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    check-cast v4, Ljava/lang/Number;

    .line 108
    .line 109
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    invoke-interface {v3}, Lui/c;->f()Ljava/lang/Comparable;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    check-cast v3, Ljava/lang/Number;

    .line 118
    .line 119
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    sub-float/2addr v0, v1

    .line 124
    cmpg-float v5, v0, v2

    .line 125
    .line 126
    if-nez v5, :cond_1

    .line 127
    .line 128
    move p1, v2

    .line 129
    goto :goto_1

    .line 130
    :cond_1
    sub-float/2addr p1, v1

    .line 131
    div-float/2addr p1, v0

    .line 132
    :goto_1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 133
    .line 134
    invoke-static {p1, v2, v0}, Lui/j;->g(FFF)F

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    invoke-static {v4, v3, p1}, LO1/q;->m(FFF)F

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    iget-object v0, p0, Lw0/M4;->d:Lz0/z0;

    .line 143
    .line 144
    invoke-virtual {v0}, Lz0/p1;->a()F

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    cmpg-float v0, p1, v0

    .line 149
    .line 150
    if-nez v0, :cond_2

    .line 151
    .line 152
    return-void

    .line 153
    :cond_2
    iget-object v0, p0, Lw0/M4;->e:Loi/l;

    .line 154
    .line 155
    if-eqz v0, :cond_3

    .line 156
    .line 157
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    return-void

    .line 165
    :cond_3
    invoke-virtual {p0, p1}, Lw0/M4;->d(F)V

    .line 166
    .line 167
    .line 168
    return-void
.end method

.method public final c()F
    .locals 4

    .line 1
    iget-object v0, p0, Lw0/M4;->c:Lui/b;

    .line 2
    .line 3
    invoke-interface {v0}, Lui/c;->e()Ljava/lang/Comparable;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-interface {v0}, Lui/c;->f()Ljava/lang/Comparable;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Ljava/lang/Number;

    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    iget-object p0, p0, Lw0/M4;->d:Lz0/z0;

    .line 24
    .line 25
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    invoke-interface {v0}, Lui/c;->e()Ljava/lang/Comparable;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Ljava/lang/Number;

    .line 34
    .line 35
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    invoke-interface {v0}, Lui/c;->f()Ljava/lang/Comparable;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Ljava/lang/Number;

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    invoke-static {p0, v3, v0}, Lui/j;->g(FFF)F

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    sget v0, Lw0/D4;->a:F

    .line 54
    .line 55
    sub-float/2addr v2, v1

    .line 56
    const/4 v0, 0x0

    .line 57
    cmpg-float v3, v2, v0

    .line 58
    .line 59
    if-nez v3, :cond_0

    .line 60
    .line 61
    move p0, v0

    .line 62
    goto :goto_0

    .line 63
    :cond_0
    sub-float/2addr p0, v1

    .line 64
    div-float/2addr p0, v2

    .line 65
    :goto_0
    const/high16 v1, 0x3f800000    # 1.0f

    .line 66
    .line 67
    invoke-static {p0, v0, v1}, Lui/j;->g(FFF)F

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    return p0
.end method

.method public final d(F)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lw0/M4;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lw0/M4;->c:Lui/b;

    .line 6
    .line 7
    invoke-interface {v0}, Lui/c;->e()Ljava/lang/Comparable;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-interface {v0}, Lui/c;->f()Ljava/lang/Comparable;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Ljava/lang/Number;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    invoke-static {p1, v1, v2}, Lui/j;->g(FFF)F

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-interface {v0}, Lui/c;->e()Ljava/lang/Comparable;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Ljava/lang/Number;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-interface {v0}, Lui/c;->f()Ljava/lang/Comparable;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Ljava/lang/Number;

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    iget-object v2, p0, Lw0/M4;->g:[F

    .line 52
    .line 53
    invoke-static {p1, v2, v1, v0}, Lw0/D4;->e(F[FFF)F

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    :cond_0
    iget-object p0, p0, Lw0/M4;->d:Lz0/z0;

    .line 58
    .line 59
    invoke-virtual {p0, p1}, Lz0/p1;->o(F)V

    .line 60
    .line 61
    .line 62
    return-void
.end method
