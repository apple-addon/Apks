.class public LI2/m;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public b:LO2/d;

.field public c:LP2/c;

.field public d:LQ2/i;

.field public e:Ljava/util/concurrent/ExecutorService;

.field public f:Ljava/util/concurrent/ExecutorService;

.field public g:LM2/a;

.field public h:LQ2/a$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, LI2/m;->a:Landroid/content/Context;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a()LI2/l;
    .locals 7

    .line 1
    iget-object v0, p0, LI2/m;->e:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ljava/lang/Runtime;->availableProcessors()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    new-instance v2, LR2/a;

    .line 19
    .line 20
    invoke-direct {v2, v0}, LR2/a;-><init>(I)V

    .line 21
    .line 22
    .line 23
    iput-object v2, p0, LI2/m;->e:Ljava/util/concurrent/ExecutorService;

    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, LI2/m;->f:Ljava/util/concurrent/ExecutorService;

    .line 26
    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    new-instance v0, LR2/a;

    .line 30
    .line 31
    invoke-direct {v0, v1}, LR2/a;-><init>(I)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, LI2/m;->f:Ljava/util/concurrent/ExecutorService;

    .line 35
    .line 36
    :cond_1
    new-instance v0, LQ2/k;

    .line 37
    .line 38
    iget-object v1, p0, LI2/m;->a:Landroid/content/Context;

    .line 39
    .line 40
    invoke-direct {v0, v1}, LQ2/k;-><init>(Landroid/content/Context;)V

    .line 41
    .line 42
    .line 43
    iget-object v1, p0, LI2/m;->c:LP2/c;

    .line 44
    .line 45
    if-nez v1, :cond_2

    .line 46
    .line 47
    invoke-virtual {v0}, LQ2/k;->a()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    new-instance v2, LP2/f;

    .line 52
    .line 53
    invoke-direct {v2, v1}, LP2/f;-><init>(I)V

    .line 54
    .line 55
    .line 56
    iput-object v2, p0, LI2/m;->c:LP2/c;

    .line 57
    .line 58
    :cond_2
    iget-object v1, p0, LI2/m;->d:LQ2/i;

    .line 59
    .line 60
    if-nez v1, :cond_3

    .line 61
    .line 62
    new-instance v1, LQ2/h;

    .line 63
    .line 64
    invoke-virtual {v0}, LQ2/k;->c()I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    invoke-direct {v1, v0}, LQ2/h;-><init>(I)V

    .line 69
    .line 70
    .line 71
    iput-object v1, p0, LI2/m;->d:LQ2/i;

    .line 72
    .line 73
    :cond_3
    iget-object v0, p0, LI2/m;->h:LQ2/a$a;

    .line 74
    .line 75
    if-nez v0, :cond_4

    .line 76
    .line 77
    new-instance v0, LQ2/g;

    .line 78
    .line 79
    iget-object v1, p0, LI2/m;->a:Landroid/content/Context;

    .line 80
    .line 81
    invoke-direct {v0, v1}, LQ2/g;-><init>(Landroid/content/Context;)V

    .line 82
    .line 83
    .line 84
    iput-object v0, p0, LI2/m;->h:LQ2/a$a;

    .line 85
    .line 86
    :cond_4
    iget-object v0, p0, LI2/m;->b:LO2/d;

    .line 87
    .line 88
    if-nez v0, :cond_5

    .line 89
    .line 90
    new-instance v0, LO2/d;

    .line 91
    .line 92
    iget-object v1, p0, LI2/m;->d:LQ2/i;

    .line 93
    .line 94
    iget-object v2, p0, LI2/m;->h:LQ2/a$a;

    .line 95
    .line 96
    iget-object v3, p0, LI2/m;->f:Ljava/util/concurrent/ExecutorService;

    .line 97
    .line 98
    iget-object v4, p0, LI2/m;->e:Ljava/util/concurrent/ExecutorService;

    .line 99
    .line 100
    invoke-direct {v0, v1, v2, v3, v4}, LO2/d;-><init>(LQ2/i;LQ2/a$a;Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;)V

    .line 101
    .line 102
    .line 103
    iput-object v0, p0, LI2/m;->b:LO2/d;

    .line 104
    .line 105
    :cond_5
    iget-object v0, p0, LI2/m;->g:LM2/a;

    .line 106
    .line 107
    if-nez v0, :cond_6

    .line 108
    .line 109
    sget-object v0, LM2/a;->d:LM2/a;

    .line 110
    .line 111
    iput-object v0, p0, LI2/m;->g:LM2/a;

    .line 112
    .line 113
    :cond_6
    new-instance v0, LI2/l;

    .line 114
    .line 115
    iget-object v2, p0, LI2/m;->b:LO2/d;

    .line 116
    .line 117
    iget-object v3, p0, LI2/m;->d:LQ2/i;

    .line 118
    .line 119
    iget-object v4, p0, LI2/m;->c:LP2/c;

    .line 120
    .line 121
    iget-object v5, p0, LI2/m;->a:Landroid/content/Context;

    .line 122
    .line 123
    iget-object v6, p0, LI2/m;->g:LM2/a;

    .line 124
    .line 125
    move-object v1, v0

    .line 126
    invoke-direct/range {v1 .. v6}, LI2/l;-><init>(LO2/d;LQ2/i;LP2/c;Landroid/content/Context;LM2/a;)V

    .line 127
    .line 128
    .line 129
    return-object v0
.end method

.method public b(LP2/c;)LI2/m;
    .locals 0

    .line 1
    iput-object p1, p0, LI2/m;->c:LP2/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public c(LM2/a;)LI2/m;
    .locals 0

    .line 1
    iput-object p1, p0, LI2/m;->g:LM2/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public d(LQ2/a$a;)LI2/m;
    .locals 0

    .line 1
    iput-object p1, p0, LI2/m;->h:LQ2/a$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public e(LQ2/a;)LI2/m;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v0, LI2/m$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LI2/m$a;-><init>(LI2/m;LQ2/a;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LI2/m;->d(LQ2/a$a;)LI2/m;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public f(Ljava/util/concurrent/ExecutorService;)LI2/m;
    .locals 0

    .line 1
    iput-object p1, p0, LI2/m;->f:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    return-object p0
.end method

.method public g(LO2/d;)LI2/m;
    .locals 0

    .line 1
    iput-object p1, p0, LI2/m;->b:LO2/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public h(LQ2/i;)LI2/m;
    .locals 0

    .line 1
    iput-object p1, p0, LI2/m;->d:LQ2/i;

    .line 2
    .line 3
    return-object p0
.end method

.method public i(Ljava/util/concurrent/ExecutorService;)LI2/m;
    .locals 0

    .line 1
    iput-object p1, p0, LI2/m;->e:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    return-object p0
.end method
