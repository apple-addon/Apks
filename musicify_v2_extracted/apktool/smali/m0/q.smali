.class public final Lm0/q;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm0/q$a;,
        Lm0/q$b;,
        Lm0/q$c;,
        Lm0/q$d;
    }
.end annotation


# instance fields
.field public final a:Ll0/m1;

.field public final b:Ll0/l1;

.field public c:LO1/c;

.field public d:Z

.field public e:Z

.field public final f:Lh0/q;

.field public final g:LNj/G;

.field public final h:Lp0/s;

.field public i:Lp1/l0;

.field public j:Z

.field public k:Ld1/a;

.field public final l:Lz0/C0;

.field public m:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public n:LQ9/f;

.field public final o:Lz0/C0;

.field public final p:Lz0/C0;

.field public final q:Lz0/C0;

.field public final r:Lz0/C0;

.field public final s:Lz0/C0;

.field public final t:Lz0/C0;

.field public final u:Lz0/C0;

.field public v:Lp0/d0;

.field public w:I

.field public x:LQ/m$b;

.field public final y:Lz0/M;

.field public final z:Lm0/a;


# direct methods
.method public constructor <init>(Ll0/m1;Ll0/l1;LO1/c;ZZZLh0/q;LNj/G;Lp0/s;Lp1/l0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm0/q;->a:Ll0/m1;

    .line 5
    .line 6
    iput-object p2, p0, Lm0/q;->b:Ll0/l1;

    .line 7
    .line 8
    iput-object p3, p0, Lm0/q;->c:LO1/c;

    .line 9
    .line 10
    iput-boolean p5, p0, Lm0/q;->d:Z

    .line 11
    .line 12
    iput-boolean p6, p0, Lm0/q;->e:Z

    .line 13
    .line 14
    iput-object p7, p0, Lm0/q;->f:Lh0/q;

    .line 15
    .line 16
    iput-object p8, p0, Lm0/q;->g:LNj/G;

    .line 17
    .line 18
    iput-object p9, p0, Lm0/q;->h:Lp0/s;

    .line 19
    .line 20
    iput-object p10, p0, Lm0/q;->i:Lp1/l0;

    .line 21
    .line 22
    iput-boolean p4, p0, Lm0/q;->j:Z

    .line 23
    .line 24
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 25
    .line 26
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Lm0/q;->l:Lz0/C0;

    .line 31
    .line 32
    new-instance p1, LU0/c;

    .line 33
    .line 34
    const-wide p2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    invoke-direct {p1, p2, p3}, LU0/c;-><init>(J)V

    .line 40
    .line 41
    .line 42
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iput-object p1, p0, Lm0/q;->o:Lz0/C0;

    .line 47
    .line 48
    new-instance p1, LU0/c;

    .line 49
    .line 50
    invoke-direct {p1, p2, p3}, LU0/c;-><init>(J)V

    .line 51
    .line 52
    .line 53
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iput-object p1, p0, Lm0/q;->p:Lz0/C0;

    .line 58
    .line 59
    const/4 p1, 0x0

    .line 60
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iput-object p1, p0, Lm0/q;->q:Lz0/C0;

    .line 65
    .line 66
    sget-object p1, Lm0/q$a;->None:Lm0/q$a;

    .line 67
    .line 68
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iput-object p1, p0, Lm0/q;->r:Lz0/C0;

    .line 73
    .line 74
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 75
    .line 76
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    iput-object p2, p0, Lm0/q;->s:Lz0/C0;

    .line 81
    .line 82
    sget-object p2, Lm0/L;->None:Lm0/L;

    .line 83
    .line 84
    invoke-static {p2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    iput-object p2, p0, Lm0/q;->t:Lz0/C0;

    .line 89
    .line 90
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    iput-object p1, p0, Lm0/q;->u:Lz0/C0;

    .line 95
    .line 96
    const/4 p1, -0x1

    .line 97
    iput p1, p0, Lm0/q;->w:I

    .line 98
    .line 99
    new-instance p1, LF7/g;

    .line 100
    .line 101
    const/16 p2, 0xb

    .line 102
    .line 103
    invoke-direct {p1, p0, p2}, LF7/g;-><init>(Ljava/lang/Object;I)V

    .line 104
    .line 105
    .line 106
    invoke-static {p1}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    iput-object p1, p0, Lm0/q;->y:Lz0/M;

    .line 111
    .line 112
    new-instance p1, Lm0/a;

    .line 113
    .line 114
    iget-object p2, p0, Lm0/q;->i:Lp1/l0;

    .line 115
    .line 116
    invoke-direct {p1, p2}, Lm0/a;-><init>(Lp1/l0;)V

    .line 117
    .line 118
    .line 119
    iput-object p1, p0, Lm0/q;->z:Lm0/a;

    .line 120
    .line 121
    return-void
.end method

.method public static final a(Lm0/q;Li1/E;Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p2, Lm0/s;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p2

    .line 9
    check-cast v0, Lm0/s;

    .line 10
    .line 11
    iget v1, v0, Lm0/s;->e:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, Lm0/s;->e:I

    .line 21
    .line 22
    :goto_0
    move-object v6, v0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    new-instance v0, Lm0/s;

    .line 25
    .line 26
    invoke-direct {v0, p0, p2}, Lm0/s;-><init>(Lm0/q;Lgi/c;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :goto_1
    iget-object p2, v6, Lm0/s;->c:Ljava/lang/Object;

    .line 31
    .line 32
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 33
    .line 34
    iget v1, v6, Lm0/s;->e:I

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    if-ne v1, v2, :cond_1

    .line 40
    .line 41
    iget-object p1, v6, Lm0/s;->b:Lkotlin/jvm/internal/E;

    .line 42
    .line 43
    iget-object v1, v6, Lm0/s;->a:Lkotlin/jvm/internal/E;

    .line 44
    .line 45
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :catchall_0
    move-exception v0

    .line 50
    move-object p2, v0

    .line 51
    goto :goto_3

    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    new-instance p2, Lkotlin/jvm/internal/E;

    .line 64
    .line 65
    invoke-direct {p2}, Lkotlin/jvm/internal/E;-><init>()V

    .line 66
    .line 67
    .line 68
    const-wide v3, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    iput-wide v3, p2, Lkotlin/jvm/internal/E;->a:J

    .line 74
    .line 75
    new-instance v7, Lkotlin/jvm/internal/E;

    .line 76
    .line 77
    invoke-direct {v7}, Lkotlin/jvm/internal/E;-><init>()V

    .line 78
    .line 79
    .line 80
    iput-wide v3, v7, Lkotlin/jvm/internal/E;->a:J

    .line 81
    .line 82
    move v1, v2

    .line 83
    :try_start_1
    new-instance v2, Lm0/l;

    .line 84
    .line 85
    invoke-direct {v2, p2, v7, p0}, Lm0/l;-><init>(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lm0/q;)V

    .line 86
    .line 87
    .line 88
    new-instance v3, Lm0/m;

    .line 89
    .line 90
    invoke-direct {v3, p2, v7, p0}, Lm0/m;-><init>(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lm0/q;)V

    .line 91
    .line 92
    .line 93
    new-instance v4, Lb9/l;

    .line 94
    .line 95
    const/4 v5, 0x2

    .line 96
    invoke-direct {v4, p2, v7, p0, v5}, Lb9/l;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 97
    .line 98
    .line 99
    new-instance v5, Lm0/n;

    .line 100
    .line 101
    invoke-direct {v5, v7, p2, p0}, Lm0/n;-><init>(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lm0/q;)V

    .line 102
    .line 103
    .line 104
    iput-object p2, v6, Lm0/s;->a:Lkotlin/jvm/internal/E;

    .line 105
    .line 106
    iput-object v7, v6, Lm0/s;->b:Lkotlin/jvm/internal/E;

    .line 107
    .line 108
    iput v1, v6, Lm0/s;->e:I

    .line 109
    .line 110
    move-object v1, p1

    .line 111
    invoke-static/range {v1 .. v6}, LO/S;->e(Li1/E;Loi/l;Loi/a;Loi/a;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 115
    if-ne p1, v0, :cond_3

    .line 116
    .line 117
    return-object v0

    .line 118
    :cond_3
    move-object v1, p2

    .line 119
    move-object p1, v7

    .line 120
    :goto_2
    invoke-static {v1, p1, p0}, Lm0/q;->g(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lm0/q;)V

    .line 121
    .line 122
    .line 123
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 124
    .line 125
    return-object p0

    .line 126
    :catchall_1
    move-exception v0

    .line 127
    move-object p1, v0

    .line 128
    move-object v1, p2

    .line 129
    move-object p2, p1

    .line 130
    move-object p1, v7

    .line 131
    :goto_3
    invoke-static {v1, p1, p0}, Lm0/q;->g(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lm0/q;)V

    .line 132
    .line 133
    .line 134
    throw p2
.end method

.method public static final b(Lm0/q;Li1/E;ZLgi/c;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object/from16 v0, p3

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    instance-of v1, v0, Lm0/t;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    move-object v1, v0

    .line 11
    check-cast v1, Lm0/t;

    .line 12
    .line 13
    iget v2, v1, Lm0/t;->f:I

    .line 14
    .line 15
    const/high16 v3, -0x80000000

    .line 16
    .line 17
    and-int v5, v2, v3

    .line 18
    .line 19
    if-eqz v5, :cond_0

    .line 20
    .line 21
    sub-int/2addr v2, v3

    .line 22
    iput v2, v1, Lm0/t;->f:I

    .line 23
    .line 24
    :goto_0
    move-object v7, v1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    new-instance v1, Lm0/t;

    .line 27
    .line 28
    invoke-direct {v1, p0, v0}, Lm0/t;-><init>(Lm0/q;Lgi/c;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :goto_1
    iget-object v0, v7, Lm0/t;->d:Ljava/lang/Object;

    .line 33
    .line 34
    sget-object v8, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 35
    .line 36
    iget v1, v7, Lm0/t;->f:I

    .line 37
    .line 38
    const/4 v6, 0x1

    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    if-ne v1, v6, :cond_1

    .line 42
    .line 43
    iget-object v1, v7, Lm0/t;->c:Lb0/F0;

    .line 44
    .line 45
    iget-object v2, v7, Lm0/t;->b:Lkotlin/jvm/internal/E;

    .line 46
    .line 47
    iget-object v3, v7, Lm0/t;->a:Lkotlin/jvm/internal/E;

    .line 48
    .line 49
    :try_start_0
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    .line 52
    goto/16 :goto_4

    .line 53
    .line 54
    :catchall_0
    move-exception v0

    .line 55
    goto/16 :goto_6

    .line 56
    .line 57
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw v0

    .line 65
    :cond_2
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    new-instance v2, Lkotlin/jvm/internal/E;

    .line 69
    .line 70
    invoke-direct {v2}, Lkotlin/jvm/internal/E;-><init>()V

    .line 71
    .line 72
    .line 73
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    iput-wide v0, v2, Lkotlin/jvm/internal/E;->a:J

    .line 79
    .line 80
    new-instance v3, Lkotlin/jvm/internal/E;

    .line 81
    .line 82
    invoke-direct {v3}, Lkotlin/jvm/internal/E;-><init>()V

    .line 83
    .line 84
    .line 85
    const-wide/16 v0, 0x0

    .line 86
    .line 87
    iput-wide v0, v3, Lkotlin/jvm/internal/E;->a:J

    .line 88
    .line 89
    if-eqz p2, :cond_3

    .line 90
    .line 91
    sget-object v0, Lb0/F0;->SelectionStart:Lb0/F0;

    .line 92
    .line 93
    :goto_2
    move-object v1, v0

    .line 94
    goto :goto_3

    .line 95
    :cond_3
    sget-object v0, Lb0/F0;->SelectionEnd:Lb0/F0;

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :goto_3
    :try_start_1
    new-instance v0, Lm0/o;

    .line 99
    .line 100
    move-object v4, p0

    .line 101
    move/from16 v5, p2

    .line 102
    .line 103
    invoke-direct/range {v0 .. v5}, Lm0/o;-><init>(Lb0/F0;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lm0/q;Z)V

    .line 104
    .line 105
    .line 106
    move-object v9, v0

    .line 107
    new-instance v10, Lm0/p;

    .line 108
    .line 109
    invoke-direct {v10, v2, v3, p0}, Lm0/p;-><init>(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lm0/q;)V

    .line 110
    .line 111
    .line 112
    new-instance v11, Landroidx/work/impl/utils/v;

    .line 113
    .line 114
    const/4 v0, 0x2

    .line 115
    invoke-direct {v11, v2, p0, v3, v0}, Landroidx/work/impl/utils/v;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 116
    .line 117
    .line 118
    new-instance v0, Lm0/k;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 119
    .line 120
    move-object v4, v3

    .line 121
    move-object v3, v2

    .line 122
    move-object v2, v4

    .line 123
    move-object v4, p0

    .line 124
    move/from16 v5, p2

    .line 125
    .line 126
    :try_start_2
    invoke-direct/range {v0 .. v5}, Lm0/k;-><init>(Lb0/F0;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lm0/q;Z)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 127
    .line 128
    .line 129
    move-object v12, v2

    .line 130
    move-object v13, v3

    .line 131
    :try_start_3
    iput-object v13, v7, Lm0/t;->a:Lkotlin/jvm/internal/E;

    .line 132
    .line 133
    iput-object v12, v7, Lm0/t;->b:Lkotlin/jvm/internal/E;

    .line 134
    .line 135
    iput-object v1, v7, Lm0/t;->c:Lb0/F0;

    .line 136
    .line 137
    iput v6, v7, Lm0/t;->f:I

    .line 138
    .line 139
    move-object v2, p1

    .line 140
    move-object v6, v0

    .line 141
    move-object v3, v9

    .line 142
    move-object v4, v10

    .line 143
    move-object v5, v11

    .line 144
    invoke-static/range {v2 .. v7}, LO/S;->e(Li1/E;Loi/l;Loi/a;Loi/a;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 148
    if-ne v0, v8, :cond_4

    .line 149
    .line 150
    return-object v8

    .line 151
    :cond_4
    move-object v2, v12

    .line 152
    move-object v3, v13

    .line 153
    :goto_4
    invoke-virtual {p0}, Lm0/q;->l()Lb0/F0;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    if-ne v0, v1, :cond_5

    .line 158
    .line 159
    invoke-static {v3, v2, p0}, Lm0/q;->h(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lm0/q;)V

    .line 160
    .line 161
    .line 162
    :cond_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 163
    .line 164
    return-object v0

    .line 165
    :catchall_1
    move-exception v0

    .line 166
    :goto_5
    move-object v2, v12

    .line 167
    move-object v3, v13

    .line 168
    goto :goto_6

    .line 169
    :catchall_2
    move-exception v0

    .line 170
    move-object v12, v2

    .line 171
    move-object v13, v3

    .line 172
    goto :goto_6

    .line 173
    :catchall_3
    move-exception v0

    .line 174
    move-object v13, v2

    .line 175
    move-object v12, v3

    .line 176
    goto :goto_5

    .line 177
    :goto_6
    invoke-virtual {p0}, Lm0/q;->l()Lb0/F0;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    if-ne v4, v1, :cond_6

    .line 182
    .line 183
    invoke-static {v3, v2, p0}, Lm0/q;->h(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lm0/q;)V

    .line 184
    .line 185
    .line 186
    :cond_6
    throw v0
.end method

.method public static final g(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lm0/q;)V
    .locals 4

    .line 1
    iget-wide v0, p0, Lkotlin/jvm/internal/E;->a:J

    .line 2
    .line 3
    const-wide v2, 0x7fffffff7fffffffL

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    and-long/2addr v0, v2

    .line 9
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    cmp-long v0, v0, v2

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iput-wide v2, p0, Lkotlin/jvm/internal/E;->a:J

    .line 19
    .line 20
    iput-wide v2, p1, Lkotlin/jvm/internal/E;->a:J

    .line 21
    .line 22
    invoke-virtual {p2}, Lm0/q;->d()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public static final h(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lm0/q;)V
    .locals 4

    .line 1
    iget-wide v0, p0, Lkotlin/jvm/internal/E;->a:J

    .line 2
    .line 3
    const-wide v2, 0x7fffffff7fffffffL

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    and-long/2addr v0, v2

    .line 9
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    cmp-long v0, v0, v2

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p2}, Lm0/q;->d()V

    .line 19
    .line 20
    .line 21
    iput-wide v2, p0, Lkotlin/jvm/internal/E;->a:J

    .line 22
    .line 23
    const-wide/16 v0, 0x0

    .line 24
    .line 25
    iput-wide v0, p1, Lkotlin/jvm/internal/E;->a:J

    .line 26
    .line 27
    const/4 p0, -0x1

    .line 28
    iput p0, p2, Lm0/q;->w:I

    .line 29
    .line 30
    :cond_0
    return-void
.end method


# virtual methods
.method public final A(Lk0/b;IIZLp0/E;ZZ)J
    .locals 12

    .line 1
    move-object/from16 v0, p5

    .line 2
    .line 3
    iget-wide v1, p1, Lk0/b;->d:J

    .line 4
    .line 5
    new-instance v3, Lz1/W;

    .line 6
    .line 7
    invoke-direct {v3, v1, v2}, Lz1/W;-><init>(J)V

    .line 8
    .line 9
    .line 10
    if-nez p7, :cond_0

    .line 11
    .line 12
    if-nez p6, :cond_1

    .line 13
    .line 14
    invoke-static {v1, v2}, Lz1/W;->d(J)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v3, 0x0

    .line 22
    :cond_1
    :goto_0
    iget-object v1, p0, Lm0/q;->b:Ll0/l1;

    .line 23
    .line 24
    invoke-virtual {v1}, Ll0/l1;->c()Lz1/Q;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    const/4 v1, 0x0

    .line 29
    const/4 v2, 0x1

    .line 30
    if-nez v4, :cond_2

    .line 31
    .line 32
    sget-wide v3, Lz1/W;->b:J

    .line 33
    .line 34
    goto :goto_6

    .line 35
    :cond_2
    if-nez v3, :cond_3

    .line 36
    .line 37
    sget-object v5, Lp0/E$a;->b:LJ3/l;

    .line 38
    .line 39
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    if-eqz v5, :cond_3

    .line 44
    .line 45
    invoke-static/range {p2 .. p3}, LNj/u0;->d(II)J

    .line 46
    .line 47
    .line 48
    move-result-wide v3

    .line 49
    goto :goto_6

    .line 50
    :cond_3
    iget v7, p0, Lm0/q;->w:I

    .line 51
    .line 52
    if-eqz v3, :cond_4

    .line 53
    .line 54
    iget-wide v5, v3, Lz1/W;->a:J

    .line 55
    .line 56
    :goto_1
    move-wide v8, v5

    .line 57
    goto :goto_2

    .line 58
    :cond_4
    sget-wide v5, Lz1/W;->b:J

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :goto_2
    if-nez v3, :cond_5

    .line 62
    .line 63
    move v10, v2

    .line 64
    :goto_3
    move v5, p2

    .line 65
    move v6, p3

    .line 66
    move/from16 v11, p4

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_5
    move v10, v1

    .line 70
    goto :goto_3

    .line 71
    :goto_4
    invoke-static/range {v4 .. v11}, Lp0/T;->a(Lz1/Q;IIIJZZ)Lp0/d0;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    if-eqz v3, :cond_6

    .line 76
    .line 77
    iget-object v5, p0, Lm0/q;->v:Lp0/d0;

    .line 78
    .line 79
    invoke-virtual {v4, v5}, Lp0/d0;->b(Lp0/d0;)Z

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    if-nez v5, :cond_6

    .line 84
    .line 85
    iget-wide v3, v3, Lz1/W;->a:J

    .line 86
    .line 87
    goto :goto_6

    .line 88
    :cond_6
    invoke-interface {v0, v4}, Lp0/E;->c(Lp0/d0;)Lp0/D;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    iget-object v3, v0, Lp0/D;->a:Lp0/D$a;

    .line 93
    .line 94
    iget v3, v3, Lp0/D$a;->b:I

    .line 95
    .line 96
    iget-object v0, v0, Lp0/D;->b:Lp0/D$a;

    .line 97
    .line 98
    iget v0, v0, Lp0/D$a;->b:I

    .line 99
    .line 100
    invoke-static {v3, v0}, LNj/u0;->d(II)J

    .line 101
    .line 102
    .line 103
    move-result-wide v5

    .line 104
    iput-object v4, p0, Lm0/q;->v:Lp0/d0;

    .line 105
    .line 106
    if-eqz p4, :cond_7

    .line 107
    .line 108
    move v0, p2

    .line 109
    goto :goto_5

    .line 110
    :cond_7
    move v0, p3

    .line 111
    :goto_5
    iput v0, p0, Lm0/q;->w:I

    .line 112
    .line 113
    move-wide v3, v5

    .line 114
    :goto_6
    iget-wide v5, p1, Lk0/b;->d:J

    .line 115
    .line 116
    invoke-static {v3, v4, v5, v6}, Lz1/W;->c(JJ)Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-eqz p1, :cond_8

    .line 121
    .line 122
    goto :goto_7

    .line 123
    :cond_8
    invoke-static {v3, v4}, Lz1/W;->h(J)Z

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    invoke-static {v5, v6}, Lz1/W;->h(J)Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-eq p1, v0, :cond_9

    .line 132
    .line 133
    const-wide v7, 0xffffffffL

    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    and-long/2addr v7, v3

    .line 139
    long-to-int p1, v7

    .line 140
    const/16 v0, 0x20

    .line 141
    .line 142
    shr-long v7, v3, v0

    .line 143
    .line 144
    long-to-int v0, v7

    .line 145
    invoke-static {p1, v0}, LNj/u0;->d(II)J

    .line 146
    .line 147
    .line 148
    move-result-wide v7

    .line 149
    invoke-static {v7, v8, v5, v6}, Lz1/W;->c(JJ)Z

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    if-eqz p1, :cond_9

    .line 154
    .line 155
    move v1, v2

    .line 156
    :cond_9
    iget-object p1, p0, Lm0/q;->l:Lz0/C0;

    .line 157
    .line 158
    invoke-virtual {p1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    check-cast p1, Ljava/lang/Boolean;

    .line 163
    .line 164
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 165
    .line 166
    .line 167
    move-result p1

    .line 168
    if-eqz p1, :cond_a

    .line 169
    .line 170
    if-nez v1, :cond_a

    .line 171
    .line 172
    iget-object p0, p0, Lm0/q;->k:Ld1/a;

    .line 173
    .line 174
    if-eqz p0, :cond_a

    .line 175
    .line 176
    const/16 p1, 0x9

    .line 177
    .line 178
    invoke-interface {p0, p1}, Ld1/a;->a(I)V

    .line 179
    .line 180
    .line 181
    :cond_a
    :goto_7
    return-wide v3
.end method

.method public final c(Lz1/Q;Lk0/b;)LU0/d;
    .locals 6

    .line 1
    iget-wide v0, p2, Lk0/b;->d:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Lz1/W;->d(J)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object p0, LU0/d;->e:LU0/d;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-wide v0, p2, Lk0/b;->d:J

    .line 13
    .line 14
    const/16 p2, 0x20

    .line 15
    .line 16
    shr-long/2addr v0, p2

    .line 17
    long-to-int v0, v0

    .line 18
    invoke-virtual {p1, v0}, Lz1/Q;->c(I)LU0/d;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object p0, p0, Lm0/q;->c:LO1/c;

    .line 23
    .line 24
    sget v1, Lb0/q1;->a:F

    .line 25
    .line 26
    invoke-interface {p0, v1}, LO1/c;->A1(F)F

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    float-to-double v1, p0

    .line 31
    invoke-static {v1, v2}, Ljava/lang/Math;->floor(D)D

    .line 32
    .line 33
    .line 34
    move-result-wide v1

    .line 35
    double-to-float p0, v1

    .line 36
    const/high16 v1, 0x3f800000    # 1.0f

    .line 37
    .line 38
    cmpg-float v2, p0, v1

    .line 39
    .line 40
    if-gez v2, :cond_1

    .line 41
    .line 42
    move p0, v1

    .line 43
    :cond_1
    iget-object v1, p1, Lz1/Q;->a:Lz1/P;

    .line 44
    .line 45
    sget-object v2, LO1/n;->Ltr:LO1/n;

    .line 46
    .line 47
    iget-object v1, v1, Lz1/P;->h:LO1/n;

    .line 48
    .line 49
    const/4 v3, 0x2

    .line 50
    if-ne v1, v2, :cond_2

    .line 51
    .line 52
    int-to-float v1, v3

    .line 53
    div-float v1, p0, v1

    .line 54
    .line 55
    iget v2, v0, LU0/d;->a:F

    .line 56
    .line 57
    add-float/2addr v1, v2

    .line 58
    goto :goto_0

    .line 59
    :cond_2
    int-to-float v1, v3

    .line 60
    div-float v1, p0, v1

    .line 61
    .line 62
    iget v2, v0, LU0/d;->c:F

    .line 63
    .line 64
    sub-float v1, v2, v1

    .line 65
    .line 66
    :goto_0
    iget-wide v4, p1, Lz1/Q;->c:J

    .line 67
    .line 68
    shr-long p1, v4, p2

    .line 69
    .line 70
    long-to-int p1, p1

    .line 71
    int-to-float p1, p1

    .line 72
    int-to-float p2, v3

    .line 73
    div-float p2, p0, p2

    .line 74
    .line 75
    sub-float/2addr p1, p2

    .line 76
    cmpl-float v2, v1, p1

    .line 77
    .line 78
    if-lez v2, :cond_3

    .line 79
    .line 80
    move v1, p1

    .line 81
    :cond_3
    cmpg-float p1, v1, p2

    .line 82
    .line 83
    if-gez p1, :cond_4

    .line 84
    .line 85
    move v1, p2

    .line 86
    :cond_4
    float-to-int p0, p0

    .line 87
    rem-int/2addr p0, v3

    .line 88
    const/4 p1, 0x1

    .line 89
    if-ne p0, p1, :cond_5

    .line 90
    .line 91
    float-to-double p0, v1

    .line 92
    invoke-static {p0, p1}, Ljava/lang/Math;->floor(D)D

    .line 93
    .line 94
    .line 95
    move-result-wide p0

    .line 96
    double-to-float p0, p0

    .line 97
    const/high16 p1, 0x3f000000    # 0.5f

    .line 98
    .line 99
    add-float/2addr p0, p1

    .line 100
    goto :goto_1

    .line 101
    :cond_5
    float-to-double p0, v1

    .line 102
    invoke-static {p0, p1}, Ljava/lang/Math;->rint(D)D

    .line 103
    .line 104
    .line 105
    move-result-wide p0

    .line 106
    double-to-float p0, p0

    .line 107
    :goto_1
    sub-float p1, p0, p2

    .line 108
    .line 109
    add-float/2addr p0, p2

    .line 110
    new-instance p2, LU0/d;

    .line 111
    .line 112
    iget v1, v0, LU0/d;->b:F

    .line 113
    .line 114
    iget v0, v0, LU0/d;->d:F

    .line 115
    .line 116
    invoke-direct {p2, p1, v1, p0, v0}, LU0/d;-><init>(FFFF)V

    .line 117
    .line 118
    .line 119
    return-object p2
.end method

.method public final d()V
    .locals 4

    .line 1
    iget-object v0, p0, Lm0/q;->q:Lz0/C0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, LU0/c;

    .line 8
    .line 9
    const-wide v1, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    invoke-direct {v0, v1, v2}, LU0/c;-><init>(J)V

    .line 15
    .line 16
    .line 17
    iget-object v3, p0, Lm0/q;->p:Lz0/C0;

    .line 18
    .line 19
    invoke-virtual {v3, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    new-instance v0, LU0/c;

    .line 23
    .line 24
    invoke-direct {v0, v1, v2}, LU0/c;-><init>(J)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Lm0/q;->o:Lz0/C0;

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final e(ZLgi/i;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object p2, p0, Lm0/q;->a:Ll0/m1;

    .line 2
    .line 3
    invoke-virtual {p2}, Ll0/m1;->d()Lk0/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-wide v0, v0, Lk0/b;->d:J

    .line 8
    .line 9
    invoke-static {v0, v1}, Lz1/W;->d(J)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-boolean v0, p0, Lm0/q;->e:Z

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p2}, Ll0/m1;->d()Lk0/b;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-wide v1, v0, Lk0/b;->d:J

    .line 24
    .line 25
    invoke-static {v1, v2}, Lz1/W;->g(J)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    iget-wide v2, v0, Lk0/b;->d:J

    .line 30
    .line 31
    invoke-static {v2, v3}, Lz1/W;->f(J)I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    iget-object v0, v0, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 36
    .line 37
    invoke-interface {v0, v1, v2}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    new-instance v1, Lz1/c;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-direct {v1, v0}, Lz1/c;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    invoke-virtual {p2}, Ll0/m1;->a()V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    const/4 v1, 0x0

    .line 57
    :cond_1
    :goto_0
    if-nez v1, :cond_2

    .line 58
    .line 59
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 60
    .line 61
    return-object p0

    .line 62
    :cond_2
    iget-object p0, p0, Lm0/q;->i:Lp1/l0;

    .line 63
    .line 64
    invoke-static {v1}, LR/a;->a(Lz1/c;)Lp1/j0;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-interface {p0, p1}, Lp1/l0;->a(Lp1/j0;)Lkotlin/Unit;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 73
    .line 74
    if-ne p0, p1, :cond_3

    .line 75
    .line 76
    return-object p0

    .line 77
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0
.end method

.method public final f(Lgi/i;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object p1, p0, Lm0/q;->a:Ll0/m1;

    .line 2
    .line 3
    invoke-virtual {p1}, Ll0/m1;->d()Lk0/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-wide v0, v0, Lk0/b;->d:J

    .line 8
    .line 9
    invoke-static {v0, v1}, Lz1/W;->d(J)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lm0/q;->m()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-boolean v0, p0, Lm0/q;->e:Z

    .line 22
    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1}, Ll0/m1;->d()Lk0/b;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-wide v1, v0, Lk0/b;->d:J

    .line 30
    .line 31
    invoke-static {v1, v2}, Lz1/W;->g(J)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    iget-wide v2, v0, Lk0/b;->d:J

    .line 36
    .line 37
    invoke-static {v2, v3}, Lz1/W;->f(J)I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    iget-object v0, v0, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 42
    .line 43
    invoke-interface {v0, v1, v2}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    new-instance v1, Lz1/c;

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-direct {v1, v0}, Lz1/c;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Ll0/m1;->c()V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    const/4 v1, 0x0

    .line 61
    :goto_0
    if-nez v1, :cond_1

    .line 62
    .line 63
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 64
    .line 65
    return-object p0

    .line 66
    :cond_1
    iget-object p0, p0, Lm0/q;->i:Lp1/l0;

    .line 67
    .line 68
    invoke-static {v1}, LR/a;->a(Lz1/c;)Lp1/j0;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-interface {p0, p1}, Lp1/l0;->a(Lp1/j0;)Lkotlin/Unit;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 77
    .line 78
    if-ne p0, p1, :cond_2

    .line 79
    .line 80
    return-object p0

    .line 81
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0
.end method

.method public final i(Li1/E;Lgi/i;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Lm0/u;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lm0/u;-><init>(Lm0/q;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p1, v0, p2}, Li1/E;->F0(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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

.method public final j(Z)Lm0/e;
    .locals 8

    .line 1
    iget-object v0, p0, Lm0/q;->a:Ll0/m1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ll0/m1;->d()Lk0/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lm0/q;->s:Lz0/C0;

    .line 8
    .line 9
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    iget-object v2, p0, Lm0/q;->r:Lz0/C0;

    .line 20
    .line 21
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Lm0/q$a;

    .line 26
    .line 27
    sget-object v3, Lm0/q$a;->None:Lm0/q$a;

    .line 28
    .line 29
    const/4 v4, 0x1

    .line 30
    const/4 v5, 0x0

    .line 31
    if-ne v2, v3, :cond_0

    .line 32
    .line 33
    move v2, v4

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move v2, v5

    .line 36
    :goto_0
    invoke-virtual {p0}, Lm0/q;->l()Lb0/F0;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    if-eqz v1, :cond_3

    .line 41
    .line 42
    if-eqz v2, :cond_3

    .line 43
    .line 44
    iget-wide v1, v0, Lk0/b;->d:J

    .line 45
    .line 46
    invoke-static {v1, v2}, Lz1/W;->d(J)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_3

    .line 51
    .line 52
    iget-object v1, v0, Lk0/b;->f:Lkotlin/Pair;

    .line 53
    .line 54
    if-nez v1, :cond_3

    .line 55
    .line 56
    iget-object v0, v0, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 57
    .line 58
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-lez v0, :cond_3

    .line 63
    .line 64
    sget-object v0, Lb0/F0;->Cursor:Lb0/F0;

    .line 65
    .line 66
    if-eq v3, v0, :cond_4

    .line 67
    .line 68
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    if-eqz v1, :cond_1

    .line 73
    .line 74
    invoke-virtual {v1}, LM0/g;->e()Loi/l;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    :goto_1
    move-object v2, v0

    .line 79
    goto :goto_2

    .line 80
    :cond_1
    const/4 v0, 0x0

    .line 81
    goto :goto_1

    .line 82
    :goto_2
    invoke-static {v1}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    :try_start_0
    invoke-virtual {p0}, Lm0/q;->k()LU0/d;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v0}, LU0/d;->c()J

    .line 91
    .line 92
    .line 93
    move-result-wide v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 94
    invoke-static {v1, v3, v2}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Lm0/q;->q()Lm1/A;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    if-eqz v0, :cond_2

    .line 102
    .line 103
    invoke-static {v0}, Lp0/Y;->b(Lm1/A;)LU0/d;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-static {v6, v7, v0}, Lp0/Y;->a(JLU0/d;)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    goto :goto_3

    .line 112
    :cond_2
    move v0, v5

    .line 113
    :goto_3
    if-eqz v0, :cond_3

    .line 114
    .line 115
    goto :goto_4

    .line 116
    :catchall_0
    move-exception v0

    .line 117
    move-object p0, v0

    .line 118
    invoke-static {v1, v3, v2}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 119
    .line 120
    .line 121
    throw p0

    .line 122
    :cond_3
    move v4, v5

    .line 123
    :cond_4
    :goto_4
    if-nez v4, :cond_5

    .line 124
    .line 125
    sget-object p0, Lm0/e;->f:Lm0/e;

    .line 126
    .line 127
    return-object p0

    .line 128
    :cond_5
    new-instance v0, Lm0/e;

    .line 129
    .line 130
    if-eqz p1, :cond_6

    .line 131
    .line 132
    invoke-virtual {p0}, Lm0/q;->k()LU0/d;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    invoke-virtual {p0}, LU0/d;->c()J

    .line 137
    .line 138
    .line 139
    move-result-wide p0

    .line 140
    :goto_5
    move-wide v2, p0

    .line 141
    goto :goto_6

    .line 142
    :cond_6
    const-wide p0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    goto :goto_5

    .line 148
    :goto_6
    sget-object v5, LK1/g;->Ltr:LK1/g;

    .line 149
    .line 150
    const/4 v1, 0x1

    .line 151
    const/4 v4, 0x0

    .line 152
    const/4 v6, 0x0

    .line 153
    invoke-direct/range {v0 .. v6}, Lm0/e;-><init>(ZJFLK1/g;Z)V

    .line 154
    .line 155
    .line 156
    return-object v0
.end method

.method public final k()LU0/d;
    .locals 2

    .line 1
    iget-object v0, p0, Lm0/q;->b:Ll0/l1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ll0/l1;->c()Lz1/Q;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object p0, LU0/d;->e:LU0/d;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object v1, p0, Lm0/q;->a:Ll0/m1;

    .line 13
    .line 14
    invoke-virtual {v1}, Ll0/m1;->d()Lk0/b;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p0, v0, v1}, Lm0/q;->c(Lz1/Q;Lk0/b;)LU0/d;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public final l()Lb0/F0;
    .locals 0

    .line 1
    iget-object p0, p0, Lm0/q;->q:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lb0/F0;

    .line 8
    .line 9
    return-object p0
.end method

.method public final m()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lm0/q;->j:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public final n()J
    .locals 9

    .line 1
    iget-object v0, p0, Lm0/q;->p:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, LU0/c;

    .line 8
    .line 9
    iget-wide v1, v1, LU0/c;->a:J

    .line 10
    .line 11
    const-wide v3, 0x7fffffff7fffffffL

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    and-long/2addr v1, v3

    .line 17
    const-wide v5, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    cmp-long v1, v1, v5

    .line 23
    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    return-wide v5

    .line 27
    :cond_0
    iget-object v1, p0, Lm0/q;->o:Lz0/C0;

    .line 28
    .line 29
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, LU0/c;

    .line 34
    .line 35
    iget-wide v7, v2, LU0/c;->a:J

    .line 36
    .line 37
    and-long v2, v7, v3

    .line 38
    .line 39
    cmp-long v2, v2, v5

    .line 40
    .line 41
    if-nez v2, :cond_1

    .line 42
    .line 43
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, LU0/c;

    .line 48
    .line 49
    iget-wide v0, v0, LU0/c;->a:J

    .line 50
    .line 51
    iget-object p0, p0, Lm0/q;->b:Ll0/l1;

    .line 52
    .line 53
    invoke-static {p0, v0, v1}, Lcom/apple/android/music/library3/N0;->f(Ll0/l1;J)J

    .line 54
    .line 55
    .line 56
    move-result-wide v0

    .line 57
    return-wide v0

    .line 58
    :cond_1
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, LU0/c;

    .line 63
    .line 64
    iget-wide v2, v0, LU0/c;->a:J

    .line 65
    .line 66
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, LU0/c;

    .line 71
    .line 72
    iget-wide v0, v0, LU0/c;->a:J

    .line 73
    .line 74
    invoke-virtual {p0}, Lm0/q;->q()Lm1/A;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    if-eqz p0, :cond_2

    .line 79
    .line 80
    const-wide/16 v4, 0x0

    .line 81
    .line 82
    invoke-interface {p0, v4, v5}, Lm1/A;->p(J)J

    .line 83
    .line 84
    .line 85
    move-result-wide v5

    .line 86
    :cond_2
    invoke-static {v0, v1, v5, v6}, LU0/c;->e(JJ)J

    .line 87
    .line 88
    .line 89
    move-result-wide v0

    .line 90
    invoke-static {v2, v3, v0, v1}, LU0/c;->f(JJ)J

    .line 91
    .line 92
    .line 93
    move-result-wide v0

    .line 94
    return-wide v0
.end method

.method public final o(Z)J
    .locals 5

    .line 1
    iget-object v0, p0, Lm0/q;->b:Ll0/l1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ll0/l1;->c()Lz1/Q;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-wide/16 p0, 0x0

    .line 10
    .line 11
    return-wide p0

    .line 12
    :cond_0
    iget-object p0, p0, Lm0/q;->a:Ll0/m1;

    .line 13
    .line 14
    invoke-virtual {p0}, Ll0/m1;->d()Lk0/b;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    iget-wide v1, p0, Lk0/b;->d:J

    .line 19
    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    sget p0, Lz1/W;->c:I

    .line 23
    .line 24
    const/16 p0, 0x20

    .line 25
    .line 26
    shr-long v3, v1, p0

    .line 27
    .line 28
    :goto_0
    long-to-int p0, v3

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    sget p0, Lz1/W;->c:I

    .line 31
    .line 32
    const-wide v3, 0xffffffffL

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    and-long/2addr v3, v1

    .line 38
    goto :goto_0

    .line 39
    :goto_1
    invoke-static {v1, v2}, Lz1/W;->h(J)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    invoke-static {v0, p0, p1, v1}, Lcom/apple/android/music/library3/N0;->h(Lz1/Q;IZZ)J

    .line 44
    .line 45
    .line 46
    move-result-wide p0

    .line 47
    return-wide p0
.end method

.method public final p(ZZ)Lm0/e;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    sget-object v1, Lb0/F0;->SelectionStart:Lb0/F0;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object v1, Lb0/F0;->SelectionEnd:Lb0/F0;

    .line 9
    .line 10
    :goto_0
    iget-object v2, v0, Lm0/q;->b:Ll0/l1;

    .line 11
    .line 12
    invoke-virtual {v2}, Ll0/l1;->c()Lz1/Q;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    sget-object v0, Lm0/e;->f:Lm0/e;

    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_1
    iget-object v3, v0, Lm0/q;->a:Ll0/m1;

    .line 22
    .line 23
    invoke-virtual {v3}, Ll0/m1;->d()Lk0/b;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    iget-wide v4, v4, Lk0/b;->d:J

    .line 28
    .line 29
    invoke-static {v4, v5}, Lz1/W;->d(J)Z

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    if-eqz v6, :cond_2

    .line 34
    .line 35
    sget-object v0, Lm0/e;->f:Lm0/e;

    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_2
    invoke-virtual/range {p0 .. p1}, Lm0/q;->o(Z)J

    .line 39
    .line 40
    .line 41
    move-result-wide v6

    .line 42
    iget-object v8, v0, Lm0/q;->r:Lz0/C0;

    .line 43
    .line 44
    invoke-virtual {v8}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v8

    .line 48
    check-cast v8, Lm0/q$a;

    .line 49
    .line 50
    sget-object v9, Lm0/q$a;->None:Lm0/q$a;

    .line 51
    .line 52
    const/4 v10, 0x0

    .line 53
    const/4 v11, 0x1

    .line 54
    if-ne v8, v9, :cond_5

    .line 55
    .line 56
    invoke-virtual {v0}, Lm0/q;->l()Lb0/F0;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    if-eq v8, v1, :cond_4

    .line 61
    .line 62
    invoke-virtual {v0}, Lm0/q;->q()Lm1/A;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    invoke-static {v1}, Lp0/Y;->b(Lm1/A;)LU0/d;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-static {v6, v7, v1}, Lp0/Y;->a(JLU0/d;)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    goto :goto_1

    .line 77
    :cond_3
    move v1, v10

    .line 78
    :goto_1
    if-eqz v1, :cond_5

    .line 79
    .line 80
    :cond_4
    move v1, v11

    .line 81
    goto :goto_2

    .line 82
    :cond_5
    move v1, v10

    .line 83
    :goto_2
    if-nez v1, :cond_6

    .line 84
    .line 85
    sget-object v0, Lm0/e;->f:Lm0/e;

    .line 86
    .line 87
    return-object v0

    .line 88
    :cond_6
    invoke-virtual {v3}, Ll0/m1;->d()Lk0/b;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    iget-object v1, v1, Lk0/b;->f:Lkotlin/Pair;

    .line 93
    .line 94
    if-nez v1, :cond_7

    .line 95
    .line 96
    move v1, v11

    .line 97
    goto :goto_3

    .line 98
    :cond_7
    move v1, v10

    .line 99
    :goto_3
    if-nez v1, :cond_8

    .line 100
    .line 101
    sget-object v0, Lm0/e;->f:Lm0/e;

    .line 102
    .line 103
    return-object v0

    .line 104
    :cond_8
    const-wide v8, 0xffffffffL

    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    const/16 v1, 0x20

    .line 110
    .line 111
    if-eqz p1, :cond_9

    .line 112
    .line 113
    shr-long v10, v4, v1

    .line 114
    .line 115
    long-to-int v3, v10

    .line 116
    goto :goto_4

    .line 117
    :cond_9
    and-long v12, v4, v8

    .line 118
    .line 119
    long-to-int v3, v12

    .line 120
    sub-int/2addr v3, v11

    .line 121
    invoke-static {v3, v10}, Ljava/lang/Math;->max(II)I

    .line 122
    .line 123
    .line 124
    move-result v3

    .line 125
    :goto_4
    invoke-virtual {v2, v3}, Lz1/Q;->a(I)LK1/g;

    .line 126
    .line 127
    .line 128
    move-result-object v15

    .line 129
    invoke-static {v4, v5}, Lz1/W;->h(J)Z

    .line 130
    .line 131
    .line 132
    move-result v16

    .line 133
    if-eqz p2, :cond_b

    .line 134
    .line 135
    invoke-virtual {v0}, Lm0/q;->q()Lm1/A;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    if-eqz v0, :cond_a

    .line 140
    .line 141
    invoke-static {v0}, Lp0/Y;->b(Lm1/A;)LU0/d;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-static {v6, v7, v0}, Lcom/apple/android/music/library3/N0;->e(JLU0/d;)J

    .line 146
    .line 147
    .line 148
    move-result-wide v6

    .line 149
    :cond_a
    :goto_5
    move-wide v12, v6

    .line 150
    goto :goto_6

    .line 151
    :cond_b
    const-wide v6, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    goto :goto_5

    .line 157
    :goto_6
    if-eqz p1, :cond_c

    .line 158
    .line 159
    shr-long v0, v4, v1

    .line 160
    .line 161
    :goto_7
    long-to-int v0, v0

    .line 162
    goto :goto_8

    .line 163
    :cond_c
    and-long v0, v4, v8

    .line 164
    .line 165
    goto :goto_7

    .line 166
    :goto_8
    new-instance v10, Lm0/e;

    .line 167
    .line 168
    invoke-static {v2, v0}, Lb0/N1;->a(Lz1/Q;I)F

    .line 169
    .line 170
    .line 171
    move-result v14

    .line 172
    const/4 v11, 0x1

    .line 173
    invoke-direct/range {v10 .. v16}, Lm0/e;-><init>(ZJFLK1/g;Z)V

    .line 174
    .line 175
    .line 176
    return-object v10
.end method

.method public final q()Lm1/A;
    .locals 1

    .line 1
    iget-object p0, p0, Lm0/q;->b:Ll0/l1;

    .line 2
    .line 3
    invoke-virtual {p0}, Ll0/l1;->e()Lm1/A;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-interface {p0}, Lm1/A;->b()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public final r()V
    .locals 8

    .line 1
    iget-object v1, p0, Lm0/q;->h:Lp0/s;

    .line 2
    .line 3
    if-nez v1, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lm0/q;->a:Ll0/m1;

    .line 7
    .line 8
    invoke-virtual {v0}, Ll0/m1;->d()Lk0/b;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    iget-object v2, v2, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 13
    .line 14
    invoke-virtual {v0}, Ll0/m1;->d()Lk0/b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-wide v3, v0, Lk0/b;->d:J

    .line 19
    .line 20
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-lez v0, :cond_1

    .line 25
    .line 26
    invoke-static {v3, v4}, Lz1/W;->d(J)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    sget-object v7, LNj/I;->UNDISPATCHED:LNj/I;

    .line 33
    .line 34
    new-instance v0, Lm0/q$e;

    .line 35
    .line 36
    const/4 v6, 0x0

    .line 37
    move-object v5, p0

    .line 38
    invoke-direct/range {v0 .. v6}, Lm0/q$e;-><init>(Lp0/s;Ljava/lang/CharSequence;JLm0/q;Lkotlin/coroutines/Continuation;)V

    .line 39
    .line 40
    .line 41
    iget-object p0, v5, Lm0/q;->g:LNj/G;

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    const/4 v2, 0x1

    .line 45
    invoke-static {p0, v1, v7, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 46
    .line 47
    .line 48
    :cond_1
    :goto_0
    return-void
.end method

.method public final s(Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p1, Lm0/y;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lm0/y;

    .line 7
    .line 8
    iget v1, v0, Lm0/y;->d:I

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
    iput v1, v0, Lm0/y;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lm0/y;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lm0/y;-><init>(Lm0/q;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lm0/y;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lm0/y;->d:I

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_4

    .line 35
    .line 36
    if-eq v2, v5, :cond_3

    .line 37
    .line 38
    if-eq v2, v4, :cond_2

    .line 39
    .line 40
    if-ne v2, v3, :cond_1

    .line 41
    .line 42
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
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
    iget-object v2, v0, Lm0/y;->a:LM/a;

    .line 55
    .line 56
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    goto :goto_5

    .line 64
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Lm0/q;->n:LQ9/f;

    .line 68
    .line 69
    if-eqz p1, :cond_9

    .line 70
    .line 71
    iget-object p1, p1, LQ9/f;->b:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast p1, Ll0/b1;

    .line 74
    .line 75
    invoke-static {p1}, LM/c;->a(Ln1/f;)LM/a;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    if-nez v2, :cond_5

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_5
    iget-object p1, p0, Lm0/q;->i:Lp1/l0;

    .line 83
    .line 84
    iput-object v2, v0, Lm0/y;->a:LM/a;

    .line 85
    .line 86
    iput v4, v0, Lm0/y;->d:I

    .line 87
    .line 88
    invoke-interface {p1}, Lp1/l0;->b()Lp1/j0;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    if-ne p1, v1, :cond_6

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_6
    :goto_1
    check-cast p1, Lp1/j0;

    .line 96
    .line 97
    const/4 v4, 0x0

    .line 98
    if-nez p1, :cond_8

    .line 99
    .line 100
    iput-object v4, v0, Lm0/y;->a:LM/a;

    .line 101
    .line 102
    iput v3, v0, Lm0/y;->d:I

    .line 103
    .line 104
    invoke-virtual {p0, v0}, Lm0/q;->t(Lgi/c;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    if-ne p0, v1, :cond_7

    .line 109
    .line 110
    goto :goto_4

    .line 111
    :cond_7
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 112
    .line 113
    return-object p0

    .line 114
    :cond_8
    iget-object p0, p1, Lp1/j0;->a:Landroid/content/ClipData;

    .line 115
    .line 116
    invoke-virtual {p0}, Landroid/content/ClipData;->getDescription()Landroid/content/ClipDescription;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v2}, LM/a;->a()LL/b;

    .line 120
    .line 121
    .line 122
    throw v4

    .line 123
    :cond_9
    :goto_3
    iput v5, v0, Lm0/y;->d:I

    .line 124
    .line 125
    invoke-virtual {p0, v0}, Lm0/q;->t(Lgi/c;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    if-ne p0, v1, :cond_a

    .line 130
    .line 131
    :goto_4
    return-object v1

    .line 132
    :cond_a
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 133
    .line 134
    return-object p0
.end method

.method public final t(Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p1, Lm0/z;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lm0/z;

    .line 7
    .line 8
    iget v1, v0, Lm0/z;->c:I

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
    iput v1, v0, Lm0/z;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lm0/z;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lm0/z;-><init>(Lm0/q;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lm0/z;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lm0/z;->c:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v5, :cond_2

    .line 37
    .line 38
    if-ne v2, v4, :cond_1

    .line 39
    .line 40
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_4

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lm0/q;->i:Lp1/l0;

    .line 60
    .line 61
    iput v5, v0, Lm0/z;->c:I

    .line 62
    .line 63
    invoke-interface {p1}, Lp1/l0;->b()Lp1/j0;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    if-ne p1, v1, :cond_4

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_4
    :goto_1
    check-cast p1, Lp1/j0;

    .line 71
    .line 72
    if-eqz p1, :cond_8

    .line 73
    .line 74
    iput v4, v0, Lm0/z;->c:I

    .line 75
    .line 76
    iget-object p1, p1, Lp1/j0;->a:Landroid/content/ClipData;

    .line 77
    .line 78
    invoke-virtual {p1, v3}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-eqz p1, :cond_5

    .line 83
    .line 84
    invoke-virtual {p1}, Landroid/content/ClipData$Item;->getText()Ljava/lang/CharSequence;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    if-eqz p1, :cond_5

    .line 89
    .line 90
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    goto :goto_2

    .line 95
    :cond_5
    const/4 p1, 0x0

    .line 96
    :goto_2
    if-ne p1, v1, :cond_6

    .line 97
    .line 98
    :goto_3
    return-object v1

    .line 99
    :cond_6
    :goto_4
    check-cast p1, Ljava/lang/String;

    .line 100
    .line 101
    if-nez p1, :cond_7

    .line 102
    .line 103
    goto :goto_5

    .line 104
    :cond_7
    sget-object v0, Ln0/c;->NeverMerge:Ln0/c;

    .line 105
    .line 106
    const/16 v1, 0xa

    .line 107
    .line 108
    iget-object p0, p0, Lm0/q;->a:Ll0/m1;

    .line 109
    .line 110
    invoke-static {p0, p1, v0, v3, v1}, Ll0/m1;->h(Ll0/m1;Ljava/lang/CharSequence;Ln0/c;ZI)V

    .line 111
    .line 112
    .line 113
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 114
    .line 115
    return-object p0

    .line 116
    :cond_8
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 117
    .line 118
    return-object p0
.end method

.method public final u(J)Z
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    iget-object v3, v0, Lm0/q;->b:Ll0/l1;

    .line 6
    .line 7
    invoke-virtual {v3}, Ll0/l1;->c()Lz1/Q;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    const/4 v4, 0x0

    .line 12
    if-nez v3, :cond_0

    .line 13
    .line 14
    :goto_0
    move v10, v4

    .line 15
    goto/16 :goto_a

    .line 16
    .line 17
    :cond_0
    iget-object v5, v3, Lz1/Q;->b:Lz1/s;

    .line 18
    .line 19
    invoke-virtual {v5, v1, v2}, Lz1/s;->g(J)I

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    const/4 v6, -0x1

    .line 24
    if-ne v5, v6, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    iget-object v0, v0, Lm0/q;->a:Ll0/m1;

    .line 28
    .line 29
    iget-object v6, v0, Ll0/m1;->d:Lz0/M;

    .line 30
    .line 31
    const/4 v7, 0x0

    .line 32
    if-eqz v6, :cond_2

    .line 33
    .line 34
    invoke-virtual {v6}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    check-cast v6, Ll0/m1$b;

    .line 39
    .line 40
    if-eqz v6, :cond_2

    .line 41
    .line 42
    iget-object v6, v6, Ll0/m1$b;->b:Ll0/D0;

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    move-object v6, v7

    .line 46
    :goto_1
    if-eqz v6, :cond_3

    .line 47
    .line 48
    invoke-virtual {v6, v5, v4}, Ll0/D0;->a(IZ)J

    .line 49
    .line 50
    .line 51
    move-result-wide v5

    .line 52
    goto :goto_2

    .line 53
    :cond_3
    invoke-static {v5, v5}, LNj/u0;->d(II)J

    .line 54
    .line 55
    .line 56
    move-result-wide v5

    .line 57
    :goto_2
    invoke-virtual {v0, v5, v6}, Ll0/m1;->f(J)J

    .line 58
    .line 59
    .line 60
    move-result-wide v8

    .line 61
    invoke-static {v5, v6}, Lz1/W;->d(J)Z

    .line 62
    .line 63
    .line 64
    move-result v10

    .line 65
    if-eqz v10, :cond_4

    .line 66
    .line 67
    invoke-static {v8, v9}, Lz1/W;->d(J)Z

    .line 68
    .line 69
    .line 70
    move-result v10

    .line 71
    if-eqz v10, :cond_4

    .line 72
    .line 73
    sget-object v10, Ll0/s0;->Untransformed:Ll0/s0;

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_4
    invoke-static {v5, v6}, Lz1/W;->d(J)Z

    .line 77
    .line 78
    .line 79
    move-result v10

    .line 80
    if-nez v10, :cond_5

    .line 81
    .line 82
    invoke-static {v8, v9}, Lz1/W;->d(J)Z

    .line 83
    .line 84
    .line 85
    move-result v10

    .line 86
    if-nez v10, :cond_5

    .line 87
    .line 88
    sget-object v10, Ll0/s0;->Replacement:Ll0/s0;

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_5
    invoke-static {v5, v6}, Lz1/W;->d(J)Z

    .line 92
    .line 93
    .line 94
    move-result v10

    .line 95
    if-eqz v10, :cond_6

    .line 96
    .line 97
    invoke-static {v8, v9}, Lz1/W;->d(J)Z

    .line 98
    .line 99
    .line 100
    move-result v10

    .line 101
    if-nez v10, :cond_6

    .line 102
    .line 103
    sget-object v10, Ll0/s0;->Insertion:Ll0/s0;

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_6
    sget-object v10, Ll0/s0;->Deletion:Ll0/s0;

    .line 107
    .line 108
    :goto_3
    sget-object v11, Lm0/q$d;->a:[I

    .line 109
    .line 110
    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    .line 111
    .line 112
    .line 113
    move-result v10

    .line 114
    aget v10, v11, v10

    .line 115
    .line 116
    const/4 v11, 0x1

    .line 117
    const/16 v12, 0x20

    .line 118
    .line 119
    if-eq v10, v11, :cond_d

    .line 120
    .line 121
    const/4 v13, 0x2

    .line 122
    if-eq v10, v13, :cond_d

    .line 123
    .line 124
    const/4 v13, 0x3

    .line 125
    const-wide v14, 0xffffffffL

    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    if-eq v10, v13, :cond_a

    .line 131
    .line 132
    const/4 v13, 0x4

    .line 133
    if-ne v10, v13, :cond_9

    .line 134
    .line 135
    move v10, v4

    .line 136
    move-wide/from16 v16, v5

    .line 137
    .line 138
    shr-long v4, v8, v12

    .line 139
    .line 140
    long-to-int v4, v4

    .line 141
    invoke-virtual {v3, v4}, Lz1/Q;->c(I)LU0/d;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    and-long v5, v8, v14

    .line 146
    .line 147
    long-to-int v5, v5

    .line 148
    invoke-virtual {v3, v5}, Lz1/Q;->c(I)LU0/d;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    invoke-static {v1, v2, v4}, LO2/j;->e(JLU0/d;)F

    .line 153
    .line 154
    .line 155
    move-result v4

    .line 156
    invoke-static {v1, v2, v3}, LO2/j;->e(JLU0/d;)F

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    cmpg-float v1, v4, v1

    .line 161
    .line 162
    if-nez v1, :cond_7

    .line 163
    .line 164
    goto :goto_6

    .line 165
    :cond_7
    if-gez v1, :cond_8

    .line 166
    .line 167
    :goto_4
    shr-long v1, v16, v12

    .line 168
    .line 169
    :goto_5
    long-to-int v1, v1

    .line 170
    goto :goto_9

    .line 171
    :cond_8
    :goto_6
    and-long v1, v16, v14

    .line 172
    .line 173
    goto :goto_5

    .line 174
    :cond_9
    new-instance v0, Lai/n;

    .line 175
    .line 176
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 177
    .line 178
    .line 179
    throw v0

    .line 180
    :cond_a
    move v10, v4

    .line 181
    move-wide/from16 v16, v5

    .line 182
    .line 183
    shr-long v4, v8, v12

    .line 184
    .line 185
    long-to-int v4, v4

    .line 186
    invoke-virtual {v3, v4}, Lz1/Q;->c(I)LU0/d;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    and-long v5, v8, v14

    .line 191
    .line 192
    long-to-int v5, v5

    .line 193
    invoke-virtual {v3, v5}, Lz1/Q;->c(I)LU0/d;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    invoke-static {v1, v2, v4}, LO2/j;->e(JLU0/d;)F

    .line 198
    .line 199
    .line 200
    move-result v4

    .line 201
    invoke-static {v1, v2, v3}, LO2/j;->e(JLU0/d;)F

    .line 202
    .line 203
    .line 204
    move-result v1

    .line 205
    cmpg-float v1, v4, v1

    .line 206
    .line 207
    if-nez v1, :cond_b

    .line 208
    .line 209
    goto :goto_8

    .line 210
    :cond_b
    if-gez v1, :cond_c

    .line 211
    .line 212
    new-instance v1, Ll0/G0;

    .line 213
    .line 214
    sget-object v2, Ll0/p1;->Start:Ll0/p1;

    .line 215
    .line 216
    invoke-direct {v1, v2, v2}, Ll0/G0;-><init>(Ll0/p1;Ll0/p1;)V

    .line 217
    .line 218
    .line 219
    :goto_7
    move-object v7, v1

    .line 220
    goto :goto_4

    .line 221
    :cond_c
    :goto_8
    new-instance v1, Ll0/G0;

    .line 222
    .line 223
    sget-object v2, Ll0/p1;->End:Ll0/p1;

    .line 224
    .line 225
    invoke-direct {v1, v2, v2}, Ll0/G0;-><init>(Ll0/p1;Ll0/p1;)V

    .line 226
    .line 227
    .line 228
    goto :goto_7

    .line 229
    :cond_d
    move v10, v4

    .line 230
    move-wide/from16 v16, v5

    .line 231
    .line 232
    goto :goto_4

    .line 233
    :goto_9
    invoke-static {v1, v1}, LNj/u0;->d(II)J

    .line 234
    .line 235
    .line 236
    move-result-wide v1

    .line 237
    iget-object v3, v0, Ll0/m1;->a:Lk0/e;

    .line 238
    .line 239
    invoke-virtual {v3}, Lk0/e;->b()Lk0/b;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    iget-wide v3, v3, Lk0/b;->d:J

    .line 244
    .line 245
    invoke-static {v1, v2, v3, v4}, Lz1/W;->c(JJ)Z

    .line 246
    .line 247
    .line 248
    move-result v3

    .line 249
    iget-object v4, v0, Ll0/m1;->e:Lz0/C0;

    .line 250
    .line 251
    if-eqz v3, :cond_f

    .line 252
    .line 253
    if-eqz v7, :cond_e

    .line 254
    .line 255
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    check-cast v3, Ll0/G0;

    .line 260
    .line 261
    invoke-virtual {v7, v3}, Ll0/G0;->equals(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v3

    .line 265
    if-eqz v3, :cond_f

    .line 266
    .line 267
    :cond_e
    :goto_a
    return v10

    .line 268
    :cond_f
    invoke-virtual {v0, v1, v2}, Ll0/m1;->k(J)V

    .line 269
    .line 270
    .line 271
    if-eqz v7, :cond_10

    .line 272
    .line 273
    invoke-virtual {v4, v7}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 274
    .line 275
    .line 276
    :cond_10
    return v11
.end method

.method public final v(Z)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, Lm0/q;->s:Lz0/C0;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final w(Lm0/L;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lm0/q;->t:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final x(Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p1, Lm0/B;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lm0/B;

    .line 7
    .line 8
    iget v1, v0, Lm0/B;->c:I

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
    iput v1, v0, Lm0/B;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lm0/B;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lm0/B;-><init>(Lm0/q;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lm0/B;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lm0/B;->c:I

    .line 30
    .line 31
    iget-object v3, p0, Lm0/q;->f:Lh0/q;

    .line 32
    .line 33
    iget-object v4, p0, Lm0/q;->t:Lz0/C0;

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x1

    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    if-ne v2, v6, :cond_1

    .line 40
    .line 41
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    :try_start_1
    new-instance p1, Lm0/C;

    .line 59
    .line 60
    const/4 v2, 0x0

    .line 61
    invoke-direct {p1, p0, v2}, Lm0/C;-><init>(Lm0/q;Lkotlin/coroutines/Continuation;)V

    .line 62
    .line 63
    .line 64
    iput v6, v0, Lm0/B;->c:I

    .line 65
    .line 66
    invoke-static {p1, v0}, LNj/H;->e(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-ne p1, v1, :cond_3

    .line 71
    .line 72
    return-object v1

    .line 73
    :cond_3
    :goto_1
    check-cast p1, LNj/r0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 74
    .line 75
    invoke-virtual {p0, v5}, Lm0/q;->v(Z)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    check-cast p0, Lm0/L;

    .line 83
    .line 84
    sget-object p1, Lm0/L;->None:Lm0/L;

    .line 85
    .line 86
    if-eq p0, p1, :cond_4

    .line 87
    .line 88
    invoke-virtual {v3}, Lh0/q;->a()V

    .line 89
    .line 90
    .line 91
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    .line 93
    return-object p0

    .line 94
    :goto_2
    invoke-virtual {p0, v5}, Lm0/q;->v(Z)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    check-cast p0, Lm0/L;

    .line 102
    .line 103
    sget-object v0, Lm0/L;->None:Lm0/L;

    .line 104
    .line 105
    if-eq p0, v0, :cond_5

    .line 106
    .line 107
    invoke-virtual {v3}, Lh0/q;->a()V

    .line 108
    .line 109
    .line 110
    :cond_5
    throw p1
.end method

.method public final y()Lkotlin/Unit;
    .locals 2

    .line 1
    iget-object p0, p0, Lm0/q;->z:Lm0/a;

    .line 2
    .line 3
    iget-object v0, p0, Lm0/a;->a:Lp1/l0;

    .line 4
    .line 5
    invoke-interface {v0}, Lp1/l0;->c()Landroid/content/ClipboardManager;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroid/content/ClipboardManager;->hasPrimaryClip()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iput-boolean v1, p0, Lm0/a;->b:Z

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Lp1/l0;->c()Landroid/content/ClipboardManager;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroid/content/ClipboardManager;->getPrimaryClipDescription()Landroid/content/ClipDescription;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const-string v1, "text/*"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/content/ClipDescription;->hasMimeType(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/4 v1, 0x1

    .line 34
    if-ne v0, v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v1, 0x0

    .line 38
    :goto_0
    iput-boolean v1, p0, Lm0/a;->c:Z

    .line 39
    .line 40
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 43
    .line 44
    return-object p0
.end method

.method public final z(Lb0/F0;J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lm0/q;->q:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, LU0/c;

    .line 7
    .line 8
    invoke-direct {p1, p2, p3}, LU0/c;-><init>(J)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lm0/q;->p:Lz0/C0;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
