.class public final Lcom/apple/android/music/social/fragments/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/social/fragments/n;->a:Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    const/4 v0, 0x7

    .line 2
    move-object v6, p1

    .line 3
    check-cast v6, Lz0/n;

    .line 4
    .line 5
    check-cast p2, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    and-int/lit8 p1, p1, 0x3

    .line 12
    .line 13
    const/4 p2, 0x2

    .line 14
    if-ne p1, p2, :cond_1

    .line 15
    .line 16
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-interface {v6}, Lz0/n;->I()V

    .line 24
    .line 25
    .line 26
    goto/16 :goto_1

    .line 27
    .line 28
    :cond_1
    :goto_0
    sget p1, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;->b:I

    .line 29
    .line 30
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/n;->a:Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;->r1()Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->getUiState()Landroidx/lifecycle/H;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    sget-object p2, Lcom/apple/android/music/social/viewmodel/b$c;->a:Lcom/apple/android/music/social/viewmodel/b$c;

    .line 41
    .line 42
    const/16 v1, 0x30

    .line 43
    .line 44
    invoke-static {p1, p2, v6, v1}, Lcom/apple/android/music/library3/librarypin/j;->f(Landroidx/lifecycle/H;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    check-cast p2, Lcom/apple/android/music/social/viewmodel/b;

    .line 53
    .line 54
    const v1, 0x398c1327

    .line 55
    .line 56
    .line 57
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 58
    .line 59
    .line 60
    invoke-interface {v6, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    invoke-interface {v6, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    or-int/2addr v1, v2

    .line 69
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 74
    .line 75
    const/4 v4, 0x0

    .line 76
    if-nez v1, :cond_2

    .line 77
    .line 78
    if-ne v2, v3, :cond_3

    .line 79
    .line 80
    :cond_2
    new-instance v2, Lcom/apple/android/music/social/fragments/l;

    .line 81
    .line 82
    invoke-direct {v2, p0, p1, v4}, Lcom/apple/android/music/social/fragments/l;-><init>(Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 83
    .line 84
    .line 85
    invoke-interface {v6, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    :cond_3
    check-cast v2, Loi/p;

    .line 89
    .line 90
    invoke-interface {v6}, Lz0/n;->J()V

    .line 91
    .line 92
    .line 93
    invoke-static {p2, v2, v6}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 94
    .line 95
    .line 96
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    check-cast p2, Lcom/apple/android/music/social/viewmodel/b;

    .line 101
    .line 102
    const v1, 0x398c4989

    .line 103
    .line 104
    .line 105
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 106
    .line 107
    .line 108
    invoke-interface {v6, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    invoke-interface {v6, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    or-int/2addr v1, v2

    .line 117
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    if-nez v1, :cond_4

    .line 122
    .line 123
    if-ne v2, v3, :cond_5

    .line 124
    .line 125
    :cond_4
    new-instance v2, Lcom/apple/android/music/social/fragments/m;

    .line 126
    .line 127
    invoke-direct {v2, p0, p1, v4}, Lcom/apple/android/music/social/fragments/m;-><init>(Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 128
    .line 129
    .line 130
    invoke-interface {v6, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    :cond_5
    check-cast v2, Loi/p;

    .line 134
    .line 135
    invoke-interface {v6}, Lz0/n;->J()V

    .line 136
    .line 137
    .line 138
    invoke-static {p2, v2, v6}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 139
    .line 140
    .line 141
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    move-object v1, p1

    .line 146
    check-cast v1, Lcom/apple/android/music/social/viewmodel/b;

    .line 147
    .line 148
    const p1, 0x398c6d23

    .line 149
    .line 150
    .line 151
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 152
    .line 153
    .line 154
    invoke-interface {v6, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    if-nez p1, :cond_6

    .line 163
    .line 164
    if-ne p2, v3, :cond_7

    .line 165
    .line 166
    :cond_6
    new-instance p2, LSb/w1;

    .line 167
    .line 168
    invoke-direct {p2, p0, v0}, LSb/w1;-><init>(Ljava/lang/Object;I)V

    .line 169
    .line 170
    .line 171
    invoke-interface {v6, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    :cond_7
    move-object v2, p2

    .line 175
    check-cast v2, Loi/a;

    .line 176
    .line 177
    invoke-interface {v6}, Lz0/n;->J()V

    .line 178
    .line 179
    .line 180
    const p1, 0x398c788c

    .line 181
    .line 182
    .line 183
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 184
    .line 185
    .line 186
    invoke-interface {v6, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result p1

    .line 190
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object p2

    .line 194
    if-nez p1, :cond_8

    .line 195
    .line 196
    if-ne p2, v3, :cond_9

    .line 197
    .line 198
    :cond_8
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/fragment/g;

    .line 199
    .line 200
    const/4 p1, 0x5

    .line 201
    invoke-direct {p2, p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/g;-><init>(Ljava/lang/Object;I)V

    .line 202
    .line 203
    .line 204
    invoke-interface {v6, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    :cond_9
    check-cast p2, Loi/l;

    .line 208
    .line 209
    invoke-interface {v6}, Lz0/n;->J()V

    .line 210
    .line 211
    .line 212
    const p1, 0x398c812c

    .line 213
    .line 214
    .line 215
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 216
    .line 217
    .line 218
    invoke-interface {v6, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result p1

    .line 222
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v4

    .line 226
    if-nez p1, :cond_a

    .line 227
    .line 228
    if-ne v4, v3, :cond_b

    .line 229
    .line 230
    :cond_a
    new-instance v4, LI/t0;

    .line 231
    .line 232
    invoke-direct {v4, p0, v0}, LI/t0;-><init>(Ljava/lang/Object;I)V

    .line 233
    .line 234
    .line 235
    invoke-interface {v6, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 236
    .line 237
    .line 238
    :cond_b
    check-cast v4, Loi/l;

    .line 239
    .line 240
    invoke-interface {v6}, Lz0/n;->J()V

    .line 241
    .line 242
    .line 243
    const p1, 0x398c8a27

    .line 244
    .line 245
    .line 246
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 247
    .line 248
    .line 249
    invoke-interface {v6, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    move-result p1

    .line 253
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v5

    .line 257
    if-nez p1, :cond_c

    .line 258
    .line 259
    if-ne v5, v3, :cond_d

    .line 260
    .line 261
    :cond_c
    new-instance v5, LI/x0;

    .line 262
    .line 263
    invoke-direct {v5, p0, v0}, LI/x0;-><init>(Ljava/lang/Object;I)V

    .line 264
    .line 265
    .line 266
    invoke-interface {v6, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 267
    .line 268
    .line 269
    :cond_d
    check-cast v5, Loi/a;

    .line 270
    .line 271
    invoke-interface {v6}, Lz0/n;->J()V

    .line 272
    .line 273
    .line 274
    const/4 v7, 0x0

    .line 275
    move-object v3, p2

    .line 276
    invoke-static/range {v1 .. v7}, Lcb/n0;->e(Lcom/apple/android/music/social/viewmodel/b;Loi/a;Loi/l;Loi/l;Loi/a;Lz0/n;I)V

    .line 277
    .line 278
    .line 279
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 280
    .line 281
    return-object p0
.end method
