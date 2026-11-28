.class public final LJ4/G2$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZf/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ4/G2;->m(LJ4/q2$e;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LZf/l<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LJ4/q2$e;

.field public final synthetic b:Z

.field public final synthetic c:LJ4/G2;


# direct methods
.method public constructor <init>(LJ4/G2;LJ4/q2$e;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/G2$a;->c:LJ4/G2;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/G2$a;->a:LJ4/q2$e;

    .line 7
    .line 8
    iput-boolean p3, p0, LJ4/G2$a;->b:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    const-string p0, "Failed calling onPlayRequested"

    .line 2
    .line 3
    invoke-static {p0, p1}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onSuccess(Ljava/lang/Object;)V
    .locals 6

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_6

    .line 8
    .line 9
    iget-object p1, p0, LJ4/G2$a;->c:LJ4/G2;

    .line 10
    .line 11
    iget-object v0, p1, LJ4/G2;->t:LJ4/n4;

    .line 12
    .line 13
    const/16 v1, 0x10

    .line 14
    .line 15
    invoke-virtual {v0, v1}, LJ4/n4;->h(I)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x0

    .line 20
    const/4 v2, 0x1

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-object v0, p1, LJ4/G2;->t:LJ4/n4;

    .line 24
    .line 25
    invoke-virtual {v0}, LJ4/n4;->c()Lz3/w;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    move v0, v2

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v0, v1

    .line 34
    :goto_0
    iget-object v3, p1, LJ4/G2;->t:LJ4/n4;

    .line 35
    .line 36
    const/16 v4, 0x1f

    .line 37
    .line 38
    invoke-virtual {v3, v4}, LJ4/n4;->h(I)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-nez v3, :cond_1

    .line 43
    .line 44
    iget-object v3, p1, LJ4/G2;->t:LJ4/n4;

    .line 45
    .line 46
    const/16 v4, 0x14

    .line 47
    .line 48
    invoke-virtual {v3, v4}, LJ4/n4;->h(I)Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_2

    .line 53
    .line 54
    :cond_1
    move v1, v2

    .line 55
    :cond_2
    iget-object v3, p0, LJ4/G2$a;->a:LJ4/q2$e;

    .line 56
    .line 57
    invoke-virtual {p1, v3}, LJ4/G2;->z(LJ4/q2$e;)LJ4/q2$e;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    new-instance v4, Landroid/util/SparseBooleanArray;

    .line 62
    .line 63
    invoke-direct {v4}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v4, v2, v2}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 67
    .line 68
    .line 69
    new-instance v2, Lz3/F$a;

    .line 70
    .line 71
    new-instance v5, Lz3/q;

    .line 72
    .line 73
    invoke-direct {v5, v4}, Lz3/q;-><init>(Landroid/util/SparseBooleanArray;)V

    .line 74
    .line 75
    .line 76
    invoke-direct {v2, v5}, Lz3/F$a;-><init>(Lz3/q;)V

    .line 77
    .line 78
    .line 79
    iget-boolean p0, p0, LJ4/G2$a;->b:Z

    .line 80
    .line 81
    if-nez v0, :cond_4

    .line 82
    .line 83
    if-nez v1, :cond_3

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_3
    iget-object v0, p1, LJ4/G2;->e:LJ4/q2$b;

    .line 87
    .line 88
    iget-object v1, p1, LJ4/G2;->k:LJ4/q2;

    .line 89
    .line 90
    invoke-interface {v0, v1, v3}, LJ4/q2$b;->b(LJ4/q2;LJ4/q2$e;)LZf/q;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    const-string v1, "Callback.onPlaybackResumption must return a non-null future"

    .line 95
    .line 96
    invoke-static {v0, v1}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    new-instance v1, LJ4/H2;

    .line 100
    .line 101
    invoke-direct {v1, p1, v3, p0, v2}, LJ4/H2;-><init>(LJ4/G2;LJ4/q2$e;ZLz3/F$a;)V

    .line 102
    .line 103
    .line 104
    new-instance p0, LJ4/y2;

    .line 105
    .line 106
    invoke-direct {p0, p1}, LJ4/y2;-><init>(LJ4/G2;)V

    .line 107
    .line 108
    .line 109
    new-instance p1, LZf/m$a;

    .line 110
    .line 111
    invoke-direct {p1, v0, v1}, LZf/m$a;-><init>(LZf/q;LZf/l;)V

    .line 112
    .line 113
    .line 114
    invoke-interface {v0, p1, p0}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :cond_4
    :goto_1
    if-nez v0, :cond_5

    .line 119
    .line 120
    const-string v0, "Play requested without current MediaItem, but playback resumption prevented by missing available commands"

    .line 121
    .line 122
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    :cond_5
    iget-object v0, p1, LJ4/G2;->t:LJ4/n4;

    .line 126
    .line 127
    invoke-static {v0}, LC3/d0;->E(Lz3/F;)Z

    .line 128
    .line 129
    .line 130
    if-eqz p0, :cond_6

    .line 131
    .line 132
    invoke-virtual {p1, v3, v2}, LJ4/G2;->w(LJ4/q2$e;Lz3/F$a;)V

    .line 133
    .line 134
    .line 135
    :cond_6
    return-void
.end method
