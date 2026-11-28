.class public final synthetic LX/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/io/Serializable;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/io/Serializable;I)V
    .locals 0

    .line 1
    iput p3, p0, LX/r;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LX/r;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LX/r;->c:Ljava/io/Serializable;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget v0, p0, LX/r;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    check-cast p2, Ljava/util/List;

    .line 12
    .line 13
    check-cast p3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 14
    .line 15
    const-string v0, "entitiesInShelf"

    .line 16
    .line 17
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v0, "targetType"

    .line 21
    .line 22
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance v0, Landroid/os/Bundle;

    .line 26
    .line 27
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v1, "KEY_ITEM_TARGET_TYPE_ORDINAL"

    .line 31
    .line 32
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 33
    .line 34
    .line 35
    move-result p3

    .line 36
    invoke-virtual {v0, v1, p3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    iget-object p3, p0, LX/r;->c:Ljava/io/Serializable;

    .line 40
    .line 41
    check-cast p3, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 42
    .line 43
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getKind()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p3

    .line 47
    if-eqz p3, :cond_0

    .line 48
    .line 49
    invoke-static {p3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    move-result p3

    .line 53
    const-string v1, "key_parent_fc_kind"

    .line 54
    .line 55
    invoke-virtual {v0, v1, p3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 56
    .line 57
    .line 58
    :cond_0
    iget-object p0, p0, LX/r;->b:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast p0, Loi/q;

    .line 61
    .line 62
    invoke-interface {p0, p1, p2, v0}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 66
    .line 67
    return-object p0

    .line 68
    :pswitch_0
    check-cast p1, Ljava/lang/Float;

    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    check-cast p2, Ljava/lang/Float;

    .line 75
    .line 76
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 77
    .line 78
    .line 79
    move-result p2

    .line 80
    check-cast p3, Ljava/lang/Float;

    .line 81
    .line 82
    invoke-virtual {p3}, Ljava/lang/Float;->floatValue()F

    .line 83
    .line 84
    .line 85
    move-result p3

    .line 86
    iget-object v0, p0, LX/r;->b:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v0, LX/d;

    .line 89
    .line 90
    invoke-static {v0, p1}, LGj/f;->l(LX/d;F)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    invoke-virtual {v0}, LX/U;->n()LX/B;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-interface {v2}, LX/B;->a()LO/D0;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    sget-object v3, LO/D0;->Vertical:LO/D0;

    .line 103
    .line 104
    const/4 v4, 0x0

    .line 105
    const/4 v5, 0x1

    .line 106
    if-ne v2, v3, :cond_1

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_1
    sget-object v2, LO1/n;->Ltr:LO1/n;

    .line 110
    .line 111
    iget-object p0, p0, LX/r;->c:Ljava/io/Serializable;

    .line 112
    .line 113
    check-cast p0, LO1/n;

    .line 114
    .line 115
    if-ne p0, v2, :cond_2

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_2
    if-nez v1, :cond_3

    .line 119
    .line 120
    move v1, v5

    .line 121
    goto :goto_0

    .line 122
    :cond_3
    move v1, v4

    .line 123
    :goto_0
    invoke-virtual {v0}, LX/U;->n()LX/B;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-interface {p0}, LX/B;->h()I

    .line 128
    .line 129
    .line 130
    move-result p0

    .line 131
    const/4 v2, 0x0

    .line 132
    if-nez p0, :cond_4

    .line 133
    .line 134
    move v3, v2

    .line 135
    goto :goto_1

    .line 136
    :cond_4
    invoke-static {v0}, LGj/f;->i(LX/d;)F

    .line 137
    .line 138
    .line 139
    move-result v3

    .line 140
    int-to-float p0, p0

    .line 141
    div-float/2addr v3, p0

    .line 142
    :goto_1
    float-to-int p0, v3

    .line 143
    int-to-float p0, p0

    .line 144
    sub-float p0, v3, p0

    .line 145
    .line 146
    iget-object v6, v0, LX/U;->q:LO1/c;

    .line 147
    .line 148
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 149
    .line 150
    .line 151
    move-result v7

    .line 152
    sget v8, LP/n;->a:F

    .line 153
    .line 154
    invoke-interface {v6, v8}, LO1/c;->A1(F)F

    .line 155
    .line 156
    .line 157
    move-result v6

    .line 158
    cmpg-float v6, v7, v6

    .line 159
    .line 160
    const/4 v7, 0x2

    .line 161
    if-gez v6, :cond_5

    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_5
    cmpl-float p1, p1, v2

    .line 165
    .line 166
    if-lez p1, :cond_6

    .line 167
    .line 168
    move v4, v5

    .line 169
    goto :goto_2

    .line 170
    :cond_6
    move v4, v7

    .line 171
    :goto_2
    if-nez v4, :cond_9

    .line 172
    .line 173
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 174
    .line 175
    .line 176
    move-result p0

    .line 177
    const/high16 p1, 0x3f000000    # 0.5f

    .line 178
    .line 179
    cmpl-float p0, p0, p1

    .line 180
    .line 181
    if-lez p0, :cond_7

    .line 182
    .line 183
    if-eqz v1, :cond_d

    .line 184
    .line 185
    goto :goto_3

    .line 186
    :cond_7
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 187
    .line 188
    .line 189
    move-result p0

    .line 190
    iget-object p1, v0, LX/U;->q:LO1/c;

    .line 191
    .line 192
    sget v2, LX/X;->a:F

    .line 193
    .line 194
    invoke-interface {p1, v2}, LO1/c;->A1(F)F

    .line 195
    .line 196
    .line 197
    move-result p1

    .line 198
    invoke-virtual {v0}, LX/U;->p()I

    .line 199
    .line 200
    .line 201
    move-result v2

    .line 202
    int-to-float v2, v2

    .line 203
    const/high16 v3, 0x40000000    # 2.0f

    .line 204
    .line 205
    div-float/2addr v2, v3

    .line 206
    invoke-static {p1, v2}, Ljava/lang/Math;->min(FF)F

    .line 207
    .line 208
    .line 209
    move-result p1

    .line 210
    invoke-virtual {v0}, LX/U;->p()I

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    int-to-float v0, v0

    .line 215
    div-float/2addr p1, v0

    .line 216
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 217
    .line 218
    .line 219
    move-result p1

    .line 220
    cmpl-float p0, p0, p1

    .line 221
    .line 222
    if-ltz p0, :cond_8

    .line 223
    .line 224
    if-eqz v1, :cond_a

    .line 225
    .line 226
    goto :goto_4

    .line 227
    :cond_8
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 228
    .line 229
    .line 230
    move-result p0

    .line 231
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 232
    .line 233
    .line 234
    move-result p1

    .line 235
    cmpg-float p0, p0, p1

    .line 236
    .line 237
    if-gez p0, :cond_a

    .line 238
    .line 239
    goto :goto_4

    .line 240
    :cond_9
    if-ne v4, v5, :cond_b

    .line 241
    .line 242
    :cond_a
    :goto_3
    move p2, p3

    .line 243
    goto :goto_4

    .line 244
    :cond_b
    if-ne v4, v7, :cond_c

    .line 245
    .line 246
    goto :goto_4

    .line 247
    :cond_c
    move p2, v2

    .line 248
    :cond_d
    :goto_4
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 249
    .line 250
    .line 251
    move-result-object p0

    .line 252
    return-object p0

    .line 253
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
