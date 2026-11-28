.class public final synthetic LO4/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LO4/v;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LO4/v;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LO4/v;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LO4/v;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v3, p0, LO4/v;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LO4/v;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, LS/t1;

    .line 13
    .line 14
    new-instance p0, LS/H;

    .line 15
    .line 16
    check-cast v3, LS/K;

    .line 17
    .line 18
    invoke-direct {p0, v3, p1}, LS/H;-><init>(LS/t1;LS/t1;)V

    .line 19
    .line 20
    .line 21
    check-cast v2, Lq0/k0;

    .line 22
    .line 23
    iget-object p1, v2, Lq0/k0;->a:Lz0/C0;

    .line 24
    .line 25
    invoke-virtual {p1, p0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0

    .line 31
    :pswitch_0
    check-cast p1, LBa/l0;

    .line 32
    .line 33
    check-cast v2, Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 34
    .line 35
    iget-object p0, v2, Lcom/apple/android/music/common/fragment/MusicContentFragment;->b:Landroid/graphics/drawable/LayerDrawable;

    .line 36
    .line 37
    if-eqz p0, :cond_0

    .line 38
    .line 39
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, p1}, LBa/j0;->c(Landroid/graphics/drawable/LayerDrawable;LBa/l0;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    check-cast v3, Landroid/view/View;

    .line 46
    .line 47
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    const v0, 0x7f06004c

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, v0}, Landroid/content/Context;->getColor(I)I

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    iget-object v0, v2, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 59
    .line 60
    const-string v4, "binding"

    .line 61
    .line 62
    if-eqz v0, :cond_6

    .line 63
    .line 64
    iget-object v0, v0, Lq8/Q4;->Z:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 65
    .line 66
    if-eqz v0, :cond_2

    .line 67
    .line 68
    sget-object v5, LBa/l0;->c:LBa/l0;

    .line 69
    .line 70
    invoke-static {p1, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    if-eqz v5, :cond_1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    iget-object v5, p1, LBa/l0;->b:Loi/a;

    .line 78
    .line 79
    invoke-interface {v5}, Loi/a;->invoke()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    check-cast v5, Ljava/lang/Number;

    .line 84
    .line 85
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    iget-boolean v6, p1, LBa/l0;->a:Z

    .line 90
    .line 91
    invoke-static {p0, v5, v6}, Lcom/apple/android/music/utils/F;->a(IIZ)I

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    :goto_0
    invoke-static {p0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    invoke-virtual {v0, p0}, Luf/j;->setItemActiveIndicatorColor(Landroid/content/res/ColorStateList;)V

    .line 100
    .line 101
    .line 102
    :cond_2
    iget-object p0, v2, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 103
    .line 104
    if-eqz p0, :cond_5

    .line 105
    .line 106
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    sget-object v1, LBa/l0;->c:LBa/l0;

    .line 111
    .line 112
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-eqz v1, :cond_3

    .line 117
    .line 118
    const p1, 0x7f060400

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_3
    iget-boolean p1, p1, LBa/l0;->a:Z

    .line 123
    .line 124
    if-eqz p1, :cond_4

    .line 125
    .line 126
    const p1, 0x7f060401

    .line 127
    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_4
    const p1, 0x7f060402

    .line 131
    .line 132
    .line 133
    :goto_1
    invoke-static {v0, p1}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-virtual {p0, p1}, Lq8/Q4;->o0(Landroid/content/res/ColorStateList;)V

    .line 138
    .line 139
    .line 140
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 141
    .line 142
    return-object p0

    .line 143
    :cond_5
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    throw v1

    .line 147
    :cond_6
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    throw v1

    .line 151
    :pswitch_1
    check-cast p1, LO4/M;

    .line 152
    .line 153
    const-string p0, "$this$navOptions"

    .line 154
    .line 155
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 159
    .line 160
    iget-object p0, p1, LO4/M;->a:LO4/L$a;

    .line 161
    .line 162
    const/4 v4, 0x0

    .line 163
    iput v4, p0, LO4/L$a;->f:I

    .line 164
    .line 165
    iput v4, p0, LO4/L$a;->g:I

    .line 166
    .line 167
    const/4 v4, -0x1

    .line 168
    iput v4, p0, LO4/L$a;->h:I

    .line 169
    .line 170
    iput v4, p0, LO4/L$a;->i:I

    .line 171
    .line 172
    check-cast v2, LO4/G;

    .line 173
    .line 174
    instance-of p0, v2, LO4/H;

    .line 175
    .line 176
    if-eqz p0, :cond_a

    .line 177
    .line 178
    sget p0, LO4/G;->f:I

    .line 179
    .line 180
    invoke-static {v2}, LO4/G$a;->b(LO4/G;)LFj/i;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    invoke-interface {p0}, LFj/i;->iterator()Ljava/util/Iterator;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    :cond_7
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 189
    .line 190
    .line 191
    move-result v2

    .line 192
    move-object v4, v3

    .line 193
    check-cast v4, LO4/w;

    .line 194
    .line 195
    if-eqz v2, :cond_9

    .line 196
    .line 197
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v2

    .line 201
    check-cast v2, LO4/G;

    .line 202
    .line 203
    iget-object v4, v4, LO4/w;->b:LR4/m;

    .line 204
    .line 205
    invoke-virtual {v4}, LR4/m;->f()LO4/G;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    if-eqz v4, :cond_8

    .line 210
    .line 211
    iget-object v4, v4, LO4/G;->c:LO4/H;

    .line 212
    .line 213
    goto :goto_2

    .line 214
    :cond_8
    move-object v4, v1

    .line 215
    :goto_2
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    move-result v2

    .line 219
    if-eqz v2, :cond_7

    .line 220
    .line 221
    goto :goto_3

    .line 222
    :cond_9
    sget p0, LO4/H;->h:I

    .line 223
    .line 224
    iget-object p0, v4, LO4/w;->b:LR4/m;

    .line 225
    .line 226
    invoke-virtual {p0}, LR4/m;->g()LO4/H;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    invoke-static {p0}, LO4/H$a;->a(LO4/H;)LO4/G;

    .line 231
    .line 232
    .line 233
    move-result-object p0

    .line 234
    iget-object p0, p0, LO4/G;->b:LR4/o;

    .line 235
    .line 236
    iget p0, p0, LR4/o;->e:I

    .line 237
    .line 238
    iput p0, p1, LO4/M;->d:I

    .line 239
    .line 240
    new-instance p0, LO1/q;

    .line 241
    .line 242
    invoke-direct {p0, v0}, LO1/q;-><init>(I)V

    .line 243
    .line 244
    .line 245
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 246
    .line 247
    iput-boolean v0, p1, LO4/M;->e:Z

    .line 248
    .line 249
    :cond_a
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 250
    .line 251
    return-object p0

    .line 252
    nop

    .line 253
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
