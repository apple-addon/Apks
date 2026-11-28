.class public final LN2/c;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LL2/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LL2/b<",
            "LO2/e;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "LK2/e<",
            "LO2/e;",
            ">;>;>;"
        }
    .end annotation
.end field

.field public final d:LNj/G;

.field public final e:Ljava/lang/Object;

.field public volatile f:LO2/c;


# direct methods
.method public constructor <init>(Ljava/lang/String;LL2/b;Loi/l;LNj/G;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LL2/b<",
            "LO2/e;",
            ">;",
            "Loi/l<",
            "-",
            "Landroid/content/Context;",
            "+",
            "Ljava/util/List<",
            "+",
            "LK2/e<",
            "LO2/e;",
            ">;>;>;",
            "LNj/G;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LN2/c;->a:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p2, p0, LN2/c;->b:LL2/b;

    .line 12
    .line 13
    iput-object p3, p0, LN2/c;->c:Loi/l;

    .line 14
    .line 15
    iput-object p4, p0, LN2/c;->d:LNj/G;

    .line 16
    .line 17
    new-instance p1, Ljava/lang/Object;

    .line 18
    .line 19
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, LN2/c;->e:Ljava/lang/Object;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Landroid/content/Context;

    .line 2
    .line 3
    const-string v0, "thisRef"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "property"

    .line 9
    .line 10
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p2, p0, LN2/c;->f:LO2/c;

    .line 14
    .line 15
    if-nez p2, :cond_2

    .line 16
    .line 17
    iget-object p2, p0, LN2/c;->e:Ljava/lang/Object;

    .line 18
    .line 19
    monitor-enter p2

    .line 20
    :try_start_0
    iget-object v0, p0, LN2/c;->f:LO2/c;

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object v0, p0, LN2/c;->b:LL2/b;

    .line 29
    .line 30
    iget-object v1, p0, LN2/c;->c:Loi/l;

    .line 31
    .line 32
    const-string v2, "applicationContext"

    .line 33
    .line 34
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-interface {v1, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Ljava/util/List;

    .line 42
    .line 43
    iget-object v2, p0, LN2/c;->d:LNj/G;

    .line 44
    .line 45
    new-instance v3, LN2/b;

    .line 46
    .line 47
    invoke-direct {v3, p1, p0}, LN2/b;-><init>(Landroid/content/Context;LN2/c;)V

    .line 48
    .line 49
    .line 50
    const-string p1, "migrations"

    .line 51
    .line 52
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    new-instance p1, LK2/P;

    .line 56
    .line 57
    sget-object v4, LO2/g;->a:LO2/g;

    .line 58
    .line 59
    new-instance v5, LO2/d;

    .line 60
    .line 61
    invoke-direct {v5, v3}, LO2/d;-><init>(Loi/a;)V

    .line 62
    .line 63
    .line 64
    invoke-direct {p1, v4, v5}, LK2/P;-><init>(LK2/d0;Loi/a;)V

    .line 65
    .line 66
    .line 67
    new-instance v3, LO2/c;

    .line 68
    .line 69
    if-eqz v0, :cond_0

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_0
    new-instance v0, LL2/a;

    .line 73
    .line 74
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 75
    .line 76
    .line 77
    :goto_0
    new-instance v4, LK2/f;

    .line 78
    .line 79
    const/4 v5, 0x0

    .line 80
    invoke-direct {v4, v1, v5}, LK2/f;-><init>(Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 81
    .line 82
    .line 83
    invoke-static {v4}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    new-instance v4, LK2/m;

    .line 88
    .line 89
    invoke-direct {v4, p1, v1, v0, v2}, LK2/m;-><init>(LK2/P;Ljava/util/List;LK2/c;LNj/G;)V

    .line 90
    .line 91
    .line 92
    invoke-direct {v3, v4}, LO2/c;-><init>(LK2/i;)V

    .line 93
    .line 94
    .line 95
    new-instance p1, LO2/c;

    .line 96
    .line 97
    invoke-direct {p1, v3}, LO2/c;-><init>(LK2/i;)V

    .line 98
    .line 99
    .line 100
    iput-object p1, p0, LN2/c;->f:LO2/c;

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :catchall_0
    move-exception p0

    .line 104
    goto :goto_2

    .line 105
    :cond_1
    :goto_1
    iget-object p0, p0, LN2/c;->f:LO2/c;

    .line 106
    .line 107
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 108
    .line 109
    .line 110
    monitor-exit p2

    .line 111
    return-object p0

    .line 112
    :goto_2
    monitor-exit p2

    .line 113
    throw p0

    .line 114
    :cond_2
    return-object p2
.end method
