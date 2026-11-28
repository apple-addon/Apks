.class public final Lo1/T$b;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo1/T;-><init>(Lo1/J;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lo1/T;


# direct methods
.method public constructor <init>(Lo1/T;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo1/T$b;->a:Lo1/T;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object p0, p0, Lo1/T$b;->a:Lo1/T;

    .line 2
    .line 3
    iget-object v0, p0, Lo1/T;->f:Lo1/J;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iput v1, v0, Lo1/J;->i:I

    .line 7
    .line 8
    iget-object v0, v0, Lo1/J;->a:Lo1/E;

    .line 9
    .line 10
    invoke-virtual {v0}, Lo1/E;->K()LB0/c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v2, v0, LB0/c;->a:[Ljava/lang/Object;

    .line 15
    .line 16
    iget v0, v0, LB0/c;->c:I

    .line 17
    .line 18
    move v3, v1

    .line 19
    :goto_0
    const v4, 0x7fffffff

    .line 20
    .line 21
    .line 22
    if-ge v3, v0, :cond_1

    .line 23
    .line 24
    aget-object v5, v2, v3

    .line 25
    .line 26
    check-cast v5, Lo1/E;

    .line 27
    .line 28
    iget-object v5, v5, Lo1/E;->j0:Lo1/J;

    .line 29
    .line 30
    iget-object v5, v5, Lo1/J;->p:Lo1/T;

    .line 31
    .line 32
    iget v6, v5, Lo1/T;->j:I

    .line 33
    .line 34
    iput v6, v5, Lo1/T;->h:I

    .line 35
    .line 36
    iput v4, v5, Lo1/T;->j:I

    .line 37
    .line 38
    iput-boolean v1, v5, Lo1/T;->W:Z

    .line 39
    .line 40
    iget-object v4, v5, Lo1/T;->x:Lo1/E$f;

    .line 41
    .line 42
    sget-object v6, Lo1/E$f;->InLayoutBlock:Lo1/E$f;

    .line 43
    .line 44
    if-ne v4, v6, :cond_0

    .line 45
    .line 46
    sget-object v4, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 47
    .line 48
    iput-object v4, v5, Lo1/T;->x:Lo1/E$f;

    .line 49
    .line 50
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    sget-object v0, Lo1/U;->a:Lo1/U;

    .line 54
    .line 55
    invoke-virtual {p0, v0}, Lo1/T;->n(Loi/l;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Lo1/T;->s()Lo1/v;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iget-boolean v0, v0, Lo1/L;->l:Z

    .line 63
    .line 64
    iget-object v2, p0, Lo1/T;->f:Lo1/J;

    .line 65
    .line 66
    if-eqz v0, :cond_2

    .line 67
    .line 68
    iget-object v0, v2, Lo1/J;->a:Lo1/E;

    .line 69
    .line 70
    invoke-virtual {v0}, Lo1/E;->A()Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    move v5, v1

    .line 79
    :goto_1
    if-ge v5, v3, :cond_2

    .line 80
    .line 81
    move-object v6, v0

    .line 82
    check-cast v6, LB0/c$a;

    .line 83
    .line 84
    invoke-virtual {v6, v5}, LB0/c$a;->get(I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    check-cast v6, Lo1/E;

    .line 89
    .line 90
    iget-object v6, v6, Lo1/E;->i0:Lo1/b0;

    .line 91
    .line 92
    iget-object v6, v6, Lo1/b0;->d:Lo1/d0;

    .line 93
    .line 94
    const/4 v7, 0x1

    .line 95
    iput-boolean v7, v6, Lo1/L;->l:Z

    .line 96
    .line 97
    add-int/lit8 v5, v5, 0x1

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_2
    invoke-virtual {p0}, Lo1/T;->s()Lo1/v;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {v0}, Lo1/d0;->w0()Lm1/b0;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-interface {v0}, Lm1/b0;->n()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0}, Lo1/T;->s()Lo1/v;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    iget-boolean v0, v0, Lo1/L;->l:Z

    .line 116
    .line 117
    if-eqz v0, :cond_3

    .line 118
    .line 119
    iget-object v0, v2, Lo1/J;->a:Lo1/E;

    .line 120
    .line 121
    invoke-virtual {v0}, Lo1/E;->A()Ljava/util/List;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    move v5, v1

    .line 130
    :goto_2
    if-ge v5, v3, :cond_3

    .line 131
    .line 132
    move-object v6, v0

    .line 133
    check-cast v6, LB0/c$a;

    .line 134
    .line 135
    invoke-virtual {v6, v5}, LB0/c$a;->get(I)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v6

    .line 139
    check-cast v6, Lo1/E;

    .line 140
    .line 141
    iget-object v6, v6, Lo1/E;->i0:Lo1/b0;

    .line 142
    .line 143
    iget-object v6, v6, Lo1/b0;->d:Lo1/d0;

    .line 144
    .line 145
    iput-boolean v1, v6, Lo1/L;->l:Z

    .line 146
    .line 147
    add-int/lit8 v5, v5, 0x1

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_3
    iget-object v0, v2, Lo1/J;->a:Lo1/E;

    .line 151
    .line 152
    invoke-virtual {v0}, Lo1/E;->K()LB0/c;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    iget-object v3, v2, LB0/c;->a:[Ljava/lang/Object;

    .line 157
    .line 158
    iget v2, v2, LB0/c;->c:I

    .line 159
    .line 160
    move v5, v1

    .line 161
    :goto_3
    if-ge v5, v2, :cond_7

    .line 162
    .line 163
    aget-object v6, v3, v5

    .line 164
    .line 165
    check-cast v6, Lo1/E;

    .line 166
    .line 167
    iget-object v7, v6, Lo1/E;->j0:Lo1/J;

    .line 168
    .line 169
    iget-object v7, v7, Lo1/J;->p:Lo1/T;

    .line 170
    .line 171
    iget v7, v7, Lo1/T;->h:I

    .line 172
    .line 173
    invoke-virtual {v6}, Lo1/E;->I()I

    .line 174
    .line 175
    .line 176
    move-result v8

    .line 177
    if-eq v7, v8, :cond_6

    .line 178
    .line 179
    invoke-virtual {v0}, Lo1/E;->X()V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v0}, Lo1/E;->N()V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v6}, Lo1/E;->I()I

    .line 186
    .line 187
    .line 188
    move-result v7

    .line 189
    if-ne v7, v4, :cond_6

    .line 190
    .line 191
    iget-object v7, v6, Lo1/E;->j0:Lo1/J;

    .line 192
    .line 193
    iget-boolean v8, v7, Lo1/J;->c:Z

    .line 194
    .line 195
    if-nez v8, :cond_4

    .line 196
    .line 197
    invoke-static {v6}, Lcom/google/android/gms/internal/measurement/j2;->e(Lo1/E;)Z

    .line 198
    .line 199
    .line 200
    move-result v6

    .line 201
    if-eqz v6, :cond_5

    .line 202
    .line 203
    :cond_4
    iget-object v6, v7, Lo1/J;->q:Lo1/O;

    .line 204
    .line 205
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v6, v1}, Lo1/O;->e0(Z)V

    .line 209
    .line 210
    .line 211
    :cond_5
    iget-object v6, v7, Lo1/J;->p:Lo1/T;

    .line 212
    .line 213
    invoke-virtual {v6}, Lo1/T;->l0()V

    .line 214
    .line 215
    .line 216
    :cond_6
    add-int/lit8 v5, v5, 0x1

    .line 217
    .line 218
    goto :goto_3

    .line 219
    :cond_7
    sget-object v0, Lo1/V;->a:Lo1/V;

    .line 220
    .line 221
    invoke-virtual {p0, v0}, Lo1/T;->n(Loi/l;)V

    .line 222
    .line 223
    .line 224
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 225
    .line 226
    return-object p0
.end method
