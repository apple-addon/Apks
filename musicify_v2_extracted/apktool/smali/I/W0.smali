.class public final synthetic LI/W0;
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
    iput p1, p0, LI/W0;->a:I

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
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    iget p0, p0, LI/W0;->a:I

    .line 3
    .line 4
    packed-switch p0, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    const-string p0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"

    .line 8
    .line 9
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast p1, Ljava/util/List;

    .line 13
    .line 14
    new-instance p0, LK1/n;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    sget-object v2, Lz1/K;->e:LL0/u;

    .line 22
    .line 23
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 24
    .line 25
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    const/4 v4, 0x0

    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    :cond_0
    move-object v1, v4

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    if-eqz v1, :cond_0

    .line 35
    .line 36
    iget-object v2, v2, LL0/u;->b:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v2, Loi/l;

    .line 39
    .line 40
    invoke-interface {v2, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, LK1/n$a;

    .line 45
    .line 46
    :goto_0
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-eqz p1, :cond_2

    .line 54
    .line 55
    move-object v4, p1

    .line 56
    check-cast v4, Ljava/lang/Boolean;

    .line 57
    .line 58
    :cond_2
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    iget v0, v1, LK1/n$a;->a:I

    .line 66
    .line 67
    invoke-direct {p0, v0, p1}, LK1/n;-><init>(IZ)V

    .line 68
    .line 69
    .line 70
    return-object p0

    .line 71
    :pswitch_0
    check-cast p1, Lo5/a;

    .line 72
    .line 73
    const-string p0, "_connection"

    .line 74
    .line 75
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const-string p0, "DELETE FROM cached_recommendation"

    .line 79
    .line 80
    invoke-interface {p1, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    :try_start_0
    invoke-interface {p0}, Lo5/c;->H0()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 85
    .line 86
    .line 87
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 88
    .line 89
    .line 90
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    return-object p0

    .line 93
    :catchall_0
    move-exception p1

    .line 94
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 95
    .line 96
    .line 97
    throw p1

    .line 98
    :pswitch_1
    check-cast p1, Ljava/lang/Long;

    .line 99
    .line 100
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 101
    .line 102
    .line 103
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 104
    .line 105
    return-object p0

    .line 106
    :pswitch_2
    check-cast p1, LV0/M;

    .line 107
    .line 108
    const-string p0, "$this$graphicsLayer"

    .line 109
    .line 110
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-interface {p1, v0}, LV0/M;->P(I)V

    .line 114
    .line 115
    .line 116
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 117
    .line 118
    return-object p0

    .line 119
    :pswitch_3
    check-cast p1, Lgk/z;

    .line 120
    .line 121
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->e(Lgk/z;)Lkotlin/Unit;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    return-object p0

    .line 126
    :pswitch_4
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;

    .line 127
    .line 128
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/idms/IdMSBagService;->a(Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;)Lcom/apple/mediaservices/amskit/idms/IdMSStaticBag;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    return-object p0

    .line 133
    :pswitch_5
    check-cast p1, Lo5/a;

    .line 134
    .line 135
    invoke-static {p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->f(Lo5/a;)Ljava/util/List;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    return-object p0

    .line 140
    :pswitch_6
    check-cast p1, Lcom/apple/android/music/common/y;

    .line 141
    .line 142
    const-string p0, "it"

    .line 143
    .line 144
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    iget-object p0, p1, Lcom/apple/android/music/common/y;->a:Lcom/apple/android/music/common/z;

    .line 148
    .line 149
    if-eqz p0, :cond_3

    .line 150
    .line 151
    invoke-virtual {p0}, Lcom/apple/android/music/common/z;->p()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    goto :goto_1

    .line 156
    :cond_3
    const-string p0, "null"

    .line 157
    .line 158
    :goto_1
    return-object p0

    .line 159
    :pswitch_7
    check-cast p1, LO1/h;

    .line 160
    .line 161
    iget-wide p0, p1, LO1/h;->a:J

    .line 162
    .line 163
    invoke-static {p0, p1}, LO1/h;->c(J)F

    .line 164
    .line 165
    .line 166
    move-result p0

    .line 167
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    return-object p0

    .line 172
    :pswitch_8
    check-cast p1, Ldk/a;

    .line 173
    .line 174
    const-string p0, "$this$buildClassSerialDescriptor"

    .line 175
    .line 176
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    sget-object p0, Ldk/d$i;->a:Ldk/d$i;

    .line 180
    .line 181
    const-string v0, "id"

    .line 182
    .line 183
    invoke-static {v0, p0}, Ldk/h;->a(Ljava/lang/String;Ldk/d;)Lfk/g0;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    const/4 v2, 0x4

    .line 188
    invoke-static {p1, v0, v1, v2}, Ldk/a;->b(Ldk/a;Ljava/lang/String;Ldk/e;I)V

    .line 189
    .line 190
    .line 191
    const-string v0, "name"

    .line 192
    .line 193
    invoke-static {v0, p0}, Ldk/h;->a(Ljava/lang/String;Ldk/d;)Lfk/g0;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    invoke-static {p1, v0, p0, v2}, Ldk/a;->b(Ldk/a;Ljava/lang/String;Ldk/e;I)V

    .line 198
    .line 199
    .line 200
    sget-object p0, Ldk/d$g;->a:Ldk/d$g;

    .line 201
    .line 202
    const-string v0, "created"

    .line 203
    .line 204
    invoke-static {v0, p0}, Ldk/h;->a(Ljava/lang/String;Ldk/d;)Lfk/g0;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    invoke-static {p1, v0, p0, v2}, Ldk/a;->b(Ldk/a;Ljava/lang/String;Ldk/e;I)V

    .line 209
    .line 210
    .line 211
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 212
    .line 213
    return-object p0

    .line 214
    :pswitch_9
    check-cast p1, LI/o;

    .line 215
    .line 216
    iget p0, p1, LI/o;->a:F

    .line 217
    .line 218
    float-to-int p0, p0

    .line 219
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    return-object p0

    .line 224
    nop

    .line 225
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
