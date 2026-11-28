.class public final synthetic Lcom/apple/android/music/collection/mediaapi/viewmodel/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/B;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/B;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/B;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/B;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/B;->a:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    move-object v3, v1

    .line 11
    check-cast v3, LU/E;

    .line 12
    .line 13
    const-string v1, "$this$LazyColumn"

    .line 14
    .line 15
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    new-instance v1, Lk8/g;

    .line 19
    .line 20
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/B;->b:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v2, Lcom/apple/android/music/concerts/c;

    .line 23
    .line 24
    invoke-direct {v1, v2}, Lk8/g;-><init>(Lcom/apple/android/music/concerts/c;)V

    .line 25
    .line 26
    .line 27
    new-instance v4, LH0/h;

    .line 28
    .line 29
    const v5, -0x223fa926

    .line 30
    .line 31
    .line 32
    const/4 v6, 0x1

    .line 33
    invoke-direct {v4, v5, v1, v6}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 34
    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    const/4 v5, 0x3

    .line 38
    invoke-static {v3, v1, v4, v5}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 39
    .line 40
    .line 41
    check-cast v2, Lcom/apple/android/music/concerts/c$c;

    .line 42
    .line 43
    iget-object v4, v2, Lcom/apple/android/music/concerts/c$c;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 44
    .line 45
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    if-eqz v4, :cond_0

    .line 50
    .line 51
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getViews()Lcom/apple/android/music/mediaapi/models/internals/Views;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    if-eqz v4, :cond_0

    .line 56
    .line 57
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Views;->getOrder()[Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    goto :goto_0

    .line 62
    :cond_0
    move-object v4, v1

    .line 63
    :goto_0
    if-eqz v4, :cond_6

    .line 64
    .line 65
    array-length v6, v4

    .line 66
    const/4 v7, 0x0

    .line 67
    move v8, v7

    .line 68
    :goto_1
    if-ge v7, v6, :cond_6

    .line 69
    .line 70
    aget-object v9, v4, v7

    .line 71
    .line 72
    add-int/lit8 v16, v8, 0x1

    .line 73
    .line 74
    iget-object v10, v2, Lcom/apple/android/music/concerts/c$c;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 75
    .line 76
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 77
    .line 78
    .line 79
    move-result-object v10

    .line 80
    if-eqz v10, :cond_1

    .line 81
    .line 82
    invoke-interface {v10, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v10

    .line 86
    check-cast v10, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_1
    move-object v10, v1

    .line 90
    :goto_2
    if-eqz v10, :cond_2

    .line 91
    .line 92
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v11

    .line 96
    goto :goto_3

    .line 97
    :cond_2
    move-object v11, v1

    .line 98
    :goto_3
    if-eqz v10, :cond_3

    .line 99
    .line 100
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 101
    .line 102
    .line 103
    move-result-object v10

    .line 104
    if-eqz v10, :cond_3

    .line 105
    .line 106
    invoke-static {v10}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object v10

    .line 110
    goto :goto_4

    .line 111
    :cond_3
    move-object v10, v1

    .line 112
    :goto_4
    move-object v12, v10

    .line 113
    check-cast v12, Ljava/util/Collection;

    .line 114
    .line 115
    if-eqz v12, :cond_4

    .line 116
    .line 117
    invoke-interface {v12}, Ljava/util/Collection;->isEmpty()Z

    .line 118
    .line 119
    .line 120
    move-result v12

    .line 121
    if-eqz v12, :cond_5

    .line 122
    .line 123
    :cond_4
    move-object/from16 p1, v2

    .line 124
    .line 125
    move-object/from16 v20, v4

    .line 126
    .line 127
    move v2, v5

    .line 128
    move/from16 v18, v6

    .line 129
    .line 130
    move/from16 v19, v7

    .line 131
    .line 132
    goto :goto_5

    .line 133
    :cond_5
    new-instance v13, Lk8/e;

    .line 134
    .line 135
    iget-object v12, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/B;->c:Ljava/lang/Object;

    .line 136
    .line 137
    check-cast v12, Loi/q;

    .line 138
    .line 139
    invoke-direct {v13, v12, v8}, Lk8/e;-><init>(Loi/q;I)V

    .line 140
    .line 141
    .line 142
    new-instance v14, Lk8/f;

    .line 143
    .line 144
    iget-object v8, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/B;->d:Ljava/lang/Object;

    .line 145
    .line 146
    check-cast v8, Loi/q;

    .line 147
    .line 148
    const/4 v12, 0x0

    .line 149
    invoke-direct {v14, v8, v12}, Lk8/f;-><init>(Loi/q;I)V

    .line 150
    .line 151
    .line 152
    move v8, v6

    .line 153
    move-object v6, v11

    .line 154
    const/4 v11, 0x0

    .line 155
    const/4 v12, 0x0

    .line 156
    move-object v15, v4

    .line 157
    const/4 v4, 0x0

    .line 158
    move/from16 v17, v5

    .line 159
    .line 160
    const/4 v5, 0x0

    .line 161
    move/from16 v18, v8

    .line 162
    .line 163
    move-object v8, v9

    .line 164
    const/4 v9, 0x0

    .line 165
    move/from16 v19, v7

    .line 166
    .line 167
    move-object v7, v10

    .line 168
    const/4 v10, 0x0

    .line 169
    move-object/from16 v20, v15

    .line 170
    .line 171
    const/16 v15, 0x3cb

    .line 172
    .line 173
    move-object/from16 p1, v2

    .line 174
    .line 175
    move/from16 v2, v17

    .line 176
    .line 177
    invoke-static/range {v3 .. v15}, LSb/R3;->a(LU/E;LO0/i;LO0/i;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;LRb/A;IFLoi/a;Loi/q;Loi/p;I)V

    .line 178
    .line 179
    .line 180
    sget-object v4, Lk8/k;->a:LH0/h;

    .line 181
    .line 182
    invoke-static {v3, v1, v4, v2}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 183
    .line 184
    .line 185
    :goto_5
    add-int/lit8 v7, v19, 0x1

    .line 186
    .line 187
    move v5, v2

    .line 188
    move/from16 v8, v16

    .line 189
    .line 190
    move/from16 v6, v18

    .line 191
    .line 192
    move-object/from16 v4, v20

    .line 193
    .line 194
    move-object/from16 v2, p1

    .line 195
    .line 196
    goto/16 :goto_1

    .line 197
    .line 198
    :cond_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 199
    .line 200
    return-object v0

    .line 201
    :pswitch_0
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/B;->b:Ljava/lang/Object;

    .line 202
    .line 203
    check-cast v2, Lkotlin/jvm/internal/F;

    .line 204
    .line 205
    iput-object v1, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 206
    .line 207
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/B;->c:Ljava/lang/Object;

    .line 208
    .line 209
    check-cast v2, Lkotlin/jvm/internal/F;

    .line 210
    .line 211
    iget-object v0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/B;->d:Ljava/lang/Object;

    .line 212
    .line 213
    check-cast v0, Landroidx/lifecycle/MediatorLiveData;

    .line 214
    .line 215
    iget-object v2, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 216
    .line 217
    if-eqz v2, :cond_7

    .line 218
    .line 219
    if-eqz v1, :cond_7

    .line 220
    .line 221
    new-instance v3, Lkotlin/Pair;

    .line 222
    .line 223
    invoke-direct {v3, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v0, v3}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    :cond_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 230
    .line 231
    return-object v0

    .line 232
    nop

    .line 233
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
