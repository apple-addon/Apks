.class public final synthetic LI/e1;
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
    iput p1, p0, LI/e1;->a:I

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
    .locals 4

    .line 1
    iget p0, p0, LI/e1;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lw1/L;

    .line 7
    .line 8
    invoke-static {p1}, Lw1/H;->f(Lw1/L;)V

    .line 9
    .line 10
    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    return-object p0

    .line 14
    :pswitch_0
    check-cast p1, LV0/M;

    .line 15
    .line 16
    const-string p0, "$this$graphicsLayer"

    .line 17
    .line 18
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const/4 p0, 0x0

    .line 22
    invoke-interface {p1, p0}, LV0/M;->v0(Z)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_1
    check-cast p1, Ldk/a;

    .line 29
    .line 30
    const-string p0, "$this$buildSerialDescriptor"

    .line 31
    .line 32
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    new-instance p0, LM/b;

    .line 36
    .line 37
    const/4 v0, 0x5

    .line 38
    invoke-direct {p0, v0}, LM/b;-><init>(I)V

    .line 39
    .line 40
    .line 41
    new-instance v0, Lgk/o;

    .line 42
    .line 43
    invoke-direct {v0, p0}, Lgk/o;-><init>(Loi/a;)V

    .line 44
    .line 45
    .line 46
    const-string p0, "JsonPrimitive"

    .line 47
    .line 48
    const/16 v1, 0xc

    .line 49
    .line 50
    invoke-static {p1, p0, v0, v1}, Ldk/a;->b(Ldk/a;Ljava/lang/String;Ldk/e;I)V

    .line 51
    .line 52
    .line 53
    new-instance p0, Lcom/apple/android/music/library/fragments/g;

    .line 54
    .line 55
    const/4 v0, 0x2

    .line 56
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/fragments/g;-><init>(I)V

    .line 57
    .line 58
    .line 59
    new-instance v0, Lgk/o;

    .line 60
    .line 61
    invoke-direct {v0, p0}, Lgk/o;-><init>(Loi/a;)V

    .line 62
    .line 63
    .line 64
    const-string p0, "JsonNull"

    .line 65
    .line 66
    invoke-static {p1, p0, v0, v1}, Ldk/a;->b(Ldk/a;Ljava/lang/String;Ldk/e;I)V

    .line 67
    .line 68
    .line 69
    new-instance p0, LL0/m;

    .line 70
    .line 71
    const/4 v0, 0x3

    .line 72
    invoke-direct {p0, v0}, LL0/m;-><init>(I)V

    .line 73
    .line 74
    .line 75
    new-instance v0, Lgk/o;

    .line 76
    .line 77
    invoke-direct {v0, p0}, Lgk/o;-><init>(Loi/a;)V

    .line 78
    .line 79
    .line 80
    const-string p0, "JsonLiteral"

    .line 81
    .line 82
    invoke-static {p1, p0, v0, v1}, Ldk/a;->b(Ldk/a;Ljava/lang/String;Ldk/e;I)V

    .line 83
    .line 84
    .line 85
    new-instance p0, LL0/p;

    .line 86
    .line 87
    const/4 v0, 0x5

    .line 88
    invoke-direct {p0, v0}, LL0/p;-><init>(I)V

    .line 89
    .line 90
    .line 91
    new-instance v0, Lgk/o;

    .line 92
    .line 93
    invoke-direct {v0, p0}, Lgk/o;-><init>(Loi/a;)V

    .line 94
    .line 95
    .line 96
    const-string p0, "JsonObject"

    .line 97
    .line 98
    invoke-static {p1, p0, v0, v1}, Ldk/a;->b(Ldk/a;Ljava/lang/String;Ldk/e;I)V

    .line 99
    .line 100
    .line 101
    new-instance p0, LSa/k;

    .line 102
    .line 103
    const/4 v0, 0x3

    .line 104
    invoke-direct {p0, v0}, LSa/k;-><init>(I)V

    .line 105
    .line 106
    .line 107
    new-instance v0, Lgk/o;

    .line 108
    .line 109
    invoke-direct {v0, p0}, Lgk/o;-><init>(Loi/a;)V

    .line 110
    .line 111
    .line 112
    const-string p0, "JsonArray"

    .line 113
    .line 114
    invoke-static {p1, p0, v0, v1}, Ldk/a;->b(Ldk/a;Ljava/lang/String;Ldk/e;I)V

    .line 115
    .line 116
    .line 117
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 118
    .line 119
    return-object p0

    .line 120
    :pswitch_2
    check-cast p1, Ljava/lang/Integer;

    .line 121
    .line 122
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 123
    .line 124
    .line 125
    move-result p0

    .line 126
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->e(I)I

    .line 127
    .line 128
    .line 129
    move-result p0

    .line 130
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    return-object p0

    .line 135
    :pswitch_3
    check-cast p1, Lo5/a;

    .line 136
    .line 137
    invoke-static {p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->g(Lo5/a;)Lkotlin/Unit;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    return-object p0

    .line 142
    :pswitch_4
    check-cast p1, Lo5/a;

    .line 143
    .line 144
    const-string p0, "_connection"

    .line 145
    .line 146
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    const-string p0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1"

    .line 150
    .line 151
    invoke-interface {p1, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    :try_start_0
    invoke-interface {p0}, Lo5/c;->H0()Z

    .line 156
    .line 157
    .line 158
    move-result p1

    .line 159
    const/4 v0, 0x0

    .line 160
    if-eqz p1, :cond_0

    .line 161
    .line 162
    invoke-interface {p0, v0}, Lo5/c;->n0(I)J

    .line 163
    .line 164
    .line 165
    move-result-wide v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 166
    long-to-int p1, v1

    .line 167
    if-eqz p1, :cond_0

    .line 168
    .line 169
    const/4 v0, 0x1

    .line 170
    goto :goto_0

    .line 171
    :catchall_0
    move-exception p1

    .line 172
    goto :goto_1

    .line 173
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 174
    .line 175
    .line 176
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    return-object p0

    .line 181
    :goto_1
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 182
    .line 183
    .line 184
    throw p1

    .line 185
    :pswitch_5
    check-cast p1, Lm1/y0$a;

    .line 186
    .line 187
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 188
    .line 189
    return-object p0

    .line 190
    :pswitch_6
    check-cast p1, LO4/G;

    .line 191
    .line 192
    const-string p0, "it"

    .line 193
    .line 194
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    iget-object p0, p1, LO4/G;->b:LR4/o;

    .line 198
    .line 199
    iget p0, p0, LR4/o;->e:I

    .line 200
    .line 201
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    return-object p0

    .line 206
    :pswitch_7
    check-cast p1, LO1/l;

    .line 207
    .line 208
    new-instance p0, LI/p;

    .line 209
    .line 210
    iget-wide v0, p1, LO1/l;->a:J

    .line 211
    .line 212
    const/16 p1, 0x20

    .line 213
    .line 214
    shr-long v2, v0, p1

    .line 215
    .line 216
    long-to-int p1, v2

    .line 217
    int-to-float p1, p1

    .line 218
    const-wide v2, 0xffffffffL

    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    and-long/2addr v0, v2

    .line 224
    long-to-int v0, v0

    .line 225
    int-to-float v0, v0

    .line 226
    invoke-direct {p0, p1, v0}, LI/p;-><init>(FF)V

    .line 227
    .line 228
    .line 229
    return-object p0

    .line 230
    nop

    .line 231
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
