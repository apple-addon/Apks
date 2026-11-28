.class public final LWb/A;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final synthetic n:I


# instance fields
.field public final a:LWb/b;

.field public final b:Lz0/A0;

.field public final c:Lz0/A0;

.field public final d:Lz0/z0;

.field public final e:Lz0/z0;

.field public final f:Lz0/M;

.field public final g:Lz0/M;

.field public final h:Lz0/M;

.field public final i:Lz0/M;

.field public final j:Lz0/M;

.field public final k:Lz0/C0;

.field public final l:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field

.field public m:LNj/J0;


# direct methods
.method public constructor <init>(IILWb/b;)V
    .locals 1

    .line 1
    const-string v0, "config"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p3, p0, LWb/A;->a:LWb/b;

    .line 10
    .line 11
    new-instance p3, Lz0/A0;

    .line 12
    .line 13
    invoke-direct {p3, p1}, Lz0/A0;-><init>(I)V

    .line 14
    .line 15
    .line 16
    iput-object p3, p0, LWb/A;->b:Lz0/A0;

    .line 17
    .line 18
    new-instance p1, Lz0/A0;

    .line 19
    .line 20
    invoke-direct {p1, p2}, Lz0/A0;-><init>(I)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LWb/A;->c:Lz0/A0;

    .line 24
    .line 25
    new-instance p1, Lz0/z0;

    .line 26
    .line 27
    const/4 p2, 0x0

    .line 28
    invoke-direct {p1, p2}, Lz0/z0;-><init>(F)V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, LWb/A;->d:Lz0/z0;

    .line 32
    .line 33
    new-instance p1, Lz0/z0;

    .line 34
    .line 35
    invoke-direct {p1, p2}, Lz0/z0;-><init>(F)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, LWb/A;->e:Lz0/z0;

    .line 39
    .line 40
    new-instance p1, LCk/F;

    .line 41
    .line 42
    const/4 p3, 0x2

    .line 43
    invoke-direct {p1, p0, p3}, LCk/F;-><init>(Ljava/lang/Object;I)V

    .line 44
    .line 45
    .line 46
    invoke-static {p1}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iput-object p1, p0, LWb/A;->f:Lz0/M;

    .line 51
    .line 52
    new-instance p1, LCk/G;

    .line 53
    .line 54
    invoke-direct {p1, p0, p3}, LCk/G;-><init>(Ljava/lang/Object;I)V

    .line 55
    .line 56
    .line 57
    invoke-static {p1}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iput-object p1, p0, LWb/A;->g:Lz0/M;

    .line 62
    .line 63
    new-instance p1, LE5/a;

    .line 64
    .line 65
    const/4 p3, 0x3

    .line 66
    invoke-direct {p1, p0, p3}, LE5/a;-><init>(Ljava/lang/Object;I)V

    .line 67
    .line 68
    .line 69
    invoke-static {p1}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iput-object p1, p0, LWb/A;->h:Lz0/M;

    .line 74
    .line 75
    new-instance p1, LSa/o;

    .line 76
    .line 77
    const/4 p3, 0x2

    .line 78
    invoke-direct {p1, p0, p3}, LSa/o;-><init>(Ljava/lang/Object;I)V

    .line 79
    .line 80
    .line 81
    invoke-static {p1}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    iput-object p1, p0, LWb/A;->i:Lz0/M;

    .line 86
    .line 87
    new-instance p1, LSa/p;

    .line 88
    .line 89
    const/4 p3, 0x1

    .line 90
    invoke-direct {p1, p0, p3}, LSa/p;-><init>(Ljava/lang/Object;I)V

    .line 91
    .line 92
    .line 93
    invoke-static {p1}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    iput-object p1, p0, LWb/A;->j:Lz0/M;

    .line 98
    .line 99
    const/4 p1, 0x0

    .line 100
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    iput-object p1, p0, LWb/A;->k:Lz0/C0;

    .line 105
    .line 106
    invoke-static {p2}, LI/e;->a(F)LI/c;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    iput-object p1, p0, LWb/A;->l:LI/c;

    .line 111
    .line 112
    return-void
.end method


