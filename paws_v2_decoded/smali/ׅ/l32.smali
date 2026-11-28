.class public final Lׅ/l32;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Lׅ/j32;

.field public final B:[I

.field public K:Landroid/view/animation/AccelerateDecelerateInterpolator;

.field public X:Z

.field public x:Lׅ/f32;

.field public y:Landroid/view/ViewGroup;

.field public А:Lׅ/x61;

.field public final В:Lcom/maxmpz/widget/list/PowerList;

.field public К:Landroid/view/animation/AccelerateDecelerateInterpolator;

.field public Х:Z

.field public у:Lׅ/x22;

.field public х:Z


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/list/PowerList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/l32;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 5
    .line 6
    const/4 p1, 0x2

    .line 7
    new-array p1, p1, [I

    .line 8
    .line 9
    iput-object p1, p0, Lׅ/l32;->B:[I

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final A(ZZZF)V
    .locals 7

    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v6, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move v1, p1

    .line 5
    move v2, p2

    .line 6
    move v4, p3

    .line 7
    move v5, p4

    .line 8
    invoke-virtual/range {v0 .. v6}, Lׅ/l32;->х(ZZZZFF)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final B(ZLׅ/f32;)Z
    .locals 11

    .line 1
    iget-boolean v0, p0, Lׅ/l32;->х:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lׅ/l32;->x()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v3, p0, Lׅ/l32;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 14
    .line 15
    iget-object v0, v3, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 16
    .line 17
    iget-object v2, v0, Lׅ/ej0;->B:Lׅ/rt;

    .line 18
    .line 19
    iget-object v4, v0, Lׅ/ej0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 20
    .line 21
    iget-object v5, v0, Lׅ/ej0;->А:Lׅ/rt;

    .line 22
    .line 23
    iget-object v6, v5, Lׅ/rt;->X:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v6, Lׅ/aj0;

    .line 26
    .line 27
    if-eqz v6, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object v6, v2, Lׅ/rt;->X:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v6, Lׅ/aj0;

    .line 33
    .line 34
    if-nez v6, :cond_2

    .line 35
    .line 36
    :goto_0
    return v1

    .line 37
    :cond_2
    const/4 v7, 0x0

    .line 38
    invoke-virtual {v0, v7}, Lׅ/ej0;->p(F)V

    .line 39
    .line 40
    .line 41
    iput v7, v0, Lׅ/ej0;->Х:F

    .line 42
    .line 43
    iget v7, v2, Lׅ/rt;->B:I

    .line 44
    .line 45
    const/4 v8, 0x1

    .line 46
    if-nez v7, :cond_3

    .line 47
    .line 48
    const/4 v9, 0x1

    .line 49
    goto :goto_1

    .line 50
    :cond_3
    const/4 v9, 0x0

    .line 51
    :goto_1
    const/4 v10, 0x0

    .line 52
    iput-object v10, v5, Lׅ/rt;->х:Ljava/lang/Object;

    .line 53
    .line 54
    iput-object v10, v5, Lׅ/rt;->Х:Ljava/lang/Object;

    .line 55
    .line 56
    iput v1, v5, Lׅ/rt;->А:I

    .line 57
    .line 58
    iput-object v10, v5, Lׅ/rt;->X:Ljava/lang/Object;

    .line 59
    .line 60
    iput-object v10, v5, Lׅ/rt;->x:Ljava/lang/Object;

    .line 61
    .line 62
    iput-boolean v1, v5, Lׅ/rt;->A:Z

    .line 63
    .line 64
    const/4 v1, 0x3

    .line 65
    invoke-virtual {v0, v1}, Lׅ/ej0;->о(I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v4}, Lcom/maxmpz/widget/list/PowerList;->o()V

    .line 69
    .line 70
    .line 71
    iget-object v1, v0, Lׅ/ej0;->A:Lׅ/d82;

    .line 72
    .line 73
    iget-object v1, v1, Lׅ/d82;->x:[Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v1, [Lׅ/s51;

    .line 76
    .line 77
    invoke-static {v1, v7, v9}, Lׅ/mr;->Р([Lׅ/s51;II)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v6}, Lׅ/aj0;->e()[Lׅ/s51;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-static {v1, v7, v9}, Lׅ/mr;->Р([Lׅ/s51;II)V

    .line 85
    .line 86
    .line 87
    iput-object v5, v0, Lׅ/ej0;->B:Lׅ/rt;

    .line 88
    .line 89
    iput-object v2, v0, Lׅ/ej0;->А:Lׅ/rt;

    .line 90
    .line 91
    iget v1, v0, Lׅ/ej0;->x:I

    .line 92
    .line 93
    invoke-virtual {v6, v1, v8}, Lׅ/aj0;->l(IZ)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v4, v6, v6, v7, p1}, Lcom/maxmpz/widget/list/PowerList;->i(Lׅ/aj0;Lׅ/aj0;IZ)V

    .line 97
    .line 98
    .line 99
    iput-object p2, p0, Lׅ/l32;->x:Lׅ/f32;

    .line 100
    .line 101
    invoke-virtual {v0}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    const/4 v6, 0x1

    .line 106
    const/4 v7, 0x1

    .line 107
    move-object v5, v4

    .line 108
    move-object v2, p2

    .line 109
    invoke-interface/range {v2 .. v7}, Lׅ/f32;->x(Lcom/maxmpz/widget/list/PowerList;Lׅ/aj0;Lׅ/aj0;ZZ)V

    .line 110
    .line 111
    .line 112
    iput-boolean v8, p0, Lׅ/l32;->X:Z

    .line 113
    .line 114
    iget-object p1, v3, Lcom/maxmpz/widget/list/PowerList;->y:Lׅ/x61;

    .line 115
    .line 116
    iput-object p1, p0, Lׅ/l32;->А:Lׅ/x61;

    .line 117
    .line 118
    iput-boolean v8, p0, Lׅ/l32;->х:Z

    .line 119
    .line 120
    return v8
.end method

.method public final X(Ljava/lang/Class;Lׅ/x22;Lׅ/k32;IIZZLׅ/f32;)Z
    .locals 6

    .line 1
    iget-boolean v0, p0, Lׅ/l32;->х:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lׅ/l32;->x()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto/16 :goto_5

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lׅ/l32;->у:Lׅ/x22;

    .line 15
    .line 16
    if-nez v0, :cond_b

    .line 17
    .line 18
    iget-boolean v0, p0, Lׅ/l32;->х:Z

    .line 19
    .line 20
    if-nez v0, :cond_b

    .line 21
    .line 22
    move-object v0, p2

    .line 23
    iget-object p2, p0, Lׅ/l32;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 24
    .line 25
    iget-object v2, p2, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 26
    .line 27
    iget v2, v2, Lׅ/ej0;->x:I

    .line 28
    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    goto/16 :goto_5

    .line 32
    .line 33
    :cond_1
    if-nez v0, :cond_3

    .line 34
    .line 35
    iget-object v2, p0, Lׅ/l32;->y:Landroid/view/ViewGroup;

    .line 36
    .line 37
    if-eqz v2, :cond_3

    .line 38
    .line 39
    invoke-interface {v2, p1}, Lׅ/i32;->t0(Ljava/lang/Class;)Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    if-nez v2, :cond_2

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    move-object p1, v2

    .line 47
    :cond_3
    :goto_0
    const/4 v2, 0x1

    .line 48
    if-nez p3, :cond_8

    .line 49
    .line 50
    const-class v3, Lׅ/w22;

    .line 51
    .line 52
    invoke-virtual {v3, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-eqz v3, :cond_8

    .line 57
    .line 58
    iget-object p3, p0, Lׅ/l32;->B:[I

    .line 59
    .line 60
    aput p4, p3, v1

    .line 61
    .line 62
    aput p5, p3, v2

    .line 63
    .line 64
    iget-object v3, p0, Lׅ/l32;->y:Landroid/view/ViewGroup;

    .line 65
    .line 66
    if-eqz v3, :cond_4

    .line 67
    .line 68
    invoke-interface {v3, p1, v0, p3}, Lׅ/i32;->c1(Ljava/lang/Class;Lׅ/x22;[I)Lׅ/k32;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    goto :goto_1

    .line 73
    :cond_4
    const/4 v3, 0x0

    .line 74
    :goto_1
    aget v4, p3, v1

    .line 75
    .line 76
    const/4 v5, -0x1

    .line 77
    if-eq v4, v5, :cond_5

    .line 78
    .line 79
    move p4, v4

    .line 80
    :cond_5
    aget p3, p3, v2

    .line 81
    .line 82
    if-eq p3, v5, :cond_6

    .line 83
    .line 84
    move p5, p3

    .line 85
    :cond_6
    if-nez v3, :cond_7

    .line 86
    .line 87
    goto :goto_5

    .line 88
    :cond_7
    move-object p3, v3

    .line 89
    :cond_8
    const-string v3, ""

    .line 90
    .line 91
    const-string v4, "TransitionManager"

    .line 92
    .line 93
    if-nez v0, :cond_9

    .line 94
    .line 95
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    check-cast p1, Lׅ/x22;

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :catch_0
    move-exception v0

    .line 106
    move-object p1, v0

    .line 107
    goto :goto_3

    .line 108
    :catch_1
    move-exception v0

    .line 109
    move-object p1, v0

    .line 110
    goto :goto_4

    .line 111
    :cond_9
    move-object p1, v0

    .line 112
    :goto_2
    invoke-interface/range {p1 .. p8}, Lׅ/x22;->B(Lcom/maxmpz/widget/list/PowerList;Lׅ/k32;IIZZLׅ/f32;)Z

    .line 113
    .line 114
    .line 115
    move-result p2

    .line 116
    if-eqz p2, :cond_b

    .line 117
    .line 118
    iget-object p2, p0, Lׅ/l32;->y:Landroid/view/ViewGroup;

    .line 119
    .line 120
    if-eqz p2, :cond_a

    .line 121
    .line 122
    invoke-interface {p2, p1, p6, p7}, Lׅ/i32;->F(Lׅ/x22;ZZ)V

    .line 123
    .line 124
    .line 125
    :cond_a
    iput-object p1, p0, Lׅ/l32;->у:Lׅ/x22;
    :try_end_0
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 126
    .line 127
    return v2

    .line 128
    :goto_3
    invoke-static {v4, v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 129
    .line 130
    .line 131
    goto :goto_5

    .line 132
    :goto_4
    invoke-static {v4, v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 133
    .line 134
    .line 135
    :cond_b
    :goto_5
    return v1
.end method

.method public final x()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/l32;->у:Lׅ/x22;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/maxmpz/widget/player/list/AASmallTransition;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/maxmpz/widget/player/list/AASmallTransition;

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/l32;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/player/list/AASmallTransition;->Х(Lcom/maxmpz/widget/list/PowerList;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public final А(ZZZZ)V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/l32;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/l32;->у:Lׅ/x22;

    .line 6
    .line 7
    iget-object v3, p0, Lׅ/l32;->x:Lׅ/f32;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    invoke-interface {v3, v0, p1}, Lׅ/f32;->P(Lcom/maxmpz/widget/list/PowerList;Z)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-boolean v3, p0, Lׅ/l32;->X:Z

    .line 15
    .line 16
    const/4 v4, 0x3

    .line 17
    if-nez v3, :cond_2

    .line 18
    .line 19
    iget v3, v1, Lׅ/ej0;->x:I

    .line 20
    .line 21
    if-ne v3, v4, :cond_1

    .line 22
    .line 23
    const/16 v3, 0x2b

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/16 v3, 0xb

    .line 27
    .line 28
    :goto_0
    invoke-virtual {v0, v3}, Lcom/maxmpz/widget/list/PowerList;->f0(I)V

    .line 29
    .line 30
    .line 31
    :cond_2
    const/4 v3, 0x1

    .line 32
    const/4 v5, 0x0

    .line 33
    if-eqz p1, :cond_7

    .line 34
    .line 35
    iget-object v6, p0, Lׅ/l32;->А:Lׅ/x61;

    .line 36
    .line 37
    iget v7, v1, Lׅ/ej0;->x:I

    .line 38
    .line 39
    if-nez v7, :cond_3

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_3
    iget-object v8, v1, Lׅ/ej0;->B:Lׅ/rt;

    .line 43
    .line 44
    iget-object v9, v1, Lׅ/ej0;->А:Lׅ/rt;

    .line 45
    .line 46
    iput-object v9, v1, Lׅ/ej0;->B:Lׅ/rt;

    .line 47
    .line 48
    iput-object v8, v1, Lׅ/ej0;->А:Lׅ/rt;

    .line 49
    .line 50
    iput-boolean v5, v8, Lׅ/rt;->A:Z

    .line 51
    .line 52
    iget-object v8, v9, Lׅ/rt;->х:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v8, Lׅ/d82;

    .line 55
    .line 56
    if-eqz v8, :cond_6

    .line 57
    .line 58
    iput-object v8, v1, Lׅ/ej0;->A:Lׅ/d82;

    .line 59
    .line 60
    invoke-static {v9}, Lׅ/yn1;->C(Lׅ/rt;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, v5, p2}, Lׅ/ej0;->Х(ZZ)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v5, p2, p3}, Lcom/maxmpz/widget/list/PowerList;->С(ZZZ)V

    .line 67
    .line 68
    .line 69
    if-nez v6, :cond_4

    .line 70
    .line 71
    sget-object v6, Lׅ/cb0;->B:Lׅ/cb0;

    .line 72
    .line 73
    :cond_4
    invoke-virtual {v0, v6}, Lcom/maxmpz/widget/list/PowerList;->a0(Lׅ/x61;)V

    .line 74
    .line 75
    .line 76
    if-eq v7, v4, :cond_5

    .line 77
    .line 78
    invoke-virtual {v1, v3, v5, p3}, Lׅ/ej0;->А(ZZZ)V

    .line 79
    .line 80
    .line 81
    :cond_5
    invoke-virtual {v0, v3}, Lcom/maxmpz/widget/list/PowerList;->J(Z)V

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_6
    new-instance p1, Lׅ/dj0;

    .line 86
    .line 87
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 88
    .line 89
    .line 90
    throw p1

    .line 91
    :cond_7
    iget p2, v1, Lׅ/ej0;->x:I

    .line 92
    .line 93
    if-nez p2, :cond_8

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_8
    const/4 p2, 0x0

    .line 97
    invoke-virtual {v1, p2}, Lׅ/ej0;->p(F)V

    .line 98
    .line 99
    .line 100
    iput p2, v1, Lׅ/ej0;->Х:F

    .line 101
    .line 102
    iget p2, v1, Lׅ/ej0;->x:I

    .line 103
    .line 104
    if-ne p2, v4, :cond_9

    .line 105
    .line 106
    iget-object p2, v1, Lׅ/ej0;->А:Lׅ/rt;

    .line 107
    .line 108
    invoke-static {p2}, Lׅ/yn1;->C(Lׅ/rt;)V

    .line 109
    .line 110
    .line 111
    :cond_9
    iget-object p2, v1, Lׅ/ej0;->B:Lׅ/rt;

    .line 112
    .line 113
    invoke-static {p2}, Lׅ/yn1;->C(Lׅ/rt;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v1, v3, v5}, Lׅ/ej0;->Х(ZZ)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0, v3, v5, p3}, Lcom/maxmpz/widget/list/PowerList;->С(ZZZ)V

    .line 120
    .line 121
    .line 122
    :goto_1
    const/4 p2, 0x0

    .line 123
    iput-object p2, p0, Lׅ/l32;->А:Lׅ/x61;

    .line 124
    .line 125
    iput-boolean v5, p0, Lׅ/l32;->х:Z

    .line 126
    .line 127
    iput-boolean v5, p0, Lׅ/l32;->Х:Z

    .line 128
    .line 129
    iput-object p2, p0, Lׅ/l32;->у:Lׅ/x22;

    .line 130
    .line 131
    iput-boolean v5, p0, Lׅ/l32;->X:Z

    .line 132
    .line 133
    iget-object v4, p0, Lׅ/l32;->x:Lׅ/f32;

    .line 134
    .line 135
    if-eqz v4, :cond_a

    .line 136
    .line 137
    iput-object p2, p0, Lׅ/l32;->x:Lׅ/f32;

    .line 138
    .line 139
    invoke-interface {v4, v0, p1}, Lׅ/f32;->g0(Lcom/maxmpz/widget/list/PowerList;Z)V

    .line 140
    .line 141
    .line 142
    :cond_a
    invoke-virtual {v1, v3, v3}, Lׅ/ej0;->р(ZZ)V

    .line 143
    .line 144
    .line 145
    if-eqz v2, :cond_b

    .line 146
    .line 147
    iget-object p2, p0, Lׅ/l32;->y:Landroid/view/ViewGroup;

    .line 148
    .line 149
    if-eqz p2, :cond_b

    .line 150
    .line 151
    invoke-interface {p2, v2, p1, p3, p4}, Lׅ/i32;->L0(Lׅ/x22;ZZZ)V

    .line 152
    .line 153
    .line 154
    :cond_b
    iget-object p1, v0, Lcom/maxmpz/widget/list/PowerList;->f:Lׅ/g31;

    .line 155
    .line 156
    if-eqz p1, :cond_c

    .line 157
    .line 158
    invoke-virtual {p1}, Lׅ/g31;->В()V

    .line 159
    .line 160
    .line 161
    :cond_c
    return-void
.end method

.method public final В(Lׅ/k32;ZZZLcom/maxmpz/widget/list/PowerListTransitionBase;)Z
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/k32;->A:Ljava/lang/Object;

    .line 6
    .line 7
    move-object v3, v2

    .line 8
    check-cast v3, Lׅ/aj0;

    .line 9
    .line 10
    iget-object v2, v1, Lׅ/k32;->X:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v2, Lׅ/a61;

    .line 13
    .line 14
    iget-object v1, v1, Lׅ/k32;->x:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, Lׅ/x61;

    .line 17
    .line 18
    iget-boolean v4, v0, Lׅ/l32;->х:Z

    .line 19
    .line 20
    const/4 v9, 0x0

    .line 21
    if-eqz v4, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Lׅ/l32;->x()Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-nez v4, :cond_0

    .line 28
    .line 29
    return v9

    .line 30
    :cond_0
    move-object/from16 v4, p5

    .line 31
    .line 32
    iput-object v4, v0, Lׅ/l32;->x:Lׅ/f32;

    .line 33
    .line 34
    iput-object v1, v0, Lׅ/l32;->А:Lׅ/x61;

    .line 35
    .line 36
    const/4 v1, 0x1

    .line 37
    iput-boolean v1, v0, Lׅ/l32;->х:Z

    .line 38
    .line 39
    move/from16 v4, p3

    .line 40
    .line 41
    iput-boolean v4, v0, Lׅ/l32;->Х:Z

    .line 42
    .line 43
    iget-object v10, v0, Lׅ/l32;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 44
    .line 45
    iget-object v11, v10, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 46
    .line 47
    invoke-virtual {v11}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 48
    .line 49
    .line 50
    move-result-object v12

    .line 51
    iget-object v4, v12, Lׅ/aj0;->B:Lׅ/p9;

    .line 52
    .line 53
    iget v4, v4, Lׅ/p9;->В:I

    .line 54
    .line 55
    if-nez v4, :cond_1

    .line 56
    .line 57
    const/4 v13, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const/4 v13, 0x0

    .line 60
    :goto_0
    iget-object v14, v11, Lׅ/ej0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 61
    .line 62
    iget-object v4, v11, Lׅ/ej0;->А:Lׅ/rt;

    .line 63
    .line 64
    iget-object v5, v4, Lׅ/rt;->X:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v5, Lׅ/aj0;

    .line 67
    .line 68
    iget-object v6, v11, Lׅ/ej0;->B:Lׅ/rt;

    .line 69
    .line 70
    iget-object v7, v6, Lׅ/rt;->X:Ljava/lang/Object;

    .line 71
    .line 72
    move-object v15, v7

    .line 73
    check-cast v15, Lׅ/aj0;

    .line 74
    .line 75
    if-nez v15, :cond_2

    .line 76
    .line 77
    const/4 v7, 0x0

    .line 78
    goto/16 :goto_4

    .line 79
    .line 80
    :cond_2
    iget-object v6, v6, Lׅ/rt;->Х:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v6, Lׅ/a61;

    .line 83
    .line 84
    if-eqz v5, :cond_3

    .line 85
    .line 86
    if-eq v5, v3, :cond_3

    .line 87
    .line 88
    if-eq v5, v15, :cond_3

    .line 89
    .line 90
    invoke-virtual {v11, v4, v9}, Lׅ/ej0;->A(Lׅ/rt;Z)V

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_3
    invoke-static {v4, v9}, Lׅ/yn1;->x(Lׅ/rt;Z)V

    .line 95
    .line 96
    .line 97
    :goto_1
    invoke-virtual {v11, v2}, Lׅ/ej0;->O(Lׅ/a61;)V

    .line 98
    .line 99
    .line 100
    iget-object v4, v11, Lׅ/ej0;->B:Lׅ/rt;

    .line 101
    .line 102
    invoke-static {v4, v9}, Lׅ/yn1;->x(Lׅ/rt;Z)V

    .line 103
    .line 104
    .line 105
    const/4 v4, 0x0

    .line 106
    invoke-virtual {v11, v4}, Lׅ/ej0;->p(F)V

    .line 107
    .line 108
    .line 109
    iput v4, v11, Lׅ/ej0;->Х:F

    .line 110
    .line 111
    invoke-virtual {v11, v9}, Lׅ/ej0;->о(I)V

    .line 112
    .line 113
    .line 114
    iget-object v4, v15, Lׅ/aj0;->B:Lׅ/p9;

    .line 115
    .line 116
    invoke-virtual {v4}, Lׅ/p9;->B()I

    .line 117
    .line 118
    .line 119
    move-result v5

    .line 120
    invoke-virtual {v4}, Lׅ/p9;->А()I

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    if-lt v4, v5, :cond_4

    .line 125
    .line 126
    iget-object v7, v11, Lׅ/ej0;->B:Lׅ/rt;

    .line 127
    .line 128
    iget-object v7, v7, Lׅ/rt;->х:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast v7, Lׅ/d82;

    .line 131
    .line 132
    if-eqz v7, :cond_4

    .line 133
    .line 134
    invoke-virtual {v7, v5, v4}, Lׅ/d82;->Х(II)V

    .line 135
    .line 136
    .line 137
    :cond_4
    move/from16 v4, p2

    .line 138
    .line 139
    iput-boolean v4, v11, Lׅ/ej0;->y:Z

    .line 140
    .line 141
    invoke-virtual {v14}, Lcom/maxmpz/widget/list/PowerList;->o()V

    .line 142
    .line 143
    .line 144
    iget-object v5, v11, Lׅ/ej0;->А:Lׅ/rt;

    .line 145
    .line 146
    iput-object v3, v5, Lׅ/rt;->X:Ljava/lang/Object;

    .line 147
    .line 148
    iput-boolean v9, v5, Lׅ/rt;->A:Z

    .line 149
    .line 150
    if-ne v6, v2, :cond_7

    .line 151
    .line 152
    sget-object v5, Lׅ/kx1;->х:[I

    .line 153
    .line 154
    iget-object v6, v15, Lׅ/aj0;->B:Lׅ/p9;

    .line 155
    .line 156
    invoke-virtual {v6}, Lׅ/p9;->B()I

    .line 157
    .line 158
    .line 159
    move-result v6

    .line 160
    aput v6, v5, v9

    .line 161
    .line 162
    iget-object v6, v15, Lׅ/aj0;->B:Lׅ/p9;

    .line 163
    .line 164
    invoke-virtual {v6}, Lׅ/p9;->А()I

    .line 165
    .line 166
    .line 167
    move-result v6

    .line 168
    aput v6, v5, v1

    .line 169
    .line 170
    invoke-virtual {v15, v5}, Lׅ/aj0;->q([I)Z

    .line 171
    .line 172
    .line 173
    aget v6, v5, v9

    .line 174
    .line 175
    aget v7, v5, v1

    .line 176
    .line 177
    iget-object v8, v3, Lׅ/aj0;->B:Lׅ/p9;

    .line 178
    .line 179
    invoke-virtual {v8}, Lׅ/p9;->B()I

    .line 180
    .line 181
    .line 182
    move-result v8

    .line 183
    aput v8, v5, v9

    .line 184
    .line 185
    iget-object v8, v3, Lׅ/aj0;->B:Lׅ/p9;

    .line 186
    .line 187
    invoke-virtual {v8}, Lׅ/p9;->А()I

    .line 188
    .line 189
    .line 190
    move-result v8

    .line 191
    aput v8, v5, v1

    .line 192
    .line 193
    invoke-virtual {v3, v6, v7, v5}, Lׅ/aj0;->r(II[I)V

    .line 194
    .line 195
    .line 196
    aget v4, v5, v9

    .line 197
    .line 198
    aget v5, v5, v1

    .line 199
    .line 200
    if-gt v6, v4, :cond_5

    .line 201
    .line 202
    if-gt v4, v7, :cond_5

    .line 203
    .line 204
    goto :goto_2

    .line 205
    :cond_5
    if-gt v4, v6, :cond_7

    .line 206
    .line 207
    if-gt v6, v5, :cond_7

    .line 208
    .line 209
    :goto_2
    iget v6, v2, Lׅ/a61;->x:I

    .line 210
    .line 211
    iget-object v7, v15, Lׅ/aj0;->K:Landroid/graphics/Point;

    .line 212
    .line 213
    iget-object v8, v11, Lׅ/ej0;->B:Lׅ/rt;

    .line 214
    .line 215
    iget-object v8, v8, Lׅ/rt;->Х:Ljava/lang/Object;

    .line 216
    .line 217
    check-cast v8, Lׅ/a61;

    .line 218
    .line 219
    if-ne v2, v8, :cond_6

    .line 220
    .line 221
    iget-object v2, v11, Lׅ/ej0;->А:Lׅ/rt;

    .line 222
    .line 223
    iget-object v8, v11, Lׅ/ej0;->A:Lׅ/d82;

    .line 224
    .line 225
    iput-object v8, v2, Lׅ/rt;->х:Ljava/lang/Object;

    .line 226
    .line 227
    new-instance v8, Lׅ/ki0;

    .line 228
    .line 229
    invoke-direct {v8, v2}, Lׅ/ki0;-><init>(Lׅ/rt;)V

    .line 230
    .line 231
    .line 232
    iput-object v8, v3, Lׅ/aj0;->B:Lׅ/p9;

    .line 233
    .line 234
    invoke-virtual {v11, v1}, Lׅ/ej0;->о(I)V

    .line 235
    .line 236
    .line 237
    iget v2, v7, Landroid/graphics/Point;->x:I

    .line 238
    .line 239
    iget v8, v7, Landroid/graphics/Point;->y:I

    .line 240
    .line 241
    move v7, v2

    .line 242
    invoke-virtual/range {v3 .. v8}, Lׅ/aj0;->u(IIIII)V

    .line 243
    .line 244
    .line 245
    const/4 v2, 0x1

    .line 246
    goto :goto_3

    .line 247
    :cond_6
    new-instance v1, Ljava/lang/AssertionError;

    .line 248
    .line 249
    new-instance v3, Ljava/lang/StringBuilder;

    .line 250
    .line 251
    const-string v4, "bad nextProvider="

    .line 252
    .line 253
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    const-string v2, " for synced"

    .line 260
    .line 261
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v2

    .line 268
    invoke-direct {v1, v2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 269
    .line 270
    .line 271
    throw v1

    .line 272
    :cond_7
    const/4 v2, 0x0

    .line 273
    :goto_3
    if-nez v2, :cond_8

    .line 274
    .line 275
    iget-object v4, v11, Lׅ/ej0;->А:Lׅ/rt;

    .line 276
    .line 277
    new-instance v5, Lׅ/d82;

    .line 278
    .line 279
    invoke-direct {v5}, Lׅ/d82;-><init>()V

    .line 280
    .line 281
    .line 282
    iput-object v5, v4, Lׅ/rt;->х:Ljava/lang/Object;

    .line 283
    .line 284
    new-instance v4, Lׅ/ki0;

    .line 285
    .line 286
    iget-object v5, v11, Lׅ/ej0;->А:Lׅ/rt;

    .line 287
    .line 288
    invoke-direct {v4, v5}, Lׅ/ki0;-><init>(Lׅ/rt;)V

    .line 289
    .line 290
    .line 291
    iput-object v4, v3, Lׅ/aj0;->B:Lׅ/p9;

    .line 292
    .line 293
    const/4 v4, 0x2

    .line 294
    invoke-virtual {v11, v4}, Lׅ/ej0;->о(I)V

    .line 295
    .line 296
    .line 297
    :cond_8
    invoke-virtual {v14, v3}, Lcom/maxmpz/widget/list/PowerList;->E(Lׅ/aj0;)V

    .line 298
    .line 299
    .line 300
    iget v4, v11, Lׅ/ej0;->x:I

    .line 301
    .line 302
    invoke-virtual {v15, v4, v9}, Lׅ/aj0;->l(IZ)V

    .line 303
    .line 304
    .line 305
    iget v4, v11, Lׅ/ej0;->x:I

    .line 306
    .line 307
    invoke-virtual {v3, v4, v1}, Lׅ/aj0;->l(IZ)V

    .line 308
    .line 309
    .line 310
    move v7, v2

    .line 311
    :goto_4
    iget-boolean v2, v10, Lcom/maxmpz/widget/list/PowerList;->p:Z

    .line 312
    .line 313
    if-eqz v2, :cond_9

    .line 314
    .line 315
    invoke-virtual {v11, v9, v9}, Lׅ/ej0;->х(ZZ)V

    .line 316
    .line 317
    .line 318
    :cond_9
    const/16 v2, 0xb

    .line 319
    .line 320
    invoke-virtual {v10, v2}, Lcom/maxmpz/widget/list/PowerList;->S(I)V

    .line 321
    .line 322
    .line 323
    move/from16 v2, p4

    .line 324
    .line 325
    invoke-virtual {v10, v12, v3, v13, v2}, Lcom/maxmpz/widget/list/PowerList;->i(Lׅ/aj0;Lׅ/aj0;IZ)V

    .line 326
    .line 327
    .line 328
    move-object v6, v3

    .line 329
    iget-object v3, v0, Lׅ/l32;->x:Lׅ/f32;

    .line 330
    .line 331
    if-eqz v3, :cond_a

    .line 332
    .line 333
    move/from16 v8, p2

    .line 334
    .line 335
    move-object v4, v10

    .line 336
    move-object v5, v12

    .line 337
    invoke-interface/range {v3 .. v8}, Lׅ/f32;->x(Lcom/maxmpz/widget/list/PowerList;Lׅ/aj0;Lׅ/aj0;ZZ)V

    .line 338
    .line 339
    .line 340
    :cond_a
    return v1
.end method

.method public final Х(Lׅ/aj0;Lׅ/a61;Lׅ/x61;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/l32;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/ej0;->B:Lׅ/rt;

    .line 6
    .line 7
    iget-object v2, v2, Lׅ/rt;->Х:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, Lׅ/a61;

    .line 10
    .line 11
    iget-object v3, v1, Lׅ/ej0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 12
    .line 13
    iget-object v4, v3, Lcom/maxmpz/widget/list/PowerList;->Р:Lׅ/cr;

    .line 14
    .line 15
    invoke-virtual {p2, v4}, Lׅ/a61;->H(Lׅ/cr;)V

    .line 16
    .line 17
    .line 18
    iget-object v4, v1, Lׅ/ej0;->B:Lׅ/rt;

    .line 19
    .line 20
    invoke-virtual {v4, p2}, Lׅ/rt;->B(Lׅ/a61;)V

    .line 21
    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {v2}, Lׅ/a61;->P()V

    .line 26
    .line 27
    .line 28
    :cond_0
    const/4 p2, 0x0

    .line 29
    const/4 v4, 0x1

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    instance-of v2, v2, Lׅ/qx0;

    .line 33
    .line 34
    if-nez v2, :cond_1

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v2, 0x0

    .line 39
    :goto_0
    invoke-virtual {v3, v2}, Lcom/maxmpz/widget/list/PowerList;->J(Z)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, p3}, Lcom/maxmpz/widget/list/PowerList;->a0(Lׅ/x61;)V

    .line 43
    .line 44
    .line 45
    iget-object p3, v1, Lׅ/ej0;->B:Lׅ/rt;

    .line 46
    .line 47
    iget-object v0, p3, Lׅ/rt;->X:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v0, Lׅ/aj0;

    .line 50
    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    instance-of v2, v0, Lׅ/px0;

    .line 54
    .line 55
    if-eqz v2, :cond_6

    .line 56
    .line 57
    :cond_2
    iget-object v2, v1, Lׅ/ej0;->А:Lׅ/rt;

    .line 58
    .line 59
    iget-object v2, v2, Lׅ/rt;->X:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v2, Lׅ/aj0;

    .line 62
    .line 63
    if-eqz v2, :cond_3

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    iget v5, v1, Lׅ/ej0;->x:I

    .line 67
    .line 68
    if-eqz v5, :cond_4

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_4
    if-eqz v0, :cond_5

    .line 72
    .line 73
    if-eq v0, p1, :cond_5

    .line 74
    .line 75
    if-eq v0, v2, :cond_5

    .line 76
    .line 77
    invoke-virtual {v1, p3, v4}, Lׅ/ej0;->A(Lׅ/rt;Z)V

    .line 78
    .line 79
    .line 80
    :cond_5
    invoke-virtual {v1, p1, p2}, Lׅ/ej0;->o(Lׅ/aj0;Z)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1, v4, p2, p2}, Lׅ/ej0;->А(ZZZ)V

    .line 84
    .line 85
    .line 86
    iget-boolean p1, v3, Lcom/maxmpz/widget/list/PowerList;->p:Z

    .line 87
    .line 88
    if-eqz p1, :cond_6

    .line 89
    .line 90
    invoke-virtual {v1, v4, v4}, Lׅ/ej0;->х(ZZ)V

    .line 91
    .line 92
    .line 93
    :cond_6
    :goto_1
    return-void
.end method

.method public final х(ZZZZFF)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    move/from16 v3, p4

    .line 8
    .line 9
    move/from16 v4, p5

    .line 10
    .line 11
    move/from16 v5, p6

    .line 12
    .line 13
    iget-object v6, v0, Lׅ/l32;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 14
    .line 15
    iget-object v7, v6, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 16
    .line 17
    iget-object v6, v6, Lcom/maxmpz/widget/list/PowerList;->f:Lׅ/g31;

    .line 18
    .line 19
    iget-boolean v8, v0, Lׅ/l32;->х:Z

    .line 20
    .line 21
    if-nez v8, :cond_0

    .line 22
    .line 23
    goto/16 :goto_5

    .line 24
    .line 25
    :cond_0
    if-eqz v6, :cond_1

    .line 26
    .line 27
    invoke-virtual {v6}, Lׅ/g31;->В()V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object v8, v0, Lׅ/l32;->A:Lׅ/j32;

    .line 31
    .line 32
    if-eqz v8, :cond_2

    .line 33
    .line 34
    invoke-virtual {v8}, Lׅ/e5;->B()Lׅ/e5;

    .line 35
    .line 36
    .line 37
    :cond_2
    const/4 v8, 0x0

    .line 38
    if-eqz p2, :cond_d

    .line 39
    .line 40
    const/high16 v9, 0x3f000000    # 0.5f

    .line 41
    .line 42
    const/16 v10, 0x3e8

    .line 43
    .line 44
    const/4 v11, 0x0

    .line 45
    const/4 v12, 0x3

    .line 46
    if-eqz v1, :cond_8

    .line 47
    .line 48
    iget v1, v7, Lׅ/ej0;->x:I

    .line 49
    .line 50
    const/4 v13, 0x1

    .line 51
    if-nez v1, :cond_3

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    if-eq v1, v12, :cond_4

    .line 55
    .line 56
    invoke-virtual {v7, v8, v13, v13}, Lׅ/ej0;->А(ZZZ)V

    .line 57
    .line 58
    .line 59
    :cond_4
    :goto_0
    iget-object v1, v0, Lׅ/l32;->A:Lׅ/j32;

    .line 60
    .line 61
    if-nez v1, :cond_5

    .line 62
    .line 63
    new-instance v1, Lׅ/j32;

    .line 64
    .line 65
    invoke-direct {v1, v0}, Lׅ/j32;-><init>(Lׅ/l32;)V

    .line 66
    .line 67
    .line 68
    iput-object v1, v0, Lׅ/l32;->A:Lׅ/j32;

    .line 69
    .line 70
    new-instance v8, Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 71
    .line 72
    invoke-direct {v8}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    .line 73
    .line 74
    .line 75
    iput-object v8, v0, Lׅ/l32;->K:Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 76
    .line 77
    iput-object v8, v0, Lׅ/l32;->К:Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 78
    .line 79
    iput-object v8, v1, Lׅ/e5;->B:Landroid/animation/TimeInterpolator;

    .line 80
    .line 81
    :cond_5
    move-object v14, v1

    .line 82
    iput-boolean v2, v14, Lׅ/j32;->O:Z

    .line 83
    .line 84
    iput-boolean v3, v14, Lׅ/j32;->о:Z

    .line 85
    .line 86
    iget v1, v7, Lׅ/ej0;->х:F

    .line 87
    .line 88
    if-eqz v3, :cond_6

    .line 89
    .line 90
    iget-object v2, v0, Lׅ/l32;->K:Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_6
    iget-object v2, v0, Lׅ/l32;->К:Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 94
    .line 95
    :goto_1
    iput-object v2, v14, Lׅ/e5;->B:Landroid/animation/TimeInterpolator;

    .line 96
    .line 97
    cmpl-float v2, v5, v11

    .line 98
    .line 99
    if-lez v2, :cond_7

    .line 100
    .line 101
    const/high16 v2, 0x3f800000    # 1.0f

    .line 102
    .line 103
    div-float/2addr v2, v4

    .line 104
    const/high16 v3, 0x41000000    # 8.0f

    .line 105
    .line 106
    invoke-static {v5, v2, v3}, Lcom/maxmpz/utils/Utils;->y(FFF)F

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    invoke-virtual {v14, v2, v4, v1, v13}, Lׅ/j32;->p(FFFZ)V

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_7
    int-to-float v2, v10

    .line 115
    mul-float v2, v2, v4

    .line 116
    .line 117
    add-float/2addr v2, v9

    .line 118
    float-to-int v2, v2

    .line 119
    int-to-long v2, v2

    .line 120
    float-to-double v4, v1

    .line 121
    const-wide/16 v20, 0x64

    .line 122
    .line 123
    const/16 v17, 0x1

    .line 124
    .line 125
    move-wide v15, v2

    .line 126
    move-wide/from16 v18, v4

    .line 127
    .line 128
    invoke-virtual/range {v14 .. v21}, Lׅ/j32;->р(JZDJ)V

    .line 129
    .line 130
    .line 131
    :goto_2
    if-eqz v6, :cond_c

    .line 132
    .line 133
    invoke-virtual {v6}, Lׅ/g31;->А()V

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :cond_8
    iget-object v1, v0, Lׅ/l32;->A:Lׅ/j32;

    .line 138
    .line 139
    if-nez v1, :cond_9

    .line 140
    .line 141
    new-instance v1, Lׅ/j32;

    .line 142
    .line 143
    invoke-direct {v1, v0}, Lׅ/j32;-><init>(Lׅ/l32;)V

    .line 144
    .line 145
    .line 146
    iput-object v1, v0, Lׅ/l32;->A:Lׅ/j32;

    .line 147
    .line 148
    new-instance v2, Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 149
    .line 150
    invoke-direct {v2}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    .line 151
    .line 152
    .line 153
    iput-object v2, v0, Lׅ/l32;->K:Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 154
    .line 155
    iput-object v2, v0, Lׅ/l32;->К:Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 156
    .line 157
    iput-object v2, v1, Lׅ/e5;->B:Landroid/animation/TimeInterpolator;

    .line 158
    .line 159
    :cond_9
    move-object v13, v1

    .line 160
    iput-boolean v8, v13, Lׅ/j32;->O:Z

    .line 161
    .line 162
    iput-boolean v3, v13, Lׅ/j32;->о:Z

    .line 163
    .line 164
    iget v1, v7, Lׅ/ej0;->х:F

    .line 165
    .line 166
    if-eqz v3, :cond_a

    .line 167
    .line 168
    iget-object v2, v0, Lׅ/l32;->K:Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 169
    .line 170
    goto :goto_3

    .line 171
    :cond_a
    iget-object v2, v0, Lׅ/l32;->К:Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 172
    .line 173
    :goto_3
    iput-object v2, v13, Lׅ/e5;->B:Landroid/animation/TimeInterpolator;

    .line 174
    .line 175
    cmpg-float v2, v5, v11

    .line 176
    .line 177
    if-gez v2, :cond_b

    .line 178
    .line 179
    const/high16 v2, -0x3f000000    # -8.0f

    .line 180
    .line 181
    const/high16 v3, -0x3fa00000    # -3.5f

    .line 182
    .line 183
    invoke-static {v5, v2, v3}, Lcom/maxmpz/utils/Utils;->y(FFF)F

    .line 184
    .line 185
    .line 186
    move-result v2

    .line 187
    invoke-virtual {v13, v2, v4, v1, v8}, Lׅ/j32;->p(FFFZ)V

    .line 188
    .line 189
    .line 190
    goto :goto_4

    .line 191
    :cond_b
    int-to-float v2, v10

    .line 192
    mul-float v2, v2, v4

    .line 193
    .line 194
    add-float/2addr v2, v9

    .line 195
    float-to-int v2, v2

    .line 196
    int-to-long v14, v2

    .line 197
    float-to-double v1, v1

    .line 198
    int-to-long v3, v12

    .line 199
    div-long v19, v14, v3

    .line 200
    .line 201
    const/16 v16, 0x0

    .line 202
    .line 203
    move-wide/from16 v17, v1

    .line 204
    .line 205
    invoke-virtual/range {v13 .. v20}, Lׅ/j32;->р(JZDJ)V

    .line 206
    .line 207
    .line 208
    :goto_4
    if-eqz v6, :cond_c

    .line 209
    .line 210
    invoke-virtual {v6}, Lׅ/g31;->А()V

    .line 211
    .line 212
    .line 213
    :cond_c
    :goto_5
    return-void

    .line 214
    :cond_d
    invoke-virtual {v0, v1, v2, v8, v3}, Lׅ/l32;->А(ZZZZ)V

    .line 215
    .line 216
    .line 217
    return-void
.end method
