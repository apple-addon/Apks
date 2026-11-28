.class public final Lq0/p;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz0/E1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LG5/h;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-direct {v0, v1}, LG5/h;-><init>(I)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lz0/E1;

    .line 9
    .line 10
    invoke-direct {v1, v0}, Lz0/C;-><init>(Loi/a;)V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lq0/p;->a:Lz0/E1;

    .line 14
    .line 15
    return-void
.end method

.method public static final a(JLz0/n;)J
    .locals 5

    .line 1
    const v0, -0x22cde011

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lq0/p;->a:Lz0/E1;

    .line 8
    .line 9
    invoke-interface {p2, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lq0/o;

    .line 14
    .line 15
    invoke-virtual {v0}, Lq0/o;->b()J

    .line 16
    .line 17
    .line 18
    move-result-wide v1

    .line 19
    invoke-static {p0, p1, v1, v2}, LV0/y;->c(JJ)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iget-object v2, v0, Lq0/o;->h:Lz0/C0;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, LV0/y;

    .line 32
    .line 33
    iget-wide p0, p0, LV0/y;->a:J

    .line 34
    .line 35
    goto/16 :goto_0

    .line 36
    .line 37
    :cond_0
    iget-object v1, v0, Lq0/o;->b:Lz0/C0;

    .line 38
    .line 39
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, LV0/y;

    .line 44
    .line 45
    iget-wide v3, v1, LV0/y;->a:J

    .line 46
    .line 47
    invoke-static {p0, p1, v3, v4}, LV0/y;->c(JJ)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_1

    .line 52
    .line 53
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    check-cast p0, LV0/y;

    .line 58
    .line 59
    iget-wide p0, p0, LV0/y;->a:J

    .line 60
    .line 61
    goto/16 :goto_0

    .line 62
    .line 63
    :cond_1
    iget-object v1, v0, Lq0/o;->c:Lz0/C0;

    .line 64
    .line 65
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, LV0/y;

    .line 70
    .line 71
    iget-wide v1, v1, LV0/y;->a:J

    .line 72
    .line 73
    invoke-static {p0, p1, v1, v2}, LV0/y;->c(JJ)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    iget-object v2, v0, Lq0/o;->i:Lz0/C0;

    .line 78
    .line 79
    if-eqz v1, :cond_2

    .line 80
    .line 81
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    check-cast p0, LV0/y;

    .line 86
    .line 87
    iget-wide p0, p0, LV0/y;->a:J

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_2
    iget-object v1, v0, Lq0/o;->d:Lz0/C0;

    .line 91
    .line 92
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    check-cast v1, LV0/y;

    .line 97
    .line 98
    iget-wide v3, v1, LV0/y;->a:J

    .line 99
    .line 100
    invoke-static {p0, p1, v3, v4}, LV0/y;->c(JJ)Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_3

    .line 105
    .line 106
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    check-cast p0, LV0/y;

    .line 111
    .line 112
    iget-wide p0, p0, LV0/y;->a:J

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_3
    iget-object v1, v0, Lq0/o;->e:Lz0/C0;

    .line 116
    .line 117
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    check-cast v1, LV0/y;

    .line 122
    .line 123
    iget-wide v1, v1, LV0/y;->a:J

    .line 124
    .line 125
    invoke-static {p0, p1, v1, v2}, LV0/y;->c(JJ)Z

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    if-eqz v1, :cond_4

    .line 130
    .line 131
    iget-object p0, v0, Lq0/o;->j:Lz0/C0;

    .line 132
    .line 133
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    check-cast p0, LV0/y;

    .line 138
    .line 139
    iget-wide p0, p0, LV0/y;->a:J

    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_4
    invoke-virtual {v0}, Lq0/o;->c()J

    .line 143
    .line 144
    .line 145
    move-result-wide v1

    .line 146
    invoke-static {p0, p1, v1, v2}, LV0/y;->c(JJ)Z

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-eqz v1, :cond_5

    .line 151
    .line 152
    invoke-virtual {v0}, Lq0/o;->a()J

    .line 153
    .line 154
    .line 155
    move-result-wide p0

    .line 156
    goto :goto_0

    .line 157
    :cond_5
    iget-object v1, v0, Lq0/o;->g:Lz0/C0;

    .line 158
    .line 159
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    check-cast v1, LV0/y;

    .line 164
    .line 165
    iget-wide v1, v1, LV0/y;->a:J

    .line 166
    .line 167
    invoke-static {p0, p1, v1, v2}, LV0/y;->c(JJ)Z

    .line 168
    .line 169
    .line 170
    move-result p0

    .line 171
    if-eqz p0, :cond_6

    .line 172
    .line 173
    iget-object p0, v0, Lq0/o;->l:Lz0/C0;

    .line 174
    .line 175
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    check-cast p0, LV0/y;

    .line 180
    .line 181
    iget-wide p0, p0, LV0/y;->a:J

    .line 182
    .line 183
    goto :goto_0

    .line 184
    :cond_6
    sget-wide p0, LV0/y;->i:J

    .line 185
    .line 186
    :goto_0
    const-wide/16 v0, 0x10

    .line 187
    .line 188
    cmp-long v0, p0, v0

    .line 189
    .line 190
    if-eqz v0, :cond_7

    .line 191
    .line 192
    goto :goto_1

    .line 193
    :cond_7
    sget-object p0, Lq0/x;->a:Lz0/T;

    .line 194
    .line 195
    invoke-interface {p2, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    check-cast p0, LV0/y;

    .line 200
    .line 201
    iget-wide p0, p0, LV0/y;->a:J

    .line 202
    .line 203
    :goto_1
    invoke-interface {p2}, Lz0/n;->J()V

    .line 204
    .line 205
    .line 206
    return-wide p0
.end method
