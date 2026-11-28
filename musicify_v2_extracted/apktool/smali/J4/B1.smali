.class public final synthetic LJ4/B1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZf/g;


# instance fields
.field public final synthetic a:LJ4/q2$e;

.field public final synthetic b:LJ4/A1$b;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:LJ4/A1$a;


# direct methods
.method public synthetic constructor <init>(LJ4/A1$a;LJ4/A1$b;LJ4/q2$e;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LJ4/B1;->a:LJ4/q2$e;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/B1;->b:LJ4/A1$b;

    .line 7
    .line 8
    iput-object p4, p0, LJ4/B1;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p1, p0, LJ4/B1;->d:LJ4/A1$a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)LZf/q;
    .locals 12

    .line 1
    check-cast p1, LJ4/u;

    .line 2
    .line 3
    iget v0, p1, LJ4/u;->a:I

    .line 4
    .line 5
    if-nez v0, :cond_3

    .line 6
    .line 7
    iget-object v0, p1, LJ4/u;->c:Ljava/lang/Object;

    .line 8
    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    check-cast v0, Lz3/w;

    .line 12
    .line 13
    iget-object v0, v0, Lz3/w;->d:Lz3/y;

    .line 14
    .line 15
    iget-object v0, v0, Lz3/y;->r:Ljava/lang/Boolean;

    .line 16
    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    iget-object p1, p0, LJ4/B1;->a:LJ4/q2$e;

    .line 27
    .line 28
    iget v0, p1, LJ4/q2$e;->b:I

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    iget-object v0, p0, LJ4/B1;->b:LJ4/A1$b;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, LJ4/B1;->c:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    xor-int/lit8 v2, v2, 0x1

    .line 44
    .line 45
    invoke-static {v2}, LF3/m;->n(Z)V

    .line 46
    .line 47
    .line 48
    iget-object v0, v0, LJ4/q2;->a:LJ4/G2;

    .line 49
    .line 50
    check-cast v0, LJ4/b2;

    .line 51
    .line 52
    iget-boolean v2, v0, LJ4/G2;->A:Z

    .line 53
    .line 54
    if-eqz v2, :cond_1

    .line 55
    .line 56
    invoke-virtual {v0, p1}, LJ4/G2;->o(LJ4/q2$e;)Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_1

    .line 61
    .line 62
    invoke-virtual {v0}, LJ4/G2;->k()LJ4/q2$e;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    if-nez p1, :cond_1

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    new-instance v2, LJ4/X1;

    .line 70
    .line 71
    const v3, 0x7fffffff

    .line 72
    .line 73
    .line 74
    iget-object p0, p0, LJ4/B1;->d:LJ4/A1$a;

    .line 75
    .line 76
    invoke-direct {v2, v0, v1, v3, p0}, LJ4/X1;-><init>(LJ4/b2;Ljava/lang/String;ILJ4/A1$a;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, p1, v2}, LJ4/G2;->f(LJ4/q2$e;LJ4/G2$e;)V

    .line 80
    .line 81
    .line 82
    :cond_2
    :goto_0
    new-instance v4, LJ4/u;

    .line 83
    .line 84
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 85
    .line 86
    .line 87
    move-result-wide v6

    .line 88
    const/4 v8, 0x0

    .line 89
    const/4 v9, 0x0

    .line 90
    const/4 v5, 0x0

    .line 91
    const/4 v10, 0x0

    .line 92
    const/4 v11, 0x1

    .line 93
    invoke-direct/range {v4 .. v11}, LJ4/u;-><init>(IJLJ4/A1$a;LJ4/t4;Ljava/lang/Object;I)V

    .line 94
    .line 95
    .line 96
    invoke-static {v4}, LZf/m;->j1(Ljava/lang/Object;)LZf/o;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    return-object p0

    .line 101
    :cond_3
    :goto_1
    iget p0, p1, LJ4/u;->a:I

    .line 102
    .line 103
    if-eqz p0, :cond_4

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_4
    const/4 p0, -0x3

    .line 107
    :goto_2
    invoke-static {p0}, LJ4/u;->b(I)LJ4/u;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    invoke-static {p0}, LZf/m;->j1(Ljava/lang/Object;)LZf/o;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    return-object p0
.end method
