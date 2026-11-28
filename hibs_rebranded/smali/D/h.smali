.class public LD/h;
.super LD/e;
.source "SourceFile"


# static fields
.field public static final m1:I = 0x0

.field public static final n1:I = 0x1

.field public static final o1:I = 0x0

.field public static final p1:I = 0x1

.field public static final q1:I = 0x2

.field public static final r1:I = -0x1


# instance fields
.field public g1:F

.field public h1:I

.field public i1:I

.field public j1:LD/d;

.field public k1:I

.field public l1:I


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, LD/e;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, -0x40800000    # -1.0f

    .line 5
    .line 6
    iput v0, p0, LD/h;->g1:F

    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    iput v0, p0, LD/h;->h1:I

    .line 10
    .line 11
    iput v0, p0, LD/h;->i1:I

    .line 12
    .line 13
    iget-object v0, p0, LD/e;->E:LD/d;

    .line 14
    .line 15
    iput-object v0, p0, LD/h;->j1:LD/d;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput v0, p0, LD/h;->k1:I

    .line 19
    .line 20
    iput v0, p0, LD/h;->l1:I

    .line 21
    .line 22
    iget-object v1, p0, LD/e;->M:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, LD/e;->M:Ljava/util/ArrayList;

    .line 28
    .line 29
    iget-object v2, p0, LD/h;->j1:LD/d;

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, LD/e;->L:[LD/d;

    .line 35
    .line 36
    array-length v1, v1

    .line 37
    :goto_0
    if-ge v0, v1, :cond_0

    .line 38
    .line 39
    iget-object v2, p0, LD/e;->L:[LD/d;

    .line 40
    .line 41
    iget-object v3, p0, LD/h;->j1:LD/d;

    .line 42
    .line 43
    aput-object v3, v2, v0

    .line 44
    .line 45
    add-int/lit8 v0, v0, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    return-void
.end method


# virtual methods
.method public A1()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LD/e;->f0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, LD/h;->k1:I

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LD/e;->g0()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    :cond_0
    invoke-virtual {p0, v0}, LD/h;->E1(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public B1()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LD/e;->P()LD/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LD/e;->e0()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, LD/e;->f0()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    sub-int/2addr v0, v1

    .line 14
    iget v1, p0, LD/h;->k1:I

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, LD/e;->P()LD/e;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, LD/e;->A()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-virtual {p0}, LD/e;->g0()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    sub-int/2addr v0, v1

    .line 31
    :cond_0
    invoke-virtual {p0, v0}, LD/h;->F1(I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public C1()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LD/e;->f0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    invoke-virtual {p0}, LD/e;->P()LD/e;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, LD/e;->e0()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    int-to-float v1, v1

    .line 15
    div-float/2addr v0, v1

    .line 16
    iget v1, p0, LD/h;->k1:I

    .line 17
    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, LD/e;->g0()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    int-to-float v0, v0

    .line 25
    invoke-virtual {p0}, LD/e;->P()LD/e;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, LD/e;->A()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    int-to-float v1, v1

    .line 34
    div-float/2addr v0, v1

    .line 35
    :cond_0
    invoke-virtual {p0, v0}, LD/h;->G1(F)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public D1()Z
    .locals 2

    .line 1
    iget v0, p0, LD/h;->g1:F

    .line 2
    .line 3
    const/high16 v1, -0x40800000    # -1.0f

    .line 4
    .line 5
    cmpl-float v0, v0, v1

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, LD/h;->h1:I

    .line 10
    .line 11
    const/4 v1, -0x1

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    iget v0, p0, LD/h;->i1:I

    .line 15
    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    return v0
.end method

.method public E1(I)V
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    if-le p1, v0, :cond_0

    .line 3
    .line 4
    const/high16 v1, -0x40800000    # -1.0f

    .line 5
    .line 6
    iput v1, p0, LD/h;->g1:F

    .line 7
    .line 8
    iput p1, p0, LD/h;->h1:I

    .line 9
    .line 10
    iput v0, p0, LD/h;->i1:I

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public F1(I)V
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    if-le p1, v0, :cond_0

    .line 3
    .line 4
    const/high16 v1, -0x40800000    # -1.0f

    .line 5
    .line 6
    iput v1, p0, LD/h;->g1:F

    .line 7
    .line 8
    iput v0, p0, LD/h;->h1:I

    .line 9
    .line 10
    iput p1, p0, LD/h;->i1:I

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public G1(F)V
    .locals 1

    .line 1
    const/high16 v0, -0x40800000    # -1.0f

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, LD/h;->g1:F

    .line 8
    .line 9
    const/4 p1, -0x1

    .line 10
    iput p1, p0, LD/h;->h1:I

    .line 11
    .line 12
    iput p1, p0, LD/h;->i1:I

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public H1(I)V
    .locals 1

    .line 1
    int-to-float p1, p1

    .line 2
    const/high16 v0, 0x42c80000    # 100.0f

    .line 3
    .line 4
    div-float/2addr p1, v0

    .line 5
    invoke-virtual {p0, p1}, LD/h;->G1(F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public I1(I)V
    .locals 0

    .line 1
    iput p1, p0, LD/h;->l1:I

    .line 2
    .line 3
    return-void
.end method

.method public J1(I)V
    .locals 3

    .line 1
    iget v0, p0, LD/h;->k1:I

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, LD/h;->k1:I

    .line 7
    .line 8
    iget-object p1, p0, LD/e;->M:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 11
    .line 12
    .line 13
    iget p1, p0, LD/h;->k1:I

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-ne p1, v0, :cond_1

    .line 17
    .line 18
    iget-object p1, p0, LD/e;->D:LD/d;

    .line 19
    .line 20
    iput-object p1, p0, LD/h;->j1:LD/d;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    iget-object p1, p0, LD/e;->E:LD/d;

    .line 24
    .line 25
    iput-object p1, p0, LD/h;->j1:LD/d;

    .line 26
    .line 27
    :goto_0
    iget-object p1, p0, LD/e;->M:Ljava/util/ArrayList;

    .line 28
    .line 29
    iget-object v0, p0, LD/h;->j1:LD/d;

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, LD/e;->L:[LD/d;

    .line 35
    .line 36
    array-length p1, p1

    .line 37
    const/4 v0, 0x0

    .line 38
    :goto_1
    if-ge v0, p1, :cond_2

    .line 39
    .line 40
    iget-object v1, p0, LD/e;->L:[LD/d;

    .line 41
    .line 42
    iget-object v2, p0, LD/h;->j1:LD/d;

    .line 43
    .line 44
    aput-object v2, v1, v0

    .line 45
    .line 46
    add-int/lit8 v0, v0, 0x1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    return-void
.end method

.method public X()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "Guideline"

    .line 2
    .line 3
    return-object v0
.end method

.method public f(LA/e;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, LD/e;->P()LD/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LD/f;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    sget-object v1, LD/d$b;->b:LD/d$b;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, LD/e;->o(LD/d$b;)LD/d;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    sget-object v2, LD/d$b;->d:LD/d$b;

    .line 17
    .line 18
    invoke-virtual {v0, v2}, LD/e;->o(LD/d$b;)LD/d;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iget-object v3, p0, LD/e;->P:LD/e;

    .line 23
    .line 24
    const/4 v4, 0x1

    .line 25
    const/4 v5, 0x0

    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    iget-object v3, v3, LD/e;->O:[LD/e$b;

    .line 29
    .line 30
    aget-object v3, v3, v5

    .line 31
    .line 32
    sget-object v6, LD/e$b;->b:LD/e$b;

    .line 33
    .line 34
    if-ne v3, v6, :cond_1

    .line 35
    .line 36
    const/4 v3, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v3, 0x0

    .line 39
    :goto_0
    iget v6, p0, LD/h;->k1:I

    .line 40
    .line 41
    if-nez v6, :cond_3

    .line 42
    .line 43
    sget-object v1, LD/d$b;->c:LD/d$b;

    .line 44
    .line 45
    invoke-virtual {v0, v1}, LD/e;->o(LD/d$b;)LD/d;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    sget-object v2, LD/d$b;->e:LD/d$b;

    .line 50
    .line 51
    invoke-virtual {v0, v2}, LD/e;->o(LD/d$b;)LD/d;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    iget-object v0, p0, LD/e;->P:LD/e;

    .line 56
    .line 57
    if-eqz v0, :cond_2

    .line 58
    .line 59
    iget-object v0, v0, LD/e;->O:[LD/e$b;

    .line 60
    .line 61
    aget-object v0, v0, v4

    .line 62
    .line 63
    sget-object v3, LD/e$b;->b:LD/e$b;

    .line 64
    .line 65
    if-ne v0, v3, :cond_2

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    const/4 v4, 0x0

    .line 69
    :goto_1
    move v3, v4

    .line 70
    :cond_3
    iget v0, p0, LD/h;->h1:I

    .line 71
    .line 72
    const/16 v4, 0x8

    .line 73
    .line 74
    const/4 v6, -0x1

    .line 75
    const/4 v7, 0x5

    .line 76
    if-eq v0, v6, :cond_4

    .line 77
    .line 78
    iget-object v0, p0, LD/h;->j1:LD/d;

    .line 79
    .line 80
    invoke-virtual {p1, v0}, LA/e;->t(Ljava/lang/Object;)LA/i;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {p1, v1}, LA/e;->t(Ljava/lang/Object;)LA/i;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    iget v6, p0, LD/h;->h1:I

    .line 89
    .line 90
    invoke-virtual {p1, v0, v1, v6, v4}, LA/e;->e(LA/i;LA/i;II)LA/b;

    .line 91
    .line 92
    .line 93
    if-eqz v3, :cond_6

    .line 94
    .line 95
    invoke-virtual {p1, v2}, LA/e;->t(Ljava/lang/Object;)LA/i;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {p1, v1, v0, v5, v7}, LA/e;->i(LA/i;LA/i;II)V

    .line 100
    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_4
    iget v0, p0, LD/h;->i1:I

    .line 104
    .line 105
    if-eq v0, v6, :cond_5

    .line 106
    .line 107
    iget-object v0, p0, LD/h;->j1:LD/d;

    .line 108
    .line 109
    invoke-virtual {p1, v0}, LA/e;->t(Ljava/lang/Object;)LA/i;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {p1, v2}, LA/e;->t(Ljava/lang/Object;)LA/i;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    iget v6, p0, LD/h;->i1:I

    .line 118
    .line 119
    neg-int v6, v6

    .line 120
    invoke-virtual {p1, v0, v2, v6, v4}, LA/e;->e(LA/i;LA/i;II)LA/b;

    .line 121
    .line 122
    .line 123
    if-eqz v3, :cond_6

    .line 124
    .line 125
    invoke-virtual {p1, v1}, LA/e;->t(Ljava/lang/Object;)LA/i;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {p1, v0, v1, v5, v7}, LA/e;->i(LA/i;LA/i;II)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1, v2, v0, v5, v7}, LA/e;->i(LA/i;LA/i;II)V

    .line 133
    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_5
    iget v0, p0, LD/h;->g1:F

    .line 137
    .line 138
    const/high16 v1, -0x40800000    # -1.0f

    .line 139
    .line 140
    cmpl-float v0, v0, v1

    .line 141
    .line 142
    if-eqz v0, :cond_6

    .line 143
    .line 144
    iget-object v0, p0, LD/h;->j1:LD/d;

    .line 145
    .line 146
    invoke-virtual {p1, v0}, LA/e;->t(Ljava/lang/Object;)LA/i;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {p1, v2}, LA/e;->t(Ljava/lang/Object;)LA/i;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    iget v2, p0, LD/h;->g1:F

    .line 155
    .line 156
    invoke-static {p1, v0, v1, v2}, LA/e;->v(LA/e;LA/i;LA/i;F)LA/b;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-virtual {p1, v0}, LA/e;->d(LA/b;)V

    .line 161
    .line 162
    .line 163
    :cond_6
    :goto_2
    return-void
.end method

.method public g()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public m(LD/e;Ljava/util/HashMap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD/e;",
            "Ljava/util/HashMap<",
            "LD/e;",
            "LD/e;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, LD/e;->m(LD/e;Ljava/util/HashMap;)V

    .line 2
    .line 3
    .line 4
    check-cast p1, LD/h;

    .line 5
    .line 6
    iget p2, p1, LD/h;->g1:F

    .line 7
    .line 8
    iput p2, p0, LD/h;->g1:F

    .line 9
    .line 10
    iget p2, p1, LD/h;->h1:I

    .line 11
    .line 12
    iput p2, p0, LD/h;->h1:I

    .line 13
    .line 14
    iget p2, p1, LD/h;->i1:I

    .line 15
    .line 16
    iput p2, p0, LD/h;->i1:I

    .line 17
    .line 18
    iget p1, p1, LD/h;->k1:I

    .line 19
    .line 20
    invoke-virtual {p0, p1}, LD/h;->J1(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public o(LD/d$b;)LD/d;
    .locals 2

    .line 1
    sget-object v0, LD/h$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :pswitch_0
    const/4 p1, 0x0

    .line 14
    return-object p1

    .line 15
    :pswitch_1
    iget v0, p0, LD/h;->k1:I

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, LD/h;->j1:LD/d;

    .line 20
    .line 21
    return-object p1

    .line 22
    :pswitch_2
    iget v0, p0, LD/h;->k1:I

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    if-ne v0, v1, :cond_0

    .line 26
    .line 27
    iget-object p1, p0, LD/h;->j1:LD/d;

    .line 28
    .line 29
    return-object p1

    .line 30
    :cond_0
    :goto_0
    new-instance v0, Ljava/lang/AssertionError;

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-direct {v0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    throw v0

    .line 40
    nop

    .line 41
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public s1(LA/e;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, LD/e;->P()LD/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, LD/h;->j1:LD/d;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, LA/e;->N(Ljava/lang/Object;)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iget v0, p0, LD/h;->k1:I

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    const/4 v2, 0x0

    .line 18
    if-ne v0, v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0, p1}, LD/e;->o1(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v2}, LD/e;->p1(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, LD/e;->P()LD/e;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, LD/e;->A()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    invoke-virtual {p0, p1}, LD/e;->K0(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v2}, LD/e;->m1(I)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-virtual {p0, v2}, LD/e;->o1(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, p1}, LD/e;->p1(I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, LD/e;->P()LD/e;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, LD/e;->e0()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    invoke-virtual {p0, p1}, LD/e;->m1(I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v2}, LD/e;->K0(I)V

    .line 59
    .line 60
    .line 61
    :goto_0
    return-void
.end method

.method public t1()V
    .locals 3

    .line 1
    iget v0, p0, LD/h;->h1:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, LD/h;->C1()V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget v0, p0, LD/h;->g1:F

    .line 11
    .line 12
    const/high16 v2, -0x40800000    # -1.0f

    .line 13
    .line 14
    cmpl-float v0, v0, v2

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, LD/h;->B1()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget v0, p0, LD/h;->i1:I

    .line 23
    .line 24
    if-eq v0, v1, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0}, LD/h;->A1()V

    .line 27
    .line 28
    .line 29
    :cond_2
    :goto_0
    return-void
.end method

.method public u1()LD/d;
    .locals 1

    .line 1
    iget-object v0, p0, LD/h;->j1:LD/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public v1()I
    .locals 1

    .line 1
    iget v0, p0, LD/h;->k1:I

    .line 2
    .line 3
    return v0
.end method

.method public w1()I
    .locals 1

    .line 1
    iget v0, p0, LD/h;->h1:I

    .line 2
    .line 3
    return v0
.end method

.method public x1()I
    .locals 2

    .line 1
    iget v0, p0, LD/h;->g1:F

    .line 2
    .line 3
    const/high16 v1, -0x40800000    # -1.0f

    .line 4
    .line 5
    cmpl-float v0, v0, v1

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_0
    iget v0, p0, LD/h;->h1:I

    .line 12
    .line 13
    const/4 v1, -0x1

    .line 14
    if-eq v0, v1, :cond_1

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    return v0

    .line 18
    :cond_1
    iget v0, p0, LD/h;->i1:I

    .line 19
    .line 20
    if-eq v0, v1, :cond_2

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    return v0

    .line 24
    :cond_2
    return v1
.end method

.method public y1()I
    .locals 1

    .line 1
    iget v0, p0, LD/h;->i1:I

    .line 2
    .line 3
    return v0
.end method

.method public z1()F
    .locals 1

    .line 1
    iget v0, p0, LD/h;->g1:F

    .line 2
    .line 3
    return v0
.end method
