.class public final synthetic LBa/J;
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
    iput p2, p0, LBa/J;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LBa/J;->b:Ljava/lang/Object;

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
    iget v3, p0, LBa/J;->a:I

    .line 5
    .line 6
    packed-switch v3, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, LBa/J;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Lw0/N4;

    .line 12
    .line 13
    invoke-interface {p0}, Lw0/N4;->dismiss()V

    .line 14
    .line 15
    .line 16
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 17
    .line 18
    return-object p0

    .line 19
    :pswitch_0
    iget-object p0, p0, LBa/J;->b:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p0, Lla/a;

    .line 22
    .line 23
    invoke-static {p0}, Lla/a;->e(Lla/a;)Lm7/d;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :pswitch_1
    iget-object p0, p0, LBa/J;->b:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p0, Ll0/t;

    .line 31
    .line 32
    iget-object p0, p0, Ll0/t;->Y:Lp0/p0;

    .line 33
    .line 34
    invoke-virtual {p0, v1}, Lp0/p0;->d(Z)LNj/J0;

    .line 35
    .line 36
    .line 37
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 38
    .line 39
    return-object p0

    .line 40
    :pswitch_2
    iget-object p0, p0, LBa/J;->b:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, Loi/a;

    .line 43
    .line 44
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    .line 49
    return-object p0

    .line 50
    :pswitch_3
    sget-object v1, Ldk/j$d;->a:Ldk/j$d;

    .line 51
    .line 52
    new-array v0, v0, [Ldk/e;

    .line 53
    .line 54
    new-instance v2, LCk/v;

    .line 55
    .line 56
    iget-object p0, p0, LBa/J;->b:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast p0, Lfk/Z;

    .line 59
    .line 60
    const/4 v3, 0x7

    .line 61
    invoke-direct {v2, p0, v3}, LCk/v;-><init>(Ljava/lang/Object;I)V

    .line 62
    .line 63
    .line 64
    const-string p0, "kotlin.Unit"

    .line 65
    .line 66
    invoke-static {p0, v1, v0, v2}, Ldk/h;->c(Ljava/lang/String;Ldk/i;[Ldk/e;Loi/l;)Ldk/f;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    return-object p0

    .line 71
    :pswitch_4
    sget v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->Y:I

    .line 72
    .line 73
    iget-object p0, p0, LBa/J;->b:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;

    .line 76
    .line 77
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iget-object v3, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->d:LO4/L;

    .line 82
    .line 83
    const/4 v4, 0x0

    .line 84
    const v1, 0x7f0a09b8

    .line 85
    .line 86
    .line 87
    const/4 v2, 0x0

    .line 88
    const/16 v5, 0xa

    .line 89
    .line 90
    invoke-static/range {v0 .. v5}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 91
    .line 92
    .line 93
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    .line 95
    return-object p0

    .line 96
    :pswitch_5
    iget-object p0, p0, LBa/J;->b:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast p0, Lcom/apple/android/music/radio2/RadioViewModel;

    .line 99
    .line 100
    invoke-static {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->b(Lcom/apple/android/music/radio2/RadioViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    return-object p0

    .line 105
    :pswitch_6
    const-string v0, "audio"

    .line 106
    .line 107
    iget-object p0, p0, LBa/J;->b:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 110
    .line 111
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    instance-of v3, v0, Landroid/media/AudioManager;

    .line 116
    .line 117
    if-eqz v3, :cond_0

    .line 118
    .line 119
    move-object v2, v0

    .line 120
    check-cast v2, Landroid/media/AudioManager;

    .line 121
    .line 122
    :cond_0
    if-eqz v2, :cond_1

    .line 123
    .line 124
    const/4 v0, 0x3

    .line 125
    const/16 v3, 0x65

    .line 126
    .line 127
    invoke-virtual {v2, v0, v3, v1}, Landroid/media/AudioManager;->adjustStreamVolume(III)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0, v2}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->T(Landroid/media/AudioManager;)V

    .line 131
    .line 132
    .line 133
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->resetFadePlayerControlsJob()V

    .line 138
    .line 139
    .line 140
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 141
    .line 142
    return-object p0

    .line 143
    :pswitch_7
    iget-object p0, p0, LBa/J;->b:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast p0, LZ2/j0;

    .line 146
    .line 147
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 148
    .line 149
    .line 150
    sget-object v1, LZ2/j0;->d:LZ2/j0$a;

    .line 151
    .line 152
    monitor-enter v1

    .line 153
    :try_start_0
    sget-object v3, LZ2/j0;->f:LK2/i;

    .line 154
    .line 155
    if-nez v3, :cond_4

    .line 156
    .line 157
    iget-object v3, p0, LZ2/j0;->a:Landroid/content/Context;

    .line 158
    .line 159
    const-string v4, "GlanceAppWidgetManager"

    .line 160
    .line 161
    invoke-static {v3, v4}, LJc/a;->d(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 166
    .line 167
    .line 168
    move-result v4

    .line 169
    if-eqz v4, :cond_2

    .line 170
    .line 171
    move-object v2, v3

    .line 172
    :cond_2
    if-eqz v2, :cond_3

    .line 173
    .line 174
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    .line 175
    .line 176
    .line 177
    goto :goto_0

    .line 178
    :catchall_0
    move-exception v0

    .line 179
    move-object p0, v0

    .line 180
    goto :goto_1

    .line 181
    :cond_3
    :goto_0
    iget-object p0, p0, LZ2/j0;->a:Landroid/content/Context;

    .line 182
    .line 183
    sget-object v2, LZ2/j0;->e:LN2/c;

    .line 184
    .line 185
    sget-object v3, LZ2/j0$a;->a:[Lvi/l;

    .line 186
    .line 187
    aget-object v0, v3, v0

    .line 188
    .line 189
    invoke-virtual {v2, p0, v0}, LN2/c;->a(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    move-object v3, p0

    .line 194
    check-cast v3, LK2/i;

    .line 195
    .line 196
    sput-object v3, LZ2/j0;->f:LK2/i;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 197
    .line 198
    :cond_4
    monitor-exit v1

    .line 199
    return-object v3

    .line 200
    :goto_1
    monitor-exit v1

    .line 201
    throw p0

    .line 202
    :pswitch_8
    iget-object p0, p0, LBa/J;->b:Ljava/lang/Object;

    .line 203
    .line 204
    check-cast p0, LSb/S0;

    .line 205
    .line 206
    invoke-virtual {p0}, LSb/S0;->d()V

    .line 207
    .line 208
    .line 209
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 210
    .line 211
    return-object p0

    .line 212
    :pswitch_9
    sget-object v0, LK/a1;->a:Lz0/J;

    .line 213
    .line 214
    iget-object p0, p0, LBa/J;->b:Ljava/lang/Object;

    .line 215
    .line 216
    check-cast p0, LK/s1;

    .line 217
    .line 218
    invoke-static {p0, v0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    check-cast v0, LK/Y0;

    .line 223
    .line 224
    iput-object v0, p0, LK/s1;->c0:LK/Y0;

    .line 225
    .line 226
    if-eqz v0, :cond_5

    .line 227
    .line 228
    invoke-interface {v0}, LK/Y0;->a()LK/k;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    :cond_5
    iput-object v2, p0, LK/s1;->d0:LK/X0;

    .line 233
    .line 234
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 235
    .line 236
    return-object p0

    .line 237
    :pswitch_a
    iget-object p0, p0, LBa/J;->b:Ljava/lang/Object;

    .line 238
    .line 239
    check-cast p0, LG5/g;

    .line 240
    .line 241
    invoke-static {p0}, LG5/g;->e(LG5/g;)Z

    .line 242
    .line 243
    .line 244
    move-result p0

    .line 245
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 246
    .line 247
    .line 248
    move-result-object p0

    .line 249
    return-object p0

    .line 250
    :pswitch_b
    iget-object p0, p0, LBa/J;->b:Ljava/lang/Object;

    .line 251
    .line 252
    check-cast p0, LU/L;

    .line 253
    .line 254
    invoke-virtual {p0}, LU/L;->h()I

    .line 255
    .line 256
    .line 257
    move-result p0

    .line 258
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 259
    .line 260
    .line 261
    move-result-object p0

    .line 262
    return-object p0

    .line 263
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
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
