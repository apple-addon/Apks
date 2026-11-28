.class public final Li1/T;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Li1/O;
.implements Li1/E;
.implements LO1/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li1/T$a;,
        Li1/T$b;
    }
.end annotation


# instance fields
.field public L:Ljava/lang/Object;

.field public M:Ljava/lang/Object;

.field public Q:[Ljava/lang/Object;

.field public T:Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

.field public U:LNj/J0;

.field public V:Li1/o;

.field public final W:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Li1/T$a<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final X:LB0/c;

.field public final Y:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Li1/T$a<",
            "*>;>;"
        }
    .end annotation
.end field

.field public Z:Li1/o;

.field public a0:J


# direct methods
.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Li1/T;->L:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, Li1/T;->M:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p3, p0, Li1/T;->Q:[Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p4, p0, Li1/T;->T:Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    .line 11
    .line 12
    sget-object p1, Li1/M;->a:Li1/o;

    .line 13
    .line 14
    iput-object p1, p0, Li1/T;->V:Li1/o;

    .line 15
    .line 16
    new-instance p1, LB0/c;

    .line 17
    .line 18
    const/16 p2, 0x10

    .line 19
    .line 20
    new-array p3, p2, [Li1/T$a;

    .line 21
    .line 22
    const/4 p4, 0x0

    .line 23
    invoke-direct {p1, p4, p3}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Li1/T;->W:LB0/c;

    .line 27
    .line 28
    iput-object p1, p0, Li1/T;->X:LB0/c;

    .line 29
    .line 30
    new-instance p1, LB0/c;

    .line 31
    .line 32
    new-array p2, p2, [Li1/T$a;

    .line 33
    .line 34
    invoke-direct {p1, p4, p2}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Li1/T;->Y:LB0/c;

    .line 38
    .line 39
    const-wide/16 p1, 0x0

    .line 40
    .line 41
    iput-wide p1, p0, Li1/T;->a0:J

    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public final F0(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Loi/p<",
            "-",
            "Li1/c;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, LNj/l;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1, p2}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LNj/l;->s()V

    .line 12
    .line 13
    .line 14
    new-instance p2, Li1/T$a;

    .line 15
    .line 16
    invoke-direct {p2, p0, v0}, Li1/T$a;-><init>(Li1/T;LNj/l;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Li1/T;->X:LB0/c;

    .line 20
    .line 21
    monitor-enter v1

    .line 22
    :try_start_0
    iget-object p0, p0, Li1/T;->W:LB0/c;

    .line 23
    .line 24
    invoke-virtual {p0, p2}, LB0/c;->e(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    new-instance p0, Lei/g;

    .line 28
    .line 29
    invoke-static {p2, p2, p1}, Lcom/apple/android/music/library3/W;->b(Lkotlin/coroutines/Continuation;Lkotlin/coroutines/Continuation;Loi/p;)Lkotlin/coroutines/Continuation;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-static {p1}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    invoke-direct {p0, p1, v2}, Lei/g;-><init>(Lkotlin/coroutines/Continuation;Lfi/a;)V

    .line 40
    .line 41
    .line 42
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    invoke-virtual {p0, p1}, Lei/g;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    monitor-exit v1

    .line 48
    new-instance p0, Li1/T$c;

    .line 49
    .line 50
    invoke-direct {p0, p2}, Li1/T$c;-><init>(Li1/T$a;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, p0}, LNj/l;->u(Loi/l;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0

    .line 61
    :catchall_0
    move-exception p0

    .line 62
    monitor-exit v1

    .line 63
    throw p0
.end method

.method public final M0()V
    .locals 4

    .line 1
    iget-object v0, p0, Li1/T;->U:LNj/J0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Li1/D;

    .line 6
    .line 7
    const-string v2, "Pointer input was reset"

    .line 8
    .line 9
    const/4 v3, 0x2

    .line 10
    invoke-direct {v1, v2, v3}, LH0/m;-><init>(Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, LNj/x0;->Q(Ljava/util/concurrent/CancellationException;)V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Li1/T;->U:LNj/J0;

    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final W1()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Li1/T;->M0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final getDensity()F
    .locals 0

    .line 1
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p0, p0, Lo1/E;->b0:LO1/c;

    .line 6
    .line 7
    invoke-interface {p0}, LO1/c;->getDensity()F

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final getViewConfiguration()Lp1/p1;
    .locals 0

    .line 1
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p0, p0, Lo1/E;->d0:Lp1/p1;

    .line 6
    .line 7
    return-object p0
.end method

.method public final k2()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Li1/T;->M0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final m1()V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Li1/T;->Z:Li1/o;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto/16 :goto_2

    .line 8
    .line 9
    :cond_0
    iget-object v1, v1, Li1/o;->a:Ljava/lang/Object;

    .line 10
    .line 11
    move-object v2, v1

    .line 12
    check-cast v2, Ljava/util/Collection;

    .line 13
    .line 14
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const/4 v3, 0x0

    .line 19
    move v4, v3

    .line 20
    :goto_0
    if-ge v4, v2, :cond_3

    .line 21
    .line 22
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    check-cast v5, Li1/x;

    .line 27
    .line 28
    iget-boolean v5, v5, Li1/x;->d:Z

    .line 29
    .line 30
    if-eqz v5, :cond_2

    .line 31
    .line 32
    new-instance v2, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 39
    .line 40
    .line 41
    move-object v4, v1

    .line 42
    check-cast v4, Ljava/util/Collection;

    .line 43
    .line 44
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    :goto_1
    if-ge v3, v4, :cond_1

    .line 49
    .line 50
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    check-cast v5, Li1/x;

    .line 55
    .line 56
    iget-wide v7, v5, Li1/x;->a:J

    .line 57
    .line 58
    new-instance v6, Li1/x;

    .line 59
    .line 60
    iget-boolean v9, v5, Li1/x;->d:Z

    .line 61
    .line 62
    iget v10, v5, Li1/x;->i:I

    .line 63
    .line 64
    move/from16 v19, v9

    .line 65
    .line 66
    move/from16 v21, v10

    .line 67
    .line 68
    iget-wide v9, v5, Li1/x;->b:J

    .line 69
    .line 70
    iget-wide v11, v5, Li1/x;->c:J

    .line 71
    .line 72
    const/4 v13, 0x0

    .line 73
    iget v14, v5, Li1/x;->e:F

    .line 74
    .line 75
    const-wide/16 v22, 0x0

    .line 76
    .line 77
    move-wide v15, v9

    .line 78
    move-wide/from16 v17, v11

    .line 79
    .line 80
    move/from16 v20, v19

    .line 81
    .line 82
    invoke-direct/range {v6 .. v23}, Li1/x;-><init>(JJJZFJJZZIJ)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    add-int/lit8 v3, v3, 0x1

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_1
    new-instance v1, Li1/o;

    .line 92
    .line 93
    const/4 v3, 0x0

    .line 94
    invoke-direct {v1, v2, v3}, Li1/o;-><init>(Ljava/util/List;Li1/j;)V

    .line 95
    .line 96
    .line 97
    iput-object v1, v0, Li1/T;->V:Li1/o;

    .line 98
    .line 99
    sget-object v2, Li1/p;->Initial:Li1/p;

    .line 100
    .line 101
    invoke-virtual {v0, v1, v2}, Li1/T;->r2(Li1/o;Li1/p;)V

    .line 102
    .line 103
    .line 104
    sget-object v2, Li1/p;->Main:Li1/p;

    .line 105
    .line 106
    invoke-virtual {v0, v1, v2}, Li1/T;->r2(Li1/o;Li1/p;)V

    .line 107
    .line 108
    .line 109
    sget-object v2, Li1/p;->Final:Li1/p;

    .line 110
    .line 111
    invoke-virtual {v0, v1, v2}, Li1/T;->r2(Li1/o;Li1/p;)V

    .line 112
    .line 113
    .line 114
    iput-object v3, v0, Li1/T;->Z:Li1/o;

    .line 115
    .line 116
    return-void

    .line 117
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_3
    :goto_2
    return-void
.end method

.method public final p()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Li1/T;->M0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final p0(Li1/o;Li1/p;J)V
    .locals 3

    .line 1
    iput-wide p3, p0, Li1/T;->a0:J

    .line 2
    .line 3
    sget-object p3, Li1/p;->Initial:Li1/p;

    .line 4
    .line 5
    if-ne p2, p3, :cond_0

    .line 6
    .line 7
    iput-object p1, p0, Li1/T;->V:Li1/o;

    .line 8
    .line 9
    :cond_0
    iget-object p3, p0, Li1/T;->U:LNj/J0;

    .line 10
    .line 11
    const/4 p4, 0x0

    .line 12
    if-nez p3, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    sget-object v0, LNj/I;->UNDISPATCHED:LNj/I;

    .line 19
    .line 20
    new-instance v1, Li1/T$d;

    .line 21
    .line 22
    invoke-direct {v1, p0, p4}, Li1/T$d;-><init>(Li1/T;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    invoke-static {p3, p4, v0, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 27
    .line 28
    .line 29
    move-result-object p3

    .line 30
    iput-object p3, p0, Li1/T;->U:LNj/J0;

    .line 31
    .line 32
    :cond_1
    invoke-virtual {p0, p1, p2}, Li1/T;->r2(Li1/o;Li1/p;)V

    .line 33
    .line 34
    .line 35
    iget-object p2, p1, Li1/o;->a:Ljava/lang/Object;

    .line 36
    .line 37
    move-object p3, p2

    .line 38
    check-cast p3, Ljava/util/Collection;

    .line 39
    .line 40
    invoke-interface {p3}, Ljava/util/Collection;->size()I

    .line 41
    .line 42
    .line 43
    move-result p3

    .line 44
    const/4 v0, 0x0

    .line 45
    :goto_0
    if-ge v0, p3, :cond_3

    .line 46
    .line 47
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Li1/x;

    .line 52
    .line 53
    invoke-static {v1}, LOc/c;->g(Li1/x;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-nez v1, :cond_2

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_3
    move-object p1, p4

    .line 64
    :goto_1
    iput-object p1, p0, Li1/T;->Z:Li1/o;

    .line 65
    .line 66
    return-void
.end method

.method public final r2(Li1/o;Li1/p;)V
    .locals 6

    .line 1
    iget-object v0, p0, Li1/T;->X:LB0/c;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Li1/T;->Y:LB0/c;

    .line 5
    .line 6
    iget-object v2, p0, Li1/T;->W:LB0/c;

    .line 7
    .line 8
    iget v3, v1, LB0/c;->c:I

    .line 9
    .line 10
    invoke-virtual {v1, v3, v2}, LB0/c;->f(ILB0/c;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 11
    .line 12
    .line 13
    monitor-exit v0

    .line 14
    :try_start_1
    sget-object v0, Li1/T$b;->a:[I

    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    aget v0, v0, v1

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    const/4 v2, 0x1

    .line 24
    if-eq v0, v2, :cond_2

    .line 25
    .line 26
    const/4 v3, 0x2

    .line 27
    if-eq v0, v3, :cond_2

    .line 28
    .line 29
    const/4 v3, 0x3

    .line 30
    if-ne v0, v3, :cond_1

    .line 31
    .line 32
    iget-object v0, p0, Li1/T;->Y:LB0/c;

    .line 33
    .line 34
    iget v3, v0, LB0/c;->c:I

    .line 35
    .line 36
    sub-int/2addr v3, v2

    .line 37
    iget-object v0, v0, LB0/c;->a:[Ljava/lang/Object;

    .line 38
    .line 39
    array-length v2, v0

    .line 40
    if-ge v3, v2, :cond_4

    .line 41
    .line 42
    :goto_0
    if-ltz v3, :cond_4

    .line 43
    .line 44
    aget-object v2, v0, v3

    .line 45
    .line 46
    check-cast v2, Li1/T$a;

    .line 47
    .line 48
    iget-object v4, v2, Li1/T$a;->d:Li1/p;

    .line 49
    .line 50
    if-ne p2, v4, :cond_0

    .line 51
    .line 52
    iget-object v4, v2, Li1/T$a;->c:LNj/l;

    .line 53
    .line 54
    if-eqz v4, :cond_0

    .line 55
    .line 56
    iput-object v1, v2, Li1/T$a;->c:LNj/l;

    .line 57
    .line 58
    invoke-virtual {v4, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    :cond_0
    add-int/lit8 v3, v3, -0x1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception p1

    .line 65
    goto :goto_2

    .line 66
    :cond_1
    new-instance p1, Lai/n;

    .line 67
    .line 68
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 69
    .line 70
    .line 71
    throw p1

    .line 72
    :cond_2
    iget-object v0, p0, Li1/T;->Y:LB0/c;

    .line 73
    .line 74
    iget-object v2, v0, LB0/c;->a:[Ljava/lang/Object;

    .line 75
    .line 76
    iget v0, v0, LB0/c;->c:I

    .line 77
    .line 78
    const/4 v3, 0x0

    .line 79
    :goto_1
    if-ge v3, v0, :cond_4

    .line 80
    .line 81
    aget-object v4, v2, v3

    .line 82
    .line 83
    check-cast v4, Li1/T$a;

    .line 84
    .line 85
    iget-object v5, v4, Li1/T$a;->d:Li1/p;

    .line 86
    .line 87
    if-ne p2, v5, :cond_3

    .line 88
    .line 89
    iget-object v5, v4, Li1/T$a;->c:LNj/l;

    .line 90
    .line 91
    if-eqz v5, :cond_3

    .line 92
    .line 93
    iput-object v1, v4, Li1/T$a;->c:LNj/l;

    .line 94
    .line 95
    invoke-virtual {v5, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 96
    .line 97
    .line 98
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_4
    iget-object p0, p0, Li1/T;->Y:LB0/c;

    .line 102
    .line 103
    invoke-virtual {p0}, LB0/c;->o()V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :goto_2
    iget-object p0, p0, Li1/T;->Y:LB0/c;

    .line 108
    .line 109
    invoke-virtual {p0}, LB0/c;->o()V

    .line 110
    .line 111
    .line 112
    throw p1

    .line 113
    :catchall_1
    move-exception p0

    .line 114
    monitor-exit v0

    .line 115
    throw p0
.end method

.method public final y1()F
    .locals 0

    .line 1
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p0, p0, Lo1/E;->b0:LO1/c;

    .line 6
    .line 7
    invoke-interface {p0}, LO1/c;->y1()F

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method
