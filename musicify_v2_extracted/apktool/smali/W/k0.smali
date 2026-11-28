.class public final synthetic LW/k0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LW/j0;

.field public final synthetic b:I

.field public final synthetic c:F

.field public final synthetic d:Lkotlin/jvm/internal/C;

.field public final synthetic e:Lkotlin/jvm/internal/B;

.field public final synthetic f:Z

.field public final synthetic g:F

.field public final synthetic h:Lkotlin/jvm/internal/D;

.field public final synthetic j:I

.field public final synthetic k:Lkotlin/jvm/internal/F;


# direct methods
.method public synthetic constructor <init>(LW/j0;IFLkotlin/jvm/internal/C;Lkotlin/jvm/internal/B;ZFLkotlin/jvm/internal/D;ILkotlin/jvm/internal/F;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW/k0;->a:LW/j0;

    .line 5
    .line 6
    iput p2, p0, LW/k0;->b:I

    .line 7
    .line 8
    iput p3, p0, LW/k0;->c:F

    .line 9
    .line 10
    iput-object p4, p0, LW/k0;->d:Lkotlin/jvm/internal/C;

    .line 11
    .line 12
    iput-object p5, p0, LW/k0;->e:Lkotlin/jvm/internal/B;

    .line 13
    .line 14
    iput-boolean p6, p0, LW/k0;->f:Z

    .line 15
    .line 16
    iput p7, p0, LW/k0;->g:F

    .line 17
    .line 18
    iput-object p8, p0, LW/k0;->h:Lkotlin/jvm/internal/D;

    .line 19
    .line 20
    iput p9, p0, LW/k0;->j:I

    .line 21
    .line 22
    iput-object p10, p0, LW/k0;->k:Lkotlin/jvm/internal/F;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, LI/k;

    .line 2
    .line 3
    iget-object v0, p0, LW/k0;->a:LW/j0;

    .line 4
    .line 5
    iget v1, p0, LW/k0;->b:I

    .line 6
    .line 7
    invoke-static {v0, v1}, LW/n0;->c(LW/j0;I)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    iget-object v3, p0, LW/k0;->e:Lkotlin/jvm/internal/B;

    .line 12
    .line 13
    iget-boolean v4, p0, LW/k0;->f:Z

    .line 14
    .line 15
    const/4 v5, 0x0

    .line 16
    if-nez v2, :cond_7

    .line 17
    .line 18
    iget v2, p0, LW/k0;->c:F

    .line 19
    .line 20
    const/4 v6, 0x0

    .line 21
    cmpl-float v6, v2, v6

    .line 22
    .line 23
    if-lez v6, :cond_1

    .line 24
    .line 25
    iget-object v6, p1, LI/k;->e:Lz0/C0;

    .line 26
    .line 27
    invoke-virtual {v6}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    check-cast v6, Ljava/lang/Number;

    .line 32
    .line 33
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    cmpl-float v7, v6, v2

    .line 38
    .line 39
    if-lez v7, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move v2, v6

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    iget-object v6, p1, LI/k;->e:Lz0/C0;

    .line 45
    .line 46
    invoke-virtual {v6}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    check-cast v6, Ljava/lang/Number;

    .line 51
    .line 52
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    cmpg-float v7, v6, v2

    .line 57
    .line 58
    if-gez v7, :cond_0

    .line 59
    .line 60
    :goto_0
    iget-object v6, p0, LW/k0;->d:Lkotlin/jvm/internal/C;

    .line 61
    .line 62
    iget v7, v6, Lkotlin/jvm/internal/C;->a:F

    .line 63
    .line 64
    sub-float/2addr v2, v7

    .line 65
    invoke-interface {v0, v2}, LO/O0;->c(F)F

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    invoke-static {v0, v1}, LW/n0;->c(LW/j0;I)Z

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    if-eqz v8, :cond_2

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_2
    invoke-static {v4, v0, v1}, LW/n0;->b(ZLW/j0;I)Z

    .line 77
    .line 78
    .line 79
    move-result v8

    .line 80
    if-nez v8, :cond_7

    .line 81
    .line 82
    cmpg-float v7, v2, v7

    .line 83
    .line 84
    if-nez v7, :cond_6

    .line 85
    .line 86
    iget v7, v6, Lkotlin/jvm/internal/C;->a:F

    .line 87
    .line 88
    add-float/2addr v7, v2

    .line 89
    iput v7, v6, Lkotlin/jvm/internal/C;->a:F

    .line 90
    .line 91
    iget v2, p0, LW/k0;->g:F

    .line 92
    .line 93
    if-eqz v4, :cond_3

    .line 94
    .line 95
    iget-object v6, p1, LI/k;->e:Lz0/C0;

    .line 96
    .line 97
    invoke-virtual {v6}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    check-cast v6, Ljava/lang/Number;

    .line 102
    .line 103
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 104
    .line 105
    .line 106
    move-result v6

    .line 107
    cmpl-float v2, v6, v2

    .line 108
    .line 109
    if-lez v2, :cond_4

    .line 110
    .line 111
    invoke-virtual {p1}, LI/k;->a()V

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_3
    iget-object v6, p1, LI/k;->e:Lz0/C0;

    .line 116
    .line 117
    invoke-virtual {v6}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v6

    .line 121
    check-cast v6, Ljava/lang/Number;

    .line 122
    .line 123
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 124
    .line 125
    .line 126
    move-result v6

    .line 127
    neg-float v2, v2

    .line 128
    cmpg-float v2, v6, v2

    .line 129
    .line 130
    if-gez v2, :cond_4

    .line 131
    .line 132
    invoke-virtual {p1}, LI/k;->a()V

    .line 133
    .line 134
    .line 135
    :cond_4
    :goto_1
    iget-object v2, p0, LW/k0;->h:Lkotlin/jvm/internal/D;

    .line 136
    .line 137
    const/4 v6, 0x2

    .line 138
    iget v7, p0, LW/k0;->j:I

    .line 139
    .line 140
    if-eqz v4, :cond_5

    .line 141
    .line 142
    iget v2, v2, Lkotlin/jvm/internal/D;->a:I

    .line 143
    .line 144
    if-lt v2, v6, :cond_7

    .line 145
    .line 146
    invoke-interface {v0}, LW/j0;->a()I

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    sub-int v2, v1, v2

    .line 151
    .line 152
    if-le v2, v7, :cond_7

    .line 153
    .line 154
    sub-int v2, v1, v7

    .line 155
    .line 156
    invoke-interface {v0, v2}, LW/j0;->d(I)V

    .line 157
    .line 158
    .line 159
    goto :goto_2

    .line 160
    :cond_5
    iget v2, v2, Lkotlin/jvm/internal/D;->a:I

    .line 161
    .line 162
    if-lt v2, v6, :cond_7

    .line 163
    .line 164
    invoke-interface {v0}, LW/j0;->u()I

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    sub-int/2addr v2, v1

    .line 169
    if-le v2, v7, :cond_7

    .line 170
    .line 171
    add-int/2addr v7, v1

    .line 172
    invoke-interface {v0, v7}, LW/j0;->d(I)V

    .line 173
    .line 174
    .line 175
    goto :goto_2

    .line 176
    :cond_6
    invoke-virtual {p1}, LI/k;->a()V

    .line 177
    .line 178
    .line 179
    iput-boolean v5, v3, Lkotlin/jvm/internal/B;->a:Z

    .line 180
    .line 181
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 182
    .line 183
    return-object p0

    .line 184
    :cond_7
    :goto_2
    invoke-static {v4, v0, v1}, LW/n0;->b(ZLW/j0;I)Z

    .line 185
    .line 186
    .line 187
    move-result v2

    .line 188
    if-eqz v2, :cond_8

    .line 189
    .line 190
    invoke-interface {v0, v1}, LW/j0;->d(I)V

    .line 191
    .line 192
    .line 193
    iput-boolean v5, v3, Lkotlin/jvm/internal/B;->a:Z

    .line 194
    .line 195
    invoke-virtual {p1}, LI/k;->a()V

    .line 196
    .line 197
    .line 198
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 199
    .line 200
    return-object p0

    .line 201
    :cond_8
    invoke-static {v0, v1}, LW/n0;->c(LW/j0;I)Z

    .line 202
    .line 203
    .line 204
    move-result p1

    .line 205
    if-nez p1, :cond_9

    .line 206
    .line 207
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 208
    .line 209
    return-object p0

    .line 210
    :cond_9
    invoke-interface {v0, v1}, LW/j0;->b(I)I

    .line 211
    .line 212
    .line 213
    move-result p1

    .line 214
    new-instance v0, LW/h;

    .line 215
    .line 216
    iget-object p0, p0, LW/k0;->k:Lkotlin/jvm/internal/F;

    .line 217
    .line 218
    iget-object p0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 219
    .line 220
    check-cast p0, LI/n;

    .line 221
    .line 222
    invoke-direct {v0, p1, p0}, LW/h;-><init>(ILI/n;)V

    .line 223
    .line 224
    .line 225
    throw v0
.end method
