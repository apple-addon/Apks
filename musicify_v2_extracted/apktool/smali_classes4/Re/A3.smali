.class public final LRe/A3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:LRe/B3;


# direct methods
.method public constructor <init>(LRe/B3;J)V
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
    iput-wide p2, p0, LRe/A3;->a:J

    .line 5
    .line 6
    iput-object p1, p0, LRe/A3;->b:LRe/B3;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, LRe/A3;->b:LRe/B3;

    .line 2
    .line 3
    invoke-virtual {v0}, LRe/O;->g()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, LRe/B3;->p()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-wide v2, p0, LRe/A3;->a:J

    .line 14
    .line 15
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 20
    .line 21
    const-string v4, "Activity resumed, time"

    .line 22
    .line 23
    invoke-virtual {v1, p0, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, v0, LRe/u1;->a:LRe/R0;

    .line 27
    .line 28
    iget-object v1, p0, LRe/R0;->g:LRe/j;

    .line 29
    .line 30
    sget-object v4, LRe/I;->a1:LRe/S;

    .line 31
    .line 32
    const/4 v5, 0x0

    .line 33
    invoke-virtual {v1, v5, v4}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    iget-object p0, p0, LRe/R0;->g:LRe/j;

    .line 38
    .line 39
    iget-object v4, v0, LRe/B3;->f:LRe/H3;

    .line 40
    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    invoke-virtual {p0}, LRe/j;->t()Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-nez p0, :cond_0

    .line 48
    .line 49
    iget-boolean p0, v0, LRe/B3;->d:Z

    .line 50
    .line 51
    if-eqz p0, :cond_3

    .line 52
    .line 53
    :cond_0
    iget-object p0, v4, LRe/H3;->d:LRe/B3;

    .line 54
    .line 55
    invoke-virtual {p0}, LRe/O;->g()V

    .line 56
    .line 57
    .line 58
    iget-object p0, v4, LRe/H3;->c:LRe/G3;

    .line 59
    .line 60
    invoke-virtual {p0}, LRe/v;->a()V

    .line 61
    .line 62
    .line 63
    iput-wide v2, v4, LRe/H3;->a:J

    .line 64
    .line 65
    iput-wide v2, v4, LRe/H3;->b:J

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    invoke-virtual {p0}, LRe/j;->t()Z

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    if-nez p0, :cond_2

    .line 73
    .line 74
    invoke-virtual {v0}, LRe/u1;->d()LRe/x0;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    iget-object p0, p0, LRe/x0;->V:LRe/w0;

    .line 79
    .line 80
    invoke-virtual {p0}, LRe/w0;->b()Z

    .line 81
    .line 82
    .line 83
    move-result p0

    .line 84
    if-eqz p0, :cond_3

    .line 85
    .line 86
    :cond_2
    iget-object p0, v4, LRe/H3;->d:LRe/B3;

    .line 87
    .line 88
    invoke-virtual {p0}, LRe/O;->g()V

    .line 89
    .line 90
    .line 91
    iget-object p0, v4, LRe/H3;->c:LRe/G3;

    .line 92
    .line 93
    invoke-virtual {p0}, LRe/v;->a()V

    .line 94
    .line 95
    .line 96
    iput-wide v2, v4, LRe/H3;->a:J

    .line 97
    .line 98
    iput-wide v2, v4, LRe/H3;->b:J

    .line 99
    .line 100
    :cond_3
    :goto_0
    iget-object p0, v0, LRe/B3;->g:LRe/C3;

    .line 101
    .line 102
    iget-object v1, p0, LRe/C3;->b:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v1, LRe/B3;

    .line 105
    .line 106
    invoke-virtual {v1}, LRe/O;->g()V

    .line 107
    .line 108
    .line 109
    iget-object p0, p0, LRe/C3;->a:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast p0, LRe/F3;

    .line 112
    .line 113
    if-eqz p0, :cond_4

    .line 114
    .line 115
    iget-object v2, v1, LRe/B3;->c:Lcom/google/android/gms/internal/measurement/j0;

    .line 116
    .line 117
    invoke-virtual {v2, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 118
    .line 119
    .line 120
    :cond_4
    invoke-virtual {v1}, LRe/u1;->d()LRe/x0;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    iget-object p0, p0, LRe/x0;->V:LRe/w0;

    .line 125
    .line 126
    const/4 v2, 0x0

    .line 127
    invoke-virtual {p0, v2}, LRe/w0;->a(Z)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v1}, LRe/O;->g()V

    .line 131
    .line 132
    .line 133
    iput-boolean v2, v1, LRe/B3;->d:Z

    .line 134
    .line 135
    iget-object p0, v1, LRe/u1;->a:LRe/R0;

    .line 136
    .line 137
    iget-object p0, p0, LRe/R0;->g:LRe/j;

    .line 138
    .line 139
    sget-object v2, LRe/I;->Y0:LRe/S;

    .line 140
    .line 141
    invoke-virtual {p0, v5, v2}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 142
    .line 143
    .line 144
    move-result p0

    .line 145
    if-eqz p0, :cond_5

    .line 146
    .line 147
    invoke-virtual {v1}, LRe/O;->h()LRe/I1;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    iget-boolean p0, p0, LRe/I1;->H:Z

    .line 152
    .line 153
    if-eqz p0, :cond_5

    .line 154
    .line 155
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    const-string v2, "Retrying trigger URI registration in foreground"

    .line 160
    .line 161
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 162
    .line 163
    invoke-virtual {p0, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v1}, LRe/O;->h()LRe/I1;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    invoke-virtual {p0}, LRe/I1;->H()V

    .line 171
    .line 172
    .line 173
    :cond_5
    iget-object p0, v0, LRe/B3;->e:LRe/J3;

    .line 174
    .line 175
    iget-object v0, p0, LRe/J3;->a:LRe/B3;

    .line 176
    .line 177
    invoke-virtual {v0}, LRe/O;->g()V

    .line 178
    .line 179
    .line 180
    iget-object v0, p0, LRe/J3;->a:LRe/B3;

    .line 181
    .line 182
    iget-object v1, v0, LRe/u1;->a:LRe/R0;

    .line 183
    .line 184
    invoke-virtual {v1}, LRe/R0;->i()Z

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    if-eqz v1, :cond_6

    .line 189
    .line 190
    iget-object v0, v0, LRe/u1;->a:LRe/R0;

    .line 191
    .line 192
    iget-object v0, v0, LRe/R0;->H:Lse/a;

    .line 193
    .line 194
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 195
    .line 196
    .line 197
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 198
    .line 199
    .line 200
    move-result-wide v0

    .line 201
    invoke-virtual {p0, v0, v1}, LRe/J3;->b(J)V

    .line 202
    .line 203
    .line 204
    :cond_6
    return-void
.end method
