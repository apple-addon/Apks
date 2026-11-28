.class public final LAa/l0$a;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "SourceFile"

# interfaces
.implements Loa/c;
.implements LAa/l0$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAa/l0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T",
        "Left:Ljava/lang/Object;",
        "TRight:",
        "Ljava/lang/Object;",
        "T",
        "LeftEnd:Ljava/lang/Object;",
        "TRightEnd:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Loa/c;",
        "LAa/l0$b;"
    }
.end annotation


# static fields
.field public static final n:Ljava/lang/Integer;

.field public static final o:Ljava/lang/Integer;

.field public static final p:Ljava/lang/Integer;

.field public static final q:Ljava/lang/Integer;

.field private static final serialVersionUID:J = -0x54414b546f40e739L


# instance fields
.field public final a:Lja/I;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/I<",
            "-TR;>;"
        }
    .end annotation
.end field

.field public final b:LDa/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDa/c<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Loa/b;

.field public final d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "LOa/j<",
            "TTRight;>;>;"
        }
    .end annotation
.end field

.field public final e:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "TTRight;>;"
        }
    .end annotation
.end field

.field public final f:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TT",
            "Left;",
            "+",
            "Lja/G<",
            "TT",
            "LeftEnd;",
            ">;>;"
        }
    .end annotation
.end field

.field public final h:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TTRight;+",
            "Lja/G<",
            "TTRightEnd;>;>;"
        }
    .end annotation
.end field

.field public final i:Lra/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/c<",
            "-TT",
            "Left;",
            "-",
            "Lja/B<",
            "TTRight;>;+TR;>;"
        }
    .end annotation
.end field

.field public final j:Ljava/util/concurrent/atomic/AtomicInteger;

.field public k:I

.field public l:I

.field public volatile m:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    sput-object v0, LAa/l0$a;->n:Ljava/lang/Integer;

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, LAa/l0$a;->o:Ljava/lang/Integer;

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sput-object v0, LAa/l0$a;->p:Ljava/lang/Integer;

    .line 21
    .line 22
    const/4 v0, 0x4

    .line 23
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, LAa/l0$a;->q:Ljava/lang/Integer;

    .line 28
    .line 29
    return-void
.end method

