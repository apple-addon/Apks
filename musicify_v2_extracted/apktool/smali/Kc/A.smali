.class public final LKc/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LKc/h;
.implements LKc/h$a;


# instance fields
.field public final a:LKc/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKc/i<",
            "*>;"
        }
    .end annotation
.end field

.field public final b:LKc/j;

.field public volatile c:I

.field public volatile d:LKc/e;

.field public volatile e:Ljava/lang/Object;

.field public volatile f:LOc/r$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LOc/r$a<",
            "*>;"
        }
    .end annotation
.end field

.field public volatile g:LKc/f;


# direct methods
.method public constructor <init>(LKc/i;LKc/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKc/A;->a:LKc/i;

    .line 5
    .line 6
    iput-object p2, p0, LKc/A;->b:LKc/j;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LIc/f;Ljava/lang/Object;Lcom/bumptech/glide/load/data/d;LIc/a;LIc/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LIc/f;",
            "Ljava/lang/Object;",
            "Lcom/bumptech/glide/load/data/d<",
            "*>;",
            "LIc/a;",
            "LIc/f;",
            ")V"
        }
    .end annotation

    .line 1
    move-object p4, p0

    .line 2
    iget-object p0, p4, LKc/A;->b:LKc/j;

    .line 3
    .line 4
    iget-object p4, p4, LKc/A;->f:LOc/r$a;

    .line 5
    .line 6
    iget-object p4, p4, LOc/r$a;->c:Lcom/bumptech/glide/load/data/d;

    .line 7
    .line 8
    invoke-interface {p4}, Lcom/bumptech/glide/load/data/d;->d()LIc/a;

    .line 9
    .line 10
    .line 11
    move-result-object p4

    .line 12
    move-object p5, p1

    .line 13
    invoke-virtual/range {p0 .. p5}, LKc/j;->a(LIc/f;Ljava/lang/Object;Lcom/bumptech/glide/load/data/d;LIc/a;LIc/f;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final b()Z
    .locals 5

    .line 1
    iget-object v0, p0, LKc/A;->e:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LKc/A;->e:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object v1, p0, LKc/A;->e:Ljava/lang/Object;

    .line 10
    .line 11
    :try_start_0
    invoke-virtual {p0, v0}, LKc/A;->c(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catch_0
    const-string v0, "SourceGenerator"

    .line 19
    .line 20
    const/4 v3, 0x3

    .line 21
    invoke-static {v0, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v0, p0, LKc/A;->d:LKc/e;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, LKc/A;->d:LKc/e;

    .line 29
    .line 30
    invoke-virtual {v0}, LKc/e;->b()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    :goto_0
    return v2

    .line 37
    :cond_1
    iput-object v1, p0, LKc/A;->d:LKc/e;

    .line 38
    .line 39
    iput-object v1, p0, LKc/A;->f:LOc/r$a;

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    :cond_2
    :goto_1
    if-nez v0, :cond_4

    .line 43
    .line 44
    iget v1, p0, LKc/A;->c:I

    .line 45
    .line 46
    iget-object v3, p0, LKc/A;->a:LKc/i;

    .line 47
    .line 48
    invoke-virtual {v3}, LKc/i;->b()Ljava/util/ArrayList;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-ge v1, v3, :cond_4

    .line 57
    .line 58
    iget-object v1, p0, LKc/A;->a:LKc/i;

    .line 59
    .line 60
    invoke-virtual {v1}, LKc/i;->b()Ljava/util/ArrayList;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    iget v3, p0, LKc/A;->c:I

    .line 65
    .line 66
    add-int/lit8 v4, v3, 0x1

    .line 67
    .line 68
    iput v4, p0, LKc/A;->c:I

    .line 69
    .line 70
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    check-cast v1, LOc/r$a;

    .line 75
    .line 76
    iput-object v1, p0, LKc/A;->f:LOc/r$a;

    .line 77
    .line 78
    iget-object v1, p0, LKc/A;->f:LOc/r$a;

    .line 79
    .line 80
    if-eqz v1, :cond_2

    .line 81
    .line 82
    iget-object v1, p0, LKc/A;->a:LKc/i;

    .line 83
    .line 84
    iget-object v1, v1, LKc/i;->p:LKc/l;

    .line 85
    .line 86
    iget-object v3, p0, LKc/A;->f:LOc/r$a;

    .line 87
    .line 88
    iget-object v3, v3, LOc/r$a;->c:Lcom/bumptech/glide/load/data/d;

    .line 89
    .line 90
    invoke-interface {v3}, Lcom/bumptech/glide/load/data/d;->d()LIc/a;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    invoke-virtual {v1, v3}, LKc/l;->c(LIc/a;)Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-nez v1, :cond_3

    .line 99
    .line 100
    iget-object v1, p0, LKc/A;->a:LKc/i;

    .line 101
    .line 102
    iget-object v3, p0, LKc/A;->f:LOc/r$a;

    .line 103
    .line 104
    iget-object v3, v3, LOc/r$a;->c:Lcom/bumptech/glide/load/data/d;

    .line 105
    .line 106
    invoke-interface {v3}, Lcom/bumptech/glide/load/data/d;->a()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    invoke-virtual {v1, v3}, LKc/i;->c(Ljava/lang/Class;)LKc/t;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    if-eqz v1, :cond_2

    .line 115
    .line 116
    :cond_3
    iget-object v0, p0, LKc/A;->f:LOc/r$a;

    .line 117
    .line 118
    iget-object v1, p0, LKc/A;->f:LOc/r$a;

    .line 119
    .line 120
    iget-object v1, v1, LOc/r$a;->c:Lcom/bumptech/glide/load/data/d;

    .line 121
    .line 122
    iget-object v3, p0, LKc/A;->a:LKc/i;

    .line 123
    .line 124
    iget-object v3, v3, LKc/i;->o:Lcom/bumptech/glide/g;

    .line 125
    .line 126
    new-instance v4, LKc/z;

    .line 127
    .line 128
    invoke-direct {v4, p0, v0}, LKc/z;-><init>(LKc/A;LOc/r$a;)V

    .line 129
    .line 130
    .line 131
    invoke-interface {v1, v3, v4}, Lcom/bumptech/glide/load/data/d;->e(Lcom/bumptech/glide/g;Lcom/bumptech/glide/load/data/d$a;)V

    .line 132
    .line 133
    .line 134
    move v0, v2

    .line 135
    goto :goto_1

    .line 136
    :cond_4
    return v0
.end method

.method public final c(Ljava/lang/Object;)Z
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "SourceGenerator"

    .line 2
    .line 3
    sget v1, Led/h;->a:I

    .line 4
    .line 5
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :try_start_0
    iget-object v2, p0, LKc/A;->a:LKc/i;

    .line 10
    .line 11
    iget-object v2, v2, LKc/i;->c:Lcom/bumptech/glide/e;

    .line 12
    .line 13
    invoke-virtual {v2}, Lcom/bumptech/glide/e;->a()Lcom/bumptech/glide/h;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2, p1}, Lcom/bumptech/glide/h;->g(Ljava/lang/Object;)Lcom/bumptech/glide/load/data/e;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {v2}, Lcom/bumptech/glide/load/data/e;->a()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    iget-object v4, p0, LKc/A;->a:LKc/i;

    .line 26
    .line 27
    invoke-virtual {v4, v3}, LKc/i;->d(Ljava/lang/Object;)LIc/d;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    new-instance v5, LKc/g;

    .line 32
    .line 33
    iget-object v6, p0, LKc/A;->a:LKc/i;

    .line 34
    .line 35
    iget-object v6, v6, LKc/i;->i:LIc/i;

    .line 36
    .line 37
    invoke-direct {v5, v4, v3, v6}, LKc/g;-><init>(LIc/d;Ljava/lang/Object;LIc/i;)V

    .line 38
    .line 39
    .line 40
    new-instance v3, LKc/f;

    .line 41
    .line 42
    iget-object v6, p0, LKc/A;->f:LOc/r$a;

    .line 43
    .line 44
    iget-object v6, v6, LOc/r$a;->a:LIc/f;

    .line 45
    .line 46
    iget-object v7, p0, LKc/A;->a:LKc/i;

    .line 47
    .line 48
    iget-object v8, v7, LKc/i;->n:LIc/f;

    .line 49
    .line 50
    invoke-direct {v3, v6, v8}, LKc/f;-><init>(LIc/f;LIc/f;)V

    .line 51
    .line 52
    .line 53
    iget-object v6, v7, LKc/i;->h:LKc/m$c;

    .line 54
    .line 55
    invoke-virtual {v6}, LKc/m$c;->a()LMc/a;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    invoke-interface {v6, v3, v5}, LMc/a;->c(LIc/f;LKc/g;)V

    .line 60
    .line 61
    .line 62
    const/4 v5, 0x2

    .line 63
    invoke-static {v0, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    if-eqz v5, :cond_0

    .line 68
    .line 69
    invoke-virtual {v3}, LKc/f;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :catchall_0
    move-exception v0

    .line 83
    move-object p1, v0

    .line 84
    goto :goto_1

    .line 85
    :cond_0
    :goto_0
    invoke-interface {v6, v3}, LMc/a;->b(LIc/f;)Ljava/io/File;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    const/4 v5, 0x1

    .line 90
    if-eqz v4, :cond_1

    .line 91
    .line 92
    iput-object v3, p0, LKc/A;->g:LKc/f;

    .line 93
    .line 94
    new-instance p1, LKc/e;

    .line 95
    .line 96
    iget-object v0, p0, LKc/A;->f:LOc/r$a;

    .line 97
    .line 98
    iget-object v0, v0, LOc/r$a;->a:LIc/f;

    .line 99
    .line 100
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    iget-object v2, p0, LKc/A;->a:LKc/i;

    .line 105
    .line 106
    invoke-direct {p1, v0, v2, p0}, LKc/e;-><init>(Ljava/util/List;LKc/i;LKc/h$a;)V

    .line 107
    .line 108
    .line 109
    iput-object p1, p0, LKc/A;->d:LKc/e;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 110
    .line 111
    iget-object p0, p0, LKc/A;->f:LOc/r$a;

    .line 112
    .line 113
    iget-object p0, p0, LOc/r$a;->c:Lcom/bumptech/glide/load/data/d;

    .line 114
    .line 115
    invoke-interface {p0}, Lcom/bumptech/glide/load/data/d;->b()V

    .line 116
    .line 117
    .line 118
    return v5

    .line 119
    :cond_1
    const/4 v3, 0x3

    .line 120
    :try_start_1
    invoke-static {v0, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_2

    .line 125
    .line 126
    iget-object v0, p0, LKc/A;->g:LKc/f;

    .line 127
    .line 128
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 132
    .line 133
    .line 134
    :cond_2
    :try_start_2
    iget-object v6, p0, LKc/A;->b:LKc/j;

    .line 135
    .line 136
    iget-object p1, p0, LKc/A;->f:LOc/r$a;

    .line 137
    .line 138
    iget-object v7, p1, LOc/r$a;->a:LIc/f;

    .line 139
    .line 140
    invoke-interface {v2}, Lcom/bumptech/glide/load/data/e;->a()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v8

    .line 144
    iget-object p1, p0, LKc/A;->f:LOc/r$a;

    .line 145
    .line 146
    iget-object v9, p1, LOc/r$a;->c:Lcom/bumptech/glide/load/data/d;

    .line 147
    .line 148
    iget-object p1, p0, LKc/A;->f:LOc/r$a;

    .line 149
    .line 150
    iget-object p1, p1, LOc/r$a;->c:Lcom/bumptech/glide/load/data/d;

    .line 151
    .line 152
    invoke-interface {p1}, Lcom/bumptech/glide/load/data/d;->d()LIc/a;

    .line 153
    .line 154
    .line 155
    move-result-object v10

    .line 156
    iget-object p1, p0, LKc/A;->f:LOc/r$a;

    .line 157
    .line 158
    iget-object v11, p1, LOc/r$a;->a:LIc/f;

    .line 159
    .line 160
    invoke-virtual/range {v6 .. v11}, LKc/j;->a(LIc/f;Ljava/lang/Object;Lcom/bumptech/glide/load/data/d;LIc/a;LIc/f;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 161
    .line 162
    .line 163
    return v1

    .line 164
    :catchall_1
    move-exception v0

    .line 165
    move-object p1, v0

    .line 166
    move v1, v5

    .line 167
    :goto_1
    if-nez v1, :cond_3

    .line 168
    .line 169
    iget-object p0, p0, LKc/A;->f:LOc/r$a;

    .line 170
    .line 171
    iget-object p0, p0, LOc/r$a;->c:Lcom/bumptech/glide/load/data/d;

    .line 172
    .line 173
    invoke-interface {p0}, Lcom/bumptech/glide/load/data/d;->b()V

    .line 174
    .line 175
    .line 176
    :cond_3
    throw p1
.end method

.method public final cancel()V
    .locals 0

    .line 1
    iget-object p0, p0, LKc/A;->f:LOc/r$a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, LOc/r$a;->c:Lcom/bumptech/glide/load/data/d;

    .line 6
    .line 7
    invoke-interface {p0}, Lcom/bumptech/glide/load/data/d;->cancel()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final g(LIc/f;Ljava/lang/Exception;Lcom/bumptech/glide/load/data/d;LIc/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LIc/f;",
            "Ljava/lang/Exception;",
            "Lcom/bumptech/glide/load/data/d<",
            "*>;",
            "LIc/a;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object p4, p0, LKc/A;->b:LKc/j;

    .line 2
    .line 3
    iget-object p0, p0, LKc/A;->f:LOc/r$a;

    .line 4
    .line 5
    iget-object p0, p0, LOc/r$a;->c:Lcom/bumptech/glide/load/data/d;

    .line 6
    .line 7
    invoke-interface {p0}, Lcom/bumptech/glide/load/data/d;->d()LIc/a;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p4, p1, p2, p3, p0}, LKc/j;->g(LIc/f;Ljava/lang/Exception;Lcom/bumptech/glide/load/data/d;LIc/a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
