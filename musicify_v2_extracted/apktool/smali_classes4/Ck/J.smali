.class public final synthetic LCk/J;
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
    iput p1, p0, LCk/J;->a:I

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
    .locals 3

    .line 1
    const-string v0, "$this$semantics"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    iget p0, p0, LCk/J;->a:I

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
    const/4 v0, 0x0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    check-cast p0, Ljava/lang/String;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object p0, v0

    .line 28
    :goto_0
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 29
    .line 30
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
    if-eqz v2, :cond_1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    if-eqz p1, :cond_2

    .line 47
    .line 48
    iget-object v0, v1, LL0/u;->b:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v0, Loi/l;

    .line 51
    .line 52
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    move-object v0, p1

    .line 57
    check-cast v0, Lz1/S;

    .line 58
    .line 59
    :cond_2
    :goto_1
    new-instance p1, Lz1/o$b;

    .line 60
    .line 61
    const/4 v1, 0x4

    .line 62
    invoke-direct {p1, p0, v0, v1}, Lz1/o$b;-><init>(Ljava/lang/String;Lz1/S;I)V

    .line 63
    .line 64
    .line 65
    return-object p1

    .line 66
    :pswitch_0
    check-cast p1, LI/X$b;

    .line 67
    .line 68
    const/16 p0, 0x1770

    .line 69
    .line 70
    iput p0, p1, LI/Y;->a:I

    .line 71
    .line 72
    const/high16 v0, 0x42b40000    # 90.0f

    .line 73
    .line 74
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    const/16 v2, 0x12c

    .line 79
    .line 80
    invoke-virtual {p1, v2, v1}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    sget-object v2, Ly0/B;->b:LI/w;

    .line 85
    .line 86
    iput-object v2, v1, LAj/C;->b:Ljava/lang/Object;

    .line 87
    .line 88
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    const/16 v1, 0x5dc

    .line 93
    .line 94
    invoke-virtual {p1, v1, v0}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 95
    .line 96
    .line 97
    const/high16 v0, 0x43340000    # 180.0f

    .line 98
    .line 99
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    const/16 v2, 0x708

    .line 104
    .line 105
    invoke-virtual {p1, v2, v1}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 106
    .line 107
    .line 108
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    const/16 v1, 0xbb8

    .line 113
    .line 114
    invoke-virtual {p1, v1, v0}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 115
    .line 116
    .line 117
    const/high16 v0, 0x43870000    # 270.0f

    .line 118
    .line 119
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    const/16 v2, 0xce4

    .line 124
    .line 125
    invoke-virtual {p1, v2, v1}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 126
    .line 127
    .line 128
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    const/16 v1, 0x1194

    .line 133
    .line 134
    invoke-virtual {p1, v1, v0}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 135
    .line 136
    .line 137
    const/high16 v0, 0x43b40000    # 360.0f

    .line 138
    .line 139
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    const/16 v2, 0x12c0

    .line 144
    .line 145
    invoke-virtual {p1, v2, v1}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 146
    .line 147
    .line 148
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-virtual {p1, p0, v0}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 153
    .line 154
    .line 155
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 156
    .line 157
    return-object p0

    .line 158
    :pswitch_1
    check-cast p1, Lgk/g;

    .line 159
    .line 160
    const-string p0, "$this$Json"

    .line 161
    .line 162
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    iput-boolean v1, p1, Lgk/g;->c:Z

    .line 166
    .line 167
    iput-boolean v1, p1, Lgk/g;->d:Z

    .line 168
    .line 169
    iput-boolean v2, p1, Lgk/g;->e:Z

    .line 170
    .line 171
    iput-boolean v1, p1, Lgk/g;->g:Z

    .line 172
    .line 173
    iput-boolean v1, p1, Lgk/g;->a:Z

    .line 174
    .line 175
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 176
    .line 177
    return-object p0

    .line 178
    :pswitch_2
    check-cast p1, Lo5/a;

    .line 179
    .line 180
    invoke-static {p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;->a(Lo5/a;)Lkotlin/Unit;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    return-object p0

    .line 185
    :pswitch_3
    check-cast p1, Lw1/L;

    .line 186
    .line 187
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    sget-object p0, Lw1/H;->a:[Lvi/l;

    .line 191
    .line 192
    sget-object p0, Lw1/D;->h:Lw1/K;

    .line 193
    .line 194
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 195
    .line 196
    invoke-interface {p1, p0, v0}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    return-object v0

    .line 200
    :pswitch_4
    check-cast p1, Ljava/lang/Integer;

    .line 201
    .line 202
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 203
    .line 204
    .line 205
    sget-object p0, LV/c0;->a:LV/H;

    .line 206
    .line 207
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 208
    .line 209
    return-object p0

    .line 210
    :pswitch_5
    check-cast p1, Lw1/L;

    .line 211
    .line 212
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    invoke-static {p1}, Lw1/H;->c(Lw1/L;)V

    .line 216
    .line 217
    .line 218
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 219
    .line 220
    return-object p0

    .line 221
    :pswitch_6
    check-cast p1, Ljava/lang/Throwable;

    .line 222
    .line 223
    invoke-static {p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->l(Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    return-object p0

    .line 228
    :pswitch_7
    check-cast p1, LM0/l;

    .line 229
    .line 230
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 231
    .line 232
    return-object p0

    .line 233
    :pswitch_8
    check-cast p1, LCk/l;

    .line 234
    .line 235
    const-string p0, "it"

    .line 236
    .line 237
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 241
    .line 242
    return-object p0

    .line 243
    :pswitch_data_0
    .packed-switch 0x0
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
