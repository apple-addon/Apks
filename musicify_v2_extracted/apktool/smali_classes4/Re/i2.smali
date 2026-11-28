.class public final LRe/i2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:LRe/I1;


# direct methods
.method public constructor <init>(LRe/I1;J)V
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
    iput-wide p2, p0, LRe/i2;->a:J

    .line 5
    .line 6
    iput-object p1, p0, LRe/i2;->b:LRe/I1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget-object v0, p0, LRe/i2;->b:LRe/I1;

    .line 2
    .line 3
    invoke-virtual {v0}, LRe/O;->g()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, LRe/j0;->n()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "Resetting analytics data (FE)"

    .line 14
    .line 15
    iget-object v1, v1, LRe/m0;->y:LRe/o0;

    .line 16
    .line 17
    invoke-virtual {v1, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, LRe/O;->l()LRe/B3;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, LRe/O;->g()V

    .line 25
    .line 26
    .line 27
    iget-object v1, v1, LRe/B3;->f:LRe/H3;

    .line 28
    .line 29
    iget-object v2, v1, LRe/H3;->c:LRe/G3;

    .line 30
    .line 31
    invoke-virtual {v2}, LRe/v;->a()V

    .line 32
    .line 33
    .line 34
    iget-object v2, v1, LRe/H3;->d:LRe/B3;

    .line 35
    .line 36
    iget-object v3, v2, LRe/u1;->a:LRe/R0;

    .line 37
    .line 38
    iget-object v3, v3, LRe/R0;->g:LRe/j;

    .line 39
    .line 40
    sget-object v4, LRe/I;->b1:LRe/S;

    .line 41
    .line 42
    const/4 v5, 0x0

    .line 43
    invoke-virtual {v3, v5, v4}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    const-wide/16 v6, 0x0

    .line 48
    .line 49
    if-eqz v3, :cond_0

    .line 50
    .line 51
    iget-object v2, v2, LRe/u1;->a:LRe/R0;

    .line 52
    .line 53
    iget-object v2, v2, LRe/R0;->H:Lse/a;

    .line 54
    .line 55
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 59
    .line 60
    .line 61
    move-result-wide v2

    .line 62
    iput-wide v2, v1, LRe/H3;->a:J

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    iput-wide v6, v1, LRe/H3;->a:J

    .line 66
    .line 67
    :goto_0
    iget-wide v2, v1, LRe/H3;->a:J

    .line 68
    .line 69
    iput-wide v2, v1, LRe/H3;->b:J

    .line 70
    .line 71
    iget-object v1, v0, LRe/u1;->a:LRe/R0;

    .line 72
    .line 73
    invoke-virtual {v1}, LRe/R0;->o()LRe/b0;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v2}, LRe/b0;->r()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1}, LRe/R0;->i()Z

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    invoke-virtual {v0}, LRe/u1;->d()LRe/x0;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    iget-object v4, v3, LRe/x0;->g:LRe/y0;

    .line 89
    .line 90
    iget-wide v8, p0, LRe/i2;->a:J

    .line 91
    .line 92
    invoke-virtual {v4, v8, v9}, LRe/y0;->b(J)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v3}, LRe/u1;->d()LRe/x0;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    iget-object p0, p0, LRe/x0;->Y:LRe/A0;

    .line 100
    .line 101
    invoke-virtual {p0}, LRe/A0;->a()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 106
    .line 107
    .line 108
    move-result p0

    .line 109
    if-nez p0, :cond_1

    .line 110
    .line 111
    iget-object p0, v3, LRe/x0;->Y:LRe/A0;

    .line 112
    .line 113
    invoke-virtual {p0, v5}, LRe/A0;->b(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    :cond_1
    iget-object p0, v3, LRe/x0;->Q:LRe/y0;

    .line 117
    .line 118
    invoke-virtual {p0, v6, v7}, LRe/y0;->b(J)V

    .line 119
    .line 120
    .line 121
    iget-object p0, v3, LRe/x0;->T:LRe/y0;

    .line 122
    .line 123
    invoke-virtual {p0, v6, v7}, LRe/y0;->b(J)V

    .line 124
    .line 125
    .line 126
    iget-object p0, v3, LRe/u1;->a:LRe/R0;

    .line 127
    .line 128
    iget-object p0, p0, LRe/R0;->g:LRe/j;

    .line 129
    .line 130
    const-string v4, "firebase_analytics_collection_deactivated"

    .line 131
    .line 132
    invoke-virtual {p0, v4}, LRe/j;->q(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    if-eqz p0, :cond_2

    .line 137
    .line 138
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 139
    .line 140
    .line 141
    move-result p0

    .line 142
    if-eqz p0, :cond_2

    .line 143
    .line 144
    goto :goto_1

    .line 145
    :cond_2
    xor-int/lit8 p0, v2, 0x1

    .line 146
    .line 147
    invoke-virtual {v3, p0}, LRe/x0;->o(Z)V

    .line 148
    .line 149
    .line 150
    :goto_1
    iget-object p0, v3, LRe/x0;->Z:LRe/A0;

    .line 151
    .line 152
    invoke-virtual {p0, v5}, LRe/A0;->b(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    iget-object p0, v3, LRe/x0;->a0:LRe/y0;

    .line 156
    .line 157
    invoke-virtual {p0, v6, v7}, LRe/y0;->b(J)V

    .line 158
    .line 159
    .line 160
    iget-object p0, v3, LRe/x0;->b0:LRe/z0;

    .line 161
    .line 162
    invoke-virtual {p0, v5}, LRe/z0;->b(Landroid/os/Bundle;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v1}, LRe/R0;->s()LRe/K2;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    invoke-virtual {p0}, LRe/O;->g()V

    .line 170
    .line 171
    .line 172
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 173
    .line 174
    .line 175
    const/4 v3, 0x0

    .line 176
    invoke-virtual {p0, v3}, LRe/K2;->B(Z)LRe/k4;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    iget-object v4, p0, LRe/u1;->a:LRe/R0;

    .line 181
    .line 182
    invoke-virtual {v4}, LRe/R0;->p()LRe/e0;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    invoke-virtual {v4}, LRe/e0;->r()V

    .line 187
    .line 188
    .line 189
    new-instance v4, LRe/Z2;

    .line 190
    .line 191
    invoke-direct {v4, p0, v3}, LRe/Z2;-><init>(LRe/K2;LRe/k4;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {p0, v4}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v0}, LRe/O;->l()LRe/B3;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    iget-object p0, p0, LRe/B3;->e:LRe/J3;

    .line 202
    .line 203
    invoke-virtual {p0}, LRe/J3;->a()V

    .line 204
    .line 205
    .line 206
    xor-int/lit8 p0, v2, 0x1

    .line 207
    .line 208
    iput-boolean p0, v0, LRe/I1;->U:Z

    .line 209
    .line 210
    invoke-virtual {v1}, LRe/R0;->s()LRe/K2;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 215
    .line 216
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 217
    .line 218
    .line 219
    invoke-virtual {p0, v0}, LRe/K2;->s(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 220
    .line 221
    .line 222
    return-void
.end method
