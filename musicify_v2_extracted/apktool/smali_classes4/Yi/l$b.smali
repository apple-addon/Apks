.class public final LYi/l$b;
.super Lej/h$c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LYi/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lej/h$c<",
        "LYi/l;",
        "LYi/l$b;",
        ">;"
    }
.end annotation


# instance fields
.field public d:I

.field public e:LYi/o;

.field public f:LYi/n;

.field public g:LYi/k;

.field public h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LYi/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lej/h$c;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LYi/o;->e:LYi/o;

    .line 5
    .line 6
    iput-object v0, p0, LYi/l$b;->e:LYi/o;

    .line 7
    .line 8
    sget-object v0, LYi/n;->e:LYi/n;

    .line 9
    .line 10
    iput-object v0, p0, LYi/l$b;->f:LYi/n;

    .line 11
    .line 12
    sget-object v0, LYi/k;->l:LYi/k;

    .line 13
    .line 14
    iput-object v0, p0, LYi/l$b;->g:LYi/k;

    .line 15
    .line 16
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 17
    .line 18
    iput-object v0, p0, LYi/l$b;->h:Ljava/util/List;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final bridge synthetic b(Lej/d;Lej/f;)Lej/a$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LYi/l$b;->i(Lej/d;Lej/f;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final build()Lej/p;
    .locals 1

    .line 1
    invoke-virtual {p0}, LYi/l$b;->g()LYi/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LYi/l;->isInitialized()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p0, Lej/v;

    .line 13
    .line 14
    invoke-direct {p0}, Lej/v;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p0
.end method

.method public final c()Lej/h$b;
    .locals 1

    .line 1
    new-instance v0, LYi/l$b;

    .line 2
    .line 3
    invoke-direct {v0}, LYi/l$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LYi/l$b;->g()LYi/l;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, LYi/l$b;->h(LYi/l;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    new-instance v0, LYi/l$b;

    .line 2
    .line 3
    invoke-direct {v0}, LYi/l$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LYi/l$b;->g()LYi/l;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, LYi/l$b;->h(LYi/l;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final bridge synthetic d0(Lej/d;Lej/f;)Lej/p$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LYi/l$b;->i(Lej/d;Lej/f;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final bridge synthetic e(Lej/h;)Lej/h$b;
    .locals 0

    .line 1
    check-cast p1, LYi/l;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LYi/l$b;->h(LYi/l;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final g()LYi/l;
    .locals 5

    .line 1
    new-instance v0, LYi/l;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LYi/l;-><init>(LYi/l$b;)V

    .line 4
    .line 5
    .line 6
    iget v1, p0, LYi/l$b;->d:I

    .line 7
    .line 8
    and-int/lit8 v2, v1, 0x1

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    if-ne v2, v3, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v3, 0x0

    .line 15
    :goto_0
    iget-object v2, p0, LYi/l$b;->e:LYi/o;

    .line 16
    .line 17
    iput-object v2, v0, LYi/l;->d:LYi/o;

    .line 18
    .line 19
    and-int/lit8 v2, v1, 0x2

    .line 20
    .line 21
    const/4 v4, 0x2

    .line 22
    if-ne v2, v4, :cond_1

    .line 23
    .line 24
    or-int/lit8 v3, v3, 0x2

    .line 25
    .line 26
    :cond_1
    iget-object v2, p0, LYi/l$b;->f:LYi/n;

    .line 27
    .line 28
    iput-object v2, v0, LYi/l;->e:LYi/n;

    .line 29
    .line 30
    and-int/lit8 v2, v1, 0x4

    .line 31
    .line 32
    const/4 v4, 0x4

    .line 33
    if-ne v2, v4, :cond_2

    .line 34
    .line 35
    or-int/lit8 v3, v3, 0x4

    .line 36
    .line 37
    :cond_2
    iget-object v2, p0, LYi/l$b;->g:LYi/k;

    .line 38
    .line 39
    iput-object v2, v0, LYi/l;->f:LYi/k;

    .line 40
    .line 41
    const/16 v2, 0x8

    .line 42
    .line 43
    and-int/2addr v1, v2

    .line 44
    if-ne v1, v2, :cond_3

    .line 45
    .line 46
    iget-object v1, p0, LYi/l$b;->h:Ljava/util/List;

    .line 47
    .line 48
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    iput-object v1, p0, LYi/l$b;->h:Ljava/util/List;

    .line 53
    .line 54
    iget v1, p0, LYi/l$b;->d:I

    .line 55
    .line 56
    and-int/lit8 v1, v1, -0x9

    .line 57
    .line 58
    iput v1, p0, LYi/l$b;->d:I

    .line 59
    .line 60
    :cond_3
    iget-object p0, p0, LYi/l$b;->h:Ljava/util/List;

    .line 61
    .line 62
    iput-object p0, v0, LYi/l;->g:Ljava/util/List;

    .line 63
    .line 64
    iput v3, v0, LYi/l;->c:I

    .line 65
    .line 66
    return-object v0
.end method

.method public final h(LYi/l;)V
    .locals 4

    .line 1
    sget-object v0, LYi/l;->k:LYi/l;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p1, LYi/l;->c:I

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    and-int/2addr v0, v1

    .line 10
    if-ne v0, v1, :cond_2

    .line 11
    .line 12
    iget-object v0, p1, LYi/l;->d:LYi/o;

    .line 13
    .line 14
    iget v2, p0, LYi/l$b;->d:I

    .line 15
    .line 16
    and-int/2addr v2, v1

    .line 17
    if-ne v2, v1, :cond_1

    .line 18
    .line 19
    iget-object v2, p0, LYi/l$b;->e:LYi/o;

    .line 20
    .line 21
    sget-object v3, LYi/o;->e:LYi/o;

    .line 22
    .line 23
    if-eq v2, v3, :cond_1

    .line 24
    .line 25
    new-instance v3, LYi/o$b;

    .line 26
    .line 27
    invoke-direct {v3}, LYi/o$b;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v3, v2}, LYi/o$b;->g(LYi/o;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3, v0}, LYi/o$b;->g(LYi/o;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3}, LYi/o$b;->f()LYi/o;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p0, LYi/l$b;->e:LYi/o;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    iput-object v0, p0, LYi/l$b;->e:LYi/o;

    .line 44
    .line 45
    :goto_0
    iget v0, p0, LYi/l$b;->d:I

    .line 46
    .line 47
    or-int/2addr v0, v1

    .line 48
    iput v0, p0, LYi/l$b;->d:I

    .line 49
    .line 50
    :cond_2
    iget v0, p1, LYi/l;->c:I

    .line 51
    .line 52
    const/4 v1, 0x2

    .line 53
    and-int/2addr v0, v1

    .line 54
    if-ne v0, v1, :cond_4

    .line 55
    .line 56
    iget-object v0, p1, LYi/l;->e:LYi/n;

    .line 57
    .line 58
    iget v2, p0, LYi/l$b;->d:I

    .line 59
    .line 60
    and-int/2addr v2, v1

    .line 61
    if-ne v2, v1, :cond_3

    .line 62
    .line 63
    iget-object v2, p0, LYi/l$b;->f:LYi/n;

    .line 64
    .line 65
    sget-object v3, LYi/n;->e:LYi/n;

    .line 66
    .line 67
    if-eq v2, v3, :cond_3

    .line 68
    .line 69
    new-instance v3, LYi/n$b;

    .line 70
    .line 71
    invoke-direct {v3}, LYi/n$b;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3, v2}, LYi/n$b;->g(LYi/n;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3, v0}, LYi/n$b;->g(LYi/n;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3}, LYi/n$b;->f()LYi/n;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    iput-object v0, p0, LYi/l$b;->f:LYi/n;

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_3
    iput-object v0, p0, LYi/l$b;->f:LYi/n;

    .line 88
    .line 89
    :goto_1
    iget v0, p0, LYi/l$b;->d:I

    .line 90
    .line 91
    or-int/2addr v0, v1

    .line 92
    iput v0, p0, LYi/l$b;->d:I

    .line 93
    .line 94
    :cond_4
    iget v0, p1, LYi/l;->c:I

    .line 95
    .line 96
    const/4 v1, 0x4

    .line 97
    and-int/2addr v0, v1

    .line 98
    if-ne v0, v1, :cond_6

    .line 99
    .line 100
    iget-object v0, p1, LYi/l;->f:LYi/k;

    .line 101
    .line 102
    iget v2, p0, LYi/l$b;->d:I

    .line 103
    .line 104
    and-int/2addr v2, v1

    .line 105
    if-ne v2, v1, :cond_5

    .line 106
    .line 107
    iget-object v2, p0, LYi/l$b;->g:LYi/k;

    .line 108
    .line 109
    sget-object v3, LYi/k;->l:LYi/k;

    .line 110
    .line 111
    if-eq v2, v3, :cond_5

    .line 112
    .line 113
    new-instance v3, LYi/k$b;

    .line 114
    .line 115
    invoke-direct {v3}, LYi/k$b;-><init>()V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v3, v2}, LYi/k$b;->h(LYi/k;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v3, v0}, LYi/k$b;->h(LYi/k;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v3}, LYi/k$b;->g()LYi/k;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    iput-object v0, p0, LYi/l$b;->g:LYi/k;

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_5
    iput-object v0, p0, LYi/l$b;->g:LYi/k;

    .line 132
    .line 133
    :goto_2
    iget v0, p0, LYi/l$b;->d:I

    .line 134
    .line 135
    or-int/2addr v0, v1

    .line 136
    iput v0, p0, LYi/l$b;->d:I

    .line 137
    .line 138
    :cond_6
    iget-object v0, p1, LYi/l;->g:Ljava/util/List;

    .line 139
    .line 140
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    if-nez v0, :cond_9

    .line 145
    .line 146
    iget-object v0, p0, LYi/l$b;->h:Ljava/util/List;

    .line 147
    .line 148
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    if-eqz v0, :cond_7

    .line 153
    .line 154
    iget-object v0, p1, LYi/l;->g:Ljava/util/List;

    .line 155
    .line 156
    iput-object v0, p0, LYi/l$b;->h:Ljava/util/List;

    .line 157
    .line 158
    iget v0, p0, LYi/l$b;->d:I

    .line 159
    .line 160
    and-int/lit8 v0, v0, -0x9

    .line 161
    .line 162
    iput v0, p0, LYi/l$b;->d:I

    .line 163
    .line 164
    goto :goto_3

    .line 165
    :cond_7
    iget v0, p0, LYi/l$b;->d:I

    .line 166
    .line 167
    const/16 v1, 0x8

    .line 168
    .line 169
    and-int/2addr v0, v1

    .line 170
    if-eq v0, v1, :cond_8

    .line 171
    .line 172
    new-instance v0, Ljava/util/ArrayList;

    .line 173
    .line 174
    iget-object v2, p0, LYi/l$b;->h:Ljava/util/List;

    .line 175
    .line 176
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 177
    .line 178
    .line 179
    iput-object v0, p0, LYi/l$b;->h:Ljava/util/List;

    .line 180
    .line 181
    iget v0, p0, LYi/l$b;->d:I

    .line 182
    .line 183
    or-int/2addr v0, v1

    .line 184
    iput v0, p0, LYi/l$b;->d:I

    .line 185
    .line 186
    :cond_8
    iget-object v0, p0, LYi/l$b;->h:Ljava/util/List;

    .line 187
    .line 188
    iget-object v1, p1, LYi/l;->g:Ljava/util/List;

    .line 189
    .line 190
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 191
    .line 192
    .line 193
    :cond_9
    :goto_3
    invoke-virtual {p0, p1}, Lej/h$c;->f(Lej/h$d;)V

    .line 194
    .line 195
    .line 196
    iget-object v0, p0, Lej/h$b;->a:Lej/c;

    .line 197
    .line 198
    iget-object p1, p1, LYi/l;->b:Lej/c;

    .line 199
    .line 200
    invoke-virtual {v0, p1}, Lej/c;->e(Lej/c;)Lej/c;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    iput-object p1, p0, Lej/h$b;->a:Lej/c;

    .line 205
    .line 206
    return-void
.end method

.method public final i(Lej/d;Lej/f;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, LYi/l;->l:LYi/l$a;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    new-instance v1, LYi/l;

    .line 8
    .line 9
    invoke-direct {v1, p1, p2}, LYi/l;-><init>(Lej/d;Lej/f;)V
    :try_end_0
    .catch Lej/j; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v1}, LYi/l$b;->h(LYi/l;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception p1

    .line 19
    :try_start_1
    iget-object p2, p1, Lej/j;->a:Lej/p;

    .line 20
    .line 21
    check-cast p2, LYi/l;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 24
    :catchall_1
    move-exception p1

    .line 25
    move-object v0, p2

    .line 26
    :goto_0
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0, v0}, LYi/l$b;->h(LYi/l;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    throw p1
.end method
