.class public final LD1/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LD1/f$a;


# instance fields
.field public final a:LBi/e;

.field public final b:LD1/a;

.field public final c:LD1/z;

.field public final d:LD1/m;

.field public final e:LD1/t;


# direct methods
.method public constructor <init>(LBi/e;LD1/a;)V
    .locals 5

    .line 1
    sget-object v0, LD1/j;->a:LD1/z;

    .line 2
    .line 3
    new-instance v1, LD1/m;

    .line 4
    .line 5
    sget-object v2, LD1/j;->a:LD1/z;

    .line 6
    .line 7
    sget-object v2, Lei/f;->a:Lei/f;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    sget-object v3, LH1/j;->a:LOj/e;

    .line 13
    .line 14
    sget-object v4, LD1/m;->a:LD1/m$a;

    .line 15
    .line 16
    invoke-interface {v4, v3}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-interface {v3, v2}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    new-instance v3, LNj/L0;

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    invoke-direct {v3, v4}, LNj/t0;-><init>(LNj/r0;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {v2, v3}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-static {v2}, LNj/H;->a(Lei/e;)LUj/d;

    .line 35
    .line 36
    .line 37
    new-instance v2, LD1/t;

    .line 38
    .line 39
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, LD1/i;->a:LBi/e;

    .line 46
    .line 47
    iput-object p2, p0, LD1/i;->b:LD1/a;

    .line 48
    .line 49
    iput-object v0, p0, LD1/i;->c:LD1/z;

    .line 50
    .line 51
    iput-object v1, p0, LD1/i;->d:LD1/m;

    .line 52
    .line 53
    iput-object v2, p0, LD1/i;->e:LD1/t;

    .line 54
    .line 55
    new-instance p1, LD1/g;

    .line 56
    .line 57
    const/4 p2, 0x0

    .line 58
    invoke-direct {p1, p0, p2}, LD1/g;-><init>(Ljava/lang/Object;I)V

    .line 59
    .line 60
    .line 61
    return-void
.end method


# virtual methods
.method public final a(LD1/f;LD1/p;II)LD1/A;
    .locals 6

    .line 1
    new-instance v0, LD1/x;

    .line 2
    .line 3
    iget-object v1, p0, LD1/i;->b:LD1/a;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget v1, v1, LD1/a;->a:I

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    const v2, 0x7fffffff

    .line 13
    .line 14
    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget p2, p2, LD1/p;->a:I

    .line 19
    .line 20
    add-int/2addr p2, v1

    .line 21
    const/4 v1, 0x1

    .line 22
    const/16 v2, 0x3e8

    .line 23
    .line 24
    invoke-static {p2, v1, v2}, Lui/j;->h(III)I

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    new-instance v1, LD1/p;

    .line 29
    .line 30
    invoke-direct {v1, p2}, LD1/p;-><init>(I)V

    .line 31
    .line 32
    .line 33
    move-object v2, v1

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    :goto_0
    move-object v2, p2

    .line 36
    :goto_1
    iget-object p2, p0, LD1/i;->a:LBi/e;

    .line 37
    .line 38
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    const/4 v5, 0x0

    .line 42
    move-object v1, p1

    .line 43
    move v3, p3

    .line 44
    move v4, p4

    .line 45
    invoke-direct/range {v0 .. v5}, LD1/x;-><init>(LD1/f;LD1/p;IILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v0}, LD1/i;->b(LD1/x;)LD1/A;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method

.method public final b(LD1/x;)LD1/A;
    .locals 5

    .line 1
    iget-object v0, p0, LD1/i;->c:LD1/z;

    .line 2
    .line 3
    new-instance v1, LD1/h;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, v2, p1}, LD1/h;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, v0, LD1/z;->a:LH1/n;

    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    iget-object v3, v0, LD1/z;->b:LF/w;

    .line 13
    .line 14
    invoke-virtual {v3, p1}, LF/w;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    check-cast v3, LD1/A;

    .line 19
    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    invoke-interface {v3}, LD1/A;->c()Z

    .line 23
    .line 24
    .line 25
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    monitor-exit p0

    .line 29
    return-object v3

    .line 30
    :cond_0
    :try_start_1
    iget-object v3, v0, LD1/z;->b:LF/w;

    .line 31
    .line 32
    invoke-virtual {v3, p1}, LF/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    check-cast v3, LD1/A;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    goto :goto_3

    .line 41
    :cond_1
    :goto_0
    monitor-exit p0

    .line 42
    :try_start_2
    new-instance p0, LD1/y;

    .line 43
    .line 44
    invoke-direct {p0, v0, v2, p1}, LD1/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, p0}, LD1/h;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, LD1/A;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 52
    .line 53
    iget-object v1, v0, LD1/z;->a:LH1/n;

    .line 54
    .line 55
    monitor-enter v1

    .line 56
    :try_start_3
    iget-object v2, v0, LD1/z;->b:LF/w;

    .line 57
    .line 58
    invoke-virtual {v2, p1}, LF/w;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    if-nez v2, :cond_2

    .line 63
    .line 64
    invoke-interface {p0}, LD1/A;->c()Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-eqz v2, :cond_2

    .line 69
    .line 70
    iget-object v0, v0, LD1/z;->b:LF/w;

    .line 71
    .line 72
    invoke-virtual {v0, p1, p0}, LF/w;->d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :catchall_1
    move-exception p0

    .line 77
    goto :goto_2

    .line 78
    :cond_2
    :goto_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 79
    .line 80
    monitor-exit v1

    .line 81
    return-object p0

    .line 82
    :goto_2
    monitor-exit v1

    .line 83
    throw p0

    .line 84
    :catch_0
    move-exception p0

    .line 85
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 86
    .line 87
    const-string v0, "Could not load font"

    .line 88
    .line 89
    invoke-direct {p1, v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 90
    .line 91
    .line 92
    throw p1

    .line 93
    :goto_3
    monitor-exit p0

    .line 94
    throw p1
.end method
