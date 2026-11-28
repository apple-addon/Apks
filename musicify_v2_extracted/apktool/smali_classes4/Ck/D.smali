.class public final synthetic LCk/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LCk/D;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LCk/D;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object v3, p0, LCk/D;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LCk/D;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v3, Lx0/v;

    .line 12
    .line 13
    iget-object p0, v3, Lx0/v;->l:Lz0/C0;

    .line 14
    .line 15
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-nez p0, :cond_4

    .line 20
    .line 21
    iget-object p0, v3, Lx0/v;->j:Lz0/z0;

    .line 22
    .line 23
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget-object v4, v3, Lx0/v;->g:Lz0/C0;

    .line 32
    .line 33
    if-nez v0, :cond_3

    .line 34
    .line 35
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v3}, Lx0/v;->e()Lx0/V;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-interface {v3, v0}, Lx0/V;->c(Ljava/lang/Object;)F

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    cmpg-float v5, v4, p0

    .line 48
    .line 49
    if-nez v5, :cond_0

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-eqz v4, :cond_1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    if-gez v5, :cond_2

    .line 60
    .line 61
    invoke-interface {v3, p0, v1}, Lx0/V;->a(FZ)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    if-nez p0, :cond_4

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    invoke-interface {v3, p0, v2}, Lx0/V;->a(FZ)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    if-nez p0, :cond_4

    .line 73
    .line 74
    :goto_0
    move-object p0, v0

    .line 75
    goto :goto_1

    .line 76
    :cond_3
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    :cond_4
    :goto_1
    return-object p0

    .line 81
    :pswitch_0
    check-cast v3, Loi/a;

    .line 82
    .line 83
    invoke-interface {v3}, Loi/a;->invoke()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    check-cast p0, Ljava/lang/Number;

    .line 88
    .line 89
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    const/4 v0, 0x0

    .line 94
    cmpg-float v1, p0, v0

    .line 95
    .line 96
    if-gez v1, :cond_5

    .line 97
    .line 98
    move p0, v0

    .line 99
    :cond_5
    const/high16 v0, 0x3f800000    # 1.0f

    .line 100
    .line 101
    cmpl-float v1, p0, v0

    .line 102
    .line 103
    if-lez v1, :cond_6

    .line 104
    .line 105
    move p0, v0

    .line 106
    :cond_6
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    return-object p0

    .line 111
    :pswitch_1
    check-cast v3, Lz0/t0;

    .line 112
    .line 113
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    check-cast p0, Lla/d;

    .line 118
    .line 119
    iget-object p0, p0, Lla/d;->p:LCk/e0;

    .line 120
    .line 121
    invoke-virtual {p0}, LCk/e0;->invoke()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0

    .line 127
    :pswitch_2
    new-instance p0, Landroid/view/inputmethod/BaseInputConnection;

    .line 128
    .line 129
    check-cast v3, Ll0/C0;

    .line 130
    .line 131
    iget-object v0, v3, Ll0/C0;->a:Landroid/view/View;

    .line 132
    .line 133
    invoke-direct {p0, v0, v2}, Landroid/view/inputmethod/BaseInputConnection;-><init>(Landroid/view/View;Z)V

    .line 134
    .line 135
    .line 136
    return-object p0

    .line 137
    :pswitch_3
    check-cast v3, Lfk/b0;

    .line 138
    .line 139
    iget-object p0, v3, Lfk/b0;->b:Lfk/C;

    .line 140
    .line 141
    if-eqz p0, :cond_7

    .line 142
    .line 143
    invoke-interface {p0}, Lfk/C;->typeParametersSerializers()[Lbk/c;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    if-eqz p0, :cond_7

    .line 148
    .line 149
    new-instance v0, Ljava/util/ArrayList;

    .line 150
    .line 151
    array-length v3, p0

    .line 152
    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 153
    .line 154
    .line 155
    array-length v3, p0

    .line 156
    :goto_2
    if-ge v2, v3, :cond_7

    .line 157
    .line 158
    aget-object v4, p0, v2

    .line 159
    .line 160
    invoke-interface {v4}, Lbk/j;->getDescriptor()Ldk/e;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    add-int/2addr v2, v1

    .line 168
    goto :goto_2

    .line 169
    :cond_7
    invoke-static {v0}, Lfk/a0;->b(Ljava/util/List;)[Ldk/e;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    return-object p0

    .line 174
    :pswitch_4
    sget p0, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;->b:I

    .line 175
    .line 176
    check-cast v3, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;

    .line 177
    .line 178
    invoke-virtual {v3}, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;->s1()Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    invoke-virtual {p0, v2}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->setEditMode(Z)V

    .line 183
    .line 184
    .line 185
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 186
    .line 187
    return-object p0

    .line 188
    :pswitch_5
    check-cast v3, Lcom/apple/android/music/library2/J;

    .line 189
    .line 190
    invoke-interface {v3}, Lcom/apple/android/music/library2/J;->Z0()V

    .line 191
    .line 192
    .line 193
    invoke-interface {v3}, Lcom/apple/android/music/library2/J;->u()V

    .line 194
    .line 195
    .line 196
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 197
    .line 198
    return-object p0

    .line 199
    :pswitch_6
    check-cast v3, LL0/r;

    .line 200
    .line 201
    iget-object p0, v3, LL0/r;->c:Lk5/d;

    .line 202
    .line 203
    if-eqz p0, :cond_9

    .line 204
    .line 205
    new-array v1, v2, [Lkotlin/Pair;

    .line 206
    .line 207
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    check-cast v1, [Lkotlin/Pair;

    .line 212
    .line 213
    invoke-static {v1}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    invoke-virtual {p0, v1}, Lk5/d;->b(Landroid/os/Bundle;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v1}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 221
    .line 222
    .line 223
    move-result p0

    .line 224
    if-eqz p0, :cond_8

    .line 225
    .line 226
    goto :goto_3

    .line 227
    :cond_8
    move-object v0, v1

    .line 228
    :cond_9
    :goto_3
    return-object v0

    .line 229
    :pswitch_7
    check-cast v3, LCk/K;

    .line 230
    .line 231
    iget-object p0, v3, LCk/K;->a:LCk/n;

    .line 232
    .line 233
    invoke-interface {p0}, LCk/n;->n0()LCk/m;

    .line 234
    .line 235
    .line 236
    move-result-object p0

    .line 237
    return-object p0

    .line 238
    nop

    .line 239
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
