.class public final synthetic LJ4/U0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/U0;->a:I

    .line 2
    .line 3
    iput-object p3, p0, LJ4/U0;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput p1, p0, LJ4/U0;->b:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, LJ4/U0;->b:I

    .line 2
    .line 3
    iget-object v1, p0, LJ4/U0;->c:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iget p0, p0, LJ4/U0;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v1, LK3/q;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    sget p0, LC3/d0;->a:I

    .line 17
    .line 18
    iget-object p0, v1, LK3/q;->b:Landroidx/media3/exoplayer/c$b;

    .line 19
    .line 20
    iget-object p0, p0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 21
    .line 22
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->C:LC3/f;

    .line 23
    .line 24
    new-instance v1, LI3/N;

    .line 25
    .line 26
    invoke-direct {v1, v0}, LI3/N;-><init>(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    iget-object v4, p0, LC3/f;->b:LC3/t;

    .line 37
    .line 38
    invoke-interface {v4}, LC3/t;->getLooper()Landroid/os/Looper;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    const/4 v5, 0x1

    .line 43
    if-ne v3, v4, :cond_0

    .line 44
    .line 45
    move v3, v5

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    move v3, v2

    .line 48
    :goto_0
    invoke-static {v3}, LF3/m;->y(Z)V

    .line 49
    .line 50
    .line 51
    iget v3, p0, LC3/f;->f:I

    .line 52
    .line 53
    add-int/2addr v3, v5

    .line 54
    iput v3, p0, LC3/f;->f:I

    .line 55
    .line 56
    new-instance v3, LC3/d;

    .line 57
    .line 58
    invoke-direct {v3, p0, v2, v1}, LC3/d;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v3}, LC3/f;->a(Ljava/lang/Runnable;)V

    .line 62
    .line 63
    .line 64
    iget-object v1, p0, LC3/f;->d:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v1, Ljava/lang/Integer;

    .line 67
    .line 68
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {p0, v0}, LC3/f;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :pswitch_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    check-cast v1, LJ4/e1;

    .line 81
    .line 82
    iget-object v3, v1, LJ4/e1;->k:LF/b;

    .line 83
    .line 84
    invoke-virtual {v3, p0}, LF/b;->remove(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    iget-object p0, v1, LJ4/e1;->l:Landroid/util/SparseArray;

    .line 88
    .line 89
    invoke-virtual {p0, v0}, Landroid/util/SparseArray;->delete(I)V

    .line 90
    .line 91
    .line 92
    iget-object p0, v1, LJ4/e1;->n:LJ4/w4;

    .line 93
    .line 94
    if-eqz p0, :cond_1

    .line 95
    .line 96
    iget-object p0, p0, LJ4/w4;->a:LJ4/w4$a;

    .line 97
    .line 98
    invoke-interface {p0}, LJ4/w4$a;->y()I

    .line 99
    .line 100
    .line 101
    move-result p0

    .line 102
    const/4 v0, 0x5

    .line 103
    if-ge p0, v0, :cond_1

    .line 104
    .line 105
    invoke-virtual {v3}, LF/b;->isEmpty()Z

    .line 106
    .line 107
    .line 108
    move-result p0

    .line 109
    if-eqz p0, :cond_1

    .line 110
    .line 111
    iget-object p0, v1, LJ4/e1;->m:Landroid/os/Handler;

    .line 112
    .line 113
    new-instance v0, LJ4/Z0;

    .line 114
    .line 115
    invoke-direct {v0, v1, v2}, LJ4/Z0;-><init>(Ljava/lang/Object;I)V

    .line 116
    .line 117
    .line 118
    const-wide/16 v1, 0x1f4

    .line 119
    .line 120
    invoke-virtual {p0, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 121
    .line 122
    .line 123
    :cond_1
    return-void

    .line 124
    nop

    .line 125
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
