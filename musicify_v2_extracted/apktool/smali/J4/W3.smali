.class public final synthetic LJ4/W3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/i4;

.field public final synthetic b:LJ4/q2$e;

.field public final synthetic c:LJ4/r4;

.field public final synthetic d:LJ4/G2;

.field public final synthetic e:I

.field public final synthetic f:LJ4/q;


# direct methods
.method public synthetic constructor <init>(LJ4/i4;LJ4/q2$e;LJ4/r4;LJ4/G2;ILJ4/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/W3;->a:LJ4/i4;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/W3;->b:LJ4/q2$e;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/W3;->c:LJ4/r4;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/W3;->d:LJ4/G2;

    .line 11
    .line 12
    iput p5, p0, LJ4/W3;->e:I

    .line 13
    .line 14
    iput-object p6, p0, LJ4/W3;->f:LJ4/q;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget-object v0, p0, LJ4/W3;->c:LJ4/r4;

    .line 2
    .line 3
    iget-object v1, v0, LJ4/r4;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, LJ4/W3;->d:LJ4/G2;

    .line 6
    .line 7
    iget v5, p0, LJ4/W3;->e:I

    .line 8
    .line 9
    iget-object v3, p0, LJ4/W3;->a:LJ4/i4;

    .line 10
    .line 11
    iget-object v4, v3, LJ4/i4;->h:LJ4/k;

    .line 12
    .line 13
    iget-object v6, p0, LJ4/W3;->b:LJ4/q2$e;

    .line 14
    .line 15
    invoke-virtual {v4, v6}, LJ4/k;->k(LJ4/q2$e;)Z

    .line 16
    .line 17
    .line 18
    move-result v7

    .line 19
    if-nez v7, :cond_0

    .line 20
    .line 21
    goto/16 :goto_2

    .line 22
    .line 23
    :cond_0
    :try_start_0
    invoke-static {v0}, LJ4/f;->d(LJ4/r4;)LJ4/f;

    .line 24
    .line 25
    .line 26
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    invoke-virtual {v0}, LJ4/f;->b()Z

    .line 28
    .line 29
    .line 30
    move-result v7

    .line 31
    if-nez v7, :cond_1

    .line 32
    .line 33
    new-instance p0, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    const-string v0, "Can\'t execute predefined custom command: "

    .line 36
    .line 37
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    new-instance p0, LJ4/v4;

    .line 51
    .line 52
    const/4 v0, -0x6

    .line 53
    invoke-direct {p0, v0}, LJ4/v4;-><init>(I)V

    .line 54
    .line 55
    .line 56
    invoke-static {v2, v6, v5, p0}, LJ4/i4;->Q3(LJ4/G2;LJ4/q2$e;ILJ4/v4;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_1
    const/4 v1, 0x0

    .line 61
    const/4 v7, 0x1

    .line 62
    iget-object v8, v0, LJ4/f;->a:LJ4/r4;

    .line 63
    .line 64
    if-eqz v8, :cond_3

    .line 65
    .line 66
    iget v2, v8, LJ4/r4;->a:I

    .line 67
    .line 68
    const v4, 0x9c4a

    .line 69
    .line 70
    .line 71
    if-ne v2, v4, :cond_2

    .line 72
    .line 73
    move v1, v7

    .line 74
    :cond_2
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 75
    .line 76
    .line 77
    new-instance v1, LJ3/n;

    .line 78
    .line 79
    const/4 v2, 0x4

    .line 80
    invoke-direct {v1, v0, v2}, LJ3/n;-><init>(Ljava/lang/Object;I)V

    .line 81
    .line 82
    .line 83
    new-instance v8, LFd/b;

    .line 84
    .line 85
    const/4 v0, 0x4

    .line 86
    invoke-direct {v8, v1, v0}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 87
    .line 88
    .line 89
    const v7, 0x9c4a

    .line 90
    .line 91
    .line 92
    iget-object v4, p0, LJ4/W3;->f:LJ4/q;

    .line 93
    .line 94
    const/4 v6, 0x0

    .line 95
    invoke-virtual/range {v3 .. v8}, LJ4/i4;->A(LJ4/q;ILJ4/r4;ILJ4/i4$f;)V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_3
    iget-object p0, v2, LJ4/G2;->t:LJ4/n4;

    .line 100
    .line 101
    iget-object v2, v0, LJ4/f;->j:Ljava/lang/Object;

    .line 102
    .line 103
    iget v8, v0, LJ4/f;->b:I

    .line 104
    .line 105
    if-eq v8, v7, :cond_4

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_4
    if-nez v2, :cond_5

    .line 109
    .line 110
    invoke-virtual {p0}, LJ4/n4;->getPlayWhenReady()Z

    .line 111
    .line 112
    .line 113
    move-result p0

    .line 114
    if-nez p0, :cond_6

    .line 115
    .line 116
    move v1, v7

    .line 117
    goto :goto_0

    .line 118
    :cond_5
    move-object p0, v2

    .line 119
    check-cast p0, Ljava/lang/Boolean;

    .line 120
    .line 121
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    :cond_6
    :goto_0
    if-eqz v1, :cond_7

    .line 126
    .line 127
    invoke-virtual {v3, v6, v5}, LJ4/i4;->N3(LJ4/q2$e;I)V

    .line 128
    .line 129
    .line 130
    goto :goto_1

    .line 131
    :cond_7
    const/16 p0, 0x1f

    .line 132
    .line 133
    if-ne v8, p0, :cond_8

    .line 134
    .line 135
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 136
    .line 137
    .line 138
    check-cast v2, Lz3/w;

    .line 139
    .line 140
    new-instance v0, LJ4/r3;

    .line 141
    .line 142
    invoke-direct {v0, v2, v7}, LJ4/r3;-><init>(Lz3/w;Z)V

    .line 143
    .line 144
    .line 145
    new-instance v1, LJ3/r;

    .line 146
    .line 147
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 148
    .line 149
    .line 150
    new-instance v2, LJ4/x2;

    .line 151
    .line 152
    invoke-direct {v2, v0, v1}, LJ4/x2;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    new-instance v0, LFd/b;

    .line 156
    .line 157
    const/4 v1, 0x4

    .line 158
    invoke-direct {v0, v2, v1}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v3, v6, v5, p0, v0}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 162
    .line 163
    .line 164
    goto :goto_1

    .line 165
    :cond_8
    new-instance p0, LG8/g;

    .line 166
    .line 167
    const/4 v1, 0x3

    .line 168
    invoke-direct {p0, v0, v1}, LG8/g;-><init>(Ljava/lang/Object;I)V

    .line 169
    .line 170
    .line 171
    invoke-static {p0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    invoke-virtual {v3, v6, v5, v8, p0}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 176
    .line 177
    .line 178
    :goto_1
    invoke-virtual {v4, v6}, LJ4/k;->d(LJ4/q2$e;)V

    .line 179
    .line 180
    .line 181
    return-void

    .line 182
    :catch_0
    move-exception v0

    .line 183
    move-object p0, v0

    .line 184
    new-instance v0, Ljava/lang/StringBuilder;

    .line 185
    .line 186
    const-string v3, "Failed to convert predefined custom command: "

    .line 187
    .line 188
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-static {v0, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 199
    .line 200
    .line 201
    new-instance p0, LJ4/v4;

    .line 202
    .line 203
    const/4 v0, -0x3

    .line 204
    invoke-direct {p0, v0}, LJ4/v4;-><init>(I)V

    .line 205
    .line 206
    .line 207
    invoke-static {v2, v6, v5, p0}, LJ4/i4;->Q3(LJ4/G2;LJ4/q2$e;ILJ4/v4;)V

    .line 208
    .line 209
    .line 210
    :goto_2
    return-void
.end method
