.class public Lv7/w;
.super Lv7/N;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv7/w$d;,
        Lv7/w$e;
    }
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:I

.field public c:I

.field public d:Lv7/d;

.field public e:Z

.field public f:Ljava/lang/String;

.field public g:I

.field public h:Ljava/net/InetSocketAddress;

.field public i:Ljava/util/Hashtable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Hashtable<",
            "Ljava/lang/String;",
            "Lv7/w$d;",
            ">;"
        }
    .end annotation
.end field

.field public j:I


# direct methods
.method public constructor <init>(Lv7/d;)V
    .locals 2

    .line 8
    const-string v0, "http"

    const/16 v1, 0x50

    invoke-direct {p0, p1, v0, v1}, Lv7/w;-><init>(Lv7/d;Ljava/lang/String;I)V

    return-void
.end method

.method public constructor <init>(Lv7/d;Ljava/lang/String;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lv7/N;-><init>()V

    const v0, 0x493e0

    .line 2
    iput v0, p0, Lv7/w;->c:I

    .line 3
    new-instance v0, Ljava/util/Hashtable;

    invoke-direct {v0}, Ljava/util/Hashtable;-><init>()V

    iput-object v0, p0, Lv7/w;->i:Ljava/util/Hashtable;

    const v0, 0x7fffffff

    .line 4
    iput v0, p0, Lv7/w;->j:I

    .line 5
    iput-object p1, p0, Lv7/w;->d:Lv7/d;

    .line 6
    iput-object p2, p0, Lv7/w;->a:Ljava/lang/String;

    .line 7
    iput p3, p0, Lv7/w;->b:I

    return-void
.end method

.method public static synthetic i(Lv7/w;Lv7/g$a;Landroid/net/Uri;ILjava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lv7/w;->x(Lv7/g$a;Landroid/net/Uri;ILjava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic j(Lv7/w;Lv7/g$a;Landroid/net/Uri;ILjava/lang/Exception;Lr7/A;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, Lv7/w;->y(Lv7/g$a;Landroid/net/Uri;ILjava/lang/Exception;Lr7/A;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(Lv7/w;ILv7/g$a;Ljava/net/InetAddress;)Lu7/B;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lv7/w;->z(ILv7/g$a;Ljava/net/InetAddress;)Lu7/B;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(Lv7/w;ILv7/g$a;[Ljava/net/InetAddress;)Lu7/B;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lv7/w;->w(ILv7/g$a;[Ljava/net/InetAddress;)Lu7/B;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic m(Lv7/w;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lv7/w;->A(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/String;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lv7/w;->i:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lv7/w$d;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    :goto_0
    iget-object v1, v0, Lv7/w$d;->c:LD7/b;

    .line 13
    .line 14
    invoke-virtual {v1}, LD7/b;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_2

    .line 19
    .line 20
    iget-object v1, v0, Lv7/w$d;->c:LD7/b;

    .line 21
    .line 22
    invoke-virtual {v1}, LD7/b;->peekLast()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lv7/w$e;

    .line 27
    .line 28
    iget-object v2, v1, Lv7/w$e;->a:Lr7/A;

    .line 29
    .line 30
    iget-wide v3, v1, Lv7/w$e;->b:J

    .line 31
    .line 32
    iget v1, p0, Lv7/w;->c:I

    .line 33
    .line 34
    int-to-long v5, v1

    .line 35
    add-long/2addr v3, v5

    .line 36
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 37
    .line 38
    .line 39
    move-result-wide v5

    .line 40
    cmp-long v1, v3, v5

    .line 41
    .line 42
    if-lez v1, :cond_1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    iget-object v1, v0, Lv7/w$d;->c:LD7/b;

    .line 46
    .line 47
    invoke-virtual {v1}, LD7/b;->pop()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-interface {v2, v1}, Lr7/L;->setClosedCallback(Ls7/a;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v2}, Lr7/I;->close()V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    :goto_1
    iget v1, v0, Lv7/w$d;->a:I

    .line 59
    .line 60
    if-nez v1, :cond_3

    .line 61
    .line 62
    iget-object v1, v0, Lv7/w$d;->b:LD7/b;

    .line 63
    .line 64
    invoke-virtual {v1}, LD7/b;->isEmpty()Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-eqz v1, :cond_3

    .line 69
    .line 70
    iget-object v0, v0, Lv7/w$d;->c:LD7/b;

    .line 71
    .line 72
    invoke-virtual {v0}, LD7/b;->isEmpty()Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_3

    .line 77
    .line 78
    iget-object v0, p0, Lv7/w;->i:Ljava/util/Hashtable;

    .line 79
    .line 80
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    :cond_3
    return-void
.end method

.method public final B(Lv7/m;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lv7/m;->t()Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lv7/w;->t(Landroid/net/Uri;)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p1}, Lv7/m;->o()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p1}, Lv7/m;->p()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-virtual {p0, v0, v1, v2, p1}, Lv7/w;->n(Landroid/net/Uri;ILjava/lang/String;I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    monitor-enter p0

    .line 22
    :try_start_0
    iget-object v0, p0, Lv7/w;->i:Ljava/util/Hashtable;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lv7/w$d;

    .line 29
    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    monitor-exit p0

    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    iget v1, v0, Lv7/w$d;->a:I

    .line 37
    .line 38
    add-int/lit8 v1, v1, -0x1

    .line 39
    .line 40
    iput v1, v0, Lv7/w$d;->a:I

    .line 41
    .line 42
    :goto_0
    iget v1, v0, Lv7/w$d;->a:I

    .line 43
    .line 44
    iget v2, p0, Lv7/w;->j:I

    .line 45
    .line 46
    if-ge v1, v2, :cond_2

    .line 47
    .line 48
    iget-object v1, v0, Lv7/w$d;->b:LD7/b;

    .line 49
    .line 50
    invoke-virtual {v1}, LD7/b;->size()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-lez v1, :cond_2

    .line 55
    .line 56
    iget-object v1, v0, Lv7/w$d;->b:LD7/b;

    .line 57
    .line 58
    invoke-virtual {v1}, LD7/b;->remove()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Lv7/g$a;

    .line 63
    .line 64
    iget-object v2, v1, Lv7/g$a;->d:Lu7/a;

    .line 65
    .line 66
    check-cast v2, Lu7/M;

    .line 67
    .line 68
    invoke-virtual {v2}, Lu7/M;->isCancelled()Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-eqz v3, :cond_1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    invoke-virtual {p0, v1}, Lv7/w;->d(Lv7/g$a;)Lu7/a;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v2, v1}, Lu7/M;->b(Lu7/a;)Z

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_2
    invoke-virtual {p0, p1}, Lv7/w;->A(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    monitor-exit p0

    .line 87
    return-void

    .line 88
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 89
    throw p1
.end method

.method public final C(Lr7/A;Lv7/m;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p2}, Lv7/m;->t()Landroid/net/Uri;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p0, v0}, Lv7/w;->t(Landroid/net/Uri;)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {p2}, Lv7/m;->o()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {p2}, Lv7/m;->p()I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    invoke-virtual {p0, v0, v1, v2, p2}, Lv7/w;->n(Landroid/net/Uri;ILjava/lang/String;I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    new-instance v0, Lv7/w$e;

    .line 25
    .line 26
    invoke-direct {v0, p0, p1}, Lv7/w$e;-><init>(Lv7/w;Lr7/A;)V

    .line 27
    .line 28
    .line 29
    monitor-enter p0

    .line 30
    :try_start_0
    invoke-virtual {p0, p2}, Lv7/w;->s(Ljava/lang/String;)Lv7/w$d;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iget-object v1, v1, Lv7/w$d;->c:LD7/b;

    .line 35
    .line 36
    invoke-virtual {v1, v0}, LD7/b;->push(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    new-instance v2, Lv7/w$a;

    .line 41
    .line 42
    invoke-direct {v2, p0, v1, v0, p2}, Lv7/w$a;-><init>(Lv7/w;LD7/b;Lv7/w$e;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {p1, v2}, Lr7/L;->setClosedCallback(Ls7/a;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :catchall_0
    move-exception p1

    .line 50
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    throw p1
.end method

.method public D(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lv7/w;->e:Z

    .line 2
    .line 3
    return-void
.end method

.method public E(I)V
    .locals 0

    .line 1
    iput p1, p0, Lv7/w;->c:I

    .line 2
    .line 3
    return-void
.end method

.method public F(I)V
    .locals 0

    .line 1
    iput p1, p0, Lv7/w;->j:I

    .line 2
    .line 3
    return-void
.end method

.method public G(Lv7/g$a;Landroid/net/Uri;IZLs7/b;)Ls7/b;
    .locals 0

    .line 1
    return-object p5
.end method

.method public d(Lv7/g$a;)Lu7/a;
    .locals 11

    .line 1
    iget-object v0, p1, Lv7/g$e;->b:Lv7/m;

    .line 2
    .line 3
    invoke-virtual {v0}, Lv7/m;->t()Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    iget-object v0, p1, Lv7/g$e;->b:Lv7/m;

    .line 8
    .line 9
    invoke-virtual {v0}, Lv7/m;->t()Landroid/net/Uri;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0, v0}, Lv7/w;->t(Landroid/net/Uri;)I

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    const/4 v0, -0x1

    .line 18
    const/4 v1, 0x0

    .line 19
    if-ne v4, v0, :cond_0

    .line 20
    .line 21
    return-object v1

    .line 22
    :cond_0
    iget-object v0, p1, Lv7/g$e;->a:LD7/q;

    .line 23
    .line 24
    const-string v2, "socket-owner"

    .line 25
    .line 26
    invoke-virtual {v0, v2, p0}, LD7/q;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p1, Lv7/g$e;->b:Lv7/m;

    .line 30
    .line 31
    invoke-virtual {v0}, Lv7/m;->o()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-object v2, p1, Lv7/g$e;->b:Lv7/m;

    .line 36
    .line 37
    invoke-virtual {v2}, Lv7/m;->p()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-virtual {p0, v3, v4, v0, v2}, Lv7/w;->n(Landroid/net/Uri;ILjava/lang/String;I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p0, v0}, Lv7/w;->s(Ljava/lang/String;)Lv7/w$d;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    monitor-enter p0

    .line 50
    :try_start_0
    iget v2, v0, Lv7/w$d;->a:I

    .line 51
    .line 52
    iget v5, p0, Lv7/w;->j:I

    .line 53
    .line 54
    if-lt v2, v5, :cond_1

    .line 55
    .line 56
    new-instance v1, Lu7/M;

    .line 57
    .line 58
    invoke-direct {v1}, Lu7/M;-><init>()V

    .line 59
    .line 60
    .line 61
    iget-object v0, v0, Lv7/w$d;->b:LD7/b;

    .line 62
    .line 63
    invoke-virtual {v0, p1}, LD7/b;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    monitor-exit p0

    .line 67
    return-object v1

    .line 68
    :catchall_0
    move-exception p1

    .line 69
    goto/16 :goto_3

    .line 70
    .line 71
    :cond_1
    const/4 v5, 0x1

    .line 72
    add-int/2addr v2, v5

    .line 73
    iput v2, v0, Lv7/w$d;->a:I

    .line 74
    .line 75
    :goto_0
    iget-object v2, v0, Lv7/w$d;->c:LD7/b;

    .line 76
    .line 77
    invoke-virtual {v2}, LD7/b;->isEmpty()Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-nez v2, :cond_4

    .line 82
    .line 83
    iget-object v2, v0, Lv7/w$d;->c:LD7/b;

    .line 84
    .line 85
    invoke-virtual {v2}, LD7/b;->pop()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    check-cast v2, Lv7/w$e;

    .line 90
    .line 91
    iget-object v6, v2, Lv7/w$e;->a:Lr7/A;

    .line 92
    .line 93
    iget-wide v7, v2, Lv7/w$e;->b:J

    .line 94
    .line 95
    iget v2, p0, Lv7/w;->c:I

    .line 96
    .line 97
    int-to-long v9, v2

    .line 98
    add-long/2addr v7, v9

    .line 99
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 100
    .line 101
    .line 102
    move-result-wide v9

    .line 103
    cmp-long v2, v7, v9

    .line 104
    .line 105
    if-gez v2, :cond_2

    .line 106
    .line 107
    invoke-interface {v6, v1}, Lr7/L;->setClosedCallback(Ls7/a;)V

    .line 108
    .line 109
    .line 110
    invoke-interface {v6}, Lr7/I;->close()V

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_2
    invoke-interface {v6}, Lr7/L;->isOpen()Z

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    if-nez v2, :cond_3

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_3
    iget-object v0, p1, Lv7/g$e;->b:Lv7/m;

    .line 122
    .line 123
    const-string v2, "Reusing keep-alive socket"

    .line 124
    .line 125
    invoke-virtual {v0, v2}, Lv7/m;->v(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    iget-object p1, p1, Lv7/g$a;->c:Ls7/b;

    .line 129
    .line 130
    invoke-interface {p1, v1, v6}, Ls7/b;->a(Ljava/lang/Exception;Lr7/A;)V

    .line 131
    .line 132
    .line 133
    new-instance p1, Lu7/M;

    .line 134
    .line 135
    invoke-direct {p1}, Lu7/M;-><init>()V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p1}, Lu7/M;->h()Z

    .line 139
    .line 140
    .line 141
    monitor-exit p0

    .line 142
    return-object p1

    .line 143
    :cond_4
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 144
    iget-boolean v0, p0, Lv7/w;->e:Z

    .line 145
    .line 146
    if-eqz v0, :cond_6

    .line 147
    .line 148
    iget-object v0, p0, Lv7/w;->f:Ljava/lang/String;

    .line 149
    .line 150
    if-nez v0, :cond_6

    .line 151
    .line 152
    iget-object v0, p1, Lv7/g$e;->b:Lv7/m;

    .line 153
    .line 154
    invoke-virtual {v0}, Lv7/m;->o()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    if-eqz v0, :cond_5

    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_5
    iget-object v0, p1, Lv7/g$e;->b:Lv7/m;

    .line 162
    .line 163
    const-string v1, "Resolving domain and connecting to all available addresses"

    .line 164
    .line 165
    invoke-virtual {v0, v1}, Lv7/m;->A(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    new-instance v0, Lu7/Y;

    .line 169
    .line 170
    invoke-direct {v0}, Lu7/Y;-><init>()V

    .line 171
    .line 172
    .line 173
    iget-object v1, p0, Lv7/w;->d:Lv7/d;

    .line 174
    .line 175
    invoke-virtual {v1}, Lv7/d;->D()Lr7/y;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    invoke-virtual {v3}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    invoke-virtual {v1, v2}, Lr7/y;->B(Ljava/lang/String;)Lu7/B;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    new-instance v2, Lv7/s;

    .line 188
    .line 189
    invoke-direct {v2, p0, v4, p1}, Lv7/s;-><init>(Lv7/w;ILv7/g$a;)V

    .line 190
    .line 191
    .line 192
    invoke-interface {v1, v2}, Lu7/B;->A1(Lu7/b0;)Lu7/B;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    new-instance v2, Lv7/t;

    .line 197
    .line 198
    invoke-direct {v2, p0, p1, v3, v4}, Lv7/t;-><init>(Lv7/w;Lv7/g$a;Landroid/net/Uri;I)V

    .line 199
    .line 200
    .line 201
    invoke-interface {v1, v2}, Lu7/B;->I1(Lu7/w;)Lu7/B;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    invoke-virtual {v0, v1}, Lu7/Y;->M(Lu7/B;)Lu7/B;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    new-instance v2, Lv7/u;

    .line 210
    .line 211
    invoke-direct {v2, p0, p1, v3, v4}, Lv7/u;-><init>(Lv7/w;Lv7/g$a;Landroid/net/Uri;I)V

    .line 212
    .line 213
    .line 214
    invoke-interface {v1, v2}, Lu7/B;->N0(Lu7/C;)V

    .line 215
    .line 216
    .line 217
    return-object v0

    .line 218
    :cond_6
    :goto_1
    iget-object v0, p1, Lv7/g$e;->b:Lv7/m;

    .line 219
    .line 220
    const-string v1, "Connecting socket"

    .line 221
    .line 222
    invoke-virtual {v0, v1}, Lv7/m;->v(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    iget-object v0, p1, Lv7/g$e;->b:Lv7/m;

    .line 226
    .line 227
    invoke-virtual {v0}, Lv7/m;->o()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    if-nez v0, :cond_7

    .line 232
    .line 233
    iget-object v0, p0, Lv7/w;->f:Ljava/lang/String;

    .line 234
    .line 235
    if-eqz v0, :cond_7

    .line 236
    .line 237
    iget-object v1, p1, Lv7/g$e;->b:Lv7/m;

    .line 238
    .line 239
    iget v2, p0, Lv7/w;->g:I

    .line 240
    .line 241
    invoke-virtual {v1, v0, v2}, Lv7/m;->e(Ljava/lang/String;I)V

    .line 242
    .line 243
    .line 244
    :cond_7
    iget-object v0, p1, Lv7/g$e;->b:Lv7/m;

    .line 245
    .line 246
    invoke-virtual {v0}, Lv7/m;->o()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    if-eqz v0, :cond_8

    .line 251
    .line 252
    iget-object v0, p1, Lv7/g$e;->b:Lv7/m;

    .line 253
    .line 254
    invoke-virtual {v0}, Lv7/m;->o()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    iget-object v1, p1, Lv7/g$e;->b:Lv7/m;

    .line 259
    .line 260
    invoke-virtual {v1}, Lv7/m;->p()I

    .line 261
    .line 262
    .line 263
    move-result v1

    .line 264
    move v7, v1

    .line 265
    goto :goto_2

    .line 266
    :cond_8
    invoke-virtual {v3}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    const/4 v1, 0x0

    .line 271
    move v7, v4

    .line 272
    const/4 v5, 0x0

    .line 273
    :goto_2
    if-eqz v5, :cond_9

    .line 274
    .line 275
    iget-object v1, p1, Lv7/g$e;->b:Lv7/m;

    .line 276
    .line 277
    new-instance v2, Ljava/lang/StringBuilder;

    .line 278
    .line 279
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 280
    .line 281
    .line 282
    const-string v6, "Using proxy: "

    .line 283
    .line 284
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    const-string v6, ":"

    .line 291
    .line 292
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 293
    .line 294
    .line 295
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 296
    .line 297
    .line 298
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v2

    .line 302
    invoke-virtual {v1, v2}, Lv7/m;->A(Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    :cond_9
    iget-object v1, p0, Lv7/w;->d:Lv7/d;

    .line 306
    .line 307
    invoke-virtual {v1}, Lv7/d;->D()Lr7/y;

    .line 308
    .line 309
    .line 310
    move-result-object v8

    .line 311
    iget-object v6, p1, Lv7/g$a;->c:Ls7/b;

    .line 312
    .line 313
    move-object v1, p0

    .line 314
    move-object v2, p1

    .line 315
    invoke-virtual/range {v1 .. v6}, Lv7/w;->G(Lv7/g$a;Landroid/net/Uri;IZLs7/b;)Ls7/b;

    .line 316
    .line 317
    .line 318
    move-result-object p1

    .line 319
    invoke-virtual {v8, v0, v7, p1}, Lr7/y;->u(Ljava/lang/String;ILs7/b;)Lu7/a;

    .line 320
    .line 321
    .line 322
    move-result-object p1

    .line 323
    return-object p1

    .line 324
    :goto_3
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 325
    throw p1
.end method

.method public g(Lv7/g$g;)V
    .locals 3

    .line 1
    iget-object v0, p1, Lv7/g$e;->a:LD7/q;

    .line 2
    .line 3
    const-string v1, "socket-owner"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LD7/q;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eq v0, p0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    :try_start_0
    iget-object v0, p1, Lv7/g$c;->f:Lr7/A;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lv7/w;->u(Lr7/A;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p1, Lv7/g$g;->k:Ljava/lang/Exception;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    if-nez v0, :cond_3

    .line 21
    .line 22
    iget-object v0, p1, Lv7/g$c;->f:Lr7/A;

    .line 23
    .line 24
    invoke-interface {v0}, Lr7/L;->isOpen()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    invoke-virtual {p0, p1}, Lv7/w;->v(Lv7/g$g;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    iget-object v0, p1, Lv7/g$e;->b:Lv7/m;

    .line 38
    .line 39
    const-string v2, "closing out socket (not keep alive)"

    .line 40
    .line 41
    invoke-virtual {v0, v2}, Lv7/m;->A(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p1, Lv7/g$c;->f:Lr7/A;

    .line 45
    .line 46
    invoke-interface {v0, v1}, Lr7/L;->setClosedCallback(Ls7/a;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p1, Lv7/g$c;->f:Lr7/A;

    .line 50
    .line 51
    invoke-interface {v0}, Lr7/I;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    .line 53
    .line 54
    :goto_0
    iget-object p1, p1, Lv7/g$e;->b:Lv7/m;

    .line 55
    .line 56
    invoke-virtual {p0, p1}, Lv7/w;->B(Lv7/m;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :catchall_0
    move-exception v0

    .line 61
    goto :goto_2

    .line 62
    :cond_2
    :try_start_1
    iget-object v0, p1, Lv7/g$e;->b:Lv7/m;

    .line 63
    .line 64
    const-string v1, "Recycling keep-alive socket"

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Lv7/m;->v(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p1, Lv7/g$c;->f:Lr7/A;

    .line 70
    .line 71
    iget-object v1, p1, Lv7/g$e;->b:Lv7/m;

    .line 72
    .line 73
    invoke-virtual {p0, v0, v1}, Lv7/w;->C(Lr7/A;Lv7/m;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 74
    .line 75
    .line 76
    iget-object p1, p1, Lv7/g$e;->b:Lv7/m;

    .line 77
    .line 78
    invoke-virtual {p0, p1}, Lv7/w;->B(Lv7/m;)V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :cond_3
    :goto_1
    :try_start_2
    iget-object v0, p1, Lv7/g$e;->b:Lv7/m;

    .line 83
    .line 84
    const-string v2, "closing out socket (exception)"

    .line 85
    .line 86
    invoke-virtual {v0, v2}, Lv7/m;->A(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    iget-object v0, p1, Lv7/g$c;->f:Lr7/A;

    .line 90
    .line 91
    invoke-interface {v0, v1}, Lr7/L;->setClosedCallback(Ls7/a;)V

    .line 92
    .line 93
    .line 94
    iget-object v0, p1, Lv7/g$c;->f:Lr7/A;

    .line 95
    .line 96
    invoke-interface {v0}, Lr7/I;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :goto_2
    iget-object p1, p1, Lv7/g$e;->b:Lv7/m;

    .line 101
    .line 102
    invoke-virtual {p0, p1}, Lv7/w;->B(Lv7/m;)V

    .line 103
    .line 104
    .line 105
    throw v0
.end method

.method public n(Landroid/net/Uri;ILjava/lang/String;I)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, ":"

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const-string v1, ""

    .line 25
    .line 26
    :goto_0
    if-eqz p3, :cond_1

    .line 27
    .line 28
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    :cond_1
    new-instance p3, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p4

    .line 55
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string p4, "//"

    .line 59
    .line 60
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string p1, "?proxy="

    .line 77
    .line 78
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    return-object p1
.end method

.method public o()V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lv7/w;->g:I

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lv7/w;->f:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lv7/w;->h:Ljava/net/InetSocketAddress;

    .line 8
    .line 9
    return-void
.end method

.method public p(Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/w;->f:Ljava/lang/String;

    .line 2
    .line 3
    iput p2, p0, Lv7/w;->g:I

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lv7/w;->h:Ljava/net/InetSocketAddress;

    .line 7
    .line 8
    return-void
.end method

.method public q()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lv7/w;->e:Z

    .line 2
    .line 3
    return v0
.end method

.method public r()I
    .locals 1

    .line 1
    iget v0, p0, Lv7/w;->j:I

    .line 2
    .line 3
    return v0
.end method

.method public final s(Ljava/lang/String;)Lv7/w$d;
    .locals 2

    .line 1
    iget-object v0, p0, Lv7/w;->i:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lv7/w$d;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lv7/w$d;

    .line 12
    .line 13
    invoke-direct {v0}, Lv7/w$d;-><init>()V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lv7/w;->i:Ljava/util/Hashtable;

    .line 17
    .line 18
    invoke-virtual {v1, p1, v0}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    :cond_0
    return-object v0
.end method

.method public t(Landroid/net/Uri;)I
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v2, p0, Lv7/w;->a:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p1}, Landroid/net/Uri;->getPort()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-ne v0, v1, :cond_1

    .line 26
    .line 27
    iget p1, p0, Lv7/w;->b:I

    .line 28
    .line 29
    return p1

    .line 30
    :cond_1
    invoke-virtual {p1}, Landroid/net/Uri;->getPort()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    return p1

    .line 35
    :cond_2
    :goto_0
    return v1
.end method

.method public final u(Lr7/A;)V
    .locals 1

    .line 1
    new-instance v0, Lv7/w$b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lv7/w$b;-><init>(Lv7/w;Lr7/A;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lr7/I;->L(Ls7/a;)V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-interface {p1, v0}, Lr7/L;->setWriteableCallback(Ls7/j;)V

    .line 11
    .line 12
    .line 13
    new-instance v0, Lv7/w$c;

    .line 14
    .line 15
    invoke-direct {v0, p0, p1}, Lv7/w$c;-><init>(Lv7/w;Lr7/A;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1, v0}, Lr7/I;->m(Ls7/d;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public v(Lv7/g$g;)Z
    .locals 2

    .line 1
    iget-object v0, p1, Lv7/g$c;->g:Lv7/g$i;

    .line 2
    .line 3
    invoke-interface {v0}, Lv7/g$i;->protocol()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p1, Lv7/g$c;->g:Lv7/g$i;

    .line 8
    .line 9
    invoke-interface {v1}, Lv7/g$i;->headers()Lv7/B;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0, v1}, Lv7/E;->d(Ljava/lang/String;Lv7/B;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    sget-object v0, Lv7/I;->c:Lv7/I;

    .line 20
    .line 21
    iget-object p1, p1, Lv7/g$e;->b:Lv7/m;

    .line 22
    .line 23
    invoke-virtual {p1}, Lv7/m;->i()Lv7/B;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-static {v0, p1}, Lv7/E;->e(Lv7/I;Lv7/B;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 p1, 0x0

    .line 36
    :goto_0
    return p1
.end method

.method public final synthetic w(ILv7/g$a;[Ljava/net/InetAddress;)Lu7/B;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, Lv7/r;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lv7/r;-><init>(Lv7/w;ILv7/g$a;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p3, v0}, Lu7/H;->d([Ljava/lang/Object;Lu7/b0;)Lu7/B;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final synthetic x(Lv7/g$a;Landroid/net/Uri;ILjava/lang/Exception;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v5, p1, Lv7/g$a;->c:Ls7/b;

    .line 2
    .line 3
    const/4 v4, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move v3, p3

    .line 8
    invoke-virtual/range {v0 .. v5}, Lv7/w;->G(Lv7/g$a;Landroid/net/Uri;IZLs7/b;)Ls7/b;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 p2, 0x0

    .line 13
    invoke-interface {p1, p4, p2}, Ls7/b;->a(Ljava/lang/Exception;Lr7/A;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic y(Lv7/g$a;Landroid/net/Uri;ILjava/lang/Exception;Lr7/A;)V
    .locals 6

    .line 1
    if-nez p5, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    if-nez p4, :cond_1

    .line 5
    .line 6
    iget-object v5, p1, Lv7/g$a;->c:Ls7/b;

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-object v1, p1

    .line 11
    move-object v2, p2

    .line 12
    move v3, p3

    .line 13
    invoke-virtual/range {v0 .. v5}, Lv7/w;->G(Lv7/g$a;Landroid/net/Uri;IZLs7/b;)Ls7/b;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 p2, 0x0

    .line 18
    invoke-interface {p1, p2, p5}, Ls7/b;->a(Ljava/lang/Exception;Lr7/A;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    iget-object p2, p1, Lv7/g$e;->b:Lv7/m;

    .line 23
    .line 24
    const-string p3, "Recycling extra socket leftover from cancelled operation"

    .line 25
    .line 26
    invoke-virtual {p2, p3}, Lv7/m;->v(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p5}, Lv7/w;->u(Lr7/A;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p1, Lv7/g$e;->b:Lv7/m;

    .line 33
    .line 34
    invoke-virtual {p0, p5, p1}, Lv7/w;->C(Lr7/A;Lv7/m;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final synthetic z(ILv7/g$a;Ljava/net/InetAddress;)Lu7/B;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, Lu7/Y;

    .line 2
    .line 3
    invoke-direct {v0}, Lu7/Y;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 7
    .line 8
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const/4 v3, 0x2

    .line 13
    new-array v3, v3, [Ljava/lang/Object;

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    aput-object p3, v3, v4

    .line 17
    .line 18
    const/4 v4, 0x1

    .line 19
    aput-object v2, v3, v4

    .line 20
    .line 21
    const-string v2, "%s:%s"

    .line 22
    .line 23
    invoke-static {v1, v2, v3}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    iget-object p2, p2, Lv7/g$e;->b:Lv7/m;

    .line 28
    .line 29
    new-instance v2, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v3, "attempting connection to "

    .line 35
    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {p2, v1}, Lv7/m;->A(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object p2, p0, Lv7/w;->d:Lv7/d;

    .line 50
    .line 51
    invoke-virtual {p2}, Lv7/d;->D()Lr7/y;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    new-instance v1, Ljava/net/InetSocketAddress;

    .line 56
    .line 57
    invoke-direct {v1, p3, p1}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    .line 58
    .line 59
    .line 60
    new-instance p1, Lv7/v;

    .line 61
    .line 62
    invoke-direct {p1, v0}, Lv7/v;-><init>(Lu7/Y;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2, v1, p1}, Lr7/y;->v(Ljava/net/InetSocketAddress;Ls7/b;)Lu7/a;

    .line 66
    .line 67
    .line 68
    return-object v0
.end method