# virtual methods
.method public final a(LWb/C;)I
    .locals 1

    .line 1
    sget-object v0, LWb/C;->Start:LWb/C;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, LWb/A;->b:Lz0/A0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    iget-object p0, p0, LWb/A;->c:Lz0/A0;

    .line 13
    .line 14
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public final b(F)V
    .locals 8

    .line 1
    iget-object v0, p0, LWb/A;->m:LNj/J0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, v1}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iput-object v1, p0, LWb/A;->m:LNj/J0;

    .line 10
    .line 11
    iget-object v0, p0, LWb/A;->k:Lz0/C0;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LWb/A;->d:Lz0/z0;

    .line 17
    .line 18
    invoke-virtual {v0}, Lz0/p1;->a()F

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x0

    .line 23
    cmpg-float v1, v1, v2

    .line 24
    .line 25
    if-gtz v1, :cond_1

    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    sget-object v1, LWb/C;->End:LWb/C;

    .line 29
    .line 30
    const-string v3, "side"

    .line 31
    .line 32
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v1}, LWb/A;->a(LWb/C;)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-lez v1, :cond_2

    .line 40
    .line 41
    invoke-virtual {v0}, Lz0/p1;->a()F

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    neg-float v1, v1

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    move v1, v2

    .line 48
    :goto_0
    sget-object v4, LWb/C;->Start:LWb/C;

    .line 49
    .line 50
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v4}, LWb/A;->a(LWb/C;)I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-lez v3, :cond_3

    .line 58
    .line 59
    invoke-virtual {v0}, Lz0/p1;->a()F

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    goto :goto_1

    .line 64
    :cond_3
    move v0, v2

    .line 65
    :goto_1
    sget-object v3, LWb/C;->Companion:LWb/C$a;

    .line 66
    .line 67
    iget-object v4, p0, LWb/A;->e:Lz0/z0;

    .line 68
    .line 69
    invoke-virtual {v4}, Lz0/p1;->a()F

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    invoke-static {v5}, LWb/C$a;->a(F)LWb/C;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    if-eqz v3, :cond_4

    .line 81
    .line 82
    invoke-virtual {p0, v3}, LWb/A;->a(LWb/C;)I

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    int-to-float v3, v3

    .line 87
    invoke-virtual {p0}, LWb/A;->e()F

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    mul-float/2addr v5, v3

    .line 92
    goto :goto_2

    .line 93
    :cond_4
    move v5, v2

    .line 94
    :goto_2
    invoke-virtual {p0}, LWb/A;->d()F

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    invoke-virtual {p0}, LWb/A;->e()F

    .line 99
    .line 100
    .line 101
    move-result v6

    .line 102
    cmpl-float v3, v3, v6

    .line 103
    .line 104
    const/4 v6, 0x1

    .line 105
    const/4 v7, 0x0

    .line 106
    if-ltz v3, :cond_5

    .line 107
    .line 108
    invoke-virtual {p0}, LWb/A;->d()F

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    cmpg-float v3, v3, v5

    .line 113
    .line 114
    if-gez v3, :cond_5

    .line 115
    .line 116
    move v3, v6

    .line 117
    goto :goto_3

    .line 118
    :cond_5
    move v3, v7

    .line 119
    :goto_3
    cmpl-float v5, p1, v2

    .line 120
    .line 121
    if-lez v5, :cond_6

    .line 122
    .line 123
    invoke-virtual {v4}, Lz0/p1;->a()F

    .line 124
    .line 125
    .line 126
    move-result v5

    .line 127
    cmpl-float v5, v5, v2

    .line 128
    .line 129
    if-gez v5, :cond_8

    .line 130
    .line 131
    :cond_6
    cmpg-float v5, p1, v2

    .line 132
    .line 133
    if-gez v5, :cond_7

    .line 134
    .line 135
    invoke-virtual {v4}, Lz0/p1;->a()F

    .line 136
    .line 137
    .line 138
    move-result v5

    .line 139
    cmpg-float v2, v5, v2

    .line 140
    .line 141
    if-gtz v2, :cond_7

    .line 142
    .line 143
    goto :goto_4

    .line 144
    :cond_7
    move v6, v7

    .line 145
    :cond_8
    :goto_4
    if-eqz v3, :cond_9

    .line 146
    .line 147
    if-eqz v6, :cond_9

    .line 148
    .line 149
    iget-object p0, p0, LWb/A;->a:LWb/b;

    .line 150
    .line 151
    iget p0, p0, LWb/b;->i:F

    .line 152
    .line 153
    mul-float/2addr p1, p0

    .line 154
    :cond_9
    invoke-virtual {v4}, Lz0/p1;->a()F

    .line 155
    .line 156
    .line 157
    move-result p0

    .line 158
    add-float/2addr p0, p1

    .line 159
    invoke-static {p0, v1, v0}, Lui/j;->g(FFF)F

    .line 160
    .line 161
    .line 162
    move-result p0

    .line 163
    invoke-virtual {v4, p0}, Lz0/p1;->o(F)V

    .line 164
    .line 165
    .line 166
    return-void
