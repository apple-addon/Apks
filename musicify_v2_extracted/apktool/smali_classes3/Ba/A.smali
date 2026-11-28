.class public final synthetic LBa/A;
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
    iput p2, p0, LBa/A;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LBa/A;->b:Ljava/lang/Object;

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
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LBa/A;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LBa/A;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Lm0/q;

    .line 11
    .line 12
    iget-object p0, v2, Lm0/q;->a:Ll0/m1;

    .line 13
    .line 14
    iget-object v2, p0, Ll0/m1;->b:Lb0/b1;

    .line 15
    .line 16
    sget-object v3, Ln0/c;->MergeIfPossible:Ln0/c;

    .line 17
    .line 18
    iget-object p0, p0, Ll0/m1;->a:Lk0/e;

    .line 19
    .line 20
    iget-object v4, p0, Lk0/e;->b:Lk0/a;

    .line 21
    .line 22
    invoke-virtual {v4}, Lk0/a;->a()Ll0/n;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    invoke-virtual {v4}, Ll0/n;->b()V

    .line 27
    .line 28
    .line 29
    iget-object v4, p0, Lk0/e;->b:Lk0/a;

    .line 30
    .line 31
    iget-object v5, v4, Lk0/a;->b:Ll0/E0;

    .line 32
    .line 33
    invoke-virtual {v5}, Ll0/E0;->length()I

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    invoke-static {v4, v1, v5}, LRe/M;->g(Lk0/a;II)V

    .line 38
    .line 39
    .line 40
    invoke-static {p0, v2, v0, v3}, Lk0/e;->a(Lk0/e;Lb0/b1;ZLn0/c;)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0

    .line 46
    :pswitch_0
    check-cast v2, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;

    .line 47
    .line 48
    invoke-static {v2}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->a(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;)Lfb/f;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :pswitch_1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    const-string v0, "unblockProfile failed for profileId="

    .line 56
    .line 57
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    check-cast v2, Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0

    .line 70
    :pswitch_2
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 71
    .line 72
    check-cast v2, Loi/l;

    .line 73
    .line 74
    invoke-interface {v2, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0

    .line 80
    :pswitch_3
    sget p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->Y:I

    .line 81
    .line 82
    check-cast v2, Lcom/apple/android/music/settings2/fragment/SettingsFragment;

    .line 83
    .line 84
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    iget-object v6, v2, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->d:LO4/L;

    .line 89
    .line 90
    const/4 v7, 0x0

    .line 91
    const v4, 0x7f0a09c3

    .line 92
    .line 93
    .line 94
    const/4 v5, 0x0

    .line 95
    const/16 v8, 0xa

    .line 96
    .line 97
    invoke-static/range {v3 .. v8}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 98
    .line 99
    .line 100
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    .line 102
    return-object p0

    .line 103
    :pswitch_4
    sget p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->u0:I

    .line 104
    .line 105
    new-instance p0, Lic/a;

    .line 106
    .line 107
    check-cast v2, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 108
    .line 109
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-direct {p0, v0}, Lic/a;-><init>(Landroidx/fragment/app/t;)V

    .line 114
    .line 115
    .line 116
    return-object p0

    .line 117
    :pswitch_5
    sget p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->n0:I

    .line 118
    .line 119
    new-instance p0, Landroid/os/Handler;

    .line 120
    .line 121
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-direct {p0, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 126
    .line 127
    .line 128
    new-instance v0, Lcom/apple/android/music/player2/FullScreenVideoActivity$k;

    .line 129
    .line 130
    check-cast v2, Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 131
    .line 132
    invoke-direct {v0, v2, p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity$k;-><init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;Landroid/os/Handler;)V

    .line 133
    .line 134
    .line 135
    return-object v0

    .line 136
    :pswitch_6
    sget p0, Lb9/x;->j:I

    .line 137
    .line 138
    check-cast v2, Lb9/x;

    .line 139
    .line 140
    invoke-virtual {v2}, Lb9/b;->x1()V

    .line 141
    .line 142
    .line 143
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 144
    .line 145
    return-object p0

    .line 146
    :pswitch_7
    check-cast v2, LK/p1;

    .line 147
    .line 148
    iget-object p0, v2, LK/p1;->a:Lz0/A0;

    .line 149
    .line 150
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 151
    .line 152
    .line 153
    move-result p0

    .line 154
    if-lez p0, :cond_0

    .line 155
    .line 156
    goto :goto_0

    .line 157
    :cond_0
    move v0, v1

    .line 158
    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    return-object p0

    .line 163
    :pswitch_8
    check-cast v2, LG5/g;

    .line 164
    .line 165
    iget-object p0, v2, LG5/g;->a:Ljava/lang/ClassLoader;

    .line 166
    .line 167
    const-string v3, "androidx.window.extensions.layout.SupportedWindowFeatures"

    .line 168
    .line 169
    invoke-virtual {p0, v3}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    const-string v3, "loadClass(...)"

    .line 174
    .line 175
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    new-array v4, v1, [Ljava/lang/Class;

    .line 179
    .line 180
    const-string v5, "getDisplayFoldFeatures"

    .line 181
    .line 182
    invoke-virtual {p0, v5, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    invoke-virtual {p0}, Ljava/lang/reflect/Method;->getGenericReturnType()Ljava/lang/reflect/Type;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    const-string v5, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType"

    .line 191
    .line 192
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    check-cast v4, Ljava/lang/reflect/ParameterizedType;

    .line 196
    .line 197
    invoke-interface {v4}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    .line 198
    .line 199
    .line 200
    move-result-object v4

    .line 201
    aget-object v4, v4, v1

    .line 202
    .line 203
    const-string v5, "null cannot be cast to non-null type java.lang.Class<*>"

    .line 204
    .line 205
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    check-cast v4, Ljava/lang/Class;

    .line 209
    .line 210
    invoke-virtual {p0}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 211
    .line 212
    .line 213
    move-result v5

    .line 214
    invoke-static {v5}, Ljava/lang/reflect/Modifier;->isPublic(I)Z

    .line 215
    .line 216
    .line 217
    move-result v5

    .line 218
    if-eqz v5, :cond_1

    .line 219
    .line 220
    const-class v5, Ljava/util/List;

    .line 221
    .line 222
    invoke-virtual {p0}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    invoke-virtual {p0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result p0

    .line 230
    if-eqz p0, :cond_1

    .line 231
    .line 232
    iget-object p0, v2, LG5/g;->a:Ljava/lang/ClassLoader;

    .line 233
    .line 234
    const-string v2, "androidx.window.extensions.layout.DisplayFoldFeature"

    .line 235
    .line 236
    invoke-virtual {p0, v2}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 237
    .line 238
    .line 239
    move-result-object p0

    .line 240
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v4, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    move-result p0

    .line 247
    if-eqz p0, :cond_1

    .line 248
    .line 249
    goto :goto_1

    .line 250
    :cond_1
    move v0, v1

    .line 251
    :goto_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 252
    .line 253
    .line 254
    move-result-object p0

    .line 255
    return-object p0

    .line 256
    :pswitch_9
    check-cast v2, LBa/C$d;

    .line 257
    .line 258
    iget-object p0, v2, LBa/C$d;->d:Loi/l;

    .line 259
    .line 260
    if-eqz p0, :cond_2

    .line 261
    .line 262
    const/4 v0, 0x0

    .line 263
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 267
    .line 268
    return-object p0

    .line 269
    :pswitch_data_0
    .packed-switch 0x0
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
