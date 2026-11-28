.class public final LV/Z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO/e1;


# static fields
.field public static final w:LL0/u;


# instance fields
.field public final a:LV/a;

.field public b:Z

.field public c:LV/H;

.field public final d:LV/N;

.field public final e:Lz0/C0;

.field public final f:LQ/l;

.field public g:F

.field public final h:LO/D;

.field public final i:Z

.field public j:Lo1/E;

.field public final k:LV/X;

.field public final l:LW/c;

.field public final m:LW/A;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LW/A<",
            "LV/I;",
            ">;"
        }
    .end annotation
.end field

.field public final n:LW/k;

.field public final o:LW/f0;

.field public final p:LV/W;

.field public final q:LW/e0;

.field public final r:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final s:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final t:Lz0/C0;

.field public final u:Lz0/C0;

.field public final v:LW/h0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LL0/t;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, LL0/t;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, LK/o;

    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    invoke-direct {v1, v2}, LK/o;-><init>(I)V

    .line 11
    .line 12
    .line 13
    invoke-static {v1, v0}, LL0/a;->q(Loi/l;Loi/p;)LL0/u;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, LV/Z;->w:LL0/u;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    new-instance v0, LV/a;

    invoke-direct {v0}, LV/a;-><init>()V

    const/4 v1, 0x0

    .line 2
    invoke-direct {p0, v1, v1, v0}, LV/Z;-><init>(IILV/a;)V

    return-void
.end method

.method public constructor <init>(II)V
    .locals 1

    .line 3
    new-instance v0, LV/a;

    invoke-direct {v0}, LV/a;-><init>()V

    .line 4
    invoke-direct {p0, p1, p2, v0}, LV/Z;-><init>(IILV/a;)V

    return-void
.end method

.method public constructor <init>(IILV/a;)V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p3, p0, LV/Z;->a:LV/a;

    .line 7
    new-instance p3, LV/N;

    invoke-direct {p3, p1, p2}, LV/N;-><init>(II)V

    iput-object p3, p0, LV/Z;->d:LV/N;

    .line 8
    sget-object p2, LV/c0;->a:LV/H;

    .line 9
    sget-object p3, Lz0/v0;->a:Lz0/v0;

    .line 10
    new-instance v0, Lz0/C0;

    .line 11
    invoke-direct {v0, p2, p3}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 12
    iput-object v0, p0, LV/Z;->e:Lz0/C0;

    .line 13
    new-instance p2, LQ/l;

    invoke-direct {p2}, LQ/l;-><init>()V

    .line 14
    iput-object p2, p0, LV/Z;->f:LQ/l;

    .line 15
    new-instance p2, LBa/W;

    const/4 p3, 0x3

    invoke-direct {p2, p0, p3}, LBa/W;-><init>(Ljava/lang/Object;I)V

    .line 16
    new-instance p3, LO/D;

    invoke-direct {p3, p2}, LO/D;-><init>(Loi/l;)V

    .line 17
    iput-object p3, p0, LV/Z;->h:LO/D;

    const/4 p2, 0x1

    .line 18
    iput-boolean p2, p0, LV/Z;->i:Z

    .line 19
    new-instance p2, LV/X;

    invoke-direct {p2, p0}, LV/X;-><init>(LV/Z;)V

    iput-object p2, p0, LV/Z;->k:LV/X;

    .line 20
    new-instance p2, LW/c;

    invoke-direct {p2}, LW/c;-><init>()V

    iput-object p2, p0, LV/Z;->l:LW/c;

    .line 21
    new-instance p2, LW/A;

    invoke-direct {p2}, LW/A;-><init>()V

    iput-object p2, p0, LV/Z;->m:LW/A;

    .line 22
    new-instance p2, LW/k;

    invoke-direct {p2}, LW/k;-><init>()V

    iput-object p2, p0, LV/Z;->n:LW/k;

    .line 23
    new-instance p2, LW/f0;

    new-instance p3, LV/T;

    invoke-direct {p3, p0, p1}, LV/T;-><init>(LV/Z;I)V

    const/4 p1, 0x0

    invoke-direct {p2, p1, p3}, LW/f0;-><init>(LW/G0;Loi/l;)V

    iput-object p2, p0, LV/Z;->o:LW/f0;

    .line 24
    new-instance p1, LV/W;

    invoke-direct {p1, p0}, LV/W;-><init>(LV/Z;)V

    iput-object p1, p0, LV/Z;->p:LV/W;

    .line 25
    new-instance p1, LW/e0;

    invoke-direct {p1}, LW/e0;-><init>()V

    iput-object p1, p0, LV/Z;->q:LW/e0;

    .line 26
    invoke-static {}, LW/B0;->a()Lz0/t0;

    move-result-object p1

    iput-object p1, p0, LV/Z;->r:Lz0/t0;

    .line 27
    invoke-static {}, LW/B0;->a()Lz0/t0;

    move-result-object p1

    iput-object p1, p0, LV/Z;->s:Lz0/t0;

    .line 28
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p2

    iput-object p2, p0, LV/Z;->t:Lz0/C0;

    .line 29
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p1

    iput-object p1, p0, LV/Z;->u:Lz0/C0;

    .line 30
    new-instance p1, LW/h0;

    invoke-direct {p1}, LW/h0;-><init>()V

    iput-object p1, p0, LV/Z;->v:LW/h0;

    return-void
