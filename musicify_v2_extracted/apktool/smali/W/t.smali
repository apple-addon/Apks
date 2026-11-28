.class public final synthetic LW/t;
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
    iput p2, p0, LW/t;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LW/t;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LW/t;->c:Ljava/lang/Object;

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
    .locals 6

    .line 1
    iget-object v0, p0, LW/t;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LW/t;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LW/t;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, LV0/M;

    .line 11
    .line 12
    check-cast v1, Lw0/n4;

    .line 13
    .line 14
    iget-object p0, v1, Lw0/n4;->d:Lx0/v;

    .line 15
    .line 16
    iget-object p0, p0, Lx0/v;->j:Lz0/z0;

    .line 17
    .line 18
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    invoke-interface {p1}, LV0/M;->c()J

    .line 23
    .line 24
    .line 25
    move-result-wide v1

    .line 26
    const-wide v3, 0xffffffffL

    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    and-long/2addr v1, v3

    .line 32
    long-to-int v1, v1

    .line 33
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-nez v2, :cond_1

    .line 42
    .line 43
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-nez v2, :cond_1

    .line 48
    .line 49
    const/4 v2, 0x0

    .line 50
    cmpg-float v2, v1, v2

    .line 51
    .line 52
    if-nez v2, :cond_0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    check-cast v0, LI/c;

    .line 56
    .line 57
    invoke-virtual {v0}, LI/c;->d()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Ljava/lang/Number;

    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    invoke-static {p1, v0}, Lw0/N2;->d(LV0/M;F)F

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    invoke-interface {p1, v2}, LV0/M;->r0(F)V

    .line 72
    .line 73
    .line 74
    invoke-static {p1, v0}, Lw0/N2;->e(LV0/M;F)F

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    invoke-interface {p1, v0}, LV0/M;->f1(F)V

    .line 79
    .line 80
    .line 81
    add-float/2addr p0, v1

    .line 82
    div-float/2addr p0, v1

    .line 83
    const/high16 v0, 0x3f000000    # 0.5f

    .line 84
    .line 85
    invoke-static {v0, p0}, LV0/q;->a(FF)J

    .line 86
    .line 87
    .line 88
    move-result-wide v0

    .line 89
    invoke-interface {p1, v0, v1}, LV0/M;->y0(J)V

    .line 90
    .line 91
    .line 92
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 93
    .line 94
    return-object p0

    .line 95
    :pswitch_0
    check-cast p1, Lw1/L;

    .line 96
    .line 97
    new-instance p0, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    check-cast v1, Ljava/lang/String;

    .line 103
    .line 104
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    const-string v1, ", "

    .line 108
    .line 109
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    check-cast v0, Ljava/lang/String;

    .line 113
    .line 114
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    invoke-static {p0, p1}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 122
    .line 123
    .line 124
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0

    .line 127
    :pswitch_1
    check-cast p1, Ljava/lang/String;

    .line 128
    .line 129
    const-string p0, "it"

    .line 130
    .line 131
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    check-cast v1, Ltb/c$a;

    .line 135
    .line 136
    check-cast v0, Ljava/lang/String;

    .line 137
    .line 138
    invoke-virtual {v1, v0, p1}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 142
    .line 143
    return-object p0

    .line 144
    :pswitch_2
    check-cast p1, Ljava/lang/String;

    .line 145
    .line 146
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;

    .line 147
    .line 148
    check-cast v0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 149
    .line 150
    invoke-static {v1, v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt;->b(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;Lcom/apple/mediaservices/amskit/network/HTTPResponse;Ljava/lang/String;)Ljava/io/InputStream;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    return-object p0

    .line 155
    :pswitch_3
    check-cast p1, Lm1/A;

    .line 156
    .line 157
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 158
    .line 159
    const-string p0, "lc"

    .line 160
    .line 161
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    check-cast v1, Lm1/A;

    .line 165
    .line 166
    if-eqz v1, :cond_2

    .line 167
    .line 168
    invoke-interface {v1}, Lm1/A;->b()Z

    .line 169
    .line 170
    .line 171
    move-result p0

    .line 172
    const/4 v2, 0x1

    .line 173
    if-ne p0, v2, :cond_2

    .line 174
    .line 175
    const-wide/16 v2, 0x0

    .line 176
    .line 177
    invoke-interface {p1, v2, v3}, Lm1/A;->y(J)J

    .line 178
    .line 179
    .line 180
    move-result-wide v4

    .line 181
    invoke-interface {p1}, Lm1/A;->a()J

    .line 182
    .line 183
    .line 184
    move-result-wide p0

    .line 185
    invoke-static {p0, p1}, LO1/m;->c(J)J

    .line 186
    .line 187
    .line 188
    move-result-wide p0

    .line 189
    invoke-static {v4, v5, p0, p1}, LL0/a;->e(JJ)LU0/d;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    invoke-interface {v1, v2, v3}, Lm1/A;->y(J)J

    .line 194
    .line 195
    .line 196
    move-result-wide v2

    .line 197
    invoke-interface {v1}, Lm1/A;->a()J

    .line 198
    .line 199
    .line 200
    move-result-wide v4

    .line 201
    invoke-static {v4, v5}, LO1/m;->c(J)J

    .line 202
    .line 203
    .line 204
    move-result-wide v4

    .line 205
    invoke-static {v2, v3, v4, v5}, LL0/a;->e(JJ)LU0/d;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    invoke-virtual {p0, p1}, LU0/d;->i(LU0/d;)Z

    .line 210
    .line 211
    .line 212
    move-result p0

    .line 213
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 214
    .line 215
    .line 216
    move-result-object p0

    .line 217
    check-cast v0, Lz0/t0;

    .line 218
    .line 219
    invoke-interface {v0, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 223
    .line 224
    return-object p0

    .line 225
    :pswitch_4
    check-cast p1, LI/c;

    .line 226
    .line 227
    invoke-virtual {p1}, LI/c;->d()Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    check-cast p0, Ljava/lang/Number;

    .line 232
    .line 233
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 234
    .line 235
    .line 236
    move-result p0

    .line 237
    check-cast v1, LY0/e;

    .line 238
    .line 239
    invoke-virtual {v1, p0}, LY0/e;->h(F)V

    .line 240
    .line 241
    .line 242
    check-cast v0, LW/s;

    .line 243
    .line 244
    iget-object p0, v0, LW/s;->c:LN5/P;

    .line 245
    .line 246
    invoke-virtual {p0}, LN5/P;->invoke()Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 250
    .line 251
    return-object p0

    .line 252
    nop

    .line 253
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