.end method

.method public final c(LWb/C;)F
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, LWb/A;->a(LWb/C;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    invoke-virtual {p0}, LWb/A;->e()F

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    mul-float/2addr v1, v0

    .line 11
    invoke-virtual {p0, p1}, LWb/A;->a(LWb/C;)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    int-to-float p1, p1

    .line 16
    invoke-virtual {p0}, LWb/A;->e()F

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    mul-float/2addr v0, p1

    .line 21
    iget-object p1, p0, LWb/A;->d:Lz0/z0;

    .line 22
    .line 23
    invoke-virtual {p1}, Lz0/p1;->a()F

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    sub-float/2addr p1, v0

    .line 28
    iget-object v2, p0, LWb/A;->a:LWb/b;

    .line 29
    .line 30
    iget v2, v2, LWb/b;->c:F

    .line 31
    .line 32
    mul-float/2addr p1, v2

    .line 33
    add-float/2addr p1, v0

    .line 34
    cmpg-float v0, p1, v1

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    const/high16 v3, 0x3f800000    # 1.0f

    .line 38
    .line 39
    if-gtz v0, :cond_1

    .line 40
    .line 41
    invoke-virtual {p0}, LWb/A;->d()F

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    cmpl-float p0, p0, v1

    .line 46
    .line 47
    if-lez p0, :cond_0

    .line 48
    .line 49
    return v3

    .line 50
    :cond_0
    return v2

    .line 51
    :cond_1
    invoke-virtual {p0}, LWb/A;->d()F

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    sub-float/2addr p0, v1

    .line 56
    sub-float/2addr p1, v1

    .line 57
    div-float/2addr p0, p1

    .line 58
    invoke-static {p0, v2, v3}, Lui/j;->g(FFF)F

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    return p0
.end method

.method public final d()F
    .locals 0

    .line 1
    iget-object p0, p0, LWb/A;->f:Lz0/M;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final e()F
    .locals 2

    .line 1
    iget-object v0, p0, LWb/A;->d:Lz0/z0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/p1;->a()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object p0, p0, LWb/A;->a:LWb/b;

    .line 8
    .line 9
    iget p0, p0, LWb/b;->b:F

    .line 10
    .line 11
    mul-float/2addr v0, p0

    .line 12
    const/4 p0, 0x0

    .line 13
    cmpg-float v1, v0, p0

    .line 14
    .line 15
    if-gez v1, :cond_0

    .line 16
    .line 17
    return p0

    .line 18
    :cond_0
    return v0
.end method

.method public final f(LWb/C;I)I
    .locals 1

    .line 1
    sget-object v0, LWb/C;->Start:LWb/C;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return p2

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, LWb/A;->a(LWb/C;)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    add-int/lit8 p0, p0, -0x1

    .line 11
    .line 12
    sub-int/2addr p0, p2

    .line 13
    return p0
.end method

.method public final g(FLgi/c;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    instance-of v2, v1, LWb/z;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, LWb/z;

    .line 11
    .line 12
    iget v3, v2, LWb/z;->e:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, LWb/z;->e:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, LWb/z;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, LWb/z;-><init>(LWb/A;Lgi/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, LWb/z;->c:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, LWb/z;->e:I

    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    if-eqz v4, :cond_2

    .line 37
    .line 38
    if-ne v4, v5, :cond_1

    .line 39
    .line 40
    iget v0, v2, LWb/z;->b:F

    .line 41
    .line 42
    iget-object v2, v2, LWb/z;->a:LWb/A;

    .line 43
    .line 44
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    move v9, v0

    .line 48
    move-object v0, v2

    .line 49
    goto/16 :goto_7

    .line 50
    .line 51
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw v0

    .line 59
    :cond_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object v1, v0, LWb/A;->e:Lz0/z0;

    .line 63
    .line 64
    invoke-virtual {v1}, Lz0/p1;->a()F

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    sget-object v6, LWb/C;->Companion:LWb/C$a;

    .line 69
    .line 70
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    invoke-static {v4}, LWb/C$a;->a(F)LWb/C;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    iget-object v7, v0, LWb/A;->a:LWb/b;

    .line 78
    .line 79
    iget-object v8, v0, LWb/A;->d:Lz0/z0;

    .line 80
    .line 81
    const/4 v9, 0x0

    .line 82
    if-nez v6, :cond_3

    .line 83
    .line 84
    goto/16 :goto_5

    .line 85
    .line 86
    :cond_3
    invoke-static {v4}, Ljava/lang/Math;->signum(F)F

    .line 87
    .line 88
    .line 89
    move-result v10

    .line 90
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    invoke-static/range {p1 .. p1}, Ljava/lang/Math;->abs(F)F

    .line 95
    .line 96
    .line 97
    move-result v11

    .line 98
    iget-object v12, v7, LWb/b;->a:LWb/x;

    .line 99
    .line 100
    sget-object v13, LWb/x;->RevealOnly:LWb/x;

    .line 101
    .line 102
    const/4 v14, 0x0

    .line 103
    if-eq v12, v13, :cond_7

    .line 104
    .line 105
    invoke-virtual {v0, v6}, LWb/A;->a(LWb/C;)I

    .line 106
    .line 107
    .line 108
    move-result v12

    .line 109
    int-to-float v12, v12

    .line 110
    invoke-virtual {v0}, LWb/A;->e()F

    .line 111
    .line 112
    .line 113
    move-result v13

    .line 114
    mul-float/2addr v13, v12

    .line 115
    invoke-virtual {v8}, Lz0/p1;->a()F

    .line 116
    .line 117
    .line 118
    move-result v12

    .line 119
    sub-float/2addr v12, v13

    .line 120
    iget v15, v7, LWb/b;->c:F

    .line 121
    .line 122
    mul-float/2addr v12, v15

    .line 123
    add-float/2addr v12, v13

    .line 124
    cmpl-float v12, v4, v12

    .line 125
    .line 126
    if-ltz v12, :cond_4

    .line 127
    .line 128
    move v12, v5

    .line 129
    goto :goto_1

    .line 130
    :cond_4
    move v12, v14

    .line 131
    :goto_1
    iget v13, v7, LWb/b;->d:F

    .line 132
    .line 133
    cmpl-float v15, v13, v9

    .line 134
    .line 135
    if-lez v15, :cond_5

    .line 136
    .line 137
    invoke-virtual {v0, v6}, LWb/A;->a(LWb/C;)I

    .line 138
    .line 139
    .line 140
    move-result v15

    .line 141
    int-to-float v15, v15

    .line 142
    invoke-virtual {v0}, LWb/A;->e()F

    .line 143
    .line 144
    .line 145
    move-result v16

    .line 146
    mul-float v16, v16, v15

    .line 147
    .line 148
    iget v15, v7, LWb/b;->e:F

    .line 149
    .line 150
    mul-float v16, v16, v15

    .line 151
    .line 152
    cmpl-float v15, v4, v16

    .line 153
    .line 154
    if-lez v15, :cond_5

    .line 155
    .line 156
    invoke-virtual {v8}, Lz0/p1;->a()F

    .line 157
    .line 158
    .line 159
    move-result v15

    .line 160
    mul-float/2addr v15, v13

    .line 161
    cmpl-float v13, v11, v15

    .line 162
    .line 163
    if-lez v13, :cond_5

    .line 164
    .line 165
    invoke-static/range {p1 .. p1}, Ljava/lang/Math;->signum(F)F

    .line 166
    .line 167
    .line 168
    move-result v13

    .line 169
    cmpg-float v13, v13, v10

    .line 170
    .line 171
    if-nez v13, :cond_5

    .line 172
    .line 173
    move v13, v5

    .line 174
    goto :goto_2

    .line 175
    :cond_5
    move v13, v14

    .line 176
    :goto_2
    if-nez v12, :cond_6

    .line 177
    .line 178
    if-eqz v13, :cond_7

    .line 179
    .line 180
    :cond_6
    invoke-virtual {v8}, Lz0/p1;->a()F

    .line 181
    .line 182
    .line 183
    move-result v4

    .line 184
    :goto_3
    mul-float/2addr v4, v10

    .line 185
    move v9, v4

    .line 186
    goto :goto_5

    .line 187
    :cond_7
    sget-object v12, LWb/x;->FullSwipeOnly:LWb/x;

    .line 188
    .line 189
    iget-object v13, v7, LWb/b;->a:LWb/x;

    .line 190
    .line 191
    if-ne v13, v12, :cond_8

    .line 192
    .line 193
    goto :goto_5

    .line 194
    :cond_8
    invoke-virtual {v0}, LWb/A;->e()F

    .line 195
    .line 196
    .line 197
    move-result v12

    .line 198
    cmpg-float v13, v12, v9

    .line 199
    .line 200
    if-gtz v13, :cond_9

    .line 201
    .line 202
    goto :goto_5

    .line 203
    :cond_9
    invoke-virtual {v0, v6}, LWb/A;->a(LWb/C;)I

    .line 204
    .line 205
    .line 206
    move-result v6

    .line 207
    iget v9, v7, LWb/b;->h:F

    .line 208
    .line 209
    mul-float/2addr v9, v12

    .line 210
    cmpl-float v9, v11, v9

    .line 211
    .line 212
    if-lez v9, :cond_a

    .line 213
    .line 214
    invoke-static/range {p1 .. p1}, Ljava/lang/Math;->signum(F)F

    .line 215
    .line 216
    .line 217
    move-result v9

    .line 218
    mul-float/2addr v9, v10

    .line 219
    float-to-int v9, v9

    .line 220
    goto :goto_4

    .line 221
    :cond_a
    move v9, v14

    .line 222
    :goto_4
    div-float/2addr v4, v12

    .line 223
    const/high16 v11, 0x3f800000    # 1.0f

    .line 224
    .line 225
    iget v13, v7, LWb/b;->f:F

    .line 226
    .line 227
    sub-float/2addr v11, v13

    .line 228
    add-float/2addr v11, v4

    .line 229
    float-to-int v4, v11

    .line 230
    add-int/2addr v4, v9

    .line 231
    invoke-static {v4, v14, v6}, Lui/j;->h(III)I

    .line 232
    .line 233
    .line 234
    move-result v4

    .line 235
    int-to-float v4, v4

    .line 236
    mul-float/2addr v4, v12

    .line 237
    goto :goto_3

    .line 238
    :goto_5
    invoke-virtual {v1}, Lz0/p1;->a()F

    .line 239
    .line 240
    .line 241
    invoke-virtual {v0}, LWb/A;->e()F

    .line 242
    .line 243
    .line 244
    invoke-virtual {v8}, Lz0/p1;->a()F

    .line 245
    .line 246
    .line 247
    iput-object v0, v2, LWb/z;->a:LWb/A;

    .line 248
    .line 249
    iput v9, v2, LWb/z;->b:F

    .line 250
    .line 251
    iput v5, v2, LWb/z;->e:I

    .line 252
    .line 253
    iget v1, v7, LWb/b;->j:F

    .line 254
    .line 255
    new-instance v4, LWb/y;

    .line 256
    .line 257
    const/4 v5, 0x0

    .line 258
    invoke-direct {v4, v0, v9, v1, v5}, LWb/y;-><init>(LWb/A;FFLkotlin/coroutines/Continuation;)V

    .line 259
    .line 260
    .line 261
    invoke-static {v4, v2}, LNj/H;->e(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    if-ne v1, v3, :cond_b

    .line 266
    .line 267
    goto :goto_6

    .line 268
    :cond_b
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 269
    .line 270
    :goto_6
    if-ne v1, v3, :cond_c

    .line 271
    .line 272
    return-object v3

    .line 273
    :cond_c
    :goto_7
    iget-object v1, v0, LWb/A;->a:LWb/b;

    .line 274
    .line 275
    iget-object v1, v1, LWb/b;->a:LWb/x;

    .line 276
    .line 277
    sget-object v2, LWb/x;->RevealOnly:LWb/x;

    .line 278
    .line 279
    if-eq v1, v2, :cond_d

    .line 280
    .line 281
    invoke-static {v9}, Ljava/lang/Math;->abs(F)F

    .line 282
    .line 283
    .line 284
    move-result v1

    .line 285
    iget-object v2, v0, LWb/A;->d:Lz0/z0;

    .line 286
    .line 287
    invoke-virtual {v2}, Lz0/p1;->a()F

    .line 288
    .line 289
    .line 290
    move-result v2

    .line 291
    cmpl-float v1, v1, v2

    .line 292
    .line 293
    if-ltz v1, :cond_d

    .line 294
    .line 295
    sget-object v1, LWb/C;->Companion:LWb/C$a;

    .line 296
    .line 297
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 298
    .line 299
    .line 300
    invoke-static {v9}, LWb/C$a;->a(F)LWb/C;

    .line 301
    .line 302
    .line 303
    move-result-object v1

    .line 304
    iget-object v0, v0, LWb/A;->k:Lz0/C0;

    .line 305
    .line 306
    invoke-virtual {v0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 307
    .line 308
    .line 309
    :cond_d
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 310
    .line 311
    return-object v0
.end method

.method public final h(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LWb/A;->a:LWb/b;

    .line 2
    .line 3
    iget v0, v0, LWb/b;->k:F

    .line 4
    .line 5
    new-instance v1, LWb/y;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-direct {v1, p0, v3, v0, v2}, LWb/y;-><init>(LWb/A;FFLkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v1, p1}, LNj/H;->e(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 17
    .line 18
    if-ne p0, p1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    :goto_0
    if-ne p0, p1, :cond_1

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method