.end method


# virtual methods
.method public final a(LK/O0;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK/O0;",
            "Loi/p<",
            "-",
            "LO/O0;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, LV/Z$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LV/Z$a;

    .line 7
    .line 8
    iget v1, v0, LV/Z$a;->e:I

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
    iput v1, v0, LV/Z$a;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LV/Z$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LV/Z$a;-><init>(LV/Z;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LV/Z$a;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LV/Z$a;->e:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    iget-object p2, v0, LV/Z$a;->b:Loi/p;

    .line 52
    .line 53
    iget-object p1, v0, LV/Z$a;->a:LK/O0;

    .line 54
    .line 55
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p3, p0, LV/Z;->e:Lz0/C0;

    .line 63
    .line 64
    invoke-virtual {p3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p3

    .line 68
    sget-object v2, LV/c0;->a:LV/H;

    .line 69
    .line 70
    if-ne p3, v2, :cond_4

    .line 71
    .line 72
    iput-object p1, v0, LV/Z$a;->a:LK/O0;

    .line 73
    .line 74
    iput-object p2, v0, LV/Z$a;->b:Loi/p;

    .line 75
    .line 76
    iput v4, v0, LV/Z$a;->e:I

    .line 77
    .line 78
    iget-object p3, p0, LV/Z;->l:LW/c;

    .line 79
    .line 80
    invoke-virtual {p3, v0}, LW/c;->e(Lgi/c;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p3

    .line 84
    if-ne p3, v1, :cond_4

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_4
    :goto_1
    const/4 p3, 0x0

    .line 88
    iput-object p3, v0, LV/Z$a;->a:LK/O0;

    .line 89
    .line 90
    iput-object p3, v0, LV/Z$a;->b:Loi/p;

    .line 91
    .line 92
    iput v3, v0, LV/Z$a;->e:I

    .line 93
    .line 94
    iget-object p0, p0, LV/Z;->h:LO/D;

    .line 95
    .line 96
    invoke-virtual {p0, p1, p2, v0}, LO/D;->a(LK/O0;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    if-ne p0, v1, :cond_5

    .line 101
    .line 102
    :goto_2
    return-object v1

    .line 103
    :cond_5
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 104
    .line 105
    return-object p0
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, LV/Z;->h:LO/D;

    .line 2
    .line 3
    invoke-virtual {p0}, LO/D;->b()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final c()Z
    .locals 0

    .line 1
    iget-object p0, p0, LV/Z;->u:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final d()Z
    .locals 0

    .line 1
    iget-object p0, p0, LV/Z;->t:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final e(F)F
    .locals 0

    .line 1
    iget-object p0, p0, LV/Z;->h:LO/D;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LO/D;->e(F)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final f(LV/H;ZZ)V
    .locals 10

    .line 1
    iget-object v0, p1, LV/H;->m:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, LV/Z;->o:LW/f0;

    .line 8
    .line 9
    iput v0, v1, LW/f0;->f:I

    .line 10
    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    iget-boolean v0, p0, LV/Z;->b:Z

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iput-object p1, p0, LV/Z;->c:LV/H;

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    const/4 v0, 0x1

    .line 21
    if-eqz p2, :cond_1

    .line 22
    .line 23
    iput-boolean v0, p0, LV/Z;->b:Z

    .line 24
    .line 25
    :cond_1
    iget v1, p0, LV/Z;->g:F

    .line 26
    .line 27
    iget v2, p1, LV/H;->d:F

    .line 28
    .line 29
    sub-float/2addr v1, v2

    .line 30
    iput v1, p0, LV/Z;->g:F

    .line 31
    .line 32
    iget-object v1, p0, LV/Z;->e:Lz0/C0;

    .line 33
    .line 34
    invoke-virtual {v1, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    iget-object v2, p1, LV/H;->a:LV/J;

    .line 39
    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    iget v3, v2, LV/J;->a:I

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    move v3, v1

    .line 46
    :goto_0
    iget v4, p1, LV/H;->b:I

    .line 47
    .line 48
    if-nez v3, :cond_4

    .line 49
    .line 50
    if-eqz v4, :cond_3

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    move v3, v1

    .line 54
    goto :goto_2

    .line 55
    :cond_4
    :goto_1
    move v3, v0

    .line 56
    :goto_2
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    iget-object v5, p0, LV/Z;->u:Lz0/C0;

    .line 61
    .line 62
    invoke-virtual {v5, v3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    iget-boolean v3, p1, LV/H;->c:Z

    .line 66
    .line 67
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    iget-object v5, p0, LV/Z;->t:Lz0/C0;

    .line 72
    .line 73
    invoke-virtual {v5, v3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    const/4 v3, 0x0

    .line 77
    iget-object v5, p0, LV/Z;->d:LV/N;

    .line 78
    .line 79
    if-eqz p3, :cond_6

    .line 80
    .line 81
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    int-to-float p3, v4

    .line 85
    cmpl-float p3, p3, v3

    .line 86
    .line 87
    if-ltz p3, :cond_5

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_5
    const-string p3, "scrollOffset should be non-negative"

    .line 91
    .line 92
    invoke-static {p3}, LR/d;->c(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    :goto_3
    iget-object p3, v5, LV/N;->b:Lz0/A0;

    .line 96
    .line 97
    invoke-virtual {p3, v4}, Lz0/q1;->f(I)V

    .line 98
    .line 99
    .line 100
    goto/16 :goto_b

    .line 101
    .line 102
    :cond_6
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    if-eqz v2, :cond_7

    .line 106
    .line 107
    iget-object p3, v2, LV/J;->b:[LV/I;

    .line 108
    .line 109
    invoke-static {p3}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p3

    .line 113
    check-cast p3, LV/I;

    .line 114
    .line 115
    if-eqz p3, :cond_7

    .line 116
    .line 117
    iget-object p3, p3, LV/I;->b:Ljava/lang/Object;

    .line 118
    .line 119
    goto :goto_4

    .line 120
    :cond_7
    const/4 p3, 0x0

    .line 121
    :goto_4
    iput-object p3, v5, LV/N;->d:Ljava/lang/Object;

    .line 122
    .line 123
    iget-boolean p3, v5, LV/N;->c:Z

    .line 124
    .line 125
    iget v6, p1, LV/H;->p:I

    .line 126
    .line 127
    if-nez p3, :cond_8

    .line 128
    .line 129
    if-lez v6, :cond_b

    .line 130
    .line 131
    :cond_8
    iput-boolean v0, v5, LV/N;->c:Z

    .line 132
    .line 133
    int-to-float p3, v4

    .line 134
    cmpl-float p3, p3, v3

    .line 135
    .line 136
    if-ltz p3, :cond_9

    .line 137
    .line 138
    goto :goto_5

    .line 139
    :cond_9
    new-instance p3, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    const-string v7, "scrollOffset should be non-negative ("

    .line 142
    .line 143
    invoke-direct {p3, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const/16 v7, 0x29

    .line 150
    .line 151
    invoke-virtual {p3, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p3

    .line 158
    invoke-static {p3}, LR/d;->c(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    :goto_5
    if-eqz v2, :cond_a

    .line 162
    .line 163
    iget-object p3, v2, LV/J;->b:[LV/I;

    .line 164
    .line 165
    invoke-static {p3}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object p3

    .line 169
    check-cast p3, LV/I;

    .line 170
    .line 171
    if-eqz p3, :cond_a

    .line 172
    .line 173
    iget p3, p3, LV/I;->a:I

    .line 174
    .line 175
    goto :goto_6

    .line 176
    :cond_a
    move p3, v1

    .line 177
    :goto_6
    invoke-virtual {v5, p3, v4}, LV/N;->a(II)V

    .line 178
    .line 179
    .line 180
    :cond_b
    iget-boolean p3, p0, LV/Z;->i:Z

    .line 181
    .line 182
    if-eqz p3, :cond_12

    .line 183
    .line 184
    iget-object p3, p0, LV/Z;->a:LV/a;

    .line 185
    .line 186
    iget v2, p3, LV/a;->a:I

    .line 187
    .line 188
    iget-boolean v4, p3, LV/a;->c:Z

    .line 189
    .line 190
    iget-object v5, p3, LV/a;->b:LB0/c;

    .line 191
    .line 192
    const/4 v7, -0x1

    .line 193
    if-eq v2, v7, :cond_d

    .line 194
    .line 195
    invoke-virtual {p1}, LV/H;->h()Ljava/util/List;

    .line 196
    .line 197
    .line 198
    move-result-object v8

    .line 199
    check-cast v8, Ljava/util/Collection;

    .line 200
    .line 201
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 202
    .line 203
    .line 204
    move-result v8

    .line 205
    if-nez v8, :cond_d

    .line 206
    .line 207
    invoke-static {p1, v4}, LV/a;->b(LV/E;Z)I

    .line 208
    .line 209
    .line 210
    move-result v4

    .line 211
    if-eq v2, v4, :cond_d

    .line 212
    .line 213
    iput v7, p3, LV/a;->a:I

    .line 214
    .line 215
    iget-object v2, v5, LB0/c;->a:[Ljava/lang/Object;

    .line 216
    .line 217
    iget v4, v5, LB0/c;->c:I

    .line 218
    .line 219
    move v8, v1

    .line 220
    :goto_7
    if-ge v8, v4, :cond_c

    .line 221
    .line 222
    aget-object v9, v2, v8

    .line 223
    .line 224
    check-cast v9, LW/f0$b;

    .line 225
    .line 226
    invoke-interface {v9}, LW/f0$b;->cancel()V

    .line 227
    .line 228
    .line 229
    add-int/lit8 v8, v8, 0x1

    .line 230
    .line 231
    goto :goto_7

    .line 232
    :cond_c
    invoke-virtual {v5}, LB0/c;->o()V

    .line 233
    .line 234
    .line 235
    :cond_d
    iget v2, p3, LV/a;->d:I

    .line 236
    .line 237
    if-eq v2, v7, :cond_11

    .line 238
    .line 239
    iget v4, p3, LV/a;->e:F

    .line 240
    .line 241
    cmpg-float v4, v4, v3

    .line 242
    .line 243
    if-nez v4, :cond_e

    .line 244
    .line 245
    goto :goto_a

    .line 246
    :cond_e
    if-eq v2, v6, :cond_11

    .line 247
    .line 248
    invoke-virtual {p1}, LV/H;->h()Ljava/util/List;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    check-cast v2, Ljava/util/Collection;

    .line 253
    .line 254
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 255
    .line 256
    .line 257
    move-result v2

    .line 258
    if-nez v2, :cond_11

    .line 259
    .line 260
    iget v2, p3, LV/a;->e:F

    .line 261
    .line 262
    cmpg-float v2, v2, v3

    .line 263
    .line 264
    if-gez v2, :cond_f

    .line 265
    .line 266
    move v2, v0

    .line 267
    goto :goto_8

    .line 268
    :cond_f
    move v2, v1

    .line 269
    :goto_8
    invoke-static {p1, v2}, LV/a;->b(LV/E;Z)I

    .line 270
    .line 271
    .line 272
    move-result v2

    .line 273
    iget v4, p3, LV/a;->e:F

    .line 274
    .line 275
    cmpg-float v3, v4, v3

    .line 276
    .line 277
    if-gez v3, :cond_10

    .line 278
    .line 279
    goto :goto_9

    .line 280
    :cond_10
    move v0, v1

    .line 281
    :goto_9
    invoke-static {p1, v0}, LV/a;->a(LV/E;Z)I

    .line 282
    .line 283
    .line 284
    move-result v0

    .line 285
    if-ltz v0, :cond_11

    .line 286
    .line 287
    if-ge v0, v6, :cond_11

    .line 288
    .line 289
    iget v0, p3, LV/a;->a:I

    .line 290
    .line 291
    if-eq v2, v0, :cond_11

    .line 292
    .line 293
    if-ltz v2, :cond_11

    .line 294
    .line 295
    iput v2, p3, LV/a;->a:I

    .line 296
    .line 297
    invoke-virtual {v5}, LB0/c;->o()V

    .line 298
    .line 299
    .line 300
    iget-object v0, p0, LV/Z;->p:LV/W;

    .line 301
    .line 302
    invoke-virtual {v0, v2}, LV/W;->a(I)Ljava/util/ArrayList;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    iget v1, v5, LB0/c;->c:I

    .line 307
    .line 308
    invoke-virtual {v5, v1, v0}, LB0/c;->g(ILjava/util/List;)V

    .line 309
    .line 310
    .line 311
    :cond_11
    :goto_a
    iput v6, p3, LV/a;->d:I

    .line 312
    .line 313
    :cond_12
    :goto_b
    if-eqz p2, :cond_13

    .line 314
    .line 315
    iget-object p2, p1, LV/H;->i:LO1/c;

    .line 316
    .line 317
    iget-object p3, p1, LV/H;->h:LNj/G;

    .line 318
    .line 319
    iget-object p0, p0, LV/Z;->v:LW/h0;

    .line 320
    .line 321
    iget p1, p1, LV/H;->f:F

    .line 322
    .line 323
    invoke-virtual {p0, p1, p2, p3}, LW/h0;->a(FLO1/c;LNj/G;)V

    .line 324
    .line 325
    .line 326
    :cond_13
    return-void
.end method

.method public final g()I
    .locals 0

    .line 1
    iget-object p0, p0, LV/Z;->d:LV/N;

    .line 2
    .line 3
    iget-object p0, p0, LV/N;->a:Lz0/A0;

    .line 4
    .line 5
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final h()I
    .locals 0

    .line 1
    iget-object p0, p0, LV/Z;->d:LV/N;

    .line 2
    .line 3
    iget-object p0, p0, LV/N;->b:Lz0/A0;

    .line 4
    .line 5
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final i()LV/E;
    .locals 0

    .line 1
    iget-object p0, p0, LV/Z;->e:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LV/E;

    .line 8
    .line 9
    return-object p0
.end method

.method public final j(IIZ)V
    .locals 4

    .line 1
    iget-object v0, p0, LV/Z;->d:LV/N;

    .line 2
    .line 3
    iget-object v1, v0, LV/N;->a:Lz0/A0;

    .line 4
    .line 5
    invoke-virtual {v1}, Lz0/q1;->p()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-ne v1, p1, :cond_0

    .line 11
    .line 12
    iget-object v1, v0, LV/N;->b:Lz0/A0;

    .line 13
    .line 14
    invoke-virtual {v1}, Lz0/q1;->p()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eq v1, p2, :cond_1

    .line 19
    .line 20
    :cond_0
    iget-object v1, p0, LV/Z;->m:LW/A;

    .line 21
    .line 22
    invoke-virtual {v1}, LW/A;->e()V

    .line 23
    .line 24
    .line 25
    iput-object v2, v1, LW/A;->b:LW/N;

    .line 26
    .line 27
    const/4 v3, -0x1

    .line 28
    iput v3, v1, LW/A;->c:I

    .line 29
    .line 30
    :cond_1
    invoke-virtual {v0, p1, p2}, LV/N;->a(II)V

    .line 31
    .line 32
    .line 33
    iput-object v2, v0, LV/N;->d:Ljava/lang/Object;

    .line 34
    .line 35
    if-eqz p3, :cond_3

    .line 36
    .line 37
    iget-object p0, p0, LV/Z;->j:Lo1/E;

    .line 38
    .line 39
    if-eqz p0, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0}, Lo1/E;->f()V

    .line 42
    .line 43
    .line 44
    :cond_2
    return-void

    .line 45
    :cond_3
    iget-object p0, p0, LV/Z;->s:Lz0/t0;

    .line 46
    .line 47
    invoke-static {p0}, LW/B0;->b(Lz0/t0;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method
