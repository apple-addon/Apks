.class public final synthetic LFj/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LFj/o;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "it"

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    iget p0, p0, LFj/o;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    const-string p0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    .line 11
    .line 12
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    check-cast p1, Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    check-cast p0, Ljava/lang/String;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-object p0, v0

    .line 27
    :goto_0
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    sget-object v1, Lz1/H;->j:LL0/u;

    .line 36
    .line 37
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_2

    .line 44
    .line 45
    :cond_1
    move-object p1, v0

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    if-eqz p1, :cond_1

    .line 48
    .line 49
    iget-object v1, v1, LL0/u;->b:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v1, Loi/l;

    .line 52
    .line 53
    invoke-interface {v1, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Lz1/S;

    .line 58
    .line 59
    :goto_1
    new-instance v1, Lz1/o$a;

    .line 60
    .line 61
    invoke-direct {v1, p0, p1, v0}, Lz1/o$a;-><init>(Ljava/lang/String;Lz1/S;Lz1/p;)V

    .line 62
    .line 63
    .line 64
    return-object v1

    .line 65
    :pswitch_0
    check-cast p1, Ljava/lang/String;

    .line 66
    .line 67
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    new-instance p0, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    const-string v0, "{\"id\":\""

    .line 73
    .line 74
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string p1, "\",\"type\":\"library-playlists\"}"

    .line 81
    .line 82
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    return-object p0

    .line 90
    :pswitch_1
    check-cast p1, Lgk/z;

    .line 91
    .line 92
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt;->a(Lgk/z;)Lkotlin/Unit;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0

    .line 97
    :pswitch_2
    check-cast p1, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;

    .line 98
    .line 99
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;->a(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    return-object p0

    .line 104
    :pswitch_3
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;

    .line 105
    .line 106
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask;->a(Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;)Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    return-object p0

    .line 111
    :pswitch_4
    check-cast p1, Ljava/lang/Boolean;

    .line 112
    .line 113
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 114
    .line 115
    .line 116
    sget p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 117
    .line 118
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 119
    .line 120
    return-object p0

    .line 121
    :pswitch_5
    check-cast p1, LV/x;

    .line 122
    .line 123
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 124
    .line 125
    const-string p0, "$this$item"

    .line 126
    .line 127
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    const/16 p0, 0xc

    .line 131
    .line 132
    invoke-static {p0}, LGj/a;->b(I)J

    .line 133
    .line 134
    .line 135
    move-result-wide p0

    .line 136
    new-instance v0, LV/c;

    .line 137
    .line 138
    invoke-direct {v0, p0, p1}, LV/c;-><init>(J)V

    .line 139
    .line 140
    .line 141
    return-object v0

    .line 142
    :pswitch_6
    check-cast p1, Lp0/g0;

    .line 143
    .line 144
    invoke-virtual {p1}, Lp0/k;->b()Ljava/lang/Integer;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    if-eqz p0, :cond_3

    .line 149
    .line 150
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 151
    .line 152
    .line 153
    move-result p0

    .line 154
    new-instance v0, LE1/h;

    .line 155
    .line 156
    iget-wide v3, p1, Lp0/k;->f:J

    .line 157
    .line 158
    sget p1, Lz1/W;->c:I

    .line 159
    .line 160
    const-wide v5, 0xffffffffL

    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    and-long/2addr v3, v5

    .line 166
    long-to-int p1, v3

    .line 167
    sub-int/2addr p1, p0

    .line 168
    invoke-direct {v0, p1, v2}, LE1/h;-><init>(II)V

    .line 169
    .line 170
    .line 171
    :cond_3
    return-object v0

    .line 172
    :pswitch_7
    check-cast p1, Landroid/webkit/WebView;

    .line 173
    .line 174
    sget p0, Lcom/apple/android/music/ui/fragment/WebViewFragment;->a:I

    .line 175
    .line 176
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p1}, Landroid/webkit/WebView;->destroy()V

    .line 180
    .line 181
    .line 182
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 183
    .line 184
    return-object p0

    .line 185
    :pswitch_8
    check-cast p1, Lo5/a;

    .line 186
    .line 187
    const-string p0, "_connection"

    .line 188
    .line 189
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    const-string p0, "SELECT DISTINCT work_spec_id FROM SystemIdInfo"

    .line 193
    .line 194
    invoke-interface {p1, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    :try_start_0
    new-instance p1, Ljava/util/ArrayList;

    .line 199
    .line 200
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 201
    .line 202
    .line 203
    :goto_2
    invoke-interface {p0}, Lo5/c;->H0()Z

    .line 204
    .line 205
    .line 206
    move-result v0

    .line 207
    if-eqz v0, :cond_4

    .line 208
    .line 209
    invoke-interface {p0, v2}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 214
    .line 215
    .line 216
    goto :goto_2

    .line 217
    :catchall_0
    move-exception p1

    .line 218
    goto :goto_3

    .line 219
    :cond_4
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 220
    .line 221
    .line 222
    return-object p1

    .line 223
    :goto_3
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 224
    .line 225
    .line 226
    throw p1

    .line 227
    :pswitch_9
    check-cast p1, Ljava/lang/Boolean;

    .line 228
    .line 229
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 230
    .line 231
    .line 232
    move-result p0

    .line 233
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->j(Z)Lkotlin/Unit;

    .line 234
    .line 235
    .line 236
    move-result-object p0

    .line 237
    return-object p0

    .line 238
    :pswitch_a
    check-cast p1, LI/k;

    .line 239
    .line 240
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 241
    .line 242
    return-object p0

    .line 243
    :pswitch_b
    check-cast p1, Ljava/lang/Iterable;

    .line 244
    .line 245
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 249
    .line 250
    .line 251
    move-result-object p0

    .line 252
    return-object p0

    .line 253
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
