.class public final Lj3/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lj3/k;


# instance fields
.field public final a:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "+",
            "Landroidx/work/c;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lj3/l;

.field public final c:Lj3/K$a;

.field public final d:LZj/c;

.field public final e:Lj3/q;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(I)V
    .locals 2

    .line 1
    new-instance p1, Lj3/l;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Lj3/l;-><init>(I)V

    .line 2
    sget-object v0, Lj3/K;->a:Lj3/K$a;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-class v1, Landroidx/glance/session/SessionWorker;

    iput-object v1, p0, Lj3/r;->a:Ljava/lang/Class;

    .line 5
    iput-object p1, p0, Lj3/r;->b:Lj3/l;

    .line 6
    iput-object v0, p0, Lj3/r;->c:Lj3/K$a;

    .line 7
    invoke-static {}, LZj/d;->a()LZj/c;

    move-result-object p1

    iput-object p1, p0, Lj3/r;->d:LZj/c;

    .line 8
    new-instance p1, Lj3/q;

    invoke-direct {p1, p0}, Lj3/q;-><init>(Lj3/r;)V

    iput-object p1, p0, Lj3/r;->e:Lj3/q;

    return-void
.end method

.method public static b(Lj3/r;Loi/p;Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p2, Lj3/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lj3/m;

    .line 7
    .line 8
    iget v1, v0, Lj3/m;->f:I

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
    iput v1, v0, Lj3/m;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lj3/m;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lj3/m;-><init>(Lj3/r;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lj3/m;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lj3/m;->f:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v4, :cond_2

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, Lj3/m;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, LZj/a;

    .line 43
    .line 44
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    goto :goto_3

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    goto :goto_4

    .line 50
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p0

    .line 58
    :cond_2
    iget-object p0, v0, Lj3/m;->c:LZj/c;

    .line 59
    .line 60
    iget-object p1, v0, Lj3/m;->b:Loi/p;

    .line 61
    .line 62
    iget-object v2, v0, Lj3/m;->a:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v2, Lj3/r;

    .line 65
    .line 66
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    move-object p2, p0

    .line 70
    move-object p0, v2

    .line 71
    goto :goto_1

    .line 72
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iget-object p2, p0, Lj3/r;->d:LZj/c;

    .line 76
    .line 77
    iput-object p0, v0, Lj3/m;->a:Ljava/lang/Object;

    .line 78
    .line 79
    iput-object p1, v0, Lj3/m;->b:Loi/p;

    .line 80
    .line 81
    iput-object p2, v0, Lj3/m;->c:LZj/c;

    .line 82
    .line 83
    iput v4, v0, Lj3/m;->f:I

    .line 84
    .line 85
    invoke-virtual {p2, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    if-ne v2, v1, :cond_4

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_4
    :goto_1
    :try_start_1
    iget-object p0, p0, Lj3/r;->e:Lj3/q;

    .line 93
    .line 94
    iput-object p2, v0, Lj3/m;->a:Ljava/lang/Object;

    .line 95
    .line 96
    iput-object v5, v0, Lj3/m;->b:Loi/p;

    .line 97
    .line 98
    iput-object v5, v0, Lj3/m;->c:LZj/c;

    .line 99
    .line 100
    iput v3, v0, Lj3/m;->f:I

    .line 101
    .line 102
    invoke-interface {p1, p0, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 106
    if-ne p0, v1, :cond_5

    .line 107
    .line 108
    :goto_2
    return-object v1

    .line 109
    :cond_5
    move-object v6, p2

    .line 110
    move-object p2, p0

    .line 111
    move-object p0, v6

    .line 112
    :goto_3
    invoke-interface {p0, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    return-object p2

    .line 116
    :catchall_1
    move-exception p1

    .line 117
    move-object p0, p2

    .line 118
    :goto_4
    invoke-interface {p0, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    throw p1
.end method


# virtual methods
.method public final a(Loi/p;Lgi/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lj3/r;->b(Lj3/r;Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
