.class public final Lv0/h$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv0/h$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lv0/h;

.field public final synthetic b:LNj/G;


# direct methods
.method public constructor <init>(Lv0/h;LNj/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv0/h$a$a;->a:Lv0/h;

    .line 5
    .line 6
    iput-object p2, p0, Lv0/h$a$a;->b:LNj/G;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, LQ/j;

    .line 2
    .line 3
    instance-of p2, p1, LQ/m;

    .line 4
    .line 5
    iget-object v0, p0, Lv0/h$a$a;->a:Lv0/h;

    .line 6
    .line 7
    if-eqz p2, :cond_1

    .line 8
    .line 9
    iget-boolean p0, v0, Lv0/h;->Y:Z

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    check-cast p1, LQ/m;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lv0/h;->r2(LQ/m;)V

    .line 16
    .line 17
    .line 18
    goto/16 :goto_5

    .line 19
    .line 20
    :cond_0
    iget-object p0, v0, Lv0/h;->Z:LF/H;

    .line 21
    .line 22
    invoke-virtual {p0, p1}, LF/H;->g(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_5

    .line 26
    .line 27
    :cond_1
    iget-object p2, v0, Lv0/h;->V:Lv0/k;

    .line 28
    .line 29
    if-nez p2, :cond_2

    .line 30
    .line 31
    new-instance p2, Lv0/k;

    .line 32
    .line 33
    iget-boolean v1, v0, Lv0/h;->M:Z

    .line 34
    .line 35
    iget-object v2, v0, Lv0/h;->U:Loi/a;

    .line 36
    .line 37
    invoke-direct {p2, v2, v1}, Lv0/k;-><init>(Loi/a;Z)V

    .line 38
    .line 39
    .line 40
    invoke-static {v0}, Lo1/s;->a(Lo1/r;)V

    .line 41
    .line 42
    .line 43
    iput-object p2, v0, Lv0/h;->V:Lv0/k;

    .line 44
    .line 45
    :cond_2
    instance-of v0, p1, LQ/g;

    .line 46
    .line 47
    iget-object v1, p2, Lv0/k;->d:Ljava/util/ArrayList;

    .line 48
    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    instance-of v0, p1, LQ/h;

    .line 56
    .line 57
    if-eqz v0, :cond_4

    .line 58
    .line 59
    check-cast p1, LQ/h;

    .line 60
    .line 61
    iget-object p1, p1, LQ/h;->a:LQ/g;

    .line 62
    .line 63
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_4
    instance-of v0, p1, LQ/d;

    .line 68
    .line 69
    if-eqz v0, :cond_5

    .line 70
    .line 71
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_5
    instance-of v0, p1, LQ/e;

    .line 76
    .line 77
    if-eqz v0, :cond_6

    .line 78
    .line 79
    check-cast p1, LQ/e;

    .line 80
    .line 81
    iget-object p1, p1, LQ/e;->a:LQ/d;

    .line 82
    .line 83
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_6
    instance-of v0, p1, LQ/b;

    .line 88
    .line 89
    if-eqz v0, :cond_7

    .line 90
    .line 91
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_7
    instance-of v0, p1, LQ/c;

    .line 96
    .line 97
    if-eqz v0, :cond_8

    .line 98
    .line 99
    check-cast p1, LQ/c;

    .line 100
    .line 101
    iget-object p1, p1, LQ/c;->a:LQ/b;

    .line 102
    .line 103
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_8
    instance-of v0, p1, LQ/a;

    .line 108
    .line 109
    if-eqz v0, :cond_13

    .line 110
    .line 111
    check-cast p1, LQ/a;

    .line 112
    .line 113
    iget-object p1, p1, LQ/a;->a:LQ/b;

    .line 114
    .line 115
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    :goto_0
    invoke-static {v1}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    check-cast p1, LQ/j;

    .line 123
    .line 124
    iget-object v0, p2, Lv0/k;->e:LQ/j;

    .line 125
    .line 126
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-nez v0, :cond_13

    .line 131
    .line 132
    const/4 v0, 0x3

    .line 133
    const/4 v1, 0x2

    .line 134
    const/4 v2, 0x0

    .line 135
    iget-object p0, p0, Lv0/h$a$a;->b:LNj/G;

    .line 136
    .line 137
    if-eqz p1, :cond_f

    .line 138
    .line 139
    iget-object v3, p2, Lv0/k;->b:Loi/a;

    .line 140
    .line 141
    invoke-interface {v3}, Loi/a;->invoke()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    check-cast v3, Lv0/b;

    .line 146
    .line 147
    instance-of v4, p1, LQ/g;

    .line 148
    .line 149
    if-eqz v4, :cond_9

    .line 150
    .line 151
    iget v3, v3, Lv0/b;->c:F

    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_9
    instance-of v5, p1, LQ/d;

    .line 155
    .line 156
    if-eqz v5, :cond_a

    .line 157
    .line 158
    iget v3, v3, Lv0/b;->b:F

    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_a
    instance-of v5, p1, LQ/b;

    .line 162
    .line 163
    if-eqz v5, :cond_b

    .line 164
    .line 165
    iget v3, v3, Lv0/b;->a:F

    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_b
    const/4 v3, 0x0

    .line 169
    :goto_1
    sget-object v5, Lv0/g;->a:LI/R0;

    .line 170
    .line 171
    if-eqz v4, :cond_c

    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_c
    instance-of v4, p1, LQ/d;

    .line 175
    .line 176
    const/16 v6, 0x2d

    .line 177
    .line 178
    if-eqz v4, :cond_d

    .line 179
    .line 180
    new-instance v5, LI/R0;

    .line 181
    .line 182
    sget-object v4, LI/D;->d:LI/C;

    .line 183
    .line 184
    invoke-direct {v5, v6, v4, v1}, LI/R0;-><init>(ILI/B;I)V

    .line 185
    .line 186
    .line 187
    goto :goto_2

    .line 188
    :cond_d
    instance-of v4, p1, LQ/b;

    .line 189
    .line 190
    if-eqz v4, :cond_e

    .line 191
    .line 192
    new-instance v5, LI/R0;

    .line 193
    .line 194
    sget-object v4, LI/D;->d:LI/C;

    .line 195
    .line 196
    invoke-direct {v5, v6, v4, v1}, LI/R0;-><init>(ILI/B;I)V

    .line 197
    .line 198
    .line 199
    :cond_e
    :goto_2
    new-instance v1, Lv0/i;

    .line 200
    .line 201
    invoke-direct {v1, p2, v3, v5, v2}, Lv0/i;-><init>(Lv0/k;FLI/R0;Lkotlin/coroutines/Continuation;)V

    .line 202
    .line 203
    .line 204
    invoke-static {p0, v2, v2, v1, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 205
    .line 206
    .line 207
    goto :goto_4

    .line 208
    :cond_f
    iget-object v3, p2, Lv0/k;->e:LQ/j;

    .line 209
    .line 210
    sget-object v4, Lv0/g;->a:LI/R0;

    .line 211
    .line 212
    instance-of v4, v3, LQ/g;

    .line 213
    .line 214
    sget-object v5, Lv0/g;->a:LI/R0;

    .line 215
    .line 216
    if-eqz v4, :cond_10

    .line 217
    .line 218
    goto :goto_3

    .line 219
    :cond_10
    instance-of v4, v3, LQ/d;

    .line 220
    .line 221
    if-eqz v4, :cond_11

    .line 222
    .line 223
    goto :goto_3

    .line 224
    :cond_11
    instance-of v3, v3, LQ/b;

    .line 225
    .line 226
    if-eqz v3, :cond_12

    .line 227
    .line 228
    new-instance v5, LI/R0;

    .line 229
    .line 230
    sget-object v3, LI/D;->d:LI/C;

    .line 231
    .line 232
    const/16 v4, 0x96

    .line 233
    .line 234
    invoke-direct {v5, v4, v3, v1}, LI/R0;-><init>(ILI/B;I)V

    .line 235
    .line 236
    .line 237
    :cond_12
    :goto_3
    new-instance v1, Lv0/j;

    .line 238
    .line 239
    invoke-direct {v1, p2, v5, v2}, Lv0/j;-><init>(Lv0/k;LI/R0;Lkotlin/coroutines/Continuation;)V

    .line 240
    .line 241
    .line 242
    invoke-static {p0, v2, v2, v1, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 243
    .line 244
    .line 245
    :goto_4
    iput-object p1, p2, Lv0/k;->e:LQ/j;

    .line 246
    .line 247
    :cond_13
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 248
    .line 249
    return-object p0
.end method
