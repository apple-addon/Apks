.class public final Lz0/U0;
.super Lz0/x;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz0/U0$a;,
        Lz0/U0$b;,
        Lz0/U0$c;,
        Lz0/U0$d;
    }
.end annotation


# static fields
.field public static final A:LQj/y0;

.field public static final B:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public a:J

.field public final b:Lz0/e;

.field public final c:Lz0/w0;

.field public final d:Ljava/lang/Object;

.field public e:LNj/r0;

.field public f:Ljava/lang/Throwable;

.field public final g:Ljava/util/ArrayList;

.field public h:Ljava/lang/Object;

.field public i:LF/L;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/L<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final j:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Lz0/L;",
            ">;"
        }
    .end annotation
.end field

.field public final k:Ljava/util/ArrayList;

.field public final l:Ljava/util/ArrayList;

.field public final m:LF/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/K<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final n:Lb0/b1;

.field public final o:LF/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/K<",
            "Lz0/p0;",
            "Lz0/o0;",
            ">;"
        }
    .end annotation
.end field

.field public final p:LF/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/K<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public q:Ljava/util/ArrayList;

.field public r:Ljava/util/LinkedHashSet;

.field public s:LNj/l;

.field public t:Lz0/U0$b;

.field public u:Z

.field public final v:LQj/y0;

.field public final w:LH0/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH0/p<",
            "LF/L<",
            "Lz0/S0;",
            ">;>;"
        }
    .end annotation
.end field

.field public final x:LNj/t0;

.field public final y:Lei/e;

