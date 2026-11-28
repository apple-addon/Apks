.class public final Lo1/O$c;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo1/O;-><init>(Lo1/J;)V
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
.field public final synthetic a:Lo1/O;


# direct methods
.method public constructor <init>(Lo1/O;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo1/O$c;->a:Lo1/O;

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
    .locals 8

    .line 1
    iget-object p0, p0, Lo1/O$c;->a:Lo1/O;

    .line 2
    .line 3
    iget-object v0, p0, Lo1/O;->f:Lo1/J;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iput v1, v0, Lo1/J;->h:I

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
    iget-object v5, v5, Lo1/J;->q:Lo1/O;

    .line 31
    .line 32
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget v6, v5, Lo1/O;->j:I

    .line 36
    .line 37
    iput v6, v5, Lo1/O;->h:I

    .line 38
    .line 39
    iput v4, v5, Lo1/O;->j:I

    .line 40
    .line 41
    iget-object v4, v5, Lo1/O;->k:Lo1/E$f;

    .line 42
    .line 43
    sget-object v6, Lo1/E$f;->InLayoutBlock:Lo1/E$f;

    .line 44
    .line 45
    if-ne v4, v6, :cond_0

    .line 46
    .line 47
    sget-object v4, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 48
    .line 49
    iput-object v4, v5, Lo1/O;->k:Lo1/E$f;

    .line 50
    .line 51
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    sget-object v0, Lo1/P;->a:Lo1/P;

    .line 55
    .line 56
    invoke-virtual {p0, v0}, Lo1/O;->n(Loi/l;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lo1/O;->s()Lo1/v;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iget-object v0, v0, Lo1/v;->A0:Lo1/v$a;

    .line 64
    .line 65
    iget-object v2, p0, Lo1/O;->f:Lo1/J;

    .line 66
    .line 67
    if-eqz v0, :cond_3

    .line 68
    .line 69
    iget-boolean v0, v0, Lo1/L;->l:Z

    .line 70
    .line 71
    iget-object v3, v2, Lo1/J;->a:Lo1/E;

    .line 72
    .line 73
    invoke-virtual {v3}, Lo1/E;->A()Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    move v6, v1

    .line 82
    :goto_1
    if-ge v6, v5, :cond_3

    .line 83
    .line 84
    move-object v7, v3

    .line 85
    check-cast v7, LB0/c$a;

    .line 86
    .line 87
    invoke-virtual {v7, v6}, LB0/c$a;->get(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    check-cast v7, Lo1/E;

    .line 92
    .line 93
    iget-object v7, v7, Lo1/E;->i0:Lo1/b0;

    .line 94
    .line 95
    iget-object v7, v7, Lo1/b0;->d:Lo1/d0;

    .line 96
    .line 97
    invoke-virtual {v7}, Lo1/d0;->l1()Lo1/N;

    .line 98
    .line 99
    .line 100
    move-result-object v7

    .line 101
    if-eqz v7, :cond_2

    .line 102
    .line 103
    iput-boolean v0, v7, Lo1/L;->l:Z

    .line 104
    .line 105
    :cond_2
    add-int/lit8 v6, v6, 0x1

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_3
    invoke-virtual {p0}, Lo1/O;->s()Lo1/v;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    iget-object v0, v0, Lo1/v;->A0:Lo1/v$a;

    .line 113
    .line 114
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0}, Lo1/N;->w0()Lm1/b0;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-interface {v0}, Lm1/b0;->n()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0}, Lo1/O;->s()Lo1/v;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    iget-object v0, v0, Lo1/v;->A0:Lo1/v$a;

    .line 129
    .line 130
    if-eqz v0, :cond_5

    .line 131
    .line 132
    iget-object v0, v2, Lo1/J;->a:Lo1/E;

    .line 133
    .line 134
    invoke-virtual {v0}, Lo1/E;->A()Ljava/util/List;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    move v5, v1

    .line 143
    :goto_2
    if-ge v5, v3, :cond_5

    .line 144
    .line 145
    move-object v6, v0

    .line 146
    check-cast v6, LB0/c$a;

    .line 147
    .line 148
    invoke-virtual {v6, v5}, LB0/c$a;->get(I)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    check-cast v6, Lo1/E;

    .line 153
    .line 154
    iget-object v6, v6, Lo1/E;->i0:Lo1/b0;

    .line 155
    .line 156
    iget-object v6, v6, Lo1/b0;->d:Lo1/d0;

    .line 157
    .line 158
    invoke-virtual {v6}, Lo1/d0;->l1()Lo1/N;

    .line 159
    .line 160
    .line 161
    move-result-object v6

    .line 162
    if-eqz v6, :cond_4

    .line 163
    .line 164
    iput-boolean v1, v6, Lo1/L;->l:Z

    .line 165
    .line 166
    :cond_4
    add-int/lit8 v5, v5, 0x1

    .line 167
    .line 168
    goto :goto_2

    .line 169
    :cond_5
    iget-object v0, v2, Lo1/J;->a:Lo1/E;

    .line 170
    .line 171
    invoke-virtual {v0}, Lo1/E;->K()LB0/c;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    iget-object v2, v0, LB0/c;->a:[Ljava/lang/Object;

    .line 176
    .line 177
    iget v0, v0, LB0/c;->c:I

    .line 178
    .line 179
    :goto_3
    if-ge v1, v0, :cond_7

    .line 180
    .line 181
    aget-object v3, v2, v1

    .line 182
    .line 183
    check-cast v3, Lo1/E;

    .line 184
    .line 185
    iget-object v3, v3, Lo1/E;->j0:Lo1/J;

    .line 186
    .line 187
    iget-object v3, v3, Lo1/J;->q:Lo1/O;

    .line 188
    .line 189
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    iget v5, v3, Lo1/O;->h:I

    .line 193
    .line 194
    iget v6, v3, Lo1/O;->j:I

    .line 195
    .line 196
    if-eq v5, v6, :cond_6

    .line 197
    .line 198
    if-ne v6, v4, :cond_6

    .line 199
    .line 200
    const/4 v5, 0x1

    .line 201
    invoke-virtual {v3, v5}, Lo1/O;->e0(Z)V

    .line 202
    .line 203
    .line 204
    :cond_6
    add-int/lit8 v1, v1, 0x1

    .line 205
    .line 206
    goto :goto_3

    .line 207
    :cond_7
    sget-object v0, Lo1/Q;->a:Lo1/Q;

    .line 208
    .line 209
    invoke-virtual {p0, v0}, Lo1/O;->n(Loi/l;)V

    .line 210
    .line 211
    .line 212
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 213
    .line 214
    return-object p0
.end method
