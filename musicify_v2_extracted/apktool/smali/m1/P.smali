.class public final Lm1/P;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm1/P$a;,
        Lm1/P$b;,
        Lm1/P$c;
    }
.end annotation


# instance fields
.field public H:I

.field public L:I

.field public final M:Ljava/lang/String;

.field public final a:Lo1/E;

.field public b:Lz0/x;

.field public c:Lm1/O0;

.field public d:I

.field public e:I

.field public final f:LF/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/K<",
            "Lo1/E;",
            "Lm1/P$b;",
            ">;"
        }
    .end annotation
.end field

.field public final g:LF/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/K<",
            "Ljava/lang/Object;",
            "Lo1/E;",
            ">;"
        }
    .end annotation
.end field

.field public final h:Lm1/P$c;

.field public final j:Lm1/P$a;

.field public final k:LF/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/K<",
            "Ljava/lang/Object;",
            "Lo1/E;",
            ">;"
        }
    .end annotation
.end field

.field public final l:Lm1/O0$a;

.field public final x:LF/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/K<",
            "Ljava/lang/Object;",
            "Lm1/M0$b;",
            ">;"
        }
    .end annotation
.end field

.field public final y:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lo1/E;Lm1/O0;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm1/P;->a:Lo1/E;

    .line 5
    .line 6
    iput-object p2, p0, Lm1/P;->c:Lm1/O0;

    .line 7
    .line 8
    invoke-static {}, LF/W;->b()LF/K;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lm1/P;->f:LF/K;

    .line 13
    .line 14
    invoke-static {}, LF/W;->b()LF/K;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lm1/P;->g:LF/K;

    .line 19
    .line 20
    new-instance p1, Lm1/P$c;

    .line 21
    .line 22
    invoke-direct {p1, p0}, Lm1/P$c;-><init>(Lm1/P;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lm1/P;->h:Lm1/P$c;

    .line 26
    .line 27
    new-instance p1, Lm1/P$a;

    .line 28
    .line 29
    invoke-direct {p1, p0}, Lm1/P$a;-><init>(Lm1/P;)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lm1/P;->j:Lm1/P$a;

    .line 33
    .line 34
    invoke-static {}, LF/W;->b()LF/K;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lm1/P;->k:LF/K;

    .line 39
    .line 40
    new-instance p1, Lm1/O0$a;

    .line 41
    .line 42
    const/4 p2, 0x0

    .line 43
    invoke-direct {p1, p2}, Lm1/O0$a;-><init>(I)V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, Lm1/P;->l:Lm1/O0$a;

    .line 47
    .line 48
    invoke-static {}, LF/W;->b()LF/K;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iput-object p1, p0, Lm1/P;->x:LF/K;

    .line 53
    .line 54
    new-instance p1, LB0/c;

    .line 55
    .line 56
    const/16 v0, 0x10

    .line 57
    .line 58
    new-array v0, v0, [Ljava/lang/Object;

    .line 59
    .line 60
    invoke-direct {p1, p2, v0}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iput-object p1, p0, Lm1/P;->y:LB0/c;

    .line 64
    .line 65
    const-string p1, "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve \'match parent\' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement."

    .line 66
    .line 67
    iput-object p1, p0, Lm1/P;->M:Ljava/lang/String;

    .line 68
    .line 69
    return-void
.end method

.method public static final b(Lm1/P;Ljava/lang/Object;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lm1/P;->i()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lm1/P;->k:LF/K;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, LF/K;->k(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lo1/E;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    iget-object v2, p0, Lm1/P;->a:Lo1/E;

    .line 14
    .line 15
    if-eqz v0, :cond_3

    .line 16
    .line 17
    iget v3, p0, Lm1/P;->L:I

    .line 18
    .line 19
    if-lez v3, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const-string v3, "No pre-composed items to dispose"

    .line 23
    .line 24
    invoke-static {v3}, Ll1/a;->b(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    invoke-virtual {v2}, Lo1/E;->B()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    check-cast v3, LB0/c$a;

    .line 32
    .line 33
    iget-object v3, v3, LB0/c$a;->a:LB0/c;

    .line 34
    .line 35
    invoke-virtual {v3, v0}, LB0/c;->r(Ljava/lang/Object;)I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    invoke-virtual {v2}, Lo1/E;->B()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    check-cast v4, LB0/c$a;

    .line 44
    .line 45
    iget-object v4, v4, LB0/c$a;->a:LB0/c;

    .line 46
    .line 47
    iget v4, v4, LB0/c;->c:I

    .line 48
    .line 49
    iget v5, p0, Lm1/P;->L:I

    .line 50
    .line 51
    sub-int/2addr v4, v5

    .line 52
    if-lt v3, v4, :cond_1

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    const-string v4, "Item is not in pre-composed item range"

    .line 56
    .line 57
    invoke-static {v4}, Ll1/a;->b(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    :goto_1
    iget v4, p0, Lm1/P;->H:I

    .line 61
    .line 62
    add-int/2addr v4, v1

    .line 63
    iput v4, p0, Lm1/P;->H:I

    .line 64
    .line 65
    iget v4, p0, Lm1/P;->L:I

    .line 66
    .line 67
    add-int/lit8 v4, v4, -0x1

    .line 68
    .line 69
    iput v4, p0, Lm1/P;->L:I

    .line 70
    .line 71
    iget-object v4, p0, Lm1/P;->f:LF/K;

    .line 72
    .line 73
    invoke-virtual {v4, v0}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Lm1/P$b;

    .line 78
    .line 79
    if-eqz v0, :cond_2

    .line 80
    .line 81
    invoke-static {v0}, Lm1/P;->d(Lm1/P$b;)V

    .line 82
    .line 83
    .line 84
    :cond_2
    invoke-virtual {v2}, Lo1/E;->B()Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, LB0/c$a;

    .line 89
    .line 90
    iget-object v0, v0, LB0/c$a;->a:LB0/c;

    .line 91
    .line 92
    iget v0, v0, LB0/c;->c:I

    .line 93
    .line 94
    iget v4, p0, Lm1/P;->L:I

    .line 95
    .line 96
    sub-int/2addr v0, v4

    .line 97
    iget v4, p0, Lm1/P;->H:I

    .line 98
    .line 99
    sub-int/2addr v0, v4

    .line 100
    invoke-virtual {p0, v3, v0}, Lm1/P;->k(II)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0, v0}, Lm1/P;->h(I)V

    .line 104
    .line 105
    .line 106
    :cond_3
    iget-object p0, p0, Lm1/P;->y:LB0/c;

    .line 107
    .line 108
    invoke-virtual {p0, p1}, LB0/c;->q(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result p0

    .line 112
    if-eqz p0, :cond_4

    .line 113
    .line 114
    const/4 p0, 0x6

    .line 115
    invoke-static {v2, v1, p0}, Lo1/E;->g0(Lo1/E;ZI)V

    .line 116
    .line 117
    .line 118
    :cond_4
    return-void
.end method

.method public static d(Lm1/P$b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lm1/P$b;->f:Lz0/F0;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Lz0/F0;->cancel()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lm1/P$b;->f:Lz0/F0;

    .line 10
    .line 11
    iget-object v1, p0, Lm1/P$b;->c:Lz0/f1;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v1}, Lz0/w;->dispose()V

    .line 16
    .line 17
    .line 18
    :cond_0
    iput-object v0, p0, Lm1/P$b;->c:Lz0/f1;

    .line 19
    .line 20
    :cond_1
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-object v2, v0, Lm1/P;->a:Lo1/E;

    .line 5
    .line 6
    iput-boolean v1, v2, Lo1/E;->T:Z

    .line 7
    .line 8
    iget-object v3, v0, Lm1/P;->f:LF/K;

    .line 9
    .line 10
    iget-object v4, v3, LF/V;->c:[Ljava/lang/Object;

    .line 11
    .line 12
    iget-object v5, v3, LF/V;->a:[J

    .line 13
    .line 14
    array-length v6, v5

    .line 15
    add-int/lit8 v6, v6, -0x2

    .line 16
    .line 17
    const/4 v7, 0x0

    .line 18
    if-ltz v6, :cond_3

    .line 19
    .line 20
    move v8, v7

    .line 21
    :goto_0
    aget-wide v9, v5, v8

    .line 22
    .line 23
    not-long v11, v9

    .line 24
    const/4 v13, 0x7

    .line 25
    shl-long/2addr v11, v13

    .line 26
    and-long/2addr v11, v9

    .line 27
    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    and-long/2addr v11, v13

    .line 33
    cmp-long v11, v11, v13

    .line 34
    .line 35
    if-eqz v11, :cond_2

    .line 36
    .line 37
    sub-int v11, v8, v6

    .line 38
    .line 39
    not-int v11, v11

    .line 40
    ushr-int/lit8 v11, v11, 0x1f

    .line 41
    .line 42
    const/16 v12, 0x8

    .line 43
    .line 44
    rsub-int/lit8 v11, v11, 0x8

    .line 45
    .line 46
    move v13, v7

    .line 47
    :goto_1
    if-ge v13, v11, :cond_1

    .line 48
    .line 49
    const-wide/16 v14, 0xff

    .line 50
    .line 51
    and-long/2addr v14, v9

    .line 52
    const-wide/16 v16, 0x80

    .line 53
    .line 54
    cmp-long v14, v14, v16

    .line 55
    .line 56
    if-gez v14, :cond_0

    .line 57
    .line 58
    shl-int/lit8 v14, v8, 0x3

    .line 59
    .line 60
    add-int/2addr v14, v13

    .line 61
    aget-object v14, v4, v14

    .line 62
    .line 63
    check-cast v14, Lm1/P$b;

    .line 64
    .line 65
    iget-object v14, v14, Lm1/P$b;->c:Lz0/f1;

    .line 66
    .line 67
    if-eqz v14, :cond_0

    .line 68
    .line 69
    invoke-interface {v14}, Lz0/w;->dispose()V

    .line 70
    .line 71
    .line 72
    :cond_0
    shr-long/2addr v9, v12

    .line 73
    add-int/2addr v13, v1

    .line 74
    goto :goto_1

    .line 75
    :cond_1
    if-ne v11, v12, :cond_3

    .line 76
    .line 77
    :cond_2
    if-eq v8, v6, :cond_3

    .line 78
    .line 79
    add-int/2addr v8, v1

    .line 80
    goto :goto_0

    .line 81
    :cond_3
    invoke-virtual {v2}, Lo1/E;->a0()V

    .line 82
    .line 83
    .line 84
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    iput-boolean v7, v2, Lo1/E;->T:Z

    .line 87
    .line 88
    invoke-virtual {v3}, LF/K;->g()V

    .line 89
    .line 90
    .line 91
    iget-object v1, v0, Lm1/P;->g:LF/K;

    .line 92
    .line 93
    invoke-virtual {v1}, LF/K;->g()V

    .line 94
    .line 95
    .line 96
    iput v7, v0, Lm1/P;->L:I

    .line 97
    .line 98
    iput v7, v0, Lm1/P;->H:I

    .line 99
    .line 100
    iget-object v1, v0, Lm1/P;->k:LF/K;

    .line 101
    .line 102
    invoke-virtual {v1}, LF/K;->g()V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0}, Lm1/P;->i()V

    .line 106
    .line 107
    .line 108
    return-void
.end method

.method public final c(Lm1/P$b;Z)V
    .locals 6

    .line 1
    iget-object v0, p1, Lm1/P$b;->f:Lz0/F0;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v1}, LM0/g;->e()Loi/l;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v3, v2

    .line 18
    :goto_0
    invoke-static {v1}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    :try_start_0
    iget-object p0, p0, Lm1/P;->a:Lo1/E;

    .line 23
    .line 24
    const/4 v5, 0x1

    .line 25
    iput-boolean v5, p0, Lo1/E;->T:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 26
    .line 27
    if-eqz p2, :cond_1

    .line 28
    .line 29
    :goto_1
    :try_start_1
    invoke-interface {v0}, Lz0/F0;->a()Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-nez p2, :cond_1

    .line 34
    .line 35
    new-instance p2, LA/e;

    .line 36
    .line 37
    const/4 v5, 0x7

    .line 38
    invoke-direct {p2, v5}, LA/e;-><init>(I)V

    .line 39
    .line 40
    .line 41
    invoke-interface {v0, p2}, Lz0/F0;->b(Lz0/i1;)Z

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :catchall_0
    move-exception p0

    .line 46
    goto :goto_2

    .line 47
    :cond_1
    invoke-interface {v0}, Lz0/F0;->apply()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    .line 49
    .line 50
    :try_start_2
    iput-object v2, p1, Lm1/P$b;->f:Lz0/F0;

    .line 51
    .line 52
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 53
    .line 54
    const/4 p1, 0x0

    .line 55
    iput-boolean p1, p0, Lo1/E;->T:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 56
    .line 57
    invoke-static {v1, v4, v3}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :catchall_1
    move-exception p0

    .line 62
    goto :goto_3

    .line 63
    :goto_2
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 64
    :goto_3
    invoke-static {v1, v4, v3}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 65
    .line 66
    .line 67
    throw p0

    .line 68
    :cond_2
    return-void
.end method

.method public final e()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lm1/P;->j(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final f(Ljava/lang/Object;)Lm1/M0$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lm1/P;->a:Lo1/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo1/E;->b()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    new-instance p0, Lm1/P$d;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    new-instance v0, Lm1/P$e;

    .line 16
    .line 17
    invoke-direct {v0, p0, p1}, Lm1/P$e;-><init>(Lm1/P;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public final g()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lm1/P;->j(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final h(I)V
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iput v1, p0, Lm1/P;->H:I

    .line 4
    .line 5
    iget-object v2, p0, Lm1/P;->a:Lo1/E;

    .line 6
    .line 7
    invoke-virtual {v2}, Lo1/E;->B()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    move-object v3, v2

    .line 12
    check-cast v3, LB0/c$a;

    .line 13
    .line 14
    iget-object v4, v3, LB0/c$a;->a:LB0/c;

    .line 15
    .line 16
    iget v4, v4, LB0/c;->c:I

    .line 17
    .line 18
    iget v5, p0, Lm1/P;->L:I

    .line 19
    .line 20
    sub-int/2addr v4, v5

    .line 21
    sub-int/2addr v4, v0

    .line 22
    if-gt p1, v4, :cond_7

    .line 23
    .line 24
    iget-object v5, p0, Lm1/P;->l:Lm1/O0$a;

    .line 25
    .line 26
    invoke-virtual {v5}, Lm1/O0$a;->clear()V

    .line 27
    .line 28
    .line 29
    if-gt p1, v4, :cond_0

    .line 30
    .line 31
    move v5, p1

    .line 32
    :goto_0
    invoke-virtual {v3, v5}, LB0/c$a;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    check-cast v6, Lo1/E;

    .line 37
    .line 38
    iget-object v7, p0, Lm1/P;->f:LF/K;

    .line 39
    .line 40
    invoke-virtual {v7, v6}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    check-cast v6, Lm1/P$b;

    .line 48
    .line 49
    iget-object v6, v6, Lm1/P$b;->a:Ljava/lang/Object;

    .line 50
    .line 51
    iget-object v7, p0, Lm1/P;->l:Lm1/O0$a;

    .line 52
    .line 53
    iget-object v7, v7, Lm1/O0$a;->a:LF/I;

    .line 54
    .line 55
    invoke-virtual {v7, v6}, LF/I;->b(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    if-eq v5, v4, :cond_0

    .line 59
    .line 60
    add-int/2addr v5, v0

    .line 61
    goto :goto_0

    .line 62
    :cond_0
    iget-object v3, p0, Lm1/P;->c:Lm1/O0;

    .line 63
    .line 64
    iget-object v5, p0, Lm1/P;->l:Lm1/O0$a;

    .line 65
    .line 66
    invoke-interface {v3, v5}, Lm1/O0;->a(Lm1/O0$a;)V

    .line 67
    .line 68
    .line 69
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    if-eqz v3, :cond_1

    .line 74
    .line 75
    invoke-virtual {v3}, LM0/g;->e()Loi/l;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    goto :goto_1

    .line 80
    :cond_1
    const/4 v5, 0x0

    .line 81
    :goto_1
    invoke-static {v3}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    move v7, v1

    .line 86
    :goto_2
    if-lt v4, p1, :cond_6

    .line 87
    .line 88
    :try_start_0
    move-object v8, v2

    .line 89
    check-cast v8, LB0/c$a;

    .line 90
    .line 91
    invoke-virtual {v8, v4}, LB0/c$a;->get(I)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v8

    .line 95
    check-cast v8, Lo1/E;

    .line 96
    .line 97
    iget-object v9, p0, Lm1/P;->f:LF/K;

    .line 98
    .line 99
    invoke-virtual {v9, v8}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v9

    .line 103
    invoke-static {v9}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    check-cast v9, Lm1/P$b;

    .line 107
    .line 108
    iget-object v10, v9, Lm1/P$b;->a:Ljava/lang/Object;

    .line 109
    .line 110
    iget-object v11, p0, Lm1/P;->l:Lm1/O0$a;

    .line 111
    .line 112
    iget-object v11, v11, Lm1/O0$a;->a:LF/I;

    .line 113
    .line 114
    invoke-virtual {v11, v10}, LF/S;->a(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v11

    .line 118
    if-eqz v11, :cond_3

    .line 119
    .line 120
    iget v11, p0, Lm1/P;->H:I

    .line 121
    .line 122
    add-int/2addr v11, v0

    .line 123
    iput v11, p0, Lm1/P;->H:I

    .line 124
    .line 125
    iget-object v11, v9, Lm1/P$b;->g:Lz0/C0;

    .line 126
    .line 127
    invoke-virtual {v11}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v11

    .line 131
    check-cast v11, Ljava/lang/Boolean;

    .line 132
    .line 133
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    .line 134
    .line 135
    .line 136
    move-result v11

    .line 137
    if-eqz v11, :cond_5

    .line 138
    .line 139
    iget-object v8, v8, Lo1/E;->j0:Lo1/J;

    .line 140
    .line 141
    iget-object v11, v8, Lo1/J;->p:Lo1/T;

    .line 142
    .line 143
    sget-object v12, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 144
    .line 145
    iput-object v12, v11, Lo1/T;->x:Lo1/E$f;

    .line 146
    .line 147
    iget-object v8, v8, Lo1/J;->q:Lo1/O;

    .line 148
    .line 149
    if-eqz v8, :cond_2

    .line 150
    .line 151
    iput-object v12, v8, Lo1/O;->k:Lo1/E$f;

    .line 152
    .line 153
    :cond_2
    invoke-virtual {p0, v9, v1}, Lm1/P;->m(Lm1/P$b;Z)V

    .line 154
    .line 155
    .line 156
    iget-boolean v8, v9, Lm1/P$b;->h:Z

    .line 157
    .line 158
    if-eqz v8, :cond_5

    .line 159
    .line 160
    move v7, v0

    .line 161
    goto :goto_3

    .line 162
    :catchall_0
    move-exception p0

    .line 163
    goto :goto_4

    .line 164
    :cond_3
    iget-object v11, p0, Lm1/P;->a:Lo1/E;

    .line 165
    .line 166
    iput-boolean v0, v11, Lo1/E;->T:Z

    .line 167
    .line 168
    iget-object v12, p0, Lm1/P;->f:LF/K;

    .line 169
    .line 170
    invoke-virtual {v12, v8}, LF/K;->k(Ljava/lang/Object;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    iget-object v8, v9, Lm1/P$b;->c:Lz0/f1;

    .line 174
    .line 175
    if-eqz v8, :cond_4

    .line 176
    .line 177
    invoke-interface {v8}, Lz0/w;->dispose()V

    .line 178
    .line 179
    .line 180
    :cond_4
    iget-object v8, p0, Lm1/P;->a:Lo1/E;

    .line 181
    .line 182
    invoke-virtual {v8, v4, v0}, Lo1/E;->b0(II)V

    .line 183
    .line 184
    .line 185
    sget-object v8, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 186
    .line 187
    iput-boolean v1, v11, Lo1/E;->T:Z

    .line 188
    .line 189
    :cond_5
    :goto_3
    iget-object v8, p0, Lm1/P;->g:LF/K;

    .line 190
    .line 191
    invoke-virtual {v8, v10}, LF/K;->k(Ljava/lang/Object;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    add-int/lit8 v4, v4, -0x1

    .line 195
    .line 196
    goto :goto_2

    .line 197
    :cond_6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 198
    .line 199
    invoke-static {v3, v6, v5}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 200
    .line 201
    .line 202
    goto :goto_5

    .line 203
    :goto_4
    invoke-static {v3, v6, v5}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 204
    .line 205
    .line 206
    throw p0

    .line 207
    :cond_7
    move v7, v1

    .line 208
    :goto_5
    if-eqz v7, :cond_9

    .line 209
    .line 210
    sget-object p1, LM0/n;->c:Ljava/lang/Object;

    .line 211
    .line 212
    monitor-enter p1

    .line 213
    :try_start_1
    sget-object v2, LM0/n;->j:LM0/a;

    .line 214
    .line 215
    iget-object v2, v2, LM0/b;->h:LF/L;

    .line 216
    .line 217
    if-eqz v2, :cond_8

    .line 218
    .line 219
    invoke-virtual {v2}, LF/X;->c()Z

    .line 220
    .line 221
    .line 222
    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 223
    if-ne v2, v0, :cond_8

    .line 224
    .line 225
    goto :goto_6

    .line 226
    :cond_8
    move v0, v1

    .line 227
    goto :goto_6

    .line 228
    :catchall_1
    move-exception p0

    .line 229
    goto :goto_7

    .line 230
    :goto_6
    monitor-exit p1

    .line 231
    if-eqz v0, :cond_9

    .line 232
    .line 233
    invoke-static {}, LM0/n;->a()V

    .line 234
    .line 235
    .line 236
    goto :goto_8

    .line 237
    :goto_7
    monitor-exit p1

    .line 238
    throw p0

    .line 239
    :cond_9
    :goto_8
    invoke-virtual {p0}, Lm1/P;->i()V

    .line 240
    .line 241
    .line 242
    return-void
.end method

.method public final i()V
    .locals 4

    .line 1
    iget-object v0, p0, Lm1/P;->a:Lo1/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo1/E;->B()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LB0/c$a;

    .line 8
    .line 9
    iget-object v0, v0, LB0/c$a;->a:LB0/c;

    .line 10
    .line 11
    iget v0, v0, LB0/c;->c:I

    .line 12
    .line 13
    iget-object v1, p0, Lm1/P;->f:LF/K;

    .line 14
    .line 15
    iget v2, v1, LF/V;->e:I

    .line 16
    .line 17
    if-ne v2, v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    const-string v3, "Inconsistency between the count of nodes tracked by the state ("

    .line 23
    .line 24
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget v1, v1, LF/V;->e:I

    .line 28
    .line 29
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v1, ") and the children count on the SubcomposeLayout ("

    .line 33
    .line 34
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v1, "). Are you trying to use the state of the disposed SubcomposeLayout?"

    .line 41
    .line 42
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {v1}, Ll1/a;->a(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    :goto_0
    iget v1, p0, Lm1/P;->H:I

    .line 53
    .line 54
    sub-int v1, v0, v1

    .line 55
    .line 56
    iget v2, p0, Lm1/P;->L:I

    .line 57
    .line 58
    sub-int/2addr v1, v2

    .line 59
    if-ltz v1, :cond_1

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    const-string v1, "Incorrect state. Total children "

    .line 63
    .line 64
    const-string v2, ". Reusable children "

    .line 65
    .line 66
    invoke-static {v0, v1, v2}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iget v1, p0, Lm1/P;->H:I

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string v1, ". Precomposed children "

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    iget v1, p0, Lm1/P;->L:I

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-static {v0}, Ll1/a;->a(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    :goto_1
    iget-object v0, p0, Lm1/P;->k:LF/K;

    .line 93
    .line 94
    iget v1, v0, LF/V;->e:I

    .line 95
    .line 96
    iget v2, p0, Lm1/P;->L:I

    .line 97
    .line 98
    if-ne v1, v2, :cond_2

    .line 99
    .line 100
    return-void

    .line 101
    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    const-string v2, "Incorrect state. Precomposed children "

    .line 104
    .line 105
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    iget p0, p0, Lm1/P;->L:I

    .line 109
    .line 110
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string p0, ". Map size "

    .line 114
    .line 115
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    iget p0, v0, LF/V;->e:I

    .line 119
    .line 120
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-static {p0}, Ll1/a;->a(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    return-void
.end method

.method public final j(Z)V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lm1/P;->L:I

    .line 3
    .line 4
    iget-object v1, p0, Lm1/P;->k:LF/K;

    .line 5
    .line 6
    invoke-virtual {v1}, LF/K;->g()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lm1/P;->a:Lo1/E;

    .line 10
    .line 11
    invoke-virtual {v1}, Lo1/E;->B()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    move-object v2, v1

    .line 16
    check-cast v2, LB0/c$a;

    .line 17
    .line 18
    iget-object v2, v2, LB0/c$a;->a:LB0/c;

    .line 19
    .line 20
    iget v2, v2, LB0/c;->c:I

    .line 21
    .line 22
    iget v3, p0, Lm1/P;->H:I

    .line 23
    .line 24
    if-eq v3, v2, :cond_4

    .line 25
    .line 26
    iput v2, p0, Lm1/P;->H:I

    .line 27
    .line 28
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    invoke-virtual {v3}, LM0/g;->e()Loi/l;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v4, 0x0

    .line 40
    :goto_0
    invoke-static {v3}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    :goto_1
    if-ge v0, v2, :cond_3

    .line 45
    .line 46
    :try_start_0
    move-object v6, v1

    .line 47
    check-cast v6, LB0/c$a;

    .line 48
    .line 49
    invoke-virtual {v6, v0}, LB0/c$a;->get(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    check-cast v6, Lo1/E;

    .line 54
    .line 55
    iget-object v7, p0, Lm1/P;->f:LF/K;

    .line 56
    .line 57
    invoke-virtual {v7, v6}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    check-cast v7, Lm1/P$b;

    .line 62
    .line 63
    if-eqz v7, :cond_2

    .line 64
    .line 65
    iget-object v8, v7, Lm1/P$b;->g:Lz0/C0;

    .line 66
    .line 67
    invoke-virtual {v8}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    check-cast v8, Ljava/lang/Boolean;

    .line 72
    .line 73
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 74
    .line 75
    .line 76
    move-result v8

    .line 77
    if-eqz v8, :cond_2

    .line 78
    .line 79
    iget-object v6, v6, Lo1/E;->j0:Lo1/J;

    .line 80
    .line 81
    iget-object v8, v6, Lo1/J;->p:Lo1/T;

    .line 82
    .line 83
    sget-object v9, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 84
    .line 85
    iput-object v9, v8, Lo1/T;->x:Lo1/E$f;

    .line 86
    .line 87
    iget-object v6, v6, Lo1/J;->q:Lo1/O;

    .line 88
    .line 89
    if-eqz v6, :cond_1

    .line 90
    .line 91
    iput-object v9, v6, Lo1/O;->k:Lo1/E$f;

    .line 92
    .line 93
    :cond_1
    invoke-virtual {p0, v7, p1}, Lm1/P;->m(Lm1/P$b;Z)V

    .line 94
    .line 95
    .line 96
    sget-object v6, Lm1/K0;->a:Lm1/K0$a;

    .line 97
    .line 98
    iput-object v6, v7, Lm1/P$b;->a:Ljava/lang/Object;

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :catchall_0
    move-exception p0

    .line 102
    goto :goto_3

    .line 103
    :cond_2
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 107
    .line 108
    invoke-static {v3, v5, v4}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 109
    .line 110
    .line 111
    iget-object p1, p0, Lm1/P;->g:LF/K;

    .line 112
    .line 113
    invoke-virtual {p1}, LF/K;->g()V

    .line 114
    .line 115
    .line 116
    goto :goto_4

    .line 117
    :goto_3
    invoke-static {v3, v5, v4}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 118
    .line 119
    .line 120
    throw p0

    .line 121
    :cond_4
    :goto_4
    invoke-virtual {p0}, Lm1/P;->i()V

    .line 122
    .line 123
    .line 124
    return-void
.end method

.method public final k(II)V
    .locals 1

    .line 1
    iget-object p0, p0, Lm1/P;->a:Lo1/E;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lo1/E;->T:Z

    .line 5
    .line 6
    invoke-virtual {p0, p1, p2, v0}, Lo1/E;->U(III)V

    .line 7
    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    iput-boolean p1, p0, Lo1/E;->T:Z

    .line 13
    .line 14
    return-void
.end method

.method public final l(Ljava/lang/Object;Loi/p;Z)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lm1/P;->a:Lo1/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo1/E;->b()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {p0}, Lm1/P;->i()V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lm1/P;->g:LF/K;

    .line 14
    .line 15
    invoke-virtual {v1, p1}, LF/V;->b(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_3

    .line 20
    .line 21
    iget-object v1, p0, Lm1/P;->x:LF/K;

    .line 22
    .line 23
    invoke-virtual {v1, p1}, LF/K;->k(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lm1/P;->k:LF/K;

    .line 27
    .line 28
    invoke-virtual {v1, p1}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    if-nez v2, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lm1/P;->o(Ljava/lang/Object;)Lo1/E;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const/4 v3, 0x1

    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    invoke-virtual {v0}, Lo1/E;->B()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    check-cast v4, LB0/c$a;

    .line 46
    .line 47
    iget-object v4, v4, LB0/c$a;->a:LB0/c;

    .line 48
    .line 49
    invoke-virtual {v4, v2}, LB0/c;->r(Ljava/lang/Object;)I

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    invoke-virtual {v0}, Lo1/E;->B()Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, LB0/c$a;

    .line 58
    .line 59
    iget-object v0, v0, LB0/c$a;->a:LB0/c;

    .line 60
    .line 61
    iget v0, v0, LB0/c;->c:I

    .line 62
    .line 63
    invoke-virtual {p0, v4, v0}, Lm1/P;->k(II)V

    .line 64
    .line 65
    .line 66
    iget v0, p0, Lm1/P;->L:I

    .line 67
    .line 68
    add-int/2addr v0, v3

    .line 69
    iput v0, p0, Lm1/P;->L:I

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    invoke-virtual {v0}, Lo1/E;->B()Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    check-cast v2, LB0/c$a;

    .line 77
    .line 78
    iget-object v2, v2, LB0/c$a;->a:LB0/c;

    .line 79
    .line 80
    iget v2, v2, LB0/c;->c:I

    .line 81
    .line 82
    new-instance v4, Lo1/E;

    .line 83
    .line 84
    const/4 v5, 0x2

    .line 85
    invoke-direct {v4, v5}, Lo1/E;-><init>(I)V

    .line 86
    .line 87
    .line 88
    iput-boolean v3, v0, Lo1/E;->T:Z

    .line 89
    .line 90
    invoke-virtual {v0, v2, v4}, Lo1/E;->M(ILo1/E;)V

    .line 91
    .line 92
    .line 93
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    .line 95
    const/4 v2, 0x0

    .line 96
    iput-boolean v2, v0, Lo1/E;->T:Z

    .line 97
    .line 98
    iget v0, p0, Lm1/P;->L:I

    .line 99
    .line 100
    add-int/2addr v0, v3

    .line 101
    iput v0, p0, Lm1/P;->L:I

    .line 102
    .line 103
    move-object v2, v4

    .line 104
    :goto_0
    invoke-virtual {v1, p1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :cond_2
    check-cast v2, Lo1/E;

    .line 108
    .line 109
    invoke-virtual {p0, v2, p1, p3, p2}, Lm1/P;->n(Lo1/E;Ljava/lang/Object;ZLoi/p;)V

    .line 110
    .line 111
    .line 112
    :cond_3
    :goto_1
    return-void
.end method

.method public final m(Lm1/P$b;Z)V
    .locals 2

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-boolean v0, p1, Lm1/P$b;->h:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p1, Lm1/P$b;->g:Lz0/C0;

    .line 8
    .line 9
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p1, Lm1/P$b;->g:Lz0/C0;

    .line 22
    .line 23
    :goto_0
    iget-object v0, p1, Lm1/P$b;->f:Lz0/F0;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-static {p1}, Lm1/P;->d(Lm1/P$b;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    if-eqz p2, :cond_2

    .line 32
    .line 33
    iget-object p0, p1, Lm1/P$b;->c:Lz0/f1;

    .line 34
    .line 35
    if-eqz p0, :cond_4

    .line 36
    .line 37
    invoke-interface {p0}, Lz0/f1;->w()V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    iget-object p0, p0, Lm1/P;->a:Lo1/E;

    .line 42
    .line 43
    invoke-static {p0}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-interface {p0}, Lo1/q0;->getOutOfFrameExecutor()Lo1/o0;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    if-eqz p0, :cond_3

    .line 52
    .line 53
    new-instance p2, Lm1/T;

    .line 54
    .line 55
    invoke-direct {p2, p1}, Lm1/T;-><init>(Lm1/P$b;)V

    .line 56
    .line 57
    .line 58
    invoke-interface {p0, p2}, Lo1/o0;->d(Lm1/T;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_3
    iget-boolean p0, p1, Lm1/P$b;->h:Z

    .line 63
    .line 64
    if-nez p0, :cond_4

    .line 65
    .line 66
    iget-object p0, p1, Lm1/P$b;->c:Lz0/f1;

    .line 67
    .line 68
    if-eqz p0, :cond_4

    .line 69
    .line 70
    invoke-interface {p0}, Lz0/f1;->w()V

    .line 71
    .line 72
    .line 73
    :cond_4
    return-void
.end method

.method public final n(Lo1/E;Ljava/lang/Object;ZLoi/p;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo1/E;",
            "Ljava/lang/Object;",
            "Z",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lm1/P;->a:Lo1/E;

    .line 2
    .line 3
    iget-object v1, p0, Lm1/P;->f:LF/K;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const/4 v3, 0x0

    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    new-instance v2, Lm1/P$b;

    .line 13
    .line 14
    sget-object v4, Lm1/j;->a:LH0/h;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p2, v2, Lm1/P$b;->a:Ljava/lang/Object;

    .line 20
    .line 21
    iput-object v4, v2, Lm1/P$b;->b:Loi/p;

    .line 22
    .line 23
    iput-object v3, v2, Lm1/P$b;->c:Lz0/f1;

    .line 24
    .line 25
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 26
    .line 27
    invoke-static {p2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    iput-object p2, v2, Lm1/P$b;->g:Lz0/C0;

    .line 32
    .line 33
    invoke-virtual {v1, p1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    check-cast v2, Lm1/P$b;

    .line 37
    .line 38
    iget-object p2, v2, Lm1/P$b;->b:Loi/p;

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    const/4 v4, 0x1

    .line 42
    if-eq p2, p4, :cond_1

    .line 43
    .line 44
    move p2, v4

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    move p2, v1

    .line 47
    :goto_0
    iget-object v5, v2, Lm1/P$b;->f:Lz0/F0;

    .line 48
    .line 49
    if-eqz v5, :cond_4

    .line 50
    .line 51
    if-eqz p2, :cond_2

    .line 52
    .line 53
    invoke-static {v2}, Lm1/P;->d(Lm1/P$b;)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_2
    if-eqz p3, :cond_3

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_3
    invoke-virtual {p0, v2, v4}, Lm1/P;->c(Lm1/P$b;Z)V

    .line 61
    .line 62
    .line 63
    :cond_4
    :goto_1
    iget-object v5, v2, Lm1/P$b;->c:Lz0/f1;

    .line 64
    .line 65
    if-eqz v5, :cond_5

    .line 66
    .line 67
    invoke-interface {v5}, Lz0/w;->x()Z

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    goto :goto_2

    .line 72
    :cond_5
    move v5, v4

    .line 73
    :goto_2
    if-nez p2, :cond_7

    .line 74
    .line 75
    if-nez v5, :cond_7

    .line 76
    .line 77
    iget-boolean p2, v2, Lm1/P$b;->d:Z

    .line 78
    .line 79
    if-eqz p2, :cond_6

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_6
    :goto_3
    return-void

    .line 83
    :cond_7
    :goto_4
    iput-object p4, v2, Lm1/P$b;->b:Loi/p;

    .line 84
    .line 85
    iget-object p2, v2, Lm1/P$b;->f:Lz0/F0;

    .line 86
    .line 87
    if-nez p2, :cond_8

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_8
    const-string p2, "new subcompose call while paused composition is still active"

    .line 91
    .line 92
    invoke-static {p2}, Ll1/a;->a(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    :goto_5
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    if-eqz p2, :cond_9

    .line 100
    .line 101
    invoke-virtual {p2}, LM0/g;->e()Loi/l;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    :cond_9
    invoke-static {p2}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 106
    .line 107
    .line 108
    move-result-object p4

    .line 109
    :try_start_0
    iput-boolean v4, v0, Lo1/E;->T:Z

    .line 110
    .line 111
    iget-object v5, v2, Lm1/P$b;->c:Lz0/f1;

    .line 112
    .line 113
    iget-object p0, p0, Lm1/P;->b:Lz0/x;

    .line 114
    .line 115
    if-eqz p0, :cond_11

    .line 116
    .line 117
    if-eqz v5, :cond_a

    .line 118
    .line 119
    invoke-interface {v5}, Lz0/w;->e()Z

    .line 120
    .line 121
    .line 122
    move-result v6

    .line 123
    if-eqz v6, :cond_c

    .line 124
    .line 125
    goto :goto_6

    .line 126
    :catchall_0
    move-exception p0

    .line 127
    goto/16 :goto_b

    .line 128
    .line 129
    :cond_a
    :goto_6
    if-eqz p3, :cond_b

    .line 130
    .line 131
    sget-object v5, Landroidx/compose/ui/platform/j;->a:Landroid/view/ViewGroup$LayoutParams;

    .line 132
    .line 133
    new-instance v5, Lo1/M0;

    .line 134
    .line 135
    invoke-direct {v5, p1}, Lp/b;-><init>(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    new-instance p1, Lz0/A;

    .line 139
    .line 140
    invoke-direct {p1, p0, v5}, Lz0/A;-><init>(Lz0/x;Lp/b;)V

    .line 141
    .line 142
    .line 143
    :goto_7
    move-object v5, p1

    .line 144
    goto :goto_8

    .line 145
    :cond_b
    sget-object v5, Landroidx/compose/ui/platform/j;->a:Landroid/view/ViewGroup$LayoutParams;

    .line 146
    .line 147
    new-instance v5, Lo1/M0;

    .line 148
    .line 149
    invoke-direct {v5, p1}, Lp/b;-><init>(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    new-instance p1, Lz0/A;

    .line 153
    .line 154
    invoke-direct {p1, p0, v5}, Lz0/A;-><init>(Lz0/x;Lp/b;)V

    .line 155
    .line 156
    .line 157
    goto :goto_7

    .line 158
    :cond_c
    :goto_8
    iput-object v5, v2, Lm1/P$b;->c:Lz0/f1;

    .line 159
    .line 160
    iget-object p0, v2, Lm1/P$b;->b:Loi/p;

    .line 161
    .line 162
    invoke-static {v0}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    invoke-interface {p1}, Lo1/q0;->getOutOfFrameExecutor()Lo1/o0;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    if-eqz p1, :cond_d

    .line 171
    .line 172
    iput-boolean v1, v2, Lm1/P$b;->h:Z

    .line 173
    .line 174
    goto :goto_9

    .line 175
    :cond_d
    iput-boolean v4, v2, Lm1/P$b;->h:Z

    .line 176
    .line 177
    new-instance p1, Lm1/W;

    .line 178
    .line 179
    invoke-direct {p1, v2, p0}, Lm1/W;-><init>(Lm1/P$b;Loi/p;)V

    .line 180
    .line 181
    .line 182
    new-instance p0, LH0/h;

    .line 183
    .line 184
    const v6, 0x5ad8c84e

    .line 185
    .line 186
    .line 187
    invoke-direct {p0, v6, p1, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 188
    .line 189
    .line 190
    :goto_9
    if-eqz p3, :cond_f

    .line 191
    .line 192
    move-object p1, v5

    .line 193
    check-cast p1, Lz0/D0;

    .line 194
    .line 195
    iget-boolean p1, v2, Lm1/P$b;->e:Z

    .line 196
    .line 197
    if-eqz p1, :cond_e

    .line 198
    .line 199
    check-cast v5, Lz0/D0;

    .line 200
    .line 201
    invoke-interface {v5, p0}, Lz0/D0;->k(Loi/p;)Lz0/G0;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    iput-object p0, v2, Lm1/P$b;->f:Lz0/F0;

    .line 206
    .line 207
    goto :goto_a

    .line 208
    :cond_e
    check-cast v5, Lz0/D0;

    .line 209
    .line 210
    invoke-interface {v5, p0}, Lz0/D0;->p(Loi/p;)Lz0/G0;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    iput-object p0, v2, Lm1/P$b;->f:Lz0/F0;

    .line 215
    .line 216
    goto :goto_a

    .line 217
    :cond_f
    iget-boolean p1, v2, Lm1/P$b;->e:Z

    .line 218
    .line 219
    if-eqz p1, :cond_10

    .line 220
    .line 221
    invoke-interface {v5, p0}, Lz0/f1;->b(Loi/p;)V

    .line 222
    .line 223
    .line 224
    goto :goto_a

    .line 225
    :cond_10
    invoke-interface {v5, p0}, Lz0/w;->c(Loi/p;)V

    .line 226
    .line 227
    .line 228
    :goto_a
    iput-boolean v1, v2, Lm1/P$b;->e:Z

    .line 229
    .line 230
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 231
    .line 232
    iput-boolean v1, v0, Lo1/E;->T:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 233
    .line 234
    invoke-static {p2, p4, v3}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 235
    .line 236
    .line 237
    iput-boolean v1, v2, Lm1/P$b;->d:Z

    .line 238
    .line 239
    return-void

    .line 240
    :cond_11
    :try_start_1
    const-string p0, "parent composition reference not set"

    .line 241
    .line 242
    invoke-static {p0}, Ll1/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 243
    .line 244
    .line 245
    new-instance p0, Lai/h;

    .line 246
    .line 247
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 248
    .line 249
    .line 250
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 251
    :goto_b
    invoke-static {p2, p4, v3}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 252
    .line 253
    .line 254
    throw p0
.end method

.method public final o(Ljava/lang/Object;)Lo1/E;
    .locals 10

    .line 1
    iget v0, p0, Lm1/P;->H:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_5

    .line 6
    .line 7
    :cond_0
    iget-object v0, p0, Lm1/P;->a:Lo1/E;

    .line 8
    .line 9
    invoke-virtual {v0}, Lo1/E;->B()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, LB0/c$a;

    .line 14
    .line 15
    iget-object v1, v0, LB0/c$a;->a:LB0/c;

    .line 16
    .line 17
    iget v1, v1, LB0/c;->c:I

    .line 18
    .line 19
    iget v2, p0, Lm1/P;->L:I

    .line 20
    .line 21
    sub-int/2addr v1, v2

    .line 22
    iget v2, p0, Lm1/P;->H:I

    .line 23
    .line 24
    sub-int v2, v1, v2

    .line 25
    .line 26
    const/4 v3, 0x1

    .line 27
    sub-int/2addr v1, v3

    .line 28
    move v4, v1

    .line 29
    :goto_0
    iget-object v5, p0, Lm1/P;->f:LF/K;

    .line 30
    .line 31
    const/4 v6, -0x1

    .line 32
    if-lt v4, v2, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0, v4}, LB0/c$a;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v7

    .line 38
    check-cast v7, Lo1/E;

    .line 39
    .line 40
    invoke-virtual {v5, v7}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v7

    .line 44
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    check-cast v7, Lm1/P$b;

    .line 48
    .line 49
    iget-object v7, v7, Lm1/P$b;->a:Ljava/lang/Object;

    .line 50
    .line 51
    invoke-static {v7, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v7

    .line 55
    if-eqz v7, :cond_1

    .line 56
    .line 57
    move v7, v4

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    add-int/lit8 v4, v4, -0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    move v7, v6

    .line 63
    :goto_1
    if-ne v7, v6, :cond_6

    .line 64
    .line 65
    :goto_2
    if-lt v1, v2, :cond_5

    .line 66
    .line 67
    invoke-virtual {v0, v1}, LB0/c$a;->get(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    check-cast v4, Lo1/E;

    .line 72
    .line 73
    invoke-virtual {v5, v4}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    check-cast v4, Lm1/P$b;

    .line 81
    .line 82
    iget-object v8, v4, Lm1/P$b;->a:Ljava/lang/Object;

    .line 83
    .line 84
    sget-object v9, Lm1/K0;->a:Lm1/K0$a;

    .line 85
    .line 86
    if-eq v8, v9, :cond_4

    .line 87
    .line 88
    iget-object v9, p0, Lm1/P;->c:Lm1/O0;

    .line 89
    .line 90
    invoke-interface {v9, p1, v8}, Lm1/O0;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v8

    .line 94
    if-eqz v8, :cond_3

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_3
    add-int/lit8 v1, v1, -0x1

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_4
    :goto_3
    iput-object p1, v4, Lm1/P$b;->a:Ljava/lang/Object;

    .line 101
    .line 102
    move v4, v1

    .line 103
    move v7, v4

    .line 104
    goto :goto_4

    .line 105
    :cond_5
    move v4, v1

    .line 106
    :cond_6
    :goto_4
    if-ne v7, v6, :cond_7

    .line 107
    .line 108
    :goto_5
    const/4 p0, 0x0

    .line 109
    return-object p0

    .line 110
    :cond_7
    if-eq v4, v2, :cond_8

    .line 111
    .line 112
    invoke-virtual {p0, v4, v2}, Lm1/P;->k(II)V

    .line 113
    .line 114
    .line 115
    :cond_8
    iget p1, p0, Lm1/P;->H:I

    .line 116
    .line 117
    add-int/2addr p1, v6

    .line 118
    iput p1, p0, Lm1/P;->H:I

    .line 119
    .line 120
    invoke-virtual {v0, v2}, LB0/c$a;->get(I)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    check-cast p0, Lo1/E;

    .line 125
    .line 126
    invoke-virtual {v5, p0}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    check-cast p1, Lm1/P$b;

    .line 134
    .line 135
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 136
    .line 137
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    iput-object v0, p1, Lm1/P$b;->g:Lz0/C0;

    .line 142
    .line 143
    iput-boolean v3, p1, Lm1/P$b;->e:Z

    .line 144
    .line 145
    iput-boolean v3, p1, Lm1/P$b;->d:Z

    .line 146
    .line 147
    return-object p0
.end method
