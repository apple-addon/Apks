.class public final synthetic LSb/N2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LSb/N2;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSb/N2;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LSb/N2;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LSb/N2;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, Lz8/f$d;

    .line 10
    .line 11
    const-string p0, "event"

    .line 12
    .line 13
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p1, Lz8/f$a;->b:LH8/b;

    .line 17
    .line 18
    check-cast v1, Lz8/h;

    .line 19
    .line 20
    iget-object v2, v1, Lz8/h;->a:LH8/b;

    .line 21
    .line 22
    iget-wide v3, v2, LH8/b;->a:J

    .line 23
    .line 24
    iget-wide v5, p0, LH8/b;->a:J

    .line 25
    .line 26
    cmp-long p0, v5, v3

    .line 27
    .line 28
    if-eqz p0, :cond_2

    .line 29
    .line 30
    iget-object p0, v1, Lz8/h;->b:Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    move-object v3, v1

    .line 47
    check-cast v3, Lz8/f;

    .line 48
    .line 49
    invoke-interface {v3}, Lz8/f;->id()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    iget-object v4, p1, Lz8/f$a;->c:Ljava/lang/String;

    .line 54
    .line 55
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_0

    .line 60
    .line 61
    move-object v0, v1

    .line 62
    :cond_1
    check-cast v0, Lz8/f;

    .line 63
    .line 64
    if-eqz v0, :cond_2

    .line 65
    .line 66
    iget-wide v1, v2, LH8/b;->a:J

    .line 67
    .line 68
    invoke-interface {v0}, Lz8/f;->state()Lz8/f$c;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    iget-object p0, p1, Lz8/f$d;->d:Lz8/f$c;

    .line 76
    .line 77
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    invoke-interface {v0, p0}, Lz8/f;->a(Lz8/f$c;)V

    .line 81
    .line 82
    .line 83
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    .line 85
    return-object p0

    .line 86
    :pswitch_0
    check-cast p1, Ljava/lang/Float;

    .line 87
    .line 88
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 89
    .line 90
    .line 91
    check-cast v1, Lq0/M;

    .line 92
    .line 93
    invoke-virtual {v1}, Lq0/M;->a()LO1/c;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    sget p1, Lq0/L;->a:F

    .line 98
    .line 99
    invoke-interface {p0, p1}, LO1/c;->A1(F)F

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    return-object p0

    .line 108
    :pswitch_1
    check-cast p1, LV0/M;

    .line 109
    .line 110
    const-string p0, "$this$graphicsLayer"

    .line 111
    .line 112
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    check-cast v1, Lz0/D1;

    .line 116
    .line 117
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    check-cast p0, Ljava/lang/Number;

    .line 122
    .line 123
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 124
    .line 125
    .line 126
    move-result p0

    .line 127
    invoke-interface {p1, p0}, LV0/M;->r(F)V

    .line 128
    .line 129
    .line 130
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 131
    .line 132
    return-object p0

    .line 133
    :pswitch_2
    check-cast v1, Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 134
    .line 135
    check-cast p1, Ljava/lang/Throwable;

    .line 136
    .line 137
    invoke-static {v1, p1}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->a(Lcom/apple/android/music/common/views/VocalAttenuationControl;Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    return-object p0

    .line 142
    :pswitch_3
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 143
    .line 144
    check-cast p1, Ljava/lang/Boolean;

    .line 145
    .line 146
    invoke-static {v1, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->e(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/lang/Boolean;)Landroidx/lifecycle/H;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    return-object p0

    .line 151
    :pswitch_4
    check-cast p1, Ljava/lang/Integer;

    .line 152
    .line 153
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 154
    .line 155
    .line 156
    move-result p0

    .line 157
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 158
    .line 159
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 160
    .line 161
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-virtual {p1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isTrackSelectedForDeletion(I)Z

    .line 166
    .line 167
    .line 168
    move-result p0

    .line 169
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    return-object p0

    .line 174
    :pswitch_5
    check-cast p1, Ljava/lang/Boolean;

    .line 175
    .line 176
    sget-object p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d:Ljava/lang/String;

    .line 177
    .line 178
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 179
    .line 180
    .line 181
    move-result p0

    .line 182
    check-cast v1, Lq8/q4;

    .line 183
    .line 184
    invoke-virtual {v1, p0}, Lq8/q4;->q0(Z)V

    .line 185
    .line 186
    .line 187
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 188
    .line 189
    return-object p0

    .line 190
    :pswitch_6
    check-cast p1, Lb0/R0;

    .line 191
    .line 192
    const-string p0, "$this$KeyboardActions"

    .line 193
    .line 194
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    check-cast v1, Loi/a;

    .line 198
    .line 199
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 203
    .line 204
    return-object p0

    .line 205
    :pswitch_7
    check-cast p1, LU/E;

    .line 206
    .line 207
    const-string p0, "$this$LazyRow"

    .line 208
    .line 209
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    check-cast v1, Ljava/util/List;

    .line 213
    .line 214
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 215
    .line 216
    .line 217
    move-result p0

    .line 218
    new-instance v2, LSb/P2$b;

    .line 219
    .line 220
    invoke-direct {v2, v1}, LSb/P2$b;-><init>(Ljava/util/List;)V

    .line 221
    .line 222
    .line 223
    new-instance v3, LSb/P2$c;

    .line 224
    .line 225
    invoke-direct {v3, v1}, LSb/P2$c;-><init>(Ljava/util/List;)V

    .line 226
    .line 227
    .line 228
    new-instance v1, LH0/h;

    .line 229
    .line 230
    const v4, 0x2fd4df92

    .line 231
    .line 232
    .line 233
    const/4 v5, 0x1

    .line 234
    invoke-direct {v1, v4, v3, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 235
    .line 236
    .line 237
    invoke-interface {p1, p0, v0, v2, v1}, LU/E;->b(ILoi/l;Loi/l;LH0/h;)V

    .line 238
    .line 239
    .line 240
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 241
    .line 242
    return-object p0

    .line 243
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
