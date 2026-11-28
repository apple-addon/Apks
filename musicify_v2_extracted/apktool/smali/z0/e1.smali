.class public final Lz0/e1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LNj/G;
.implements Lz0/c1;


# static fields
.field public static final d:Lz0/g;


# instance fields
.field public final a:Lei/e;

.field public final b:Lz0/e1;

.field public volatile c:Lei/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lz0/g;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lz0/e1;->d:Lz0/g;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lei/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz0/e1;->a:Lei/e;

    .line 5
    .line 6
    iput-object p0, p0, Lz0/e1;->b:Lz0/e1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lz0/e1;->b:Lz0/e1;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lz0/e1;->c:Lei/e;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    sget-object v1, Lz0/e1;->d:Lz0/g;

    .line 9
    .line 10
    iput-object v1, p0, Lz0/e1;->c:Lei/e;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception p0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    new-instance p0, Lz0/X;

    .line 16
    .line 17
    invoke-direct {p0}, Lz0/X;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-static {v1, p0}, LNj/u0;->e(Lei/e;Ljava/util/concurrent/CancellationException;)V

    .line 21
    .line 22
    .line 23
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    monitor-exit v0

    .line 26
    return-void

    .line 27
    :goto_1
    monitor-exit v0

    .line 28
    throw p0
.end method

.method public final d()V
    .locals 0

    .line 1
    return-void
.end method

.method public final e()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lz0/e1;->a()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final f()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lz0/e1;->a()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final getCoroutineContext()Lei/e;
    .locals 5

    .line 1
    iget-object v0, p0, Lz0/e1;->c:Lei/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lz0/e1;->d:Lz0/g;

    .line 6
    .line 7
    if-ne v0, v1, :cond_4

    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lz0/e1;->a:Lei/e;

    .line 10
    .line 11
    sget-object v1, LN0/h;->b:LN0/h$a;

    .line 12
    .line 13
    invoke-interface {v0, v1}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, LN0/h;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    new-instance v1, Lz0/e1$a;

    .line 22
    .line 23
    invoke-direct {v1, v0, p0}, Lz0/e1$a;-><init>(LN0/h;Lz0/e1;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    sget-object v1, Lei/f;->a:Lei/f;

    .line 28
    .line 29
    :goto_0
    iget-object v0, p0, Lz0/e1;->b:Lz0/e1;

    .line 30
    .line 31
    monitor-enter v0

    .line 32
    :try_start_0
    iget-object v2, p0, Lz0/e1;->c:Lei/e;

    .line 33
    .line 34
    if-nez v2, :cond_2

    .line 35
    .line 36
    iget-object v2, p0, Lz0/e1;->a:Lei/e;

    .line 37
    .line 38
    sget-object v3, LNj/r0$a;->a:LNj/r0$a;

    .line 39
    .line 40
    invoke-interface {v2, v3}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    check-cast v3, LNj/r0;

    .line 45
    .line 46
    new-instance v4, LNj/t0;

    .line 47
    .line 48
    invoke-direct {v4, v3}, LNj/t0;-><init>(LNj/r0;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {v2, v4}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    sget-object v3, Lei/f;->a:Lei/f;

    .line 56
    .line 57
    invoke-interface {v2, v3}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-interface {v2, v1}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    goto :goto_1

    .line 66
    :catchall_0
    move-exception p0

    .line 67
    goto :goto_2

    .line 68
    :cond_2
    sget-object v3, Lz0/e1;->d:Lz0/g;

    .line 69
    .line 70
    if-ne v2, v3, :cond_3

    .line 71
    .line 72
    iget-object v2, p0, Lz0/e1;->a:Lei/e;

    .line 73
    .line 74
    sget-object v3, LNj/r0$a;->a:LNj/r0$a;

    .line 75
    .line 76
    invoke-interface {v2, v3}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    check-cast v3, LNj/r0;

    .line 81
    .line 82
    new-instance v4, LNj/t0;

    .line 83
    .line 84
    invoke-direct {v4, v3}, LNj/t0;-><init>(LNj/r0;)V

    .line 85
    .line 86
    .line 87
    new-instance v3, Lz0/X;

    .line 88
    .line 89
    invoke-direct {v3}, Lz0/X;-><init>()V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v4, v3}, LNj/x0;->Q(Ljava/util/concurrent/CancellationException;)V

    .line 93
    .line 94
    .line 95
    invoke-interface {v2, v4}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    sget-object v3, Lei/f;->a:Lei/f;

    .line 100
    .line 101
    invoke-interface {v2, v3}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-interface {v2, v1}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    goto :goto_1

    .line 110
    :cond_3
    move-object v1, v2

    .line 111
    :goto_1
    iput-object v1, p0, Lz0/e1;->c:Lei/e;

    .line 112
    .line 113
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 114
    .line 115
    monitor-exit v0

    .line 116
    move-object v0, v1

    .line 117
    :cond_4
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    return-object v0

    .line 121
    :goto_2
    monitor-exit v0

    .line 122
    throw p0
.end method
