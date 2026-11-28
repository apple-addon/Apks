.class public final Lcom/apple/android/music/newtab/NewTabFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/newtab/NewTabFragment;->PageContent(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
.field public final synthetic a:Lcom/apple/android/music/newtab/NewTabFragment;

.field public final synthetic b:Lz0/t0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/newtab/NewTabFragment;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/newtab/NewTabFragment$a;->a:Lcom/apple/android/music/newtab/NewTabFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/newtab/NewTabFragment$a;->b:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    check-cast v7, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v1, v1, 0x3

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-ne v1, v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v7}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v7}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_1

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget v1, Lcom/apple/android/music/newtab/NewTabFragment;->c:I

    .line 33
    .line 34
    iget-object v1, v0, Lcom/apple/android/music/newtab/NewTabFragment$a;->b:Lz0/t0;

    .line 35
    .line 36
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Lcom/apple/android/music/newtab/f;

    .line 41
    .line 42
    const v2, -0x48d5497b

    .line 43
    .line 44
    .line 45
    invoke-interface {v7, v2}, Lz0/n;->P(I)V

    .line 46
    .line 47
    .line 48
    iget-object v10, v0, Lcom/apple/android/music/newtab/NewTabFragment$a;->a:Lcom/apple/android/music/newtab/NewTabFragment;

    .line 49
    .line 50
    invoke-interface {v7, v10}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 59
    .line 60
    if-nez v0, :cond_2

    .line 61
    .line 62
    if-ne v2, v3, :cond_3

    .line 63
    .line 64
    :cond_2
    new-instance v8, Lcom/apple/android/music/newtab/a;

    .line 65
    .line 66
    const-class v11, Lcom/apple/android/music/newtab/NewTabFragment;

    .line 67
    .line 68
    const-string v12, "onHeaderClicked"

    .line 69
    .line 70
    const/4 v9, 0x2

    .line 71
    const-string v13, "onHeaderClicked(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V"

    .line 72
    .line 73
    const/4 v14, 0x0

    .line 74
    invoke-direct/range {v8 .. v14}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 75
    .line 76
    .line 77
    invoke-interface {v7, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    move-object v2, v8

    .line 81
    :cond_3
    check-cast v2, Lvi/g;

    .line 82
    .line 83
    invoke-interface {v7}, Lz0/n;->J()V

    .line 84
    .line 85
    .line 86
    check-cast v2, Loi/p;

    .line 87
    .line 88
    const v0, -0x48d5425b

    .line 89
    .line 90
    .line 91
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    .line 92
    .line 93
    .line 94
    invoke-interface {v7, v10}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    if-nez v0, :cond_4

    .line 103
    .line 104
    if-ne v4, v3, :cond_5

    .line 105
    .line 106
    :cond_4
    new-instance v8, Lcom/apple/android/music/newtab/b;

    .line 107
    .line 108
    const-class v11, Lcom/apple/android/music/newtab/NewTabFragment;

    .line 109
    .line 110
    const-string v12, "onLockupClicked"

    .line 111
    .line 112
    const/4 v9, 0x3

    .line 113
    const-string v13, "onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V"

    .line 114
    .line 115
    const/4 v14, 0x0

    .line 116
    invoke-direct/range {v8 .. v14}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 117
    .line 118
    .line 119
    invoke-interface {v7, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    move-object v4, v8

    .line 123
    :cond_5
    check-cast v4, Lvi/g;

    .line 124
    .line 125
    invoke-interface {v7}, Lz0/n;->J()V

    .line 126
    .line 127
    .line 128
    check-cast v4, Loi/q;

    .line 129
    .line 130
    const v0, -0x48d53ab7

    .line 131
    .line 132
    .line 133
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    .line 134
    .line 135
    .line 136
    invoke-interface {v7, v10}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    if-nez v0, :cond_6

    .line 145
    .line 146
    if-ne v5, v3, :cond_7

    .line 147
    .line 148
    :cond_6
    new-instance v8, Lcom/apple/android/music/newtab/c;

    .line 149
    .line 150
    const-class v11, Lcom/apple/android/music/newtab/NewTabFragment;

    .line 151
    .line 152
    const-string v12, "onLockupLongClicked"

    .line 153
    .line 154
    const/4 v9, 0x3

    .line 155
    const-string v13, "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V"

    .line 156
    .line 157
    const/4 v14, 0x0

    .line 158
    invoke-direct/range {v8 .. v14}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 159
    .line 160
    .line 161
    invoke-interface {v7, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    move-object v5, v8

    .line 165
    :cond_7
    check-cast v5, Lvi/g;

    .line 166
    .line 167
    invoke-interface {v7}, Lz0/n;->J()V

    .line 168
    .line 169
    .line 170
    check-cast v5, Loi/q;

    .line 171
    .line 172
    const v0, -0x48d53297

    .line 173
    .line 174
    .line 175
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    .line 176
    .line 177
    .line 178
    invoke-interface {v7, v10}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v6

    .line 186
    if-nez v0, :cond_8

    .line 187
    .line 188
    if-ne v6, v3, :cond_9

    .line 189
    .line 190
    :cond_8
    new-instance v8, Lcom/apple/android/music/newtab/d;

    .line 191
    .line 192
    const-class v11, Lcom/apple/android/music/newtab/NewTabFragment;

    .line 193
    .line 194
    const-string v12, "onUpSellButtonClick"

    .line 195
    .line 196
    const/4 v9, 0x0

    .line 197
    const-string v13, "onUpSellButtonClick()V"

    .line 198
    .line 199
    const/4 v14, 0x0

    .line 200
    invoke-direct/range {v8 .. v14}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 201
    .line 202
    .line 203
    invoke-interface {v7, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    move-object v6, v8

    .line 207
    :cond_9
    check-cast v6, Lvi/g;

    .line 208
    .line 209
    invoke-interface {v7}, Lz0/n;->J()V

    .line 210
    .line 211
    .line 212
    check-cast v6, Loi/a;

    .line 213
    .line 214
    const v0, -0x48d52a36

    .line 215
    .line 216
    .line 217
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    .line 218
    .line 219
    .line 220
    invoke-interface {v7, v10}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v0

    .line 224
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v8

    .line 228
    if-nez v0, :cond_a

    .line 229
    .line 230
    if-ne v8, v3, :cond_b

    .line 231
    .line 232
    :cond_a
    new-instance v8, LN5/B;

    .line 233
    .line 234
    const/4 v0, 0x1

    .line 235
    invoke-direct {v8, v10, v0}, LN5/B;-><init>(Ljava/lang/Object;I)V

    .line 236
    .line 237
    .line 238
    invoke-interface {v7, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    :cond_b
    check-cast v8, Loi/a;

    .line 242
    .line 243
    invoke-interface {v7}, Lz0/n;->J()V

    .line 244
    .line 245
    .line 246
    invoke-virtual {v10}, LYb/i;->getMixedContentLockupFactory()LZb/g;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    move-object v3, v5

    .line 251
    move-object v5, v8

    .line 252
    const/4 v8, 0x0

    .line 253
    move-object v15, v6

    .line 254
    move-object v6, v0

    .line 255
    move-object v0, v1

    .line 256
    move-object v1, v2

    .line 257
    move-object v2, v4

    .line 258
    move-object v4, v15

    .line 259
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/newtab/e;->a(Lcom/apple/android/music/newtab/f;Loi/p;Loi/q;Loi/q;Loi/a;Loi/a;LZb/g;Lz0/n;I)V

    .line 260
    .line 261
    .line 262
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 263
    .line 264
    return-object v0
.end method
