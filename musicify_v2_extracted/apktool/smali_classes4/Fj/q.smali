.class public final synthetic LFj/q;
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
    iput p1, p0, LFj/q;->a:I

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
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    iget p0, p0, LFj/q;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    const-string p0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"

    .line 10
    .line 11
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    check-cast p1, Ljava/util/List;

    .line 15
    .line 16
    new-instance p0, LK1/f;

    .line 17
    .line 18
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    sget v3, LK1/f$a;->b:F

    .line 23
    .line 24
    sget-object v3, Lz1/H;->D:Lz1/I;

    .line 25
    .line 26
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    iget-object v3, v3, Lz1/I;->b:Loi/l;

    .line 34
    .line 35
    invoke-interface {v3, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, LK1/f$a;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move-object v2, v1

    .line 43
    :goto_0
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    sget-object v3, Lz1/H;->E:Lz1/I;

    .line 51
    .line 52
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    if-eqz v0, :cond_1

    .line 56
    .line 57
    iget-object v3, v3, Lz1/I;->b:Loi/l;

    .line 58
    .line 59
    invoke-interface {v3, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, LK1/f$c;

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_1
    move-object v0, v1

    .line 67
    :goto_1
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    const/4 v3, 0x2

    .line 71
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    sget-object v3, Lz1/H;->F:Lz1/I;

    .line 76
    .line 77
    invoke-static {p1, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    if-eqz p1, :cond_2

    .line 81
    .line 82
    iget-object v1, v3, Lz1/I;->b:Loi/l;

    .line 83
    .line 84
    invoke-interface {v1, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    move-object v1, p1

    .line 89
    check-cast v1, LK1/f$b;

    .line 90
    .line 91
    :cond_2
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    iget p1, v2, LK1/f$a;->a:F

    .line 95
    .line 96
    iget v0, v0, LK1/f$c;->a:I

    .line 97
    .line 98
    iget v1, v1, LK1/f$b;->a:I

    .line 99
    .line 100
    invoke-direct {p0, p1, v0, v1}, LK1/f;-><init>(FII)V

    .line 101
    .line 102
    .line 103
    return-object p0

    .line 104
    :pswitch_0
    check-cast p1, Ljava/util/Map$Entry;

    .line 105
    .line 106
    const-string p0, "<destruct>"

    .line 107
    .line 108
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    check-cast p0, Ljava/lang/String;

    .line 116
    .line 117
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    instance-of v0, p1, Ljava/lang/Boolean;

    .line 122
    .line 123
    const-string v1, "\""

    .line 124
    .line 125
    if-nez v0, :cond_5

    .line 126
    .line 127
    instance-of v0, p1, Ljava/lang/Number;

    .line 128
    .line 129
    if-eqz v0, :cond_3

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_3
    instance-of v0, p1, Ljava/util/List;

    .line 133
    .line 134
    if-eqz v0, :cond_4

    .line 135
    .line 136
    move-object v2, p1

    .line 137
    check-cast v2, Ljava/lang/Iterable;

    .line 138
    .line 139
    new-instance v6, LVb/N;

    .line 140
    .line 141
    const/4 p1, 0x5

    .line 142
    invoke-direct {v6, p1}, LVb/N;-><init>(I)V

    .line 143
    .line 144
    .line 145
    const-string v4, "["

    .line 146
    .line 147
    const-string v5, "]"

    .line 148
    .line 149
    const/4 v3, 0x0

    .line 150
    const/16 v7, 0x19

    .line 151
    .line 152
    invoke-static/range {v2 .. v7}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    goto :goto_3

    .line 157
    :cond_4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 158
    .line 159
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    goto :goto_3

    .line 173
    :cond_5
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    :goto_3
    const-string v0, "\":"

    .line 178
    .line 179
    invoke-static {v1, p0, v0, p1}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    return-object p0

    .line 184
    :pswitch_1
    check-cast p1, Lgk/z;

    .line 185
    .line 186
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt;->g(Lgk/z;)Lkotlin/Unit;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    return-object p0

    .line 191
    :pswitch_2
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 192
    .line 193
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;->b(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    return-object p0

    .line 198
    :pswitch_3
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;

    .line 199
    .line 200
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/authentication/bootstrap/BootstrapAuthenticateTask;->a(Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;)Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    return-object p0

    .line 205
    :pswitch_4
    check-cast p1, LX0/e;

    .line 206
    .line 207
    const-string p0, "$this$LinearProgressIndicator"

    .line 208
    .line 209
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 213
    .line 214
    return-object p0

    .line 215
    :pswitch_5
    check-cast p1, Lp0/g0;

    .line 216
    .line 217
    invoke-virtual {p1}, Lp0/k;->a()Ljava/lang/Integer;

    .line 218
    .line 219
    .line 220
    move-result-object p0

    .line 221
    if-eqz p0, :cond_6

    .line 222
    .line 223
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 224
    .line 225
    .line 226
    move-result p0

    .line 227
    new-instance v1, LE1/h;

    .line 228
    .line 229
    iget-wide v3, p1, Lp0/k;->f:J

    .line 230
    .line 231
    sget p1, Lz1/W;->c:I

    .line 232
    .line 233
    const-wide v5, 0xffffffffL

    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    and-long/2addr v3, v5

    .line 239
    long-to-int p1, v3

    .line 240
    sub-int/2addr p0, p1

    .line 241
    invoke-direct {v1, v2, p0}, LE1/h;-><init>(II)V

    .line 242
    .line 243
    .line 244
    :cond_6
    return-object v1

    .line 245
    :pswitch_6
    if-nez p1, :cond_7

    .line 246
    .line 247
    goto :goto_4

    .line 248
    :cond_7
    move v0, v2

    .line 249
    :goto_4
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 250
    .line 251
    .line 252
    move-result-object p0

    .line 253
    return-object p0

    .line 254
    nop

    .line 255
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
