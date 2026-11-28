.class public final synthetic LJ4/Z2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/a3$a;

.field public final synthetic b:LJ4/q2$f;

.field public final synthetic c:Z

.field public final synthetic d:Z

.field public final synthetic e:LJ4/q2$e;


# direct methods
.method public synthetic constructor <init>(LJ4/a3$a;LJ4/q2$f;ZZLJ4/q2$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/Z2;->a:LJ4/a3$a;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/Z2;->b:LJ4/q2$f;

    .line 7
    .line 8
    iput-boolean p3, p0, LJ4/Z2;->c:Z

    .line 9
    .line 10
    iput-boolean p4, p0, LJ4/Z2;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, LJ4/Z2;->e:LJ4/q2$e;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget-object v0, p0, LJ4/Z2;->a:LJ4/a3$a;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/a3$a;->d:LJ4/a3;

    .line 4
    .line 5
    iget-object v1, v0, LJ4/a3;->f:LJ4/G2;

    .line 6
    .line 7
    iget-object v1, v1, LJ4/G2;->t:LJ4/n4;

    .line 8
    .line 9
    iget-object v2, p0, LJ4/Z2;->b:LJ4/q2$f;

    .line 10
    .line 11
    invoke-static {v1, v2}, LJ4/k4;->f(Lz3/F;LJ4/q2$f;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1}, LJ4/n4;->getPlaybackState()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const/4 v3, 0x1

    .line 19
    iget-boolean v4, p0, LJ4/Z2;->c:Z

    .line 20
    .line 21
    const/4 v5, 0x2

    .line 22
    if-eqz v4, :cond_1

    .line 23
    .line 24
    if-ne v2, v3, :cond_0

    .line 25
    .line 26
    invoke-virtual {v1, v5}, LJ4/n4;->h(I)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    invoke-virtual {v1}, LJ4/n4;->prepare()V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v4, 0x4

    .line 37
    if-ne v2, v4, :cond_1

    .line 38
    .line 39
    invoke-virtual {v1, v4}, LJ4/n4;->h(I)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    invoke-virtual {v1}, LJ4/n4;->seekToDefaultPosition()V

    .line 46
    .line 47
    .line 48
    :cond_1
    :goto_0
    iget-boolean v2, p0, LJ4/Z2;->d:Z

    .line 49
    .line 50
    if-eqz v2, :cond_2

    .line 51
    .line 52
    invoke-virtual {v1, v3}, LJ4/n4;->h(I)Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-eqz v4, :cond_2

    .line 57
    .line 58
    invoke-virtual {v1}, LJ4/n4;->play()V

    .line 59
    .line 60
    .line 61
    :cond_2
    new-instance v1, Landroid/util/SparseBooleanArray;

    .line 62
    .line 63
    invoke-direct {v1}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 64
    .line 65
    .line 66
    const/16 v4, 0x1f

    .line 67
    .line 68
    filled-new-array {v4, v5}, [I

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    array-length v5, v4

    .line 73
    const/4 v6, 0x0

    .line 74
    move v7, v6

    .line 75
    :goto_1
    if-ge v7, v5, :cond_3

    .line 76
    .line 77
    aget v8, v4, v7

    .line 78
    .line 79
    const/4 v9, 0x0

    .line 80
    xor-int/2addr v9, v3

    .line 81
    invoke-static {v9}, LF3/m;->y(Z)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1, v8, v3}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 85
    .line 86
    .line 87
    add-int/lit8 v7, v7, 0x1

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_3
    if-eqz v2, :cond_4

    .line 91
    .line 92
    const/4 v2, 0x0

    .line 93
    xor-int/2addr v2, v3

    .line 94
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1, v3, v3}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 98
    .line 99
    .line 100
    :cond_4
    new-instance v2, Lz3/F$a;

    .line 101
    .line 102
    xor-int/2addr v3, v6

    .line 103
    invoke-static {v3}, LF3/m;->y(Z)V

    .line 104
    .line 105
    .line 106
    new-instance v3, Lz3/q;

    .line 107
    .line 108
    invoke-direct {v3, v1}, Lz3/q;-><init>(Landroid/util/SparseBooleanArray;)V

    .line 109
    .line 110
    .line 111
    invoke-direct {v2, v3}, Lz3/F$a;-><init>(Lz3/q;)V

    .line 112
    .line 113
    .line 114
    iget-object p0, p0, LJ4/Z2;->e:LJ4/q2$e;

    .line 115
    .line 116
    iget-object v0, v0, LJ4/a3;->f:LJ4/G2;

    .line 117
    .line 118
    invoke-virtual {v0, p0, v2}, LJ4/G2;->w(LJ4/q2$e;Lz3/F$a;)V

    .line 119
    .line 120
    .line 121
    return-void
.end method