.field public final z:Lz0/U0$c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, LF0/b;->d:LF0/b;

    .line 2
    .line 3
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lz0/U0;->A:LQj/y0;

    .line 8
    .line 9
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lz0/U0;->B:Ljava/util/concurrent/atomic/AtomicReference;

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>(Lei/e;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Lz0/x;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lz0/e;

    .line 5
    .line 6
    new-instance v1, LFj/m;

    .line 7
    .line 8
    const/16 v2, 0x10

    .line 9
    .line 10
    invoke-direct {v1, p0, v2}, LFj/m;-><init>(Ljava/lang/Object;I)V

    .line 11
    .line 12
    .line 13
    invoke-direct {v0, v1}, Lz0/e;-><init>(Loi/a;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lz0/U0;->b:Lz0/e;

    .line 17
    .line 18
    new-instance v1, Lz0/w0;

    .line 19
    .line 20
    new-instance v2, LI/q0;

    .line 21
    .line 22
    const/16 v3, 0x10

    .line 23
    .line 24
    invoke-direct {v2, p0, v3}, LI/q0;-><init>(Ljava/lang/Object;I)V

    .line 25
    .line 26
    .line 27
    invoke-direct {v1, v2}, Lz0/w0;-><init>(LI/q0;)V

    .line 28
    .line 29
    .line 30
    iput-object v1, p0, Lz0/U0;->c:Lz0/w0;

    .line 31
    .line 32
    new-instance v1, Ljava/lang/Object;

    .line 33
    .line 34
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v1, p0, Lz0/U0;->d:Ljava/lang/Object;

    .line 38
    .line 39
    new-instance v1, Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object v1, p0, Lz0/U0;->g:Ljava/util/ArrayList;

    .line 45
    .line 46
    new-instance v1, LF/L;

    .line 47
    .line 48
    const/4 v2, 0x0

    .line 49
    invoke-direct {v1, v2}, LF/L;-><init>(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iput-object v1, p0, Lz0/U0;->i:LF/L;

    .line 53
    .line 54
    new-instance v1, LB0/c;

    .line 55
    .line 56
    const/16 v2, 0x10

    .line 57
    .line 58
    new-array v2, v2, [Lz0/L;

    .line 59
    .line 60
    const/4 v3, 0x0

    .line 61
    invoke-direct {v1, v3, v2}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iput-object v1, p0, Lz0/U0;->j:LB0/c;

    .line 65
    .line 66
    new-instance v1, Ljava/util/ArrayList;

    .line 67
    .line 68
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 69
    .line 70
    .line 71
    iput-object v1, p0, Lz0/U0;->k:Ljava/util/ArrayList;

    .line 72
    .line 73
    new-instance v1, Ljava/util/ArrayList;

    .line 74
    .line 75
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 76
    .line 77
    .line 78
    iput-object v1, p0, Lz0/U0;->l:Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-static {}, LB0/b;->b()LF/K;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    iput-object v1, p0, Lz0/U0;->m:LF/K;

    .line 85
    .line 86
    new-instance v1, Lb0/b1;

    .line 87
    .line 88
    invoke-direct {v1}, Lb0/b1;-><init>()V

    .line 89
    .line 90
    .line 91
    iput-object v1, p0, Lz0/U0;->n:Lb0/b1;

    .line 92
    .line 93
    invoke-static {}, LF/W;->b()LF/K;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    iput-object v1, p0, Lz0/U0;->o:LF/K;

    .line 98
    .line 99
    invoke-static {}, LB0/b;->b()LF/K;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    iput-object v1, p0, Lz0/U0;->p:LF/K;

    .line 104
    .line 105
    sget-object v1, Lz0/U0$d;->Inactive:Lz0/U0$d;

    .line 106
    .line 107
    invoke-static {v1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    iput-object v1, p0, Lz0/U0;->v:LQj/y0;

    .line 112
    .line 113
    new-instance v1, LH0/p;

    .line 114
    .line 115
    invoke-direct {v1}, LH0/p;-><init>()V

    .line 116
    .line 117
    .line 118
    iput-object v1, p0, Lz0/U0;->w:LH0/p;

    .line 119
    .line 120
    sget-object v1, LNj/r0$a;->a:LNj/r0$a;

    .line 121
    .line 122
    invoke-interface {p1, v1}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    check-cast v1, LNj/r0;

    .line 127
    .line 128
    new-instance v2, LNj/t0;

    .line 129
    .line 130
    invoke-direct {v2, v1}, LNj/t0;-><init>(LNj/r0;)V

    .line 131
    .line 132
    .line 133
    new-instance v1, LD0/b;

    .line 134
    .line 135
    const/16 v3, 0xa

    .line 136
    .line 137
    invoke-direct {v1, p0, v3}, LD0/b;-><init>(Ljava/lang/Object;I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v2, v1}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 141
    .line 142
    .line 143
    iput-object v2, p0, Lz0/U0;->x:LNj/t0;

    .line 144
    .line 145
    invoke-interface {p1, v0}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-interface {p1, v2}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    iput-object p1, p0, Lz0/U0;->y:Lei/e;

    .line 154
    .line 155
    new-instance p1, Lz0/U0$c;

    .line 156
    .line 157
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 158
    .line 159
    .line 160
    iput-object p1, p0, Lz0/U0;->z:Lz0/U0$c;

    .line 161
    .line 162
    return-void
.end method

.method public static final A(Lz0/U0;Lz0/p0;Lz0/p0;)V
    .locals 7

    .line 1
    iget-object p2, p2, Lz0/p0;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v1, v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Lz0/p0;

    .line 17
    .line 18
    iget-object v3, p0, Lz0/U0;->n:Lb0/b1;

    .line 19
    .line 20
    iget-object v4, v2, Lz0/p0;->a:Lz0/n0;

    .line 21
    .line 22
    new-instance v5, Lz0/u0;

    .line 23
    .line 24
    invoke-direct {v5, v2, p1}, Lz0/u0;-><init>(Lz0/p0;Lz0/p0;)V

    .line 25
    .line 26
    .line 27
    iget-object v6, v3, Lb0/b1;->a:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v6, LF/K;

    .line 30
    .line 31
    invoke-static {v6, v4, v5}, LB0/b;->a(LF/K;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object v3, v3, Lb0/b1;->b:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v3, LF/K;

    .line 37
    .line 38
    invoke-static {v3, p1, v4}, LB0/b;->a(LF/K;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-static {p0, p1, v2}, Lz0/U0;->A(Lz0/U0;Lz0/p0;Lz0/p0;)V

    .line 42
    .line 43
    .line 44
    add-int/lit8 v1, v1, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    return-void
.end method

.method public static final J(Ljava/util/ArrayList;Lz0/U0;Lz0/L;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lz0/U0;->d:Ljava/lang/Object;

    .line 5
    .line 6
    monitor-enter v0

    .line 7
    :try_start_0
    iget-object p1, p1, Lz0/U0;->l:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lz0/p0;

    .line 24
    .line 25
    iget-object v2, v1, Lz0/p0;->c:Lz0/L;

    .line 26
    .line 27
    invoke-static {v2, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    invoke-interface {p1}, Ljava/util/Iterator;->remove()V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception p0

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    monitor-exit v0

    .line 45
    return-void

    .line 46
    :goto_1
    monitor-exit v0

    .line 47
    throw p0
.end method

.method public static y(LM0/b;)V
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0}, LM0/b;->w()LM0/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, LM0/i$a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LM0/b;->c()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    :try_start_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 14
    .line 15
    const-string v1, "Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition."

    .line 16
    .line 17
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    invoke-virtual {p0}, LM0/b;->c()V

    .line 23
    .line 24
    .line 25
    throw v0
.end method


# virtual methods
.method public final B()LNj/j;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LNj/j<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lz0/U0;->v:LQj/y0;

    .line 2
    .line 3
    invoke-virtual {v0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Lz0/U0$d;

    .line 8
    .line 9
    sget-object v2, Lz0/U0$d;->ShuttingDown:Lz0/U0$d;

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iget-object v2, p0, Lz0/U0;->l:Ljava/util/ArrayList;

    .line 16
    .line 17
    iget-object v3, p0, Lz0/U0;->k:Ljava/util/ArrayList;

    .line 18
    .line 19
    iget-object v4, p0, Lz0/U0;->j:LB0/c;

    .line 20
    .line 21
    const/4 v5, 0x0

    .line 22
    if-gtz v1, :cond_2

    .line 23
    .line 24
    invoke-virtual {p0}, Lz0/U0;->G()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    move-object v1, v0

    .line 29
    check-cast v1, Ljava/util/Collection;

    .line 30
    .line 31
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    const/4 v6, 0x0

    .line 36
    :goto_0
    if-ge v6, v1, :cond_0

    .line 37
    .line 38
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v7

    .line 42
    check-cast v7, Lz0/L;

    .line 43
    .line 44
    add-int/lit8 v6, v6, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    iget-object v0, p0, Lz0/U0;->g:Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 50
    .line 51
    .line 52
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 53
    .line 54
    iput-object v0, p0, Lz0/U0;->h:Ljava/lang/Object;

    .line 55
    .line 56
    new-instance v0, LF/L;

    .line 57
    .line 58
    invoke-direct {v0, v5}, LF/L;-><init>(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iput-object v0, p0, Lz0/U0;->i:LF/L;

    .line 62
    .line 63
    invoke-virtual {v4}, LB0/c;->o()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 70
    .line 71
    .line 72
    iput-object v5, p0, Lz0/U0;->q:Ljava/util/ArrayList;

    .line 73
    .line 74
    iget-object v0, p0, Lz0/U0;->s:LNj/l;

    .line 75
    .line 76
    if-eqz v0, :cond_1

    .line 77
    .line 78
    invoke-virtual {v0, v5}, LNj/l;->q(Ljava/lang/Throwable;)Z

    .line 79
    .line 80
    .line 81
    :cond_1
    iput-object v5, p0, Lz0/U0;->s:LNj/l;

    .line 82
    .line 83
    iput-object v5, p0, Lz0/U0;->t:Lz0/U0$b;

    .line 84
    .line 85
    return-object v5

    .line 86
    :cond_2
    iget-object v1, p0, Lz0/U0;->t:Lz0/U0$b;

    .line 87
    .line 88
    if-eqz v1, :cond_3

    .line 89
    .line 90
    sget-object v1, Lz0/U0$d;->Inactive:Lz0/U0$d;

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_3
    iget-object v1, p0, Lz0/U0;->e:LNj/r0;

    .line 94
    .line 95
    if-nez v1, :cond_6

    .line 96
    .line 97
    new-instance v1, LF/L;

    .line 98
    .line 99
    invoke-direct {v1, v5}, LF/L;-><init>(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    iput-object v1, p0, Lz0/U0;->i:LF/L;

    .line 103
    .line 104
    invoke-virtual {v4}, LB0/c;->o()V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Lz0/U0;->C()Z

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    if-nez v1, :cond_5

    .line 112
    .line 113
    invoke-virtual {p0}, Lz0/U0;->E()Z

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    if-eqz v1, :cond_4

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_4
    sget-object v1, Lz0/U0$d;->Inactive:Lz0/U0$d;

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_5
    :goto_1
    sget-object v1, Lz0/U0$d;->InactivePendingWork:Lz0/U0$d;

    .line 124
    .line 125
    goto :goto_3

    .line 126
    :cond_6
    iget v1, v4, LB0/c;->c:I

    .line 127
    .line 128
    if-eqz v1, :cond_7

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_7
    iget-object v1, p0, Lz0/U0;->i:LF/L;

    .line 132
    .line 133
    invoke-virtual {v1}, LF/X;->c()Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    if-nez v1, :cond_9

    .line 138
    .line 139
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    if-eqz v1, :cond_9

    .line 144
    .line 145
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    if-eqz v1, :cond_9

    .line 150
    .line 151
    invoke-virtual {p0}, Lz0/U0;->C()Z

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    if-nez v1, :cond_9

    .line 156
    .line 157
    invoke-virtual {p0}, Lz0/U0;->E()Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-nez v1, :cond_9

    .line 162
    .line 163
    iget-object v1, p0, Lz0/U0;->m:LF/K;

    .line 164
    .line 165
    invoke-virtual {v1}, LF/V;->f()Z

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    if-eqz v1, :cond_8

    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_8
    sget-object v1, Lz0/U0$d;->Idle:Lz0/U0$d;

    .line 173
    .line 174
    goto :goto_3

    .line 175
    :cond_9
    :goto_2
    sget-object v1, Lz0/U0$d;->PendingWork:Lz0/U0$d;

    .line 176
    .line 177
    :goto_3
    invoke-virtual {v0, v1}, LQj/y0;->setValue(Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    sget-object v0, Lz0/U0$d;->PendingWork:Lz0/U0$d;

    .line 181
    .line 182
    if-ne v1, v0, :cond_a

    .line 183
    .line 184
    iget-object v0, p0, Lz0/U0;->s:LNj/l;

    .line 185
    .line 186
    iput-object v5, p0, Lz0/U0;->s:LNj/l;

    .line 187
    .line 188
    return-object v0

    .line 189
    :cond_a
    return-object v5
.end method

.method public final C()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lz0/U0;->u:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lz0/U0;->b:Lz0/e;

    .line 6
    .line 7
    iget-object p0, p0, Lz0/e;->b:LH0/c;

    .line 8
    .line 9
    iget-object p0, p0, LH0/c;->c:LH0/a;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    const v0, 0x7ffffff

    .line 16
    .line 17
    .line 18
    and-int/2addr p0, v0

    .line 19
    if-lez p0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public final D()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lz0/U0;->j:LB0/c;

    .line 2
    .line 3
    iget v0, v0, LB0/c;->c:I

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0}, Lz0/U0;->C()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_2

    .line 13
    .line 14
    invoke-virtual {p0}, Lz0/U0;->E()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_2

    .line 19
    .line 20
    iget-object p0, p0, Lz0/U0;->m:LF/K;

    .line 21
    .line 22
    invoke-virtual {p0}, LF/V;->f()Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 p0, 0x0

    .line 30
    return p0

    .line 31
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 32
    return p0
.end method

.method public final E()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lz0/U0;->u:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lz0/U0;->c:Lz0/w0;

    .line 6
    .line 7
    iget-object p0, p0, Lz0/w0;->b:LH0/c;

    .line 8
    .line 9
    iget-object p0, p0, LH0/c;->c:LH0/a;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    const v0, 0x7ffffff

    .line 16
    .line 17
    .line 18
    and-int/2addr p0, v0

    .line 19
    if-lez p0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public final F()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lz0/U0;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lz0/U0;->i:LF/L;

    .line 5
    .line 6
    invoke-virtual {v1}, LF/X;->c()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_2

    .line 11
    .line 12
    iget-object v1, p0, Lz0/U0;->j:LB0/c;

    .line 13
    .line 14
    iget v1, v1, LB0/c;->c:I

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0}, Lz0/U0;->C()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_2

    .line 24
    .line 25
    invoke-virtual {p0}, Lz0/U0;->E()Z

    .line 26
    .line 27
    .line 28
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    if-eqz p0, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 p0, 0x0

    .line 33
    goto :goto_1

    .line 34
    :catchall_0
    move-exception p0

    .line 35
    goto :goto_2

    .line 36
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 37
    :goto_1
    monitor-exit v0

    .line 38
    return p0

    .line 39
    :goto_2
    monitor-exit v0

    .line 40
    throw p0
.end method

.method public final G()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lz0/L;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lz0/U0;->h:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Lz0/U0;->g:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 20
    .line 21
    .line 22
    move-object v0, v1

    .line 23
    :goto_0
    iput-object v0, p0, Lz0/U0;->h:Ljava/lang/Object;

    .line 24
    .line 25
    return-object v0
.end method

.method public final H()V
    .locals 4

    .line 1
    iget-object v0, p0, Lz0/U0;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lz0/U0;->B()LNj/j;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    iget-object v2, p0, Lz0/U0;->v:LQj/y0;

    .line 9
    .line 10
    invoke-virtual {v2}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    check-cast v2, Lz0/U0$d;

    .line 15
    .line 16
    sget-object v3, Lz0/U0$d;->ShuttingDown:Lz0/U0$d;

    .line 17
    .line 18
    invoke-virtual {v2, v3}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 19
    .line 20
    .line 21
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    if-lez v2, :cond_1

    .line 23
    .line 24
    monitor-exit v0

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    check-cast v1, LNj/l;

    .line 30
    .line 31
    invoke-virtual {v1, p0}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void

    .line 35
    :cond_1
    :try_start_1
    const-string v1, "Recomposer shutdown; frame clock awaiter will never resume"

    .line 36
    .line 37
    iget-object p0, p0, Lz0/U0;->f:Ljava/lang/Throwable;

    .line 38
    .line 39
    invoke-static {v1, p0}, LL0/a;->c(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/util/concurrent/CancellationException;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    :catchall_0
    move-exception p0

    .line 45
    monitor-exit v0

    .line 46
    throw p0
.end method

.method public final I(Lz0/L;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lz0/U0;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lz0/U0;->l:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    const/4 v3, 0x0

    .line 11
    :goto_0
    if-ge v3, v2, :cond_2

    .line 12
    .line 13
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    check-cast v4, Lz0/p0;

    .line 18
    .line 19
    iget-object v4, v4, Lz0/p0;->c:Lz0/L;

    .line 20
    .line 21
    invoke-static {v4, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-eqz v4, :cond_1

    .line 26
    .line 27
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    monitor-exit v0

    .line 30
    new-instance v0, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-static {v0, p0, p1}, Lz0/U0;->J(Ljava/util/ArrayList;Lz0/U0;Lz0/L;)V

    .line 36
    .line 37
    .line 38
    :goto_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_0

    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    invoke-virtual {p0, v0, v1}, Lz0/U0;->K(Ljava/util/List;LF/L;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    invoke-static {v0, p0, p1}, Lz0/U0;->J(Ljava/util/ArrayList;Lz0/U0;Lz0/L;)V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_0
    return-void

    .line 53
    :catchall_0
    move-exception p0

    .line 54
    goto :goto_2

    .line 55
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    monitor-exit v0

    .line 59
    return-void

    .line 60
    :goto_2
    monitor-exit v0

    .line 61
    throw p0
.end method

.method public final K(Ljava/util/List;LF/L;)Ljava/util/List;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lz0/p0;",
            ">;",
            "LF/L<",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/util/List<",
            "Lz0/L;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    new-instance v2, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    invoke-direct {v2, v3}, Ljava/util/HashMap;-><init>(I)V

    .line 12
    .line 13
    .line 14
    move-object v3, v1

    .line 15
    check-cast v3, Ljava/util/Collection;

    .line 16
    .line 17
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    const/4 v5, 0x0

    .line 22
    :goto_0
    if-ge v5, v3, :cond_1

    .line 23
    .line 24
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    move-object v7, v6

    .line 29
    check-cast v7, Lz0/p0;

    .line 30
    .line 31
    iget-object v7, v7, Lz0/p0;->c:Lz0/L;

    .line 32
    .line 33
    invoke-virtual {v2, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v8

    .line 37
    if-nez v8, :cond_0

    .line 38
    .line 39
    new-instance v8, Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    :cond_0
    check-cast v8, Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    add-int/lit8 v5, v5, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    invoke-virtual {v2}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-eqz v3, :cond_15

    .line 68
    .line 69
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    check-cast v3, Ljava/util/Map$Entry;

    .line 74
    .line 75
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    check-cast v5, Lz0/L;

    .line 80
    .line 81
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    check-cast v3, Ljava/util/List;

    .line 86
    .line 87
    invoke-interface {v5}, Lz0/L;->t()Z

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    if-eqz v6, :cond_2

    .line 92
    .line 93
    const-string v6, "Check failed"

    .line 94
    .line 95
    invoke-static {v6}, Lz0/v;->a(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    :cond_2
    new-instance v6, Lb9/a;

    .line 99
    .line 100
    const/16 v7, 0x9

    .line 101
    .line 102
    invoke-direct {v6, v5, v7}, Lb9/a;-><init>(Ljava/lang/Object;I)V

    .line 103
    .line 104
    .line 105
    new-instance v7, Lcom/apple/mediaservices/amsuikit/pageview/b;

    .line 106
    .line 107
    const/4 v8, 0x2

    .line 108
    move-object/from16 v9, p2

    .line 109
    .line 110
    invoke-direct {v7, v5, v8, v9}, Lcom/apple/mediaservices/amsuikit/pageview/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 114
    .line 115
    .line 116
    move-result-object v8

    .line 117
    instance-of v10, v8, LM0/b;

    .line 118
    .line 119
    if-eqz v10, :cond_3

    .line 120
    .line 121
    check-cast v8, LM0/b;

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_3
    const/4 v8, 0x0

    .line 125
    :goto_2
    if-eqz v8, :cond_14

    .line 126
    .line 127
    invoke-virtual {v8, v6, v7}, LM0/b;->C(Loi/l;Loi/l;)LM0/b;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    if-eqz v6, :cond_14

    .line 132
    .line 133
    :try_start_0
    invoke-virtual {v6}, LM0/g;->j()LM0/g;

    .line 134
    .line 135
    .line 136
    move-result-object v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 137
    :try_start_1
    iget-object v8, v0, Lz0/U0;->d:Ljava/lang/Object;

    .line 138
    .line 139
    monitor-enter v8
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 140
    :try_start_2
    new-instance v10, Ljava/util/ArrayList;

    .line 141
    .line 142
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 143
    .line 144
    .line 145
    move-result v12

    .line 146
    invoke-direct {v10, v12}, Ljava/util/ArrayList;-><init>(I)V

    .line 147
    .line 148
    .line 149
    move-object v12, v3

    .line 150
    check-cast v12, Ljava/util/Collection;

    .line 151
    .line 152
    invoke-interface {v12}, Ljava/util/Collection;->size()I

    .line 153
    .line 154
    .line 155
    move-result v12

    .line 156
    const/4 v13, 0x0

    .line 157
    :goto_3
    if-ge v13, v12, :cond_5

    .line 158
    .line 159
    invoke-interface {v3, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v14

    .line 163
    check-cast v14, Lz0/p0;

    .line 164
    .line 165
    iget-object v15, v0, Lz0/U0;->m:LF/K;

    .line 166
    .line 167
    iget-object v4, v14, Lz0/p0;->a:Lz0/n0;

    .line 168
    .line 169
    invoke-static {v15, v4}, LB0/b;->c(LF/K;Lz0/n0;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    move-object v15, v4

    .line 174
    check-cast v15, Lz0/p0;

    .line 175
    .line 176
    if-eqz v15, :cond_4

    .line 177
    .line 178
    iget-object v11, v0, Lz0/U0;->n:Lb0/b1;

    .line 179
    .line 180
    invoke-virtual {v11, v15}, Lb0/b1;->c(Lz0/p0;)V

    .line 181
    .line 182
    .line 183
    goto :goto_4

    .line 184
    :catchall_0
    move-exception v0

    .line 185
    goto/16 :goto_f

    .line 186
    .line 187
    :cond_4
    :goto_4
    new-instance v11, Lkotlin/Pair;

    .line 188
    .line 189
    invoke-direct {v11, v14, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    add-int/lit8 v13, v13, 0x1

    .line 196
    .line 197
    goto :goto_3

    .line 198
    :cond_5
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 199
    .line 200
    .line 201
    move-result v3

    .line 202
    const/4 v4, 0x0

    .line 203
    :goto_5
    if-ge v4, v3, :cond_b

    .line 204
    .line 205
    invoke-virtual {v10, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v11

    .line 209
    check-cast v11, Lkotlin/Pair;

    .line 210
    .line 211
    invoke-virtual {v11}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v12

    .line 215
    if-nez v12, :cond_a

    .line 216
    .line 217
    iget-object v12, v0, Lz0/U0;->n:Lb0/b1;

    .line 218
    .line 219
    invoke-virtual {v11}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v11

    .line 223
    check-cast v11, Lz0/p0;

    .line 224
    .line 225
    iget-object v11, v11, Lz0/p0;->a:Lz0/n0;

    .line 226
    .line 227
    iget-object v12, v12, Lb0/b1;->a:Ljava/lang/Object;

    .line 228
    .line 229
    check-cast v12, LF/K;

    .line 230
    .line 231
    invoke-virtual {v12, v11}, LF/V;->a(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v11

    .line 235
    if-eqz v11, :cond_a

    .line 236
    .line 237
    new-instance v3, Ljava/util/ArrayList;

    .line 238
    .line 239
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 240
    .line 241
    .line 242
    move-result v4

    .line 243
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 247
    .line 248
    .line 249
    move-result v4

    .line 250
    const/4 v11, 0x0

    .line 251
    :goto_6
    if-ge v11, v4, :cond_9

    .line 252
    .line 253
    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v12

    .line 257
    check-cast v12, Lkotlin/Pair;

    .line 258
    .line 259
    invoke-virtual {v12}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v13

    .line 263
    if-nez v13, :cond_8

    .line 264
    .line 265
    iget-object v13, v0, Lz0/U0;->n:Lb0/b1;

    .line 266
    .line 267
    invoke-virtual {v12}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v14

    .line 271
    check-cast v14, Lz0/p0;

    .line 272
    .line 273
    iget-object v14, v14, Lz0/p0;->a:Lz0/n0;

    .line 274
    .line 275
    iget-object v15, v13, Lb0/b1;->a:Ljava/lang/Object;

    .line 276
    .line 277
    check-cast v15, LF/K;

    .line 278
    .line 279
    invoke-static {v15, v14}, LB0/b;->c(LF/K;Lz0/n0;)Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v14

    .line 283
    check-cast v14, Lz0/u0;

    .line 284
    .line 285
    invoke-virtual {v15}, LF/V;->e()Z

    .line 286
    .line 287
    .line 288
    move-result v15

    .line 289
    if-eqz v15, :cond_6

    .line 290
    .line 291
    iget-object v13, v13, Lb0/b1;->b:Ljava/lang/Object;

    .line 292
    .line 293
    check-cast v13, LF/K;

    .line 294
    .line 295
    invoke-virtual {v13}, LF/K;->g()V

    .line 296
    .line 297
    .line 298
    :cond_6
    if-nez v14, :cond_7

    .line 299
    .line 300
    goto :goto_7

    .line 301
    :cond_7
    iget-object v13, v14, Lz0/u0;->a:Lz0/p0;

    .line 302
    .line 303
    iget-object v14, v14, Lz0/u0;->b:Lz0/p0;

    .line 304
    .line 305
    iget-object v15, v0, Lz0/U0;->p:LF/K;

    .line 306
    .line 307
    invoke-static {v15, v14, v13}, LB0/b;->a(LF/K;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v12}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v12

    .line 314
    new-instance v14, Lkotlin/Pair;

    .line 315
    .line 316
    invoke-direct {v14, v12, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 317
    .line 318
    .line 319
    move-object v12, v14

    .line 320
    :cond_8
    :goto_7
    invoke-virtual {v3, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 321
    .line 322
    .line 323
    add-int/lit8 v11, v11, 0x1

    .line 324
    .line 325
    goto :goto_6

    .line 326
    :cond_9
    move-object v10, v3

    .line 327
    goto :goto_8

    .line 328
    :cond_a
    add-int/lit8 v4, v4, 0x1

    .line 329
    .line 330
    goto :goto_5

    .line 331
    :cond_b
    :goto_8
    :try_start_3
    monitor-exit v8

    .line 332
    invoke-interface {v10}, Ljava/util/Collection;->size()I

    .line 333
    .line 334
    .line 335
    move-result v3

    .line 336
    const/4 v4, 0x0

    .line 337
    :goto_9
    if-ge v4, v3, :cond_13

    .line 338
    .line 339
    invoke-interface {v10, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v8

    .line 343
    check-cast v8, Lkotlin/Pair;

    .line 344
    .line 345
    invoke-virtual {v8}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object v8

    .line 349
    if-nez v8, :cond_c

    .line 350
    .line 351
    add-int/lit8 v4, v4, 0x1

    .line 352
    .line 353
    goto :goto_9

    .line 354
    :cond_c
    invoke-interface {v10}, Ljava/util/Collection;->size()I

    .line 355
    .line 356
    .line 357
    move-result v3

    .line 358
    const/4 v4, 0x0

    .line 359
    :goto_a
    if-ge v4, v3, :cond_13

    .line 360
    .line 361
    invoke-interface {v10, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    move-result-object v8

    .line 365
    check-cast v8, Lkotlin/Pair;

    .line 366
    .line 367
    invoke-virtual {v8}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v8

    .line 371
    if-eqz v8, :cond_d

    .line 372
    .line 373
    add-int/lit8 v4, v4, 0x1

    .line 374
    .line 375
    goto :goto_a

    .line 376
    :cond_d
    new-instance v3, Ljava/util/ArrayList;

    .line 377
    .line 378
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 379
    .line 380
    .line 381
    move-result v4

    .line 382
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 383
    .line 384
    .line 385
    invoke-interface {v10}, Ljava/util/Collection;->size()I

    .line 386
    .line 387
    .line 388
    move-result v4

    .line 389
    const/4 v8, 0x0

    .line 390
    :goto_b
    if-ge v8, v4, :cond_10

    .line 391
    .line 392
    invoke-interface {v10, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v11

    .line 396
    check-cast v11, Lkotlin/Pair;

    .line 397
    .line 398
    invoke-virtual {v11}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    move-result-object v12

    .line 402
    if-nez v12, :cond_e

    .line 403
    .line 404
    invoke-virtual {v11}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    move-result-object v11

    .line 408
    check-cast v11, Lz0/p0;

    .line 409
    .line 410
    goto :goto_c

    .line 411
    :catchall_1
    move-exception v0

    .line 412
    goto :goto_10

    .line 413
    :cond_e
    const/4 v11, 0x0

    .line 414
    :goto_c
    if-eqz v11, :cond_f

    .line 415
    .line 416
    invoke-virtual {v3, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 417
    .line 418
    .line 419
    :cond_f
    add-int/lit8 v8, v8, 0x1

    .line 420
    .line 421
    goto :goto_b

    .line 422
    :cond_10
    iget-object v4, v0, Lz0/U0;->d:Ljava/lang/Object;

    .line 423
    .line 424
    monitor-enter v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 425
    :try_start_4
    iget-object v8, v0, Lz0/U0;->l:Ljava/util/ArrayList;

    .line 426
    .line 427
    invoke-static {v3, v8}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 428
    .line 429
    .line 430
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 431
    .line 432
    :try_start_5
    monitor-exit v4

    .line 433
    new-instance v3, Ljava/util/ArrayList;

    .line 434
    .line 435
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 436
    .line 437
    .line 438
    move-result v4

    .line 439
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 440
    .line 441
    .line 442
    invoke-interface {v10}, Ljava/util/Collection;->size()I

    .line 443
    .line 444
    .line 445
    move-result v4

    .line 446
    const/4 v8, 0x0

    .line 447
    :goto_d
    if-ge v8, v4, :cond_12

    .line 448
    .line 449
    invoke-interface {v10, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 450
    .line 451
    .line 452
    move-result-object v11

    .line 453
    move-object v12, v11

    .line 454
    check-cast v12, Lkotlin/Pair;

    .line 455
    .line 456
    invoke-virtual {v12}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object v12

    .line 460
    if-eqz v12, :cond_11

    .line 461
    .line 462
    invoke-virtual {v3, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 463
    .line 464
    .line 465
    :cond_11
    add-int/lit8 v8, v8, 0x1

    .line 466
    .line 467
    goto :goto_d

    .line 468
    :cond_12
    move-object v10, v3

    .line 469
    goto :goto_e

    .line 470
    :catchall_2
    move-exception v0

    .line 471
    monitor-exit v4

    .line 472
    throw v0

    .line 473
    :cond_13
    :goto_e
    invoke-interface {v5, v10}, Lz0/L;->o(Ljava/util/ArrayList;)V

    .line 474
    .line 475
    .line 476
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 477
    .line 478
    :try_start_6
    invoke-static {v7}, LM0/g;->q(LM0/g;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 479
    .line 480
    .line 481
    invoke-static {v6}, Lz0/U0;->y(LM0/b;)V

    .line 482
    .line 483
    .line 484
    goto/16 :goto_1

    .line 485
    .line 486
    :goto_f
    :try_start_7
    monitor-exit v8

    .line 487
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 488
    :goto_10
    :try_start_8
    invoke-static {v7}, LM0/g;->q(LM0/g;)V

    .line 489
    .line 490
    .line 491
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 492
    :catchall_3
    move-exception v0

    .line 493
    invoke-static {v6}, Lz0/U0;->y(LM0/b;)V

    .line 494
    .line 495
    .line 496
    throw v0

    .line 497
    :cond_14
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 498
    .line 499
    const-string v1, "Cannot create a mutable snapshot of an read-only snapshot"

    .line 500
    .line 501
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 502
    .line 503
    .line 504
    throw v0

    .line 505
    :cond_15
    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 506
    .line 507
    .line 508
    move-result-object v0

    .line 509
    check-cast v0, Ljava/lang/Iterable;

    .line 510
    .line 511
    invoke-static {v0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 512
    .line 513
    .line 514
    move-result-object v0

    .line 515
    return-object v0
.end method

.method public final L(Lz0/L;LF/L;)Lz0/L;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/L;",
            "LF/L<",
            "Ljava/lang/Object;",
            ">;)",
            "Lz0/L;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lz0/L;->t()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_4

    .line 7
    .line 8
    invoke-interface {p1}, Lz0/w;->e()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_4

    .line 13
    .line 14
    iget-object p0, p0, Lz0/U0;->r:Ljava/util/LinkedHashSet;

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-interface {p0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-ne p0, v0, :cond_0

    .line 24
    .line 25
    goto :goto_3

    .line 26
    :cond_0
    new-instance p0, Lb9/a;

    .line 27
    .line 28
    const/16 v2, 0x9

    .line 29
    .line 30
    invoke-direct {p0, p1, v2}, Lb9/a;-><init>(Ljava/lang/Object;I)V

    .line 31
    .line 32
    .line 33
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/b;

    .line 34
    .line 35
    const/4 v3, 0x2

    .line 36
    invoke-direct {v2, p1, v3, p2}, Lcom/apple/mediaservices/amsuikit/pageview/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    instance-of v4, v3, LM0/b;

    .line 44
    .line 45
    if-eqz v4, :cond_1

    .line 46
    .line 47
    check-cast v3, LM0/b;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    move-object v3, v1

    .line 51
    :goto_0
    if-eqz v3, :cond_3

    .line 52
    .line 53
    invoke-virtual {v3, p0, v2}, LM0/b;->C(Loi/l;Loi/l;)LM0/b;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    if-eqz p0, :cond_3

    .line 58
    .line 59
    :try_start_0
    invoke-virtual {p0}, LM0/g;->j()LM0/g;

    .line 60
    .line 61
    .line 62
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 63
    if-eqz p2, :cond_2

    .line 64
    .line 65
    :try_start_1
    invoke-virtual {p2}, LF/X;->c()Z

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-ne v3, v0, :cond_2

    .line 70
    .line 71
    new-instance v0, LRb/r;

    .line 72
    .line 73
    const/4 v3, 0x3

    .line 74
    invoke-direct {v0, p2, v3, p1}, LRb/r;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    invoke-interface {p1, v0}, Lz0/L;->g(LRb/r;)V

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :catchall_0
    move-exception p1

    .line 82
    goto :goto_2

    .line 83
    :cond_2
    :goto_1
    invoke-interface {p1}, Lz0/L;->l()Z

    .line 84
    .line 85
    .line 86
    move-result p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 87
    :try_start_2
    invoke-static {v2}, LM0/g;->q(LM0/g;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 88
    .line 89
    .line 90
    invoke-static {p0}, Lz0/U0;->y(LM0/b;)V

    .line 91
    .line 92
    .line 93
    if-eqz p2, :cond_4

    .line 94
    .line 95
    return-object p1

    .line 96
    :goto_2
    :try_start_3
    invoke-static {v2}, LM0/g;->q(LM0/g;)V

    .line 97
    .line 98
    .line 99
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 100
    :catchall_1
    move-exception p1

    .line 101
    invoke-static {p0}, Lz0/U0;->y(LM0/b;)V

    .line 102
    .line 103
    .line 104
    throw p1

    .line 105
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 106
    .line 107
    const-string p1, "Cannot create a mutable snapshot of an read-only snapshot"

    .line 108
    .line 109
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    throw p0

    .line 113
    :cond_4
    :goto_3
    return-object v1
.end method

.method public final M(Ljava/lang/Throwable;Lz0/L;)V
    .locals 3

    .line 1
    sget-object v0, Lz0/U0;->B:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    instance-of v0, p1, Lz0/m;

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, Lz0/U0;->d:Ljava/lang/Object;

    .line 20
    .line 21
    monitor-enter v0

    .line 22
    :try_start_0
    iget-object v1, p0, Lz0/U0;->k:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lz0/U0;->j:LB0/c;

    .line 28
    .line 29
    invoke-virtual {v1}, LB0/c;->o()V

    .line 30
    .line 31
    .line 32
    new-instance v1, LF/L;

    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    invoke-direct {v1, v2}, LF/L;-><init>(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iput-object v1, p0, Lz0/U0;->i:LF/L;

    .line 39
    .line 40
    iget-object v1, p0, Lz0/U0;->l:Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, Lz0/U0;->m:LF/K;

    .line 46
    .line 47
    invoke-virtual {v1}, LF/K;->g()V

    .line 48
    .line 49
    .line 50
    iget-object v1, p0, Lz0/U0;->o:LF/K;

    .line 51
    .line 52
    invoke-virtual {v1}, LF/K;->g()V

    .line 53
    .line 54
    .line 55
    new-instance v1, Lz0/U0$b;

    .line 56
    .line 57
    invoke-direct {v1, p1}, Lz0/U0$b;-><init>(Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    iput-object v1, p0, Lz0/U0;->t:Lz0/U0$b;

    .line 61
    .line 62
    if-eqz p2, :cond_0

    .line 63
    .line 64
    invoke-virtual {p0, p2}, Lz0/U0;->O(Lz0/L;)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :catchall_0
    move-exception p0

    .line 69
    goto :goto_1

    .line 70
    :cond_0
    :goto_0
    invoke-virtual {p0}, Lz0/U0;->B()LNj/j;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 71
    .line 72
    .line 73
    monitor-exit v0

    .line 74
    return-void

    .line 75
    :goto_1
    monitor-exit v0

    .line 76
    throw p0

    .line 77
    :cond_1
    iget-object p2, p0, Lz0/U0;->d:Ljava/lang/Object;

    .line 78
    .line 79
    monitor-enter p2

    .line 80
    :try_start_1
    iget-object v0, p0, Lz0/U0;->t:Lz0/U0$b;

    .line 81
    .line 82
    if-nez v0, :cond_2

    .line 83
    .line 84
    new-instance v0, Lz0/U0$b;

    .line 85
    .line 86
    invoke-direct {v0, p1}, Lz0/U0$b;-><init>(Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    iput-object v0, p0, Lz0/U0;->t:Lz0/U0$b;

    .line 90
    .line 91
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 92
    .line 93
    monitor-exit p2

    .line 94
    throw p1

    .line 95
    :catchall_1
    move-exception p0

    .line 96
    goto :goto_2

    .line 97
    :cond_2
    :try_start_2
    iget-object p0, v0, Lz0/U0$b;->a:Ljava/lang/Throwable;

    .line 98
    .line 99
    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 100
    :goto_2
    monitor-exit p2

    .line 101
    throw p0
.end method

.method public final N()Z
    .locals 6

    .line 1
    iget-object v0, p0, Lz0/U0;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lz0/U0;->i:LF/L;

    .line 5
    .line 6
    invoke-virtual {v1}, LF/X;->b()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lz0/U0;->D()Z

    .line 13
    .line 14
    .line 15
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    monitor-exit v0

    .line 17
    return p0

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    goto/16 :goto_4

    .line 20
    .line 21
    :cond_0
    :try_start_1
    invoke-virtual {p0}, Lz0/U0;->G()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lz0/U0;->i:LF/L;

    .line 26
    .line 27
    new-instance v3, LB0/e;

    .line 28
    .line 29
    invoke-direct {v3, v2}, LB0/e;-><init>(LF/X;)V

    .line 30
    .line 31
    .line 32
    new-instance v2, LF/L;

    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-direct {v2, v4}, LF/L;-><init>(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iput-object v2, p0, Lz0/U0;->i:LF/L;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    .line 40
    monitor-exit v0

    .line 41
    :try_start_2
    move-object v0, v1

    .line 42
    check-cast v0, Ljava/util/Collection;

    .line 43
    .line 44
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    const/4 v2, 0x0

    .line 49
    :goto_0
    if-ge v2, v0, :cond_1

    .line 50
    .line 51
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    check-cast v4, Lz0/L;

    .line 56
    .line 57
    invoke-interface {v4, v3}, Lz0/L;->h(LB0/e;)V

    .line 58
    .line 59
    .line 60
    iget-object v4, p0, Lz0/U0;->v:LQj/y0;

    .line 61
    .line 62
    invoke-virtual {v4}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    check-cast v4, Lz0/U0$d;

    .line 67
    .line 68
    sget-object v5, Lz0/U0$d;->ShuttingDown:Lz0/U0$d;

    .line 69
    .line 70
    invoke-virtual {v4, v5}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 71
    .line 72
    .line 73
    move-result v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 74
    if-lez v4, :cond_1

    .line 75
    .line 76
    add-int/lit8 v2, v2, 0x1

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :catchall_1
    move-exception v0

    .line 80
    goto :goto_2

    .line 81
    :cond_1
    iget-object v0, p0, Lz0/U0;->d:Ljava/lang/Object;

    .line 82
    .line 83
    monitor-enter v0

    .line 84
    :try_start_3
    invoke-virtual {p0}, Lz0/U0;->B()LNj/j;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    if-nez v1, :cond_2

    .line 89
    .line 90
    invoke-virtual {p0}, Lz0/U0;->D()Z

    .line 91
    .line 92
    .line 93
    move-result p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 94
    monitor-exit v0

    .line 95
    return p0

    .line 96
    :catchall_2
    move-exception p0

    .line 97
    goto :goto_1

    .line 98
    :cond_2
    :try_start_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 99
    .line 100
    const-string v1, "called outside of runRecomposeAndApplyChanges"

    .line 101
    .line 102
    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 106
    :goto_1
    monitor-exit v0

    .line 107
    throw p0

    .line 108
    :goto_2
    iget-object v1, p0, Lz0/U0;->d:Ljava/lang/Object;

    .line 109
    .line 110
    monitor-enter v1

    .line 111
    :try_start_5
    iget-object p0, p0, Lz0/U0;->i:LF/L;

    .line 112
    .line 113
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    .line 115
    .line 116
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    if-eqz v3, :cond_3

    .line 125
    .line 126
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    invoke-virtual {p0, v3}, LF/L;->k(Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 131
    .line 132
    .line 133
    goto :goto_3

    .line 134
    :cond_3
    monitor-exit v1

    .line 135
    throw v0

    .line 136
    :catchall_3
    move-exception p0

    .line 137
    monitor-exit v1

    .line 138
    throw p0

    .line 139
    :goto_4
    monitor-exit v0

    .line 140
    throw p0
.end method

.method public final O(Lz0/L;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lz0/U0;->q:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lz0/U0;->q:Ljava/util/ArrayList;

    .line 11
    .line 12
    :cond_0
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    :cond_1
    iget-object v0, p0, Lz0/U0;->g:Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_2

    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    iput-object p1, p0, Lz0/U0;->h:Ljava/lang/Object;

    .line 31
    .line 32
    :cond_2
    return-void
.end method

.method public final P(Lgi/i;)Ljava/lang/Object;
    .locals 4

    .line 1
    new-instance v0, Lz0/Y0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lz0/Y0;-><init>(Lz0/U0;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p1}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-static {v2}, Lz0/m0;->a(Lei/e;)Lz0/k0;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    new-instance v3, Lz0/W0;

    .line 16
    .line 17
    invoke-direct {v3, p0, v0, v2, v1}, Lz0/W0;-><init>(Lz0/U0;Lz0/Y0;Lz0/k0;Lkotlin/coroutines/Continuation;)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Lz0/U0;->b:Lz0/e;

    .line 21
    .line 22
    invoke-static {p0, v3, p1}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 27
    .line 28
    if-ne p0, p1, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    :goto_0
    if-ne p0, p1, :cond_1

    .line 34
    .line 35
    return-object p0

    .line 36
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method

.method public final a(Lz0/L;Loi/p;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/L;",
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
    invoke-interface {p1}, Lz0/L;->t()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lz0/U0;->d:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    iget-object v2, p0, Lz0/U0;->v:LQj/y0;

    .line 9
    .line 10
    invoke-virtual {v2}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    check-cast v2, Lz0/U0$d;

    .line 15
    .line 16
    sget-object v3, Lz0/U0$d;->ShuttingDown:Lz0/U0$d;

    .line 17
    .line 18
    invoke-virtual {v2, v3}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const/4 v4, 0x1

    .line 23
    if-lez v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Lz0/U0;->G()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v2, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    xor-int/2addr v4, v2

    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception p0

    .line 36
    goto/16 :goto_6

    .line 37
    .line 38
    :cond_0
    :goto_0
    monitor-exit v1

    .line 39
    :try_start_1
    new-instance v1, Lb9/a;

    .line 40
    .line 41
    const/16 v2, 0x9

    .line 42
    .line 43
    invoke-direct {v1, p1, v2}, Lb9/a;-><init>(Ljava/lang/Object;I)V

    .line 44
    .line 45
    .line 46
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/b;

    .line 47
    .line 48
    const/4 v5, 0x0

    .line 49
    const/4 v6, 0x2

    .line 50
    invoke-direct {v2, p1, v6, v5}, Lcom/apple/mediaservices/amsuikit/pageview/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    instance-of v7, v6, LM0/b;

    .line 58
    .line 59
    if-eqz v7, :cond_1

    .line 60
    .line 61
    check-cast v6, LM0/b;

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    move-object v6, v5

    .line 65
    :goto_1
    if-eqz v6, :cond_5

    .line 66
    .line 67
    invoke-virtual {v6, v1, v2}, LM0/b;->C(Loi/l;Loi/l;)LM0/b;

    .line 68
    .line 69
    .line 70
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 71
    if-eqz v1, :cond_5

    .line 72
    .line 73
    :try_start_2
    invoke-virtual {v1}, LM0/g;->j()LM0/g;

    .line 74
    .line 75
    .line 76
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_6

    .line 77
    :try_start_3
    invoke-interface {p1, p2}, Lz0/L;->s(Loi/p;)V

    .line 78
    .line 79
    .line 80
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_5

    .line 81
    .line 82
    :try_start_4
    invoke-static {v2}, LM0/g;->q(LM0/g;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_6

    .line 83
    .line 84
    .line 85
    :try_start_5
    invoke-static {v1}, Lz0/U0;->y(LM0/b;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 86
    .line 87
    .line 88
    iget-object p2, p0, Lz0/U0;->d:Ljava/lang/Object;

    .line 89
    .line 90
    monitor-enter p2

    .line 91
    :try_start_6
    iget-object v1, p0, Lz0/U0;->v:LQj/y0;

    .line 92
    .line 93
    invoke-virtual {v1}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    check-cast v1, Lz0/U0$d;

    .line 98
    .line 99
    invoke-virtual {v1, v3}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-lez v1, :cond_2

    .line 104
    .line 105
    invoke-virtual {p0}, Lz0/U0;->G()Ljava/util/List;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-interface {v1, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    if-nez v1, :cond_2

    .line 114
    .line 115
    iget-object v1, p0, Lz0/U0;->g:Ljava/util/ArrayList;

    .line 116
    .line 117
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    iput-object v5, p0, Lz0/U0;->h:Ljava/lang/Object;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :catchall_1
    move-exception p0

    .line 124
    goto :goto_3

    .line 125
    :cond_2
    :goto_2
    monitor-exit p2

    .line 126
    if-nez v0, :cond_3

    .line 127
    .line 128
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    invoke-virtual {p2}, LM0/g;->m()V

    .line 133
    .line 134
    .line 135
    :cond_3
    :try_start_7
    invoke-virtual {p0, p1}, Lz0/U0;->I(Lz0/L;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 136
    .line 137
    .line 138
    :try_start_8
    invoke-interface {p1}, Lz0/L;->r()V

    .line 139
    .line 140
    .line 141
    invoke-interface {p1}, Lz0/L;->f()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 142
    .line 143
    .line 144
    if-nez v0, :cond_4

    .line 145
    .line 146
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    invoke-virtual {p0}, LM0/g;->m()V

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    :catchall_2
    move-exception p1

    .line 155
    invoke-virtual {p0, p1, v5}, Lz0/U0;->M(Ljava/lang/Throwable;Lz0/L;)V

    .line 156
    .line 157
    .line 158
    :cond_4
    return-void

    .line 159
    :catchall_3
    move-exception p2

    .line 160
    invoke-virtual {p0, p2, p1}, Lz0/U0;->M(Ljava/lang/Throwable;Lz0/L;)V

    .line 161
    .line 162
    .line 163
    return-void

    .line 164
    :goto_3
    monitor-exit p2

    .line 165
    throw p0

    .line 166
    :catchall_4
    move-exception p2

    .line 167
    goto :goto_4

    .line 168
    :catchall_5
    move-exception p2

    .line 169
    :try_start_9
    invoke-static {v2}, LM0/g;->q(LM0/g;)V

    .line 170
    .line 171
    .line 172
    throw p2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 173
    :catchall_6
    move-exception p2

    .line 174
    :try_start_a
    invoke-static {v1}, Lz0/U0;->y(LM0/b;)V

    .line 175
    .line 176
    .line 177
    throw p2

    .line 178
    :cond_5
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 179
    .line 180
    const-string v0, "Cannot create a mutable snapshot of an read-only snapshot"

    .line 181
    .line 182
    invoke-direct {p2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    throw p2
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 186
    :goto_4
    if-eqz v4, :cond_6

    .line 187
    .line 188
    iget-object v0, p0, Lz0/U0;->d:Ljava/lang/Object;

    .line 189
    .line 190
    monitor-enter v0

    .line 191
    :try_start_b
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_7

    .line 192
    .line 193
    monitor-exit v0

    .line 194
    goto :goto_5

    .line 195
    :catchall_7
    move-exception p0

    .line 196
    monitor-exit v0

    .line 197
    throw p0

    .line 198
    :cond_6
    :goto_5
    invoke-virtual {p0, p2, p1}, Lz0/U0;->M(Ljava/lang/Throwable;Lz0/L;)V

    .line 199
    .line 200
    .line 201
    return-void

    .line 202
    :goto_6
    monitor-exit v1

    .line 203
    throw p0
.end method

.method public final b(Lz0/L;Lz0/i1;Loi/p;)LF/X;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/L;",
            "Lz0/i1;",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)",
            "LF/X<",
            "Lz0/S0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lz0/U0;->w:LH0/p;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    invoke-interface {p1, p2}, Lz0/L;->q(Lz0/i1;)Lz0/i1;

    .line 5
    .line 6
    .line 7
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    :try_start_1
    invoke-virtual {p0, p1, p3}, Lz0/U0;->a(Lz0/L;Loi/p;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LH0/p;->a()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, LF/L;

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    sget-object p0, LF/Y;->a:LF/L;

    .line 21
    .line 22
    const-string p3, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>"

    .line 23
    .line 24
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 25
    .line 26
    .line 27
    :goto_0
    :try_start_2
    invoke-interface {p1, p2}, Lz0/L;->q(Lz0/i1;)Lz0/i1;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, LH0/p;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    return-object p0

    .line 34
    :catchall_0
    move-exception p0

    .line 35
    goto :goto_1

    .line 36
    :catchall_1
    move-exception p0

    .line 37
    :try_start_3
    invoke-interface {p1, p2}, Lz0/L;->q(Lz0/i1;)Lz0/i1;

    .line 38
    .line 39
    .line 40
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 41
    :goto_1
    invoke-virtual {v0, v1}, LH0/p;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    throw p0
.end method

.method public final c(Lz0/p0;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lz0/U0;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lz0/U0;->m:LF/K;

    .line 5
    .line 6
    iget-object v2, p1, Lz0/p0;->a:Lz0/n0;

    .line 7
    .line 8
    invoke-static {v1, v2, p1}, LB0/b;->a(LF/K;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p1, Lz0/p0;->h:Ljava/util/ArrayList;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-static {p0, p1, p1}, Lz0/U0;->A(Lz0/U0;Lz0/p0;Lz0/p0;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception p0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    :goto_0
    invoke-virtual {p0}, Lz0/U0;->B()LNj/j;

    .line 22
    .line 23
    .line 24
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    monitor-exit v0

    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    check-cast p0, LNj/l;

    .line 31
    .line 32
    invoke-virtual {p0, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void

    .line 36
    :goto_1
    monitor-exit v0

    .line 37
    throw p0
.end method

.method public final e()Z
    .locals 0

    .line 1
    sget-object p0, Lz0/U0;->B:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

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

.method public final f()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final g()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final h()J
    .locals 2

    .line 1
    const/16 p0, 0x3e8

    .line 2
    .line 3
    int-to-long v0, p0

    .line 4
    return-wide v0
.end method

.method public final i()Lz0/w;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final k()Lei/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lz0/U0;->y:Lei/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final l()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final m(Lz0/L;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lz0/U0;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lz0/U0;->j:LB0/c;

    .line 5
    .line 6
    invoke-virtual {v1, p1}, LB0/c;->q(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lz0/U0;->j:LB0/c;

    .line 13
    .line 14
    invoke-virtual {v1, p1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lz0/U0;->B()LNj/j;

    .line 18
    .line 19
    .line 20
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    :goto_0
    monitor-exit v0

    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    check-cast p0, LNj/l;

    .line 31
    .line 32
    invoke-virtual {p0, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void

    .line 36
    :goto_1
    monitor-exit v0

    .line 37
    throw p0
.end method

.method public final n(Lz0/p0;Lz0/o0;Lz0/c;)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/p0;",
            "Lz0/o0;",
            "Lz0/c<",
            "*>;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    iget-object v4, v0, Lz0/U0;->d:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter v4

    .line 11
    :try_start_0
    iget-object v5, v0, Lz0/U0;->o:LF/K;

    .line 12
    .line 13
    invoke-virtual {v5, v1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object v5, v0, Lz0/U0;->p:LF/K;

    .line 17
    .line 18
    invoke-virtual {v5, v1}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    const-string v1, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>"

    .line 25
    .line 26
    sget-object v5, LF/Q;->b:LF/H;

    .line 27
    .line 28
    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    instance-of v5, v1, LF/H;

    .line 33
    .line 34
    if-eqz v5, :cond_1

    .line 35
    .line 36
    move-object v5, v1

    .line 37
    check-cast v5, LF/P;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    sget-object v5, LF/Q;->a:[Ljava/lang/Object;

    .line 41
    .line 42
    new-instance v5, LF/H;

    .line 43
    .line 44
    invoke-direct {v5, v3}, LF/H;-><init>(I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v5, v1}, LF/H;->g(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    invoke-virtual {v5}, LF/P;->e()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_5

    .line 55
    .line 56
    move-object/from16 v1, p3

    .line 57
    .line 58
    invoke-virtual {v2, v1, v5}, Lz0/o0;->b(Lz0/c;LF/P;)LF/K;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    iget-object v2, v1, LF/V;->b:[Ljava/lang/Object;

    .line 63
    .line 64
    iget-object v5, v1, LF/V;->c:[Ljava/lang/Object;

    .line 65
    .line 66
    iget-object v1, v1, LF/V;->a:[J

    .line 67
    .line 68
    array-length v6, v1

    .line 69
    add-int/lit8 v6, v6, -0x2

    .line 70
    .line 71
    if-ltz v6, :cond_5

    .line 72
    .line 73
    const/4 v7, 0x0

    .line 74
    move v8, v7

    .line 75
    :goto_1
    aget-wide v9, v1, v8

    .line 76
    .line 77
    not-long v11, v9

    .line 78
    const/4 v13, 0x7

    .line 79
    shl-long/2addr v11, v13

    .line 80
    and-long/2addr v11, v9

    .line 81
    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    and-long/2addr v11, v13

    .line 87
    cmp-long v11, v11, v13

    .line 88
    .line 89
    if-eqz v11, :cond_4

    .line 90
    .line 91
    sub-int v11, v8, v6

    .line 92
    .line 93
    not-int v11, v11

    .line 94
    ushr-int/lit8 v11, v11, 0x1f

    .line 95
    .line 96
    const/16 v12, 0x8

    .line 97
    .line 98
    rsub-int/lit8 v11, v11, 0x8

    .line 99
    .line 100
    move v13, v7

    .line 101
    :goto_2
    if-ge v13, v11, :cond_3

    .line 102
    .line 103
    const-wide/16 v14, 0xff

    .line 104
    .line 105
    and-long/2addr v14, v9

    .line 106
    const-wide/16 v16, 0x80

    .line 107
    .line 108
    cmp-long v14, v14, v16

    .line 109
    .line 110
    if-gez v14, :cond_2

    .line 111
    .line 112
    shl-int/lit8 v14, v8, 0x3

    .line 113
    .line 114
    add-int/2addr v14, v13

    .line 115
    aget-object v15, v2, v14

    .line 116
    .line 117
    aget-object v14, v5, v14

    .line 118
    .line 119
    check-cast v14, Lz0/o0;

    .line 120
    .line 121
    check-cast v15, Lz0/p0;

    .line 122
    .line 123
    move/from16 v16, v3

    .line 124
    .line 125
    iget-object v3, v0, Lz0/U0;->o:LF/K;

    .line 126
    .line 127
    invoke-virtual {v3, v15, v14}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    goto :goto_3

    .line 131
    :catchall_0
    move-exception v0

    .line 132
    goto :goto_5

    .line 133
    :cond_2
    move/from16 v16, v3

    .line 134
    .line 135
    :goto_3
    shr-long/2addr v9, v12

    .line 136
    add-int/lit8 v13, v13, 0x1

    .line 137
    .line 138
    move/from16 v3, v16

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_3
    move/from16 v16, v3

    .line 142
    .line 143
    if-ne v11, v12, :cond_5

    .line 144
    .line 145
    goto :goto_4

    .line 146
    :cond_4
    move/from16 v16, v3

    .line 147
    .line 148
    :goto_4
    if-eq v8, v6, :cond_5

    .line 149
    .line 150
    add-int/lit8 v8, v8, 0x1

    .line 151
    .line 152
    move/from16 v3, v16

    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 156
    .line 157
    monitor-exit v4

    .line 158
    return-void

    .line 159
    :goto_5
    monitor-exit v4

    .line 160
    throw v0
.end method

.method public final o(Lz0/p0;)Lz0/o0;
    .locals 1

    .line 1
    iget-object v0, p0, Lz0/U0;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Lz0/U0;->o:LF/K;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, LF/K;->k(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lz0/o0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return-object p0

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    monitor-exit v0

    .line 16
    throw p0
.end method

.method public final p(Lz0/L;Lz0/i1;LF/X;)LF/X;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/L;",
            "Lz0/i1;",
            "LF/X<",
            "Lz0/S0;",
            ">;)",
            "LF/X<",
            "Lz0/S0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lz0/U0;->w:LH0/p;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lz0/U0;->N()Z

    .line 5
    .line 6
    .line 7
    new-instance v2, LB0/e;

    .line 8
    .line 9
    invoke-direct {v2, p3}, LB0/e;-><init>(LF/X;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p1, v2}, Lz0/L;->h(LB0/e;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p1, p2}, Lz0/L;->q(Lz0/i1;)Lz0/i1;

    .line 16
    .line 17
    .line 18
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 19
    :try_start_1
    invoke-virtual {p0, p1, v1}, Lz0/U0;->L(Lz0/L;LF/L;)Lz0/L;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    if-eqz p3, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lz0/U0;->I(Lz0/L;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {p3}, Lz0/L;->r()V

    .line 29
    .line 30
    .line 31
    invoke-interface {p3}, Lz0/L;->f()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception p0

    .line 36
    goto :goto_2

    .line 37
    :cond_0
    :goto_0
    invoke-virtual {v0}, LH0/p;->a()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    check-cast p0, LF/L;

    .line 42
    .line 43
    if-eqz p0, :cond_1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    sget-object p0, LF/Y;->a:LF/L;

    .line 47
    .line 48
    const-string p3, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>"

    .line 49
    .line 50
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    .line 52
    .line 53
    :goto_1
    :try_start_2
    invoke-interface {p1, p2}, Lz0/L;->q(Lz0/i1;)Lz0/i1;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1}, LH0/p;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    return-object p0

    .line 60
    :catchall_1
    move-exception p0

    .line 61
    goto :goto_3

    .line 62
    :goto_2
    :try_start_3
    invoke-interface {p1, p2}, Lz0/L;->q(Lz0/i1;)Lz0/i1;

    .line 63
    .line 64
    .line 65
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 66
    :goto_3
    invoke-virtual {v0, v1}, LH0/p;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    throw p0
.end method

.method public final q(Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "LN0/e;",
            ">;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public final s(Lz0/S0;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lz0/U0;->w:LH0/p;

    .line 2
    .line 3
    invoke-virtual {p0}, LH0/p;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LF/L;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, LF/Y;->a()LF/L;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0, v0}, LH0/p;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {v0, p1}, LF/L;->d(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final t(Lz0/A;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lz0/U0;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lz0/U0;->r:Ljava/util/LinkedHashSet;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v1, p0, Lz0/U0;->r:Ljava/util/LinkedHashSet;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    invoke-interface {v1, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    monitor-exit v0

    .line 22
    return-void

    .line 23
    :goto_1
    monitor-exit v0

    .line 24
    throw p0
.end method

.method public final u(Landroidx/compose/ui/platform/c;)Lz0/f;
    .locals 1

    .line 1
    iget-object p0, p0, Lz0/U0;->c:Lz0/w0;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lz0/w0$a;

    .line 7
    .line 8
    invoke-direct {v0}, LH0/c$a;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, v0, Lz0/w0$a;->a:Landroidx/compose/ui/platform/c;

    .line 12
    .line 13
    iget-object p1, p0, Lz0/w0;->c:Lb9/Y;

    .line 14
    .line 15
    iget-object p0, p0, Lz0/w0;->b:LH0/c;

    .line 16
    .line 17
    invoke-virtual {p0, v0, p1}, LH0/c;->a(LH0/c$a;Loi/a;)Lz0/f;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public final x(Lz0/A;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lz0/U0;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lz0/U0;->g:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    iput-object v1, p0, Lz0/U0;->h:Ljava/lang/Object;

    .line 14
    .line 15
    :cond_0
    iget-object v1, p0, Lz0/U0;->j:LB0/c;

    .line 16
    .line 17
    invoke-virtual {v1, p1}, LB0/c;->s(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Lz0/U0;->k:Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-interface {p0, p1}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    monitor-exit v0

    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception p0

    .line 30
    monitor-exit v0

    .line 31
    throw p0
.end method

.method public final z()V
    .locals 3

    .line 1
    iget-object v0, p0, Lz0/U0;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lz0/U0;->v:LQj/y0;

    .line 5
    .line 6
    invoke-virtual {v1}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Lz0/U0$d;

    .line 11
    .line 12
    sget-object v2, Lz0/U0$d;->Idle:Lz0/U0$d;

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-ltz v1, :cond_0

    .line 19
    .line 20
    iget-object v1, p0, Lz0/U0;->v:LQj/y0;

    .line 21
    .line 22
    sget-object v2, Lz0/U0$d;->ShuttingDown:Lz0/U0$d;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, LQj/y0;->setValue(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception p0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    :goto_0
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    monitor-exit v0

    .line 33
    iget-object p0, p0, Lz0/U0;->x:LNj/t0;

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    invoke-virtual {p0, v0}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :goto_1
    monitor-exit v0

    .line 41
    throw p0
.end method
