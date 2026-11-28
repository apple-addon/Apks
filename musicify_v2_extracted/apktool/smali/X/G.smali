.class public final synthetic LX/G;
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
    iput p2, p0, LX/G;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LX/G;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LX/G;->c:Ljava/lang/Object;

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
    .locals 7

    .line 1
    iget v0, p0, LX/G;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LGj/j;

    .line 7
    .line 8
    iget-object v0, p0, LX/G;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lkotlin/jvm/internal/D;

    .line 11
    .line 12
    iget v1, v0, Lkotlin/jvm/internal/D;->a:I

    .line 13
    .line 14
    const/4 v2, -0x1

    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    invoke-interface {p1}, LGj/j;->a()Lui/f;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget v1, v1, Lui/d;->a:I

    .line 22
    .line 23
    iput v1, v0, Lkotlin/jvm/internal/D;->a:I

    .line 24
    .line 25
    :cond_0
    invoke-interface {p1}, LGj/j;->a()Lui/f;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget p1, p1, Lui/d;->b:I

    .line 30
    .line 31
    add-int/lit8 p1, p1, 0x1

    .line 32
    .line 33
    iget-object p0, p0, LX/G;->c:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p0, Lkotlin/jvm/internal/D;

    .line 36
    .line 37
    iput p1, p0, Lkotlin/jvm/internal/D;->a:I

    .line 38
    .line 39
    const-string p0, ""

    .line 40
    .line 41
    return-object p0

    .line 42
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 43
    .line 44
    const/4 v0, 0x0

    .line 45
    if-eqz p1, :cond_1

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    if-eqz v1, :cond_1

    .line 52
    .line 53
    invoke-static {v1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    move-object v1, v0

    .line 61
    :goto_0
    instance-of v2, v1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 62
    .line 63
    if-eqz v2, :cond_2

    .line 64
    .line 65
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    move-object v1, v0

    .line 69
    :goto_1
    iget-object v2, p0, LX/G;->b:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v2, Lcom/apple/android/music/listennow/RecommendationHelper;

    .line 72
    .line 73
    if-eqz v1, :cond_3

    .line 74
    .line 75
    invoke-virtual {v2}, Lcom/apple/android/music/listennow/RecommendationHelper;->a()Landroidx/lifecycle/MediatorLiveData;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    new-instance v4, Lcom/apple/android/music/common/T0;

    .line 80
    .line 81
    sget-object v5, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 82
    .line 83
    invoke-direct {v4, v5, v1, v0}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v3, v4}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    goto/16 :goto_9

    .line 90
    .line 91
    :cond_3
    new-instance v1, Ljava/lang/Exception;

    .line 92
    .line 93
    if-eqz p1, :cond_4

    .line 94
    .line 95
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    goto :goto_2

    .line 100
    :cond_4
    move-object v3, v0

    .line 101
    :goto_2
    if-eqz p1, :cond_5

    .line 102
    .line 103
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    if-eqz v4, :cond_5

    .line 108
    .line 109
    invoke-static {v4}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    check-cast v4, Lcom/apple/android/music/mediaapi/models/Error;

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_5
    move-object v4, v0

    .line 117
    :goto_3
    new-instance v5, Ljava/lang/StringBuilder;

    .line 118
    .line 119
    const-string v6, "Unable to find a single Recommendation in the response: "

    .line 120
    .line 121
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    const-string v3, "   Error: "

    .line 128
    .line 129
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    invoke-direct {v1, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    if-eqz p1, :cond_b

    .line 146
    .line 147
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    if-eqz v3, :cond_b

    .line 152
    .line 153
    invoke-static {v3}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    check-cast v3, Lcom/apple/android/music/mediaapi/models/Error;

    .line 158
    .line 159
    if-eqz v3, :cond_b

    .line 160
    .line 161
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Error;->getStatus()Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    if-nez v3, :cond_6

    .line 166
    .line 167
    goto :goto_4

    .line 168
    :cond_6
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 169
    .line 170
    .line 171
    move-result v4

    .line 172
    const/16 v5, 0x1f4

    .line 173
    .line 174
    if-eq v4, v5, :cond_a

    .line 175
    .line 176
    :goto_4
    if-nez v3, :cond_7

    .line 177
    .line 178
    goto :goto_5

    .line 179
    :cond_7
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 180
    .line 181
    .line 182
    move-result v4

    .line 183
    const/16 v5, 0x198

    .line 184
    .line 185
    if-eq v4, v5, :cond_a

    .line 186
    .line 187
    :goto_5
    if-nez v3, :cond_8

    .line 188
    .line 189
    goto :goto_6

    .line 190
    :cond_8
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 191
    .line 192
    .line 193
    move-result v3

    .line 194
    const/16 v4, 0x1f8

    .line 195
    .line 196
    if-ne v3, v4, :cond_9

    .line 197
    .line 198
    goto :goto_7

    .line 199
    :cond_9
    :goto_6
    sget-object v3, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 200
    .line 201
    goto :goto_8

    .line 202
    :cond_a
    :goto_7
    sget-object v3, Lcom/apple/android/music/common/U0;->FAIL_RETRY_SUGGESTED:Lcom/apple/android/music/common/U0;

    .line 203
    .line 204
    :goto_8
    invoke-virtual {v2}, Lcom/apple/android/music/listennow/RecommendationHelper;->a()Landroidx/lifecycle/MediatorLiveData;

    .line 205
    .line 206
    .line 207
    move-result-object v4

    .line 208
    new-instance v5, Lcom/apple/android/music/common/T0;

    .line 209
    .line 210
    invoke-direct {v5, v3, v0, v1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v4, v5}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    goto :goto_9

    .line 217
    :cond_b
    invoke-virtual {v2}, Lcom/apple/android/music/listennow/RecommendationHelper;->a()Landroidx/lifecycle/MediatorLiveData;

    .line 218
    .line 219
    .line 220
    move-result-object v3

    .line 221
    new-instance v4, Lcom/apple/android/music/common/T0;

    .line 222
    .line 223
    sget-object v5, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 224
    .line 225
    invoke-direct {v4, v5, v0, v1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v3, v4}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    :goto_9
    if-eqz p1, :cond_c

    .line 232
    .line 233
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->isCommandCompleted()Z

    .line 234
    .line 235
    .line 236
    move-result p1

    .line 237
    const/4 v0, 0x1

    .line 238
    if-ne p1, v0, :cond_c

    .line 239
    .line 240
    invoke-virtual {v2}, Lcom/apple/android/music/listennow/RecommendationHelper;->a()Landroidx/lifecycle/MediatorLiveData;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    iget-object p0, p0, LX/G;->c:Ljava/lang/Object;

    .line 245
    .line 246
    check-cast p0, Landroidx/lifecycle/H;

    .line 247
    .line 248
    invoke-virtual {p1, p0}, Landroidx/lifecycle/MediatorLiveData;->removeSource(Landroidx/lifecycle/H;)V

    .line 249
    .line 250
    .line 251
    :cond_c
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 252
    .line 253
    return-object p0

    .line 254
    :pswitch_1
    check-cast p1, Lm1/y0$a;

    .line 255
    .line 256
    new-instance v0, LO4/D;

    .line 257
    .line 258
    iget-object v1, p0, LX/G;->c:Ljava/lang/Object;

    .line 259
    .line 260
    check-cast v1, Ljava/util/ArrayList;

    .line 261
    .line 262
    const/4 v2, 0x2

    .line 263
    invoke-direct {v0, v1, v2}, LO4/D;-><init>(Ljava/lang/Object;I)V

    .line 264
    .line 265
    .line 266
    const/4 v1, 0x1

    .line 267
    iput-boolean v1, p1, Lm1/y0$a;->a:Z

    .line 268
    .line 269
    invoke-virtual {v0, p1}, LO4/D;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    const/4 v0, 0x0

    .line 273
    iput-boolean v0, p1, Lm1/y0$a;->a:Z

    .line 274
    .line 275
    iget-object p0, p0, LX/G;->b:Ljava/lang/Object;

    .line 276
    .line 277
    check-cast p0, Lz0/t0;

    .line 278
    .line 279
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 283
    .line 284
    return-object p0

    .line 285
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
