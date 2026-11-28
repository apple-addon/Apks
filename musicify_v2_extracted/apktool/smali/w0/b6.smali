.class public final Lw0/b6;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LO0/i;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "LO0/i;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LI/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/C0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LI/C0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI/C0<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/b6;->a:LI/C0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LO0/i;

    .line 3
    .line 4
    move-object v6, p2

    .line 5
    check-cast v6, Lz0/n;

    .line 6
    .line 7
    check-cast p3, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    const p1, -0x59518a75

    .line 13
    .line 14
    .line 15
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 16
    .line 17
    .line 18
    sget-object p1, Ly0/A;->FastSpatial:Ly0/A;

    .line 19
    .line 20
    invoke-static {p1, v6}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    sget-object p1, Ly0/A;->FastEffects:Ly0/A;

    .line 25
    .line 26
    invoke-static {p1, v6}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    sget-object v5, LI/i1;->a:LI/T0;

    .line 31
    .line 32
    iget-object v1, p0, Lw0/b6;->a:LI/C0;

    .line 33
    .line 34
    iget-object p0, v1, LI/C0;->a:LI/b0;

    .line 35
    .line 36
    iget-object p0, p0, LI/b0;->b:Lz0/C0;

    .line 37
    .line 38
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    check-cast p0, Ljava/lang/Boolean;

    .line 43
    .line 44
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    const p2, -0x5c966d11

    .line 49
    .line 50
    .line 51
    invoke-interface {v6, p2}, Lz0/n;->P(I)V

    .line 52
    .line 53
    .line 54
    const p3, 0x3f4ccccd    # 0.8f

    .line 55
    .line 56
    .line 57
    const/high16 v8, 0x3f800000    # 1.0f

    .line 58
    .line 59
    if-eqz p0, :cond_0

    .line 60
    .line 61
    move p0, v8

    .line 62
    goto :goto_0

    .line 63
    :cond_0
    move p0, p3

    .line 64
    :goto_0
    invoke-interface {v6}, Lz0/n;->J()V

    .line 65
    .line 66
    .line 67
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    iget-object p0, v1, LI/C0;->d:Lz0/C0;

    .line 72
    .line 73
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    check-cast v3, Ljava/lang/Boolean;

    .line 78
    .line 79
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    invoke-interface {v6, p2}, Lz0/n;->P(I)V

    .line 84
    .line 85
    .line 86
    if-eqz v3, :cond_1

    .line 87
    .line 88
    move p3, v8

    .line 89
    :cond_1
    invoke-interface {v6}, Lz0/n;->J()V

    .line 90
    .line 91
    .line 92
    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    invoke-virtual {v1}, LI/C0;->e()LI/C0$b;

    .line 97
    .line 98
    .line 99
    const p2, 0x170ecc34

    .line 100
    .line 101
    .line 102
    invoke-interface {v6, p2}, Lz0/n;->P(I)V

    .line 103
    .line 104
    .line 105
    invoke-interface {v6}, Lz0/n;->J()V

    .line 106
    .line 107
    .line 108
    const/high16 v7, 0x30000

    .line 109
    .line 110
    invoke-static/range {v1 .. v7}, LI/P0;->c(LI/C0;Ljava/lang/Object;Ljava/lang/Object;LI/E;LI/S0;Lz0/n;I)LI/C0$d;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    iget-object p3, v1, LI/C0;->a:LI/b0;

    .line 115
    .line 116
    iget-object p3, p3, LI/b0;->b:Lz0/C0;

    .line 117
    .line 118
    invoke-virtual {p3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p3

    .line 122
    check-cast p3, Ljava/lang/Boolean;

    .line 123
    .line 124
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 125
    .line 126
    .line 127
    move-result p3

    .line 128
    const v2, 0x7b90285b

    .line 129
    .line 130
    .line 131
    invoke-interface {v6, v2}, Lz0/n;->P(I)V

    .line 132
    .line 133
    .line 134
    const/4 v3, 0x0

    .line 135
    if-eqz p3, :cond_2

    .line 136
    .line 137
    move p3, v8

    .line 138
    goto :goto_1

    .line 139
    :cond_2
    move p3, v3

    .line 140
    :goto_1
    invoke-interface {v6}, Lz0/n;->J()V

    .line 141
    .line 142
    .line 143
    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 144
    .line 145
    .line 146
    move-result-object p3

    .line 147
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    check-cast p0, Ljava/lang/Boolean;

    .line 152
    .line 153
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 154
    .line 155
    .line 156
    move-result p0

    .line 157
    invoke-interface {v6, v2}, Lz0/n;->P(I)V

    .line 158
    .line 159
    .line 160
    if-eqz p0, :cond_3

    .line 161
    .line 162
    goto :goto_2

    .line 163
    :cond_3
    move v8, v3

    .line 164
    :goto_2
    invoke-interface {v6}, Lz0/n;->J()V

    .line 165
    .line 166
    .line 167
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    invoke-virtual {v1}, LI/C0;->e()LI/C0$b;

    .line 172
    .line 173
    .line 174
    const p0, -0x10ca9e60

    .line 175
    .line 176
    .line 177
    invoke-interface {v6, p0}, Lz0/n;->P(I)V

    .line 178
    .line 179
    .line 180
    invoke-interface {v6}, Lz0/n;->J()V

    .line 181
    .line 182
    .line 183
    move-object v4, p1

    .line 184
    move-object v2, p3

    .line 185
    invoke-static/range {v1 .. v7}, LI/P0;->c(LI/C0;Ljava/lang/Object;Ljava/lang/Object;LI/E;LI/S0;Lz0/n;I)LI/C0$d;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    move-object p1, v6

    .line 190
    iget-object p3, p2, LI/C0$d;->h:Lz0/C0;

    .line 191
    .line 192
    invoke-virtual {p3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object p3

    .line 196
    check-cast p3, Ljava/lang/Number;

    .line 197
    .line 198
    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    iget-object p2, p2, LI/C0$d;->h:Lz0/C0;

    .line 203
    .line 204
    invoke-virtual {p2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    check-cast p2, Ljava/lang/Number;

    .line 209
    .line 210
    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    .line 211
    .line 212
    .line 213
    move-result v2

    .line 214
    iget-object p0, p0, LI/C0$d;->h:Lz0/C0;

    .line 215
    .line 216
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    check-cast p0, Ljava/lang/Number;

    .line 221
    .line 222
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 223
    .line 224
    .line 225
    move-result v3

    .line 226
    const/4 v5, 0x0

    .line 227
    const v6, 0x1fff8

    .line 228
    .line 229
    .line 230
    const/4 v4, 0x0

    .line 231
    invoke-static/range {v0 .. v6}, LV0/L;->b(LO0/i;FFFFLV0/f0;I)LO0/i;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    invoke-interface {p1}, Lz0/n;->J()V

    .line 236
    .line 237
    .line 238
    return-object p0
.end method
