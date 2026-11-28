.class public final synthetic LSa/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LSa/G;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    .line 1
    iget p0, p0, LSa/G;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0

    .line 11
    :pswitch_0
    new-instance v0, Llb/b$b;

    .line 12
    .line 13
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    iget-object p0, p0, LP8/a;->c:Lai/t;

    .line 18
    .line 19
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, LQ8/a;

    .line 24
    .line 25
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    new-instance v1, Lcom/apple/android/music/foothill/impl/c;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    const-string v2, "StoreApi"

    .line 38
    .line 39
    invoke-virtual {p0, v2}, LP8/a;->b(Ljava/lang/String;)Lcom/apple/android/music/foothill/impl/e;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    iget-object p0, p0, LP8/a;->c:Lai/t;

    .line 48
    .line 49
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    check-cast p0, LQ8/a;

    .line 54
    .line 55
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    new-instance v3, Lcom/apple/android/music/foothill/impl/a;

    .line 59
    .line 60
    iget-object p0, p0, LQ8/a;->a:Lg7/d;

    .line 61
    .line 62
    const-string v4, "connector"

    .line 63
    .line 64
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 68
    .line 69
    .line 70
    new-instance v4, LQ9/f;

    .line 71
    .line 72
    const/4 v5, 0x4

    .line 73
    invoke-direct {v4, v3, v5}, LQ9/f;-><init>(Ljava/lang/Object;I)V

    .line 74
    .line 75
    .line 76
    invoke-static {v4}, Lai/l;->b(Loi/a;)Lai/t;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    invoke-virtual {v4}, Lai/t;->getValue()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    check-cast v4, Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {p0}, Lg7/d;->b()Ljava/io/File;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    sget-object v4, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 95
    .line 96
    invoke-virtual {v4, p0}, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;->ADISetProvisioningPath(Ljava/lang/String;)I

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    invoke-static {v5}, LH1/a;->n(I)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v4, p0}, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;->ADILoadLibraryWithPath(Ljava/lang/String;)I

    .line 104
    .line 105
    .line 106
    move-result v5

    .line 107
    invoke-static {v5}, LH1/a;->n(I)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v4, p0}, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;->ADISetProvisioningPath(Ljava/lang/String;)I

    .line 111
    .line 112
    .line 113
    move-result p0

    .line 114
    invoke-static {p0}, LH1/a;->n(I)V

    .line 115
    .line 116
    .line 117
    new-instance v4, Lob/b;

    .line 118
    .line 119
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    iget-object p0, p0, LP8/a;->c:Lai/t;

    .line 124
    .line 125
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    check-cast p0, LQ8/a;

    .line 130
    .line 131
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    new-instance v5, Lcom/apple/android/music/foothill/impl/b;

    .line 135
    .line 136
    iget-object v6, p0, LQ8/a;->a:Lg7/d;

    .line 137
    .line 138
    iget-object p0, p0, LQ8/a;->b:Lee/j;

    .line 139
    .line 140
    const-string v7, "StoreApi-Basic"

    .line 141
    .line 142
    invoke-direct {v5, v7, v6, p0}, Lcom/apple/android/music/foothill/impl/b;-><init>(Ljava/lang/String;Lg7/d;Lee/j;)V

    .line 143
    .line 144
    .line 145
    sget-object p0, Lob/b$a;->Basic:Lob/b$a;

    .line 146
    .line 147
    invoke-direct {v4, v5, p0}, Lob/b;-><init>(Lcom/apple/android/music/foothill/impl/b;Lob/b$a;)V

    .line 148
    .line 149
    .line 150
    new-instance v5, Lob/b;

    .line 151
    .line 152
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    iget-object p0, p0, LP8/a;->c:Lai/t;

    .line 157
    .line 158
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    check-cast p0, LQ8/a;

    .line 163
    .line 164
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 165
    .line 166
    .line 167
    new-instance v6, Lcom/apple/android/music/foothill/impl/b;

    .line 168
    .line 169
    iget-object v7, p0, LQ8/a;->a:Lg7/d;

    .line 170
    .line 171
    iget-object p0, p0, LQ8/a;->b:Lee/j;

    .line 172
    .line 173
    const-string v8, "StoreApi-Full"

    .line 174
    .line 175
    invoke-direct {v6, v8, v7, p0}, Lcom/apple/android/music/foothill/impl/b;-><init>(Ljava/lang/String;Lg7/d;Lee/j;)V

    .line 176
    .line 177
    .line 178
    sget-object p0, Lob/b$a;->Full:Lob/b$a;

    .line 179
    .line 180
    invoke-direct {v5, v6, p0}, Lob/b;-><init>(Lcom/apple/android/music/foothill/impl/b;Lob/b$a;)V

    .line 181
    .line 182
    .line 183
    invoke-direct/range {v0 .. v5}, Llb/b$b;-><init>(Lcom/apple/android/music/foothill/impl/c;Lcom/apple/android/music/foothill/impl/e;Lcom/apple/android/music/foothill/impl/a;Lob/b;Lob/b;)V

    .line 184
    .line 185
    .line 186
    return-object v0

    .line 187
    :pswitch_1
    const-string p0, "Error fetching follow requests"

    .line 188
    .line 189
    return-object p0

    .line 190
    :pswitch_2
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->u()Ljava/util/Map;

    .line 191
    .line 192
    .line 193
    move-result-object p0

    .line 194
    return-object p0

    .line 195
    :pswitch_3
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->b()Landroidx/lifecycle/MediatorLiveData;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    return-object p0

    .line 200
    :pswitch_4
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->a()Ljava/util/Set;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    return-object p0

    .line 205
    :pswitch_5
    sget p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->d0:I

    .line 206
    .line 207
    new-instance p0, Lh8/a;

    .line 208
    .line 209
    const v0, 0x7f0a063c

    .line 210
    .line 211
    .line 212
    const v1, 0x7f0a00d2

    .line 213
    .line 214
    .line 215
    const v2, 0x7f0a063b

    .line 216
    .line 217
    .line 218
    invoke-direct {p0, v2, v0, v1}, Lh8/a;-><init>(III)V

    .line 219
    .line 220
    .line 221
    filled-new-array {p0}, [Lh8/a;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    invoke-static {p0}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    return-object p0

    .line 230
    :pswitch_6
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->h()Landroidx/lifecycle/MutableLiveData;

    .line 231
    .line 232
    .line 233
    move-result-object p0

    .line 234
    return-object p0

    .line 235
    :pswitch_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 236
    .line 237
    return-object p0

    .line 238
    :pswitch_8
    sget p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment;->f:I

    .line 239
    .line 240
    const-string p0, ""

    .line 241
    .line 242
    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    return-object p0

    .line 247
    :pswitch_9
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->u()Lkotlin/Unit;

    .line 248
    .line 249
    .line 250
    move-result-object p0

    .line 251
    return-object p0

    .line 252
    nop

    .line 253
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
