.class public final Landroidx/navigation/fragment/b$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/A;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/navigation/fragment/b;-><init>(Landroid/content/Context;Landroidx/fragment/app/G;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/navigation/fragment/b$b$a;
    }
.end annotation


# instance fields
.field public final synthetic a:Landroidx/navigation/fragment/b;


# direct methods
.method public constructor <init>(Landroidx/navigation/fragment/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/navigation/fragment/b$b;->a:Landroidx/navigation/fragment/b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final i(Landroidx/lifecycle/C;Landroidx/lifecycle/u$a;)V
    .locals 5

    .line 1
    sget-object v0, Landroidx/navigation/fragment/b$b$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    aget p2, v0, p2

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iget-object v1, p0, Landroidx/navigation/fragment/b$b;->a:Landroidx/navigation/fragment/b;

    .line 11
    .line 12
    if-eq p2, v0, :cond_b

    .line 13
    .line 14
    const/4 v0, 0x2

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eq p2, v0, :cond_8

    .line 17
    .line 18
    const/4 v0, 0x3

    .line 19
    if-eq p2, v0, :cond_4

    .line 20
    .line 21
    const/4 v0, 0x4

    .line 22
    if-eq p2, v0, :cond_0

    .line 23
    .line 24
    goto/16 :goto_3

    .line 25
    .line 26
    :cond_0
    check-cast p1, Landroidx/fragment/app/DialogFragment;

    .line 27
    .line 28
    invoke-virtual {v1}, LO4/S;->b()LO4/U;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    iget-object p2, p2, LO4/U;->f:LQj/l0;

    .line 33
    .line 34
    iget-object p2, p2, LQj/l0;->a:LQj/j0;

    .line 35
    .line 36
    invoke-interface {p2}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    check-cast p2, Ljava/lang/Iterable;

    .line 41
    .line 42
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    :cond_1
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    move-object v3, v0

    .line 57
    check-cast v3, LO4/s;

    .line 58
    .line 59
    iget-object v3, v3, LO4/s;->f:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getTag()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-eqz v3, :cond_1

    .line 70
    .line 71
    move-object v2, v0

    .line 72
    goto :goto_0

    .line 73
    :cond_2
    check-cast v2, LO4/s;

    .line 74
    .line 75
    if-eqz v2, :cond_3

    .line 76
    .line 77
    invoke-virtual {v1}, LO4/S;->b()LO4/U;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-virtual {p2, v2}, LO4/U;->b(LO4/s;)V

    .line 82
    .line 83
    .line 84
    :cond_3
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getLifecycle()Landroidx/lifecycle/u;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {p1, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_4
    check-cast p1, Landroidx/fragment/app/DialogFragment;

    .line 93
    .line 94
    invoke-virtual {p1}, Landroidx/fragment/app/DialogFragment;->requireDialog()Landroid/app/Dialog;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-virtual {p0}, Landroid/app/Dialog;->isShowing()Z

    .line 99
    .line 100
    .line 101
    move-result p0

    .line 102
    if-nez p0, :cond_e

    .line 103
    .line 104
    invoke-virtual {v1}, LO4/S;->b()LO4/U;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    iget-object p0, p0, LO4/U;->e:LQj/l0;

    .line 109
    .line 110
    iget-object p0, p0, LQj/l0;->a:LQj/j0;

    .line 111
    .line 112
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    check-cast p0, Ljava/util/List;

    .line 117
    .line 118
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 119
    .line 120
    .line 121
    move-result p2

    .line 122
    invoke-interface {p0, p2}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    :cond_5
    invoke-interface {p2}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-eqz v0, :cond_6

    .line 131
    .line 132
    invoke-interface {p2}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    check-cast v0, LO4/s;

    .line 137
    .line 138
    iget-object v0, v0, LO4/s;->f:Ljava/lang/String;

    .line 139
    .line 140
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getTag()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    if-eqz v0, :cond_5

    .line 149
    .line 150
    invoke-interface {p2}, Ljava/util/ListIterator;->nextIndex()I

    .line 151
    .line 152
    .line 153
    move-result p2

    .line 154
    goto :goto_1

    .line 155
    :cond_6
    const/4 p2, -0x1

    .line 156
    :goto_1
    invoke-static {p2, p0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    check-cast v0, LO4/s;

    .line 161
    .line 162
    invoke-static {p0}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result p0

    .line 170
    if-nez p0, :cond_7

    .line 171
    .line 172
    invoke-virtual {p1}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    :cond_7
    if-eqz v0, :cond_e

    .line 176
    .line 177
    const/4 p0, 0x0

    .line 178
    invoke-virtual {v1, p2, v0, p0}, Landroidx/navigation/fragment/b;->l(ILO4/s;Z)V

    .line 179
    .line 180
    .line 181
    return-void

    .line 182
    :cond_8
    check-cast p1, Landroidx/fragment/app/DialogFragment;

    .line 183
    .line 184
    invoke-virtual {v1}, LO4/S;->b()LO4/U;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    iget-object p0, p0, LO4/U;->f:LQj/l0;

    .line 189
    .line 190
    iget-object p0, p0, LQj/l0;->a:LQj/j0;

    .line 191
    .line 192
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    check-cast p0, Ljava/lang/Iterable;

    .line 197
    .line 198
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    :cond_9
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 203
    .line 204
    .line 205
    move-result p2

    .line 206
    if-eqz p2, :cond_a

    .line 207
    .line 208
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object p2

    .line 212
    move-object v0, p2

    .line 213
    check-cast v0, LO4/s;

    .line 214
    .line 215
    iget-object v0, v0, LO4/s;->f:Ljava/lang/String;

    .line 216
    .line 217
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getTag()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v3

    .line 221
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    if-eqz v0, :cond_9

    .line 226
    .line 227
    move-object v2, p2

    .line 228
    goto :goto_2

    .line 229
    :cond_a
    check-cast v2, LO4/s;

    .line 230
    .line 231
    if-eqz v2, :cond_e

    .line 232
    .line 233
    invoke-virtual {v1}, LO4/S;->b()LO4/U;

    .line 234
    .line 235
    .line 236
    move-result-object p0

    .line 237
    invoke-virtual {p0, v2}, LO4/U;->b(LO4/s;)V

    .line 238
    .line 239
    .line 240
    return-void

    .line 241
    :cond_b
    check-cast p1, Landroidx/fragment/app/DialogFragment;

    .line 242
    .line 243
    invoke-virtual {v1}, LO4/S;->b()LO4/U;

    .line 244
    .line 245
    .line 246
    move-result-object p0

    .line 247
    iget-object p0, p0, LO4/U;->e:LQj/l0;

    .line 248
    .line 249
    iget-object p0, p0, LQj/l0;->a:LQj/j0;

    .line 250
    .line 251
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object p0

    .line 255
    check-cast p0, Ljava/lang/Iterable;

    .line 256
    .line 257
    instance-of p2, p0, Ljava/util/Collection;

    .line 258
    .line 259
    if-eqz p2, :cond_c

    .line 260
    .line 261
    move-object p2, p0

    .line 262
    check-cast p2, Ljava/util/Collection;

    .line 263
    .line 264
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 265
    .line 266
    .line 267
    move-result p2

    .line 268
    if-eqz p2, :cond_c

    .line 269
    .line 270
    goto :goto_4

    .line 271
    :cond_c
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 272
    .line 273
    .line 274
    move-result-object p0

    .line 275
    :cond_d
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 276
    .line 277
    .line 278
    move-result p2

    .line 279
    if-eqz p2, :cond_f

    .line 280
    .line 281
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object p2

    .line 285
    check-cast p2, LO4/s;

    .line 286
    .line 287
    iget-object p2, p2, LO4/s;->f:Ljava/lang/String;

    .line 288
    .line 289
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getTag()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    move-result p2

    .line 297
    if-eqz p2, :cond_d

    .line 298
    .line 299
    :cond_e
    :goto_3
    return-void

    .line 300
    :cond_f
    :goto_4
    invoke-virtual {p1}, Landroidx/fragment/app/DialogFragment;->dismiss()V

    .line 301
    .line 302
    .line 303
    return-void
.end method
