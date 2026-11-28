.class public final synthetic LPe/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lle/n;


# instance fields
.field public final a:LPe/a;

.field public final b:LE5/b;

.field public final c:LLe/q;


# direct methods
.method public constructor <init>(LPe/a;LE5/b;LLe/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LPe/e;->a:LPe/a;

    .line 5
    .line 6
    iput-object p2, p0, LPe/e;->b:LE5/b;

    .line 7
    .line 8
    iput-object p3, p0, LPe/e;->c:LLe/q;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p1, LLe/o;

    .line 2
    .line 3
    check-cast p2, LVe/l;

    .line 4
    .line 5
    iget-object v1, p0, LPe/e;->a:LPe/a;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    new-instance v3, LPe/g;

    .line 11
    .line 12
    invoke-direct {v3, v1, p2}, LPe/g;-><init>(LPe/a;LVe/l;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, LPe/e;->b:LE5/b;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    new-instance v0, LEe/e;

    .line 20
    .line 21
    invoke-direct {v0, v1, v3}, LEe/e;-><init>(Lke/f;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    new-instance v2, LM0/k;

    .line 25
    .line 26
    invoke-direct {v2, p1, v0}, LM0/k;-><init>(LE5/b;LVe/h;)V

    .line 27
    .line 28
    .line 29
    sget-object v0, LVe/m;->a:LVe/E;

    .line 30
    .line 31
    iget-object p1, p1, LE5/b;->a:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p1, LVe/F;

    .line 34
    .line 35
    invoke-virtual {p1, v0, v2}, LVe/F;->g(Ljava/util/concurrent/Executor;LVe/g;)LVe/F;

    .line 36
    .line 37
    .line 38
    :cond_0
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-instance v4, LEe/f;

    .line 43
    .line 44
    invoke-direct {v4, p2}, LEe/f;-><init>(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-eqz p1, :cond_2

    .line 55
    .line 56
    const/4 p1, 0x1

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    const/4 p1, 0x0

    .line 59
    :goto_0
    const-string v0, "Can\'t create handler inside thread that has not called Looper.prepare()"

    .line 60
    .line 61
    invoke-static {v0, p1}, Lne/m;->j(Ljava/lang/String;Z)V

    .line 62
    .line 63
    .line 64
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    :goto_1
    const-class v0, LPe/b;

    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-static {p1, v3, v0}, Lle/i;->a(Landroid/os/Looper;Ljava/lang/Object;Ljava/lang/String;)Lle/h;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    new-instance v2, LPe/h;

    .line 79
    .line 80
    invoke-direct {v2, v1, v6}, LPe/h;-><init>(LPe/a;Lle/h;)V

    .line 81
    .line 82
    .line 83
    new-instance v0, LPe/f;

    .line 84
    .line 85
    iget-object v5, p0, LPe/e;->c:LLe/q;

    .line 86
    .line 87
    invoke-direct/range {v0 .. v6}, LPe/f;-><init>(LPe/a;LPe/h;LPe/g;LEe/f;LLe/q;Lle/h;)V

    .line 88
    .line 89
    .line 90
    new-instance p0, Lle/m$a;

    .line 91
    .line 92
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 93
    .line 94
    .line 95
    iput-object v0, p0, Lle/m$a;->a:Lle/n;

    .line 96
    .line 97
    iput-object v2, p0, Lle/m$a;->b:Lle/n;

    .line 98
    .line 99
    iput-object v6, p0, Lle/m$a;->c:Lle/h;

    .line 100
    .line 101
    const/16 p1, 0x985

    .line 102
    .line 103
    iput p1, p0, Lle/m$a;->e:I

    .line 104
    .line 105
    invoke-virtual {p0}, Lle/m$a;->a()Lle/m;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-virtual {v1, p0}, Lke/f;->b(Lle/m;)LVe/F;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    new-instance p1, LPe/d;

    .line 114
    .line 115
    invoke-direct {p1, p2}, LPe/d;-><init>(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    .line 120
    .line 121
    sget-object p2, LVe/m;->a:LVe/E;

    .line 122
    .line 123
    invoke-virtual {p0, p2, p1}, LVe/F;->i(Ljava/util/concurrent/Executor;LVe/b;)LVe/k;

    .line 124
    .line 125
    .line 126
    return-void
.end method