.method public constructor <init>(Lja/I;Lra/o;Lra/o;Lra/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TR;>;",
            "Lra/o<",
            "-TT",
            "Left;",
            "+",
            "Lja/G<",
            "TT",
            "LeftEnd;",
            ">;>;",
            "Lra/o<",
            "-TTRight;+",
            "Lja/G<",
            "TTRightEnd;>;>;",
            "Lra/c<",
            "-TT",
            "Left;",
            "-",
            "Lja/B<",
            "TTRight;>;+TR;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/l0$a;->a:Lja/I;

    .line 5
    .line 6
    new-instance p1, Loa/b;

    .line 7
    .line 8
    invoke-direct {p1}, Loa/b;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LAa/l0$a;->c:Loa/b;

    .line 12
    .line 13
    new-instance p1, LDa/c;

    .line 14
    .line 15
    invoke-static {}, Lja/B;->bufferSize()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-direct {p1, v0}, LDa/c;-><init>(I)V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, LAa/l0$a;->b:LDa/c;

    .line 23
    .line 24
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 25
    .line 26
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, LAa/l0$a;->d:Ljava/util/Map;

    .line 30
    .line 31
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 32
    .line 33
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, LAa/l0$a;->e:Ljava/util/Map;

    .line 37
    .line 38
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 39
    .line 40
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, LAa/l0$a;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 44
    .line 45
    iput-object p2, p0, LAa/l0$a;->g:Lra/o;

    .line 46
    .line 47
    iput-object p3, p0, LAa/l0$a;->h:Lra/o;

    .line 48
    .line 49
    iput-object p4, p0, LAa/l0$a;->i:Lra/c;

    .line 50
    .line 51
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 52
    .line 53
    const/4 p2, 0x2

    .line 54
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, LAa/l0$a;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 58
    .line 59
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/l0$a;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-static {v0, p1}, LHa/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, LAa/l0$a;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, LAa/l0$a;->g()V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-static {p1}, LLa/a;->Y(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    return-void
.end method

.method public b(ZLjava/lang/Object;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LAa/l0$a;->b:LDa/c;

    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    sget-object p1, LAa/l0$a;->n:Ljava/lang/Integer;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    sget-object p1, LAa/l0$a;->o:Ljava/lang/Integer;

    .line 12
    .line 13
    :goto_0
    invoke-virtual {v0, p1, p2}, LDa/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    invoke-virtual {p0}, LAa/l0$a;->g()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    throw p1
.end method

.method public c(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/l0$a;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-static {v0, p1}, LHa/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LAa/l0$a;->g()V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {p1}, LLa/a;->Y(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-void
.end method

.method public d(LAa/l0$d;)V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/l0$a;->c:Loa/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Loa/b;->a(Loa/c;)Z

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LAa/l0$a;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LAa/l0$a;->g()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public dispose()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LAa/l0$a;->m:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LAa/l0$a;->m:Z

    .line 8
    .line 9
    invoke-virtual {p0}, LAa/l0$a;->f()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, LAa/l0$a;->b:LDa/c;

    .line 19
    .line 20
    invoke-virtual {v0}, LDa/c;->clear()V

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method public e(ZLAa/l0$c;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LAa/l0$a;->b:LDa/c;

    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    sget-object p1, LAa/l0$a;->p:Ljava/lang/Integer;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    sget-object p1, LAa/l0$a;->q:Ljava/lang/Integer;

    .line 12
    .line 13
    :goto_0
    invoke-virtual {v0, p1, p2}, LDa/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    invoke-virtual {p0}, LAa/l0$a;->g()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    throw p1
.end method

.method public f()V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/l0$a;->c:Loa/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Loa/b;->dispose()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public g()V
    .locals 9

    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, LAa/l0$a;->b:LDa/c;

    .line 9
    .line 10
    iget-object v1, p0, LAa/l0$a;->a:Lja/I;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    const/4 v3, 0x1

    .line 14
    :cond_1
    :goto_0
    iget-boolean v4, p0, LAa/l0$a;->m:Z

    .line 15
    .line 16
    if-eqz v4, :cond_2

    .line 17
    .line 18
    invoke-virtual {v0}, LDa/c;->clear()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_2
    iget-object v4, p0, LAa/l0$a;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 23
    .line 24
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Ljava/lang/Throwable;

    .line 29
    .line 30
    if-eqz v4, :cond_3

    .line 31
    .line 32
    invoke-virtual {v0}, LDa/c;->clear()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, LAa/l0$a;->f()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v1}, LAa/l0$a;->h(Lja/I;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_3
    iget-object v4, p0, LAa/l0$a;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 43
    .line 44
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    const/4 v5, 0x0

    .line 49
    if-nez v4, :cond_4

    .line 50
    .line 51
    const/4 v4, 0x1

    .line 52
    goto :goto_1

    .line 53
    :cond_4
    const/4 v4, 0x0

    .line 54
    :goto_1
    invoke-virtual {v0}, LDa/c;->poll()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    check-cast v6, Ljava/lang/Integer;

    .line 59
    .line 60
    if-nez v6, :cond_5

    .line 61
    .line 62
    const/4 v7, 0x1

    .line 63
    goto :goto_2

    .line 64
    :cond_5
    const/4 v7, 0x0

    .line 65
    :goto_2
    if-eqz v4, :cond_7

    .line 66
    .line 67
    if-eqz v7, :cond_7

    .line 68
    .line 69
    iget-object v0, p0, LAa/l0$a;->d:Ljava/util/Map;

    .line 70
    .line 71
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_6

    .line 84
    .line 85
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    check-cast v2, LOa/j;

    .line 90
    .line 91
    invoke-virtual {v2}, LOa/j;->onComplete()V

    .line 92
    .line 93
    .line 94
    goto :goto_3

    .line 95
    :cond_6
    iget-object v0, p0, LAa/l0$a;->d:Ljava/util/Map;

    .line 96
    .line 97
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 98
    .line 99
    .line 100
    iget-object v0, p0, LAa/l0$a;->e:Ljava/util/Map;

    .line 101
    .line 102
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 103
    .line 104
    .line 105
    iget-object v0, p0, LAa/l0$a;->c:Loa/b;

    .line 106
    .line 107
    invoke-virtual {v0}, Loa/b;->dispose()V

    .line 108
    .line 109
    .line 110
    invoke-interface {v1}, Lja/I;->onComplete()V

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :cond_7
    if-eqz v7, :cond_8

    .line 115
    .line 116
    neg-int v3, v3

    .line 117
    invoke-virtual {p0, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    if-nez v3, :cond_1

    .line 122
    .line 123
    return-void

    .line 124
    :cond_8
    invoke-virtual {v0}, LDa/c;->poll()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    sget-object v7, LAa/l0$a;->n:Ljava/lang/Integer;

    .line 129
    .line 130
    if-ne v6, v7, :cond_a

    .line 131
    .line 132
    invoke-static {}, LOa/j;->i()LOa/j;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    iget v6, p0, LAa/l0$a;->k:I

    .line 137
    .line 138
    add-int/lit8 v7, v6, 0x1

    .line 139
    .line 140
    iput v7, p0, LAa/l0$a;->k:I

    .line 141
    .line 142
    iget-object v7, p0, LAa/l0$a;->d:Ljava/util/Map;

    .line 143
    .line 144
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 145
    .line 146
    .line 147
    move-result-object v8

    .line 148
    invoke-interface {v7, v8, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    :try_start_0
    iget-object v7, p0, LAa/l0$a;->g:Lra/o;

    .line 152
    .line 153
    invoke-interface {v7, v4}, Lra/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v7

    .line 157
    const-string v8, "The leftEnd returned a null ObservableSource"

    .line 158
    .line 159
    invoke-static {v7, v8}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v7

    .line 163
    check-cast v7, Lja/G;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 164
    .line 165
    new-instance v8, LAa/l0$c;

    .line 166
    .line 167
    invoke-direct {v8, p0, v2, v6}, LAa/l0$c;-><init>(LAa/l0$b;ZI)V

    .line 168
    .line 169
    .line 170
    iget-object v6, p0, LAa/l0$a;->c:Loa/b;

    .line 171
    .line 172
    invoke-virtual {v6, v8}, Loa/b;->c(Loa/c;)Z

    .line 173
    .line 174
    .line 175
    invoke-interface {v7, v8}, Lja/G;->subscribe(Lja/I;)V

    .line 176
    .line 177
    .line 178
    iget-object v6, p0, LAa/l0$a;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 179
    .line 180
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v6

    .line 184
    check-cast v6, Ljava/lang/Throwable;

    .line 185
    .line 186
    if-eqz v6, :cond_9

    .line 187
    .line 188
    invoke-virtual {v0}, LDa/c;->clear()V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p0}, LAa/l0$a;->f()V

    .line 192
    .line 193
    .line 194
    invoke-virtual {p0, v1}, LAa/l0$a;->h(Lja/I;)V

    .line 195
    .line 196
    .line 197
    return-void

    .line 198
    :cond_9
    :try_start_1
    iget-object v6, p0, LAa/l0$a;->i:Lra/c;

    .line 199
    .line 200
    invoke-interface {v6, v4, v5}, Lra/c;->apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    const-string v6, "The resultSelector returned a null value"

    .line 205
    .line 206
    invoke-static {v4, v6}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 210
    invoke-interface {v1, v4}, Lja/I;->onNext(Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    iget-object v4, p0, LAa/l0$a;->e:Ljava/util/Map;

    .line 214
    .line 215
    invoke-interface {v4}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 216
    .line 217
    .line 218
    move-result-object v4

    .line 219
    invoke-interface {v4}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 220
    .line 221
    .line 222
    move-result-object v4

    .line 223
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 224
    .line 225
    .line 226
    move-result v6

    .line 227
    if-eqz v6, :cond_1

    .line 228
    .line 229
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v6

    .line 233
    invoke-virtual {v5, v6}, LOa/j;->onNext(Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    goto :goto_4

    .line 237
    :catchall_0
    move-exception v2

    .line 238
    invoke-virtual {p0, v2, v1, v0}, LAa/l0$a;->i(Ljava/lang/Throwable;Lja/I;LDa/c;)V

    .line 239
    .line 240
    .line 241
    return-void

    .line 242
    :catchall_1
    move-exception v2

    .line 243
    invoke-virtual {p0, v2, v1, v0}, LAa/l0$a;->i(Ljava/lang/Throwable;Lja/I;LDa/c;)V

    .line 244
    .line 245
    .line 246
    return-void

    .line 247
    :cond_a
    sget-object v7, LAa/l0$a;->o:Ljava/lang/Integer;

    .line 248
    .line 249
    if-ne v6, v7, :cond_c

    .line 250
    .line 251
    iget v6, p0, LAa/l0$a;->l:I

    .line 252
    .line 253
    add-int/lit8 v7, v6, 0x1

    .line 254
    .line 255
    iput v7, p0, LAa/l0$a;->l:I

    .line 256
    .line 257
    iget-object v7, p0, LAa/l0$a;->e:Ljava/util/Map;

    .line 258
    .line 259
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 260
    .line 261
    .line 262
    move-result-object v8

    .line 263
    invoke-interface {v7, v8, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    :try_start_2
    iget-object v7, p0, LAa/l0$a;->h:Lra/o;

    .line 267
    .line 268
    invoke-interface {v7, v4}, Lra/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v7

    .line 272
    const-string v8, "The rightEnd returned a null ObservableSource"

    .line 273
    .line 274
    invoke-static {v7, v8}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v7

    .line 278
    check-cast v7, Lja/G;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 279
    .line 280
    new-instance v8, LAa/l0$c;

    .line 281
    .line 282
    invoke-direct {v8, p0, v5, v6}, LAa/l0$c;-><init>(LAa/l0$b;ZI)V

    .line 283
    .line 284
    .line 285
    iget-object v5, p0, LAa/l0$a;->c:Loa/b;

    .line 286
    .line 287
    invoke-virtual {v5, v8}, Loa/b;->c(Loa/c;)Z

    .line 288
    .line 289
    .line 290
    invoke-interface {v7, v8}, Lja/G;->subscribe(Lja/I;)V

    .line 291
    .line 292
    .line 293
    iget-object v5, p0, LAa/l0$a;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 294
    .line 295
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v5

    .line 299
    check-cast v5, Ljava/lang/Throwable;

    .line 300
    .line 301
    if-eqz v5, :cond_b

    .line 302
    .line 303
    invoke-virtual {v0}, LDa/c;->clear()V

    .line 304
    .line 305
    .line 306
    invoke-virtual {p0}, LAa/l0$a;->f()V

    .line 307
    .line 308
    .line 309
    invoke-virtual {p0, v1}, LAa/l0$a;->h(Lja/I;)V

    .line 310
    .line 311
    .line 312
    return-void

    .line 313
    :cond_b
    iget-object v5, p0, LAa/l0$a;->d:Ljava/util/Map;

    .line 314
    .line 315
    invoke-interface {v5}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 316
    .line 317
    .line 318
    move-result-object v5

    .line 319
    invoke-interface {v5}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 320
    .line 321
    .line 322
    move-result-object v5

    .line 323
    :goto_5
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 324
    .line 325
    .line 326
    move-result v6

    .line 327
    if-eqz v6, :cond_1

    .line 328
    .line 329
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v6

    .line 333
    check-cast v6, LOa/j;

    .line 334
    .line 335
    invoke-virtual {v6, v4}, LOa/j;->onNext(Ljava/lang/Object;)V

    .line 336
    .line 337
    .line 338
    goto :goto_5

    .line 339
    :catchall_2
    move-exception v2

    .line 340
    invoke-virtual {p0, v2, v1, v0}, LAa/l0$a;->i(Ljava/lang/Throwable;Lja/I;LDa/c;)V

    .line 341
    .line 342
    .line 343
    return-void

    .line 344
    :cond_c
    sget-object v5, LAa/l0$a;->p:Ljava/lang/Integer;

    .line 345
    .line 346
    if-ne v6, v5, :cond_d

    .line 347
    .line 348
    check-cast v4, LAa/l0$c;

    .line 349
    .line 350
    iget-object v5, p0, LAa/l0$a;->d:Ljava/util/Map;

    .line 351
    .line 352
    iget v6, v4, LAa/l0$c;->c:I

    .line 353
    .line 354
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 355
    .line 356
    .line 357
    move-result-object v6

    .line 358
    invoke-interface {v5, v6}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v5

    .line 362
    check-cast v5, LOa/j;

    .line 363
    .line 364
    iget-object v6, p0, LAa/l0$a;->c:Loa/b;

    .line 365
    .line 366
    invoke-virtual {v6, v4}, Loa/b;->b(Loa/c;)Z

    .line 367
    .line 368
    .line 369
    if-eqz v5, :cond_1

    .line 370
    .line 371
    invoke-virtual {v5}, LOa/j;->onComplete()V

    .line 372
    .line 373
    .line 374
    goto/16 :goto_0

    .line 375
    .line 376
    :cond_d
    sget-object v5, LAa/l0$a;->q:Ljava/lang/Integer;

    .line 377
    .line 378
    if-ne v6, v5, :cond_1

    .line 379
    .line 380
    check-cast v4, LAa/l0$c;

    .line 381
    .line 382
    iget-object v5, p0, LAa/l0$a;->e:Ljava/util/Map;

    .line 383
    .line 384
    iget v6, v4, LAa/l0$c;->c:I

    .line 385
    .line 386
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 387
    .line 388
    .line 389
    move-result-object v6

    .line 390
    invoke-interface {v5, v6}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 391
    .line 392
    .line 393
    iget-object v5, p0, LAa/l0$a;->c:Loa/b;

    .line 394
    .line 395
    invoke-virtual {v5, v4}, Loa/b;->b(Loa/c;)Z

    .line 396
    .line 397
    .line 398
    goto/16 :goto_0
.end method

.method public h(Lja/I;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAa/l0$a;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-static {v0}, LHa/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LAa/l0$a;->d:Ljava/util/Map;

    .line 8
    .line 9
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, LOa/j;

    .line 28
    .line 29
    invoke-virtual {v2, v0}, LOa/j;->onError(Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object v1, p0, LAa/l0$a;->d:Ljava/util/Map;

    .line 34
    .line 35
    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, LAa/l0$a;->e:Ljava/util/Map;

    .line 39
    .line 40
    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 41
    .line 42
    .line 43
    invoke-interface {p1, v0}, Lja/I;->onError(Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public i(Ljava/lang/Throwable;Lja/I;LDa/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Throwable;",
            "Lja/I<",
            "*>;",
            "LDa/c<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LAa/l0$a;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    .line 6
    invoke-static {v0, p1}, LHa/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 7
    .line 8
    .line 9
    invoke-virtual {p3}, LDa/c;->clear()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, LAa/l0$a;->f()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p2}, LAa/l0$a;->h(Lja/I;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LAa/l0$a;->m:Z

    .line 2
    .line 3
    return v0
.end method
