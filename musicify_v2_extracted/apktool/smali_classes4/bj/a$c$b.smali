.class public final Lbj/a$c$b;
.super Lej/h$b;
.source "MusicApp"

# interfaces
.implements Lej/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lbj/a$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lej/h$b<",
        "Lbj/a$c;",
        "Lbj/a$c$b;",
        ">;",
        "Lej/q;"
    }
.end annotation


# instance fields
.field public b:I

.field public c:Lbj/a$a;

.field public d:Lbj/a$b;

.field public e:Lbj/a$b;

.field public f:Lbj/a$b;

.field public g:Lbj/a$b;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lej/h$b;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lbj/a$a;->g:Lbj/a$a;

    .line 5
    .line 6
    iput-object v0, p0, Lbj/a$c$b;->c:Lbj/a$a;

    .line 7
    .line 8
    sget-object v0, Lbj/a$b;->g:Lbj/a$b;

    .line 9
    .line 10
    iput-object v0, p0, Lbj/a$c$b;->d:Lbj/a$b;

    .line 11
    .line 12
    iput-object v0, p0, Lbj/a$c$b;->e:Lbj/a$b;

    .line 13
    .line 14
    iput-object v0, p0, Lbj/a$c$b;->f:Lbj/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lbj/a$c$b;->g:Lbj/a$b;

    .line 17
    .line 18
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
    invoke-virtual {p0, p1, p2}, Lbj/a$c$b;->h(Lej/d;Lej/f;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final build()Lej/p;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lbj/a$c$b;->f()Lbj/a$c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lbj/a$c;->isInitialized()Z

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
    new-instance v0, Lbj/a$c$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lbj/a$c$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lbj/a$c$b;->f()Lbj/a$c;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, Lbj/a$c$b;->g(Lbj/a$c;)V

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
    new-instance v0, Lbj/a$c$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lbj/a$c$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lbj/a$c$b;->f()Lbj/a$c;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, Lbj/a$c$b;->g(Lbj/a$c;)V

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
    invoke-virtual {p0, p1, p2}, Lbj/a$c$b;->h(Lej/d;Lej/f;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final bridge synthetic e(Lej/h;)Lej/h$b;
    .locals 0

    .line 1
    check-cast p1, Lbj/a$c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lbj/a$c$b;->g(Lbj/a$c;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final f()Lbj/a$c;
    .locals 5

    .line 1
    new-instance v0, Lbj/a$c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lbj/a$c;-><init>(Lbj/a$c$b;)V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lbj/a$c$b;->b:I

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
    iget-object v2, p0, Lbj/a$c$b;->c:Lbj/a$a;

    .line 16
    .line 17
    iput-object v2, v0, Lbj/a$c;->c:Lbj/a$a;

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
    iget-object v2, p0, Lbj/a$c$b;->d:Lbj/a$b;

    .line 27
    .line 28
    iput-object v2, v0, Lbj/a$c;->d:Lbj/a$b;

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
    iget-object v2, p0, Lbj/a$c$b;->e:Lbj/a$b;

    .line 38
    .line 39
    iput-object v2, v0, Lbj/a$c;->e:Lbj/a$b;

    .line 40
    .line 41
    and-int/lit8 v2, v1, 0x8

    .line 42
    .line 43
    const/16 v4, 0x8

    .line 44
    .line 45
    if-ne v2, v4, :cond_3

    .line 46
    .line 47
    or-int/lit8 v3, v3, 0x8

    .line 48
    .line 49
    :cond_3
    iget-object v2, p0, Lbj/a$c$b;->f:Lbj/a$b;

    .line 50
    .line 51
    iput-object v2, v0, Lbj/a$c;->f:Lbj/a$b;

    .line 52
    .line 53
    const/16 v2, 0x10

    .line 54
    .line 55
    and-int/2addr v1, v2

    .line 56
    if-ne v1, v2, :cond_4

    .line 57
    .line 58
    or-int/lit8 v3, v3, 0x10

    .line 59
    .line 60
    :cond_4
    iget-object p0, p0, Lbj/a$c$b;->g:Lbj/a$b;

    .line 61
    .line 62
    iput-object p0, v0, Lbj/a$c;->g:Lbj/a$b;

    .line 63
    .line 64
    iput v3, v0, Lbj/a$c;->b:I

    .line 65
    .line 66
    return-object v0
.end method

.method public final g(Lbj/a$c;)V
    .locals 4

    .line 1
    sget-object v0, Lbj/a$c;->k:Lbj/a$c;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p1, Lbj/a$c;->b:I

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    and-int/2addr v0, v1

    .line 10
    if-ne v0, v1, :cond_2

    .line 11
    .line 12
    iget-object v0, p1, Lbj/a$c;->c:Lbj/a$a;

    .line 13
    .line 14
    iget v2, p0, Lbj/a$c$b;->b:I

    .line 15
    .line 16
    and-int/2addr v2, v1

    .line 17
    if-ne v2, v1, :cond_1

    .line 18
    .line 19
    iget-object v2, p0, Lbj/a$c$b;->c:Lbj/a$a;

    .line 20
    .line 21
    sget-object v3, Lbj/a$a;->g:Lbj/a$a;

    .line 22
    .line 23
    if-eq v2, v3, :cond_1

    .line 24
    .line 25
    new-instance v3, Lbj/a$a$b;

    .line 26
    .line 27
    invoke-direct {v3}, Lej/h$b;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v3, v2}, Lbj/a$a$b;->g(Lbj/a$a;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3, v0}, Lbj/a$a$b;->g(Lbj/a$a;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3}, Lbj/a$a$b;->f()Lbj/a$a;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p0, Lbj/a$c$b;->c:Lbj/a$a;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    iput-object v0, p0, Lbj/a$c$b;->c:Lbj/a$a;

    .line 44
    .line 45
    :goto_0
    iget v0, p0, Lbj/a$c$b;->b:I

    .line 46
    .line 47
    or-int/2addr v0, v1

    .line 48
    iput v0, p0, Lbj/a$c$b;->b:I

    .line 49
    .line 50
    :cond_2
    iget v0, p1, Lbj/a$c;->b:I

    .line 51
    .line 52
    const/4 v1, 0x2

    .line 53
    and-int/2addr v0, v1

    .line 54
    if-ne v0, v1, :cond_4

    .line 55
    .line 56
    iget-object v0, p1, Lbj/a$c;->d:Lbj/a$b;

    .line 57
    .line 58
    iget v2, p0, Lbj/a$c$b;->b:I

    .line 59
    .line 60
    and-int/2addr v2, v1

    .line 61
    if-ne v2, v1, :cond_3

    .line 62
    .line 63
    iget-object v2, p0, Lbj/a$c$b;->d:Lbj/a$b;

    .line 64
    .line 65
    sget-object v3, Lbj/a$b;->g:Lbj/a$b;

    .line 66
    .line 67
    if-eq v2, v3, :cond_3

    .line 68
    .line 69
    invoke-static {v2}, Lbj/a$b;->d(Lbj/a$b;)Lbj/a$b$b;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v2, v0}, Lbj/a$b$b;->g(Lbj/a$b;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2}, Lbj/a$b$b;->f()Lbj/a$b;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    iput-object v0, p0, Lbj/a$c$b;->d:Lbj/a$b;

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_3
    iput-object v0, p0, Lbj/a$c$b;->d:Lbj/a$b;

    .line 84
    .line 85
    :goto_1
    iget v0, p0, Lbj/a$c$b;->b:I

    .line 86
    .line 87
    or-int/2addr v0, v1

    .line 88
    iput v0, p0, Lbj/a$c$b;->b:I

    .line 89
    .line 90
    :cond_4
    iget v0, p1, Lbj/a$c;->b:I

    .line 91
    .line 92
    const/4 v1, 0x4

    .line 93
    and-int/2addr v0, v1

    .line 94
    if-ne v0, v1, :cond_6

    .line 95
    .line 96
    iget-object v0, p1, Lbj/a$c;->e:Lbj/a$b;

    .line 97
    .line 98
    iget v2, p0, Lbj/a$c$b;->b:I

    .line 99
    .line 100
    and-int/2addr v2, v1

    .line 101
    if-ne v2, v1, :cond_5

    .line 102
    .line 103
    iget-object v2, p0, Lbj/a$c$b;->e:Lbj/a$b;

    .line 104
    .line 105
    sget-object v3, Lbj/a$b;->g:Lbj/a$b;

    .line 106
    .line 107
    if-eq v2, v3, :cond_5

    .line 108
    .line 109
    invoke-static {v2}, Lbj/a$b;->d(Lbj/a$b;)Lbj/a$b$b;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-virtual {v2, v0}, Lbj/a$b$b;->g(Lbj/a$b;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v2}, Lbj/a$b$b;->f()Lbj/a$b;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    iput-object v0, p0, Lbj/a$c$b;->e:Lbj/a$b;

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_5
    iput-object v0, p0, Lbj/a$c$b;->e:Lbj/a$b;

    .line 124
    .line 125
    :goto_2
    iget v0, p0, Lbj/a$c$b;->b:I

    .line 126
    .line 127
    or-int/2addr v0, v1

    .line 128
    iput v0, p0, Lbj/a$c$b;->b:I

    .line 129
    .line 130
    :cond_6
    iget v0, p1, Lbj/a$c;->b:I

    .line 131
    .line 132
    const/16 v1, 0x8

    .line 133
    .line 134
    and-int/2addr v0, v1

    .line 135
    if-ne v0, v1, :cond_8

    .line 136
    .line 137
    iget-object v0, p1, Lbj/a$c;->f:Lbj/a$b;

    .line 138
    .line 139
    iget v2, p0, Lbj/a$c$b;->b:I

    .line 140
    .line 141
    and-int/2addr v2, v1

    .line 142
    if-ne v2, v1, :cond_7

    .line 143
    .line 144
    iget-object v2, p0, Lbj/a$c$b;->f:Lbj/a$b;

    .line 145
    .line 146
    sget-object v3, Lbj/a$b;->g:Lbj/a$b;

    .line 147
    .line 148
    if-eq v2, v3, :cond_7

    .line 149
    .line 150
    invoke-static {v2}, Lbj/a$b;->d(Lbj/a$b;)Lbj/a$b$b;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    invoke-virtual {v2, v0}, Lbj/a$b$b;->g(Lbj/a$b;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v2}, Lbj/a$b$b;->f()Lbj/a$b;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    iput-object v0, p0, Lbj/a$c$b;->f:Lbj/a$b;

    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_7
    iput-object v0, p0, Lbj/a$c$b;->f:Lbj/a$b;

    .line 165
    .line 166
    :goto_3
    iget v0, p0, Lbj/a$c$b;->b:I

    .line 167
    .line 168
    or-int/2addr v0, v1

    .line 169
    iput v0, p0, Lbj/a$c$b;->b:I

    .line 170
    .line 171
    :cond_8
    iget v0, p1, Lbj/a$c;->b:I

    .line 172
    .line 173
    const/16 v1, 0x10

    .line 174
    .line 175
    and-int/2addr v0, v1

    .line 176
    if-ne v0, v1, :cond_a

    .line 177
    .line 178
    iget-object v0, p1, Lbj/a$c;->g:Lbj/a$b;

    .line 179
    .line 180
    iget v2, p0, Lbj/a$c$b;->b:I

    .line 181
    .line 182
    and-int/2addr v2, v1

    .line 183
    if-ne v2, v1, :cond_9

    .line 184
    .line 185
    iget-object v2, p0, Lbj/a$c$b;->g:Lbj/a$b;

    .line 186
    .line 187
    sget-object v3, Lbj/a$b;->g:Lbj/a$b;

    .line 188
    .line 189
    if-eq v2, v3, :cond_9

    .line 190
    .line 191
    invoke-static {v2}, Lbj/a$b;->d(Lbj/a$b;)Lbj/a$b$b;

    .line 192
    .line 193
    .line 194
    move-result-object v2

    .line 195
    invoke-virtual {v2, v0}, Lbj/a$b$b;->g(Lbj/a$b;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v2}, Lbj/a$b$b;->f()Lbj/a$b;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    iput-object v0, p0, Lbj/a$c$b;->g:Lbj/a$b;

    .line 203
    .line 204
    goto :goto_4

    .line 205
    :cond_9
    iput-object v0, p0, Lbj/a$c$b;->g:Lbj/a$b;

    .line 206
    .line 207
    :goto_4
    iget v0, p0, Lbj/a$c$b;->b:I

    .line 208
    .line 209
    or-int/2addr v0, v1

    .line 210
    iput v0, p0, Lbj/a$c$b;->b:I

    .line 211
    .line 212
    :cond_a
    iget-object v0, p0, Lej/h$b;->a:Lej/c;

    .line 213
    .line 214
    iget-object p1, p1, Lbj/a$c;->a:Lej/c;

    .line 215
    .line 216
    invoke-virtual {v0, p1}, Lej/c;->e(Lej/c;)Lej/c;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    iput-object p1, p0, Lej/h$b;->a:Lej/c;

    .line 221
    .line 222
    return-void
.end method

.method public final h(Lej/d;Lej/f;)V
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
    sget-object v1, Lbj/a$c;->l:Lbj/a$c$a;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    new-instance v1, Lbj/a$c;

    .line 8
    .line 9
    invoke-direct {v1, p1, p2}, Lbj/a$c;-><init>(Lej/d;Lej/f;)V
    :try_end_0
    .catch Lej/j; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v1}, Lbj/a$c$b;->g(Lbj/a$c;)V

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
    check-cast p2, Lbj/a$c;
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
    invoke-virtual {p0, v0}, Lbj/a$c$b;->g(Lbj/a$c;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    throw p1
.end method
