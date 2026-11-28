.class public final Lk8/c0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lj8/x;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lw0/p1;

.field public final synthetic c:LN8/q;

.field public final synthetic d:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lz0/t0;Lw0/p1;LN8/q;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/c0;->a:Lz0/t0;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/c0;->b:Lw0/p1;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/c0;->c:LN8/q;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/c0;->d:Landroid/content/Context;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v5, p1

    .line 4
    .line 5
    check-cast v5, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v8, 0x3

    .line 16
    and-int/2addr v1, v8

    .line 17
    const/4 v9, 0x2

    .line 18
    if-ne v1, v9, :cond_1

    .line 19
    .line 20
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_5

    .line 31
    .line 32
    :cond_1
    :goto_0
    invoke-static {}, Lj8/y;->a()Lhi/a;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 37
    .line 38
    .line 39
    move-result-object v10

    .line 40
    :goto_1
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_c

    .line 45
    .line 46
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Lj8/y;

    .line 51
    .line 52
    const v2, 0x7ee88d3f

    .line 53
    .line 54
    .line 55
    invoke-interface {v5, v2}, Lz0/n;->P(I)V

    .line 56
    .line 57
    .line 58
    invoke-interface {v5, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 67
    .line 68
    if-nez v2, :cond_2

    .line 69
    .line 70
    if-ne v3, v4, :cond_8

    .line 71
    .line 72
    :cond_2
    const-string v2, "type"

    .line 73
    .line 74
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    sget-object v2, Lj8/z$a;->a:[I

    .line 78
    .line 79
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    aget v2, v2, v3

    .line 84
    .line 85
    const/4 v3, 0x1

    .line 86
    if-eq v2, v3, :cond_7

    .line 87
    .line 88
    if-eq v2, v9, :cond_6

    .line 89
    .line 90
    if-eq v2, v8, :cond_5

    .line 91
    .line 92
    const/4 v3, 0x4

    .line 93
    if-eq v2, v3, :cond_4

    .line 94
    .line 95
    const/4 v3, 0x5

    .line 96
    if-ne v2, v3, :cond_3

    .line 97
    .line 98
    invoke-static {}, Lj8/z;->c()Lj8/x;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    :goto_2
    move-object v3, v2

    .line 103
    goto :goto_3

    .line 104
    :cond_3
    new-instance v0, Lai/n;

    .line 105
    .line 106
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 107
    .line 108
    .line 109
    throw v0

    .line 110
    :cond_4
    invoke-static {}, Lj8/z;->b()Lj8/x;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    goto :goto_2

    .line 115
    :cond_5
    invoke-static {}, Lj8/z;->d()Lj8/x;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    goto :goto_2

    .line 120
    :cond_6
    invoke-static {}, Lj8/z;->f()Lj8/x;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    goto :goto_2

    .line 125
    :cond_7
    invoke-static {}, Lj8/z;->e()Lj8/x;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    goto :goto_2

    .line 130
    :goto_3
    invoke-interface {v5, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    :cond_8
    move-object v15, v3

    .line 134
    check-cast v15, Lj8/x;

    .line 135
    .line 136
    invoke-interface {v5}, Lz0/n;->J()V

    .line 137
    .line 138
    .line 139
    iget-object v2, v15, Lj8/x;->a:Lkotlin/Pair;

    .line 140
    .line 141
    iget-object v12, v0, Lk8/c0;->a:Lz0/t0;

    .line 142
    .line 143
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    check-cast v3, Lj8/x;

    .line 148
    .line 149
    if-eqz v3, :cond_9

    .line 150
    .line 151
    iget-object v3, v3, Lj8/x;->a:Lkotlin/Pair;

    .line 152
    .line 153
    goto :goto_4

    .line 154
    :cond_9
    const/4 v3, 0x0

    .line 155
    :goto_4
    invoke-virtual {v2, v3}, Lkotlin/Pair;->equals(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v13

    .line 159
    invoke-virtual {v1}, Lj8/y;->e()I

    .line 160
    .line 161
    .line 162
    move-result v2

    .line 163
    invoke-static {v5, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    const v3, 0x7ee8b78c

    .line 168
    .line 169
    .line 170
    invoke-interface {v5, v3}, Lz0/n;->P(I)V

    .line 171
    .line 172
    .line 173
    invoke-interface {v5, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v3

    .line 177
    invoke-interface {v5, v13}, Lz0/n;->c(Z)Z

    .line 178
    .line 179
    .line 180
    move-result v6

    .line 181
    or-int/2addr v3, v6

    .line 182
    iget-object v14, v0, Lk8/c0;->b:Lw0/p1;

    .line 183
    .line 184
    invoke-interface {v5, v14}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v6

    .line 188
    or-int/2addr v3, v6

    .line 189
    invoke-interface {v5, v15}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v6

    .line 193
    or-int/2addr v3, v6

    .line 194
    iget-object v6, v0, Lk8/c0;->c:LN8/q;

    .line 195
    .line 196
    invoke-interface {v5, v6}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v7

    .line 200
    or-int/2addr v3, v7

    .line 201
    iget-object v7, v0, Lk8/c0;->d:Landroid/content/Context;

    .line 202
    .line 203
    invoke-interface {v5, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v11

    .line 207
    or-int/2addr v3, v11

    .line 208
    invoke-interface {v5, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v11

    .line 212
    or-int/2addr v3, v11

    .line 213
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v11

    .line 217
    if-nez v3, :cond_a

    .line 218
    .line 219
    if-ne v11, v4, :cond_b

    .line 220
    .line 221
    :cond_a
    new-instance v11, Lk8/b0;

    .line 222
    .line 223
    move-object/from16 v18, v1

    .line 224
    .line 225
    move-object/from16 v16, v6

    .line 226
    .line 227
    move-object/from16 v17, v7

    .line 228
    .line 229
    invoke-direct/range {v11 .. v18}, Lk8/b0;-><init>(Lz0/t0;ZLw0/p1;Lj8/x;LN8/q;Landroid/content/Context;Lj8/y;)V

    .line 230
    .line 231
    .line 232
    invoke-interface {v5, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    :cond_b
    move-object v3, v11

    .line 236
    check-cast v3, Loi/a;

    .line 237
    .line 238
    invoke-interface {v5}, Lz0/n;->J()V

    .line 239
    .line 240
    .line 241
    const/4 v4, 0x0

    .line 242
    const/4 v6, 0x0

    .line 243
    const/16 v7, 0x8

    .line 244
    .line 245
    move-object v1, v2

    .line 246
    move v2, v13

    .line 247
    invoke-static/range {v1 .. v7}, Lk8/u0;->a(Ljava/lang/String;ZLoi/a;LO0/i;Lz0/n;II)V

    .line 248
    .line 249
    .line 250
    goto/16 :goto_1

    .line 251
    .line 252
    :cond_c
    :goto_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 253
    .line 254
    return-object v0
.end method
